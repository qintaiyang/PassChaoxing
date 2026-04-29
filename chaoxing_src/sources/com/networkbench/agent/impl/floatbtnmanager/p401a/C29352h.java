package com.networkbench.agent.impl.floatbtnmanager.p401a;

import android.os.Build;
import android.text.TextUtils;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29352h {

    /* renamed from: a */
    private static final InterfaceC29242e f110888a = C29243f.m117462a();

    /* renamed from: a */
    public static boolean m118133a() {
        return Build.MANUFACTURER.contains("HUAWEI");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m118132a(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                try {
                    String line = bufferedReader.readLine();
                    try {
                        bufferedReader.close();
                        return line;
                    } catch (IOException unused) {
                        f110888a.mo117454a("Exception while closing InputStream");
                        return line;
                    }
                } catch (IOException unused2) {
                    f110888a.mo117454a("Unable to read sysprop " + str);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                            f110888a.mo117454a("Exception while closing InputStream");
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                        f110888a.mo117454a("Exception while closing InputStream");
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader2 != null) {
            }
            throw th;
        }
    }

    /* renamed from: b */
    public static boolean m118134b() {
        return !TextUtils.isEmpty(m118132a("ro.miui.ui.version.name"));
    }

    /* renamed from: c */
    public static boolean m118135c() throws Throwable {
        String strM118132a = m118132a("ro.build.display.id");
        if (TextUtils.isEmpty(strM118132a)) {
            return false;
        }
        return strM118132a.contains("flyme") || strM118132a.toLowerCase(Locale.getDefault()).contains("flyme");
    }

    /* renamed from: d */
    public static boolean m118136d() {
        String str = Build.MANUFACTURER;
        return str.contains("QiKU") || str.contains("360");
    }

    /* renamed from: e */
    public static int m118137e() throws Throwable {
        String strM118132a = m118132a("ro.miui.ui.version.name");
        if (strM118132a == null) {
            return -1;
        }
        try {
            return Integer.parseInt(strM118132a.substring(1));
        } catch (Throwable unused) {
            f110888a.mo117454a("get miui version code error, version : " + strM118132a);
            return -1;
        }
    }

    /* renamed from: f */
    public static double m118138f() {
        try {
            String strM118132a = m118132a("ro.build.version.emui");
            if (TextUtils.isEmpty(strM118132a)) {
                return 4.0d;
            }
            return Double.parseDouble(strM118132a.substring(strM118132a.indexOf("_") + 1));
        } catch (Throwable th2) {
            C29245h.m117475c("RomChecker getEmuiVersion error: ", th2);
            return 4.0d;
        }
    }
}
