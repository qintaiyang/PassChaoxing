package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class IRtmCallEventHandler {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public IRtmCallEventHandler(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }

    public synchronized void delete() {
        try {
            long j11 = this.swigCPtr;
            if (j11 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    AgoraRtmServiceJNI.delete_IRtmCallEventHandler(j11);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public abstract void onLocalInvitationAccepted(ILocalCallInvitation iLocalCallInvitation, String str);

    public abstract void onLocalInvitationCanceled(ILocalCallInvitation iLocalCallInvitation);

    public abstract void onLocalInvitationFailure(ILocalCallInvitation iLocalCallInvitation, LOCAL_INVITATION_ERR_CODE local_invitation_err_code);

    public abstract void onLocalInvitationReceivedByPeer(ILocalCallInvitation iLocalCallInvitation);

    public abstract void onLocalInvitationRefused(ILocalCallInvitation iLocalCallInvitation, String str);

    public abstract void onRemoteInvitationAccepted(IRemoteCallInvitation iRemoteCallInvitation);

    public abstract void onRemoteInvitationCanceled(IRemoteCallInvitation iRemoteCallInvitation);

    public abstract void onRemoteInvitationFailure(IRemoteCallInvitation iRemoteCallInvitation, REMOTE_INVITATION_ERR_CODE remote_invitation_err_code);

    public abstract void onRemoteInvitationReceived(IRemoteCallInvitation iRemoteCallInvitation);

    public abstract void onRemoteInvitationRefused(IRemoteCallInvitation iRemoteCallInvitation);

    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        AgoraRtmServiceJNI.IRtmCallEventHandler_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        AgoraRtmServiceJNI.IRtmCallEventHandler_change_ownership(this, this.swigCPtr, true);
    }

    public static long getCPtr(IRtmCallEventHandler iRtmCallEventHandler) {
        if (iRtmCallEventHandler == null) {
            return 0L;
        }
        return iRtmCallEventHandler.swigCPtr;
    }

    public void finalize() {
        delete();
    }

    public IRtmCallEventHandler() {
        this(AgoraRtmServiceJNI.new_IRtmCallEventHandler(), true);
        AgoraRtmServiceJNI.IRtmCallEventHandler_director_connect(this, this.swigCPtr, this.swigCMemOwn, true);
    }
}
