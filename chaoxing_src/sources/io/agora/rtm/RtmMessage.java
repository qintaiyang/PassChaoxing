package io.agora.rtm;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class RtmMessage {
    public abstract int getMessageType();

    public abstract byte[] getRawMessage();

    public abstract long getServerReceivedTs();

    public abstract String getText();

    public abstract boolean isOfflineMessage();

    public abstract void setRawMessage(byte[] bArr);

    public abstract void setRawMessage(byte[] bArr, String str);

    public abstract void setText(String str);
}
