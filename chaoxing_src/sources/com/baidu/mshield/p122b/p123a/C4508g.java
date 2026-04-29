package com.baidu.mshield.p122b.p123a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.sec.privacy.p165e.C4801a;
import com.baidu.sec.privacy.p167f.C4807c;
import com.baidu.sec.privacy.p167f.C4811g;
import java.util.HashMap;
import xcrash.C7790k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4508g {

    /* renamed from: a */
    public static final HashMap<String, String> f12545a = new HashMap<>();

    /* renamed from: a */
    public static String m11997a(Context context) {
        return C4801a.m13532a(context).m13545b();
    }

    /* renamed from: b */
    public static String m12000b() {
        return m11998a("arv");
    }

    /* renamed from: a */
    public static String m11996a() {
        return m11998a("mod");
    }

    /* renamed from: b */
    public static String m12001b(Context context) {
        String strM11997a;
        try {
            strM11997a = m11997a(context);
        } catch (Throwable th) {
            C4807c.m13589a(th);
        }
        if (TextUtils.isEmpty(strM11997a)) {
            return "";
        }
        if (strM11997a.equalsIgnoreCase("HUAWEI")) {
            return "EmotionUI";
        }
        if (strM11997a.equalsIgnoreCase("HONOR")) {
            return "MagicUI";
        }
        if (strM11997a.equalsIgnoreCase("XIAOMI")) {
            return C4811g.m13637a(C7790k.b.f24155i, C7790k.b.f24148b);
        }
        if (strM11997a.equalsIgnoreCase(C7790k.b.f24151e)) {
            return "ColorOS";
        }
        if (strM11997a.equalsIgnoreCase(C7790k.b.f24153g)) {
            return C4811g.m13637a("ro.vivo.os.name", "Funtouch");
        }
        if (strM11997a.equalsIgnoreCase("BBK")) {
            return "BBK";
        }
        if (strM11997a.equalsIgnoreCase("MEIZU")) {
            return C4811g.m13637a("ro.build.user", "Flyme");
        }
        if (strM11997a.equalsIgnoreCase("samsung")) {
            return "SAMSUNG";
        }
        if (strM11997a.equalsIgnoreCase("GiONEE")) {
            return C4811g.m13637a("ro.build.display.id", "Amigo");
        }
        if (!strM11997a.equalsIgnoreCase("ZTE")) {
            return (strM11997a.equalsIgnoreCase("LeMobile") || strM11997a.equalsIgnoreCase("Letv")) ? "EUI" : strM11997a.equalsIgnoreCase("LENOVO") ? "LENOVO" : strM11997a.equalsIgnoreCase("YuLong") ? "COOLUI" : strM11997a.equalsIgnoreCase("OnePlus") ? "H2OS" : strM11997a.equalsIgnoreCase("QiKU") ? C7790k.b.f24154h : strM11997a.equalsIgnoreCase("nubia") ? C4811g.m13637a("ro.build.nubia.rom.name", "NUBIAUI") : strM11997a.equalsIgnoreCase("motorola") ? "MOTOROLA" : strM11997a.equalsIgnoreCase("HTC") ? "HTC Sense" : strM11997a.equalsIgnoreCase("ZUK") ? "ZUI" : strM11997a.equalsIgnoreCase("coolpad") ? "COOLPAD" : strM11997a.equalsIgnoreCase("360") ? C4811g.m13637a("ro.build.uiversion", "360") : strM11997a.equalsIgnoreCase("K-Touch") ? "KTOUCH" : strM11997a.equalsIgnoreCase("MeiTu") ? C4811g.m13637a("ro.build.user", "MEITU") : strM11997a.equalsIgnoreCase("DOOV") ? C4811g.m13637a("ro.fota.oem", "DOOV") : strM11997a.equalsIgnoreCase("TCL") ? "TCL" : strM11997a.equalsIgnoreCase("Yota Devices Limited") ? "Yota" : strM11997a.equalsIgnoreCase("lge") ? C4811g.m13637a("ro.build.product", "LGE") : strM11997a.equalsIgnoreCase("hisense") ? "VISION" : strM11997a.equalsIgnoreCase("Changhong") ? "CHANGHONG" : strM11997a.equalsIgnoreCase("Sony") ? "Sony" : strM11997a.equalsIgnoreCase("smartisan") ? "smartisan" : strM11997a.equalsIgnoreCase("NM") ? "newman" : strM11997a.equalsIgnoreCase("REALME") ? "realmeUI" : "";
        }
        String strM11996a = m11996a();
        return (TextUtils.isEmpty(strM11996a) || !strM11996a.equalsIgnoreCase("X9180")) ? C4811g.m13637a("ro.build.nubia.rom.name", "ZTE") : "Bliss";
    }

    /* renamed from: c */
    public static String m12003c(Context context) {
        try {
            String strM11997a = m11997a(context);
            String strM13637a = C4811g.m13637a("ro.build.display.id", "");
            if (!TextUtils.isEmpty(strM11997a)) {
                if (strM11997a.equalsIgnoreCase("HUAWEI")) {
                    return C4811g.m13637a(C7790k.b.f24156j, strM13637a);
                }
                if (strM11997a.equalsIgnoreCase("XIAOMI")) {
                    return C4811g.m13637a("ro.build.version.incremental", strM13637a);
                }
                if (strM11997a.equalsIgnoreCase(C7790k.b.f24151e)) {
                    return C4811g.m13637a(C7790k.b.f24157k, strM13637a);
                }
                if (strM11997a.equalsIgnoreCase(C7790k.b.f24153g)) {
                    return C4811g.m13637a("ro.vivo.rom.version", strM13637a);
                }
                if (strM11997a.equalsIgnoreCase("BBK")) {
                    return C4811g.m13637a("ro.build.version.bbk", strM13637a);
                }
                if (strM11997a.equalsIgnoreCase("MEIZU")) {
                    return C4811g.m13637a("ro.build.version.incremental", strM13637a);
                }
                if (!strM11997a.equalsIgnoreCase("SAMSUNG") && !strM11997a.equalsIgnoreCase("GiONEE")) {
                    if (strM11997a.equalsIgnoreCase("ZTE")) {
                        String strM13637a2 = C4811g.m13637a("ro.build.rom.id", strM13637a);
                        if (!strM13637a.equals(strM13637a2)) {
                            return strM13637a2;
                        }
                        String strM13637a3 = C4811g.m13637a("apps.setting.product.release", strM13637a);
                        return strM13637a.equals(strM13637a3) ? C4811g.m13637a("ro.bliss.display.version", strM13637a) : strM13637a3;
                    }
                    if (!strM11997a.equalsIgnoreCase("LeMobile") && !strM11997a.equalsIgnoreCase("Letv")) {
                        if (strM11997a.equalsIgnoreCase("LENOVO")) {
                            String strM11996a = m11996a();
                            if (!TextUtils.isEmpty(strM11996a)) {
                                if (strM11996a.equalsIgnoreCase("Lenovo A5800-D")) {
                                    return C4811g.m13637a("ro.build.cmccdisplay.id", strM13637a);
                                }
                                if (strM11996a.equalsIgnoreCase("Lenovo K900")) {
                                    return C4811g.m13637a("ro.build.version.incremental", strM13637a);
                                }
                            }
                        } else if (!strM11997a.equalsIgnoreCase("YuLong")) {
                            if (strM11997a.equalsIgnoreCase("OnePlus")) {
                                return C4811g.m13637a("ro.rom.version", strM13637a);
                            }
                            if (strM11997a.equalsIgnoreCase("QiKU")) {
                                return C4811g.m13637a("ro.build.uiversion", strM13637a);
                            }
                            if (strM11997a.equalsIgnoreCase("nubia")) {
                                return C4811g.m13637a("ro.build.rom.id", strM13637a);
                            }
                            if (!strM11997a.equalsIgnoreCase("motorola")) {
                                if (strM11997a.equalsIgnoreCase("HTC")) {
                                    return C4811g.m13637a("ro.build.sense.version", strM13637a);
                                }
                                if (strM11997a.equalsIgnoreCase("ZUK")) {
                                    return C4811g.m13637a("ro.build.version.incremental", strM13637a);
                                }
                                if (strM11997a.equalsIgnoreCase("K-Touch")) {
                                    return C4811g.m13637a("ro.yunos.version", strM13637a);
                                }
                                if (strM11997a.equalsIgnoreCase("MeiTu")) {
                                    return C4811g.m13637a("ro.build.version.meios", strM13637a);
                                }
                                if (strM11997a.equalsIgnoreCase("DOOV")) {
                                    return C4811g.m13637a("ro.fota.version", strM13637a);
                                }
                                if (strM11997a.equalsIgnoreCase("hisense")) {
                                    String strM11996a2 = m11996a();
                                    if (!TextUtils.isEmpty(strM11996a2)) {
                                        if (strM11996a2.equalsIgnoreCase("hisense e76")) {
                                            return C4811g.m13637a("ro.hs.ui.style", strM13637a);
                                        }
                                        if (strM11996a2.equalsIgnoreCase("hisense e51-m")) {
                                            return C4811g.m13637a("hw.cabl.version", strM13637a);
                                        }
                                    }
                                } else {
                                    if (strM11997a.equalsIgnoreCase("Changhong")) {
                                        return C4811g.m13637a("ro.fota.version", strM13637a);
                                    }
                                    if (strM11997a.equalsIgnoreCase("smartisan")) {
                                        return C4811g.m13637a(C7790k.b.f24158l, strM13637a);
                                    }
                                    if (strM11997a.equalsIgnoreCase("NM")) {
                                        return C4811g.m13637a("ro.xh.display.version", strM13637a);
                                    }
                                    if (strM11997a.equalsIgnoreCase("HONOR")) {
                                        return C4811g.m13637a(C7790k.b.f24156j, strM13637a);
                                    }
                                    if (strM11997a.equalsIgnoreCase("REALME")) {
                                        return C4811g.m13637a(C7790k.b.f24157k, strM13637a);
                                    }
                                }
                            }
                        }
                    }
                    return C4811g.m13637a("ro.letv.release.version", strM13637a);
                }
            }
            return strM13637a;
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return "";
        }
    }

    /* renamed from: a */
    public static String m11998a(String str) {
        try {
            HashMap<String, String> map = f12545a;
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
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return "";
        }
    }

    /* renamed from: a */
    public static void m11999a(HashMap<String, String> map) {
        if (map != null) {
            HashMap<String, String> map2 = f12545a;
            synchronized (map2) {
                map2.putAll(map);
            }
        }
    }

    /* renamed from: b */
    public static void m12002b(HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (f12545a) {
                    try {
                        for (String str : map.keySet()) {
                            f12545a.put(str, map.get(str));
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                C4807c.m13589a(th);
            }
        }
    }
}
