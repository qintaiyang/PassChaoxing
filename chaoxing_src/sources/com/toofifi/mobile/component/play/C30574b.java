package com.toofifi.mobile.component.play;

import a30.ApplicationC0064a;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.play.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30574b {

    /* renamed from: i */
    public static final float[] f116561i;

    /* renamed from: j */
    public static final float[] f116562j;

    /* renamed from: k */
    public static final FloatBuffer f116563k;

    /* renamed from: l */
    public static final FloatBuffer f116564l;

    /* renamed from: b */
    public float[] f116566b;

    /* renamed from: c */
    public int f116567c;

    /* renamed from: e */
    public int f116569e;

    /* renamed from: f */
    public int f116570f;

    /* renamed from: g */
    public int f116571g;

    /* renamed from: h */
    public int f116572h;

    /* renamed from: a */
    public float[] f116565a = new float[16];

    /* renamed from: d */
    public int f116568d = -12345;

    static {
        float[] fArr = {-1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f};
        f116561i = fArr;
        float[] fArr2 = {0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        f116562j = fArr2;
        f116563k = C30573a.m124040b(fArr);
        f116564l = C30573a.m124040b(fArr2);
    }

    /* renamed from: a */
    public int m124042a() {
        return this.f116568d;
    }

    /* renamed from: b */
    public void m124043b() {
        GLES20.glUseProgram(this.f116567c);
        GLES20.glEnableVertexAttribArray(this.f116571g);
        if (C40428h.f147559F != 1 ? !(C40428h.f147588e && ApplicationC0064a.m251i()) : !C40428h.f147588e || ApplicationC0064a.m251i()) {
            GLES20.glVertexAttribPointer(this.f116571g, 3, 5126, false, 12, (Buffer) f116563k);
        } else {
            GLES20.glVertexAttribPointer(this.f116571g, 3, 5126, false, 12, (Buffer) null);
        }
        GLES20.glEnableVertexAttribArray(this.f116572h);
        GLES20.glVertexAttribPointer(this.f116572h, 4, 5126, false, 16, (Buffer) f116564l);
        Matrix.setIdentityM(this.f116565a, 0);
        GLES20.glUniformMatrix4fv(this.f116569e, 1, false, this.f116565a, 0);
        GLES20.glUniformMatrix4fv(this.f116570f, 1, false, this.f116566b, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f116571g);
        GLES20.glDisableVertexAttribArray(this.f116572h);
        GLES20.glUseProgram(0);
    }

    public C30574b() {
        float[] fArr = new float[16];
        this.f116566b = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    /* renamed from: c */
    public void m124044c() {
        int iGlCreateProgram;
        int iM124039a;
        int iM124039a2 = C30573a.m124039a(35633, "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec4 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = uSTMatrix * aTextureCoord;\n}\n");
        if (iM124039a2 == 0 || (iM124039a = C30573a.m124039a(35632, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec4 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord.xy/vTextureCoord.z);}\n")) == 0) {
            iGlCreateProgram = 0;
        } else {
            iGlCreateProgram = GLES20.glCreateProgram();
            C30573a.m124041c("glCreateProgram");
            if (iGlCreateProgram == 0) {
                Log.e("EncodeDecodeSurface", "Could not create program");
            }
            GLES20.glAttachShader(iGlCreateProgram, iM124039a2);
            C30573a.m124041c("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, iM124039a);
            C30573a.m124041c("glAttachShader");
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
        this.f116567c = iGlCreateProgram;
        if (iGlCreateProgram != 0) {
            this.f116571g = GLES20.glGetAttribLocation(iGlCreateProgram, "aPosition");
            this.f116572h = GLES20.glGetAttribLocation(this.f116567c, "aTextureCoord");
            this.f116569e = GLES20.glGetUniformLocation(this.f116567c, "uMVPMatrix");
            this.f116570f = GLES20.glGetUniformLocation(this.f116567c, "uSTMatrix");
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr2, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, iArr2[0]);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            GLES20.glTexParameteri(36197, 10241, 9728);
            GLES20.glTexParameteri(36197, BmLocated.HALF_RIGHT_BOTTOM, 9728);
            this.f116568d = iArr2[0];
            return;
        }
        throw new RuntimeException("failed creating program");
    }
}
