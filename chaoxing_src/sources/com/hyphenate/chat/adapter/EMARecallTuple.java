package com.hyphenate.chat.adapter;

import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.adapter.message.EMAMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMARecallTuple {
    private String conversationId;
    private String ext;
    private String recallBy;
    private EMAMessage recallMessage;
    private String recallMessageId;

    public String getConversationId() {
        return this.conversationId;
    }

    public String getRecallBy() {
        return this.recallBy;
    }

    public String getRecallExt() {
        return this.ext;
    }

    public EMMessage getRecallMessage() {
        if (this.recallMessage == null) {
            return null;
        }
        return new EMMessage(this.recallMessage);
    }

    public String getRecallMessageId() {
        return this.recallMessageId;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setRecallBy(String str) {
        this.recallBy = str;
    }

    public void setRecallExt(String str) {
        this.ext = str;
    }

    public void setRecallMessage(EMAMessage eMAMessage) {
        this.recallMessage = eMAMessage;
    }

    public void setRecallMessageId(String str) {
        this.recallMessageId = str;
    }

    public EMARecallTuple(String str, String str2, String str3, EMAMessage eMAMessage, String str4) {
        this.recallBy = str;
        this.recallMessageId = str2;
        this.ext = str3;
        this.recallMessage = eMAMessage;
        this.conversationId = str4;
    }
}
