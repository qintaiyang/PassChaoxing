package io.agora.rtc2.video;

import android.annotation.TargetApi;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.ConditionVariable;
import android.util.DisplayMetrics;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.VideoFrame;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.ISurfaceTextureHelper;
import io.agora.base.internal.video.SurfaceTextureHelper;
import io.agora.base.internal.video.TimerSurfaceTextureHelper;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoCaptureScreen extends VideoCapture implements SurfaceTextureHelper.IVideoCapture {
    private static final int DISPLAY_FLAGS = 3;
    private static final String TAG = "VideoCaptureScreen";
    private static final int VIRTUAL_DISPLAY_DPI = 400;
    private int lastRotation;
    private int mFramerate;
    private int mHeight;

    @Nullable
    private MediaProjection mMediaProjection;
    private MediaProjection.Callback mMediaProjectionCallback;
    private MediaProjectionManager mMediaProjectionManager;
    private final Intent mMediaProjectionPermissionResultData;

    @Nullable
    private VirtualDisplay mVirtualDisplay;
    private ConditionVariable mWaitForDeviceClosedConditionVariable;
    private int mWidth;

    public synchronized void changeCaptureFormat(int i11, int i12, int i13) {
        Logging.m137316d(TAG, "changeCaptureFormat, " + i11 + " x " + i12);
        this.mWidth = i11;
        this.mHeight = i12;
        if (this.mVirtualDisplay == null) {
            return;
        }
        ISurfaceTextureHelper iSurfaceTextureHelper = this.mSurfaceTextureHelper;
        if (iSurfaceTextureHelper == null) {
            return;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(iSurfaceTextureHelper.getHandler(), new Runnable() { // from class: io.agora.rtc2.video.VideoCaptureScreen.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                VideoCaptureScreen.this.mVirtualDisplay.release();
                VideoCaptureScreen.this.createVirtualDisplay();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public VideoCaptureScreen(long j11, EglBase.Context context, Intent intent) {
        super(j11, TimerSurfaceTextureHelper.create("ScreenCapturerThread", context));
        this.mMediaProjectionCallback = new MediaProjection.Callback() { // from class: io.agora.rtc2.video.VideoCaptureScreen.1
            @Override // android.media.projection.MediaProjection.Callback
            public void onStop() {
                Logging.m137320w(VideoCaptureScreen.TAG, "media projection stopped");
            }
        };
        this.mWaitForDeviceClosedConditionVariable = new ConditionVariable();
        this.lastRotation = -1;
        this.mMediaProjectionPermissionResultData = intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createVirtualDisplay() {
        ISurfaceTextureHelper iSurfaceTextureHelper = this.mSurfaceTextureHelper;
        if (iSurfaceTextureHelper == null || this.mMediaProjection == null) {
            return;
        }
        iSurfaceTextureHelper.setTextureSize(this.mWidth, this.mHeight);
        this.mVirtualDisplay = this.mMediaProjection.createVirtualDisplay("WebRTC_ScreenCapture", this.mWidth, this.mHeight, 400, 3, new Surface(this.mSurfaceTextureHelper.getSurfaceTexture()), null, null);
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public boolean allocate(@NonNull VideoCaptureFormat videoCaptureFormat) {
        int i11;
        Logging.m137316d(TAG, String.format(Locale.US, "allocate: requested (%d x %d) %d", Integer.valueOf(videoCaptureFormat.mWidth), Integer.valueOf(videoCaptureFormat.mHeight), Integer.valueOf(videoCaptureFormat.mFramerate)));
        int i12 = videoCaptureFormat.mFramerate;
        if (i12 <= 0) {
            throw new IllegalArgumentException("invalid frame rate");
        }
        this.mFramerate = i12;
        int i13 = videoCaptureFormat.mWidth;
        if (i13 == 0 || (i11 = videoCaptureFormat.mHeight) == 0) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) ContextUtils.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            this.mWidth = displayMetrics.widthPixels;
            this.mHeight = displayMetrics.heightPixels;
        } else {
            this.mWidth = i13;
            this.mHeight = i11;
        }
        this.mCaptureFormat = new VideoCaptureFormat(this.mWidth, this.mHeight, videoCaptureFormat.getFramerate(), videoCaptureFormat.getPixelFormat());
        this.mMediaProjectionManager = (MediaProjectionManager) ContextUtils.getApplicationContext().getSystemService("media_projection");
        return true;
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public void deallocate() {
        Logging.m137316d(TAG, "deallocate()");
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public void stopCaptureAndBlockUntilStopped() {
        Logging.m137316d(TAG, "stopCaptureAndBlockUntilStopped()");
        ISurfaceTextureHelper iSurfaceTextureHelper = this.mSurfaceTextureHelper;
        if (iSurfaceTextureHelper == null) {
            return;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(iSurfaceTextureHelper.getHandler(), new Runnable() { // from class: io.agora.rtc2.video.VideoCaptureScreen.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                VideoCaptureScreen.this.mSurfaceTextureHelper.stopListening();
                if (VideoCaptureScreen.this.mVirtualDisplay != null) {
                    VideoCaptureScreen.this.mVirtualDisplay.release();
                    VideoCaptureScreen.this.mVirtualDisplay = null;
                }
                if (VideoCaptureScreen.this.mMediaProjection != null) {
                    VideoCaptureScreen.this.mMediaProjection.unregisterCallback(VideoCaptureScreen.this.mMediaProjectionCallback);
                    try {
                        try {
                            VideoCaptureScreen.this.mMediaProjection.stop();
                        } catch (Exception e11) {
                            Logging.m137317e(VideoCaptureScreen.TAG, "Exception when stopCaptureAndBlockUntilStopped: " + e11.getMessage());
                        }
                        VideoCaptureScreen.this.mMediaProjection = null;
                    } catch (Throwable th2) {
                        VideoCaptureScreen.this.mMediaProjection = null;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
                VideoCaptureScreen.this.mWaitForDeviceClosedConditionVariable.open();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        this.mWaitForDeviceClosedConditionVariable.block();
    }

    @Override // io.agora.base.internal.video.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        int deviceRotation = getDeviceRotation();
        if (this.lastRotation != deviceRotation) {
            this.lastRotation = deviceRotation;
            changeCaptureFormat(this.mHeight, this.mWidth, 15);
        }
        onFrameCaptured(videoFrame);
    }

    @Override // io.agora.rtc2.video.VideoCapture, io.agora.base.internal.video.SurfaceTextureHelper.IVideoCapture
    public void onFrameDropped(int i11) {
        super.onFrameDropped(i11);
    }

    @Override // io.agora.rtc2.video.IVideoCapture
    public boolean startCaptureMaybeAsync() {
        Logging.m137316d(TAG, "startCaptureMaybeAsync()");
        try {
            MediaProjection mediaProjection = this.mMediaProjectionManager.getMediaProjection(-1, this.mMediaProjectionPermissionResultData);
            this.mMediaProjection = mediaProjection;
            if (mediaProjection == null) {
                Logging.m137317e(TAG, "getMediaProjection error. invalid mediaProjectionPermissionResultData");
                return false;
            }
            if (this.mSurfaceTextureHelper == null) {
                Logging.m137317e(TAG, "SurfaceTextureHelper null");
                return false;
            }
            this.lastRotation = getDeviceRotation();
            this.mMediaProjection.registerCallback(this.mMediaProjectionCallback, this.mSurfaceTextureHelper.getHandler());
            createVirtualDisplay();
            ((TimerSurfaceTextureHelper) this.mSurfaceTextureHelper).setFrameRate(this.mFramerate);
            this.mSurfaceTextureHelper.startListening(this);
            return true;
        } catch (IllegalStateException e11) {
            Logging.m137318e(TAG, "Failed to getMediaProjection, IllegalStateException!", e11);
            return false;
        } catch (SecurityException e12) {
            Logging.m137318e(TAG, "Failed to getMediaProjection, you should start a foreground service before capture screen!", e12);
            return false;
        }
    }
}
