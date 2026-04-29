package com.panoramagl.opengl.matrix;

import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MatrixGrabber {
    public float[] mModelView = new float[16];
    public float[] mProjection = new float[16];

    private void getMatrix(GL10 gl10, int i11, float[] fArr) {
        MatrixTrackingGL matrixTrackingGL = (MatrixTrackingGL) gl10;
        matrixTrackingGL.glMatrixMode(i11);
        matrixTrackingGL.getMatrix(fArr, 0);
    }

    public void getCurrentModelView(GL10 gl10) {
        getMatrix(gl10, 5888, this.mModelView);
    }

    public void getCurrentProjection(GL10 gl10) {
        getMatrix(gl10, 5889, this.mProjection);
    }

    public void getCurrentState(GL10 gl10) {
        getCurrentProjection(gl10);
        getCurrentModelView(gl10);
    }
}
