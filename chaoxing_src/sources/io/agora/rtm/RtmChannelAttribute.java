package io.agora.rtm;

import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RtmChannelAttribute {
    private String key;
    private long updateTs;
    private String userId;
    private String value;

    public RtmChannelAttribute() {
    }

    public RtmChannelAttribute(String str, String str2) {
        this.key = str;
        this.value = str2;
    }

    public String getKey() {
        return this.key;
    }

    public long getLastUpdateTs() {
        return this.updateTs;
    }

    public String getLastUpdateUserId() {
        return this.userId;
    }

    public String getValue() {
        return this.value;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "rtmChannelAttribute {key: " + this.key + ", value: " + this.value + ", LastUpdateUserId: " + this.userId + ", LastUpdateTs: " + this.updateTs + C37850f.f139769d;
    }

    public RtmChannelAttribute(String str, String str2, String str3, long j11) {
        this.key = str;
        this.value = str2;
        this.userId = str3;
        this.updateTs = j11;
    }
}
