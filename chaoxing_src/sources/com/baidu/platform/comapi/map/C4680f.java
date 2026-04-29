package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.opengl.GLDebugHelper;
import android.opengl.GLException;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.baidu.platform.comapi.map.C4694t;
import java.io.Writer;
import java.lang.ref.WeakReference;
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
/* renamed from: com.baidu.platform.comapi.map.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4680f implements InterfaceSurfaceHolderCallback2C4693s {

    /* renamed from: a */
    private static final k f13347a = new k();

    /* renamed from: b */
    private WeakReference<SurfaceView> f13348b;

    /* renamed from: c */
    private int f13349c = 60;

    /* renamed from: d */
    private final WeakReference<C4680f> f13350d = new WeakReference<>(this);

    /* renamed from: e */
    private j f13351e;

    /* renamed from: f */
    private SurfaceRenderer f13352f;

    /* renamed from: g */
    private boolean f13353g;

    /* renamed from: h */
    private f f13354h;

    /* renamed from: i */
    private g f13355i;

    /* renamed from: j */
    private h f13356j;

    /* renamed from: k */
    private l f13357k;

    /* renamed from: l */
    private int f13358l;

    /* renamed from: m */
    private int f13359m;

    /* renamed from: n */
    private boolean f13360n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$b */
    public abstract class b implements f {

        /* renamed from: a */
        protected int[] f13361a;

        /* renamed from: a */
        private int[] m13164a(int[] iArr) {
            if (C4680f.this.f13359m != 2 && C4680f.this.f13359m != 3) {
                return iArr;
            }
            if (C4680f.this.f13359m == 3) {
                int length = iArr.length;
                int[] iArr2 = new int[length + 2];
                int i9 = length - 1;
                System.arraycopy(iArr, 0, iArr2, 0, i9);
                iArr2[i9] = 12352;
                iArr2[length] = 64;
                iArr2[length + 1] = 12344;
                return iArr2;
            }
            int length2 = iArr.length;
            int[] iArr3 = new int[length2 - 2];
            int i10 = length2 - 5;
            System.arraycopy(iArr, 0, iArr3, 0, i10);
            iArr3[i10] = 12352;
            iArr3[length2 - 4] = 4;
            iArr3[length2 - 3] = 12344;
            return iArr3;
        }

        /* renamed from: a */
        public abstract EGLConfig mo13165a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // com.baidu.platform.comapi.map.C4680f.f
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f13361a, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i9 = iArr[0];
            if (i9 <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i9];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f13361a, eGLConfigArr, i9, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig eGLConfigMo13165a = mo13165a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigMo13165a != null) {
                return eGLConfigMo13165a;
            }
            throw new IllegalArgumentException("No config chosen");
        }

        public b(int[] iArr) {
            this.f13361a = m13164a(iArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$c */
    public class c extends b {

        /* renamed from: c */
        private int[] f13363c;

        /* renamed from: d */
        protected int f13364d;

        /* renamed from: e */
        protected int f13365e;

        /* renamed from: f */
        protected int f13366f;

        /* renamed from: g */
        protected int f13367g;

        /* renamed from: h */
        protected int f13368h;

        /* renamed from: i */
        protected int f13369i;

        /* renamed from: j */
        protected int f13370j;

        /* renamed from: k */
        protected int f13371k;

        @Override // com.baidu.platform.comapi.map.C4680f.b
        /* renamed from: a */
        public EGLConfig mo13165a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            EGLConfig eGLConfig = null;
            int i9 = 0;
            while (i9 < length) {
                EGLConfig eGLConfig2 = eGLConfigArr[i9];
                EGL10 egl102 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iM13166a = m13166a(egl102, eGLDisplay2, eGLConfig2, 12325, 0);
                int iM13166a2 = m13166a(egl102, eGLDisplay2, eGLConfig2, 12326, 0);
                if (iM13166a >= this.f13368h && iM13166a2 >= this.f13369i) {
                    int iM13166a3 = m13166a(egl102, eGLDisplay2, eGLConfig2, 12324, 0);
                    int iM13166a4 = m13166a(egl102, eGLDisplay2, eGLConfig2, 12323, 0);
                    int iM13166a5 = m13166a(egl102, eGLDisplay2, eGLConfig2, 12322, 0);
                    int iM13166a6 = m13166a(egl102, eGLDisplay2, eGLConfig2, 12321, 0);
                    if (iM13166a3 == this.f13364d && iM13166a4 == this.f13365e && iM13166a5 == this.f13366f && iM13166a6 == this.f13367g) {
                        if (eGLConfig == null) {
                            eGLConfig = eGLConfig2;
                        }
                        if (m13166a(egl102, eGLDisplay2, eGLConfig2, 12337, 0) == this.f13371k) {
                            return eGLConfig2;
                        }
                    }
                }
                i9++;
                egl10 = egl102;
                eGLDisplay = eGLDisplay2;
            }
            return eGLConfig;
        }

        public c(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
            super(new int[]{12324, i9, 12323, i10, 12322, i11, 12321, i12, 12325, i13, 12326, i14, 12338, i15, 12337, i16, 12344});
            this.f13363c = new int[1];
            this.f13364d = i9;
            this.f13365e = i10;
            this.f13366f = i11;
            this.f13367g = i12;
            this.f13368h = i13;
            this.f13369i = i14;
            this.f13370j = i15;
            this.f13371k = i16;
        }

        /* renamed from: a */
        private int m13166a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i9, int i10) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i9, this.f13363c) ? this.f13363c[0] : i10;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$f */
    public interface f {
        EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$g */
    public interface g {
        EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$h */
    public interface h {
        EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$i */
    public static class i {

        /* renamed from: a */
        private WeakReference<C4680f> f13375a;

        /* renamed from: b */
        EGL10 f13376b;

        /* renamed from: c */
        EGLDisplay f13377c;

        /* renamed from: d */
        EGLSurface f13378d;

        /* renamed from: e */
        EGLConfig f13379e;

        /* renamed from: f */
        EGLContext f13380f;

        /* renamed from: a */
        public GL m13174a() {
            GL gl = this.f13380f.getGL();
            C4680f c4680f = this.f13375a.get();
            if (c4680f == null) {
                return gl;
            }
            if (c4680f.f13357k != null) {
                gl = c4680f.f13357k.m13199a(gl);
            }
            if ((c4680f.f13358l & 3) != 0) {
                return GLDebugHelper.wrap(gl, (c4680f.f13358l & 1) == 0 ? 0 : 1, (c4680f.f13358l & 2) != 0 ? new m() : null);
            }
            return gl;
        }

        /* renamed from: b */
        public boolean m13175b() {
            if (this.f13376b == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.f13377c == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.f13379e == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            m13173d();
            C4680f c4680f = this.f13375a.get();
            if (c4680f != null) {
                this.f13378d = c4680f.f13356j.createWindowSurface(this.f13376b, this.f13377c, this.f13379e, c4680f.m13162d());
            } else {
                this.f13378d = null;
            }
            EGLSurface eGLSurface = this.f13378d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f13376b.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f13376b.eglMakeCurrent(this.f13377c, eGLSurface, eGLSurface, this.f13380f)) {
                return true;
            }
            m13170a("EGLHelper", "eglMakeCurrent", this.f13376b.eglGetError());
            return false;
        }

        /* renamed from: d */
        private void m13173d() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.f13378d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f13376b.eglMakeCurrent(this.f13377c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            C4680f c4680f = this.f13375a.get();
            if (c4680f != null) {
                c4680f.f13356j.destroySurface(this.f13376b, this.f13377c, this.f13378d);
            }
            this.f13378d = null;
        }

        /* renamed from: e */
        public void m13177e() {
            if (this.f13380f != null) {
                C4680f c4680f = this.f13375a.get();
                if (c4680f != null) {
                    c4680f.f13355i.destroyContext(this.f13376b, this.f13377c, this.f13380f);
                }
                this.f13380f = null;
            }
            EGLDisplay eGLDisplay = this.f13377c;
            if (eGLDisplay != null) {
                this.f13376b.eglTerminate(eGLDisplay);
                this.f13377c = null;
            }
        }

        /* renamed from: g */
        public int m13179g() {
            if (this.f13376b.eglSwapBuffers(this.f13377c, this.f13378d)) {
                return 12288;
            }
            return this.f13376b.eglGetError();
        }

        public i(WeakReference<C4680f> weakReference) {
            this.f13375a = weakReference;
        }

        /* renamed from: c */
        public void m13176c() {
            m13173d();
        }

        /* renamed from: f */
        public void m13178f() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f13376b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f13377c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay != EGL10.EGL_NO_DISPLAY) {
                if (this.f13376b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                    C4680f c4680f = this.f13375a.get();
                    if (c4680f == null) {
                        this.f13379e = null;
                        this.f13380f = null;
                    } else {
                        this.f13379e = c4680f.f13354h.chooseConfig(this.f13376b, this.f13377c);
                        this.f13380f = c4680f.f13355i.createContext(this.f13376b, this.f13377c, this.f13379e);
                    }
                    EGLContext eGLContext = this.f13380f;
                    if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                        this.f13380f = null;
                        m13169a("createContext");
                    }
                    this.f13378d = null;
                    return;
                }
                throw new RuntimeException("eglInitialize failed");
            }
            throw new RuntimeException("eglGetDisplay failed");
        }

        /* renamed from: a */
        private void m13169a(String str) {
            m13172b(str, this.f13376b.eglGetError());
        }

        /* renamed from: a */
        public static void m13170a(String str, String str2, int i9) {
            Log.w(str, m13168a(str2, i9));
        }

        /* renamed from: a */
        public static String m13168a(String str, int i9) {
            return str + " failed: " + m13167a(i9);
        }

        /* renamed from: a */
        private static String m13167a(int i9) {
            switch (i9) {
                case 12288:
                    return "EGL_SUCCESS";
                case 12289:
                    return "EGL_NOT_INITIALIZED";
                case 12290:
                    return "EGL_BAD_ACCESS";
                case 12291:
                    return "EGL_BAD_ALLOC";
                case 12292:
                    return "EGL_BAD_ATTRIBUTE";
                case 12293:
                    return "EGL_BAD_CONFIG";
                case 12294:
                    return "EGL_BAD_CONTEXT";
                case 12295:
                    return "EGL_BAD_CURRENT_SURFACE";
                case 12296:
                    return "EGL_BAD_DISPLAY";
                case 12297:
                    return "EGL_BAD_MATCH";
                case 12298:
                    return "EGL_BAD_NATIVE_PIXMAP";
                case 12299:
                    return "EGL_BAD_NATIVE_WINDOW";
                case 12300:
                    return "EGL_BAD_PARAMETER";
                case 12301:
                    return "EGL_BAD_SURFACE";
                case 12302:
                    return "EGL_CONTEXT_LOST";
                default:
                    return m13171b(i9);
            }
        }

        /* renamed from: b */
        public static void m13172b(String str, int i9) {
            throw new RuntimeException(m13168a(str, i9));
        }

        /* renamed from: b */
        private static String m13171b(int i9) {
            return "0x" + Integer.toHexString(i9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$j */
    public static class j extends Thread {

        /* renamed from: a */
        private boolean f13381a;

        /* renamed from: b */
        private boolean f13382b;

        /* renamed from: c */
        private boolean f13383c;

        /* renamed from: d */
        private boolean f13384d;

        /* renamed from: e */
        private boolean f13385e;

        /* renamed from: f */
        private boolean f13386f;

        /* renamed from: g */
        private boolean f13387g;

        /* renamed from: h */
        private boolean f13388h;

        /* renamed from: i */
        private boolean f13389i;

        /* renamed from: j */
        private boolean f13390j;

        /* renamed from: k */
        private boolean f13391k;

        /* renamed from: q */
        private boolean f13397q;

        /* renamed from: u */
        private i f13401u;

        /* renamed from: v */
        private WeakReference<C4680f> f13402v;

        /* renamed from: r */
        private ArrayList<Runnable> f13398r = new ArrayList<>();

        /* renamed from: s */
        private boolean f13399s = true;

        /* renamed from: t */
        private Runnable f13400t = null;

        /* renamed from: l */
        private int f13392l = 0;

        /* renamed from: m */
        private int f13393m = 0;

        /* renamed from: o */
        private boolean f13395o = true;

        /* renamed from: n */
        private int f13394n = 1;

        /* renamed from: p */
        private boolean f13396p = false;

        /* renamed from: b */
        public int m13189b() {
            int i9;
            synchronized (C4680f.f13347a) {
                i9 = this.f13394n;
            }
            return i9;
        }

        /* JADX WARN: Removed duplicated region for block: B:114:0x017f A[Catch: all -> 0x0144, TryCatch #4 {all -> 0x0144, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x013e, B:93:0x0149, B:95:0x0151, B:96:0x0155, B:103:0x0165, B:104:0x0166, B:105:0x016a, B:112:0x017c, B:114:0x017f, B:116:0x018b, B:119:0x01aa, B:127:0x01cf, B:130:0x01e0, B:132:0x01eb, B:133:0x01f4, B:135:0x01f6, B:146:0x021c, B:150:0x022a, B:151:0x0237, B:163:0x0251, B:166:0x025b, B:168:0x0268, B:169:0x026c, B:175:0x0278, B:158:0x0246, B:144:0x0219, B:121:0x01b5, B:122:0x01be, B:182:0x029e, B:137:0x0204, B:139:0x020d, B:142:0x0214, B:98:0x0157, B:99:0x0160, B:153:0x0239, B:154:0x0242, B:118:0x0195, B:170:0x026d, B:171:0x0274, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x013b, B:22:0x0050, B:24:0x0056, B:26:0x0061, B:28:0x0065, B:30:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0083, B:38:0x0087, B:43:0x0099, B:41:0x0093, B:44:0x009c, B:46:0x00a0, B:48:0x00a4, B:50:0x00a8, B:51:0x00ab, B:52:0x00b8, B:54:0x00bc, B:56:0x00c0, B:58:0x00cc, B:59:0x00da, B:61:0x00de, B:62:0x00e2, B:64:0x00e8, B:68:0x00f0, B:70:0x00f6, B:72:0x0102, B:73:0x0109, B:74:0x010a, B:76:0x010e, B:78:0x0112, B:79:0x0118, B:81:0x011c, B:83:0x0120, B:84:0x012c, B:180:0x0291, B:179:0x0284, B:129:0x01d9, B:107:0x016c, B:108:0x0177), top: B:199:0x001f, inners: #0, #1, #2, #3, #6, #8, #9, #10 }] */
        /* JADX WARN: Removed duplicated region for block: B:116:0x018b A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #4 {all -> 0x0144, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x013e, B:93:0x0149, B:95:0x0151, B:96:0x0155, B:103:0x0165, B:104:0x0166, B:105:0x016a, B:112:0x017c, B:114:0x017f, B:116:0x018b, B:119:0x01aa, B:127:0x01cf, B:130:0x01e0, B:132:0x01eb, B:133:0x01f4, B:135:0x01f6, B:146:0x021c, B:150:0x022a, B:151:0x0237, B:163:0x0251, B:166:0x025b, B:168:0x0268, B:169:0x026c, B:175:0x0278, B:158:0x0246, B:144:0x0219, B:121:0x01b5, B:122:0x01be, B:182:0x029e, B:137:0x0204, B:139:0x020d, B:142:0x0214, B:98:0x0157, B:99:0x0160, B:153:0x0239, B:154:0x0242, B:118:0x0195, B:170:0x026d, B:171:0x0274, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x013b, B:22:0x0050, B:24:0x0056, B:26:0x0061, B:28:0x0065, B:30:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0083, B:38:0x0087, B:43:0x0099, B:41:0x0093, B:44:0x009c, B:46:0x00a0, B:48:0x00a4, B:50:0x00a8, B:51:0x00ab, B:52:0x00b8, B:54:0x00bc, B:56:0x00c0, B:58:0x00cc, B:59:0x00da, B:61:0x00de, B:62:0x00e2, B:64:0x00e8, B:68:0x00f0, B:70:0x00f6, B:72:0x0102, B:73:0x0109, B:74:0x010a, B:76:0x010e, B:78:0x0112, B:79:0x0118, B:81:0x011c, B:83:0x0120, B:84:0x012c, B:180:0x0291, B:179:0x0284, B:129:0x01d9, B:107:0x016c, B:108:0x0177), top: B:199:0x001f, inners: #0, #1, #2, #3, #6, #8, #9, #10 }] */
        /* JADX WARN: Removed duplicated region for block: B:125:0x01c7  */
        /* JADX WARN: Removed duplicated region for block: B:127:0x01cf A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #4 {all -> 0x0144, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x013e, B:93:0x0149, B:95:0x0151, B:96:0x0155, B:103:0x0165, B:104:0x0166, B:105:0x016a, B:112:0x017c, B:114:0x017f, B:116:0x018b, B:119:0x01aa, B:127:0x01cf, B:130:0x01e0, B:132:0x01eb, B:133:0x01f4, B:135:0x01f6, B:146:0x021c, B:150:0x022a, B:151:0x0237, B:163:0x0251, B:166:0x025b, B:168:0x0268, B:169:0x026c, B:175:0x0278, B:158:0x0246, B:144:0x0219, B:121:0x01b5, B:122:0x01be, B:182:0x029e, B:137:0x0204, B:139:0x020d, B:142:0x0214, B:98:0x0157, B:99:0x0160, B:153:0x0239, B:154:0x0242, B:118:0x0195, B:170:0x026d, B:171:0x0274, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x013b, B:22:0x0050, B:24:0x0056, B:26:0x0061, B:28:0x0065, B:30:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0083, B:38:0x0087, B:43:0x0099, B:41:0x0093, B:44:0x009c, B:46:0x00a0, B:48:0x00a4, B:50:0x00a8, B:51:0x00ab, B:52:0x00b8, B:54:0x00bc, B:56:0x00c0, B:58:0x00cc, B:59:0x00da, B:61:0x00de, B:62:0x00e2, B:64:0x00e8, B:68:0x00f0, B:70:0x00f6, B:72:0x0102, B:73:0x0109, B:74:0x010a, B:76:0x010e, B:78:0x0112, B:79:0x0118, B:81:0x011c, B:83:0x0120, B:84:0x012c, B:180:0x0291, B:179:0x0284, B:129:0x01d9, B:107:0x016c, B:108:0x0177), top: B:199:0x001f, inners: #0, #1, #2, #3, #6, #8, #9, #10 }] */
        /* JADX WARN: Removed duplicated region for block: B:145:0x021a  */
        /* JADX WARN: Removed duplicated region for block: B:148:0x0226  */
        /* JADX WARN: Removed duplicated region for block: B:160:0x024b  */
        /* JADX WARN: Removed duplicated region for block: B:162:0x024e  */
        /* JADX WARN: Removed duplicated region for block: B:168:0x0268 A[Catch: all -> 0x0144, TryCatch #4 {all -> 0x0144, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x013e, B:93:0x0149, B:95:0x0151, B:96:0x0155, B:103:0x0165, B:104:0x0166, B:105:0x016a, B:112:0x017c, B:114:0x017f, B:116:0x018b, B:119:0x01aa, B:127:0x01cf, B:130:0x01e0, B:132:0x01eb, B:133:0x01f4, B:135:0x01f6, B:146:0x021c, B:150:0x022a, B:151:0x0237, B:163:0x0251, B:166:0x025b, B:168:0x0268, B:169:0x026c, B:175:0x0278, B:158:0x0246, B:144:0x0219, B:121:0x01b5, B:122:0x01be, B:182:0x029e, B:137:0x0204, B:139:0x020d, B:142:0x0214, B:98:0x0157, B:99:0x0160, B:153:0x0239, B:154:0x0242, B:118:0x0195, B:170:0x026d, B:171:0x0274, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x013b, B:22:0x0050, B:24:0x0056, B:26:0x0061, B:28:0x0065, B:30:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0083, B:38:0x0087, B:43:0x0099, B:41:0x0093, B:44:0x009c, B:46:0x00a0, B:48:0x00a4, B:50:0x00a8, B:51:0x00ab, B:52:0x00b8, B:54:0x00bc, B:56:0x00c0, B:58:0x00cc, B:59:0x00da, B:61:0x00de, B:62:0x00e2, B:64:0x00e8, B:68:0x00f0, B:70:0x00f6, B:72:0x0102, B:73:0x0109, B:74:0x010a, B:76:0x010e, B:78:0x0112, B:79:0x0118, B:81:0x011c, B:83:0x0120, B:84:0x012c, B:180:0x0291, B:179:0x0284, B:129:0x01d9, B:107:0x016c, B:108:0x0177), top: B:199:0x001f, inners: #0, #1, #2, #3, #6, #8, #9, #10 }] */
        /* JADX WARN: Removed duplicated region for block: B:191:0x0204 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:211:0x02a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m13181c() throws InterruptedException {
            boolean z9;
            boolean z10;
            long jCurrentTimeMillis;
            C4680f c4680f;
            int fps;
            int iM13179g;
            long jCurrentTimeMillis2;
            long j9;
            j jVar = this;
            jVar.f13401u = new i(jVar.f13402v);
            jVar.f13388h = false;
            jVar.f13389i = false;
            jVar.f13396p = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            Runnable runnable = null;
            GL10 gl10 = null;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (C4680f.f13347a) {
                            while (!jVar.f13381a) {
                                if (jVar.f13398r.isEmpty()) {
                                    boolean z19 = jVar.f13384d;
                                    boolean z20 = jVar.f13383c;
                                    if (z19 != z20) {
                                        jVar.f13384d = z20;
                                        C4680f.f13347a.notifyAll();
                                    } else {
                                        z20 = false;
                                    }
                                    if (jVar.f13391k) {
                                        jVar.m13184j();
                                        jVar.m13183i();
                                        jVar.f13391k = false;
                                        z13 = true;
                                    }
                                    if (z11) {
                                        jVar.m13184j();
                                        jVar.m13183i();
                                        z11 = false;
                                    }
                                    if (z20 && jVar.f13389i) {
                                        jVar.m13184j();
                                    }
                                    if (z20 && jVar.f13388h) {
                                        C4680f c4680f2 = jVar.f13402v.get();
                                        if (!(c4680f2 == null ? false : c4680f2.f13360n)) {
                                            jVar.m13183i();
                                        }
                                    }
                                    if (!jVar.f13385e && !jVar.f13387g) {
                                        if (jVar.f13389i) {
                                            jVar.m13184j();
                                        }
                                        jVar.f13387g = true;
                                        jVar.f13386f = false;
                                        C4680f.f13347a.notifyAll();
                                    }
                                    if (jVar.f13385e && jVar.f13387g) {
                                        jVar.f13387g = false;
                                        C4680f.f13347a.notifyAll();
                                    }
                                    if (z12) {
                                        jVar.f13396p = false;
                                        jVar.f13397q = true;
                                        C4680f.f13347a.notifyAll();
                                        z12 = false;
                                    }
                                    Runnable runnable2 = jVar.f13400t;
                                    if (runnable2 != null) {
                                        jVar.f13400t = null;
                                        runnable = runnable2;
                                    }
                                    if (jVar.m13182f()) {
                                        if (!jVar.f13388h) {
                                            if (z13) {
                                                z13 = false;
                                            } else {
                                                try {
                                                    jVar.f13401u.m13178f();
                                                    jVar.f13388h = true;
                                                    C4680f.f13347a.notifyAll();
                                                    z14 = true;
                                                } catch (RuntimeException e10) {
                                                    C4680f.f13347a.m13197a(jVar);
                                                    throw e10;
                                                }
                                            }
                                        }
                                        if (jVar.f13388h && !jVar.f13389i) {
                                            jVar.f13389i = true;
                                            z15 = true;
                                            z16 = true;
                                            z17 = true;
                                        }
                                        if (jVar.f13389i) {
                                            if (jVar.f13399s) {
                                                i9 = jVar.f13392l;
                                                i10 = jVar.f13393m;
                                                jVar.f13396p = true;
                                                jVar.f13399s = false;
                                                z15 = true;
                                                z17 = true;
                                            }
                                            jVar.f13395o = false;
                                            C4680f.f13347a.notifyAll();
                                            if (jVar.f13396p) {
                                                z18 = true;
                                            }
                                        }
                                    } else if (runnable != null) {
                                        Log.w("GLRenderControl", "Warning, !readyToDraw() but waiting for draw finished! Early reporting draw finished.");
                                        runnable.run();
                                        runnable = null;
                                    }
                                    C4680f.f13347a.wait();
                                    jVar = this;
                                } else {
                                    runnableRemove = jVar.f13398r.remove(0);
                                }
                            }
                            synchronized (C4680f.f13347a) {
                                jVar.m13184j();
                                jVar.m13183i();
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        synchronized (C4680f.f13347a) {
                        }
                    }
                    if (runnableRemove != null) {
                        break;
                    }
                    if (z15) {
                        if (jVar.f13401u.m13175b()) {
                            synchronized (C4680f.f13347a) {
                                jVar.f13390j = true;
                                C4680f.f13347a.notifyAll();
                            }
                            z15 = false;
                            if (z16) {
                            }
                            if (z14) {
                            }
                            if (z17) {
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            c4680f = jVar.f13402v.get();
                            if (c4680f == null) {
                            }
                            iM13179g = jVar.f13401u.m13179g();
                            if (iM13179g != 12288) {
                            }
                            if (z18) {
                            }
                            jCurrentTimeMillis2 = System.currentTimeMillis();
                            if (fps < 60) {
                                j9 = (1000 / fps) - (jCurrentTimeMillis2 - jCurrentTimeMillis);
                                if (j9 > 1) {
                                }
                            }
                            z12 = z10;
                            z11 = z9;
                        } else {
                            synchronized (C4680f.f13347a) {
                                jVar.f13390j = true;
                                jVar.f13386f = true;
                                C4680f.f13347a.notifyAll();
                            }
                        }
                        synchronized (C4680f.f13347a) {
                            m13184j();
                            m13183i();
                            throw th;
                        }
                    }
                    if (z16) {
                        gl10 = (GL10) jVar.f13401u.m13174a();
                        z16 = false;
                    }
                    if (z14) {
                        z9 = z11;
                        z10 = z12;
                    } else {
                        C4680f c4680f3 = jVar.f13402v.get();
                        if (c4680f3 != null) {
                            try {
                                z9 = z11;
                                z10 = z12;
                                c4680f3.f13352f.onSurfaceCreated(null, c4680f3.m13163e(), c4680f3.m13161c(), 0);
                                Log.d("GLRenderControl", "mRenderer.onSurfaceCreated");
                            } catch (Throwable th2) {
                                Log.d("GLRenderControl", "mRenderer.onSurfaceCreated");
                                throw th2;
                            }
                        } else {
                            z9 = z11;
                            z10 = z12;
                        }
                        z14 = false;
                    }
                    if (z17) {
                        C4680f c4680f4 = jVar.f13402v.get();
                        if (c4680f4 != null) {
                            try {
                                c4680f4.f13352f.onSurfaceChanged(i9, i10);
                                Log.d("GLRenderControl", "mRenderer.onSurfaceChanged");
                            } catch (Throwable th3) {
                                Log.d("GLRenderControl", "mRenderer.onSurfaceChanged");
                                throw th3;
                            }
                        }
                        z17 = false;
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                    c4680f = jVar.f13402v.get();
                    if (c4680f == null) {
                        try {
                            c4680f.f13352f.onDrawFrame(gl10);
                            if (runnable != null) {
                                runnable.run();
                                runnable = null;
                            }
                            fps = c4680f.getFPS();
                        } finally {
                        }
                    } else {
                        fps = 60;
                    }
                    iM13179g = jVar.f13401u.m13179g();
                    if (iM13179g != 12288) {
                        if (iM13179g != 12302) {
                            i.m13170a("GLThread", "eglSwapBuffers", iM13179g);
                            synchronized (C4680f.f13347a) {
                                jVar.f13386f = true;
                                C4680f.f13347a.notifyAll();
                            }
                        } else {
                            z9 = true;
                        }
                    }
                    if (z18) {
                        z18 = false;
                        z10 = true;
                    }
                    jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (fps < 60 && fps > 0) {
                        j9 = (1000 / fps) - (jCurrentTimeMillis2 - jCurrentTimeMillis);
                        if (j9 > 1) {
                            synchronized (C4680f.f13347a) {
                                C4680f.f13347a.wait(j9);
                            }
                        }
                    }
                    z12 = z10;
                    z11 = z9;
                    jVar = this;
                }
                runnableRemove.run();
            }
        }

        /* renamed from: f */
        private boolean m13182f() {
            if (this.f13384d || !this.f13385e || this.f13386f || this.f13392l <= 0 || this.f13393m <= 0) {
                return false;
            }
            return this.f13395o || this.f13394n == 1;
        }

        /* renamed from: i */
        private void m13183i() {
            if (this.f13388h) {
                this.f13401u.m13177e();
                this.f13388h = false;
                C4680f.f13347a.m13197a(this);
            }
        }

        /* renamed from: j */
        private void m13184j() {
            if (this.f13389i) {
                this.f13389i = false;
                this.f13401u.m13176c();
            }
        }

        /* renamed from: a */
        public boolean m13188a() {
            return this.f13388h && this.f13389i && m13182f();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                m13181c();
            } catch (InterruptedException unused) {
            } catch (Throwable th) {
                C4680f.f13347a.m13198b(this);
                throw th;
            }
            C4680f.f13347a.m13198b(this);
        }

        public j(WeakReference<C4680f> weakReference) {
            this.f13402v = weakReference;
            setPriority(10);
        }

        /* renamed from: a */
        public void m13185a(int i9) {
            if (i9 >= 0 && i9 <= 1) {
                synchronized (C4680f.f13347a) {
                    this.f13394n = i9;
                    C4680f.f13347a.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("renderMode");
        }

        /* renamed from: d */
        public void m13191d() {
            synchronized (C4680f.f13347a) {
                this.f13383c = true;
                C4680f.f13347a.notifyAll();
                while (!this.f13382b && !this.f13384d) {
                    try {
                        C4680f.f13347a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: e */
        public void m13192e() {
            synchronized (C4680f.f13347a) {
                this.f13383c = false;
                this.f13395o = true;
                this.f13397q = false;
                C4680f.f13347a.notifyAll();
                while (!this.f13382b && this.f13384d && !this.f13397q) {
                    try {
                        C4680f.f13347a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: g */
        public void m13193g() {
            synchronized (C4680f.f13347a) {
                this.f13381a = true;
                C4680f.f13347a.notifyAll();
                while (!this.f13382b) {
                    try {
                        C4680f.f13347a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: h */
        public void m13194h() {
            synchronized (C4680f.f13347a) {
                this.f13395o = true;
                C4680f.f13347a.notifyAll();
            }
        }

        /* renamed from: k */
        public void m13195k() {
            synchronized (C4680f.f13347a) {
                this.f13385e = true;
                this.f13390j = false;
                C4680f.f13347a.notifyAll();
                while (this.f13387g && !this.f13390j && !this.f13382b) {
                    try {
                        C4680f.f13347a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: l */
        public void m13196l() {
            synchronized (C4680f.f13347a) {
                this.f13385e = false;
                C4680f.f13347a.notifyAll();
                while (!this.f13387g && !this.f13382b) {
                    try {
                        C4680f.f13347a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: b */
        public void m13190b(Runnable runnable) {
            synchronized (C4680f.f13347a) {
                try {
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    this.f13396p = true;
                    this.f13395o = true;
                    this.f13397q = false;
                    this.f13400t = runnable;
                    C4680f.f13347a.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* renamed from: a */
        public void m13186a(int i9, int i10) {
            synchronized (C4680f.f13347a) {
                try {
                    this.f13392l = i9;
                    this.f13393m = i10;
                    this.f13399s = true;
                    this.f13395o = true;
                    this.f13397q = false;
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    C4680f.f13347a.notifyAll();
                    while (!this.f13382b && !this.f13384d && !this.f13397q && m13188a()) {
                        try {
                            C4680f.f13347a.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* renamed from: a */
        public void m13187a(Runnable runnable) {
            if (runnable != null) {
                synchronized (C4680f.f13347a) {
                    this.f13398r.add(runnable);
                    C4680f.f13347a.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$l */
    public interface l {
        /* renamed from: a */
        GL m13199a(GL gl);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$m */
    public static class m extends Writer {

        /* renamed from: a */
        private StringBuilder f13403a = new StringBuilder();

        @Override // java.io.Writer
        public void write(char[] cArr, int i9, int i10) {
            for (int i11 = 0; i11 < i10; i11++) {
                char c10 = cArr[i9 + i11];
                if (c10 == '\n') {
                    m13200a();
                } else {
                    this.f13403a.append(c10);
                }
            }
        }

        /* renamed from: a */
        private void m13200a() {
            if (this.f13403a.length() > 0) {
                Log.v("GLSurfaceView26", this.f13403a.toString());
                StringBuilder sb = this.f13403a;
                sb.delete(0, sb.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m13200a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            m13200a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$n */
    public class n extends c {
        public n(boolean z9) {
            super(8, 8, 8, 0, z9 ? 16 : 0, 0, 1, 4);
        }
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public Bitmap captureImageFromSurface(int i9, int i10, int i11, int i12, Object obj, Bitmap.Config config) {
        return m13144a(i9, i10, i11, i12, (GL10) obj, config);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$d */
    public class d implements g {

        /* renamed from: a */
        private int f13373a;

        private d() {
            this.f13373a = 12440;
        }

        @Override // com.baidu.platform.comapi.map.C4680f.g
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f13373a, C4680f.this.f13359m, 12344};
            if (C4680f.this.f13359m == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // com.baidu.platform.comapi.map.C4680f.g
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
                i.m13172b("eglDestroyContex", egl10.eglGetError());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$e */
    public static class e implements h {
        private e() {
        }

        @Override // com.baidu.platform.comapi.map.C4680f.h
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e10) {
                Log.e("GLRenderControl", "eglCreateWindowSurface", e10);
                return null;
            }
        }

        @Override // com.baidu.platform.comapi.map.C4680f.h
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$k */
    public static class k {
        private k() {
        }

        /* renamed from: b */
        public synchronized void m13198b(j jVar) {
            jVar.f13382b = true;
            notifyAll();
        }

        /* renamed from: a */
        public void m13197a(j jVar) {
            notifyAll();
        }
    }

    /* renamed from: b */
    public void m13160b(boolean z9) {
        this.f13360n = z9;
    }

    /* renamed from: c */
    public int m13161c() {
        SurfaceView surfaceView = this.f13348b.get();
        if (surfaceView != null) {
            return surfaceView.getHeight();
        }
        return 0;
    }

    /* renamed from: d */
    public SurfaceHolder m13162d() {
        SurfaceView surfaceView = this.f13348b.get();
        if (surfaceView != null) {
            return surfaceView.getHolder();
        }
        return null;
    }

    /* renamed from: e */
    public int m13163e() {
        SurfaceView surfaceView = this.f13348b.get();
        if (surfaceView != null) {
            return surfaceView.getWidth();
        }
        return 0;
    }

    public void finalize() throws Throwable {
        try {
            j jVar = this.f13351e;
            if (jVar != null) {
                jVar.m13193g();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public int getDebugFlags() {
        return this.f13358l;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public int getFPS() {
        return this.f13349c;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public int getRenderMode() {
        return this.f13351e.m13189b();
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public C4694t.a getViewType() {
        return C4694t.a.OPENGL_ES;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public void onAttachedToWindow() {
        if (this.f13353g && this.f13352f != null) {
            j jVar = this.f13351e;
            int iM13189b = jVar != null ? jVar.m13189b() : 1;
            j jVar2 = new j(this.f13350d);
            this.f13351e = jVar2;
            if (iM13189b != 1) {
                jVar2.m13185a(iM13189b);
            }
            this.f13351e.start();
        }
        this.f13353g = false;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public void onDetachedFromWindow() {
        j jVar = this.f13351e;
        if (jVar != null) {
            jVar.m13193g();
        }
        this.f13353g = true;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public void onPause() {
        this.f13351e.m13191d();
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public void onResume() {
        this.f13351e.m13192e();
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public void queueEvent(Runnable runnable) {
        this.f13351e.m13187a(runnable);
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public void requestRender() {
        this.f13351e.m13194h();
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public void setDebugFlags(int i9) {
        this.f13358l = i9;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public void setFPS(int i9) {
        if (i9 <= 0) {
            return;
        }
        if (i9 > 60) {
            i9 = 60;
        }
        this.f13349c = i9;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public void setRenderMode(int i9) {
        this.f13351e.m13185a(i9);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i9, int i10, int i11) {
        this.f13351e.m13186a(i10, i11);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f13351e.m13195k();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f13351e.m13196l();
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        j jVar = this.f13351e;
        if (jVar != null) {
            jVar.m13190b(runnable);
        }
    }

    public C4680f(SurfaceView surfaceView) {
        this.f13348b = new WeakReference<>(surfaceView);
    }

    /* renamed from: b */
    private void m13148b() {
        if (this.f13351e != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    /* renamed from: a */
    public void m13158a(g gVar) {
        m13148b();
        this.f13355i = gVar;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C4693s
    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        m13148b();
        if (this.f13354h == null) {
            this.f13354h = new n(true);
        }
        if (this.f13355i == null) {
            this.f13355i = new d();
        }
        if (this.f13356j == null) {
            this.f13356j = new e();
        }
        this.f13352f = surfaceRenderer;
        j jVar = new j(this.f13350d);
        this.f13351e = jVar;
        jVar.start();
    }

    /* renamed from: a */
    public void m13157a(f fVar) {
        m13148b();
        this.f13354h = fVar;
    }

    /* renamed from: a */
    public void m13159a(boolean z9) {
        m13157a(new n(z9));
    }

    /* renamed from: a */
    public void m13156a(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        m13157a(new c(i9, i10, i11, i12, i13, i14, i15, i16));
    }

    /* renamed from: a */
    public void m13155a(int i9) {
        m13148b();
        this.f13359m = i9;
    }

    /* renamed from: a */
    private Bitmap m13144a(int i9, int i10, int i11, int i12, GL10 gl10, Bitmap.Config config) {
        int i13 = i11 * i12;
        int[] iArr = new int[i13];
        int[] iArr2 = new int[i13];
        IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
        intBufferWrap.position(0);
        try {
            gl10.glReadPixels(i9, i10, i11, i12, 6408, 5121, intBufferWrap);
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = i14 * i11;
                int i16 = ((i12 - i14) - 1) * i11;
                for (int i17 = 0; i17 < i11; i17++) {
                    int i18 = iArr[i15 + i17];
                    iArr2[i16 + i17] = (i18 & (-16711936)) | ((i18 << 16) & 16711680) | ((i18 >> 16) & 255);
                }
            }
            if (config == null) {
                return Bitmap.createBitmap(iArr2, i11, i12, Bitmap.Config.ARGB_8888);
            }
            return Bitmap.createBitmap(iArr2, i11, i12, config);
        } catch (GLException unused) {
            return null;
        } catch (OutOfMemoryError e10) {
            Log.e("OutOfMemoryError", " createBitmap cause OutOfMemoryError : " + e10.getMessage());
            return null;
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
