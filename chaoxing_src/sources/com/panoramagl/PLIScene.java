package com.panoramagl;

import com.panoramagl.ios.structs.CGPoint;
import com.panoramagl.structs.PLPosition;
import java.util.List;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLIScene extends PLIRenderableElement, PLIReleaseView {
    boolean addElement(PLISceneElement pLISceneElement);

    PLPosition convertPointTo3DPoint(GL10 gl10, CGPoint cGPoint, float f11);

    void convertPointTo3DPoint(GL10 gl10, CGPoint cGPoint, float f11, PLPosition pLPosition);

    int elementsLength();

    PLICamera getCamera();

    PLISceneElement getElement(int i11);

    List<PLISceneElement> getElements(List<PLISceneElement> list);

    PLCameraListener getInternalCameraListener();

    PLIView getInternalView();

    boolean getWaitingForClick();

    boolean insertElement(PLISceneElement pLISceneElement, int i11);

    boolean isLocked();

    boolean removeAllElements();

    boolean removeElement(PLISceneElement pLISceneElement);

    PLISceneElement removeElementAtIndex(int i11);

    void resetAlpha();

    void setCamera(PLICamera pLICamera);

    void setInternalCameraListener(PLCameraListener pLCameraListener);

    void setInternalView(PLIView pLIView);

    void setLocked(boolean z11);

    void setWaitingForClick(boolean z11);
}
