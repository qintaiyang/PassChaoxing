package com.ksyun.media.streamer.filter.imgtex;

import android.opengl.GLES20;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBeautyDenoiseFilter extends ImgTexFilter {

    /* renamed from: a */
    private ImgTexFormat f107612a;

    public ImgBeautyDenoiseFilter(GLRender gLRender) {
        super(gLRender, "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", 1);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onFormatChanged(ImgTexFormat imgTexFormat) {
        this.f107612a = imgTexFormat;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onInitialized() {
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.mProgramId, "textureWidth");
        GlUtil.checkLocation(iGlGetUniformLocation, "textureWidth");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.mProgramId, "textureHigh");
        GlUtil.checkLocation(iGlGetUniformLocation2, "textureHigh");
        GLES20.glUniform1f(iGlGetUniformLocation, this.f107612a.width);
        GlUtil.checkGlError("glUniform1f");
        GLES20.glUniform1f(iGlGetUniformLocation2, this.f107612a.height);
        GlUtil.checkGlError("glUniform1f");
    }
}
