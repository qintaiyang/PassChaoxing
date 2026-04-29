package com.baidu.platform.comapi.longlink;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BNLongLink {

    /* renamed from: a */
    private static BNLongLinkInitCallBack f14733a;

    public static void initLongLink() {
        BNLongLinkInitCallBack bNLongLinkInitCallBack = f14733a;
        if (bNLongLinkInitCallBack != null) {
            bNLongLinkInitCallBack.onLongLinkInit();
        }
    }

    public static void registerLongLinkInitCallBack(BNLongLinkInitCallBack bNLongLinkInitCallBack) {
        f14733a = bNLongLinkInitCallBack;
    }

    public static void unRegisterLongLinkInitCallBack(BNLongLinkInitCallBack bNLongLinkInitCallBack) {
        f14733a = bNLongLinkInitCallBack;
    }
}
