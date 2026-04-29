package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.heytap.openid.sdk.OpenIDSDK;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.bn */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30771bn implements InterfaceC30762be {

    /* renamed from: a */
    private boolean f117917a = false;

    @Override // com.umeng.analytics.pro.InterfaceC30762be
    /* renamed from: a */
    public String mo125249a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f117917a) {
            OpenIDSDK.m158180a(context);
            this.f117917a = true;
        }
        boolean zM158181a = OpenIDSDK.m158181a();
        C30776bs.m125280a("getOAID", "isSupported", Boolean.valueOf(zM158181a));
        if (zM158181a) {
            return OpenIDSDK.m158183c(context);
        }
        return null;
    }
}
