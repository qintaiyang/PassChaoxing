package com.tencent.cloud.stream.tts.core.p444ws;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ConnectionProfile {
    private String host;
    private String sign;
    private String token;
    private String url;

    public String getHost() {
        return this.host;
    }

    public String getSign() {
        return this.sign;
    }

    public String getToken() {
        return this.token;
    }

    public String getUrl() {
        return this.url;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public ConnectionProfile(String sign, String url, String host, String token) {
        this.sign = sign;
        this.url = url;
        this.host = host;
        this.token = token;
    }
}
