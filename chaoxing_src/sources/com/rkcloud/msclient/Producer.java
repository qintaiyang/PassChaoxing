package com.rkcloud.msclient;

import androidx.annotation.Nullable;
import org.webrtc.CalledByNative;
import org.webrtc.MediaStreamTrack;
import org.webrtc.RTCUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Producer {

    @Nullable
    private MediaStreamTrack mCachedTrack;
    private long mNativeProducer;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface Listener {
        @CalledByNative("Listener")
        void onTransportClose(Producer producer);
    }

    private static native void nativeClose(long j11);

    private static native String nativeGetAppData(long j11);

    private static native String nativeGetId(long j11);

    private static native String nativeGetKind(long j11);

    private static native int nativeGetMaxSpatialLayer(long j11);

    private static native String nativeGetRtpParameters(long j11);

    private static native String nativeGetStats(long j11);

    private static native long nativeGetTrack(long j11);

    private static native boolean nativeIsClosed(long j11);

    private static native boolean nativeIsPaused(long j11);

    private static native void nativePause(long j11);

    private static native void nativeReplaceTrack(long j11, long j12);

    private static native void nativeResume(long j11);

    private static native void nativeSetMaxSpatialLayer(long j11, int i11);

    public void close() {
        nativeClose(this.mNativeProducer);
    }

    public String getAppData() {
        return nativeGetAppData(this.mNativeProducer);
    }

    public String getId() {
        return nativeGetId(this.mNativeProducer);
    }

    public String getKind() {
        return nativeGetKind(this.mNativeProducer);
    }

    public int getMaxSpatialLayer() {
        return nativeGetMaxSpatialLayer(this.mNativeProducer);
    }

    public String getRtpParameters() {
        return nativeGetRtpParameters(this.mNativeProducer);
    }

    public String getStats() throws MSException {
        return nativeGetStats(this.mNativeProducer);
    }

    public MediaStreamTrack getTrack() {
        return this.mCachedTrack;
    }

    public boolean isClosed() {
        return nativeIsClosed(this.mNativeProducer);
    }

    public boolean isPaused() {
        return nativeIsPaused(this.mNativeProducer);
    }

    public void pause() {
        nativePause(this.mNativeProducer);
    }

    public void resume() {
        nativeResume(this.mNativeProducer);
    }

    public void setMaxSpatialLayer(int i11) throws MSException {
        nativeSetMaxSpatialLayer(this.mNativeProducer, i11);
    }

    @CalledByNative
    public Producer(long j11) {
        this.mNativeProducer = j11;
        this.mCachedTrack = RTCUtils.createMediaStreamTrack(nativeGetTrack(j11));
    }

    public void replaceTrack(MediaStreamTrack mediaStreamTrack) throws MSException {
        nativeReplaceTrack(this.mNativeProducer, RTCUtils.getNativeMediaStreamTrack(mediaStreamTrack));
        this.mCachedTrack = mediaStreamTrack;
    }
}
