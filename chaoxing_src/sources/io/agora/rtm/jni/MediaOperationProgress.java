package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MediaOperationProgress {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public MediaOperationProgress(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }

    public synchronized void delete() {
        try {
            long j11 = this.swigCPtr;
            if (j11 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    AgoraRtmServiceJNI.delete_MediaOperationProgress(j11);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static long getCPtr(MediaOperationProgress mediaOperationProgress) {
        if (mediaOperationProgress == null) {
            return 0L;
        }
        return mediaOperationProgress.swigCPtr;
    }

    public long getCurrentSize() {
        return AgoraRtmServiceJNI.MediaOperationProgress_currentSize_get(this.swigCPtr, this);
    }

    public long getTotalSize() {
        return AgoraRtmServiceJNI.MediaOperationProgress_totalSize_get(this.swigCPtr, this);
    }

    public void setCurrentSize(long j11) {
        AgoraRtmServiceJNI.MediaOperationProgress_currentSize_set(this.swigCPtr, this, j11);
    }

    public void setTotalSize(long j11) {
        AgoraRtmServiceJNI.MediaOperationProgress_totalSize_set(this.swigCPtr, this, j11);
    }

    public void finalize() {
        delete();
    }

    public MediaOperationProgress() {
        this(AgoraRtmServiceJNI.new_MediaOperationProgress(), true);
    }
}
