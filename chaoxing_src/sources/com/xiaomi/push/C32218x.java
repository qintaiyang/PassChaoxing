package com.xiaomi.push;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32218x {

    /* renamed from: a */
    private static int f124257a;

    /* renamed from: a */
    public static final String f124258a;

    /* renamed from: a */
    public static boolean f124259a;

    /* renamed from: a */
    public static boolean m131259a() {
        return f124257a == 2;
    }

    static {
        String str = C31869aa.f121899a ? "ONEBOX" : "@SHIP.TO.2A2FE0D7@";
        f124258a = str;
        f124259a = false;
        f124257a = 1;
        if (str.equalsIgnoreCase("SANDBOX")) {
            f124257a = 2;
        } else if (str.equalsIgnoreCase("ONEBOX")) {
            f124257a = 3;
        } else {
            f124257a = 1;
        }
    }

    /* renamed from: a */
    public static int m131257a() {
        return f124257a;
    }

    /* renamed from: b */
    public static boolean m131260b() {
        return f124257a == 3;
    }

    /* renamed from: a */
    public static void m131258a(int i11) {
        f124257a = i11;
    }
}
