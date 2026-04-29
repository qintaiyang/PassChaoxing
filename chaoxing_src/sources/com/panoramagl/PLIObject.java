package com.panoramagl;

import com.panoramagl.structs.PLPosition;
import com.panoramagl.structs.PLRange;
import com.panoramagl.structs.PLRotation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLIObject {
    boolean clonePropertiesOf(PLIObject pLIObject);

    float getAlpha();

    float getDefaultAlpha();

    float getPitch();

    float getPitchMax();

    float getPitchMin();

    PLRange getPitchRange();

    PLPosition getPosition();

    float getRoll();

    float getRollMax();

    float getRollMin();

    PLRange getRollRange();

    PLRotation getRotation();

    float getX();

    float getXMax();

    float getXMin();

    PLRange getXRange();

    float getY();

    float getYMax();

    float getYMin();

    PLRange getYRange();

    float getYaw();

    float getYawMax();

    float getYawMin();

    PLRange getYawRange();

    float getZ();

    float getZMax();

    float getZMin();

    PLRange getZRange();

    boolean isPitchEnabled();

    boolean isReverseRotation();

    boolean isRollEnabled();

    boolean isXAxisEnabled();

    boolean isYAxisEnabled();

    boolean isYZAxisInverseRotation();

    boolean isYawEnabled();

    boolean isZAxisEnabled();

    void reset();

    void rotate(float f11, float f12);

    void rotate(float f11, float f12, float f13);

    void rotate(PLRotation pLRotation);

    void setAlpha(float f11);

    void setDefaultAlpha(float f11);

    void setPitch(float f11);

    void setPitchEnabled(boolean z11);

    void setPitchMax(float f11);

    void setPitchMin(float f11);

    void setPitchRange(float f11, float f12);

    void setPitchRange(PLRange pLRange);

    void setPosition(float f11, float f12, float f13);

    void setPosition(PLPosition pLPosition);

    void setReverseRotation(boolean z11);

    void setRoll(float f11);

    void setRollEnabled(boolean z11);

    void setRollMax(float f11);

    void setRollMin(float f11);

    void setRollRange(float f11, float f12);

    void setRollRange(PLRange pLRange);

    void setRotation(float f11, float f12);

    void setRotation(float f11, float f12, float f13);

    void setRotation(PLRotation pLRotation);

    void setX(float f11);

    void setXAxisEnabled(boolean z11);

    void setXMax(float f11);

    void setXMin(float f11);

    void setXRange(float f11, float f12);

    void setXRange(PLRange pLRange);

    void setY(float f11);

    void setYAxisEnabled(boolean z11);

    void setYMax(float f11);

    void setYMin(float f11);

    void setYRange(float f11, float f12);

    void setYRange(PLRange pLRange);

    void setYZAxisInverseRotation(boolean z11);

    void setYaw(float f11);

    void setYawEnabled(boolean z11);

    void setYawMax(float f11);

    void setYawMin(float f11);

    void setYawRange(float f11, float f12);

    void setYawRange(PLRange pLRange);

    void setZ(float f11);

    void setZAxisEnabled(boolean z11);

    void setZMax(float f11);

    void setZMin(float f11);

    void setZRange(float f11, float f12);

    void setZRange(PLRange pLRange);

    void translate(float f11, float f12);

    void translate(float f11, float f12, float f13);

    void translate(PLPosition pLPosition);
}
