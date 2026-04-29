package com.panoramagl.opengl.matrix;

import android.opengl.GLSurfaceView;
import android.util.Log;
import com.panoramagl.opengl.IGLWrapper;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL10Ext;
import javax.microedition.khronos.opengles.GL11;
import javax.microedition.khronos.opengles.GL11Ext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MatrixTrackingGL implements IGLWrapper {
    private static final boolean _check = false;
    ByteBuffer mByteBuffer;
    float[] mCheckA;
    float[] mCheckB;
    private MatrixStack mCurrent;
    FloatBuffer mFloatBuffer;
    private GLSurfaceView mGLSurfaceView;
    private int mMatrixMode;
    private MatrixStack mModelView;
    private MatrixStack mProjection;
    private MatrixStack mTexture;
    private GL10 mgl;
    private GL10Ext mgl10Ext;
    private GL11 mgl11;
    private GL11Ext mgl11Ext;

    public void finalize() throws Throwable {
        this.mGLSurfaceView = null;
        super.finalize();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glClipPlanef(int i11, float[] fArr, int i12) {
        this.mgl11.glClipPlanef(i11, fArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glClipPlanex(int i11, int[] iArr, int i12) {
        this.mgl11.glClipPlanex(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glColorPointer(int i11, int i12, int i13, Buffer buffer) {
        this.mgl.glColorPointer(i11, i12, i13, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glDeleteBuffers(int i11, int[] iArr, int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDeleteTextures(int i11, int[] iArr, int i12) {
        this.mgl.glDeleteTextures(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDrawElements(int i11, int i12, int i13, Buffer buffer) {
        this.mgl.glDrawElements(i11, i12, i13, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexfvOES(float[] fArr, int i11) {
        this.mgl11Ext.glDrawTexfvOES(fArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexivOES(int[] iArr, int i11) {
        this.mgl11Ext.glDrawTexivOES(iArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexsvOES(short[] sArr, int i11) {
        this.mgl11Ext.glDrawTexsvOES(sArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexxvOES(int[] iArr, int i11) {
        this.mgl11Ext.glDrawTexxvOES(iArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFogfv(int i11, float[] fArr, int i12) {
        this.mgl.glFogfv(i11, fArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFogxv(int i11, int[] iArr, int i12) {
        this.mgl.glFogxv(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGenBuffers(int i11, int[] iArr, int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glGenTextures(int i11, int[] iArr, int i12) {
        this.mgl.glGenTextures(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetBooleanv(int i11, boolean[] zArr, int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetBufferParameteriv(int i11, int i12, int[] iArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetClipPlanef(int i11, float[] fArr, int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetClipPlanex(int i11, int[] iArr, int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetFixedv(int i11, int[] iArr, int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetFloatv(int i11, float[] fArr, int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glGetIntegerv(int i11, int[] iArr, int i12) {
        this.mgl.glGetIntegerv(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetLightfv(int i11, int i12, float[] fArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetLightxv(int i11, int i12, int[] iArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetMaterialfv(int i11, int i12, float[] fArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetMaterialxv(int i11, int i12, int[] iArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexEnviv(int i11, int i12, int[] iArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexEnvxv(int i11, int i12, int[] iArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexParameterfv(int i11, int i12, float[] fArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexParameteriv(int i11, int i12, int[] iArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexParameterxv(int i11, int i12, int[] iArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightModelfv(int i11, float[] fArr, int i12) {
        this.mgl.glLightModelfv(i11, fArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightModelxv(int i11, int[] iArr, int i12) {
        this.mgl.glLightModelxv(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightfv(int i11, int i12, float[] fArr, int i13) {
        this.mgl.glLightfv(i11, i12, fArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightxv(int i11, int i12, int[] iArr, int i13) {
        this.mgl.glLightxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLoadMatrixf(float[] fArr, int i11) {
        this.mCurrent.glLoadMatrixf(fArr, i11);
        this.mgl.glLoadMatrixf(fArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLoadMatrixx(int[] iArr, int i11) {
        this.mCurrent.glLoadMatrixx(iArr, i11);
        this.mgl.glLoadMatrixx(iArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMaterialfv(int i11, int i12, float[] fArr, int i13) {
        this.mgl.glMaterialfv(i11, i12, fArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMaterialxv(int i11, int i12, int[] iArr, int i13) {
        this.mgl.glMaterialxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glMatrixIndexPointerOES(int i11, int i12, int i13, Buffer buffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMultMatrixf(float[] fArr, int i11) {
        this.mCurrent.glMultMatrixf(fArr, i11);
        this.mgl.glMultMatrixf(fArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMultMatrixx(int[] iArr, int i11) {
        this.mCurrent.glMultMatrixx(iArr, i11);
        this.mgl.glMultMatrixx(iArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glNormalPointer(int i11, int i12, Buffer buffer) {
        this.mgl.glNormalPointer(i11, i12, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointParameterfv(int i11, float[] fArr, int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointParameterxv(int i11, int[] iArr, int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10Ext
    public int glQueryMatrixxOES(int[] iArr, int i11, int[] iArr2, int i12) {
        return this.mgl10Ext.glQueryMatrixxOES(iArr, i11, iArr2, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexCoordPointer(int i11, int i12, int i13, Buffer buffer) {
        this.mgl.glTexCoordPointer(i11, i12, i13, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexEnvfv(int i11, int i12, float[] fArr, int i13) {
        this.mgl.glTexEnvfv(i11, i12, fArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexEnviv(int i11, int i12, int[] iArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexEnvxv(int i11, int i12, int[] iArr, int i13) {
        this.mgl.glTexEnvxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11, javax.microedition.khronos.opengles.GL11Ext
    public void glTexParameterfv(int i11, int i12, float[] fArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexParameteriv(int i11, int i12, int[] iArr, int i13) {
        this.mgl11.glTexParameteriv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexParameterxv(int i11, int i12, int[] iArr, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glVertexPointer(int i11, int i12, int i13, Buffer buffer) {
        this.mgl.glVertexPointer(i11, i12, i13, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glWeightPointerOES(int i11, int i12, int i13, Buffer buffer) {
        throw new UnsupportedOperationException();
    }

    private void check() {
        int i11;
        switch (this.mMatrixMode) {
            case 5888:
                i11 = 35213;
                break;
            case 5889:
                i11 = 35214;
                break;
            case 5890:
                i11 = 35215;
                break;
            default:
                throw new IllegalArgumentException("Unknown matrix mode");
        }
        if (this.mByteBuffer == null) {
            this.mCheckA = new float[16];
            this.mCheckB = new float[16];
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(64);
            this.mByteBuffer = byteBufferAllocateDirect;
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            this.mFloatBuffer = this.mByteBuffer.asFloatBuffer();
        }
        this.mgl.glGetIntegerv(i11, this.mByteBuffer.asIntBuffer());
        for (int i12 = 0; i12 < 16; i12++) {
            this.mCheckB[i12] = this.mFloatBuffer.get(i12);
        }
        this.mCurrent.getMatrix(this.mCheckA, 0);
        boolean z11 = false;
        for (int i13 = 0; i13 < 16; i13++) {
            if (this.mCheckA[i13] != this.mCheckB[i13]) {
                Log.d("GLMatWrap", "i:" + i13 + " a:" + this.mCheckA[i13] + " a:" + this.mCheckB[i13]);
                z11 = true;
            }
        }
        if (z11) {
            throw new IllegalArgumentException("Matrix math difference.");
        }
    }

    @Override // com.panoramagl.opengl.IGLWrapper
    public GLSurfaceView getGLSurfaceView() {
        return this.mGLSurfaceView;
    }

    public void getMatrix(float[] fArr, int i11) {
        this.mCurrent.getMatrix(fArr, i11);
    }

    public int getMatrixMode() {
        return this.mMatrixMode;
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glActiveTexture(int i11) {
        this.mgl.glActiveTexture(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glAlphaFunc(int i11, float f11) {
        this.mgl.glAlphaFunc(i11, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glAlphaFuncx(int i11, int i12) {
        this.mgl.glAlphaFuncx(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glBindBuffer(int i11, int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glBindTexture(int i11, int i12) {
        this.mgl.glBindTexture(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glBlendFunc(int i11, int i12) {
        this.mgl.glBlendFunc(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glBufferData(int i11, int i12, Buffer buffer, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glBufferSubData(int i11, int i12, int i13, Buffer buffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClear(int i11) {
        this.mgl.glClear(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClearColor(float f11, float f12, float f13, float f14) {
        this.mgl.glClearColor(f11, f12, f13, f14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClearColorx(int i11, int i12, int i13, int i14) {
        this.mgl.glClearColorx(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClearDepthf(float f11) {
        this.mgl.glClearDepthf(f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClearDepthx(int i11) {
        this.mgl.glClearDepthx(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClearStencil(int i11) {
        this.mgl.glClearStencil(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClientActiveTexture(int i11) {
        this.mgl.glClientActiveTexture(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glClipPlanef(int i11, FloatBuffer floatBuffer) {
        this.mgl11.glClipPlanef(i11, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glClipPlanex(int i11, IntBuffer intBuffer) {
        this.mgl11.glClipPlanex(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glColor4f(float f11, float f12, float f13, float f14) {
        this.mgl.glColor4f(f11, f12, f13, f14);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glColor4ub(byte b11, byte b12, byte b13, byte b14) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glColor4x(int i11, int i12, int i13, int i14) {
        this.mgl.glColor4x(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glColorMask(boolean z11, boolean z12, boolean z13, boolean z14) {
        this.mgl.glColorMask(z11, z12, z13, z14);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glColorPointer(int i11, int i12, int i13, int i14) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glCompressedTexImage2D(int i11, int i12, int i13, int i14, int i15, int i16, int i17, Buffer buffer) {
        this.mgl.glCompressedTexImage2D(i11, i12, i13, i14, i15, i16, i17, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glCompressedTexSubImage2D(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Buffer buffer) {
        this.mgl.glCompressedTexSubImage2D(i11, i12, i13, i14, i15, i16, i17, i18, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glCopyTexImage2D(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.mgl.glCopyTexImage2D(i11, i12, i13, i14, i15, i16, i17, i18);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glCopyTexSubImage2D(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.mgl.glCopyTexSubImage2D(i11, i12, i13, i14, i15, i16, i17, i18);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glCullFace(int i11) {
        this.mgl.glCullFace(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glCurrentPaletteMatrixOES(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glDeleteBuffers(int i11, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDeleteTextures(int i11, IntBuffer intBuffer) {
        this.mgl.glDeleteTextures(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDepthFunc(int i11) {
        this.mgl.glDepthFunc(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDepthMask(boolean z11) {
        this.mgl.glDepthMask(z11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDepthRangef(float f11, float f12) {
        this.mgl.glDepthRangef(f11, f12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDepthRangex(int i11, int i12) {
        this.mgl.glDepthRangex(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDisable(int i11) {
        this.mgl.glDisable(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDisableClientState(int i11) {
        this.mgl.glDisableClientState(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDrawArrays(int i11, int i12, int i13) {
        this.mgl.glDrawArrays(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glDrawElements(int i11, int i12, int i13, int i14) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexfOES(float f11, float f12, float f13, float f14, float f15) {
        this.mgl11Ext.glDrawTexfOES(f11, f12, f13, f14, f15);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexfvOES(FloatBuffer floatBuffer) {
        this.mgl11Ext.glDrawTexfvOES(floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexiOES(int i11, int i12, int i13, int i14, int i15) {
        this.mgl11Ext.glDrawTexiOES(i11, i12, i13, i14, i15);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexivOES(IntBuffer intBuffer) {
        this.mgl11Ext.glDrawTexivOES(intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexsOES(short s11, short s12, short s13, short s14, short s15) {
        this.mgl11Ext.glDrawTexsOES(s11, s12, s13, s14, s15);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexsvOES(ShortBuffer shortBuffer) {
        this.mgl11Ext.glDrawTexsvOES(shortBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexxOES(int i11, int i12, int i13, int i14, int i15) {
        this.mgl11Ext.glDrawTexxOES(i11, i12, i13, i14, i15);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexxvOES(IntBuffer intBuffer) {
        this.mgl11Ext.glDrawTexxvOES(intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11Ext
    public void glEnable(int i11) {
        this.mgl.glEnable(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11Ext
    public void glEnableClientState(int i11) {
        this.mgl.glEnableClientState(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFinish() {
        this.mgl.glFinish();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFlush() {
        this.mgl.glFlush();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFogf(int i11, float f11) {
        this.mgl.glFogf(i11, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFogfv(int i11, FloatBuffer floatBuffer) {
        this.mgl.glFogfv(i11, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFogx(int i11, int i12) {
        this.mgl.glFogx(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFogxv(int i11, IntBuffer intBuffer) {
        this.mgl.glFogxv(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFrontFace(int i11) {
        this.mgl.glFrontFace(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFrustumf(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.mCurrent.glFrustumf(f11, f12, f13, f14, f15, f16);
        this.mgl.glFrustumf(f11, f12, f13, f14, f15, f16);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFrustumx(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.mCurrent.glFrustumx(i11, i12, i13, i14, i15, i16);
        this.mgl.glFrustumx(i11, i12, i13, i14, i15, i16);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGenBuffers(int i11, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glGenTextures(int i11, IntBuffer intBuffer) {
        this.mgl.glGenTextures(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetBooleanv(int i11, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetBufferParameteriv(int i11, int i12, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetClipPlanef(int i11, FloatBuffer floatBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetClipPlanex(int i11, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public int glGetError() {
        return this.mgl.glGetError();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetFixedv(int i11, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetFloatv(int i11, FloatBuffer floatBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glGetIntegerv(int i11, IntBuffer intBuffer) {
        this.mgl.glGetIntegerv(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetLightfv(int i11, int i12, FloatBuffer floatBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetLightxv(int i11, int i12, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetMaterialfv(int i11, int i12, FloatBuffer floatBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetMaterialxv(int i11, int i12, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetPointerv(int i11, Buffer[] bufferArr) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public String glGetString(int i11) {
        return this.mgl.glGetString(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexEnviv(int i11, int i12, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexEnvxv(int i11, int i12, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexParameterfv(int i11, int i12, FloatBuffer floatBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexParameteriv(int i11, int i12, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexParameterxv(int i11, int i12, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glHint(int i11, int i12) {
        this.mgl.glHint(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public boolean glIsBuffer(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public boolean glIsEnabled(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public boolean glIsTexture(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightModelf(int i11, float f11) {
        this.mgl.glLightModelf(i11, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightModelfv(int i11, FloatBuffer floatBuffer) {
        this.mgl.glLightModelfv(i11, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightModelx(int i11, int i12) {
        this.mgl.glLightModelx(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightModelxv(int i11, IntBuffer intBuffer) {
        this.mgl.glLightModelxv(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightf(int i11, int i12, float f11) {
        this.mgl.glLightf(i11, i12, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightfv(int i11, int i12, FloatBuffer floatBuffer) {
        this.mgl.glLightfv(i11, i12, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightx(int i11, int i12, int i13) {
        this.mgl.glLightx(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightxv(int i11, int i12, IntBuffer intBuffer) {
        this.mgl.glLightxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLineWidth(float f11) {
        this.mgl.glLineWidth(f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLineWidthx(int i11) {
        this.mgl.glLineWidthx(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLoadIdentity() {
        this.mCurrent.glLoadIdentity();
        this.mgl.glLoadIdentity();
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glLoadPaletteFromModelViewMatrixOES() {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLogicOp(int i11) {
        this.mgl.glLogicOp(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMaterialf(int i11, int i12, float f11) {
        this.mgl.glMaterialf(i11, i12, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMaterialfv(int i11, int i12, FloatBuffer floatBuffer) {
        this.mgl.glMaterialfv(i11, i12, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMaterialx(int i11, int i12, int i13) {
        this.mgl.glMaterialx(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMaterialxv(int i11, int i12, IntBuffer intBuffer) {
        this.mgl.glMaterialxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glMatrixIndexPointerOES(int i11, int i12, int i13, int i14) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMultiTexCoord4f(int i11, float f11, float f12, float f13, float f14) {
        this.mgl.glMultiTexCoord4f(i11, f11, f12, f13, f14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMultiTexCoord4x(int i11, int i12, int i13, int i14, int i15) {
        this.mgl.glMultiTexCoord4x(i11, i12, i13, i14, i15);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glNormal3f(float f11, float f12, float f13) {
        this.mgl.glNormal3f(f11, f12, f13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glNormal3x(int i11, int i12, int i13) {
        this.mgl.glNormal3x(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glNormalPointer(int i11, int i12, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glOrthof(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.mCurrent.glOrthof(f11, f12, f13, f14, f15, f16);
        this.mgl.glOrthof(f11, f12, f13, f14, f15, f16);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glOrthox(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.mCurrent.glOrthox(i11, i12, i13, i14, i15, i16);
        this.mgl.glOrthox(i11, i12, i13, i14, i15, i16);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPixelStorei(int i11, int i12) {
        this.mgl.glPixelStorei(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointParameterf(int i11, float f11) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointParameterfv(int i11, FloatBuffer floatBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointParameterx(int i11, int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointParameterxv(int i11, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPointSize(float f11) {
        this.mgl.glPointSize(f11);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointSizePointerOES(int i11, int i12, Buffer buffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPointSizex(int i11) {
        this.mgl.glPointSizex(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPolygonOffset(float f11, float f12) {
        this.mgl.glPolygonOffset(f11, f12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPolygonOffsetx(int i11, int i12) {
        this.mgl.glPolygonOffsetx(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPopMatrix() {
        this.mCurrent.glPopMatrix();
        this.mgl.glPopMatrix();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPushMatrix() {
        this.mCurrent.glPushMatrix();
        this.mgl.glPushMatrix();
    }

    @Override // javax.microedition.khronos.opengles.GL10Ext
    public int glQueryMatrixxOES(IntBuffer intBuffer, IntBuffer intBuffer2) {
        return this.mgl10Ext.glQueryMatrixxOES(intBuffer, intBuffer2);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glReadPixels(int i11, int i12, int i13, int i14, int i15, int i16, Buffer buffer) {
        this.mgl.glReadPixels(i11, i12, i13, i14, i15, i16, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glRotatef(float f11, float f12, float f13, float f14) {
        this.mCurrent.glRotatef(f11, f12, f13, f14);
        this.mgl.glRotatef(f11, f12, f13, f14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glRotatex(int i11, int i12, int i13, int i14) {
        this.mCurrent.glRotatex(i11, i12, i13, i14);
        this.mgl.glRotatex(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glSampleCoverage(float f11, boolean z11) {
        this.mgl.glSampleCoverage(f11, z11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glSampleCoveragex(int i11, boolean z11) {
        this.mgl.glSampleCoveragex(i11, z11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glScalef(float f11, float f12, float f13) {
        this.mCurrent.glScalef(f11, f12, f13);
        this.mgl.glScalef(f11, f12, f13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glScalex(int i11, int i12, int i13) {
        this.mCurrent.glScalex(i11, i12, i13);
        this.mgl.glScalex(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glScissor(int i11, int i12, int i13, int i14) {
        this.mgl.glScissor(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glShadeModel(int i11) {
        this.mgl.glShadeModel(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glStencilFunc(int i11, int i12, int i13) {
        this.mgl.glStencilFunc(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glStencilMask(int i11) {
        this.mgl.glStencilMask(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glStencilOp(int i11, int i12, int i13) {
        this.mgl.glStencilOp(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexCoordPointer(int i11, int i12, int i13, int i14) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexEnvf(int i11, int i12, float f11) {
        this.mgl.glTexEnvf(i11, i12, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexEnvfv(int i11, int i12, FloatBuffer floatBuffer) {
        this.mgl.glTexEnvfv(i11, i12, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexEnvi(int i11, int i12, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexEnviv(int i11, int i12, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexEnvx(int i11, int i12, int i13) {
        this.mgl.glTexEnvx(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexEnvxv(int i11, int i12, IntBuffer intBuffer) {
        this.mgl.glTexEnvxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexImage2D(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Buffer buffer) {
        this.mgl.glTexImage2D(i11, i12, i13, i14, i15, i16, i17, i18, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexParameterf(int i11, int i12, float f11) {
        this.mgl.glTexParameterf(i11, i12, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexParameterfv(int i11, int i12, FloatBuffer floatBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexParameteri(int i11, int i12, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexParameteriv(int i11, int i12, IntBuffer intBuffer) {
        this.mgl11.glTexParameteriv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexParameterx(int i11, int i12, int i13) {
        this.mgl.glTexParameterx(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexParameterxv(int i11, int i12, IntBuffer intBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexSubImage2D(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Buffer buffer) {
        this.mgl.glTexSubImage2D(i11, i12, i13, i14, i15, i16, i17, i18, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTranslatef(float f11, float f12, float f13) {
        this.mCurrent.glTranslatef(f11, f12, f13);
        this.mgl.glTranslatef(f11, f12, f13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTranslatex(int i11, int i12, int i13) {
        this.mCurrent.glTranslatex(i11, i12, i13);
        this.mgl.glTranslatex(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glVertexPointer(int i11, int i12, int i13, int i14) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glViewport(int i11, int i12, int i13, int i14) {
        this.mgl.glViewport(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glWeightPointerOES(int i11, int i12, int i13, int i14) {
        throw new UnsupportedOperationException();
    }

    public MatrixTrackingGL(GL gl2, GLSurfaceView gLSurfaceView) {
        this.mgl = (GL10) gl2;
        if (gl2 instanceof GL10Ext) {
            this.mgl10Ext = (GL10Ext) gl2;
        }
        if (gl2 instanceof GL11) {
            this.mgl11 = (GL11) gl2;
        }
        if (gl2 instanceof GL11Ext) {
            this.mgl11Ext = (GL11Ext) gl2;
        }
        this.mGLSurfaceView = gLSurfaceView;
        this.mModelView = new MatrixStack();
        this.mProjection = new MatrixStack();
        this.mTexture = new MatrixStack();
        this.mCurrent = this.mModelView;
        this.mMatrixMode = 5888;
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLoadMatrixf(FloatBuffer floatBuffer) {
        int iPosition = floatBuffer.position();
        this.mCurrent.glLoadMatrixf(floatBuffer);
        floatBuffer.position(iPosition);
        this.mgl.glLoadMatrixf(floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLoadMatrixx(IntBuffer intBuffer) {
        int iPosition = intBuffer.position();
        this.mCurrent.glLoadMatrixx(intBuffer);
        intBuffer.position(iPosition);
        this.mgl.glLoadMatrixx(intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMatrixMode(int i11) {
        switch (i11) {
            case 5888:
                this.mCurrent = this.mModelView;
                break;
            case 5889:
                this.mCurrent = this.mProjection;
                break;
            case 5890:
                this.mCurrent = this.mTexture;
                break;
            default:
                throw new IllegalArgumentException("Unknown matrix mode: " + i11);
        }
        this.mgl.glMatrixMode(i11);
        this.mMatrixMode = i11;
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMultMatrixf(FloatBuffer floatBuffer) {
        int iPosition = floatBuffer.position();
        this.mCurrent.glMultMatrixf(floatBuffer);
        floatBuffer.position(iPosition);
        this.mgl.glMultMatrixf(floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMultMatrixx(IntBuffer intBuffer) {
        int iPosition = intBuffer.position();
        this.mCurrent.glMultMatrixx(intBuffer);
        intBuffer.position(iPosition);
        this.mgl.glMultMatrixx(intBuffer);
    }
}
