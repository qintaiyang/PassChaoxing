package com.hyphenate.chat;

import com.hyphenate.chat.adapter.message.EMAMessagePinInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMMessagePinInfo extends EMBase<EMAMessagePinInfo> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PinOperation {
        PIN,
        UNPIN
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.message.EMAMessagePinInfo] */
    public EMMessagePinInfo() {
        this.emaObject = new EMAMessagePinInfo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String operatorId() {
        T t11 = this.emaObject;
        if (t11 != 0) {
            return ((EMAMessagePinInfo) t11).pinnedBy();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long pinTime() {
        T t11 = this.emaObject;
        if (t11 != 0) {
            return ((EMAMessagePinInfo) t11).pinnedAt();
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMMessagePinInfo(EMAMessagePinInfo eMAMessagePinInfo) {
        this.emaObject = eMAMessagePinInfo;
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
