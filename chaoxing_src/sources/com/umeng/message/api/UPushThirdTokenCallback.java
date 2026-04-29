package com.umeng.message.api;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface UPushThirdTokenCallback {
    public static final String TYPE_FCM = "fcm";
    public static final String TYPE_HONOR = "honor";
    public static final String TYPE_HUAWEI = "huawei";
    public static final String TYPE_MEIZU = "meizu";
    public static final String TYPE_NIO = "nio";
    public static final String TYPE_OPPO = "oppo";
    public static final String TYPE_VIVO = "vivo";
    public static final String TYPE_XIAOMI = "xiaomi";

    void onToken(String str, String str2);
}
