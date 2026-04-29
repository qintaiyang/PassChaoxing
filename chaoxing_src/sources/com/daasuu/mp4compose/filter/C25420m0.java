package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25420m0 extends C25411i {

    /* renamed from: t */
    public static final String f96906t = "precision mediump float; varying vec2 vTextureCoord;\n\n uniform lowp sampler2D sTexture;\n uniform lowp float vibrance;\n\nvoid main() {\n    lowp vec4 color = texture2D(sTexture, vTextureCoord);\n    lowp float average = (color.r + color.g + color.b) / 3.0;\n    lowp float mx = max(color.r, max(color.g, color.b));\n    lowp float amt = (mx - average) * (-vibrance * 3.0);\n    color.rgb = mix(color.rgb, vec3(mx), amt);\n    gl_FragColor = color;\n}";

    /* renamed from: s */
    public float f96907s;

    public C25420m0() {
        super(C25411i.f96855j, f96906t);
        this.f96907s = 0.0f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c("vibrance"), this.f96907s);
    }

    /* renamed from: l */
    public void m103988l(float f11) {
        this.f96907s = f11;
    }
}
