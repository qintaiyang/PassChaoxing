package com.alibaba.sdk.android.httpdns;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HttpDnsSettings {

    /* renamed from: a */
    private static NetworkChecker f9028a = new C4307a();

    /* renamed from: a */
    private static boolean f9029a = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface NetworkChecker {
        boolean isIpv6Only();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface NetworkDetector {
        NetType getNetType(Context context);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.HttpDnsSettings$a */
    public class C4307a implements NetworkChecker {
        @Override // com.alibaba.sdk.android.httpdns.HttpDnsSettings.NetworkChecker
        public boolean isIpv6Only() {
            return false;
        }
    }

    public static void setDailyReport(boolean z11) {
        f9029a = z11;
    }

    @Deprecated
    public static void setNetworkChecker(NetworkChecker networkChecker) {
        f9028a = networkChecker;
    }
}
