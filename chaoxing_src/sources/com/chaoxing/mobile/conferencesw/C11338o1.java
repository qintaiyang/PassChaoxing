package com.chaoxing.mobile.conferencesw;

import io.agora.rtm.RtmMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11338o1 extends RtmMessage {

    /* renamed from: a */
    public String f38478a;

    @Override // io.agora.rtm.RtmMessage
    public int getMessageType() {
        return 1;
    }

    @Override // io.agora.rtm.RtmMessage
    public byte[] getRawMessage() {
        return new byte[0];
    }

    @Override // io.agora.rtm.RtmMessage
    public boolean isOfflineMessage() {
        return false;
    }

    @Override // io.agora.rtm.RtmMessage
    public void setRawMessage(byte[] bytes) {
    }

    @Override // io.agora.rtm.RtmMessage
    public long getServerReceivedTs() {
        return 0L;
    }

    @Override // io.agora.rtm.RtmMessage
    public String getText() {
        return this.f38478a;
    }

    @Override // io.agora.rtm.RtmMessage
    public void setRawMessage(byte[] bytes, String s11) {
    }

    @Override // io.agora.rtm.RtmMessage
    public void setText(String s11) {
        this.f38478a = s11;
    }
}
