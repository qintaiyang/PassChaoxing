package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25398b0 extends C25411i {

    /* renamed from: t */
    public static final String f96817t = "precision mediump float; varying vec2 vTextureCoord;\n\nuniform lowp sampler2D sTexture;\nuniform highp float colorLevels;\n\nvoid main()\n{\n   highp vec4 textureColor = texture2D(sTexture, vTextureCoord);\n   \n   gl_FragColor = floor((textureColor * colorLevels) + vec4(0.5)) / colorLevels;\n}";

    /* renamed from: s */
    public int f96818s;

    public C25398b0() {
        super(C25411i.f96855j, f96817t);
        this.f96818s = 10;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c("colorLevels"), this.f96818s);
    }

    /* renamed from: l */
    public void m103916l(int i11) {
        if (i11 < 0) {
            this.f96818s = 0;
        } else if (i11 > 256) {
            this.f96818s = 256;
        } else {
            this.f96818s = i11;
        }
    }
}
