package com.ksyun.media.streamer.util.gles;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import android.view.TextureView;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class GLRender {
    public static final int STATE_IDLE = 0;
    public static final int STATE_READY = 1;
    public static final int STATE_RELEASED = 2;
    public static final int VIEW_TYPE_GLSURFACEVIEW = 1;
    public static final int VIEW_TYPE_NONE = 0;
    public static final int VIEW_TYPE_OFFSCREEN = 3;
    public static final int VIEW_TYPE_TEXTUREVIEW = 2;

    /* renamed from: a */
    private static final String f108145a = "GLRender";

    /* renamed from: b */
    private static final boolean f108146b = true;

    /* renamed from: c */
    private static final int f108147c = 0;

    /* renamed from: d */
    private static final int f108148d = 1;

    /* renamed from: e */
    private static final int f108149e = 2;

    /* renamed from: f */
    private static final int f108150f = 3;

    /* renamed from: A */
    private Runnable f108151A;

    /* renamed from: B */
    private GLSurfaceView.EGLContextFactory f108152B;

    /* renamed from: C */
    private GLSurfaceView.EGLConfigChooser f108153C;

    /* renamed from: D */
    private GLSurfaceView.Renderer f108154D;

    /* renamed from: E */
    private TextureView.SurfaceTextureListener f108155E;

    /* renamed from: g */
    private TextureView f108156g;

    /* renamed from: h */
    private final Object f108157h;

    /* renamed from: i */
    private HandlerThread f108158i;

    /* renamed from: j */
    private Handler f108159j;

    /* renamed from: k */
    private C28443a f108160k;

    /* renamed from: l */
    private C28445c f108161l;

    /* renamed from: m */
    private EGLContext f108162m;

    /* renamed from: n */
    private EGLContext f108163n;

    /* renamed from: o */
    private android.opengl.EGLContext f108164o;

    /* renamed from: p */
    private AtomicInteger f108165p;

    /* renamed from: q */
    private long f108166q;

    /* renamed from: r */
    private GLSurfaceView f108167r;

    /* renamed from: s */
    private final LinkedList<GLRenderListener> f108168s;

    /* renamed from: t */
    private final LinkedList<OnReadyListener> f108169t;

    /* renamed from: u */
    private final LinkedList<OnSizeChangedListener> f108170u;

    /* renamed from: v */
    private final LinkedList<OnDrawFrameListener> f108171v;

    /* renamed from: w */
    private final LinkedList<OnReleasedListener> f108172w;

    /* renamed from: x */
    private final LinkedList<Runnable> f108173x;

    /* renamed from: y */
    private final LinkedList<Runnable> f108174y;

    /* renamed from: z */
    private FboManager f108175z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    public interface GLRenderListener {
        void onDrawFrame();

        void onReady();

        void onReleased();

        void onSizeChanged(int i11, int i12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnDrawFrameListener {
        void onDrawFrame();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnReadyListener {
        void onReady();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnReleasedListener {
        void onReleased();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnSizeChangedListener {
        void onSizeChanged(int i11, int i12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ScreenShotListener {
        void onBitmapAvailable(Bitmap bitmap);
    }

    public GLRender() {
        this.f108157h = new Object();
        this.f108151A = new Runnable() { // from class: com.ksyun.media.streamer.util.gles.GLRender.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                GLRender.this.m114586d();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.f108152B = new GLSurfaceView.EGLContextFactory() { // from class: com.ksyun.media.streamer.util.gles.GLRender.7
            @Override // android.opengl.GLSurfaceView.EGLContextFactory
            public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
                return egl10.eglCreateContext(eGLDisplay, eGLConfig, GLRender.this.f108162m, new int[]{12440, 2, 12344});
            }

            @Override // android.opengl.GLSurfaceView.EGLContextFactory
            public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
                egl10.eglDestroyContext(eGLDisplay, eGLContext);
                GLRender.this.f108163n = EGL10.EGL_NO_CONTEXT;
            }
        };
        this.f108153C = new GLSurfaceView.EGLConfigChooser() { // from class: com.ksyun.media.streamer.util.gles.GLRender.8
            @Override // android.opengl.GLSurfaceView.EGLConfigChooser
            public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (egl10.eglChooseConfig(eGLDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, eGLConfigArr, 1, new int[1])) {
                    return eGLConfigArr[0];
                }
                Log.w("GLRender", "unable to find RGB8888 / 2 EGLConfig");
                return null;
            }
        };
        this.f108154D = new GLSurfaceView.Renderer() { // from class: com.ksyun.media.streamer.util.gles.GLRender.9
            @Override // android.opengl.GLSurfaceView.Renderer
            public void onDrawFrame(GL10 gl10) {
                GLRender.this.m114580b();
            }

            @Override // android.opengl.GLSurfaceView.Renderer
            public void onSurfaceChanged(GL10 gl10, int i11, int i12) {
                GLRender.this.m114573a(i11, i12);
            }

            @Override // android.opengl.GLSurfaceView.Renderer
            public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
                GLRender.this.m114572a();
            }
        };
        this.f108155E = new TextureView.SurfaceTextureListener() { // from class: com.ksyun.media.streamer.util.gles.GLRender.2
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
                Log.d("GLRender", "onSurfaceTextureAvailable " + i11 + "x" + i12);
                if (GLRender.this.f108156g == null || GLRender.this.f108158i != null) {
                    return;
                }
                GLRender.this.m114588e();
                GLRender.this.f108159j.sendMessage(Message.obtain(GLRender.this.f108159j, 0, surfaceTexture));
                GLRender.this.f108159j.sendMessage(Message.obtain(GLRender.this.f108159j, 1, i11, i12));
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                Log.d("GLRender", "onSurfaceTextureDestroyed");
                if (GLRender.this.f108156g == null || surfaceTexture != GLRender.this.f108156g.getSurfaceTexture()) {
                    surfaceTexture.release();
                    return false;
                }
                GLRender.this.m114581b(surfaceTexture);
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
                Log.d("GLRender", "onSurfaceTextureSizeChanged " + i11 + "x" + i12);
                if (GLRender.this.f108156g == null || surfaceTexture != GLRender.this.f108156g.getSurfaceTexture()) {
                    return;
                }
                GLRender.this.f108159j.sendMessage(Message.obtain(GLRender.this.f108159j, 1, i11, i12));
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        };
        this.f108165p = new AtomicInteger(2);
        this.f108168s = new LinkedList<>();
        this.f108169t = new LinkedList<>();
        this.f108170u = new LinkedList<>();
        this.f108171v = new LinkedList<>();
        this.f108172w = new LinkedList<>();
        this.f108173x = new LinkedList<>();
        this.f108174y = new LinkedList<>();
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        this.f108162m = eGLContext;
        this.f108163n = eGLContext;
        this.f108164o = EGL14.EGL_NO_CONTEXT;
        this.f108175z = new FboManager();
    }

    @Deprecated
    public void addListener(final GLRenderListener gLRenderListener) {
        synchronized (this.f108168s) {
            try {
                if (!this.f108168s.contains(gLRenderListener)) {
                    if (this.f108165p.get() == 1) {
                        queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.util.gles.GLRender.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                gLRenderListener.onReady();
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    }
                    this.f108168s.add(gLRenderListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void init(int i11, int i12) {
        release();
        this.f108165p.set(0);
        m114588e();
        this.f108159j.sendMessage(Message.obtain(this.f108159j, 0, i11, i12));
        this.f108159j.sendMessage(Message.obtain(this.f108159j, 1, i11, i12));
    }

    @Deprecated
    public void removeListener(GLRenderListener gLRenderListener) {
        synchronized (this.f108168s) {
            this.f108168s.remove(gLRenderListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m114585c() {
        this.f108164o = EGL14.EGL_NO_CONTEXT;
        this.f108165p.set(2);
        synchronized (this.f108168s) {
            try {
                Iterator<GLRenderListener> it = this.f108168s.iterator();
                while (it.hasNext()) {
                    it.next().onReleased();
                }
            } finally {
            }
        }
        synchronized (this.f108172w) {
            try {
                Iterator<OnReleasedListener> it2 = this.f108172w.iterator();
                while (it2.hasNext()) {
                    it2.next().onReleased();
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m114586d() {
        Runnable first;
        while (true) {
            synchronized (this.f108174y) {
                try {
                    if (this.f108174y.isEmpty()) {
                        return;
                    }
                    first = this.f108174y.getFirst();
                    this.f108174y.removeFirst();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            first.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m114588e() {
        synchronized (this.f108157h) {
            try {
                if (this.f108158i == null) {
                    HandlerThread handlerThread = new HandlerThread("GLThread");
                    this.f108158i = handlerThread;
                    handlerThread.start();
                    this.f108159j = new Handler(this.f108158i.getLooper(), new Handler.Callback() { // from class: com.ksyun.media.streamer.util.gles.GLRender.10
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            int i11 = message.what;
                            if (i11 == 0) {
                                GLRender.this.m114575a((SurfaceTexture) message.obj, message.arg1, message.arg2);
                                GLRender.this.m114572a();
                            } else if (i11 == 1) {
                                GLRender.this.m114573a(message.arg1, message.arg2);
                            } else if (i11 == 2) {
                                GLRender.this.m114580b();
                                GLRender.this.f108161l.m114620e();
                            } else if (i11 == 3) {
                                GLRender.this.m114585c();
                                GLRender.this.m114574a((SurfaceTexture) message.obj);
                                GLRender.this.f108158i.quit();
                            }
                            return true;
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Object getCurrentView() {
        GLSurfaceView gLSurfaceView = this.f108167r;
        if (gLSurfaceView != null) {
            return gLSurfaceView;
        }
        TextureView textureView = this.f108156g;
        if (textureView != null) {
            return textureView;
        }
        return null;
    }

    public EGLContext getEGL10Context() {
        return this.f108163n;
    }

    public android.opengl.EGLContext getEGLContext() {
        return this.f108164o;
    }

    public FboManager getFboManager() {
        return this.f108175z;
    }

    public int getState() {
        return this.f108165p.get();
    }

    public int getViewType() {
        GLSurfaceView gLSurfaceView = this.f108167r;
        if (gLSurfaceView == null && this.f108156g == null && this.f108158i == null) {
            return 0;
        }
        if (gLSurfaceView != null) {
            return 1;
        }
        return this.f108156g != null ? 2 : 3;
    }

    public boolean isGLRenderThread() {
        return this.f108166q == Thread.currentThread().getId();
    }

    public void onPause() {
        if (this.f108167r != null) {
            this.f108165p.set(2);
            this.f108167r.queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.util.gles.GLRender.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    GLRender.this.m114585c();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            this.f108167r.onPause();
        }
    }

    public void onResume() {
        if (this.f108165p.get() == 2) {
            this.f108165p.set(0);
        }
        GLSurfaceView gLSurfaceView = this.f108167r;
        if (gLSurfaceView != null) {
            gLSurfaceView.onResume();
        }
    }

    public void queueDrawFrameAppends(Runnable runnable) {
        if (this.f108165p.get() == 1) {
            synchronized (this.f108174y) {
                this.f108174y.add(runnable);
            }
        }
    }

    public void queueEvent(Runnable runnable) {
        if (this.f108165p.get() == 0) {
            Log.d("GLRender", "glContext not ready, queue event:" + runnable);
            synchronized (this.f108173x) {
                this.f108173x.add(runnable);
            }
            return;
        }
        if (this.f108165p.get() != 1) {
            Log.d("GLRender", "glContext lost, drop event:" + runnable);
            return;
        }
        GLSurfaceView gLSurfaceView = this.f108167r;
        if (gLSurfaceView != null) {
            gLSurfaceView.queueEvent(runnable);
            this.f108167r.queueEvent(this.f108151A);
            return;
        }
        Handler handler = this.f108159j;
        if (handler != null) {
            handler.post(runnable);
            this.f108159j.post(this.f108151A);
        }
    }

    public void release() {
        if (this.f108167r != null && this.f108165p.get() == 1) {
            this.f108167r.queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.util.gles.GLRender.5
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    GLRender.this.m114585c();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            this.f108167r.onPause();
        }
        this.f108167r = null;
        this.f108156g = null;
        this.f108165p.set(2);
        m114581b((SurfaceTexture) null);
    }

    public void requestRender() {
        if (this.f108165p.get() != 1) {
            return;
        }
        GLSurfaceView gLSurfaceView = this.f108167r;
        if (gLSurfaceView != null) {
            gLSurfaceView.requestRender();
        }
        Handler handler = this.f108159j;
        if (handler != null) {
            handler.sendEmptyMessage(2);
        }
    }

    public void setInitEGL10Context(EGLContext eGLContext) {
        this.f108162m = eGLContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m114580b() {
        synchronized (this.f108173x) {
            try {
                Iterator<Runnable> it = this.f108173x.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                this.f108173x.clear();
            } finally {
            }
        }
        synchronized (this.f108168s) {
            try {
                Iterator<GLRenderListener> it2 = this.f108168s.iterator();
                while (it2.hasNext()) {
                    it2.next().onDrawFrame();
                }
            } finally {
            }
        }
        synchronized (this.f108171v) {
            try {
                Iterator<OnDrawFrameListener> it3 = this.f108171v.iterator();
                while (it3.hasNext()) {
                    it3.next().onDrawFrame();
                }
            } finally {
            }
        }
        m114586d();
    }

    public void removeListener(OnReadyListener onReadyListener) {
        synchronized (this.f108169t) {
            this.f108169t.remove(onReadyListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114572a() {
        this.f108166q = Thread.currentThread().getId();
        this.f108175z.init();
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        this.f108163n = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
        this.f108164o = EGL14.eglGetCurrentContext();
        this.f108165p.set(1);
        synchronized (this.f108173x) {
            try {
                Iterator<Runnable> it = this.f108173x.iterator();
                while (it.hasNext()) {
                    queueEvent(it.next());
                }
                this.f108173x.clear();
            } finally {
            }
        }
        synchronized (this.f108168s) {
            try {
                Iterator<GLRenderListener> it2 = this.f108168s.iterator();
                while (it2.hasNext()) {
                    it2.next().onReady();
                }
            } finally {
            }
        }
        synchronized (this.f108169t) {
            try {
                Iterator<OnReadyListener> it3 = this.f108169t.iterator();
                while (it3.hasNext()) {
                    it3.next().onReady();
                }
            } finally {
            }
        }
    }

    public void addListener(final OnReadyListener onReadyListener) {
        synchronized (this.f108169t) {
            try {
                if (!this.f108169t.contains(onReadyListener)) {
                    if (this.f108165p.get() == 1) {
                        queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.util.gles.GLRender.3
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                onReadyListener.onReady();
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    }
                    this.f108169t.add(onReadyListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void removeListener(OnSizeChangedListener onSizeChangedListener) {
        synchronized (this.f108170u) {
            this.f108170u.remove(onSizeChangedListener);
        }
    }

    public void init(GLSurfaceView gLSurfaceView) {
        if (gLSurfaceView == this.f108167r) {
            return;
        }
        release();
        this.f108165p.set(0);
        try {
            gLSurfaceView.setEGLConfigChooser(this.f108153C);
            gLSurfaceView.setEGLContextFactory(this.f108152B);
            gLSurfaceView.setEGLContextClientVersion(2);
            gLSurfaceView.setRenderer(this.f108154D);
            gLSurfaceView.setRenderMode(0);
        } catch (Exception unused) {
        }
        this.f108167r = gLSurfaceView;
        StatsLogReport.getInstance().updateFunctionPoint(StatsConstant.FUNCTION_GLSURFACE);
    }

    public void removeListener(OnDrawFrameListener onDrawFrameListener) {
        synchronized (this.f108171v) {
            this.f108171v.remove(onDrawFrameListener);
        }
    }

    public void addListener(OnSizeChangedListener onSizeChangedListener) {
        synchronized (this.f108170u) {
            try {
                if (!this.f108170u.contains(onSizeChangedListener)) {
                    this.f108170u.add(onSizeChangedListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void removeListener(OnReleasedListener onReleasedListener) {
        synchronized (this.f108172w) {
            this.f108172w.remove(onReleasedListener);
        }
    }

    public void addListener(OnDrawFrameListener onDrawFrameListener) {
        synchronized (this.f108171v) {
            try {
                if (!this.f108171v.contains(onDrawFrameListener)) {
                    this.f108171v.add(onDrawFrameListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void init(TextureView textureView) {
        if (textureView == this.f108156g) {
            return;
        }
        release();
        this.f108165p.set(0);
        textureView.setSurfaceTextureListener(this.f108155E);
        this.f108156g = textureView;
        if (textureView.getSurfaceTexture() != null) {
            Log.d("GLRender", "TextureView already initialized");
            m114588e();
            this.f108159j.sendMessage(Message.obtain(this.f108159j, 0, textureView.getSurfaceTexture()));
            this.f108159j.sendMessage(Message.obtain(this.f108159j, 1, textureView.getWidth(), textureView.getHeight()));
        }
        StatsLogReport.getInstance().updateFunctionPoint(StatsConstant.FUNCTION_TEXTUREVIEW);
    }

    public GLRender(EGLContext eGLContext) {
        this();
        this.f108162m = eGLContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public void m114581b(SurfaceTexture surfaceTexture) {
        synchronized (this.f108157h) {
            if (this.f108158i != null) {
                this.f108159j.removeCallbacksAndMessages(null);
                this.f108159j.sendMessage(Message.obtain(this.f108159j, 3, surfaceTexture));
                try {
                    try {
                        this.f108158i.join();
                    } catch (InterruptedException unused) {
                        Log.d("GLRender", "GLThread Interrupted!");
                    }
                } finally {
                    this.f108158i = null;
                    this.f108159j = null;
                }
            } else if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public void addListener(OnReleasedListener onReleasedListener) {
        synchronized (this.f108172w) {
            try {
                if (!this.f108172w.contains(onReleasedListener)) {
                    this.f108172w.add(onReleasedListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114573a(int i11, int i12) {
        GLES20.glViewport(0, 0, i11, i12);
        synchronized (this.f108168s) {
            try {
                Iterator<GLRenderListener> it = this.f108168s.iterator();
                while (it.hasNext()) {
                    it.next().onSizeChanged(i11, i12);
                }
            } finally {
            }
        }
        synchronized (this.f108170u) {
            try {
                Iterator<OnSizeChangedListener> it2 = this.f108170u.iterator();
                while (it2.hasNext()) {
                    it2.next().onSizeChanged(i11, i12);
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114575a(SurfaceTexture surfaceTexture, int i11, int i12) {
        C28443a c28443a = new C28443a(this.f108162m, 0);
        this.f108160k = c28443a;
        if (surfaceTexture != null) {
            this.f108161l = new C28445c(c28443a, surfaceTexture);
        } else {
            this.f108161l = new C28445c(c28443a, i11, i12);
        }
        this.f108161l.m114619d();
        GLES20.glViewport(0, 0, this.f108161l.m114613a(), this.f108161l.m114617b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114574a(SurfaceTexture surfaceTexture) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        C28445c c28445c = this.f108161l;
        if (c28445c != null) {
            c28445c.m114622f();
            this.f108161l = null;
        }
        C28443a c28443a = this.f108160k;
        if (c28443a != null) {
            c28443a.m114605a();
            this.f108160k = null;
        }
    }
}
