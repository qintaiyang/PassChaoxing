package com.hyphenate.chat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMRecallMessageInfo {
    protected String conversationId;
    protected String ext;
    protected String recallBy;
    protected EMMessage recallMessage;
    protected String recallMessageId;

    public String getConversationId() {
        return this.conversationId;
    }

    public String getExt() {
        return this.ext;
    }

    public String getRecallBy() {
        return this.recallBy;
    }

    public EMMessage getRecallMessage() {
        return this.recallMessage;
    }

    public String getRecallMessageId() {
        return this.recallMessageId;
    }

    public EMRecallMessageInfo(String str, String str2, EMMessage eMMessage, String str3, String str4) {
        this.recallBy = str;
        this.recallMessageId = str2;
        this.recallMessage = eMMessage;
        this.ext = str3;
        this.conversationId = str4;
    }
}
