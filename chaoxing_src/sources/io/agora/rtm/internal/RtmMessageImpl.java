package io.agora.rtm.internal;

import io.agora.rtm.RtmMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class RtmMessageImpl extends RtmMessage {
    private boolean isOfflineMessage;
    private int msgType;
    private byte[] rawData;
    private long serverReceivedTs;
    private String text;

    public RtmMessageImpl(String str) {
        this.rawData = new byte[0];
        this.serverReceivedTs = 0L;
        this.isOfflineMessage = false;
        this.text = str;
        this.msgType = 1;
    }

    @Override // io.agora.rtm.RtmMessage
    public void setRawMessage(byte[] bArr) {
        this.rawData = bArr;
        this.msgType = 2;
    }

    @Override // io.agora.rtm.RtmMessage
    public int getMessageType() {
        return this.msgType;
    }

    @Override // io.agora.rtm.RtmMessage
    public byte[] getRawMessage() {
        return this.rawData;
    }

    @Override // io.agora.rtm.RtmMessage
    public long getServerReceivedTs() {
        return this.serverReceivedTs;
    }

    @Override // io.agora.rtm.RtmMessage
    public String getText() {
        return this.text;
    }

    @Override // io.agora.rtm.RtmMessage
    public boolean isOfflineMessage() {
        return this.isOfflineMessage;
    }

    @Override // io.agora.rtm.RtmMessage
    public void setText(String str) {
        this.text = str;
    }

    @Override // io.agora.rtm.RtmMessage
    public void setRawMessage(byte[] bArr, String str) {
        setRawMessage(bArr);
        this.text = str;
    }

    public RtmMessageImpl(String str, long j11, boolean z11) {
        this.rawData = new byte[0];
        this.text = str;
        this.msgType = 1;
        this.serverReceivedTs = j11;
        this.isOfflineMessage = z11;
    }

    public RtmMessageImpl(byte[] bArr) {
        this.text = "";
        this.serverReceivedTs = 0L;
        this.isOfflineMessage = false;
        this.rawData = bArr;
        this.msgType = 2;
    }

    public RtmMessageImpl(byte[] bArr, String str) {
        this.serverReceivedTs = 0L;
        this.isOfflineMessage = false;
        this.rawData = bArr;
        this.text = str;
        this.msgType = 2;
    }

    public RtmMessageImpl(byte[] bArr, long j11, boolean z11) {
        this.text = "";
        this.rawData = bArr;
        this.msgType = 2;
        this.serverReceivedTs = j11;
        this.isOfflineMessage = z11;
    }

    public RtmMessageImpl(byte[] bArr, String str, long j11, boolean z11) {
        this.rawData = bArr;
        this.text = str;
        this.msgType = 2;
        this.serverReceivedTs = j11;
        this.isOfflineMessage = z11;
    }
}
