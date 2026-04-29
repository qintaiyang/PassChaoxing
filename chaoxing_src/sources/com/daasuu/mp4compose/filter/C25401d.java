package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25401d extends C25411i {

    /* renamed from: w */
    public static final String f96825w = "precision mediump float;varying highp vec2 vTextureCoord;uniform lowp sampler2D sTexture;uniform highp vec2 center;uniform highp float radius;uniform highp float scale;void main() {highp vec2 textureCoordinateToUse = vTextureCoord;highp float dist = distance(center, vTextureCoord);textureCoordinateToUse -= center;if (dist < radius) {highp float percent = 1.0 - ((radius - dist) / radius) * scale;percent = percent * percent;textureCoordinateToUse = textureCoordinateToUse * percent;}textureCoordinateToUse += center;gl_FragColor = texture2D(sTexture, textureCoordinateToUse);}";

    /* renamed from: s */
    public float f96826s;

    /* renamed from: t */
    public float f96827t;

    /* renamed from: u */
    public float f96828u;

    /* renamed from: v */
    public float f96829v;

    public C25401d() {
        super(C25411i.f96855j, f96825w);
        this.f96826s = 0.5f;
        this.f96827t = 0.5f;
        this.f96828u = 0.25f;
        this.f96829v = 0.5f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform2f(m103944c("center"), this.f96826s, this.f96827t);
        GLES20.glUniform1f(m103944c("radius"), this.f96828u);
        GLES20.glUniform1f(m103944c("scale"), this.f96829v);
    }

    /* renamed from: l */
    public float m103921l() {
        return this.f96826s;
    }

    /* renamed from: m */
    public float m103922m() {
        return this.f96827t;
    }

    /* renamed from: n */
    public float m103923n() {
        return this.f96828u;
    }

    /* renamed from: o */
    public float m103924o() {
        return this.f96829v;
    }

    /* renamed from: p */
    public void m103925p(float f11) {
        this.f96826s = f11;
    }

    /* renamed from: q */
    public void m103926q(float f11) {
        this.f96827t = f11;
    }

    /* renamed from: r */
    public void m103927r(float f11) {
        this.f96828u = f11;
    }

    /* renamed from: s */
    public void m103928s(float f11) {
        this.f96829v = f11;
    }
}
