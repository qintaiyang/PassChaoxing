package com.hyphenate.push;

import android.text.TextUtils;
import com.huawei.hms.android.SystemUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum EMPushType {
    FCM("FCM"),
    MIPUSH("MI"),
    HMSPUSH("HUAWEI"),
    MEIZUPUSH("MEIZU"),
    OPPOPUSH("OPPO"),
    VIVOPUSH("VIVO"),
    HONORPUSH(SystemUtils.PRODUCT_HONOR),
    NORMAL("NORMAL");

    private String name;

    public String getName() {
        return this.name;
    }

    EMPushType(String str) {
        this.name = str;
    }

    public static EMPushType getType(String str) {
        if (TextUtils.isEmpty(str)) {
            return NORMAL;
        }
        for (EMPushType eMPushType : values()) {
            if (eMPushType.getName().equals(str)) {
                return eMPushType;
            }
        }
        return NORMAL;
    }
}
