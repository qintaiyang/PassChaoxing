package com.networkbench.nbslens.nbsnativecrashlib;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.networkbench.agent.impl.crash.NativeCrashInterface;
import com.networkbench.com.google.gson.JsonArray;
import java.io.File;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"StaticFieldLeak"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class NativeHandler {

    /* renamed from: a */
    private static final NativeHandler f112858a = new NativeHandler();

    /* renamed from: c */
    private Context f112860c;

    /* renamed from: d */
    private boolean f112861d;

    /* renamed from: e */
    private InterfaceC29811f f112862e;

    /* renamed from: f */
    private boolean f112863f;

    /* renamed from: g */
    private boolean f112864g;

    /* renamed from: h */
    private InterfaceC29811f f112865h;

    /* renamed from: b */
    private long f112859b = 15000;

    /* renamed from: i */
    private boolean f112866i = false;

    /* renamed from: a */
    public static NativeHandler m120540a() {
        return f112858a;
    }

    private static native int nativeInit(int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z11, boolean z12, int i12, int i13, int i14, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i15, String[] strArr, boolean z18, boolean z19, int i16, int i17, int i18, boolean z21, boolean z22);

    /* renamed from: a */
    public int m120545a(Context context, String str, String str2, String str3, boolean z11, boolean z12, int i11, int i12, int i13, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i14, String[] strArr, InterfaceC29811f interfaceC29811f, boolean z18, boolean z19, boolean z21, int i15, int i16, int i17, boolean z22, boolean z23, InterfaceC29811f interfaceC29811f2) {
        try {
            System.loadLibrary("nbscrash");
            this.f112860c = context;
            this.f112861d = z12;
            this.f112862e = interfaceC29811f;
            this.f112863f = z18;
            this.f112864g = z21;
            this.f112865h = interfaceC29811f2;
            this.f112859b = z19 ? 15000L : 30000L;
            try {
                if (nativeInit(Build.VERSION.SDK_INT, Build.VERSION.RELEASE, C29818m.m120624a(), Build.MANUFACTURER, Build.BRAND, Build.MODEL, Build.FINGERPRINT, str, str2, context.getApplicationInfo().nativeLibraryDir, str3, z11, z12, i11, i12, i13, z13, z14, z15, z16, z17, i14, strArr, z18, z19, i15, i16, i17, z22, z23) != 0) {
                    NBSNativeCrash.m120494d().mo120561e("NBSAgent", "NativeHandler init failed");
                    return -3;
                }
                this.f112866i = true;
                return 0;
            } catch (Throwable th2) {
                NBSNativeCrash.m120494d().mo120562e("NBSAgent", "NativeHandler init failed", th2);
                return -3;
            }
        } catch (Throwable th3) {
            NBSNativeCrash.m120494d().mo120562e("NBSAgent", "NativeHandler System.loadLibrary failed", th3);
            return -2;
        }
    }

    private NativeHandler() {
    }

    /* renamed from: c */
    private static List<Map.Entry<Thread, StackTraceElement[]>> m120544c() {
        return NativeCrashInterface.getAllStackTraces();
    }

    private static void crashCallback(String str, String str2, boolean z11, boolean z12, String str3) {
        List<Map.Entry<Thread, StackTraceElement[]>> listM120544c;
        NBSNativeCrash.m120494d().mo120555b("NBSAgent", "logPath:" + str + ", emergency:" + str2 + ", dumpJavaStacktrace:" + z11 + ", isMainThread:" + z12 + ", threadName:" + str3);
        if (!TextUtils.isEmpty(str)) {
            if (z11) {
                String strM120542a = m120542a(z12, str3);
                NBSNativeCrash.m120494d().mo120555b("NBSAgent", "in java stacktrace:" + strM120542a);
                if (!TextUtils.isEmpty(strM120542a)) {
                    C29816k.m120600a(str, "java stacktrace", strM120542a);
                }
            }
            C29816k.m120600a(str, "nbstag", "yes");
        }
        InterfaceC29811f interfaceC29811f = m120540a().f112862e;
        if (interfaceC29811f != null) {
            try {
                interfaceC29811f.m120581a(str, str2);
            } catch (Exception e11) {
                NBSNativeCrash.m120494d().mo120560d("NBSAgent", "NativeHandler native crash callback.onCrash failed", e11);
            }
        }
        if (!m120540a().f112861d) {
            C29806a.m120547a().m120551b();
        }
        try {
            listM120544c = m120544c();
        } catch (Throwable unused) {
            listM120544c = null;
        }
        m120543a(str, z12, listM120544c);
    }

    private static void traceCallback(String str, String str2) {
        String str3;
        if (!TextUtils.isEmpty(str)) {
            C29816k.m120600a(str, "memory info", C29818m.m120634b());
            if (C29806a.m120547a().m120552c()) {
                str3 = "yes";
            } else {
                str3 = "no";
            }
            C29816k.m120600a(str, "foreground", str3);
            if (m120540a().f112864g && !C29818m.m120631a(m120540a().f112860c, m120540a().f112859b)) {
                C29810e.m120563a().m120576a(new File(str));
                return;
            }
            if (C29810e.m120563a().m120579c()) {
                String str4 = str.substring(0, str.length() - 15) + ".anr.nbscrash";
                File file = new File(str);
                if (!file.renameTo(new File(str4))) {
                    C29810e.m120563a().m120576a(file);
                    return;
                }
                InterfaceC29811f interfaceC29811f = m120540a().f112865h;
                if (interfaceC29811f != null) {
                    try {
                        interfaceC29811f.m120581a(str4, str2);
                    } catch (Throwable th2) {
                        NBSNativeCrash.m120494d().mo120560d("NBSAgent", "NativeHandler ANR callback.onCrash failed", th2);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static String m120542a(boolean z11, String str) {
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
            NBSNativeCrash.m120494d().mo120562e("NBSAgent", "NativeHandler getStacktraceByThreadName failed", e11);
            return null;
        }
    }

    /* renamed from: b */
    public void m120546b() {
    }

    /* renamed from: a */
    private static String m120541a(Map<String, String> map) {
        String str;
        if (map == null || map.size() <= 0) {
            str = "";
        } else {
            str = map.get("registers");
        }
        return str == null ? "" : str;
    }

    /* renamed from: a */
    private static void m120543a(String str, boolean z11, List<Map.Entry<Thread, StackTraceElement[]>> list) {
        try {
            Map<String, String> mapM120617a = C29817l.m120617a(str);
            for (Map.Entry<String, String> entry : mapM120617a.entrySet()) {
                NBSNativeCrash.m120494d().mo120555b("nbscrash", "key:" + ((Object) entry.getKey()) + ", value:" + ((Object) entry.getValue()));
            }
            C29814i c29814i = new C29814i(mapM120617a, z11, list);
            JsonArray jsonArrayM120596e = c29814i.m120596e();
            c29814i.m120595c();
            JsonArray jsonArrayM120590a = c29814i.m120590a(jsonArrayM120596e, "");
            NBSNativeCrash.m120494d().mo120555b("NBSAgent", "store info:" + jsonArrayM120590a.toString());
            NativeCrashInterface.saveFeature();
            try {
                NativeCrashInterface.storeUUID(c29814i.m120591a());
                NativeCrashInterface.answerAnomalousCallBack(1, c29814i.m120593b(), jsonArrayM120596e, c29814i.f112907b);
            } catch (Throwable unused) {
            }
            NativeCrashInterface.storeCrashInfo(System.currentTimeMillis() + "", jsonArrayM120590a.toString());
        } catch (Throwable th2) {
            NBSNativeCrash.m120494d().mo120562e("NBSAgent", "error saveInfo:", th2);
        }
    }
}
