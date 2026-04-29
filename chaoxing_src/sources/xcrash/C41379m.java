package xcrash;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xcrash.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C41379m {

    /* renamed from: a */
    public static boolean f150517a;

    /* renamed from: b */
    public static String f150518b;

    /* renamed from: c */
    public static String f150519c;

    /* renamed from: d */
    public static String f150520d;

    /* renamed from: e */
    public static InterfaceC41374h f150521e = new C41369c();

    /* renamed from: f */
    public static String f150522f = null;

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
        public String f150541a = null;

        /* renamed from: b */
        public String f150542b = null;

        /* renamed from: c */
        public int f150543c = 5000;

        /* renamed from: d */
        public InterfaceC41374h f150544d = null;

        /* renamed from: e */
        public InterfaceC41373g f150545e = null;

        /* renamed from: f */
        public int f150546f = 0;

        /* renamed from: g */
        public int f150547g = 128;

        /* renamed from: h */
        public boolean f150548h = true;

        /* renamed from: i */
        public boolean f150549i = true;

        /* renamed from: j */
        public int f150550j = 10;

        /* renamed from: k */
        public int f150551k = 50;

        /* renamed from: l */
        public int f150552l = 50;

        /* renamed from: m */
        public int f150553m = 200;

        /* renamed from: n */
        public boolean f150554n = true;

        /* renamed from: o */
        public boolean f150555o = true;

        /* renamed from: p */
        public boolean f150556p = true;

        /* renamed from: q */
        public int f150557q = 0;

        /* renamed from: r */
        public String[] f150558r = null;

        /* renamed from: s */
        public InterfaceC41372f f150559s = null;

        /* renamed from: t */
        public boolean f150560t = true;

        /* renamed from: u */
        public boolean f150561u = true;

        /* renamed from: v */
        public int f150562v = 10;

        /* renamed from: w */
        public int f150563w = 50;

        /* renamed from: x */
        public int f150564x = 50;

        /* renamed from: y */
        public int f150565y = 200;

        /* renamed from: z */
        public boolean f150566z = true;

        /* renamed from: A */
        public boolean f150523A = true;

        /* renamed from: B */
        public boolean f150524B = true;

        /* renamed from: C */
        public boolean f150525C = true;

        /* renamed from: D */
        public boolean f150526D = true;

        /* renamed from: E */
        public int f150527E = 0;

        /* renamed from: F */
        public String[] f150528F = null;

        /* renamed from: G */
        public InterfaceC41372f f150529G = null;

        /* renamed from: H */
        public boolean f150530H = true;

        /* renamed from: I */
        public boolean f150531I = true;

        /* renamed from: J */
        public boolean f150532J = true;

        /* renamed from: K */
        public int f150533K = 10;

        /* renamed from: L */
        public int f150534L = 50;

        /* renamed from: M */
        public int f150535M = 50;

        /* renamed from: N */
        public int f150536N = 200;

        /* renamed from: O */
        public boolean f150537O = true;

        /* renamed from: P */
        public boolean f150538P = true;

        /* renamed from: Q */
        public InterfaceC41372f f150539Q = null;

        /* renamed from: R */
        public InterfaceC41372f f150540R = null;

        /* renamed from: O */
        public b m167596O(int i11) {
            if (i11 < 1) {
                i11 = 1;
            }
            this.f150562v = i11;
            return this;
        }

        /* renamed from: a */
        public b m167603a() {
            this.f150530H = false;
            return this;
        }

        /* renamed from: b */
        public b m167604b() {
            this.f150548h = false;
            return this;
        }

        /* renamed from: c */
        public b m167605c() {
            this.f150560t = false;
            return this;
        }

        /* renamed from: d */
        public b m167606d() {
            this.f150530H = true;
            return this;
        }

        /* renamed from: e */
        public b m167607e() {
            this.f150548h = true;
            return this;
        }

        /* renamed from: f */
        public b m167608f() {
            this.f150560t = true;
            return this;
        }

        /* renamed from: l */
        public b m167614l(int i11) {
            if (i11 < 1) {
                i11 = 1;
            }
            this.f150533K = i11;
            return this;
        }

        /* renamed from: x */
        public b m167626x(int i11) {
            if (i11 < 1) {
                i11 = 1;
            }
            this.f150550j = i11;
            return this;
        }

        /* renamed from: A */
        public b m167582A(int i11) {
            this.f150551k = i11;
            return this;
        }

        /* renamed from: B */
        public b m167583B(boolean z11) {
            this.f150549i = z11;
            return this;
        }

        /* renamed from: C */
        public b m167584C(InterfaceC41373g interfaceC41373g) {
            this.f150545e = interfaceC41373g;
            return this;
        }

        /* renamed from: D */
        public b m167585D(String str) {
            this.f150542b = str;
            return this;
        }

        /* renamed from: E */
        public b m167586E(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.f150543c = i11;
            return this;
        }

        /* renamed from: F */
        public b m167587F(InterfaceC41374h interfaceC41374h) {
            this.f150544d = interfaceC41374h;
            return this;
        }

        /* renamed from: G */
        public b m167588G(InterfaceC41372f interfaceC41372f) {
            this.f150529G = interfaceC41372f;
            return this;
        }

        /* renamed from: H */
        public b m167589H(boolean z11) {
            this.f150526D = z11;
            return this;
        }

        /* renamed from: I */
        public b m167590I(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.f150527E = i11;
            return this;
        }

        /* renamed from: J */
        public b m167591J(String[] strArr) {
            this.f150528F = strArr;
            return this;
        }

        /* renamed from: K */
        public b m167592K(boolean z11) {
            this.f150566z = z11;
            return this;
        }

        /* renamed from: L */
        public b m167593L(boolean z11) {
            this.f150524B = z11;
            return this;
        }

        /* renamed from: M */
        public b m167594M(boolean z11) {
            this.f150523A = z11;
            return this;
        }

        /* renamed from: N */
        public b m167595N(boolean z11) {
            this.f150525C = z11;
            return this;
        }

        /* renamed from: P */
        public b m167597P(int i11) {
            this.f150564x = i11;
            return this;
        }

        /* renamed from: Q */
        public b m167598Q(int i11) {
            this.f150565y = i11;
            return this;
        }

        /* renamed from: R */
        public b m167599R(int i11) {
            this.f150563w = i11;
            return this;
        }

        /* renamed from: S */
        public b m167600S(boolean z11) {
            this.f150561u = z11;
            return this;
        }

        /* renamed from: T */
        public b m167601T(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.f150546f = i11;
            return this;
        }

        /* renamed from: U */
        public b m167602U(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.f150547g = i11;
            return this;
        }

        /* renamed from: g */
        public b m167609g(InterfaceC41372f interfaceC41372f) {
            this.f150539Q = interfaceC41372f;
            return this;
        }

        /* renamed from: h */
        public b m167610h(boolean z11) {
            this.f150532J = z11;
            return this;
        }

        /* renamed from: i */
        public b m167611i(boolean z11) {
            this.f150537O = z11;
            return this;
        }

        /* renamed from: j */
        public b m167612j(boolean z11) {
            this.f150538P = z11;
            return this;
        }

        /* renamed from: k */
        public b m167613k(InterfaceC41372f interfaceC41372f) {
            this.f150540R = interfaceC41372f;
            return this;
        }

        /* renamed from: m */
        public b m167615m(int i11) {
            this.f150535M = i11;
            return this;
        }

        /* renamed from: n */
        public b m167616n(int i11) {
            this.f150536N = i11;
            return this;
        }

        /* renamed from: o */
        public b m167617o(int i11) {
            this.f150534L = i11;
            return this;
        }

        /* renamed from: p */
        public b m167618p(boolean z11) {
            this.f150531I = z11;
            return this;
        }

        /* renamed from: q */
        public b m167619q(String str) {
            this.f150541a = str;
            return this;
        }

        /* renamed from: r */
        public b m167620r(InterfaceC41372f interfaceC41372f) {
            this.f150559s = interfaceC41372f;
            return this;
        }

        /* renamed from: s */
        public b m167621s(boolean z11) {
            this.f150556p = z11;
            return this;
        }

        /* renamed from: t */
        public b m167622t(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.f150557q = i11;
            return this;
        }

        /* renamed from: u */
        public b m167623u(String[] strArr) {
            this.f150558r = strArr;
            return this;
        }

        /* renamed from: v */
        public b m167624v(boolean z11) {
            this.f150554n = z11;
            return this;
        }

        /* renamed from: w */
        public b m167625w(boolean z11) {
            this.f150555o = z11;
            return this;
        }

        /* renamed from: y */
        public b m167627y(int i11) {
            this.f150552l = i11;
            return this;
        }

        /* renamed from: z */
        public b m167628z(int i11) {
            this.f150553m = i11;
            return this;
        }
    }

    /* renamed from: e */
    public static int m167578e(Context context) {
        return m167579f(context, null);
    }

    /* renamed from: a */
    public static String m167574a() {
        return f150518b;
    }

    /* renamed from: b */
    public static String m167575b() {
        return f150519c;
    }

    /* renamed from: c */
    public static String m167576c() {
        return f150520d;
    }

    /* renamed from: d */
    public static InterfaceC41374h m167577d() {
        return f150521e;
    }

    /* renamed from: f */
    public static synchronized int m167579f(Context context, b bVar) {
        String str;
        try {
            if (f150517a) {
                return 0;
            }
            f150517a = true;
            if (context == null) {
                return -1;
            }
            Context applicationContext = context.getApplicationContext();
            Context context2 = applicationContext != null ? applicationContext : context;
            b bVar2 = bVar == null ? new b() : bVar;
            InterfaceC41374h interfaceC41374h = bVar2.f150544d;
            if (interfaceC41374h != null) {
                f150521e = interfaceC41374h;
            }
            String packageName = context2.getPackageName();
            f150518b = packageName;
            if (TextUtils.isEmpty(packageName)) {
                f150518b = "unknown";
            }
            if (TextUtils.isEmpty(bVar2.f150541a)) {
                bVar2.f150541a = C41377k.m167548d(context2);
            }
            f150519c = bVar2.f150541a;
            f150522f = context2.getApplicationInfo().nativeLibraryDir;
            if (TextUtils.isEmpty(bVar2.f150542b)) {
                bVar2.f150542b = context2.getFilesDir() + "/tombstones";
            }
            f150520d = bVar2.f150542b;
            int iMyPid = Process.myPid();
            if (bVar2.f150548h || bVar2.f150530H) {
                String strM167560p = C41377k.m167560p(context2, iMyPid);
                if (bVar2.f150530H && (TextUtils.isEmpty(strM167560p) || !strM167560p.equals(packageName))) {
                    bVar2.f150530H = false;
                }
                str = strM167560p;
            } else {
                str = null;
            }
            C41371e.m167506l().m167515n(bVar2.f150542b, bVar2.f150550j, bVar2.f150562v, bVar2.f150533K, bVar2.f150546f, bVar2.f150547g, bVar2.f150543c);
            if ((bVar2.f150548h || bVar2.f150560t || bVar2.f150530H) && (context2 instanceof Application)) {
                C41367a.m167481d().m167483e((Application) context2);
            }
            if (bVar2.f150548h) {
                C41375i.m167520c().m167526g(iMyPid, str, f150518b, bVar2.f150541a, bVar2.f150542b, bVar2.f150549i, bVar2.f150551k, bVar2.f150552l, bVar2.f150553m, bVar2.f150554n, bVar2.f150555o, bVar2.f150556p, bVar2.f150557q, bVar2.f150558r, bVar2.f150559s);
            }
            int iM167467c = (bVar2.f150560t || bVar2.f150530H) ? NativeHandler.m167465a().m167467c(context2, bVar2.f150545e, f150518b, bVar2.f150541a, bVar2.f150542b, bVar2.f150560t, bVar2.f150561u, bVar2.f150563w, bVar2.f150564x, bVar2.f150565y, bVar2.f150566z, bVar2.f150523A, bVar2.f150524B, bVar2.f150525C, bVar2.f150526D, bVar2.f150527E, bVar2.f150528F, bVar2.f150529G, bVar2.f150530H, bVar2.f150531I, bVar2.f150532J, bVar2.f150534L, bVar2.f150535M, bVar2.f150536N, bVar2.f150537O, bVar2.f150538P, bVar2.f150539Q, bVar2.f150540R) : 0;
            C41371e.m167506l().m167516o();
            return iM167467c;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: g */
    public static void m167580g(boolean z11) throws RuntimeException {
        if (!z11) {
            throw new RuntimeException("test java exception");
        }
        a aVar = new a();
        aVar.setName("xcrash_test_java_thread");
        aVar.start();
    }

    /* renamed from: h */
    public static void m167581h(boolean z11) {
        NativeHandler.m167465a().m167469e(z11);
    }
}
