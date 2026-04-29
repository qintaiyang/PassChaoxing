package xcrash;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"StaticFieldLeak"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class NativeHandler {

    /* renamed from: j */
    public static final String f150350j = "xcrash";

    /* renamed from: k */
    public static final NativeHandler f150351k = new NativeHandler();

    /* renamed from: b */
    public Context f150353b;

    /* renamed from: c */
    public boolean f150354c;

    /* renamed from: d */
    public InterfaceC41372f f150355d;

    /* renamed from: e */
    public boolean f150356e;

    /* renamed from: f */
    public boolean f150357f;

    /* renamed from: g */
    public InterfaceC41372f f150358g;

    /* renamed from: h */
    public InterfaceC41372f f150359h;

    /* renamed from: a */
    public long f150352a = 25000;

    /* renamed from: i */
    public boolean f150360i = false;

    private static native int nativeInit(int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z11, boolean z12, int i12, int i13, int i14, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i15, String[] strArr, boolean z18, boolean z19, int i16, int i17, int i18, boolean z21, boolean z22);

    private static native void nativeNotifyJavaCrashed();

    private static native void nativeTestCrash(int i11);

    /* renamed from: c */
    public int m167467c(Context context, InterfaceC41373g interfaceC41373g, String str, String str2, String str3, boolean z11, boolean z12, int i11, int i12, int i13, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i14, String[] strArr, InterfaceC41372f interfaceC41372f, boolean z18, boolean z19, boolean z21, int i15, int i16, int i17, boolean z22, boolean z23, InterfaceC41372f interfaceC41372f2, InterfaceC41372f interfaceC41372f3) {
        if (interfaceC41373g == null) {
            try {
                System.loadLibrary("xcrash");
            } catch (Throwable th2) {
                C41379m.m167577d().mo167497e("xcrash", "NativeHandler System.loadLibrary failed", th2);
                return -2;
            }
        } else {
            try {
                interfaceC41373g.loadLibrary("xcrash");
            } catch (Throwable th3) {
                C41379m.m167577d().mo167497e("xcrash", "NativeHandler ILibLoader.loadLibrary failed", th3);
                return -2;
            }
        }
        this.f150353b = context;
        this.f150354c = z12;
        this.f150355d = interfaceC41372f;
        this.f150356e = z18;
        this.f150357f = z21;
        this.f150358g = interfaceC41372f2;
        this.f150359h = interfaceC41372f3;
        this.f150352a = z19 ? 25000L : 45000L;
        try {
            if (nativeInit(Build.VERSION.SDK_INT, Build.VERSION.RELEASE, C41377k.m167547c(), Build.MANUFACTURER, Build.BRAND, C41377k.m167557m(), Build.FINGERPRINT, str, str2, context.getApplicationInfo().nativeLibraryDir, str3, z11, z12, i11, i12, i13, z13, z14, z15, z16, z17, i14, strArr, z18, z19, i15, i16, i17, z22, z23) != 0) {
                C41379m.m167577d().mo167496e("xcrash", "NativeHandler init failed");
                return -3;
            }
            this.f150360i = true;
            return 0;
        } catch (Throwable th4) {
            C41379m.m167577d().mo167497e("xcrash", "NativeHandler init failed", th4);
            return -3;
        }
    }

    /* renamed from: a */
    public static NativeHandler m167465a() {
        return f150351k;
    }

    private static void traceCallback(String str, String str2) {
        Log.i("xcrash", "trace slow callback time: " + System.currentTimeMillis());
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C41376j.m167528a(str, "memory info", C41377k.m167559o());
        C41376j.m167528a(str, "foreground", C41367a.m167481d().m167484f() ? "yes" : "no");
        if (m167465a().f150357f && !C41377k.m167546b(m167465a().f150353b, m167465a().f150352a)) {
            C41371e.m167506l().m167518q(new File(str));
            return;
        }
        if (C41371e.m167506l().m167517p()) {
            String str3 = str.substring(0, str.length() - 13) + C41377k.f150497n;
            File file = new File(str);
            if (!file.renameTo(new File(str3))) {
                C41371e.m167506l().m167518q(file);
                return;
            }
            InterfaceC41372f interfaceC41372f = m167465a().f150358g;
            if (interfaceC41372f != null) {
                try {
                    interfaceC41372f.onCrash(str3, str2);
                } catch (Exception e11) {
                    C41379m.m167577d().mo167501w("xcrash", "NativeHandler ANR callback.onCrash failed", e11);
                }
            }
        }
    }

    private static void traceCallbackBeforeDump() {
        Log.i("xcrash", "trace fast callback time: " + System.currentTimeMillis());
        InterfaceC41372f interfaceC41372f = m167465a().f150359h;
        if (interfaceC41372f != null) {
            try {
                interfaceC41372f.onCrash(null, null);
            } catch (Exception e11) {
                C41379m.m167577d().mo167501w("xcrash", "NativeHandler ANR callback.onCrash failed", e11);
            }
        }
    }

    /* renamed from: d */
    public void m167468d() {
        if (this.f150360i && this.f150356e) {
            nativeNotifyJavaCrashed();
        }
    }

    /* renamed from: e */
    public void m167469e(boolean z11) {
        if (this.f150360i) {
            nativeTestCrash(z11 ? 1 : 0);
        }
    }

    /* renamed from: b */
    public static String m167466b(boolean z11, String str) {
        try {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if ((z11 && key.getName().equals("main")) || (!z11 && key.getName().contains(str))) {
                    StringBuilder sb2 = new StringBuilder();
                    StackTraceElement[] value = entry.getValue();
                    for (StackTraceElement stackTraceElement : value) {
                        sb2.append("    at ");
                        sb2.append(stackTraceElement.toString());
                        sb2.append("\n");
                    }
                    return sb2.toString();
                }
            }
            return null;
        } catch (Exception e11) {
            C41379m.m167577d().mo167497e("xcrash", "NativeHandler getStacktraceByThreadName failed", e11);
            return null;
        }
    }

    private static void crashCallback(String str, String str2, boolean z11, boolean z12, String str3) {
        String str4;
        if (!TextUtils.isEmpty(str)) {
            if (z11) {
                String strM167466b = m167466b(z12, str3);
                if (!TextUtils.isEmpty(strM167466b)) {
                    C41376j.m167528a(str, "java stacktrace", strM167466b);
                }
            }
            C41376j.m167528a(str, "memory info", C41377k.m167559o());
            if (C41367a.m167481d().m167484f()) {
                str4 = "yes";
            } else {
                str4 = "no";
            }
            C41376j.m167528a(str, "foreground", str4);
        }
        InterfaceC41372f interfaceC41372f = m167465a().f150355d;
        if (interfaceC41372f != null) {
            try {
                interfaceC41372f.onCrash(str, str2);
            } catch (Exception e11) {
                C41379m.m167577d().mo167501w("xcrash", "NativeHandler native crash callback.onCrash failed", e11);
            }
        }
        if (!m167465a().f150354c) {
            C41367a.m167481d().m167482c();
        }
    }
}
