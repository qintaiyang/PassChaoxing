package com.networkbench.agent.impl.instrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSLocation {
    private final String countryCode;
    private final String region;

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getRegion() {
        return this.region;
    }

    public NBSLocation(String str, String str2) {
        if (str != null && str2 != null) {
            this.countryCode = str;
            this.region = str2;
            return;
        }
        throw new IllegalArgumentException("Country code and region must not be null.");
    }
}
