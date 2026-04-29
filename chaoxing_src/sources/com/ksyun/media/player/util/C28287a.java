package com.ksyun.media.player.util;

import android.opengl.GLES20;
import com.baidu.platform.comapi.bmsdk.BmLocated;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28287a {

    /* renamed from: a */
    private static final String f106769a = "GLUtil";

    /* renamed from: a */
    public static int m113716a(int i11) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m113717a("CreateTexture");
        GLES20.glBindTexture(i11, iArr[0]);
        m113717a("BindTexture");
        GLES20.glTexParameterf(i11, 10241, 9728.0f);
        GLES20.glTexParameterf(i11, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
        GLES20.glTexParameteri(i11, 10242, 33071);
        GLES20.glTexParameteri(i11, 10243, 33071);
        m113717a("SetTexParameter");
        return iArr[0];
    }

    /* renamed from: a */
    public static void m113717a(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        throw new RuntimeException(str + ": Error 0x" + Integer.toHexString(iGlGetError));
    }
}
