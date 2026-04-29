package org.appspot.apprtc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class PeerConnectionParameters {
    public final String audioCodec;
    public final int audioStartBitrate;
    public final boolean rtcpConnection;
    public final boolean videoCallEnabled;
    public final String videoCodec;
    public final int videoFps;
    public final int videoHeight;
    public final int videoStartBitrate;
    public final int videoWidth;
    public final boolean tracing = false;
    public final boolean videoCodecHwAcceleration = true;
    public final boolean captureToTexture = false;
    public final boolean noAudioProcessing = false;
    public final boolean aecDump = false;
    public final boolean useOpenSLES = true;

    public PeerConnectionParameters(boolean z11, int i11, int i12, int i13, int i14, String str, int i15, String str2, boolean z12) {
        this.videoCallEnabled = z11;
        this.videoWidth = i11;
        this.videoHeight = i12;
        this.videoFps = i13;
        this.videoStartBitrate = i14;
        this.videoCodec = str;
        this.audioStartBitrate = i15;
        this.audioCodec = str2;
        this.rtcpConnection = z12;
    }
}
