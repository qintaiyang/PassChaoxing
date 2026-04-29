package com.ksyun.media.streamer.util.gles;

import android.opengl.GLES20;
import android.util.Log;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.util.gles.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28449g {

    /* renamed from: a */
    public static final String f108222a = "precision mediump float;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = aTextureCoord.xy;\n}\n";

    /* renamed from: b */
    private static final String f108223b = "YUVLoader";

    /* renamed from: c */
    private static final String f108224c = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTextureY;\nuniform sampler2D sTextureU;\nuniform sampler2D sTextureV;\nvoid main() {\n    mediump vec3 yuv;\n    lowp vec3 rgb;\n    yuv.x = texture2D(sTextureY, vTextureCoord).r;\n    yuv.y = texture2D(sTextureU, vTextureCoord).r - 0.5;\n    yuv.z = texture2D(sTextureV, vTextureCoord).r - 0.5;\n    rgb = mat3( 1,       1,        1,\n                0,       -0.39465, 2.03211,\n                1.13983, -0.58060, 0 ) * yuv;\n    gl_FragColor = vec4(rgb, 1);\n}";

    /* renamed from: d */
    private GLRender f108225d;

    /* renamed from: g */
    private int f108228g;

    /* renamed from: h */
    private int f108229h;

    /* renamed from: i */
    private int[] f108230i;

    /* renamed from: e */
    private int f108226e = 0;

    /* renamed from: f */
    private int f108227f = -1;

    /* renamed from: j */
    private int[] f108231j = new int[4];

    /* renamed from: a */
    private int m114649a(int i11) {
        int i12 = 1;
        while (i12 <= i11) {
            i12 *= 2;
        }
        return i12;
    }

    /* renamed from: b */
    private void m114650b(ByteBuffer byteBuffer, int i11, int i12, int[] iArr) {
        int[] iArr2 = iArr;
        int i13 = 0;
        if (iArr2 == null || iArr2.length != 3) {
            int i14 = i11 / 2;
            iArr2 = new int[]{i11, i14, i14};
        }
        int i15 = i11 / 2;
        int[] iArr3 = {i11, i15, i15};
        int i16 = i12 / 2;
        int[] iArr4 = {i12, i16, i16};
        ByteBuffer[] byteBufferArr = new ByteBuffer[3];
        int i17 = 0;
        for (int i18 = 0; i18 < 3; i18++) {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferArr[i18] = byteBufferDuplicate;
            byteBufferDuplicate.position(i17);
            i17 += iArr2[i18] * iArr4[i18];
            byteBufferArr[i18].limit(i17);
        }
        if (this.f108230i != null) {
            while (i13 < 3) {
                GLES20.glActiveTexture(i13 + 33984);
                GLES20.glBindTexture(3553, this.f108230i[i13]);
                GLES20.glPixelStorei(3317, m114649a(iArr2[i13] - iArr3[i13]));
                GLES20.glTexSubImage2D(3553, 0, 0, 0, iArr3[i13], iArr4[i13], 6409, 5121, byteBufferArr[i13]);
                i13++;
            }
            return;
        }
        int[] iArr5 = new int[3];
        this.f108230i = iArr5;
        GLES20.glGenTextures(3, iArr5, 0);
        while (i13 < 3) {
            GLES20.glActiveTexture(i13 + 33984);
            GLES20.glBindTexture(3553, this.f108230i[i13]);
            GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLES20.glPixelStorei(3317, m114649a(iArr2[i13] - iArr3[i13]));
            GLES20.glTexImage2D(3553, 0, 6409, iArr3[i13], iArr4[i13], 0, 6409, 5121, byteBufferArr[i13]);
            i13++;
        }
    }

    /* renamed from: a */
    public void m114652a() {
        int[] iArr = this.f108230i;
        if (iArr != null) {
            GLES20.glDeleteTextures(3, iArr, 0);
            this.f108230i = null;
        }
        if (this.f108227f != -1) {
            this.f108225d.getFboManager().unlock(this.f108227f);
            this.f108227f = -1;
        }
        int i11 = this.f108226e;
        if (i11 != 0) {
            GLES20.glDeleteProgram(i11);
            GLES20.glGetError();
            this.f108226e = 0;
        }
    }

    public C28449g(GLRender gLRender) {
        this.f108225d = gLRender;
    }

    /* renamed from: a */
    public int m114651a(ByteBuffer byteBuffer, int i11, int i12, int[] iArr) {
        if (byteBuffer == null || byteBuffer.limit() == 0 || i11 <= 0 || i12 <= 0) {
            return -1;
        }
        if (i11 != this.f108228g || i12 != this.f108229h) {
            m114652a();
        }
        this.f108228g = i11;
        this.f108229h = i12;
        if (this.f108227f == -1) {
            this.f108227f = this.f108225d.getFboManager().getTextureAndLock(i11, i12);
        }
        int framebuffer = this.f108225d.getFboManager().getFramebuffer(this.f108227f);
        GLES20.glGetIntegerv(2978, this.f108231j, 0);
        GLES20.glBindFramebuffer(36160, framebuffer);
        GLES20.glViewport(0, 0, i11, i12);
        if (this.f108226e == 0) {
            int iCreateProgram = GlUtil.createProgram(f108222a, f108224c);
            this.f108226e = iCreateProgram;
            if (iCreateProgram == 0) {
                Log.e(f108223b, "Created program " + this.f108226e + " failed");
                return -1;
            }
        }
        m114650b(byteBuffer, i11, i12, iArr);
        GlUtil.checkGlError("upload textures");
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f108226e, "aPosition");
        GlUtil.checkLocation(iGlGetAttribLocation, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f108226e, "aTextureCoord");
        GlUtil.checkLocation(iGlGetAttribLocation2, "aTextureCoord");
        GlUtil.checkGlError("draw start");
        GLES20.glUseProgram(this.f108226e);
        GlUtil.checkGlError("glUseProgram");
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f108226e, "sTextureY"), 0);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f108226e, "sTextureU"), 1);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f108226e, "sTextureV"), 2);
        GlUtil.checkGlError("glUniform1i for textures");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 8, (Buffer) TexTransformUtil.getVertexCoordsBuf());
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 8, (Buffer) TexTransformUtil.getTexCoordsBuf());
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glDrawArrays(5, 0, 4);
        GlUtil.checkGlError("glDrawArrays");
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glUseProgram(0);
        GLES20.glBindFramebuffer(36160, 0);
        int[] iArr2 = this.f108231j;
        GLES20.glViewport(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
        return this.f108227f;
    }
}
