package com.umeng.message.proguard;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.g3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31102g3 {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC31101g2 m126731a(C31093f5 c31093f5, C31068d2 c31068d2) {
        AbstractC31101g2 c31152k9;
        AbstractC31101g2 abstractC31101g2;
        int iOrdinal = c31093f5.f119899b.ordinal();
        if (iOrdinal == 0) {
            c31152k9 = new C31152k9(c31093f5);
        } else if (iOrdinal == 1) {
            c31152k9 = new C31207p9(c31093f5);
        } else {
            if (iOrdinal != 2) {
                abstractC31101g2 = null;
                if (abstractC31101g2 != null) {
                    abstractC31101g2.f119916c = c31068d2;
                }
                return abstractC31101g2;
            }
            c31152k9 = new C31187o0(c31093f5);
        }
        abstractC31101g2 = c31152k9;
        if (abstractC31101g2 != null) {
        }
        return abstractC31101g2;
    }
}
