package io.agora.rtm;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class RtmImageMessage extends RtmMessage {
    public abstract String getFileName();

    public abstract int getHeight();

    public abstract String getMediaId();

    public abstract long getSize();

    public abstract byte[] getThumbnail();

    public abstract int getThumbnailHeight();

    public abstract int getThumbnailWidth();

    public abstract int getWidth();

    public abstract void setFileName(String str);

    public abstract void setHeight(int i11);

    public abstract void setThumbnail(byte[] bArr);

    public abstract void setThumbnailHeight(int i11);

    public abstract void setThumbnailWidth(int i11);

    public abstract void setWidth(int i11);
}
