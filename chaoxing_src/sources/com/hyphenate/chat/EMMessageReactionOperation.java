package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAMessageReactionOperation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMMessageReactionOperation extends EMBase<EMAMessageReactionOperation> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Operation {
        REMOVE,
        ADD
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Operation getOperation() {
        return ((EMAMessageReactionOperation) this.emaObject).getOperation() == 0 ? Operation.REMOVE : Operation.ADD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getReaction() {
        return ((EMAMessageReactionOperation) this.emaObject).getReaction();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getUserId() {
        return ((EMAMessageReactionOperation) this.emaObject).getUserId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMMessageReactionOperation(EMAMessageReactionOperation eMAMessageReactionOperation) {
        this.emaObject = eMAMessageReactionOperation;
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
