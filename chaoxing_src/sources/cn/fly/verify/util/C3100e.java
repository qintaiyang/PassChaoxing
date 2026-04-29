package cn.fly.verify.util;

import android.text.TextUtils;
import android.util.Log;
import cn.fly.FlySDK;
import cn.fly.commons.CSCenter;
import cn.fly.tools.utils.C2963DH;
import cn.fly.verify.C3080u;
import cn.fly.verify.C3118v;
import cn.fly.verify.util.C3106k;

/* renamed from: cn.fly.verify.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3100e {

    /* renamed from: a */
    private static String f5041a;

    /* renamed from: b */
    private static String f5042b;

    /* renamed from: c */
    private static String f5043c;

    /* renamed from: d */
    private static String f5044d;

    /* renamed from: e */
    private static String f5045e;

    /* renamed from: f */
    private static String f5046f;

    /* renamed from: g */
    private static String f5047g;

    /* renamed from: cn.fly.verify.util.e$a */
    public interface a<T> {
        void onResult(T t9, Throwable th);
    }

    /* renamed from: a */
    public static String m5737a() {
        if (TextUtils.isEmpty(f5041a)) {
            f5041a = C3107l.m5810l();
        }
        return f5041a;
    }

    /* renamed from: b */
    public static String m5741b() {
        if (TextUtils.isEmpty(f5042b) || "-1".equals(f5042b)) {
            f5042b = C3107l.m5809k();
        }
        return f5042b;
    }

    /* renamed from: c */
    public static String m5744c() {
        return f5043c;
    }

    /* renamed from: d */
    public static String m5746d() {
        return f5044d;
    }

    /* renamed from: e */
    public static String m5748e() throws InterruptedException {
        boolean zIsSystemInfoAvailable;
        try {
            zIsSystemInfoAvailable = CSCenter.getInstance().isSystemInfoAvailable();
        } catch (Throwable unused) {
            zIsSystemInfoAvailable = true;
        }
        if (!zIsSystemInfoAvailable) {
            return CSCenter.getInstance().getROMVersion();
        }
        final C2963DH.DHResponse[] dHResponseArr = {null};
        C2963DH.requester(FlySDK.getContext()).getMIUIVersion().request(new C2963DH.DHResponder() { // from class: cn.fly.verify.util.e.5
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) throws Throwable {
                dHResponseArr[0] = dHResponse;
            }
        });
        for (long j9 = 300; j9 > 0; j9 -= 30) {
            C2963DH.DHResponse dHResponse = dHResponseArr[0];
            if (dHResponse != null) {
                return dHResponse.getMIUIVersion();
            }
            try {
                Thread.sleep(30L);
            } catch (InterruptedException unused2) {
            }
        }
        return null;
    }

    /* renamed from: f */
    public static String m5750f() {
        return f5045e;
    }

    /* renamed from: g */
    public static String m5752g() {
        return f5046f;
    }

    /* renamed from: h */
    public static String m5754h() {
        return f5047g;
    }

    /* renamed from: a */
    public static void m5739a(final a<Boolean> aVar) {
        if (aVar != null) {
            try {
                C3118v.m5856a("DH request");
                C2963DH.requester(FlySDK.getContext()).getNetworkTypeForce(true).request(new C2963DH.DHResponder() { // from class: cn.fly.verify.util.e.3
                    @Override // cn.fly.tools.utils.C2963DH.DHResponder
                    public void onResponse(C2963DH.DHResponse dHResponse) {
                        try {
                            C3118v.m5856a("DH response");
                            String unused = C3100e.f5046f = dHResponse.getNetworkTypeForce(new int[0]);
                            aVar.onResult(Boolean.valueOf("2g".equalsIgnoreCase(C3100e.f5046f) || "3g".equalsIgnoreCase(C3100e.f5046f) || "4g".equalsIgnoreCase(C3100e.f5046f) || "5g".equalsIgnoreCase(C3100e.f5046f) || "wifi".equalsIgnoreCase(C3100e.f5046f)), null);
                        } catch (Throwable th) {
                            C3118v.m5857a(th);
                        }
                    }
                });
            } catch (Throwable th) {
                if ((th instanceof ClassNotFoundException) || (th instanceof NoClassDefFoundError) || (th instanceof NoSuchMethodException) || (th instanceof NoSuchMethodError)) {
                    Log.e("[FlyVerify] ==>%s", "本产品进行了架构升级优化，为保证正常使用SDK，请确保相关架包升级到了最新版本，或者可至官网联系技术支持");
                }
                C3118v.m5857a(th);
                aVar.onResult(Boolean.FALSE, th);
            }
        }
    }

    /* renamed from: b */
    public static void m5743b(final a<String> aVar) {
        try {
            C2963DH.requester(FlySDK.getContext()).getNetworkTypeForce(true).request(new C2963DH.DHResponder() { // from class: cn.fly.verify.util.e.4
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                public void onResponse(C2963DH.DHResponse dHResponse) {
                    try {
                        String unused = C3100e.f5046f = dHResponse.getNetworkTypeForce(new int[0]);
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.onResult(C3100e.f5046f, null);
                        }
                    } catch (Throwable th) {
                        C3118v.m5857a(th);
                    }
                }
            });
        } catch (Throwable th) {
            C3118v.m5857a(th);
            aVar.onResult("none", th);
        }
    }

    /* renamed from: i */
    public static String m5755i() {
        try {
            return C2963DH.SyncMtd.getManufacturerForFly();
        } catch (Throwable unused) {
            return C2963DH.SyncMtd.getManufacturer();
        }
    }

    /* renamed from: j */
    public static String m5756j() {
        try {
            return C2963DH.SyncMtd.getBrandForFly();
        } catch (Throwable unused) {
            return C2963DH.SyncMtd.getBrand();
        }
    }

    /* renamed from: k */
    public static String m5757k() {
        try {
            return C2963DH.SyncMtd.getModelForFly();
        } catch (Throwable unused) {
            return C2963DH.SyncMtd.getModel();
        }
    }

    /* renamed from: l */
    public static String m5758l() {
        try {
            return C2963DH.SyncMtd.getOSVersionNameForFly();
        } catch (Throwable unused) {
            return C2963DH.SyncMtd.getOSVersionName();
        }
    }

    /* renamed from: m */
    public static int m5759m() {
        try {
            return C2963DH.SyncMtd.getOSVersionIntForFly();
        } catch (Throwable unused) {
            return C2963DH.SyncMtd.getOSVersionInt();
        }
    }

    /* renamed from: a */
    public static void m5740a(final C3106k.a aVar, final C3080u c3080u) {
        try {
            C2963DH.RequestBuilder networkTypeForce = (!TextUtils.isEmpty(f5041a) ? C2963DH.requester(FlySDK.getContext()) : C2963DH.requester(FlySDK.getContext()).getSignMD5()).getCarrierForce(true).getNetworkTypeForce(true);
            C3118v.m5856a("DH request");
            networkTypeForce.request(new C2963DH.DHResponder() { // from class: cn.fly.verify.util.e.1
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                public void onResponse(C2963DH.DHResponse dHResponse) {
                    try {
                        C3118v.m5856a("DH response");
                        C3080u c3080u2 = c3080u;
                        if (c3080u2 != null) {
                            c3080u2.m5718a((String) null, (String) null, "dh");
                        }
                        if (TextUtils.isEmpty(C3100e.f5041a)) {
                            String unused = C3100e.f5041a = dHResponse.getSignMD5();
                        }
                        String unused2 = C3100e.f5042b = dHResponse.getCarrierForce(new int[0]);
                        String unused3 = C3100e.f5046f = dHResponse.getNetworkTypeForce(new int[0]);
                        C3106k.a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.run();
                        }
                    } catch (Throwable th) {
                        C3118v.m5857a(th);
                    }
                }
            });
        } catch (Throwable th) {
            if ((th instanceof ClassNotFoundException) || (th instanceof NoClassDefFoundError) || (th instanceof NoSuchMethodException) || (th instanceof NoSuchMethodError)) {
                Log.e("[FlyVerify] ==>%s", "本产品进行了架构升级优化，为保证正常使用SDK，请确保相关架包升级到了最新版本，或者可至官网联系技术支持");
            }
            C3118v.m5857a(th);
            if (aVar != null) {
                aVar.mo5628a(th);
            }
        }
        try {
            C2963DH.requester(FlySDK.getContext()).getIMSI().getDeviceKey().getSimSerialNumber().getOD().request(new C2963DH.DHResponder() { // from class: cn.fly.verify.util.e.2
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                public void onResponse(C2963DH.DHResponse dHResponse) {
                    try {
                        String unused = C3100e.f5043c = dHResponse.getIMSI();
                        String unused2 = C3100e.f5044d = dHResponse.getDeviceKey();
                        String unused3 = C3100e.f5045e = dHResponse.getSimSerialNumber();
                        String unused4 = C3100e.f5047g = dHResponse.getOD();
                    } catch (Throwable th2) {
                        C3118v.m5857a(th2);
                    }
                }
            });
        } catch (Throwable th2) {
            C3118v.m5857a(th2);
        }
    }
}
