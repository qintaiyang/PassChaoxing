package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;
import java.util.HashMap;

/* renamed from: cn.fly.commons.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2874q {

    /* renamed from: a */
    public static boolean f3416a;

    /* renamed from: a */
    public static void m3616a(boolean z9) {
        try {
            C2802aa.m3080a(z9);
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
        }
    }

    /* renamed from: e */
    public static HashMap<String, Object> m3620e() {
        final HashMap<String, Object>[] mapArr = {new HashMap<>()};
        C2963DH.requester(FlySDK.getContext()).getCarrierStrict(false).getDetailNetworkTypeForStatic().getMIUIVersionForFly().getSignMD5().getODH().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.q.1
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                mapArr[0] = C2874q.m3615a(dHResponse.getDetailNetworkTypeForStatic());
                mapArr[0].put(C2872o.m3608a("006EfidcehddWf]dj"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                mapArr[0].put(C2872o.m3608a("004Adcdgdidc"), C2863f.m3520a((FlyProduct) null));
                mapArr[0].put(C2872o.m3608a("006djj7dd2f%dj"), Integer.valueOf(C2963DH.SyncMtd.getAppVersion()));
                mapArr[0].put(C2872o.m3608a("007cdGdjdjdiBfWdj"), dHResponse.getCarrierStrict(new int[0]));
                mapArr[0].put(C2872o.m3608a("0053dfdkdc*fg"), C2963DH.SyncMtd.getModelForFly());
                mapArr[0].put(C2872o.m3608a("007=ef=dci1dkdjec"), C2963DH.SyncMtd.getManufacturerForFly());
                mapArr[0].put(C2872o.m3608a("006>fiecfiddJfZdj"), C2963DH.SyncMtd.getOSVersionNameForFly());
                mapArr[0].put(C2872o.m3608a("005?dgdiddEf,dj"), dHResponse.getMIUIVersionForFly());
                mapArr[0].put(C2872o.m3608a("009Vfiecfidd)f!djdi!ei"), Integer.valueOf(C2963DH.SyncMtd.getOSVersionIntForFly()));
                mapArr[0].put(C2872o.m3608a("010cgBdi+feiEfcdidf'f"), Long.valueOf(System.currentTimeMillis()));
                mapArr[0].put(C2872o.m3608a("006djj9dfdchi"), dHResponse.getSignMD5());
                mapArr[0].put(C2872o.m3608a("005OffdjJde<dc"), C2963DH.SyncMtd.getBrandForFly());
                mapArr[0].put("usridt", C2805ad.m3133e());
                mapArr[0].put(C2872o.m3608a("004;dfdkdidc"), dHResponse.getODH());
            }
        });
        return mapArr[0];
    }

    /* renamed from: a */
    public static String m3613a() {
        if (TextUtils.isEmpty(C2881x.f3466a) && FlySDK.getContext() != null) {
            C2881x.m3680a(FlySDK.getContext());
        }
        if (TextUtils.isEmpty(C2881x.f3466a)) {
            return C2881x.f3468c;
        }
        return C2881x.f3466a;
    }

    /* renamed from: b */
    public static int m3617b() {
        int iM3090d = C2802aa.m3090d();
        if (iM3090d == 1) {
            return 1;
        }
        if (iM3090d == 0) {
            return -1;
        }
        return 0;
    }

    /* renamed from: c */
    public static boolean m3618c() {
        int iM3617b = m3617b();
        if (iM3617b != 2 && iM3617b != 1) {
            return false;
        }
        return C2811c.m3268c();
    }

    /* renamed from: d */
    public static boolean m3619d() {
        int iM3617b = m3617b();
        if (iM3617b != 2 && iM3617b != 1) {
            return true;
        }
        C2802aa.m3093g();
        return !C2811c.m3262b();
    }

    /* renamed from: a */
    public static HashMap<String, Object> m3615a(String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(C2872o.m3608a("006djjYeh,f)ec"), m3613a());
        map.put(C2872o.m3608a("006djjj0ehej"), C2963DH.SyncMtd.getPackageName());
        map.put(C2872o.m3608a("006djj9dd9f5dj"), C2963DH.SyncMtd.getAppVersionName());
        map.put(C2872o.m3608a("004jgdi"), String.valueOf(C2963DH.SyncMtd.getPlatformCode()));
        map.put(C2872o.m3608a("011efiYfgdkdjehNiMecWjf"), str);
        String strM3523b = C2863f.m3523b();
        if (!TextUtils.isEmpty(strM3523b)) {
            map.put(C2872o.m3608a("004Hdcdgdidc"), strM3523b);
        }
        return map;
    }

    /* renamed from: a */
    public static String m3614a(String str, String str2, String str3, boolean z9) {
        if (m3619d()) {
            FlyLog.getInstance().m4628d("isForb: true", new Object[0]);
            return null;
        }
        return C2867j.m3556a().m3565a(str, str2, str3, z9);
    }
}
