package com.ksyun.media.streamer.filter.imgtex;

import android.opengl.GLES20;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBeautyIllusionFilter extends ImgTexFilter {

    /* renamed from: a */
    private int f107641a;

    /* renamed from: b */
    private final Object f107642b;

    /* renamed from: c */
    private float[] f107643c;

    /* renamed from: d */
    private ImgTexFormat f107644d;

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public boolean isGrindRatioSupported() {
        return true;
    }

    public ImgBeautyIllusionFilter(GLRender gLRender) {
        super(gLRender, "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", 3);
        this.f107642b = new Object();
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysPre() {
        synchronized (this.f107642b) {
            GLES20.glUniform4fv(this.f107641a, 1, this.f107643c, 0);
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onFormatChanged(ImgTexFormat imgTexFormat) {
        this.f107644d = imgTexFormat;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onInitialized() {
        int uniformLocation = getUniformLocation("singleStepOffset");
        this.f107641a = getUniformLocation("params");
        setGrindRatio(this.mGrindRatio);
        ImgTexFormat imgTexFormat = this.f107644d;
        GLES20.glUniform2fv(uniformLocation, 1, FloatBuffer.wrap(new float[]{2.0f / imgTexFormat.width, 2.0f / imgTexFormat.height}));
        GlUtil.checkGlError("glUniform2fv");
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public void setGrindRatio(float f11) {
        super.setGrindRatio(f11);
        synchronized (this.f107642b) {
            try {
                if (f11 < 0.2f) {
                    this.f107643c = new float[]{1.0f, 1.0f, 0.15f, 0.15f};
                } else if (f11 < 0.4f) {
                    this.f107643c = new float[]{0.8f, 0.9f, 0.2f, 0.2f};
                } else if (f11 < 0.6f) {
                    this.f107643c = new float[]{0.6f, 0.8f, 0.25f, 0.25f};
                } else if (f11 < 0.8f) {
                    this.f107643c = new float[]{0.4f, 0.7f, 0.38f, 0.3f};
                } else {
                    this.f107643c = new float[]{0.33f, 0.63f, 0.4f, 0.35f};
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
