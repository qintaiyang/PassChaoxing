package com.panoramagl;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.panoramagl.computation.PLMath;
import com.panoramagl.downloaders.PLFileDownloaderManager;
import com.panoramagl.downloaders.PLIFileDownloaderManager;
import com.panoramagl.enumerations.PLCameraAnimationType;
import com.panoramagl.enumerations.PLSensorialRotationType;
import com.panoramagl.enumerations.PLTouchEventType;
import com.panoramagl.enumerations.PLTouchStatus;
import com.panoramagl.ios.NSTimer;
import com.panoramagl.ios.UITouch;
import com.panoramagl.ios.enumerations.UIDeviceOrientation;
import com.panoramagl.ios.structs.CGPoint;
import com.panoramagl.ios.structs.CGRect;
import com.panoramagl.ios.structs.CGSize;
import com.panoramagl.ios.structs.UIAcceleration;
import com.panoramagl.loaders.PLILoader;
import com.panoramagl.loaders.PLLoaderListener;
import com.panoramagl.structs.PLPosition;
import com.panoramagl.structs.PLRange;
import com.panoramagl.structs.PLRotation;
import com.panoramagl.structs.PLShakeData;
import com.panoramagl.transitions.PLITransition;
import com.panoramagl.transitions.PLTransitionListener;
import com.panoramagl.utils.PLLog;
import com.umeng.analytics.pro.C30777bt;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLManager implements PLIView, SensorEventListener, GestureDetector.OnDoubleTapListener {
    private static final int kMaxTouches = 10;
    private Activity activity;
    private int layoutId;
    private float mAccelerometerInterval;
    private float mAccelerometerPitch;
    private float mAccelerometerSensitivity;
    private int mAnimationFrameInterval;
    private float mAnimationInterval;
    private NSTimer mAnimationTimer;
    private CGPoint mAuxiliarEndPoint;
    private CGPoint mAuxiliarStartPoint;
    private ViewGroup mContentLayout;
    private UIDeviceOrientation mCurrentDeviceOrientation;
    private List<UITouch> mCurrentTouches;
    private PLITransition mCurrentTransition;
    private CGPoint mEndPoint;
    private PLIFileDownloaderManager mFileDownloaderManager;
    private float mFirstAccelerometerPitch;
    private float mFirstMagneticHeading;
    private int mFovCounter;
    private float mFovDistance;
    private GL10 mGLContext;
    private GLSurfaceView mGLSurfaceView;
    private GestureDetector mGestureDetector;
    private long mGyroscopeLastTime;
    private float mGyroscopeRotationX;
    private float mGyroscopeRotationY;
    private boolean mHasFirstAccelerometerPitch;
    private boolean mHasFirstGyroscopePitch;
    private boolean mHasFirstMagneticHeading;
    private float mInertiaInterval;
    private float mInertiaStepValue;
    private NSTimer mInertiaTimer;
    private PLInternalCameraListener mInternalCameraListener;
    private List<UITouch> mInternalTouches;
    private boolean mIsAccelerometerEnabled;
    private boolean mIsAccelerometerLeftRightEnabled;
    private boolean mIsAccelerometerUpDownEnabled;
    private boolean mIsAnimating;
    private boolean mIsInertiaEnabled;
    private boolean mIsRendererCreated;
    private boolean mIsResetEnabled;
    private boolean mIsScrollingEnabled;
    private boolean mIsShakeResetEnabled;
    private boolean mIsValidForCameraAnimation;
    private boolean mIsValidForFov;
    private boolean mIsValidForInertia;
    private boolean mIsValidForScrolling;
    private boolean mIsValidForSensorialRotation;
    private boolean mIsValidForTouch;
    private boolean mIsValidForTransition;
    private float mLastAccelerometerPitch;
    private float mLastMagneticHeading;
    private PLViewListener mListener;
    private int[] mLocation;
    private float mMagneticHeading;
    private View mMainView;
    private int mMinDistanceToEnableDrawing;
    private int mMinDistanceToEnableScrolling;
    private int mNumberOfTouchesForReset;
    private PLIPanorama mPanorama;
    private ProgressBar mProgressBar;
    private PLIRenderer mRenderer;
    private SensorManager mSensorManager;
    private float[] mSensorialRotationAccelerometerData;
    private float[] mSensorialRotationOrientationData;
    private float[] mSensorialRotationRotationMatrix;
    private boolean mSensorialRotationThresholdFlag;
    private long mSensorialRotationThresholdTimestamp;
    private PLSensorialRotationType mSensorialRotationType;
    private PLShakeData mShakeData;
    private float mShakeThreshold;
    private CGPoint mStartPoint;
    private UIAcceleration mTempAcceleration;
    private CGSize mTempRenderingSize;
    private CGRect mTempRenderingViewport;
    private CGSize mTempSize;
    private PLTouchStatus mTouchStatus;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PLInternalCameraListener implements PLCameraListener, PLIReleaseView {
        private PLManager mView;

        public void finalize() throws Throwable {
            this.mView = null;
            super.finalize();
        }

        @Override // com.panoramagl.PLIReleaseView
        public void releaseView() {
            this.mView = null;
        }

        public PLInternalCameraListener(PLManager pLManager) {
            this.mView = pLManager;
        }

        @Override // com.panoramagl.PLCameraListener
        public void didBeginAnimation(Object obj, PLICamera pLICamera, PLCameraAnimationType pLCameraAnimationType) {
            if (C298548.$SwitchMap$com$panoramagl$enumerations$PLCameraAnimationType[pLCameraAnimationType.ordinal()] == 1) {
                this.mView.setValidForCameraAnimation(true);
            }
            PLViewListener listener = this.mView.getListener();
            if (listener != null) {
                listener.onDidBeginCameraAnimation(this.mView, obj, pLICamera, pLCameraAnimationType);
            }
        }

        @Override // com.panoramagl.PLCameraListener
        public void didEndAnimation(Object obj, PLICamera pLICamera, PLCameraAnimationType pLCameraAnimationType) {
            if (C298548.$SwitchMap$com$panoramagl$enumerations$PLCameraAnimationType[pLCameraAnimationType.ordinal()] == 1) {
                this.mView.setValidForCameraAnimation(false);
            }
            PLViewListener listener = this.mView.getListener();
            if (listener != null) {
                listener.onDidEndCameraAnimation(this.mView, obj, pLICamera, pLCameraAnimationType);
            }
        }

        @Override // com.panoramagl.PLCameraListener
        public void didFov(Object obj, PLICamera pLICamera, float f11, boolean z11) {
            PLViewListener listener = this.mView.getListener();
            if (listener != null) {
                listener.onDidFovCamera(this.mView, obj, pLICamera, f11, z11);
            }
        }

        @Override // com.panoramagl.PLCameraListener
        public void didLookAt(Object obj, PLICamera pLICamera, float f11, float f12, boolean z11) {
            PLManager pLManager = this.mView;
            if (obj != pLManager) {
                pLManager.updateInitialSensorialRotation();
            }
            PLViewListener listener = this.mView.getListener();
            if (listener != null) {
                listener.onDidLookAtCamera(this.mView, obj, pLICamera, f11, f12, z11);
            }
        }

        @Override // com.panoramagl.PLCameraListener
        public void didReset(Object obj, PLICamera pLICamera) {
            PLManager pLManager = this.mView;
            if (obj != pLManager) {
                pLManager.updateInitialSensorialRotation();
            }
            PLViewListener listener = this.mView.getListener();
            if (listener != null) {
                listener.onDidResetCamera(this.mView, obj, pLICamera);
            }
        }

        @Override // com.panoramagl.PLCameraListener
        public void didRotate(Object obj, PLICamera pLICamera, float f11, float f12, float f13) {
            PLManager pLManager = this.mView;
            if (obj != pLManager) {
                pLManager.updateInitialSensorialRotation();
            }
            PLViewListener listener = this.mView.getListener();
            if (listener != null) {
                listener.onDidRotateCamera(this.mView, obj, pLICamera, f11, f12, f13);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PLSurfaceView extends GLSurfaceView {
        public PLSurfaceView(Context context, GLSurfaceView.Renderer renderer) {
            super(context);
            setRenderer(renderer);
            setRenderMode(0);
        }
    }

    public CGPoint getLocationOfFirstTouch(List<UITouch> list) {
        return list.get(0).locationInView(this.mGLSurfaceView);
    }

    public List<UITouch> getTouches(MotionEvent motionEvent) {
        return getTouches(motionEvent, 1);
    }

    public void initializeValues() {
        this.mIsRendererCreated = false;
        this.mIsValidForCameraAnimation = false;
        this.mInternalCameraListener = new PLInternalCameraListener(this);
        this.mAnimationInterval = 0.022222223f;
        this.mAnimationFrameInterval = 1;
        this.mIsAnimating = false;
        this.mStartPoint = CGPoint.CGPointMake(0.0f, 0.0f);
        this.mEndPoint = CGPoint.CGPointMake(0.0f, 0.0f);
        this.mAuxiliarStartPoint = CGPoint.CGPointMake(0.0f, 0.0f);
        this.mAuxiliarEndPoint = CGPoint.CGPointMake(0.0f, 0.0f);
        this.mIsAccelerometerEnabled = false;
        this.mIsAccelerometerUpDownEnabled = true;
        this.mIsAccelerometerLeftRightEnabled = true;
        this.mAccelerometerInterval = 0.033333335f;
        this.mAccelerometerSensitivity = 10.0f;
        this.mSensorialRotationType = PLSensorialRotationType.PLSensorialRotationTypeUnknow;
        this.mIsScrollingEnabled = false;
        this.mMinDistanceToEnableScrolling = 30;
        this.mMinDistanceToEnableDrawing = 10;
        this.mIsInertiaEnabled = false;
        this.mInertiaInterval = 3.0f;
        this.mIsResetEnabled = true;
        this.mIsShakeResetEnabled = false;
        this.mNumberOfTouchesForReset = 3;
        this.mShakeData = PLShakeData.PLShakeDataMake(0L);
        this.mShakeThreshold = 1300.0f;
        this.mIsValidForTransition = false;
        this.mTouchStatus = PLTouchStatus.PLTouchStatusNone;
        this.mCurrentDeviceOrientation = UIDeviceOrientation.UIDeviceOrientationPortrait;
        this.mFileDownloaderManager = new PLFileDownloaderManager();
        reset();
        setPanorama(new PLBlankPanorama());
    }

    @Override // com.panoramagl.PLIView
    public void load(PLILoader pLILoader) {
        load(pLILoader, false, null, -3.8297137E9f, -3.8297137E9f);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        touchesBegan(getTouches(motionEvent, 2), motionEvent);
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    public View onGLSurfaceViewCreated(GLSurfaceView gLSurfaceView) {
        for (int i11 = 0; i11 < 10; i11++) {
            this.mInternalTouches.add(new UITouch(gLSurfaceView, new CGPoint(0.0f, 0.0f)));
        }
        RelativeLayout relativeLayout = new RelativeLayout(this.activity);
        this.mContentLayout = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.mContentLayout.addView(gLSurfaceView, new RelativeLayout.LayoutParams(-1, -1));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        ProgressBar progressBar = new ProgressBar(this.activity);
        this.mProgressBar = progressBar;
        progressBar.setIndeterminate(true);
        this.mProgressBar.setVisibility(8);
        this.mContentLayout.addView(this.mProgressBar, layoutParams);
        return onContentViewCreated(this.mContentLayout);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.panoramagl.PLIView
    public boolean reset() {
        return reset(true);
    }

    @Override // com.panoramagl.PLIView
    public void setAccelerometerInterval(float f11) {
        if (f11 <= 0.0f || this.mAccelerometerInterval == f11) {
            return;
        }
        this.mAccelerometerInterval = f11;
        deactiveAccelerometer();
        activateAccelerometer();
    }

    @Override // com.panoramagl.PLIView
    public void setAnimationFrameInterval(int i11) {
        if (i11 >= 1) {
            this.mAnimationFrameInterval = i11;
            this.mAnimationInterval = i11 * 0.033333335f;
        }
    }

    @Override // com.panoramagl.PLIView
    public void setNumberOfTouchesForReset(int i11) {
        if (i11 <= 2 || i11 > 10) {
            return;
        }
        this.mNumberOfTouchesForReset = i11;
    }

    @Override // com.panoramagl.PLIView
    public void setShakeThreshold(float f11) {
        if (f11 > 0.0f) {
            this.mShakeThreshold = f11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.panoramagl.PLManager$8 */
    public static /* synthetic */ class C298548 {
        static final /* synthetic */ int[] $SwitchMap$com$panoramagl$enumerations$PLCameraAnimationType;
        static final /* synthetic */ int[] $SwitchMap$com$panoramagl$ios$enumerations$UIDeviceOrientation;

        static {
            int[] iArr = new int[PLCameraAnimationType.values().length];
            $SwitchMap$com$panoramagl$enumerations$PLCameraAnimationType = iArr;
            try {
                iArr[PLCameraAnimationType.PLCameraAnimationTypeLookAt.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[UIDeviceOrientation.values().length];
            $SwitchMap$com$panoramagl$ios$enumerations$UIDeviceOrientation = iArr2;
            try {
                iArr2[UIDeviceOrientation.UIDeviceOrientationUnknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$panoramagl$ios$enumerations$UIDeviceOrientation[UIDeviceOrientation.UIDeviceOrientationPortrait.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$panoramagl$ios$enumerations$UIDeviceOrientation[UIDeviceOrientation.UIDeviceOrientationLandscapeLeft.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$panoramagl$ios$enumerations$UIDeviceOrientation[UIDeviceOrientation.UIDeviceOrientationLandscapeRight.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$panoramagl$ios$enumerations$UIDeviceOrientation[UIDeviceOrientation.UIDeviceOrientationPortraitUpsideDown.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public boolean activateAccelerometer() {
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null && sensorManager.registerListener(this, sensorManager.getDefaultSensor(1), (int) (this.mAccelerometerInterval * 1000.0f))) {
            return true;
        }
        PLLog.debug("PLView::activateAccelerometer", "Accelerometer sensor is not available on the device!");
        return false;
    }

    public boolean activateGyroscope() {
        SensorManager sensorManager = this.mSensorManager;
        return sensorManager != null && sensorManager.registerListener(this, sensorManager.getDefaultSensor(4), 33);
    }

    public boolean activateMagnetometer() {
        SensorManager sensorManager = this.mSensorManager;
        return sensorManager != null && sensorManager.registerListener(this, sensorManager.getDefaultSensor(2), 33);
    }

    public boolean activateOrientation() {
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null && sensorManager.registerListener(this, sensorManager.getDefaultSensor(3), 1)) {
            return true;
        }
        PLLog.debug("PLView::activateOrientation", "Orientation sensor is not available on the device!");
        return false;
    }

    @Override // com.panoramagl.PLIView
    public void clear() {
        if (this.mPanorama != null) {
            this.mFileDownloaderManager.removeAll();
            setPanorama(null);
        }
    }

    public void deactivateGyroscope() {
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this, sensorManager.getDefaultSensor(4));
        }
    }

    public void deactivateMagnetometer() {
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this, sensorManager.getDefaultSensor(2));
        }
    }

    public void deactiveAccelerometer() {
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this, sensorManager.getDefaultSensor(1));
        }
    }

    public void deactiveOrientation() {
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this, sensorManager.getDefaultSensor(3));
        }
    }

    public boolean drawView() {
        PLIPanorama pLIPanorama;
        if (!this.mIsRendererCreated || !this.mRenderer.isRunning() || (pLIPanorama = this.mPanorama) == null) {
            return false;
        }
        if (!this.mIsValidForFov) {
            pLIPanorama.getCamera().rotate(this, this.mStartPoint, this.mEndPoint);
        }
        this.mGLSurfaceView.requestRender();
        return true;
    }

    public boolean executeResetAction(List<UITouch> list) {
        if (!this.mIsResetEnabled || list.size() != this.mNumberOfTouchesForReset) {
            return false;
        }
        PLViewListener pLViewListener = this.mListener;
        if (!(pLViewListener != null ? pLViewListener.onShouldReset(this) : true)) {
            return false;
        }
        reset();
        PLViewListener pLViewListener2 = this.mListener;
        if (pLViewListener2 != null) {
            pLViewListener2.onDidReset(this);
        }
        return true;
    }

    @Override // com.panoramagl.PLIView
    public float getAccelerometerInterval() {
        return this.mAccelerometerInterval;
    }

    @Override // com.panoramagl.PLIView
    public float getAccelerometerSensitivity() {
        return this.mAccelerometerSensitivity;
    }

    @Override // com.panoramagl.PLIView
    public Activity getActivity() {
        return this.activity;
    }

    @Override // com.panoramagl.PLIView
    public int getAnimationFrameInterval() {
        return this.mAnimationFrameInterval;
    }

    @Override // com.panoramagl.PLIView
    public float getAnimationInterval() {
        return this.mAnimationInterval;
    }

    public NSTimer getAnimationTimer() {
        return this.mAnimationTimer;
    }

    public CGPoint getAuxiliarEndPoint() {
        return this.mAuxiliarEndPoint;
    }

    public CGPoint getAuxiliarStartPoint() {
        return this.mAuxiliarStartPoint;
    }

    @Override // com.panoramagl.PLIView
    public PLICamera getCamera() {
        PLIPanorama pLIPanorama = this.mPanorama;
        if (pLIPanorama != null) {
            return pLIPanorama.getCamera();
        }
        return null;
    }

    public ViewGroup getContentLayout() {
        return this.mContentLayout;
    }

    public View getContentView() {
        return this.mMainView;
    }

    @Override // com.panoramagl.PLIView
    public UIDeviceOrientation getCurrentDeviceOrientation() {
        return this.mCurrentDeviceOrientation;
    }

    @Override // com.panoramagl.PLIView
    public PLITransition getCurrentTransition() {
        return this.mCurrentTransition;
    }

    @Override // com.panoramagl.PLIView
    public PLIFileDownloaderManager getDownloadManager() {
        return this.mFileDownloaderManager;
    }

    @Override // com.panoramagl.PLIView
    public CGPoint getEndPoint() {
        return this.mEndPoint;
    }

    @Override // com.panoramagl.PLIView
    public GL10 getGLContext() {
        return this.mGLContext;
    }

    @Override // com.panoramagl.PLIView
    public GLSurfaceView getGLSurfaceView() {
        return this.mGLSurfaceView;
    }

    @Override // com.panoramagl.PLIView
    public float getInertiaInterval() {
        return this.mInertiaInterval;
    }

    @Override // com.panoramagl.PLIView
    public PLViewListener getListener() {
        return this.mListener;
    }

    @Override // com.panoramagl.PLIView
    public int getMinDistanceToEnableDrawing() {
        return this.mMinDistanceToEnableDrawing;
    }

    @Override // com.panoramagl.PLIView
    public int getMinDistanceToEnableScrolling() {
        return this.mMinDistanceToEnableScrolling;
    }

    @Override // com.panoramagl.PLIView
    public int getNumberOfTouchesForReset() {
        return this.mNumberOfTouchesForReset;
    }

    @Override // com.panoramagl.PLIView
    public PLIPanorama getPanorama() {
        return this.mPanorama;
    }

    public ProgressBar getProgressBar() {
        return this.mProgressBar;
    }

    public PLIRenderer getRenderer() {
        return this.mRenderer;
    }

    @Override // com.panoramagl.PLIView
    public CGSize getRenderingSize() {
        PLIRenderer pLIRenderer = this.mRenderer;
        return pLIRenderer != null ? this.mTempRenderingSize.setValues(pLIRenderer.getSize()) : this.mTempRenderingSize.reset();
    }

    @Override // com.panoramagl.PLIView
    public CGRect getRenderingViewport() {
        PLIRenderer pLIRenderer = this.mRenderer;
        return pLIRenderer != null ? this.mTempRenderingViewport.setValues(pLIRenderer.getViewport()) : this.mTempRenderingViewport.reset();
    }

    public SensorManager getSensorManager() {
        return this.mSensorManager;
    }

    public PLSensorialRotationType getSensorialRotationType() {
        return this.mSensorialRotationType;
    }

    @Override // com.panoramagl.PLIView
    public float getShakeThreshold() {
        return this.mShakeThreshold;
    }

    @Override // com.panoramagl.PLIView
    public CGSize getSize() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return this.mTempSize.setValues(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    @Override // com.panoramagl.PLIView
    public CGPoint getStartPoint() {
        return this.mStartPoint;
    }

    @Override // com.panoramagl.PLIView
    public PLTouchStatus getTouchStatus() {
        return this.mTouchStatus;
    }

    public List<UITouch> getTouches(MotionEvent motionEvent, int i11) {
        this.mGLSurfaceView.getLocationOnScreen(this.mLocation);
        int[] iArr = this.mLocation;
        int i12 = iArr[1];
        int i13 = iArr[0];
        this.mCurrentTouches.clear();
        int iMin = Math.min(motionEvent.getPointerCount(), 10);
        for (int i14 = 0; i14 < iMin; i14++) {
            UITouch uITouch = this.mInternalTouches.get(i14);
            uITouch.setPosition(motionEvent.getX(i14) - i13, motionEvent.getY(i14) - i12);
            uITouch.setTapCount(i11);
            this.mCurrentTouches.add(uITouch);
        }
        return this.mCurrentTouches;
    }

    @Override // com.panoramagl.PLIView
    public boolean hideProgressBar() {
        ProgressBar progressBar = this.mProgressBar;
        if (progressBar == null || progressBar.getVisibility() != 0) {
            return false;
        }
        this.mProgressBar.setVisibility(8);
        return true;
    }

    @Override // com.panoramagl.PLIView
    public boolean isAccelerometerEnabled() {
        return this.mIsAccelerometerEnabled;
    }

    @Override // com.panoramagl.PLIView
    public boolean isAccelerometerLeftRightEnabled() {
        return this.mIsAccelerometerLeftRightEnabled;
    }

    @Override // com.panoramagl.PLIView
    public boolean isAccelerometerUpDownEnabled() {
        return this.mIsAccelerometerUpDownEnabled;
    }

    @Override // com.panoramagl.PLIView
    public boolean isAnimating() {
        return this.mIsAnimating;
    }

    @Override // com.panoramagl.PLIView
    public boolean isInertiaEnabled() {
        return this.mIsInertiaEnabled;
    }

    @Override // com.panoramagl.PLIView
    public boolean isLocked() {
        PLIPanorama pLIPanorama = this.mPanorama;
        if (pLIPanorama != null) {
            return pLIPanorama.isLocked();
        }
        return true;
    }

    @Override // com.panoramagl.PLIView
    public boolean isProgressBarVisible() {
        ProgressBar progressBar = this.mProgressBar;
        return (progressBar == null || progressBar.getVisibility() == 8) ? false : true;
    }

    @Override // com.panoramagl.PLIView
    public boolean isRendererCreated() {
        return this.mIsRendererCreated;
    }

    @Override // com.panoramagl.PLIView
    public boolean isResetEnabled() {
        return this.mIsResetEnabled;
    }

    @Override // com.panoramagl.PLIView
    public boolean isScrollingEnabled() {
        return this.mIsScrollingEnabled;
    }

    @Override // com.panoramagl.PLIView
    public boolean isShakeResetEnabled() {
        return this.mIsShakeResetEnabled;
    }

    @Override // com.panoramagl.PLIView
    public boolean isValidForCameraAnimation() {
        return this.mIsValidForCameraAnimation;
    }

    @Override // com.panoramagl.PLIView
    public boolean isValidForFov() {
        return this.mIsValidForFov;
    }

    @Override // com.panoramagl.PLIView
    public boolean isValidForInertia() {
        return this.mIsValidForInertia;
    }

    @Override // com.panoramagl.PLIView
    public boolean isValidForScrolling() {
        return this.mIsValidForScrolling;
    }

    @Override // com.panoramagl.PLIView
    public boolean isValidForSensorialRotation() {
        return this.mIsValidForSensorialRotation;
    }

    @Override // com.panoramagl.PLIView
    public boolean isValidForTouch() {
        return this.mIsValidForTouch;
    }

    @Override // com.panoramagl.PLIView
    public boolean isValidForTransition() {
        return this.mIsValidForTransition;
    }

    @Override // com.panoramagl.PLIView
    public void load(PLILoader pLILoader, boolean z11) {
        load(pLILoader, z11, null, -3.8297137E9f, -3.8297137E9f);
    }

    public View onContentViewCreated(View view) {
        ViewGroup viewGroup = (ViewGroup) this.activity.getLayoutInflater().inflate(this.layoutId, (ViewGroup) null);
        viewGroup.addView(view, 0);
        return viewGroup;
    }

    public void onCreate() {
        try {
            this.mSensorManager = (SensorManager) this.activity.getSystemService(C30777bt.f117979ac);
            this.mGestureDetector = new GestureDetector(this.activity, new GestureDetector.SimpleOnGestureListener() { // from class: com.panoramagl.PLManager.7
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    return PLManager.this.onDoubleTap(motionEvent);
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                    return PLManager.this.onDoubleTapEvent(motionEvent);
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    return PLManager.this.onSingleTapConfirmed(motionEvent);
                }
            });
            this.mTempRenderingViewport = new CGRect();
            this.mTempRenderingSize = new CGSize();
            this.mTempSize = new CGSize();
            this.mTempAcceleration = new UIAcceleration();
            this.mInternalTouches = new ArrayList(10);
            this.mCurrentTouches = new ArrayList(10);
            this.mLocation = new int[2];
            initializeValues();
        } catch (Throwable th2) {
            PLLog.error("PLView::onCreate", th2);
        }
    }

    public void onResume() {
        if (this.mIsRendererCreated && this.mPanorama != null) {
            startAnimation();
        }
        activateOrientation();
        activateAccelerometer();
        if (this.mIsValidForSensorialRotation) {
            updateInitialSensorialRotation();
            PLSensorialRotationType pLSensorialRotationType = this.mSensorialRotationType;
            if (pLSensorialRotationType == PLSensorialRotationType.PLSensorialRotationTypeGyroscope) {
                activateGyroscope();
            } else if (pLSensorialRotationType == PLSensorialRotationType.PLSensorialRotationTypeAccelerometerAndMagnetometer) {
                this.mSensorialRotationThresholdTimestamp = System.currentTimeMillis() + 1000;
                activateMagnetometer();
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        float[] fArr2 = sensorEvent.values;
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            if (this.mIsRendererCreated && this.mRenderer.isRunning() && !this.mIsValidForTransition) {
                float[] fArr3 = this.mSensorialRotationAccelerometerData;
                if (fArr3 != null) {
                    fArr3[0] = fArr2[0];
                    fArr3[1] = fArr2[1];
                    fArr3[2] = fArr2[2];
                }
                accelerometer(sensorEvent, this.mTempAcceleration.setValues(fArr2));
                return;
            }
            return;
        }
        if (type == 2) {
            if (this.mIsRendererCreated && this.mRenderer.isRunning() && !this.mIsValidForTransition && this.mIsValidForSensorialRotation && this.mSensorialRotationType == PLSensorialRotationType.PLSensorialRotationTypeAccelerometerAndMagnetometer && (fArr = this.mSensorialRotationAccelerometerData) != null) {
                if (!this.mSensorialRotationThresholdFlag) {
                    if (this.mSensorialRotationThresholdTimestamp == 0) {
                        this.mSensorialRotationThresholdTimestamp = System.currentTimeMillis();
                        return;
                    } else {
                        if (System.currentTimeMillis() - this.mSensorialRotationThresholdTimestamp >= 150) {
                            this.mSensorialRotationThresholdFlag = true;
                            return;
                        }
                        return;
                    }
                }
                SensorManager.getRotationMatrix(this.mSensorialRotationRotationMatrix, null, fArr, fArr2);
                float[] fArr4 = this.mSensorialRotationRotationMatrix;
                SensorManager.remapCoordinateSystem(fArr4, 1, 3, fArr4);
                SensorManager.getOrientation(this.mSensorialRotationRotationMatrix, this.mSensorialRotationOrientationData);
                float[] fArr5 = this.mSensorialRotationOrientationData;
                float f11 = fArr5[0] * 57.295776f;
                float f12 = (-fArr5[1]) * 57.295776f;
                if (!this.mHasFirstMagneticHeading) {
                    float f13 = this.mPanorama.getCamera().getLookAtRotation().yaw;
                    this.mFirstMagneticHeading = f11 - f13;
                    this.mMagneticHeading = f13;
                    this.mLastMagneticHeading = f13;
                    this.mHasFirstMagneticHeading = true;
                } else if ((f12 >= 0.0f && f12 < 50.0f) || (f12 < 0.0f && f12 > -50.0f)) {
                    float f14 = f11 - this.mFirstMagneticHeading;
                    float f15 = f14 - this.mLastMagneticHeading;
                    if (Math.abs(f15) > 100.0f) {
                        this.mLastMagneticHeading = f14;
                        this.mMagneticHeading += f15 >= 0.0f ? 360.0f : -360.0f;
                    } else {
                        float f16 = this.mLastMagneticHeading;
                        if ((f14 > f16 && f14 - 5.0f > f16) || (f14 < f16 && f14 + 5.0f < f16)) {
                            this.mLastMagneticHeading = f14;
                        }
                    }
                }
                if (this.mHasFirstAccelerometerPitch) {
                    float f17 = f12 - this.mFirstAccelerometerPitch;
                    float f18 = this.mLastAccelerometerPitch;
                    if ((f17 > f18 && f17 - 5.0f > f18) || (f17 < f18 && 5.0f + f17 < f18)) {
                        this.mLastAccelerometerPitch = f17;
                    }
                } else {
                    float f19 = this.mPanorama.getCamera().getLookAtRotation().pitch;
                    this.mFirstAccelerometerPitch = f12 - f19;
                    this.mAccelerometerPitch = f19;
                    this.mLastAccelerometerPitch = f19;
                    this.mHasFirstAccelerometerPitch = true;
                }
                doSimulatedGyroUpdate();
                return;
            }
            return;
        }
        if (type == 3) {
            UIDeviceOrientation uIDeviceOrientation = this.mCurrentDeviceOrientation;
            int i11 = this.activity.getResources().getConfiguration().orientation;
            if (i11 == 1) {
                int orientation = this.activity.getWindowManager().getDefaultDisplay().getOrientation();
                if (orientation == 0 || orientation == 1) {
                    uIDeviceOrientation = UIDeviceOrientation.UIDeviceOrientationPortrait;
                } else if (orientation == 2 || orientation == 3) {
                    uIDeviceOrientation = UIDeviceOrientation.UIDeviceOrientationPortraitUpsideDown;
                }
            } else if (i11 == 2) {
                int orientation2 = this.activity.getWindowManager().getDefaultDisplay().getOrientation();
                if (orientation2 == 0 || orientation2 == 1) {
                    uIDeviceOrientation = UIDeviceOrientation.UIDeviceOrientationLandscapeLeft;
                } else if (orientation2 == 2 || orientation2 == 3) {
                    uIDeviceOrientation = UIDeviceOrientation.UIDeviceOrientationLandscapeRight;
                }
            }
            UIDeviceOrientation uIDeviceOrientation2 = this.mCurrentDeviceOrientation;
            if (uIDeviceOrientation2 != uIDeviceOrientation) {
                if (this.mIsValidForSensorialRotation && this.mSensorialRotationType == PLSensorialRotationType.PLSensorialRotationTypeGyroscope) {
                    updateGyroscopeRotationByOrientation(uIDeviceOrientation2, uIDeviceOrientation);
                }
                this.mCurrentDeviceOrientation = uIDeviceOrientation;
                return;
            }
            return;
        }
        if (type == 4 && this.mIsRendererCreated && this.mRenderer.isRunning() && !this.mIsValidForTransition) {
            if (this.mHasFirstGyroscopePitch) {
                if (this.mGyroscopeLastTime != 0) {
                    float f21 = (sensorEvent.timestamp - r11) * 1.0E-9f;
                    if (f21 > 1.0d) {
                        f21 = 0.025f;
                    }
                    this.mGyroscopeRotationX += fArr2[0] * f21;
                    this.mGyroscopeRotationY += fArr2[1] * f21;
                    int i12 = C298548.$SwitchMap$com$panoramagl$ios$enumerations$UIDeviceOrientation[this.mCurrentDeviceOrientation.ordinal()];
                    if (i12 == 1 || i12 == 2) {
                        doGyroUpdate(this.mGyroscopeRotationX * 57.295776f, (-this.mGyroscopeRotationY) * 57.295776f);
                    } else if (i12 == 3) {
                        doGyroUpdate((-this.mGyroscopeRotationY) * 57.295776f, (-this.mGyroscopeRotationX) * 57.295776f);
                    } else if (i12 == 4) {
                        doGyroUpdate(this.mGyroscopeRotationY * 57.295776f, this.mGyroscopeRotationX * 57.295776f);
                    } else if (i12 == 5) {
                        doGyroUpdate((-this.mGyroscopeRotationX) * 57.295776f, this.mGyroscopeRotationY * 57.295776f);
                    }
                }
            } else {
                PLRotation lookAtRotation = this.mPanorama.getCamera().getLookAtRotation();
                int i13 = C298548.$SwitchMap$com$panoramagl$ios$enumerations$UIDeviceOrientation[this.mCurrentDeviceOrientation.ordinal()];
                if (i13 == 1 || i13 == 2) {
                    this.mGyroscopeRotationX = lookAtRotation.pitch * 0.017453292f;
                    this.mGyroscopeRotationY = (-lookAtRotation.yaw) * 0.017453292f;
                } else if (i13 == 3) {
                    this.mGyroscopeRotationX = (-lookAtRotation.yaw) * 0.017453292f;
                    this.mGyroscopeRotationY = (-lookAtRotation.pitch) * 0.017453292f;
                } else if (i13 == 4) {
                    this.mGyroscopeRotationX = lookAtRotation.yaw * 0.017453292f;
                    this.mGyroscopeRotationY = lookAtRotation.pitch * 0.017453292f;
                } else if (i13 == 5) {
                    this.mGyroscopeRotationX = (-lookAtRotation.pitch) * 0.017453292f;
                    this.mGyroscopeRotationY = lookAtRotation.yaw * 0.017453292f;
                }
                this.mHasFirstGyroscopePitch = true;
            }
            this.mGyroscopeLastTime = sensorEvent.timestamp;
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.mIsRendererCreated || !this.mRenderer.isRunning() || this.mIsValidForTransition) {
            return false;
        }
        if (this.mGestureDetector.onTouchEvent(motionEvent)) {
            return true;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    touchesMoved(getTouches(motionEvent), motionEvent);
                    return true;
                }
                if (action != 5) {
                    if (action != 6) {
                        return false;
                    }
                }
            }
            touchesEnded(getTouches(motionEvent), motionEvent);
            return true;
        }
        touchesBegan(getTouches(motionEvent), motionEvent);
        return true;
    }

    @Override // com.panoramagl.PLIView
    public boolean reset(boolean z11) {
        PLIPanorama pLIPanorama;
        if (this.mIsValidForTransition) {
            return false;
        }
        stopInertia();
        this.mIsValidForTouch = false;
        this.mIsValidForInertia = false;
        this.mIsValidForScrolling = false;
        this.mIsValidForFov = false;
        this.mStartPoint.setValues(this.mEndPoint.setValues(0.0f, 0.0f));
        this.mAuxiliarStartPoint.setValues(this.mAuxiliarEndPoint.setValues(0.0f, 0.0f));
        this.mFovCounter = 0;
        this.mFovDistance = 0.0f;
        if (z11 && (pLIPanorama = this.mPanorama) != null) {
            pLIPanorama.getCamera().reset(this);
        }
        updateInitialSensorialRotation();
        return true;
    }

    public boolean resetWithShake(UIAcceleration uIAcceleration) {
        boolean z11 = false;
        if (this.mIsShakeResetEnabled && this.mIsResetEnabled && !isLocked() && !this.mIsValidForCameraAnimation && !this.mIsValidForTransition) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            PLShakeData pLShakeData = this.mShakeData;
            long j11 = pLShakeData.lastTime;
            if (jCurrentTimeMillis - j11 > 100) {
                long j12 = jCurrentTimeMillis - j11;
                pLShakeData.lastTime = jCurrentTimeMillis;
                pLShakeData.shakePosition.setValues(uIAcceleration);
                PLShakeData pLShakeData2 = this.mShakeData;
                PLPosition pLPosition = pLShakeData2.shakePosition;
                float f11 = pLPosition.f113216x + pLPosition.f113217y + pLPosition.f113218z;
                PLPosition pLPosition2 = pLShakeData2.shakeLastPosition;
                if ((Math.abs(((f11 - pLPosition2.f113216x) - pLPosition2.f113217y) - pLPosition2.f113218z) / j12) * 10000.0f > this.mShakeThreshold) {
                    PLViewListener pLViewListener = this.mListener;
                    if (pLViewListener != null ? pLViewListener.onShouldReset(this) : true) {
                        reset();
                        PLViewListener pLViewListener2 = this.mListener;
                        if (pLViewListener2 != null) {
                            pLViewListener2.onDidReset(this);
                        }
                        z11 = true;
                    }
                }
                PLShakeData pLShakeData3 = this.mShakeData;
                pLShakeData3.shakeLastPosition.setValues(pLShakeData3.shakePosition);
            }
        }
        return z11;
    }

    @Override // com.panoramagl.PLIView
    public void setAccelerometerEnabled(boolean z11) {
        this.mIsAccelerometerEnabled = z11;
    }

    @Override // com.panoramagl.PLIView
    public void setAccelerometerLeftRightEnabled(boolean z11) {
        this.mIsAccelerometerLeftRightEnabled = z11;
    }

    @Override // com.panoramagl.PLIView
    public void setAccelerometerSensitivity(float f11) {
        this.mAccelerometerSensitivity = PLMath.valueInRange(f11, PLRange.PLRangeMake(1.0f, 10.0f));
    }

    @Override // com.panoramagl.PLIView
    public void setAccelerometerUpDownEnabled(boolean z11) {
        this.mIsAccelerometerUpDownEnabled = z11;
    }

    @Override // com.panoramagl.PLIView
    public void setAnimationInterval(float f11) {
        this.mAnimationInterval = f11;
    }

    public void setAnimationTimer(NSTimer nSTimer) {
        NSTimer nSTimer2 = this.mAnimationTimer;
        if (nSTimer2 != null) {
            nSTimer2.invalidate();
            this.mAnimationTimer = null;
        }
        this.mAnimationTimer = nSTimer;
    }

    public void setAuxiliarEndPoint(CGPoint cGPoint) {
        if (cGPoint != null) {
            this.mAuxiliarEndPoint.setValues(cGPoint);
        }
    }

    public void setAuxiliarStartPoint(CGPoint cGPoint) {
        if (cGPoint != null) {
            this.mAuxiliarStartPoint.setValues(cGPoint);
        }
    }

    @Override // com.panoramagl.PLIView
    public void setCamera(PLICamera pLICamera) {
        PLIPanorama pLIPanorama = this.mPanorama;
        if (pLIPanorama == null || pLICamera == null) {
            return;
        }
        pLIPanorama.setCamera(pLICamera);
    }

    public void setContentView(int i11) {
        this.layoutId = i11;
    }

    public void setCurrentTransition(PLITransition pLITransition) {
        this.mCurrentTransition = pLITransition;
    }

    @Override // com.panoramagl.PLIView
    public void setEndPoint(CGPoint cGPoint) {
        if (cGPoint != null) {
            this.mEndPoint.setValues(cGPoint);
        }
    }

    @Override // com.panoramagl.PLIView
    public void setInertiaEnabled(boolean z11) {
        this.mIsInertiaEnabled = z11;
    }

    @Override // com.panoramagl.PLIView
    public void setInertiaInterval(float f11) {
        this.mInertiaInterval = f11;
    }

    @Override // com.panoramagl.PLIView
    public void setListener(PLViewListener pLViewListener) {
        this.mListener = pLViewListener;
    }

    @Override // com.panoramagl.PLIView
    public void setLocked(boolean z11) {
        PLIPanorama pLIPanorama = this.mPanorama;
        if (pLIPanorama != null) {
            pLIPanorama.setLocked(z11);
        }
    }

    @Override // com.panoramagl.PLIView
    public void setMinDistanceToEnableDrawing(int i11) {
        if (i11 > 0) {
            this.mMinDistanceToEnableDrawing = i11;
        }
    }

    @Override // com.panoramagl.PLIView
    public void setMinDistanceToEnableScrolling(int i11) {
        if (i11 >= 0) {
            this.mMinDistanceToEnableScrolling = i11;
        }
    }

    @Override // com.panoramagl.PLIView
    public void setPanorama(PLIPanorama pLIPanorama) {
        if (this.mIsValidForTransition) {
            return;
        }
        stopAnimation();
        if (pLIPanorama == null) {
            PLIPanorama pLIPanorama2 = this.mPanorama;
            if (pLIPanorama2 != null) {
                pLIPanorama2.clear();
                this.mPanorama.releaseView();
                this.mPanorama = null;
            }
            PLIRenderer pLIRenderer = this.mRenderer;
            if (pLIRenderer != null) {
                pLIRenderer.setInternalScene(null);
                return;
            }
            return;
        }
        PLIPanorama pLIPanorama3 = this.mPanorama;
        if (pLIPanorama3 != null) {
            pLIPanorama3.clear();
            this.mPanorama.releaseView();
            this.mPanorama = null;
        }
        pLIPanorama.setInternalView(this);
        pLIPanorama.setInternalCameraListener(this.mInternalCameraListener);
        PLIRenderer pLIRenderer2 = this.mRenderer;
        if (pLIRenderer2 != null) {
            pLIRenderer2.setInternalScene(pLIPanorama);
            this.mRenderer.resizeFromLayer();
            this.mPanorama = pLIPanorama;
            startAnimation();
            return;
        }
        PLRenderer pLRenderer = new PLRenderer(this, pLIPanorama);
        this.mRenderer = pLRenderer;
        pLRenderer.setInternalListener(new PLRendererListener() { // from class: com.panoramagl.PLManager.1
            @Override // com.panoramagl.PLRendererListener
            public void rendererChanged(PLIRenderer pLIRenderer3, int i11, int i12) {
                if (PLManager.this.mIsRendererCreated) {
                    return;
                }
                PLManager.this.mIsRendererCreated = true;
                PLManager.this.startAnimation();
            }

            @Override // com.panoramagl.PLRendererListener
            public void rendererFirstChanged(GL10 gl10, PLIRenderer pLIRenderer3, int i11, int i12) {
                PLManager.this.mGLContext = gl10;
                PLManager.this.getActivity().runOnUiThread(new Runnable() { // from class: com.panoramagl.PLManager.1.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        PLManager pLManager = PLManager.this;
                        pLManager.onGLContextCreated(pLManager.mGLContext);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }

            @Override // com.panoramagl.PLRendererListener
            public void rendererCreated(PLIRenderer pLIRenderer3) {
            }

            @Override // com.panoramagl.PLRendererListener
            public void rendererDestroyed(PLIRenderer pLIRenderer3) {
            }
        });
        PLSurfaceView pLSurfaceView = new PLSurfaceView(getActivity(), this.mRenderer);
        this.mGLSurfaceView = pLSurfaceView;
        this.mPanorama = pLIPanorama;
        this.mMainView = onGLSurfaceViewCreated(pLSurfaceView);
    }

    @Override // com.panoramagl.PLIView
    public void setResetEnabled(boolean z11) {
        this.mIsResetEnabled = z11;
    }

    @Override // com.panoramagl.PLIView
    public void setScrollingEnabled(boolean z11) {
        this.mIsScrollingEnabled = z11;
    }

    @Override // com.panoramagl.PLIView
    public void setShakeResetEnabled(boolean z11) {
        this.mIsShakeResetEnabled = z11;
    }

    @Override // com.panoramagl.PLIView
    public void setStartPoint(CGPoint cGPoint) {
        if (cGPoint != null) {
            this.mStartPoint.setValues(cGPoint);
        }
    }

    public void setTouchStatus(PLTouchStatus pLTouchStatus) {
        this.mTouchStatus = pLTouchStatus;
    }

    public void setValidForCameraAnimation(boolean z11) {
        this.mIsValidForCameraAnimation = z11;
    }

    public void setValidForFov(boolean z11) {
        this.mIsValidForFov = z11;
    }

    public void setValidForInertia(boolean z11) {
        this.mIsValidForInertia = z11;
    }

    public void setValidForScrolling(boolean z11) {
        this.mIsValidForScrolling = z11;
    }

    public void setValidForTouch(boolean z11) {
        this.mIsValidForTouch = z11;
    }

    public void setValidForTransition(boolean z11) {
        this.mIsValidForTransition = z11;
    }

    @Override // com.panoramagl.PLIView
    public boolean showProgressBar() {
        ProgressBar progressBar = this.mProgressBar;
        if (progressBar == null || progressBar.getVisibility() != 8) {
            return false;
        }
        this.mProgressBar.setVisibility(0);
        return true;
    }

    @Override // com.panoramagl.PLIView
    public boolean startAnimation() {
        if (this.mIsAnimating) {
            return false;
        }
        PLIRenderer pLIRenderer = this.mRenderer;
        if (pLIRenderer != null) {
            pLIRenderer.start();
        }
        setAnimationTimer(NSTimer.scheduledTimerWithTimeInterval(this.mAnimationInterval, new NSTimer.Runnable() { // from class: com.panoramagl.PLManager.2
            @Override // com.panoramagl.ios.NSTimer.Runnable
            public void run(NSTimer nSTimer, Object[] objArr) {
                PLManager.this.drawView();
            }
        }, null, true));
        this.mIsAnimating = true;
        return true;
    }

    @Override // com.panoramagl.PLIView
    public boolean startSensorialRotation() {
        if (this.mIsValidForSensorialRotation) {
            return false;
        }
        if (activateGyroscope()) {
            this.mHasFirstGyroscopePitch = false;
            this.mGyroscopeLastTime = 0L;
            this.mGyroscopeRotationY = 0.0f;
            this.mGyroscopeRotationX = 0.0f;
            this.mSensorialRotationType = PLSensorialRotationType.PLSensorialRotationTypeGyroscope;
            this.mIsValidForSensorialRotation = true;
        } else {
            PLLog.debug("PLView::startSensorialRotation", "Gyroscope sensor is not available on device!");
            SensorManager sensorManager = this.mSensorManager;
            if (sensorManager == null || sensorManager.getSensorList(1).size() <= 0 || this.mSensorManager.getSensorList(2).size() <= 0) {
                PLLog.debug("PLView::startSensorialRotation", "Accelerometer or/and magnetometer sensor/s is/are not available on device!");
            } else {
                this.mSensorialRotationThresholdTimestamp = 0L;
                this.mSensorialRotationThresholdFlag = false;
                this.mSensorialRotationAccelerometerData = new float[3];
                this.mSensorialRotationRotationMatrix = new float[16];
                this.mSensorialRotationOrientationData = new float[3];
                this.mHasFirstMagneticHeading = false;
                this.mHasFirstAccelerometerPitch = false;
                this.mAccelerometerPitch = 0.0f;
                this.mLastAccelerometerPitch = 0.0f;
                this.mFirstAccelerometerPitch = 0.0f;
                this.mMagneticHeading = 0.0f;
                this.mLastMagneticHeading = 0.0f;
                this.mFirstMagneticHeading = 0.0f;
                this.mSensorialRotationType = PLSensorialRotationType.PLSensorialRotationTypeAccelerometerAndMagnetometer;
                this.mIsValidForSensorialRotation = true;
                activateMagnetometer();
            }
        }
        return this.mIsValidForSensorialRotation;
    }

    @Override // com.panoramagl.PLIView
    public boolean startTransition(PLITransition pLITransition, PLIPanorama pLIPanorama) {
        if (this.mIsValidForTransition || this.mPanorama == null || this.mRenderer == null || pLITransition == null) {
            return false;
        }
        this.mIsValidForTransition = true;
        stopInertia();
        this.mIsValidForFov = false;
        this.mIsValidForScrolling = false;
        this.mIsValidForTouch = false;
        this.mStartPoint.setValues(this.mEndPoint.setValues(0.0f, 0.0f));
        this.mCurrentTransition = pLITransition;
        pLITransition.setInternalListener(new PLTransitionListener() { // from class: com.panoramagl.PLManager.4
            @Override // com.panoramagl.listeners.PLRemovableListener
            public boolean isRemovableListener() {
                return true;
            }

            @Override // com.panoramagl.transitions.PLTransitionListener
            public void didBeginTransition(PLITransition pLITransition2) {
                if (PLManager.this.mListener != null) {
                    PLManager.this.mListener.onDidBeginTransition(pLITransition2.getView(), pLITransition2);
                }
            }

            @Override // com.panoramagl.transitions.PLTransitionListener
            public void didEndTransition(PLITransition pLITransition2) {
                PLManager.this.mIsValidForTransition = false;
                PLManager.this.mCurrentTransition = null;
                PLManager.this.setPanorama(pLITransition2.getNewPanorama());
                if (PLManager.this.mListener != null) {
                    PLManager.this.mListener.onDidEndTransition(pLITransition2.getView(), pLITransition2);
                }
            }

            @Override // com.panoramagl.transitions.PLTransitionListener
            public void didProcessTransition(PLITransition pLITransition2, int i11) {
                if (PLManager.this.mListener != null) {
                    PLManager.this.mListener.onDidProcessTransition(pLITransition2.getView(), pLITransition2, i11);
                }
            }

            @Override // com.panoramagl.transitions.PLTransitionListener
            public void didStopTransition(PLITransition pLITransition2, int i11) {
                PLManager.this.mIsValidForTransition = false;
                PLManager.this.mCurrentTransition = null;
                if (PLManager.this.mListener != null) {
                    PLManager.this.mListener.onDidStopTransition(pLITransition2.getView(), pLITransition2, i11);
                }
            }
        });
        return this.mCurrentTransition.start(this, pLIPanorama);
    }

    @Override // com.panoramagl.PLIView
    public boolean stopAnimation() {
        if (!this.mIsAnimating) {
            return false;
        }
        stopInertia();
        setAnimationTimer(null);
        PLIRenderer pLIRenderer = this.mRenderer;
        if (pLIRenderer != null) {
            pLIRenderer.stop();
        }
        PLITransition pLITransition = this.mCurrentTransition;
        if (pLITransition != null) {
            pLITransition.stop();
        }
        PLIPanorama pLIPanorama = this.mPanorama;
        if (pLIPanorama != null) {
            pLIPanorama.getCamera().stopAnimation(this);
        }
        this.mIsValidForFov = false;
        this.mIsValidForScrolling = false;
        this.mIsValidForTouch = false;
        this.mIsAnimating = false;
        return true;
    }

    public boolean stopInertia() {
        NSTimer nSTimer = this.mInertiaTimer;
        if (nSTimer == null) {
            return false;
        }
        nSTimer.invalidate();
        this.mInertiaTimer = null;
        this.mIsValidForInertia = false;
        PLViewListener pLViewListener = this.mListener;
        if (pLViewListener != null) {
            pLViewListener.onDidEndInertia(this, this.mStartPoint, this.mEndPoint);
        }
        updateInitialSensorialRotation();
        this.mIsValidForTouch = false;
        this.mIsValidForScrolling = false;
        PLViewListener pLViewListener2 = this.mListener;
        if (pLViewListener2 != null) {
            pLViewListener2.onDidEndScrolling(this, this.mStartPoint, this.mEndPoint);
        }
        this.mStartPoint.setValues(this.mEndPoint.setValues(0.0f, 0.0f));
        return true;
    }

    @Override // com.panoramagl.PLIView
    public boolean stopSensorialRotation() {
        if (!this.mIsValidForSensorialRotation) {
            return false;
        }
        this.mIsValidForSensorialRotation = false;
        PLSensorialRotationType pLSensorialRotationType = this.mSensorialRotationType;
        if (pLSensorialRotationType == PLSensorialRotationType.PLSensorialRotationTypeGyroscope) {
            deactivateGyroscope();
        } else if (pLSensorialRotationType == PLSensorialRotationType.PLSensorialRotationTypeAccelerometerAndMagnetometer) {
            deactivateMagnetometer();
            this.mSensorialRotationOrientationData = null;
            this.mSensorialRotationRotationMatrix = null;
            this.mSensorialRotationAccelerometerData = null;
        }
        this.mSensorialRotationType = PLSensorialRotationType.PLSensorialRotationTypeUnknow;
        return true;
    }

    @Override // com.panoramagl.PLIView
    public boolean stopTransition() {
        PLITransition pLITransition;
        if (!this.mIsValidForTransition || (pLITransition = this.mCurrentTransition) == null) {
            return false;
        }
        pLITransition.stop();
        return true;
    }

    public void touchesBegan(List<UITouch> list, MotionEvent motionEvent) {
        PLIPanorama pLIPanorama;
        PLViewListener pLViewListener = this.mListener;
        boolean z11 = pLViewListener != null;
        if (z11) {
            pLViewListener.onTouchesBegan(this, list, motionEvent);
        }
        if (isLocked() || this.mIsValidForCameraAnimation || this.mIsValidForTransition || !isTouchInView(list)) {
            return;
        }
        if (!z11 || this.mListener.onShouldBeginTouching(this, list, motionEvent)) {
            int tapCount = list.get(0).getTapCount();
            if (tapCount == 1) {
                this.mTouchStatus = PLTouchStatus.PLTouchStatusSingleTapCount;
                if (this.mIsValidForScrolling) {
                    if (this.mInertiaTimer != null) {
                        stopInertia();
                    } else {
                        this.mStartPoint.setValues(this.mEndPoint);
                        this.mIsValidForScrolling = false;
                        if (z11) {
                            this.mListener.onDidEndScrolling(this, this.mStartPoint, this.mEndPoint);
                        }
                    }
                }
            } else if (tapCount == 2) {
                this.mTouchStatus = PLTouchStatus.PLTouchStatusDoubleTapCount;
            }
            this.mIsValidForTouch = true;
            this.mTouchStatus = PLTouchStatus.PLTouchStatusBegan;
            if (!executeDefaultAction(list, PLTouchEventType.PLTouchEventTypeBegan)) {
                this.mEndPoint.setValues(this.mStartPoint.setValues(getLocationOfFirstTouch(list)));
                if (list.get(0).getTapCount() == 1) {
                    this.mTouchStatus = PLTouchStatus.PLTouchStatusFirstSingleTapCount;
                    PLIRenderer pLIRenderer = this.mRenderer;
                    if (pLIRenderer != null && pLIRenderer.isRunning() && (pLIPanorama = this.mPanorama) != null) {
                        pLIPanorama.setWaitingForClick(true);
                    }
                    this.mTouchStatus = PLTouchStatus.PLTouchStatusSingleTapCount;
                }
            }
            if (z11) {
                this.mListener.onDidBeginTouching(this, list, motionEvent);
            }
        }
    }

    public void touchesEnded(List<UITouch> list, MotionEvent motionEvent) {
        PLViewListener pLViewListener = this.mListener;
        boolean zOnShouldBeginInertia = true;
        boolean z11 = pLViewListener != null;
        if (z11) {
            pLViewListener.onTouchesEnded(this, list, motionEvent);
        }
        if (isLocked() || this.mIsValidForCameraAnimation || this.mIsValidForTransition || !isTouchInView(list) || (z11 && !this.mListener.onShouldEndTouching(this, list, motionEvent))) {
            this.mIsValidForTouch = false;
            return;
        }
        boolean z12 = this.mIsValidForSensorialRotation;
        this.mTouchStatus = PLTouchStatus.PLTouchStatusEnded;
        if (this.mIsValidForFov) {
            this.mIsValidForTouch = false;
            this.mIsValidForFov = false;
            this.mStartPoint.setValues(this.mEndPoint.setValues(0.0f, 0.0f));
            if (z11) {
                this.mListener.onDidEndZooming(this);
            }
        } else if (!executeDefaultAction(list, PLTouchEventType.PLTouchEventTypeEnded)) {
            CGPoint locationOfFirstTouch = getLocationOfFirstTouch(list);
            if (PLMath.distanceBetweenPoints(this.mStartPoint, locationOfFirstTouch) >= this.mMinDistanceToEnableDrawing) {
                this.mEndPoint.setValues(locationOfFirstTouch);
            } else {
                this.mEndPoint.setValues(this.mStartPoint);
            }
            boolean zOnShouldBeingScrolling = (this.mIsScrollingEnabled && z11) ? this.mListener.onShouldBeingScrolling(this, this.mStartPoint, this.mEndPoint) : true;
            if (this.mIsScrollingEnabled && zOnShouldBeingScrolling) {
                boolean z13 = PLMath.distanceBetweenPoints(this.mStartPoint, this.mEndPoint) >= ((float) this.mMinDistanceToEnableScrolling);
                if (this.mIsInertiaEnabled) {
                    if (z13) {
                        this.mIsValidForScrolling = true;
                        if (z11) {
                            this.mListener.onDidBeginScrolling(this, this.mStartPoint, this.mEndPoint);
                            zOnShouldBeginInertia = this.mListener.onShouldBeginInertia(this, this.mStartPoint, this.mEndPoint);
                        }
                        if (zOnShouldBeginInertia) {
                            startInertia();
                            z12 = false;
                        }
                        zOnShouldBeginInertia = false;
                    }
                } else if (z13) {
                    this.mIsValidForScrolling = true;
                    this.mIsValidForTouch = false;
                    if (z11) {
                        this.mListener.onDidBeginScrolling(this, this.mStartPoint, this.mEndPoint);
                    }
                    zOnShouldBeginInertia = false;
                }
            }
            if (zOnShouldBeginInertia) {
                this.mIsValidForTouch = false;
                this.mStartPoint.setValues(this.mEndPoint.setValues(0.0f, 0.0f));
            }
        }
        if (z12) {
            updateInitialSensorialRotation();
        }
        if (z11) {
            this.mListener.onDidEndTouching(this, list, motionEvent);
        }
    }

    public void touchesMoved(List<UITouch> list, MotionEvent motionEvent) {
        PLViewListener pLViewListener = this.mListener;
        boolean z11 = pLViewListener != null;
        if (z11) {
            pLViewListener.onTouchesMoved(this, list, motionEvent);
        }
        if (isLocked() || this.mIsValidForCameraAnimation || this.mIsValidForTransition || !isTouchInView(list)) {
            return;
        }
        if (!z11 || this.mListener.onShouldMoveTouching(this, list, motionEvent)) {
            this.mTouchStatus = PLTouchStatus.PLTouchStatusMoved;
            if (!executeDefaultAction(list, PLTouchEventType.PLTouchEventTypeMoved)) {
                this.mEndPoint.setValues(getLocationOfFirstTouch(list));
            }
            if (z11) {
                this.mListener.onDidMoveTouching(this, list, motionEvent);
            }
        }
    }

    public void updateGyroscopeRotationByOrientation(UIDeviceOrientation uIDeviceOrientation, UIDeviceOrientation uIDeviceOrientation2) {
        int[] iArr = C298548.$SwitchMap$com$panoramagl$ios$enumerations$UIDeviceOrientation;
        int i11 = iArr[uIDeviceOrientation.ordinal()];
        if (i11 == 1 || i11 == 2) {
            int i12 = iArr[uIDeviceOrientation2.ordinal()];
            if (i12 == 3) {
                float f11 = this.mGyroscopeRotationX;
                this.mGyroscopeRotationX = this.mGyroscopeRotationY;
                this.mGyroscopeRotationY = -f11;
                return;
            } else if (i12 == 4) {
                float f12 = this.mGyroscopeRotationX;
                this.mGyroscopeRotationX = -this.mGyroscopeRotationY;
                this.mGyroscopeRotationY = f12;
                return;
            } else {
                if (i12 != 5) {
                    return;
                }
                this.mGyroscopeRotationX = -this.mGyroscopeRotationX;
                this.mGyroscopeRotationY = -this.mGyroscopeRotationY;
                return;
            }
        }
        if (i11 == 3) {
            int i13 = iArr[uIDeviceOrientation2.ordinal()];
            if (i13 == 1 || i13 == 2) {
                float f13 = this.mGyroscopeRotationX;
                this.mGyroscopeRotationX = -this.mGyroscopeRotationY;
                this.mGyroscopeRotationY = f13;
                return;
            } else if (i13 == 4) {
                this.mGyroscopeRotationX = -this.mGyroscopeRotationX;
                this.mGyroscopeRotationY = -this.mGyroscopeRotationY;
                return;
            } else {
                if (i13 != 5) {
                    return;
                }
                float f14 = this.mGyroscopeRotationX;
                this.mGyroscopeRotationX = this.mGyroscopeRotationY;
                this.mGyroscopeRotationY = -f14;
                return;
            }
        }
        if (i11 == 4) {
            int i14 = iArr[uIDeviceOrientation2.ordinal()];
            if (i14 == 1 || i14 == 2) {
                float f15 = this.mGyroscopeRotationX;
                this.mGyroscopeRotationX = this.mGyroscopeRotationY;
                this.mGyroscopeRotationY = -f15;
                return;
            } else if (i14 == 3) {
                this.mGyroscopeRotationX = -this.mGyroscopeRotationX;
                this.mGyroscopeRotationY = -this.mGyroscopeRotationY;
                return;
            } else {
                if (i14 != 5) {
                    return;
                }
                float f16 = this.mGyroscopeRotationX;
                this.mGyroscopeRotationX = -this.mGyroscopeRotationY;
                this.mGyroscopeRotationY = f16;
                return;
            }
        }
        if (i11 != 5) {
            return;
        }
        int i15 = iArr[uIDeviceOrientation2.ordinal()];
        if (i15 == 2) {
            this.mGyroscopeRotationX = -this.mGyroscopeRotationX;
            this.mGyroscopeRotationY = -this.mGyroscopeRotationY;
        } else if (i15 == 3) {
            float f17 = this.mGyroscopeRotationX;
            this.mGyroscopeRotationX = -this.mGyroscopeRotationY;
            this.mGyroscopeRotationY = f17;
        } else {
            if (i15 != 4) {
                return;
            }
            float f18 = this.mGyroscopeRotationX;
            this.mGyroscopeRotationX = this.mGyroscopeRotationY;
            this.mGyroscopeRotationY = -f18;
        }
    }

    @Override // com.panoramagl.PLIView
    public boolean updateInitialSensorialRotation() {
        if (this.mIsValidForSensorialRotation) {
            PLSensorialRotationType pLSensorialRotationType = this.mSensorialRotationType;
            if (pLSensorialRotationType == PLSensorialRotationType.PLSensorialRotationTypeGyroscope) {
                this.mHasFirstGyroscopePitch = false;
                return true;
            }
            if (pLSensorialRotationType == PLSensorialRotationType.PLSensorialRotationTypeAccelerometerAndMagnetometer) {
                this.mSensorialRotationThresholdTimestamp = 0L;
                this.mHasFirstMagneticHeading = false;
                this.mHasFirstAccelerometerPitch = false;
                this.mSensorialRotationThresholdFlag = false;
                return true;
            }
        }
        return false;
    }

    public PLManager(Activity activity) {
        this.activity = activity;
    }

    public void accelerometer(SensorEvent sensorEvent, UIAcceleration uIAcceleration) {
        float f11;
        float f12;
        float f13;
        if (!isLocked() && !resetWithShake(uIAcceleration) && !this.mIsValidForTouch && !this.mIsValidForScrolling && !this.mIsValidForSensorialRotation && !this.mIsValidForCameraAnimation && !this.mIsValidForTransition && this.mIsAccelerometerEnabled) {
            PLViewListener pLViewListener = this.mListener;
            if (pLViewListener == null || pLViewListener.onShouldAccelerate(this, uIAcceleration, sensorEvent)) {
                float f14 = 0.0f;
                if (this.mIsAccelerometerUpDownEnabled) {
                    f11 = -uIAcceleration.f113215z;
                } else {
                    f11 = 0.0f;
                }
                float f15 = this.mAccelerometerSensitivity;
                if (this.mPanorama.getCamera().isReverseRotation()) {
                    f12 = -5.0f;
                } else {
                    f12 = 5.0f;
                }
                float f16 = f15 * f12;
                int i11 = C298548.$SwitchMap$com$panoramagl$ios$enumerations$UIDeviceOrientation[getCurrentDeviceOrientation().ordinal()];
                if (i11 != 1 && i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5 && this.mIsAccelerometerLeftRightEnabled) {
                                f13 = uIAcceleration.f113213x;
                                f14 = -f13;
                            }
                        } else if (this.mIsAccelerometerLeftRightEnabled) {
                            f14 = uIAcceleration.f113214y;
                        }
                    } else if (this.mIsAccelerometerLeftRightEnabled) {
                        f13 = uIAcceleration.f113214y;
                        f14 = -f13;
                    }
                } else if (this.mIsAccelerometerLeftRightEnabled) {
                    f14 = uIAcceleration.f113213x;
                }
                CGSize size = this.mRenderer.getSize();
                this.mAuxiliarStartPoint.setValues(size.width >> 1, size.height >> 1);
                CGPoint cGPoint = this.mAuxiliarEndPoint;
                CGPoint cGPoint2 = this.mAuxiliarStartPoint;
                cGPoint.setValues(cGPoint2.f113209x + (f14 * f16), cGPoint2.f113210y + (f11 * f16));
                this.mPanorama.getCamera().rotate(this, this.mAuxiliarStartPoint, this.mAuxiliarEndPoint);
                PLViewListener pLViewListener2 = this.mListener;
                if (pLViewListener2 != null) {
                    pLViewListener2.onDidAccelerate(this, uIAcceleration, sensorEvent);
                }
            }
        }
    }

    public boolean calculateFov(List<UITouch> list) {
        boolean z11;
        boolean zOnShouldRunZooming;
        if (list.size() == 2) {
            this.mAuxiliarStartPoint.setValues(list.get(0).locationInView(this.mGLSurfaceView));
            this.mAuxiliarEndPoint.setValues(list.get(1).locationInView(this.mGLSurfaceView));
            int i11 = this.mFovCounter + 1;
            this.mFovCounter = i11;
            if (i11 < 3) {
                if (i11 == 2) {
                    this.mFovDistance = PLMath.distanceBetweenPoints(this.mAuxiliarStartPoint, this.mAuxiliarEndPoint);
                }
                return false;
            }
            float fDistanceBetweenPoints = PLMath.distanceBetweenPoints(this.mAuxiliarStartPoint, this.mAuxiliarEndPoint);
            float f11 = fDistanceBetweenPoints - this.mFovDistance;
            if (Math.abs(f11) < this.mPanorama.getCamera().getMinDistanceToEnableFov()) {
                return false;
            }
            if (fDistanceBetweenPoints > this.mFovDistance) {
                z11 = true;
            } else {
                z11 = false;
            }
            PLViewListener pLViewListener = this.mListener;
            if (pLViewListener != null) {
                zOnShouldRunZooming = pLViewListener.onShouldRunZooming(this, f11, z11, !z11);
            } else {
                zOnShouldRunZooming = true;
            }
            if (zOnShouldRunZooming) {
                this.mFovDistance = fDistanceBetweenPoints;
                this.mPanorama.getCamera().addFov(this, f11);
                PLViewListener pLViewListener2 = this.mListener;
                if (pLViewListener2 != null) {
                    pLViewListener2.onDidRunZooming(this, f11, z11, !z11);
                }
                return true;
            }
        }
        return false;
    }

    public void doGyroUpdate(float f11, float f12) {
        if (!isLocked() && !this.mIsValidForTouch && !this.mIsValidForScrolling && !this.mIsValidForCameraAnimation && !this.mIsValidForTransition && this.mHasFirstGyroscopePitch) {
            this.mPanorama.getCamera().lookAt(this, f11, f12);
        }
    }

    public void doSimulatedGyroUpdate() {
        float f11;
        if (!isLocked() && !this.mIsValidForTouch && !this.mIsValidForScrolling && !this.mIsValidForCameraAnimation && !this.mIsValidForTransition && this.mHasFirstAccelerometerPitch && this.mHasFirstMagneticHeading) {
            float fAbs = Math.abs(this.mLastAccelerometerPitch - this.mAccelerometerPitch);
            float f12 = 1.0f;
            if (fAbs < 0.25f) {
                this.mAccelerometerPitch = this.mLastAccelerometerPitch;
            } else {
                if (fAbs <= 10.0f) {
                    f11 = 0.25f;
                } else {
                    f11 = 1.0f;
                }
                float f13 = this.mLastAccelerometerPitch;
                float f14 = this.mAccelerometerPitch;
                if (f13 > f14) {
                    this.mAccelerometerPitch = f14 + f11;
                } else if (f13 < f14) {
                    this.mAccelerometerPitch = f14 - f11;
                }
            }
            float fAbs2 = Math.abs(this.mLastMagneticHeading - this.mMagneticHeading);
            if (fAbs2 < 0.25f) {
                this.mMagneticHeading = this.mLastMagneticHeading;
            } else {
                if (fAbs2 <= 10.0f) {
                    f12 = 0.25f;
                }
                float f15 = this.mLastMagneticHeading;
                float f16 = this.mMagneticHeading;
                if (f15 > f16) {
                    this.mMagneticHeading = f16 + f12;
                } else if (f15 < f16) {
                    this.mMagneticHeading = f16 - f12;
                }
            }
            this.mPanorama.getCamera().lookAt(this, this.mAccelerometerPitch, this.mMagneticHeading);
        }
    }

    public boolean executeDefaultAction(List<UITouch> list, PLTouchEventType pLTouchEventType) {
        boolean zOnShouldBeginZooming;
        int size = list.size();
        if (size == this.mNumberOfTouchesForReset) {
            this.mIsValidForFov = false;
            if (pLTouchEventType == PLTouchEventType.PLTouchEventTypeBegan) {
                executeResetAction(list);
            }
        } else if (size == 2) {
            PLViewListener pLViewListener = this.mListener;
            if (pLViewListener != null) {
                zOnShouldBeginZooming = pLViewListener.onShouldBeginZooming(this);
            } else {
                zOnShouldBeginZooming = true;
            }
            if (zOnShouldBeginZooming) {
                if (!this.mIsValidForFov) {
                    this.mFovCounter = 0;
                    this.mIsValidForFov = true;
                }
                if (pLTouchEventType == PLTouchEventType.PLTouchEventTypeMoved) {
                    calculateFov(list);
                } else if (pLTouchEventType == PLTouchEventType.PLTouchEventTypeBegan) {
                    this.mAuxiliarStartPoint.setValues(list.get(0).locationInView(this.mGLSurfaceView));
                    this.mAuxiliarEndPoint.setValues(list.get(1).locationInView(this.mGLSurfaceView));
                    PLViewListener pLViewListener2 = this.mListener;
                    if (pLViewListener2 != null) {
                        pLViewListener2.onDidBeginZooming(this, this.mAuxiliarStartPoint, this.mAuxiliarEndPoint);
                    }
                }
            }
        } else if (size == 1) {
            if (pLTouchEventType == PLTouchEventType.PLTouchEventTypeMoved) {
                if (this.mIsValidForFov || (this.mStartPoint.f113209x == 0.0f && this.mEndPoint.f113210y == 0.0f)) {
                    this.mStartPoint.setValues(getLocationOfFirstTouch(list));
                }
            } else if (pLTouchEventType == PLTouchEventType.PLTouchEventTypeEnded) {
                CGPoint cGPoint = this.mStartPoint;
                if (cGPoint.f113209x == 0.0f && this.mEndPoint.f113210y == 0.0f) {
                    cGPoint.setValues(getLocationOfFirstTouch(list));
                }
            }
            this.mIsValidForFov = false;
            return false;
        }
        return true;
    }

    public void inertia() {
        float f11;
        float f12;
        float f13;
        float f14;
        if (!isLocked() && !this.mIsValidForCameraAnimation && !this.mIsValidForTransition) {
            CGPoint cGPoint = this.mEndPoint;
            float f15 = cGPoint.f113210y;
            CGPoint cGPoint2 = this.mStartPoint;
            float f16 = cGPoint2.f113210y;
            float f17 = cGPoint.f113209x;
            float f18 = cGPoint2.f113209x;
            float f19 = (f15 - f16) / (f17 - f18);
            float f21 = ((f16 * f17) - (f15 * f18)) / (f17 - f18);
            if (Math.abs(f17 - f18) >= Math.abs(this.mEndPoint.f113210y - this.mStartPoint.f113210y)) {
                float f22 = this.mEndPoint.f113209x;
                float f23 = this.mStartPoint.f113209x;
                if (f22 > f23) {
                    f14 = -this.mInertiaStepValue;
                } else {
                    f14 = this.mInertiaStepValue;
                }
                f13 = f22 + f14;
                if ((f14 > 0.0f && f13 > f23) || (f14 <= 0.0f && f13 < f23)) {
                    stopInertia();
                    return;
                }
                f12 = (f19 * f13) + f21;
            } else {
                float f24 = this.mEndPoint.f113210y;
                float f25 = this.mStartPoint.f113210y;
                if (f24 > f25) {
                    f11 = -this.mInertiaStepValue;
                } else {
                    f11 = this.mInertiaStepValue;
                }
                float f26 = f24 + f11;
                if ((f11 > 0.0f && f26 > f25) || (f11 <= 0.0f && f26 < f25)) {
                    stopInertia();
                    return;
                } else {
                    float f27 = (f26 - f21) / f19;
                    f12 = f26;
                    f13 = f27;
                }
            }
            this.mEndPoint.setValues(f13, f12);
            PLViewListener pLViewListener = this.mListener;
            if (pLViewListener != null) {
                pLViewListener.onDidRunInertia(this, this.mStartPoint, this.mEndPoint);
            }
        }
    }

    public boolean isTouchInView(List<UITouch> list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (list.get(i11).getView() != this.mGLSurfaceView) {
                return false;
            }
        }
        return true;
    }

    @Override // com.panoramagl.PLIView
    public void load(PLILoader pLILoader, boolean z11, PLITransition pLITransition) {
        load(pLILoader, z11, pLITransition, -3.8297137E9f, -3.8297137E9f);
    }

    public void onDestroy() {
        stopSensorialRotation();
        deactiveOrientation();
        deactiveAccelerometer();
        stopAnimation();
        this.mFileDownloaderManager.removeAll();
        PLIPanorama pLIPanorama = this.mPanorama;
        if (pLIPanorama != null) {
            pLIPanorama.clear();
        }
        ArrayList<PLIReleaseView> arrayList = new ArrayList();
        arrayList.add(this.mPanorama);
        arrayList.add(this.mRenderer);
        arrayList.add(this.mInternalCameraListener);
        arrayList.add(this.mCurrentTransition);
        arrayList.addAll(this.mInternalTouches);
        arrayList.addAll(this.mCurrentTouches);
        for (PLIReleaseView pLIReleaseView : arrayList) {
            if (pLIReleaseView != null) {
                pLIReleaseView.releaseView();
            }
        }
        arrayList.clear();
    }

    public void onPause() {
        deactiveAccelerometer();
        deactiveOrientation();
        if (this.mIsValidForSensorialRotation) {
            PLSensorialRotationType pLSensorialRotationType = this.mSensorialRotationType;
            if (pLSensorialRotationType == PLSensorialRotationType.PLSensorialRotationTypeGyroscope) {
                deactivateGyroscope();
            } else if (pLSensorialRotationType == PLSensorialRotationType.PLSensorialRotationTypeAccelerometerAndMagnetometer) {
                deactivateMagnetometer();
            }
        }
        PLITransition pLITransition = this.mCurrentTransition;
        if (pLITransition != null) {
            pLITransition.end();
        }
        stopAnimation();
    }

    public void startInertia() {
        if (!isLocked() && !this.mIsValidForInertia && !this.mIsValidForTransition) {
            PLViewListener pLViewListener = this.mListener;
            if (pLViewListener == null || pLViewListener.onShouldRunInertia(this, this.mStartPoint, this.mEndPoint)) {
                this.mIsValidForInertia = true;
                float fDistanceBetweenPoints = this.mInertiaInterval / PLMath.distanceBetweenPoints(this.mStartPoint, this.mEndPoint);
                if (fDistanceBetweenPoints < 0.01f) {
                    this.mInertiaStepValue = 0.01f / fDistanceBetweenPoints;
                    fDistanceBetweenPoints = 0.01f;
                } else {
                    this.mInertiaStepValue = 1.0f;
                }
                this.mInertiaTimer = NSTimer.scheduledTimerWithTimeInterval(fDistanceBetweenPoints, new NSTimer.Runnable() { // from class: com.panoramagl.PLManager.3
                    @Override // com.panoramagl.ios.NSTimer.Runnable
                    public void run(NSTimer nSTimer, Object[] objArr) {
                        PLManager.this.inertia();
                    }
                }, null, true);
                PLViewListener pLViewListener2 = this.mListener;
                if (pLViewListener2 != null) {
                    pLViewListener2.onDidBeginInertia(this, this.mStartPoint, this.mEndPoint);
                }
            }
        }
    }

    @Override // com.panoramagl.PLIView
    public void load(final PLILoader pLILoader, boolean z11, final PLITransition pLITransition, final float f11, final float f12) {
        if (pLILoader != null) {
            this.mFileDownloaderManager.removeAll();
            pLILoader.setInternalListener(new PLLoaderListener() { // from class: com.panoramagl.PLManager.5
                @Override // com.panoramagl.loaders.PLLoaderListener
                public void didBegin(PLILoader pLILoader2) {
                    PLViewListener listener = PLManager.this.getListener();
                    if (listener != null) {
                        listener.onDidBeginLoader(PLManager.this, pLILoader2);
                    }
                }

                @Override // com.panoramagl.loaders.PLLoaderListener
                public void didComplete(PLILoader pLILoader2) {
                    PLManager.this.hideProgressBar();
                    PLViewListener listener = PLManager.this.getListener();
                    if (listener != null) {
                        listener.onDidCompleteLoader(PLManager.this, pLILoader2);
                    }
                }

                @Override // com.panoramagl.loaders.PLLoaderListener
                public void didError(PLILoader pLILoader2, String str) {
                    PLManager.this.hideProgressBar();
                    PLViewListener listener = PLManager.this.getListener();
                    if (listener != null) {
                        listener.onDidErrorLoader(PLManager.this, pLILoader2, str);
                    }
                }

                @Override // com.panoramagl.loaders.PLLoaderListener
                public void didStop(PLILoader pLILoader2) {
                    PLManager.this.hideProgressBar();
                    PLViewListener listener = PLManager.this.getListener();
                    if (listener != null) {
                        listener.onDidStopLoader(PLManager.this, pLILoader2);
                    }
                }
            });
            if (z11) {
                showProgressBar();
                new Handler().postDelayed(new Runnable() { // from class: com.panoramagl.PLManager.6
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        pLILoader.load(PLManager.this, pLITransition, f11, f12);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 300L);
            } else {
                pLILoader.load(this, pLITransition, f11, f12);
            }
        }
    }

    public void onGLContextCreated(GL10 gl10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i11) {
    }
}
