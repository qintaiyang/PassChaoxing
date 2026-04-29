package com.xiaomi.push;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.am */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31881am {

    /* renamed from: a */
    static int f121962a;

    /* renamed from: a */
    public static InterfaceC31877ai m128635a(Context context) {
        if (C32097j.m130561a()) {
            f121962a = 1;
            return new C31880al(context);
        }
        if (C31876ah.m128614a(context)) {
            f121962a = 2;
            return new C31876ah(context);
        }
        if (C31883ao.m128652a(context)) {
            f121962a = 4;
            return new C31883ao(context);
        }
        if (C31885aq.m128657a(context)) {
            f121962a = 5;
            return new C31885aq(context);
        }
        if (C31879ak.m128632a(context)) {
            f121962a = 3;
            return new C31878aj(context);
        }
        f121962a = 0;
        return new C31884ap();
    }
}
