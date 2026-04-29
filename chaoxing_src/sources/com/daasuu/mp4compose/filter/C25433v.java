package com.daasuu.mp4compose.filter;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p696jv.C35222a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.daasuu.mp4compose.filter.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25433v extends C25411i {

    /* renamed from: v */
    public static final String f96938v = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;uniform mediump sampler2D lutTexture; \nuniform lowp sampler2D sTexture; \nvarying vec2 vTextureCoord; \nvec4 lookup(in vec4 textureColor, in sampler2D lookupTable);\nvoid main() {\n   vec4 color = texture2D(sTexture, vTextureCoord);\n   gl_FragColor = lookup(color, lutTexture);\n }\nvec4 lookup(in vec4 textureColor, in sampler2D lookupTable) {\n  textureColor = clamp(textureColor, 0.0, 1.0);\n  mediump float blueColor = textureColor.b * 63.0;\n  \n  mediump vec2 quad1;\n  quad1.y = floor(floor(blueColor) / 8.0);\n  quad1.x = floor(blueColor) - (quad1.y * 8.0);\n  \n  mediump vec2 quad2;\n  quad2.y = floor(ceil(blueColor) / 8.0);\n  quad2.x = ceil(blueColor) - (quad2.y * 8.0);\n  \n  highp vec2 texPos1;\n  texPos1.x = (quad1.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n  texPos1.y = (quad1.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n  \n  highp vec2 texPos2;\n  texPos2.x = (quad2.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n  texPos2.y = (quad2.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n  \n  lowp vec4 newColor1 = texture2D(lookupTable, texPos1);\n  lowp vec4 newColor2 = texture2D(lookupTable, texPos2);\n  \n  lowp vec4 newColor = mix(newColor1, newColor2, fract(blueColor));\n  return newColor;\n}";

    /* renamed from: s */
    public int f96939s;

    /* renamed from: t */
    public final int f96940t;

    /* renamed from: u */
    public Bitmap f96941u;

    public C25433v(Bitmap bitmap) {
        super(C25411i.f96855j, f96938v);
        this.f96940t = -1;
        this.f96941u = bitmap;
        this.f96939s = -1;
    }

    /* renamed from: l */
    private void m104009l() {
        if (this.f96939s == -1) {
            this.f96939s = C35222a.m140154e(this.f96941u, -1, false);
        }
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        int iM103944c = m103944c("lutTexture");
        GLES20.glActiveTexture(33987);
        GLES20.glBindTexture(3553, this.f96939s);
        GLES20.glUniform1i(iM103944c, 3);
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: j */
    public void mo103949j() {
        super.mo103949j();
        m104009l();
    }

    public C25433v(Resources resources, int i11) {
        super(C25411i.f96855j, f96938v);
        this.f96940t = -1;
        this.f96941u = NBSBitmapFactoryInstrumentation.decodeResource(resources, i11);
        this.f96939s = -1;
    }
}
