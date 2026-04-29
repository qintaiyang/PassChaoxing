package com.chaoxing.mobile.office.utils;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C20137u1 {

    /* renamed from: A */
    public static final String f73933A = "ro.flyme.published";

    /* renamed from: B */
    public static final String f73934B = "ro.vivo.os.name";

    /* renamed from: C */
    public static final String f73935C = "ro.vivo.os.version";

    /* renamed from: D */
    public static final String f73936D = "ro.vivo.rom.version";

    /* renamed from: E */
    public static String f73937E = null;

    /* renamed from: F */
    public static String f73938F = null;

    /* renamed from: a */
    public static final String f73939a = "MIUI";

    /* renamed from: b */
    public static final String f73940b = "EMUI";

    /* renamed from: c */
    public static final String f73941c = "FLYME";

    /* renamed from: d */
    public static final String f73942d = "OPPO";

    /* renamed from: e */
    public static final String f73943e = "SMARTISAN";

    /* renamed from: f */
    public static final String f73944f = "VIVO";

    /* renamed from: g */
    public static final String f73945g = "QIKU";

    /* renamed from: h */
    public static final String f73946h = "LENOVO";

    /* renamed from: i */
    public static final String f73947i = "SAMSUNG";

    /* renamed from: j */
    public static final String f73948j = "ro.miui.ui.version.name";

    /* renamed from: k */
    public static final String f73949k = "ro.build.version.emui";

    /* renamed from: l */
    public static final String f73950l = "ro.build.version.magic";

    /* renamed from: m */
    public static final String f73951m = "ro.build.version.opporom";

    /* renamed from: n */
    public static final String f73952n = "ro.smartisan.version";

    /* renamed from: o */
    public static final String f73953o = "ro.vivo.os.version";

    /* renamed from: p */
    public static final String f73954p = "ro.gn.sv.version";

    /* renamed from: q */
    public static final String f73955q = "ro.lenovo.lvp.version";

    /* renamed from: r */
    public static final String f73956r = "ro.build.display.id";

    /* renamed from: s */
    public static final String f73957s = "ro.build.hw_emui_api_level";

    /* renamed from: t */
    public static final String f73958t = "ro.miui.ui.version.code";

    /* renamed from: u */
    public static final String f73959u = "ro.miui.has_handy_mode_sf";

    /* renamed from: v */
    public static final String f73960v = "ro.miui.has_real_blur";

    /* renamed from: w */
    public static final String f73961w = "ro.flyme.published";

    /* renamed from: x */
    public static final String f73962x = "ro.meizu.setupwizard.flyme";

    /* renamed from: y */
    public static final String f73963y = "persist.sys.use.flyme.icon";

    /* renamed from: z */
    public static final String f73964z = "ro.meizu.setupwizard.flyme";

    /* renamed from: c */
    public static String m79455c(String name) throws Throwable {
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x009f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m79453a(String rom) throws Throwable {
        String str = f73937E;
        if (str != null) {
            return str.equals(rom);
        }
        String strM79455c = m79455c("ro.miui.ui.version.name");
        f73938F = strM79455c;
        if (TextUtils.isEmpty(strM79455c)) {
            String strM79455c2 = m79455c("ro.build.version.emui");
            f73938F = strM79455c2;
            if (TextUtils.isEmpty(strM79455c2)) {
                String strM79455c3 = m79455c("ro.build.version.magic");
                f73938F = strM79455c3;
                if (TextUtils.isEmpty(strM79455c3)) {
                    String strM79455c4 = m79455c("ro.build.version.opporom");
                    f73938F = strM79455c4;
                    if (TextUtils.isEmpty(strM79455c4)) {
                        String strM79455c5 = m79455c("ro.vivo.os.version");
                        f73938F = strM79455c5;
                        if (TextUtils.isEmpty(strM79455c5)) {
                            String strM79455c6 = m79455c("ro.smartisan.version");
                            f73938F = strM79455c6;
                            if (TextUtils.isEmpty(strM79455c6)) {
                                String str2 = Build.DISPLAY;
                                f73938F = str2;
                                if (str2.toUpperCase().contains("FLYME")) {
                                    f73937E = "FLYME";
                                } else {
                                    f73938F = "unknown";
                                    f73937E = Build.MANUFACTURER.toUpperCase();
                                }
                            } else {
                                f73937E = "SMARTISAN";
                            }
                        } else {
                            f73937E = "VIVO";
                        }
                    } else {
                        f73937E = "OPPO";
                    }
                } else {
                    f73937E = "EMUI";
                }
            }
        } else {
            f73937E = "MIUI";
        }
        return f73937E.equals(rom);
    }

    /* renamed from: b */
    public static String m79454b() throws Throwable {
        if (f73937E == null) {
            m79453a("");
        }
        return f73937E;
    }

    /* renamed from: d */
    public static String m79456d() throws Throwable {
        if (f73938F == null) {
            m79453a("");
        }
        return f73938F;
    }

    /* renamed from: e */
    public static boolean m79457e() {
        return m79453a("EMUI");
    }

    /* renamed from: f */
    public static boolean m79458f() {
        return m79453a("FLYME");
    }

    /* renamed from: g */
    public static boolean m79459g() {
        return m79453a("MIUI");
    }

    /* renamed from: h */
    public static boolean m79460h() {
        return m79453a("OPPO");
    }

    /* renamed from: i */
    public static boolean m79461i() {
        return m79453a("QIKU") || m79453a("360");
    }

    /* renamed from: j */
    public static boolean m79462j() {
        return m79453a("SMARTISAN");
    }

    /* renamed from: k */
    public static boolean m79463k() {
        return m79453a("VIVO");
    }
}
