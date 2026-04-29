package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25410h0 extends C25411i {

    /* renamed from: x */
    public static final String f96848x = "precision mediump float;varying vec2 vTextureCoord;uniform lowp sampler2D sTexture;uniform highp vec2 center;uniform highp float radius;uniform highp float aspectRatio;uniform highp float refractiveIndex;void main() {highp vec2 textureCoordinateToUse = vec2(vTextureCoord.x, (vTextureCoord.y * aspectRatio + 0.5 - 0.5 * aspectRatio));highp float distanceFromCenter = distance(center, textureCoordinateToUse);lowp float checkForPresenceWithinSphere = step(distanceFromCenter, radius);distanceFromCenter = distanceFromCenter / radius;highp float normalizedDepth = radius * sqrt(1.0 - distanceFromCenter * distanceFromCenter);highp vec3 sphereNormal = normalize(vec3(textureCoordinateToUse - center, normalizedDepth));highp vec3 refractedVector = refract(vec3(0.0, 0.0, -1.0), sphereNormal, refractiveIndex);gl_FragColor = texture2D(sTexture, (refractedVector.xy + 1.0) * 0.5) * checkForPresenceWithinSphere;}";

    /* renamed from: s */
    public float f96849s;

    /* renamed from: t */
    public float f96850t;

    /* renamed from: u */
    public float f96851u;

    /* renamed from: v */
    public float f96852v;

    /* renamed from: w */
    public float f96853w;

    public C25410h0() {
        super(C25411i.f96855j, f96848x);
        this.f96849s = 0.5f;
        this.f96850t = 0.5f;
        this.f96851u = 0.5f;
        this.f96852v = 1.0f;
        this.f96853w = 0.71f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform2f(m103944c("center"), this.f96849s, this.f96850t);
        GLES20.glUniform1f(m103944c("radius"), this.f96851u);
        GLES20.glUniform1f(m103944c("aspectRatio"), this.f96852v);
        GLES20.glUniform1f(m103944c("refractiveIndex"), this.f96853w);
    }

    /* renamed from: l */
    public void m103937l(float f11) {
        this.f96852v = f11;
    }

    /* renamed from: m */
    public void m103938m(float f11) {
        this.f96849s = f11;
    }

    /* renamed from: n */
    public void m103939n(float f11) {
        this.f96850t = f11;
    }

    /* renamed from: o */
    public void m103940o(float f11) {
        this.f96851u = f11;
    }

    /* renamed from: p */
    public void m103941p(float f11) {
        this.f96853w = f11;
    }
}
