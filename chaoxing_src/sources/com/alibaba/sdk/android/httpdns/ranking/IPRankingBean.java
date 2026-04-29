package com.alibaba.sdk.android.httpdns.ranking;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class IPRankingBean {
    String hostName;
    int port;

    public boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            IPRankingBean iPRankingBean = (IPRankingBean) obj;
            if (this.port == iPRankingBean.port && (str = this.hostName) != null && str.equals(iPRankingBean.hostName)) {
                return true;
            }
        }
        return false;
    }

    public String getHostName() {
        return this.hostName;
    }

    public int getPort() {
        return this.port;
    }

    public int hashCode() {
        String str = this.hostName;
        return (((str == null ? 0 : str.hashCode()) + 217) * 31) + this.port;
    }

    public IPRankingBean(String str, int i11) {
        this.hostName = str;
        this.port = i11;
    }
}
