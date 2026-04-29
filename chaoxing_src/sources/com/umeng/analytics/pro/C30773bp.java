package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.vivo.identifier.IdentifierManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.bp */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30773bp implements InterfaceC30762be {
    @Override // com.umeng.analytics.pro.InterfaceC30762be
    /* renamed from: a */
    public String mo125249a(Context context) {
        if (context == null) {
            return null;
        }
        boolean zM158285a = IdentifierManager.m158285a(context);
        C30776bs.m125280a("getOAID", "isSupported", Boolean.valueOf(zM158285a));
        if (zM158285a) {
            return IdentifierManager.m158287b(context);
        }
        return null;
    }
}
