package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25397b extends C25411i {

    /* renamed from: v */
    public static final String f96812v = "attribute vec4 aPosition;attribute vec4 aTextureCoord;uniform highp float texelWidthOffset;uniform highp float texelHeightOffset;uniform highp float blurSize;varying highp vec2 centerTextureCoordinate;varying highp vec2 oneStepLeftTextureCoordinate;varying highp vec2 twoStepsLeftTextureCoordinate;varying highp vec2 oneStepRightTextureCoordinate;varying highp vec2 twoStepsRightTextureCoordinate;void main() {gl_Position = aPosition;vec2 firstOffset = vec2(1.5 * texelWidthOffset, 1.5 * texelHeightOffset) * blurSize;vec2 secondOffset = vec2(3.5 * texelWidthOffset, 3.5 * texelHeightOffset) * blurSize;centerTextureCoordinate = aTextureCoord.xy;oneStepLeftTextureCoordinate = centerTextureCoordinate - firstOffset;twoStepsLeftTextureCoordinate = centerTextureCoordinate - secondOffset;oneStepRightTextureCoordinate = centerTextureCoordinate + firstOffset;twoStepsRightTextureCoordinate = centerTextureCoordinate + secondOffset;}";

    /* renamed from: w */
    public static final String f96813w = "precision mediump float;uniform lowp sampler2D sTexture;varying highp vec2 centerTextureCoordinate;varying highp vec2 oneStepLeftTextureCoordinate;varying highp vec2 twoStepsLeftTextureCoordinate;varying highp vec2 oneStepRightTextureCoordinate;varying highp vec2 twoStepsRightTextureCoordinate;void main() {lowp vec4 color = texture2D(sTexture, centerTextureCoordinate) * 0.2;color += texture2D(sTexture, oneStepLeftTextureCoordinate) * 0.2;color += texture2D(sTexture, oneStepRightTextureCoordinate) * 0.2;color += texture2D(sTexture, twoStepsLeftTextureCoordinate) * 0.2;color += texture2D(sTexture, twoStepsRightTextureCoordinate) * 0.2;gl_FragColor = color;}";

    /* renamed from: s */
    public float f96814s;

    /* renamed from: t */
    public float f96815t;

    /* renamed from: u */
    public float f96816u;

    public C25397b() {
        super(f96812v, f96813w);
        this.f96814s = 0.003f;
        this.f96815t = 0.003f;
        this.f96816u = 1.0f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c("texelWidthOffset"), this.f96814s);
        GLES20.glUniform1f(m103944c("texelHeightOffset"), this.f96815t);
        GLES20.glUniform1f(m103944c("blurSize"), this.f96816u);
    }

    /* renamed from: l */
    public float m103910l() {
        return this.f96816u;
    }

    /* renamed from: m */
    public float m103911m() {
        return this.f96815t;
    }

    /* renamed from: n */
    public float m103912n() {
        return this.f96814s;
    }

    /* renamed from: o */
    public void m103913o(float f11) {
        this.f96816u = f11;
    }

    /* renamed from: p */
    public void m103914p(float f11) {
        this.f96815t = f11;
    }

    /* renamed from: q */
    public void m103915q(float f11) {
        this.f96814s = f11;
    }
}
