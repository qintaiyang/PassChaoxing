package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IChannelMember {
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

    public static long getCPtr(IChannelMember iChannelMember) {
        if (iChannelMember == null) {
            return 0L;
        }
        return iChannelMember.swigCPtr;
    }

    public String getChannelId() {
        return AgoraRtmServiceJNI.IChannelMember_getChannelId(this.swigCPtr, this);
    }

    public String getUserId() {
        return AgoraRtmServiceJNI.IChannelMember_getUserId(this.swigCPtr, this);
    }

    public void release() {
        AgoraRtmServiceJNI.IChannelMember_release(this.swigCPtr, this);
    }

    public IChannelMember(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }
}
