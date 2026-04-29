package com.alipay.sdk.app;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class EnvUtils {

    /* renamed from: a */
    public static EnvEnum f9651a = EnvEnum.ONLINE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EnvEnum {
        ONLINE,
        SANDBOX
    }

    /* renamed from: a */
    public static EnvEnum m11983a() {
        return f9651a;
    }

    /* renamed from: b */
    public static boolean m11984b() {
        return f9651a == EnvEnum.SANDBOX;
    }

    /* renamed from: c */
    public static void m11985c(EnvEnum envEnum) {
        f9651a = envEnum;
    }
}
