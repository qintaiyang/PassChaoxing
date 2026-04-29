package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ILocalCallInvitation {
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

    public static long getCPtr(ILocalCallInvitation iLocalCallInvitation) {
        if (iLocalCallInvitation == null) {
            return 0L;
        }
        return iLocalCallInvitation.swigCPtr;
    }

    public String getCalleeId() {
        return AgoraRtmServiceJNI.ILocalCallInvitation_getCalleeId(this.swigCPtr, this);
    }

    public String getChannelId() {
        return AgoraRtmServiceJNI.ILocalCallInvitation_getChannelId(this.swigCPtr, this);
    }

    public String getContent() {
        return AgoraRtmServiceJNI.ILocalCallInvitation_getContent(this.swigCPtr, this);
    }

    public String getResponse() {
        return AgoraRtmServiceJNI.ILocalCallInvitation_getResponse(this.swigCPtr, this);
    }

    public LOCAL_INVITATION_STATE getState() {
        return LOCAL_INVITATION_STATE.swigToEnum(AgoraRtmServiceJNI.ILocalCallInvitation_getState(this.swigCPtr, this));
    }

    public void release() {
        AgoraRtmServiceJNI.ILocalCallInvitation_release(this.swigCPtr, this);
    }

    public void setChannelId(String str) {
        AgoraRtmServiceJNI.ILocalCallInvitation_setChannelId(this.swigCPtr, this, str);
    }

    public void setContent(String str) {
        AgoraRtmServiceJNI.ILocalCallInvitation_setContent(this.swigCPtr, this, str);
    }

    public ILocalCallInvitation(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }
}
