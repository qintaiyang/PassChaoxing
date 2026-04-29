package com.ksyun.media.streamer.kit;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.TextureView;
import com.ksyun.media.streamer.capture.AudioCapture;
import com.ksyun.media.streamer.capture.AudioPlayerCapture;
import com.ksyun.media.streamer.capture.CameraCapture;
import com.ksyun.media.streamer.capture.ImageCapture;
import com.ksyun.media.streamer.capture.WaterMarkCapture;
import com.ksyun.media.streamer.encoder.AVCodecAudioEncoder;
import com.ksyun.media.streamer.encoder.AudioEncoderMgt;
import com.ksyun.media.streamer.encoder.Encoder;
import com.ksyun.media.streamer.encoder.MediaCodecAudioEncoder;
import com.ksyun.media.streamer.encoder.VideoEncoderMgt;
import com.ksyun.media.streamer.filter.audio.AudioAPMFilterMgt;
import com.ksyun.media.streamer.filter.audio.AudioFilterMgt;
import com.ksyun.media.streamer.filter.audio.AudioMixer;
import com.ksyun.media.streamer.filter.audio.AudioPreview;
import com.ksyun.media.streamer.filter.audio.AudioResampleFilter;
import com.ksyun.media.streamer.filter.imgtex.ImgTexFilterMgt;
import com.ksyun.media.streamer.filter.imgtex.ImgTexMixer;
import com.ksyun.media.streamer.filter.imgtex.ImgTexPreview;
import com.ksyun.media.streamer.filter.imgtex.ImgTexScaleFilter;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioCodecFormat;
import com.ksyun.media.streamer.framework.VideoCodecFormat;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.ksyun.media.streamer.publisher.FilePublisher;
import com.ksyun.media.streamer.publisher.Publisher;
import com.ksyun.media.streamer.publisher.PublisherMgt;
import com.ksyun.media.streamer.publisher.RtmpPublisher;
import com.ksyun.media.streamer.util.BitmapLoader;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYStreamer {
    private static final boolean DEBUG = false;
    private static final int DEFAULT_PREVIEW_HEIGHT = 1280;
    private static final int DEFAULT_PREVIEW_WIDTH = 720;
    private static final String TAG = "KSYStreamer";
    protected AudioAPMFilterMgt mAudioAPMFilterMgt;
    protected AudioCapture mAudioCapture;
    protected AudioEncoderMgt mAudioEncoderMgt;
    protected AudioFilterMgt mAudioFilterMgt;
    protected AudioMixer mAudioMixer;
    protected AudioPlayerCapture mAudioPlayerCapture;
    protected AudioPreview mAudioPreview;
    protected AudioResampleFilter mAudioResampleFilter;
    protected AtomicInteger mAudioUsingCount;
    protected CameraCapture mCameraCapture;
    protected Context mContext;
    protected FilePublisher mFilePublisher;
    protected GLRender mGLRender;
    private C28400a mHeadSetReceiver;
    protected ImageCapture mImageCapture;
    protected ImgTexFilterMgt mImgTexFilterMgt;
    protected ImgTexMixer mImgTexMixer;
    protected ImgTexPreview mImgTexPreview;
    protected ImgTexMixer mImgTexPreviewMixer;
    protected ImgTexScaleFilter mImgTexScaleFilter;
    private Handler mMainHandler;
    private OnErrorListener mOnErrorListener;
    private OnInfoListener mOnInfoListener;
    protected PublisherMgt mPublisherMgt;
    protected String mRecordUri;
    protected RtmpPublisher mRtmpPublisher;
    protected String mUri;
    protected VideoEncoderMgt mVideoEncoderMgt;
    protected WaterMarkCapture mWaterMarkCapture;
    protected int mAudioCaptureType = 1;
    protected int mIdxCamera = 0;
    protected int mIdxWmLogo = 1;
    protected int mIdxWmTime = 2;
    protected int mIdxAudioMic = 0;
    protected int mIdxAudioBgm = 1;
    protected int mScreenRenderWidth = 0;
    protected int mScreenRenderHeight = 0;
    protected int mPreviewResolution = 0;
    protected int mPreviewWidth = 0;
    protected int mPreviewHeight = 0;
    protected float mPreviewFps = 0.0f;
    protected int mTargetResolution = 0;
    protected int mTargetWidth = 0;
    protected int mTargetHeight = 0;
    protected float mTargetFps = 0.0f;
    protected float mIFrameInterval = 3.0f;
    protected int mVideoCodecId = 1;
    protected int mEncodeScene = 1;
    protected int mEncodeProfile = 3;
    protected int mRotateDegrees = 0;
    protected int mMaxVideoBitrate = 800000;
    protected int mInitVideoBitrate = 600000;
    protected int mMinVideoBitrate = 200000;
    protected boolean mAutoAdjustVideoBitrate = true;
    protected int mBwEstStrategy = 0;
    protected int mAudioBitrate = 48000;
    protected int mAudioSampleRate = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
    protected int mAudioChannels = 1;
    protected int mAudioProfile = 4;
    protected boolean mFrontCameraMirror = false;
    private boolean mEnableStreamStatModule = true;
    protected int mCameraFacing = 1;
    protected boolean mIsRecording = false;
    protected volatile boolean mIsFileRecording = false;
    protected boolean mIsCaptureStarted = false;
    protected boolean mIsAudioOnly = false;
    protected boolean mIsAudioPreviewing = false;
    protected boolean mIsEnableAudioPreview = false;
    protected boolean mDelayedStartCameraPreview = false;
    protected boolean mDelayedStartStreaming = false;
    protected boolean mDelayedStartRecording = false;
    protected boolean mEnableDebugLog = false;
    protected boolean mEnableAudioMix = false;
    protected boolean mEnableRepeatLastFrame = true;
    protected boolean mUseDummyAudioCapture = false;
    protected boolean mEnableAudioLowDelay = false;
    protected boolean mAutoRestart = false;
    protected int mAutoRestartInterval = 3000;
    protected boolean mHeadSetPluged = false;
    protected boolean mBluetoothPluged = false;
    private final Object mReleaseObject = new Object();
    private GLRender.OnSizeChangedListener mPreviewSizeChangedListener = new GLRender.OnSizeChangedListener() { // from class: com.ksyun.media.streamer.kit.KSYStreamer.7
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnSizeChangedListener
        public void onSizeChanged(int i11, int i12) {
            KSYStreamer kSYStreamer = KSYStreamer.this;
            boolean z11 = (kSYStreamer.mScreenRenderWidth == 0 || kSYStreamer.mScreenRenderHeight == 0) ? false : true;
            kSYStreamer.mScreenRenderWidth = i11;
            kSYStreamer.mScreenRenderHeight = i12;
            kSYStreamer.mWaterMarkCapture.setPreviewSize(i11, i12);
            KSYStreamer.this.setPreviewParams();
            KSYStreamer kSYStreamer2 = KSYStreamer.this;
            if (kSYStreamer2.mDelayedStartCameraPreview) {
                kSYStreamer2.mCameraCapture.start(kSYStreamer2.mCameraFacing);
                KSYStreamer.this.mDelayedStartCameraPreview = false;
            }
            KSYStreamer kSYStreamer3 = KSYStreamer.this;
            if (kSYStreamer3.mDelayedStartStreaming) {
                kSYStreamer3.startStream();
                KSYStreamer.this.mDelayedStartStreaming = false;
            }
            KSYStreamer kSYStreamer4 = KSYStreamer.this;
            if (kSYStreamer4.mDelayedStartRecording) {
                kSYStreamer4.startRecord(kSYStreamer4.mRecordUri);
                KSYStreamer.this.mDelayedStartRecording = false;
            }
            if (!z11 || KSYStreamer.this.mMainHandler == null) {
                return;
            }
            KSYStreamer.this.mMainHandler.post(new Runnable() { // from class: com.ksyun.media.streamer.kit.KSYStreamer.7.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (KSYStreamer.this.mOnInfoListener != null) {
                        OnInfoListener onInfoListener = KSYStreamer.this.mOnInfoListener;
                        KSYStreamer kSYStreamer5 = KSYStreamer.this;
                        onInfoListener.onInfo(2000, kSYStreamer5.mScreenRenderWidth, kSYStreamer5.mScreenRenderHeight);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnErrorListener {
        void onError(int i11, int i12, int i13);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnInfoListener {
        void onInfo(int i11, int i12, int i13);
    }

    private int align(int i11, int i12) {
        return (((i11 + i12) - 1) / i12) * i12;
    }

    private boolean isValidEncodeMethod(int i11) {
        return i11 == 3 || i11 == 1 || i11 == 2;
    }

    public void requestScreenShot(GLRender.ScreenShotListener screenShotListener) {
        this.mImgTexMixer.requestScreenShot(screenShotListener);
    }

    public void setAudioChannels(int i11) {
        if (i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("the AudioChannels must be mono or stereo");
        }
        this.mAudioChannels = i11;
    }

    public void setCameraCaptureResolution(int i11, int i12) {
        if (i11 <= 0 || i12 <= 0) {
            throw new IllegalArgumentException("Invalid resolution");
        }
        this.mCameraCapture.setPreviewSize(i11, i12);
    }

    public void setDisplayPreview(GLSurfaceView gLSurfaceView) {
        this.mImgTexPreview.setDisplayPreview(gLSurfaceView);
        this.mImgTexPreview.getGLRender().addListener(this.mPreviewSizeChangedListener);
    }

    public void setIFrameInterval(float f11) {
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("the IFrameInterval must > 0");
        }
        this.mIFrameInterval = f11;
    }

    public void setPreviewFps(float f11) {
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("the fps must > 0");
        }
        this.mPreviewFps = f11;
        if (this.mTargetFps == 0.0f) {
            this.mTargetFps = f11;
        }
    }

    public void setPreviewResolution(int i11, int i12) {
        if (i11 < 0 || i12 < 0 || (i11 == 0 && i12 == 0)) {
            throw new IllegalArgumentException("Invalid resolution");
        }
        this.mPreviewWidth = i11;
        this.mPreviewHeight = i12;
        if (this.mScreenRenderWidth == 0 || this.mScreenRenderHeight == 0) {
            return;
        }
        calResolution();
        this.mImgTexScaleFilter.setTargetSize(this.mPreviewWidth, this.mPreviewHeight);
        this.mImgTexPreviewMixer.setTargetSize(this.mPreviewWidth, this.mPreviewHeight);
    }

    public void setTargetFps(float f11) {
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("the fps must > 0");
        }
        this.mTargetFps = f11;
        if (this.mPreviewFps == 0.0f) {
            this.mPreviewFps = f11;
        }
    }

    public void setTargetResolution(int i11, int i12) {
        if (i11 < 0 || i12 < 0 || (i11 == 0 && i12 == 0)) {
            throw new IllegalArgumentException("Invalid resolution");
        }
        this.mTargetWidth = i11;
        this.mTargetHeight = i12;
        if (this.mScreenRenderWidth == 0 || this.mScreenRenderHeight == 0) {
            return;
        }
        calResolution();
        this.mImgTexMixer.setTargetSize(this.mTargetWidth, this.mTargetHeight);
        this.mVideoEncoderMgt.setImgBufTargetSize(this.mTargetWidth, this.mTargetHeight);
    }

    public void setVideoBitrate(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("the VideoBitrate must > 0");
        }
        this.mInitVideoBitrate = i11;
        this.mMaxVideoBitrate = i11;
        this.mMinVideoBitrate = i11;
        this.mAutoAdjustVideoBitrate = false;
    }

    public void setVideoCodecId(int i11) {
        if (i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("input video codecid error");
        }
        this.mVideoCodecId = i11;
    }

    public void setVideoKBitrate(int i11) {
        setVideoBitrate(i11 * 1000);
    }

    public void showWaterMarkLogo(String str, float f11, float f12, float f13, float f14, float f15) {
        float fMin = Math.min(Math.max(0.0f, f15), 1.0f);
        this.mImgTexMixer.setRenderRect(this.mIdxWmLogo, f11, f12, f13, f14, fMin);
        this.mImgTexPreviewMixer.setRenderRect(this.mIdxWmLogo, f11, f12, f13, f14, fMin);
        this.mVideoEncoderMgt.getImgBufMixer().setRenderRect(1, f11, f12, f13, f14, fMin);
        this.mWaterMarkCapture.showLogo(this.mContext, str, f13, f14);
    }

    public void showWaterMarkTime(float f11, float f12, float f13, int i11, float f14) {
        float fMin = Math.min(Math.max(0.0f, f14), 1.0f);
        this.mImgTexMixer.setRenderRect(this.mIdxWmTime, f11, f12, f13, 0.0f, fMin);
        this.mImgTexPreviewMixer.setRenderRect(this.mIdxWmTime, f11, f12, f13, 0.0f, fMin);
        this.mVideoEncoderMgt.getImgBufMixer().setRenderRect(2, f11, f12, f13, 0.0f, fMin);
        this.mWaterMarkCapture.showTime(i11, "yyyy-MM-dd HH:mm:ss", f13, 0.0f);
    }

    public void startCameraPreview() {
        startCameraPreview(this.mCameraFacing);
    }

    public void startImageCapture(String str) {
        startImageCapture(BitmapLoader.loadBitmap(this.mContext, str), true);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.kit.KSYStreamer$a */
    public class C28400a extends BroadcastReceiver {
        private C28400a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            boolean z11 = true;
            if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                Log.d(KSYStreamer.TAG, "bluetooth state:" + intExtra);
                if (intExtra == 2) {
                    Log.d(KSYStreamer.TAG, "bluetooth Headset is plugged");
                    KSYStreamer.this.mBluetoothPluged = true;
                } else if (intExtra == 0) {
                    Log.d(KSYStreamer.TAG, "bluetooth Headset is unplugged");
                    KSYStreamer.this.mBluetoothPluged = false;
                }
            } else if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 10);
                if (intExtra2 == 12) {
                    Log.d(KSYStreamer.TAG, "bluetooth Headset is plugged");
                    KSYStreamer.this.mBluetoothPluged = true;
                } else if (intExtra2 == 10) {
                    Log.d(KSYStreamer.TAG, "bluetooth Headset is unplugged");
                    KSYStreamer.this.mBluetoothPluged = false;
                }
            } else if (action.equals("android.intent.action.HEADSET_PLUG")) {
                int intExtra3 = intent.getIntExtra("state", -1);
                if (intExtra3 != 0) {
                    if (intExtra3 != 1) {
                        Log.d(KSYStreamer.TAG, "I have no idea what the headset state is");
                    } else {
                        Log.d(KSYStreamer.TAG, "Headset is plugged");
                        KSYStreamer.this.mHeadSetPluged = true;
                    }
                } else {
                    Log.d(KSYStreamer.TAG, "Headset is unplugged");
                    KSYStreamer.this.mHeadSetPluged = false;
                }
            } else if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED") && intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 10) == 10) {
                Log.d(KSYStreamer.TAG, "bluetooth Headset is unplugged");
                KSYStreamer.this.mBluetoothPluged = false;
            }
            KSYStreamer kSYStreamer = KSYStreamer.this;
            if (kSYStreamer.mIsEnableAudioPreview) {
                if (!kSYStreamer.mHeadSetPluged && !kSYStreamer.mBluetoothPluged && !kSYStreamer.mAudioCapture.getEnableLatencyTest()) {
                    z11 = false;
                }
                kSYStreamer.setEnableAudioPreviewInternal(z11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void autoRestart() {
        if (!this.mAutoRestart || this.mMainHandler == null) {
            return;
        }
        stopStream();
        this.mMainHandler.postDelayed(new Runnable() { // from class: com.ksyun.media.streamer.kit.KSYStreamer.8
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                synchronized (KSYStreamer.this.mReleaseObject) {
                    try {
                        if (KSYStreamer.this.mMainHandler != null) {
                            KSYStreamer.this.startStream();
                        }
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, this.mAutoRestartInterval);
    }

    private void calResolution() {
        int i11;
        if (this.mPreviewWidth == 0 && this.mPreviewHeight == 0) {
            int shortEdgeLength = getShortEdgeLength(this.mPreviewResolution);
            if (this.mScreenRenderWidth > this.mScreenRenderHeight) {
                this.mPreviewHeight = shortEdgeLength;
            } else {
                this.mPreviewWidth = shortEdgeLength;
            }
        }
        if (this.mTargetWidth == 0 && this.mTargetHeight == 0) {
            int shortEdgeLength2 = getShortEdgeLength(this.mTargetResolution);
            if (this.mScreenRenderWidth > this.mScreenRenderHeight) {
                this.mTargetHeight = shortEdgeLength2;
            } else {
                this.mTargetWidth = shortEdgeLength2;
            }
        }
        int i12 = this.mScreenRenderWidth;
        if (i12 != 0 && (i11 = this.mScreenRenderHeight) != 0) {
            int i13 = this.mPreviewWidth;
            if (i13 == 0) {
                this.mPreviewWidth = (this.mPreviewHeight * i12) / i11;
            } else if (this.mPreviewHeight == 0) {
                this.mPreviewHeight = (i13 * i11) / i12;
            }
            int i14 = this.mTargetWidth;
            if (i14 == 0) {
                this.mTargetWidth = (this.mTargetHeight * i12) / i11;
            } else if (this.mTargetHeight == 0) {
                this.mTargetHeight = (i14 * i11) / i12;
            }
        }
        this.mPreviewWidth = align(this.mPreviewWidth, 8);
        this.mPreviewHeight = align(this.mPreviewHeight, 8);
        this.mTargetWidth = align(this.mTargetWidth, 8);
        this.mTargetHeight = align(this.mTargetHeight, 8);
    }

    private int getShortEdgeLength(int i11) {
        if (i11 == 0) {
            return 360;
        }
        if (i11 == 1) {
            return 480;
        }
        if (i11 != 2) {
            return i11 != 4 ? 720 : 1080;
        }
        return 540;
    }

    public static String getVersion() {
        return StatsConstant.SDK_VERSION_VALUE;
    }

    private void registerHeadsetPlugReceiver() {
        if (this.mHeadSetReceiver != null || this.mContext == null) {
            return;
        }
        this.mHeadSetReceiver = new C28400a();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        this.mContext.registerReceiver(this.mHeadSetReceiver, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnableAudioPreviewInternal(boolean z11) {
        if (z11 == this.mIsAudioPreviewing) {
            return;
        }
        if (z11 && !this.mHeadSetPluged && !this.mBluetoothPluged && !this.mAudioCapture.getEnableLatencyTest()) {
            Log.w(TAG, "please connect the earphone");
            return;
        }
        this.mIsAudioPreviewing = z11;
        if (!z11) {
            this.mAudioPreview.stop();
            stopAudioCapture();
        } else {
            setAudioParams();
            startAudioCapture();
            this.mAudioPreview.start();
        }
    }

    private void unregisterHeadsetPlugReceiver() {
        C28400a c28400a = this.mHeadSetReceiver;
        if (c28400a != null) {
            this.mContext.unregisterReceiver(c28400a);
        }
    }

    public void enableDebugLog(boolean z11) {
        this.mEnableDebugLog = z11;
        StatsLogReport.getInstance().setEnableDebugLog(this.mEnableDebugLog);
    }

    public int getAudioBitrate() {
        return this.mAudioBitrate;
    }

    public AudioCapture getAudioCapture() {
        return this.mAudioCapture;
    }

    public int getAudioChannels() {
        return this.mAudioChannels;
    }

    public int getAudioEncodeMethod() {
        return this.mAudioEncoderMgt.getEncodeMethod();
    }

    public int getAudioEncodeProfile() {
        return this.mAudioProfile;
    }

    public AudioEncoderMgt getAudioEncoderMgt() {
        return this.mAudioEncoderMgt;
    }

    public AudioFilterMgt getAudioFilterMgt() {
        return this.mAudioFilterMgt;
    }

    public AudioMixer getAudioMixer() {
        return this.mAudioMixer;
    }

    public AudioPlayerCapture getAudioPlayerCapture() {
        return this.mAudioPlayerCapture;
    }

    public int getAudioSampleRate() {
        return this.mAudioSampleRate;
    }

    public AudioFilterMgt getBGMAudioFilterMgt() {
        return this.mAudioPlayerCapture.getAudioFilterMgt();
    }

    public int getBwEstStrategy() {
        return this.mBwEstStrategy;
    }

    public CameraCapture getCameraCapture() {
        return this.mCameraCapture;
    }

    public int getCameraFacing() {
        return this.mCameraFacing;
    }

    public int getConnectTime() {
        return this.mRtmpPublisher.getConnectTime();
    }

    public float getCurrentPreviewFps() {
        return this.mCameraCapture.getCurrentPreviewFps();
    }

    public int getCurrentUploadKBitrate() {
        return this.mRtmpPublisher.getCurrentUploadKBitrate();
    }

    public int getDnsParseTime() {
        return this.mRtmpPublisher.getDnsParseTime();
    }

    public int getDroppedFrameCount() {
        return this.mVideoEncoderMgt.getEncoder().getFrameDropped() + this.mRtmpPublisher.getDroppedVideoFrames();
    }

    public boolean getEnableAudioLowDelay() {
        return this.mEnableAudioLowDelay;
    }

    public boolean getEnableAutoRestart() {
        return this.mAutoRestart;
    }

    public boolean getEnableRepeatLastFrame() {
        return this.mEnableRepeatLastFrame;
    }

    public long getEncodedFrames() {
        return this.mVideoEncoderMgt.getEncoder().getFrameEncoded();
    }

    public FilePublisher getFilePublisher() {
        return this.mFilePublisher;
    }

    public GLRender getGLRender() {
        return this.mGLRender;
    }

    public float getIFrameInterval() {
        return this.mIFrameInterval;
    }

    public ImgTexFilterMgt getImgTexFilterMgt() {
        return this.mImgTexFilterMgt;
    }

    public ImgTexMixer getImgTexMixer() {
        return this.mImgTexMixer;
    }

    public ImgTexMixer getImgTexPreviewMixer() {
        return this.mImgTexPreviewMixer;
    }

    public int getInitVideoBitrate() {
        return this.mInitVideoBitrate;
    }

    public int getMaxVideoBitrate() {
        return this.mMaxVideoBitrate;
    }

    public int getMinVideoBitrate() {
        return this.mMinVideoBitrate;
    }

    public OnErrorListener getOnErrorListener() {
        return this.mOnErrorListener;
    }

    public OnInfoListener getOnInfoListener() {
        return this.mOnInfoListener;
    }

    public float getPreviewFps() {
        return this.mPreviewFps;
    }

    public int getPreviewHeight() {
        return this.mPreviewHeight;
    }

    public int getPreviewWidth() {
        return this.mPreviewWidth;
    }

    public int getRotateDegrees() {
        return this.mRotateDegrees;
    }

    public String getRtmpHostIP() {
        return this.mRtmpPublisher.getHostIp();
    }

    public RtmpPublisher getRtmpPublisher() {
        return this.mRtmpPublisher;
    }

    public float getTargetFps() {
        return this.mTargetFps;
    }

    public int getTargetHeight() {
        return this.mTargetHeight;
    }

    public int getTargetWidth() {
        return this.mTargetWidth;
    }

    public int getUploadedKBytes() {
        return this.mRtmpPublisher.getUploadedKBytes();
    }

    public String getUrl() {
        return this.mUri;
    }

    public int getVideoCodecId() {
        return this.mVideoCodecId;
    }

    public int getVideoEncodeMethod() {
        return this.mVideoEncoderMgt.getEncodeMethod();
    }

    public int getVideoEncodeProfile() {
        return this.mEncodeProfile;
    }

    public int getVideoEncodeScene() {
        return this.mEncodeScene;
    }

    public VideoEncoderMgt getVideoEncoderMgt() {
        return this.mVideoEncoderMgt;
    }

    public float getVoiceVolume() {
        return this.mAudioCapture.getVolume();
    }

    public void hideWaterMarkLogo() {
        this.mWaterMarkCapture.hideLogo();
    }

    public void hideWaterMarkTime() {
        this.mWaterMarkCapture.hideTime();
    }

    public void initModules() {
        GLRender gLRender = new GLRender();
        this.mGLRender = gLRender;
        this.mWaterMarkCapture = new WaterMarkCapture(gLRender);
        this.mImageCapture = new ImageCapture(this.mGLRender);
        this.mCameraCapture = new CameraCapture(this.mContext, this.mGLRender);
        this.mImgTexScaleFilter = new ImgTexScaleFilter(this.mGLRender);
        this.mImgTexFilterMgt = new ImgTexFilterMgt(this.mContext);
        ImgTexMixer imgTexMixer = new ImgTexMixer(this.mGLRender);
        this.mImgTexMixer = imgTexMixer;
        imgTexMixer.setScalingMode(this.mIdxCamera, 2);
        ImgTexMixer imgTexMixer2 = new ImgTexMixer(this.mGLRender);
        this.mImgTexPreviewMixer = imgTexMixer2;
        imgTexMixer2.setScalingMode(this.mIdxCamera, 2);
        this.mImgTexPreview = new ImgTexPreview();
        this.mCameraCapture.mImgTexSrcPin.connect(this.mImgTexScaleFilter.getSinkPin());
        this.mImgTexScaleFilter.getSrcPin().connect(this.mImgTexFilterMgt.getSinkPin());
        this.mImgTexFilterMgt.getSrcPin().connect(this.mImgTexMixer.getSinkPin(this.mIdxCamera));
        this.mWaterMarkCapture.mLogoTexSrcPin.connect(this.mImgTexMixer.getSinkPin(this.mIdxWmLogo));
        this.mWaterMarkCapture.mTimeTexSrcPin.connect(this.mImgTexMixer.getSinkPin(this.mIdxWmTime));
        this.mImgTexFilterMgt.getSrcPin().connect(this.mImgTexPreviewMixer.getSinkPin(this.mIdxCamera));
        this.mWaterMarkCapture.mLogoTexSrcPin.connect(this.mImgTexPreviewMixer.getSinkPin(this.mIdxWmLogo));
        this.mWaterMarkCapture.mTimeTexSrcPin.connect(this.mImgTexPreviewMixer.getSinkPin(this.mIdxWmTime));
        this.mImgTexPreviewMixer.getSrcPin().connect(this.mImgTexPreview.getSinkPin());
        this.mAudioPlayerCapture = new AudioPlayerCapture(this.mContext);
        AudioCapture audioCapture = new AudioCapture(this.mContext);
        this.mAudioCapture = audioCapture;
        audioCapture.setAudioCaptureType(this.mAudioCaptureType);
        this.mAudioFilterMgt = new AudioFilterMgt();
        this.mAudioPreview = new AudioPreview(this.mContext);
        this.mAudioResampleFilter = new AudioResampleFilter();
        this.mAudioMixer = new AudioMixer();
        this.mAudioAPMFilterMgt = new AudioAPMFilterMgt();
        this.mAudioCapture.getSrcPin().connect(this.mAudioFilterMgt.getSinkPin());
        this.mAudioFilterMgt.getSrcPin().connect(this.mAudioPreview.getSinkPin());
        this.mAudioPreview.getSrcPin().connect(this.mAudioResampleFilter.getSinkPin());
        this.mAudioResampleFilter.getSrcPin().connect(this.mAudioMixer.getSinkPin(this.mIdxAudioMic));
        if (this.mEnableAudioMix) {
            this.mAudioPlayerCapture.getSrcPin().connect(this.mAudioMixer.getSinkPin(this.mIdxAudioBgm));
        }
        this.mVideoEncoderMgt = new VideoEncoderMgt(this.mGLRender);
        this.mAudioEncoderMgt = new AudioEncoderMgt();
        this.mWaterMarkCapture.mLogoBufSrcPin.connect(this.mVideoEncoderMgt.getImgBufMixer().getSinkPin(this.mIdxWmLogo));
        this.mWaterMarkCapture.mTimeBufSrcPin.connect(this.mVideoEncoderMgt.getImgBufMixer().getSinkPin(this.mIdxWmTime));
        this.mImgTexMixer.getSrcPin().connect(this.mVideoEncoderMgt.getImgTexSinkPin());
        this.mCameraCapture.mImgBufSrcPin.connect(this.mVideoEncoderMgt.getImgBufSinkPin());
        this.mAudioMixer.getSrcPin().connect(this.mAudioEncoderMgt.getSinkPin());
        this.mRtmpPublisher = new RtmpPublisher();
        FilePublisher filePublisher = new FilePublisher();
        this.mFilePublisher = filePublisher;
        filePublisher.setAutoWork(true);
        this.mPublisherMgt = new PublisherMgt();
        this.mAudioEncoderMgt.getSrcPin().connect(this.mPublisherMgt.getAudioSink());
        this.mVideoEncoderMgt.getSrcPin().connect(this.mPublisherMgt.getVideoSink());
        this.mPublisherMgt.addPublisher(this.mRtmpPublisher);
        this.mGLRender.addListener(new GLRender.OnReadyListener() { // from class: com.ksyun.media.streamer.kit.KSYStreamer.1
            @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReadyListener
            public void onReady() {
                KSYStreamer kSYStreamer = KSYStreamer.this;
                kSYStreamer.mImgTexPreview.setEGL10Context(kSYStreamer.mGLRender.getEGL10Context());
            }
        });
        this.mAudioCapture.setAudioCaptureListener(new AudioCapture.OnAudioCaptureListener() { // from class: com.ksyun.media.streamer.kit.KSYStreamer.2
            @Override // com.ksyun.media.streamer.capture.AudioCapture.OnAudioCaptureListener
            public void onError(int i11) {
                Log.e(KSYStreamer.TAG, "AudioCapture error: " + i11);
                int i12 = i11 != -2003 ? -2005 : -2003;
                if (KSYStreamer.this.mOnErrorListener != null) {
                    KSYStreamer.this.mOnErrorListener.onError(i12, 0, 0);
                }
            }

            @Override // com.ksyun.media.streamer.capture.AudioCapture.OnAudioCaptureListener
            public void onStatusChanged(int i11) {
            }
        });
        this.mCameraCapture.setOnCameraCaptureListener(new CameraCapture.OnCameraCaptureListener() { // from class: com.ksyun.media.streamer.kit.KSYStreamer.3
            @Override // com.ksyun.media.streamer.capture.CameraCapture.OnCameraCaptureListener
            public void onError(int i11) {
                Log.e(KSYStreamer.TAG, "CameraCapture error: " + i11);
                int i12 = -2007;
                if (i11 != -2007) {
                    i12 = -2006;
                    if (i11 != -2006) {
                        i12 = -2002;
                        if (i11 != -2002) {
                            i12 = -2001;
                        }
                    }
                }
                if (KSYStreamer.this.mOnErrorListener != null) {
                    KSYStreamer.this.mOnErrorListener.onError(i12, 0, 0);
                }
            }

            @Override // com.ksyun.media.streamer.capture.CameraCapture.OnCameraCaptureListener
            public void onFacingChanged(int i11) {
                KSYStreamer kSYStreamer = KSYStreamer.this;
                kSYStreamer.mCameraFacing = i11;
                kSYStreamer.updateFrontMirror();
                if (KSYStreamer.this.mOnInfoListener != null) {
                    KSYStreamer.this.mOnInfoListener.onInfo(1002, i11, 0);
                }
            }

            @Override // com.ksyun.media.streamer.capture.CameraCapture.OnCameraCaptureListener
            public void onStarted() {
                Log.d(KSYStreamer.TAG, "CameraCapture ready");
                if (KSYStreamer.this.mOnInfoListener != null) {
                    KSYStreamer.this.mOnInfoListener.onInfo(1000, 0, 0);
                }
            }
        });
        Encoder.EncoderListener encoderListener = new Encoder.EncoderListener() { // from class: com.ksyun.media.streamer.kit.KSYStreamer.4
            @Override // com.ksyun.media.streamer.encoder.Encoder.EncoderListener
            public void onError(Encoder encoder, int i11) {
                if (i11 != 0) {
                    KSYStreamer.this.stopStream();
                }
                boolean z11 = ((encoder instanceof MediaCodecAudioEncoder) || (encoder instanceof AVCodecAudioEncoder)) ? false : true;
                int i12 = i11 != -1002 ? z11 ? -1003 : StreamerConstants.KSY_STREAMER_AUDIO_ENCODER_ERROR_UNKNOWN : z11 ? -1004 : -1008;
                if (KSYStreamer.this.mOnErrorListener != null) {
                    KSYStreamer.this.mOnErrorListener.onError(i12, 0, 0);
                }
            }
        };
        this.mVideoEncoderMgt.setEncoderListener(encoderListener);
        this.mAudioEncoderMgt.setEncoderListener(encoderListener);
        this.mRtmpPublisher.setPubListener(new Publisher.PubListener() { // from class: com.ksyun.media.streamer.kit.KSYStreamer.5
            @Override // com.ksyun.media.streamer.publisher.Publisher.PubListener
            public void onInfo(int i11, long j11) throws InterruptedException {
                if (i11 == 1) {
                    if (!KSYStreamer.this.mAudioEncoderMgt.getEncoder().isEncoding()) {
                        KSYStreamer.this.mAudioEncoderMgt.getEncoder().start();
                    } else if (!KSYStreamer.this.mRtmpPublisher.isAudioExtraGot()) {
                        KSYStreamer kSYStreamer = KSYStreamer.this;
                        kSYStreamer.mRtmpPublisher.setAudioExtra(kSYStreamer.mAudioEncoderMgt.getEncoder().getExtra());
                    }
                    if (KSYStreamer.this.mOnInfoListener != null) {
                        KSYStreamer.this.mOnInfoListener.onInfo(0, 0, 0);
                        return;
                    }
                    return;
                }
                if (i11 == 2) {
                    KSYStreamer kSYStreamer2 = KSYStreamer.this;
                    if (kSYStreamer2.mIsAudioOnly) {
                        return;
                    }
                    if (!kSYStreamer2.mVideoEncoderMgt.getEncoder().isEncoding()) {
                        KSYStreamer.this.mVideoEncoderMgt.start();
                        return;
                    } else {
                        if (KSYStreamer.this.mRtmpPublisher.isVideoExtraGot()) {
                            return;
                        }
                        KSYStreamer kSYStreamer3 = KSYStreamer.this;
                        kSYStreamer3.mRtmpPublisher.setVideoExtra(kSYStreamer3.mVideoEncoderMgt.getEncoder().getExtra());
                        KSYStreamer.this.mVideoEncoderMgt.getEncoder().forceKeyFrame();
                        return;
                    }
                }
                switch (i11) {
                    case 100:
                        Log.i(KSYStreamer.TAG, "packet send slow, delayed " + j11 + NBSSpanMetricUnit.Millisecond);
                        if (KSYStreamer.this.mOnInfoListener != null) {
                            KSYStreamer.this.mOnInfoListener.onInfo(3001, (int) j11, 0);
                            break;
                        }
                        break;
                    case 101:
                        KSYStreamer kSYStreamer4 = KSYStreamer.this;
                        if (!kSYStreamer4.mIsAudioOnly && kSYStreamer4.mAutoAdjustVideoBitrate) {
                            long jMin = Math.min(j11 - kSYStreamer4.mAudioBitrate, kSYStreamer4.mMaxVideoBitrate);
                            Log.d(KSYStreamer.TAG, "Raise video bitrate to " + jMin);
                            int i12 = (int) jMin;
                            KSYStreamer.this.mVideoEncoderMgt.getEncoder().adjustBitrate(i12);
                            if (KSYStreamer.this.mOnInfoListener != null) {
                                KSYStreamer.this.mOnInfoListener.onInfo(3002, i12, 0);
                                break;
                            }
                        }
                        break;
                    case 102:
                        KSYStreamer kSYStreamer5 = KSYStreamer.this;
                        if (!kSYStreamer5.mIsAudioOnly && kSYStreamer5.mAutoAdjustVideoBitrate) {
                            long jMax = Math.max(j11 - kSYStreamer5.mAudioBitrate, kSYStreamer5.mMinVideoBitrate);
                            Log.d(KSYStreamer.TAG, "Drop video bitrate to " + jMax);
                            int i13 = (int) jMax;
                            KSYStreamer.this.mVideoEncoderMgt.getEncoder().adjustBitrate(i13);
                            if (KSYStreamer.this.mOnInfoListener != null) {
                                KSYStreamer.this.mOnInfoListener.onInfo(3003, i13, 0);
                                break;
                            }
                        }
                        break;
                }
            }

            @Override // com.ksyun.media.streamer.publisher.Publisher.PubListener
            public void onError(int i11, long j11) {
                Log.e(KSYStreamer.TAG, "RtmpPub err=" + i11);
                if (i11 != 0) {
                    KSYStreamer.this.stopStream();
                }
                if (KSYStreamer.this.mOnErrorListener != null) {
                    if (i11 == -3020) {
                        i11 = -1007;
                    } else if (i11 != -2004) {
                        switch (i11) {
                            case -3012:
                                i11 = -1010;
                                break;
                            case -3011:
                                i11 = StreamerConstants.KSY_STREAMER_ERROR_CONNECT_FAILED;
                                break;
                            case -3010:
                                i11 = StreamerConstants.KSY_STREAMER_ERROR_DNS_PARSE_FAILED;
                                break;
                        }
                    } else {
                        i11 = -2004;
                    }
                    KSYStreamer.this.mOnErrorListener.onError(i11, (int) j11, 0);
                    KSYStreamer.this.autoRestart();
                }
            }
        });
        this.mFilePublisher.setPubListener(new Publisher.PubListener() { // from class: com.ksyun.media.streamer.kit.KSYStreamer.6
            @Override // com.ksyun.media.streamer.publisher.Publisher.PubListener
            public void onError(int i11, long j11) {
                int i12;
                Log.e(KSYStreamer.TAG, "FilePublisher err=" + i11);
                if (i11 != 0) {
                    KSYStreamer.this.stopRecord();
                }
                if (KSYStreamer.this.mOnErrorListener != null) {
                    switch (i11) {
                        case -4004:
                            i12 = -4004;
                            break;
                        case -4003:
                            i12 = -4003;
                            break;
                        case -4002:
                            i12 = -4002;
                            break;
                        case -4001:
                            i12 = -4001;
                            break;
                        default:
                            i12 = -4000;
                            break;
                    }
                    KSYStreamer.this.mOnErrorListener.onError(i12, (int) j11, 0);
                }
            }

            @Override // com.ksyun.media.streamer.publisher.Publisher.PubListener
            public void onInfo(int i11, long j11) throws InterruptedException {
                Log.d(KSYStreamer.TAG, "file publisher info:" + i11);
                if (i11 == 1) {
                    if (!KSYStreamer.this.mAudioEncoderMgt.getEncoder().isEncoding()) {
                        KSYStreamer.this.mAudioEncoderMgt.getEncoder().start();
                    } else if (!KSYStreamer.this.mFilePublisher.isAudioExtraGot()) {
                        KSYStreamer kSYStreamer = KSYStreamer.this;
                        kSYStreamer.mFilePublisher.setAudioExtra(kSYStreamer.mAudioEncoderMgt.getEncoder().getExtra());
                    }
                    if (KSYStreamer.this.mOnInfoListener != null) {
                        KSYStreamer.this.mOnInfoListener.onInfo(1, 0, 0);
                        return;
                    }
                    return;
                }
                if (i11 != 2) {
                    if (i11 != 4) {
                        return;
                    }
                    KSYStreamer kSYStreamer2 = KSYStreamer.this;
                    kSYStreamer2.mPublisherMgt.removePublisher(kSYStreamer2.mFilePublisher);
                    KSYStreamer.this.mIsFileRecording = false;
                    if (KSYStreamer.this.mOnInfoListener != null) {
                        KSYStreamer.this.mOnInfoListener.onInfo(2, 0, 0);
                        return;
                    }
                    return;
                }
                KSYStreamer kSYStreamer3 = KSYStreamer.this;
                if (kSYStreamer3.mIsAudioOnly) {
                    return;
                }
                if (!kSYStreamer3.mVideoEncoderMgt.getEncoder().isEncoding()) {
                    KSYStreamer.this.mVideoEncoderMgt.start();
                } else {
                    if (KSYStreamer.this.mFilePublisher.isVideoExtraGot()) {
                        return;
                    }
                    KSYStreamer kSYStreamer4 = KSYStreamer.this;
                    kSYStreamer4.mFilePublisher.setVideoExtra(kSYStreamer4.mVideoEncoderMgt.getEncoder().getExtra());
                    KSYStreamer.this.mVideoEncoderMgt.getEncoder().forceKeyFrame();
                }
            }
        });
        this.mGLRender.init(1, 1);
        Context context = this.mContext;
        if (context != null) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            this.mHeadSetPluged = audioManager.isWiredHeadsetOn();
            this.mBluetoothPluged = audioManager.isBluetoothA2dpOn();
        }
        registerHeadsetPlugReceiver();
    }

    public boolean isAudioMixEnabled() {
        return this.mEnableAudioMix;
    }

    public boolean isAudioMuted() {
        return this.mAudioMixer.getMute();
    }

    public boolean isAudioPreviewing() {
        return this.mIsEnableAudioPreview;
    }

    public boolean isAutoAdjustVideoBitrate() {
        return this.mAutoAdjustVideoBitrate;
    }

    public boolean isFileRecording() {
        return this.mIsFileRecording;
    }

    public boolean isFrontCamera() {
        return this.mCameraFacing == 1;
    }

    public boolean isFrontCameraMirrorEnabled() {
        return this.mFrontCameraMirror;
    }

    public boolean isMp4FastStartEnabled() {
        return this.mFilePublisher.isMp4FastStartEnabled();
    }

    public boolean isRecording() {
        return this.mIsRecording;
    }

    public boolean isTorchSupported() {
        return this.mCameraCapture.isTorchSupported();
    }

    public void onPause() {
        Log.d(TAG, "onPause");
        this.mImgTexPreview.onPause();
        if (this.mEnableRepeatLastFrame && this.mIsRecording && !this.mIsAudioOnly) {
            getVideoEncoderMgt().getEncoder().startRepeatLastFrame();
        }
    }

    public void onResume() {
        Log.d(TAG, "onResume");
        if (this.mEnableRepeatLastFrame && this.mIsRecording && !this.mIsAudioOnly) {
            getVideoEncoderMgt().getEncoder().stopRepeatLastFrame();
        }
        this.mImgTexPreview.onResume();
    }

    public void release() {
        Handler handler = this.mMainHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mMainHandler = null;
        }
        synchronized (this.mReleaseObject) {
            try {
                this.mImageCapture.release();
                this.mWaterMarkCapture.release();
                this.mAudioPlayerCapture.release();
                this.mCameraCapture.release();
                this.mAudioCapture.release();
                this.mFilePublisher.release();
                this.mGLRender.release();
                setOnLogEventListener(null);
                unregisterHeadsetPlugReceiver();
                if (!this.mAudioAPMFilterMgt.getNSState()) {
                    this.mAudioAPMFilterMgt.release();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void requestScreenShot(float f11, GLRender.ScreenShotListener screenShotListener) {
        this.mImgTexMixer.requestScreenShot(f11, screenShotListener);
    }

    public void setAudioBitrate(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("the AudioBitrate must >0");
        }
        this.mAudioBitrate = i11;
    }

    public void setAudioEncodeProfile(int i11) {
        this.mAudioProfile = i11;
    }

    public void setAudioKBitrate(int i11) {
        setAudioBitrate(i11 * 1000);
    }

    public void setAudioNSLevel(int i11) {
        if (i11 < 0 || i11 > 3) {
            throw new IllegalArgumentException("the NS level must be between 0 and 3");
        }
        this.mAudioAPMFilterMgt.setAudioNSLevel(i11);
    }

    public void setAudioOnly(boolean z11) {
        if (this.mIsAudioOnly == z11) {
            return;
        }
        if (z11) {
            this.mVideoEncoderMgt.getSrcPin().disconnect(false);
            if (this.mIsRecording) {
                this.mVideoEncoderMgt.getEncoder().stop();
            }
        } else {
            this.mVideoEncoderMgt.getSrcPin().connect(this.mPublisherMgt.getVideoSink());
            if (this.mIsRecording) {
                this.mVideoEncoderMgt.getEncoder().start();
            }
        }
        this.mRtmpPublisher.setAudioOnly(z11);
        this.mFilePublisher.setAudioOnly(z11);
        this.mIsAudioOnly = z11;
    }

    public void setAudioParams() {
        this.mAudioResampleFilter.setOutFormat(new AudioBufFormat(1, this.mAudioSampleRate, this.mAudioChannels));
    }

    public void setAudioSampleRate(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("the AudioSampleRate must > 0");
        }
        this.mAudioSampleRate = i11;
    }

    public void setBwEstStrategy(int i11) {
        this.mBwEstStrategy = i11;
    }

    public void setCameraFacing(int i11) {
        this.mCameraFacing = i11;
    }

    public void setEnableAudioLowDelay(boolean z11) {
        this.mEnableAudioLowDelay = z11;
        if (!this.mUseDummyAudioCapture) {
            this.mAudioCapture.setAudioCaptureType(z11 ? 2 : 1);
        }
        this.mAudioPlayerCapture.setAudioPlayerType(z11 ? 1 : 0);
    }

    public void setEnableAudioMix(boolean z11) {
        this.mEnableAudioMix = z11;
        if (z11) {
            this.mAudioPlayerCapture.getSrcPin().connect(this.mAudioMixer.getSinkPin(this.mIdxAudioBgm));
        } else {
            this.mAudioPlayerCapture.getSrcPin().disconnect(this.mAudioMixer.getSinkPin(this.mIdxAudioBgm), false);
        }
    }

    public void setEnableAudioNS(boolean z11) {
        if (this.mAudioAPMFilterMgt.getNSState() == z11) {
            return;
        }
        if (z11) {
            this.mAudioCapture.getSrcPin().disconnect(this.mAudioFilterMgt.getSinkPin(), false);
            this.mAudioCapture.getSrcPin().connect(this.mAudioAPMFilterMgt.getSinkPin());
            this.mAudioAPMFilterMgt.getSrcPin().connect(this.mAudioFilterMgt.getSinkPin());
        } else {
            this.mAudioCapture.getSrcPin().disconnect(this.mAudioAPMFilterMgt.getSinkPin(), false);
            this.mAudioAPMFilterMgt.getSrcPin().disconnect(this.mAudioFilterMgt.getSinkPin(), false);
            this.mAudioCapture.getSrcPin().connect(this.mAudioFilterMgt.getSinkPin());
        }
        this.mAudioAPMFilterMgt.setEnableAudioNS(z11);
    }

    public void setEnableAudioPreview(boolean z11) {
        this.mIsEnableAudioPreview = z11;
        setEnableAudioPreviewInternal(z11);
    }

    public void setEnableAutoRestart(boolean z11, int i11) {
        this.mAutoRestart = z11;
        this.mAutoRestartInterval = i11;
    }

    public void setEnableImgBufBeauty(boolean z11) {
        this.mVideoEncoderMgt.setEnableImgBufBeauty(z11);
    }

    public void setEnableMp4FastStart(boolean z11) {
        this.mFilePublisher.setEnableMp4FastStart(z11);
    }

    public void setEnableRepeatLastFrame(boolean z11) {
        this.mEnableRepeatLastFrame = z11;
    }

    public void setEnableStreamStatModule(boolean z11) {
        this.mEnableStreamStatModule = z11;
    }

    public void setFrontCameraMirror(boolean z11) {
        this.mFrontCameraMirror = z11;
        updateFrontMirror();
        StatsLogReport.getInstance().setIsFrontCameraMirror(z11);
    }

    public void setMuteAudio(boolean z11) {
        this.mAudioPlayerCapture.setMute(z11);
        this.mAudioPreview.setMute(z11);
        this.mAudioMixer.setMute(z11);
    }

    @Deprecated
    public void setOnAudioRawDataListener(OnAudioRawDataListener onAudioRawDataListener) {
        this.mAudioCapture.setOnAudioRawDataListener(onAudioRawDataListener);
    }

    public void setOnErrorListener(OnErrorListener onErrorListener) {
        this.mOnErrorListener = onErrorListener;
    }

    public void setOnInfoListener(OnInfoListener onInfoListener) {
        this.mOnInfoListener = onInfoListener;
    }

    @Deprecated
    public void setOnPreviewFrameListener(OnPreviewFrameListener onPreviewFrameListener) {
        this.mCameraCapture.setOnPreviewFrameListener(onPreviewFrameListener);
    }

    public void setRotateDegrees(int i11) {
        int i12 = i11 % 360;
        if (i12 % 90 != 0) {
            throw new IllegalArgumentException("Invalid rotate degrees");
        }
        int i13 = this.mRotateDegrees;
        if (i13 == i12) {
            return;
        }
        if ((i13 % 180 != 0) != (i12 % 180 != 0)) {
            int i14 = this.mPreviewWidth;
            if (i14 > 0 || this.mPreviewHeight > 0) {
                setPreviewResolution(this.mPreviewHeight, i14);
            }
            int i15 = this.mTargetWidth;
            if (i15 > 0 || this.mTargetHeight > 0) {
                setTargetResolution(this.mTargetHeight, i15);
                this.mWaterMarkCapture.setTargetSize(this.mTargetWidth, this.mTargetHeight);
            }
        }
        this.mRotateDegrees = i12;
        this.mCameraCapture.setOrientation(i12);
    }

    public void setUseDummyAudioCapture(boolean z11) {
        this.mUseDummyAudioCapture = z11;
        if (z11) {
            this.mAudioCapture.setAudioCaptureType(3);
        } else {
            this.mAudioCapture.setAudioCaptureType(this.mEnableAudioLowDelay ? 2 : 1);
        }
    }

    public void setVideoEncodeProfile(int i11) {
        this.mEncodeProfile = i11;
    }

    public void setVideoEncodeScene(int i11) {
        this.mEncodeScene = i11;
    }

    public void setVideoKBitrate(int i11, int i12, int i13) {
        setVideoBitrate(i11 * 1000, i12 * 1000, i13 * 1000);
    }

    public void setVoiceVolume(float f11) {
        this.mAudioCapture.setVolume(f11);
    }

    public void startAudioCapture() {
        if (this.mAudioCapture.getSrcPin().isConnected()) {
            if (this.mAudioUsingCount == null) {
                this.mAudioUsingCount = new AtomicInteger(0);
            }
            if (this.mAudioUsingCount.getAndIncrement() == 0) {
                this.mAudioCapture.start();
            }
        }
    }

    public void startBgm(String str, boolean z11) throws IOException {
        this.mAudioPlayerCapture.start(str, z11);
    }

    public void startCameraPreview(int i11) {
        this.mCameraFacing = i11;
        if ((this.mPreviewWidth == 0 || this.mPreviewHeight == 0) && (this.mScreenRenderWidth == 0 || this.mScreenRenderHeight == 0)) {
            if (this.mImgTexPreview.getDisplayPreview() != null) {
                this.mDelayedStartCameraPreview = true;
                return;
            } else {
                this.mScreenRenderWidth = 720;
                this.mScreenRenderHeight = 1280;
            }
        }
        setPreviewParams();
        this.mCameraCapture.start(this.mCameraFacing);
    }

    public void startCapture() {
        if (this.mIsCaptureStarted) {
            return;
        }
        this.mIsCaptureStarted = true;
        setAudioParams();
        setRecordingParams();
        startAudioCapture();
        this.mCameraCapture.startRecord();
    }

    public boolean startRecord(String str) {
        if (this.mIsFileRecording || TextUtils.isEmpty(str)) {
            return false;
        }
        this.mRecordUri = str;
        if (!this.mIsAudioOnly && ((this.mTargetWidth == 0 || this.mTargetHeight == 0) && (this.mScreenRenderWidth == 0 || this.mScreenRenderHeight == 0))) {
            if (this.mImgTexPreview.getDisplayPreview() != null) {
                this.mDelayedStartStreaming = true;
                return true;
            }
            this.mScreenRenderWidth = 720;
            this.mScreenRenderHeight = 1280;
        }
        this.mIsFileRecording = true;
        this.mFilePublisher.startRecording(str);
        this.mPublisherMgt.addPublisher(this.mFilePublisher);
        startCapture();
        return true;
    }

    public boolean startStream() {
        if (this.mIsRecording) {
            return false;
        }
        if (!this.mIsAudioOnly && ((this.mTargetWidth == 0 || this.mTargetHeight == 0) && (this.mScreenRenderWidth == 0 || this.mScreenRenderHeight == 0))) {
            if (this.mImgTexPreview.getDisplayPreview() != null) {
                this.mDelayedStartStreaming = true;
                return true;
            }
            this.mScreenRenderWidth = 720;
            this.mScreenRenderHeight = 1280;
        }
        this.mIsRecording = true;
        startCapture();
        this.mRtmpPublisher.connect(this.mUri);
        return true;
    }

    public void stopAudioCapture() {
        if (this.mAudioUsingCount == null) {
            this.mAudioUsingCount = new AtomicInteger(0);
        }
        if (this.mAudioUsingCount.get() != 0 && this.mAudioUsingCount.decrementAndGet() == 0) {
            this.mAudioCapture.stop();
        }
    }

    public void stopBgm() throws IllegalStateException {
        this.mAudioPlayerCapture.stop();
    }

    public void stopCameraPreview() {
        this.mCameraCapture.stop();
    }

    public void stopCapture() {
        if (this.mIsCaptureStarted) {
            this.mIsCaptureStarted = false;
            stopAudioCapture();
            if (this.mCameraCapture.isRecording()) {
                this.mCameraCapture.stopRecord();
            }
            if (!this.mIsRecording) {
                this.mVideoEncoderMgt.getEncoder().flush();
                this.mAudioEncoderMgt.getEncoder().flush();
            }
            this.mVideoEncoderMgt.stop();
            this.mAudioEncoderMgt.getEncoder().stop();
        }
    }

    public void stopImageCapture() {
        this.mImageCapture.getSrcPin().disconnect(this.mImgTexPreviewMixer.getSinkPin(this.mIdxCamera), false);
        this.mImageCapture.getSrcPin().disconnect(this.mImgTexMixer.getSinkPin(this.mIdxCamera), false);
        this.mImageCapture.stop();
    }

    public void stopRecord() {
        if (this.mIsFileRecording) {
            if (!this.mIsRecording && this.mVideoEncoderMgt.getEncoder().isEncoding() && this.mAudioEncoderMgt.getEncoder().isEncoding()) {
                stopCapture();
            } else {
                this.mFilePublisher.stop();
            }
        }
    }

    public boolean stopStream() {
        if (!this.mIsRecording) {
            return false;
        }
        if (!this.mIsFileRecording) {
            stopCapture();
        }
        this.mIsRecording = false;
        this.mRtmpPublisher.disconnect();
        return true;
    }

    public void switchCamera() {
        this.mCameraCapture.switchCamera();
    }

    public boolean toggleTorch(boolean z11) {
        return this.mCameraCapture.toggleTorch(z11);
    }

    public void updateFrontMirror() {
        if (this.mCameraFacing == 1) {
            this.mImgTexMixer.setMirror(this.mIdxCamera, true ^ this.mFrontCameraMirror);
            this.mVideoEncoderMgt.setImgBufMirror(this.mFrontCameraMirror);
        } else {
            this.mImgTexMixer.setMirror(this.mIdxCamera, false);
            this.mVideoEncoderMgt.setImgBufMirror(false);
        }
    }

    public KSYStreamer(Context context) {
        if (context != null) {
            this.mContext = context.getApplicationContext();
            this.mMainHandler = new Handler(Looper.getMainLooper());
            StatsLogReport.getInstance().setContext(this.mContext);
            initModules();
            return;
        }
        throw new IllegalArgumentException("Context cannot be null!");
    }

    @Deprecated
    public float getCurrentBitrate() {
        return getCurrentUploadKBitrate();
    }

    public void setAudioEncodeMethod(int i11) {
        if (isValidEncodeMethod(i11)) {
            if (!this.mIsRecording) {
                this.mAudioEncoderMgt.setEncodeMethod(i11);
                return;
            }
            throw new IllegalStateException("Cannot set encode method while recording");
        }
        throw new IllegalArgumentException();
    }

    public void setCameraCaptureResolution(int i11) {
        if (i11 >= 0 && i11 <= 4) {
            int shortEdgeLength = getShortEdgeLength(i11);
            this.mCameraCapture.setPreviewSize((shortEdgeLength * 16) / 9, shortEdgeLength);
            return;
        }
        throw new IllegalArgumentException("Invalid resolution index");
    }

    public void setDisplayPreview(TextureView textureView) {
        this.mImgTexPreview.setDisplayPreview(textureView);
        this.mImgTexPreview.getGLRender().addListener(this.mPreviewSizeChangedListener);
    }

    @Deprecated
    public void setEnableCameraMirror(boolean z11) {
        setFrontCameraMirror(z11);
    }

    @Deprecated
    public void setEnableEarMirror(boolean z11) {
        setEnableAudioPreview(z11);
    }

    public void setEncodeMethod(int i11) {
        if (isValidEncodeMethod(i11)) {
            setVideoEncodeMethod(i11);
            setAudioEncodeMethod(i11);
            return;
        }
        throw new IllegalArgumentException();
    }

    @Deprecated
    public void setHeadsetPlugged(boolean z11) {
        setEnableAudioMix(z11);
    }

    public void setOnLogEventListener(StatsLogReport.OnLogEventListener onLogEventListener) {
        StatsLogReport.getInstance().setOnLogEventListener(onLogEventListener);
    }

    public void setPreviewParams() {
        calResolution();
        this.mWaterMarkCapture.setPreviewSize(this.mPreviewWidth, this.mPreviewHeight);
        this.mWaterMarkCapture.setTargetSize(this.mTargetWidth, this.mTargetHeight);
        this.mCameraCapture.setOrientation(this.mRotateDegrees);
        if (this.mPreviewFps == 0.0f) {
            this.mPreviewFps = 15.0f;
        }
        this.mCameraCapture.setPreviewFps(this.mPreviewFps);
        this.mImgTexScaleFilter.setTargetSize(this.mPreviewWidth, this.mPreviewHeight);
        this.mImgTexPreviewMixer.setTargetSize(this.mPreviewWidth, this.mPreviewHeight);
        this.mImgTexMixer.setTargetSize(this.mTargetWidth, this.mTargetHeight);
        setAudioParams();
    }

    public void setRecordingParams() {
        calResolution();
        this.mImgTexMixer.setTargetSize(this.mTargetWidth, this.mTargetHeight);
        VideoCodecFormat videoCodecFormat = new VideoCodecFormat(this.mVideoCodecId, this.mTargetWidth, this.mTargetHeight, this.mInitVideoBitrate);
        if (this.mTargetFps == 0.0f) {
            this.mTargetFps = 15.0f;
        }
        videoCodecFormat.frameRate = this.mTargetFps;
        videoCodecFormat.iFrameInterval = this.mIFrameInterval;
        videoCodecFormat.scene = this.mEncodeScene;
        videoCodecFormat.profile = this.mEncodeProfile;
        this.mVideoEncoderMgt.setEncodeFormat(videoCodecFormat);
        if (this.mAudioProfile != 1) {
            this.mAudioEncoderMgt.setEncodeMethod(3);
        }
        AudioCodecFormat audioCodecFormat = new AudioCodecFormat(256, 1, this.mAudioSampleRate, this.mAudioChannels, this.mAudioBitrate);
        audioCodecFormat.profile = this.mAudioProfile;
        this.mAudioEncoderMgt.setEncodeFormat(audioCodecFormat);
        RtmpPublisher.BwEstConfig bwEstConfig = new RtmpPublisher.BwEstConfig();
        bwEstConfig.strategy = this.mBwEstStrategy;
        bwEstConfig.initAudioBitrate = this.mAudioBitrate;
        bwEstConfig.initVideoBitrate = this.mInitVideoBitrate;
        bwEstConfig.minVideoBitrate = this.mMinVideoBitrate;
        bwEstConfig.maxVideoBitrate = this.mMaxVideoBitrate;
        bwEstConfig.isAdjustBitrate = this.mAutoAdjustVideoBitrate;
        this.mRtmpPublisher.setBwEstConfig(bwEstConfig);
        this.mRtmpPublisher.setFramerate(this.mTargetFps);
        this.mRtmpPublisher.setVideoBitrate(this.mMaxVideoBitrate);
        this.mRtmpPublisher.setAudioBitrate(this.mAudioBitrate);
        this.mFilePublisher.setVideoBitrate(this.mInitVideoBitrate);
        this.mFilePublisher.setAudioBitrate(this.mAudioBitrate);
        this.mFilePublisher.setFramerate(this.mTargetFps);
    }

    public void setUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mUri = str;
            return;
        }
        throw new IllegalArgumentException("url can not be null");
    }

    public void setVideoEncodeMethod(int i11) {
        if (isValidEncodeMethod(i11)) {
            if (!this.mIsRecording) {
                this.mVideoEncoderMgt.setEncodeMethod(i11);
                return;
            }
            throw new IllegalStateException("Cannot set encode method while recording");
        }
        throw new IllegalArgumentException();
    }

    public void startImageCapture(Bitmap bitmap) {
        startImageCapture(bitmap, false);
    }

    @Deprecated
    public void updateUrl(String str) {
        setUrl(str);
    }

    public void startImageCapture(Bitmap bitmap, boolean z11) {
        this.mImageCapture.getSrcPin().connect(this.mImgTexPreviewMixer.getSinkPin(this.mIdxCamera));
        this.mImageCapture.getSrcPin().connect(this.mImgTexMixer.getSinkPin(this.mIdxCamera));
        this.mImageCapture.setRepeatFps(this.mPreviewFps);
        this.mImageCapture.start(bitmap, z11);
    }

    public void setVideoBitrate(int i11, int i12, int i13) {
        if (i11 <= 0 || i12 <= 0) {
            throw new IllegalArgumentException("the initial and max VideoBitrate must > 0");
        }
        if (i13 >= 0) {
            this.mInitVideoBitrate = i11;
            this.mMaxVideoBitrate = i12;
            this.mMinVideoBitrate = i13;
            this.mAutoAdjustVideoBitrate = true;
            return;
        }
        throw new IllegalArgumentException("the min VideoBitrate must >= 0");
    }

    public void showWaterMarkLogo(Bitmap bitmap, float f11, float f12, float f13, float f14, float f15) {
        float fMin = Math.min(Math.max(0.0f, f15), 1.0f);
        this.mImgTexMixer.setRenderRect(this.mIdxWmLogo, f11, f12, f13, f14, fMin);
        this.mImgTexPreviewMixer.setRenderRect(this.mIdxWmLogo, f11, f12, f13, f14, fMin);
        this.mVideoEncoderMgt.getImgBufMixer().setRenderRect(1, f11, f12, f13, f14, fMin);
        this.mWaterMarkCapture.showLogo(bitmap, f13, f14);
    }

    public void setPreviewResolution(int i11) {
        if (i11 >= 0 && i11 <= 4) {
            this.mPreviewResolution = i11;
            this.mPreviewWidth = 0;
            this.mPreviewHeight = 0;
            if (this.mScreenRenderWidth == 0 || this.mScreenRenderHeight == 0) {
                return;
            }
            calResolution();
            this.mImgTexScaleFilter.setTargetSize(this.mPreviewWidth, this.mPreviewHeight);
            this.mImgTexPreviewMixer.setTargetSize(this.mPreviewWidth, this.mPreviewHeight);
            return;
        }
        throw new IllegalArgumentException("Invalid resolution index");
    }

    public void setTargetResolution(int i11) {
        if (i11 >= 0 && i11 <= 4) {
            this.mTargetResolution = i11;
            this.mTargetWidth = 0;
            this.mTargetHeight = 0;
            if (this.mScreenRenderWidth == 0 || this.mScreenRenderHeight == 0) {
                return;
            }
            calResolution();
            this.mImgTexMixer.setTargetSize(this.mTargetWidth, this.mTargetHeight);
            this.mVideoEncoderMgt.setImgBufTargetSize(this.mTargetWidth, this.mTargetHeight);
            return;
        }
        throw new IllegalArgumentException("Invalid resolution index");
    }

    @Deprecated
    public void setOffscreenPreview(int i11, int i12) {
    }
}
