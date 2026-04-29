package com.ksyun.media.streamer.encoder;

import android.annotation.TargetApi;
import android.media.Image;
import android.media.ImageReader;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import com.ksyun.media.streamer.framework.ImgBufFormat;
import com.ksyun.media.streamer.framework.ImgBufFrame;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.util.FrameBufferCache;
import com.ksyun.media.streamer.util.gles.C28446d;
import com.ksyun.media.streamer.util.gles.C28448f;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;
import com.ksyun.media.streamer.util.gles.TexTransformUtil;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(19)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgTexToBuf {
    public static final int ERROR_UNKNOWN = -2;
    public static final int ERROR_UNSUPPORTED = -1;

    /* renamed from: d */
    private static final String f107378d = "ImgTexToBuf";

    /* renamed from: e */
    private static final boolean f107379e = false;

    /* renamed from: f */
    private static final String f107380f = "precision mediump float;\nvarying vec2 vTextureCoord;\n\nvec3 Rgb2Yuv( vec3 rgb ) {\n    lowp float  y = rgb.x *  .299 + rgb.y *  .587 + rgb.z *  .1140 + 0.0;\n    lowp float  u = rgb.x * -.169 + rgb.y * -.331 + rgb.z *  .4990 + 0.5;\n    lowp float  v = rgb.x *  .499 + rgb.y * -.418 + rgb.z * -.0813 + 0.5;\n    return vec3(y,u,v);\n}\n\nvoid main() {\n    gl_FragColor = vec4(Rgb2Yuv(texture2D(sTexture, vTextureCoord).rgb), 1);\n}\n";

    /* renamed from: g */
    private static final int f107381g = 1;

    /* renamed from: h */
    private static final int f107382h = 2;

    /* renamed from: i */
    private static final int f107383i = 3;

    /* renamed from: j */
    private GLRender f107387j;

    /* renamed from: k */
    private boolean f107388k;

    /* renamed from: l */
    private C28446d f107389l;

    /* renamed from: m */
    private Surface f107390m;

    /* renamed from: n */
    private C28448f f107391n;

    /* renamed from: o */
    private int f107392o;

    /* renamed from: q */
    private ImgTexFormat f107394q;

    /* renamed from: r */
    private ImageReader f107395r;

    /* renamed from: s */
    private FrameBufferCache f107396s;

    /* renamed from: t */
    private ImgBufFormat f107397t;

    /* renamed from: u */
    private HandlerThread f107398u;

    /* renamed from: v */
    private Handler f107399v;

    /* renamed from: y */
    private ErrorListener f107402y;

    /* renamed from: p */
    private int f107393p = 3;

    /* renamed from: w */
    private ConditionVariable f107400w = new ConditionVariable();

    /* renamed from: a */
    protected volatile boolean f107384a = false;

    /* renamed from: z */
    private GLRender.OnReadyListener f107403z = new GLRender.OnReadyListener() { // from class: com.ksyun.media.streamer.encoder.ImgTexToBuf.1
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReadyListener
        public void onReady() {
            ImgTexToBuf.this.f107388k = false;
            ImgTexToBuf.this.f107392o = 0;
        }
    };
    public SinkPin<ImgTexFrame> mSinkPin = new C28360a();
    public SrcPin<ImgBufFrame> mSrcPin = new SrcPin<>();

    /* renamed from: c */
    protected AtomicInteger f107386c = new AtomicInteger(0);

    /* renamed from: b */
    protected AtomicInteger f107385b = new AtomicInteger(0);

    /* renamed from: x */
    private final Handler f107401x = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ErrorListener {
        void onError(ImgTexToBuf imgTexToBuf, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.encoder.ImgTexToBuf$a */
    public class C28360a extends SinkPin<ImgTexFrame> {
        private C28360a() {
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public synchronized void onFrameAvailable(ImgTexFrame imgTexFrame) {
            if (ImgTexToBuf.this.f107384a) {
                if (ImgTexToBuf.this.f107399v.hasMessages(2)) {
                    Log.d(ImgTexToBuf.f107378d, "total dropped: " + ImgTexToBuf.this.f107386c.get() + " total sent: " + ImgTexToBuf.this.f107385b.get());
                    ImgTexToBuf.this.f107386c.incrementAndGet();
                    return;
                }
                ImgTexToBuf.this.f107385b.incrementAndGet();
                GLES20.glFinish();
                ImgTexToBuf.this.f107387j.getFboManager().lock(imgTexFrame.textureId);
                ImgTexToBuf.this.f107400w.close();
                ImgTexToBuf.this.f107399v.sendMessage(ImgTexToBuf.this.f107399v.obtainMessage(2, imgTexFrame));
                ImgTexToBuf.this.f107400w.block();
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public synchronized void onDisconnect(boolean z11) {
            if (z11) {
                ImgTexToBuf.this.release();
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public synchronized void onFormatChanged(Object obj) {
            ImgTexToBuf.this.f107384a = true;
            ImgTexToBuf.this.f107399v.sendMessage(ImgTexToBuf.this.f107399v.obtainMessage(1, obj));
        }
    }

    public void setOutputColorFormat(int i11) {
        if (i11 != 5 && i11 != 3 && i11 != 6) {
            throw new IllegalArgumentException("only FMT_RGBA or FMT_I420 supported!");
        }
        this.f107393p = i11;
        this.f107396s = null;
    }

    public int getFrameDropped() {
        return this.f107386c.get();
    }

    public int getFrameSent() {
        return this.f107385b.get();
    }

    public SinkPin<ImgTexFrame> getSinkPin() {
        return this.mSinkPin;
    }

    public SrcPin<ImgBufFrame> getSrcPin() {
        return this.mSrcPin;
    }

    public void release() {
        this.f107400w.open();
        this.f107387j.removeListener(this.f107403z);
        this.mSrcPin.disconnect(true);
        if (this.f107398u != null) {
            this.f107399v.sendEmptyMessage(3);
            try {
                this.f107398u.join();
            } catch (Exception unused) {
                Log.d(f107378d, "ImgTexToBuf thread interrupted");
            } finally {
                this.f107398u = null;
            }
        }
    }

    public void resetFrameStat() {
        this.f107386c.set(0);
        this.f107385b.set(0);
    }

    public void setErrorListener(ErrorListener errorListener) {
        this.f107402y = errorListener;
    }

    public ImgTexToBuf(GLRender gLRender) {
        this.f107387j = gLRender;
        gLRender.addListener(this.f107403z);
        m114107a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m114116b() {
        ImageReader imageReader = this.f107395r;
        if (imageReader != null) {
            imageReader.close();
            this.f107395r = null;
        }
        int i11 = this.f107392o;
        if (i11 != 0) {
            GLES20.glDeleteProgram(i11);
            GLES20.glGetError();
            this.f107392o = 0;
        }
        C28448f c28448f = this.f107391n;
        if (c28448f != null) {
            c28448f.m114648f();
            this.f107391n = null;
        }
        C28446d c28446d = this.f107389l;
        if (c28446d != null) {
            c28446d.m114629a();
            this.f107389l = null;
        }
        this.f107397t = null;
        this.f107396s = null;
        this.f107388k = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114108a(final int i11) {
        this.f107401x.post(new Runnable() { // from class: com.ksyun.media.streamer.encoder.ImgTexToBuf.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ImgTexToBuf.this.f107402y != null) {
                    ImgTexToBuf.this.f107402y.onError(ImgTexToBuf.this, i11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    private void m114107a() {
        HandlerThread handlerThread = new HandlerThread(f107378d);
        this.f107398u = handlerThread;
        handlerThread.start();
        this.f107399v = new Handler(this.f107398u.getLooper()) { // from class: com.ksyun.media.streamer.encoder.ImgTexToBuf.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = message.what;
                if (i11 == 1) {
                    try {
                        ImgTexToBuf.this.m114112a((ImgTexFormat) message.obj);
                    } catch (Exception unused) {
                        ImgTexToBuf.this.m114108a(-1);
                    }
                } else {
                    try {
                        if (i11 == 2) {
                            try {
                                ImgTexToBuf.this.m114113a((ImgTexFrame) message.obj);
                            } catch (Exception unused2) {
                                ImgTexToBuf.this.m114108a(-2);
                            }
                            ImgTexToBuf.this.f107400w.open();
                        } else if (i11 == 3) {
                            ImgTexToBuf.this.m114116b();
                            ImgTexToBuf.this.f107398u.quit();
                        }
                    } catch (Throwable th2) {
                        ImgTexToBuf.this.f107400w.open();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* renamed from: a */
    public void mo114123a(ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
        int rowStride = imageAcquireNextImage.getPlanes()[0].getRowStride();
        if (buffer != null) {
            long timestamp = (imageAcquireNextImage.getTimestamp() / 1000) / 1000;
            if (this.f107397t == null) {
                int i11 = this.f107393p;
                ImgTexFormat imgTexFormat = this.f107394q;
                ImgBufFormat imgBufFormat = new ImgBufFormat(i11, imgTexFormat.width, imgTexFormat.height, 0);
                this.f107397t = imgBufFormat;
                int i12 = this.f107393p;
                if (i12 == 5) {
                    imgBufFormat.stride = new int[]{rowStride};
                    imgBufFormat.strideNum = 1;
                } else if (i12 == 6) {
                    imgBufFormat.stride = new int[]{this.f107394q.width, 0, 0, 0};
                    imgBufFormat.strideNum = 4;
                }
                this.mSrcPin.onFormatChanged(imgBufFormat);
            }
            int i13 = this.f107393p;
            if (i13 == 5) {
                this.mSrcPin.onFrameAvailable(new ImgBufFrame(this.f107397t, buffer, timestamp));
            } else if (i13 == 3) {
                ImgBufFormat imgBufFormat2 = this.f107397t;
                int i14 = ((imgBufFormat2.width * imgBufFormat2.height) * 3) / 2;
                if (this.f107396s == null) {
                    this.f107396s = new FrameBufferCache(0, i14);
                }
                ByteBuffer byteBufferPoll = this.f107396s.poll(i14);
                if (byteBufferPoll != null) {
                    ImgBufFormat imgBufFormat3 = this.f107397t;
                    ColorFormatConvert.YUVAToI420(buffer, rowStride, imgBufFormat3.width, imgBufFormat3.height, byteBufferPoll);
                    byteBufferPoll.rewind();
                    ImgBufFrame imgBufFrame = new ImgBufFrame(this.f107397t, this.f107396s, byteBufferPoll, timestamp);
                    this.mSrcPin.onFrameAvailable(imgBufFrame);
                    imgBufFrame.unref();
                }
            } else {
                ImgBufFormat imgBufFormat4 = this.f107397t;
                int i15 = imgBufFormat4.width * imgBufFormat4.height;
                if (this.f107396s == null) {
                    this.f107396s = new FrameBufferCache(0, i15);
                }
                ByteBuffer byteBufferPoll2 = this.f107396s.poll(i15);
                if (byteBufferPoll2 != null) {
                    ImgBufFormat imgBufFormat5 = this.f107397t;
                    ColorFormatConvert.RGBAToBGR8(buffer, rowStride, imgBufFormat5.width, imgBufFormat5.height, byteBufferPoll2);
                    byteBufferPoll2.rewind();
                    ImgBufFrame imgBufFrame2 = new ImgBufFrame(this.f107397t, this.f107396s, byteBufferPoll2, timestamp);
                    this.mSrcPin.onFrameAvailable(imgBufFrame2);
                    imgBufFrame2.unref();
                }
            }
        }
        imageAcquireNextImage.close();
    }

    @Deprecated
    public void start() {
    }

    @Deprecated
    public void stop() {
    }

    /* renamed from: b */
    private void m114118b(ImgTexFrame imgTexFrame) {
        String str;
        String str2;
        ImgTexFormat imgTexFormat = imgTexFrame.format;
        int i11 = imgTexFrame.textureId;
        float[] fArr = imgTexFrame.texMatrix;
        int i12 = imgTexFormat.colorFormat;
        int i13 = i12 == 3 ? 36197 : 3553;
        if (this.f107392o == 0) {
            if (this.f107393p == 3) {
                str = f107380f;
            } else {
                str = "precision mediump float;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
            }
            if (i12 == 3) {
                str2 = GlUtil.FRAGMENT_SHADER_OES_HEADER + str;
            } else {
                str2 = GlUtil.FRAGMENT_SHADER_HEADER + str;
            }
            int iCreateProgram = GlUtil.createProgram("uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", str2);
            this.f107392o = iCreateProgram;
            if (iCreateProgram == 0) {
                Log.e(f107378d, "Created program " + this.f107392o + " failed");
                throw new RuntimeException("Unable to create program");
            }
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f107392o, "aPosition");
        GlUtil.checkLocation(iGlGetAttribLocation, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f107392o, "aTextureCoord");
        GlUtil.checkLocation(iGlGetAttribLocation2, "aTextureCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f107392o, "uTexMatrix");
        GlUtil.checkLocation(iGlGetUniformLocation, "uTexMatrix");
        GlUtil.checkGlError("draw start");
        GLES20.glUseProgram(this.f107392o);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114112a(ImgTexFormat imgTexFormat) {
        ImgTexFormat imgTexFormat2 = this.f107394q;
        if (imgTexFormat2 != null && this.f107395r != null && (imgTexFormat2.width != imgTexFormat.width || imgTexFormat2.height != imgTexFormat.height)) {
            m114116b();
        }
        this.f107394q = imgTexFormat;
        this.f107397t = null;
        if (this.f107395r == null) {
            ImageReader imageReaderNewInstance = ImageReader.newInstance(imgTexFormat.width, imgTexFormat.height, 1, 1);
            this.f107395r = imageReaderNewInstance;
            this.f107390m = imageReaderNewInstance.getSurface();
            this.f107395r.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.ksyun.media.streamer.encoder.ImgTexToBuf.4
                @Override // android.media.ImageReader.OnImageAvailableListener
                public void onImageAvailable(ImageReader imageReader) {
                    try {
                        ImgTexToBuf.this.mo114123a(imageReader);
                    } catch (Exception unused) {
                        ImgTexToBuf.this.m114108a(-1);
                    }
                }
            }, this.f107399v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114113a(ImgTexFrame imgTexFrame) {
        if (this.f107395r != null) {
            if ((imgTexFrame.flags & 4) != 0) {
                ImgBufFrame imgBufFrame = new ImgBufFrame(this.f107397t, null, 0L);
                imgBufFrame.flags |= 4;
                this.mSrcPin.onFrameAvailable(imgBufFrame);
                return;
            }
            if (!this.f107388k) {
                m114109a(this.f107387j.getEGLContext());
                this.f107388k = true;
            }
            GLES20.glClear(16384);
            m114118b(imgTexFrame);
            GLES20.glFinish();
            this.f107391n.m114640a(imgTexFrame.pts * 1000000);
            this.f107391n.m114646e();
        }
        this.f107387j.getFboManager().unlock(imgTexFrame.textureId);
    }

    /* renamed from: a */
    private void m114109a(EGLContext eGLContext) {
        C28448f c28448f;
        if (this.f107389l != null && (c28448f = this.f107391n) != null) {
            c28448f.m114645d();
            this.f107391n.m114644c();
            this.f107389l.m114629a();
            C28446d c28446d = new C28446d(eGLContext, 0);
            this.f107389l = c28446d;
            this.f107391n.m114647a(c28446d);
        } else {
            C28446d c28446d2 = new C28446d(eGLContext, 0);
            this.f107389l = c28446d2;
            this.f107391n = new C28448f(c28446d2, this.f107390m);
        }
        this.f107391n.m114645d();
        GLES20.glViewport(0, 0, this.f107391n.m114638a(), this.f107391n.m114643b());
    }
}
