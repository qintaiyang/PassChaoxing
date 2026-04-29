package org.easydarwin.video;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Client implements Closeable {
    public static final int EASY_SDK_AUDIO_FRAME_FLAG = 2;
    public static final int EASY_SDK_EVENT_CODEC_ERROR = 1667592818;
    public static final int EASY_SDK_EVENT_CODEC_EXIT = 1702390132;
    public static final int EASY_SDK_EVENT_FRAME_FLAG = 4;
    public static final int EASY_SDK_MEDIA_INFO_FLAG = 32;
    public static final int EASY_SDK_RTP_FRAME_FLAG = 8;
    public static final int EASY_SDK_SDP_FRAME_FLAG = 16;
    public static final int EASY_SDK_VIDEO_FRAME_FLAG = 1;
    public static final int TRANSTYPE_TCP = 1;
    public static final int TRANSTYPE_UDP = 2;
    private static Context mContext;
    private static final SparseArray<SourceCallBack> sCallbacks;
    private static int sKey;
    private int _channel;
    private int _mediaType;
    private String _pwd;
    private int _sendOption;
    private int _type;
    private String _url;
    private String _user;
    private long mCtx;

    /* renamed from: h */
    private static final Handler f141294h = new Handler(Looper.getMainLooper());
    private static Set<Integer> _channelPause = new HashSet();
    private static final String TAG = Client.class.getSimpleName();
    private volatile int paused = 0;
    private final Runnable closeTask = new Runnable() { // from class: org.easydarwin.video.Client.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (Client.this.paused > 0) {
                C6335d.m22919d().mo22909i(Client.TAG, "realPause! close stream");
                Client.this.closeStream();
                Client.this.paused = 2;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FrameInfo {
        public boolean audio;
        public float bitrate;
        public int bits_per_sample;
        public byte[] buffer;
        public int channels;
        public int codec;
        public byte fps;
        public short height;
        public int length;
        public float losspacket;
        public int offset = 0;
        public int reserved1;
        public int reserved2;
        public int sample_rate;
        public long stamp;
        public long timestamp_sec;
        public long timestamp_usec;
        public int type;
        public short width;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MediaInfo {
        int audioCodec;
        int bitPerSample;
        int channel;
        int fps;
        byte[] pps;
        int ppsLen;
        int sample;
        byte[] sps;
        int spsLen;
        int videoCodec;

        public String toString() {
            return "MediaInfo{videoCodec=" + this.videoCodec + ", fps=" + this.fps + ", audioCodec=" + this.audioCodec + ", sample=" + this.sample + ", channel=" + this.channel + ", bitPerSample=" + this.bitPerSample + ", spsLen=" + this.spsLen + ", ppsLen=" + this.ppsLen + '}';
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SourceCallBack {
        void onEvent(int _channelId, int err, int info);

        void onMediaInfoCallBack(int _channelId, MediaInfo mi2);

        void onSourceCallBack(int _channelId, int _channelPtr, int _frameType, FrameInfo frameInfo);
    }

    private native void closeStream(long context);

    private native int deInit(long context);

    private static native int getErrorCode(long context);

    private native long init(Context context, String key);

    private native int openStream(long context, int channel, String url, int type, int mediaType, String user, String pwd, int reconn, int outRtpPacket, int rtspOption);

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

    public void closeStream() {
        f141294h.removeCallbacks(this.closeTask);
        long j11 = this.mCtx;
        if (j11 != 0) {
            closeStream(j11);
        }
    }

    public int openStream(int channel, String url, int type, int sendOption, int mediaType, String user, String pwd) {
        this._channel = channel;
        this._url = url;
        this._type = type;
        this._mediaType = mediaType;
        this._user = user;
        this._pwd = pwd;
        this._sendOption = sendOption;
        return openStream();
    }

    static {
        System.loadLibrary("EasyRTSPClient");
        sCallbacks = new SparseArray<>();
    }

    private static void onSourceCallBack(int _channelId, int _channelPtr, int _frameType, byte[] pBuf, byte[] frameBuffer) {
        SourceCallBack sourceCallBack;
        boolean zContains;
        SparseArray<SourceCallBack> sparseArray = sCallbacks;
        synchronized (sparseArray) {
            sourceCallBack = sparseArray.get(_channelId);
        }
        if (_frameType == 0) {
            if (sourceCallBack != null) {
                sourceCallBack.onSourceCallBack(_channelId, _channelPtr, _frameType, null);
                return;
            }
            return;
        }
        if (_frameType == 32) {
            if (sourceCallBack != null) {
                MediaInfo mediaInfo = new MediaInfo();
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(pBuf);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                mediaInfo.videoCodec = byteBufferWrap.getInt();
                mediaInfo.fps = byteBufferWrap.getInt();
                mediaInfo.audioCodec = byteBufferWrap.getInt();
                mediaInfo.sample = byteBufferWrap.getInt();
                mediaInfo.channel = byteBufferWrap.getInt();
                mediaInfo.bitPerSample = byteBufferWrap.getInt();
                mediaInfo.spsLen = byteBufferWrap.getInt();
                mediaInfo.ppsLen = byteBufferWrap.getInt();
                byte[] bArr = new byte[128];
                mediaInfo.sps = bArr;
                mediaInfo.pps = new byte[36];
                byteBufferWrap.get(bArr);
                byteBufferWrap.get(mediaInfo.pps);
                sourceCallBack.onMediaInfoCallBack(_channelId, mediaInfo);
                return;
            }
            return;
        }
        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(frameBuffer);
        byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
        FrameInfo frameInfo = new FrameInfo();
        frameInfo.codec = byteBufferWrap2.getInt();
        frameInfo.type = byteBufferWrap2.getInt();
        frameInfo.fps = byteBufferWrap2.get();
        byteBufferWrap2.get();
        frameInfo.width = byteBufferWrap2.getShort();
        frameInfo.height = byteBufferWrap2.getShort();
        byteBufferWrap2.getInt();
        byteBufferWrap2.getInt();
        byteBufferWrap2.getShort();
        frameInfo.sample_rate = byteBufferWrap2.getInt();
        frameInfo.channels = byteBufferWrap2.getInt();
        frameInfo.bits_per_sample = byteBufferWrap2.getInt();
        frameInfo.length = byteBufferWrap2.getInt();
        frameInfo.timestamp_usec = byteBufferWrap2.getInt();
        long j11 = byteBufferWrap2.getInt();
        frameInfo.timestamp_sec = j11;
        frameInfo.stamp = (j11 * 1000000) + frameInfo.timestamp_usec;
        frameInfo.buffer = pBuf;
        synchronized (_channelPause) {
            zContains = _channelPause.contains(Integer.valueOf(_channelId));
        }
        if (sourceCallBack != null) {
            if (zContains) {
                C6335d.m22919d().mo22909i(TAG, "channel_" + _channelId + " is paused!");
            }
            sourceCallBack.onSourceCallBack(_channelId, _channelPtr, _frameType, frameInfo);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        f141294h.removeCallbacks(this.closeTask);
        _channelPause.remove(Integer.valueOf(this._channel));
        long j11 = this.mCtx;
        if (j11 == 0) {
            throw new IOException("not opened or already closed");
        }
        deInit(j11);
        this.mCtx = 0L;
    }

    public int getLastErrorCode() {
        return getErrorCode(this.mCtx);
    }

    public int registerCallback(SourceCallBack cb2) {
        int i11;
        SparseArray<SourceCallBack> sparseArray = sCallbacks;
        synchronized (sparseArray) {
            int i12 = sKey + 1;
            sKey = i12;
            sparseArray.put(i12, cb2);
            i11 = sKey;
        }
        return i11;
    }

    public void unrigisterCallback(SourceCallBack cb2) {
        SparseArray<SourceCallBack> sparseArray = sCallbacks;
        synchronized (sparseArray) {
            try {
                int iIndexOfValue = sparseArray.indexOfValue(cb2);
                if (iIndexOfValue != -1) {
                    sparseArray.removeAt(iIndexOfValue);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Client(Context context, String key) {
        key.getClass();
        context.getClass();
        this.mCtx = init(context, key);
        mContext = context.getApplicationContext();
        long j11 = this.mCtx;
        if (j11 != 0 && j11 != -1) {
            return;
        }
        C6335d.m22919d().mo22908e(TAG, "error", new IllegalArgumentException("初始化失败，KEY不合法！"));
    }

    private static void onEvent(int channel, int err, int state) {
        C6335d.m22919d().mo22907e(TAG, String.format("__RTSPClientCallBack onEvent: err=%d, state=%d", Integer.valueOf(err), Integer.valueOf(state)));
        SparseArray<SourceCallBack> sparseArray = sCallbacks;
        synchronized (sparseArray) {
            try {
                SourceCallBack sourceCallBack = sparseArray.get(channel);
                if (sourceCallBack != null) {
                    sourceCallBack.onEvent(channel, err, state);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void pause() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            synchronized (_channelPause) {
                _channelPause.add(Integer.valueOf(this._channel));
            }
            this.paused = 1;
            C6335d.m22919d().mo22909i(TAG, "pause:=1");
            f141294h.postDelayed(this.closeTask, 10000L);
            return;
        }
        throw new IllegalThreadStateException("please call pause in Main thread!");
    }

    public void resume() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            synchronized (_channelPause) {
                _channelPause.remove(Integer.valueOf(this._channel));
            }
            f141294h.removeCallbacks(this.closeTask);
            if (this.paused == 2) {
                C6335d.m22919d().mo22909i(TAG, "resume:=0");
                openStream();
            }
            C6335d.m22919d().mo22909i(TAG, "resume:=0");
            this.paused = 0;
            return;
        }
        throw new IllegalThreadStateException("call resume in Main thread!");
    }

    private int openStream() {
        String str = this._url;
        if (str != null) {
            long j11 = this.mCtx;
            if (j11 != 0) {
                return openStream(j11, this._channel, str, this._type, this._mediaType, this._user, this._pwd, 1000, 0, this._sendOption);
            }
            throw new IllegalStateException("初始化失败，KEY不合法");
        }
        throw null;
    }
}
