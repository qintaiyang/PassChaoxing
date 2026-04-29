package com.panoramagl;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.panoramagl.computation.PLIntersection;
import com.panoramagl.computation.PLVector3;
import com.panoramagl.enumerations.PLSceneElementTouchStatus;
import com.panoramagl.hotspots.PLIHotspot;
import com.panoramagl.ios.structs.CGPoint;
import com.panoramagl.ios.structs.CGRect;
import com.panoramagl.opengl.GLUES;
import com.panoramagl.opengl.matrix.MatrixGrabber;
import com.panoramagl.structs.PLPosition;
import com.panoramagl.utils.PLOpenGLSupport;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class PLSceneBase extends PLRenderableElementBase implements PLIScene {
    private PLICamera mCamera;
    private PLCollisionData mCollisionData;
    private List<PLISceneElement> mElements;
    private PLCameraListener mInternalCameraListener;
    private boolean mIsLocked;
    private boolean mIsWaitingForClick;
    private MatrixGrabber mMatrixGrabber;
    private float[] mModelMatrix;
    private float[] mPosition;
    private float[] mProjectionMatrix;
    private PLIView mView;
    private int[] mViewport;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PLCollisionData {
        public PLVector3[] ray = {new PLVector3(), new PLVector3()};
        public PLVector3[] hitPoint = {new PLVector3()};
        public PLVector3[] points = {new PLVector3(), new PLVector3(), new PLVector3(), new PLVector3()};

        public void finalize() throws Throwable {
            this.points = null;
            this.hitPoint = null;
            this.ray = null;
            super.finalize();
        }

        public static PLCollisionData PLCollisionDataMake() {
            return new PLCollisionData();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class PLSceneElementEventRunnable implements Runnable {
        private PLISceneElement mElement;
        private PLPosition mScene3DPoint;
        private CGPoint mScreenPoint;
        private PLSceneElementTouchStatus mTouchStatus;
        private PLIView mView;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public void finalize() throws Throwable {
            this.mView = null;
            this.mElement = null;
            this.mScreenPoint = null;
            this.mScene3DPoint = null;
            this.mTouchStatus = null;
            super.finalize();
        }

        public PLSceneElementEventRunnable(PLIView pLIView, PLISceneElement pLISceneElement, CGPoint cGPoint, PLPosition pLPosition, PLSceneElementTouchStatus pLSceneElementTouchStatus) {
            this.mView = pLIView;
            this.mElement = pLISceneElement;
            this.mScreenPoint = cGPoint;
            this.mScene3DPoint = pLPosition;
            this.mTouchStatus = pLSceneElementTouchStatus;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            PLViewListener listener = this.mView.getListener();
            if (listener != null) {
                int i11 = C298551.$SwitchMap$com$panoramagl$enumerations$PLSceneElementTouchStatus[this.mTouchStatus.ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            listener.onDidOutElement(this.mView, this.mElement, this.mScreenPoint, this.mScene3DPoint);
                            PLISceneElement pLISceneElement = this.mElement;
                            if (pLISceneElement instanceof PLIHotspot) {
                                listener.onDidOutHotspot(this.mView, (PLIHotspot) pLISceneElement, this.mScreenPoint, this.mScene3DPoint);
                            }
                        }
                    } else {
                        listener.onDidClickElement(this.mView, this.mElement, this.mScreenPoint, this.mScene3DPoint);
                        PLISceneElement pLISceneElement2 = this.mElement;
                        if (pLISceneElement2 instanceof PLIHotspot) {
                            listener.onDidClickHotspot(this.mView, (PLIHotspot) pLISceneElement2, this.mScreenPoint, this.mScene3DPoint);
                        }
                    }
                } else {
                    listener.onDidOverElement(this.mView, this.mElement, this.mScreenPoint, this.mScene3DPoint);
                    PLISceneElement pLISceneElement3 = this.mElement;
                    if (pLISceneElement3 instanceof PLIHotspot) {
                        listener.onDidOverHotspot(this.mView, (PLIHotspot) pLISceneElement3, this.mScreenPoint, this.mScene3DPoint);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.panoramagl.PLIScene
    public PLPosition convertPointTo3DPoint(GL10 gl10, CGPoint cGPoint, float f11) {
        PLPosition pLPositionPLPositionMake = PLPosition.PLPositionMake(0.0f, 0.0f, 0.0f);
        convertPointTo3DPoint(gl10, cGPoint, f11, pLPositionPLPositionMake);
        return pLPositionPLPositionMake;
    }

    public List<PLISceneElement> getElements() {
        return this.mElements;
    }

    @Override // com.panoramagl.PLRenderableElementBase
    public void internalClear() {
        removeAllElements(true);
    }

    @Override // com.panoramagl.PLIReleaseView
    public void releaseView() {
        this.mView = null;
        this.mInternalCameraListener = null;
    }

    @Override // com.panoramagl.PLIScene
    public boolean removeAllElements() {
        if (this.mElements.size() <= 0) {
            return false;
        }
        synchronized (this.mElements) {
            this.mElements.clear();
        }
        return true;
    }

    public void renderRenderableElements(GL10 gl10, PLIRenderer pLIRenderer, List<? extends PLIRenderableElement> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            list.get(i11).render(gl10, pLIRenderer);
        }
    }

    public void resetObjectsAlpha(List<? extends PLIObject> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            PLIObject pLIObject = list.get(i11);
            pLIObject.setAlpha(pLIObject.getDefaultAlpha());
        }
    }

    public void setObjectsAlpha(List<? extends PLIObject> list, float f11) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            list.get(i11).setAlpha(f11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.panoramagl.PLSceneBase$1 */
    public static /* synthetic */ class C298551 {
        static final /* synthetic */ int[] $SwitchMap$com$panoramagl$enumerations$PLSceneElementTouchStatus;

        static {
            int[] iArr = new int[PLSceneElementTouchStatus.values().length];
            $SwitchMap$com$panoramagl$enumerations$PLSceneElementTouchStatus = iArr;
            try {
                iArr[PLSceneElementTouchStatus.PLSceneElementTouchStatusOver.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$panoramagl$enumerations$PLSceneElementTouchStatus[PLSceneElementTouchStatus.PLSceneElementTouchStatusDown.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$panoramagl$enumerations$PLSceneElementTouchStatus[PLSceneElementTouchStatus.PLSceneElementTouchStatusOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.panoramagl.PLIScene
    public boolean addElement(PLISceneElement pLISceneElement) {
        if (pLISceneElement == null) {
            return false;
        }
        synchronized (this.mElements) {
            this.mElements.add(pLISceneElement);
        }
        return true;
    }

    public int checkCollisionsWithRay(GL10 gl10, PLVector3[] pLVector3Arr, CGPoint cGPoint, boolean z11) {
        return checkSceneElementsCollisionWithRay(gl10, this.mElements, pLVector3Arr, cGPoint, z11);
    }

    public int checkSceneElementsCollisionWithRay(GL10 gl10, List<? extends PLISceneElement> list, PLVector3[] pLVector3Arr, CGPoint cGPoint, boolean z11) {
        float[] vertexs;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= list.size()) {
                break;
            }
            PLISceneElement pLISceneElement = list.get(i11);
            if (pLISceneElement.isCollisionEnabled() && (vertexs = pLISceneElement.getVertexs()) != null && vertexs.length == 12) {
                this.mCollisionData.points[0].setValues(vertexs[0], vertexs[1], vertexs[2]);
                this.mCollisionData.points[1].setValues(vertexs[3], vertexs[4], vertexs[5]);
                this.mCollisionData.points[2].setValues(vertexs[6], vertexs[7], vertexs[8]);
                this.mCollisionData.points[3].setValues(vertexs[9], vertexs[10], vertexs[11]);
                PLCollisionData pLCollisionData = this.mCollisionData;
                PLVector3[] pLVector3Arr2 = pLCollisionData.points;
                if (PLIntersection.checkLineBox(pLVector3Arr, pLVector3Arr2[0], pLVector3Arr2[1], pLVector3Arr2[2], pLVector3Arr2[3], pLCollisionData.hitPoint)) {
                    if (z11) {
                        if (pLISceneElement.getTouchStatus() != PLSceneElementTouchStatus.PLSceneElementTouchStatusOut) {
                            pLISceneElement.touchMove(this);
                        } else if (pLISceneElement.touchOver(this)) {
                            performSceneElementOverEvent(this.mView, pLISceneElement, cGPoint, this.mCollisionData.hitPoint[0].getPosition(new PLPosition()));
                        }
                        i12++;
                    } else if (pLISceneElement.touchDown(this)) {
                        performSceneElementClickEvent(this.mView, pLISceneElement, cGPoint, this.mCollisionData.hitPoint[0].getPosition(new PLPosition()));
                        return i12;
                    }
                } else if (pLISceneElement.getTouchStatus() != PLSceneElementTouchStatus.PLSceneElementTouchStatusOut) {
                    pLISceneElement.touchOut(this);
                    performSceneElementOutEvent(this.mView, pLISceneElement, cGPoint, this.mCollisionData.hitPoint[0].getPosition(new PLPosition()));
                }
            }
            i11++;
        }
        return i12;
    }

    public void createRayWithPoint(GL10 gl10, PLIRenderer pLIRenderer, CGPoint cGPoint, PLVector3[] pLVector3Arr) {
        CGRect viewport = pLIRenderer.getViewport();
        int[] iArr = this.mViewport;
        iArr[0] = viewport.f113211x;
        iArr[1] = viewport.f113212y;
        iArr[2] = viewport.width;
        iArr[3] = viewport.height;
        float f11 = pLIRenderer.getSize().height - cGPoint.f113210y;
        GLUES.gluUnProject(cGPoint.f113209x, f11, 0.0f, this.mModelMatrix, 0, this.mProjectionMatrix, 0, this.mViewport, 0, this.mPosition, 0);
        pLVector3Arr[0].setValues(this.mPosition);
        GLUES.gluUnProject(cGPoint.f113209x, f11, 1.0f, this.mModelMatrix, 0, this.mProjectionMatrix, 0, this.mViewport, 0, this.mPosition, 0);
        pLVector3Arr[1].setValues(this.mPosition);
    }

    @Override // com.panoramagl.PLIScene
    public int elementsLength() {
        return this.mElements.size();
    }

    @Override // com.panoramagl.PLIScene
    public PLICamera getCamera() {
        return this.mCamera;
    }

    @Override // com.panoramagl.PLIScene
    public PLISceneElement getElement(int i11) {
        if (i11 < 0 || i11 >= this.mElements.size()) {
            return null;
        }
        return this.mElements.get(i11);
    }

    @Override // com.panoramagl.PLIScene
    public List<PLISceneElement> getElements(List<PLISceneElement> list) {
        if (list == null || this.mElements.size() <= 0) {
            return list;
        }
        synchronized (this.mElements) {
            list.clear();
            list.addAll(this.mElements);
        }
        return list;
    }

    @Override // com.panoramagl.PLIScene
    public PLCameraListener getInternalCameraListener() {
        return this.mInternalCameraListener;
    }

    @Override // com.panoramagl.PLIScene
    public PLIView getInternalView() {
        return this.mView;
    }

    @Override // com.panoramagl.PLIScene
    public boolean getWaitingForClick() {
        return this.mIsWaitingForClick;
    }

    @Override // com.panoramagl.PLRenderableElementBase, com.panoramagl.PLObject, com.panoramagl.PLObjectBase
    public void initializeValues() {
        this.mCamera = new PLCamera();
        this.mInternalCameraListener = null;
        this.mElements = new ArrayList();
        this.mView = null;
        this.mCollisionData = PLCollisionData.PLCollisionDataMake();
        MatrixGrabber matrixGrabber = new MatrixGrabber();
        this.mMatrixGrabber = matrixGrabber;
        this.mModelMatrix = matrixGrabber.mModelView;
        this.mProjectionMatrix = matrixGrabber.mProjection;
        this.mViewport = new int[4];
        this.mPosition = new float[3];
        this.mIsWaitingForClick = false;
        this.mIsLocked = false;
        super.initializeValues();
    }

    @Override // com.panoramagl.PLIScene
    public boolean insertElement(PLISceneElement pLISceneElement, int i11) {
        if (pLISceneElement == null || i11 < 0 || i11 > this.mElements.size()) {
            return false;
        }
        synchronized (this.mElements) {
            this.mElements.add(i11, pLISceneElement);
        }
        return true;
    }

    @Override // com.panoramagl.PLIScene
    public boolean isLocked() {
        return this.mIsLocked;
    }

    @Override // com.panoramagl.PLIScene
    public boolean removeElement(PLISceneElement pLISceneElement) {
        if (pLISceneElement == null || !this.mElements.contains(pLISceneElement)) {
            return false;
        }
        synchronized (this.mElements) {
            this.mElements.remove(pLISceneElement);
        }
        return true;
    }

    @Override // com.panoramagl.PLIScene
    public PLISceneElement removeElementAtIndex(int i11) {
        PLISceneElement pLISceneElementRemove;
        if (i11 < 0 || i11 >= this.mElements.size()) {
            return null;
        }
        synchronized (this.mElements) {
            pLISceneElementRemove = this.mElements.remove(i11);
        }
        return pLISceneElementRemove;
    }

    public void renderElements(GL10 gl10, PLIRenderer pLIRenderer) {
        renderRenderableElements(gl10, pLIRenderer, this.mElements);
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void reset() {
        if (this.mIsLocked) {
            return;
        }
        super.reset();
        for (int i11 = 0; i11 < this.mElements.size(); i11++) {
            this.mElements.get(i11).reset();
        }
        this.mCamera.reset();
    }

    @Override // com.panoramagl.PLIScene
    public void setCamera(PLICamera pLICamera) {
        if (this.mIsLocked || pLICamera == null) {
            return;
        }
        this.mCamera.setInternalListener(null);
        pLICamera.setInternalListener(this.mInternalCameraListener);
        this.mCamera = pLICamera;
    }

    @Override // com.panoramagl.PLIScene
    public void setInternalCameraListener(PLCameraListener pLCameraListener) {
        this.mInternalCameraListener = pLCameraListener;
        this.mCamera.setInternalListener(pLCameraListener);
    }

    @Override // com.panoramagl.PLIScene
    public void setInternalView(PLIView pLIView) {
        this.mView = pLIView;
    }

    public void setLocked(boolean z11) {
        this.mIsLocked = z11;
        this.mCamera.setLocked(z11);
    }

    @Override // com.panoramagl.PLIScene
    public void setWaitingForClick(boolean z11) {
        this.mIsWaitingForClick = z11;
    }

    @Override // com.panoramagl.PLRenderableElementBase
    public void beginRender(GL10 gl10, PLIRenderer pLIRenderer) {
        super.beginRender(gl10, pLIRenderer);
        this.mCamera.render(gl10, pLIRenderer);
    }

    @Override // com.panoramagl.PLIScene
    public void convertPointTo3DPoint(GL10 gl10, CGPoint cGPoint, float f11, PLPosition pLPosition) {
        if (pLPosition != null) {
            if (this.mView != null && gl10 != null && cGPoint != null) {
                updateMatrixes(gl10);
                CGRect renderingViewport = this.mView.getRenderingViewport();
                int[] iArr = this.mViewport;
                iArr[0] = renderingViewport.f113211x;
                iArr[1] = renderingViewport.f113212y;
                iArr[2] = renderingViewport.width;
                iArr[3] = renderingViewport.height;
                GLUES.gluUnProject(cGPoint.f113209x, this.mView.getRenderingSize().height - cGPoint.f113210y, f11, this.mModelMatrix, 0, this.mProjectionMatrix, 0, this.mViewport, 0, this.mPosition, 0);
                pLPosition.setValues(this.mPosition);
                return;
            }
            pLPosition.reset();
        }
    }

    @Override // com.panoramagl.PLRenderableElementBase
    public void endRender(GL10 gl10, PLIRenderer pLIRenderer) {
        renderElements(gl10, pLIRenderer);
        PLIView pLIView = this.mView;
        if (pLIView != null && !pLIView.isValidForScrolling() && !this.mView.isValidForFov() && !this.mView.isValidForTransition()) {
            updateMatrixes(gl10);
            CGPoint endPoint = this.mView.getEndPoint();
            createRayWithPoint(gl10, pLIRenderer, endPoint, this.mCollisionData.ray);
            checkCollisionsWithRay(gl10, this.mCollisionData.ray, endPoint, !this.mIsWaitingForClick);
            if (this.mIsWaitingForClick) {
                this.mIsWaitingForClick = false;
            }
        }
        super.endRender(gl10, pLIRenderer);
    }

    @Override // com.panoramagl.PLObject
    public void finalize() throws Throwable {
        try {
            clear();
        } catch (Throwable unused) {
        }
        this.mCamera = null;
        this.mInternalCameraListener = null;
        this.mElements = null;
        this.mView = null;
        this.mCollisionData = null;
        this.mMatrixGrabber = null;
        this.mProjectionMatrix = null;
        this.mModelMatrix = null;
        this.mViewport = null;
        this.mPosition = null;
        super.finalize();
    }

    public void performSceneElementClickEvent(PLIView pLIView, PLISceneElement pLISceneElement, CGPoint cGPoint, PLPosition pLPosition) {
        pLIView.getActivity().runOnUiThread(new PLSceneElementEventRunnable(pLIView, pLISceneElement, cGPoint, pLPosition, PLSceneElementTouchStatus.PLSceneElementTouchStatusDown));
    }

    public void performSceneElementOutEvent(PLIView pLIView, PLISceneElement pLISceneElement, CGPoint cGPoint, PLPosition pLPosition) {
        pLIView.getActivity().runOnUiThread(new PLSceneElementEventRunnable(pLIView, pLISceneElement, cGPoint, pLPosition, PLSceneElementTouchStatus.PLSceneElementTouchStatusOut));
    }

    public void performSceneElementOverEvent(PLIView pLIView, PLISceneElement pLISceneElement, CGPoint cGPoint, PLPosition pLPosition) {
        pLIView.getActivity().runOnUiThread(new PLSceneElementEventRunnable(pLIView, pLISceneElement, cGPoint, pLPosition, PLSceneElementTouchStatus.PLSceneElementTouchStatusOver));
    }

    public void resetAlpha() {
        super.setAlpha(getDefaultAlpha());
        resetObjectsAlpha(this.mElements);
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void setAlpha(float f11) {
        super.setAlpha(f11);
        setObjectsAlpha(this.mElements, f11);
    }

    public void updateMatrixes(GL10 gl10) {
        if (PLOpenGLSupport.isHigherThanOpenGL1(gl10)) {
            GL11 gl11 = (GL11) gl10;
            gl11.glGetFloatv(2983, this.mProjectionMatrix, 0);
            gl11.glGetFloatv(2982, this.mModelMatrix, 0);
        } else {
            this.mMatrixGrabber.getCurrentProjection(gl10);
            this.mMatrixGrabber.getCurrentModelView(gl10);
        }
    }

    public boolean removeAllElements(boolean z11) {
        int size = this.mElements.size();
        if (size <= 0) {
            return false;
        }
        synchronized (this.mElements) {
            if (z11) {
                for (int i11 = 0; i11 < size; i11++) {
                    try {
                        PLISceneElement pLISceneElement = this.mElements.get(i11);
                        if (pLISceneElement.isRecycledByParent()) {
                            pLISceneElement.clear();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.mElements.clear();
        }
        return true;
    }
}
