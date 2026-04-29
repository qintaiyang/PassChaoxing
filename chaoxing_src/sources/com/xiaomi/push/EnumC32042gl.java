package com.xiaomi.push;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gl */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum EnumC32042gl {
    MISC_CONFIG(1),
    PLUGIN_CONFIG(2);


    /* renamed from: a */
    private final int f123107a;

    /* renamed from: a */
    public int m129897a() {
        return this.f123107a;
    }

    /* renamed from: a */
    public static EnumC32042gl m129896a(int i11) {
        if (i11 == 1) {
            return MISC_CONFIG;
        }
        if (i11 != 2) {
            return null;
        }
        return PLUGIN_CONFIG;
    }

    EnumC32042gl(int i11) {
        this.f123107a = i11;
    }
}
