package com.xiaomi.push;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gm */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum EnumC32043gm {
    INT(1),
    LONG(2),
    STRING(3),
    BOOLEAN(4);


    /* renamed from: a */
    private final int f123113a;

    /* renamed from: a */
    public static EnumC32043gm m129898a(int i11) {
        if (i11 == 1) {
            return INT;
        }
        if (i11 == 2) {
            return LONG;
        }
        if (i11 == 3) {
            return STRING;
        }
        if (i11 != 4) {
            return null;
        }
        return BOOLEAN;
    }

    EnumC32043gm(int i11) {
        this.f123113a = i11;
    }
}
