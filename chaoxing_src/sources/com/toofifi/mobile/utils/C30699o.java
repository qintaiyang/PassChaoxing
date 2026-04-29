package com.toofifi.mobile.utils;

import java.util.Comparator;
import t20.C40134e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.utils.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30699o implements Comparator<C40134e> {
    public C30699o() {
    }

    public /* synthetic */ C30699o(RunnableC30696l runnableC30696l) {
        this();
    }

    @Override // java.util.Comparator
    public int compare(C40134e c40134e, C40134e c40134e2) {
        long j11 = c40134e.f146271d;
        long j12 = c40134e2.f146271d;
        if (j11 > j12) {
            return -1;
        }
        return j11 < j12 ? 1 : 0;
    }
}
