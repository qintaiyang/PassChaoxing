package com.iflytek.cloud;

import com.iflytek.cloud.msc.util.log.DebugLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TranscripterResult {
    protected String mResult;

    public String getResultString() {
        return this.mResult;
    }

    public TranscripterResult(String str) {
        this.mResult = null;
        try {
            this.mResult = new String(str);
        } catch (Exception e11) {
            DebugLog.LogE("TranscripterResult exception:");
            DebugLog.LogE(e11);
        }
    }
}
