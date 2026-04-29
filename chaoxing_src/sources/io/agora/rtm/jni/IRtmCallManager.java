package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IRtmCallManager {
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

    public static long getCPtr(IRtmCallManager iRtmCallManager) {
        if (iRtmCallManager == null) {
            return 0L;
        }
        return iRtmCallManager.swigCPtr;
    }

    public int acceptRemoteInvitation(IRemoteCallInvitation iRemoteCallInvitation) {
        return AgoraRtmServiceJNI.IRtmCallManager_acceptRemoteInvitation(this.swigCPtr, this, IRemoteCallInvitation.getCPtr(iRemoteCallInvitation), iRemoteCallInvitation);
    }

    public int cancelLocalInvitation(ILocalCallInvitation iLocalCallInvitation) {
        return AgoraRtmServiceJNI.IRtmCallManager_cancelLocalInvitation(this.swigCPtr, this, ILocalCallInvitation.getCPtr(iLocalCallInvitation), iLocalCallInvitation);
    }

    public ILocalCallInvitation createLocalCallInvitation(String str) {
        long jIRtmCallManager_createLocalCallInvitation = AgoraRtmServiceJNI.IRtmCallManager_createLocalCallInvitation(this.swigCPtr, this, str);
        if (jIRtmCallManager_createLocalCallInvitation == 0) {
            return null;
        }
        return new ILocalCallInvitation(jIRtmCallManager_createLocalCallInvitation, true);
    }

    public int refuseRemoteInvitation(IRemoteCallInvitation iRemoteCallInvitation) {
        return AgoraRtmServiceJNI.IRtmCallManager_refuseRemoteInvitation(this.swigCPtr, this, IRemoteCallInvitation.getCPtr(iRemoteCallInvitation), iRemoteCallInvitation);
    }

    public void release() {
        AgoraRtmServiceJNI.IRtmCallManager_release(this.swigCPtr, this);
    }

    public int sendLocalInvitation(ILocalCallInvitation iLocalCallInvitation) {
        return AgoraRtmServiceJNI.IRtmCallManager_sendLocalInvitation(this.swigCPtr, this, ILocalCallInvitation.getCPtr(iLocalCallInvitation), iLocalCallInvitation);
    }

    public IRtmCallManager(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }
}
