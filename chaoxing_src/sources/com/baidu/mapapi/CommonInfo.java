package com.baidu.mapapi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CommonInfo {

    /* renamed from: a */
    private String f12302a;

    /* renamed from: b */
    private String f12303b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder {

        /* renamed from: a */
        private String f12304a = "";

        /* renamed from: b */
        private String f12305b = "";

        public Builder androidId(String str) {
            this.f12305b = str;
            return this;
        }

        public CommonInfo build() {
            return new CommonInfo(this.f12305b, this.f12304a);
        }

        public Builder oaid(String str) {
            this.f12304a = str;
            return this;
        }
    }

    private CommonInfo(String str, String str2) {
        this.f12303b = str;
        this.f12302a = str2;
    }

    public String getAndroidID() {
        return this.f12303b;
    }

    public String getOAID() {
        return this.f12302a;
    }
}
