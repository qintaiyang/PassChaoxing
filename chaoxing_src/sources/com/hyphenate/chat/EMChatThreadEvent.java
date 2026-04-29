package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAThreadInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMChatThreadEvent extends EMBase<EMAThreadInfo> {
    private EMChatThread chatThread;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TYPE {
        UNKNOWN,
        CREATE,
        UPDATE,
        DELETE,
        UPDATE_MSG
    }

    public EMChatThread getChatThread() {
        return this.chatThread;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getFrom() {
        return ((EMAThreadInfo) this.emaObject).getFrom();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TYPE getType() {
        return ((EMAThreadInfo) this.emaObject).getType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMChatThreadEvent(EMAThreadInfo eMAThreadInfo) {
        this.emaObject = eMAThreadInfo;
        this.chatThread = new EMChatThread(eMAThreadInfo);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }
}
