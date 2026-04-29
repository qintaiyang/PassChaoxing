package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IChannelAttributeOptions {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public IChannelAttributeOptions(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }

    public synchronized void delete() {
        try {
            long j11 = this.swigCPtr;
            if (j11 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    AgoraRtmServiceJNI.delete_ChannelAttributeOptions(j11);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static long getCPtr(IChannelAttributeOptions iChannelAttributeOptions) {
        if (iChannelAttributeOptions == null) {
            return 0L;
        }
        return iChannelAttributeOptions.swigCPtr;
    }

    public boolean getEnableNotificationToChannelMembers() {
        return AgoraRtmServiceJNI.ChannelAttributeOptions_enableNotificationToChannelMembers_get(this.swigCPtr, this);
    }

    public void setEnableNotificationToChannelMembers(boolean z11) {
        AgoraRtmServiceJNI.ChannelAttributeOptions_enableNotificationToChannelMembers_set(this.swigCPtr, this, z11);
    }

    public void finalize() {
        delete();
    }

    public IChannelAttributeOptions() {
        this(AgoraRtmServiceJNI.new_ChannelAttributeOptions(), true);
    }
}
