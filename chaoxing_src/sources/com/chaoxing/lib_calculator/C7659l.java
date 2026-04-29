package com.chaoxing.lib_calculator;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.lib_calculator.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7659l {

    /* renamed from: A */
    public static final String f24829A = "ro.flyme.published";

    /* renamed from: B */
    public static final String f24830B = "ro.vivo.os.name";

    /* renamed from: C */
    public static final String f24831C = "ro.vivo.os.version";

    /* renamed from: D */
    public static final String f24832D = "ro.vivo.rom.version";

    /* renamed from: E */
    public static String f24833E = null;

    /* renamed from: F */
    public static String f24834F = null;

    /* renamed from: a */
    public static final String f24835a = "RomUtil";

    /* renamed from: b */
    public static final String f24836b = "MIUI";

    /* renamed from: c */
    public static final String f24837c = "EMUI";

    /* renamed from: d */
    public static final String f24838d = "FLYME";

    /* renamed from: e */
    public static final String f24839e = "OPPO";

    /* renamed from: f */
    public static final String f24840f = "SMARTISAN";

    /* renamed from: g */
    public static final String f24841g = "VIVO";

    /* renamed from: h */
    public static final String f24842h = "QIKU";

    /* renamed from: i */
    public static final String f24843i = "LENOVO";

    /* renamed from: j */
    public static final String f24844j = "SAMSUNG";

    /* renamed from: k */
    public static final String f24845k = "ro.miui.ui.version.name";

    /* renamed from: l */
    public static final String f24846l = "ro.build.version.emui";

    /* renamed from: m */
    public static final String f24847m = "ro.build.version.opporom";

    /* renamed from: n */
    public static final String f24848n = "ro.smartisan.version";

    /* renamed from: o */
    public static final String f24849o = "ro.vivo.os.version";

    /* renamed from: p */
    public static final String f24850p = "ro.gn.sv.version";

    /* renamed from: q */
    public static final String f24851q = "ro.lenovo.lvp.version";

    /* renamed from: r */
    public static final String f24852r = "ro.build.display.id";

    /* renamed from: s */
    public static final String f24853s = "ro.build.hw_emui_api_level";

    /* renamed from: t */
    public static final String f24854t = "ro.miui.ui.version.code";

    /* renamed from: u */
    public static final String f24855u = "ro.miui.has_handy_mode_sf";

    /* renamed from: v */
    public static final String f24856v = "ro.miui.has_real_blur";

    /* renamed from: w */
    public static final String f24857w = "ro.flyme.published";

    /* renamed from: x */
    public static final String f24858x = "ro.meizu.setupwizard.flyme";

    /* renamed from: y */
    public static final String f24859y = "persist.sys.use.flyme.icon";

    /* renamed from: z */
    public static final String f24860z = "ro.meizu.setupwizard.flyme";

    /* renamed from: c */
    public static String m28972c(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
        } catch (IOException unused) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            String line = bufferedReader.readLine();
            bufferedReader.close();
            try {
                bufferedReader.close();
                return line;
            } catch (IOException e11) {
                e11.printStackTrace();
                return line;
            }
        } catch (IOException unused2) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static boolean m28970a(String str) throws Throwable {
        String str2 = f24833E;
        if (str2 != null) {
            return str2.equals(str);
        }
        String strM28972c = m28972c("ro.miui.ui.version.name");
        f24834F = strM28972c;
        if (TextUtils.isEmpty(strM28972c)) {
            String strM28972c2 = m28972c("ro.build.version.emui");
            f24834F = strM28972c2;
            if (TextUtils.isEmpty(strM28972c2)) {
                String strM28972c3 = m28972c("ro.build.version.opporom");
                f24834F = strM28972c3;
                if (TextUtils.isEmpty(strM28972c3)) {
                    String strM28972c4 = m28972c("ro.vivo.os.version");
                    f24834F = strM28972c4;
                    if (TextUtils.isEmpty(strM28972c4)) {
                        String strM28972c5 = m28972c("ro.smartisan.version");
                        f24834F = strM28972c5;
                        if (TextUtils.isEmpty(strM28972c5)) {
                            String str3 = Build.DISPLAY;
                            f24834F = str3;
                            if (str3.toUpperCase().contains("FLYME")) {
                                f24833E = "FLYME";
                            } else {
                                f24834F = "unknown";
                                f24833E = Build.MANUFACTURER.toUpperCase();
                            }
                        } else {
                            f24833E = "SMARTISAN";
                        }
                    } else {
                        f24833E = "VIVO";
                    }
                } else {
                    f24833E = "OPPO";
                }
            } else {
                f24833E = "EMUI";
            }
        } else {
            f24833E = "MIUI";
        }
        return f24833E.equals(str);
    }

    /* renamed from: b */
    public static String m28971b() throws Throwable {
        if (f24833E == null) {
            m28970a("");
        }
        return f24833E;
    }

    /* renamed from: d */
    public static String m28973d() throws Throwable {
        if (f24834F == null) {
            m28970a("");
        }
        return f24834F;
    }

    /* renamed from: e */
    public static boolean m28974e() {
        return m28970a("EMUI");
    }

    /* renamed from: f */
    public static boolean m28975f() {
        return m28970a("FLYME");
    }

    /* renamed from: g */
    public static boolean m28976g() {
        return m28970a("MIUI");
    }

    /* renamed from: h */
    public static boolean m28977h() {
        return m28970a("OPPO");
    }

    /* renamed from: i */
    public static boolean m28978i() {
        return m28970a("QIKU") || m28970a("360");
    }

    /* renamed from: j */
    public static boolean m28979j() {
        return m28970a("SMARTISAN");
    }

    /* renamed from: k */
    public static boolean m28980k() {
        return m28970a("VIVO");
    }
}
