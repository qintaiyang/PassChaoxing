package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25422n0 extends C25411i {

    /* renamed from: w */
    public static final String f96911w = "precision mediump float;varying vec2 vTextureCoord;uniform lowp sampler2D sTexture;uniform lowp vec2 vignetteCenter;uniform highp float vignetteStart;uniform highp float vignetteEnd;void main() {lowp vec3 rgb = texture2D(sTexture, vTextureCoord).rgb;lowp float d = distance(vTextureCoord, vec2(vignetteCenter.x, vignetteCenter.y));lowp float percent = smoothstep(vignetteStart, vignetteEnd, d);gl_FragColor = vec4(mix(rgb.x, 0.0, percent), mix(rgb.y, 0.0, percent), mix(rgb.z, 0.0, percent), 1.0);}";

    /* renamed from: s */
    public float f96912s;

    /* renamed from: t */
    public float f96913t;

    /* renamed from: u */
    public float f96914u;

    /* renamed from: v */
    public float f96915v;

    public C25422n0() {
        super(C25411i.f96855j, f96911w);
        this.f96912s = 0.5f;
        this.f96913t = 0.5f;
        this.f96914u = 0.2f;
        this.f96915v = 0.85f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform2f(m103944c("vignetteCenter"), this.f96912s, this.f96913t);
        GLES20.glUniform1f(m103944c("vignetteStart"), this.f96914u);
        GLES20.glUniform1f(m103944c("vignetteEnd"), this.f96915v);
    }

    /* renamed from: l */
    public float m103990l() {
        return this.f96915v;
    }

    /* renamed from: m */
    public float m103991m() {
        return this.f96914u;
    }

    /* renamed from: n */
    public void m103992n(float f11) {
        this.f96915v = f11;
    }

    /* renamed from: o */
    public void m103993o(float f11) {
        this.f96914u = f11;
    }
}
