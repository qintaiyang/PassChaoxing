package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25414j0 extends C25411i {

    /* renamed from: u */
    public static final String f96879u = "attribute vec4 aPosition;attribute vec4 aTextureCoord;uniform highp float texelWidth;uniform highp float texelHeight;varying highp vec2 textureCoordinate;varying highp vec2 leftTextureCoordinate;varying highp vec2 rightTextureCoordinate;varying highp vec2 topTextureCoordinate;varying highp vec2 topLeftTextureCoordinate;varying highp vec2 topRightTextureCoordinate;varying highp vec2 bottomTextureCoordinate;varying highp vec2 bottomLeftTextureCoordinate;varying highp vec2 bottomRightTextureCoordinate;void main() {gl_Position = aPosition;vec2 widthStep = vec2(texelWidth, 0.0);vec2 heightStep = vec2(0.0, texelHeight);vec2 widthHeightStep = vec2(texelWidth, texelHeight);vec2 widthNegativeHeightStep = vec2(texelWidth, -texelHeight);textureCoordinate = aTextureCoord.xy;leftTextureCoordinate = textureCoordinate - widthStep;rightTextureCoordinate = textureCoordinate + widthStep;topTextureCoordinate = textureCoordinate - heightStep;topLeftTextureCoordinate = textureCoordinate - widthHeightStep;topRightTextureCoordinate = textureCoordinate + widthNegativeHeightStep;bottomTextureCoordinate = textureCoordinate + heightStep;bottomLeftTextureCoordinate = textureCoordinate - widthNegativeHeightStep;bottomRightTextureCoordinate = textureCoordinate + widthHeightStep;}";

    /* renamed from: s */
    public float f96880s;

    /* renamed from: t */
    public float f96881t;

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: i */
    public void mo103909i(int i11, int i12) {
        this.f96880s = 1.0f / i11;
        this.f96881t = 1.0f / i12;
    }

    public C25414j0(String str) {
        super(f96879u, str);
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c("texelWidth"), this.f96880s);
        GLES20.glUniform1f(m103944c("texelHeight"), this.f96881t);
    }

    /* renamed from: l */
    public float m103954l() {
        return this.f96881t;
    }

    /* renamed from: m */
    public float m103955m() {
        return this.f96880s;
    }

    /* renamed from: n */
    public void m103956n(float f11) {
        this.f96881t = f11;
    }

    /* renamed from: o */
    public void m103957o(float f11) {
        this.f96880s = f11;
    }
}
