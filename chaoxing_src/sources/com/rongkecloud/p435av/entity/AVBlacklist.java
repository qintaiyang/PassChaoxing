package com.rongkecloud.p435av.entity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class AVBlacklist {
    public long addTime;
    public String number;

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Blacklist[");
        stringBuffer.append("number=");
        stringBuffer.append(this.number);
        stringBuffer.append(", addTime=");
        stringBuffer.append(this.addTime);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
