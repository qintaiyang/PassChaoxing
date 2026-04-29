package com.ksy.statlibrary.log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LogBean {
    private final String mLogContent;
    private final int mLogId;

    public String getContent() {
        return this.mLogContent;
    }

    public int getId() {
        return this.mLogId;
    }

    public LogBean(int i11, String str) {
        this.mLogId = i11;
        this.mLogContent = str;
    }
}
