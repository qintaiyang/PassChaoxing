package com.baidu.platform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.baidu.platform.comapi.util.EglConfigUtils;
import com.baidu.platform.p195gl.GLThreadShareLock;
import com.heytap.mcssdk.constant.MessageConstant;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.IntBuffer;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class GLTextureView extends TextureView implements TextureView.SurfaceTextureListener {
    public static final int DEBUG_CHECK_GL_ERROR = 1;
    public static final int DEBUG_LOG_GL_CALLS = 2;
    public static final int RENDERMODE_CONTINUOUSLY = 1;
    public static final int RENDERMODE_WHEN_DIRTY = 0;

    /* renamed from: a */
    private static final C5167h f14740a = new C5167h(null);

    /* renamed from: b */
    private int f14741b;

    /* renamed from: c */
    private final View.OnLayoutChangeListener f14742c;

    /* renamed from: d */
    private final WeakReference<GLTextureView> f14743d;

    /* renamed from: e */
    private C5166g f14744e;

    /* renamed from: f */
    private SurfaceRenderer f14745f;

    /* renamed from: g */
    private boolean f14746g;

    /* renamed from: h */
    private GLSurfaceView.EGLConfigChooser f14747h;

    /* renamed from: i */
    private GLSurfaceView.EGLContextFactory f14748i;

    /* renamed from: j */
    private GLSurfaceView.EGLWindowSurfaceFactory f14749j;

    /* renamed from: k */
    private GLSurfaceView.GLWrapper f14750k;

    /* renamed from: l */
    private int f14751l;

    /* renamed from: m */
    private int f14752m;

    /* renamed from: n */
    private boolean f14753n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.GLTextureView$a */
    public class ViewOnLayoutChangeListenerC5160a implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC5160a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            GLTextureView gLTextureView = GLTextureView.this;
            gLTextureView.onSurfaceTextureSizeChanged(gLTextureView.getSurfaceTexture(), i13 - i11, i14 - i12);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.GLTextureView$b */
    public abstract class AbstractC5161b implements GLSurfaceView.EGLConfigChooser {

        /* renamed from: a */
        protected int[] f14755a;

        /* renamed from: a */
        private int[] m16269a(int[] iArr) {
            if (GLTextureView.this.f14752m != 2 && GLTextureView.this.f14752m != 3) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i11 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            iArr2[i11] = 12352;
            if (GLTextureView.this.f14752m == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        /* renamed from: a */
        public abstract EGLConfig mo16270a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f14755a, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i11 = iArr[0];
            if (i11 <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i11];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f14755a, eGLConfigArr, i11, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig eGLConfigMo16270a = mo16270a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigMo16270a != null) {
                return eGLConfigMo16270a;
            }
            throw new IllegalArgumentException("No config chosen");
        }

        public AbstractC5161b(int[] iArr) {
            this.f14755a = m16269a(iArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.GLTextureView$e */
    public static class C5164e implements GLSurfaceView.EGLWindowSurfaceFactory {
        private C5164e() {
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e11) {
                Log.e("GLTextureView", "eglCreateWindowSurface", e11);
                return null;
            }
        }

        public /* synthetic */ C5164e(ViewOnLayoutChangeListenerC5160a viewOnLayoutChangeListenerC5160a) {
            this();
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.GLTextureView$f */
    public static class C5165f {

        /* renamed from: a */
        private WeakReference<GLTextureView> f14768a;

        /* renamed from: b */
        EGL10 f14769b;

        /* renamed from: c */
        EGLDisplay f14770c;

        /* renamed from: d */
        EGLSurface f14771d;

        /* renamed from: e */
        EGLConfig f14772e;

        /* renamed from: f */
        EGLContext f14773f;

        /* renamed from: a */
        public static void m16274a(String str, String str2, int i11) {
        }

        /* renamed from: b */
        public boolean m16278b() {
            Log.w("EglHelper", "createSurface()  tid=" + Thread.currentThread().getId());
            if (this.f14769b == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.f14770c == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.f14772e == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            m16276d();
            GLTextureView gLTextureView = this.f14768a.get();
            if (gLTextureView != null) {
                this.f14771d = gLTextureView.f14749j.createWindowSurface(this.f14769b, this.f14770c, this.f14772e, gLTextureView.getSurfaceTexture());
            } else {
                this.f14771d = null;
            }
            EGLSurface eGLSurface = this.f14771d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f14769b.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f14769b.eglMakeCurrent(this.f14770c, eGLSurface, eGLSurface, this.f14773f)) {
                return true;
            }
            m16274a("EGLHelper", "eglMakeCurrent", this.f14769b.eglGetError());
            return false;
        }

        /* renamed from: d */
        private void m16276d() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.f14771d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f14769b.eglMakeCurrent(this.f14770c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            GLTextureView gLTextureView = this.f14768a.get();
            if (gLTextureView != null) {
                gLTextureView.f14749j.destroySurface(this.f14769b, this.f14770c, this.f14771d);
            }
            this.f14771d = null;
        }

        /* renamed from: a */
        public GL m16277a() {
            GL gl2 = this.f14773f.getGL();
            GLTextureView gLTextureView = this.f14768a.get();
            if (gLTextureView == null) {
                return gl2;
            }
            if (gLTextureView.f14750k != null) {
                gl2 = gLTextureView.f14750k.wrap(gl2);
            }
            if ((gLTextureView.f14751l & 3) != 0) {
                return GLDebugHelper.wrap(gl2, (gLTextureView.f14751l & 1) == 0 ? 0 : 1, (gLTextureView.f14751l & 2) != 0 ? new C5168i() : null);
            }
            return gl2;
        }

        /* renamed from: c */
        public void m16279c() {
            Log.w("EglHelper", "destroySurface()  tid=" + Thread.currentThread().getId());
            m16276d();
        }

        /* renamed from: e */
        public void m16280e() {
            Log.w("EglHelper", "finish() tid=" + Thread.currentThread().getId());
            if (this.f14773f != null) {
                GLTextureView gLTextureView = this.f14768a.get();
                if (gLTextureView != null) {
                    gLTextureView.f14748i.destroyContext(this.f14769b, this.f14770c, this.f14773f);
                }
                this.f14773f = null;
            }
            EGLDisplay eGLDisplay = this.f14770c;
            if (eGLDisplay != null) {
                this.f14769b.eglTerminate(eGLDisplay);
                this.f14770c = null;
            }
        }

        /* renamed from: f */
        public void m16281f() {
            Log.w("EglHelper", "start() tid=" + Thread.currentThread().getId());
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f14769b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f14770c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            }
            if (!this.f14769b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                throw new RuntimeException("eglInitialize failed");
            }
            GLTextureView gLTextureView = this.f14768a.get();
            if (gLTextureView == null) {
                this.f14772e = null;
                this.f14773f = null;
            } else {
                this.f14772e = gLTextureView.f14747h.chooseConfig(this.f14769b, this.f14770c);
                this.f14773f = gLTextureView.f14748i.createContext(this.f14769b, this.f14770c, this.f14772e);
            }
            EGLContext eGLContext = this.f14773f;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f14773f = null;
                m16273a("createContext");
            }
            Log.w("EglHelper", "createContext " + this.f14773f + " tid=" + Thread.currentThread().getId());
            this.f14771d = null;
        }

        /* renamed from: g */
        public int m16282g() {
            return !this.f14769b.eglSwapBuffers(this.f14770c, this.f14771d) ? this.f14769b.eglGetError() : MessageConstant.CommandId.COMMAND_BASE;
        }

        public C5165f(WeakReference<GLTextureView> weakReference) {
            this.f14768a = weakReference;
        }

        /* renamed from: a */
        private void m16273a(String str) {
            m16275b(str, this.f14769b.eglGetError());
        }

        /* renamed from: a */
        public static String m16272a(String str, int i11) {
            return str + " EGL failed code: " + i11;
        }

        /* renamed from: b */
        public static void m16275b(String str, int i11) {
            throw new RuntimeException(m16272a(str, i11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.GLTextureView$g */
    public static class C5166g extends Thread {

        /* renamed from: a */
        private boolean f14774a;

        /* renamed from: b */
        private boolean f14775b;

        /* renamed from: c */
        private boolean f14776c;

        /* renamed from: d */
        private boolean f14777d;

        /* renamed from: e */
        private boolean f14778e;

        /* renamed from: f */
        private boolean f14779f;

        /* renamed from: g */
        private boolean f14780g;

        /* renamed from: h */
        private boolean f14781h;

        /* renamed from: i */
        private boolean f14782i;

        /* renamed from: j */
        private boolean f14783j;

        /* renamed from: o */
        private boolean f14788o;

        /* renamed from: r */
        private C5165f f14791r;

        /* renamed from: s */
        private WeakReference<GLTextureView> f14792s;

        /* renamed from: p */
        private ArrayList<Runnable> f14789p = new ArrayList<>();

        /* renamed from: q */
        private boolean f14790q = true;

        /* renamed from: k */
        private int f14784k = 0;

        /* renamed from: l */
        private int f14785l = 0;

        /* renamed from: n */
        private boolean f14787n = true;

        /* renamed from: m */
        private int f14786m = 1;

        /* renamed from: h */
        public void m16296h() {
            this.f14783j = true;
            GLThreadShareLock.LOCK.notifyAll();
        }

        /* JADX WARN: Removed duplicated region for block: B:160:0x0378  */
        /* JADX WARN: Removed duplicated region for block: B:163:0x0381 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:166:0x0390 A[Catch: all -> 0x0263, TryCatch #2 {all -> 0x0263, blocks: (B:4:0x001c, B:5:0x001e, B:106:0x025b, B:110:0x0268, B:112:0x0279, B:113:0x027b, B:120:0x028a, B:123:0x028e, B:126:0x02a4, B:128:0x02b7, B:135:0x02da, B:137:0x0308, B:139:0x0310, B:141:0x031e, B:143:0x032c, B:147:0x033a, B:148:0x0345, B:155:0x0352, B:157:0x0357, B:161:0x0379, B:164:0x0383, B:166:0x0390, B:167:0x0392, B:173:0x039a, B:178:0x03b1, B:150:0x0347, B:151:0x034c, B:6:0x001f, B:8:0x0023, B:19:0x0035, B:21:0x003d, B:104:0x0258, B:22:0x004b, B:24:0x0051, B:26:0x005d, B:28:0x008c, B:31:0x0093, B:33:0x00b8, B:36:0x00c4, B:39:0x00cb, B:42:0x00ee, B:44:0x00f2, B:46:0x00fc, B:48:0x0102, B:50:0x010c, B:52:0x0112, B:54:0x012d, B:56:0x0137, B:58:0x013f, B:59:0x0158, B:61:0x015c, B:64:0x0163, B:66:0x0180, B:67:0x0183, B:68:0x018e, B:70:0x0192, B:73:0x0199, B:76:0x01bf, B:77:0x01e2, B:79:0x01e8, B:83:0x01f0, B:85:0x01fa, B:87:0x0200, B:89:0x020a, B:90:0x0211, B:91:0x0212, B:93:0x0216, B:95:0x021a, B:96:0x0220, B:98:0x0224, B:100:0x0228, B:102:0x022f, B:103:0x024e, B:176:0x03a3, B:168:0x0393, B:169:0x0396, B:115:0x027d, B:116:0x0282), top: B:190:0x001c, inners: #0, #1, #3, #4 }] */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m16284c() throws InterruptedException {
            GL10 gl10;
            GL10 gl102;
            boolean z11;
            int fps;
            GL10 gl103;
            long jCurrentTimeMillis;
            long j11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            GLTextureView gLTextureView;
            C5166g c5166g = this;
            c5166g.f14791r = new C5165f(c5166g.f14792s);
            c5166g.f14781h = false;
            c5166g.f14782i = false;
            boolean z16 = false;
            GL10 gl104 = null;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            boolean z21 = false;
            int i11 = 0;
            int i12 = 0;
            boolean z22 = false;
            boolean z23 = false;
            boolean z24 = false;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (GLThreadShareLock.LOCK) {
                            while (!c5166g.f14774a) {
                                if (c5166g.f14789p.isEmpty()) {
                                    boolean z25 = c5166g.f14777d;
                                    boolean z26 = c5166g.f14776c;
                                    if (z25 != z26) {
                                        c5166g.f14777d = z26;
                                        GLThreadShareLock.LOCK.notifyAll();
                                        z13 = z26;
                                        StringBuilder sb2 = new StringBuilder();
                                        z12 = z16;
                                        sb2.append("mPaused is now ");
                                        sb2.append(c5166g.f14777d);
                                        sb2.append(" tid=");
                                        gl10 = gl104;
                                        sb2.append(c5166g.getId());
                                        Log.i("GLThread", sb2.toString());
                                    } else {
                                        z12 = z16;
                                        gl10 = gl104;
                                        z13 = false;
                                    }
                                    if (c5166g.f14783j) {
                                        Log.i("GLThread", "releasing EGL context because asked to tid=" + c5166g.getId());
                                        c5166g.m16287k();
                                        c5166g.m16286j();
                                        c5166g.f14783j = false;
                                        z24 = true;
                                    }
                                    if (z12) {
                                        c5166g.m16287k();
                                        c5166g.m16286j();
                                        z14 = false;
                                    } else {
                                        z14 = z12;
                                    }
                                    if (z13 && c5166g.f14782i) {
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append("releasing EGL surface because paused tid=");
                                        z15 = z14;
                                        sb3.append(c5166g.getId());
                                        Log.i("GLThread", sb3.toString());
                                        c5166g.m16287k();
                                    } else {
                                        z15 = z14;
                                    }
                                    if (z13 && c5166g.f14781h && ((gLTextureView = c5166g.f14792s.get()) == null || !gLTextureView.f14753n || GLTextureView.f14740a.m16304b())) {
                                        c5166g.m16286j();
                                        Log.i("GLThread", "releasing EGL context because paused tid=" + c5166g.getId());
                                    }
                                    if (z13 && GLTextureView.f14740a.m16305c()) {
                                        c5166g.f14791r.m16280e();
                                        Log.i("GLThread", "terminating EGL because paused tid=" + c5166g.getId());
                                    }
                                    if (!c5166g.f14778e && !c5166g.f14780g) {
                                        Log.i("GLThread", "noticed surfaceView surface lost tid=" + c5166g.getId());
                                        if (c5166g.f14782i) {
                                            c5166g.m16287k();
                                        }
                                        c5166g.f14780g = true;
                                        c5166g.f14779f = false;
                                        GLThreadShareLock.LOCK.notifyAll();
                                    }
                                    if (c5166g.f14778e && c5166g.f14780g) {
                                        Log.i("GLThread", "noticed surfaceView surface acquired tid=" + c5166g.getId());
                                        c5166g.f14780g = false;
                                        GLThreadShareLock.LOCK.notifyAll();
                                    }
                                    if (z23) {
                                        Log.i("GLThread", "sending render notification tid=" + c5166g.getId());
                                        c5166g.f14788o = true;
                                        GLThreadShareLock.LOCK.notifyAll();
                                        z22 = false;
                                        z23 = false;
                                    }
                                    if (c5166g.m16285f()) {
                                        if (!c5166g.f14781h) {
                                            if (z24) {
                                                z24 = false;
                                            } else if (GLTextureView.f14740a.m16306c(c5166g)) {
                                                try {
                                                    c5166g.f14791r.m16281f();
                                                    c5166g.f14781h = true;
                                                    GLThreadShareLock.LOCK.notifyAll();
                                                    z17 = true;
                                                } catch (RuntimeException e11) {
                                                    GLTextureView.f14740a.m16301a(c5166g);
                                                    throw e11;
                                                }
                                            }
                                        }
                                        if (c5166g.f14781h && !c5166g.f14782i) {
                                            c5166g.f14782i = true;
                                            z18 = true;
                                            z19 = true;
                                            z21 = true;
                                        }
                                        if (c5166g.f14782i) {
                                            if (c5166g.f14790q) {
                                                i11 = c5166g.f14784k;
                                                i12 = c5166g.f14785l;
                                                Log.i("GLThread", "noticing that we want render notification tid=" + c5166g.getId());
                                                c5166g.f14790q = false;
                                                z18 = true;
                                                z21 = true;
                                                z22 = true;
                                            }
                                            c5166g.f14787n = false;
                                            GLThreadShareLock.LOCK.notifyAll();
                                            z16 = z15;
                                        }
                                    }
                                    GLThreadShareLock.LOCK.wait();
                                    c5166g = this;
                                    z16 = z15;
                                    gl104 = gl10;
                                } else {
                                    runnableRemove = c5166g.f14789p.remove(0);
                                    gl10 = gl104;
                                }
                            }
                            synchronized (GLThreadShareLock.LOCK) {
                                c5166g.m16287k();
                                c5166g.m16286j();
                            }
                            return;
                        }
                        if (runnableRemove != null) {
                            break;
                        }
                        if (z18) {
                            Log.w("GLThread", "egl createSurface");
                            if (c5166g.f14791r.m16278b()) {
                                z18 = false;
                            } else {
                                Object obj = GLThreadShareLock.LOCK;
                                synchronized (obj) {
                                    c5166g.f14779f = true;
                                    obj.notifyAll();
                                }
                                gl104 = gl10;
                            }
                        }
                        if (z19) {
                            GL10 gl105 = (GL10) c5166g.f14791r.m16277a();
                            GLTextureView.f14740a.m16302a(gl105);
                            gl102 = gl105;
                            z19 = false;
                        } else {
                            gl102 = gl10;
                        }
                        if (z17) {
                            Log.w("GLThread", "onSurfaceCreated");
                            GLTextureView gLTextureView2 = c5166g.f14792s.get();
                            if (gLTextureView2 != null) {
                                z11 = z16;
                                gLTextureView2.f14745f.onSurfaceCreated(null, gLTextureView2.getWidth(), gLTextureView2.getHeight(), 0);
                            } else {
                                z11 = z16;
                            }
                            z17 = false;
                        } else {
                            z11 = z16;
                        }
                        if (z21) {
                            Log.w("GLThread", "onSurfaceChanged(" + i11 + ", " + i12 + ")");
                            GLTextureView gLTextureView3 = c5166g.f14792s.get();
                            if (gLTextureView3 != null) {
                                gLTextureView3.f14745f.onSurfaceChanged(i11, i12);
                            }
                            z21 = false;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        GLTextureView gLTextureView4 = c5166g.f14792s.get();
                        if (gLTextureView4 != null) {
                            gLTextureView4.f14745f.onDrawFrame(gl102);
                            fps = gLTextureView4.getFPS();
                        } else {
                            fps = 60;
                        }
                        int iM16282g = c5166g.f14791r.m16282g();
                        if (iM16282g == 12288) {
                            gl103 = gl102;
                            z16 = z11;
                            if (z22) {
                                z23 = true;
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (fps < 60 && fps > 0) {
                                j11 = (1000 / fps) - (jCurrentTimeMillis - jCurrentTimeMillis2);
                                if (j11 > 1) {
                                    Object obj2 = GLThreadShareLock.LOCK;
                                    synchronized (obj2) {
                                        obj2.wait(j11);
                                    }
                                }
                            }
                            c5166g = this;
                            gl104 = gl103;
                        } else if (iM16282g != 12302) {
                            C5165f.m16274a("GLThread", "eglSwapBuffers", iM16282g);
                            Object obj3 = GLThreadShareLock.LOCK;
                            synchronized (obj3) {
                                c5166g.f14779f = true;
                                obj3.notifyAll();
                            }
                            gl103 = gl102;
                            z16 = z11;
                            if (z22) {
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (fps < 60) {
                                j11 = (1000 / fps) - (jCurrentTimeMillis - jCurrentTimeMillis2);
                                if (j11 > 1) {
                                }
                            }
                            c5166g = this;
                            gl104 = gl103;
                        } else {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("egl context lost tid=");
                            gl103 = gl102;
                            sb4.append(c5166g.getId());
                            Log.i("GLThread", sb4.toString());
                            z16 = true;
                            if (z22) {
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (fps < 60) {
                            }
                            c5166g = this;
                            gl104 = gl103;
                        }
                    } catch (Throwable th2) {
                        synchronized (GLThreadShareLock.LOCK) {
                            m16287k();
                            m16286j();
                            throw th2;
                        }
                    }
                }
                runnableRemove.run();
                gl104 = gl10;
            }
        }

        /* renamed from: f */
        private boolean m16285f() {
            if (this.f14777d || !this.f14778e || this.f14779f || this.f14784k <= 0 || this.f14785l <= 0) {
                return false;
            }
            return this.f14787n || this.f14786m == 1;
        }

        /* renamed from: j */
        private void m16286j() {
            if (this.f14781h) {
                this.f14791r.m16280e();
                this.f14781h = false;
                GLTextureView.f14740a.m16301a(this);
            }
        }

        /* renamed from: k */
        private void m16287k() {
            if (this.f14782i) {
                this.f14782i = false;
                this.f14791r.m16279c();
            }
        }

        /* renamed from: a */
        public boolean m16291a() {
            return this.f14781h && this.f14782i && m16285f();
        }

        /* renamed from: b */
        public int m16292b() {
            int i11;
            synchronized (GLThreadShareLock.LOCK) {
                i11 = this.f14786m;
            }
            return i11;
        }

        /* renamed from: d */
        public void m16293d() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                Log.i("GLThread", "onPause tid=" + getId());
                this.f14776c = true;
                obj.notifyAll();
                while (!this.f14775b && !this.f14777d) {
                    Log.i("Main thread", "onPause waiting for mPaused.");
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: e */
        public void m16294e() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                Log.i("GLThread", "onResume tid=" + getId());
                this.f14776c = false;
                this.f14787n = true;
                this.f14788o = false;
                obj.notifyAll();
                while (!this.f14775b && this.f14777d && !this.f14788o) {
                    Log.i("Main thread", "onResume waiting for !mPaused.");
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: g */
        public void m16295g() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.f14774a = true;
                obj.notifyAll();
                while (!this.f14775b) {
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: i */
        public void m16297i() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.f14787n = true;
                obj.notifyAll();
            }
        }

        /* renamed from: l */
        public void m16298l() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.f14778e = true;
                obj.notifyAll();
                while (this.f14780g && !this.f14775b) {
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: m */
        public void m16299m() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.f14778e = false;
                obj.notifyAll();
                while (!this.f14780g && !this.f14775b) {
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                m16284c();
            } catch (InterruptedException unused) {
            } catch (Throwable th2) {
                GLTextureView.f14740a.m16303b(this);
                throw th2;
            }
            GLTextureView.f14740a.m16303b(this);
        }

        public C5166g(WeakReference<GLTextureView> weakReference) {
            this.f14792s = weakReference;
        }

        /* renamed from: a */
        public void m16288a(int i11) {
            if (i11 >= 0 && i11 <= 1) {
                Object obj = GLThreadShareLock.LOCK;
                synchronized (obj) {
                    this.f14786m = i11;
                    obj.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("renderMode");
        }

        /* renamed from: a */
        public void m16289a(int i11, int i12) {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.f14784k = i11;
                this.f14785l = i12;
                this.f14790q = true;
                this.f14787n = true;
                this.f14788o = false;
                obj.notifyAll();
                while (!this.f14775b && !this.f14777d && !this.f14788o && m16291a()) {
                    Log.i("Main thread", "onWindowResize waiting for render complete from tid=" + getId());
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: a */
        public void m16290a(Runnable runnable) {
            if (runnable != null) {
                Object obj = GLThreadShareLock.LOCK;
                synchronized (obj) {
                    this.f14789p.add(runnable);
                    obj.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.GLTextureView$h */
    public static class C5167h {

        /* renamed from: a */
        private static String f14793a = "GLThreadManager";

        /* renamed from: b */
        private static final Class f14794b;

        /* renamed from: c */
        private static final Method f14795c;

        /* renamed from: d */
        private boolean f14796d;

        /* renamed from: e */
        private int f14797e;

        /* renamed from: f */
        private boolean f14798f;

        /* renamed from: g */
        private boolean f14799g;

        /* renamed from: h */
        private boolean f14800h;

        /* renamed from: i */
        private C5166g f14801i;

        private C5167h() {
        }

        /* renamed from: a */
        public void m16301a(C5166g c5166g) {
            if (this.f14801i == c5166g) {
                this.f14801i = null;
            }
            GLThreadShareLock.LOCK.notifyAll();
        }

        /* renamed from: b */
        public void m16303b(C5166g c5166g) {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                try {
                    c5166g.f14775b = true;
                    if (this.f14801i == c5166g) {
                        this.f14801i = null;
                    }
                    obj.notifyAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: c */
        public boolean m16306c(C5166g c5166g) {
            C5166g c5166g2 = this.f14801i;
            if (c5166g2 == c5166g || c5166g2 == null) {
                this.f14801i = c5166g;
                GLThreadShareLock.LOCK.notifyAll();
                return true;
            }
            m16300a();
            if (this.f14799g) {
                return true;
            }
            C5166g c5166g3 = this.f14801i;
            if (c5166g3 == null) {
                return false;
            }
            c5166g3.m16296h();
            return false;
        }

        static {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                f14794b = cls;
                Method declaredMethod = cls.getDeclaredMethod("getInt", String.class, Integer.TYPE);
                f14795c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception e11) {
                throw new RuntimeException(e11);
            }
        }

        public /* synthetic */ C5167h(ViewOnLayoutChangeListenerC5160a viewOnLayoutChangeListenerC5160a) {
            this();
        }

        /* renamed from: a */
        public void m16302a(GL10 gl10) {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                try {
                    if (!this.f14798f) {
                        m16300a();
                        String strGlGetString = gl10.glGetString(7937);
                        if (this.f14797e < 131072) {
                            this.f14799g = !strGlGetString.startsWith("Q3Dimension MSM7500 ");
                            obj.notifyAll();
                        }
                        this.f14800h = !this.f14799g;
                        Log.w(f14793a, "checkGLDriver renderer = \"" + strGlGetString + "\" multipleContextsAllowed = " + this.f14799g + " mLimitedGLESContexts = " + this.f14800h);
                        this.f14798f = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: b */
        public boolean m16304b() {
            boolean z11;
            synchronized (GLThreadShareLock.LOCK) {
                z11 = this.f14800h;
            }
            return z11;
        }

        /* renamed from: c */
        public boolean m16305c() {
            boolean z11;
            synchronized (GLThreadShareLock.LOCK) {
                m16300a();
                z11 = !this.f14799g;
            }
            return z11;
        }

        /* renamed from: a */
        private void m16300a() {
            if (this.f14796d) {
                return;
            }
            try {
                this.f14797e = ((Integer) f14795c.invoke(null, "ro.opengles.version", 0)).intValue();
            } catch (Exception unused) {
                this.f14797e = 65536;
            }
            if (this.f14797e >= 131072) {
                this.f14799g = true;
            }
            Log.w(f14793a, "checkGLESVersion mGLESVersion = " + this.f14797e + " mMultipleGLESContextsAllowed = " + this.f14799g);
            this.f14796d = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.GLTextureView$i */
    public static class C5168i extends Writer {

        /* renamed from: a */
        private StringBuilder f14802a = new StringBuilder();

        @Override // java.io.Writer
        public void write(char[] cArr, int i11, int i12) {
            for (int i13 = 0; i13 < i12; i13++) {
                char c11 = cArr[i11 + i13];
                if (c11 == '\n') {
                    m16307a();
                } else {
                    this.f14802a.append(c11);
                }
            }
        }

        /* renamed from: a */
        private void m16307a() {
            if (this.f14802a.length() > 0) {
                StringBuilder sb2 = this.f14802a;
                sb2.delete(0, sb2.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m16307a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            m16307a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.GLTextureView$j */
    public class C5169j extends C5162c {
        public C5169j(boolean z11) {
            super(8, 8, 8, 0, z11 ? 16 : 0, 0);
        }
    }

    public GLTextureView(Context context) {
        super(context);
        this.f14741b = 60;
        this.f14742c = new ViewOnLayoutChangeListenerC5160a();
        this.f14743d = new WeakReference<>(this);
        m16263c();
    }

    public Bitmap captureImageFromSurface(int i11, int i12, int i13, int i14, Object obj, Bitmap.Config config) {
        return m16257a(i11, i12, i13, i14, (GL10) obj, config);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
        surfaceChanged(surfaceTexture, 0, i11, i12);
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        m16261b();
        this.f14747h = eGLConfigChooser;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.GLTextureView$d */
    public class C5163d implements GLSurfaceView.EGLContextFactory {

        /* renamed from: a */
        private int f14766a;

        private C5163d() {
            this.f14766a = 12440;
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f14766a, GLTextureView.this.f14752m, 12344};
            if (GLTextureView.this.f14752m == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        public /* synthetic */ C5163d(GLTextureView gLTextureView, ViewOnLayoutChangeListenerC5160a viewOnLayoutChangeListenerC5160a) {
            this();
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                C5165f.m16275b("eglDestroyContex", egl10.eglGetError());
            }
        }
    }

    /* renamed from: b */
    private void m16261b() {
        if (this.f14744e != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    /* renamed from: c */
    private void m16263c() {
        setSurfaceTextureListener(this);
        addOnLayoutChangeListener(this.f14742c);
    }

    public void finalize() throws Throwable {
        try {
            C5166g c5166g = this.f14744e;
            if (c5166g != null) {
                c5166g.m16295g();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.f14751l;
    }

    public int getFPS() {
        return this.f14741b;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f14753n;
    }

    public int getRenderMode() {
        return this.f14744e.m16292b();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        Log.d("GLTextureView", "onDetachedFromWindow");
        C5166g c5166g = this.f14744e;
        if (c5166g != null) {
            c5166g.m16295g();
        }
        this.f14746g = true;
        super.onDetachedFromWindow();
    }

    public void onPause() {
        C5166g c5166g = this.f14744e;
        if (c5166g != null) {
            c5166g.m16293d();
        }
    }

    public void onResume() {
        C5166g c5166g = this.f14744e;
        if (c5166g != null) {
            c5166g.m16294e();
        }
    }

    public void queueEvent(Runnable runnable) {
        C5166g c5166g = this.f14744e;
        if (c5166g != null) {
            c5166g.m16290a(runnable);
        }
    }

    public void requestRender() {
        C5166g c5166g = this.f14744e;
        if (c5166g != null) {
            c5166g.m16297i();
        }
    }

    public void setDebugFlags(int i11) {
        this.f14751l = i11;
    }

    public void setFPS(int i11) {
        this.f14741b = i11;
    }

    public void setGLWrapper(GLSurfaceView.GLWrapper gLWrapper) {
        this.f14750k = gLWrapper;
    }

    public void setPreserveEGLContextOnPause(boolean z11) {
        this.f14753n = z11;
    }

    public void setRenderMode(int i11) {
        this.f14744e.m16288a(i11);
    }

    public void surfaceChanged(SurfaceTexture surfaceTexture, int i11, int i12, int i13) {
        C5166g c5166g = this.f14744e;
        if (c5166g != null) {
            c5166g.m16289a(i12, i13);
        }
    }

    public void surfaceCreated(SurfaceTexture surfaceTexture) {
        C5166g c5166g = this.f14744e;
        if (c5166g != null) {
            c5166g.m16298l();
        }
    }

    public void surfaceDestroyed(SurfaceTexture surfaceTexture) {
        C5166g c5166g = this.f14744e;
        if (c5166g != null) {
            c5166g.m16299m();
        }
    }

    /* renamed from: a */
    private Bitmap m16257a(int i11, int i12, int i13, int i14, GL10 gl10, Bitmap.Config config) {
        int i15 = i13 * i14;
        int[] iArr = new int[i15];
        int[] iArr2 = new int[i15];
        IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
        intBufferWrap.position(0);
        try {
            gl10.glReadPixels(i11, i12, i13, i14, 6408, 5121, intBufferWrap);
            for (int i16 = 0; i16 < i14; i16++) {
                int i17 = i16 * i13;
                int i18 = ((i14 - i16) - 1) * i13;
                for (int i19 = 0; i19 < i13; i19++) {
                    int i21 = iArr[i17 + i19];
                    iArr2[i18 + i19] = (i21 & (-16711936)) | ((i21 << 16) & 16711680) | ((i21 >> 16) & 255);
                }
            }
            if (config == null) {
                return Bitmap.createBitmap(iArr2, i13, i14, Bitmap.Config.ARGB_8888);
            }
            return Bitmap.createBitmap(iArr2, i13, i14, config);
        } catch (GLException unused) {
            return null;
        } catch (OutOfMemoryError e11) {
            Log.e("OutOfMemoryError", " createBitmap cause OutOfMemoryError : " + e11.getMessage());
            return null;
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        int iM16292b;
        super.onAttachedToWindow();
        Log.d("GLTextureView", "onAttachedToWindow reattach =" + this.f14746g);
        if (this.f14746g && this.f14745f != null) {
            C5166g c5166g = this.f14744e;
            if (c5166g != null) {
                iM16292b = c5166g.m16292b();
            } else {
                iM16292b = 1;
            }
            C5166g c5166g2 = new C5166g(this.f14743d);
            this.f14744e = c5166g2;
            if (iM16292b != 1) {
                c5166g2.m16288a(iM16292b);
            }
            this.f14744e.start();
        }
        this.f14746g = false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
        surfaceCreated(surfaceTexture);
        surfaceChanged(surfaceTexture, 0, i11, i12);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        surfaceDestroyed(surfaceTexture);
        return true;
    }

    public void setEGLConfigChooser(boolean z11) {
        setEGLConfigChooser(new C5169j(z11));
    }

    public void setEGLContextClientVersion(int i11) {
        m16261b();
        this.f14752m = i11;
    }

    public void setEGLContextFactory(GLSurfaceView.EGLContextFactory eGLContextFactory) {
        m16261b();
        this.f14748i = eGLContextFactory;
    }

    public void setEGLWindowSurfaceFactory(GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        m16261b();
        this.f14749j = eGLWindowSurfaceFactory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.baidu.platform.comapi.map.GLTextureView] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        ?? r22;
        m16261b();
        if (this.f14747h == null) {
            r22 = 8;
            try {
            } catch (IllegalArgumentException unused) {
                r22 = this;
            }
            try {
                if (EglConfigUtils.isSupportConfig(8, 8, 8, 0, 24, 8)) {
                    GLTextureView gLTextureView = this;
                    gLTextureView.setEGLConfigChooser(8, 8, 8, 0, 24, 8);
                    r22 = gLTextureView;
                } else {
                    r22 = this;
                    setEGLConfigChooser(true);
                }
            } catch (IllegalArgumentException unused2) {
                setEGLConfigChooser(true);
                ViewOnLayoutChangeListenerC5160a viewOnLayoutChangeListenerC5160a = null;
                if (r22.f14748i == null) {
                }
                if (r22.f14749j == null) {
                }
                r22.f14745f = surfaceRenderer;
                C5166g c5166g = new C5166g(r22.f14743d);
                r22.f14744e = c5166g;
                c5166g.start();
            }
        } else {
            r22 = this;
        }
        ViewOnLayoutChangeListenerC5160a viewOnLayoutChangeListenerC5160a2 = null;
        if (r22.f14748i == null) {
            r22.f14748i = new C5163d(this, viewOnLayoutChangeListenerC5160a2);
        }
        if (r22.f14749j == null) {
            r22.f14749j = new C5164e(viewOnLayoutChangeListenerC5160a2);
        }
        r22.f14745f = surfaceRenderer;
        C5166g c5166g2 = new C5166g(r22.f14743d);
        r22.f14744e = c5166g2;
        c5166g2.start();
    }

    public void setEGLConfigChooser(int i11, int i12, int i13, int i14, int i15, int i16) {
        setEGLConfigChooser(new C5162c(i11, i12, i13, i14, i15, i16));
    }

    public void setEGLConfigChooser(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        setEGLConfigChooser(new C5162c(i11, i12, i13, i14, i15, i16, i17));
    }

    public GLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14741b = 60;
        this.f14742c = new ViewOnLayoutChangeListenerC5160a();
        this.f14743d = new WeakReference<>(this);
        m16263c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.GLTextureView$c */
    public class C5162c extends AbstractC5161b {

        /* renamed from: c */
        private int[] f14757c;

        /* renamed from: d */
        protected int f14758d;

        /* renamed from: e */
        protected int f14759e;

        /* renamed from: f */
        protected int f14760f;

        /* renamed from: g */
        protected int f14761g;

        /* renamed from: h */
        protected int f14762h;

        /* renamed from: i */
        protected int f14763i;

        /* renamed from: j */
        protected int f14764j;

        public C5162c(int i11, int i12, int i13, int i14, int i15, int i16) {
            super(new int[]{12324, i11, 12323, i12, 12322, i13, 12321, i14, 12325, i15, 12326, i16, 12344});
            this.f14757c = new int[1];
            this.f14758d = i11;
            this.f14759e = i12;
            this.f14760f = i13;
            this.f14761g = i14;
            this.f14762h = i15;
            this.f14763i = i16;
            this.f14764j = 1;
        }

        @Override // com.baidu.platform.comapi.map.GLTextureView.AbstractC5161b
        /* renamed from: a */
        public EGLConfig mo16270a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            EGLConfig eGLConfig = null;
            int i11 = 0;
            while (i11 < length) {
                EGLConfig eGLConfig2 = eGLConfigArr[i11];
                EGL10 egl102 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iM16271a = m16271a(egl102, eGLDisplay2, eGLConfig2, 12325, 0);
                int iM16271a2 = m16271a(egl102, eGLDisplay2, eGLConfig2, 12326, 0);
                if (iM16271a >= this.f14762h && iM16271a2 >= this.f14763i) {
                    int iM16271a3 = m16271a(egl102, eGLDisplay2, eGLConfig2, 12324, 0);
                    int iM16271a4 = m16271a(egl102, eGLDisplay2, eGLConfig2, 12323, 0);
                    int iM16271a5 = m16271a(egl102, eGLDisplay2, eGLConfig2, 12322, 0);
                    int iM16271a6 = m16271a(egl102, eGLDisplay2, eGLConfig2, 12321, 0);
                    if (iM16271a3 == this.f14758d && iM16271a4 == this.f14759e && iM16271a5 == this.f14760f && iM16271a6 == this.f14761g) {
                        if (eGLConfig == null) {
                            eGLConfig = eGLConfig2;
                        }
                        if (m16271a(egl102, eGLDisplay2, eGLConfig2, 12337, 0) == this.f14764j) {
                            return eGLConfig2;
                        }
                    }
                }
                i11++;
                egl10 = egl102;
                eGLDisplay = eGLDisplay2;
            }
            return eGLConfig;
        }

        public C5162c(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            super(new int[]{12324, i11, 12323, i12, 12322, i13, 12321, i14, 12325, i15, 12326, i16, 12338, 1, 12337, i17, 12344});
            this.f14757c = new int[1];
            this.f14758d = i11;
            this.f14759e = i12;
            this.f14760f = i13;
            this.f14761g = i14;
            this.f14762h = i15;
            this.f14763i = i16;
            this.f14764j = i17;
        }

        /* renamed from: a */
        private int m16271a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i11, int i12) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i11, this.f14757c) ? this.f14757c[0] : i12;
        }
    }

    public GLTextureView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14741b = 60;
        this.f14742c = new ViewOnLayoutChangeListenerC5160a();
        this.f14743d = new WeakReference<>(this);
        m16263c();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
