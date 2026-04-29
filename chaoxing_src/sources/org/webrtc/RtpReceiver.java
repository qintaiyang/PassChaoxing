package org.webrtc;

import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class RtpReceiver {
    private MediaStreamTrack cachedTrack;
    private long nativeObserver;
    private long nativeRtpReceiver;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Observer {
        void onFirstPacketReceived(MediaStreamTrack.MediaType mediaType);
    }

    private static native String nativeGetId(long j11);

    private static native RtpParameters nativeGetParameters(long j11);

    private static native long nativeGetTrack(long j11);

    private static native void nativeSetFrameDecryptor(long j11, long j12);

    private static native long nativeSetObserver(long j11, Observer observer);

    private static native void nativeUnsetObserver(long j11, long j12);

    private void checkRtpReceiverExists() {
        if (this.nativeRtpReceiver == 0) {
            throw new IllegalStateException("RtpReceiver has been disposed.");
        }
    }

    public MediaStreamTrack track() {
        return this.cachedTrack;
    }

    public RtpReceiver(long j11) {
        this.nativeRtpReceiver = j11;
        this.cachedTrack = MediaStreamTrack.createMediaStreamTrack(nativeGetTrack(j11));
    }

    public void SetObserver(Observer observer) {
        checkRtpReceiverExists();
        long j11 = this.nativeObserver;
        if (j11 != 0) {
            nativeUnsetObserver(this.nativeRtpReceiver, j11);
        }
        this.nativeObserver = nativeSetObserver(this.nativeRtpReceiver, observer);
    }

    public void dispose() {
        checkRtpReceiverExists();
        this.cachedTrack.dispose();
        long j11 = this.nativeObserver;
        if (j11 != 0) {
            nativeUnsetObserver(this.nativeRtpReceiver, j11);
            this.nativeObserver = 0L;
        }
        JniCommon.nativeReleaseRef(this.nativeRtpReceiver);
        this.nativeRtpReceiver = 0L;
    }

    public RtpParameters getParameters() {
        checkRtpReceiverExists();
        return nativeGetParameters(this.nativeRtpReceiver);
    }

    /* renamed from: id */
    public String m158504id() {
        checkRtpReceiverExists();
        return nativeGetId(this.nativeRtpReceiver);
    }

    public void setFrameDecryptor(FrameDecryptor frameDecryptor) {
        checkRtpReceiverExists();
        nativeSetFrameDecryptor(this.nativeRtpReceiver, frameDecryptor.getNativeFrameDecryptor());
    }
}
