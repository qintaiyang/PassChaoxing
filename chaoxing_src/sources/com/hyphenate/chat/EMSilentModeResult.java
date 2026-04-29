package com.hyphenate.chat;

import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMPushManager;
import com.hyphenate.chat.adapter.EMASilentModeItem;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMSilentModeResult extends EMBase<EMASilentModeItem> {
    /* JADX WARN: Multi-variable type inference failed */
    public String getConversationId() {
        return ((EMASilentModeItem) this.emaObject).getConversationId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long getExpireTimestamp() {
        return ((EMASilentModeItem) this.emaObject).getExpireTimestamp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMPushManager.EMPushRemindType getRemindType() {
        return ((EMASilentModeItem) this.emaObject).getRemindType() != 0 ? EMPushManager.EMPushRemindType.values()[((EMASilentModeItem) this.emaObject).getRemindType() - 1] : EMPushManager.EMPushRemindType.ALL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMSilentModeTime getSilentModeEndTime() {
        return new EMSilentModeTime(((EMASilentModeItem) this.emaObject).getSilentModeEndTime());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMSilentModeTime getSilentModeStartTime() {
        return new EMSilentModeTime(((EMASilentModeItem) this.emaObject).getSilentModeStartTime());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isConversationRemindTypeEnabled() {
        return ((EMASilentModeItem) this.emaObject).getRemindType() != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMSilentModeResult(EMASilentModeItem eMASilentModeItem) {
        this.emaObject = eMASilentModeItem;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMConversation.EMConversationType getConversationType() {
        return EMConversation.EMConversationType.values()[((EMASilentModeItem) this.emaObject).getConversationType()];
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }
}
