package com.ksyun.media.streamer.filter.imgtex;

import android.opengl.GLES20;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.util.gles.GLRender;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBeautyGrindSimpleFilter extends ImgTexFilter {

    /* renamed from: a */
    private int f107634a;

    /* renamed from: b */
    private int f107635b;

    /* renamed from: c */
    private int f107636c;

    /* renamed from: d */
    private final Object f107637d;

    /* renamed from: e */
    private float[] f107638e;

    /* renamed from: f */
    private float f107639f;

    /* renamed from: g */
    private ImgTexFormat f107640g;

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public boolean isGrindRatioSupported() {
        return true;
    }

    public ImgBeautyGrindSimpleFilter(GLRender gLRender) {
        super(gLRender, "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", 11);
        this.f107637d = new Object();
        this.f107639f = 1.0f;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysPre() {
        synchronized (this.f107637d) {
            GLES20.glUniform4fv(this.f107635b, 1, this.f107638e, 0);
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onInitialized() {
        this.f107634a = getUniformLocation("singleStepOffset");
        this.f107635b = getUniformLocation("params");
        int uniformLocation = getUniformLocation("scaleLumance");
        this.f107636c = uniformLocation;
        GLES20.glUniform1f(uniformLocation, this.f107639f);
        int i11 = this.f107634a;
        ImgTexFormat imgTexFormat = this.f107640g;
        GLES20.glUniform2f(i11, 2.0f / imgTexFormat.width, 2.0f / imgTexFormat.height);
        setGrindRatio(this.mGrindRatio);
    }

    public void setScaleLumance(float f11) {
        this.f107639f = f11;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onFormatChanged(ImgTexFormat imgTexFormat) {
        super.onFormatChanged(imgTexFormat);
        this.f107640g = imgTexFormat;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public void setGrindRatio(float f11) {
        super.setGrindRatio(f11);
        synchronized (this.f107637d) {
            try {
                if (f11 < 0.2f) {
                    this.f107638e = new float[]{1.0f, 1.0f, 0.15f, 0.15f};
                } else if (f11 < 0.4f) {
                    this.f107638e = new float[]{0.8f, 0.9f, 0.2f, 0.2f};
                } else if (f11 < 0.6f) {
                    this.f107638e = new float[]{0.6f, 0.8f, 0.25f, 0.25f};
                } else if (f11 < 0.8f) {
                    this.f107638e = new float[]{0.4f, 0.7f, 0.38f, 0.3f};
                } else {
                    this.f107638e = new float[]{0.33f, 0.63f, 0.4f, 0.35f};
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
