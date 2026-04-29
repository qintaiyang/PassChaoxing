package com.vivo.push;

import com.vivo.push.listener.IPushQueryActionListener;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31788g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31615a {
    public void deleteRegid(IPushActionListener iPushActionListener, String str, String str2) {
        C31723a.m127910a().m127918h().mo127849a(iPushActionListener, str, str2);
    }

    public void getRegId(IPushQueryActionListener iPushQueryActionListener) {
        C31788g.m128092a().execute(new RunnableC31619b(this, iPushQueryActionListener));
    }

    public void querySubscribeState(IPushActionListener iPushActionListener) {
        C31788g.m128092a().execute(new RunnableC31646c(this, iPushActionListener));
    }
}
