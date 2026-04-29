package xcrash;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xcrash.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7792m {

    /* renamed from: a */
    public static boolean f24164a;

    /* renamed from: b */
    public static String f24165b;

    /* renamed from: c */
    public static String f24166c;

    /* renamed from: d */
    public static String f24167d;

    /* renamed from: e */
    public static InterfaceC7787h f24168e = new C7782c();

    /* renamed from: f */
    public static String f24169f = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.m$a */
    public class a extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            throw new RuntimeException("test java exception");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.m$b */
    public static class b {

        /* renamed from: a */
        public String f24188a = null;

        /* renamed from: b */
        public String f24189b = null;

        /* renamed from: c */
        public int f24190c = 5000;

        /* renamed from: d */
        public InterfaceC7787h f24191d = null;

        /* renamed from: e */
        public InterfaceC7786g f24192e = null;

        /* renamed from: f */
        public int f24193f = 0;

        /* renamed from: g */
        public int f24194g = 128;

        /* renamed from: h */
        public boolean f24195h = true;

        /* renamed from: i */
        public boolean f24196i = true;

        /* renamed from: j */
        public int f24197j = 10;

        /* renamed from: k */
        public int f24198k = 50;

        /* renamed from: l */
        public int f24199l = 50;

        /* renamed from: m */
        public int f24200m = 200;

        /* renamed from: n */
        public boolean f24201n = true;

        /* renamed from: o */
        public boolean f24202o = true;

        /* renamed from: p */
        public boolean f24203p = true;

        /* renamed from: q */
        public int f24204q = 0;

        /* renamed from: r */
        public String[] f24205r = null;

        /* renamed from: s */
        public InterfaceC7785f f24206s = null;

        /* renamed from: t */
        public boolean f24207t = true;

        /* renamed from: u */
        public boolean f24208u = true;

        /* renamed from: v */
        public int f24209v = 10;

        /* renamed from: w */
        public int f24210w = 50;

        /* renamed from: x */
        public int f24211x = 50;

        /* renamed from: y */
        public int f24212y = 200;

        /* renamed from: z */
        public boolean f24213z = true;

        /* renamed from: A */
        public boolean f24170A = true;

        /* renamed from: B */
        public boolean f24171B = true;

        /* renamed from: C */
        public boolean f24172C = true;

        /* renamed from: D */
        public boolean f24173D = true;

        /* renamed from: E */
        public int f24174E = 0;

        /* renamed from: F */
        public String[] f24175F = null;

        /* renamed from: G */
        public InterfaceC7785f f24176G = null;

        /* renamed from: H */
        public boolean f24177H = true;

        /* renamed from: I */
        public boolean f24178I = true;

        /* renamed from: J */
        public boolean f24179J = true;

        /* renamed from: K */
        public int f24180K = 10;

        /* renamed from: L */
        public int f24181L = 50;

        /* renamed from: M */
        public int f24182M = 50;

        /* renamed from: N */
        public int f24183N = 200;

        /* renamed from: O */
        public boolean f24184O = true;

        /* renamed from: P */
        public boolean f24185P = true;

        /* renamed from: Q */
        public InterfaceC7785f f24186Q = null;

        /* renamed from: R */
        public InterfaceC7785f f24187R = null;

        /* renamed from: O */
        public b m25709O(int i9) {
            if (i9 < 1) {
                i9 = 1;
            }
            this.f24209v = i9;
            return this;
        }

        /* renamed from: a */
        public b m25716a() {
            this.f24177H = false;
            return this;
        }

        /* renamed from: b */
        public b m25717b() {
            this.f24195h = false;
            return this;
        }

        /* renamed from: c */
        public b m25718c() {
            this.f24207t = false;
            return this;
        }

        /* renamed from: d */
        public b m25719d() {
            this.f24177H = true;
            return this;
        }

        /* renamed from: e */
        public b m25720e() {
            this.f24195h = true;
            return this;
        }

        /* renamed from: f */
        public b m25721f() {
            this.f24207t = true;
            return this;
        }

        /* renamed from: l */
        public b m25727l(int i9) {
            if (i9 < 1) {
                i9 = 1;
            }
            this.f24180K = i9;
            return this;
        }

        /* renamed from: x */
        public b m25739x(int i9) {
            if (i9 < 1) {
                i9 = 1;
            }
            this.f24197j = i9;
            return this;
        }

        /* renamed from: A */
        public b m25695A(int i9) {
            this.f24198k = i9;
            return this;
        }

        /* renamed from: B */
        public b m25696B(boolean z9) {
            this.f24196i = z9;
            return this;
        }

        /* renamed from: C */
        public b m25697C(InterfaceC7786g interfaceC7786g) {
            this.f24192e = interfaceC7786g;
            return this;
        }

        /* renamed from: D */
        public b m25698D(String str) {
            this.f24189b = str;
            return this;
        }

        /* renamed from: E */
        public b m25699E(int i9) {
            if (i9 < 0) {
                i9 = 0;
            }
            this.f24190c = i9;
            return this;
        }

        /* renamed from: F */
        public b m25700F(InterfaceC7787h interfaceC7787h) {
            this.f24191d = interfaceC7787h;
            return this;
        }

        /* renamed from: G */
        public b m25701G(InterfaceC7785f interfaceC7785f) {
            this.f24176G = interfaceC7785f;
            return this;
        }

        /* renamed from: H */
        public b m25702H(boolean z9) {
            this.f24173D = z9;
            return this;
        }

        /* renamed from: I */
        public b m25703I(int i9) {
            if (i9 < 0) {
                i9 = 0;
            }
            this.f24174E = i9;
            return this;
        }

        /* renamed from: J */
        public b m25704J(String[] strArr) {
            this.f24175F = strArr;
            return this;
        }

        /* renamed from: K */
        public b m25705K(boolean z9) {
            this.f24213z = z9;
            return this;
        }

        /* renamed from: L */
        public b m25706L(boolean z9) {
            this.f24171B = z9;
            return this;
        }

        /* renamed from: M */
        public b m25707M(boolean z9) {
            this.f24170A = z9;
            return this;
        }

        /* renamed from: N */
        public b m25708N(boolean z9) {
            this.f24172C = z9;
            return this;
        }

        /* renamed from: P */
        public b m25710P(int i9) {
            this.f24211x = i9;
            return this;
        }

        /* renamed from: Q */
        public b m25711Q(int i9) {
            this.f24212y = i9;
            return this;
        }

        /* renamed from: R */
        public b m25712R(int i9) {
            this.f24210w = i9;
            return this;
        }

        /* renamed from: S */
        public b m25713S(boolean z9) {
            this.f24208u = z9;
            return this;
        }

        /* renamed from: T */
        public b m25714T(int i9) {
            if (i9 < 0) {
                i9 = 0;
            }
            this.f24193f = i9;
            return this;
        }

        /* renamed from: U */
        public b m25715U(int i9) {
            if (i9 < 0) {
                i9 = 0;
            }
            this.f24194g = i9;
            return this;
        }

        /* renamed from: g */
        public b m25722g(InterfaceC7785f interfaceC7785f) {
            this.f24186Q = interfaceC7785f;
            return this;
        }

        /* renamed from: h */
        public b m25723h(boolean z9) {
            this.f24179J = z9;
            return this;
        }

        /* renamed from: i */
        public b m25724i(boolean z9) {
            this.f24184O = z9;
            return this;
        }

        /* renamed from: j */
        public b m25725j(boolean z9) {
            this.f24185P = z9;
            return this;
        }

        /* renamed from: k */
        public b m25726k(InterfaceC7785f interfaceC7785f) {
            this.f24187R = interfaceC7785f;
            return this;
        }

        /* renamed from: m */
        public b m25728m(int i9) {
            this.f24182M = i9;
            return this;
        }

        /* renamed from: n */
        public b m25729n(int i9) {
            this.f24183N = i9;
            return this;
        }

        /* renamed from: o */
        public b m25730o(int i9) {
            this.f24181L = i9;
            return this;
        }

        /* renamed from: p */
        public b m25731p(boolean z9) {
            this.f24178I = z9;
            return this;
        }

        /* renamed from: q */
        public b m25732q(String str) {
            this.f24188a = str;
            return this;
        }

        /* renamed from: r */
        public b m25733r(InterfaceC7785f interfaceC7785f) {
            this.f24206s = interfaceC7785f;
            return this;
        }

        /* renamed from: s */
        public b m25734s(boolean z9) {
            this.f24203p = z9;
            return this;
        }

        /* renamed from: t */
        public b m25735t(int i9) {
            if (i9 < 0) {
                i9 = 0;
            }
            this.f24204q = i9;
            return this;
        }

        /* renamed from: u */
        public b m25736u(String[] strArr) {
            this.f24205r = strArr;
            return this;
        }

        /* renamed from: v */
        public b m25737v(boolean z9) {
            this.f24201n = z9;
            return this;
        }

        /* renamed from: w */
        public b m25738w(boolean z9) {
            this.f24202o = z9;
            return this;
        }

        /* renamed from: y */
        public b m25740y(int i9) {
            this.f24199l = i9;
            return this;
        }

        /* renamed from: z */
        public b m25741z(int i9) {
            this.f24200m = i9;
            return this;
        }
    }

    /* renamed from: e */
    public static int m25691e(Context context) {
        return m25692f(context, null);
    }

    /* renamed from: a */
    public static String m25687a() {
        return f24165b;
    }

    /* renamed from: b */
    public static String m25688b() {
        return f24166c;
    }

    /* renamed from: c */
    public static String m25689c() {
        return f24167d;
    }

    /* renamed from: d */
    public static InterfaceC7787h m25690d() {
        return f24168e;
    }

    /* renamed from: f */
    public static synchronized int m25692f(Context context, b bVar) {
        String str;
        try {
            if (f24164a) {
                return 0;
            }
            f24164a = true;
            if (context == null) {
                return -1;
            }
            Context applicationContext = context.getApplicationContext();
            Context context2 = applicationContext != null ? applicationContext : context;
            b bVar2 = bVar == null ? new b() : bVar;
            InterfaceC7787h interfaceC7787h = bVar2.f24191d;
            if (interfaceC7787h != null) {
                f24168e = interfaceC7787h;
            }
            String packageName = context2.getPackageName();
            f24165b = packageName;
            if (TextUtils.isEmpty(packageName)) {
                f24165b = "unknown";
            }
            if (TextUtils.isEmpty(bVar2.f24188a)) {
                bVar2.f24188a = C7790k.m25661d(context2);
            }
            f24166c = bVar2.f24188a;
            f24169f = context2.getApplicationInfo().nativeLibraryDir;
            if (TextUtils.isEmpty(bVar2.f24189b)) {
                bVar2.f24189b = context2.getFilesDir() + "/tombstones";
            }
            f24167d = bVar2.f24189b;
            int iMyPid = Process.myPid();
            if (bVar2.f24195h || bVar2.f24177H) {
                String strM25673p = C7790k.m25673p(context2, iMyPid);
                if (bVar2.f24177H && (TextUtils.isEmpty(strM25673p) || !strM25673p.equals(packageName))) {
                    bVar2.f24177H = false;
                }
                str = strM25673p;
            } else {
                str = null;
            }
            C7784e.m25619l().m25628n(bVar2.f24189b, bVar2.f24197j, bVar2.f24209v, bVar2.f24180K, bVar2.f24193f, bVar2.f24194g, bVar2.f24190c);
            if ((bVar2.f24195h || bVar2.f24207t || bVar2.f24177H) && (context2 instanceof Application)) {
                C7780a.m25594d().m25596e((Application) context2);
            }
            if (bVar2.f24195h) {
                C7788i.m25633c().m25639g(iMyPid, str, f24165b, bVar2.f24188a, bVar2.f24189b, bVar2.f24196i, bVar2.f24198k, bVar2.f24199l, bVar2.f24200m, bVar2.f24201n, bVar2.f24202o, bVar2.f24203p, bVar2.f24204q, bVar2.f24205r, bVar2.f24206s);
            }
            int iM25580c = (bVar2.f24207t || bVar2.f24177H) ? NativeHandler.m25578a().m25580c(context2, bVar2.f24192e, f24165b, bVar2.f24188a, bVar2.f24189b, bVar2.f24207t, bVar2.f24208u, bVar2.f24210w, bVar2.f24211x, bVar2.f24212y, bVar2.f24213z, bVar2.f24170A, bVar2.f24171B, bVar2.f24172C, bVar2.f24173D, bVar2.f24174E, bVar2.f24175F, bVar2.f24176G, bVar2.f24177H, bVar2.f24178I, bVar2.f24179J, bVar2.f24181L, bVar2.f24182M, bVar2.f24183N, bVar2.f24184O, bVar2.f24185P, bVar2.f24186Q, bVar2.f24187R) : 0;
            C7784e.m25619l().m25629o();
            return iM25580c;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: g */
    public static void m25693g(boolean z9) throws RuntimeException {
        if (!z9) {
            throw new RuntimeException("test java exception");
        }
        a aVar = new a();
        aVar.setName("xcrash_test_java_thread");
        aVar.start();
    }

    /* renamed from: h */
    public static void m25694h(boolean z9) {
        NativeHandler.m25578a().m25582e(z9);
    }
}
