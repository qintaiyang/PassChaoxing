package com.tencent.cloud.stream.tts.core.p444ws;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Credential {
    private String appid;
    private String secretId;
    private String secretKey;
    private String token;

    public Credential() {
    }

    public Credential(String appid, String secretId, String secretKey, String token) {
        this.appid = appid;
        this.secretId = secretId;
        this.secretKey = secretKey;
        this.token = token;
    }

    public String getAppid() {
        return this.appid;
    }

    public String getSecretId() {
        return this.secretId;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public String getToken() {
        return this.token;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }

    public void setSecretId(String secretId) {
        this.secretId = secretId;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
