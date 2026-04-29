package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IRtmChannelAttribute {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public IRtmChannelAttribute(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }

    public synchronized void delete() {
        try {
            long j11 = this.swigCPtr;
            if (j11 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    AgoraRtmServiceJNI.delete_RtmChannelAttribute(j11);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static long getCPtr(IRtmChannelAttribute iRtmChannelAttribute) {
        if (iRtmChannelAttribute == null) {
            return 0L;
        }
        return iRtmChannelAttribute.swigCPtr;
    }

    public String getKey() {
        return AgoraRtmServiceJNI.RtmChannelAttribute_key_get(this.swigCPtr, this);
    }

    public long getLastUpdateTs() {
        return AgoraRtmServiceJNI.RtmChannelAttribute_LastUpdateTs_get(this.swigCPtr, this);
    }

    public String getLastUpdateUserId() {
        return AgoraRtmServiceJNI.RtmChannelAttribute_LastUpdateUserId_get(this.swigCPtr, this);
    }

    public String getValue() {
        return AgoraRtmServiceJNI.RtmChannelAttribute_value_get(this.swigCPtr, this);
    }

    public void setKey(String str) {
        AgoraRtmServiceJNI.RtmChannelAttribute_key_set(this.swigCPtr, this, str);
    }

    public void setValue(String str) {
        AgoraRtmServiceJNI.RtmChannelAttribute_value_set(this.swigCPtr, this, str);
    }

    public void finalize() {
        delete();
    }

    public IRtmChannelAttribute(long j11) {
        this(AgoraRtmServiceJNI.new_RtmChannelAttribute(j11), true);
    }
}
