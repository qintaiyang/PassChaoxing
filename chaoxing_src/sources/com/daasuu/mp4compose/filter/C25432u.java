package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;
import com.iflytek.cloud.util.AudioDetector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25432u extends C25411i {

    /* renamed from: t */
    public static final String f96936t = "precision mediump float;varying highp vec2 vTextureCoord;\n\nuniform lowp sampler2D sTexture;\nuniform highp float threshold;\n\nconst highp vec3 W = vec3(0.2125, 0.7154, 0.0721);\n\nvoid main()\n{\n    highp vec4 textureColor = texture2D(sTexture, vTextureCoord);\n    highp float luminance = dot(textureColor.rgb, W);\n    highp float thresholdResult = step(threshold, luminance);\n    \n    gl_FragColor = vec4(vec3(thresholdResult), textureColor.w);\n}";

    /* renamed from: s */
    public float f96937s;

    public C25432u() {
        super(C25411i.f96855j, f96936t);
        this.f96937s = 0.5f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c(AudioDetector.THRESHOLD), this.f96937s);
    }

    /* renamed from: l */
    public void m104008l(float f11) {
        this.f96937s = f11;
    }
}
