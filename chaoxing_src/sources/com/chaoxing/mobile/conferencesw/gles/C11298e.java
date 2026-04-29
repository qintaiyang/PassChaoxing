package com.chaoxing.mobile.conferencesw.gles;

import android.opengl.GLES20;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.gles.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11298e {

    /* renamed from: a */
    public static final String f38252a = "GlUtil";

    /* renamed from: b */
    public static int m43282b() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m43281a("glGenTextures");
        int i11 = iArr[0];
        GLES20.glBindTexture(36197, i11);
        m43281a("glBindTexture " + i11);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        m43281a("glTexParameter");
        return i11;
    }

    /* renamed from: c */
    public static int m43283c(int[] fbo, int width, int heiht) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m43281a("glGenTextures");
        int i11 = iArr[0];
        int[] iArr2 = new int[1];
        GLES20.glGenFramebuffers(1, iArr2, 0);
        fbo[0] = iArr2[0];
        GLES20.glBindTexture(3553, i11);
        GLES20.glTexImage2D(3553, 0, 6408, width, heiht, 0, 6408, 5121, null);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glBindFramebuffer(36160, fbo[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i11, 0);
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus == 36053) {
            GLES20.glBindFramebuffer(36160, 0);
            return i11;
        }
        throw new IllegalStateException("Framebuffer not complete, status: " + iGlCheckFramebufferStatus);
    }

    /* renamed from: a */
    public static void m43281a(String tag) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        String str = tag + ": glError 0x" + Integer.toHexString(iGlGetError);
        C6335d.m22919d().mo22907e(f38252a, str);
        throw new RuntimeException(str);
    }
}
