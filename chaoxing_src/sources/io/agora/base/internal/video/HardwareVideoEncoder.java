package io.agora.base.internal.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Range;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.chaoxing.lib_calculator.C7650c;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.VideoFrame;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.EglBase10;
import io.agora.base.internal.video.EglBase14;
import io.agora.base.internal.video.EncodedImage;
import io.agora.base.internal.video.VideoEncoder;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(19)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HardwareVideoEncoder implements VideoEncoder {
    private static final int DEFAULT_HEIGHT_ALIGNMENT = 4;
    private static final int DEFAULT_WIDTH_ALIGNMENT = 16;
    private static final int DEQUEUE_OUTPUT_BUFFER_TIMEOUT_US = 100000;
    private static final int INT_INTERVAL_UPPER_LIMIT = 100;
    private static final int INT_SETTING_INTERVAL_VALUE = 10;
    private static final String KEY_AV_ENC_VIDEO_FORCE_ALIGNMENT = "av_enc_video_force_alignment";
    private static final String KEY_AV_ENC_VIDEO_HEIGHT_ALIGNMENT = "av_enc_video_height_alignment";
    private static final String KEY_AV_ENC_VIDEO_WIDTH_ALIGNMENT = "av_enc_video_width_alignment";
    private static final String KEY_BITRATE_MODE = "bitrate-mode";
    private static final int MAX_ENCODER_Q_SIZE = 5;
    private static final int MAX_ENCODER_Q_WAIT_TIMEOUT_MS = 2000;
    private static final int MAX_ENCODE_TIME_MS = 2000;
    private static final int MAX_VIDEO_FRAMERATE = 30;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 5000;
    private static final String TAG = "HardwareVideoEncoder";
    private static final int VIDEO_AVC_LEVEL_3_1 = 512;
    private static final int VIDEO_AVC_PROFILE_HIGH = 8;
    private static final int VIDEO_ControlQualityConstant = 0;
    private static final int VIDEO_ControlRateConstant = 2;
    private static final int VIDEO_ControlRateVariable = 1;
    private static final int VIDEO_HEVC_MAINLEVEL_31 = 256;
    private static final int VIDEO_HEVC_PROFILE_MAIN = 1;
    private static final int kMaxVuiSpsIncrease = 64;

    @VisibleForTesting
    private static boolean mockEncoderQueueFull;
    private int adjustedBitrate;
    private int alignedHeight;
    private int alignedWidth;
    private boolean automaticResizeOn;
    private final BitrateAdjuster bitrateAdjuster;
    private int bitrateMode;
    private VideoEncoder.Callback callback;

    @Nullable
    private MediaCodecWrapper codec;
    private final String codecName;
    private final VideoCodecType codecType;

    @Nullable
    private String customConfigJson;
    private boolean deliveredVideoFrame;

    @Nullable
    private VideoEncoder.EncoderStyle encoderStyle;
    private final long forcedKeyFrameNs;
    private int height;
    private int keyFrameIntervalSec;
    private long lastKeyFrameNs;
    private final MediaCodecWrapperFactory mediaCodecWrapperFactory;

    @Nullable
    private Thread outputThread;
    private final Map<String, String> params;

    @Nullable
    private Handler proxyThreadHandler;

    @Nullable
    private EglBase.Context sharedContext;
    private boolean shouldFallbackSoftware;
    private boolean shouldResetCodec;
    private boolean shouldUseBaseline;
    private final Integer surfaceColorFormat;

    @Nullable
    private EglBase textureEglBase;

    @Nullable
    private Surface textureInputSurface;
    private boolean useSurfaceMode;
    private int width;
    private final Integer yuvColorFormat;
    private final YuvFormat yuvFormat;
    private static final Object lock = new Object();
    private static final String[] H264_HW_EXCEPTION_MODELS = {"SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4", "P6-C00", "HM 2A", "XT105", "XT109", "XT1060"};
    private static final String[] INTERVAL_HW_EXCEPTION_MODELS = {"vivo X21A", C7650c.f24760a, "MI 6", "MI 8 Lite", "Redmi Note 7"};
    private int maxSupportedWidth = 32768;
    private int maxSupportedHeight = 32768;
    private int minSupportedWidth = 2;
    private int minSupportedHeight = 2;
    private int maxSupportedBitrate = 0;
    private int minSupportedBitrate = 0;
    private int widthAlignment = 16;
    private int heightAlignment = 4;
    private boolean forceAlignment = true;
    private final GlRectDrawer textureDrawer = new GlRectDrawer();
    private final VideoFrameDrawer videoFrameDrawer = new VideoFrameDrawer();
    private final BlockingDeque<EncodedImage.Builder> outputBuilders = new LinkedBlockingDeque();
    private final Queue<TimeStamps> encodeTimeStamps = new ConcurrentLinkedQueue();

    @Nullable
    private ByteBuffer configBuffer = null;
    private volatile boolean running = false;

    @Nullable
    private volatile Exception shutdownException = null;
    private Map<Long, CodecSpecificInfo> codecSpecificInfoMap = new HashMap();
    private long firstEncoderQueueFullMs = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TimeStamps {
        private final long encodecStartTimeMs;
        private final long presentationTimeStampUs;

        public TimeStamps(long j11, long j12) {
            this.encodecStartTimeMs = j11;
            this.presentationTimeStampUs = j12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum YuvFormat {
        I420 { // from class: io.agora.base.internal.video.HardwareVideoEncoder.YuvFormat.1
            @Override // io.agora.base.internal.video.HardwareVideoEncoder.YuvFormat
            public void fillBuffer(ByteBuffer byteBuffer, int i11, int i12, VideoFrame.Buffer buffer) {
                VideoFrame.I420Buffer i420 = buffer.toI420();
                int i13 = (i11 + 1) / 2;
                int i14 = i11 * i12;
                int i15 = ((i12 + 1) / 2) * i13;
                int i16 = (i15 * 2) + i14;
                if (byteBuffer.capacity() < i16) {
                    throw new IllegalArgumentException("Expected destination buffer capacity to be at least " + i16 + " was " + byteBuffer.capacity());
                }
                byteBuffer.position(0);
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                byteBuffer.position(i14);
                ByteBuffer byteBufferSlice2 = byteBuffer.slice();
                byteBuffer.position(i15 + i14);
                YuvHelper.I420Copy(i420.getDataY(), i420.getStrideY(), i420.getDataU(), i420.getStrideU(), i420.getDataV(), i420.getStrideV(), byteBufferSlice, i11, byteBufferSlice2, i13, byteBuffer.slice(), i13, i420.getWidth(), i420.getHeight());
                i420.release();
            }
        },
        NV12 { // from class: io.agora.base.internal.video.HardwareVideoEncoder.YuvFormat.2
            @Override // io.agora.base.internal.video.HardwareVideoEncoder.YuvFormat
            public void fillBuffer(ByteBuffer byteBuffer, int i11, int i12, VideoFrame.Buffer buffer) {
                YuvFormat.fillNV12Buffer(byteBuffer, i11, i12, buffer, false);
            }
        },
        NV21 { // from class: io.agora.base.internal.video.HardwareVideoEncoder.YuvFormat.3
            @Override // io.agora.base.internal.video.HardwareVideoEncoder.YuvFormat
            public void fillBuffer(ByteBuffer byteBuffer, int i11, int i12, VideoFrame.Buffer buffer) {
                YuvFormat.fillNV12Buffer(byteBuffer, i11, i12, buffer, true);
            }
        };

        public abstract void fillBuffer(ByteBuffer byteBuffer, int i11, int i12, VideoFrame.Buffer buffer);

        public static void fillNV12Buffer(ByteBuffer byteBuffer, int i11, int i12, VideoFrame.Buffer buffer, boolean z11) {
            VideoFrame.I420Buffer i420 = buffer.toI420();
            int i13 = (i11 + 1) / 2;
            int i14 = i11 * i12;
            int i15 = (((i12 + 1) / 2) * i13 * 2) + i14;
            if (byteBuffer.capacity() < i15) {
                throw new IllegalArgumentException("Expected destination buffer capacity to be at least " + i15 + " was " + byteBuffer.capacity());
            }
            byteBuffer.position(0);
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBuffer.position(i14);
            YuvHelper.I420ToNV12(i420.getDataY(), i420.getStrideY(), z11 ? i420.getDataV() : i420.getDataU(), z11 ? i420.getStrideV() : i420.getStrideU(), z11 ? i420.getDataU() : i420.getDataV(), z11 ? i420.getStrideU() : i420.getStrideV(), byteBufferSlice, i11, byteBuffer.slice(), i13 * 2, i420.getWidth(), i420.getHeight());
            i420.release();
        }

        public static YuvFormat valueOf(int i11, boolean z11) {
            if (i11 == 19) {
                return I420;
            }
            if (i11 == 21 || i11 == 2141391872 || i11 == 2141391876) {
                return z11 ? NV21 : NV12;
            }
            throw new IllegalArgumentException("Unsupported colorFormat: " + i11);
        }
    }

    private boolean parseAlignmentFromParam() {
        try {
            String str = this.params.get(KEY_AV_ENC_VIDEO_WIDTH_ALIGNMENT);
            String str2 = this.params.get(KEY_AV_ENC_VIDEO_HEIGHT_ALIGNMENT);
            String str3 = this.params.get(KEY_AV_ENC_VIDEO_FORCE_ALIGNMENT);
            if (str != null) {
                this.widthAlignment = Integer.parseInt(str);
            }
            if (str2 != null) {
                this.heightAlignment = Integer.parseInt(str2);
            }
            if (str3 != null) {
                this.forceAlignment = Boolean.parseBoolean(str3);
            }
            return (str == null || str2 == null) ? false : true;
        } catch (Exception unused) {
            Logging.m137316d(TAG, "fail to convert alignment");
            return false;
        }
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public boolean isHardwareEncoder() {
        return true;
    }

    private boolean canUseSurface(EglBase.Context context) {
        return (context == null || this.surfaceColorFormat == null) ? false : true;
    }

    private Thread createOutputThread() {
        return new Thread() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.7
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                while (HardwareVideoEncoder.this.running) {
                    HardwareVideoEncoder.this.deliverEncodedImage();
                }
            }
        };
    }

    private VideoCodecStatus encodeByteBuffer(final VideoFrame videoFrame, final VideoFrame.Buffer buffer, final int i11, final CodecSpecificInfo codecSpecificInfo) {
        if (this.proxyThreadHandler == null) {
            return VideoCodecStatus.ERROR;
        }
        if (!this.running) {
            Logging.m137317e(TAG, "encodeByteBuffer fail, encoder is not initialized!");
            return VideoCodecStatus.ERROR;
        }
        try {
            VideoCodecStatus videoCodecStatus = (VideoCodecStatus) ThreadUtils.invokeAtFrontUninterruptibly(this.proxyThreadHandler, C23470c.f86893b, new Callable<VideoCodecStatus>() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.5
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ VideoCodecStatus call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    VideoCodecStatus videoCodecStatusCall = call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return videoCodecStatusCall;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public VideoCodecStatus call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    long timestampNs = (videoFrame.getTimestampNs() + 500) / 1000;
                    try {
                        int iDequeueInputBuffer = HardwareVideoEncoder.this.codec.dequeueInputBuffer(0L);
                        if (iDequeueInputBuffer == -1) {
                            Logging.m137316d(HardwareVideoEncoder.TAG, "Dropped frame, no input buffers available");
                            VideoCodecStatus videoCodecStatus2 = VideoCodecStatus.NO_OUTPUT;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return videoCodecStatus2;
                        }
                        try {
                            HardwareVideoEncoder.this.fillInputBuffer(HardwareVideoEncoder.this.codec.getInputBuffers()[iDequeueInputBuffer], buffer);
                            TimeStamps timeStamps = new TimeStamps(SystemClock.elapsedRealtime(), timestampNs);
                            try {
                                if (codecSpecificInfo != null) {
                                    HardwareVideoEncoder.this.codecSpecificInfoMap.put(Long.valueOf(timestampNs), codecSpecificInfo);
                                }
                                HardwareVideoEncoder.this.codec.queueInputBuffer(iDequeueInputBuffer, 0, i11, timestampNs, 0);
                                HardwareVideoEncoder.this.encodeTimeStamps.add(timeStamps);
                                VideoCodecStatus videoCodecStatus3 = VideoCodecStatus.OK;
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return videoCodecStatus3;
                            } catch (RuntimeException e11) {
                                Logging.m137318e(HardwareVideoEncoder.TAG, "queueInputBuffer failed", e11);
                                HardwareVideoEncoder.this.codecSpecificInfoMap.remove(Long.valueOf(timestampNs));
                                HardwareVideoEncoder.this.encodeTimeStamps.remove(timeStamps);
                                if (HardwareVideoEncoder.this.deliveredVideoFrame) {
                                    VideoCodecStatus videoCodecStatusIsMediaCodecException = MediaCodecUtils.isMediaCodecException(e11);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return videoCodecStatusIsMediaCodecException;
                                }
                                VideoCodecStatus videoCodecStatus4 = VideoCodecStatus.FALLBACK_SOFTWARE;
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return videoCodecStatus4;
                            }
                        } catch (IllegalStateException e12) {
                            Logging.m137318e(HardwareVideoEncoder.TAG, "getInputBuffers failed", e12);
                            if (HardwareVideoEncoder.this.deliveredVideoFrame) {
                                VideoCodecStatus videoCodecStatusIsMediaCodecException2 = MediaCodecUtils.isMediaCodecException(e12);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return videoCodecStatusIsMediaCodecException2;
                            }
                            VideoCodecStatus videoCodecStatus5 = VideoCodecStatus.FALLBACK_SOFTWARE;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return videoCodecStatus5;
                        }
                    } catch (IllegalStateException e13) {
                        Logging.m137318e(HardwareVideoEncoder.TAG, "dequeueInputBuffer failed", e13);
                        if (HardwareVideoEncoder.this.deliveredVideoFrame) {
                            VideoCodecStatus videoCodecStatusIsMediaCodecException3 = MediaCodecUtils.isMediaCodecException(e13);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return videoCodecStatusIsMediaCodecException3;
                        }
                        VideoCodecStatus videoCodecStatus6 = VideoCodecStatus.FALLBACK_SOFTWARE;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return videoCodecStatus6;
                    }
                }
            });
            return videoCodecStatus != null ? videoCodecStatus : VideoCodecStatus.FALLBACK_SOFTWARE;
        } catch (Exception unused) {
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
    }

    private VideoCodecStatus encodeTextureBuffer(final VideoFrame videoFrame, final CodecSpecificInfo codecSpecificInfo) {
        if (this.proxyThreadHandler == null) {
            return VideoCodecStatus.ERROR;
        }
        if (!this.running) {
            Logging.m137317e(TAG, "encodeTextureBuffer fail, encoder is not initialized!");
            return VideoCodecStatus.ERROR;
        }
        try {
            VideoCodecStatus videoCodecStatus = (VideoCodecStatus) ThreadUtils.invokeAtFrontUninterruptibly(this.proxyThreadHandler, C23470c.f86893b, new Callable<VideoCodecStatus>() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ VideoCodecStatus call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    VideoCodecStatus videoCodecStatusCall = call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return videoCodecStatusCall;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public VideoCodecStatus call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    long timestampNs = (videoFrame.getTimestampNs() + 500) / 1000;
                    TimeStamps timeStamps = new TimeStamps(SystemClock.elapsedRealtime(), timestampNs);
                    HardwareVideoEncoder.this.encodeTimeStamps.add(timeStamps);
                    try {
                        if (codecSpecificInfo != null) {
                            HardwareVideoEncoder.this.codecSpecificInfoMap.put(Long.valueOf(timestampNs), codecSpecificInfo);
                        }
                        GLES20.glClear(16384);
                        HardwareVideoEncoder.this.videoFrameDrawer.drawFrame(new VideoFrame(videoFrame.getBuffer(), 0, videoFrame.getTimestampNs()), HardwareVideoEncoder.this.textureDrawer, null);
                        HardwareVideoEncoder.this.textureEglBase.swapBuffers(videoFrame.getTimestampNs());
                        VideoCodecStatus videoCodecStatus2 = VideoCodecStatus.OK;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return videoCodecStatus2;
                    } catch (RuntimeException e11) {
                        Logging.m137318e(HardwareVideoEncoder.TAG, "encodeTexture failed", e11);
                        HardwareVideoEncoder.this.codecSpecificInfoMap.remove(Long.valueOf(timestampNs));
                        HardwareVideoEncoder.this.encodeTimeStamps.remove(timeStamps);
                        VideoCodecStatus videoCodecStatus3 = VideoCodecStatus.ERROR;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return videoCodecStatus3;
                    }
                }
            });
            return videoCodecStatus != null ? videoCodecStatus : VideoCodecStatus.ERROR;
        } catch (Exception unused) {
            return VideoCodecStatus.ERROR;
        }
    }

    private VideoCodecStatus initEncodeInternal() {
        if (this.outputThread != null) {
            Logging.m137317e(TAG, "initEncodeInternal called while the codec is already running");
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
        if (this.proxyThreadHandler == null) {
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
        this.lastKeyFrameNs = -1L;
        this.firstEncoderQueueFullMs = -1L;
        try {
            VideoCodecStatus videoCodecStatus = (VideoCodecStatus) ThreadUtils.invokeAtFrontUninterruptibly(this.proxyThreadHandler, C23470c.f86893b, new Callable<VideoCodecStatus>() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ VideoCodecStatus call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    VideoCodecStatus videoCodecStatusCall = call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return videoCodecStatusCall;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public VideoCodecStatus call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    VideoCodecStatus videoCodecStatus2 = VideoCodecStatus.OK;
                    try {
                        HardwareVideoEncoder hardwareVideoEncoder = HardwareVideoEncoder.this;
                        hardwareVideoEncoder.codec = hardwareVideoEncoder.mediaCodecWrapperFactory.createByCodecName(HardwareVideoEncoder.this.codecName);
                    } catch (Exception unused) {
                        Logging.m137317e(HardwareVideoEncoder.TAG, "Cannot create media encoder " + HardwareVideoEncoder.this.codecName);
                        videoCodecStatus2 = VideoCodecStatus.FALLBACK_SOFTWARE;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return videoCodecStatus2;
                }
            });
            if (videoCodecStatus == null) {
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
            VideoCodecStatus videoCodecStatus2 = VideoCodecStatus.OK;
            if (videoCodecStatus != videoCodecStatus2) {
                return videoCodecStatus;
            }
            readVideoCapabilities();
            resolutionAlignmentChecker();
            int i11 = this.alignedHeight;
            int i12 = this.alignedWidth;
            if (i11 * i12 > this.maxSupportedHeight * this.maxSupportedWidth || Math.max(i12, i11) > Math.max(this.maxSupportedHeight, this.maxSupportedWidth)) {
                Logging.m137320w(TAG, "initEncode: Not supported size " + this.alignedHeight + "x" + this.alignedWidth);
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
            int i13 = this.alignedHeight;
            int i14 = this.alignedWidth;
            if (i13 * i14 < this.minSupportedHeight * this.minSupportedWidth || Math.min(i14, i13) < Math.min(this.minSupportedHeight, this.minSupportedWidth)) {
                Logging.m137320w(TAG, "initEncode: Not supported size " + this.alignedHeight + "x" + this.alignedWidth);
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
            int iIntValue = (this.useSurfaceMode ? this.surfaceColorFormat : this.yuvColorFormat).intValue();
            final MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.codecType.mimeType(), this.alignedWidth, this.alignedHeight);
            mediaFormatCreateVideoFormat.setInteger("bitrate", this.adjustedBitrate);
            mediaFormatCreateVideoFormat.setInteger(KEY_BITRATE_MODE, this.bitrateMode);
            mediaFormatCreateVideoFormat.setInteger("color-format", iIntValue);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", this.bitrateAdjuster.getCodecConfigFramerate());
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.keyFrameIntervalSec);
            VideoCodecType videoCodecType = this.codecType;
            final String str = "";
            if (videoCodecType == VideoCodecType.H264) {
                String str2 = this.params.get("profile-level-id");
                String str3 = this.params.get(VideoCodecInfo.H264_IS_HIGH_PROFILE_SUPPORTED);
                if (str2 != null) {
                    Logging.m137316d(TAG, "h264_profile:" + str2);
                }
                if (str3 != null) {
                    Logging.m137316d(TAG, "is-highprofile-supported:" + str3);
                }
                if (str2 != null && str3 != null && !str3.equals("false") && !this.shouldUseBaseline) {
                    str = str2;
                }
                if ("640c1f".equals(str)) {
                    mediaFormatCreateVideoFormat.setInteger("profile", 8);
                    mediaFormatCreateVideoFormat.setInteger("level", 512);
                } else if (VideoCodecInfo.H264_CONSTRAINED_MAIN_3_1.equals(str)) {
                    mediaFormatCreateVideoFormat.setInteger("profile", 2);
                } else if ("42e01f".equals(str)) {
                    mediaFormatCreateVideoFormat.setInteger("profile", 1);
                } else {
                    Logging.m137320w(TAG, "Unknown profile level id: " + str);
                }
            } else if (videoCodecType == VideoCodecType.H265) {
                mediaFormatCreateVideoFormat.setInteger("profile", 1);
                mediaFormatCreateVideoFormat.setInteger("level", 256);
                mediaFormatCreateVideoFormat.setInteger(KEY_BITRATE_MODE, 1);
            }
            String str4 = this.params.get(VideoCodecInfo.KEY_AV_ENC_VIDEO_HWENC_CONFIG);
            this.customConfigJson = str4;
            MediaCodecUtils.applyCustomConfig(mediaFormatCreateVideoFormat, str4);
            Logging.m137320w(TAG, "Format: " + mediaFormatCreateVideoFormat);
            try {
                VideoCodecStatus videoCodecStatus3 = (VideoCodecStatus) ThreadUtils.invokeAtFrontUninterruptibly(this.proxyThreadHandler, C23470c.f86893b, new Callable<VideoCodecStatus>() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.2
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.util.concurrent.Callable
                    public /* bridge */ /* synthetic */ VideoCodecStatus call() throws Exception {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        VideoCodecStatus videoCodecStatusCall = call();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return videoCodecStatusCall;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.util.concurrent.Callable
                    public VideoCodecStatus call() throws Exception {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            HardwareVideoEncoder.this.codec.configure(mediaFormatCreateVideoFormat, null, null, 1);
                            if (HardwareVideoEncoder.this.useSurfaceMode) {
                                if (HardwareVideoEncoder.this.sharedContext instanceof EglBase10.Context) {
                                    Logging.m137320w(HardwareVideoEncoder.TAG, "Encoders will use EglBase10");
                                    HardwareVideoEncoder hardwareVideoEncoder = HardwareVideoEncoder.this;
                                    hardwareVideoEncoder.textureEglBase = new EglBase10((EglBase10.Context) hardwareVideoEncoder.sharedContext, EglBase.CONFIG_RECORDABLE);
                                } else {
                                    Logging.m137320w(HardwareVideoEncoder.TAG, "Encoders will use EglBase14");
                                    HardwareVideoEncoder.this.textureEglBase = new EglBase14((EglBase14.Context) HardwareVideoEncoder.this.sharedContext, EglBase.CONFIG_RECORDABLE);
                                }
                                HardwareVideoEncoder hardwareVideoEncoder2 = HardwareVideoEncoder.this;
                                hardwareVideoEncoder2.textureInputSurface = hardwareVideoEncoder2.codec.createInputSurface();
                                HardwareVideoEncoder.this.textureEglBase.createSurface(HardwareVideoEncoder.this.textureInputSurface);
                                HardwareVideoEncoder.this.textureEglBase.makeCurrent();
                            }
                            HardwareVideoEncoder.this.codec.start();
                            VideoCodecStatus videoCodecStatus4 = VideoCodecStatus.OK;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return videoCodecStatus4;
                        } catch (Throwable th2) {
                            Logging.m137317e(HardwareVideoEncoder.TAG, "initEncodeInternal failed. " + th2.getMessage());
                            HardwareVideoEncoder.this.release();
                            if ((th2 instanceof RuntimeException) && !TextUtils.isEmpty(str) && MediaCodecUtils.isMediaCodecException(th2) == VideoCodecStatus.ERROR) {
                                VideoCodecStatus videoCodecStatus5 = VideoCodecStatus.FALLBACK_DEFAULT_PROFILE;
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return videoCodecStatus5;
                            }
                            VideoCodecStatus videoCodecStatus6 = VideoCodecStatus.FALLBACK_SOFTWARE;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return videoCodecStatus6;
                        }
                    }
                });
                if (videoCodecStatus3 == null) {
                    return VideoCodecStatus.FALLBACK_SOFTWARE;
                }
                if (videoCodecStatus3 != videoCodecStatus2) {
                    return videoCodecStatus3;
                }
                this.running = true;
                Thread threadCreateOutputThread = createOutputThread();
                this.outputThread = threadCreateOutputThread;
                threadCreateOutputThread.start();
                return videoCodecStatus3;
            } catch (Exception unused) {
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
        } catch (Exception unused2) {
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
    }

    public static boolean objectsEquals(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private int parseAdjustmentTypeFromParam() {
        int i11;
        try {
            String str = this.params.get(VideoCodecInfo.KEY_AV_DEC_VIDEO_BITRATE_ADJUSTMENT_TYPE);
            if (str == null || (i11 = Integer.parseInt(str)) < 0 || i11 > 3) {
                return -1;
            }
            Logging.m137316d(TAG, "parse from param, bitrate adjustment type: " + str);
            return i11;
        } catch (Exception unused) {
            Logging.m137316d(TAG, "fail to convert adjustmentType.");
            return -1;
        }
    }

    private VideoCodecStatus releaseInternal() {
        if (this.proxyThreadHandler == null) {
            return VideoCodecStatus.ERROR;
        }
        if (!this.running) {
            Logging.m137320w(TAG, "release: encoder is not running.");
            return VideoCodecStatus.NO_OUTPUT;
        }
        if (this.outputThread == null) {
            return VideoCodecStatus.NO_OUTPUT;
        }
        this.running = false;
        try {
            VideoCodecStatus videoCodecStatus = (VideoCodecStatus) ThreadUtils.invokeAtFrontUninterruptibly(this.proxyThreadHandler, 5000L, new Callable<VideoCodecStatus>() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ VideoCodecStatus call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    VideoCodecStatus videoCodecStatusCall = call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return videoCodecStatusCall;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public VideoCodecStatus call() throws Exception {
                    VideoCodecStatus videoCodecStatus2;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (HardwareVideoEncoder.lock) {
                        try {
                            try {
                                try {
                                    HardwareVideoEncoder.this.codec.stop();
                                    HardwareVideoEncoder.this.codec.release();
                                    HardwareVideoEncoder.this.textureDrawer.release();
                                    HardwareVideoEncoder.this.videoFrameDrawer.release();
                                    if (HardwareVideoEncoder.this.textureEglBase != null) {
                                        HardwareVideoEncoder.this.textureEglBase.release();
                                        HardwareVideoEncoder.this.textureEglBase = null;
                                    }
                                    if (HardwareVideoEncoder.this.textureInputSurface != null) {
                                        HardwareVideoEncoder.this.textureInputSurface.release();
                                        HardwareVideoEncoder.this.textureInputSurface = null;
                                    }
                                    HardwareVideoEncoder.this.codec = null;
                                    HardwareVideoEncoder.this.outputThread = null;
                                    HardwareVideoEncoder.this.configBuffer = null;
                                    videoCodecStatus2 = VideoCodecStatus.OK;
                                } catch (Throwable th2) {
                                    HardwareVideoEncoder.this.textureDrawer.release();
                                    HardwareVideoEncoder.this.videoFrameDrawer.release();
                                    if (HardwareVideoEncoder.this.textureEglBase != null) {
                                        HardwareVideoEncoder.this.textureEglBase.release();
                                        HardwareVideoEncoder.this.textureEglBase = null;
                                    }
                                    if (HardwareVideoEncoder.this.textureInputSurface != null) {
                                        HardwareVideoEncoder.this.textureInputSurface.release();
                                        HardwareVideoEncoder.this.textureInputSurface = null;
                                    }
                                    HardwareVideoEncoder.this.codec = null;
                                    HardwareVideoEncoder.this.outputThread = null;
                                    HardwareVideoEncoder.this.configBuffer = null;
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    throw th2;
                                }
                            } catch (Exception e11) {
                                Logging.m137318e(HardwareVideoEncoder.TAG, "Media encoder release failed", e11);
                                VideoCodecStatus videoCodecStatus3 = VideoCodecStatus.ERROR;
                                HardwareVideoEncoder.this.textureDrawer.release();
                                HardwareVideoEncoder.this.videoFrameDrawer.release();
                                if (HardwareVideoEncoder.this.textureEglBase != null) {
                                    HardwareVideoEncoder.this.textureEglBase.release();
                                    HardwareVideoEncoder.this.textureEglBase = null;
                                }
                                if (HardwareVideoEncoder.this.textureInputSurface != null) {
                                    HardwareVideoEncoder.this.textureInputSurface.release();
                                    HardwareVideoEncoder.this.textureInputSurface = null;
                                }
                                HardwareVideoEncoder.this.codec = null;
                                HardwareVideoEncoder.this.outputThread = null;
                                HardwareVideoEncoder.this.configBuffer = null;
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return videoCodecStatus3;
                            }
                        } catch (Throwable th3) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th3;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return videoCodecStatus2;
                }
            });
            return videoCodecStatus != null ? videoCodecStatus : VideoCodecStatus.ERROR;
        } catch (Exception unused) {
            return VideoCodecStatus.ERROR;
        }
    }

    private void requestKeyFrame(final long j11) {
        if (this.proxyThreadHandler == null) {
            return;
        }
        if (!this.running) {
            Logging.m137317e(TAG, "requestKeyFrame fail, encoder is not initialized!");
            return;
        }
        try {
            ThreadUtils.invokeAtFrontUninterruptibly(this.proxyThreadHandler, C23470c.f86893b, new Callable<VideoCodecStatus>() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.6
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ VideoCodecStatus call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    VideoCodecStatus videoCodecStatusCall = call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return videoCodecStatusCall;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public VideoCodecStatus call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putInt("request-sync", 0);
                        HardwareVideoEncoder.this.codec.setParameters(bundle);
                        HardwareVideoEncoder.this.lastKeyFrameNs = j11;
                        VideoCodecStatus videoCodecStatus = VideoCodecStatus.OK;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return videoCodecStatus;
                    } catch (IllegalStateException e11) {
                        Logging.m137318e(HardwareVideoEncoder.TAG, "requestKeyFrame failed", e11);
                        VideoCodecStatus videoCodecStatus2 = VideoCodecStatus.ERROR;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return videoCodecStatus2;
                    }
                }
            });
        } catch (Exception e11) {
            Logging.m137318e(TAG, "requestKeyFrame failed", e11);
        }
    }

    private void resolutionAlignmentChecker() {
        if (this.useSurfaceMode) {
            if (!this.forceAlignment) {
                return;
            } else {
                Logging.m137320w(TAG, "force resolution alignment in surface mode");
            }
        }
        int i11 = this.width;
        int i12 = this.widthAlignment;
        this.alignedWidth = (((i11 + i12) - 1) / i12) * i12;
        int i13 = this.height;
        int i14 = this.heightAlignment;
        this.alignedHeight = (((i13 + i14) - 1) / i14) * i14;
        Logging.m137319v(TAG, "resolutionAlignmentChecker, alignedWidth : " + this.alignedWidth + ", alignedHeight: " + this.alignedHeight);
    }

    @VisibleForTesting
    public static void setMockEncoderQueueFull(boolean z11) {
        mockEncoderQueueFull = z11;
    }

    private boolean shouldForceKeyFrame(long j11) {
        long j12 = this.forcedKeyFrameNs;
        return j12 > 0 && j11 > this.lastKeyFrameNs + j12;
    }

    private VideoCodecStatus updateBitrate() {
        if (!this.running) {
            Logging.m137317e(TAG, "update bitrate fail, encoder is not initialized!");
            return VideoCodecStatus.NO_OUTPUT;
        }
        this.adjustedBitrate = this.bitrateAdjuster.getAdjustedBitrateBps();
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("video-bitrate", this.adjustedBitrate);
            this.codec.setParameters(bundle);
            return VideoCodecStatus.OK;
        } catch (IllegalStateException e11) {
            Logging.m137318e(TAG, "updateBitrate failed", e11);
            return MediaCodecUtils.isMediaCodecException(e11);
        }
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus attachProxyThread() {
        if (this.proxyThreadHandler == null) {
            HandlerThread handlerThread = new HandlerThread("proxyThread-Encoder");
            handlerThread.start();
            this.proxyThreadHandler = new Handler(handlerThread.getLooper());
        }
        return VideoCodecStatus.OK;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public long createNativeVideoEncoder() {
        return 0L;
    }

    public void deliverEncodedImage() {
        MediaCodec.BufferInfo bufferInfo;
        int iDequeueOutputBuffer;
        ByteBuffer byteBufferSlice;
        int iElapsedRealtime;
        VideoCodecType videoCodecType;
        synchronized (lock) {
            if (!this.running) {
                Logging.m137317e(TAG, "deliverEncodedImage fail, encoder is not initialized!");
                return;
            }
            try {
                try {
                    bufferInfo = new MediaCodec.BufferInfo();
                    iDequeueOutputBuffer = this.codec.dequeueOutputBuffer(bufferInfo, 100000L);
                } catch (Exception e11) {
                    this.shouldFallbackSoftware = true;
                    Logging.m137318e(TAG, "deliverOutput error", e11);
                }
            } catch (IllegalStateException e12) {
                Logging.m137318e(TAG, "deliverOutput failed", e12);
                if (this.deliveredVideoFrame && MediaCodecUtils.isMediaCodecException(e12) == VideoCodecStatus.ERROR) {
                    this.shouldResetCodec = true;
                } else {
                    this.shouldFallbackSoftware = true;
                }
            }
            if (iDequeueOutputBuffer < 0) {
                return;
            }
            ByteBuffer byteBuffer = this.codec.getOutputBuffers()[iDequeueOutputBuffer];
            byteBuffer.position(bufferInfo.offset);
            byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            if ((bufferInfo.flags & 2) != 0) {
                Logging.m137316d(TAG, "Config frame generated. Offset: " + bufferInfo.offset + ". Size: " + bufferInfo.size);
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
                this.configBuffer = byteBufferAllocateDirect;
                byteBufferAllocateDirect.put(byteBuffer);
            } else {
                this.bitrateAdjuster.reportEncodedFrame(bufferInfo.size);
                if (this.adjustedBitrate != this.bitrateAdjuster.getAdjustedBitrateBps()) {
                    updateBitrate();
                }
                boolean z11 = (bufferInfo.flags & 1) != 0;
                if (z11) {
                    Logging.m137316d(TAG, "Sync frame generated");
                }
                if (z11 && ((videoCodecType = this.codecType) == VideoCodecType.H264 || videoCodecType == VideoCodecType.H265)) {
                    Logging.m137316d(TAG, "Prepending config frame of size " + this.configBuffer.capacity() + " to output buffer with offset " + bufferInfo.offset + ", size " + bufferInfo.size);
                    byteBufferSlice = ByteBuffer.allocateDirect(bufferInfo.size + this.configBuffer.capacity());
                    this.configBuffer.rewind();
                    byteBufferSlice.put(this.configBuffer);
                    byteBufferSlice.put(byteBuffer);
                    byteBufferSlice.flip();
                } else {
                    byteBufferSlice = byteBuffer.slice();
                }
                EncodedImage.FrameType frameType = z11 ? EncodedImage.FrameType.VideoFrameKey : EncodedImage.FrameType.VideoFrameDelta;
                EncodedImage.Builder builderPoll = this.outputBuilders.poll();
                builderPoll.setBuffer(byteBufferSlice).setFrameType(frameType);
                CodecSpecificInfo codecSpecificInfoRemove = this.codecSpecificInfoMap.remove(Long.valueOf(bufferInfo.presentationTimeUs));
                if (codecSpecificInfoRemove == null) {
                    codecSpecificInfoRemove = new CodecSpecificInfo();
                } else {
                    Logging.m137316d(TAG, "pass codecSpecificInfo info");
                }
                int size = this.encodeTimeStamps.size();
                TimeStamps timeStampsPoll = null;
                while (!this.encodeTimeStamps.isEmpty() && (timeStampsPoll = this.encodeTimeStamps.poll()) != null && timeStampsPoll.presentationTimeStampUs != bufferInfo.presentationTimeUs) {
                    Logging.m137316d(TAG, "HW encodeTimeStamps. cannot find: " + timeStampsPoll.presentationTimeStampUs + "  presentationTimeUs: " + bufferInfo.presentationTimeUs);
                }
                if (timeStampsPoll == null) {
                    Logging.m137317e(TAG, "HW encodeTimeStamps empty. cannot find: " + bufferInfo.presentationTimeUs);
                    iElapsedRealtime = -1;
                } else {
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - timeStampsPoll.encodecStartTimeMs);
                    if (iElapsedRealtime > 2000) {
                        Logging.m137320w(TAG, "Very high encode time: " + iElapsedRealtime + "ms.");
                        iElapsedRealtime = 2000;
                    }
                }
                this.callback.onEncodedFrame(builderPoll.createEncodedImage(), iElapsedRealtime, size, codecSpecificInfoRemove);
            }
            this.codec.releaseOutputBuffer(iDequeueOutputBuffer, false);
            this.deliveredVideoFrame = true;
        }
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus detachProxyThread() {
        Handler handler = this.proxyThreadHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.proxyThreadHandler.getLooper().quitSafely();
            this.proxyThreadHandler = null;
        }
        return VideoCodecStatus.OK;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus encode(VideoFrame videoFrame, VideoEncoder.EncodeInfo encodeInfo, CodecSpecificInfo codecSpecificInfo) {
        HardwareVideoEncoder hardwareVideoEncoder;
        if (this.codec == null || this.callback == null || this.proxyThreadHandler == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("encode uninitalized, codec: ");
            sb2.append(this.codec != null);
            sb2.append(", callback: ");
            sb2.append(this.callback);
            Logging.m137316d(TAG, sb2.toString());
            return VideoCodecStatus.UNINITIALIZED;
        }
        if (videoFrame.getBuffer() == null) {
            Logging.m137317e(TAG, "encode() - no input data");
            return VideoCodecStatus.ERR_PARAMETER;
        }
        VideoFrame.Buffer buffer = videoFrame.getBuffer();
        boolean z11 = buffer instanceof VideoFrame.TextureBuffer;
        EglBase.Context eglBaseContext = z11 ? ((VideoFrame.TextureBuffer) buffer).getEglBaseContext() : null;
        int width = videoFrame.getBuffer().getWidth();
        int height = videoFrame.getBuffer().getHeight();
        boolean z12 = z11 && canUseSurface(eglBaseContext);
        boolean zObjectsEquals = objectsEquals(this.sharedContext, eglBaseContext);
        boolean zShouldUseBaseline = VideoEncoderWrapper.shouldUseBaseline();
        if (width == this.width && height == this.height && z12 == this.useSurfaceMode && zObjectsEquals && this.shouldUseBaseline == zShouldUseBaseline && !this.shouldResetCodec) {
            hardwareVideoEncoder = this;
        } else {
            hardwareVideoEncoder = this;
            VideoCodecStatus videoCodecStatusResetCodec = hardwareVideoEncoder.resetCodec(width, height, z12, zShouldUseBaseline, eglBaseContext);
            if (videoCodecStatusResetCodec != VideoCodecStatus.OK) {
                return videoCodecStatusResetCodec;
            }
        }
        if (hardwareVideoEncoder.shouldFallbackSoftware) {
            release();
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
        if (hardwareVideoEncoder.outputBuilders.size() > 5 || mockEncoderQueueFull) {
            Logging.m137317e(TAG, "Dropped frame, encoder queue full");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (hardwareVideoEncoder.firstEncoderQueueFullMs < 0) {
                hardwareVideoEncoder.firstEncoderQueueFullMs = jCurrentTimeMillis;
            }
            if (jCurrentTimeMillis - hardwareVideoEncoder.firstEncoderQueueFullMs <= C23470c.f86893b) {
                return VideoCodecStatus.NO_OUTPUT;
            }
            Logging.m137317e(TAG, "Fallback to software, encoder queue full");
            release();
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
        hardwareVideoEncoder.firstEncoderQueueFullMs = -1L;
        EncodedImage.FrameType[] frameTypeArr = encodeInfo.frameTypes;
        int length = frameTypeArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            if (frameTypeArr[i11] == EncodedImage.FrameType.VideoFrameKey) {
                z = true;
                break;
            }
            i11++;
        }
        boolean zShouldForceKeyFrame = shouldForceKeyFrame(videoFrame.getTimestampNs());
        if (z || zShouldForceKeyFrame) {
            Logging.m137320w(TAG, "request KeyFrame: " + z + ". shouldForce KeyFrame: " + zShouldForceKeyFrame);
            requestKeyFrame(videoFrame.getTimestampNs());
        }
        int i12 = ((hardwareVideoEncoder.alignedWidth * hardwareVideoEncoder.alignedHeight) * 3) / 2;
        hardwareVideoEncoder.outputBuilders.offer(EncodedImage.builder().setCaptureTimeNs(videoFrame.getTimestampNs()).setCompleteFrame(true).setEncodedWidth(hardwareVideoEncoder.width).setEncodedHeight(hardwareVideoEncoder.height).setRotation(videoFrame.getRotation()));
        VideoCodecStatus videoCodecStatusEncodeTextureBuffer = hardwareVideoEncoder.useSurfaceMode ? encodeTextureBuffer(videoFrame, codecSpecificInfo) : encodeByteBuffer(videoFrame, buffer, i12, codecSpecificInfo);
        if (videoCodecStatusEncodeTextureBuffer != VideoCodecStatus.OK) {
            hardwareVideoEncoder.outputBuilders.pollLast();
        }
        return videoCodecStatusEncodeTextureBuffer;
    }

    public void fillInputBuffer(ByteBuffer byteBuffer, VideoFrame.Buffer buffer) {
        this.yuvFormat.fillBuffer(byteBuffer, this.alignedWidth, this.alignedHeight, buffer);
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    @Nullable
    @SuppressLint({"DefaultLocale"})
    public VideoEncoder.EncoderStyle getEncoderStyle() {
        VideoEncoder.EncoderStyle encoderStyle = this.encoderStyle;
        if (encoderStyle != null) {
            return encoderStyle;
        }
        this.encoderStyle = BitrateAdjusterHelper.getEncoderStyle(this.codecName);
        int adjustmentTypeFromParam = parseAdjustmentTypeFromParam();
        if (adjustmentTypeFromParam >= 0) {
            this.encoderStyle.bitrateAdjustment = adjustmentTypeFromParam;
        }
        Logging.m137316d(TAG, "encoderStyle: " + this.encoderStyle);
        BitrateAdjuster bitrateAdjuster = this.bitrateAdjuster;
        if (bitrateAdjuster instanceof FactorBitrateAdjuster) {
            VideoEncoder.EncoderStyle encoderStyle2 = this.encoderStyle;
            encoderStyle2.bitrateAdjustNumerator = FactorBitrateAdjuster.FACTOR_LEVEL1;
            encoderStyle2.bitrateAdjustDenominator = 1000;
        }
        return this.encoderStyle;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public String getImplementationName() {
        return "HWEncoder";
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public long getResetCoolDownTimeMs() {
        return 10000L;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoEncoder.ScalingSettings getScalingSettings() {
        if (this.automaticResizeOn) {
            VideoCodecType videoCodecType = this.codecType;
            if (videoCodecType == VideoCodecType.VP8) {
                return new VideoEncoder.ScalingSettings(29, 95);
            }
            if (videoCodecType == VideoCodecType.H264) {
                return new VideoEncoder.ScalingSettings(28, 35);
            }
            if (videoCodecType == VideoCodecType.H265) {
                return new VideoEncoder.ScalingSettings(28, 35);
            }
        }
        return VideoEncoder.ScalingSettings.OFF;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus initEncode(VideoEncoder.Settings settings, VideoEncoder.Callback callback) {
        int i11;
        if (this.running) {
            Logging.m137320w(TAG, "already initialized!");
            return VideoCodecStatus.OK;
        }
        this.callback = callback;
        this.automaticResizeOn = settings.automaticResizeOn;
        int i12 = settings.width;
        this.width = i12;
        int i13 = settings.height;
        this.height = i13;
        this.alignedWidth = i12;
        this.alignedHeight = i13;
        this.encodeTimeStamps.clear();
        int i14 = settings.rateControlMode;
        if (i14 >= 0) {
            this.bitrateMode = i14;
        } else {
            this.bitrateMode = 1;
        }
        this.useSurfaceMode = canUseSurface(this.sharedContext);
        this.shouldUseBaseline = VideoEncoderWrapper.shouldUseBaseline();
        this.shouldFallbackSoftware = false;
        this.shouldResetCodec = false;
        this.deliveredVideoFrame = false;
        int i15 = settings.startBitrate;
        if (i15 != 0 && (i11 = settings.maxFramerate) != 0) {
            this.bitrateAdjuster.setTargets(i15 * 1000, i11);
        }
        this.adjustedBitrate = this.bitrateAdjuster.getAdjustedBitrateBps();
        int i16 = settings.keyFrameInterval;
        if (i16 != 0 && settings.maxFramerate != 0) {
            this.keyFrameIntervalSec = i16;
        }
        List listAsList = Arrays.asList(INTERVAL_HW_EXCEPTION_MODELS);
        String str = Build.MODEL;
        if (listAsList.contains(str) && this.keyFrameIntervalSec >= 100) {
            Logging.m137316d(TAG, "Model: " + str + " , need to modify interval. original keyInterval: " + this.keyFrameIntervalSec);
            this.keyFrameIntervalSec = 10;
        }
        Logging.m137320w(TAG, "initEncode: " + this.width + " x " + this.height + ". @ " + settings.startBitrate + "kbps. Fps: " + settings.maxFramerate + " Use surface mode: " + this.useSurfaceMode + " keyFrameIntervalSec: " + this.keyFrameIntervalSec + " bitrateMode: " + this.bitrateMode);
        return initEncodeInternal();
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public boolean isQcomHardware() {
        Logging.m137320w(TAG, "[qualcom hardware] codecName:" + this.codecName);
        return this.codecName.startsWith("OMX.qcom") || this.codecName.startsWith("c2.qti.");
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus setChannelParameters(short s11, long j11) {
        return VideoCodecStatus.OK;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus setRateAllocation(VideoEncoder.BitrateAllocation bitrateAllocation, int i11) {
        if (i11 > 30) {
            i11 = 30;
        }
        this.bitrateAdjuster.setTargets(bitrateAllocation.getSum(), i11);
        return VideoCodecStatus.OK;
    }

    public HardwareVideoEncoder(MediaCodecWrapperFactory mediaCodecWrapperFactory, String str, VideoCodecType videoCodecType, Integer num, Integer num2, Map<String, String> map, int i11, int i12, BitrateAdjuster bitrateAdjuster, EglBase.Context context) {
        this.mediaCodecWrapperFactory = mediaCodecWrapperFactory;
        this.codecName = str;
        this.codecType = videoCodecType;
        this.surfaceColorFormat = num;
        this.yuvColorFormat = num2;
        this.yuvFormat = YuvFormat.valueOf(num2.intValue(), MediaCodecUtils.yuv420spPreferNV21(str));
        this.params = map;
        this.keyFrameIntervalSec = i11;
        this.forcedKeyFrameNs = TimeUnit.MILLISECONDS.toNanos(i12);
        this.bitrateAdjuster = bitrateAdjuster;
        this.sharedContext = context;
    }

    private void readVideoCapabilities() {
        MediaCodecInfo.CodecCapabilities codecInfo;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        boolean alignmentFromParam = parseAlignmentFromParam();
        if (alignmentFromParam) {
            Logging.m137320w(TAG, "parse from param, align size: " + this.widthAlignment + "x" + this.heightAlignment + " ");
        }
        try {
            codecInfo = this.codec.getCodecInfo(this.codecType.mimeType());
        } catch (Exception unused) {
            Logging.m137317e(TAG, "Cannot get CodecInfo " + this.codecName);
            codecInfo = null;
        }
        if (codecInfo != null && (videoCapabilities = codecInfo.getVideoCapabilities()) != null) {
            if (!alignmentFromParam) {
                this.widthAlignment = Math.max(videoCapabilities.getWidthAlignment(), 16);
                this.heightAlignment = Math.max(videoCapabilities.getHeightAlignment(), 4);
            }
            Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
            if (supportedWidths != null) {
                this.maxSupportedWidth = ((Integer) supportedWidths.getUpper()).intValue();
                this.minSupportedWidth = ((Integer) supportedWidths.getLower()).intValue();
            }
            Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
            if (supportedHeights != null) {
                this.maxSupportedHeight = ((Integer) supportedHeights.getUpper()).intValue();
                this.minSupportedHeight = ((Integer) supportedHeights.getLower()).intValue();
            }
            Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
            if (bitrateRange != null) {
                this.maxSupportedBitrate = ((Integer) bitrateRange.getUpper()).intValue();
                this.minSupportedBitrate = ((Integer) bitrateRange.getLower()).intValue();
            }
            Logging.m137320w(TAG, this.codecType.mimeType() + "  max supported size:" + this.maxSupportedWidth + "x" + this.maxSupportedHeight + " min supported size:" + this.minSupportedWidth + "x" + this.minSupportedHeight + " align size: " + this.widthAlignment + "x" + this.heightAlignment + " bitrate range: " + this.maxSupportedBitrate + " -> " + this.minSupportedBitrate);
            if (Build.VERSION.SDK_INT >= 23) {
                Logging.m137320w(TAG, "max supported instance: " + codecInfo.getMaxSupportedInstances());
            }
        }
    }

    private VideoCodecStatus resetCodec(int i11, int i12, boolean z11, boolean z12, EglBase.Context context) {
        VideoCodecStatus videoCodecStatusReleaseInternal = releaseInternal();
        if (videoCodecStatusReleaseInternal != VideoCodecStatus.OK) {
            return videoCodecStatusReleaseInternal;
        }
        this.width = i11;
        this.height = i12;
        this.sharedContext = context;
        this.useSurfaceMode = z11;
        this.shouldUseBaseline = z12;
        if (context != null) {
            Logging.m137316d(TAG, "resetCodec. contains shared EglBase.Context. Encoders will use texture mode.");
        } else {
            Logging.m137320w(TAG, "resetCodec. No shared EglBase.Context. Encoders will not use texture mode.");
        }
        return initEncodeInternal();
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus release() {
        VideoCodecStatus videoCodecStatusReleaseInternal = releaseInternal();
        if (videoCodecStatusReleaseInternal != VideoCodecStatus.OK) {
            return videoCodecStatusReleaseInternal;
        }
        this.outputBuilders.clear();
        this.encodeTimeStamps.clear();
        this.codecSpecificInfoMap.clear();
        this.shouldFallbackSoftware = false;
        this.shouldResetCodec = false;
        this.deliveredVideoFrame = false;
        Logging.m137320w(TAG, "Release Media encoder done");
        return videoCodecStatusReleaseInternal;
    }
}
