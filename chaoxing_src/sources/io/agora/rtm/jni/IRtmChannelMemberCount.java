package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IRtmChannelMemberCount {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public IRtmChannelMemberCount(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }

    public synchronized void delete() {
        try {
            long j11 = this.swigCPtr;
            if (j11 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    AgoraRtmServiceJNI.delete_RtmChannelMemberCount(j11);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static long getCPtr(IRtmChannelMemberCount iRtmChannelMemberCount) {
        if (iRtmChannelMemberCount == null) {
            return 0L;
        }
        return iRtmChannelMemberCount.swigCPtr;
    }

    public String getChannelID() {
        return AgoraRtmServiceJNI.RtmChannelMemberCount_channelID_get(this.swigCPtr, this);
    }

    public int getMemberCount() {
        return AgoraRtmServiceJNI.RtmChannelMemberCount_memberCount_get(this.swigCPtr, this);
    }

    public void setChannelID(String str) {
        AgoraRtmServiceJNI.RtmChannelMemberCount_channelID_set(this.swigCPtr, this, str);
    }

    public void setMemberCount(int i11) {
        AgoraRtmServiceJNI.RtmChannelMemberCount_memberCount_set(this.swigCPtr, this, i11);
    }

    public void finalize() {
        delete();
    }

    public IRtmChannelMemberCount() {
        this(AgoraRtmServiceJNI.new_RtmChannelMemberCount(), true);
    }
}
