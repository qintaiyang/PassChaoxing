package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import java.util.HashMap;

/* renamed from: cn.fly.commons.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2791q {

    /* renamed from: a */
    public static boolean f3174a;

    /* renamed from: a */
    public static void m3344a(boolean z) {
        try {
            C2719aa.m2783a(z);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
    }

    /* renamed from: e */
    public static HashMap<String, Object> m3348e() {
        final HashMap<String, Object>[] mapArr = {new HashMap<>()};
        DH.requester(FlySDK.getContext()).getCarrierStrict(false).getDetailNetworkTypeForStatic().getMIUIVersionForFly().getSignMD5().getODH().request(new DH.DHResponder() { // from class: cn.fly.commons.q.1
            public void onResponse(DH.DHResponse dHResponse) {
                mapArr[0] = C2791q.m3343a(dHResponse.getDetailNetworkTypeForStatic());
                mapArr[0].put(C2789o.m3336a("006EfidcehddWf]dj"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                mapArr[0].put(C2789o.m3336a("004Adcdgdidc"), C2780f.m3241a((FlyProduct) null));
                mapArr[0].put(C2789o.m3336a("006djj7dd2f%dj"), Integer.valueOf(DH.SyncMtd.getAppVersion()));
                mapArr[0].put(C2789o.m3336a("007cdGdjdjdiBfWdj"), dHResponse.getCarrierStrict(new int[0]));
                mapArr[0].put(C2789o.m3336a("0053dfdkdc*fg"), DH.SyncMtd.getModelForFly());
                mapArr[0].put(C2789o.m3336a("007=ef=dci1dkdjec"), DH.SyncMtd.getManufacturerForFly());
                mapArr[0].put(C2789o.m3336a("006>fiecfiddJfZdj"), DH.SyncMtd.getOSVersionNameForFly());
                mapArr[0].put(C2789o.m3336a("005?dgdiddEf,dj"), dHResponse.getMIUIVersionForFly());
                mapArr[0].put(C2789o.m3336a("009Vfiecfidd)f!djdi!ei"), Integer.valueOf(DH.SyncMtd.getOSVersionIntForFly()));
                mapArr[0].put(C2789o.m3336a("010cgBdi+feiEfcdidf'f"), Long.valueOf(System.currentTimeMillis()));
                mapArr[0].put(C2789o.m3336a("006djj9dfdchi"), dHResponse.getSignMD5());
                mapArr[0].put(C2789o.m3336a("005OffdjJde<dc"), DH.SyncMtd.getBrandForFly());
                mapArr[0].put("usridt", C2722ad.m2838e());
                mapArr[0].put(C2789o.m3336a("004;dfdkdidc"), dHResponse.getODH());
            }
        });
        return mapArr[0];
    }

    /* renamed from: a */
    public static String m3341a() {
        if (TextUtils.isEmpty(C2798x.f3224a) && FlySDK.getContext() != null) {
            C2798x.m3411a(FlySDK.getContext());
        }
        if (TextUtils.isEmpty(C2798x.f3224a)) {
            return C2798x.f3226c;
        }
        return C2798x.f3224a;
    }

    /* renamed from: b */
    public static int m3345b() {
        int iM2793d = C2719aa.m2793d();
        if (iM2793d == 1) {
            return 1;
        }
        if (iM2793d == 0) {
            return -1;
        }
        return 0;
    }

    /* renamed from: c */
    public static boolean m3346c() {
        int iM3345b = m3345b();
        if (iM3345b != 2 && iM3345b != 1) {
            return false;
        }
        return C2728c.m2980c();
    }

    /* renamed from: d */
    public static boolean m3347d() {
        int iM3345b = m3345b();
        if (iM3345b != 2 && iM3345b != 1) {
            return true;
        }
        C2719aa.m2796g();
        return !C2728c.m2974b();
    }

    /* renamed from: a */
    public static HashMap<String, Object> m3343a(String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(C2789o.m3336a("006djjYeh,f)ec"), m3341a());
        map.put(C2789o.m3336a("006djjj0ehej"), DH.SyncMtd.getPackageName());
        map.put(C2789o.m3336a("006djj9dd9f5dj"), DH.SyncMtd.getAppVersionName());
        map.put(C2789o.m3336a("004jgdi"), String.valueOf(DH.SyncMtd.getPlatformCode()));
        map.put(C2789o.m3336a("011efiYfgdkdjehNiMecWjf"), str);
        String strM3244b = C2780f.m3244b();
        if (!TextUtils.isEmpty(strM3244b)) {
            map.put(C2789o.m3336a("004Hdcdgdidc"), strM3244b);
        }
        return map;
    }

    /* renamed from: a */
    public static String m3342a(String str, String str2, String str3, boolean z) {
        if (m3347d()) {
            FlyLog.getInstance().d("isForb: true", new Object[0]);
            return null;
        }
        return C2784j.m3284a().m3293a(str, str2, str3, z);
    }
}
