package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ISendMessageOptions {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public ISendMessageOptions(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }

    public synchronized void delete() {
        try {
            long j11 = this.swigCPtr;
            if (j11 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    AgoraRtmServiceJNI.delete_SendMessageOptions(j11);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static long getCPtr(ISendMessageOptions iSendMessageOptions) {
        if (iSendMessageOptions == null) {
            return 0L;
        }
        return iSendMessageOptions.swigCPtr;
    }

    public boolean getEnableHistoricalMessaging() {
        return AgoraRtmServiceJNI.SendMessageOptions_enableHistoricalMessaging_get(this.swigCPtr, this);
    }

    public boolean getEnableOfflineMessaging() {
        return AgoraRtmServiceJNI.SendMessageOptions_enableOfflineMessaging_get(this.swigCPtr, this);
    }

    public void setEnableHistoricalMessaging(boolean z11) {
        AgoraRtmServiceJNI.SendMessageOptions_enableHistoricalMessaging_set(this.swigCPtr, this, z11);
    }

    public void setEnableOfflineMessaging(boolean z11) {
        AgoraRtmServiceJNI.SendMessageOptions_enableOfflineMessaging_set(this.swigCPtr, this, z11);
    }

    public void finalize() {
        delete();
    }

    public ISendMessageOptions() {
        this(AgoraRtmServiceJNI.new_SendMessageOptions(), true);
    }
}
