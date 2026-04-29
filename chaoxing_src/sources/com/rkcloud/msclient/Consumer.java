package com.rkcloud.msclient;

import androidx.annotation.Nullable;
import org.webrtc.CalledByNative;
import org.webrtc.MediaStreamTrack;
import org.webrtc.RTCUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Consumer {

    @Nullable
    private MediaStreamTrack mCachedTrack;
    private long mNativeConsumer;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface Listener {
        @CalledByNative("Listener")
        void onTransportClose(Consumer consumer);
    }

    private static native void nativeClose(long j11);

    private static native String nativeGetAppData(long j11);

    private static native String nativeGetKind(long j11);

    private static native String nativeGetNativeId(long j11);

    private static native String nativeGetProducerId(long j11);

    private static native String nativeGetRtpParameters(long j11);

    private static native String nativeGetStats(long j11);

    private static native long nativeGetTrack(long j11);

    private static native boolean nativeIsClosed(long j11);

    private static native boolean nativeIsPaused(long j11);

    private static native void nativePause(long j11);

    private static native void nativeResume(long j11);

    public void close() {
        nativeClose(this.mNativeConsumer);
    }

    public String getAppData() {
        return nativeGetAppData(this.mNativeConsumer);
    }

    public String getId() {
        return nativeGetNativeId(this.mNativeConsumer);
    }

    public String getKind() {
        return nativeGetKind(this.mNativeConsumer);
    }

    public String getProducerId() {
        return nativeGetProducerId(this.mNativeConsumer);
    }

    public String getRtpParameters() {
        return nativeGetRtpParameters(this.mNativeConsumer);
    }

    public String getStats() throws MSException {
        return nativeGetStats(this.mNativeConsumer);
    }

    public MediaStreamTrack getTrack() {
        return this.mCachedTrack;
    }

    public boolean isClosed() {
        return nativeIsClosed(this.mNativeConsumer);
    }

    public boolean isPaused() {
        return nativeIsPaused(this.mNativeConsumer);
    }

    public void pause() {
        nativePause(this.mNativeConsumer);
    }

    public void resume() {
        nativeResume(this.mNativeConsumer);
    }

    @CalledByNative
    public Consumer(long j11) {
        this.mNativeConsumer = j11;
        this.mCachedTrack = RTCUtils.createMediaStreamTrack(nativeGetTrack(j11));
    }
}
