package com.ksyun.media.streamer.filter.imgtex;

import android.graphics.RectF;
import android.opengl.GLES20;
import android.util.Log;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.util.gles.GLProgramLoadException;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;
import com.ksyun.media.streamer.util.gles.TexTransformUtil;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgTexMixer extends ImgTexFilterBase {
    public static final int SCALING_MODE_BEST_FIT = 1;
    public static final int SCALING_MODE_CENTER_CROP = 2;
    public static final int SCALING_MODE_CROP = 3;
    public static final int SCALING_MODE_FULL_FILL = 0;

    /* renamed from: a */
    private static final String f107793a = "ImgTexMixer";

    /* renamed from: b */
    private static final String f107794b = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform  float alpha;\nvoid main() {\n vec4 tc = texture2D(sTexture, vTextureCoord); tc = tc * alpha; gl_FragColor = tc;\n}\n";

    /* renamed from: c */
    private static final int f107795c = 8;

    /* renamed from: d */
    private int f107796d;

    /* renamed from: e */
    private int f107797e;

    /* renamed from: f */
    private ImgTexFormat[] f107798f;

    /* renamed from: g */
    private RectF[] f107799g;

    /* renamed from: h */
    private RectF[] f107800h;

    /* renamed from: i */
    private RectF[] f107801i;

    /* renamed from: j */
    private float[] f107802j;

    /* renamed from: k */
    private int[] f107803k;

    /* renamed from: l */
    private boolean[] f107804l;

    /* renamed from: m */
    private ImgTexFormat f107805m;
    protected String mFragmentShader;
    protected String mFragmentShaderOES;
    protected int mProgram;
    protected int mProgramOES;
    protected String mVertexShader;

    /* renamed from: n */
    private FloatBuffer[] f107806n;

    /* renamed from: o */
    private FloatBuffer[] f107807o;

    /* renamed from: a */
    private void m114309a(ImgTexFrame imgTexFrame, FloatBuffer floatBuffer, FloatBuffer floatBuffer2, float f11) {
        int i11;
        int i12;
        float[] fArr = imgTexFrame.texMatrix;
        int i13 = imgTexFrame.textureId;
        if (i13 == -1) {
            return;
        }
        if (!this.mInited) {
            this.mProgram = 0;
            this.mProgramOES = 0;
            this.mInited = true;
        }
        if (imgTexFrame.format.colorFormat == 3) {
            if (this.mProgramOES == 0) {
                int iCreateProgram = GlUtil.createProgram(this.mVertexShader, this.mFragmentShaderOES);
                this.mProgramOES = iCreateProgram;
                if (iCreateProgram == 0) {
                    Log.e(f107793a, "Created program " + this.mProgramOES + " failed");
                    throw new RuntimeException("Unable to create program");
                }
            }
            i11 = this.mProgramOES;
            i12 = 36197;
        } else {
            if (this.mProgram == 0) {
                int iCreateProgram2 = GlUtil.createProgram(this.mVertexShader, this.mFragmentShader);
                this.mProgram = iCreateProgram2;
                if (iCreateProgram2 == 0) {
                    Log.e(f107793a, "Created program " + this.mProgram + " failed");
                    throw new GLProgramLoadException("Unable to create program");
                }
            }
            i11 = this.mProgram;
            i12 = 3553;
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i11, "aPosition");
        GlUtil.checkLocation(iGlGetAttribLocation, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(i11, "aTextureCoord");
        GlUtil.checkLocation(iGlGetAttribLocation2, "aTextureCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(i11, "uTexMatrix");
        GlUtil.checkLocation(iGlGetUniformLocation, "uTexMatrix");
        GlUtil.checkGlError("draw start");
        GLES20.glUseProgram(i11);
        GlUtil.checkGlError("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(i12, i13);
        GLES20.glUniformMatrix4fv(iGlGetUniformLocation, 1, false, fArr, 0);
        GlUtil.checkGlError("glUniformMatrix4fv");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 8, (Buffer) floatBuffer2);
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 8, (Buffer) floatBuffer);
        GlUtil.checkGlError("glVertexAttribPointer");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(i11, "alpha");
        GlUtil.checkLocation(iGlGetUniformLocation2, "alpha");
        GLES20.glUniform1f(iGlGetUniformLocation2, f11);
        GLES20.glDrawArrays(5, 0, 4);
        GlUtil.checkGlError("glDrawArrays");
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glBindTexture(i12, 0);
        GLES20.glUseProgram(0);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onDraw(ImgTexFrame[] imgTexFrameArr) {
        GLES20.glBlendFunc(1, 771);
        for (int i11 = 0; i11 < imgTexFrameArr.length; i11++) {
            ImgTexFrame imgTexFrame = imgTexFrameArr[i11];
            if (imgTexFrame != null) {
                m114309a(imgTexFrame, this.f107806n[i11], this.f107807o[i11], this.f107802j[i11]);
            }
        }
        GLES20.glBlendFunc(770, 771);
    }

    public void setRectForCrop(int i11, RectF rectF) {
        if (i11 < getSinkPinNum()) {
            this.f107801i[i11].set(rectF);
            m114308a(i11);
        }
    }

    public void setRenderRect(int i11, RectF rectF, float f11) {
        if (i11 < getSinkPinNum()) {
            this.f107799g[i11].set(rectF);
            this.f107800h[i11].set(rectF);
            this.f107802j[i11] = f11;
            m114308a(i11);
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public int getSinkPinNum() {
        return 8;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public ImgTexFormat getSrcPinFormat() {
        if (this.f107805m == null) {
            Log.w(f107793a, "you must call setTargetSize");
        }
        return this.f107805m;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onFormatChanged(int i11, ImgTexFormat imgTexFormat) {
        this.f107798f[i11] = imgTexFormat;
        m114308a(i11);
    }

    public void setMirror(int i11, boolean z11) {
        boolean[] zArr = this.f107804l;
        if (i11 < zArr.length) {
            zArr[i11] = z11;
            m114308a(i11);
        }
    }

    public void setTargetSize(int i11, int i12) {
        this.f107796d = i11;
        this.f107797e = i12;
        this.f107805m = new ImgTexFormat(1, i11, i12);
        for (int i13 = 0; i13 < getSinkPinNum(); i13++) {
            m114308a(i13);
        }
    }

    public ImgTexMixer(GLRender gLRender) {
        super(gLRender);
        this.mVertexShader = "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        this.mFragmentShader = "uniform sampler2D sTexture;\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform  float alpha;\nvoid main() {\n vec4 tc = texture2D(sTexture, vTextureCoord); tc = tc * alpha; gl_FragColor = tc;\n}\n";
        this.mFragmentShaderOES = "#extension GL_OES_EGL_image_external : require\nuniform samplerExternalOES sTexture;\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform  float alpha;\nvoid main() {\n vec4 tc = texture2D(sTexture, vTextureCoord); tc = tc * alpha; gl_FragColor = tc;\n}\n";
        this.f107798f = new ImgTexFormat[getSinkPinNum()];
        this.f107799g = new RectF[getSinkPinNum()];
        this.f107800h = new RectF[getSinkPinNum()];
        this.f107802j = new float[getSinkPinNum()];
        this.f107803k = new int[getSinkPinNum()];
        this.f107804l = new boolean[getSinkPinNum()];
        this.f107806n = new FloatBuffer[getSinkPinNum()];
        this.f107807o = new FloatBuffer[getSinkPinNum()];
        this.f107801i = new RectF[getSinkPinNum()];
        for (int i11 = 0; i11 < getSinkPinNum(); i11++) {
            this.f107799g[i11] = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
            this.f107800h[i11] = new RectF(this.f107799g[i11]);
            this.f107801i[i11] = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
            this.f107802j[i11] = 1.0f;
            this.f107803k[i11] = 0;
            this.f107806n[i11] = TexTransformUtil.getTexCoordsBuf();
            this.f107807o[i11] = TexTransformUtil.getVertexCoordsBuf();
        }
    }

    public RectF getRectForCrop(int i11) {
        if (i11 < getSinkPinNum()) {
            return this.f107801i[i11];
        }
        return null;
    }

    public RectF getRenderRect(int i11) {
        if (i11 < getSinkPinNum()) {
            return this.f107799g[i11];
        }
        return null;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onRelease() {
        super.onRelease();
        int i11 = this.mProgram;
        if (i11 != 0) {
            GLES20.glDeleteProgram(i11);
            this.mProgram = 0;
        }
        int i12 = this.mProgramOES;
        if (i12 != 0) {
            GLES20.glDeleteProgram(i12);
            this.mProgramOES = 0;
        }
    }

    public void setScalingMode(int i11, int i12) {
        if (i11 < getSinkPinNum()) {
            this.f107803k[i11] = i12;
            m114308a(i11);
        }
    }

    public void setRectForCrop(int i11, float f11, float f12, float f13, float f14) {
        if (i11 < getSinkPinNum()) {
            this.f107801i[i11].set(f11, f12, f13 + f11, f14 + f12);
            m114308a(i11);
        }
    }

    public void setRenderRect(int i11, float f11, float f12, float f13, float f14, float f15) {
        if (i11 < getSinkPinNum()) {
            this.f107799g[i11].set(f11, f12, f13 + f11, f14 + f12);
            this.f107800h[i11].set(this.f107799g[i11]);
            this.f107802j[i11] = f15;
            m114308a(i11);
        }
    }

    /* renamed from: a */
    private void m114308a(int i11) {
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        if (this.f107796d == 0 || this.f107797e == 0) {
            return;
        }
        ImgTexFormat imgTexFormat = this.f107798f[i11];
        if (imgTexFormat != null && imgTexFormat.width > 0 && imgTexFormat.height > 0) {
            if (this.f107799g[i11].width() == 0.0f) {
                this.f107800h[i11].right = this.f107799g[i11].right + ((((this.f107799g[i11].height() * imgTexFormat.width) / imgTexFormat.height) * this.f107797e) / this.f107796d);
            } else if (this.f107799g[i11].height() == 0.0f) {
                this.f107800h[i11].bottom = this.f107799g[i11].bottom + ((((this.f107799g[i11].width() * imgTexFormat.height) / imgTexFormat.width) * this.f107796d) / this.f107797e);
            }
        }
        RectF rectF = this.f107800h[i11];
        if (imgTexFormat == null || imgTexFormat.width == 0 || imgTexFormat.height == 0 || rectF == null || rectF.width() == 0.0f || rectF.height() == 0.0f) {
            return;
        }
        float f17 = imgTexFormat.width / imgTexFormat.height;
        float fWidth = (this.f107796d * rectF.width()) / (this.f107797e * rectF.height());
        if (this.f107803k[i11] == 1) {
            if (f17 > fWidth) {
                f16 = (1.0f - (fWidth / f17)) / 2.0f;
                f15 = 0.0f;
            } else {
                f15 = (1.0f - (f17 / fWidth)) / 2.0f;
                f16 = 0.0f;
            }
            Log.d(f107793a, "sar=" + f17 + " dar=" + fWidth + " cropX=" + f15 + " cropY=" + f16);
            RectF rectF2 = new RectF(rectF.left + f15, rectF.top + f16, rectF.right - f15, rectF.bottom - f16);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("rectF=");
            sb2.append(rectF2);
            Log.d(f107793a, sb2.toString());
            rectF = rectF2;
        }
        this.f107807o[i11] = m114307a(rectF);
        int i12 = this.f107803k[i11];
        if (i12 == 2) {
            if (f17 > fWidth) {
                f11 = (1.0f - (fWidth / f17)) / 2.0f;
                f13 = f11;
                f12 = 0.0f;
                f14 = 0.0f;
            } else {
                f12 = (1.0f - (f17 / fWidth)) / 2.0f;
                f14 = f12;
                f11 = 0.0f;
                f13 = 0.0f;
            }
        } else if (i12 != 3) {
            f11 = 0.0f;
            f12 = 0.0f;
            f13 = 0.0f;
            f14 = 0.0f;
        } else if (f17 > fWidth) {
            float f18 = 1.0f - (fWidth / f17);
            float f19 = this.f107801i[i11].left;
            f11 = f19;
            f13 = f18 - f19;
            f12 = 0.0f;
            f14 = 0.0f;
        } else {
            float f21 = 1.0f - (f17 / fWidth);
            float f22 = this.f107801i[i11].top;
            f12 = f22;
            f14 = f21 - f22;
            f11 = 0.0f;
            f13 = 0.0f;
        }
        this.f107806n[i11] = TexTransformUtil.getTexCoordsBuf(f11, f12, f13, f14, 0, this.f107804l[i11], false);
    }

    /* renamed from: a */
    private FloatBuffer m114307a(RectF rectF) {
        float f11 = rectF.left;
        float f12 = rectF.bottom;
        float f13 = rectF.right;
        float f14 = rectF.top;
        return GlUtil.createFloatBuffer(new float[]{(f11 * 2.0f) - 1.0f, 1.0f - (f12 * 2.0f), (f13 * 2.0f) - 1.0f, 1.0f - (f12 * 2.0f), (f11 * 2.0f) - 1.0f, 1.0f - (f14 * 2.0f), (f13 * 2.0f) - 1.0f, 1.0f - (f14 * 2.0f)});
    }
}
