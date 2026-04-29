package com.toofifi.mobile.p454a.p455a;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.a.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30455a {

    /* renamed from: i */
    public static final float[] f115996i;

    /* renamed from: j */
    public static final float[] f115997j;

    /* renamed from: k */
    public static final FloatBuffer f115998k;

    /* renamed from: l */
    public static final FloatBuffer f115999l;

    /* renamed from: b */
    public float[] f116001b;

    /* renamed from: c */
    public int f116002c;

    /* renamed from: e */
    public int f116004e;

    /* renamed from: f */
    public int f116005f;

    /* renamed from: g */
    public int f116006g;

    /* renamed from: h */
    public int f116007h;

    /* renamed from: a */
    public float[] f116000a = new float[16];

    /* renamed from: d */
    public int f116003d = -12345;

    static {
        float[] fArr = {-1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f};
        f115996i = fArr;
        float[] fArr2 = {0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        f115997j = fArr2;
        f115998k = C30457c.m123566b(fArr);
        f115999l = C30457c.m123566b(fArr2);
    }

    /* renamed from: a */
    public int m123554a() {
        return this.f116003d;
    }

    /* renamed from: c */
    public void m123556c() {
        GLES20.glUseProgram(this.f116002c);
        GLES20.glEnableVertexAttribArray(this.f116006g);
        GLES20.glVertexAttribPointer(this.f116006g, 3, 5126, false, 12, (Buffer) f115998k);
        GLES20.glEnableVertexAttribArray(this.f116007h);
        GLES20.glVertexAttribPointer(this.f116007h, 4, 5126, false, 16, (Buffer) f115999l);
        Matrix.setIdentityM(this.f116000a, 0);
        GLES20.glUniformMatrix4fv(this.f116004e, 1, false, this.f116000a, 0);
        GLES20.glUniformMatrix4fv(this.f116005f, 1, false, this.f116001b, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f116006g);
        GLES20.glDisableVertexAttribArray(this.f116007h);
        GLES20.glUseProgram(0);
    }

    public C30455a() {
        float[] fArr = new float[16];
        this.f116001b = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    /* renamed from: b */
    public void m123555b() {
        int iGlCreateProgram;
        int iM123565a;
        int iM123565a2 = C30457c.m123565a(35633, "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec4 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = uSTMatrix * aTextureCoord;\n}\n");
        if (iM123565a2 == 0 || (iM123565a = C30457c.m123565a(35632, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec4 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord.xy/vTextureCoord.z);}\n")) == 0) {
            iGlCreateProgram = 0;
        } else {
            iGlCreateProgram = GLES20.glCreateProgram();
            C30457c.m123567c("glCreateProgram");
            if (iGlCreateProgram == 0) {
                Log.e("EncodeDecodeSurface", "Could not create program");
            }
            GLES20.glAttachShader(iGlCreateProgram, iM123565a2);
            C30457c.m123567c("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, iM123565a);
            C30457c.m123567c("glAttachShader");
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                Log.e("EncodeDecodeSurface", "Could not link program: ");
                Log.e("EncodeDecodeSurface", GLES20.glGetProgramInfoLog(iGlCreateProgram));
                GLES20.glDeleteProgram(iGlCreateProgram);
                iGlCreateProgram = 0;
            }
        }
        this.f116002c = iGlCreateProgram;
        if (iGlCreateProgram != 0) {
            this.f116006g = GLES20.glGetAttribLocation(iGlCreateProgram, "aPosition");
            this.f116007h = GLES20.glGetAttribLocation(this.f116002c, "aTextureCoord");
            this.f116004e = GLES20.glGetUniformLocation(this.f116002c, "uMVPMatrix");
            this.f116005f = GLES20.glGetUniformLocation(this.f116002c, "uSTMatrix");
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr2, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, iArr2[0]);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            GLES20.glTexParameteri(36197, 10241, 9728);
            GLES20.glTexParameteri(36197, BmLocated.HALF_RIGHT_BOTTOM, 9728);
            this.f116003d = iArr2[0];
            return;
        }
        throw new RuntimeException("failed creating program");
    }
}
