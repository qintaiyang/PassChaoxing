package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IChannel {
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

    public int sendMessage(IMessage iMessage) {
        return AgoraRtmServiceJNI.IChannel_sendMessage__SWIG_0(this.swigCPtr, this, IMessage.getCPtr(iMessage), iMessage);
    }

    public static long getCPtr(IChannel iChannel) {
        if (iChannel == null) {
            return 0L;
        }
        return iChannel.swigCPtr;
    }

    public String getId() {
        return AgoraRtmServiceJNI.IChannel_getId(this.swigCPtr, this);
    }

    public int getMembers() {
        return AgoraRtmServiceJNI.IChannel_getMembers(this.swigCPtr, this);
    }

    public int join() {
        return AgoraRtmServiceJNI.IChannel_join(this.swigCPtr, this);
    }

    public int leave() {
        return AgoraRtmServiceJNI.IChannel_leave(this.swigCPtr, this);
    }

    public void release() {
        AgoraRtmServiceJNI.IChannel_release(this.swigCPtr, this);
    }

    public int sendMessage(IMessage iMessage, ISendMessageOptions iSendMessageOptions) {
        return AgoraRtmServiceJNI.IChannel_sendMessage__SWIG_1(this.swigCPtr, this, IMessage.getCPtr(iMessage), iMessage, ISendMessageOptions.getCPtr(iSendMessageOptions), iSendMessageOptions);
    }

    public IChannel(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }
}
