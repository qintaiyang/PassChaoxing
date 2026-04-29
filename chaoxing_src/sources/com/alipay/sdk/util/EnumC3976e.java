package com.alipay.sdk.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.sdk.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum EnumC3976e {
    WIFI(0, "WIFI"),
    NETWORK_TYPE_1(1, "unicom2G"),
    NETWORK_TYPE_2(2, "mobile2G"),
    NETWORK_TYPE_4(4, "telecom2G"),
    NETWORK_TYPE_5(5, "telecom3G"),
    NETWORK_TYPE_6(6, "telecom3G"),
    NETWORK_TYPE_12(12, "telecom3G"),
    NETWORK_TYPE_8(8, "unicom3G"),
    NETWORK_TYPE_3(3, "unicom3G"),
    NETWORK_TYPE_13(13, "LTE"),
    NETWORK_TYPE_11(11, "IDEN"),
    NETWORK_TYPE_9(9, "HSUPA"),
    NETWORK_TYPE_10(10, "HSPA"),
    NETWORK_TYPE_15(15, "HSPAP"),
    NETWORK_TYPE_20(20, "5G"),
    NONE(-1, "none");


    /* renamed from: a */
    public int f8019a;

    /* renamed from: b */
    public String f8020b;

    /* renamed from: a */
    public final int m8747a() {
        return this.f8019a;
    }

    /* renamed from: a */
    public static EnumC3976e m8746a(int i9) {
        for (EnumC3976e enumC3976e : values()) {
            if (enumC3976e.m8747a() == i9) {
                return enumC3976e;
            }
        }
        return NONE;
    }

    /* renamed from: b */
    public final String m8748b() {
        return this.f8020b;
    }

    EnumC3976e(int i9, String str) {
        this.f8019a = i9;
        this.f8020b = str;
    }
}
