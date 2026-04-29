package com.rkcloud.msclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.webrtc.C38783e0;
import org.webrtc.CalledByNative;
import org.webrtc.CandidatePairChangeEvent;
import org.webrtc.DataChannel;
import org.webrtc.IceCandidate;
import org.webrtc.MediaConstraints;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RTCUtils;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SessionDescription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PeerConnection {
    private long mNativePeerConnection;
    private final Options mOptions;
    private List<RtpSender> mSenders = new ArrayList();
    private List<RtpTransceiver> mTransceivers = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Options {
        public PeerConnectionFactory mFactory;
        public PeerConnection.RTCConfiguration mRTCConfig;

        public void setFactory(PeerConnectionFactory peerConnectionFactory) {
            this.mFactory = peerConnectionFactory;
        }

        public void setRTCConfig(PeerConnection.RTCConfiguration rTCConfiguration) {
            this.mRTCConfig = rTCConfiguration;
        }
    }

    private native RtpTransceiver nativeAddTransceiverOfType(MediaStreamTrack.MediaType mediaType);

    private native RtpTransceiver nativeAddTransceiverWithTrack(long j11, RtpTransceiver.RtpTransceiverInit rtpTransceiverInit);

    private native void nativeClose();

    private native String nativeCreateAnswer(MediaConstraints mediaConstraints);

    private native String nativeCreateOffer(MediaConstraints mediaConstraints);

    private static native void nativeFreeOwnedPeerConnection(long j11);

    private native String nativeGetLocalDescription();

    private native long nativeGetNativePeerConnection();

    private native String nativeGetRemoteDescription();

    private native List<RtpSender> nativeGetSenders();

    private native String nativeGetStats();

    private native String nativeGetStatsForRtpReceiver(long j11);

    private native String nativeGetStatsForRtpSender(long j11);

    private native List<RtpTransceiver> nativeGetTransceivers();

    private static native long nativeNewPeerConnection(PrivateListener privateListener, PeerConnection.RTCConfiguration rTCConfiguration, long j11);

    private native boolean nativeRemoveTrack(long j11);

    private native boolean nativeSetConfiguration(PeerConnection.RTCConfiguration rTCConfiguration);

    private native void nativeSetLocalDescription(int i11, String str);

    private native void nativeSetRemoteDescription(int i11, String str);

    public RtpTransceiver addTransceiver(MediaStreamTrack.MediaType mediaType) {
        if (mediaType == null) {
            throw new NullPointerException("No MediaType specified for addTransceiver.");
        }
        RtpTransceiver rtpTransceiverNativeAddTransceiverOfType = nativeAddTransceiverOfType(mediaType);
        if (rtpTransceiverNativeAddTransceiverOfType == null) {
            throw new IllegalStateException("C++ addTransceiver failed.");
        }
        this.mTransceivers.add(rtpTransceiverNativeAddTransceiverOfType);
        return rtpTransceiverNativeAddTransceiverOfType;
    }

    public String getStats() {
        return nativeGetStats();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PrivateListener implements PeerConnection.Observer {
        @Override // org.webrtc.PeerConnection.Observer
        public /* synthetic */ void onSelectedCandidatePairChanged(CandidatePairChangeEvent candidatePairChangeEvent) {
            C38783e0.m158554b(this, candidatePairChangeEvent);
        }

        @Override // org.webrtc.PeerConnection.Observer
        public /* synthetic */ void onStandardizedIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState) {
            C38783e0.m158555c(this, iceConnectionState);
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onRenegotiationNeeded() {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onAddStream(MediaStream mediaStream) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onConnectionChange(PeerConnection.PeerConnectionState peerConnectionState) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onDataChannel(DataChannel dataChannel) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceCandidate(IceCandidate iceCandidate) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceCandidatesRemoved(IceCandidate[] iceCandidateArr) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceConnectionReceivingChange(boolean z11) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceGatheringChange(PeerConnection.IceGatheringState iceGatheringState) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onRemoveStream(MediaStream mediaStream) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onSignalingChange(PeerConnection.SignalingState signalingState) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onTrack(RtpTransceiver rtpTransceiver) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onAddTrack(RtpReceiver rtpReceiver, MediaStream[] mediaStreamArr) {
        }
    }

    public PeerConnection.RTCConfiguration getConfiguration() {
        return this.mOptions.mRTCConfig;
    }

    @CalledByNative
    public long getNativeOwnedPeerConnection() {
        return this.mNativePeerConnection;
    }

    public List<RtpSender> getSenders() {
        Iterator<RtpSender> it = this.mSenders.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        List<RtpSender> listNativeGetSenders = nativeGetSenders();
        this.mSenders = listNativeGetSenders;
        return Collections.unmodifiableList(listNativeGetSenders);
    }

    public String getStats(RtpSender rtpSender) {
        return nativeGetStatsForRtpSender(RTCUtils.getNativeRtpSender(rtpSender));
    }

    public List<RtpTransceiver> getTransceivers() {
        Iterator<RtpTransceiver> it = this.mTransceivers.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        List<RtpTransceiver> listNativeGetTransceivers = nativeGetTransceivers();
        this.mTransceivers = listNativeGetTransceivers;
        return Collections.unmodifiableList(listNativeGetTransceivers);
    }

    public boolean removeTrack(RtpSender rtpSender) {
        if (rtpSender != null) {
            return nativeRemoveTrack(RTCUtils.getNativeRtpSender(rtpSender));
        }
        throw new NullPointerException("No RtpSender specified for removeTrack.");
    }

    public void setLocalDescription(SessionDescription sessionDescription) throws MSException {
        if (sessionDescription == null) {
            throw new IllegalArgumentException("given sessionDescription is null");
        }
        nativeSetLocalDescription(sessionDescription.type.ordinal(), sessionDescription.description);
    }

    public void setRemoteDescription(SessionDescription sessionDescription) throws MSException {
        if (sessionDescription == null) {
            throw new IllegalArgumentException("given sessionDescription is null");
        }
        nativeSetRemoteDescription(sessionDescription.type.ordinal(), sessionDescription.description);
    }

    public PeerConnection(PrivateListener privateListener, Options options) {
        long nativePeerConnectionFactory;
        PeerConnectionFactory peerConnectionFactory;
        PeerConnection.RTCConfiguration rTCConfiguration;
        if (privateListener != null) {
            Options options2 = new Options();
            this.mOptions = options2;
            if (options != null && (rTCConfiguration = options.mRTCConfig) != null) {
                options2.mRTCConfig = rTCConfiguration;
            } else {
                options2.mRTCConfig = new PeerConnection.RTCConfiguration(new ArrayList());
            }
            if (options != null && (peerConnectionFactory = options.mFactory) != null) {
                options2.mFactory = peerConnectionFactory;
            }
            PeerConnection.RTCConfiguration rTCConfiguration2 = options2.mRTCConfig;
            PeerConnectionFactory peerConnectionFactory2 = options2.mFactory;
            if (peerConnectionFactory2 != null) {
                nativePeerConnectionFactory = peerConnectionFactory2.getNativePeerConnectionFactory();
            } else {
                nativePeerConnectionFactory = 0;
            }
            this.mNativePeerConnection = nativeNewPeerConnection(privateListener, rTCConfiguration2, nativePeerConnectionFactory);
            return;
        }
        throw new IllegalArgumentException("given listener is null");
    }

    public void close() {
        nativeClose();
    }

    public String createAnswer(MediaConstraints mediaConstraints) throws MSException {
        return nativeCreateAnswer(mediaConstraints);
    }

    public String createOffer(MediaConstraints mediaConstraints) {
        return nativeCreateOffer(mediaConstraints);
    }

    public void dispose() {
        close();
        Iterator<RtpSender> it = this.mSenders.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        this.mSenders.clear();
        Iterator<RtpTransceiver> it2 = this.mTransceivers.iterator();
        while (it2.hasNext()) {
            it2.next().dispose();
        }
        this.mTransceivers.clear();
        nativeFreeOwnedPeerConnection(this.mNativePeerConnection);
        this.mNativePeerConnection = 0L;
    }

    public String getLocalDescription() {
        return nativeGetLocalDescription();
    }

    public long getNativePeerConnection() {
        return nativeGetNativePeerConnection();
    }

    public String getRemoteDescription() {
        return nativeGetRemoteDescription();
    }

    public String getStats(RtpReceiver rtpReceiver) {
        return nativeGetStatsForRtpReceiver(RTCUtils.getNativeRtpReceiver(rtpReceiver));
    }

    public boolean setConfiguration(PeerConnection.RTCConfiguration rTCConfiguration) {
        return nativeSetConfiguration(rTCConfiguration);
    }

    public RtpTransceiver addTransceiver(MediaStreamTrack mediaStreamTrack) {
        return addTransceiver(mediaStreamTrack, new RtpTransceiver.RtpTransceiverInit());
    }

    public RtpTransceiver addTransceiver(MediaStreamTrack mediaStreamTrack, RtpTransceiver.RtpTransceiverInit rtpTransceiverInit) {
        if (mediaStreamTrack != null) {
            if (rtpTransceiverInit == null) {
                rtpTransceiverInit = new RtpTransceiver.RtpTransceiverInit();
            }
            RtpTransceiver rtpTransceiverNativeAddTransceiverWithTrack = nativeAddTransceiverWithTrack(RTCUtils.getNativeMediaStreamTrack(mediaStreamTrack), rtpTransceiverInit);
            if (rtpTransceiverNativeAddTransceiverWithTrack != null) {
                this.mTransceivers.add(rtpTransceiverNativeAddTransceiverWithTrack);
                return rtpTransceiverNativeAddTransceiverWithTrack;
            }
            throw new IllegalStateException("C++ addTransceiver failed.");
        }
        throw new NullPointerException("No MediaStreamTrack specified for addTransceiver.");
    }
}
