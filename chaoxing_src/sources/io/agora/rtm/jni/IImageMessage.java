package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IImageMessage extends IMessage {
    private transient long swigCPtr;

    @Override // io.agora.rtm.jni.IMessage
    public synchronized void delete() {
        try {
            long j11 = this.swigCPtr;
            if (j11 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    AgoraRtmServiceJNI.delete_IImageMessage(j11);
                }
                this.swigCPtr = 0L;
            }
            super.delete();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static long getCPtr(IImageMessage iImageMessage) {
        if (iImageMessage == null) {
            return 0L;
        }
        return iImageMessage.swigCPtr;
    }

    public String getFileName() {
        return AgoraRtmServiceJNI.IImageMessage_getFileName(this.swigCPtr, this);
    }

    public int getHeight() {
        return AgoraRtmServiceJNI.IImageMessage_getHeight(this.swigCPtr, this);
    }

    public String getMediaId() {
        return AgoraRtmServiceJNI.IImageMessage_getMediaId(this.swigCPtr, this);
    }

    public long getSize() {
        return AgoraRtmServiceJNI.IImageMessage_getSize(this.swigCPtr, this);
    }

    public byte[] getThumbnailData() {
        return AgoraRtmServiceJNI.IImageMessage_getThumbnailData(this.swigCPtr, this);
    }

    public int getThumbnailHeight() {
        return AgoraRtmServiceJNI.IImageMessage_getThumbnailHeight(this.swigCPtr, this);
    }

    public long getThumbnailLength() {
        return AgoraRtmServiceJNI.IImageMessage_getThumbnailLength(this.swigCPtr, this);
    }

    public int getThumbnailWidth() {
        return AgoraRtmServiceJNI.IImageMessage_getThumbnailWidth(this.swigCPtr, this);
    }

    public int getWidth() {
        return AgoraRtmServiceJNI.IImageMessage_getWidth(this.swigCPtr, this);
    }

    public void setFileName(String str) {
        AgoraRtmServiceJNI.IImageMessage_setFileName(this.swigCPtr, this, str);
    }

    public void setHeight(int i11) {
        AgoraRtmServiceJNI.IImageMessage_setHeight(this.swigCPtr, this, i11);
    }

    public void setSize(long j11) {
        AgoraRtmServiceJNI.IImageMessage_setSize(this.swigCPtr, this, j11);
    }

    public void setThumbnail(byte[] bArr, long j11) {
        AgoraRtmServiceJNI.IImageMessage_setThumbnail(this.swigCPtr, this, bArr, j11);
    }

    public void setThumbnailHeight(int i11) {
        AgoraRtmServiceJNI.IImageMessage_setThumbnailHeight(this.swigCPtr, this, i11);
    }

    public void setThumbnailWidth(int i11) {
        AgoraRtmServiceJNI.IImageMessage_setThumbnailWidth(this.swigCPtr, this, i11);
    }

    public void setWidth(int i11) {
        AgoraRtmServiceJNI.IImageMessage_setWidth(this.swigCPtr, this, i11);
    }

    public IImageMessage(long j11, boolean z11) {
        super(j11, z11);
        this.swigCPtr = j11;
    }

    public void finalize() {
        delete();
    }
}
