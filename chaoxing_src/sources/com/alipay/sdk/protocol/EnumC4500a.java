package com.alipay.sdk.protocol;

import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.sdk.protocol.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum EnumC4500a {
    None("none"),
    WapPay("js://wappay"),
    Update("js://update"),
    OpenWeb("loc:openweb"),
    SetResult("loc:setResult"),
    Exit("loc:exit");


    /* renamed from: a */
    public String f9727a;

    EnumC4500a(String str) {
        this.f9727a = str;
    }

    /* renamed from: a */
    public static EnumC4500a m12027a(String str) {
        if (TextUtils.isEmpty(str)) {
            return None;
        }
        EnumC4500a enumC4500a = None;
        for (EnumC4500a enumC4500a2 : values()) {
            if (str.startsWith(enumC4500a2.f9727a)) {
                return enumC4500a2;
            }
        }
        return enumC4500a;
    }
}
