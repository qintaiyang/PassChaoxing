package io.agora.rtc2.internal;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Surface;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.ThreadUtils;
import io.agora.mediaplayer.Constants;
import io.agora.mediaplayer.data.MediaStreamInfo;
import io.agora.utils.NetUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SimpleMediaPlayerSource {
    private static final int DEQUEUE_OR_DECODE_TIMEOUT_US = 1000;
    private static final int EXTRACTOR_TIMEOUT_MS = 2000;
    private static final List<String> HW_EXCEPTION_MODELS = Arrays.asList("Lenovo S90-u", "CHM-CL00", "CHM-TL00H", "CHM-UL00", "E6533", "HUAWEI CRR-UL00", "HUAWEI MT7-TL00", "HONOR H30-L01", "GN3001", "SCH-I869", "SM-G7509");
    private static final List<String> HW_UNSUPPORTED_MIMES = Arrays.asList("audio/x-ms-wma");
    private static final boolean IS_DEBUG = false;
    private static final String PREFIX_ASSETS = "/assets/";
    private static final String PREFIX_DOCUMENT = "content://";
    private static final String TAG = "SMPS";
    private MediaCodec mAudioDecoder;
    final int mAudioFrameSendInterval;
    ByteBuffer mByteBuffer;
    private MediaExtractorWrapper mExtractor;
    private volatile boolean mIsExtractorEndOfStream;
    ByteBuffer mJitterByteBuffer;
    private final ThreadUtils.ThreadChecker mThreadChecker;
    private final SparseArray<MediaStreamInfoWrapper> mMediaStreamInfoMap = new SparseArray<>();
    private int mBytesPerSample = -1;
    private int mAudioSampleRate = -1;
    private int mAudioChannels = -1;
    private long mDurationMs = -1;
    private long mPlayPositionInMicroseconds = -1;

    public static class MediaExtractorWrapper {
        private final Handler mHandler;
        private final MediaExtractor mMediaExtractor;
        private volatile boolean mPrepared;
        private final String threadName;

        /* JADX INFO: Access modifiers changed from: private */
        public boolean setDataSource(final String url) throws InterruptedException {
            Logging.m137354d(SimpleMediaPlayerSource.TAG, "setDataSource()");
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final boolean zStartsWith = url.startsWith("/assets/");
            final boolean zStartsWith2 = url.startsWith("content://");
            this.mHandler.post(new Runnable() { // from class: io.agora.rtc2.internal.SimpleMediaPlayerSource.MediaExtractorWrapper.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() throws IOException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    Logging.m137354d(SimpleMediaPlayerSource.TAG, "setDataSource in thread " + MediaExtractorWrapper.this.threadName + "  url: " + url);
                    try {
                        Context applicationContext = ContextUtils.getApplicationContext();
                        if (zStartsWith && applicationContext != null) {
                            AssetFileDescriptor assetFileDescriptorOpenFd = applicationContext.getAssets().openFd(url.substring(8));
                            MediaExtractorWrapper.this.mMediaExtractor.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                        } else if (zStartsWith2 && applicationContext != null) {
                            MediaExtractorWrapper.this.mMediaExtractor.setDataSource(applicationContext.getContentResolver().openFileDescriptor(Uri.parse(url), "r").getFileDescriptor());
                        } else {
                            MediaExtractorWrapper.this.mMediaExtractor.setDataSource(url);
                        }
                        MediaExtractorWrapper.this.mPrepared = true;
                    } catch (Exception e11) {
                        Logging.m137362w(SimpleMediaPlayerSource.TAG, "setDataSource fail: " + e11.toString());
                    }
                    countDownLatch.countDown();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            countDownLatch.await(C23470c.f86893b, TimeUnit.MILLISECONDS);
            Logging.m137354d(SimpleMediaPlayerSource.TAG, "setDataSource complete");
            return this.mPrepared;
        }

        public void checkPrepared() {
            if (!this.mPrepared) {
                throw new IllegalStateException("mMediaExtractor hasn't prepared");
            }
        }

        public void release() {
            Logging.m137354d(SimpleMediaPlayerSource.TAG, "release()");
            this.mHandler.post(new Runnable() { // from class: io.agora.rtc2.internal.SimpleMediaPlayerSource.MediaExtractorWrapper.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        if (MediaExtractorWrapper.this.mMediaExtractor != null) {
                            MediaExtractorWrapper.this.mMediaExtractor.release();
                        }
                    } catch (Exception e11) {
                        Logging.m137358e(SimpleMediaPlayerSource.TAG, "release media extractor exception.", e11);
                    }
                    MediaExtractorWrapper.this.mHandler.getLooper().quit();
                    Logging.m137354d(SimpleMediaPlayerSource.TAG, "mediaExtractor released in thread " + MediaExtractorWrapper.this.threadName);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        public MediaExtractorWrapper() {
            String str = "MediaExtractor-" + new Random().nextInt();
            this.threadName = str;
            HandlerThread handlerThread = new HandlerThread(str);
            handlerThread.start();
            this.mHandler = new Handler(handlerThread.getLooper());
            this.mMediaExtractor = new MediaExtractor();
        }

        public void advance() {
            checkPrepared();
            this.mMediaExtractor.advance();
        }

        public long getSampleTime() {
            checkPrepared();
            return this.mMediaExtractor.getSampleTime();
        }

        public int getTrackCount() {
            checkPrepared();
            return this.mMediaExtractor.getTrackCount();
        }

        public MediaFormat getTrackFormat(int index) {
            checkPrepared();
            return this.mMediaExtractor.getTrackFormat(index);
        }

        public int readSampleData(ByteBuffer byteBuf, int offset) {
            checkPrepared();
            return this.mMediaExtractor.readSampleData(byteBuf, offset);
        }

        public void seekTo(long timeUs, int mode) {
            checkPrepared();
            this.mMediaExtractor.seekTo(timeUs, mode);
        }

        public void selectTrack(int index) {
            checkPrepared();
            this.mMediaExtractor.selectTrack(index);
        }

        public void unselectTrack(int index) {
            checkPrepared();
            this.mMediaExtractor.unselectTrack(index);
        }
    }

    public static class MediaStreamInfoWrapper extends MediaStreamInfo {

        @NonNull
        private MediaFormat format;

        @NonNull
        public MediaFormat getFormat() {
            return this.format;
        }

        public MediaStreamInfoWrapper(@NonNull MediaFormat format) {
            this.format = format;
        }
    }

    public @interface PlayerError {
        public static final int PLAYER_ERROR_CODEC_NOT_SUPPORTED = -7;
        public static final int PLAYER_ERROR_INTERNAL = -2;
        public static final int PLAYER_ERROR_INTERRUPTED = -13;
        public static final int PLAYER_ERROR_INVALID_ARGUMENTS = -1;
        public static final int PLAYER_ERROR_INVALID_CONNECTION_STATE = -11;
        public static final int PLAYER_ERROR_INVALID_MEDIA_SOURCE = -4;
        public static final int PLAYER_ERROR_INVALID_STATE = -9;
        public static final int PLAYER_ERROR_NONE = 0;
        public static final int PLAYER_ERROR_NO_RESOURCE = -3;
        public static final int PLAYER_ERROR_OBJ_NOT_INITIALIZED = -6;
        public static final int PLAYER_ERROR_SRC_BUFFER_UNDERFLOW = -12;
        public static final int PLAYER_ERROR_UNKNOWN_STREAM_TYPE = -5;
        public static final int PLAYER_ERROR_URL_NOT_FOUND = -10;
        public static final int PLAYER_ERROR_VIDEO_RENDER_FAILED = -8;
    }

    public static class SMPSIntervalData {

        @Nullable
        private ByteBuffer byteBuffer = null;
        private boolean isEndOfStream = false;
        private boolean isError = false;

        @Nullable
        @CalledByNative("SMPSIntervalData")
        public ByteBuffer getByteBuffer() {
            return this.byteBuffer;
        }

        @CalledByNative("SMPSIntervalData")
        public boolean isEndOfStream() {
            return this.isEndOfStream;
        }

        @CalledByNative("SMPSIntervalData")
        public boolean isError() {
            return this.isError;
        }
    }

    private boolean acquireFrames(@NonNull ByteBuffer bufferToBeFilledWith) throws MediaCodec.CryptoException {
        String str;
        this.mThreadChecker.checkIsOnValidThread();
        if (!this.mIsExtractorEndOfStream) {
            int iDequeueInputBuffer = this.mAudioDecoder.dequeueInputBuffer(1000L);
            if (iDequeueInputBuffer < 0) {
                Logging.m137362w(TAG, "wait for next available input buffer timeout");
            } else {
                int sampleData = this.mExtractor.readSampleData(this.mAudioDecoder.getInputBuffers()[iDequeueInputBuffer], 0);
                if (sampleData < 0) {
                    Logging.m137362w(TAG, "no more samples are available");
                    this.mAudioDecoder.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                    this.mIsExtractorEndOfStream = true;
                } else {
                    long sampleTime = this.mExtractor.getSampleTime();
                    this.mPlayPositionInMicroseconds = sampleTime;
                    this.mAudioDecoder.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, sampleTime, 0);
                    this.mExtractor.advance();
                }
            }
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueOutputBuffer = this.mAudioDecoder.dequeueOutputBuffer(bufferInfo, 1000L);
        if (iDequeueOutputBuffer < 0) {
            if (iDequeueOutputBuffer == -3) {
                str = "output buffers changed";
            } else {
                if (iDequeueOutputBuffer != -2) {
                    if (iDequeueOutputBuffer == -1) {
                        str = "info try again later";
                    }
                    return true;
                }
                str = "output format changed";
            }
            Logging.m137354d(TAG, str);
            return true;
        }
        ByteBuffer byteBuffer = this.mAudioDecoder.getOutputBuffers()[iDequeueOutputBuffer];
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        bufferToBeFilledWith.put(byteBuffer);
        this.mAudioDecoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
        if ((bufferInfo.flags & 4) == 0) {
            return true;
        }
        Logging.m137362w(TAG, "OutputBuffer BUFFER_FLAG_END_OF_STREAM");
        return false;
    }

    @NonNull
    public static MediaStreamInfoWrapper getAudioTrackInfo(@NonNull MediaFormat format) {
        MediaStreamInfoWrapper mediaStreamInfoWrapper = new MediaStreamInfoWrapper(format);
        mediaStreamInfoWrapper.setMediaStreamType(Constants.MediaStreamType.getValue(Constants.MediaStreamType.STREAM_TYPE_AUDIO));
        if (format.containsKey("mime")) {
            mediaStreamInfoWrapper.setCodecName(format.getString("mime"));
        }
        if (format.containsKey("language")) {
            mediaStreamInfoWrapper.setLanguage(format.getString("language"));
        }
        if (format.containsKey("sample-rate")) {
            int integer = format.getInteger("sample-rate");
            if (integer == 22050) {
                integer = 22000;
            }
            mediaStreamInfoWrapper.setAudioSampleRate(integer);
        }
        if (format.containsKey("channel-count")) {
            mediaStreamInfoWrapper.setAudioChannels(format.getInteger("channel-count"));
        }
        if (format.containsKey("durationUs")) {
            mediaStreamInfoWrapper.setDuration(format.getLong("durationUs") / 1000);
        }
        int integer2 = format.containsKey("pcm-encoding") ? format.getInteger("pcm-encoding") : 2;
        if (integer2 == 2) {
            mediaStreamInfoWrapper.setAudioBytesPerSample(2);
            return mediaStreamInfoWrapper;
        }
        if (integer2 == 3) {
            mediaStreamInfoWrapper.setAudioBytesPerSample(1);
            return mediaStreamInfoWrapper;
        }
        if (integer2 != 4) {
            return mediaStreamInfoWrapper;
        }
        mediaStreamInfoWrapper.setAudioBytesPerSample(4);
        return mediaStreamInfoWrapper;
    }

    private static long getLocalFileDuration(String url) throws IllegalArgumentException {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(url);
            return Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    @NonNull
    private static MediaStreamInfoWrapper getVideoTrackInfo(@NonNull MediaFormat format) {
        MediaStreamInfoWrapper mediaStreamInfoWrapper = new MediaStreamInfoWrapper(format);
        mediaStreamInfoWrapper.setMediaStreamType(Constants.MediaStreamType.getValue(Constants.MediaStreamType.STREAM_TYPE_VIDEO));
        if (format.containsKey("mime")) {
            mediaStreamInfoWrapper.setCodecName(format.getString("mime"));
        }
        if (format.containsKey("language")) {
            mediaStreamInfoWrapper.setLanguage(format.getString("language"));
        }
        if (format.containsKey("height")) {
            mediaStreamInfoWrapper.setVideoHeight(format.getInteger("height"));
        }
        if (format.containsKey("width")) {
            mediaStreamInfoWrapper.setVideoWidth(format.getInteger("width"));
        }
        if (format.containsKey("durationUs")) {
            mediaStreamInfoWrapper.setDuration(format.getLong("durationUs") / 1000);
        }
        return mediaStreamInfoWrapper;
    }

    private int openImpl(@NonNull String url, long startPos) throws Throwable {
        String str;
        this.mThreadChecker.checkIsOnValidThread();
        MediaExtractorWrapper mediaExtractorWrapper = new MediaExtractorWrapper();
        this.mExtractor = mediaExtractorWrapper;
        if (mediaExtractorWrapper.setDataSource(url) && checkMimeTypeSupported(this.mExtractor)) {
            this.mMediaStreamInfoMap.clear();
            int iFindAudioTrackAndFillStreamInfo = findAudioTrackAndFillStreamInfo(this.mMediaStreamInfoMap, this.mExtractor, url);
            MediaStreamInfoWrapper mediaStreamInfoWrapper = this.mMediaStreamInfoMap.get(iFindAudioTrackAndFillStreamInfo);
            if (mediaStreamInfoWrapper == null) {
                str = "Failed to find audio track";
            } else {
                MediaFormat format = mediaStreamInfoWrapper.getFormat();
                this.mDurationMs = mediaStreamInfoWrapper.getDuration();
                this.mAudioChannels = mediaStreamInfoWrapper.getAudioChannels();
                this.mAudioSampleRate = mediaStreamInfoWrapper.getAudioSampleRate();
                this.mBytesPerSample = mediaStreamInfoWrapper.getAudioBytesPerSample();
                Logging.m137354d(TAG, "DurationMs: " + this.mDurationMs + ", AudioChannels: " + this.mAudioChannels + ", AudioSampleRate: " + this.mAudioSampleRate + ", BytesPerSample: " + this.mBytesPerSample);
                if (this.mBytesPerSample == 0) {
                    str = "Failed to check bytesPerSample";
                } else {
                    this.mExtractor.selectTrack(iFindAudioTrackAndFillStreamInfo);
                    MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(format.getString("mime"));
                    this.mAudioDecoder = mediaCodecCreateDecoderByType;
                    mediaCodecCreateDecoderByType.configure(format, (Surface) null, (MediaCrypto) null, 0);
                    this.mAudioDecoder.start();
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(getMaxOutputBufferSize(this.mAudioDecoder) * 2);
                    this.mJitterByteBuffer = byteBufferAllocate;
                    byteBufferAllocate.flip();
                    int i11 = this.mAudioSampleRate / (1000 / this.mAudioFrameSendInterval);
                    int i12 = this.mBytesPerSample * i11 * this.mAudioChannels;
                    this.mByteBuffer = ByteBuffer.allocateDirect(i12);
                    Logging.m137354d(TAG, " samplesPerChannel: " + i11 + ", bytesPerInterval: " + i12);
                    if (this.mByteBuffer.hasArray()) {
                        if (startPos > 0) {
                            this.mExtractor.seekTo(startPos * 1000, 2);
                        }
                        return 0;
                    }
                    str = "ByteBuffer does not have backing array.";
                }
            }
            Logging.m137357e(TAG, str);
        } else {
            Logging.m137362w(TAG, "Failed to setDataSource");
        }
        reset();
        return -2;
    }

    private void reset() {
        Logging.m137354d(TAG, "reset()");
        MediaExtractorWrapper mediaExtractorWrapper = this.mExtractor;
        if (mediaExtractorWrapper != null) {
            mediaExtractorWrapper.release();
            this.mExtractor = null;
        }
        MediaCodec mediaCodec = this.mAudioDecoder;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (Exception e11) {
                Logging.m137358e(TAG, "Media decoder stop failed", e11);
            }
            try {
                this.mAudioDecoder.release();
            } catch (Exception e12) {
                Logging.m137358e(TAG, "Media decoder release failed", e12);
            }
            this.mAudioDecoder = null;
        }
        ByteBuffer byteBuffer = this.mJitterByteBuffer;
        if (byteBuffer != null) {
            byteBuffer.clear();
            this.mJitterByteBuffer = null;
        }
        ByteBuffer byteBuffer2 = this.mByteBuffer;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
            this.mByteBuffer = null;
        }
        this.mMediaStreamInfoMap.clear();
        this.mAudioSampleRate = -1;
        this.mAudioChannels = -1;
        this.mBytesPerSample = -1;
        this.mDurationMs = -1L;
        this.mIsExtractorEndOfStream = false;
    }

    private int selectAudioTrackWithPos(int audioTrackIndex, long startPos) {
        String str;
        this.mThreadChecker.checkIsOnValidThread();
        int trackCount = this.mExtractor.getTrackCount();
        Logging.m137360i(TAG, "selectAudioTrackWithPos audioTrackIndex: " + audioTrackIndex + ", startPos: " + startPos + " ms, TrackCount: " + trackCount);
        MediaStreamInfoWrapper mediaStreamInfoWrapper = this.mMediaStreamInfoMap.get(audioTrackIndex);
        if (mediaStreamInfoWrapper == null || mediaStreamInfoWrapper.getMediaStreamType() != Constants.MediaStreamType.getValue(Constants.MediaStreamType.STREAM_TYPE_AUDIO)) {
            str = "Failed to find audio track";
        } else {
            for (int i11 = 0; i11 < trackCount; i11++) {
                this.mExtractor.unselectTrack(i11);
            }
            this.mDurationMs = mediaStreamInfoWrapper.getDuration();
            this.mAudioChannels = mediaStreamInfoWrapper.getAudioChannels();
            this.mAudioSampleRate = mediaStreamInfoWrapper.getAudioSampleRate();
            this.mBytesPerSample = mediaStreamInfoWrapper.getAudioBytesPerSample();
            Logging.m137360i(TAG, "DurationMs: " + this.mDurationMs + ", AudioChannels: " + this.mAudioChannels + ", AudioSampleRate: " + this.mAudioSampleRate + ", BytesPerSample: " + this.mBytesPerSample);
            if (this.mBytesPerSample != 0) {
                this.mExtractor.selectTrack(audioTrackIndex);
                if (startPos > 0) {
                    this.mExtractor.seekTo(startPos * 1000, 2);
                }
                return 0;
            }
            str = "Failed to check bytesPerSample";
        }
        Logging.m137357e(TAG, str);
        reset();
        return -2;
    }

    @NonNull
    @CalledByNative
    public SMPSIntervalData acquireIntervalData() {
        this.mThreadChecker.checkIsOnValidThread();
        SMPSIntervalData sMPSIntervalData = new SMPSIntervalData();
        ByteBuffer byteBuffer = this.mByteBuffer;
        if (byteBuffer == null) {
            Logging.m137354d(TAG, "Failed to acquireIntervalData, invalidate frame buffer");
        } else {
            try {
                byteBuffer.clear();
                int iCapacity = this.mByteBuffer.capacity();
                if (this.mJitterByteBuffer.remaining() < iCapacity) {
                    this.mJitterByteBuffer.compact();
                    sMPSIntervalData.isEndOfStream = !acquireFrames(this.mJitterByteBuffer);
                    this.mJitterByteBuffer.flip();
                }
                if (this.mJitterByteBuffer.remaining() >= iCapacity) {
                    this.mByteBuffer.put(this.mJitterByteBuffer.array(), this.mJitterByteBuffer.arrayOffset() + this.mJitterByteBuffer.position(), iCapacity);
                    this.mByteBuffer.flip();
                    ByteBuffer byteBuffer2 = this.mJitterByteBuffer;
                    byteBuffer2.position(byteBuffer2.position() + iCapacity);
                    sMPSIntervalData.byteBuffer = this.mByteBuffer;
                }
                return sMPSIntervalData;
            } catch (Throwable th2) {
                Logging.m137358e(TAG, "Failed to acquireIntervalData", th2);
            }
        }
        sMPSIntervalData.isError = true;
        return sMPSIntervalData;
    }

    @CalledByNative
    public void dispose() {
        this.mThreadChecker.checkIsOnValidThread();
        reset();
    }

    @CalledByNative
    public int getAudioChannels() {
        this.mThreadChecker.checkIsOnValidThread();
        return this.mAudioChannels;
    }

    @CalledByNative
    public int getAudioSampleRate() {
        this.mThreadChecker.checkIsOnValidThread();
        return this.mAudioSampleRate;
    }

    @CalledByNative
    public int getBytesPerSample() {
        this.mThreadChecker.checkIsOnValidThread();
        return this.mBytesPerSample;
    }

    @CalledByNative
    public long getDuration() {
        this.mThreadChecker.checkIsOnValidThread();
        return this.mDurationMs;
    }

    @CalledByNative
    public long getPlayPosition() {
        this.mThreadChecker.checkIsOnValidThread();
        if (this.mExtractor != null) {
            return this.mPlayPositionInMicroseconds / 1000;
        }
        return -1L;
    }

    @CalledByNative
    public int getStreamCount() {
        this.mThreadChecker.checkIsOnValidThread();
        return this.mMediaStreamInfoMap.size();
    }

    @CalledByNative
    public MediaStreamInfo getStreamInfo(int index) {
        this.mThreadChecker.checkIsOnValidThread();
        return this.mMediaStreamInfoMap.get(index);
    }

    @CalledByNative
    public int open(String url, long startPos) {
        String str;
        this.mThreadChecker.checkIsOnValidThread();
        Logging.m137354d(TAG, "open() url, startPos: " + startPos);
        List<String> list = HW_EXCEPTION_MODELS;
        String str2 = Build.MODEL;
        if (list.contains(str2)) {
            str = "Not support for " + str2;
        } else {
            if (!TextUtils.isEmpty(url)) {
                reset();
                if (URLUtil.isNetworkUrl(url) && ((url = NetUtil.getEncodedUrl(url)) == null || !NetUtil.testNetworkUrlAvailable(url))) {
                    Logging.m137362w(TAG, "Fail to open, 404 for url");
                    return -2;
                }
                try {
                    return openImpl(url, startPos);
                } catch (Throwable unused) {
                    Logging.m137362w(TAG, "Failed to open");
                    reset();
                    return -2;
                }
            }
            str = "Fail to open, empty url";
        }
        Logging.m137362w(TAG, str);
        return -1;
    }

    @CalledByNative
    public int seek(long positionMs) {
        this.mThreadChecker.checkIsOnValidThread();
        Logging.m137354d(TAG, "seek() " + positionMs);
        if (positionMs >= getDuration()) {
            positionMs = getDuration();
            this.mPlayPositionInMicroseconds = getDuration() * 1000;
        }
        MediaExtractorWrapper mediaExtractorWrapper = this.mExtractor;
        if (mediaExtractorWrapper == null) {
            return -1;
        }
        mediaExtractorWrapper.seekTo(1000 * positionMs, 1);
        if (this.mAudioDecoder != null && positionMs == 0 && this.mIsExtractorEndOfStream) {
            this.mIsExtractorEndOfStream = false;
            this.mAudioDecoder.flush();
        }
        return 0;
    }

    @CalledByNative
    public int selectAudioTrack(int index) {
        MediaExtractorWrapper mediaExtractorWrapper = this.mExtractor;
        if (mediaExtractorWrapper == null) {
            Logging.m137357e(TAG, "null extractor");
            return -1;
        }
        try {
            return selectAudioTrackWithPos(index, mediaExtractorWrapper.getSampleTime() / 1000);
        } catch (Exception e11) {
            Logging.m137358e(TAG, "selectAudioTrackWithPos failed:", e11);
            return -1;
        }
    }

    @CalledByNative
    public SimpleMediaPlayerSource(int audioFrameSendInterval) {
        if (audioFrameSendInterval > 0) {
            this.mAudioFrameSendInterval = audioFrameSendInterval;
            ThreadUtils.ThreadChecker threadChecker = new ThreadUtils.ThreadChecker();
            this.mThreadChecker = threadChecker;
            threadChecker.detachThread();
            reset();
            return;
        }
        throw new IllegalArgumentException("interval illegal");
    }

    private boolean checkMimeTypeSupported(@NonNull MediaExtractorWrapper extractor) {
        int trackCount = extractor.getTrackCount();
        for (int i11 = 0; i11 < trackCount; i11++) {
            String string = extractor.getTrackFormat(i11).getString("mime");
            if (string.startsWith("audio") && HW_UNSUPPORTED_MIMES.contains(string)) {
                return false;
            }
        }
        return true;
    }

    private static int findAudioTrackAndFillStreamInfo(@NonNull SparseArray<MediaStreamInfoWrapper> info, @NonNull MediaExtractorWrapper extractor, @NonNull String url) {
        int i11;
        MediaStreamInfoWrapper audioTrackInfo;
        int trackCount = extractor.getTrackCount();
        Logging.m137354d(TAG, "track count : " + trackCount);
        int i12 = -1;
        for (int i13 = 0; i13 < trackCount; i13++) {
            MediaFormat trackFormat = extractor.getTrackFormat(i13);
            String string = trackFormat.getString("mime");
            Logging.m137354d(TAG, "track : " + i13 + " type : " + string);
            if (string.startsWith("audio")) {
                audioTrackInfo = getAudioTrackInfo(trackFormat);
                i11 = i13;
            } else if (string.startsWith("video")) {
                MediaStreamInfoWrapper videoTrackInfo = getVideoTrackInfo(trackFormat);
                i11 = i12;
                audioTrackInfo = videoTrackInfo;
            }
            if (audioTrackInfo.getDuration() == 0 && !url.startsWith("http")) {
                audioTrackInfo.setDuration(getLocalFileDuration(url));
            }
            info.put(i13, audioTrackInfo);
            i12 = i11;
        }
        return i12;
    }

    private static int getMaxOutputBufferSize(@NonNull MediaCodec audioDecoder) {
        int iMax = 0;
        for (ByteBuffer byteBuffer : audioDecoder.getOutputBuffers()) {
            iMax = Math.max(byteBuffer.capacity(), iMax);
        }
        return iMax;
    }
}
