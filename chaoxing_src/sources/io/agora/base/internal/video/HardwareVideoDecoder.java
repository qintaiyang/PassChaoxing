package io.agora.base.internal.video;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.SystemClock;
import android.view.Surface;
import androidx.annotation.Nullable;
import io.agora.base.JavaI420Buffer;
import io.agora.base.NV12Buffer;
import io.agora.base.NV21Buffer;
import io.agora.base.VideoFrame;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.EncodedImage;
import io.agora.base.internal.video.VideoDecoder;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(16)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class HardwareVideoDecoder implements VideoDecoder, VideoSink {
    private static final boolean DEBUG = false;
    private static final int DEQUEUE_INPUT_TIMEOUT_US = 500000;
    private static final int DEQUEUE_OUTPUT_BUFFER_HIGH_LATENCY_TIMEOUT_US = 500000;
    private static final int DEQUEUE_OUTPUT_BUFFER_TIMEOUT_US = 100000;
    private static final int MAX_DECODE_HIGH_LATENCY_TIME_MS = 300;
    private static final int MAX_DECODE_TIME_MS = 2000;
    private static final int MAX_DEQUEUED_OUTPUTBUFFERS = 3;
    private static final int MAX_HIGH_LATENCY_DECODE_LIMIT = 8;
    private static final int MAX_TEXTURE_BUFFER_COUNT = 16;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 5000;
    private static final String MEDIA_FORMAT_KEY_CROP_BOTTOM = "crop-bottom";
    private static final String MEDIA_FORMAT_KEY_CROP_LEFT = "crop-left";
    private static final String MEDIA_FORMAT_KEY_CROP_RIGHT = "crop-right";
    private static final String MEDIA_FORMAT_KEY_CROP_TOP = "crop-top";
    private static final String MEDIA_FORMAT_KEY_SLICE_HEIGHT = "slice-height";
    private static final String MEDIA_FORMAT_KEY_STRIDE = "stride";
    private static final String TAG = "HardwareVideoDecoder";

    @Nullable
    private VideoDecoder.Callback callback;
    private final String codecName;
    private final VideoCodecType codecType;
    private int colorFormat;

    @Nullable
    private String customConfigJson;
    private ThreadUtils.ThreadChecker decoderThreadChecker;
    private int deliveredCount;
    private int dequeue_output_time_us;
    private boolean hasDecodedFirstFrame;
    private int height;
    private boolean highLatencyTrigger;
    private boolean keyFrameRequired;
    private int max_decode_time_ms;
    private final MediaCodecWrapperFactory mediaCodecWrapperFactory;

    @Nullable
    private Thread outputThread;
    private ThreadUtils.ThreadChecker outputThreadChecker;
    private final Map<String, String> params;

    @Nullable
    private DecodedTextureMetadata renderedTextureMetadata;
    private final EglBase.Context sharedContext;
    private int sliceHeight;
    private int stride;

    @Nullable
    private SurfaceTextureHelper surfaceTextureHelper;
    private int width;
    private final Queue<TimeStamps> decodeTimeStamps = new ConcurrentLinkedQueue();
    private volatile boolean running = false;

    @Nullable
    private volatile Exception shutdownException = null;
    private final Object dimensionLock = new Object();
    private boolean isHisiCodec = false;

    @Nullable
    private Surface surface = null;
    private final Object textureMetadataLock = new Object();
    private final Queue<DecodedTextureMetadata> dequeuedSurfaceOutputBuffers = new LinkedList();

    @Nullable
    private MediaCodecWrapper codec = null;
    private Map<Long, CodecSpecificInfo> codecSpecificInfoMap = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TimeStamps {
        private final long presentationTimeStampUs;
        private final long prevElapsedRealtime;
        private final int rotation;

        public TimeStamps(long j11, long j12, int i11) {
            this.prevElapsedRealtime = j11;
            this.presentationTimeStampUs = j12;
            this.rotation = i11;
        }
    }

    @Override // io.agora.base.internal.video.VideoDecoder
    public boolean getPrefersLateDecoding() {
        return true;
    }

    @Override // io.agora.base.internal.video.VideoDecoder
    public boolean isHardwareDecoder() {
        return true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DecodedTextureMetadata {
        final Integer decodeTimeMs;
        final int delaySize;
        final int height;
        final int outputBufferIndex;
        final long presentationTimestampUs;
        final long prevElapsedRealtime;
        final int rotation;
        final int width;

        public DecodedTextureMetadata(int i11, int i12, int i13, int i14, long j11, Integer num, int i15, long j12) {
            this.outputBufferIndex = i11;
            this.width = i12;
            this.height = i13;
            this.rotation = i14;
            this.presentationTimestampUs = j11;
            this.decodeTimeMs = num;
            this.delaySize = i15;
            this.prevElapsedRealtime = j12;
        }
    }

    private VideoFrame.Buffer copyI420Buffer(ByteBuffer byteBuffer, int i11, int i12, int i13, int i14) {
        if (i11 % 2 != 0) {
            throw new AssertionError("Stride is not divisible by two: " + i11);
        }
        int i15 = (i13 + 1) / 2;
        int i16 = i12 % 2;
        int i17 = i16 == 0 ? (i14 + 1) / 2 : i14 / 2;
        int i18 = i11 / 2;
        int i19 = i11 * i12;
        int i21 = i18 * i17;
        int i22 = i19 + ((i18 * i12) / 2);
        int i23 = i22 + i21;
        VideoFrame.I420Buffer i420BufferAllocateI420Buffer = allocateI420Buffer(i13, i14);
        byteBuffer.limit(i11 * i14);
        byteBuffer.position(0);
        copyPlane(byteBuffer.slice(), i11, i420BufferAllocateI420Buffer.getDataY(), i420BufferAllocateI420Buffer.getStrideY(), i13, i14);
        byteBuffer.limit(i19 + i21);
        byteBuffer.position(i19);
        copyPlane(byteBuffer.slice(), i18, i420BufferAllocateI420Buffer.getDataU(), i420BufferAllocateI420Buffer.getStrideU(), i15, i17);
        if (i16 == 1) {
            byteBuffer.position(i19 + (i18 * (i17 - 1)));
            ByteBuffer dataU = i420BufferAllocateI420Buffer.getDataU();
            dataU.position(i420BufferAllocateI420Buffer.getStrideU() * i17);
            dataU.put(byteBuffer);
        }
        byteBuffer.limit(i23);
        byteBuffer.position(i22);
        copyPlane(byteBuffer.slice(), i18, i420BufferAllocateI420Buffer.getDataV(), i420BufferAllocateI420Buffer.getStrideV(), i15, i17);
        if (i16 == 1) {
            byteBuffer.position(i22 + (i18 * (i17 - 1)));
            ByteBuffer dataV = i420BufferAllocateI420Buffer.getDataV();
            dataV.position(i420BufferAllocateI420Buffer.getStrideV() * i17);
            dataV.put(byteBuffer);
        }
        return i420BufferAllocateI420Buffer;
    }

    private VideoFrame.Buffer copyNV12ToI420Buffer(ByteBuffer byteBuffer, int i11, int i12, int i13, int i14) {
        return new NV12Buffer(i13, i14, i11, i12, byteBuffer, null).toI420();
    }

    private VideoFrame.Buffer copyNV21ToI420Buffer(ByteBuffer byteBuffer, int i11, int i12, int i13, int i14) {
        return new NV21Buffer(i13, i14, i11, i12, byteBuffer, null).toI420();
    }

    private Thread createOutputThread() {
        return new Thread("HardwareVideoDecoder.outputThread") { // from class: io.agora.base.internal.video.HardwareVideoDecoder.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws Throwable {
                HardwareVideoDecoder.this.outputThreadChecker = new ThreadUtils.ThreadChecker();
                while (HardwareVideoDecoder.this.running) {
                    HardwareVideoDecoder.this.deliverDecodedFrame();
                }
                HardwareVideoDecoder.this.releaseCodecOnOutputThread();
            }
        };
    }

    /* JADX WARN: Finally extract failed */
    private void deliverByteFrame(int i11, MediaCodec.BufferInfo bufferInfo) throws Throwable {
        int i12;
        int i13;
        int i14;
        int i15;
        HardwareVideoDecoder hardwareVideoDecoder;
        VideoFrame.Buffer bufferCopyNV12ToI420Buffer;
        synchronized (this.dimensionLock) {
            try {
                i12 = this.width;
                i13 = this.height;
                i14 = this.stride;
                i15 = this.sliceHeight;
            } catch (Throwable th2) {
                th = th2;
                while (true) {
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
        }
        int i16 = bufferInfo.size;
        if (i16 < ((i12 * i13) * 3) / 2) {
            Logging.m137317e(TAG, "Insufficient output buffer size: " + bufferInfo.size);
            return;
        }
        if (i16 < ((i14 * i13) * 3) / 2 && i15 == i13 && i14 > i12) {
            i14 = (i16 * 2) / (i13 * 3);
        }
        int i17 = i14;
        ByteBuffer byteBuffer = this.codec.getOutputBuffers()[i11];
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        int i18 = this.colorFormat;
        if (i18 == 19) {
            hardwareVideoDecoder = this;
            bufferCopyNV12ToI420Buffer = hardwareVideoDecoder.copyI420Buffer(byteBufferSlice, i17, i15, i12, i13);
        } else if (this.isHisiCodec && i18 == 39) {
            bufferCopyNV12ToI420Buffer = copyNV21ToI420Buffer(byteBufferSlice, i17, i15, i12, i13);
            hardwareVideoDecoder = this;
        } else {
            hardwareVideoDecoder = this;
            bufferCopyNV12ToI420Buffer = hardwareVideoDecoder.copyNV12ToI420Buffer(byteBufferSlice, i17, i15, i12, i13);
        }
        hardwareVideoDecoder.codec.releaseOutputBuffer(i11, false);
        int size = hardwareVideoDecoder.decodeTimeStamps.size();
        TimeStamps timeStampsPoll = hardwareVideoDecoder.decodeTimeStamps.poll();
        if (timeStampsPoll == null) {
            Logging.m137317e(TAG, "deliverByteFrame cannot find presentationTimeUs.");
            return;
        }
        int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - timeStampsPoll.prevElapsedRealtime);
        VideoFrame videoFrame = new VideoFrame(bufferCopyNV12ToI420Buffer, timeStampsPoll.rotation, timeStampsPoll.presentationTimeStampUs * 1000);
        CodecSpecificInfo codecSpecificInfoRemove = hardwareVideoDecoder.codecSpecificInfoMap.remove(Long.valueOf(bufferInfo.presentationTimeUs));
        int iElapsedRealtime2 = (int) (SystemClock.elapsedRealtime() - timeStampsPoll.prevElapsedRealtime);
        if (iElapsedRealtime2 > hardwareVideoDecoder.max_decode_time_ms) {
            if (MediaCodecUtils.useHighLatencyStrategy() && hardwareVideoDecoder.deliveredCount >= 8) {
                hardwareVideoDecoder.highLatencyTrigger = true;
                hardwareVideoDecoder.deliveredCount = 0;
            }
            Logging.m137320w(TAG, "Very high decode time: " + iElapsedRealtime2 + "ms.");
            iElapsedRealtime2 = hardwareVideoDecoder.max_decode_time_ms;
        }
        int i19 = iElapsedRealtime2;
        hardwareVideoDecoder.callback.onDecodedFrame(videoFrame, Integer.valueOf(iElapsedRealtime), null, i19, size, codecSpecificInfoRemove);
        videoFrame.release();
        debug_log("frame delivered to native, pts_us: " + timeStampsPoll.presentationTimeStampUs + "decode delay time: " + i19 + "ms, deliveredCount: " + hardwareVideoDecoder.deliveredCount);
        hardwareVideoDecoder.deliveredCount = hardwareVideoDecoder.deliveredCount + 1;
    }

    private void deliverTextureFrame(int i11, MediaCodec.BufferInfo bufferInfo) {
        int i12;
        int i13;
        synchronized (this.dimensionLock) {
            i12 = this.width;
            i13 = this.height;
        }
        int size = this.decodeTimeStamps.size();
        TimeStamps timeStampsPoll = this.decodeTimeStamps.poll();
        if (timeStampsPoll == null) {
            Logging.m137317e(TAG, "deliverTextureFrame cannot find presentationTimeUs.");
            return;
        }
        DecodedTextureMetadata decodedTextureMetadata = new DecodedTextureMetadata(i11, i12, i13, timeStampsPoll.rotation, timeStampsPoll.presentationTimeStampUs, Integer.valueOf((int) (SystemClock.elapsedRealtime() - timeStampsPoll.prevElapsedRealtime)), size, timeStampsPoll.prevElapsedRealtime);
        synchronized (this.textureMetadataLock) {
            try {
                this.dequeuedSurfaceOutputBuffers.offer(decodedTextureMetadata);
                maybeRenderDecodedTextureBuffer();
                if (this.dequeuedSurfaceOutputBuffers.size() >= 3) {
                    DecodedTextureMetadata decodedTextureMetadataPoll = this.dequeuedSurfaceOutputBuffers.poll();
                    debug_log("drop the oldest output frame in cache, pts_us: " + decodedTextureMetadataPoll.presentationTimestampUs);
                    this.codec.releaseOutputBuffer(decodedTextureMetadataPoll.outputBufferIndex, false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private VideoCodecStatus initDecodeInternal(int i11, int i12) {
        String str;
        this.decoderThreadChecker.checkIsOnValidThread();
        Logging.m137316d(TAG, "initDecodeInternal");
        if (this.outputThread != null) {
            Logging.m137317e(TAG, "initDecodeInternal called while the codec is already running");
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
        SurfaceTextureHelper surfaceTextureHelper = this.surfaceTextureHelper;
        if (surfaceTextureHelper != null) {
            try {
                surfaceTextureHelper.setTextureSize(i11, i12);
            } catch (IllegalArgumentException e11) {
                Logging.m137318e(TAG, "setTextureSize:", e11);
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
        }
        this.width = i11;
        this.height = i12;
        this.stride = i11;
        this.sliceHeight = i12;
        this.hasDecodedFirstFrame = false;
        this.deliveredCount = 0;
        this.highLatencyTrigger = false;
        this.keyFrameRequired = true;
        this.decodeTimeStamps.clear();
        String str2 = this.codecName;
        if (str2 == null || (str = Build.HARDWARE) == null || !str2.startsWith("OMX.hisi.") || !str.startsWith("bigfish")) {
            this.isHisiCodec = false;
        } else {
            this.isHisiCodec = true;
            Logging.m137316d(TAG, " bigfish isHisiCodec: " + this.isHisiCodec);
        }
        try {
            this.codec = this.mediaCodecWrapperFactory.createByCodecName(this.codecName);
            try {
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.codecType.mimeType(), i11, i12);
                if (this.sharedContext == null) {
                    mediaFormatCreateVideoFormat.setInteger("color-format", this.colorFormat);
                }
                String str3 = this.params.get(VideoCodecInfo.KEY_AV_DEC_VIDEO_HWDEC_CONFIG);
                this.customConfigJson = str3;
                MediaCodecUtils.applyCustomConfig(mediaFormatCreateVideoFormat, str3);
                this.codec.configure(mediaFormatCreateVideoFormat, this.surface, null, MediaCodecUtils.applyCustomFlags(this.customConfigJson));
                this.codec.start();
                synchronized (this.textureMetadataLock) {
                    this.dequeuedSurfaceOutputBuffers.clear();
                }
                this.running = true;
                Thread threadCreateOutputThread = createOutputThread();
                this.outputThread = threadCreateOutputThread;
                threadCreateOutputThread.start();
                Logging.m137316d(TAG, "initDecodeInternal done");
                return VideoCodecStatus.OK;
            } catch (Throwable th2) {
                Logging.m137317e(TAG, "initDecode failed" + th2.getMessage());
                release();
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
        } catch (Exception unused) {
            Logging.m137317e(TAG, "Cannot create media decoder " + this.codecName);
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
    }

    private boolean isSupportedColorFormat(int i11) {
        for (int i12 : MediaCodecUtils.DECODER_COLOR_FORMATS) {
            if (i12 == i11) {
                return true;
            }
        }
        return false;
    }

    private void maybeRenderDecodedTextureBuffer() {
        DecodedTextureMetadata decodedTextureMetadataPoll;
        if (this.renderedTextureMetadata == null && (decodedTextureMetadataPoll = this.dequeuedSurfaceOutputBuffers.poll()) != null) {
            SurfaceTextureHelper surfaceTextureHelper = this.surfaceTextureHelper;
            if (surfaceTextureHelper != null) {
                try {
                    surfaceTextureHelper.setTextureSize(decodedTextureMetadataPoll.width, decodedTextureMetadataPoll.height);
                    this.surfaceTextureHelper.setFrameRotation(decodedTextureMetadataPoll.rotation);
                } catch (IllegalArgumentException e11) {
                    Logging.m137318e(TAG, "setTextureSize:", e11);
                }
            }
            this.renderedTextureMetadata = decodedTextureMetadataPoll;
            debug_log("render output buffer to surface, pts_us: " + decodedTextureMetadataPoll.presentationTimestampUs);
            this.codec.releaseOutputBuffer(decodedTextureMetadataPoll.outputBufferIndex, true);
        }
    }

    private void reformat(MediaFormat mediaFormat) {
        int integer;
        int integer2;
        this.outputThreadChecker.checkIsOnValidThread();
        Logging.m137316d(TAG, "Decoder format changed: " + mediaFormat.toString());
        if (mediaFormat.containsKey(MEDIA_FORMAT_KEY_CROP_LEFT) && mediaFormat.containsKey(MEDIA_FORMAT_KEY_CROP_RIGHT) && mediaFormat.containsKey(MEDIA_FORMAT_KEY_CROP_BOTTOM) && mediaFormat.containsKey(MEDIA_FORMAT_KEY_CROP_TOP)) {
            integer = (mediaFormat.getInteger(MEDIA_FORMAT_KEY_CROP_RIGHT) + 1) - mediaFormat.getInteger(MEDIA_FORMAT_KEY_CROP_LEFT);
            integer2 = (mediaFormat.getInteger(MEDIA_FORMAT_KEY_CROP_BOTTOM) + 1) - mediaFormat.getInteger(MEDIA_FORMAT_KEY_CROP_TOP);
        } else {
            integer = mediaFormat.getInteger("width");
            integer2 = mediaFormat.getInteger("height");
        }
        synchronized (this.dimensionLock) {
            try {
                if (!this.hasDecodedFirstFrame || (this.width == integer && this.height == integer2)) {
                    this.width = integer;
                    this.height = integer2;
                    if (this.surfaceTextureHelper == null && mediaFormat.containsKey("color-format")) {
                        int integer3 = mediaFormat.getInteger("color-format");
                        Logging.m137316d(TAG, "reformat, Color: 0x" + Integer.toHexString(integer3));
                        if (this.isHisiCodec && integer3 == 47) {
                            this.colorFormat = 39;
                        } else {
                            this.colorFormat = integer3;
                        }
                        if (!isSupportedColorFormat(this.colorFormat)) {
                            stopOnOutputThread(new IllegalStateException("Unsupported color format: " + this.colorFormat));
                            return;
                        }
                    }
                    synchronized (this.dimensionLock) {
                        try {
                            if (mediaFormat.containsKey(MEDIA_FORMAT_KEY_STRIDE)) {
                                this.stride = mediaFormat.getInteger(MEDIA_FORMAT_KEY_STRIDE);
                            }
                            if (mediaFormat.containsKey(MEDIA_FORMAT_KEY_SLICE_HEIGHT)) {
                                this.sliceHeight = mediaFormat.getInteger(MEDIA_FORMAT_KEY_SLICE_HEIGHT);
                            }
                            Logging.m137316d(TAG, "Frame stride and slice height: " + this.stride + " x " + this.sliceHeight);
                            this.stride = Math.max(this.width, this.stride);
                            this.sliceHeight = Math.max(this.height, this.sliceHeight);
                        } finally {
                        }
                    }
                    return;
                }
                stopOnOutputThread(new RuntimeException("Unexpected size change. Configured " + this.width + "*" + this.height + ". New " + integer + "*" + integer2));
            } finally {
            }
        }
    }

    private VideoCodecStatus reinitDecode(int i11, int i12) {
        this.decoderThreadChecker.checkIsOnValidThread();
        VideoCodecStatus videoCodecStatusReleaseInternal = releaseInternal();
        return videoCodecStatusReleaseInternal != VideoCodecStatus.OK ? videoCodecStatusReleaseInternal : initDecodeInternal(i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseCodecOnOutputThread() {
        this.outputThreadChecker.checkIsOnValidThread();
        Logging.m137316d(TAG, "Releasing MediaCodec on output thread");
        try {
            this.codec.stop();
        } catch (Exception e11) {
            Logging.m137318e(TAG, "Media decoder stop failed", e11);
        }
        try {
            this.codec.release();
        } catch (Exception e12) {
            Logging.m137318e(TAG, "Media decoder release failed", e12);
            this.shutdownException = e12;
        }
        synchronized (this.textureMetadataLock) {
            this.dequeuedSurfaceOutputBuffers.clear();
        }
        Logging.m137316d(TAG, "Release on output thread done");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private VideoCodecStatus releaseInternal() {
        if (!this.running) {
            Logging.m137316d(TAG, "release: Decoder is not running.");
            return VideoCodecStatus.OK;
        }
        try {
            this.running = false;
            if (!ThreadUtils.joinUninterruptibly(this.outputThread, 5000L)) {
                Logging.m137318e(TAG, "Media decoder release timeout", new RuntimeException());
                return VideoCodecStatus.TIMEOUT;
            }
            if (this.shutdownException != null) {
                Logging.m137318e(TAG, "Media decoder release error", new RuntimeException(this.shutdownException));
                this.shutdownException = null;
                return VideoCodecStatus.ERROR;
            }
            this.codec = null;
            this.outputThread = null;
            return VideoCodecStatus.OK;
        } finally {
            this.codec = null;
            this.outputThread = null;
        }
    }

    private void stopOnOutputThread(Exception exc) {
        this.outputThreadChecker.checkIsOnValidThread();
        this.running = false;
        this.shutdownException = exc;
    }

    @Override // io.agora.base.internal.video.VideoDecoder
    public long createNativeVideoDecoder() {
        return 0L;
    }

    public SurfaceTextureHelper createSurfaceTextureHelper() {
        return SurfaceTextureHelper.create("decoder-texture-thread", this.sharedContext, 16);
    }

    @Override // io.agora.base.internal.video.VideoDecoder
    public VideoCodecStatus decode(EncodedImage encodedImage, VideoDecoder.DecodeInfo decodeInfo, CodecSpecificInfo codecSpecificInfo) {
        int i11;
        int i12;
        this.decoderThreadChecker.checkIsOnValidThread();
        if (this.codec == null || this.callback == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("decode uninitalized, codec: ");
            sb2.append(this.codec != null);
            sb2.append(", callback: ");
            sb2.append(this.callback);
            Logging.m137320w(TAG, sb2.toString());
            return VideoCodecStatus.UNINITIALIZED;
        }
        ByteBuffer byteBuffer = encodedImage.buffer;
        if (byteBuffer == null) {
            Logging.m137317e(TAG, "decode() - no input data");
            return VideoCodecStatus.ERR_PARAMETER;
        }
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            Logging.m137317e(TAG, "decode() - input buffer empty");
            return VideoCodecStatus.ERR_PARAMETER;
        }
        synchronized (this.dimensionLock) {
            i11 = this.width;
            i12 = this.height;
        }
        if (this.highLatencyTrigger) {
            Logging.m137317e(TAG, "decode() - codec high delay trigger, should reset codec.");
            this.highLatencyTrigger = false;
            VideoCodecStatus videoCodecStatusReinitDecode = reinitDecode(encodedImage.encodedWidth, encodedImage.encodedHeight);
            return videoCodecStatusReinitDecode != VideoCodecStatus.OK ? videoCodecStatusReinitDecode : VideoCodecStatus.CODEC_RESET_CODEC;
        }
        int i13 = encodedImage.encodedWidth;
        int i14 = encodedImage.encodedHeight;
        if (i13 * i14 > 0 && (i13 != i11 || i14 != i12)) {
            Logging.m137320w(TAG, "decode() - reinitDecode.");
            VideoCodecStatus videoCodecStatusReinitDecode2 = reinitDecode(encodedImage.encodedWidth, encodedImage.encodedHeight);
            if (videoCodecStatusReinitDecode2 != VideoCodecStatus.OK) {
                return videoCodecStatusReinitDecode2;
            }
        }
        if (this.keyFrameRequired) {
            if (encodedImage.frameType != EncodedImage.FrameType.VideoFrameKey) {
                Logging.m137317e(TAG, "decode() - key frame required first");
                return VideoCodecStatus.NO_OUTPUT;
            }
            if (!encodedImage.completeFrame) {
                Logging.m137317e(TAG, "decode() - complete frame required first");
                return VideoCodecStatus.NO_OUTPUT;
            }
        }
        try {
            int iDequeueInputBuffer = this.codec.dequeueInputBuffer(500000L);
            if (iDequeueInputBuffer < 0) {
                Logging.m137317e(TAG, "decode() - no HW buffers available; decoder falling behind");
                return VideoCodecStatus.ERROR;
            }
            try {
                ByteBuffer byteBuffer2 = this.codec.getInputBuffers()[iDequeueInputBuffer];
                if (byteBuffer2.capacity() < iRemaining) {
                    Logging.m137317e(TAG, "decode() - HW buffer too small");
                    return VideoCodecStatus.ERROR;
                }
                byteBuffer2.put(encodedImage.buffer);
                long micros = TimeUnit.NANOSECONDS.toMicros(encodedImage.captureTimeNs);
                TimeStamps timeStamps = null;
                if (codecSpecificInfo != null) {
                    try {
                        this.codecSpecificInfoMap.put(Long.valueOf(micros), codecSpecificInfo);
                    } catch (RuntimeException e11) {
                        e = e11;
                        Logging.m137318e(TAG, "queueInputBuffer failed", e);
                        this.codecSpecificInfoMap.remove(Long.valueOf(micros));
                        this.decodeTimeStamps.remove(timeStamps);
                        return VideoCodecStatus.ERROR;
                    }
                }
                timeStamps = new TimeStamps(SystemClock.elapsedRealtime(), micros, encodedImage.rotation);
                this.decodeTimeStamps.add(timeStamps);
                debug_log("queue input buffer, pts_us: " + timeStamps.presentationTimeStampUs);
                try {
                    this.codec.queueInputBuffer(iDequeueInputBuffer, 0, iRemaining, micros, 0);
                    if (this.keyFrameRequired) {
                        this.keyFrameRequired = false;
                    }
                    return VideoCodecStatus.OK;
                } catch (RuntimeException e12) {
                    e = e12;
                    micros = micros;
                    Logging.m137318e(TAG, "queueInputBuffer failed", e);
                    this.codecSpecificInfoMap.remove(Long.valueOf(micros));
                    this.decodeTimeStamps.remove(timeStamps);
                    return VideoCodecStatus.ERROR;
                }
            } catch (IllegalStateException e13) {
                Logging.m137318e(TAG, "getInputBuffers failed", e13);
                return VideoCodecStatus.ERROR;
            }
        } catch (IllegalStateException e14) {
            Logging.m137318e(TAG, "dequeueInputBuffer failed", e14);
            return VideoCodecStatus.ERROR;
        }
    }

    public void deliverDecodedFrame() throws Throwable {
        this.outputThreadChecker.checkIsOnValidThread();
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int iDequeueOutputBuffer = this.codec.dequeueOutputBuffer(bufferInfo, this.dequeue_output_time_us);
            debug_log("dequeue output buffer, pts_us: " + bufferInfo.presentationTimeUs + " result: " + iDequeueOutputBuffer);
            if (iDequeueOutputBuffer == -2) {
                reformat(this.codec.getOutputFormat());
                return;
            }
            if (iDequeueOutputBuffer < 0) {
                Logging.m137319v(TAG, "dequeueOutputBuffer returned " + iDequeueOutputBuffer);
                return;
            }
            this.hasDecodedFirstFrame = true;
            if (this.surfaceTextureHelper != null) {
                deliverTextureFrame(iDequeueOutputBuffer, bufferInfo);
            } else {
                deliverByteFrame(iDequeueOutputBuffer, bufferInfo);
            }
        } catch (IllegalStateException e11) {
            Logging.m137318e(TAG, "deliverDecodedFrame failed", e11);
        }
    }

    @Override // io.agora.base.internal.video.VideoDecoder
    public String getImplementationName() {
        return "HWDecoder";
    }

    @Override // io.agora.base.internal.video.VideoDecoder
    public VideoCodecStatus initDecode(VideoDecoder.Settings settings, VideoDecoder.Callback callback) {
        this.decoderThreadChecker = new ThreadUtils.ThreadChecker();
        this.callback = callback;
        if (this.sharedContext != null) {
            SurfaceTextureHelper surfaceTextureHelperCreateSurfaceTextureHelper = createSurfaceTextureHelper();
            this.surfaceTextureHelper = surfaceTextureHelperCreateSurfaceTextureHelper;
            if (surfaceTextureHelperCreateSurfaceTextureHelper == null) {
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
            this.surface = new Surface(this.surfaceTextureHelper.getSurfaceTexture());
            this.surfaceTextureHelper.startListening(this);
        }
        return initDecodeInternal(settings.width, settings.height);
    }

    @Override // io.agora.base.internal.video.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        long j11;
        long j12;
        Integer num;
        long j13;
        int i11;
        CodecSpecificInfo codecSpecificInfoRemove;
        synchronized (this.textureMetadataLock) {
            DecodedTextureMetadata decodedTextureMetadata = this.renderedTextureMetadata;
            if (decodedTextureMetadata == null) {
                throw new IllegalStateException("Rendered texture metadata was null in onTextureFrameAvailable.");
            }
            j11 = decodedTextureMetadata.presentationTimestampUs;
            j12 = 1000 * j11;
            num = decodedTextureMetadata.decodeTimeMs;
            num.intValue();
            DecodedTextureMetadata decodedTextureMetadata2 = this.renderedTextureMetadata;
            j13 = decodedTextureMetadata2.prevElapsedRealtime;
            i11 = decodedTextureMetadata2.delaySize;
            codecSpecificInfoRemove = this.codecSpecificInfoMap.remove(Long.valueOf(decodedTextureMetadata2.presentationTimestampUs));
            this.renderedTextureMetadata = null;
            maybeRenderDecodedTextureBuffer();
        }
        VideoFrame videoFrame2 = new VideoFrame(videoFrame.getBuffer(), videoFrame.getRotation(), j12);
        VideoFrame.TextureBuffer textureBufferTextureCopy = this.surfaceTextureHelper.textureCopy((VideoFrame.TextureBuffer) videoFrame2.getBuffer());
        if (textureBufferTextureCopy == null) {
            debug_log("failed to copy texture buffer, drop frame");
            return;
        }
        int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j13);
        if (iElapsedRealtime > this.max_decode_time_ms) {
            if (MediaCodecUtils.useHighLatencyStrategy() && this.deliveredCount >= 8) {
                this.highLatencyTrigger = true;
                this.deliveredCount = 0;
            }
            Logging.m137320w(TAG, "Very high decode time: " + iElapsedRealtime + "ms.");
            iElapsedRealtime = this.max_decode_time_ms;
        }
        int i12 = iElapsedRealtime;
        VideoFrame videoFrame3 = new VideoFrame(textureBufferTextureCopy, videoFrame2.getRotation(), videoFrame2.getTimestampNs());
        this.callback.onDecodedFrame(videoFrame3, num, null, i12, i11, codecSpecificInfoRemove);
        videoFrame3.release();
        debug_log("frame delivered to native, pts_us: " + j11 + "decode delay time: " + i12 + "ms, deliveredCount: " + this.deliveredCount);
        this.deliveredCount = this.deliveredCount + 1;
    }

    @Override // io.agora.base.internal.video.VideoDecoder
    public VideoCodecStatus release() {
        Logging.m137316d(TAG, "release");
        VideoCodecStatus videoCodecStatusReleaseInternal = releaseInternal();
        if (this.surface != null) {
            releaseSurface();
            this.surface = null;
            this.surfaceTextureHelper.stopListening();
            this.surfaceTextureHelper.dispose();
            this.surfaceTextureHelper = null;
        }
        synchronized (this.textureMetadataLock) {
            this.renderedTextureMetadata = null;
        }
        this.callback = null;
        this.decodeTimeStamps.clear();
        this.deliveredCount = 0;
        this.highLatencyTrigger = false;
        return videoCodecStatusReleaseInternal;
    }

    public void releaseSurface() {
        this.surface.release();
    }

    public HardwareVideoDecoder(MediaCodecWrapperFactory mediaCodecWrapperFactory, String str, VideoCodecType videoCodecType, Map<String, String> map, int i11, EglBase.Context context) {
        this.dequeue_output_time_us = 100000;
        this.max_decode_time_ms = 2000;
        if (isSupportedColorFormat(i11)) {
            if (MediaCodecUtils.useHighLatencyStrategy()) {
                this.dequeue_output_time_us = 500000;
                this.max_decode_time_ms = 300;
            }
            this.mediaCodecWrapperFactory = mediaCodecWrapperFactory;
            this.codecName = str;
            this.codecType = videoCodecType;
            this.colorFormat = i11;
            this.params = map;
            this.sharedContext = context;
            return;
        }
        throw new IllegalArgumentException("Unsupported color format: " + i11);
    }

    public VideoFrame.I420Buffer allocateI420Buffer(int i11, int i12) {
        return JavaI420Buffer.allocate(i11, i12);
    }

    public void copyPlane(ByteBuffer byteBuffer, int i11, ByteBuffer byteBuffer2, int i12, int i13, int i14) {
        YuvHelper.copyPlane(byteBuffer, i11, byteBuffer2, i12, i13, i14);
    }

    private static final void debug_log(String str) {
    }
}
