package com.ksyun.media.streamer.encoder;

import android.annotation.TargetApi;
import android.media.Image;
import android.media.ImageReader;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.util.Log;
import android.view.Surface;
import com.ksyun.media.streamer.encoder.AVEncoderWrapper;
import com.ksyun.media.streamer.framework.ImgPacket;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.VideoCodecFormat;
import com.ksyun.media.streamer.util.gles.C28446d;
import com.ksyun.media.streamer.util.gles.C28448f;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;
import com.ksyun.media.streamer.util.gles.TexTransformUtil;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(19)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVCodecSurfaceEncoder extends Encoder<ImgTexFrame, ImgPacket> implements AVEncoderWrapper.InterfaceC28350a {

    /* renamed from: k */
    private static final String f107292k = "AVCodecSurfaceEncoder";

    /* renamed from: l */
    private static final boolean f107293l = false;

    /* renamed from: m */
    private GLRender f107294m;

    /* renamed from: n */
    private boolean f107295n;

    /* renamed from: o */
    private C28446d f107296o;

    /* renamed from: p */
    private Surface f107297p;

    /* renamed from: q */
    private C28448f f107298q;

    /* renamed from: r */
    private int f107299r;

    /* renamed from: s */
    private ImageReader f107300s;

    /* renamed from: t */
    private ByteBuffer f107301t;

    /* renamed from: u */
    private AVEncoderWrapper f107302u;

    /* renamed from: v */
    private VideoCodecFormat f107303v;

    /* renamed from: w */
    private GLRender.OnReadyListener f107304w;

    /* renamed from: d */
    private void m114074d(ImgTexFrame imgTexFrame) {
        ImgTexFormat imgTexFormat = imgTexFrame.format;
        int i11 = imgTexFrame.textureId;
        float[] fArr = imgTexFrame.texMatrix;
        int i12 = imgTexFormat.colorFormat;
        int i13 = i12 == 3 ? 36197 : 3553;
        if (this.f107299r == 0) {
            int iCreateProgram = GlUtil.createProgram("uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", i12 == 3 ? "#extension GL_OES_EGL_image_external : require\nuniform samplerExternalOES sTexture;\nprecision mediump float;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n" : "uniform sampler2D sTexture;\nprecision mediump float;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
            this.f107299r = iCreateProgram;
            if (iCreateProgram == 0) {
                Log.e(f107292k, "Created program " + this.f107299r + " failed");
                throw new RuntimeException("Unable to create program");
            }
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f107299r, "aPosition");
        GlUtil.checkLocation(iGlGetAttribLocation, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f107299r, "aTextureCoord");
        GlUtil.checkLocation(iGlGetAttribLocation2, "aTextureCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f107299r, "uTexMatrix");
        GlUtil.checkLocation(iGlGetUniformLocation, "uTexMatrix");
        GlUtil.checkGlError("draw start");
        GLES20.glUseProgram(this.f107299r);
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
    }

    @Override // com.ksyun.media.streamer.encoder.AVEncoderWrapper.InterfaceC28350a
    public void onEncoded(long j11, ByteBuffer byteBuffer, long j12, long j13, int i11) {
        if ((i11 & 2) != 0) {
            VideoCodecFormat videoCodecFormat = new VideoCodecFormat((VideoCodecFormat) this.f107356b);
            this.f107303v = videoCodecFormat;
            videoCodecFormat.avCodecParPtr = this.f107302u.m114089c();
            m114103c(this.f107303v);
        }
        ImgPacket imgPacket = new ImgPacket(this.f107303v, byteBuffer, j13, j12, j11);
        imgPacket.flags = i11;
        m114101a((AVCodecSurfaceEncoder) imgPacket);
        imgPacket.unref();
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    public void release() throws InterruptedException {
        this.f107294m.removeListener(this.f107304w);
        super.release();
    }

    public AVCodecSurfaceEncoder(GLRender gLRender) {
        GLRender.OnReadyListener onReadyListener = new GLRender.OnReadyListener() { // from class: com.ksyun.media.streamer.encoder.AVCodecSurfaceEncoder.2
            @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReadyListener
            public void onReady() {
                AVCodecSurfaceEncoder.this.f107295n = false;
                AVCodecSurfaceEncoder.this.f107299r = 0;
            }
        };
        this.f107304w = onReadyListener;
        this.f107294m = gLRender;
        gLRender.addListener(onReadyListener);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: b */
    public void mo114077b(Object obj) {
        ImgTexFormat imgTexFormat = (ImgTexFormat) obj;
        VideoCodecFormat videoCodecFormat = (VideoCodecFormat) this.f107356b;
        if (videoCodecFormat.width == imgTexFormat.width && videoCodecFormat.height == imgTexFormat.height) {
            return;
        }
        Log.d(f107292k, "restart encoder");
        mo114063b();
        mo114056a();
        videoCodecFormat.width = imgTexFormat.width;
        videoCodecFormat.height = imgTexFormat.height;
        mo114055a(this.f107356b);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo114058a(ImgTexFrame imgTexFrame) {
        this.f107294m.getFboManager().unlock(imgTexFrame.textureId);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public int mo114055a(Object obj) {
        if (!(obj instanceof VideoCodecFormat)) {
            return -1002;
        }
        VideoCodecFormat videoCodecFormat = (VideoCodecFormat) obj;
        AVEncoderWrapper aVEncoderWrapper = new AVEncoderWrapper();
        this.f107302u = aVEncoderWrapper;
        aVEncoderWrapper.m114087a(this);
        int iM114084a = this.f107302u.m114084a(videoCodecFormat.codecId, videoCodecFormat.bitrate, videoCodecFormat.pixFmt, videoCodecFormat.width, videoCodecFormat.height, videoCodecFormat.frameRate, videoCodecFormat.iFrameInterval, videoCodecFormat.scene, videoCodecFormat.profile, videoCodecFormat.crf, videoCodecFormat.liveStreaming, videoCodecFormat.bitrateMode);
        if (iM114084a == 0 && this.f107300s == null) {
            ImageReader imageReaderNewInstance = ImageReader.newInstance(videoCodecFormat.width, videoCodecFormat.height, 1, 1);
            this.f107300s = imageReaderNewInstance;
            this.f107297p = imageReaderNewInstance.getSurface();
            this.f107300s.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.ksyun.media.streamer.encoder.AVCodecSurfaceEncoder.1
                @Override // android.media.ImageReader.OnImageAvailableListener
                public void onImageAvailable(ImageReader imageReader) {
                    try {
                        Image imageAcquireNextImage = AVCodecSurfaceEncoder.this.f107300s.acquireNextImage();
                        ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
                        int rowStride = imageAcquireNextImage.getPlanes()[0].getRowStride();
                        if (buffer != null) {
                            long timestamp = (imageAcquireNextImage.getTimestamp() / 1000) / 1000;
                            int i11 = ((AVCodecSurfaceEncoder.this.f107303v.width * AVCodecSurfaceEncoder.this.f107303v.height) * 3) / 2;
                            if (AVCodecSurfaceEncoder.this.f107301t == null || AVCodecSurfaceEncoder.this.f107301t.capacity() < i11) {
                                AVCodecSurfaceEncoder.this.f107301t = ByteBuffer.allocateDirect(i11);
                            }
                            if (AVCodecSurfaceEncoder.this.f107301t != null) {
                                AVCodecSurfaceEncoder.this.f107301t.clear();
                                ColorFormatConvert.RGBAToI420(buffer, rowStride, AVCodecSurfaceEncoder.this.f107303v.width, AVCodecSurfaceEncoder.this.f107303v.height, AVCodecSurfaceEncoder.this.f107301t);
                                AVCodecSurfaceEncoder.this.f107301t.rewind();
                                int iM114086a = AVCodecSurfaceEncoder.this.f107302u.m114086a(AVCodecSurfaceEncoder.this.f107301t, timestamp, AVCodecSurfaceEncoder.this.f107364j ? 1 : 0);
                                AVCodecSurfaceEncoder.this.f107364j = false;
                                if (iM114086a < 0) {
                                    AVCodecSurfaceEncoder.this.m114102b(iM114086a);
                                }
                            }
                        }
                        imageAcquireNextImage.close();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        AVCodecSurfaceEncoder.this.m114102b(-1002);
                    }
                }
            }, null);
        }
        return iM114084a;
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: b */
    public void mo114063b() {
        this.f107302u.m114086a(null, 0L, 0);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int mo114061b(ImgTexFrame imgTexFrame) {
        try {
            try {
                if (!this.f107295n) {
                    m114069a(this.f107294m.getEGLContext());
                    this.f107295n = true;
                }
                GLES20.glClear(16384);
                m114074d(imgTexFrame);
                GLES20.glFinish();
                this.f107298q.m114640a(imgTexFrame.pts * 1000000);
                this.f107298q.m114646e();
                this.f107294m.getFboManager().unlock(imgTexFrame.textureId);
                return 0;
            } catch (Exception e11) {
                Log.e(f107292k, "Render to ImageReader surface failed!");
                e11.printStackTrace();
                this.f107294m.getFboManager().unlock(imgTexFrame.textureId);
                return -1001;
            }
        } catch (Throwable th2) {
            this.f107294m.getFboManager().unlock(imgTexFrame.textureId);
            throw th2;
        }
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public void mo114056a() {
        this.f107302u.m114082a();
        this.f107302u.m114088b();
        this.f107302u = null;
        ImageReader imageReader = this.f107300s;
        if (imageReader != null) {
            imageReader.close();
            this.f107300s = null;
        }
        int i11 = this.f107299r;
        if (i11 != 0) {
            GLES20.glDeleteProgram(i11);
            GLES20.glGetError();
            this.f107299r = 0;
        }
        C28448f c28448f = this.f107298q;
        if (c28448f != null) {
            c28448f.m114648f();
            this.f107298q = null;
        }
        C28446d c28446d = this.f107296o;
        if (c28446d != null) {
            c28446d.m114629a();
            this.f107296o = null;
        }
        this.f107295n = false;
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public void mo114057a(int i11) {
        this.f107302u.m114083a(i11);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean mo114065c(ImgTexFrame imgTexFrame) {
        GLES20.glFinish();
        this.f107294m.getFboManager().lock(imgTexFrame.textureId);
        return false;
    }

    /* renamed from: a */
    private void m114069a(EGLContext eGLContext) {
        C28448f c28448f;
        if (this.f107296o != null && (c28448f = this.f107298q) != null) {
            c28448f.m114645d();
            this.f107298q.m114644c();
            this.f107296o.m114629a();
            C28446d c28446d = new C28446d(eGLContext, 0);
            this.f107296o = c28446d;
            this.f107298q.m114647a(c28446d);
        } else {
            C28446d c28446d2 = new C28446d(eGLContext, 0);
            this.f107296o = c28446d2;
            this.f107298q = new C28448f(c28446d2, this.f107297p);
        }
        this.f107298q.m114645d();
        GLES20.glViewport(0, 0, this.f107298q.m114638a(), this.f107298q.m114643b());
    }
}
