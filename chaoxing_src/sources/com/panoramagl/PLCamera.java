package com.panoramagl;

import com.panoramagl.computation.PLMath;
import com.panoramagl.enumerations.PLCameraAnimationType;
import com.panoramagl.ios.NSTimer;
import com.panoramagl.ios.structs.CGPoint;
import com.panoramagl.structs.PLRange;
import com.panoramagl.structs.PLRotation;
import com.panoramagl.utils.PLUtils;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLCamera extends PLRenderableElementBase implements PLICamera {
    private NSTimer mAnimationTimer;
    private PLCameraAnimationType mAnimationType;
    private float mFov;
    private PLRange mFovRange;
    private float mFovSensitivity;
    private float mFovSensitivityByDisplayPPI;
    private float mInitialFov;
    private PLRotation mInitialLookAt;
    private PLCameraListener mInternalListener;
    private boolean mIsAnimating;
    private boolean mIsFovEnabled;
    private boolean mIsNotLocked;
    private PLCameraListener mListener;
    private PLRotation mLookAtRotation;
    private int mMinDistanceToEnableFov;
    private float mRotationSensitivity;
    private float mRotationSensitivityByDisplayPPI;
    private int mZoomLevels;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PLFovAnimatedData extends PLAnimatedDataBase {
        public float currentFov;
        public float fovStep;
        public float maxFov;

        public static PLFovAnimatedData PLFovAnimatedDataMake(Object obj, PLCamera pLCamera, float f11, int i11) {
            return new PLFovAnimatedData(obj, pLCamera, f11, i11);
        }

        public PLFovAnimatedData(Object obj, PLCamera pLCamera, float f11, int i11) {
            super(obj);
            this.currentFov = pLCamera.getFov();
            float fNormalizeFov = PLMath.normalizeFov(f11, pLCamera.getFovRange());
            this.maxFov = fNormalizeFov;
            float f12 = fNormalizeFov - this.currentFov;
            float fAbs = 179.0f - Math.abs(f12);
            int iMax = Math.max((int) Math.sqrt(i11 * i11 * Math.abs(1.0f - ((fAbs * fAbs) / 32041.0f))), 1);
            this.maxStep = iMax;
            this.fovStep = f12 / iMax;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PLLookAtAndFovAnimatedData extends PLLookAtAnimatedData {
        public float currentFov;
        public float fovStep;
        public float maxFov;

        public PLLookAtAndFovAnimatedData(Object obj, PLCamera pLCamera, float f11, float f12, float f13, int i11) {
            super(obj, pLCamera, f11, f12, i11);
            this.currentFov = pLCamera.getFov();
            float fNormalizeFov = PLMath.normalizeFov(f13, pLCamera.getFovRange());
            this.maxFov = fNormalizeFov;
            this.fovStep = (fNormalizeFov - this.currentFov) / this.maxStep;
        }

        public static PLLookAtAndFovAnimatedData PLLookAtAndFovAnimatedDataMake(Object obj, PLCamera pLCamera, float f11, float f12, float f13, int i11) {
            return new PLLookAtAndFovAnimatedData(obj, pLCamera, f11, f12, f13, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PLLookAtAnimatedData extends PLAnimatedDataBase {
        public float currentPitch;
        public float currentYaw;
        public float maxPitch;
        public float maxYaw;
        public float pitchStep;
        public float yawStep;

        public static PLLookAtAnimatedData PLLookAtAnimatedDataMake(Object obj, PLCamera pLCamera, float f11, float f12, int i11) {
            return new PLLookAtAnimatedData(obj, pLCamera, f11, f12, i11);
        }

        public PLLookAtAnimatedData(Object obj, PLCamera pLCamera, float f11, float f12, int i11) {
            float f13;
            super(obj);
            PLRotation lookAtRotation = pLCamera.getLookAtRotation();
            this.currentPitch = lookAtRotation.pitch;
            this.currentYaw = lookAtRotation.yaw;
            this.maxPitch = pLCamera.getRotationAngleNormalized(f11, pLCamera.getPitchRange());
            this.maxYaw = pLCamera.getRotationAngleNormalized(f12, pLCamera.getYawRange());
            float rotationAngleNormalized = pLCamera.getRotationAngleNormalized(this.maxPitch - this.currentPitch, pLCamera.getPitchRange());
            float rotationAngleNormalized2 = pLCamera.getRotationAngleNormalized(this.maxYaw - this.currentYaw, pLCamera.getYawRange());
            if (Math.abs(rotationAngleNormalized) > Math.abs(rotationAngleNormalized2)) {
                f13 = rotationAngleNormalized;
            } else {
                f13 = rotationAngleNormalized2;
            }
            float fAbs = 180.0f - Math.abs(f13);
            int iMax = Math.max((int) Math.sqrt(i11 * i11 * Math.abs(1.0f - ((fAbs * fAbs) / 32400.0f))), 1);
            this.maxStep = iMax;
            this.pitchStep = rotationAngleNormalized / iMax;
            if (rotationAngleNormalized2 > 180.0f) {
                this.yawStep = (rotationAngleNormalized2 - 360.0f) / iMax;
            } else if (rotationAngleNormalized2 < -180.0f) {
                this.yawStep = (360.0f - rotationAngleNormalized2) / iMax;
            } else {
                this.yawStep = rotationAngleNormalized2 / iMax;
            }
        }
    }

    public PLCamera() {
    }

    @Override // com.panoramagl.PLICamera
    public boolean addFov(float f11) {
        return addFov(null, f11);
    }

    @Override // com.panoramagl.PLObject
    public void finalize() throws Throwable {
        internalStopAnimation(null);
        this.mLookAtRotation = null;
        this.mInitialLookAt = null;
        this.mFovRange = null;
        this.mListener = null;
        this.mInternalListener = null;
        super.finalize();
    }

    @Override // com.panoramagl.PLRenderableElementBase, com.panoramagl.PLObject, com.panoramagl.PLObjectBase
    public void initializeValues() {
        this.mIsFovEnabled = true;
        this.mIsNotLocked = true;
        PLRange pLRangePLRangeMake = PLRange.PLRangeMake(30.0f, 90.0f);
        this.mFovRange = pLRangePLRangeMake;
        float fNormalizeFov = PLMath.normalizeFov(90.0f, pLRangePLRangeMake);
        this.mInitialFov = fNormalizeFov;
        this.mFov = fNormalizeFov;
        setInternalFovSensitivity(30.0f);
        this.mMinDistanceToEnableFov = 5;
        setInternalRotationSensitivity(30.0f);
        this.mZoomLevels = 2;
        this.mInitialLookAt = PLRotation.PLRotationMake(0.0f, 0.0f, 0.0f);
        this.mLookAtRotation = PLRotation.PLRotationMake(0.0f, 0.0f, 0.0f);
        this.mIsAnimating = false;
        this.mAnimationType = PLCameraAnimationType.PLCameraAnimationTypeNone;
        this.mAnimationTimer = null;
        super.initializeValues();
        setReverseRotation(true);
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAt(PLRotation pLRotation) {
        if (this.mIsNotLocked) {
            return internalLookAt(null, pLRotation.pitch, pLRotation.yaw, false, true, false);
        }
        return false;
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAtAndFov(float f11, float f12, float f13, boolean z11) {
        return lookAtAndFov(null, f11, f12, f13, z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAtAndFovFactor(float f11, float f12, float f13, boolean z11) {
        if (!this.mIsNotLocked || f13 < 0.0f || f13 > 1.0f) {
            return false;
        }
        return lookAtAndFov(null, f11, f12, convertFovFactorToFov(f13), z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAtAndZoomFactor(float f11, float f12, float f13, boolean z11) {
        if (!this.mIsNotLocked || f13 < 0.0f || f13 > 1.0f) {
            return false;
        }
        return lookAtAndFov(null, f11, f12, convertFovFactorToFov(1.0f - f13), z11);
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void reset() {
        reset(null);
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void rotate(float f11, float f12) {
        rotate((Object) null, f11, f12);
    }

    @Override // com.panoramagl.PLICamera
    public void setFov(float f11) {
        if (this.mIsNotLocked) {
            setInternalFov(null, f11, false, true, false);
        }
    }

    @Override // com.panoramagl.PLICamera
    public void setFovFactor(float f11) {
        setFovFactor(null, f11, false);
    }

    @Override // com.panoramagl.PLICamera
    public void setFovRange(PLRange pLRange) {
        setFovRange(pLRange.min, pLRange.max);
    }

    @Override // com.panoramagl.PLICamera
    public void setInitialLookAt(PLRotation pLRotation) {
        if (pLRotation != null) {
            setInitialPitch(pLRotation.pitch);
            setInitialYaw(pLRotation.yaw);
        }
    }

    @Override // com.panoramagl.PLICamera
    public void setZoomFactor(float f11) {
        setZoomFactor(null, f11, false);
    }

    @Override // com.panoramagl.PLICamera
    public void setZoomLevel(int i11) {
        setZoomLevel(null, i11, false);
    }

    @Override // com.panoramagl.PLICamera
    public boolean stopAnimation() {
        if (this.mIsNotLocked) {
            return internalStopAnimation(null);
        }
        return false;
    }

    @Override // com.panoramagl.PLICamera
    public boolean zoomIn(boolean z11) {
        return setZoomLevel(null, getZoomLevel() + 1, z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean zoomOut(boolean z11) {
        return setZoomLevel(null, getZoomLevel() - 1, z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PLAnimatedDataBase {
        public int currentStep = 0;
        public int maxStep;
        public Object sender;

        public void finalize() throws Throwable {
            this.sender = null;
            super.finalize();
        }

        public PLAnimatedDataBase(Object obj) {
            this.sender = obj;
        }
    }

    public PLCamera(PLICamera pLICamera) {
        clonePropertiesOf(pLICamera);
    }

    @Override // com.panoramagl.PLICamera
    public boolean addFov(Object obj, float f11) {
        if (this.mIsNotLocked) {
            return setInternalFov(obj, this.mFov - ((f11 / 218.10446f) * this.mFovSensitivityByDisplayPPI), false, true, false);
        }
        return false;
    }

    @Override // com.panoramagl.PLICamera
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public PLICamera m170501clone() {
        return new PLCamera(this);
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public boolean clonePropertiesOf(PLIObject pLIObject) {
        if (!this.mIsNotLocked || !super.clonePropertiesOf(pLIObject)) {
            return false;
        }
        if (!(pLIObject instanceof PLICamera)) {
            return true;
        }
        PLICamera pLICamera = (PLICamera) pLIObject;
        setFovRange(pLICamera.getFovRange());
        setFovSensitivity(pLICamera.getFovSensitivity());
        setMinDistanceToEnableFov(pLICamera.getMinDistanceToEnableFov());
        setInitialFov(pLICamera.getInitialFov());
        setFovEnabled(pLICamera.isFovEnabled());
        setInternalFov(null, pLICamera.getFov(), true, false, false);
        setRotationSensitivity(pLICamera.getRotationSensitivity());
        setZoomLevels(pLICamera.getZoomLevels());
        setInitialLookAt(pLICamera.getInitialLookAt());
        setListener(pLICamera.getListener());
        return true;
    }

    public float convertFovFactorToFov(float f11) {
        PLRange pLRange = this.mFovRange;
        float f12 = pLRange.max;
        return f12 - ((1.0f - f11) * (f12 - pLRange.min));
    }

    public NSTimer getAnimationTimer() {
        return this.mAnimationTimer;
    }

    @Override // com.panoramagl.PLICamera
    public float getFov() {
        return this.mFov;
    }

    @Override // com.panoramagl.PLICamera
    public float getFovFactor() {
        float f11 = this.mFov;
        PLRange pLRange = this.mFovRange;
        float f12 = pLRange.max;
        return ((f11 - f12) / (f12 - pLRange.min)) + 1.0f;
    }

    @Override // com.panoramagl.PLICamera
    public float getFovMax() {
        return this.mFovRange.max;
    }

    @Override // com.panoramagl.PLICamera
    public float getFovMin() {
        return this.mFovRange.min;
    }

    @Override // com.panoramagl.PLICamera
    public PLRange getFovRange() {
        return this.mFovRange;
    }

    @Override // com.panoramagl.PLICamera
    public float getFovSensitivity() {
        return this.mFovSensitivity;
    }

    public float getFovSensitivityByDisplayPPI() {
        return this.mFovSensitivityByDisplayPPI;
    }

    @Override // com.panoramagl.PLICamera
    public float getInitialFov() {
        return this.mInitialFov;
    }

    @Override // com.panoramagl.PLICamera
    public PLRotation getInitialLookAt() {
        return this.mInitialLookAt;
    }

    @Override // com.panoramagl.PLICamera
    public float getInitialPitch() {
        return this.mInitialLookAt.pitch;
    }

    @Override // com.panoramagl.PLICamera
    public float getInitialYaw() {
        return this.mInitialLookAt.yaw;
    }

    @Override // com.panoramagl.PLICamera
    public PLCameraListener getInternalListener() {
        return this.mInternalListener;
    }

    @Override // com.panoramagl.PLICamera
    public PLCameraListener getListener() {
        return this.mListener;
    }

    @Override // com.panoramagl.PLICamera
    public int getMinDistanceToEnableFov() {
        return this.mMinDistanceToEnableFov;
    }

    @Override // com.panoramagl.PLICamera
    public float getRotationSensitivity() {
        return this.mRotationSensitivity;
    }

    public float getRotationSensitivityByDisplayPPI() {
        return this.mRotationSensitivityByDisplayPPI;
    }

    @Override // com.panoramagl.PLICamera
    public float getZoomFactor() {
        return 1.0f - getFovFactor();
    }

    @Override // com.panoramagl.PLICamera
    public int getZoomLevel() {
        PLRange pLRange = this.mFovRange;
        float f11 = pLRange.min;
        float f12 = pLRange.max;
        if (f11 != f12) {
            return Math.round((f12 - this.mFov) / ((f12 - f11) / this.mZoomLevels));
        }
        return 0;
    }

    @Override // com.panoramagl.PLICamera
    public int getZoomLevels() {
        return this.mZoomLevels;
    }

    public boolean internalLookAt(Object obj, float f11, float f12, boolean z11, boolean z12, boolean z13) {
        if (!z11 && (!isPitchEnabled() || !isYawEnabled())) {
            return false;
        }
        if (!isReverseRotation()) {
            f11 = -f11;
            f12 = -f12;
        }
        setInternalPitch(f11);
        setInternalYaw(f12);
        if (!z12) {
            return true;
        }
        float pitch = getPitch();
        float yaw = getYaw();
        PLCameraListener pLCameraListener = this.mInternalListener;
        if (pLCameraListener != null) {
            pLCameraListener.didLookAt(obj, this, pitch, yaw, z13);
        }
        PLCameraListener pLCameraListener2 = this.mListener;
        if (pLCameraListener2 == null) {
            return true;
        }
        pLCameraListener2.didLookAt(obj, this, pitch, yaw, z13);
        return true;
    }

    public boolean internalStartAnimation(Object obj, NSTimer nSTimer, PLCameraAnimationType pLCameraAnimationType) {
        if (this.mIsAnimating) {
            return false;
        }
        this.mIsAnimating = true;
        this.mAnimationType = pLCameraAnimationType;
        setAnimationTimer(nSTimer);
        PLCameraListener pLCameraListener = this.mInternalListener;
        if (pLCameraListener != null) {
            pLCameraListener.didBeginAnimation(obj, this, pLCameraAnimationType);
        }
        PLCameraListener pLCameraListener2 = this.mListener;
        if (pLCameraListener2 != null) {
            pLCameraListener2.didBeginAnimation(obj, this, pLCameraAnimationType);
        }
        return true;
    }

    public boolean internalStopAnimation(Object obj) {
        if (!this.mIsAnimating) {
            return false;
        }
        this.mIsAnimating = false;
        setAnimationTimer(null);
        PLCameraListener pLCameraListener = this.mInternalListener;
        if (pLCameraListener != null) {
            pLCameraListener.didEndAnimation(obj, this, this.mAnimationType);
        }
        PLCameraListener pLCameraListener2 = this.mListener;
        if (pLCameraListener2 != null) {
            pLCameraListener2.didEndAnimation(obj, this, this.mAnimationType);
        }
        this.mAnimationType = PLCameraAnimationType.PLCameraAnimationTypeNone;
        return true;
    }

    @Override // com.panoramagl.PLICamera
    public boolean isAnimating() {
        return this.mIsAnimating;
    }

    @Override // com.panoramagl.PLICamera
    public boolean isFovEnabled() {
        return this.mIsFovEnabled;
    }

    @Override // com.panoramagl.PLICamera
    public boolean isLocked() {
        return !this.mIsNotLocked;
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAt(Object obj, PLRotation pLRotation) {
        if (this.mIsNotLocked) {
            return internalLookAt(obj, pLRotation.pitch, pLRotation.yaw, false, true, false);
        }
        return false;
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAtAndFov(Object obj, float f11, float f12, float f13, boolean z11) {
        if (this.mIsNotLocked) {
            if (z11) {
                if (!this.mIsAnimating && isPitchEnabled() && isYawEnabled() && this.mIsFovEnabled) {
                    internalStartAnimation(obj, NSTimer.scheduledTimerWithTimeInterval(0.022222223f, new NSTimer.Runnable() { // from class: com.panoramagl.PLCamera.3
                        @Override // com.panoramagl.ios.NSTimer.Runnable
                        public void run(NSTimer nSTimer, Object[] objArr) {
                            PLCamera pLCamera = (PLCamera) objArr[0];
                            PLLookAtAndFovAnimatedData pLLookAtAndFovAnimatedData = (PLLookAtAndFovAnimatedData) objArr[1];
                            float f14 = pLLookAtAndFovAnimatedData.pitchStep + pLLookAtAndFovAnimatedData.currentPitch;
                            pLLookAtAndFovAnimatedData.currentPitch = f14;
                            float f15 = pLLookAtAndFovAnimatedData.yawStep + pLLookAtAndFovAnimatedData.currentYaw;
                            pLLookAtAndFovAnimatedData.currentYaw = f15;
                            pLLookAtAndFovAnimatedData.currentFov += pLLookAtAndFovAnimatedData.fovStep;
                            pLCamera.internalLookAt(pLLookAtAndFovAnimatedData.sender, f14, f15, true, false, true);
                            pLCamera.setInternalFov(pLLookAtAndFovAnimatedData.sender, pLLookAtAndFovAnimatedData.currentFov, true, false, true);
                            int i11 = pLLookAtAndFovAnimatedData.currentStep + 1;
                            pLLookAtAndFovAnimatedData.currentStep = i11;
                            if (i11 >= pLLookAtAndFovAnimatedData.maxStep) {
                                pLCamera.internalStopAnimation(pLLookAtAndFovAnimatedData.sender);
                                pLCamera.internalLookAt(pLLookAtAndFovAnimatedData.sender, pLLookAtAndFovAnimatedData.maxPitch, pLLookAtAndFovAnimatedData.maxYaw, true, true, true);
                                pLCamera.setInternalFov(pLLookAtAndFovAnimatedData.sender, pLLookAtAndFovAnimatedData.maxFov, true, true, true);
                            }
                        }
                    }, new Object[]{this, PLLookAtAndFovAnimatedData.PLLookAtAndFovAnimatedDataMake(obj, this, f11, f12, f13, 45)}, true), PLCameraAnimationType.PLCameraAnimationTypeLookAt);
                    return true;
                }
            } else if (internalLookAt(obj, f11, f12, false, true, false) && setInternalFov(obj, f13, false, true, false)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAtAndFovFactor(Object obj, float f11, float f12, float f13, boolean z11) {
        if (!this.mIsNotLocked || f13 < 0.0f || f13 > 1.0f) {
            return false;
        }
        return lookAtAndFov(obj, f11, f12, convertFovFactorToFov(f13), z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAtAndZoomFactor(Object obj, float f11, float f12, float f13, boolean z11) {
        if (!this.mIsNotLocked || f13 < 0.0f || f13 > 1.0f) {
            return false;
        }
        return lookAtAndFov(obj, f11, f12, convertFovFactorToFov(1.0f - f13), z11);
    }

    @Override // com.panoramagl.PLICamera
    public void reset(Object obj) {
        if (this.mIsNotLocked) {
            super.reset();
            internalStopAnimation(obj);
            setInternalFov(obj, this.mInitialFov, false, true, false);
            PLRotation pLRotation = this.mInitialLookAt;
            internalLookAt(obj, pLRotation.pitch, pLRotation.yaw, false, true, false);
            PLCameraListener pLCameraListener = this.mInternalListener;
            if (pLCameraListener != null) {
                pLCameraListener.didReset(obj, this);
            }
            PLCameraListener pLCameraListener2 = this.mListener;
            if (pLCameraListener2 != null) {
                pLCameraListener2.didReset(obj, this);
            }
        }
    }

    @Override // com.panoramagl.PLICamera
    public void rotate(Object obj, float f11, float f12) {
        if (this.mIsNotLocked) {
            super.rotate(f11, f12);
            float pitch = getPitch();
            float yaw = getYaw();
            float roll = getRoll();
            PLCameraListener pLCameraListener = this.mInternalListener;
            if (pLCameraListener != null) {
                pLCameraListener.didRotate(obj, this, pitch, yaw, roll);
            }
            PLCameraListener pLCameraListener2 = this.mListener;
            if (pLCameraListener2 != null) {
                pLCameraListener2.didRotate(obj, this, pitch, yaw, roll);
            }
        }
    }

    public void setAnimationTimer(NSTimer nSTimer) {
        NSTimer nSTimer2 = this.mAnimationTimer;
        if (nSTimer2 != null) {
            nSTimer2.invalidate();
            this.mAnimationTimer = null;
        }
        this.mAnimationTimer = nSTimer;
    }

    @Override // com.panoramagl.PLICamera
    public void setFovEnabled(boolean z11) {
        if (this.mIsNotLocked) {
            this.mIsFovEnabled = z11;
        }
    }

    @Override // com.panoramagl.PLICamera
    public boolean setFovFactor(float f11, boolean z11) {
        if (!this.mIsNotLocked || f11 < 0.0f || f11 > 1.0f) {
            return false;
        }
        return setFov(null, convertFovFactorToFov(f11), z11);
    }

    @Override // com.panoramagl.PLICamera
    public void setFovMax(float f11) {
        if (this.mIsNotLocked) {
            PLRange pLRange = this.mFovRange;
            if (f11 >= pLRange.min) {
                if (f11 > 179.0f) {
                    f11 = 179.0f;
                }
                pLRange.max = f11;
                setInitialFov(this.mInitialFov);
                setInternalFov(null, this.mFov, false, true, false);
            }
        }
    }

    @Override // com.panoramagl.PLICamera
    public void setFovMin(float f11) {
        if (this.mIsNotLocked) {
            PLRange pLRange = this.mFovRange;
            if (pLRange.max >= f11) {
                if (f11 < 0.01f) {
                    f11 = 0.01f;
                }
                pLRange.min = f11;
                setInitialFov(this.mInitialFov);
                setInternalFov(null, this.mFov, false, true, false);
            }
        }
    }

    @Override // com.panoramagl.PLICamera
    public void setFovRange(float f11, float f12) {
        if (!this.mIsNotLocked || f12 < f11) {
            return;
        }
        PLRange pLRange = this.mFovRange;
        if (f11 < 0.01f) {
            f11 = 0.01f;
        }
        if (f12 > 179.0f) {
            f12 = 179.0f;
        }
        pLRange.setValues(f11, f12);
        setInitialFov(this.mInitialFov);
        setInternalFov(null, this.mFov, false, true, false);
    }

    @Override // com.panoramagl.PLICamera
    public void setFovSensitivity(float f11) {
        if (!this.mIsNotLocked || f11 < 1.0f || f11 > 100.0f) {
            return;
        }
        setInternalFovSensitivity(f11);
    }

    @Override // com.panoramagl.PLICamera
    public void setInitialFov(float f11) {
        if (this.mIsNotLocked) {
            this.mInitialFov = PLMath.normalizeFov(f11, this.mFovRange);
        }
    }

    @Override // com.panoramagl.PLICamera
    public void setInitialPitch(float f11) {
        if (this.mIsNotLocked) {
            this.mInitialLookAt.pitch = getRotationAngleNormalized(f11, getPitchRange());
        }
    }

    @Override // com.panoramagl.PLICamera
    public void setInitialYaw(float f11) {
        if (this.mIsNotLocked) {
            this.mInitialLookAt.yaw = getRotationAngleNormalized(f11, getYawRange());
        }
    }

    public boolean setInternalFov(Object obj, float f11, boolean z11, boolean z12, boolean z13) {
        if (!z11 && !this.mIsFovEnabled) {
            return false;
        }
        float fNormalizeFov = PLMath.normalizeFov(f11, this.mFovRange);
        if (this.mFov == fNormalizeFov) {
            return false;
        }
        this.mFov = fNormalizeFov;
        if (!z12) {
            return true;
        }
        PLCameraListener pLCameraListener = this.mInternalListener;
        if (pLCameraListener != null) {
            pLCameraListener.didFov(obj, this, fNormalizeFov, z13);
        }
        PLCameraListener pLCameraListener2 = this.mListener;
        if (pLCameraListener2 == null) {
            return true;
        }
        pLCameraListener2.didFov(obj, this, fNormalizeFov, z13);
        return true;
    }

    public void setInternalFovRange(float f11, float f12) {
        PLRange pLRange = this.mFovRange;
        if (f11 < 0.01f) {
            f11 = 0.01f;
        }
        if (f12 > 179.0f) {
            f12 = 179.0f;
        }
        pLRange.setValues(f11, f12);
    }

    public void setInternalFovSensitivity(float f11) {
        if (this.mFovSensitivity != f11) {
            this.mFovSensitivity = f11;
            this.mFovSensitivityByDisplayPPI = (218.10446f / PLUtils.getDisplayPPI()) * f11;
        }
    }

    public void setInternalInitialFov(float f11) {
        this.mInitialFov = PLMath.normalizeFov(f11, this.mFovRange);
    }

    public void setInternalInitialPitch(float f11) {
        this.mInitialLookAt.pitch = getRotationAngleNormalized(f11, getPitchRange());
    }

    public void setInternalInitialYaw(float f11) {
        this.mInitialLookAt.yaw = getRotationAngleNormalized(f11, getYawRange());
    }

    @Override // com.panoramagl.PLICamera
    public void setInternalListener(PLCameraListener pLCameraListener) {
        this.mInternalListener = pLCameraListener;
    }

    public void setInternalMinDistanceToEnableFov(int i11) {
        this.mMinDistanceToEnableFov = i11;
    }

    public void setInternalRotationSensitivity(float f11) {
        if (this.mRotationSensitivity != f11) {
            this.mRotationSensitivity = f11;
            this.mRotationSensitivityByDisplayPPI = (218.10446f / PLUtils.getDisplayPPI()) * f11;
        }
    }

    public void setInternalZoomLevels(int i11) {
        this.mZoomLevels = i11;
    }

    @Override // com.panoramagl.PLICamera
    public void setListener(PLCameraListener pLCameraListener) {
        if (this.mIsNotLocked) {
            this.mListener = pLCameraListener;
        }
    }

    @Override // com.panoramagl.PLICamera
    public void setLocked(boolean z11) {
        this.mIsNotLocked = !z11;
    }

    @Override // com.panoramagl.PLICamera
    public void setMinDistanceToEnableFov(int i11) {
        if (!this.mIsNotLocked || i11 <= 0) {
            return;
        }
        this.mMinDistanceToEnableFov = i11;
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void setPitch(float f11) {
        if (this.mIsNotLocked) {
            setInternalPitch(f11);
        }
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void setRoll(float f11) {
        if (this.mIsNotLocked) {
            setInternalRoll(f11);
        }
    }

    @Override // com.panoramagl.PLICamera
    public void setRotationSensitivity(float f11) {
        if (!this.mIsNotLocked || f11 < 1.0f || f11 > 180.0f) {
            return;
        }
        setInternalRotationSensitivity(f11);
    }

    @Override // com.panoramagl.PLRenderableElementBase, com.panoramagl.PLIRenderableElement
    public void setVisible(boolean z11) {
        if (this.mIsNotLocked) {
            super.setVisible(z11);
        }
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void setX(float f11) {
        if (this.mIsNotLocked) {
            setInternalX(f11);
        }
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void setY(float f11) {
        if (this.mIsNotLocked) {
            setInternalY(f11);
        }
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void setYaw(float f11) {
        if (this.mIsNotLocked) {
            setInternalYaw(f11);
        }
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void setZ(float f11) {
        if (this.mIsNotLocked) {
            setInternalZ(f11);
        }
    }

    @Override // com.panoramagl.PLICamera
    public boolean setZoomFactor(float f11, boolean z11) {
        if (!this.mIsNotLocked || f11 < 0.0f || f11 > 1.0f) {
            return false;
        }
        return setFovFactor(null, 1.0f - f11, z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean setZoomLevel(int i11, boolean z11) {
        return setZoomLevel(null, i11, z11);
    }

    @Override // com.panoramagl.PLICamera
    public void setZoomLevels(int i11) {
        if (!this.mIsNotLocked || i11 <= 0) {
            return;
        }
        this.mZoomLevels = i11;
    }

    @Override // com.panoramagl.PLICamera
    public boolean stopAnimation(Object obj) {
        if (this.mIsNotLocked) {
            return internalStopAnimation(obj);
        }
        return false;
    }

    @Override // com.panoramagl.PLICamera
    public boolean zoomIn(Object obj, boolean z11) {
        return setZoomLevel(obj, getZoomLevel() + 1, z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean zoomOut(Object obj, boolean z11) {
        return setZoomLevel(obj, getZoomLevel() - 1, z11);
    }

    @Override // com.panoramagl.PLRenderableElementBase
    public void beginRender(GL10 gl10, PLIRenderer pLIRenderer) {
        rotate(gl10);
        translate(gl10);
    }

    @Override // com.panoramagl.PLICamera
    public PLRotation getLookAtRotation() {
        PLRotation rotation = getRotation();
        if (isReverseRotation()) {
            return this.mLookAtRotation.setValues(rotation);
        }
        return this.mLookAtRotation.setValues(-rotation.pitch, -rotation.yaw, -rotation.roll);
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAt(PLRotation pLRotation, boolean z11) {
        return lookAt(null, pLRotation.pitch, pLRotation.yaw, z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean setFov(float f11, boolean z11) {
        return setFov(null, f11, z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean setFovFactor(Object obj, float f11, boolean z11) {
        if (!this.mIsNotLocked || f11 < 0.0f || f11 > 1.0f) {
            return false;
        }
        return setFov(obj, convertFovFactorToFov(f11), z11);
    }

    @Override // com.panoramagl.PLICamera
    public void setInitialLookAt(float f11, float f12) {
        setInitialPitch(f11);
        setInitialYaw(f12);
    }

    public void setInternalVisible(boolean z11) {
        super.setVisible(z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean setZoomFactor(Object obj, float f11, boolean z11) {
        if (!this.mIsNotLocked || f11 < 0.0f || f11 > 1.0f) {
            return false;
        }
        return setFovFactor(obj, 1.0f - f11, z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean setZoomLevel(Object obj, int i11, boolean z11) {
        int i12;
        if (!this.mIsNotLocked || i11 < 0 || i11 > (i12 = this.mZoomLevels)) {
            return false;
        }
        PLRange pLRange = this.mFovRange;
        float f11 = pLRange.max;
        return setFov(obj, f11 - (((f11 - pLRange.min) / i12) * i11), z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAt(Object obj, PLRotation pLRotation, boolean z11) {
        return lookAt(obj, pLRotation.pitch, pLRotation.yaw, z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean setFov(Object obj, float f11, boolean z11) {
        if (this.mIsNotLocked) {
            if (z11) {
                if (!this.mIsAnimating && this.mIsFovEnabled) {
                    float fNormalizeFov = PLMath.normalizeFov(f11, this.mFovRange);
                    if (this.mFov != fNormalizeFov) {
                        internalStartAnimation(obj, NSTimer.scheduledTimerWithTimeInterval(0.022222223f, new NSTimer.Runnable() { // from class: com.panoramagl.PLCamera.1
                            @Override // com.panoramagl.ios.NSTimer.Runnable
                            public void run(NSTimer nSTimer, Object[] objArr) {
                                PLCamera pLCamera = (PLCamera) objArr[0];
                                PLFovAnimatedData pLFovAnimatedData = (PLFovAnimatedData) objArr[1];
                                float f12 = pLFovAnimatedData.fovStep + pLFovAnimatedData.currentFov;
                                pLFovAnimatedData.currentFov = f12;
                                pLCamera.setInternalFov(pLFovAnimatedData.sender, f12, true, false, true);
                                int i11 = pLFovAnimatedData.currentStep + 1;
                                pLFovAnimatedData.currentStep = i11;
                                if (i11 >= pLFovAnimatedData.maxStep) {
                                    pLCamera.internalStopAnimation(pLFovAnimatedData.sender);
                                    pLCamera.setInternalFov(pLFovAnimatedData.sender, pLFovAnimatedData.maxFov, true, true, true);
                                }
                            }
                        }, new Object[]{this, PLFovAnimatedData.PLFovAnimatedDataMake(obj, this, fNormalizeFov, 25)}, true), PLCameraAnimationType.PLCameraAnimationTypeFov);
                        return true;
                    }
                }
            } else {
                return setInternalFov(obj, f11, false, true, false);
            }
        }
        return false;
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAt(float f11, float f12) {
        if (this.mIsNotLocked) {
            return internalLookAt(null, f11, f12, false, true, false);
        }
        return false;
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAt(Object obj, float f11, float f12) {
        if (this.mIsNotLocked) {
            return internalLookAt(obj, f11, f12, false, true, false);
        }
        return false;
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAt(float f11, float f12, boolean z11) {
        return lookAt(null, f11, f12, z11);
    }

    @Override // com.panoramagl.PLICamera
    public boolean lookAt(Object obj, float f11, float f12, boolean z11) {
        if (this.mIsNotLocked) {
            if (z11) {
                if (!this.mIsAnimating && isPitchEnabled() && isYawEnabled()) {
                    internalStartAnimation(obj, NSTimer.scheduledTimerWithTimeInterval(0.022222223f, new NSTimer.Runnable() { // from class: com.panoramagl.PLCamera.2
                        @Override // com.panoramagl.ios.NSTimer.Runnable
                        public void run(NSTimer nSTimer, Object[] objArr) {
                            PLCamera pLCamera = (PLCamera) objArr[0];
                            PLLookAtAnimatedData pLLookAtAnimatedData = (PLLookAtAnimatedData) objArr[1];
                            float f13 = pLLookAtAnimatedData.pitchStep + pLLookAtAnimatedData.currentPitch;
                            pLLookAtAnimatedData.currentPitch = f13;
                            float f14 = pLLookAtAnimatedData.yawStep + pLLookAtAnimatedData.currentYaw;
                            pLLookAtAnimatedData.currentYaw = f14;
                            pLCamera.internalLookAt(pLLookAtAnimatedData.sender, f13, f14, true, false, true);
                            int i11 = pLLookAtAnimatedData.currentStep + 1;
                            pLLookAtAnimatedData.currentStep = i11;
                            if (i11 >= pLLookAtAnimatedData.maxStep) {
                                pLCamera.internalStopAnimation(pLLookAtAnimatedData.sender);
                                pLCamera.internalLookAt(pLLookAtAnimatedData.sender, pLLookAtAnimatedData.maxPitch, pLLookAtAnimatedData.maxYaw, true, true, true);
                            }
                        }
                    }, new Object[]{this, PLLookAtAnimatedData.PLLookAtAnimatedDataMake(obj, this, f11, f12, 45)}, true), PLCameraAnimationType.PLCameraAnimationTypeLookAt);
                    return true;
                }
            } else {
                return internalLookAt(obj, f11, f12, false, true, false);
            }
        }
        return false;
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void rotate(float f11, float f12, float f13) {
        rotate(null, f11, f12, f13);
    }

    @Override // com.panoramagl.PLICamera
    public void rotate(Object obj, float f11, float f12, float f13) {
        if (this.mIsNotLocked) {
            super.rotate(f11, f12, f13);
            float pitch = getPitch();
            float yaw = getYaw();
            float roll = getRoll();
            PLCameraListener pLCameraListener = this.mInternalListener;
            if (pLCameraListener != null) {
                pLCameraListener.didRotate(obj, this, pitch, yaw, roll);
            }
            PLCameraListener pLCameraListener2 = this.mListener;
            if (pLCameraListener2 != null) {
                pLCameraListener2.didRotate(obj, this, pitch, yaw, roll);
            }
        }
    }

    @Override // com.panoramagl.PLRenderableElementBase
    public void internalClear() {
    }

    @Override // com.panoramagl.PLICamera
    public void rotate(CGPoint cGPoint, CGPoint cGPoint2) {
        rotate((Object) null, cGPoint, cGPoint2);
    }

    @Override // com.panoramagl.PLICamera
    public void rotate(Object obj, CGPoint cGPoint, CGPoint cGPoint2) {
        if (this.mIsNotLocked) {
            float f11 = cGPoint2.f113210y - cGPoint.f113210y;
            float f12 = cGPoint.f113209x - cGPoint2.f113209x;
            boolean z11 = f11 != 0.0f;
            boolean z12 = f12 != 0.0f;
            if (z11 || z12) {
                float f13 = (this.mFov / 90.0f) * this.mRotationSensitivityByDisplayPPI;
                if (z11) {
                    setPitch(getPitch() + ((f11 / 4096.0f) * f13));
                }
                if (z12) {
                    setYaw(getYaw() + ((f12 / 4096.0f) * f13));
                }
                float pitch = getPitch();
                float yaw = getYaw();
                float roll = getRoll();
                PLCameraListener pLCameraListener = this.mInternalListener;
                if (pLCameraListener != null) {
                    pLCameraListener.didRotate(obj, this, pitch, yaw, roll);
                }
                PLCameraListener pLCameraListener2 = this.mListener;
                if (pLCameraListener2 != null) {
                    pLCameraListener2.didRotate(obj, this, pitch, yaw, roll);
                }
            }
        }
    }

    @Override // com.panoramagl.PLRenderableElementBase
    public void endRender(GL10 gl10, PLIRenderer pLIRenderer) {
    }

    @Override // com.panoramagl.PLRenderableElementBase
    public void internalRender(GL10 gl10, PLIRenderer pLIRenderer) {
    }
}
