package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25421n extends C25411i {

    /* renamed from: u */
    public static final String f96908u = "precision mediump float; varying vec2 vTextureCoord;\n uniform lowp sampler2D sTexture;\nuniform highp float fractionalWidthOfPixel;\nuniform highp float aspectRatio;\nconst highp vec3 W = vec3(0.2125, 0.7154, 0.0721);\nvoid main()\n{\n  highp vec2 sampleDivisor = vec2(fractionalWidthOfPixel, fractionalWidthOfPixel / aspectRatio);\n  highp vec2 samplePos = vTextureCoord - mod(vTextureCoord, sampleDivisor) + 0.5 * sampleDivisor;\n  highp vec2 textureCoordinateToUse = vec2(vTextureCoord.x, (vTextureCoord.y * aspectRatio + 0.5 - 0.5 * aspectRatio));\n  highp vec2 adjustedSamplePos = vec2(samplePos.x, (samplePos.y * aspectRatio + 0.5 - 0.5 * aspectRatio));\n  highp float distanceFromSamplePoint = distance(adjustedSamplePos, textureCoordinateToUse);\n  lowp vec3 sampledColor = texture2D(sTexture, samplePos).rgb;\n  highp float dotScaling = 1.0 - dot(sampledColor, W);\n  lowp float checkForPresenceWithinDot = 1.0 - step(distanceFromSamplePoint, (fractionalWidthOfPixel * 0.5) * dotScaling);\n  gl_FragColor = vec4(vec3(checkForPresenceWithinDot), 1.0);\n}";

    /* renamed from: s */
    public float f96909s;

    /* renamed from: t */
    public float f96910t;

    public C25421n() {
        super(C25411i.f96855j, f96908u);
        this.f96909s = 0.01f;
        this.f96910t = 1.0f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c("fractionalWidthOfPixel"), this.f96909s);
        GLES20.glUniform1f(m103944c("aspectRatio"), this.f96910t);
    }

    /* renamed from: l */
    public void m103989l(float f11) {
        this.f96909s = f11;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: i */
    public void mo103909i(int i11, int i12) {
        super.mo103909i(i11, i12);
        this.f96910t = i12 / i11;
    }
}
