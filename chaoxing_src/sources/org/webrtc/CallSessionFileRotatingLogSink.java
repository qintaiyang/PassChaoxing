package org.webrtc;

import org.webrtc.Logging;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class CallSessionFileRotatingLogSink {
    private long nativeSink;

    private static native long nativeAddSink(String str, int i11, int i12);

    private static native void nativeDeleteSink(long j11);

    private static native byte[] nativeGetLogData(String str);

    public static byte[] getLogData(String str) {
        if (str != null) {
            return nativeGetLogData(str);
        }
        throw new IllegalArgumentException("dirPath may not be null.");
    }

    public void dispose() {
        long j11 = this.nativeSink;
        if (j11 != 0) {
            nativeDeleteSink(j11);
            this.nativeSink = 0L;
        }
    }

    public CallSessionFileRotatingLogSink(String str, int i11, Logging.Severity severity) {
        if (str != null) {
            this.nativeSink = nativeAddSink(str, i11, severity.ordinal());
            return;
        }
        throw new IllegalArgumentException("dirPath may not be null.");
    }
}
