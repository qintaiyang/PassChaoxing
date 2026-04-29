package cn.fly.verify.util;

import android.content.Context;
import android.net.wifi.WifiManager;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C2963DH;
import cn.fly.verify.C3118v;
import cn.fly.verify.util.C3100e;

/* renamed from: cn.fly.verify.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3103h {
    /* renamed from: a */
    public static void m5774a() {
        C3107l.m5798b(new C3100e.a<Boolean>() { // from class: cn.fly.verify.util.h.1
            @Override // cn.fly.verify.util.C3100e.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(Boolean bool, Throwable th) {
                boolean zBooleanValue = bool.booleanValue();
                boolean zM5794a = C3107l.m5794a(FlySDK.getContext());
                int iM5759m = C3100e.m5759m();
                if (zBooleanValue && zM5794a && "oppo".equalsIgnoreCase(C3100e.m5756j()) && iM5759m >= 23 && iM5759m <= 28) {
                    try {
                        C3118v.m5856a("opt for Oppo");
                        C3103h.m5775a(FlySDK.getContext().getApplicationContext());
                    } catch (Throwable th2) {
                        C3118v.m5858a(th2, "JNI invoke error,may be libverify so lost or obfuscate");
                    }
                }
            }
        });
    }

    /* renamed from: a */
    public static void m5775a(Context context) {
        if (context != null) {
            try {
                WifiManager wifiManager = (WifiManager) C2963DH.SyncMtd.getSystemServiceSafe("wifi");
                if (wifiManager != null) {
                    C3118v.m5856a("oppo connect thread: " + Thread.currentThread().getName());
                    int networkId = wifiManager.getConnectionInfo().getNetworkId();
                    wifiManager.disableNetwork(networkId);
                    wifiManager.disconnect();
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException e10) {
                        C3118v.m5856a("reconnect wifi interrupted " + e10.getMessage());
                    }
                    wifiManager.enableNetwork(networkId, true);
                    wifiManager.reconnect();
                }
            } catch (Throwable th) {
                C3118v.m5858a(th, "reConnect wifi error");
            }
        }
    }
}
