package p606gv;

import android.opengl.GLES20;
import p696jv.C35222a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gv.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33413a {

    /* renamed from: a */
    public int f128034a;

    /* renamed from: b */
    public int f128035b;

    /* renamed from: c */
    public int f128036c;

    /* renamed from: d */
    public int f128037d;

    /* renamed from: e */
    public int f128038e;

    /* renamed from: e */
    public void m135356e() {
        int[] iArr = {this.f128038e};
        GLES20.glDeleteTextures(1, iArr, 0);
        this.f128038e = 0;
        iArr[0] = this.f128037d;
        GLES20.glDeleteRenderbuffers(1, iArr, 0);
        this.f128037d = 0;
        iArr[0] = this.f128036c;
        GLES20.glDeleteFramebuffers(1, iArr, 0);
        this.f128036c = 0;
    }

    /* renamed from: b */
    public int m135353b() {
        return this.f128035b;
    }

    /* renamed from: c */
    public int m135354c() {
        return this.f128038e;
    }

    /* renamed from: d */
    public int m135355d() {
        return this.f128034a;
    }

    /* renamed from: f */
    public void m135357f(int i11, int i12) {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        int i13 = iArr[0];
        if (i11 > i13 || i12 > i13) {
            throw new IllegalArgumentException("GL_MAX_TEXTURE_SIZE " + iArr[0]);
        }
        GLES20.glGetIntegerv(34024, iArr, 0);
        int i14 = iArr[0];
        if (i11 > i14 || i12 > i14) {
            throw new IllegalArgumentException("GL_MAX_RENDERBUFFER_SIZE " + iArr[0]);
        }
        GLES20.glGetIntegerv(36006, iArr, 0);
        int i15 = iArr[0];
        GLES20.glGetIntegerv(36007, iArr, 0);
        int i16 = iArr[0];
        GLES20.glGetIntegerv(32873, iArr, 0);
        int i17 = iArr[0];
        m135356e();
        try {
            this.f128034a = i11;
            this.f128035b = i12;
            GLES20.glGenFramebuffers(1, iArr, 0);
            int i18 = iArr[0];
            this.f128036c = i18;
            GLES20.glBindFramebuffer(36160, i18);
            GLES20.glGenRenderbuffers(1, iArr, 0);
            int i19 = iArr[0];
            this.f128037d = i19;
            GLES20.glBindRenderbuffer(36161, i19);
            GLES20.glRenderbufferStorage(36161, 33189, i11, i12);
            GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, this.f128037d);
            GLES20.glGenTextures(1, iArr, 0);
            int i21 = iArr[0];
            this.f128038e = i21;
            GLES20.glBindTexture(3553, i21);
            C35222a.m140155f(3553, 9729, 9728);
            GLES20.glTexImage2D(3553, 0, 6408, i11, i12, 0, 6408, 5121, null);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f128038e, 0);
            int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
            if (iGlCheckFramebufferStatus == 36053) {
                GLES20.glBindFramebuffer(36160, i15);
                GLES20.glBindRenderbuffer(36161, i16);
                GLES20.glBindTexture(3553, i17);
            } else {
                throw new RuntimeException("Failed to initialize framebuffer object " + iGlCheckFramebufferStatus);
            }
        } catch (RuntimeException e11) {
            m135356e();
            throw e11;
        }
    }

    /* renamed from: a */
    public void m135352a() {
        GLES20.glBindFramebuffer(36160, this.f128036c);
    }
}
