package com.panoramagl;

import com.panoramagl.ios.structs.CGPoint;
import com.panoramagl.structs.PLRange;
import com.panoramagl.structs.PLRotation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLICamera extends PLIRenderableElement {
    boolean addFov(float f11);

    boolean addFov(Object obj, float f11);

    PLICamera clone();

    float getFov();

    float getFovFactor();

    float getFovMax();

    float getFovMin();

    PLRange getFovRange();

    float getFovSensitivity();

    float getInitialFov();

    PLRotation getInitialLookAt();

    float getInitialPitch();

    float getInitialYaw();

    PLCameraListener getInternalListener();

    PLCameraListener getListener();

    PLRotation getLookAtRotation();

    int getMinDistanceToEnableFov();

    float getRotationSensitivity();

    float getZoomFactor();

    int getZoomLevel();

    int getZoomLevels();

    boolean isAnimating();

    boolean isFovEnabled();

    boolean isLocked();

    boolean lookAt(float f11, float f12);

    boolean lookAt(float f11, float f12, boolean z11);

    boolean lookAt(PLRotation pLRotation);

    boolean lookAt(PLRotation pLRotation, boolean z11);

    boolean lookAt(Object obj, float f11, float f12);

    boolean lookAt(Object obj, float f11, float f12, boolean z11);

    boolean lookAt(Object obj, PLRotation pLRotation);

    boolean lookAt(Object obj, PLRotation pLRotation, boolean z11);

    boolean lookAtAndFov(float f11, float f12, float f13, boolean z11);

    boolean lookAtAndFov(Object obj, float f11, float f12, float f13, boolean z11);

    boolean lookAtAndFovFactor(float f11, float f12, float f13, boolean z11);

    boolean lookAtAndFovFactor(Object obj, float f11, float f12, float f13, boolean z11);

    boolean lookAtAndZoomFactor(float f11, float f12, float f13, boolean z11);

    boolean lookAtAndZoomFactor(Object obj, float f11, float f12, float f13, boolean z11);

    void reset(Object obj);

    void rotate(CGPoint cGPoint, CGPoint cGPoint2);

    void rotate(Object obj, float f11, float f12);

    void rotate(Object obj, float f11, float f12, float f13);

    void rotate(Object obj, CGPoint cGPoint, CGPoint cGPoint2);

    void setFov(float f11);

    boolean setFov(float f11, boolean z11);

    boolean setFov(Object obj, float f11, boolean z11);

    void setFovEnabled(boolean z11);

    void setFovFactor(float f11);

    boolean setFovFactor(float f11, boolean z11);

    boolean setFovFactor(Object obj, float f11, boolean z11);

    void setFovMax(float f11);

    void setFovMin(float f11);

    void setFovRange(float f11, float f12);

    void setFovRange(PLRange pLRange);

    void setFovSensitivity(float f11);

    void setInitialFov(float f11);

    void setInitialLookAt(float f11, float f12);

    void setInitialLookAt(PLRotation pLRotation);

    void setInitialPitch(float f11);

    void setInitialYaw(float f11);

    void setInternalListener(PLCameraListener pLCameraListener);

    void setListener(PLCameraListener pLCameraListener);

    void setLocked(boolean z11);

    void setMinDistanceToEnableFov(int i11);

    void setRotationSensitivity(float f11);

    void setZoomFactor(float f11);

    boolean setZoomFactor(float f11, boolean z11);

    boolean setZoomFactor(Object obj, float f11, boolean z11);

    void setZoomLevel(int i11);

    boolean setZoomLevel(int i11, boolean z11);

    boolean setZoomLevel(Object obj, int i11, boolean z11);

    void setZoomLevels(int i11);

    boolean stopAnimation();

    boolean stopAnimation(Object obj);

    boolean zoomIn(Object obj, boolean z11);

    boolean zoomIn(boolean z11);

    boolean zoomOut(Object obj, boolean z11);

    boolean zoomOut(boolean z11);
}
