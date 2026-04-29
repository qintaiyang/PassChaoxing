package org.webrtc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class MediaStreamTrack {
    public static final String AUDIO_TRACK_KIND = "audio";
    public static final String VIDEO_TRACK_KIND = "video";
    private long nativeTrack;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MediaType {
        MEDIA_TYPE_AUDIO(0),
        MEDIA_TYPE_VIDEO(1);

        private final int nativeIndex;

        public int getNative() {
            return this.nativeIndex;
        }

        MediaType(int i11) {
            this.nativeIndex = i11;
        }

        public static MediaType fromNativeIndex(int i11) {
            for (MediaType mediaType : values()) {
                if (mediaType.getNative() == i11) {
                    return mediaType;
                }
            }
            throw new IllegalArgumentException("Unknown native media type: " + i11);
        }
    }

    private static native boolean nativeGetEnabled(long j11);

    private static native String nativeGetId(long j11);

    private static native String nativeGetKind(long j11);

    private static native State nativeGetState(long j11);

    private static native boolean nativeSetEnabled(long j11, boolean z11);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        LIVE,
        ENDED;

        public static State fromNativeIndex(int i11) {
            return values()[i11];
        }
    }

    private void checkMediaStreamTrackExists() {
        if (this.nativeTrack == 0) {
            throw new IllegalStateException("MediaStreamTrack has been disposed.");
        }
    }

    public static MediaStreamTrack createMediaStreamTrack(long j11) {
        if (j11 == 0) {
            return null;
        }
        String strNativeGetKind = nativeGetKind(j11);
        if (strNativeGetKind.equals("audio")) {
            return new AudioTrack(j11);
        }
        if (strNativeGetKind.equals("video")) {
            return new VideoTrack(j11);
        }
        return null;
    }

    public MediaStreamTrack(long j11) {
        if (j11 != 0) {
            this.nativeTrack = j11;
            return;
        }
        throw new IllegalArgumentException("nativeTrack may not be null");
    }

    public void dispose() {
        checkMediaStreamTrackExists();
        JniCommon.nativeReleaseRef(this.nativeTrack);
        this.nativeTrack = 0L;
    }

    public boolean enabled() {
        checkMediaStreamTrackExists();
        return nativeGetEnabled(this.nativeTrack);
    }

    public long getNativeMediaStreamTrack() {
        checkMediaStreamTrackExists();
        return this.nativeTrack;
    }

    /* renamed from: id */
    public String m158487id() {
        checkMediaStreamTrackExists();
        return nativeGetId(this.nativeTrack);
    }

    public String kind() {
        checkMediaStreamTrackExists();
        return nativeGetKind(this.nativeTrack);
    }

    public boolean setEnabled(boolean z11) {
        checkMediaStreamTrackExists();
        return nativeSetEnabled(this.nativeTrack, z11);
    }

    public State state() {
        checkMediaStreamTrackExists();
        return nativeGetState(this.nativeTrack);
    }
}
