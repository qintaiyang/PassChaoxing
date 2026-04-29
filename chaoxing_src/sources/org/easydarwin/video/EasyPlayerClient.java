package org.easydarwin.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import org.easydarwin.audio.AudioCodec;
import org.easydarwin.audio.EasyAACMuxer;
import org.easydarwin.util.CodecSpecificDataUtil;
import org.easydarwin.util.TextureLifecycler;
import org.easydarwin.video.Client;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class EasyPlayerClient implements Client.SourceCallBack {
    public static final int EASY_SDK_AUDIO_CODEC_AAC = 86018;
    public static final int EASY_SDK_AUDIO_CODEC_G711A = 65543;
    public static final int EASY_SDK_AUDIO_CODEC_G711U = 65542;
    public static final int EASY_SDK_AUDIO_CODEC_G726 = 69643;
    public static final int EASY_SDK_VIDEO_CODEC_H264 = 28;
    public static final int EASY_SDK_VIDEO_CODEC_H265 = 1211250229;
    public static final int EASY_SDK_VIDEO_CODEC_MJPEG = 8;
    public static final int EASY_SDK_VIDEO_CODEC_MPEG4 = 13;
    public static final String EXTRA_VIDEO_HEIGHT = "extra-video-height";
    public static final String EXTRA_VIDEO_WIDTH = "extra-video-width";
    public static final String KEY_VIDEO_DECODE_TYPE = "video-decode-type";
    private static final long LEAST_FRAME_INTERVAL = 10000;
    private static final int NAL_PPS = 34;
    private static final int NAL_SPS = 33;
    private static final int NAL_VPS = 32;
    public static final int RESULT_EVENT = 4;
    public static final int RESULT_FRAME_RECVED = 9;
    public static final int RESULT_RECORD_BEGIN = 7;
    public static final int RESULT_RECORD_END = 8;
    public static final int RESULT_TIMEOUT = 3;
    public static final int RESULT_UNSUPPORTED_AUDIO = 6;
    public static final int RESULT_UNSUPPORTED_VIDEO = 5;
    public static final int RESULT_VIDEO_DISPLAYED = 1;
    public static final int RESULT_VIDEO_SIZE = 2;
    private static final String TAG = "EasyPlayerClient";
    private final I420DataCallback i420callback;
    private final TextureLifecycler lifecycler;
    private boolean mAudioEnable;
    private volatile Thread mAudioThread;
    private AudioTrack mAudioTrack;
    private ByteBuffer mCSD0;
    private ByteBuffer mCSD1;
    private Client mClient;
    private final Context mContext;
    private short mHeight;
    private final String mKey;
    private Client.MediaInfo mMediaInfo;
    private long mMuxerCuttingMillis;
    private boolean mMuxerWaitingKeyVideo;
    private volatile long mNewestStample;
    private boolean mNotSupportedAudioCB;
    private boolean mNotSupportedVideoCB;
    private EasyAACMuxer mObject;
    private FrameInfoQueue mQueue;
    private final ResultReceiver mRR;
    private volatile long mReceivedDataLength;
    private String mRecordingPath;
    private int mRecordingStatus;
    private Surface mSurface;
    private volatile Thread mThread;
    private boolean mTimeout;
    private boolean mWaitingKeyFrame;
    short mWidth;
    private EasyMuxer2 muxer2;
    private long muxerPausedMillis;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FrameInfoQueue extends PriorityQueue<Client.FrameInfo> {
        public static final int CAPACITY = 500;
        public static final int INITIAL_CAPACITY = 300;
        final ReentrantLock lock;
        final Condition notAudio;
        final Condition notFull;
        final Condition notVideo;

        public Client.FrameInfo takeVideoFrame() throws InterruptedException {
            this.lock.lockInterruptibly();
            while (true) {
                try {
                    Client.FrameInfo frameInfoPeek = peek();
                    if (frameInfoPeek == null) {
                        this.notVideo.await();
                    } else {
                        if (!frameInfoPeek.audio) {
                            remove();
                            this.notFull.signal();
                            this.notAudio.signal();
                            this.lock.unlock();
                            return frameInfoPeek;
                        }
                        this.notVideo.await();
                    }
                } catch (Throwable th2) {
                    this.lock.unlock();
                    throw th2;
                }
            }
        }

        public FrameInfoQueue() {
            super(300, new Comparator<Client.FrameInfo>() { // from class: org.easydarwin.video.EasyPlayerClient.FrameInfoQueue.1
                @Override // java.util.Comparator
                public int compare(Client.FrameInfo frameInfo, Client.FrameInfo t12) {
                    return (int) (frameInfo.stamp - t12.stamp);
                }
            });
            ReentrantLock reentrantLock = new ReentrantLock();
            this.lock = reentrantLock;
            this.notFull = reentrantLock.newCondition();
            this.notVideo = reentrantLock.newCondition();
            this.notAudio = reentrantLock.newCondition();
        }

        @Override // java.util.PriorityQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.lock.lock();
            try {
                super.clear();
                for (int size = super.size(); size > 0; size--) {
                    if (!this.lock.hasWaiters(this.notFull)) {
                        break;
                    }
                    this.notFull.signal();
                }
            } finally {
                this.lock.unlock();
            }
        }

        public void put(Client.FrameInfo x11) throws InterruptedException {
            this.lock.lockInterruptibly();
            while (super.size() == 500) {
                try {
                    C6335d.m22919d().mo22910v(EasyPlayerClient.TAG, "queue full:500");
                    this.notFull.await();
                } catch (Throwable th2) {
                    this.lock.unlock();
                    throw th2;
                }
            }
            offer(x11);
            if (x11.audio) {
                this.notAudio.signal();
            } else {
                this.notVideo.signal();
            }
            this.lock.unlock();
        }

        @Override // java.util.PriorityQueue, java.util.AbstractCollection, java.util.Collection
        public int size() {
            this.lock.lock();
            try {
                return super.size();
            } finally {
                this.lock.unlock();
            }
        }

        public Client.FrameInfo takeAudioFrame() throws InterruptedException {
            this.lock.lockInterruptibly();
            while (true) {
                try {
                    Client.FrameInfo frameInfoPeek = peek();
                    if (frameInfoPeek == null) {
                        this.notAudio.await();
                    } else {
                        if (frameInfoPeek.audio) {
                            remove();
                            this.notFull.signal();
                            this.notVideo.signal();
                            this.lock.unlock();
                            return frameInfoPeek;
                        }
                        this.notAudio.await();
                    }
                } catch (Throwable th2) {
                    this.lock.unlock();
                    throw th2;
                }
            }
        }

        public Client.FrameInfo takeVideoFrame(long ms2) throws InterruptedException {
            this.lock.lockInterruptibly();
            while (true) {
                try {
                    Client.FrameInfo frameInfoPeek = peek();
                    if (frameInfoPeek == null) {
                        if (!this.notVideo.await(ms2, TimeUnit.MILLISECONDS)) {
                            this.lock.unlock();
                            return null;
                        }
                    } else {
                        if (!frameInfoPeek.audio) {
                            remove();
                            this.notFull.signal();
                            this.notAudio.signal();
                            return frameInfoPeek;
                        }
                        this.notVideo.await();
                    }
                } finally {
                    this.lock.unlock();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface I420DataCallback {
        void onI420Data(ByteBuffer buffer);
    }

    public EasyPlayerClient(Context context, String key, Surface surface, ResultReceiver receiver) {
        this(context, key, surface, receiver, (I420DataCallback) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long fixSleepTime(long sleepTimeUs, long totalTimestampDifferUs, long delayUs) {
        if (totalTimestampDifferUs < 0) {
            C6335d.m22919d().mo22911w(TAG, String.format("totalTimestampDifferUs is:%d, this should not be happen.", Long.valueOf(totalTimestampDifferUs)));
            totalTimestampDifferUs = 0;
        }
        double dExp = (sleepTimeUs * Math.exp((delayUs - totalTimestampDifferUs) / 1000000.0d)) + 0.5d;
        C6335d.m22919d().mo22909i(TAG, String.format("%d,%d,%d->%d", Long.valueOf(sleepTimeUs), Long.valueOf(totalTimestampDifferUs), Long.valueOf(delayUs), Integer.valueOf((int) dExp)));
        return (long) dExp;
    }

    private static int getSampleIndex(int sample) {
        int i11 = 0;
        while (true) {
            int[] iArr = CodecSpecificDataUtil.AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE;
            if (i11 >= iArr.length) {
                return -1;
            }
            if (sample == iArr[i11]) {
                return i11;
            }
            i11++;
        }
    }

    private static int getXPS(byte[] data, int offset, int length, byte[] dataOut, int[] outLen, int type) {
        int i11;
        int iMin = Math.min(length, data.length);
        while (true) {
            i11 = iMin - 4;
            if (offset >= i11) {
                offset = -1;
                break;
            }
            if (data[offset] == 0 && data[offset + 1] == 0 && 1 == data[offset + 2] && type == (data[offset + 3] & 15)) {
                break;
            }
            offset++;
        }
        if (-1 == offset) {
            return -1;
        }
        if (offset > 0) {
            int i12 = offset - 1;
            if (data[i12] == 0) {
                offset = i12;
            }
        }
        int i13 = offset + 4;
        while (true) {
            if (i13 >= i11) {
                i13 = -1;
                break;
            }
            if (data[i13] == 0 && data[i13 + 1] == 0 && 1 == data[i13 + 2]) {
                break;
            }
            i13++;
        }
        if (-1 == i13 || i13 == 0) {
            return -2;
        }
        if (data[i13 - 1] == 0) {
            i13--;
        }
        int i14 = i13 - offset;
        if (i14 > outLen[0]) {
            return -3;
        }
        dataOut[0] = 0;
        System.arraycopy(data, offset, dataOut, 0, i14);
        outLen[0] = i14;
        return i13;
    }

    private static byte[] getvps_sps_pps(byte[] data, int offset, int length) {
        int iMin = Math.min(length, data.length);
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        while (true) {
            if (i11 == -1) {
                int i14 = offset;
                while (true) {
                    if (i14 >= iMin - 4) {
                        break;
                    }
                    if (data[i14] == 0 && data[i14 + 1] == 0 && 1 == data[i14 + 2] && ((data[i14 + 3] >> 1) & 63) == 32) {
                        i11 = i14 - 1;
                        if (data[i11] != 0) {
                            i11 = i14;
                        }
                    } else {
                        i14++;
                    }
                }
            }
            if (i12 == -1) {
                int i15 = i11;
                while (true) {
                    if (i15 >= iMin - 4) {
                        break;
                    }
                    if (data[i15] == 0 && data[i15 + 1] == 0 && 1 == data[i15 + 2] && ((data[i15 + 3] >> 1) & 63) == 33) {
                        i12 = i15 - 1;
                        if (data[i12] != 0) {
                            i12 = i15;
                        }
                    } else {
                        i15++;
                    }
                }
            }
            if (i13 == -1) {
                int i16 = i12;
                while (true) {
                    if (i16 >= iMin - 4) {
                        break;
                    }
                    if (data[i16] == 0 && data[i16 + 1] == 0 && 1 == data[i16 + 2] && ((data[i16 + 3] >> 1) & 63) == 34) {
                        i13 = i16 - 1;
                        if (data[i13] != 0) {
                            i13 = i16;
                        }
                    } else {
                        i16++;
                    }
                }
            }
            if (i11 != -1 && i12 != -1 && i13 != -1) {
                break;
            }
        }
        if (i11 == -1 || i12 == -1 || i13 == -1) {
            return null;
        }
        int i17 = i13 + 4;
        while (true) {
            if (i17 >= iMin - 4) {
                i17 = -1;
                break;
            }
            if (data[i17] == 0 && data[i17 + 1] == 0 && 1 == data[i17 + 2]) {
                int i18 = i17 - 1;
                if (data[i18] == 0) {
                    i17 = i18;
                }
            } else {
                i17++;
            }
        }
        if (i17 == -1 || i17 < i11) {
            return null;
        }
        int i19 = i17 - i11;
        byte[] bArr = new byte[i19];
        System.arraycopy(data, i11, bArr, 0, i19);
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void pumpPCMSample(byte[] pcm, int length, long stampUS) {
        EasyMuxer2 easyMuxer2 = this.muxer2;
        if (easyMuxer2 == null) {
            return;
        }
        if (this.mRecordingStatus < 0) {
            return;
        }
        if (this.mMuxerWaitingKeyVideo) {
            C6335d.m22919d().mo22909i(TAG, "writeFrame ignore due to no key frame!");
            return;
        }
        int iWriteFrame = easyMuxer2.writeFrame(1, pcm, 0, length, Math.max(0L, (stampUS / 1000) - this.mMuxerCuttingMillis));
        C6335d.m22919d().mo22909i(TAG, "writeFrame audio ret:" + iWriteFrame);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void pumpVideoSample(Client.FrameInfo frameInfo) {
        try {
            EasyMuxer2 easyMuxer2 = this.muxer2;
            if (easyMuxer2 == null) {
                return;
            }
            int i11 = this.mRecordingStatus;
            if (i11 < 0) {
                return;
            }
            if (this.mMuxerWaitingKeyVideo && frameInfo.type == 1) {
                this.mMuxerWaitingKeyVideo = false;
                if (i11 == 1) {
                    this.mMuxerCuttingMillis += SystemClock.elapsedRealtime() - this.muxerPausedMillis;
                    this.mRecordingStatus = 0;
                }
            }
            if (this.mMuxerWaitingKeyVideo) {
                C6335d.m22919d().mo22909i(TAG, "writeFrame ignore due to no key frame!");
                return;
            }
            int i12 = frameInfo.type;
            int iWriteFrame = easyMuxer2.writeFrame(0, frameInfo.buffer, frameInfo.offset, frameInfo.length, Math.max(0L, (frameInfo.stamp / 1000) - this.mMuxerCuttingMillis));
            C6335d.m22919d().mo22909i(TAG, "writeFrame video ret:" + iWriteFrame);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0026 A[Catch: IOException -> 0x000d, PHI: r0
  0x0026: PHI (r0v5 java.io.FileOutputStream) = (r0v4 java.io.FileOutputStream), (r0v6 java.io.FileOutputStream) binds: [B:22:0x0024, B:26:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x000d, blocks: (B:5:0x0009, B:23:0x0026), top: B:40:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void save2path(byte[] buffer, int offset, int length, String path, boolean append) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(path, append);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (FileNotFoundException e11) {
                e = e11;
            } catch (IOException e12) {
                e = e12;
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
        try {
            fileOutputStream.write(buffer, offset, length);
            fileOutputStream.close();
        } catch (FileNotFoundException e14) {
            e = e14;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (IOException e15) {
            e = e15;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
            }
            throw th;
        }
    }

    public synchronized void pauseRecord() {
        if (this.mRecordingStatus != -1) {
            this.mRecordingStatus = -1;
            this.muxerPausedMillis = SystemClock.elapsedRealtime();
        }
    }

    public synchronized void resumeRecord() {
        if (this.mRecordingStatus == -1) {
            this.mMuxerWaitingKeyVideo = true;
            this.mRecordingStatus = 1;
        }
    }

    public int start(final String url, int type, int sendOption, int mediaType, String user, String pwd) {
        return start(url, type, sendOption, mediaType, user, pwd, null);
    }

    @TargetApi(18)
    public synchronized void startRecord(String path) {
        try {
            if (this.mMediaInfo != null && this.mWidth != 0 && this.mHeight != 0 && this.mCSD0 != null) {
                this.mRecordingPath = path;
                EasyMuxer2 easyMuxer2 = new EasyMuxer2();
                this.mMuxerCuttingMillis = 0L;
                this.mRecordingStatus = 0;
                this.muxerPausedMillis = 0L;
                ByteBuffer byteBufferAllocate = this.mCSD1;
                if (byteBufferAllocate == null) {
                    byteBufferAllocate = ByteBuffer.allocate(0);
                }
                byte[] bArr = new byte[this.mCSD0.capacity() + byteBufferAllocate.capacity()];
                this.mCSD0.clear();
                byteBufferAllocate.clear();
                ByteBuffer byteBuffer = this.mCSD0;
                byteBuffer.get(bArr, 0, byteBuffer.capacity());
                byteBufferAllocate.get(bArr, this.mCSD0.capacity(), byteBufferAllocate.capacity());
                Client.MediaInfo mediaInfo = this.mMediaInfo;
                int iCreate = easyMuxer2.create(path, mediaInfo.videoCodec == 1211250229 ? 1 : 0, this.mWidth, this.mHeight, bArr, mediaInfo.sample, mediaInfo.channel);
                if (iCreate == 0) {
                    this.mMuxerWaitingKeyVideo = true;
                    this.muxer2 = easyMuxer2;
                    ResultReceiver resultReceiver = this.mRR;
                    if (resultReceiver != null) {
                        resultReceiver.send(7, null);
                    }
                    return;
                }
                C6335d.m22919d().mo22911w(TAG, "create muxer2:" + iCreate);
            }
        } finally {
        }
    }

    public synchronized void stopRecord() {
        this.mRecordingPath = null;
        this.mMuxerCuttingMillis = 0L;
        this.mRecordingStatus = 0;
        this.muxerPausedMillis = 0L;
        EasyMuxer2 easyMuxer2 = this.muxer2;
        if (easyMuxer2 == null) {
            return;
        }
        this.muxer2 = null;
        easyMuxer2.close();
        this.mObject = null;
        ResultReceiver resultReceiver = this.mRR;
        if (resultReceiver != null) {
            resultReceiver.send(8, null);
        }
    }

    public EasyPlayerClient(Context context, String key, Surface surface, ResultReceiver receiver, I420DataCallback callback) {
        this.mAudioEnable = true;
        this.mHeight = (short) 0;
        this.mWidth = (short) 0;
        this.muxerPausedMillis = 0L;
        this.mMuxerCuttingMillis = 0L;
        this.mQueue = new FrameInfoQueue();
        this.mSurface = surface;
        this.mContext = context;
        this.mKey = key;
        this.mRR = receiver;
        this.i420callback = callback;
        this.lifecycler = null;
    }

    public static /* synthetic */ String access$000() {
        return TAG;
    }

    public static /* synthetic */ Surface access$100(EasyPlayerClient easyPlayerClient) {
        return easyPlayerClient.mSurface;
    }

    public static /* synthetic */ short access$1100(EasyPlayerClient easyPlayerClient) {
        return easyPlayerClient.mHeight;
    }

    public static /* synthetic */ Thread access$1200(EasyPlayerClient easyPlayerClient) {
        return easyPlayerClient.mThread;
    }

    public static /* synthetic */ ByteBuffer access$1300(EasyPlayerClient easyPlayerClient) {
        return easyPlayerClient.mCSD0;
    }

    public static /* synthetic */ ByteBuffer access$1400(EasyPlayerClient easyPlayerClient) {
        return easyPlayerClient.mCSD1;
    }

    public static /* synthetic */ I420DataCallback access$1600(EasyPlayerClient easyPlayerClient) {
        return easyPlayerClient.i420callback;
    }

    public static /* synthetic */ long access$1800(EasyPlayerClient easyPlayerClient) {
        return easyPlayerClient.mNewestStample;
    }

    public static /* synthetic */ Context access$200(EasyPlayerClient easyPlayerClient) {
        return easyPlayerClient.mContext;
    }

    public static /* synthetic */ FrameInfoQueue access$400(EasyPlayerClient easyPlayerClient) {
        return easyPlayerClient.mQueue;
    }

    public static /* synthetic */ ResultReceiver access$600(EasyPlayerClient easyPlayerClient) {
        return easyPlayerClient.mRR;
    }

    private static String codecName() {
        ArrayList arrayList = new ArrayList();
        int codecCount = MediaCodecList.getCodecCount();
        for (int i11 = 0; i11 < codecCount; i11++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i11);
            if (!codecInfoAt.isEncoder() && codecMatch("video/avc", codecInfoAt)) {
                String name = codecInfoAt.getName();
                C6335d.m22919d().mo22905d("DECODER", String.format("decoder:%s", name));
                arrayList.add(name);
            }
        }
        return arrayList.isEmpty() ? "" : (String) arrayList.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pumpAACSample(Client.FrameInfo frameInfo) {
        EasyAACMuxer easyAACMuxer = this.mObject;
        if (easyAACMuxer == null) {
            return;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int i11 = frameInfo.offset;
        bufferInfo.offset = i11;
        int i12 = frameInfo.length;
        bufferInfo.size = i12;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(frameInfo.buffer, i11, i12);
        bufferInfo.presentationTimeUs = frameInfo.stamp;
        try {
            if (!frameInfo.audio) {
                throw new IllegalArgumentException("frame should be audio!");
            }
            if (frameInfo.codec != 86018) {
                throw new IllegalArgumentException("audio codec should be aac!");
            }
            bufferInfo.offset += 7;
            bufferInfo.size -= 7;
            easyAACMuxer.pumpStream(byteBufferWrap, bufferInfo, false);
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        }
    }

    private void startAudio() {
        this.mAudioThread = new Thread("AUDIO_CONSUMER") { // from class: org.easydarwin.video.EasyPlayerClient.4
            /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0183  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x018e  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x01a4  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x01af  */
            @Override // java.lang.Thread, java.lang.Runnable
            @TargetApi(16)
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() throws Throwable {
                long j11;
                long jCreate;
                AudioTrack audioTrack;
                AudioTrack audioTrack2;
                Client.FrameInfo frameInfoTakeAudioFrame;
                Process.setThreadPriority(-16);
                AudioManager audioManager = (AudioManager) EasyPlayerClient.this.mContext.getSystemService("audio");
                AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: org.easydarwin.video.EasyPlayerClient.4.1
                    @Override // android.media.AudioManager.OnAudioFocusChangeListener
                    public void onAudioFocusChange(int focusChange) throws IllegalStateException {
                        AudioTrack audioTrack3;
                        if (focusChange == 1) {
                            AudioTrack audioTrack4 = EasyPlayerClient.this.mAudioTrack;
                            if (audioTrack4 != null) {
                                audioTrack4.setStereoVolume(1.0f, 1.0f);
                                if (audioTrack4.getPlayState() == 2) {
                                    audioTrack4.flush();
                                    audioTrack4.play();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (focusChange != -1) {
                            if (focusChange != -3 || (audioTrack3 = EasyPlayerClient.this.mAudioTrack) == null) {
                                return;
                            }
                            audioTrack3.setStereoVolume(0.5f, 0.5f);
                            return;
                        }
                        AudioTrack audioTrack5 = EasyPlayerClient.this.mAudioTrack;
                        if (audioTrack5 == null || audioTrack5.getPlayState() != 3) {
                            return;
                        }
                        audioTrack5.pause();
                    }
                };
                try {
                    if (audioManager.requestAudioFocus(onAudioFocusChangeListener, 3, 1) != 1) {
                        audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                        AudioTrack audioTrack3 = EasyPlayerClient.this.mAudioTrack;
                        if (audioTrack3 != null) {
                            synchronized (audioTrack3) {
                                EasyPlayerClient.this.mAudioTrack = null;
                                audioTrack3.release();
                            }
                            return;
                        }
                        return;
                    }
                    do {
                        frameInfoTakeAudioFrame = EasyPlayerClient.this.mQueue.takeAudioFrame();
                    } while (EasyPlayerClient.this.mMediaInfo == null);
                    Thread.currentThread();
                    if (EasyPlayerClient.this.mAudioTrack == null) {
                        try {
                            int i11 = (int) (EasyPlayerClient.this.mMediaInfo.sample * 1.001d);
                            int i12 = EasyPlayerClient.this.mMediaInfo.channel == 1 ? 4 : 12;
                            EasyPlayerClient.this.mAudioTrack = new AudioTrack(3, i11, i12, 2, AudioTrack.getMinBufferSize(EasyPlayerClient.this.mMediaInfo.sample, i12, 2) * 8, 1);
                        } catch (Exception e11) {
                            e = e11;
                            jCreate = 0;
                            j11 = 0;
                            e.printStackTrace();
                            audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                            if (jCreate != j11) {
                            }
                            audioTrack2 = EasyPlayerClient.this.mAudioTrack;
                            if (audioTrack2 != null) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            jCreate = 0;
                            j11 = 0;
                            audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                            if (jCreate != j11) {
                            }
                            audioTrack = EasyPlayerClient.this.mAudioTrack;
                            if (audioTrack != null) {
                            }
                            throw th;
                        }
                    }
                    EasyPlayerClient.this.mAudioTrack.play();
                    jCreate = AudioCodec.create(frameInfoTakeAudioFrame.codec, frameInfoTakeAudioFrame.sample_rate, frameInfoTakeAudioFrame.channels, frameInfoTakeAudioFrame.bits_per_sample);
                    try {
                        C6335d.m22919d().mo22911w(EasyPlayerClient.TAG, String.format("POST VIDEO_DISPLAYED IN AUDIO THREAD!!!", new Object[0]));
                        ResultReceiver resultReceiver = EasyPlayerClient.this.mRR;
                        if (resultReceiver != null) {
                            resultReceiver.send(1, null);
                        }
                        byte[] bArr = new byte[16000];
                        while (EasyPlayerClient.this.mAudioThread != null) {
                            if (frameInfoTakeAudioFrame == null) {
                                frameInfoTakeAudioFrame = EasyPlayerClient.this.mQueue.takeAudioFrame();
                            }
                            int i13 = frameInfoTakeAudioFrame.codec;
                            int[] iArr = {16000};
                            SystemClock.currentThreadTimeMillis();
                            byte[] bArr2 = bArr;
                            if (AudioCodec.decode(jCreate, frameInfoTakeAudioFrame.buffer, 0, frameInfoTakeAudioFrame.length, bArr2, iArr) == 0) {
                                j11 = 0;
                                try {
                                    try {
                                        EasyPlayerClient.this.pumpPCMSample(bArr2, iArr[0], frameInfoTakeAudioFrame.stamp);
                                        if (EasyPlayerClient.this.mAudioEnable) {
                                            if (Build.VERSION.SDK_INT >= 23) {
                                                EasyPlayerClient.this.mAudioTrack.write(bArr2, 0, iArr[0], 1);
                                            } else {
                                                EasyPlayerClient.this.mAudioTrack.write(bArr2, 0, iArr[0]);
                                            }
                                        }
                                    } catch (Exception e12) {
                                        e = e12;
                                        e.printStackTrace();
                                        audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                                        if (jCreate != j11) {
                                            AudioCodec.close(jCreate);
                                        }
                                        audioTrack2 = EasyPlayerClient.this.mAudioTrack;
                                        if (audioTrack2 != null) {
                                            synchronized (audioTrack2) {
                                                EasyPlayerClient.this.mAudioTrack = null;
                                                audioTrack2.release();
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                                    if (jCreate != j11) {
                                        AudioCodec.close(jCreate);
                                    }
                                    audioTrack = EasyPlayerClient.this.mAudioTrack;
                                    if (audioTrack != null) {
                                        synchronized (audioTrack) {
                                            EasyPlayerClient.this.mAudioTrack = null;
                                            audioTrack.release();
                                        }
                                    }
                                    throw th;
                                }
                            }
                            frameInfoTakeAudioFrame = null;
                            bArr = bArr2;
                        }
                        audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                        if (jCreate != 0) {
                            AudioCodec.close(jCreate);
                        }
                        AudioTrack audioTrack4 = EasyPlayerClient.this.mAudioTrack;
                        if (audioTrack4 != null) {
                            synchronized (audioTrack4) {
                                EasyPlayerClient.this.mAudioTrack = null;
                                audioTrack4.release();
                            }
                        }
                    } catch (Exception e13) {
                        e = e13;
                        j11 = 0;
                        e.printStackTrace();
                        audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                        if (jCreate != j11) {
                        }
                        audioTrack2 = EasyPlayerClient.this.mAudioTrack;
                        if (audioTrack2 != null) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        j11 = 0;
                        audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                        if (jCreate != j11) {
                        }
                        audioTrack = EasyPlayerClient.this.mAudioTrack;
                        if (audioTrack != null) {
                        }
                        throw th;
                    }
                } catch (Exception e14) {
                    e = e14;
                    j11 = 0;
                    jCreate = 0;
                } catch (Throwable th5) {
                    th = th5;
                    j11 = 0;
                    jCreate = 0;
                }
            }
        };
        this.mAudioThread.start();
    }

    private void startCodec() {
        this.mThread = new Thread("VIDEO_CONSUMER") { // from class: org.easydarwin.video.EasyPlayerClient.5
            /*  JADX ERROR: Type inference failed
                jadx.core.utils.exceptions.JadxOverflowException: Type update terminated with stack overflow, arg: (r15v0 int), method size: 2201
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                */
            /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
            @Override // java.lang.Thread, java.lang.Runnable
            @android.annotation.TargetApi(16)
            public void run() {
                /*
                    Method dump skipped, instructions count: 2201
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: org.easydarwin.video.EasyPlayerClient.C384055.run():void");
            }
        };
        this.mThread.start();
    }

    public boolean isAudioEnable() {
        return this.mAudioEnable;
    }

    public boolean isRecording() {
        return !TextUtils.isEmpty(this.mRecordingPath);
    }

    @Override // org.easydarwin.video.Client.SourceCallBack
    public void onEvent(int channel, int err, int info) {
        ResultReceiver resultReceiver = this.mRR;
        Bundle bundle = new Bundle();
        if (info == 1) {
            bundle.putString("event-msg", "连接中...");
        } else if (info == 2) {
            bundle.putInt("errorcode", err);
            bundle.putString("event-msg", String.format("错误：%d", Integer.valueOf(err)));
        } else if (info == 3) {
            bundle.putInt("errorcode", err);
            bundle.putString("event-msg", String.format("线程退出。%d", Integer.valueOf(err)));
        }
        if (resultReceiver != null) {
            resultReceiver.send(4, bundle);
        }
    }

    @Override // org.easydarwin.video.Client.SourceCallBack
    public void onMediaInfoCallBack(int _channelId, Client.MediaInfo mi2) {
        this.mMediaInfo = mi2;
        C6335d.m22919d().mo22909i(TAG, String.format("MediaInfo fetchd\n%s", mi2));
    }

    public void pause() {
        this.mQueue.clear();
        Client client = this.mClient;
        if (client != null) {
            client.pause();
        }
        this.mQueue.clear();
    }

    public void play(final String url) {
        if (this.lifecycler.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            start(url, 1, 0, 3, "", "", null);
        } else {
            this.lifecycler.getLifecycle().addObserver(new LifecycleObserver() { // from class: org.easydarwin.video.EasyPlayerClient.3
                @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                public void create() {
                    EasyPlayerClient.this.start(url, 1, 0, 3, "", "", null);
                }
            });
        }
    }

    public long receivedDataLength() {
        return this.mReceivedDataLength;
    }

    public void resume() {
        Client client = this.mClient;
        if (client != null) {
            client.resume();
        }
    }

    public void setAudioEnable(boolean enable) {
        this.mAudioEnable = enable;
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            C6335d.m22919d().mo22909i(TAG, String.format("audio will be %s", enable ? "enabled" : "disabled"));
            synchronized (audioTrack) {
                try {
                    if (enable) {
                        audioTrack.flush();
                        audioTrack.play();
                    } else {
                        audioTrack.pause();
                        audioTrack.flush();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public int start(final String url, int type, int sendOption, int mediaType, String user, String pwd, String recordPath) {
        if (url == null) {
            throw new NullPointerException("url is null");
        }
        int i11 = type == 0 ? 1 : type;
        this.mNewestStample = 0L;
        this.mWaitingKeyFrame = PreferenceManager.getDefaultSharedPreferences(this.mContext).getBoolean("waiting_i_frame", true);
        this.mHeight = (short) 0;
        this.mWidth = (short) 0;
        this.mQueue.clear();
        startCodec();
        startAudio();
        this.mTimeout = false;
        this.mNotSupportedAudioCB = false;
        this.mNotSupportedVideoCB = false;
        this.mReceivedDataLength = 0L;
        Client client = new Client(this.mContext, this.mKey);
        this.mClient = client;
        int iRegisterCallback = client.registerCallback(this);
        this.mRecordingPath = recordPath;
        C6335d.m22919d().mo22909i(TAG, String.format("playing url:\n%s\n", url));
        return this.mClient.openStream(iRegisterCallback, url, i11, sendOption, mediaType, user, pwd);
    }

    public void stop() {
        Thread thread = this.mThread;
        this.mThread = null;
        if (thread != null) {
            thread.interrupt();
            try {
                thread.join();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        Thread thread2 = this.mAudioThread;
        this.mAudioThread = null;
        if (thread2 != null) {
            thread2.interrupt();
            try {
                thread2.join();
            } catch (InterruptedException e12) {
                e12.printStackTrace();
            }
        }
        stopRecord();
        this.mQueue.clear();
        Client client = this.mClient;
        if (client != null) {
            client.unrigisterCallback(this);
            this.mClient.closeStream();
            try {
                this.mClient.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
        this.mQueue.clear();
        this.mClient = null;
        this.mNewestStample = 0L;
    }

    public static /* synthetic */ MediaCodecInfo access$1500(String str) {
        return selectCodec(str);
    }

    public static /* synthetic */ void access$1700(EasyPlayerClient easyPlayerClient, Client.FrameInfo frameInfo) {
        easyPlayerClient.pumpVideoSample(frameInfo);
    }

    public static /* synthetic */ long access$1900(long j11, long j12, long j13) {
        return fixSleepTime(j11, j12, j13);
    }

    private static boolean codecMatch(String mimeType, MediaCodecInfo codecInfo) {
        for (String str : codecInfo.getSupportedTypes()) {
            if (str.equalsIgnoreCase(mimeType)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MediaCodecInfo selectCodec(String mimeType) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i11 = 0; i11 < codecCount; i11++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i11);
            if (!codecInfoAt.isEncoder()) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    if (str.equalsIgnoreCase(mimeType)) {
                        return codecInfoAt;
                    }
                }
            }
        }
        return null;
    }

    public void onRTSPSourceCallBack1(int _channelId, int _channelPtr, int _frameType, Client.FrameInfo frameInfo) {
        Thread.currentThread().setName("PRODUCER_THREAD");
        if (frameInfo != null) {
            this.mReceivedDataLength += frameInfo.length;
        }
        if (_frameType == 1) {
            int i11 = frameInfo.codec;
            if (i11 != 28 && i11 != 1211250229) {
                ResultReceiver resultReceiver = this.mRR;
                if (!this.mNotSupportedVideoCB && resultReceiver != null) {
                    this.mNotSupportedVideoCB = true;
                    resultReceiver.send(5, null);
                    return;
                }
                return;
            }
            if (frameInfo.width != 0 && frameInfo.height != 0) {
                int i12 = frameInfo.length;
                if (i12 >= 4) {
                    byte[] bArr = frameInfo.buffer;
                    if (bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 1 && i12 >= 8 && bArr[4] == 0 && bArr[5] == 0 && bArr[6] == 0 && bArr[7] == 1) {
                        frameInfo.offset += 4;
                        frameInfo.length = i12 - 4;
                    }
                }
                if (frameInfo.type == 1) {
                    C6335d.m22919d().mo22909i(TAG, String.format("recv I frame", new Object[0]));
                }
                this.mNewestStample = frameInfo.stamp;
                frameInfo.audio = false;
                if (this.mWaitingKeyFrame) {
                    ResultReceiver resultReceiver2 = this.mRR;
                    Bundle bundle = new Bundle();
                    bundle.putInt(EXTRA_VIDEO_WIDTH, frameInfo.width);
                    bundle.putInt(EXTRA_VIDEO_HEIGHT, frameInfo.height);
                    this.mWidth = frameInfo.width;
                    this.mHeight = frameInfo.height;
                    AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                    String str = TAG;
                    abstractC6346oM22919d.mo22909i(str, String.format("RESULT_VIDEO_SIZE:%d*%d", Short.valueOf(frameInfo.width), Short.valueOf(frameInfo.height)));
                    if (resultReceiver2 != null) {
                        resultReceiver2.send(2, bundle);
                    }
                    C6335d.m22919d().mo22909i(str, String.format("width:%d,height:%d", Short.valueOf(this.mWidth), Short.valueOf(this.mHeight)));
                    if (frameInfo.codec == 28) {
                        byte[] bArr2 = new byte[128];
                        int[] iArr = {128};
                        if (getXPS(frameInfo.buffer, 0, 256, bArr2, iArr, 7) >= 0) {
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iArr[0]);
                            byteBufferAllocate.put(bArr2, 0, iArr[0]);
                            byteBufferAllocate.clear();
                            this.mCSD0 = byteBufferAllocate;
                            C6335d.m22919d().mo22909i(str, String.format("CSD-0 searched", new Object[0]));
                        }
                        iArr[0] = 128;
                        if (getXPS(frameInfo.buffer, 0, 256, bArr2, iArr, 8) >= 0) {
                            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(iArr[0]);
                            byteBufferAllocate2.put(bArr2, 0, iArr[0]);
                            byteBufferAllocate2.clear();
                            this.mCSD1 = byteBufferAllocate2;
                            C6335d.m22919d().mo22909i(str, String.format("CSD-1 searched", new Object[0]));
                        }
                    } else {
                        byte[] bArr3 = getvps_sps_pps(frameInfo.buffer, 0, 256);
                        if (bArr3 != null) {
                            this.mCSD0 = ByteBuffer.wrap(bArr3);
                        }
                    }
                    if (frameInfo.type != 1) {
                        C6335d.m22919d().mo22911w(str, String.format("discard p frame.", new Object[0]));
                        return;
                    }
                    this.mWaitingKeyFrame = false;
                    synchronized (this) {
                        try {
                            if (!TextUtils.isEmpty(this.mRecordingPath) && this.mObject == null) {
                                startRecord(this.mRecordingPath);
                            }
                        } finally {
                        }
                    }
                } else {
                    short s11 = frameInfo.width;
                    short s12 = frameInfo.height;
                    if (s11 != 0 && s12 != 0 && (s11 != this.mWidth || s12 != this.mHeight)) {
                        ResultReceiver resultReceiver3 = this.mRR;
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt(EXTRA_VIDEO_WIDTH, frameInfo.width);
                        bundle2.putInt(EXTRA_VIDEO_HEIGHT, frameInfo.height);
                        this.mWidth = frameInfo.width;
                        this.mHeight = frameInfo.height;
                        C6335d.m22919d().mo22909i(TAG, String.format("RESULT_VIDEO_SIZE:%d*%d", Short.valueOf(frameInfo.width), Short.valueOf(frameInfo.height)));
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(2, bundle2);
                        }
                    }
                }
                try {
                    this.mQueue.put(frameInfo);
                    return;
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            return;
        }
        if (_frameType == 2) {
            this.mNewestStample = frameInfo.stamp;
            frameInfo.audio = true;
            int i13 = frameInfo.codec;
            if (i13 != 86018 && i13 != 65543 && i13 != 65542 && i13 != 69643) {
                ResultReceiver resultReceiver4 = this.mRR;
                if (!this.mNotSupportedAudioCB && resultReceiver4 != null) {
                    this.mNotSupportedAudioCB = true;
                    resultReceiver4.send(6, null);
                    return;
                }
                return;
            }
            try {
                this.mQueue.put(frameInfo);
                return;
            } catch (InterruptedException e12) {
                e12.printStackTrace();
                return;
            }
        }
        if (_frameType == 0) {
            if (!this.mTimeout) {
                this.mTimeout = true;
                ResultReceiver resultReceiver5 = this.mRR;
                if (resultReceiver5 != null) {
                    resultReceiver5.send(3, null);
                    return;
                }
                return;
            }
            return;
        }
        if (_frameType == 4) {
            ResultReceiver resultReceiver6 = this.mRR;
            new Bundle().putString("event-msg", new String(frameInfo.buffer));
            if (resultReceiver6 != null) {
                resultReceiver6.send(4, null);
            }
        }
    }

    @Override // org.easydarwin.video.Client.SourceCallBack
    @TargetApi(16)
    public void onSourceCallBack(int _channelId, int _channelPtr, int _frameType, Client.FrameInfo frameInfo) {
        try {
            onRTSPSourceCallBack1(_channelId, _channelPtr, _frameType, frameInfo);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EasyPlayerClient(Context context, String key, final TextureView view, ResultReceiver receiver, I420DataCallback callback) {
        this.mAudioEnable = true;
        this.mHeight = (short) 0;
        this.mWidth = (short) 0;
        this.muxerPausedMillis = 0L;
        this.mMuxerCuttingMillis = 0L;
        this.mQueue = new FrameInfoQueue();
        TextureLifecycler textureLifecycler = new TextureLifecycler(view);
        this.lifecycler = textureLifecycler;
        this.mContext = context;
        this.mKey = key;
        this.mRR = receiver;
        this.i420callback = callback;
        textureLifecycler.getLifecycle().addObserver(new LifecycleObserver() { // from class: org.easydarwin.video.EasyPlayerClient.1
            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            private void create() {
                EasyPlayerClient.this.mSurface = new Surface(view.getSurfaceTexture());
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void destory() {
                EasyPlayerClient.this.stop();
                EasyPlayerClient.this.mSurface.release();
                EasyPlayerClient.this.mSurface = null;
            }
        });
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().addObserver(new LifecycleObserver() { // from class: org.easydarwin.video.EasyPlayerClient.2
                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                private void pause() {
                    EasyPlayerClient.this.pause();
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                private void resume() {
                    EasyPlayerClient.this.resume();
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public void destory() {
                    EasyPlayerClient.this.stop();
                }
            });
        }
    }
}
