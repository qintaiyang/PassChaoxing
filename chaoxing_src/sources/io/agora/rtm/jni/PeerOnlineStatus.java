package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PeerOnlineStatus {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public PeerOnlineStatus(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }

    public static long[] cArrayUnwrap(PeerOnlineStatus[] peerOnlineStatusArr) {
        long[] jArr = new long[peerOnlineStatusArr.length];
        for (int i11 = 0; i11 < peerOnlineStatusArr.length; i11++) {
            jArr[i11] = getCPtr(peerOnlineStatusArr[i11]);
        }
        return jArr;
    }

    public static PeerOnlineStatus[] cArrayWrap(long[] jArr, boolean z11) {
        PeerOnlineStatus[] peerOnlineStatusArr = new PeerOnlineStatus[jArr.length];
        for (int i11 = 0; i11 < jArr.length; i11++) {
            peerOnlineStatusArr[i11] = new PeerOnlineStatus(jArr[i11], z11);
        }
        return peerOnlineStatusArr;
    }

    public synchronized void delete() {
        try {
            long j11 = this.swigCPtr;
            if (j11 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    AgoraRtmServiceJNI.delete_PeerOnlineStatus(j11);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static long getCPtr(PeerOnlineStatus peerOnlineStatus) {
        if (peerOnlineStatus == null) {
            return 0L;
        }
        return peerOnlineStatus.swigCPtr;
    }

    public boolean getIsOnline() {
        return AgoraRtmServiceJNI.PeerOnlineStatus_isOnline_get(this.swigCPtr, this);
    }

    public PEER_ONLINE_STATE getOnlineState() {
        return PEER_ONLINE_STATE.swigToEnum(AgoraRtmServiceJNI.PeerOnlineStatus_onlineState_get(this.swigCPtr, this));
    }

    public String getPeerId() {
        return AgoraRtmServiceJNI.PeerOnlineStatus_peerId_get(this.swigCPtr, this);
    }

    public void setIsOnline(boolean z11) {
        AgoraRtmServiceJNI.PeerOnlineStatus_isOnline_set(this.swigCPtr, this, z11);
    }

    public void setOnlineState(PEER_ONLINE_STATE peer_online_state) {
        AgoraRtmServiceJNI.PeerOnlineStatus_onlineState_set(this.swigCPtr, this, peer_online_state.swigValue());
    }

    public void setPeerId(String str) {
        AgoraRtmServiceJNI.PeerOnlineStatus_peerId_set(this.swigCPtr, this, str);
    }

    public void finalize() {
        delete();
    }

    public PeerOnlineStatus() {
        this(AgoraRtmServiceJNI.new_PeerOnlineStatus(), true);
    }
}
