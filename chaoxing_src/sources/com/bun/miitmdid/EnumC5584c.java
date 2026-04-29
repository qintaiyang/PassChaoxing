package com.bun.miitmdid;

import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import org.android.agoo.xiaomi.MiPushRegistar;

/* renamed from: com.bun.miitmdid.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum EnumC5584c {
    UNSUPPORT(-1, "unsupport"),
    HUAWEI(0, "HUAWEI"),
    XIAOMI(1, MiPushRegistar.XIAOMI),
    VIVO(2, "vivo"),
    OPPO(3, "oppo"),
    MOTO(4, AndroidReferenceMatchers.MOTOROLA),
    LENOVO(5, "lenovo"),
    ASUS(6, "asus"),
    SAMSUNG(7, AndroidReferenceMatchers.SAMSUNG),
    MEIZU(8, "meizu"),
    NUBIA(10, "nubia"),
    ZTE(11, "ZTE"),
    ONEPLUS(12, AndroidReferenceMatchers.ONE_PLUS),
    BLACKSHARK(13, MiPushRegistar.BLACKSHARK),
    FREEMEOS(30, "freemeos"),
    PRIZE(32, "prize"),
    REALME(33, "realme"),
    HONOR(34, "honor"),
    COOLPAD(35, "coolpad"),
    EEBBK(36, "EEBBK"),
    CHUANGLIAN(37, "ChuangLian"),
    CHINATELECOM(38, "ChinaTelecom"),
    OS360(39, "360UI"),
    XIAODU(40, "Xiaodu"),
    TENCENT(41, "Tencent");


    /* renamed from: A */
    public int f16586A;

    /* renamed from: B */
    public String f16587B;

    /* renamed from: a */
    public static native EnumC5584c m18390a(String str);

    public static native EnumC5584c valueOf(String str);

    public static native EnumC5584c[] values();

    EnumC5584c(int i11, String str) {
        this.f16586A = i11;
        this.f16587B = str;
    }
}
