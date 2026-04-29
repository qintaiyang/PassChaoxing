package com.panoramagl.opengl;

import android.opengl.GLSurfaceView;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL10Ext;
import javax.microedition.khronos.opengles.GL11;
import javax.microedition.khronos.opengles.GL11Ext;
import javax.microedition.khronos.opengles.GL11ExtensionPack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GLWrapper implements IGLWrapper, GL11ExtensionPack {
    private GL10 mGL;
    private GL10Ext mGL10Ext;
    private GL11 mGL11;
    private GL11Ext mGL11Ext;
    private GL11ExtensionPack mGL11ExtPack;
    private GLSurfaceView mGLSurfaceView;

    public void finalize() throws Throwable {
        this.mGLSurfaceView = null;
        this.mGL = null;
        this.mGL10Ext = null;
        this.mGL11 = null;
        this.mGL11Ext = null;
        this.mGL11ExtPack = null;
        super.finalize();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glClipPlanef(int i11, FloatBuffer floatBuffer) {
        this.mGL11.glClipPlanef(i11, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glClipPlanex(int i11, IntBuffer intBuffer) {
        this.mGL11.glClipPlanex(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glColorPointer(int i11, int i12, int i13, Buffer buffer) {
        this.mGL.glColorPointer(i11, i12, i13, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glDeleteBuffers(int i11, IntBuffer intBuffer) {
        this.mGL11.glDeleteBuffers(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glDeleteFramebuffersOES(int i11, IntBuffer intBuffer) {
        this.mGL11ExtPack.glDeleteFramebuffersOES(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glDeleteRenderbuffersOES(int i11, IntBuffer intBuffer) {
        this.mGL11ExtPack.glDeleteRenderbuffersOES(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDeleteTextures(int i11, IntBuffer intBuffer) {
        this.mGL.glDeleteTextures(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDrawElements(int i11, int i12, int i13, Buffer buffer) {
        this.mGL.glDrawElements(i11, i12, i13, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexfvOES(FloatBuffer floatBuffer) {
        this.mGL11Ext.glDrawTexfvOES(floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexivOES(IntBuffer intBuffer) {
        this.mGL11Ext.glDrawTexivOES(intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexsvOES(ShortBuffer shortBuffer) {
        this.mGL11Ext.glDrawTexsvOES(shortBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexxvOES(IntBuffer intBuffer) {
        this.mGL11Ext.glDrawTexxvOES(intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFogfv(int i11, FloatBuffer floatBuffer) {
        this.mGL.glFogfv(i11, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFogxv(int i11, IntBuffer intBuffer) {
        this.mGL.glFogxv(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGenBuffers(int i11, IntBuffer intBuffer) {
        this.mGL11.glGenBuffers(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGenFramebuffersOES(int i11, IntBuffer intBuffer) {
        this.mGL11ExtPack.glGenFramebuffersOES(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGenRenderbuffersOES(int i11, IntBuffer intBuffer) {
        this.mGL11ExtPack.glGenRenderbuffersOES(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glGenTextures(int i11, IntBuffer intBuffer) {
        this.mGL.glGenTextures(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetBooleanv(int i11, IntBuffer intBuffer) {
        this.mGL11.glGetBooleanv(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetBufferParameteriv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11.glGetBufferParameteriv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetClipPlanef(int i11, FloatBuffer floatBuffer) {
        this.mGL11.glGetClipPlanef(i11, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetClipPlanex(int i11, IntBuffer intBuffer) {
        this.mGL11.glGetClipPlanex(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetFixedv(int i11, IntBuffer intBuffer) {
        this.mGL11.glGetFixedv(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetFloatv(int i11, FloatBuffer floatBuffer) {
        this.mGL11.glGetFloatv(i11, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGetFramebufferAttachmentParameterivOES(int i11, int i12, int i13, IntBuffer intBuffer) {
        this.mGL11ExtPack.glGetFramebufferAttachmentParameterivOES(i11, i12, i13, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGetIntegerv(int i11, IntBuffer intBuffer) {
        this.mGL.glGetIntegerv(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetLightfv(int i11, int i12, FloatBuffer floatBuffer) {
        this.mGL11.glGetLightfv(i11, i12, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetLightxv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11.glGetLightxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetMaterialfv(int i11, int i12, FloatBuffer floatBuffer) {
        this.mGL11.glGetMaterialfv(i11, i12, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetMaterialxv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11.glGetMaterialxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGetRenderbufferParameterivOES(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11ExtPack.glGetRenderbufferParameterivOES(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexEnviv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11.glGetTexEnviv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexEnvxv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11.glGetTexEnvxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGetTexGenfv(int i11, int i12, FloatBuffer floatBuffer) {
        this.mGL11ExtPack.glGetTexGenfv(i11, i12, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGetTexGeniv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11ExtPack.glGetTexGeniv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGetTexGenxv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11ExtPack.glGetTexGenxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexParameterfv(int i11, int i12, FloatBuffer floatBuffer) {
        this.mGL11.glGetTexParameterfv(i11, i12, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexParameteriv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11.glGetTexParameteriv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexParameterxv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11.glGetTexParameterxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightModelfv(int i11, FloatBuffer floatBuffer) {
        this.mGL.glLightModelfv(i11, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightModelxv(int i11, IntBuffer intBuffer) {
        this.mGL.glLightModelxv(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightfv(int i11, int i12, FloatBuffer floatBuffer) {
        this.mGL.glLightfv(i11, i12, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightxv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL.glLightxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLoadMatrixf(FloatBuffer floatBuffer) {
        this.mGL.glLoadMatrixf(floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLoadMatrixx(IntBuffer intBuffer) {
        this.mGL.glLoadMatrixx(intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMaterialfv(int i11, int i12, FloatBuffer floatBuffer) {
        this.mGL.glMaterialfv(i11, i12, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMaterialxv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL.glMaterialxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glMatrixIndexPointerOES(int i11, int i12, int i13, Buffer buffer) {
        this.mGL11Ext.glMatrixIndexPointerOES(i11, i12, i13, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMultMatrixf(FloatBuffer floatBuffer) {
        this.mGL.glMultMatrixf(floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMultMatrixx(IntBuffer intBuffer) {
        this.mGL.glMultMatrixx(intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glNormalPointer(int i11, int i12, Buffer buffer) {
        this.mGL.glNormalPointer(i11, i12, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointParameterfv(int i11, FloatBuffer floatBuffer) {
        this.mGL11.glPointParameterfv(i11, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointParameterxv(int i11, IntBuffer intBuffer) {
        this.mGL11.glPointParameterxv(i11, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10Ext
    public int glQueryMatrixxOES(IntBuffer intBuffer, IntBuffer intBuffer2) {
        return this.mGL10Ext.glQueryMatrixxOES(intBuffer, intBuffer2);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexCoordPointer(int i11, int i12, int i13, Buffer buffer) {
        this.mGL.glTexCoordPointer(i11, i12, i13, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexEnvfv(int i11, int i12, FloatBuffer floatBuffer) {
        this.mGL.glTexEnvfv(i11, i12, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexEnviv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11.glTexEnviv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexEnvxv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL.glTexEnvxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexGenfv(int i11, int i12, FloatBuffer floatBuffer) {
        this.mGL11ExtPack.glTexGenfv(i11, i12, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexGeniv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11ExtPack.glTexGeniv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexGenxv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11ExtPack.glTexGenxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexParameterfv(int i11, int i12, FloatBuffer floatBuffer) {
        this.mGL11.glTexParameterfv(i11, i12, floatBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexParameteriv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11.glTexParameteriv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexParameterxv(int i11, int i12, IntBuffer intBuffer) {
        this.mGL11.glTexParameterxv(i11, i12, intBuffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glVertexPointer(int i11, int i12, int i13, Buffer buffer) {
        this.mGL.glVertexPointer(i11, i12, i13, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glWeightPointerOES(int i11, int i12, int i13, Buffer buffer) {
        this.mGL11Ext.glWeightPointerOES(i11, i12, i13, buffer);
    }

    @Override // com.panoramagl.opengl.IGLWrapper
    public GLSurfaceView getGLSurfaceView() {
        return this.mGLSurfaceView;
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glActiveTexture(int i11) {
        this.mGL.glActiveTexture(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glAlphaFunc(int i11, float f11) {
        this.mGL.glAlphaFunc(i11, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glAlphaFuncx(int i11, int i12) {
        this.mGL.glAlphaFuncx(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glBindBuffer(int i11, int i12) {
        this.mGL11.glBindBuffer(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glBindFramebufferOES(int i11, int i12) {
        this.mGL11ExtPack.glBindFramebufferOES(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glBindRenderbufferOES(int i11, int i12) {
        this.mGL11ExtPack.glBindRenderbufferOES(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glBindTexture(int i11, int i12) {
        this.mGL.glBindTexture(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glBlendEquation(int i11) {
        this.mGL11ExtPack.glBlendEquation(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glBlendEquationSeparate(int i11, int i12) {
        this.mGL11ExtPack.glBlendEquationSeparate(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glBlendFunc(int i11, int i12) {
        this.mGL.glBlendFunc(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glBlendFuncSeparate(int i11, int i12, int i13, int i14) {
        this.mGL11ExtPack.glBlendFuncSeparate(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glBufferData(int i11, int i12, Buffer buffer, int i13) {
        this.mGL11.glBufferData(i11, i12, buffer, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glBufferSubData(int i11, int i12, int i13, Buffer buffer) {
        this.mGL11.glBufferSubData(i11, i12, i13, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public int glCheckFramebufferStatusOES(int i11) {
        return this.mGL11ExtPack.glCheckFramebufferStatusOES(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClear(int i11) {
        this.mGL.glClear(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClearColor(float f11, float f12, float f13, float f14) {
        this.mGL.glClearColor(f11, f12, f13, f14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClearColorx(int i11, int i12, int i13, int i14) {
        this.mGL.glClearColorx(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClearDepthf(float f11) {
        this.mGL.glClearDepthf(f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClearDepthx(int i11) {
        this.mGL.glClearDepthx(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClearStencil(int i11) {
        this.mGL.glClearStencil(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glClientActiveTexture(int i11) {
        this.mGL.glClientActiveTexture(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glClipPlanef(int i11, float[] fArr, int i12) {
        this.mGL11.glClipPlanef(i11, fArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glClipPlanex(int i11, int[] iArr, int i12) {
        this.mGL11.glClipPlanex(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glColor4f(float f11, float f12, float f13, float f14) {
        this.mGL.glColor4f(f11, f12, f13, f14);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glColor4ub(byte b11, byte b12, byte b13, byte b14) {
        this.mGL11.glColor4ub(b11, b12, b13, b14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glColor4x(int i11, int i12, int i13, int i14) {
        this.mGL.glColor4x(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glColorMask(boolean z11, boolean z12, boolean z13, boolean z14) {
        this.mGL.glColorMask(z11, z12, z13, z14);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glColorPointer(int i11, int i12, int i13, int i14) {
        this.mGL11.glColorPointer(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glCompressedTexImage2D(int i11, int i12, int i13, int i14, int i15, int i16, int i17, Buffer buffer) {
        this.mGL.glCompressedTexImage2D(i11, i12, i13, i14, i15, i16, i17, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glCompressedTexSubImage2D(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Buffer buffer) {
        this.mGL.glCompressedTexSubImage2D(i11, i12, i13, i14, i15, i16, i17, i18, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glCopyTexImage2D(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.mGL.glCopyTexImage2D(i11, i12, i13, i14, i15, i16, i17, i18);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glCopyTexSubImage2D(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.mGL.glCopyTexSubImage2D(i11, i12, i13, i14, i15, i16, i17, i18);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glCullFace(int i11) {
        this.mGL.glCullFace(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glCurrentPaletteMatrixOES(int i11) {
        this.mGL11Ext.glCurrentPaletteMatrixOES(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glDeleteBuffers(int i11, int[] iArr, int i12) {
        this.mGL11.glDeleteBuffers(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glDeleteFramebuffersOES(int i11, int[] iArr, int i12) {
        this.mGL11ExtPack.glDeleteFramebuffersOES(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glDeleteRenderbuffersOES(int i11, int[] iArr, int i12) {
        this.mGL11ExtPack.glDeleteRenderbuffersOES(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDeleteTextures(int i11, int[] iArr, int i12) {
        this.mGL.glDeleteTextures(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDepthFunc(int i11) {
        this.mGL.glDepthFunc(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDepthMask(boolean z11) {
        this.mGL.glDepthMask(z11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDepthRangef(float f11, float f12) {
        this.mGL.glDepthRangef(f11, f12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDepthRangex(int i11, int i12) {
        this.mGL.glDepthRangex(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDisable(int i11) {
        this.mGL.glDisable(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDisableClientState(int i11) {
        this.mGL.glDisableClientState(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glDrawArrays(int i11, int i12, int i13) {
        this.mGL.glDrawArrays(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glDrawElements(int i11, int i12, int i13, int i14) {
        this.mGL11.glDrawElements(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexfOES(float f11, float f12, float f13, float f14, float f15) {
        this.mGL11Ext.glDrawTexfOES(f11, f12, f13, f14, f15);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexfvOES(float[] fArr, int i11) {
        this.mGL11Ext.glDrawTexfvOES(fArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexiOES(int i11, int i12, int i13, int i14, int i15) {
        this.mGL11Ext.glDrawTexiOES(i11, i12, i13, i14, i15);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexivOES(int[] iArr, int i11) {
        this.mGL11Ext.glDrawTexivOES(iArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexsOES(short s11, short s12, short s13, short s14, short s15) {
        this.mGL11Ext.glDrawTexsOES(s11, s12, s13, s14, s15);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexsvOES(short[] sArr, int i11) {
        this.mGL11Ext.glDrawTexsvOES(sArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexxOES(int i11, int i12, int i13, int i14, int i15) {
        this.mGL11Ext.glDrawTexxOES(i11, i12, i13, i14, i15);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glDrawTexxvOES(int[] iArr, int i11) {
        this.mGL11Ext.glDrawTexxvOES(iArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11Ext, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glEnable(int i11) {
        this.mGL.glEnable(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11Ext
    public void glEnableClientState(int i11) {
        this.mGL.glEnableClientState(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFinish() {
        this.mGL.glFinish();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFlush() {
        this.mGL.glFlush();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFogf(int i11, float f11) {
        this.mGL.glFogf(i11, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFogfv(int i11, float[] fArr, int i12) {
        this.mGL.glFogfv(i11, fArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFogx(int i11, int i12) {
        this.mGL.glFogx(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFogxv(int i11, int[] iArr, int i12) {
        this.mGL.glFogxv(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glFramebufferRenderbufferOES(int i11, int i12, int i13, int i14) {
        this.mGL11ExtPack.glFramebufferRenderbufferOES(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glFramebufferTexture2DOES(int i11, int i12, int i13, int i14, int i15) {
        this.mGL11ExtPack.glFramebufferTexture2DOES(i11, i12, i13, i14, i15);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFrontFace(int i11) {
        this.mGL.glFrontFace(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFrustumf(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.mGL.glFrustumf(f11, f12, f13, f14, f15, f16);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glFrustumx(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.mGL.glFrustumx(i11, i12, i13, i14, i15, i16);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGenBuffers(int i11, int[] iArr, int i12) {
        this.mGL11.glGenBuffers(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGenFramebuffersOES(int i11, int[] iArr, int i12) {
        this.mGL11ExtPack.glGenFramebuffersOES(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGenRenderbuffersOES(int i11, int[] iArr, int i12) {
        this.mGL11ExtPack.glGenRenderbuffersOES(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glGenTextures(int i11, int[] iArr, int i12) {
        this.mGL.glGenTextures(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGenerateMipmapOES(int i11) {
        this.mGL11ExtPack.glGenerateMipmapOES(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetBooleanv(int i11, boolean[] zArr, int i12) {
        this.mGL11.glGetBooleanv(i11, zArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetBufferParameteriv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11.glGetBufferParameteriv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetClipPlanef(int i11, float[] fArr, int i12) {
        this.mGL11.glGetClipPlanef(i11, fArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetClipPlanex(int i11, int[] iArr, int i12) {
        this.mGL11.glGetClipPlanex(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public int glGetError() {
        return this.mGL.glGetError();
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetFixedv(int i11, int[] iArr, int i12) {
        this.mGL11.glGetFixedv(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetFloatv(int i11, float[] fArr, int i12) {
        this.mGL11.glGetFloatv(i11, fArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGetFramebufferAttachmentParameterivOES(int i11, int i12, int i13, int[] iArr, int i14) {
        this.mGL11ExtPack.glGetFramebufferAttachmentParameterivOES(i11, i12, i13, iArr, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGetIntegerv(int i11, int[] iArr, int i12) {
        this.mGL.glGetIntegerv(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetLightfv(int i11, int i12, float[] fArr, int i13) {
        this.mGL11.glGetLightfv(i11, i12, fArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetLightxv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11.glGetLightxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetMaterialfv(int i11, int i12, float[] fArr, int i13) {
        this.mGL11.glGetMaterialfv(i11, i12, fArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetMaterialxv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11.glGetMaterialxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetPointerv(int i11, Buffer[] bufferArr) {
        this.mGL11.glGetPointerv(i11, bufferArr);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGetRenderbufferParameterivOES(int i11, int i12, int[] iArr, int i13) {
        this.mGL11ExtPack.glGetRenderbufferParameterivOES(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public String glGetString(int i11) {
        return this.mGL.glGetString(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexEnviv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11.glGetTexEnviv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexEnvxv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11.glGetTexEnvxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGetTexGenfv(int i11, int i12, float[] fArr, int i13) {
        this.mGL11ExtPack.glGetTexGenfv(i11, i12, fArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGetTexGeniv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11ExtPack.glGetTexGeniv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glGetTexGenxv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11ExtPack.glGetTexGenxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexParameterfv(int i11, int i12, float[] fArr, int i13) {
        this.mGL11.glGetTexParameterfv(i11, i12, fArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexParameteriv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11.glGetTexParameteriv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glGetTexParameterxv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11.glGetTexParameterxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glHint(int i11, int i12) {
        this.mGL.glHint(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public boolean glIsBuffer(int i11) {
        return this.mGL11.glIsBuffer(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public boolean glIsEnabled(int i11) {
        return this.mGL11.glIsEnabled(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public boolean glIsFramebufferOES(int i11) {
        return this.mGL11ExtPack.glIsFramebufferOES(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public boolean glIsRenderbufferOES(int i11) {
        return this.mGL11ExtPack.glIsRenderbufferOES(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public boolean glIsTexture(int i11) {
        return this.mGL11.glIsTexture(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightModelf(int i11, float f11) {
        this.mGL.glLightModelf(i11, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightModelfv(int i11, float[] fArr, int i12) {
        this.mGL.glLightModelfv(i11, fArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightModelx(int i11, int i12) {
        this.mGL.glLightModelx(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightModelxv(int i11, int[] iArr, int i12) {
        this.mGL.glLightModelxv(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightf(int i11, int i12, float f11) {
        this.mGL.glLightf(i11, i12, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightfv(int i11, int i12, float[] fArr, int i13) {
        this.mGL.glLightfv(i11, i12, fArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightx(int i11, int i12, int i13) {
        this.mGL.glLightx(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLightxv(int i11, int i12, int[] iArr, int i13) {
        this.mGL.glLightxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLineWidth(float f11) {
        this.mGL.glLineWidth(f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLineWidthx(int i11) {
        this.mGL.glLineWidthx(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLoadIdentity() {
        this.mGL.glLoadIdentity();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLoadMatrixf(float[] fArr, int i11) {
        this.mGL.glLoadMatrixf(fArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLoadMatrixx(int[] iArr, int i11) {
        this.mGL.glLoadMatrixx(iArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glLoadPaletteFromModelViewMatrixOES() {
        this.mGL11Ext.glLoadPaletteFromModelViewMatrixOES();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glLogicOp(int i11) {
        this.mGL.glLogicOp(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMaterialf(int i11, int i12, float f11) {
        this.mGL.glMaterialf(i11, i12, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMaterialfv(int i11, int i12, float[] fArr, int i13) {
        this.mGL.glMaterialfv(i11, i12, fArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMaterialx(int i11, int i12, int i13) {
        this.mGL.glMaterialx(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMaterialxv(int i11, int i12, int[] iArr, int i13) {
        this.mGL.glMaterialxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glMatrixIndexPointerOES(int i11, int i12, int i13, int i14) {
        this.mGL11Ext.glMatrixIndexPointerOES(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMatrixMode(int i11) {
        this.mGL.glMatrixMode(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMultMatrixf(float[] fArr, int i11) {
        this.mGL.glMultMatrixf(fArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMultMatrixx(int[] iArr, int i11) {
        this.mGL.glMultMatrixx(iArr, i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMultiTexCoord4f(int i11, float f11, float f12, float f13, float f14) {
        this.mGL.glMultiTexCoord4f(i11, f11, f12, f13, f14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glMultiTexCoord4x(int i11, int i12, int i13, int i14, int i15) {
        this.mGL.glMultiTexCoord4x(i11, i12, i13, i14, i15);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glNormal3f(float f11, float f12, float f13) {
        this.mGL.glNormal3f(f11, f12, f13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glNormal3x(int i11, int i12, int i13) {
        this.mGL.glNormal3x(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glNormalPointer(int i11, int i12, int i13) {
        this.mGL11.glNormalPointer(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glOrthof(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.mGL.glOrthof(f11, f12, f13, f14, f15, f16);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glOrthox(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.mGL.glOrthox(i11, i12, i13, i14, i15, i16);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPixelStorei(int i11, int i12) {
        this.mGL.glPixelStorei(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointParameterf(int i11, float f11) {
        this.mGL11.glPointParameterf(i11, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointParameterfv(int i11, float[] fArr, int i12) {
        this.mGL11.glPointParameterfv(i11, fArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointParameterx(int i11, int i12) {
        this.mGL11.glPointParameterx(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointParameterxv(int i11, int[] iArr, int i12) {
        this.mGL11.glPointParameterxv(i11, iArr, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPointSize(float f11) {
        this.mGL.glPointSize(f11);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glPointSizePointerOES(int i11, int i12, Buffer buffer) {
        this.mGL11.glPointSizePointerOES(i11, i12, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPointSizex(int i11) {
        this.mGL.glPointSizex(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPolygonOffset(float f11, float f12) {
        this.mGL.glPolygonOffset(f11, f12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPolygonOffsetx(int i11, int i12) {
        this.mGL.glPolygonOffsetx(i11, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPopMatrix() {
        this.mGL.glPopMatrix();
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glPushMatrix() {
        this.mGL.glPushMatrix();
    }

    @Override // javax.microedition.khronos.opengles.GL10Ext
    public int glQueryMatrixxOES(int[] iArr, int i11, int[] iArr2, int i12) {
        return this.mGL10Ext.glQueryMatrixxOES(iArr, i11, iArr2, i12);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glReadPixels(int i11, int i12, int i13, int i14, int i15, int i16, Buffer buffer) {
        this.mGL.glReadPixels(i11, i12, i13, i14, i15, i16, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glRenderbufferStorageOES(int i11, int i12, int i13, int i14) {
        this.mGL11ExtPack.glRenderbufferStorageOES(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glRotatef(float f11, float f12, float f13, float f14) {
        this.mGL.glRotatef(f11, f12, f13, f14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glRotatex(int i11, int i12, int i13, int i14) {
        this.mGL.glRotatex(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glSampleCoverage(float f11, boolean z11) {
        this.mGL.glSampleCoverage(f11, z11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glSampleCoveragex(int i11, boolean z11) {
        this.mGL.glSampleCoveragex(i11, z11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glScalef(float f11, float f12, float f13) {
        this.mGL.glScalef(f11, f12, f13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glScalex(int i11, int i12, int i13) {
        this.mGL.glScalex(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glScissor(int i11, int i12, int i13, int i14) {
        this.mGL.glScissor(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glShadeModel(int i11) {
        this.mGL.glShadeModel(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glStencilFunc(int i11, int i12, int i13) {
        this.mGL.glStencilFunc(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glStencilMask(int i11) {
        this.mGL.glStencilMask(i11);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glStencilOp(int i11, int i12, int i13) {
        this.mGL.glStencilOp(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexCoordPointer(int i11, int i12, int i13, int i14) {
        this.mGL11.glTexCoordPointer(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexEnvf(int i11, int i12, float f11) {
        this.mGL.glTexEnvf(i11, i12, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexEnvfv(int i11, int i12, float[] fArr, int i13) {
        this.mGL.glTexEnvfv(i11, i12, fArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexEnvi(int i11, int i12, int i13) {
        this.mGL11.glTexEnvi(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexEnviv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11.glTexEnviv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexEnvx(int i11, int i12, int i13) {
        this.mGL.glTexEnvx(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexEnvxv(int i11, int i12, int[] iArr, int i13) {
        this.mGL.glTexEnvxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexGenf(int i11, int i12, float f11) {
        this.mGL11ExtPack.glTexGenf(i11, i12, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexGenfv(int i11, int i12, float[] fArr, int i13) {
        this.mGL11ExtPack.glTexGenfv(i11, i12, fArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexGeni(int i11, int i12, int i13) {
        this.mGL11ExtPack.glTexGeni(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexGeniv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11ExtPack.glTexGeniv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexGenx(int i11, int i12, int i13) {
        this.mGL11ExtPack.glTexGenx(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexGenxv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11ExtPack.glTexGenxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexImage2D(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Buffer buffer) {
        this.mGL.glTexImage2D(i11, i12, i13, i14, i15, i16, i17, i18, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10, javax.microedition.khronos.opengles.GL11ExtensionPack
    public void glTexParameterf(int i11, int i12, float f11) {
        this.mGL.glTexParameterf(i11, i12, f11);
    }

    @Override // javax.microedition.khronos.opengles.GL11, javax.microedition.khronos.opengles.GL11Ext
    public void glTexParameterfv(int i11, int i12, float[] fArr, int i13) {
        this.mGL11.glTexParameterfv(i11, i12, fArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexParameteri(int i11, int i12, int i13) {
        this.mGL11.glTexParameteri(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexParameteriv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11.glTexParameteriv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexParameterx(int i11, int i12, int i13) {
        this.mGL.glTexParameterx(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glTexParameterxv(int i11, int i12, int[] iArr, int i13) {
        this.mGL11.glTexParameterxv(i11, i12, iArr, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTexSubImage2D(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Buffer buffer) {
        this.mGL.glTexSubImage2D(i11, i12, i13, i14, i15, i16, i17, i18, buffer);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTranslatef(float f11, float f12, float f13) {
        this.mGL.glTranslatef(f11, f12, f13);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glTranslatex(int i11, int i12, int i13) {
        this.mGL.glTranslatex(i11, i12, i13);
    }

    @Override // javax.microedition.khronos.opengles.GL11
    public void glVertexPointer(int i11, int i12, int i13, int i14) {
        this.mGL11.glVertexPointer(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL10
    public void glViewport(int i11, int i12, int i13, int i14) {
        this.mGL.glViewport(i11, i12, i13, i14);
    }

    @Override // javax.microedition.khronos.opengles.GL11Ext
    public void glWeightPointerOES(int i11, int i12, int i13, int i14) {
        this.mGL11Ext.glWeightPointerOES(i11, i12, i13, i14);
    }

    public GLWrapper(GL gl2, GLSurfaceView gLSurfaceView) {
        this.mGL = (GL10) gl2;
        if (gl2 instanceof GL10Ext) {
            this.mGL10Ext = (GL10Ext) gl2;
        }
        if (gl2 instanceof GL11) {
            this.mGL11 = (GL11) gl2;
        }
        if (gl2 instanceof GL11Ext) {
            this.mGL11Ext = (GL11Ext) gl2;
        }
        if (gl2 instanceof GL11ExtensionPack) {
            this.mGL11ExtPack = (GL11ExtensionPack) gl2;
        }
        this.mGLSurfaceView = gLSurfaceView;
    }
}
