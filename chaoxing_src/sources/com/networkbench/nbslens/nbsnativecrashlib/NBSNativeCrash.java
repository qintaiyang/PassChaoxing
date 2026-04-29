package com.networkbench.nbslens.nbsnativecrashlib;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class NBSNativeCrash {
    private static String appId;
    private static String appVersion;
    private static boolean initialized;
    private static String logDir;
    private static InterfaceC29813h logger = new C29808c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.nbslens.nbsnativecrashlib.NBSNativeCrash$a */
    public static class C29804a {

        /* renamed from: a */
        String f112832a = null;

        /* renamed from: b */
        String f112833b = null;

        /* renamed from: c */
        int f112834c = 5000;

        /* renamed from: d */
        InterfaceC29813h f112835d = null;

        /* renamed from: e */
        int f112836e = 0;

        /* renamed from: f */
        int f112837f = 128;

        /* renamed from: g */
        boolean f112838g = true;

        /* renamed from: h */
        boolean f112839h = true;

        /* renamed from: i */
        int f112840i = 10;

        /* renamed from: j */
        int f112841j = 50;

        /* renamed from: k */
        int f112842k = 50;

        /* renamed from: l */
        int f112843l = 200;

        /* renamed from: m */
        boolean f112844m = true;

        /* renamed from: n */
        boolean f112845n = true;

        /* renamed from: o */
        boolean f112846o = true;

        /* renamed from: p */
        int f112847p = 0;

        /* renamed from: q */
        String[] f112848q = null;

        /* renamed from: r */
        InterfaceC29811f f112849r = null;

        /* renamed from: s */
        boolean f112850s = true;

        /* renamed from: t */
        boolean f112851t = true;

        /* renamed from: u */
        int f112852u = 10;

        /* renamed from: v */
        int f112853v = 50;

        /* renamed from: w */
        int f112854w = 50;

        /* renamed from: x */
        int f112855x = 200;

        /* renamed from: y */
        boolean f112856y = true;

        /* renamed from: z */
        boolean f112857z = false;

        /* renamed from: A */
        boolean f112816A = false;

        /* renamed from: B */
        boolean f112817B = false;

        /* renamed from: C */
        boolean f112818C = false;

        /* renamed from: D */
        int f112819D = 0;

        /* renamed from: E */
        String[] f112820E = null;

        /* renamed from: F */
        InterfaceC29811f f112821F = null;

        /* renamed from: G */
        boolean f112822G = false;

        /* renamed from: H */
        boolean f112823H = true;

        /* renamed from: I */
        boolean f112824I = true;

        /* renamed from: J */
        int f112825J = 10;

        /* renamed from: K */
        int f112826K = 50;

        /* renamed from: L */
        int f112827L = 50;

        /* renamed from: M */
        int f112828M = 200;

        /* renamed from: N */
        boolean f112829N = true;

        /* renamed from: O */
        boolean f112830O = true;

        /* renamed from: P */
        InterfaceC29811f f112831P = null;

        /* renamed from: a */
        public C29804a m120499a(String str) {
            this.f112832a = str;
            return this;
        }

        /* renamed from: b */
        public C29804a m120505b(String str) {
            this.f112833b = str;
            return this;
        }

        /* renamed from: c */
        public C29804a m120509c(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.f112837f = i11;
            return this;
        }

        /* renamed from: d */
        public C29804a m120513d(int i11) {
            if (i11 < 1) {
                i11 = 1;
            }
            this.f112840i = i11;
            return this;
        }

        /* renamed from: e */
        public C29804a m120516e(int i11) {
            this.f112841j = i11;
            return this;
        }

        /* renamed from: f */
        public C29804a m120519f(int i11) {
            this.f112842k = i11;
            return this;
        }

        /* renamed from: g */
        public C29804a m120521g(int i11) {
            this.f112843l = i11;
            return this;
        }

        /* renamed from: h */
        public C29804a m120523h(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.f112847p = i11;
            return this;
        }

        /* renamed from: i */
        public C29804a m120525i(int i11) {
            if (i11 < 1) {
                i11 = 1;
            }
            this.f112852u = i11;
            return this;
        }

        /* renamed from: j */
        public C29804a m120527j(int i11) {
            this.f112853v = i11;
            return this;
        }

        /* renamed from: k */
        public C29804a m120529k(int i11) {
            this.f112854w = i11;
            return this;
        }

        /* renamed from: l */
        public C29804a m120531l(int i11) {
            this.f112855x = i11;
            return this;
        }

        /* renamed from: m */
        public C29804a m120533m(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.f112819D = i11;
            return this;
        }

        /* renamed from: n */
        public C29804a m120535n(int i11) {
            if (i11 < 1) {
                i11 = 1;
            }
            this.f112825J = i11;
            return this;
        }

        /* renamed from: a */
        public C29804a m120496a(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.f112834c = i11;
            return this;
        }

        /* renamed from: b */
        public C29804a m120503b(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.f112836e = i11;
            return this;
        }

        /* renamed from: c */
        public C29804a m120511c(boolean z11) {
            this.f112845n = z11;
            return this;
        }

        /* renamed from: d */
        public C29804a m120514d(boolean z11) {
            this.f112846o = z11;
            return this;
        }

        /* renamed from: e */
        public C29804a m120517e(boolean z11) {
            this.f112851t = z11;
            return this;
        }

        /* renamed from: f */
        public C29804a m120520f(boolean z11) {
            this.f112856y = z11;
            return this;
        }

        /* renamed from: g */
        public C29804a m120522g(boolean z11) {
            this.f112857z = z11;
            return this;
        }

        /* renamed from: h */
        public C29804a m120524h(boolean z11) {
            this.f112816A = z11;
            return this;
        }

        /* renamed from: i */
        public C29804a m120526i(boolean z11) {
            this.f112817B = z11;
            return this;
        }

        /* renamed from: j */
        public C29804a m120528j(boolean z11) {
            this.f112818C = z11;
            return this;
        }

        /* renamed from: k */
        public C29804a m120530k(boolean z11) {
            this.f112823H = z11;
            return this;
        }

        /* renamed from: l */
        public C29804a m120532l(boolean z11) {
            this.f112824I = z11;
            return this;
        }

        /* renamed from: m */
        public C29804a m120534m(boolean z11) {
            this.f112829N = z11;
            return this;
        }

        /* renamed from: n */
        public C29804a m120536n(boolean z11) {
            this.f112830O = z11;
            return this;
        }

        /* renamed from: o */
        public C29804a m120537o(int i11) {
            this.f112826K = i11;
            return this;
        }

        /* renamed from: p */
        public C29804a m120538p(int i11) {
            this.f112827L = i11;
            return this;
        }

        /* renamed from: q */
        public C29804a m120539q(int i11) {
            this.f112828M = i11;
            return this;
        }

        /* renamed from: a */
        public C29804a m120498a(InterfaceC29813h interfaceC29813h) {
            this.f112835d = interfaceC29813h;
            return this;
        }

        /* renamed from: b */
        public C29804a m120502b() {
            this.f112838g = false;
            return this;
        }

        /* renamed from: c */
        public C29804a m120508c() {
            this.f112850s = true;
            return this;
        }

        /* renamed from: d */
        public C29804a m120512d() {
            this.f112850s = false;
            return this;
        }

        /* renamed from: e */
        public C29804a m120515e() {
            this.f112822G = true;
            return this;
        }

        /* renamed from: f */
        public C29804a m120518f() {
            this.f112822G = false;
            return this;
        }

        /* renamed from: a */
        public C29804a m120495a() {
            this.f112838g = true;
            return this;
        }

        /* renamed from: b */
        public C29804a m120506b(boolean z11) {
            this.f112844m = z11;
            return this;
        }

        /* renamed from: c */
        public C29804a m120510c(InterfaceC29811f interfaceC29811f) {
            this.f112831P = interfaceC29811f;
            return this;
        }

        /* renamed from: a */
        public C29804a m120500a(boolean z11) {
            this.f112839h = z11;
            return this;
        }

        /* renamed from: b */
        public C29804a m120507b(String[] strArr) {
            this.f112820E = strArr;
            return this;
        }

        /* renamed from: a */
        public C29804a m120501a(String[] strArr) {
            this.f112848q = strArr;
            return this;
        }

        /* renamed from: b */
        public C29804a m120504b(InterfaceC29811f interfaceC29811f) {
            this.f112821F = interfaceC29811f;
            return this;
        }

        /* renamed from: a */
        public C29804a m120497a(InterfaceC29811f interfaceC29811f) {
            this.f112849r = interfaceC29811f;
            return this;
        }
    }

    public static int init(Context context) {
        return init(context, null);
    }

    /* renamed from: a */
    public static String m120491a() {
        return appId;
    }

    /* renamed from: b */
    public static String m120492b() {
        return appVersion;
    }

    /* renamed from: c */
    public static String m120493c() {
        return logDir;
    }

    /* renamed from: d */
    public static InterfaceC29813h m120494d() {
        return logger;
    }

    public static synchronized int init(Context context, C29804a c29804a) {
        try {
            if (initialized) {
                return 0;
            }
            initialized = true;
            if (context == null) {
                return -1;
            }
            Context applicationContext = context.getApplicationContext();
            Context context2 = applicationContext != null ? applicationContext : context;
            C29804a c29804a2 = c29804a == null ? new C29804a() : c29804a;
            InterfaceC29813h interfaceC29813h = c29804a2.f112835d;
            if (interfaceC29813h != null) {
                logger = interfaceC29813h;
            }
            String packageName = context2.getPackageName();
            appId = packageName;
            if (TextUtils.isEmpty(packageName)) {
                appId = "unknown";
            }
            if (TextUtils.isEmpty(c29804a2.f112832a)) {
                c29804a2.f112832a = C29818m.m120626a(context2);
            }
            appVersion = c29804a2.f112832a;
            if (TextUtils.isEmpty(c29804a2.f112833b)) {
                c29804a2.f112833b = context2.getFilesDir() + "/tombstones";
            }
            logDir = c29804a2.f112833b;
            new Thread(new Runnable() { // from class: com.networkbench.nbslens.nbsnativecrashlib.NBSNativeCrash.1
                @Override // java.lang.Runnable
                public void run() {
                    C29816k.m120613h();
                }
            }).start();
            int iMyPid = Process.myPid();
            if (c29804a2.f112838g || c29804a2.f112822G) {
                String strM120627a = C29818m.m120627a(context2, iMyPid);
                if (c29804a2.f112822G && (TextUtils.isEmpty(strM120627a) || !strM120627a.equals(packageName))) {
                    c29804a2.f112822G = false;
                }
            }
            C29810e.m120563a().m120575a(c29804a2.f112833b, c29804a2.f112840i, c29804a2.f112852u, c29804a2.f112825J, c29804a2.f112836e, c29804a2.f112837f, c29804a2.f112834c);
            int iM120545a = (c29804a2.f112850s || c29804a2.f112822G) ? NativeHandler.m120540a().m120545a(context2, appId, c29804a2.f112832a, c29804a2.f112833b, c29804a2.f112850s, c29804a2.f112851t, c29804a2.f112853v, c29804a2.f112854w, c29804a2.f112855x, c29804a2.f112856y, c29804a2.f112857z, c29804a2.f112816A, c29804a2.f112817B, c29804a2.f112818C, c29804a2.f112819D, c29804a2.f112820E, c29804a2.f112821F, c29804a2.f112822G, c29804a2.f112823H, c29804a2.f112824I, c29804a2.f112826K, c29804a2.f112827L, c29804a2.f112828M, c29804a2.f112829N, c29804a2.f112830O, c29804a2.f112831P) : 0;
            C29810e.m120563a().m120578b();
            return iM120545a;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private NBSNativeCrash() {
    }
}
