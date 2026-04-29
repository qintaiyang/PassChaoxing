package com.hihonor.push.sdk;

import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.common.data.UpMsgType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27139a0 {
    /* renamed from: a */
    public Void m109258a(boolean z11) throws ApiException {
        try {
            C27159g1 c27159g1 = new C27159g1(z11 ? UpMsgType.TURN_ON_PUSH : UpMsgType.TURN_OFF_PUSH, null);
            c27159g1.f102263e = C27141b.m109265a();
            C27141b.m109269a(C27197z.f102340c.m109309a(c27159g1));
            return null;
        } catch (Exception e11) {
            throw C27141b.m109268a(e11);
        }
    }
}
