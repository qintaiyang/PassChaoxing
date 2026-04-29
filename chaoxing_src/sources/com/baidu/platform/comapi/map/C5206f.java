package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.opengl.GLDebugHelper;
import android.opengl.GLException;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.baidu.platform.comapi.map.C5220t;
import com.heytap.mcssdk.constant.MessageConstant;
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
class C5206f implements InterfaceSurfaceHolderCallback2C5219s {

    /* renamed from: a */
    private static final k f15074a = new k();

    /* renamed from: b */
    private WeakReference<SurfaceView> f15075b;

    /* renamed from: c */
    private int f15076c = 60;

    /* renamed from: d */
    private final WeakReference<C5206f> f15077d = new WeakReference<>(this);

    /* renamed from: e */
    private j f15078e;

    /* renamed from: f */
    private SurfaceRenderer f15079f;

    /* renamed from: g */
    private boolean f15080g;

    /* renamed from: h */
    private f f15081h;

    /* renamed from: i */
    private g f15082i;

    /* renamed from: j */
    private h f15083j;

    /* renamed from: k */
    private l f15084k;

    /* renamed from: l */
    private int f15085l;

    /* renamed from: m */
    private int f15086m;

    /* renamed from: n */
    private boolean f15087n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$b */
    public abstract class b implements f {

        /* renamed from: a */
        protected int[] f15088a;

        /* renamed from: a */
        private int[] m16445a(int[] iArr) {
            if (C5206f.this.f15086m != 2 && C5206f.this.f15086m != 3) {
                return iArr;
            }
            if (C5206f.this.f15086m == 3) {
                int length = iArr.length;
                int[] iArr2 = new int[length + 2];
                int i11 = length - 1;
                System.arraycopy(iArr, 0, iArr2, 0, i11);
                iArr2[i11] = 12352;
                iArr2[length] = 64;
                iArr2[length + 1] = 12344;
                return iArr2;
            }
            int length2 = iArr.length;
            int[] iArr3 = new int[length2 - 2];
            int i12 = length2 - 5;
            System.arraycopy(iArr, 0, iArr3, 0, i12);
            iArr3[i12] = 12352;
            iArr3[length2 - 4] = 4;
            iArr3[length2 - 3] = 12344;
            return iArr3;
        }

        /* renamed from: a */
        public abstract EGLConfig mo16446a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // com.baidu.platform.comapi.map.C5206f.f
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f15088a, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i11 = iArr[0];
            if (i11 <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i11];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f15088a, eGLConfigArr, i11, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig eGLConfigMo16446a = mo16446a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigMo16446a != null) {
                return eGLConfigMo16446a;
            }
            throw new IllegalArgumentException("No config chosen");
        }

        public b(int[] iArr) {
            this.f15088a = m16445a(iArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$c */
    public class c extends b {

        /* renamed from: c */
        private int[] f15090c;

        /* renamed from: d */
        protected int f15091d;

        /* renamed from: e */
        protected int f15092e;

        /* renamed from: f */
        protected int f15093f;

        /* renamed from: g */
        protected int f15094g;

        /* renamed from: h */
        protected int f15095h;

        /* renamed from: i */
        protected int f15096i;

        /* renamed from: j */
        protected int f15097j;

        /* renamed from: k */
        protected int f15098k;

        @Override // com.baidu.platform.comapi.map.C5206f.b
        /* renamed from: a */
        public EGLConfig mo16446a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            EGLConfig eGLConfig = null;
            int i11 = 0;
            while (i11 < length) {
                EGLConfig eGLConfig2 = eGLConfigArr[i11];
                EGL10 egl102 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iM16447a = m16447a(egl102, eGLDisplay2, eGLConfig2, 12325, 0);
                int iM16447a2 = m16447a(egl102, eGLDisplay2, eGLConfig2, 12326, 0);
                if (iM16447a >= this.f15095h && iM16447a2 >= this.f15096i) {
                    int iM16447a3 = m16447a(egl102, eGLDisplay2, eGLConfig2, 12324, 0);
                    int iM16447a4 = m16447a(egl102, eGLDisplay2, eGLConfig2, 12323, 0);
                    int iM16447a5 = m16447a(egl102, eGLDisplay2, eGLConfig2, 12322, 0);
                    int iM16447a6 = m16447a(egl102, eGLDisplay2, eGLConfig2, 12321, 0);
                    if (iM16447a3 == this.f15091d && iM16447a4 == this.f15092e && iM16447a5 == this.f15093f && iM16447a6 == this.f15094g) {
                        if (eGLConfig == null) {
                            eGLConfig = eGLConfig2;
                        }
                        if (m16447a(egl102, eGLDisplay2, eGLConfig2, 12337, 0) == this.f15098k) {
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

        public c(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            super(new int[]{12324, i11, 12323, i12, 12322, i13, 12321, i14, 12325, i15, 12326, i16, 12338, i17, 12337, i18, 12344});
            this.f15090c = new int[1];
            this.f15091d = i11;
            this.f15092e = i12;
            this.f15093f = i13;
            this.f15094g = i14;
            this.f15095h = i15;
            this.f15096i = i16;
            this.f15097j = i17;
            this.f15098k = i18;
        }

        /* renamed from: a */
        private int m16447a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i11, int i12) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i11, this.f15090c) ? this.f15090c[0] : i12;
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
        private WeakReference<C5206f> f15102a;

        /* renamed from: b */
        EGL10 f15103b;

        /* renamed from: c */
        EGLDisplay f15104c;

        /* renamed from: d */
        EGLSurface f15105d;

        /* renamed from: e */
        EGLConfig f15106e;

        /* renamed from: f */
        EGLContext f15107f;

        /* renamed from: a */
        public GL m16455a() {
            GL gl2 = this.f15107f.getGL();
            C5206f c5206f = this.f15102a.get();
            if (c5206f == null) {
                return gl2;
            }
            if (c5206f.f15084k != null) {
                gl2 = c5206f.f15084k.m16480a(gl2);
            }
            if ((c5206f.f15085l & 3) != 0) {
                return GLDebugHelper.wrap(gl2, (c5206f.f15085l & 1) == 0 ? 0 : 1, (c5206f.f15085l & 2) != 0 ? new m() : null);
            }
            return gl2;
        }

        /* renamed from: b */
        public boolean m16456b() {
            if (this.f15103b == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.f15104c == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.f15106e == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            m16454d();
            C5206f c5206f = this.f15102a.get();
            if (c5206f != null) {
                this.f15105d = c5206f.f15083j.createWindowSurface(this.f15103b, this.f15104c, this.f15106e, c5206f.m16443d());
            } else {
                this.f15105d = null;
            }
            EGLSurface eGLSurface = this.f15105d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f15103b.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f15103b.eglMakeCurrent(this.f15104c, eGLSurface, eGLSurface, this.f15107f)) {
                return true;
            }
            m16451a("EGLHelper", "eglMakeCurrent", this.f15103b.eglGetError());
            return false;
        }

        /* renamed from: d */
        private void m16454d() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.f15105d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f15103b.eglMakeCurrent(this.f15104c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            C5206f c5206f = this.f15102a.get();
            if (c5206f != null) {
                c5206f.f15083j.destroySurface(this.f15103b, this.f15104c, this.f15105d);
            }
            this.f15105d = null;
        }

        /* renamed from: e */
        public void m16458e() {
            if (this.f15107f != null) {
                C5206f c5206f = this.f15102a.get();
                if (c5206f != null) {
                    c5206f.f15082i.destroyContext(this.f15103b, this.f15104c, this.f15107f);
                }
                this.f15107f = null;
            }
            EGLDisplay eGLDisplay = this.f15104c;
            if (eGLDisplay != null) {
                this.f15103b.eglTerminate(eGLDisplay);
                this.f15104c = null;
            }
        }

        /* renamed from: g */
        public int m16460g() {
            return !this.f15103b.eglSwapBuffers(this.f15104c, this.f15105d) ? this.f15103b.eglGetError() : MessageConstant.CommandId.COMMAND_BASE;
        }

        public i(WeakReference<C5206f> weakReference) {
            this.f15102a = weakReference;
        }

        /* renamed from: c */
        public void m16457c() {
            m16454d();
        }

        /* renamed from: f */
        public void m16459f() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f15103b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f15104c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay != EGL10.EGL_NO_DISPLAY) {
                if (this.f15103b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                    C5206f c5206f = this.f15102a.get();
                    if (c5206f == null) {
                        this.f15106e = null;
                        this.f15107f = null;
                    } else {
                        this.f15106e = c5206f.f15081h.chooseConfig(this.f15103b, this.f15104c);
                        this.f15107f = c5206f.f15082i.createContext(this.f15103b, this.f15104c, this.f15106e);
                    }
                    EGLContext eGLContext = this.f15107f;
                    if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                        this.f15107f = null;
                        m16450a("createContext");
                    }
                    this.f15105d = null;
                    return;
                }
                throw new RuntimeException("eglInitialize failed");
            }
            throw new RuntimeException("eglGetDisplay failed");
        }

        /* renamed from: a */
        private void m16450a(String str) {
            m16453b(str, this.f15103b.eglGetError());
        }

        /* renamed from: a */
        public static void m16451a(String str, String str2, int i11) {
            Log.w(str, m16449a(str2, i11));
        }

        /* renamed from: a */
        public static String m16449a(String str, int i11) {
            return str + " failed: " + m16448a(i11);
        }

        /* renamed from: a */
        private static String m16448a(int i11) {
            switch (i11) {
                case MessageConstant.CommandId.COMMAND_BASE /* 12288 */:
                    return "EGL_SUCCESS";
                case 12289:
                    return "EGL_NOT_INITIALIZED";
                case MessageConstant.CommandId.COMMAND_UNREGISTER /* 12290 */:
                    return "EGL_BAD_ACCESS";
                case MessageConstant.CommandId.COMMAND_STATISTIC /* 12291 */:
                    return "EGL_BAD_ALLOC";
                case MessageConstant.CommandId.COMMAND_SET_ALIAS /* 12292 */:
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
                case MessageConstant.CommandId.COMMAND_SET_PUSH_TIME /* 12298 */:
                    return "EGL_BAD_NATIVE_PIXMAP";
                case MessageConstant.CommandId.COMMAND_PAUSE_PUSH /* 12299 */:
                    return "EGL_BAD_NATIVE_WINDOW";
                case MessageConstant.CommandId.COMMAND_RESUME_PUSH /* 12300 */:
                    return "EGL_BAD_PARAMETER";
                case 12301:
                    return "EGL_BAD_SURFACE";
                case 12302:
                    return "EGL_CONTEXT_LOST";
                default:
                    return m16452b(i11);
            }
        }

        /* renamed from: b */
        public static void m16453b(String str, int i11) {
            throw new RuntimeException(m16449a(str, i11));
        }

        /* renamed from: b */
        private static String m16452b(int i11) {
            return "0x" + Integer.toHexString(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$j */
    public static class j extends Thread {

        /* renamed from: a */
        private boolean f15108a;

        /* renamed from: b */
        private boolean f15109b;

        /* renamed from: c */
        private boolean f15110c;

        /* renamed from: d */
        private boolean f15111d;

        /* renamed from: e */
        private boolean f15112e;

        /* renamed from: f */
        private boolean f15113f;

        /* renamed from: g */
        private boolean f15114g;

        /* renamed from: h */
        private boolean f15115h;

        /* renamed from: i */
        private boolean f15116i;

        /* renamed from: j */
        private boolean f15117j;

        /* renamed from: k */
        private boolean f15118k;

        /* renamed from: q */
        private boolean f15124q;

        /* renamed from: u */
        private i f15128u;

        /* renamed from: v */
        private WeakReference<C5206f> f15129v;

        /* renamed from: r */
        private ArrayList<Runnable> f15125r = new ArrayList<>();

        /* renamed from: s */
        private boolean f15126s = true;

        /* renamed from: t */
        private Runnable f15127t = null;

        /* renamed from: l */
        private int f15119l = 0;

        /* renamed from: m */
        private int f15120m = 0;

        /* renamed from: o */
        private boolean f15122o = true;

        /* renamed from: n */
        private int f15121n = 1;

        /* renamed from: p */
        private boolean f15123p = false;

        /* renamed from: b */
        public int m16470b() {
            int i11;
            synchronized (C5206f.f15074a) {
                i11 = this.f15121n;
            }
            return i11;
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
        private void m16462c() throws InterruptedException {
            boolean z11;
            boolean z12;
            long jCurrentTimeMillis;
            C5206f c5206f;
            int fps;
            int iM16460g;
            long jCurrentTimeMillis2;
            long j11;
            j jVar = this;
            jVar.f15128u = new i(jVar.f15129v);
            jVar.f15115h = false;
            jVar.f15116i = false;
            jVar.f15123p = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            Runnable runnable = null;
            GL10 gl10 = null;
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            boolean z21 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (C5206f.f15074a) {
                            while (!jVar.f15108a) {
                                if (jVar.f15125r.isEmpty()) {
                                    boolean z22 = jVar.f15111d;
                                    boolean z23 = jVar.f15110c;
                                    if (z22 != z23) {
                                        jVar.f15111d = z23;
                                        C5206f.f15074a.notifyAll();
                                    } else {
                                        z23 = false;
                                    }
                                    if (jVar.f15118k) {
                                        jVar.m16465j();
                                        jVar.m16464i();
                                        jVar.f15118k = false;
                                        z15 = true;
                                    }
                                    if (z13) {
                                        jVar.m16465j();
                                        jVar.m16464i();
                                        z13 = false;
                                    }
                                    if (z23 && jVar.f15116i) {
                                        jVar.m16465j();
                                    }
                                    if (z23 && jVar.f15115h) {
                                        C5206f c5206f2 = jVar.f15129v.get();
                                        if (!(c5206f2 == null ? false : c5206f2.f15087n)) {
                                            jVar.m16464i();
                                        }
                                    }
                                    if (!jVar.f15112e && !jVar.f15114g) {
                                        if (jVar.f15116i) {
                                            jVar.m16465j();
                                        }
                                        jVar.f15114g = true;
                                        jVar.f15113f = false;
                                        C5206f.f15074a.notifyAll();
                                    }
                                    if (jVar.f15112e && jVar.f15114g) {
                                        jVar.f15114g = false;
                                        C5206f.f15074a.notifyAll();
                                    }
                                    if (z14) {
                                        jVar.f15123p = false;
                                        jVar.f15124q = true;
                                        C5206f.f15074a.notifyAll();
                                        z14 = false;
                                    }
                                    Runnable runnable2 = jVar.f15127t;
                                    if (runnable2 != null) {
                                        jVar.f15127t = null;
                                        runnable = runnable2;
                                    }
                                    if (jVar.m16463f()) {
                                        if (!jVar.f15115h) {
                                            if (z15) {
                                                z15 = false;
                                            } else {
                                                try {
                                                    jVar.f15128u.m16459f();
                                                    jVar.f15115h = true;
                                                    C5206f.f15074a.notifyAll();
                                                    z16 = true;
                                                } catch (RuntimeException e11) {
                                                    C5206f.f15074a.m16478a(jVar);
                                                    throw e11;
                                                }
                                            }
                                        }
                                        if (jVar.f15115h && !jVar.f15116i) {
                                            jVar.f15116i = true;
                                            z17 = true;
                                            z18 = true;
                                            z19 = true;
                                        }
                                        if (jVar.f15116i) {
                                            if (jVar.f15126s) {
                                                i11 = jVar.f15119l;
                                                i12 = jVar.f15120m;
                                                jVar.f15123p = true;
                                                jVar.f15126s = false;
                                                z17 = true;
                                                z19 = true;
                                            }
                                            jVar.f15122o = false;
                                            C5206f.f15074a.notifyAll();
                                            if (jVar.f15123p) {
                                                z21 = true;
                                            }
                                        }
                                    } else if (runnable != null) {
                                        Log.w("GLRenderControl", "Warning, !readyToDraw() but waiting for draw finished! Early reporting draw finished.");
                                        runnable.run();
                                        runnable = null;
                                    }
                                    C5206f.f15074a.wait();
                                    jVar = this;
                                } else {
                                    runnableRemove = jVar.f15125r.remove(0);
                                }
                            }
                            synchronized (C5206f.f15074a) {
                                jVar.m16465j();
                                jVar.m16464i();
                            }
                            return;
                        }
                    } catch (Throwable th2) {
                        synchronized (C5206f.f15074a) {
                        }
                    }
                    if (runnableRemove != null) {
                        break;
                    }
                    if (z17) {
                        if (jVar.f15128u.m16456b()) {
                            synchronized (C5206f.f15074a) {
                                jVar.f15117j = true;
                                C5206f.f15074a.notifyAll();
                            }
                            z17 = false;
                            if (z18) {
                            }
                            if (z16) {
                            }
                            if (z19) {
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            c5206f = jVar.f15129v.get();
                            if (c5206f == null) {
                            }
                            iM16460g = jVar.f15128u.m16460g();
                            if (iM16460g != 12288) {
                            }
                            if (z21) {
                            }
                            jCurrentTimeMillis2 = System.currentTimeMillis();
                            if (fps < 60) {
                                j11 = (1000 / fps) - (jCurrentTimeMillis2 - jCurrentTimeMillis);
                                if (j11 > 1) {
                                }
                            }
                            z14 = z12;
                            z13 = z11;
                        } else {
                            synchronized (C5206f.f15074a) {
                                jVar.f15117j = true;
                                jVar.f15113f = true;
                                C5206f.f15074a.notifyAll();
                            }
                        }
                        synchronized (C5206f.f15074a) {
                            m16465j();
                            m16464i();
                            throw th2;
                        }
                    }
                    if (z18) {
                        gl10 = (GL10) jVar.f15128u.m16455a();
                        z18 = false;
                    }
                    if (z16) {
                        z11 = z13;
                        z12 = z14;
                    } else {
                        C5206f c5206f3 = jVar.f15129v.get();
                        if (c5206f3 != null) {
                            try {
                                z11 = z13;
                                z12 = z14;
                                c5206f3.f15079f.onSurfaceCreated(null, c5206f3.m16444e(), c5206f3.m16442c(), 0);
                                Log.d("GLRenderControl", "mRenderer.onSurfaceCreated");
                            } catch (Throwable th3) {
                                Log.d("GLRenderControl", "mRenderer.onSurfaceCreated");
                                throw th3;
                            }
                        } else {
                            z11 = z13;
                            z12 = z14;
                        }
                        z16 = false;
                    }
                    if (z19) {
                        C5206f c5206f4 = jVar.f15129v.get();
                        if (c5206f4 != null) {
                            try {
                                c5206f4.f15079f.onSurfaceChanged(i11, i12);
                                Log.d("GLRenderControl", "mRenderer.onSurfaceChanged");
                            } catch (Throwable th4) {
                                Log.d("GLRenderControl", "mRenderer.onSurfaceChanged");
                                throw th4;
                            }
                        }
                        z19 = false;
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                    c5206f = jVar.f15129v.get();
                    if (c5206f == null) {
                        try {
                            c5206f.f15079f.onDrawFrame(gl10);
                            if (runnable != null) {
                                runnable.run();
                                runnable = null;
                            }
                            fps = c5206f.getFPS();
                        } finally {
                        }
                    } else {
                        fps = 60;
                    }
                    iM16460g = jVar.f15128u.m16460g();
                    if (iM16460g != 12288) {
                        if (iM16460g != 12302) {
                            i.m16451a("GLThread", "eglSwapBuffers", iM16460g);
                            synchronized (C5206f.f15074a) {
                                jVar.f15113f = true;
                                C5206f.f15074a.notifyAll();
                            }
                        } else {
                            z11 = true;
                        }
                    }
                    if (z21) {
                        z21 = false;
                        z12 = true;
                    }
                    jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (fps < 60 && fps > 0) {
                        j11 = (1000 / fps) - (jCurrentTimeMillis2 - jCurrentTimeMillis);
                        if (j11 > 1) {
                            synchronized (C5206f.f15074a) {
                                C5206f.f15074a.wait(j11);
                            }
                        }
                    }
                    z14 = z12;
                    z13 = z11;
                    jVar = this;
                }
                runnableRemove.run();
            }
        }

        /* renamed from: f */
        private boolean m16463f() {
            if (this.f15111d || !this.f15112e || this.f15113f || this.f15119l <= 0 || this.f15120m <= 0) {
                return false;
            }
            return this.f15122o || this.f15121n == 1;
        }

        /* renamed from: i */
        private void m16464i() {
            if (this.f15115h) {
                this.f15128u.m16458e();
                this.f15115h = false;
                C5206f.f15074a.m16478a(this);
            }
        }

        /* renamed from: j */
        private void m16465j() {
            if (this.f15116i) {
                this.f15116i = false;
                this.f15128u.m16457c();
            }
        }

        /* renamed from: a */
        public boolean m16469a() {
            return this.f15115h && this.f15116i && m16463f();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                m16462c();
            } catch (InterruptedException unused) {
            } catch (Throwable th2) {
                C5206f.f15074a.m16479b(this);
                throw th2;
            }
            C5206f.f15074a.m16479b(this);
        }

        public j(WeakReference<C5206f> weakReference) {
            this.f15129v = weakReference;
            setPriority(10);
        }

        /* renamed from: a */
        public void m16466a(int i11) {
            if (i11 >= 0 && i11 <= 1) {
                synchronized (C5206f.f15074a) {
                    this.f15121n = i11;
                    C5206f.f15074a.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("renderMode");
        }

        /* renamed from: d */
        public void m16472d() {
            synchronized (C5206f.f15074a) {
                this.f15110c = true;
                C5206f.f15074a.notifyAll();
                while (!this.f15109b && !this.f15111d) {
                    try {
                        C5206f.f15074a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: e */
        public void m16473e() {
            synchronized (C5206f.f15074a) {
                this.f15110c = false;
                this.f15122o = true;
                this.f15124q = false;
                C5206f.f15074a.notifyAll();
                while (!this.f15109b && this.f15111d && !this.f15124q) {
                    try {
                        C5206f.f15074a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: g */
        public void m16474g() {
            synchronized (C5206f.f15074a) {
                this.f15108a = true;
                C5206f.f15074a.notifyAll();
                while (!this.f15109b) {
                    try {
                        C5206f.f15074a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: h */
        public void m16475h() {
            synchronized (C5206f.f15074a) {
                this.f15122o = true;
                C5206f.f15074a.notifyAll();
            }
        }

        /* renamed from: k */
        public void m16476k() {
            synchronized (C5206f.f15074a) {
                this.f15112e = true;
                this.f15117j = false;
                C5206f.f15074a.notifyAll();
                while (this.f15114g && !this.f15117j && !this.f15109b) {
                    try {
                        C5206f.f15074a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: l */
        public void m16477l() {
            synchronized (C5206f.f15074a) {
                this.f15112e = false;
                C5206f.f15074a.notifyAll();
                while (!this.f15114g && !this.f15109b) {
                    try {
                        C5206f.f15074a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: b */
        public void m16471b(Runnable runnable) {
            synchronized (C5206f.f15074a) {
                try {
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    this.f15123p = true;
                    this.f15122o = true;
                    this.f15124q = false;
                    this.f15127t = runnable;
                    C5206f.f15074a.notifyAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: a */
        public void m16467a(int i11, int i12) {
            synchronized (C5206f.f15074a) {
                try {
                    this.f15119l = i11;
                    this.f15120m = i12;
                    this.f15126s = true;
                    this.f15122o = true;
                    this.f15124q = false;
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    C5206f.f15074a.notifyAll();
                    while (!this.f15109b && !this.f15111d && !this.f15124q && m16469a()) {
                        try {
                            C5206f.f15074a.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: a */
        public void m16468a(Runnable runnable) {
            if (runnable != null) {
                synchronized (C5206f.f15074a) {
                    this.f15125r.add(runnable);
                    C5206f.f15074a.notifyAll();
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
        GL m16480a(GL gl2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$m */
    public static class m extends Writer {

        /* renamed from: a */
        private StringBuilder f15130a = new StringBuilder();

        @Override // java.io.Writer
        public void write(char[] cArr, int i11, int i12) {
            for (int i13 = 0; i13 < i12; i13++) {
                char c11 = cArr[i11 + i13];
                if (c11 == '\n') {
                    m16481a();
                } else {
                    this.f15130a.append(c11);
                }
            }
        }

        /* renamed from: a */
        private void m16481a() {
            if (this.f15130a.length() > 0) {
                Log.v("GLSurfaceView26", this.f15130a.toString());
                StringBuilder sb2 = this.f15130a;
                sb2.delete(0, sb2.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m16481a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            m16481a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$n */
    public class n extends c {
        public n(boolean z11) {
            super(8, 8, 8, 0, z11 ? 16 : 0, 0, 1, 4);
        }
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public Bitmap captureImageFromSurface(int i11, int i12, int i13, int i14, Object obj, Bitmap.Config config) {
        return m16425a(i11, i12, i13, i14, (GL10) obj, config);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$d */
    public class d implements g {

        /* renamed from: a */
        private int f15100a;

        private d() {
            this.f15100a = 12440;
        }

        @Override // com.baidu.platform.comapi.map.C5206f.g
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f15100a, C5206f.this.f15086m, 12344};
            if (C5206f.this.f15086m == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // com.baidu.platform.comapi.map.C5206f.g
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
                i.m16453b("eglDestroyContex", egl10.eglGetError());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.f$e */
    public static class e implements h {
        private e() {
        }

        @Override // com.baidu.platform.comapi.map.C5206f.h
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e11) {
                Log.e("GLRenderControl", "eglCreateWindowSurface", e11);
                return null;
            }
        }

        @Override // com.baidu.platform.comapi.map.C5206f.h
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
        public synchronized void m16479b(j jVar) {
            jVar.f15109b = true;
            notifyAll();
        }

        /* renamed from: a */
        public void m16478a(j jVar) {
            notifyAll();
        }
    }

    /* renamed from: b */
    public void m16441b(boolean z11) {
        this.f15087n = z11;
    }

    /* renamed from: c */
    public int m16442c() {
        SurfaceView surfaceView = this.f15075b.get();
        if (surfaceView != null) {
            return surfaceView.getHeight();
        }
        return 0;
    }

    /* renamed from: d */
    public SurfaceHolder m16443d() {
        SurfaceView surfaceView = this.f15075b.get();
        if (surfaceView != null) {
            return surfaceView.getHolder();
        }
        return null;
    }

    /* renamed from: e */
    public int m16444e() {
        SurfaceView surfaceView = this.f15075b.get();
        if (surfaceView != null) {
            return surfaceView.getWidth();
        }
        return 0;
    }

    public void finalize() throws Throwable {
        try {
            j jVar = this.f15078e;
            if (jVar != null) {
                jVar.m16474g();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public int getDebugFlags() {
        return this.f15085l;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public int getFPS() {
        return this.f15076c;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public int getRenderMode() {
        return this.f15078e.m16470b();
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public C5220t.a getViewType() {
        return C5220t.a.OPENGL_ES;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public void onAttachedToWindow() {
        if (this.f15080g && this.f15079f != null) {
            j jVar = this.f15078e;
            int iM16470b = jVar != null ? jVar.m16470b() : 1;
            j jVar2 = new j(this.f15077d);
            this.f15078e = jVar2;
            if (iM16470b != 1) {
                jVar2.m16466a(iM16470b);
            }
            this.f15078e.start();
        }
        this.f15080g = false;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public void onDetachedFromWindow() {
        j jVar = this.f15078e;
        if (jVar != null) {
            jVar.m16474g();
        }
        this.f15080g = true;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public void onPause() {
        this.f15078e.m16472d();
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public void onResume() {
        this.f15078e.m16473e();
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public void queueEvent(Runnable runnable) {
        this.f15078e.m16468a(runnable);
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public void requestRender() {
        this.f15078e.m16475h();
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public void setDebugFlags(int i11) {
        this.f15085l = i11;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public void setFPS(int i11) {
        if (i11 <= 0) {
            return;
        }
        if (i11 > 60) {
            i11 = 60;
        }
        this.f15076c = i11;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public void setRenderMode(int i11) {
        this.f15078e.m16466a(i11);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        this.f15078e.m16467a(i12, i13);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f15078e.m16476k();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f15078e.m16477l();
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        j jVar = this.f15078e;
        if (jVar != null) {
            jVar.m16471b(runnable);
        }
    }

    public C5206f(SurfaceView surfaceView) {
        this.f15075b = new WeakReference<>(surfaceView);
    }

    /* renamed from: b */
    private void m16429b() {
        if (this.f15078e != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    /* renamed from: a */
    public void m16439a(g gVar) {
        m16429b();
        this.f15082i = gVar;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C5219s
    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        m16429b();
        if (this.f15081h == null) {
            this.f15081h = new n(true);
        }
        if (this.f15082i == null) {
            this.f15082i = new d();
        }
        if (this.f15083j == null) {
            this.f15083j = new e();
        }
        this.f15079f = surfaceRenderer;
        j jVar = new j(this.f15077d);
        this.f15078e = jVar;
        jVar.start();
    }

    /* renamed from: a */
    public void m16438a(f fVar) {
        m16429b();
        this.f15081h = fVar;
    }

    /* renamed from: a */
    public void m16440a(boolean z11) {
        m16438a(new n(z11));
    }

    /* renamed from: a */
    public void m16437a(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        m16438a(new c(i11, i12, i13, i14, i15, i16, i17, i18));
    }

    /* renamed from: a */
    public void m16436a(int i11) {
        m16429b();
        this.f15086m = i11;
    }

    /* renamed from: a */
    private Bitmap m16425a(int i11, int i12, int i13, int i14, GL10 gl10, Bitmap.Config config) {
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

    @Override // android.view.SurfaceHolder.Callback2
    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
