package com.alibaba.sdk.android.httpdns;

import com.umeng.socialize.net.utils.SocializeProtocolConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum Region {
    DEFAULT(""),
    HK("hk"),
    SG("sg"),
    DE(SocializeProtocolConstants.PROTOCOL_KEY_DE),
    US("us");

    private final String region;

    public String getRegion() {
        return this.region;
    }

    Region(String str) {
        this.region = str;
    }
}
