package com.chaoxing.mobile.conferencesw.gles;

import android.opengl.Matrix;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.gles.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11300g extends C11294a {

    /* renamed from: f */
    public static final int f38258f = -1;

    /* renamed from: g */
    public static final float[] f38259g = new float[16];

    /* renamed from: c */
    public C11299f f38260c;

    /* renamed from: d */
    public int f38261d;

    /* renamed from: e */
    public final float[] f38262e;

    public String toString() {
        return "ImgTexFrame{mFormat=" + this.f38260c + ", mTextureId=" + this.f38261d + ", mTexMatrix=" + Arrays.toString(this.f38262e) + '}';
    }

    public C11300g(C11299f format, int textureId, float[] matrix, long ts2) {
        this.f38260c = format;
        this.f38261d = textureId;
        this.f38206b = ts2;
        this.f38205a = ts2;
        if (matrix != null && matrix.length == 16) {
            this.f38262e = matrix;
            return;
        }
        float[] fArr = f38259g;
        this.f38262e = fArr;
        Matrix.setIdentityM(fArr, 0);
    }
}
