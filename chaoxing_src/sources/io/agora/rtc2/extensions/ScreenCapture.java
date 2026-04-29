package io.agora.rtc2.extensions;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.ConditionVariable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.VideoFrame;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.TimerSurfaceTextureHelper;
import io.agora.base.internal.video.VideoSink;
import io.agora.rtc2.extensions.MediaProjectionMgr;
import io.agora.rtc2.p660gl.EglBaseProvider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ScreenCapture implements VideoSink, MediaProjectionMgr.IScreenCapture, TimerSurfaceTextureHelper.DisplayInvalidListerner {
    private static final int DISPLAY_FLAGS = 3;
    private static final int FLOOR_OF_FRAME_COPY = 15;
    private static final String SCREEN_CAPTURER_THREAD_NAME = "ScreenCapturerThread";
    private static final String TAG = "ScreenCapture";
    private static final int VIRTUAL_DISPLAY_DPI = 400;
    private int densityDpi;
    private int frameRate;
    private volatile int heightParameters;
    private volatile int heightPixel;
    private boolean isScreenDp;
    private volatile int lastHeightPixel;
    private volatile boolean lastOrientation;
    private volatile int lastWidthPixel;

    @NonNull
    private final MediaProjection mediaProjection;
    private boolean restartVirtualDisplay;

    @Nullable
    private TimerSurfaceTextureHelper surfaceTextureHelper;

    @Nullable
    private VideoSink videoListener;

    @Nullable
    private VirtualDisplay virtualDisplay;
    private int virtualDisplayHeight;
    private int virtualDisplayWidth;
    private final ConditionVariable waitForDeviceClosedConditionVariable = new ConditionVariable();
    private volatile int widthParameters;
    private volatile int widthPixel;

    public synchronized void changeCaptureFormat(int i11, int i12, boolean z11) {
        Logging.m137316d(TAG, "changeCaptureFormat, " + i11 + " x " + i12 + " orientation: " + z11);
        if (this.widthParameters * this.heightParameters > this.widthPixel * this.heightPixel) {
            this.widthParameters = this.widthPixel;
            this.heightParameters = this.heightPixel;
            Logging.m137316d(TAG, "changeCaptureFormat failure, " + i11 + "x" + i12 + " size unsupported.");
            return;
        }
        this.widthParameters = i11;
        this.heightParameters = i12;
        this.lastOrientation = z11;
        if (this.virtualDisplay == null) {
            return;
        }
        if (this.surfaceTextureHelper == null) {
            return;
        }
        int[] virtualDisplaySize = getVirtualDisplaySize();
        int i13 = this.virtualDisplayWidth;
        int i14 = virtualDisplaySize[0];
        if (i13 != i14) {
            int i15 = this.virtualDisplayHeight;
            int i16 = virtualDisplaySize[1];
            if (i15 != i16) {
                this.virtualDisplayWidth = i14;
                this.virtualDisplayHeight = i16;
                ThreadUtils.invokeAtFrontUninterruptibly(this.surfaceTextureHelper.getHandler(), new Runnable() { // from class: io.agora.rtc2.extensions.ScreenCapture.5
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            if (Build.VERSION.SDK_INT < 34 || ScreenCapture.this.shouldRestartVirtualDisplay()) {
                                Logging.m137316d(ScreenCapture.TAG, "createVirtualDisplay, " + ScreenCapture.this.virtualDisplayWidth + " x " + ScreenCapture.this.virtualDisplayHeight + " , orientation: " + ScreenCapture.this.lastOrientation + " , densityDpi: " + ScreenCapture.this.densityDpi);
                                ScreenCapture.this.virtualDisplay.release();
                                ScreenCapture.this.createVirtualDisplay();
                            } else {
                                Logging.m137316d(ScreenCapture.TAG, "VirtualDisplay resize, " + ScreenCapture.this.virtualDisplayWidth + " x " + ScreenCapture.this.virtualDisplayHeight + " , orientation: " + ScreenCapture.this.lastOrientation + " , densityDpi: " + ScreenCapture.this.densityDpi);
                                ScreenCapture.this.virtualDisplay.resize(ScreenCapture.this.virtualDisplayWidth, ScreenCapture.this.virtualDisplayHeight, 400);
                                ScreenCapture.this.surfaceTextureHelper.setTextureSize(ScreenCapture.this.virtualDisplayWidth, ScreenCapture.this.virtualDisplayHeight);
                            }
                        } catch (RuntimeException e11) {
                            Logging.m137317e(ScreenCapture.TAG, "virtualDisplay resize error: " + e11.getMessage());
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createVirtualDisplay() {
        TimerSurfaceTextureHelper timerSurfaceTextureHelper = this.surfaceTextureHelper;
        if (timerSurfaceTextureHelper == null) {
            return;
        }
        timerSurfaceTextureHelper.setTextureSize(this.virtualDisplayWidth, this.virtualDisplayHeight);
        try {
            int i11 = this.densityDpi;
            this.virtualDisplay = this.mediaProjection.createVirtualDisplay("WebRTC_ScreenCapture", this.virtualDisplayWidth, this.virtualDisplayHeight, i11 == 0 ? 400 : i11, 3, new Surface(this.surfaceTextureHelper.getSurfaceTexture()), null, null);
        } catch (RuntimeException e11) {
            this.virtualDisplay = null;
            Logging.m137317e(TAG, "Invalid media projection: " + e11.getMessage());
        }
    }

    private boolean enableTextureCopy() {
        return this.frameRate >= 15;
    }

    private int[] getVirtualDisplaySize() {
        if ((this.widthPixel > this.heightPixel && this.widthParameters < this.heightParameters) || (this.widthPixel < this.heightPixel && this.widthParameters > this.heightParameters)) {
            this.widthParameters ^= this.heightParameters;
            this.heightParameters = this.widthParameters ^ this.heightParameters;
            this.widthParameters ^= this.heightParameters;
        }
        double d11 = this.widthPixel / this.heightPixel;
        double d12 = this.widthParameters * this.heightParameters;
        return new int[]{((((int) Math.sqrt(d12 * d11)) + 3) >> 2) << 2, ((((int) Math.sqrt(d12 / d11)) + 3) >> 2) << 2};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldRestartVirtualDisplay() {
        return this.restartVirtualDisplay;
    }

    @Override // io.agora.rtc2.extensions.MediaProjectionMgr.IScreenCapture
    public void changeCaptureFormatAsync(final int i11, final int i12) {
        TimerSurfaceTextureHelper timerSurfaceTextureHelper;
        Logging.m137316d(TAG, "changeCaptureFormatAsync width: " + i11 + ", height: " + i12);
        if (i11 <= 0 || i12 <= 0) {
            return;
        }
        if ((i11 == this.widthParameters && i12 == this.heightParameters) || (timerSurfaceTextureHelper = this.surfaceTextureHelper) == null) {
            return;
        }
        timerSurfaceTextureHelper.getHandler().post(new Runnable() { // from class: io.agora.rtc2.extensions.ScreenCapture.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (i11 == ScreenCapture.this.widthParameters && i12 == ScreenCapture.this.heightParameters) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ScreenCapture screenCapture = ScreenCapture.this;
                screenCapture.changeCaptureFormat(i11, i12, screenCapture.getOrientation());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // io.agora.rtc2.extensions.MediaProjectionMgr.IScreenCapture
    public void changeCaptureFrameRate(int i11) {
        Logging.m137316d(TAG, "changeCaptureFrameRate frameRate: " + i11 + ", enable frameCopy: " + enableTextureCopy());
        TimerSurfaceTextureHelper timerSurfaceTextureHelper = this.surfaceTextureHelper;
        if (timerSurfaceTextureHelper == null) {
            return;
        }
        this.frameRate = i11;
        timerSurfaceTextureHelper.setFrameRate(i11);
    }

    @Override // io.agora.rtc2.extensions.MediaProjectionMgr.IScreenCapture
    public void changeConfigurationAsync(@NonNull Configuration configuration) {
        int i11;
        Display defaultDisplay;
        if (this.surfaceTextureHelper == null) {
            return;
        }
        final boolean orientation = getOrientation();
        Logging.m137316d(TAG, "onConfigurationChanged oritation: " + orientation + " lastOritation: " + this.lastOrientation + " screenWidthDp: " + configuration.screenWidthDp + " screenHeightDp: " + configuration.screenHeightDp);
        WindowManager windowManager = (WindowManager) MediaProjectionMgr.getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        this.densityDpi = displayMetrics.densityDpi;
        if (this.isScreenDp) {
            int i12 = configuration.screenWidthDp;
            if (i12 != 0 && (i11 = configuration.screenHeightDp) != 0) {
                int i13 = displayMetrics.widthPixels;
                int i14 = displayMetrics.heightPixels;
                if ((i12 > i11 && i13 < i14) || (i12 < i11 && i13 > i14)) {
                    int i15 = i13 ^ i14;
                    i14 ^= i15;
                    i13 = i15 ^ i14;
                    Logging.m137316d(TAG, "changeCaptureFormat, swap pixel by screenDp: " + i13 + " x " + i14);
                }
                this.widthPixel = i13;
                this.heightPixel = i14;
                this.surfaceTextureHelper.getHandler().post(new Runnable() { // from class: io.agora.rtc2.extensions.ScreenCapture.2
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        ScreenCapture screenCapture = ScreenCapture.this;
                        screenCapture.changeCaptureFormat(screenCapture.widthParameters, ScreenCapture.this.heightParameters, orientation);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        } else if (displayMetrics.widthPixels != this.lastWidthPixel || displayMetrics.heightPixels != this.lastHeightPixel) {
            this.widthPixel = displayMetrics.widthPixels;
            this.heightPixel = displayMetrics.heightPixels;
            Logging.m137316d(TAG, "changeCaptureFormat, swap pixel by metrics: " + this.widthPixel + " x " + this.heightPixel);
            this.surfaceTextureHelper.getHandler().post(new Runnable() { // from class: io.agora.rtc2.extensions.ScreenCapture.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ScreenCapture screenCapture = ScreenCapture.this;
                    screenCapture.changeCaptureFormat(screenCapture.widthParameters, ScreenCapture.this.heightParameters, orientation);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        this.lastWidthPixel = displayMetrics.widthPixels;
        this.lastHeightPixel = displayMetrics.heightPixels;
    }

    @Override // io.agora.rtc2.extensions.MediaProjectionMgr.IScreenCapture
    public void dispose() {
        TimerSurfaceTextureHelper timerSurfaceTextureHelper = this.surfaceTextureHelper;
        if (timerSurfaceTextureHelper != null) {
            timerSurfaceTextureHelper.dispose();
            this.surfaceTextureHelper = null;
        }
    }

    @Override // io.agora.base.internal.video.TimerSurfaceTextureHelper.DisplayInvalidListerner
    public void onDisplayInvalid() {
        TimerSurfaceTextureHelper timerSurfaceTextureHelper;
        if (this.virtualDisplay == null || (timerSurfaceTextureHelper = this.surfaceTextureHelper) == null) {
            return;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(timerSurfaceTextureHelper.getHandler(), new Runnable() { // from class: io.agora.rtc2.extensions.ScreenCapture.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ScreenCapture.this.virtualDisplay.release();
                ScreenCapture.this.createVirtualDisplay();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // io.agora.base.internal.video.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        if (this.videoListener == null) {
            return;
        }
        if (!enableTextureCopy()) {
            this.videoListener.onFrame(videoFrame);
            return;
        }
        TimerSurfaceTextureHelper timerSurfaceTextureHelper = this.surfaceTextureHelper;
        VideoFrame.TextureBuffer textureBufferTextureCopy = timerSurfaceTextureHelper != null ? timerSurfaceTextureHelper.textureCopy((VideoFrame.TextureBuffer) videoFrame.getBuffer()) : null;
        if (textureBufferTextureCopy == null) {
            Logging.m137320w(TAG, "Dropped texture buffer.");
            return;
        }
        if (textureBufferTextureCopy.getWidth() == 0 || textureBufferTextureCopy.getHeight() == 0) {
            Logging.m137320w(TAG, "Dropped texture buffer. ");
            return;
        }
        VideoFrame videoFrame2 = new VideoFrame(textureBufferTextureCopy, videoFrame.getRotation(), videoFrame.getTimestampNs());
        this.videoListener.onFrame(videoFrame2);
        videoFrame2.release();
    }

    @Override // io.agora.rtc2.extensions.MediaProjectionMgr.IScreenCapture
    public void stopCaptureAndBlockUntilStopped() {
        MediaProjectionSource.logD(TAG, "stopCaptureAndBlockUntilStopped");
        TimerSurfaceTextureHelper timerSurfaceTextureHelper = this.surfaceTextureHelper;
        if (timerSurfaceTextureHelper == null) {
            return;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(timerSurfaceTextureHelper.getHandler(), new Runnable() { // from class: io.agora.rtc2.extensions.ScreenCapture.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ScreenCapture.this.surfaceTextureHelper.stopListening();
                if (ScreenCapture.this.virtualDisplay != null) {
                    ScreenCapture.this.virtualDisplay.release();
                    ScreenCapture.this.virtualDisplay = null;
                }
                ScreenCapture.this.waitForDeviceClosedConditionVariable.open();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        this.waitForDeviceClosedConditionVariable.block();
        this.videoListener = null;
    }

    public ScreenCapture(int i11, int i12, int i13, boolean z11, boolean z12, boolean z13, @NonNull MediaProjection mediaProjection, @Nullable VideoSink videoSink) {
        if (i11 > 0 && i12 > 0) {
            this.widthParameters = i11;
            this.heightParameters = i12;
        } else {
            int[] screenSizeInlcudingTopBottomBar = getScreenSizeInlcudingTopBottomBar(MediaProjectionMgr.getContext());
            this.widthParameters = screenSizeInlcudingTopBottomBar[0];
            this.heightParameters = screenSizeInlcudingTopBottomBar[1];
        }
        this.mediaProjection = mediaProjection;
        this.videoListener = videoSink;
        this.restartVirtualDisplay = z13;
        this.lastOrientation = getOrientation();
        this.frameRate = i13;
        this.isScreenDp = z12;
        TimerSurfaceTextureHelper timerSurfaceTextureHelperCreate = TimerSurfaceTextureHelper.create(SCREEN_CAPTURER_THREAD_NAME, z11, EglBaseProvider.instance().getLocalEglBaseContext());
        this.surfaceTextureHelper = timerSurfaceTextureHelperCreate;
        timerSurfaceTextureHelperCreate.setFrameRate(i13);
        Logging.m137320w(TAG, "ScreenCapture width: " + this.widthParameters + ", height: " + this.heightParameters + ", frame rate:" + i13 + ", enable frameCopy: " + enableTextureCopy() + ", smoothCapture: " + z11 + " , isScreenDp: " + z12);
        initDisplayMetrics();
        if (this.widthParameters * this.heightParameters > this.widthPixel * this.heightPixel) {
            this.widthParameters = this.widthPixel;
            this.heightParameters = this.heightPixel;
            Logging.m137320w(TAG, "ScreenCapture warring, " + i11 + "x" + i12 + " size unsupported.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getOrientation() {
        char c11;
        int rotationByDM = getRotationByDM();
        if (rotationByDM < 0) {
            rotationByDM = getRotationByWM();
        }
        if (rotationByDM != 1) {
            if (rotationByDM != 2) {
                if (rotationByDM != 3) {
                    c11 = 0;
                } else {
                    c11 = 270;
                }
            } else {
                c11 = 180;
            }
        } else {
            c11 = 'Z';
        }
        if (c11 != 0 && c11 != 180) {
            return false;
        }
        return true;
    }

    private int getRotationByDM() {
        Display display;
        DisplayManager displayManager = (DisplayManager) MediaProjectionMgr.getContext().getSystemService("display");
        if (displayManager == null || (display = displayManager.getDisplay(0)) == null) {
            return 0;
        }
        return display.getRotation();
    }

    private int getRotationByWM() {
        Display defaultDisplay;
        WindowManager windowManager = (WindowManager) MediaProjectionMgr.getContext().getSystemService("window");
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return 0;
        }
        return defaultDisplay.getRotation();
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public static int[] getScreenSizeInlcudingTopBottomBar(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new int[]{point.x, point.y};
    }

    private void initDisplayMetrics() {
        Display defaultDisplay;
        String str;
        WindowManager windowManager = (WindowManager) MediaProjectionMgr.getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return;
        }
        defaultDisplay.getRealMetrics(displayMetrics);
        int i11 = displayMetrics.widthPixels;
        this.widthPixel = i11;
        this.lastWidthPixel = i11;
        int i12 = displayMetrics.heightPixels;
        this.heightPixel = i12;
        this.lastHeightPixel = i12;
        this.densityDpi = displayMetrics.densityDpi;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("initDisplayMetrics widthPixel: ");
        sb2.append(this.widthPixel);
        sb2.append(" , heightPixel: ");
        sb2.append(this.heightPixel);
        sb2.append(" , oritation:");
        if (this.lastOrientation) {
            str = "landscape";
        } else {
            str = "portrait";
        }
        sb2.append(str);
        sb2.append(" , densityDpi: ");
        sb2.append(this.densityDpi);
        Logging.m137316d(TAG, sb2.toString());
    }

    @Override // io.agora.rtc2.extensions.MediaProjectionMgr.IScreenCapture
    public boolean startCaptureMaybeAsync() {
        MediaProjectionSource.logD(TAG, "startCaptureMaybeAsync()");
        if (this.surfaceTextureHelper == null) {
            return false;
        }
        int[] virtualDisplaySize = getVirtualDisplaySize();
        this.virtualDisplayWidth = virtualDisplaySize[0];
        this.virtualDisplayHeight = virtualDisplaySize[1];
        createVirtualDisplay();
        try {
            this.surfaceTextureHelper.startListening(this);
            this.surfaceTextureHelper.setDisplayInvalidListerner(this);
            return true;
        } catch (IllegalStateException e11) {
            this.virtualDisplay = null;
            Logging.m137317e(TAG, "startListening: " + e11.getMessage());
            return false;
        }
    }
}
