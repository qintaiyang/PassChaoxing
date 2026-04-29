package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25423o extends C25411i {

    /* renamed from: u */
    public static final String f96916u = "precision mediump float;varying highp vec2 vTextureCoord;uniform lowp sampler2D sTexture;uniform lowp float distance;uniform highp float slope;void main() {highp vec4 color = vec4(1.0);highp float  d = vTextureCoord.y * slope  +  distance;highp vec4 c = texture2D(sTexture, vTextureCoord);c = (c - d * color) / (1.0 -d);gl_FragColor = c;}";

    /* renamed from: s */
    public float f96917s;

    /* renamed from: t */
    public float f96918t;

    public C25423o() {
        super(C25411i.f96855j, f96916u);
        this.f96917s = 0.2f;
        this.f96918t = 0.0f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c("distance"), this.f96917s);
        GLES20.glUniform1f(m103944c("slope"), this.f96918t);
    }

    /* renamed from: l */
    public float m103994l() {
        return this.f96917s;
    }

    /* renamed from: m */
    public float m103995m() {
        return this.f96918t;
    }

    /* renamed from: n */
    public void m103996n(float f11) {
        this.f96917s = f11;
    }

    /* renamed from: o */
    public void m103997o(float f11) {
        this.f96918t = f11;
    }
}
