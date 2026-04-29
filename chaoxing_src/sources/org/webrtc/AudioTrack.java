package org.webrtc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class AudioTrack extends MediaStreamTrack {
    private static native void nativeSetVolume(long j11, double d11);

    public AudioTrack(long j11) {
        super(j11);
    }

    public long getNativeAudioTrack() {
        return getNativeMediaStreamTrack();
    }

    public void setVolume(double d11) {
        nativeSetVolume(getNativeAudioTrack(), d11);
    }
}
