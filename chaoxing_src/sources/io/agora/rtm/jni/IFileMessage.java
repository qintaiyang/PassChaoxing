package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IFileMessage extends IMessage {
    private transient long swigCPtr;

    @Override // io.agora.rtm.jni.IMessage
    public synchronized void delete() {
        try {
            long j11 = this.swigCPtr;
            if (j11 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    AgoraRtmServiceJNI.delete_IFileMessage(j11);
                }
                this.swigCPtr = 0L;
            }
            super.delete();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static long getCPtr(IFileMessage iFileMessage) {
        if (iFileMessage == null) {
            return 0L;
        }
        return iFileMessage.swigCPtr;
    }

    public String getFileName() {
        return AgoraRtmServiceJNI.IFileMessage_getFileName(this.swigCPtr, this);
    }

    public String getMediaId() {
        return AgoraRtmServiceJNI.IFileMessage_getMediaId(this.swigCPtr, this);
    }

    public long getSize() {
        return AgoraRtmServiceJNI.IFileMessage_getSize(this.swigCPtr, this);
    }

    public byte[] getThumbnailData() {
        return AgoraRtmServiceJNI.IFileMessage_getThumbnailData(this.swigCPtr, this);
    }

    public long getThumbnailLength() {
        return AgoraRtmServiceJNI.IFileMessage_getThumbnailLength(this.swigCPtr, this);
    }

    public void setFileName(String str) {
        AgoraRtmServiceJNI.IFileMessage_setFileName(this.swigCPtr, this, str);
    }

    public void setThumbnail(byte[] bArr, int i11) {
        AgoraRtmServiceJNI.IFileMessage_setThumbnail(this.swigCPtr, this, bArr, i11);
    }

    public IFileMessage(long j11, boolean z11) {
        super(j11, z11);
        this.swigCPtr = j11;
    }

    public void finalize() {
        delete();
    }
}
