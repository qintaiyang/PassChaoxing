package cn.fly.verify.util;

import android.text.TextUtils;
import android.util.Log;
import cn.fly.FlySDK;
import cn.fly.commons.CSCenter;
import cn.fly.tools.utils.C3479DH;
import cn.fly.verify.C3596u;
import cn.fly.verify.C3634v;
import cn.fly.verify.util.C3622k;
import com.efs.sdk.base.core.util.NetworkUtil;

/* renamed from: cn.fly.verify.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3616e {

    /* renamed from: a */
    private static String f6748a;

    /* renamed from: b */
    private static String f6749b;

    /* renamed from: c */
    private static String f6750c;

    /* renamed from: d */
    private static String f6751d;

    /* renamed from: e */
    private static String f6752e;

    /* renamed from: f */
    private static String f6753f;

    /* renamed from: g */
    private static String f6754g;

    /* renamed from: cn.fly.verify.util.e$a */
    public interface a<T> {
        void onResult(T t11, Throwable th2);
    }

    /* renamed from: a */
    public static String m9028a() {
        if (TextUtils.isEmpty(f6748a)) {
            f6748a = C3623l.m9101l();
        }
        return f6748a;
    }

    /* renamed from: b */
    public static String m9032b() {
        if (TextUtils.isEmpty(f6749b) || "-1".equals(f6749b)) {
            f6749b = C3623l.m9100k();
        }
        return f6749b;
    }

    /* renamed from: c */
    public static String m9035c() {
        return f6750c;
    }

    /* renamed from: d */
    public static String m9037d() {
        return f6751d;
    }

    /* renamed from: e */
    public static String m9039e() throws InterruptedException {
        boolean zIsSystemInfoAvailable;
        try {
            zIsSystemInfoAvailable = CSCenter.getInstance().isSystemInfoAvailable();
        } catch (Throwable unused) {
            zIsSystemInfoAvailable = true;
        }
        if (!zIsSystemInfoAvailable) {
            return CSCenter.getInstance().getROMVersion();
        }
        final C3479DH.DHResponse[] dHResponseArr = {null};
        C3479DH.requester(FlySDK.getContext()).getMIUIVersion().request(new C3479DH.DHResponder() { // from class: cn.fly.verify.util.e.5
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) throws Throwable {
                dHResponseArr[0] = dHResponse;
            }
        });
        for (long j11 = 300; j11 > 0; j11 -= 30) {
            C3479DH.DHResponse dHResponse = dHResponseArr[0];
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
    public static String m9041f() {
        return f6752e;
    }

    /* renamed from: g */
    public static String m9043g() {
        return f6753f;
    }

    /* renamed from: h */
    public static String m9045h() {
        return f6754g;
    }

    /* renamed from: a */
    public static void m9030a(final a<Boolean> aVar) {
        if (aVar != null) {
            try {
                C3634v.m9147a("DH request");
                C3479DH.requester(FlySDK.getContext()).getNetworkTypeForce(true).request(new C3479DH.DHResponder() { // from class: cn.fly.verify.util.e.3
                    @Override // cn.fly.tools.utils.C3479DH.DHResponder
                    public void onResponse(C3479DH.DHResponse dHResponse) {
                        try {
                            C3634v.m9147a("DH response");
                            String unused = C3616e.f6753f = dHResponse.getNetworkTypeForce(new int[0]);
                            aVar.onResult(Boolean.valueOf("2g".equalsIgnoreCase(C3616e.f6753f) || "3g".equalsIgnoreCase(C3616e.f6753f) || "4g".equalsIgnoreCase(C3616e.f6753f) || NetworkUtil.NETWORK_CLASS_5G.equalsIgnoreCase(C3616e.f6753f) || "wifi".equalsIgnoreCase(C3616e.f6753f)), null);
                        } catch (Throwable th2) {
                            C3634v.m9148a(th2);
                        }
                    }
                });
            } catch (Throwable th2) {
                if ((th2 instanceof ClassNotFoundException) || (th2 instanceof NoClassDefFoundError) || (th2 instanceof NoSuchMethodException) || (th2 instanceof NoSuchMethodError)) {
                    Log.e("[FlyVerify] ==>%s", "本产品进行了架构升级优化，为保证正常使用SDK，请确保相关架包升级到了最新版本，或者可至官网联系技术支持");
                }
                C3634v.m9148a(th2);
                aVar.onResult(Boolean.FALSE, th2);
            }
        }
    }

    /* renamed from: b */
    public static void m9034b(final a<String> aVar) {
        try {
            C3479DH.requester(FlySDK.getContext()).getNetworkTypeForce(true).request(new C3479DH.DHResponder() { // from class: cn.fly.verify.util.e.4
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) {
                    try {
                        String unused = C3616e.f6753f = dHResponse.getNetworkTypeForce(new int[0]);
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.onResult(C3616e.f6753f, null);
                        }
                    } catch (Throwable th2) {
                        C3634v.m9148a(th2);
                    }
                }
            });
        } catch (Throwable th2) {
            C3634v.m9148a(th2);
            aVar.onResult("none", th2);
        }
    }

    /* renamed from: i */
    public static String m9046i() {
        try {
            return C3479DH.SyncMtd.getManufacturerForFly();
        } catch (Throwable unused) {
            return C3479DH.SyncMtd.getManufacturer();
        }
    }

    /* renamed from: j */
    public static String m9047j() {
        try {
            return C3479DH.SyncMtd.getBrandForFly();
        } catch (Throwable unused) {
            return C3479DH.SyncMtd.getBrand();
        }
    }

    /* renamed from: k */
    public static String m9048k() {
        try {
            return C3479DH.SyncMtd.getModelForFly();
        } catch (Throwable unused) {
            return C3479DH.SyncMtd.getModel();
        }
    }

    /* renamed from: l */
    public static String m9049l() {
        try {
            return C3479DH.SyncMtd.getOSVersionNameForFly();
        } catch (Throwable unused) {
            return C3479DH.SyncMtd.getOSVersionName();
        }
    }

    /* renamed from: m */
    public static int m9050m() {
        try {
            return C3479DH.SyncMtd.getOSVersionIntForFly();
        } catch (Throwable unused) {
            return C3479DH.SyncMtd.getOSVersionInt();
        }
    }

    /* renamed from: a */
    public static void m9031a(final C3622k.a aVar, final C3596u c3596u) {
        try {
            C3479DH.RequestBuilder networkTypeForce = (!TextUtils.isEmpty(f6748a) ? C3479DH.requester(FlySDK.getContext()) : C3479DH.requester(FlySDK.getContext()).getSignMD5()).getCarrierForce(true).getNetworkTypeForce(true);
            C3634v.m9147a("DH request");
            networkTypeForce.request(new C3479DH.DHResponder() { // from class: cn.fly.verify.util.e.1
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) {
                    try {
                        C3634v.m9147a("DH response");
                        C3596u c3596u2 = c3596u;
                        if (c3596u2 != null) {
                            c3596u2.m9009a((String) null, (String) null, "dh");
                        }
                        if (TextUtils.isEmpty(C3616e.f6748a)) {
                            String unused = C3616e.f6748a = dHResponse.getSignMD5();
                        }
                        String unused2 = C3616e.f6749b = dHResponse.getCarrierForce(new int[0]);
                        String unused3 = C3616e.f6753f = dHResponse.getNetworkTypeForce(new int[0]);
                        C3622k.a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.run();
                        }
                    } catch (Throwable th2) {
                        C3634v.m9148a(th2);
                    }
                }
            });
        } catch (Throwable th2) {
            if ((th2 instanceof ClassNotFoundException) || (th2 instanceof NoClassDefFoundError) || (th2 instanceof NoSuchMethodException) || (th2 instanceof NoSuchMethodError)) {
                Log.e("[FlyVerify] ==>%s", "本产品进行了架构升级优化，为保证正常使用SDK，请确保相关架包升级到了最新版本，或者可至官网联系技术支持");
            }
            C3634v.m9148a(th2);
            if (aVar != null) {
                aVar.mo8919a(th2);
            }
        }
        try {
            C3479DH.requester(FlySDK.getContext()).getIMSI().getDeviceKey().getSimSerialNumber().getOD().request(new C3479DH.DHResponder() { // from class: cn.fly.verify.util.e.2
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) {
                    try {
                        String unused = C3616e.f6750c = dHResponse.getIMSI();
                        String unused2 = C3616e.f6751d = dHResponse.getDeviceKey();
                        String unused3 = C3616e.f6752e = dHResponse.getSimSerialNumber();
                        String unused4 = C3616e.f6754g = dHResponse.getOD();
                    } catch (Throwable th3) {
                        C3634v.m9148a(th3);
                    }
                }
            });
        } catch (Throwable th3) {
            C3634v.m9148a(th3);
        }
    }
}
