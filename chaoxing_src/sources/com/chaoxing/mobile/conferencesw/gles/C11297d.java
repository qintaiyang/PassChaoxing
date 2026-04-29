package com.chaoxing.mobile.conferencesw.gles;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import android.view.TextureView;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.gles.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11297d {

    /* renamed from: A */
    public static final int f38220A = 2;

    /* renamed from: B */
    public static final int f38221B = 3;

    /* renamed from: C */
    public static final int f38222C = 30;

    /* renamed from: t */
    public static final String f38223t = "GLRender";

    /* renamed from: u */
    public static final boolean f38224u = true;

    /* renamed from: v */
    public static final int f38225v = 0;

    /* renamed from: w */
    public static final int f38226w = 1;

    /* renamed from: x */
    public static final int f38227x = 2;

    /* renamed from: y */
    public static final int f38228y = 0;

    /* renamed from: z */
    public static final int f38229z = 1;

    /* renamed from: a */
    public HandlerThread f38230a;

    /* renamed from: b */
    public Handler f38231b;

    /* renamed from: c */
    public TextureView f38232c;

    /* renamed from: d */
    public C11295b f38233d;

    /* renamed from: e */
    public C11303j f38234e;

    /* renamed from: f */
    public EGLContext f38235f;

    /* renamed from: g */
    public GLSurfaceView f38236g;

    /* renamed from: h */
    public AtomicInteger f38237h;

    /* renamed from: i */
    public long f38238i;

    /* renamed from: j */
    public LinkedList<f> f38239j;

    /* renamed from: l */
    public LinkedList<Runnable> f38241l;

    /* renamed from: n */
    public LinkedList<Runnable> f38243n;

    /* renamed from: p */
    public long f38245p;

    /* renamed from: k */
    public final Object f38240k = new Object();

    /* renamed from: m */
    public final Object f38242m = new Object();

    /* renamed from: o */
    public final Object f38244o = new Object();

    /* renamed from: q */
    public Runnable f38246q = new a();

    /* renamed from: r */
    public GLSurfaceView.Renderer f38247r = new b();

    /* renamed from: s */
    public TextureView.SurfaceTextureListener f38248s = new c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.gles.d$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C11297d.this.m43268n();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.gles.d$b */
    public class b implements GLSurfaceView.Renderer {
        public b() {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl2) {
            C11297d.this.m43270p();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl2, int width, int height) {
            C11297d.this.m43264I(width, height);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl2, EGLConfig config) {
            C11297d.this.m43265J(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.gles.d$c */
    public class c implements TextureView.SurfaceTextureListener {
        public c() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            C6335d.m22919d().mo22905d(C11297d.f38223t, "onSurfaceTextureAvailable " + surface + " " + width + " " + height);
            C11297d.this.m43276v();
            C11297d.this.f38231b.sendMessage(Message.obtain(C11297d.this.f38231b, 0, surface));
            C11297d.this.f38231b.sendMessage(Message.obtain(C11297d.this.f38231b, 1, width, height));
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture st2) {
            C6335d.m22919d().mo22905d(C11297d.f38223t, "onSurfaceTextureDestroyed " + st2);
            C11297d.this.m43259D(st2);
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
            C6335d.m22919d().mo22905d(C11297d.f38223t, "onSurfaceTextureSizeChanged " + surface + " " + width + " " + height);
            C11297d.this.f38231b.sendMessage(Message.obtain(C11297d.this.f38231b, 1, width, height));
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture st2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.gles.d$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C11297d.this.m43258C();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.gles.d$e */
    public class e implements Handler.Callback {
        public e() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) {
            int i11 = msg.what;
            if (i11 == 0) {
                C11297d.this.m43280z((SurfaceTexture) msg.obj, msg.arg1, msg.arg2);
                C11297d.this.m43265J(true);
            } else if (i11 == 1) {
                C11297d.this.m43264I(msg.arg1, msg.arg2);
            } else if (i11 == 2) {
                C11297d.this.m43270p();
                C11297d.this.f38234e.m43243j();
            } else if (i11 == 3) {
                C11297d.this.m43260E();
                C11297d.this.m43261F((SurfaceTexture) msg.obj);
                C11297d.this.f38230a.quit();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.gles.d$f */
    public interface f {
        void onDrawFrame();

        void onReady();

        void onReleased();

        void onSizeChanged(int width, int height);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.gles.d$g */
    public interface g {
        void onBitmapAvailable(Bitmap screenshot);
    }

    public C11297d() {
        m43269o(EGL14.EGL_NO_CONTEXT);
    }

    /* renamed from: I */
    public final void m43264I(int width, int height) {
        GLES20.glViewport(0, 0, width, height);
        synchronized (this.f38240k) {
            try {
                Iterator<f> it = this.f38239j.iterator();
                while (it.hasNext()) {
                    it.next().onSizeChanged(width, height);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: A */
    public void m43256A(Runnable runnable) {
        if (this.f38237h.get() == 1) {
            synchronized (this.f38244o) {
                this.f38243n.add(runnable);
            }
        }
    }

    /* renamed from: B */
    public void m43257B(Runnable runnable) {
        if (this.f38237h.get() == 0) {
            C6335d.m22919d().mo22905d(f38223t, "glContext not ready, queue event: " + runnable);
            synchronized (this.f38242m) {
                this.f38241l.add(runnable);
            }
            return;
        }
        if (this.f38237h.get() != 1) {
            C6335d.m22919d().mo22905d(f38223t, "glContext lost, drop event: " + runnable);
            return;
        }
        GLSurfaceView gLSurfaceView = this.f38236g;
        if (gLSurfaceView != null) {
            gLSurfaceView.queueEvent(runnable);
            this.f38236g.queueEvent(this.f38246q);
            return;
        }
        Handler handler = this.f38231b;
        if (handler != null) {
            handler.post(runnable);
            this.f38231b.post(this.f38246q);
        }
    }

    /* renamed from: C */
    public void m43258C() {
        if (this.f38232c == null && this.f38236g == null && this.f38230a != null) {
            this.f38237h.set(2);
            m43259D(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D */
    public final void m43259D(SurfaceTexture surfaceTexture) {
        if (this.f38230a != null) {
            this.f38231b.removeCallbacksAndMessages(null);
            this.f38231b.sendMessage(Message.obtain(this.f38231b, 3, surfaceTexture));
            try {
                try {
                    this.f38230a.join();
                } catch (InterruptedException e11) {
                    Log.d(f38223t, "quit " + Log.getStackTraceString(e11));
                }
            } finally {
                this.f38230a = null;
                this.f38231b = null;
            }
        }
    }

    /* renamed from: E */
    public final void m43260E() {
        this.f38235f = EGL14.EGL_NO_CONTEXT;
        this.f38237h.set(2);
        synchronized (this.f38240k) {
            try {
                Iterator<f> it = this.f38239j.iterator();
                while (it.hasNext()) {
                    it.next().onReleased();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: F */
    public final void m43261F(SurfaceTexture st2) {
        if (st2 != null) {
            st2.release();
        }
        C11303j c11303j = this.f38234e;
        if (c11303j != null) {
            c11303j.m43296l();
            this.f38234e = null;
        }
        C11295b c11295b = this.f38233d;
        if (c11295b != null) {
            c11295b.m43230l();
            this.f38233d = null;
        }
    }

    /* renamed from: G */
    public void m43262G(f listener) {
        synchronized (this.f38240k) {
            this.f38239j.remove(listener);
        }
    }

    /* renamed from: J */
    public final void m43265J(boolean reInitCtx) {
        this.f38237h.set(1);
        this.f38238i = Thread.currentThread().getId();
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        if (reInitCtx) {
            this.f38235f = EGL14.eglGetCurrentContext();
        }
        synchronized (this.f38240k) {
            try {
                Iterator<f> it = this.f38239j.iterator();
                while (it.hasNext()) {
                    it.next().onReady();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: K */
    public void m43266K(int width, int height) {
        this.f38231b.sendMessage(Message.obtain(this.f38231b, 1, width, height));
    }

    /* renamed from: m */
    public void m43267m(f listener) {
        synchronized (this.f38240k) {
            try {
                if (!this.f38239j.contains(listener)) {
                    this.f38239j.add(listener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: n */
    public final void m43268n() {
        Runnable first;
        while (true) {
            synchronized (this.f38244o) {
                try {
                    if (this.f38243n.isEmpty()) {
                        return;
                    }
                    first = this.f38243n.getFirst();
                    this.f38243n.removeFirst();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            first.run();
        }
    }

    /* renamed from: o */
    public final void m43269o(EGLContext ctx) {
        this.f38237h = new AtomicInteger(2);
        this.f38239j = new LinkedList<>();
        this.f38241l = new LinkedList<>();
        this.f38243n = new LinkedList<>();
        this.f38235f = ctx;
    }

    /* renamed from: p */
    public final void m43270p() {
        synchronized (this.f38242m) {
            Iterator<Runnable> it = this.f38241l.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            this.f38241l.clear();
        }
        synchronized (this.f38240k) {
            Iterator<f> it2 = this.f38239j.iterator();
            while (it2.hasNext()) {
                it2.next().onDrawFrame();
            }
        }
        m43268n();
    }

    /* renamed from: q */
    public EGLContext m43271q() {
        return this.f38235f;
    }

    /* renamed from: r */
    public int m43272r() {
        return this.f38237h.get();
    }

    /* renamed from: s */
    public void m43273s(int width, int height) {
        this.f38237h.set(0);
        m43276v();
        this.f38231b.sendMessage(Message.obtain(this.f38231b, 0, width, height));
        this.f38231b.sendMessage(Message.obtain(this.f38231b, 1, width, height));
    }

    /* renamed from: t */
    public void m43274t(GLSurfaceView sv2) {
        this.f38237h.set(0);
        sv2.setEGLContextClientVersion(2);
        sv2.setRenderer(this.f38247r);
        sv2.setRenderMode(0);
        this.f38236g = sv2;
    }

    /* renamed from: u */
    public void m43275u(TextureView tv2) {
        this.f38237h.set(0);
        tv2.setSurfaceTextureListener(this.f38248s);
        this.f38232c = tv2;
    }

    /* renamed from: v */
    public final void m43276v() {
        if (this.f38230a == null) {
            HandlerThread handlerThread = new HandlerThread("MyGLThread");
            this.f38230a = handlerThread;
            handlerThread.start();
            this.f38231b = new Handler(this.f38230a.getLooper(), new e());
        }
    }

    /* renamed from: w */
    public boolean m43277w() {
        return this.f38238i == Thread.currentThread().getId();
    }

    /* renamed from: x */
    public void m43278x() {
        if (this.f38236g != null) {
            this.f38237h.set(2);
            this.f38236g.queueEvent(new d());
            this.f38236g.onPause();
        }
    }

    /* renamed from: y */
    public void m43279y() {
        if (this.f38237h.get() == 2) {
            this.f38237h.set(0);
        }
        GLSurfaceView gLSurfaceView = this.f38236g;
        if (gLSurfaceView != null) {
            gLSurfaceView.onResume();
        }
    }

    /* renamed from: z */
    public final void m43280z(SurfaceTexture st2, int width, int height) {
        C11295b c11295b = new C11295b(this.f38235f, 0);
        this.f38233d = c11295b;
        if (st2 != null) {
            this.f38234e = new C11303j(c11295b, st2);
        } else {
            this.f38234e = new C11303j(c11295b, width, height);
        }
        this.f38234e.m43238e();
        GLES20.glViewport(0, 0, this.f38234e.m43237d(), this.f38234e.m43236c());
    }

    /* renamed from: H */
    public void m43263H() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f38245p < 33) {
            C6335d.m22919d().mo22910v(f38223t, "drawing too often, drop this frame... ");
            return;
        }
        this.f38245p = jCurrentTimeMillis;
        GLSurfaceView gLSurfaceView = this.f38236g;
        if (gLSurfaceView != null) {
            gLSurfaceView.requestRender();
        }
        Handler handler = this.f38231b;
        if (handler != null) {
            handler.sendEmptyMessage(2);
        }
    }

    public C11297d(EGLContext ctx) {
        m43269o(ctx);
    }
}
