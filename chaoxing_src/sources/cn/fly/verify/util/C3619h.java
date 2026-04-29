package cn.fly.verify.util;

import android.content.Context;
import android.net.wifi.WifiManager;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C3479DH;
import cn.fly.verify.C3634v;
import cn.fly.verify.util.C3616e;

/* renamed from: cn.fly.verify.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3619h {
    /* renamed from: a */
    public static void m9065a() {
        C3623l.m9089b(new C3616e.a<Boolean>() { // from class: cn.fly.verify.util.h.1
            @Override // cn.fly.verify.util.C3616e.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(Boolean bool, Throwable th2) {
                boolean zBooleanValue = bool.booleanValue();
                boolean zM9085a = C3623l.m9085a(FlySDK.getContext());
                int iM9050m = C3616e.m9050m();
                if (zBooleanValue && zM9085a && "oppo".equalsIgnoreCase(C3616e.m9047j()) && iM9050m >= 23 && iM9050m <= 28) {
                    try {
                        C3634v.m9147a("opt for Oppo");
                        C3619h.m9066a(FlySDK.getContext().getApplicationContext());
                    } catch (Throwable th3) {
                        C3634v.m9149a(th3, "JNI invoke error,may be libverify so lost or obfuscate");
                    }
                }
            }
        });
    }

    /* renamed from: a */
    public static void m9066a(Context context) {
        if (context != null) {
            try {
                WifiManager wifiManager = (WifiManager) C3479DH.SyncMtd.getSystemServiceSafe("wifi");
                if (wifiManager != null) {
                    C3634v.m9147a("oppo connect thread: " + Thread.currentThread().getName());
                    int networkId = wifiManager.getConnectionInfo().getNetworkId();
                    wifiManager.disableNetwork(networkId);
                    wifiManager.disconnect();
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException e11) {
                        C3634v.m9147a("reconnect wifi interrupted " + e11.getMessage());
                    }
                    wifiManager.enableNetwork(networkId, true);
                    wifiManager.reconnect();
                }
            } catch (Throwable th2) {
                C3634v.m9149a(th2, "reConnect wifi error");
            }
        }
    }
}
