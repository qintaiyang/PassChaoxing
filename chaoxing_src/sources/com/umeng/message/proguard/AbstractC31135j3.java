package com.umeng.message.proguard;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.j3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31135j3 {
    /* renamed from: a */
    public static int m126757a(EnumC31232s1 enumC31232s1) {
        if (enumC31232s1 == null) {
            return -1;
        }
        int iOrdinal = enumC31232s1.ordinal();
        if (iOrdinal == 0) {
            return 2;
        }
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? -1 : 5;
        }
        return 4;
    }

    /* renamed from: a */
    public static EnumC31232s1 m126758a(C31119h9 c31119h9) {
        int iOptInt = c31119h9.f119945b.optInt("type", -1);
        if (iOptInt == 2) {
            return EnumC31232s1.f120226a;
        }
        if (iOptInt == 4) {
            return EnumC31232s1.f120227b;
        }
        if (iOptInt != 5) {
            return null;
        }
        return EnumC31232s1.f120228c;
    }
}
