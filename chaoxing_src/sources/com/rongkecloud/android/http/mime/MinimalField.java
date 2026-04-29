package com.rongkecloud.android.http.mime;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MinimalField {
    private final String name;
    private final String value;

    public String getBody() {
        return this.value;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return this.name + ": " + this.value;
    }

    public MinimalField(String str, String str2) {
        this.name = str;
        this.value = str2;
    }
}
