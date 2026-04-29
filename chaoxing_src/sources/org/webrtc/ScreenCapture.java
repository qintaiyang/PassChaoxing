package org.webrtc;

import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class ScreenCapture {
    private final CapturerObserver capturerObserver = new CapturerObserver() { // from class: org.webrtc.ScreenCapture.1
        @Override // org.webrtc.CapturerObserver
        public void onFrameCaptured(VideoFrame videoFrame) {
            ScreenCapture.this.onFrame(videoFrame);
        }

        @Override // org.webrtc.CapturerObserver
        public void onCapturerStarted(boolean z11) {
        }

        @Override // org.webrtc.CapturerObserver
        public void onCapturerStopped() {
        }
    };
    private volatile long nativeScreenCapture;
    private MediaStreamTrack screenTrack;

    private static native void nativeOnFrameCaptured(long j11, int i11, long j12, VideoFrame.Buffer buffer);

    private static native void nativeRealseCapture(long j11);

    private static native long nativeScreenCapture(long j11);

    private static native long nativeStartCapture(long j11, String str, int i11, int i12, int i13);

    private static native void nativeStopCapture(long j11);

    private static native void nativeUpdateOutFormat(long j11, int i11, int i12, int i13);

    private void checkShareSourceExists() {
        if (this.nativeScreenCapture == 0) {
            throw new IllegalStateException("ShareSource has been disposed.");
        }
    }

    public CapturerObserver getCapturerObserver() {
        return this.capturerObserver;
    }

    public void onFrame(VideoFrame videoFrame) {
        if (this.nativeScreenCapture != 0) {
            nativeOnFrameCaptured(this.nativeScreenCapture, videoFrame.getRotation(), videoFrame.getTimestampNs(), videoFrame.getBuffer());
        }
    }

    public void stopCapture() {
        if (this.nativeScreenCapture != 0) {
            nativeStopCapture(this.nativeScreenCapture);
            JniCommon.nativeReleaseRef(this.nativeScreenCapture);
            this.screenTrack.dispose();
            this.nativeScreenCapture = 0L;
        }
    }

    public void updateOutFormat(int i11, int i12, int i13) {
        if (this.nativeScreenCapture != 0) {
            nativeUpdateOutFormat(this.nativeScreenCapture, i11, i12, i13);
        }
    }

    public ScreenCapture(PeerConnectionFactory peerConnectionFactory) {
        this.nativeScreenCapture = nativeScreenCapture(peerConnectionFactory.getNativeOwnedFactoryAndThreads());
    }

    public MediaStreamTrack startCapture(String str, int i11, int i12, int i13) {
        checkShareSourceExists();
        MediaStreamTrack mediaStreamTrackCreateMediaStreamTrack = RTCUtils.createMediaStreamTrack(nativeStartCapture(this.nativeScreenCapture, str, i11, i12, i13));
        this.screenTrack = mediaStreamTrackCreateMediaStreamTrack;
        return mediaStreamTrackCreateMediaStreamTrack;
    }
}
