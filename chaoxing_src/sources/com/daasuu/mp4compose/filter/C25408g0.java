package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;
import com.iflytek.cloud.util.AudioDetector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25408g0 extends C25411i {

    /* renamed from: t */
    public static final String f96844t = "precision mediump float; varying vec2 vTextureCoord;\n\n uniform lowp sampler2D sTexture;\n uniform highp float threshold;\n\n const highp vec3 W = vec3(0.2125, 0.7154, 0.0721);\n\nvoid main()\n{\n    highp vec4 textureColor = texture2D(sTexture, vTextureCoord);\n    highp float luminance = dot(textureColor.rgb, W);\n    highp float thresholdResult = step(luminance, threshold);\n    highp vec3 finalColor = abs(thresholdResult - textureColor.rgb);\n    \n    gl_FragColor = vec4(finalColor, textureColor.w);\n}";

    /* renamed from: s */
    public float f96845s;

    public C25408g0() {
        super(C25411i.f96855j, f96844t);
        this.f96845s = 0.5f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c(AudioDetector.THRESHOLD), this.f96845s);
    }

    /* renamed from: l */
    public void m103935l(float f11) {
        this.f96845s = f11;
    }
}
