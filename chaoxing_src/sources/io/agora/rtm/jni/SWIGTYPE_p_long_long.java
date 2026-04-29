package io.agora.rtm.jni;

import io.agora.common.AgoraServiceJNI;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SWIGTYPE_p_long_long {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public SWIGTYPE_p_long_long(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }

    public synchronized void delete() {
        try {
            long j11 = this.swigCPtr;
            if (j11 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    AgoraServiceJNI.deleteLongLongPointer(j11);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static long dereference(SWIGTYPE_p_long_long sWIGTYPE_p_long_long) {
        if (sWIGTYPE_p_long_long == null) {
            return 0L;
        }
        return AgoraServiceJNI.dereferenceLongLongPointer(sWIGTYPE_p_long_long.swigCPtr);
    }

    public static long getCPtr(SWIGTYPE_p_long_long sWIGTYPE_p_long_long) {
        if (sWIGTYPE_p_long_long == null) {
            return 0L;
        }
        return sWIGTYPE_p_long_long.swigCPtr;
    }

    public void finalize() {
        delete();
    }

    public SWIGTYPE_p_long_long() {
        this(AgoraServiceJNI.newLongLongPointer(), true);
    }
}
