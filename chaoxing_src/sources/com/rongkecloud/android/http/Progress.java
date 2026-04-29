package com.rongkecloud.android.http;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Progress {
    private String requesterId;
    private int type;
    private int value;

    public int getProgress() {
        return this.value;
    }

    public String getRequestId() {
        return this.requesterId;
    }

    public int getRequestType() {
        return this.type;
    }

    public Progress(int i11, String str, int i12) {
        this.type = i11;
        this.requesterId = str;
        this.value = i12;
    }
}
