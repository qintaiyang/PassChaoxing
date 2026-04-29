package com.panoramagl;

import com.panoramagl.computation.PLMath;
import com.panoramagl.structs.PLPosition;
import com.panoramagl.structs.PLRange;
import com.panoramagl.structs.PLRotation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLObject extends PLObjectBase implements PLIObject {
    private float mAlpha;
    private float mDefaultAlpha;
    private boolean mIsPitchEnabled;
    private boolean mIsReverseRotation;
    private boolean mIsRollEnabled;
    private boolean mIsXAxisEnabled;
    private boolean mIsYAxisEnabled;
    private boolean mIsYZAxisInverseRotation;
    private boolean mIsYawEnabled;
    private boolean mIsZAxisEnabled;
    private PLRange mPitchRange;
    private PLPosition mPosition;
    private PLRange mRollRange;
    private PLRotation mRotation;
    private PLRange mTempRange;
    private PLRange mXRange;
    private PLRange mYRange;
    private PLRange mYawRange;
    private PLRange mZRange;

    public void finalize() throws Throwable {
        this.mPosition = null;
        this.mTempRange = null;
        this.mZRange = null;
        this.mYRange = null;
        this.mXRange = null;
        this.mRotation = null;
        this.mRollRange = null;
        this.mYawRange = null;
        this.mPitchRange = null;
        super.finalize();
    }

    public void reset() {
        setRotation(0.0f, 0.0f, 0.0f);
        setInternalAlpha(this.mDefaultAlpha);
    }

    @Override // com.panoramagl.PLIObject
    public void rotate(PLRotation pLRotation) {
        if (pLRotation != null) {
            setPitch(pLRotation.pitch);
            setYaw(pLRotation.yaw);
            setRoll(pLRotation.roll);
        }
    }

    @Override // com.panoramagl.PLIObject
    public void setPitchRange(PLRange pLRange) {
        this.mPitchRange.setValues(pLRange);
    }

    @Override // com.panoramagl.PLIObject
    public void setPosition(PLPosition pLPosition) {
        if (pLPosition != null) {
            setX(pLPosition.f113216x);
            setY(pLPosition.f113217y);
            setZ(pLPosition.f113218z);
        }
    }

    @Override // com.panoramagl.PLIObject
    public void setRollRange(PLRange pLRange) {
        this.mRollRange.setValues(pLRange);
    }

    @Override // com.panoramagl.PLIObject
    public void setRotation(PLRotation pLRotation) {
        if (pLRotation != null) {
            setPitch(pLRotation.pitch);
            setYaw(pLRotation.yaw);
            setRoll(pLRotation.roll);
        }
    }

    @Override // com.panoramagl.PLIObject
    public void setXRange(PLRange pLRange) {
        this.mXRange.setValues(pLRange);
    }

    @Override // com.panoramagl.PLIObject
    public void setYRange(PLRange pLRange) {
        this.mYRange.setValues(pLRange);
    }

    @Override // com.panoramagl.PLIObject
    public void setYawRange(PLRange pLRange) {
        this.mYawRange.setValues(pLRange);
    }

    @Override // com.panoramagl.PLIObject
    public void setZRange(PLRange pLRange) {
        this.mZRange.setValues(pLRange);
    }

    @Override // com.panoramagl.PLIObject
    public void translate(PLPosition pLPosition) {
        if (pLPosition != null) {
            setX(pLPosition.f113216x);
            setY(pLPosition.f113217y);
            setZ(pLPosition.f113218z);
        }
    }

    public boolean clonePropertiesOf(PLIObject pLIObject) {
        if (pLIObject == null) {
            return false;
        }
        setXAxisEnabled(pLIObject.isXAxisEnabled());
        setYAxisEnabled(pLIObject.isYAxisEnabled());
        setZAxisEnabled(pLIObject.isZAxisEnabled());
        setPitchEnabled(pLIObject.isPitchEnabled());
        setYawEnabled(pLIObject.isYawEnabled());
        setRollEnabled(pLIObject.isRollEnabled());
        setReverseRotation(pLIObject.isReverseRotation());
        setYZAxisInverseRotation(pLIObject.isYZAxisInverseRotation());
        setXRange(pLIObject.getXRange());
        setYRange(pLIObject.getYRange());
        setZRange(pLIObject.getZRange());
        setPitchRange(pLIObject.getPitchRange());
        setYawRange(pLIObject.getYawRange());
        setRollRange(pLIObject.getRollRange());
        setX(pLIObject.getX());
        setY(pLIObject.getY());
        setZ(pLIObject.getZ());
        setPitch(pLIObject.getPitch());
        setYaw(pLIObject.getYaw());
        setRoll(pLIObject.getRoll());
        setDefaultAlpha(pLIObject.getDefaultAlpha());
        setAlpha(pLIObject.getAlpha());
        return true;
    }

    @Override // com.panoramagl.PLIObject
    public float getAlpha() {
        return this.mAlpha;
    }

    @Override // com.panoramagl.PLIObject
    public float getDefaultAlpha() {
        return this.mDefaultAlpha;
    }

    @Override // com.panoramagl.PLIObject
    public float getPitch() {
        return this.mRotation.pitch;
    }

    @Override // com.panoramagl.PLIObject
    public float getPitchMax() {
        return this.mPitchRange.max;
    }

    @Override // com.panoramagl.PLIObject
    public float getPitchMin() {
        return this.mPitchRange.min;
    }

    @Override // com.panoramagl.PLIObject
    public PLRange getPitchRange() {
        return this.mPitchRange;
    }

    @Override // com.panoramagl.PLIObject
    public PLPosition getPosition() {
        return this.mPosition;
    }

    @Override // com.panoramagl.PLIObject
    public float getRoll() {
        return this.mRotation.roll;
    }

    @Override // com.panoramagl.PLIObject
    public float getRollMax() {
        return this.mRollRange.max;
    }

    @Override // com.panoramagl.PLIObject
    public float getRollMin() {
        return this.mRollRange.min;
    }

    @Override // com.panoramagl.PLIObject
    public PLRange getRollRange() {
        return this.mRollRange;
    }

    @Override // com.panoramagl.PLIObject
    public PLRotation getRotation() {
        return this.mRotation;
    }

    public float getRotationAngleNormalized(float f11, PLRange pLRange) {
        return PLMath.normalizeAngle(f11, this.mTempRange.setValues(-pLRange.max, -pLRange.min));
    }

    public PLRange getTempRange() {
        return this.mTempRange;
    }

    @Override // com.panoramagl.PLIObject
    public float getX() {
        return this.mPosition.f113216x;
    }

    @Override // com.panoramagl.PLIObject
    public float getXMax() {
        return this.mXRange.max;
    }

    @Override // com.panoramagl.PLIObject
    public float getXMin() {
        return this.mXRange.min;
    }

    @Override // com.panoramagl.PLIObject
    public PLRange getXRange() {
        return this.mXRange;
    }

    @Override // com.panoramagl.PLIObject
    public float getY() {
        return this.mPosition.f113217y;
    }

    @Override // com.panoramagl.PLIObject
    public float getYMax() {
        return this.mYRange.max;
    }

    @Override // com.panoramagl.PLIObject
    public float getYMin() {
        return this.mYRange.min;
    }

    @Override // com.panoramagl.PLIObject
    public PLRange getYRange() {
        return this.mYRange;
    }

    @Override // com.panoramagl.PLIObject
    public float getYaw() {
        return this.mRotation.yaw;
    }

    @Override // com.panoramagl.PLIObject
    public float getYawMax() {
        return this.mYawRange.max;
    }

    @Override // com.panoramagl.PLIObject
    public float getYawMin() {
        return this.mYawRange.min;
    }

    @Override // com.panoramagl.PLIObject
    public PLRange getYawRange() {
        return this.mYawRange;
    }

    @Override // com.panoramagl.PLIObject
    public float getZ() {
        return this.mPosition.f113218z;
    }

    @Override // com.panoramagl.PLIObject
    public float getZMax() {
        return this.mZRange.max;
    }

    @Override // com.panoramagl.PLIObject
    public float getZMin() {
        return this.mZRange.min;
    }

    @Override // com.panoramagl.PLIObject
    public PLRange getZRange() {
        return this.mZRange;
    }

    @Override // com.panoramagl.PLIObject
    public boolean isPitchEnabled() {
        return this.mIsPitchEnabled;
    }

    @Override // com.panoramagl.PLIObject
    public boolean isReverseRotation() {
        return this.mIsReverseRotation;
    }

    @Override // com.panoramagl.PLIObject
    public boolean isRollEnabled() {
        return this.mIsRollEnabled;
    }

    @Override // com.panoramagl.PLIObject
    public boolean isXAxisEnabled() {
        return this.mIsXAxisEnabled;
    }

    @Override // com.panoramagl.PLIObject
    public boolean isYAxisEnabled() {
        return this.mIsYAxisEnabled;
    }

    @Override // com.panoramagl.PLIObject
    public boolean isYZAxisInverseRotation() {
        return this.mIsYZAxisInverseRotation;
    }

    @Override // com.panoramagl.PLIObject
    public boolean isYawEnabled() {
        return this.mIsYawEnabled;
    }

    @Override // com.panoramagl.PLIObject
    public boolean isZAxisEnabled() {
        return this.mIsZAxisEnabled;
    }

    @Override // com.panoramagl.PLIObject
    public void setAlpha(float f11) {
        this.mAlpha = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setDefaultAlpha(float f11) {
        this.mDefaultAlpha = f11;
    }

    public void setInternalAlpha(float f11) {
        this.mAlpha = f11;
    }

    public void setInternalDefaultAlpha(float f11) {
        this.mDefaultAlpha = f11;
    }

    public void setInternalPitch(float f11) {
        this.mRotation.pitch = getRotationAngleNormalized(f11, this.mPitchRange);
    }

    public void setInternalPitchRange(float f11, float f12) {
        this.mPitchRange.setValues(f11, f12);
    }

    public void setInternalRoll(float f11) {
        this.mRotation.roll = getRotationAngleNormalized(f11, this.mRollRange);
    }

    public void setInternalRollRange(float f11, float f12) {
        this.mRollRange.setValues(f11, f12);
    }

    public void setInternalX(float f11) {
        this.mPosition.f113216x = PLMath.valueInRange(f11, this.mXRange);
    }

    public void setInternalXRange(float f11, float f12) {
        this.mXRange.setValues(f11, f12);
    }

    public void setInternalY(float f11) {
        this.mPosition.f113217y = PLMath.valueInRange(f11, this.mYRange);
    }

    public void setInternalYRange(float f11, float f12) {
        this.mYRange.setValues(f11, f12);
    }

    public void setInternalYaw(float f11) {
        this.mRotation.yaw = getRotationAngleNormalized(f11, this.mYawRange);
    }

    public void setInternalYawRange(float f11, float f12) {
        this.mYawRange.setValues(f11, f12);
    }

    public void setInternalZ(float f11) {
        this.mPosition.f113218z = PLMath.valueInRange(f11, this.mZRange);
    }

    public void setInternalZRange(float f11, float f12) {
        this.mZRange.setValues(f11, f12);
    }

    public void setPitch(float f11) {
        if (this.mIsPitchEnabled) {
            this.mRotation.pitch = getRotationAngleNormalized(f11, this.mPitchRange);
        }
    }

    @Override // com.panoramagl.PLIObject
    public void setPitchEnabled(boolean z11) {
        this.mIsPitchEnabled = z11;
    }

    @Override // com.panoramagl.PLIObject
    public void setPitchMax(float f11) {
        this.mPitchRange.max = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setPitchMin(float f11) {
        this.mPitchRange.min = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setPitchRange(float f11, float f12) {
        this.mPitchRange.setValues(f11, f12);
    }

    @Override // com.panoramagl.PLIObject
    public void setReverseRotation(boolean z11) {
        this.mIsReverseRotation = z11;
    }

    public void setRoll(float f11) {
        if (this.mIsRollEnabled) {
            this.mRotation.roll = getRotationAngleNormalized(f11, this.mRollRange);
        }
    }

    @Override // com.panoramagl.PLIObject
    public void setRollEnabled(boolean z11) {
        this.mIsRollEnabled = z11;
    }

    @Override // com.panoramagl.PLIObject
    public void setRollMax(float f11) {
        this.mRollRange.max = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setRollMin(float f11) {
        this.mRollRange.min = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setRollRange(float f11, float f12) {
        this.mRollRange.setValues(f11, f12);
    }

    public void setX(float f11) {
        if (this.mIsXAxisEnabled) {
            this.mPosition.f113216x = PLMath.valueInRange(f11, this.mXRange);
        }
    }

    @Override // com.panoramagl.PLIObject
    public void setXAxisEnabled(boolean z11) {
        this.mIsXAxisEnabled = z11;
    }

    @Override // com.panoramagl.PLIObject
    public void setXMax(float f11) {
        this.mXRange.max = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setXMin(float f11) {
        this.mXRange.min = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setXRange(float f11, float f12) {
        this.mXRange.setValues(f11, f12);
    }

    public void setY(float f11) {
        if (this.mIsYAxisEnabled) {
            this.mPosition.f113217y = PLMath.valueInRange(f11, this.mYRange);
        }
    }

    @Override // com.panoramagl.PLIObject
    public void setYAxisEnabled(boolean z11) {
        this.mIsYAxisEnabled = z11;
    }

    @Override // com.panoramagl.PLIObject
    public void setYMax(float f11) {
        this.mYRange.max = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setYMin(float f11) {
        this.mYRange.min = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setYRange(float f11, float f12) {
        this.mYRange.setValues(f11, f12);
    }

    @Override // com.panoramagl.PLIObject
    public void setYZAxisInverseRotation(boolean z11) {
        this.mIsYZAxisInverseRotation = z11;
    }

    public void setYaw(float f11) {
        if (this.mIsYawEnabled) {
            this.mRotation.yaw = getRotationAngleNormalized(f11, this.mYawRange);
        }
    }

    @Override // com.panoramagl.PLIObject
    public void setYawEnabled(boolean z11) {
        this.mIsYawEnabled = z11;
    }

    @Override // com.panoramagl.PLIObject
    public void setYawMax(float f11) {
        this.mYawRange.max = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setYawMin(float f11) {
        this.mYawRange.min = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setYawRange(float f11, float f12) {
        this.mYawRange.setValues(f11, f12);
    }

    public void setZ(float f11) {
        if (this.mIsZAxisEnabled) {
            this.mPosition.f113218z = PLMath.valueInRange(f11, this.mZRange);
        }
    }

    @Override // com.panoramagl.PLIObject
    public void setZAxisEnabled(boolean z11) {
        this.mIsZAxisEnabled = z11;
    }

    @Override // com.panoramagl.PLIObject
    public void setZMax(float f11) {
        this.mZRange.max = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setZMin(float f11) {
        this.mZRange.min = f11;
    }

    @Override // com.panoramagl.PLIObject
    public void setZRange(float f11, float f12) {
        this.mZRange.setValues(f11, f12);
    }

    @Override // com.panoramagl.PLObjectBase
    public void initializeValues() {
        this.mXRange = PLRange.PLRangeMake(-1000000.0f, Float.MAX_VALUE);
        this.mYRange = PLRange.PLRangeMake(-1000000.0f, Float.MAX_VALUE);
        this.mZRange = PLRange.PLRangeMake(-1000000.0f, Float.MAX_VALUE);
        this.mPitchRange = PLRange.PLRangeMake(-90.0f, 90.0f);
        this.mYawRange = PLRange.PLRangeMake(-180.0f, 180.0f);
        this.mRollRange = PLRange.PLRangeMake(-180.0f, 180.0f);
        this.mTempRange = PLRange.PLRangeMake(0.0f, 0.0f);
        this.mIsZAxisEnabled = true;
        this.mIsYAxisEnabled = true;
        this.mIsXAxisEnabled = true;
        this.mIsRollEnabled = true;
        this.mIsYawEnabled = true;
        this.mIsPitchEnabled = true;
        this.mIsReverseRotation = false;
        this.mIsYZAxisInverseRotation = true;
        this.mPosition = PLPosition.PLPositionMake(0.0f, 0.0f, 0.0f);
        this.mRotation = PLRotation.PLRotationMake(0.0f, 0.0f, 0.0f);
        this.mDefaultAlpha = 1.0f;
        this.mAlpha = 1.0f;
    }

    public void rotate(float f11, float f12) {
        setPitch(f11);
        setYaw(f12);
    }

    @Override // com.panoramagl.PLIObject
    public void setPosition(float f11, float f12, float f13) {
        setX(f11);
        setY(f12);
        setZ(f13);
    }

    @Override // com.panoramagl.PLIObject
    public void setRotation(float f11, float f12) {
        setPitch(f11);
        setYaw(f12);
    }

    @Override // com.panoramagl.PLIObject
    public void translate(float f11, float f12) {
        setX(f11);
        setY(f12);
    }

    public void rotate(float f11, float f12, float f13) {
        setPitch(f11);
        setYaw(f12);
        setRoll(f13);
    }

    @Override // com.panoramagl.PLIObject
    public void setRotation(float f11, float f12, float f13) {
        setPitch(f11);
        setYaw(f12);
        setRoll(f13);
    }

    @Override // com.panoramagl.PLIObject
    public void translate(float f11, float f12, float f13) {
        setX(f11);
        setY(f12);
        setZ(f13);
    }
}
