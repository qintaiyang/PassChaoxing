package com.baidu.speech.utils.auth;

import com.umeng.analytics.pro.C30761bd;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
enum KeyEnum {
    CUID("cuid", "deviceId", "wise_cuid"),
    SIGN("sign", "", "appidmd5"),
    ID("id", "id", null),
    APPNAME("app", "", "app_package_name"),
    STA(C30761bd.f117885x, "", ""),
    GETLICENSE_ERRNO("errno", "", ""),
    VERSION("ver", "version", "sdkversion"),
    SERIAL_NUMBER("sn", "serialNumber", "");

    private final String mAlias;
    private final String mFullName;
    private final String mShortName;

    public static String getUniqueName(KeyEnum keyEnum) {
        if (keyEnum == null) {
            return null;
        }
        return keyEnum.name();
    }

    public String getAlias() {
        return this.mAlias;
    }

    public String getFullName() {
        return this.mFullName;
    }

    public String getShortName() {
        return this.mShortName;
    }

    KeyEnum(String str, String str2, String str3) {
        this.mShortName = str;
        this.mFullName = str2;
        this.mAlias = str3;
    }
}
