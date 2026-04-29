package com.daasuu.mp4compose.filter;

import android.graphics.PointF;
import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25428q0 extends C25411i {

    /* renamed from: u */
    public static final String f96928u = "precision mediump float; varying vec2 vTextureCoord;\n\nuniform lowp sampler2D sTexture;\n\nuniform highp vec2 blurCenter;\nuniform highp float blurSize;\n\nvoid main()\n{\n    // TODO: Do a more intelligent scaling based on resolution here\n    highp vec2 samplingOffset = 1.0/100.0 * (blurCenter - vTextureCoord) * blurSize;\n    \n    lowp vec4 fragmentColor = texture2D(sTexture, vTextureCoord) * 0.18;\n    fragmentColor += texture2D(sTexture, vTextureCoord + samplingOffset) * 0.15;\n    fragmentColor += texture2D(sTexture, vTextureCoord + (2.0 * samplingOffset)) *  0.12;\n    fragmentColor += texture2D(sTexture, vTextureCoord + (3.0 * samplingOffset)) * 0.09;\n    fragmentColor += texture2D(sTexture, vTextureCoord + (4.0 * samplingOffset)) * 0.05;\n    fragmentColor += texture2D(sTexture, vTextureCoord - samplingOffset) * 0.15;\n    fragmentColor += texture2D(sTexture, vTextureCoord - (2.0 * samplingOffset)) *  0.12;\n    fragmentColor += texture2D(sTexture, vTextureCoord - (3.0 * samplingOffset)) * 0.09;\n    fragmentColor += texture2D(sTexture, vTextureCoord - (4.0 * samplingOffset)) * 0.05;\n    \n    gl_FragColor = fragmentColor;\n}\n";

    /* renamed from: s */
    public PointF f96929s;

    /* renamed from: t */
    public float f96930t;

    public C25428q0() {
        super(C25411i.f96855j, f96928u);
        this.f96929s = new PointF(0.5f, 0.5f);
        this.f96930t = 1.0f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        int iM103944c = m103944c("blurCenter");
        PointF pointF = this.f96929s;
        GLES20.glUniform2f(iM103944c, pointF.x, pointF.y);
        GLES20.glUniform1f(m103944c("blurSize"), this.f96930t);
    }

    /* renamed from: l */
    public void m104003l(PointF pointF) {
        this.f96929s = pointF;
    }

    /* renamed from: m */
    public void m104004m(float f11) {
        this.f96930t = f11;
    }
}
