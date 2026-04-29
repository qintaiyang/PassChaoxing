package org.appspot.apprtc;

import java.util.List;
import org.webrtc.PeerConnection;
import org.webrtc.SessionDescription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SignalingParameters {
    public final List<PeerConnection.IceServer> iceServers;
    public final boolean initiator;
    public final SessionDescription offerSdp;

    public SignalingParameters(List<PeerConnection.IceServer> list, boolean z11, SessionDescription sessionDescription) {
        this.iceServers = list;
        this.initiator = z11;
        this.offerSdp = sessionDescription;
    }
}
