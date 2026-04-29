package com.hyphenate.chat;

import androidx.annotation.NonNull;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.adapter.EMAConversationFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMConversationFilter extends EMBase<EMAConversationFilter> {
    /* JADX WARN: Multi-variable type inference failed */
    public int getPageSize() {
        return ((EMAConversationFilter) this.emaObject).getPageSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMarkType(EMConversation.EMMarkType eMMarkType) {
        ((EMAConversationFilter) this.emaObject).setMarkType(eMMarkType.ordinal());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPageSize(int i11) {
        ((EMAConversationFilter) this.emaObject).setPageSize(i11);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.EMAConversationFilter] */
    public EMConversationFilter(@NonNull EMConversation.EMMarkType eMMarkType, int i11) {
        this.emaObject = new EMAConversationFilter();
        setMarkType(eMMarkType);
        setPageSize(i11);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMConversation.EMMarkType getMarkType() {
        return EMConversation.EMMarkType.values()[((EMAConversationFilter) this.emaObject).getMarkType()];
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }
}
