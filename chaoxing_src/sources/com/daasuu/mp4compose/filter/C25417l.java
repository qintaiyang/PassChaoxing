package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25417l extends C25411i {

    /* renamed from: v */
    public static final String f96897v = "attribute vec4 aPosition;attribute vec4 aTextureCoord;const lowp int GAUSSIAN_SAMPLES = 9;uniform highp float texelWidthOffset;uniform highp float texelHeightOffset;uniform highp float blurSize;varying highp vec2 blurCoordinates[GAUSSIAN_SAMPLES];void main() {gl_Position = aPosition;highp vec2 vTextureCoord = aTextureCoord.xy;int multiplier = 0;highp vec2 blurStep;highp vec2 singleStepOffset = vec2(texelHeightOffset, texelWidthOffset) * blurSize;for (lowp int i = 0; i < GAUSSIAN_SAMPLES; i++) {multiplier = (i - ((GAUSSIAN_SAMPLES - 1) / 2));blurStep = float(multiplier) * singleStepOffset;blurCoordinates[i] = vTextureCoord.xy + blurStep;}}";

    /* renamed from: w */
    public static final String f96898w = "precision mediump float;const lowp int GAUSSIAN_SAMPLES = 9;varying highp vec2 blurCoordinates[GAUSSIAN_SAMPLES];uniform lowp sampler2D sTexture;void main() {lowp vec4 sum = vec4(0.0);sum += texture2D(sTexture, blurCoordinates[0]) * 0.05;sum += texture2D(sTexture, blurCoordinates[1]) * 0.09;sum += texture2D(sTexture, blurCoordinates[2]) * 0.12;sum += texture2D(sTexture, blurCoordinates[3]) * 0.15;sum += texture2D(sTexture, blurCoordinates[4]) * 0.18;sum += texture2D(sTexture, blurCoordinates[5]) * 0.15;sum += texture2D(sTexture, blurCoordinates[6]) * 0.12;sum += texture2D(sTexture, blurCoordinates[7]) * 0.09;sum += texture2D(sTexture, blurCoordinates[8]) * 0.05;gl_FragColor = sum;}";

    /* renamed from: s */
    public float f96899s;

    /* renamed from: t */
    public float f96900t;

    /* renamed from: u */
    public float f96901u;

    public C25417l() {
        super(f96897v, f96898w);
        this.f96899s = 0.01f;
        this.f96900t = 0.01f;
        this.f96901u = 0.2f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c("texelWidthOffset"), this.f96899s);
        GLES20.glUniform1f(m103944c("texelHeightOffset"), this.f96900t);
        GLES20.glUniform1f(m103944c("blurSize"), this.f96901u);
    }

    /* renamed from: l */
    public float m103978l() {
        return this.f96901u;
    }

    /* renamed from: m */
    public float m103979m() {
        return this.f96900t;
    }

    /* renamed from: n */
    public float m103980n() {
        return this.f96899s;
    }

    /* renamed from: o */
    public void m103981o(float f11) {
        this.f96901u = f11;
    }

    /* renamed from: p */
    public void m103982p(float f11) {
        this.f96900t = f11;
    }

    /* renamed from: q */
    public void m103983q(float f11) {
        this.f96899s = f11;
    }
}
