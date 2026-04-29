package cn.fly.commons;

import cn.fly.tools.proguard.EverythingKeeper;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public enum InternationalDomain implements EverythingKeeper {
    JP("jp", "Japan"),
    US(C3397x.m6972b("002(cfeh"), "United States of America"),
    DEFAULT(null, null);

    private String domain;
    private String region;

    public static InternationalDomain domainOf(String str) {
        if (str == null) {
            return DEFAULT;
        }
        for (InternationalDomain internationalDomain : values()) {
            if (str.equalsIgnoreCase(internationalDomain.domain)) {
                return internationalDomain;
            }
        }
        return DEFAULT;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getRegion() {
        return this.region;
    }

    InternationalDomain(String str, String str2) {
        this.domain = str;
        this.region = str2;
    }
}
