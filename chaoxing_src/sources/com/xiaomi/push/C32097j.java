package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p563f2.C32947a;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32097j {

    /* renamed from: a */
    private static volatile int f123790a = 0;

    /* renamed from: a */
    private static Map<String, EnumC32101n> f123791a = null;

    /* renamed from: b */
    private static int f123792b = -1;

    /* renamed from: a */
    public static boolean m130561a() {
        return m130553a() == 1;
    }

    /* renamed from: b */
    public static boolean m130568b() {
        return m130553a() == 2;
    }

    /* renamed from: c */
    public static boolean m130570c() {
        if (f123792b < 0) {
            f123792b = !m130574e() ? 1 : 0;
        }
        return f123792b > 0;
    }

    /* renamed from: d */
    public static boolean m130572d() {
        return !EnumC32101n.China.name().equalsIgnoreCase(m130555a(m130566b()).name());
    }

    /* renamed from: e */
    public static boolean m130574e() {
        String strM130594a = "";
        try {
            strM130594a = C32105q.m130594a("ro.miui.ui.version.code", "");
        } catch (Exception unused) {
        }
        return !TextUtils.isEmpty(strM130594a);
    }

    /* renamed from: a */
    public static int m130553a() {
        if (f123790a == 0) {
            try {
                f123790a = (TextUtils.isEmpty(m130559a("ro.miui.ui.version.code")) && TextUtils.isEmpty(m130559a("ro.miui.ui.version.name"))) ? 2 : 1;
            } catch (Throwable th2) {
                AbstractC31818b.m128229a("get isMIUI failed", th2);
                f123790a = 0;
            }
            AbstractC31818b.m128236b("isMIUI's value is: " + f123790a);
        }
        return f123790a;
    }

    /* renamed from: b */
    public static String m130566b() {
        String strM130594a = C32105q.m130594a("ro.miui.region", "");
        if (TextUtils.isEmpty(strM130594a)) {
            strM130594a = C32105q.m130594a("persist.sys.oppo.region", "");
        }
        if (TextUtils.isEmpty(strM130594a)) {
            strM130594a = C32105q.m130594a("ro.oppo.regionmark", "");
        }
        if (TextUtils.isEmpty(strM130594a)) {
            strM130594a = C32105q.m130594a("ro.vendor.oplus.regionmark", "");
        }
        if (TextUtils.isEmpty(strM130594a)) {
            strM130594a = C32105q.m130594a("ro.hw.country", "");
        }
        if (TextUtils.isEmpty(strM130594a)) {
            strM130594a = C32105q.m130594a("ro.csc.countryiso_code", "");
        }
        if (TextUtils.isEmpty(strM130594a)) {
            strM130594a = m130567b(C32105q.m130594a("ro.product.country.region", ""));
        }
        if (TextUtils.isEmpty(strM130594a)) {
            strM130594a = C32105q.m130594a("gsm.vivo.countrycode", "");
        }
        if (TextUtils.isEmpty(strM130594a)) {
            strM130594a = C32105q.m130594a("persist.sys.oem.region", "");
        }
        if (TextUtils.isEmpty(strM130594a)) {
            strM130594a = C32105q.m130594a("ro.product.locale.region", "");
        }
        if (TextUtils.isEmpty(strM130594a)) {
            strM130594a = C32105q.m130594a("persist.sys.country", "");
        }
        if (!TextUtils.isEmpty(strM130594a)) {
            AbstractC31818b.m128227a("get region from system, region = " + strM130594a);
        }
        if (!TextUtils.isEmpty(strM130594a)) {
            return strM130594a;
        }
        String country = Locale.getDefault().getCountry();
        AbstractC31818b.m128227a("locale.default.country = " + country);
        return country;
    }

    /* renamed from: d */
    public static String m130571d() {
        return m130559a("ro.build.characteristics");
    }

    /* renamed from: e */
    public static String m130573e() {
        return m130559a("ro.product.manufacturer");
    }

    /* renamed from: c */
    public static String m130569c() {
        return m130559a("ro.miui.ui.version.name");
    }

    /* renamed from: a */
    public static String m130556a() {
        int iM130595a = C32106r.m130595a();
        if (!m130561a() || iM130595a <= 0) {
            return "";
        }
        if (iM130595a < 2) {
            return "alpha";
        }
        if (iM130595a < 3) {
            return "development";
        }
        return "stable";
    }

    /* renamed from: a */
    public static String m130559a(String str) {
        try {
            try {
                return (String) C31891aw.m128705a("android.os.SystemProperties", C40592d.f148095f, str, "");
            } catch (Exception e11) {
                AbstractC31818b.m128241d("fail to get property. " + e11);
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m130562a(Context context) {
        return context != null && m130563a(context.getPackageName());
    }

    /* renamed from: a */
    public static boolean m130563a(String str) {
        return "com.xiaomi.xmsf".equals(str);
    }

    /* renamed from: a */
    public static EnumC32101n m130555a(String str) {
        EnumC32101n enumC32101nM130565b = m130565b(str);
        return enumC32101nM130565b == null ? EnumC32101n.Global : enumC32101nM130565b;
    }

    /* renamed from: a */
    private static void m130560a() {
        if (f123791a != null) {
            return;
        }
        HashMap map = new HashMap();
        f123791a = map;
        map.put(C27341e.f103034e, EnumC32101n.China);
        Map<String, EnumC32101n> map2 = f123791a;
        EnumC32101n enumC32101n = EnumC32101n.Europe;
        map2.put("FI", enumC32101n);
        f123791a.put("SE", enumC32101n);
        f123791a.put("NO", enumC32101n);
        f123791a.put("FO", enumC32101n);
        f123791a.put("EE", enumC32101n);
        f123791a.put("LV", enumC32101n);
        f123791a.put("LT", enumC32101n);
        f123791a.put("BY", enumC32101n);
        f123791a.put(ClarityItem.f95264MD, enumC32101n);
        f123791a.put("UA", enumC32101n);
        f123791a.put("PL", enumC32101n);
        f123791a.put("CZ", enumC32101n);
        f123791a.put("SK", enumC32101n);
        f123791a.put("HU", enumC32101n);
        f123791a.put("DE", enumC32101n);
        f123791a.put("AT", enumC32101n);
        f123791a.put("CH", enumC32101n);
        f123791a.put("LI", enumC32101n);
        f123791a.put("GB", enumC32101n);
        f123791a.put("IE", enumC32101n);
        f123791a.put("NL", enumC32101n);
        f123791a.put("BE", enumC32101n);
        f123791a.put("LU", enumC32101n);
        f123791a.put("FR", enumC32101n);
        f123791a.put("RO", enumC32101n);
        f123791a.put("BG", enumC32101n);
        f123791a.put("RS", enumC32101n);
        f123791a.put("MK", enumC32101n);
        f123791a.put("AL", enumC32101n);
        f123791a.put("GR", enumC32101n);
        f123791a.put("SI", enumC32101n);
        f123791a.put("HR", enumC32101n);
        f123791a.put("IT", enumC32101n);
        f123791a.put("SM", enumC32101n);
        f123791a.put("MT", enumC32101n);
        f123791a.put("ES", enumC32101n);
        f123791a.put("PT", enumC32101n);
        f123791a.put("AD", enumC32101n);
        f123791a.put("CY", enumC32101n);
        f123791a.put("DK", enumC32101n);
        f123791a.put("IS", enumC32101n);
        f123791a.put("UK", enumC32101n);
        f123791a.put("EL", enumC32101n);
        f123791a.put("RU", EnumC32101n.Russia);
        f123791a.put("IN", EnumC32101n.India);
    }

    /* renamed from: b */
    private static EnumC32101n m130565b(String str) {
        m130560a();
        return f123791a.get(str.toUpperCase());
    }

    /* renamed from: b */
    public static int m130564b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: b */
    private static String m130567b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        return strArrSplit.length > 0 ? strArrSplit[0] : str;
    }

    /* renamed from: a */
    public static int m130554a(Context context) {
        String strM130559a = m130559a("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(strM130559a) || !TextUtils.isDigitsOnly(strM130559a)) {
            return 0;
        }
        return Integer.parseInt(strM130559a);
    }

    /* renamed from: a */
    public static String m130557a(Intent intent) {
        if (intent == null) {
            return null;
        }
        return intent.toString() + " " + m130558a(intent.getExtras());
    }

    /* renamed from: a */
    public static String m130558a(Bundle bundle) {
        StringBuilder sb2 = new StringBuilder("Bundle[");
        if (bundle == null) {
            sb2.append("null");
        } else {
            boolean z11 = true;
            for (String str : bundle.keySet()) {
                if (!z11) {
                    sb2.append(", ");
                }
                sb2.append(str);
                sb2.append(C32947a.f126952h);
                Object obj = bundle.get(str);
                if (obj instanceof int[]) {
                    sb2.append(Arrays.toString((int[]) obj));
                } else if (obj instanceof byte[]) {
                    sb2.append(Arrays.toString((byte[]) obj));
                } else if (obj instanceof boolean[]) {
                    sb2.append(Arrays.toString((boolean[]) obj));
                } else if (obj instanceof short[]) {
                    sb2.append(Arrays.toString((short[]) obj));
                } else if (obj instanceof long[]) {
                    sb2.append(Arrays.toString((long[]) obj));
                } else if (obj instanceof float[]) {
                    sb2.append(Arrays.toString((float[]) obj));
                } else if (obj instanceof double[]) {
                    sb2.append(Arrays.toString((double[]) obj));
                } else if (obj instanceof String[]) {
                    sb2.append(Arrays.toString((String[]) obj));
                } else if (obj instanceof CharSequence[]) {
                    sb2.append(Arrays.toString((CharSequence[]) obj));
                } else if (obj instanceof Parcelable[]) {
                    sb2.append(Arrays.toString((Parcelable[]) obj));
                } else if (obj instanceof Bundle) {
                    sb2.append(m130558a((Bundle) obj));
                } else {
                    sb2.append(obj);
                }
                z11 = false;
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
