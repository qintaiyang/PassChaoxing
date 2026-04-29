package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25396a0 extends C25411i {

    /* renamed from: v */
    public static final String f96808v = "precision highp float;\nvarying highp vec2 vTextureCoord;\nuniform float imageWidthFactor;\nuniform float imageHeightFactor;\nuniform lowp sampler2D sTexture;\nuniform float pixel;\nvoid main()\n{\n  vec2 uv  = vTextureCoord.xy;\n  float dx = pixel * imageWidthFactor;\n  float dy = pixel * imageHeightFactor;\n  vec2 coord = vec2(dx * floor(uv.x / dx), dy * floor(uv.y / dy));\n  vec3 tc = texture2D(sTexture, coord).xyz;\n  gl_FragColor = vec4(tc, 1.0);\n}";

    /* renamed from: s */
    public float f96809s;

    /* renamed from: t */
    public float f96810t;

    /* renamed from: u */
    public float f96811u;

    public C25396a0() {
        super(C25411i.f96855j, f96808v);
        this.f96809s = 1.0f;
        this.f96810t = 0.0013888889f;
        this.f96811u = 0.0013888889f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c("pixel"), this.f96809s);
        GLES20.glUniform1f(m103944c("imageWidthFactor"), this.f96810t);
        GLES20.glUniform1f(m103944c("imageHeightFactor"), this.f96811u);
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: i */
    public void mo103909i(int i11, int i12) {
        super.mo103909i(i11, i12);
        this.f96810t = 1.0f / i11;
        this.f96811u = 1.0f / i12;
    }
}
