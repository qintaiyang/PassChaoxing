package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IMessage {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public synchronized void delete() {
        try {
            if (this.swigCPtr != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    throw new UnsupportedOperationException("C++ destructor does not have public access");
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static long getCPtr(IMessage iMessage) {
        if (iMessage == null) {
            return 0L;
        }
        return iMessage.swigCPtr;
    }

    public long getMessageId() {
        return AgoraRtmServiceJNI.IMessage_getMessageId(this.swigCPtr, this);
    }

    public MESSAGE_TYPE getMessageType() {
        return MESSAGE_TYPE.swigToEnum(AgoraRtmServiceJNI.IMessage_getMessageType(this.swigCPtr, this));
    }

    public byte[] getRawMessageData() {
        return AgoraRtmServiceJNI.IMessage_getRawMessageData(this.swigCPtr, this);
    }

    public int getRawMessageLength() {
        return AgoraRtmServiceJNI.IMessage_getRawMessageLength(this.swigCPtr, this);
    }

    public long getServerReceivedTs() {
        return AgoraRtmServiceJNI.IMessage_getServerReceivedTs(this.swigCPtr, this);
    }

    public String getText() {
        return AgoraRtmServiceJNI.IMessage_getText(this.swigCPtr, this);
    }

    public boolean isOfflineMessage() {
        return AgoraRtmServiceJNI.IMessage_isOfflineMessage(this.swigCPtr, this);
    }

    public void release() {
        AgoraRtmServiceJNI.IMessage_release(this.swigCPtr, this);
    }

    public void setText(String str) {
        AgoraRtmServiceJNI.IMessage_setText(this.swigCPtr, this, str);
    }

    public IMessage(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }
}
