package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IRemoteCallInvitation {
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

    public static long getCPtr(IRemoteCallInvitation iRemoteCallInvitation) {
        if (iRemoteCallInvitation == null) {
            return 0L;
        }
        return iRemoteCallInvitation.swigCPtr;
    }

    public String getCallerId() {
        return AgoraRtmServiceJNI.IRemoteCallInvitation_getCallerId(this.swigCPtr, this);
    }

    public String getChannelId() {
        return AgoraRtmServiceJNI.IRemoteCallInvitation_getChannelId(this.swigCPtr, this);
    }

    public String getContent() {
        return AgoraRtmServiceJNI.IRemoteCallInvitation_getContent(this.swigCPtr, this);
    }

    public String getResponse() {
        return AgoraRtmServiceJNI.IRemoteCallInvitation_getResponse(this.swigCPtr, this);
    }

    public REMOTE_INVITATION_STATE getState() {
        return REMOTE_INVITATION_STATE.swigToEnum(AgoraRtmServiceJNI.IRemoteCallInvitation_getState(this.swigCPtr, this));
    }

    public void release() {
        AgoraRtmServiceJNI.IRemoteCallInvitation_release(this.swigCPtr, this);
    }

    public void setResponse(String str) {
        AgoraRtmServiceJNI.IRemoteCallInvitation_setResponse(this.swigCPtr, this, str);
    }

    public IRemoteCallInvitation(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }
}
