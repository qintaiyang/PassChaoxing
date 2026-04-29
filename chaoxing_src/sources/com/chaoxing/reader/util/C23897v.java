package com.chaoxing.reader.util;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23897v {

    /* renamed from: A */
    public static final String f89714A = "ro.flyme.published";

    /* renamed from: B */
    public static final String f89715B = "ro.vivo.os.name";

    /* renamed from: C */
    public static final String f89716C = "ro.vivo.os.version";

    /* renamed from: D */
    public static final String f89717D = "ro.vivo.rom.version";

    /* renamed from: E */
    public static String f89718E = null;

    /* renamed from: F */
    public static String f89719F = null;

    /* renamed from: a */
    public static final String f89720a = "RomUtil";

    /* renamed from: b */
    public static final String f89721b = "MIUI";

    /* renamed from: c */
    public static final String f89722c = "EMUI";

    /* renamed from: d */
    public static final String f89723d = "FLYME";

    /* renamed from: e */
    public static final String f89724e = "OPPO";

    /* renamed from: f */
    public static final String f89725f = "SMARTISAN";

    /* renamed from: g */
    public static final String f89726g = "VIVO";

    /* renamed from: h */
    public static final String f89727h = "QIKU";

    /* renamed from: i */
    public static final String f89728i = "LENOVO";

    /* renamed from: j */
    public static final String f89729j = "SAMSUNG";

    /* renamed from: k */
    public static final String f89730k = "ro.miui.ui.version.name";

    /* renamed from: l */
    public static final String f89731l = "ro.build.version.emui";

    /* renamed from: m */
    public static final String f89732m = "ro.build.version.opporom";

    /* renamed from: n */
    public static final String f89733n = "ro.smartisan.version";

    /* renamed from: o */
    public static final String f89734o = "ro.vivo.os.version";

    /* renamed from: p */
    public static final String f89735p = "ro.gn.sv.version";

    /* renamed from: q */
    public static final String f89736q = "ro.lenovo.lvp.version";

    /* renamed from: r */
    public static final String f89737r = "ro.build.display.id";

    /* renamed from: s */
    public static final String f89738s = "ro.build.hw_emui_api_level";

    /* renamed from: t */
    public static final String f89739t = "ro.miui.ui.version.code";

    /* renamed from: u */
    public static final String f89740u = "ro.miui.has_handy_mode_sf";

    /* renamed from: v */
    public static final String f89741v = "ro.miui.has_real_blur";

    /* renamed from: w */
    public static final String f89742w = "ro.flyme.published";

    /* renamed from: x */
    public static final String f89743x = "ro.meizu.setupwizard.flyme";

    /* renamed from: y */
    public static final String f89744y = "persist.sys.use.flyme.icon";

    /* renamed from: z */
    public static final String f89745z = "ro.meizu.setupwizard.flyme";

    /* renamed from: c */
    public static String m97256c(String name) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + name).getInputStream()), 1024);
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
    public static boolean m97254a(String rom) throws Throwable {
        String str = f89718E;
        if (str != null) {
            return str.equals(rom);
        }
        String strM97256c = m97256c("ro.miui.ui.version.name");
        f89719F = strM97256c;
        if (TextUtils.isEmpty(strM97256c)) {
            String strM97256c2 = m97256c("ro.build.version.emui");
            f89719F = strM97256c2;
            if (TextUtils.isEmpty(strM97256c2)) {
                String strM97256c3 = m97256c("ro.build.version.opporom");
                f89719F = strM97256c3;
                if (TextUtils.isEmpty(strM97256c3)) {
                    String strM97256c4 = m97256c("ro.vivo.os.version");
                    f89719F = strM97256c4;
                    if (TextUtils.isEmpty(strM97256c4)) {
                        String strM97256c5 = m97256c("ro.smartisan.version");
                        f89719F = strM97256c5;
                        if (TextUtils.isEmpty(strM97256c5)) {
                            String str2 = Build.DISPLAY;
                            f89719F = str2;
                            if (str2.toUpperCase().contains("FLYME")) {
                                f89718E = "FLYME";
                            } else {
                                f89719F = "unknown";
                                f89718E = Build.MANUFACTURER.toUpperCase();
                            }
                        } else {
                            f89718E = "SMARTISAN";
                        }
                    } else {
                        f89718E = "VIVO";
                    }
                } else {
                    f89718E = "OPPO";
                }
            } else {
                f89718E = "EMUI";
            }
        } else {
            f89718E = "MIUI";
        }
        return f89718E.equals(rom);
    }

    /* renamed from: b */
    public static String m97255b() throws Throwable {
        if (f89718E == null) {
            m97254a("");
        }
        return f89718E;
    }

    /* renamed from: d */
    public static String m97257d() throws Throwable {
        if (f89719F == null) {
            m97254a("");
        }
        return f89719F;
    }

    /* renamed from: e */
    public static boolean m97258e() {
        return m97254a("EMUI");
    }

    /* renamed from: f */
    public static boolean m97259f() {
        return m97254a("FLYME");
    }

    /* renamed from: g */
    public static boolean m97260g() {
        return m97254a("MIUI");
    }

    /* renamed from: h */
    public static boolean m97261h() {
        return m97254a("OPPO");
    }

    /* renamed from: i */
    public static boolean m97262i() {
        return m97254a("QIKU") || m97254a("360");
    }

    /* renamed from: j */
    public static boolean m97263j() {
        return m97254a("SMARTISAN");
    }

    /* renamed from: k */
    public static boolean m97264k() {
        return m97254a("VIVO");
    }
}
