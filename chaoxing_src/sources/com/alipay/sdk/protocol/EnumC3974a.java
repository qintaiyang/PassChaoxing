package com.alipay.sdk.protocol;

import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.sdk.protocol.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum EnumC3974a {
    None("none"),
    WapPay("js://wappay"),
    Update("js://update"),
    OpenWeb("loc:openweb"),
    SetResult("loc:setResult"),
    Exit("loc:exit");


    /* renamed from: a */
    public String f8000a;

    EnumC3974a(String str) {
        this.f8000a = str;
    }

    /* renamed from: a */
    public static EnumC3974a m8745a(String str) {
        if (TextUtils.isEmpty(str)) {
            return None;
        }
        EnumC3974a enumC3974a = None;
        for (EnumC3974a enumC3974a2 : values()) {
            if (str.startsWith(enumC3974a2.f8000a)) {
                return enumC3974a2;
            }
        }
        return enumC3974a;
    }
}
