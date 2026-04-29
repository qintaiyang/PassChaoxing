package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAMessageReaction;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMMessageReaction extends EMBase<EMAMessageReaction> {
    /* JADX WARN: Multi-variable type inference failed */
    public String getReaction() {
        return ((EMAMessageReaction) this.emaObject).reaction();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getUserCount() {
        return ((EMAMessageReaction) this.emaObject).count();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<String> getUserList() {
        return ((EMAMessageReaction) this.emaObject).userList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isAddedBySelf() {
        return ((EMAMessageReaction) this.emaObject).state();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMMessageReaction(EMAMessageReaction eMAMessageReaction) {
        this.emaObject = eMAMessageReaction;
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
