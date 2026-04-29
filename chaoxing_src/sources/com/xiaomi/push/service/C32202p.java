package com.xiaomi.push.service;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.C32030g;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.C32106r;
import com.xiaomi.push.C32107s;
import com.xiaomi.push.service.C32159am;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32202p {

    /* renamed from: a */
    public final int f124176a;

    /* renamed from: a */
    public final String f124177a;

    /* renamed from: b */
    public final String f124178b;

    /* renamed from: c */
    public final String f124179c;

    /* renamed from: d */
    public final String f124180d;

    /* renamed from: e */
    public final String f124181e;

    /* renamed from: f */
    public final String f124182f;

    /* renamed from: a */
    public C32159am.b m131094a(XMPushService xMPushService) {
        C32159am.b bVar = new C32159am.b(xMPushService);
        m131095a(bVar, xMPushService, xMPushService.m130689b(), "c");
        return bVar;
    }

    public C32202p(String str, String str2, String str3, String str4, String str5, String str6, int i11) {
        this.f124177a = str;
        this.f124178b = str2;
        this.f124179c = str3;
        this.f124180d = str4;
        this.f124181e = str5;
        this.f124182f = str6;
        this.f124176a = i11;
    }

    /* renamed from: b */
    private static boolean m131093b(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }

    /* renamed from: a */
    public C32159am.b m131095a(C32159am.b bVar, Context context, C32189h c32189h, String str) {
        bVar.f123976a = context.getPackageName();
        bVar.f123980b = this.f124177a;
        bVar.f123987h = this.f124179c;
        bVar.f123982c = this.f124178b;
        bVar.f123986g = "5";
        bVar.f123983d = "XMPUSH-PASS";
        bVar.f123978a = false;
        C32107s.a aVar = new C32107s.a();
        aVar.m130611a("sdk_ver", 48).m130611a("cpvn", BuildConfig.VERSION_NAME).m130611a("cpvc", Integer.valueOf(BuildConfig.VERSION_CODE)).m130611a("country_code", C32173b.m130927a(context).m130932b()).m130611a(AgConnectInfo.AgConnectKey.REGION, C32173b.m130927a(context).m130930a()).m130611a("miui_vn", C32097j.m130569c()).m130611a("miui_vc", Integer.valueOf(C32097j.m130554a(context))).m130611a("xmsf_vc", Integer.valueOf(C32030g.m129806a(context, "com.xiaomi.xmsf"))).m130611a("android_ver", Integer.valueOf(Build.VERSION.SDK_INT)).m130611a("n_belong_to_app", Boolean.valueOf(C32152af.m130764a(context))).m130611a("systemui_vc", Integer.valueOf(C32030g.m129805a(context)));
        String strM131090a = m131090a(context);
        if (!TextUtils.isEmpty(strM131090a)) {
            aVar.m130611a("latest_country_code", strM131090a);
        }
        String strM130571d = C32097j.m130571d();
        if (!TextUtils.isEmpty(strM130571d)) {
            aVar.m130611a("device_ch", strM130571d);
        }
        String strM130573e = C32097j.m130573e();
        if (!TextUtils.isEmpty(strM130573e)) {
            aVar.m130611a("device_mfr", strM130573e);
        }
        bVar.f123984e = aVar.toString();
        String str2 = m131093b(context) ? "1000271" : this.f124180d;
        C32107s.a aVar2 = new C32107s.a();
        aVar2.m130611a("appid", str2).m130611a("locale", Locale.getDefault().toString()).m130611a("sync", 1);
        if (m131092a(context)) {
            aVar2.m130611a("ab", str);
        }
        bVar.f123985f = aVar2.toString();
        bVar.f123975a = c32189h;
        return bVar;
    }

    /* renamed from: a */
    public static boolean m131092a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName()) && m131091a();
    }

    /* renamed from: a */
    public static boolean m131091a() {
        try {
            return C32106r.m130597a(null, "miui.os.Build").getField("IS_ALPHA_BUILD").getBoolean(null);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static String m131090a(Context context) {
        if ("com.xiaomi.xmsf".equals(context)) {
            if (!TextUtils.isEmpty(null)) {
                return null;
            }
            String strM130559a = C32097j.m130559a("ro.miui.region");
            return TextUtils.isEmpty(strM130559a) ? C32097j.m130559a("ro.product.locale.region") : strM130559a;
        }
        return C32097j.m130566b();
    }
}
