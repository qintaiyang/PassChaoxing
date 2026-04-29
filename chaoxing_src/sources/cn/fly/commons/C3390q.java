package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C3479DH;
import java.util.HashMap;

/* renamed from: cn.fly.commons.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3390q {

    /* renamed from: a */
    public static boolean f5123a;

    /* renamed from: a */
    public static void m6907a(boolean z11) {
        try {
            C3318aa.m6371a(z11);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
        }
    }

    /* renamed from: e */
    public static HashMap<String, Object> m6911e() {
        final HashMap<String, Object>[] mapArr = {new HashMap<>()};
        C3479DH.requester(FlySDK.getContext()).getCarrierStrict(false).getDetailNetworkTypeForStatic().getMIUIVersionForFly().getSignMD5().getODH().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.q.1
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                mapArr[0] = C3390q.m6906a(dHResponse.getDetailNetworkTypeForStatic());
                mapArr[0].put(C3388o.m6899a("006EfidcehddWf]dj"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                mapArr[0].put(C3388o.m6899a("004Adcdgdidc"), C3379f.m6811a((FlyProduct) null));
                mapArr[0].put(C3388o.m6899a("006djj7dd2f%dj"), Integer.valueOf(C3479DH.SyncMtd.getAppVersion()));
                mapArr[0].put(C3388o.m6899a("007cdGdjdjdiBfWdj"), dHResponse.getCarrierStrict(new int[0]));
                mapArr[0].put(C3388o.m6899a("0053dfdkdc*fg"), C3479DH.SyncMtd.getModelForFly());
                mapArr[0].put(C3388o.m6899a("007=ef=dci1dkdjec"), C3479DH.SyncMtd.getManufacturerForFly());
                mapArr[0].put(C3388o.m6899a("006>fiecfiddJfZdj"), C3479DH.SyncMtd.getOSVersionNameForFly());
                mapArr[0].put(C3388o.m6899a("005?dgdiddEf,dj"), dHResponse.getMIUIVersionForFly());
                mapArr[0].put(C3388o.m6899a("009Vfiecfidd)f!djdi!ei"), Integer.valueOf(C3479DH.SyncMtd.getOSVersionIntForFly()));
                mapArr[0].put(C3388o.m6899a("010cgBdi+feiEfcdidf'f"), Long.valueOf(System.currentTimeMillis()));
                mapArr[0].put(C3388o.m6899a("006djj9dfdchi"), dHResponse.getSignMD5());
                mapArr[0].put(C3388o.m6899a("005OffdjJde<dc"), C3479DH.SyncMtd.getBrandForFly());
                mapArr[0].put("usridt", C3321ad.m6424e());
                mapArr[0].put(C3388o.m6899a("004;dfdkdidc"), dHResponse.getODH());
            }
        });
        return mapArr[0];
    }

    /* renamed from: a */
    public static String m6904a() {
        if (TextUtils.isEmpty(C3397x.f5173a) && FlySDK.getContext() != null) {
            C3397x.m6971a(FlySDK.getContext());
        }
        if (TextUtils.isEmpty(C3397x.f5173a)) {
            return C3397x.f5175c;
        }
        return C3397x.f5173a;
    }

    /* renamed from: b */
    public static int m6908b() {
        int iM6381d = C3318aa.m6381d();
        if (iM6381d == 1) {
            return 1;
        }
        if (iM6381d == 0) {
            return -1;
        }
        return 0;
    }

    /* renamed from: c */
    public static boolean m6909c() {
        int iM6908b = m6908b();
        if (iM6908b != 2 && iM6908b != 1) {
            return false;
        }
        return C3327c.m6559c();
    }

    /* renamed from: d */
    public static boolean m6910d() {
        int iM6908b = m6908b();
        if (iM6908b != 2 && iM6908b != 1) {
            return true;
        }
        C3318aa.m6384g();
        return !C3327c.m6553b();
    }

    /* renamed from: a */
    public static HashMap<String, Object> m6906a(String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(C3388o.m6899a("006djjYeh,f)ec"), m6904a());
        map.put(C3388o.m6899a("006djjj0ehej"), C3479DH.SyncMtd.getPackageName());
        map.put(C3388o.m6899a("006djj9dd9f5dj"), C3479DH.SyncMtd.getAppVersionName());
        map.put(C3388o.m6899a("004jgdi"), String.valueOf(C3479DH.SyncMtd.getPlatformCode()));
        map.put(C3388o.m6899a("011efiYfgdkdjehNiMecWjf"), str);
        String strM6814b = C3379f.m6814b();
        if (!TextUtils.isEmpty(strM6814b)) {
            map.put(C3388o.m6899a("004Hdcdgdidc"), strM6814b);
        }
        return map;
    }

    /* renamed from: a */
    public static String m6905a(String str, String str2, String str3, boolean z11) {
        if (m6910d()) {
            FlyLog.getInstance().m7919d("isForb: true", new Object[0]);
            return null;
        }
        return C3383j.m6847a().m6856a(str, str2, str3, z11);
    }
}
