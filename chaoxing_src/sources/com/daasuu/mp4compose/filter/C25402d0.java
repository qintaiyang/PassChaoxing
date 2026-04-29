package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25402d0 extends C25411i {

    /* renamed from: t */
    public static final String f96830t = "precision mediump float; varying vec2 vTextureCoord;\n \n uniform lowp sampler2D sTexture;\n uniform lowp float saturation;\n \n const mediump vec3 luminanceWeighting = vec3(0.2125, 0.7154, 0.0721);\n \n void main()\n {\n    lowp vec4 textureColor = texture2D(sTexture, vTextureCoord);\n    lowp float luminance = dot(textureColor.rgb, luminanceWeighting);\n    lowp vec3 greyScaleColor = vec3(luminance);\n    \n    gl_FragColor = vec4(mix(greyScaleColor, textureColor.rgb, saturation), textureColor.w);\n     \n }";

    /* renamed from: s */
    public float f96831s;

    public C25402d0() {
        super(C25411i.f96855j, f96830t);
        this.f96831s = 1.0f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c("saturation"), this.f96831s);
    }

    /* renamed from: l */
    public void m103929l(float f11) {
        this.f96831s = f11;
    }
}
