package com.hyphenate.chat;

import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.adapter.EMAConversation;
import com.hyphenate.chat.adapter.EMAFetchMessageOption;
import com.hyphenate.util.EMLog;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMFetchMessageOption extends EMBase<EMAFetchMessageOption> {
    /* JADX WARN: Multi-variable type inference failed */
    public void setDirection(EMConversation.EMSearchDirection eMSearchDirection) {
        ((EMAFetchMessageOption) this.emaObject).setDirection(eMSearchDirection == EMConversation.EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEndTime(long j11) {
        ((EMAFetchMessageOption) this.emaObject).setEndTime(j11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setFrom(String str) {
        ((EMAFetchMessageOption) this.emaObject).setFrom(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIsSave(boolean z11) {
        ((EMAFetchMessageOption) this.emaObject).setSave(z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMsgTypes(List<EMMessage.Type> list) {
        if (list != null) {
            for (EMMessage.Type type : list) {
                if (!(type instanceof EMMessage.Type)) {
                    EMLog.m113211e(getClass().getSimpleName(), "setMsgTypes-->Invalid argument type:" + type.getClass().getName());
                    throw new IllegalArgumentException("Invalid argument type: " + type.getClass().getName());
                }
            }
            ((EMAFetchMessageOption) this.emaObject).setMsgTypes(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStartTime(long j11) {
        ((EMAFetchMessageOption) this.emaObject).setStartTime(j11);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.EMAFetchMessageOption] */
    public EMFetchMessageOption() {
        this.emaObject = new EMAFetchMessageOption();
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
