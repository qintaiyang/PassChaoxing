package com.daasuu.mp4compose.filter;

import android.opengl.GLES20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25426p0 extends C25411i {

    /* renamed from: u */
    public static final String f96923u = " uniform lowp sampler2D sTexture;\n varying vec2 vTextureCoord;\n \nuniform lowp float temperature;\nuniform lowp float tint;\n\nconst lowp vec3 warmFilter = vec3(0.93, 0.54, 0.0);\n\nconst mediump mat3 RGBtoYIQ = mat3(0.299, 0.587, 0.114, 0.596, -0.274, -0.322, 0.212, -0.523, 0.311);\nconst mediump mat3 YIQtoRGB = mat3(1.0, 0.956, 0.621, 1.0, -0.272, -0.647, 1.0, -1.105, 1.702);\n\nvoid main()\n{\n\tlowp vec4 source = texture2D(sTexture, vTextureCoord);\n\t\n\tmediump vec3 yiq = RGBtoYIQ * source.rgb; //adjusting tint\n\tyiq.b = clamp(yiq.b + tint*0.5226*0.1, -0.5226, 0.5226);\n\tlowp vec3 rgb = YIQtoRGB * yiq;\n\n\tlowp vec3 processed = vec3(\n\t\t(rgb.r < 0.5 ? (2.0 * rgb.r * warmFilter.r) : (1.0 - 2.0 * (1.0 - rgb.r) * (1.0 - warmFilter.r))), //adjusting temperature\n\t\t(rgb.g < 0.5 ? (2.0 * rgb.g * warmFilter.g) : (1.0 - 2.0 * (1.0 - rgb.g) * (1.0 - warmFilter.g))), \n\t\t(rgb.b < 0.5 ? (2.0 * rgb.b * warmFilter.b) : (1.0 - 2.0 * (1.0 - rgb.b) * (1.0 - warmFilter.b))));\n\n\tgl_FragColor = vec4(mix(rgb, processed, temperature), source.a);\n}";

    /* renamed from: s */
    public float f96924s;

    /* renamed from: t */
    public float f96925t;

    /* renamed from: m */
    public void m104001m(float f11) {
        this.f96925t = (float) (f11 / 100.0d);
    }

    public C25426p0() {
        super(C25411i.f96855j, f96923u);
        this.f96924s = 5000.0f;
        this.f96925t = 0.0f;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        GLES20.glUniform1f(m103944c("temperature"), this.f96924s);
        GLES20.glUniform1f(m103944c("tint"), this.f96925t);
    }

    /* renamed from: l */
    public void m104000l(float f11) {
        double d11;
        double d12 = f11 - 5000.0d;
        if (f11 < 5000.0f) {
            d11 = 4.0E-4d;
        } else {
            d11 = 6.0E-5d;
        }
        this.f96924s = (float) (d12 * d11);
    }
}
