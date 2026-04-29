package com.ksyun.media.streamer.util.https;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KsyHttpResponse {

    /* renamed from: a */
    StringBuilder f108260a;

    /* renamed from: b */
    private int f108261b = -1;

    public void restResponse() {
        this.f108261b = 0;
        this.f108260a.setLength(0);
    }

    public void appendData(String str) {
        this.f108260a.append(str);
    }

    public String getData() {
        return this.f108260a.toString();
    }

    public int getResponseCode() {
        return this.f108261b;
    }

    public void setResponseCode(int i11) {
        this.f108261b = i11;
    }

    public KsyHttpResponse() {
        this.f108260a = null;
        this.f108260a = new StringBuilder();
    }
}
