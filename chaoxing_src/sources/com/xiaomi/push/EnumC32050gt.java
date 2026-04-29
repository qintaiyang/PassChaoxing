package com.xiaomi.push;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gt */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum EnumC32050gt {
    RegIdExpired(0),
    PackageUnregistered(1),
    Init(2);


    /* renamed from: a */
    private final int f123279a;

    /* renamed from: a */
    public int m130014a() {
        return this.f123279a;
    }

    /* renamed from: a */
    public static EnumC32050gt m130013a(int i11) {
        if (i11 == 0) {
            return RegIdExpired;
        }
        if (i11 == 1) {
            return PackageUnregistered;
        }
        if (i11 != 2) {
            return null;
        }
        return Init;
    }

    EnumC32050gt(int i11) {
        this.f123279a = i11;
    }
}
