package com.daasuu.mp4compose.filter;

import android.graphics.PointF;
import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25412i0 extends C25411i {

    /* renamed from: v */
    public static final String f96872v = "precision mediump float; varying vec2 vTextureCoord;\n\n uniform lowp sampler2D sTexture;\n\nuniform highp vec2 center;\nuniform highp float radius;\nuniform highp float angle;\n\nvoid main()\n{\nhighp vec2 textureCoordinateToUse = vTextureCoord;\nhighp float dist = distance(center, vTextureCoord);\nif (dist < radius)\n{\ntextureCoordinateToUse -= center;\nhighp float percent = (radius - dist) / radius;\nhighp float theta = percent * percent * angle * 8.0;\nhighp float s = sin(theta);\nhighp float c = cos(theta);\ntextureCoordinateToUse = vec2(dot(textureCoordinateToUse, vec2(c, -s)), dot(textureCoordinateToUse, vec2(s, c)));\ntextureCoordinateToUse += center;\n}\n\ngl_FragColor = texture2D(sTexture, textureCoordinateToUse );\n\n}\n";

    /* renamed from: s */
    public float f96873s;

    /* renamed from: t */
    public float f96874t;

    /* renamed from: u */
    public PointF f96875u;

    public C25412i0() {
        super(C25411i.f96855j, f96872v);
        this.f96873s = 1.0f;
        this.f96874t = 0.5f;
        this.f96875u = new PointF(0.5f, 0.5f);
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        int iM103944c = m103944c("center");
        PointF pointF = this.f96875u;
        GLES20.glUniform2f(iM103944c, pointF.x, pointF.y);
        GLES20.glUniform1f(m103944c("radius"), this.f96874t);
        GLES20.glUniform1f(m103944c("angle"), this.f96873s);
    }

    /* renamed from: l */
    public void m103951l(float f11) {
        this.f96873s = f11;
    }

    /* renamed from: m */
    public void m103952m(PointF pointF) {
        this.f96875u = pointF;
    }

    /* renamed from: n */
    public void m103953n(float f11) {
        this.f96874t = f11;
    }
}
