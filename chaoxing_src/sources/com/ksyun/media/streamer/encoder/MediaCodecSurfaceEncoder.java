package com.ksyun.media.streamer.encoder;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Surface;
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
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(18)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MediaCodecSurfaceEncoder extends MediaCodecEncoderBase<ImgTexFrame, ImgPacket> {

    /* renamed from: n */
    private static final String f107423n = "HWSurfaceEncoder";

    /* renamed from: o */
    private static final boolean f107424o = false;

    /* renamed from: p */
    private GLRender f107425p;

    /* renamed from: q */
    private boolean f107426q;

    /* renamed from: r */
    private C28446d f107427r;

    /* renamed from: s */
    private Surface f107428s;

    /* renamed from: t */
    private C28448f f107429t;

    /* renamed from: u */
    private int f107430u;

    /* renamed from: v */
    private float f107431v;

    /* renamed from: w */
    private BlockingQueue<Long> f107432w;

    /* renamed from: x */
    private VideoCodecFormat f107433x;

    /* renamed from: y */
    private GLRender.OnReadyListener f107434y;

    /* renamed from: d */
    private void m114135d(ImgTexFrame imgTexFrame) {
        ImgTexFormat imgTexFormat = imgTexFrame.format;
        int i11 = imgTexFrame.textureId;
        float[] fArr = imgTexFrame.texMatrix;
        int i12 = imgTexFormat.colorFormat;
        int i13 = i12 == 3 ? 36197 : 3553;
        if (this.f107430u == 0) {
            int iCreateProgram = GlUtil.createProgram("uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", i12 == 3 ? "#extension GL_OES_EGL_image_external : require\nuniform samplerExternalOES sTexture;\nprecision mediump float;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n" : "uniform sampler2D sTexture;\nprecision mediump float;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
            this.f107430u = iCreateProgram;
            if (iCreateProgram == 0) {
                Log.e(f107423n, "Created program " + this.f107430u + " failed");
                throw new RuntimeException("Unable to create program");
            }
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f107430u, "aPosition");
        GlUtil.checkLocation(iGlGetAttribLocation, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f107430u, "aTextureCoord");
        GlUtil.checkLocation(iGlGetAttribLocation2, "aTextureCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f107430u, "uTexMatrix");
        GlUtil.checkLocation(iGlGetUniformLocation, "uTexMatrix");
        GlUtil.checkGlError("draw start");
        GLES20.glUseProgram(this.f107430u);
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

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo114065c(ImgTexFrame imgTexFrame) {
        GLES20.glFinish();
        this.f107425p.getFboManager().lock(imgTexFrame.textureId);
        return false;
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    public void release() throws InterruptedException {
        this.f107425p.removeListener(this.f107434y);
        super.release();
    }

    public MediaCodecSurfaceEncoder(GLRender gLRender) {
        GLRender.OnReadyListener onReadyListener = new GLRender.OnReadyListener() { // from class: com.ksyun.media.streamer.encoder.MediaCodecSurfaceEncoder.1
            @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReadyListener
            public void onReady() {
                MediaCodecSurfaceEncoder.this.f107426q = false;
                MediaCodecSurfaceEncoder.this.f107430u = 0;
            }
        };
        this.f107434y = onReadyListener;
        this.f107425p = gLRender;
        gLRender.addListener(onReadyListener);
        this.f107432w = new ArrayBlockingQueue(128);
        setUseSyncMode(true);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: b */
    public void mo114077b(Object obj) throws Exception {
        ImgTexFormat imgTexFormat = (ImgTexFormat) obj;
        VideoCodecFormat videoCodecFormat = (VideoCodecFormat) this.f107356b;
        if (getState() == 2) {
            if (videoCodecFormat.width == imgTexFormat.width && videoCodecFormat.height == imgTexFormat.height) {
                return;
            }
            Log.d(f107423n, "restart encoder");
            mo114063b();
            mo114056a();
            videoCodecFormat.width = imgTexFormat.width;
            videoCodecFormat.height = imgTexFormat.height;
            mo114055a(this.f107356b);
        }
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public int mo114055a(Object obj) throws Exception {
        String str;
        VideoCodecFormat videoCodecFormat = (VideoCodecFormat) obj;
        int i11 = videoCodecFormat.codecId;
        String str2 = "video/avc";
        int i12 = 2;
        if (i11 != 1) {
            str = i11 == 2 ? "video/hevc" : "video/avc";
            return -1002;
        }
        try {
            this.f107419k = MediaCodec.createEncoderByType(str);
        } catch (Exception e11) {
            if (videoCodecFormat.codecId == 2) {
                Log.e(f107423n, "do not support hevc, fallback to avc");
                videoCodecFormat.codecId = 1;
            } else {
                str2 = str;
            }
            try {
                this.f107419k = MediaCodec.createEncoderByType(str2);
                str = str2;
            } catch (Exception unused) {
                Log.e(f107423n, "Failed to start MediaCodec surface encoder");
                e11.printStackTrace();
            }
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, ((videoCodecFormat.width + 15) / 16) * 16, ((videoCodecFormat.height + 1) / 2) * 2);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", videoCodecFormat.bitrate);
        mediaFormatCreateVideoFormat.setInteger("bitrate-mode", videoCodecFormat.bitrateMode);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", (int) (videoCodecFormat.frameRate + 0.5f));
        if (Build.VERSION.SDK_INT < 25) {
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", (int) (videoCodecFormat.iFrameInterval + 0.5f));
        } else {
            mediaFormatCreateVideoFormat.setFloat("i-frame-interval", videoCodecFormat.iFrameInterval);
        }
        if (videoCodecFormat.codecId == 1) {
            int i13 = videoCodecFormat.width * videoCodecFormat.height > 921600 ? 2048 : 512;
            int i14 = videoCodecFormat.profile;
            if (i14 == 1) {
                i12 = 8;
            } else if (i14 != 2) {
                i12 = 1;
            }
            mediaFormatCreateVideoFormat.setInteger("profile", i12);
            mediaFormatCreateVideoFormat.setInteger("level", i13);
        } else {
            i12 = 1;
        }
        Log.d(f107423n, "MediaFormat: " + mediaFormatCreateVideoFormat);
        try {
            try {
                this.f107419k.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            } catch (Exception e12) {
                if (videoCodecFormat.codecId == 1 && i12 != 1) {
                    mediaFormatCreateVideoFormat.setInteger("profile", 1);
                    this.f107419k.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                } else {
                    throw e12;
                }
            }
            this.f107428s = this.f107419k.createInputSurface();
            this.f107419k.start();
            this.f107431v = videoCodecFormat.frameRate;
            this.f107432w.clear();
            int integer = mediaFormatCreateVideoFormat.getInteger("width");
            int integer2 = mediaFormatCreateVideoFormat.getInteger("height");
            VideoCodecFormat videoCodecFormat2 = new VideoCodecFormat((VideoCodecFormat) this.f107356b);
            videoCodecFormat2.width = integer;
            videoCodecFormat2.height = integer2;
            this.f107433x = videoCodecFormat2;
            m114103c(videoCodecFormat2);
            return 0;
        } catch (Exception e13) {
            Log.e(f107423n, "Failed to start MediaCodec surface encoder");
            e13.printStackTrace();
            return -1002;
        }
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo114058a(ImgTexFrame imgTexFrame) {
        this.f107425p.getFboManager().unlock(imgTexFrame.textureId);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public void mo114056a() {
        try {
            this.f107419k.signalEndOfInputStream();
        } catch (Exception e11) {
            Log.e(f107423n, "signalEndOfInputStream failed, ignore");
            e11.printStackTrace();
        }
        try {
            m114131a(true);
        } catch (Exception unused) {
            Log.e(f107423n, "signal end of stream failed, ignore");
        }
        try {
            this.f107419k.stop();
        } catch (Exception unused2) {
            Log.w(f107423n, "stop encoder failed, ignore");
        }
        this.f107419k.release();
        this.f107419k = null;
        int i11 = this.f107430u;
        if (i11 != 0) {
            GLES20.glDeleteProgram(i11);
            GLES20.glGetError();
            this.f107430u = 0;
        }
        C28448f c28448f = this.f107429t;
        if (c28448f != null) {
            c28448f.m114648f();
            this.f107429t = null;
        }
        C28446d c28446d = this.f107427r;
        if (c28446d != null) {
            c28446d.m114629a();
            this.f107427r = null;
        }
        this.f107426q = false;
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public boolean mo114060a(Object obj, Object obj2) {
        ImgTexFormat imgTexFormat = (ImgTexFormat) obj;
        VideoCodecFormat videoCodecFormat = (VideoCodecFormat) obj2;
        videoCodecFormat.width = imgTexFormat.width;
        videoCodecFormat.height = imgTexFormat.height;
        return true;
    }

    @Override // com.ksyun.media.streamer.encoder.MediaCodecEncoderBase
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ImgPacket mo114128b(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = byteBuffer == null || byteBuffer.limit() == 0;
        long j11 = bufferInfo.presentationTimeUs / 1000;
        ImgPacket imgPacket = new ImgPacket(this.f107433x, byteBuffer, j11, j11);
        int i11 = bufferInfo.flags;
        if ((i11 & 4) != 0) {
            imgPacket.flags |= 4;
        }
        if ((i11 & 1) != 0) {
            imgPacket.flags |= 1;
            z12 = true;
        }
        if ((i11 & 2) != 0) {
            imgPacket.flags |= 2;
        } else {
            z11 = z13;
        }
        if (!z11) {
            Long lPoll = this.f107432w.poll();
            if (lPoll == null) {
                Log.e(f107423n, "pts queue is empty while trying to cal dts!");
            } else {
                if (z12 && lPoll.longValue() != imgPacket.pts) {
                    Log.w(f107423n, "key frame dts calculate error! pts=" + imgPacket.pts + " val=" + lPoll);
                }
                long jLongValue = lPoll.longValue() - ((long) (1000.0f / this.f107431v));
                imgPacket.dts = jLongValue;
                imgPacket.dts = Math.min(jLongValue, imgPacket.pts);
                return imgPacket;
            }
        }
        return imgPacket;
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int mo114061b(ImgTexFrame imgTexFrame) {
        try {
            try {
                if (!this.f107426q) {
                    m114133a(this.f107425p.getEGLContext());
                    this.f107426q = true;
                }
                m114131a(false);
                GLES20.glClear(16384);
                m114135d(imgTexFrame);
                GLES20.glFinish();
                if (this.f107364j) {
                    Log.d(f107423n, "request key frame");
                    Bundle bundle = new Bundle();
                    bundle.putInt("request-sync", 0);
                    this.f107419k.setParameters(bundle);
                    this.f107364j = false;
                }
                this.f107429t.m114640a(imgTexFrame.pts * 1000000);
                this.f107429t.m114646e();
                if (!this.f107432w.offer(Long.valueOf(imgTexFrame.pts))) {
                    Log.e(f107423n, "offer pts failed!");
                }
                this.f107425p.getFboManager().unlock(imgTexFrame.textureId);
                return 0;
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f107425p.getFboManager().unlock(imgTexFrame.textureId);
                return -1001;
            }
        } catch (Throwable th2) {
            this.f107425p.getFboManager().unlock(imgTexFrame.textureId);
            throw th2;
        }
    }

    /* renamed from: a */
    private void m114133a(EGLContext eGLContext) {
        C28448f c28448f;
        if (this.f107427r != null && (c28448f = this.f107429t) != null) {
            c28448f.m114645d();
            this.f107429t.m114644c();
            this.f107427r.m114629a();
            C28446d c28446d = new C28446d(eGLContext, 1);
            this.f107427r = c28446d;
            this.f107429t.m114647a(c28446d);
        } else {
            C28446d c28446d2 = new C28446d(eGLContext, 1);
            this.f107427r = c28446d2;
            this.f107429t = new C28448f(c28446d2, this.f107428s);
        }
        this.f107429t.m114645d();
        GLES20.glViewport(0, 0, this.f107429t.m114638a(), this.f107429t.m114643b());
    }
}
