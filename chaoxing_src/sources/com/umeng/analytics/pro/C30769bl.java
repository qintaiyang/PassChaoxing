package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.meizu.flyme.openidsdk.OpenIdHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.bl */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30769bl implements InterfaceC30762be {
    @Override // com.umeng.analytics.pro.InterfaceC30762be
    /* renamed from: a */
    public String mo125249a(Context context) throws NoSuchMethodException, SecurityException {
        if (context == null) {
            return null;
        }
        boolean zM158193a = OpenIdHelper.m158193a();
        C30776bs.m125280a("getOAID", "isSupported", Boolean.valueOf(zM158193a));
        if (zM158193a) {
            return OpenIdHelper.m158194b(context);
        }
        return null;
    }
}
