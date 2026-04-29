package com.panoramagl.opengl.matrix;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MatrixStack {
    private static final int DEFAULT_MAX_DEPTH = 32;
    private static final int MATRIX_SIZE = 16;
    private float[] mMatrix;
    private float[] mTemp;
    private int mTop = 0;

    public MatrixStack() {
        commonInit(32);
    }

    private float fixedToFloat(int i11) {
        return i11 * 1.5258789E-5f;
    }

    public void glLoadMatrixf(float[] fArr, int i11) {
        System.arraycopy(fArr, i11, this.mMatrix, this.mTop, 16);
    }

    public void glLoadMatrixx(int[] iArr, int i11) {
        for (int i12 = 0; i12 < 16; i12++) {
            this.mMatrix[this.mTop + i12] = fixedToFloat(iArr[i11 + i12]);
        }
    }

    public void glMultMatrixf(float[] fArr, int i11) {
        System.arraycopy(this.mMatrix, this.mTop, this.mTemp, 0, 16);
        android.opengl.Matrix.multiplyMM(this.mMatrix, this.mTop, this.mTemp, 0, fArr, i11);
    }

    public void glMultMatrixx(int[] iArr, int i11) {
        for (int i12 = 0; i12 < 16; i12++) {
            this.mTemp[i12 + 16] = fixedToFloat(iArr[i11 + i12]);
        }
        glMultMatrixf(this.mTemp, 16);
    }

    public void glPopMatrix() {
        preflight_adjust(-1);
        adjust(-1);
    }

    public void glPushMatrix() {
        preflight_adjust(1);
        float[] fArr = this.mMatrix;
        int i11 = this.mTop;
        System.arraycopy(fArr, i11, fArr, i11 + 16, 16);
        adjust(1);
    }

    public void glRotatex(int i11, int i12, int i13, int i14) {
        glRotatef(i11, fixedToFloat(i12), fixedToFloat(i13), fixedToFloat(i14));
    }

    private void adjust(int i11) {
        this.mTop += i11 * 16;
    }

    private void commonInit(int i11) {
        this.mMatrix = new float[i11 * 16];
        this.mTemp = new float[32];
        glLoadIdentity();
    }

    private void preflight_adjust(int i11) {
        int i12 = this.mTop + (i11 * 16);
        if (i12 < 0) {
            throw new IllegalArgumentException("stack underflow");
        }
        if (i12 + 16 > this.mMatrix.length) {
            throw new IllegalArgumentException("stack overflow");
        }
    }

    public void getMatrix(float[] fArr, int i11) {
        System.arraycopy(this.mMatrix, this.mTop, fArr, i11, 16);
    }

    public void glFrustumf(float f11, float f12, float f13, float f14, float f15, float f16) {
        android.opengl.Matrix.frustumM(this.mMatrix, this.mTop, f11, f12, f13, f14, f15, f16);
    }

    public void glLoadIdentity() {
        android.opengl.Matrix.setIdentityM(this.mMatrix, this.mTop);
    }

    public void glLoadMatrixf(FloatBuffer floatBuffer) {
        floatBuffer.get(this.mMatrix, this.mTop, 16);
    }

    public void glLoadMatrixx(IntBuffer intBuffer) {
        for (int i11 = 0; i11 < 16; i11++) {
            this.mMatrix[this.mTop + i11] = fixedToFloat(intBuffer.get());
        }
    }

    public void glOrthof(float f11, float f12, float f13, float f14, float f15, float f16) {
        android.opengl.Matrix.orthoM(this.mMatrix, this.mTop, f11, f12, f13, f14, f15, f16);
    }

    public void glRotatef(float f11, float f12, float f13, float f14) {
        android.opengl.Matrix.setRotateM(this.mTemp, 0, f11, f12, f13, f14);
        System.arraycopy(this.mMatrix, this.mTop, this.mTemp, 16, 16);
        float[] fArr = this.mMatrix;
        int i11 = this.mTop;
        float[] fArr2 = this.mTemp;
        android.opengl.Matrix.multiplyMM(fArr, i11, fArr2, 16, fArr2, 0);
    }

    public void glScalef(float f11, float f12, float f13) {
        android.opengl.Matrix.scaleM(this.mMatrix, this.mTop, f11, f12, f13);
    }

    public void glTranslatef(float f11, float f12, float f13) {
        android.opengl.Matrix.translateM(this.mMatrix, this.mTop, f11, f12, f13);
    }

    public void glFrustumx(int i11, int i12, int i13, int i14, int i15, int i16) {
        glFrustumf(fixedToFloat(i11), fixedToFloat(i12), fixedToFloat(i13), fixedToFloat(i14), fixedToFloat(i15), fixedToFloat(i16));
    }

    public void glMultMatrixf(FloatBuffer floatBuffer) {
        floatBuffer.get(this.mTemp, 16, 16);
        glMultMatrixf(this.mTemp, 16);
    }

    public void glMultMatrixx(IntBuffer intBuffer) {
        for (int i11 = 0; i11 < 16; i11++) {
            this.mTemp[i11 + 16] = fixedToFloat(intBuffer.get());
        }
        glMultMatrixf(this.mTemp, 16);
    }

    public void glOrthox(int i11, int i12, int i13, int i14, int i15, int i16) {
        glOrthof(fixedToFloat(i11), fixedToFloat(i12), fixedToFloat(i13), fixedToFloat(i14), fixedToFloat(i15), fixedToFloat(i16));
    }

    public void glScalex(int i11, int i12, int i13) {
        glScalef(fixedToFloat(i11), fixedToFloat(i12), fixedToFloat(i13));
    }

    public void glTranslatex(int i11, int i12, int i13) {
        glTranslatef(fixedToFloat(i11), fixedToFloat(i12), fixedToFloat(i13));
    }

    public MatrixStack(int i11) {
        commonInit(i11);
    }
}
