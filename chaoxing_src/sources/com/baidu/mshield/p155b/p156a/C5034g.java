package com.baidu.mshield.p155b.p156a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.sec.privacy.p198e.C5327a;
import com.baidu.sec.privacy.p200f.C5333c;
import com.baidu.sec.privacy.p200f.C5337g;
import com.huawei.hms.android.SystemUtils;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5034g {

    /* renamed from: a */
    public static final HashMap<String, String> f14272a = new HashMap<>();

    /* renamed from: a */
    public static String m15278a(Context context) {
        return C5327a.m16813a(context).m16826b();
    }

    /* renamed from: b */
    public static String m15281b() {
        return m15279a("arv");
    }

    /* renamed from: a */
    public static String m15277a() {
        return m15279a("mod");
    }

    /* renamed from: b */
    public static String m15282b(Context context) {
        String strM15278a;
        try {
            strM15278a = m15278a(context);
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
        if (TextUtils.isEmpty(strM15278a)) {
            return "";
        }
        if (strM15278a.equalsIgnoreCase("HUAWEI")) {
            return "EmotionUI";
        }
        if (strM15278a.equalsIgnoreCase(SystemUtils.PRODUCT_HONOR)) {
            return "MagicUI";
        }
        if (strM15278a.equalsIgnoreCase("XIAOMI")) {
            return C5337g.m16918a("ro.miui.ui.version.name", "MIUI");
        }
        if (strM15278a.equalsIgnoreCase("OPPO")) {
            return "ColorOS";
        }
        if (strM15278a.equalsIgnoreCase("VIVO")) {
            return C5337g.m16918a("ro.vivo.os.name", "Funtouch");
        }
        if (strM15278a.equalsIgnoreCase("BBK")) {
            return "BBK";
        }
        if (strM15278a.equalsIgnoreCase("MEIZU")) {
            return C5337g.m16918a("ro.build.user", "Flyme");
        }
        if (strM15278a.equalsIgnoreCase(AndroidReferenceMatchers.SAMSUNG)) {
            return "SAMSUNG";
        }
        if (strM15278a.equalsIgnoreCase("GiONEE")) {
            return C5337g.m16918a("ro.build.display.id", "Amigo");
        }
        if (!strM15278a.equalsIgnoreCase("ZTE")) {
            return (strM15278a.equalsIgnoreCase("LeMobile") || strM15278a.equalsIgnoreCase("Letv")) ? "EUI" : strM15278a.equalsIgnoreCase("LENOVO") ? "LENOVO" : strM15278a.equalsIgnoreCase("YuLong") ? "COOLUI" : strM15278a.equalsIgnoreCase(AndroidReferenceMatchers.ONE_PLUS) ? "H2OS" : strM15278a.equalsIgnoreCase("QiKU") ? "QIKU" : strM15278a.equalsIgnoreCase("nubia") ? C5337g.m16918a("ro.build.nubia.rom.name", "NUBIAUI") : strM15278a.equalsIgnoreCase(AndroidReferenceMatchers.MOTOROLA) ? "MOTOROLA" : strM15278a.equalsIgnoreCase("HTC") ? "HTC Sense" : strM15278a.equalsIgnoreCase("ZUK") ? "ZUI" : strM15278a.equalsIgnoreCase("coolpad") ? "COOLPAD" : strM15278a.equalsIgnoreCase("360") ? C5337g.m16918a("ro.build.uiversion", "360") : strM15278a.equalsIgnoreCase("K-Touch") ? "KTOUCH" : strM15278a.equalsIgnoreCase("MeiTu") ? C5337g.m16918a("ro.build.user", "MEITU") : strM15278a.equalsIgnoreCase("DOOV") ? C5337g.m16918a("ro.fota.oem", "DOOV") : strM15278a.equalsIgnoreCase("TCL") ? "TCL" : strM15278a.equalsIgnoreCase("Yota Devices Limited") ? "Yota" : strM15278a.equalsIgnoreCase("lge") ? C5337g.m16918a("ro.build.product", AndroidReferenceMatchers.f111286LG) : strM15278a.equalsIgnoreCase("hisense") ? "VISION" : strM15278a.equalsIgnoreCase("Changhong") ? "CHANGHONG" : strM15278a.equalsIgnoreCase("Sony") ? "Sony" : strM15278a.equalsIgnoreCase("smartisan") ? "smartisan" : strM15278a.equalsIgnoreCase("NM") ? "newman" : strM15278a.equalsIgnoreCase("REALME") ? "realmeUI" : "";
        }
        String strM15277a = m15277a();
        return (TextUtils.isEmpty(strM15277a) || !strM15277a.equalsIgnoreCase("X9180")) ? C5337g.m16918a("ro.build.nubia.rom.name", "ZTE") : "Bliss";
    }

    /* renamed from: c */
    public static String m15284c(Context context) {
        try {
            String strM15278a = m15278a(context);
            String strM16918a = C5337g.m16918a("ro.build.display.id", "");
            if (!TextUtils.isEmpty(strM15278a)) {
                if (strM15278a.equalsIgnoreCase("HUAWEI")) {
                    return C5337g.m16918a("ro.build.version.emui", strM16918a);
                }
                if (strM15278a.equalsIgnoreCase("XIAOMI")) {
                    return C5337g.m16918a("ro.build.version.incremental", strM16918a);
                }
                if (strM15278a.equalsIgnoreCase("OPPO")) {
                    return C5337g.m16918a("ro.build.version.opporom", strM16918a);
                }
                if (strM15278a.equalsIgnoreCase("VIVO")) {
                    return C5337g.m16918a("ro.vivo.rom.version", strM16918a);
                }
                if (strM15278a.equalsIgnoreCase("BBK")) {
                    return C5337g.m16918a("ro.build.version.bbk", strM16918a);
                }
                if (strM15278a.equalsIgnoreCase("MEIZU")) {
                    return C5337g.m16918a("ro.build.version.incremental", strM16918a);
                }
                if (!strM15278a.equalsIgnoreCase("SAMSUNG") && !strM15278a.equalsIgnoreCase("GiONEE")) {
                    if (strM15278a.equalsIgnoreCase("ZTE")) {
                        String strM16918a2 = C5337g.m16918a("ro.build.rom.id", strM16918a);
                        if (!strM16918a.equals(strM16918a2)) {
                            return strM16918a2;
                        }
                        String strM16918a3 = C5337g.m16918a("apps.setting.product.release", strM16918a);
                        return strM16918a.equals(strM16918a3) ? C5337g.m16918a("ro.bliss.display.version", strM16918a) : strM16918a3;
                    }
                    if (!strM15278a.equalsIgnoreCase("LeMobile") && !strM15278a.equalsIgnoreCase("Letv")) {
                        if (strM15278a.equalsIgnoreCase("LENOVO")) {
                            String strM15277a = m15277a();
                            if (!TextUtils.isEmpty(strM15277a)) {
                                if (strM15277a.equalsIgnoreCase("Lenovo A5800-D")) {
                                    return C5337g.m16918a("ro.build.cmccdisplay.id", strM16918a);
                                }
                                if (strM15277a.equalsIgnoreCase("Lenovo K900")) {
                                    return C5337g.m16918a("ro.build.version.incremental", strM16918a);
                                }
                            }
                        } else if (!strM15278a.equalsIgnoreCase("YuLong")) {
                            if (strM15278a.equalsIgnoreCase(AndroidReferenceMatchers.ONE_PLUS)) {
                                return C5337g.m16918a("ro.rom.version", strM16918a);
                            }
                            if (strM15278a.equalsIgnoreCase("QiKU")) {
                                return C5337g.m16918a("ro.build.uiversion", strM16918a);
                            }
                            if (strM15278a.equalsIgnoreCase("nubia")) {
                                return C5337g.m16918a("ro.build.rom.id", strM16918a);
                            }
                            if (!strM15278a.equalsIgnoreCase(AndroidReferenceMatchers.MOTOROLA)) {
                                if (strM15278a.equalsIgnoreCase("HTC")) {
                                    return C5337g.m16918a("ro.build.sense.version", strM16918a);
                                }
                                if (strM15278a.equalsIgnoreCase("ZUK")) {
                                    return C5337g.m16918a("ro.build.version.incremental", strM16918a);
                                }
                                if (strM15278a.equalsIgnoreCase("K-Touch")) {
                                    return C5337g.m16918a("ro.yunos.version", strM16918a);
                                }
                                if (strM15278a.equalsIgnoreCase("MeiTu")) {
                                    return C5337g.m16918a("ro.build.version.meios", strM16918a);
                                }
                                if (strM15278a.equalsIgnoreCase("DOOV")) {
                                    return C5337g.m16918a("ro.fota.version", strM16918a);
                                }
                                if (strM15278a.equalsIgnoreCase("hisense")) {
                                    String strM15277a2 = m15277a();
                                    if (!TextUtils.isEmpty(strM15277a2)) {
                                        if (strM15277a2.equalsIgnoreCase("hisense e76")) {
                                            return C5337g.m16918a("ro.hs.ui.style", strM16918a);
                                        }
                                        if (strM15277a2.equalsIgnoreCase("hisense e51-m")) {
                                            return C5337g.m16918a("hw.cabl.version", strM16918a);
                                        }
                                    }
                                } else {
                                    if (strM15278a.equalsIgnoreCase("Changhong")) {
                                        return C5337g.m16918a("ro.fota.version", strM16918a);
                                    }
                                    if (strM15278a.equalsIgnoreCase("smartisan")) {
                                        return C5337g.m16918a("ro.smartisan.version", strM16918a);
                                    }
                                    if (strM15278a.equalsIgnoreCase("NM")) {
                                        return C5337g.m16918a("ro.xh.display.version", strM16918a);
                                    }
                                    if (strM15278a.equalsIgnoreCase(SystemUtils.PRODUCT_HONOR)) {
                                        return C5337g.m16918a("ro.build.version.emui", strM16918a);
                                    }
                                    if (strM15278a.equalsIgnoreCase("REALME")) {
                                        return C5337g.m16918a("ro.build.version.opporom", strM16918a);
                                    }
                                }
                            }
                        }
                    }
                    return C5337g.m16918a("ro.letv.release.version", strM16918a);
                }
            }
            return strM16918a;
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return "";
        }
    }

    /* renamed from: a */
    public static String m15279a(String str) {
        try {
            HashMap<String, String> map = f14272a;
            if (map.size() <= 0) {
                return "";
            }
            synchronized (map) {
                try {
                    if (!map.containsKey(str)) {
                        return "";
                    }
                    return map.get(str);
                } finally {
                }
            }
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return "";
        }
    }

    /* renamed from: a */
    public static void m15280a(HashMap<String, String> map) {
        if (map != null) {
            HashMap<String, String> map2 = f14272a;
            synchronized (map2) {
                map2.putAll(map);
            }
        }
    }

    /* renamed from: b */
    public static void m15283b(HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (f14272a) {
                    try {
                        for (String str : map.keySet()) {
                            f14272a.put(str, map.get(str));
                        }
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                C5333c.m16870a(th2);
            }
        }
    }
}
