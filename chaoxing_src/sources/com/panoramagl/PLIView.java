package com.panoramagl;

import android.app.Activity;
import android.opengl.GLSurfaceView;
import com.panoramagl.downloaders.PLIFileDownloaderManager;
import com.panoramagl.enumerations.PLTouchStatus;
import com.panoramagl.ios.enumerations.UIDeviceOrientation;
import com.panoramagl.ios.structs.CGPoint;
import com.panoramagl.ios.structs.CGRect;
import com.panoramagl.ios.structs.CGSize;
import com.panoramagl.loaders.PLILoader;
import com.panoramagl.transitions.PLITransition;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLIView {
    void clear();

    float getAccelerometerInterval();

    float getAccelerometerSensitivity();

    Activity getActivity();

    int getAnimationFrameInterval();

    float getAnimationInterval();

    PLICamera getCamera();

    UIDeviceOrientation getCurrentDeviceOrientation();

    PLITransition getCurrentTransition();

    PLIFileDownloaderManager getDownloadManager();

    CGPoint getEndPoint();

    GL10 getGLContext();

    GLSurfaceView getGLSurfaceView();

    float getInertiaInterval();

    PLViewListener getListener();

    int getMinDistanceToEnableDrawing();

    int getMinDistanceToEnableScrolling();

    int getNumberOfTouchesForReset();

    PLIPanorama getPanorama();

    CGSize getRenderingSize();

    CGRect getRenderingViewport();

    float getShakeThreshold();

    CGSize getSize();

    CGPoint getStartPoint();

    PLTouchStatus getTouchStatus();

    boolean hideProgressBar();

    boolean isAccelerometerEnabled();

    boolean isAccelerometerLeftRightEnabled();

    boolean isAccelerometerUpDownEnabled();

    boolean isAnimating();

    boolean isInertiaEnabled();

    boolean isLocked();

    boolean isProgressBarVisible();

    boolean isRendererCreated();

    boolean isResetEnabled();

    boolean isScrollingEnabled();

    boolean isShakeResetEnabled();

    boolean isValidForCameraAnimation();

    boolean isValidForFov();

    boolean isValidForInertia();

    boolean isValidForScrolling();

    boolean isValidForSensorialRotation();

    boolean isValidForTouch();

    boolean isValidForTransition();

    void load(PLILoader pLILoader);

    void load(PLILoader pLILoader, boolean z11);

    void load(PLILoader pLILoader, boolean z11, PLITransition pLITransition);

    void load(PLILoader pLILoader, boolean z11, PLITransition pLITransition, float f11, float f12);

    boolean reset();

    boolean reset(boolean z11);

    void setAccelerometerEnabled(boolean z11);

    void setAccelerometerInterval(float f11);

    void setAccelerometerLeftRightEnabled(boolean z11);

    void setAccelerometerSensitivity(float f11);

    void setAccelerometerUpDownEnabled(boolean z11);

    void setAnimationFrameInterval(int i11);

    void setAnimationInterval(float f11);

    void setCamera(PLICamera pLICamera);

    void setEndPoint(CGPoint cGPoint);

    void setInertiaEnabled(boolean z11);

    void setInertiaInterval(float f11);

    void setListener(PLViewListener pLViewListener);

    void setLocked(boolean z11);

    void setMinDistanceToEnableDrawing(int i11);

    void setMinDistanceToEnableScrolling(int i11);

    void setNumberOfTouchesForReset(int i11);

    void setPanorama(PLIPanorama pLIPanorama);

    void setResetEnabled(boolean z11);

    void setScrollingEnabled(boolean z11);

    void setShakeResetEnabled(boolean z11);

    void setShakeThreshold(float f11);

    void setStartPoint(CGPoint cGPoint);

    boolean showProgressBar();

    boolean startAnimation();

    boolean startSensorialRotation();

    boolean startTransition(PLITransition pLITransition, PLIPanorama pLIPanorama);

    boolean stopAnimation();

    boolean stopSensorialRotation();

    boolean stopTransition();

    boolean updateInitialSensorialRotation();
}
