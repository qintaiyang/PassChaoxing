package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25400c0 extends C25411i {

    /* renamed from: v */
    public static final String f96821v = "precision mediump float; varying vec2 vTextureCoord;\n  \n uniform lowp sampler2D sTexture;\n  uniform highp float red;\n  uniform highp float green;\n  uniform highp float blue;\n  \n  void main()\n  {\n      highp vec4 textureColor = texture2D(sTexture, vTextureCoord);\n      \n      gl_FragColor = vec4(textureColor.r * red, textureColor.g * green, textureColor.b * blue, 1.0);\n  }\n";

    /* renamed from: s */
    public float f96822s;

    /* renamed from: t */
    public float f96823t;

    /* renamed from: u */
    public float f96824u;

    public C25400c0() {
        super(C25411i.f96855j, f96821v);
        this.f96822s = 1.0f;
        this.f96823t = 1.0f;
        this.f96824u = 1.0f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c("red"), this.f96822s);
        GLES20.glUniform1f(m103944c("green"), this.f96823t);
        GLES20.glUniform1f(m103944c("blue"), this.f96824u);
    }

    /* renamed from: l */
    public void m103918l(float f11) {
        this.f96824u = f11;
    }

    /* renamed from: m */
    public void m103919m(float f11) {
        this.f96823t = f11;
    }

    /* renamed from: n */
    public void m103920n(float f11) {
        this.f96822s = f11;
    }
}
