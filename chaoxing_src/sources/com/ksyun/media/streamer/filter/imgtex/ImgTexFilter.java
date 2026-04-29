package com.ksyun.media.streamer.filter.imgtex;

import android.graphics.RectF;
import android.opengl.GLES20;
import android.util.Log;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.util.CredtpWrapper;
import com.ksyun.media.streamer.util.gles.GLProgramLoadException;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;
import com.ksyun.media.streamer.util.gles.TexTransformUtil;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgTexFilter extends ImgTexFilterBase {
    public static final String BASE_FRAGMENT_SHADER_BODY = "precision mediump float;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
    public static final String BASE_VERTEX_SHADER = "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";

    /* renamed from: a */
    private static final String f107755a = "ImgTexFilter";

    /* renamed from: b */
    private ImgTexFormat f107756b;

    /* renamed from: c */
    private FloatBuffer f107757c;

    /* renamed from: d */
    private FloatBuffer f107758d;
    protected RectF mEffectRect;
    protected String mFragmentShader;
    protected String mFragmentShaderBody;
    protected boolean mMirror;
    protected int mProgramId;
    protected int mTextureTarget;
    protected String mVertexShader;
    protected int maPositionLoc;
    protected int maTextureCoordLoc;
    protected int muTexMatrixLoc;

    public ImgTexFilter(GLRender gLRender) {
        super(gLRender);
        this.mTextureTarget = 3553;
        init("uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", "precision mediump float;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public SinkPin<ImgTexFrame> getSinkPin() {
        return getSinkPin(0);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public int getSinkPinNum() {
        return 1;
    }

    public void onFormatChanged(ImgTexFormat imgTexFormat) {
    }

    /* renamed from: a */
    private FloatBuffer m114287a(RectF rectF) {
        return TexTransformUtil.getTexCoordsBuf(rectF.left, rectF.top, 1.0f - rectF.right, 1.0f - rectF.bottom, 0, this.mMirror, false);
    }

    /* renamed from: b */
    private FloatBuffer m114288b(RectF rectF) {
        if (this.mMirror) {
            float f11 = rectF.right;
            float f12 = rectF.bottom;
            float f13 = rectF.left;
            float f14 = rectF.top;
            return GlUtil.createFloatBuffer(new float[]{(f11 * 2.0f) - 1.0f, 1.0f - (f12 * 2.0f), (f13 * 2.0f) - 1.0f, 1.0f - (f12 * 2.0f), (f11 * 2.0f) - 1.0f, 1.0f - (f14 * 2.0f), (f13 * 2.0f) - 1.0f, 1.0f - (f14 * 2.0f)});
        }
        float f15 = rectF.left;
        float f16 = rectF.bottom;
        float f17 = rectF.right;
        float f18 = rectF.top;
        return GlUtil.createFloatBuffer(new float[]{(f15 * 2.0f) - 1.0f, 1.0f - (f16 * 2.0f), (f17 * 2.0f) - 1.0f, 1.0f - (f16 * 2.0f), (f15 * 2.0f) - 1.0f, 1.0f - (f18 * 2.0f), (f17 * 2.0f) - 1.0f, 1.0f - (f18 * 2.0f)});
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public ImgTexFormat getSrcPinFormat() {
        return this.f107756b;
    }

    public FloatBuffer getTexCoords() {
        if (this.f107757c == null) {
            m114287a(this.mEffectRect);
        }
        return this.f107757c;
    }

    public int getUniformLocation(String str) {
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.mProgramId, str);
        GlUtil.checkLocation(iGlGetUniformLocation, str);
        return iGlGetUniformLocation;
    }

    public FloatBuffer getVertexCoords() {
        if (this.f107758d == null) {
            this.f107758d = m114288b(this.mEffectRect);
        }
        return this.f107758d;
    }

    public void init(String str, String str2) {
        this.mVertexShader = str;
        this.mFragmentShaderBody = str2;
        RectF rectF = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
        this.mEffectRect = rectF;
        this.f107757c = m114287a(rectF);
        this.f107758d = m114288b(this.mEffectRect);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onDraw(ImgTexFrame[] imgTexFrameArr) {
        ImgTexFrame imgTexFrame = imgTexFrameArr[this.mMainSinkPinIndex];
        int i11 = imgTexFrame.textureId;
        float[] fArr = imgTexFrame.texMatrix;
        if (i11 == -1) {
            return;
        }
        GlUtil.checkGlError("draw start");
        if (this.mInited) {
            GLES20.glUseProgram(this.mProgramId);
            GlUtil.checkGlError("glUseProgram");
        } else {
            int iCreateProgram = GlUtil.createProgram(this.mVertexShader, this.mFragmentShader);
            this.mProgramId = iCreateProgram;
            if (iCreateProgram == 0) {
                Log.e(f107755a, "Created program " + this.mProgramId + " failed");
                throw new GLProgramLoadException("Unable to create program");
            }
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(iCreateProgram, "aPosition");
            this.maPositionLoc = iGlGetAttribLocation;
            GlUtil.checkLocation(iGlGetAttribLocation, "aPosition");
            int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.mProgramId, "aTextureCoord");
            this.maTextureCoordLoc = iGlGetAttribLocation2;
            GlUtil.checkLocation(iGlGetAttribLocation2, "aTextureCoord");
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.mProgramId, "uTexMatrix");
            this.muTexMatrixLoc = iGlGetUniformLocation;
            GlUtil.checkLocation(iGlGetUniformLocation, "uTexMatrix");
            GLES20.glUseProgram(this.mProgramId);
            GlUtil.checkGlError("glUseProgram");
            onInitialized();
            GlUtil.checkGlError("onInitialized " + this);
            this.mInited = true;
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.mTextureTarget, i11);
        GlUtil.checkGlError("glBindTexture");
        GLES20.glUniformMatrix4fv(this.muTexMatrixLoc, 1, false, fArr, 0);
        GlUtil.checkGlError("glUniformMatrix4fv");
        GLES20.glEnableVertexAttribArray(this.maPositionLoc);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.maPositionLoc, 2, 5126, false, 8, (Buffer) getVertexCoords());
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(this.maTextureCoordLoc);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.maTextureCoordLoc, 2, 5126, false, 8, (Buffer) getTexCoords());
        GlUtil.checkGlError("glVertexAttribPointer");
        onDrawArraysPre();
        GLES20.glDrawArrays(5, 0, 4);
        GlUtil.checkGlError("glDrawArrays");
        GLES20.glDisableVertexAttribArray(this.maPositionLoc);
        GLES20.glDisableVertexAttribArray(this.maTextureCoordLoc);
        onDrawArraysAfter();
        GLES20.glBindTexture(this.mTextureTarget, 0);
        GLES20.glUseProgram(0);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onFormatChanged(int i11, ImgTexFormat imgTexFormat) {
        int i12;
        if (i11 == this.mMainSinkPinIndex) {
            if (imgTexFormat.colorFormat == 3) {
                this.mFragmentShader = GlUtil.FRAGMENT_SHADER_OES_HEADER + this.mFragmentShaderBody;
                i12 = 36197;
            } else {
                this.mFragmentShader = GlUtil.FRAGMENT_SHADER_HEADER + this.mFragmentShaderBody;
                i12 = 3553;
            }
            if (this.mInited && i12 != this.mTextureTarget) {
                int i13 = this.mProgramId;
                if (i13 != 0) {
                    GLES20.glDeleteProgram(i13);
                    this.mProgramId = 0;
                }
                this.mInited = false;
            }
            this.mTextureTarget = i12;
            this.f107756b = new ImgTexFormat(1, imgTexFormat.width, imgTexFormat.height);
            onFormatChanged(imgTexFormat);
        }
    }

    public void setEffectRect(float f11, float f12, float f13, float f14) {
        this.mEffectRect.set(f11, f12, f13 + f11, f14 + f12);
        this.f107757c = m114287a(this.mEffectRect);
        this.f107758d = m114288b(this.mEffectRect);
    }

    public void setMirror(boolean z11) {
        this.mMirror = z11;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onRelease() {
        super.onRelease();
        int i11 = this.mProgramId;
        if (i11 != 0) {
            GLES20.glDeleteProgram(i11);
            this.mProgramId = 0;
        }
    }

    public ImgTexFilter(GLRender gLRender, String str, int i11) {
        super(gLRender);
        this.mTextureTarget = 3553;
        init(str, CredtpWrapper.m114499a().m114501a(i11));
    }

    public ImgTexFilter(GLRender gLRender, String str, String str2) {
        super(gLRender);
        this.mTextureTarget = 3553;
        init(str, str2);
    }

    public void onDrawArraysAfter() {
    }

    public void onDrawArraysPre() {
    }

    public void onInitialized() {
    }
}
