package com.ksyun.media.player.https;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KsyHttpResponse {
    StringBuilder data;
    private int responseCode = -1;

    public void restResponse() {
        this.responseCode = 0;
        this.data.setLength(0);
    }

    public void appendData(String str) {
        this.data.append(str);
    }

    public String getData() {
        return this.data.toString();
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public void setResponseCode(int i11) {
        this.responseCode = i11;
    }

    public KsyHttpResponse() {
        this.data = null;
        this.data = new StringBuilder();
    }
}
