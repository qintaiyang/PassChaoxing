package com.ksyun.media.streamer.filter.imgtex;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.ConditionVariable;
import android.util.Log;
import android.view.TextureView;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;
import com.ksyun.media.streamer.util.gles.TexTransformUtil;
import java.nio.Buffer;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgTexPreview {

    /* renamed from: a */
    private static final String f107808a = "ImgTexPreview";

    /* renamed from: d */
    private int f107811d;

    /* renamed from: e */
    private ImgTexFrame f107812e;

    /* renamed from: g */
    private ImgTexFrame f107814g;

    /* renamed from: f */
    private ConditionVariable f107813f = new ConditionVariable();

    /* renamed from: h */
    private boolean f107815h = false;

    /* renamed from: i */
    private GLRender.OnReadyListener f107816i = new GLRender.OnReadyListener() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgTexPreview.1
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReadyListener
        public void onReady() {
            Log.d(ImgTexPreview.f107808a, "onReady");
            ImgTexPreview.this.f107811d = 0;
            if (!ImgTexPreview.this.f107815h || ImgTexPreview.this.f107814g == null) {
                return;
            }
            ImgTexPreview.this.f107810c.requestRender();
        }
    };

    /* renamed from: j */
    private GLRender.OnSizeChangedListener f107817j = new GLRender.OnSizeChangedListener() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgTexPreview.2
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnSizeChangedListener
        public void onSizeChanged(int i11, int i12) {
            Log.d(ImgTexPreview.f107808a, "onSizeChanged " + i11 + "x" + i12);
        }
    };

    /* renamed from: k */
    private GLRender.OnDrawFrameListener f107818k = new GLRender.OnDrawFrameListener() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgTexPreview.3
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnDrawFrameListener
        public void onDrawFrame() {
            if (ImgTexPreview.this.f107812e != null) {
                GLES20.glClear(16384);
                ImgTexPreview imgTexPreview = ImgTexPreview.this;
                imgTexPreview.m114312a(imgTexPreview.f107812e);
                GLES20.glFinish();
                ImgTexPreview.this.f107812e = null;
                ImgTexPreview.this.f107813f.open();
            }
            if (!ImgTexPreview.this.f107815h || ImgTexPreview.this.f107814g == null) {
                return;
            }
            GLES20.glClear(16384);
            ImgTexPreview imgTexPreview2 = ImgTexPreview.this;
            imgTexPreview2.m114312a(imgTexPreview2.f107814g);
            GLES20.glFinish();
        }
    };

    /* renamed from: l */
    private GLRender.OnReleasedListener f107819l = new GLRender.OnReleasedListener() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgTexPreview.4
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReleasedListener
        public void onReleased() {
            ImgTexPreview.this.f107813f.open();
        }
    };

    /* renamed from: b */
    private SinkPin<ImgTexFrame> f107809b = new C28390a();

    /* renamed from: c */
    private GLRender f107810c = new GLRender();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.filter.imgtex.ImgTexPreview$a */
    public class C28390a extends SinkPin<ImgTexFrame> {
        private C28390a() {
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public synchronized void onDisconnect(boolean z11) {
            super.onDisconnect(z11);
            if (z11) {
                ImgTexPreview.this.release();
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onFrameAvailable(ImgTexFrame imgTexFrame) {
            if (ImgTexPreview.this.f107810c != null) {
                ImgTexPreview.this.f107812e = imgTexFrame;
                ImgTexPreview.this.f107813f.close();
                if (ImgTexPreview.this.f107810c.getState() == 1) {
                    GLES20.glFinish();
                    ImgTexPreview.this.f107810c.requestRender();
                    ImgTexPreview.this.f107813f.block();
                    ImgTexPreview.this.f107814g = imgTexFrame;
                }
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
        }
    }

    public void setDisplayPreview(GLSurfaceView gLSurfaceView) {
        if (gLSurfaceView == null) {
            this.f107810c.release();
        } else {
            this.f107810c.init(gLSurfaceView);
        }
    }

    public Object getDisplayPreview() {
        return this.f107810c.getCurrentView();
    }

    public GLRender getGLRender() {
        return this.f107810c;
    }

    public SinkPin<ImgTexFrame> getSinkPin() {
        return this.f107809b;
    }

    public void onPause() {
        this.f107810c.onPause();
    }

    public void onResume() {
        this.f107810c.onResume();
    }

    public void release() {
        this.f107810c.release();
    }

    public void setEGL10Context(EGLContext eGLContext) {
        this.f107810c.setInitEGL10Context(eGLContext);
        this.f107810c.addListener(this.f107816i);
        this.f107810c.addListener(this.f107817j);
        this.f107810c.addListener(this.f107818k);
        this.f107810c.addListener(this.f107819l);
    }

    public void setKeepFrameOnResume(boolean z11) {
        this.f107815h = z11;
    }

    public void setDisplayPreview(TextureView textureView) {
        if (textureView == null) {
            this.f107810c.release();
        } else {
            this.f107810c.init(textureView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114312a(ImgTexFrame imgTexFrame) {
        String str;
        ImgTexFormat imgTexFormat = imgTexFrame.format;
        int i11 = imgTexFrame.textureId;
        float[] fArr = imgTexFrame.texMatrix;
        int i12 = imgTexFormat.colorFormat;
        int i13 = i12 == 3 ? 36197 : 3553;
        if (this.f107811d == 0) {
            if (i12 == 3) {
                str = "#extension GL_OES_EGL_image_external : require\nuniform samplerExternalOES sTexture;\nprecision mediump float;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
            } else {
                str = "uniform sampler2D sTexture;\nprecision mediump float;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
            }
            int iCreateProgram = GlUtil.createProgram("uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", str);
            this.f107811d = iCreateProgram;
            if (iCreateProgram == 0) {
                Log.e(f107808a, "Created program " + this.f107811d + " failed");
                throw new RuntimeException("Unable to create program");
            }
        }
        GLES20.glBlendFunc(1, 771);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f107811d, "aPosition");
        GlUtil.checkLocation(iGlGetAttribLocation, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f107811d, "aTextureCoord");
        GlUtil.checkLocation(iGlGetAttribLocation2, "aTextureCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f107811d, "uTexMatrix");
        GlUtil.checkLocation(iGlGetUniformLocation, "uTexMatrix");
        GlUtil.checkGlError("draw start");
        GLES20.glUseProgram(this.f107811d);
        GlUtil.checkGlError("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(i13, i11);
        GLES20.glUniformMatrix4fv(iGlGetUniformLocation, 1, false, fArr, 0);
        GlUtil.checkGlError("glUniformMatrix4fv");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 8, (Buffer) TexTransformUtil.getVertexCoordsBuf());
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 8, (Buffer) TexTransformUtil.getTexCoordsBuf());
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glDrawArrays(5, 0, 4);
        GlUtil.checkGlError("glDrawArrays");
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glBindTexture(i13, 0);
        GLES20.glUseProgram(0);
        GLES20.glBlendFunc(770, 771);
    }
}
