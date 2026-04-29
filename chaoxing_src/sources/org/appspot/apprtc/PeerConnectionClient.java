package org.appspot.apprtc;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.foundation.common.util.LooperExecutor;
import com.rongkecloud.foundation.common.util.RKCloudLog;
import e10.C32685a;
import i10.C33771f;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.webrtc.C38783e0;
import org.webrtc.CandidatePairChangeEvent;
import org.webrtc.DataChannel;
import org.webrtc.EglBase;
import org.webrtc.IceCandidate;
import org.webrtc.Logging;
import org.webrtc.MediaConstraints;
import org.webrtc.MediaStream;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.SessionDescription;
import org.webrtc.StatsObserver;
import org.webrtc.StatsReport;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;
import org.webrtc.audio.AudioDeviceModuleAndroid;
import org.webrtc.voiceengine.WebRtcAudioManager;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class PeerConnectionClient {
    private static final String AUDIO_AUTO_GAIN_CONTROL_CONSTRAINT = "googAutoGainControl";
    private static final String AUDIO_CODEC_ISAC = "ISAC";
    private static final String AUDIO_CODEC_OPUS = "opus";
    private static final String AUDIO_CODEC_PARAM_BITRATE = "maxaveragebitrate";
    private static final String AUDIO_ECHO_CANCELLATION_CONSTRAINT = "googEchoCancellation";
    private static final String AUDIO_HIGH_PASS_FILTER_CONSTRAINT = "googHighpassFilter";
    private static final String AUDIO_NOISE_SUPPRESSION_CONSTRAINT = "googNoiseSuppression";
    public static final String AUDIO_TRACK_ID = "ARDAMSa0";
    private static final String DTLS_SRTP_KEY_AGREEMENT_CONSTRAINT = "DtlsSrtpKeyAgreement";
    private static final String FIELD_TRIAL_AUTOMATIC_RESIZE = "WebRTC-MediaCodecVideoEncoder-AutomaticResize/Enabled/";
    private static final int HD_VIDEO_HEIGHT = 720;
    private static final int HD_VIDEO_WIDTH = 1280;
    private static final int MAX_VIDEO_FPS = 30;
    private static final String MAX_VIDEO_FPS_CONSTRAINT = "maxFrameRate";
    private static final int MAX_VIDEO_HEIGHT = 1280;
    private static final String MAX_VIDEO_HEIGHT_CONSTRAINT = "maxHeight";
    private static final int MAX_VIDEO_WIDTH = 1280;
    private static final String MAX_VIDEO_WIDTH_CONSTRAINT = "maxWidth";
    private static final String MIN_VIDEO_FPS_CONSTRAINT = "minFrameRate";
    private static final String MIN_VIDEO_HEIGHT_CONSTRAINT = "minHeight";
    private static final String MIN_VIDEO_WIDTH_CONSTRAINT = "minWidth";
    private static final String TAG = "PCRTCClient";
    private static final String VIDEO_CODEC_H264 = "H264";
    private static final String VIDEO_CODEC_PARAM_MAX_BITRATE = "x-google-max-bitrate";
    private static final String VIDEO_CODEC_PARAM_MAX_QUANTIZATION = "x-google-max-quantization";
    private static final String VIDEO_CODEC_PARAM_MIN_BITRATE = "x-google-min-bitrate";
    private static final String VIDEO_CODEC_PARAM_START_BITRATE = "x-google-start-bitrate";
    private static final String VIDEO_CODEC_VP8 = "VP8";
    private static final String VIDEO_CODEC_VP9 = "VP9";
    private static final int VIDEO_MAX_BITRATE = 700;
    private static final int VIDEO_MIN_BITRATE = 200;
    private static final int VIDEO_START_BITRATE = 300;
    public static final String VIDEO_TRACK_ID = "ARDAMSv0";
    private static final PeerConnectionClient instance = new PeerConnectionClient();
    AudioDeviceModuleAndroid adm;
    private ParcelFileDescriptor aecDumpFileDescriptor;
    private MediaConstraints audioConstraints;
    private PeerConnectionEvents events;
    private final LooperExecutor executor;
    private PeerConnectionFactory factory;
    private boolean isError;
    private boolean isInitiator;
    private SessionDescription localSdp;
    private VideoTrack localVideoTrack;
    private MediaStream mediaStream;
    private int numberOfCameras;
    private MediaConstraints pcConstraints;
    private final PCObserver pcObserver;
    private PeerConnection peerConnection;
    private PeerConnectionParameters peerConnectionParameters;
    private boolean preferIsac;
    private String preferredVideoCodec;
    private LinkedList<IceCandidate> queuedRemoteCandidates;
    private VideoTrack remoteVideoTrack;
    private boolean renderVideo;
    C33771f rkAudioTrack;
    private MediaConstraints sdpMediaConstraints;
    private final SDPObserver sdpObserver;
    private SignalingParameters signalingParameters;
    private Timer statsTimer;
    private boolean videoCallEnabled;
    private MediaConstraints videoConstraints;
    private VideoSource videoSource;
    private boolean videoSourceStopped;
    private PeerConnectionFactory.Options options = null;
    private boolean isRestartIce = false;
    private AtomicBoolean isWorking = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PCObserver implements PeerConnection.Observer {
        private PCObserver() {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onAddStream(final MediaStream mediaStream) {
            PeerConnectionClient.this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.PCObserver.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (PeerConnectionClient.this.peerConnection != null && !PeerConnectionClient.this.isError) {
                        if (mediaStream.audioTracks.size() <= 1 && mediaStream.videoTracks.size() <= 1) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        PeerConnectionClient.this.reportError("Weird-looking stream: " + mediaStream);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onDataChannel(DataChannel dataChannel) {
            PeerConnectionClient.this.reportError("AppRTC doesn't use data channels, but got: " + dataChannel.label() + " anyway!");
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceCandidate(final IceCandidate iceCandidate) {
            PeerConnectionClient.this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.PCObserver.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    PeerConnectionClient.this.events.onIceCandidate(iceCandidate);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceConnectionChange(final PeerConnection.IceConnectionState iceConnectionState) {
            PeerConnectionClient.this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.PCObserver.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    RKCloudLog.m121524d(PeerConnectionClient.TAG, "IceConnectionState: " + iceConnectionState);
                    PeerConnection.IceConnectionState iceConnectionState2 = iceConnectionState;
                    if (iceConnectionState2 == PeerConnection.IceConnectionState.CONNECTED) {
                        PeerConnectionClient.this.events.onIceConnected();
                    } else if (iceConnectionState2 == PeerConnection.IceConnectionState.DISCONNECTED) {
                        PeerConnectionClient.this.events.onIceDisconnected();
                    } else if (iceConnectionState2 == PeerConnection.IceConnectionState.FAILED) {
                        PeerConnectionClient.this.reportError("ICE connection failed.");
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceConnectionReceivingChange(boolean z11) {
            RKCloudLog.m121524d(PeerConnectionClient.TAG, "IceConnectionReceiving changed to " + z11);
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceGatheringChange(final PeerConnection.IceGatheringState iceGatheringState) {
            RKCloudLog.m121524d(PeerConnectionClient.TAG, "IceGatheringState: " + iceGatheringState);
            PeerConnectionClient.this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.PCObserver.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    PeerConnectionClient.this.events.onIceGatheringStateChange(iceGatheringState);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onRemoveStream(MediaStream mediaStream) {
            PeerConnectionClient.this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.PCObserver.5
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    PeerConnectionClient.this.remoteVideoTrack = null;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onSignalingChange(PeerConnection.SignalingState signalingState) {
            RKCloudLog.m121524d(PeerConnectionClient.TAG, "SignalingState: " + signalingState);
        }

        @Override // org.webrtc.PeerConnection.Observer
        public /* synthetic */ void onConnectionChange(PeerConnection.PeerConnectionState peerConnectionState) {
            C38783e0.m158553a(this, peerConnectionState);
        }

        @Override // org.webrtc.PeerConnection.Observer
        public /* synthetic */ void onSelectedCandidatePairChanged(CandidatePairChangeEvent candidatePairChangeEvent) {
            C38783e0.m158554b(this, candidatePairChangeEvent);
        }

        @Override // org.webrtc.PeerConnection.Observer
        public /* synthetic */ void onStandardizedIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState) {
            C38783e0.m158555c(this, iceConnectionState);
        }

        @Override // org.webrtc.PeerConnection.Observer
        public /* synthetic */ void onTrack(RtpTransceiver rtpTransceiver) {
            C38783e0.m158556d(this, rtpTransceiver);
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onRenegotiationNeeded() {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceCandidatesRemoved(IceCandidate[] iceCandidateArr) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onAddTrack(RtpReceiver rtpReceiver, MediaStream[] mediaStreamArr) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SDPObserver implements SdpObserver {
        private SDPObserver() {
        }

        @Override // org.webrtc.SdpObserver
        public void onCreateFailure(String str) {
            PeerConnectionClient.this.reportError("createSDP error: " + str);
        }

        @Override // org.webrtc.SdpObserver
        public void onCreateSuccess(SessionDescription sessionDescription) {
            if (PeerConnectionClient.this.localSdp != null) {
                PeerConnectionClient.this.reportError("Multiple SDP create.");
                return;
            }
            RKCloudLog.m121524d(PeerConnectionClient.TAG, "onCreateSuccess " + sessionDescription.type + ", sdp=" + sessionDescription.description);
            String strPreferCodec = sessionDescription.description;
            if (PeerConnectionClient.this.preferIsac) {
                strPreferCodec = PeerConnectionClient.preferCodec(strPreferCodec, PeerConnectionClient.AUDIO_CODEC_ISAC, true);
            }
            if (PeerConnectionClient.this.videoCallEnabled) {
                strPreferCodec = PeerConnectionClient.preferCodec(strPreferCodec, PeerConnectionClient.this.preferredVideoCodec, false);
            }
            final SessionDescription sessionDescription2 = new SessionDescription(sessionDescription.type, strPreferCodec);
            PeerConnectionClient.this.localSdp = sessionDescription2;
            PeerConnectionClient.this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.SDPObserver.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (PeerConnectionClient.this.peerConnection != null && !PeerConnectionClient.this.isError) {
                        RKCloudLog.m121524d(PeerConnectionClient.TAG, "Set local SDP from " + sessionDescription2.type + ", sdp=" + sessionDescription2.description);
                        PeerConnectionClient.this.peerConnection.setLocalDescription(PeerConnectionClient.this.sdpObserver, sessionDescription2);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // org.webrtc.SdpObserver
        public void onSetFailure(String str) {
            PeerConnectionClient.this.reportError("setSDP error: " + str);
        }

        @Override // org.webrtc.SdpObserver
        public void onSetSuccess() {
            PeerConnectionClient.this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.SDPObserver.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (PeerConnectionClient.this.peerConnection != null && !PeerConnectionClient.this.isError) {
                        if (PeerConnectionClient.this.isInitiator) {
                            if (PeerConnectionClient.this.peerConnection.getRemoteDescription() == null) {
                                RKCloudLog.m121524d(PeerConnectionClient.TAG, "Local SDP set succesfully");
                                PeerConnectionClient.this.events.onLocalDescription(PeerConnectionClient.this.localSdp);
                            } else if (PeerConnectionClient.this.isRestartIce) {
                                PeerConnectionClient.this.isRestartIce = false;
                                RKCloudLog.m121524d(PeerConnectionClient.TAG, "Local SDP set succesfully ICE RESTART");
                                PeerConnectionClient.this.events.onLocalDescription(PeerConnectionClient.this.localSdp);
                            } else {
                                RKCloudLog.m121524d(PeerConnectionClient.TAG, "Remote SDP set succesfully");
                                PeerConnectionClient.this.drainCandidates();
                            }
                        } else if (PeerConnectionClient.this.peerConnection.getLocalDescription() != null) {
                            RKCloudLog.m121524d(PeerConnectionClient.TAG, "Local SDP set succesfully");
                            PeerConnectionClient.this.events.onLocalDescription(PeerConnectionClient.this.localSdp);
                            PeerConnectionClient.this.drainCandidates();
                        } else {
                            RKCloudLog.m121524d(PeerConnectionClient.TAG, "Remote SDP set succesfully");
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String setStartBitrate(String str, boolean z11, String str2, int i11, String str3) {
        boolean z12;
        String strGroup;
        String[] strArrSplit = str2.split("\r\n");
        Pattern patternCompile = Pattern.compile("^a=rtpmap:(\\d+) " + str + "(/\\d+)+[\r]?$");
        int i12 = 0;
        while (true) {
            z12 = true;
            if (i12 >= strArrSplit.length) {
                i12 = -1;
                strGroup = null;
                break;
            }
            Matcher matcher = patternCompile.matcher(strArrSplit[i12]);
            if (matcher.matches()) {
                strGroup = matcher.group(1);
                break;
            }
            i12++;
        }
        if (strGroup == null) {
            RKCloudLog.m121529w(TAG, "No rtpmap for " + str + " codec");
            return str2;
        }
        RKCloudLog.m121524d(TAG, "Found " + str + " rtpmap " + strGroup + " at " + strArrSplit[i12]);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("^a=fmtp:");
        sb2.append(strGroup);
        sb2.append(" \\w+=\\d+.*[\r]?$");
        Pattern patternCompile2 = Pattern.compile(sb2.toString());
        int i13 = 0;
        while (true) {
            if (i13 >= strArrSplit.length) {
                z12 = false;
                break;
            }
            if (patternCompile2.matcher(strArrSplit[i13]).matches()) {
                RKCloudLog.m121524d(TAG, "Found " + str + " " + strArrSplit[i13]);
                if (z11) {
                    strArrSplit[i13] = strArrSplit[i13] + "; " + str3 + "=" + i11;
                } else {
                    strArrSplit[i13] = strArrSplit[i13] + "; " + str3 + "=" + (i11 * 1000);
                }
                RKCloudLog.m121524d(TAG, "Update remote SDP line: " + strArrSplit[i13]);
            } else {
                i13++;
            }
        }
        StringBuilder sb3 = new StringBuilder();
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            sb3.append(strArrSplit[i14]);
            sb3.append("\r\n");
            if (!z12 && i14 == i12) {
                String str4 = z11 ? "a=fmtp:" + strGroup + " " + str3 + "=" + i11 : "a=fmtp:" + strGroup + " " + str3 + "=" + (i11 * 1000);
                RKCloudLog.m121524d(TAG, "Add remote SDP line: " + str4);
                sb3.append(str4);
                sb3.append("\r\n");
            }
        }
        return sb3.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeInternal() {
        RKCloudLog.m121527i(TAG, "--start_closeInternal--");
        synchronized (this.isWorking) {
            try {
                if (!this.isWorking.get()) {
                    RKCloudLog.m121529w(TAG, "--closeInternal do nothing ,because was closed.");
                    return;
                }
                this.isWorking.set(false);
                AudioDeviceModuleAndroid audioDeviceModuleAndroid = this.adm;
                if (audioDeviceModuleAndroid != null) {
                    audioDeviceModuleAndroid.stopRecording();
                    C32685a.m132894e().mo132921i();
                    this.rkAudioTrack.m136734l();
                }
                if (this.factory != null) {
                    Objects.requireNonNull(this.peerConnectionParameters);
                }
                RKCloudLog.m121527i(TAG, "Closing peer connection.");
                Timer timer = this.statsTimer;
                if (timer != null) {
                    timer.cancel();
                    this.statsTimer = null;
                }
                PeerConnection peerConnection = this.peerConnection;
                if (peerConnection != null) {
                    peerConnection.dispose();
                    this.peerConnection = null;
                }
                RKCloudLog.m121527i(TAG, "Closing video source.");
                VideoSource videoSource = this.videoSource;
                if (videoSource != null) {
                    videoSource.dispose();
                    this.videoSource = null;
                }
                RKCloudLog.m121527i(TAG, "Closing peer connection factory.");
                PeerConnectionFactory peerConnectionFactory = this.factory;
                if (peerConnectionFactory != null) {
                    peerConnectionFactory.dispose();
                    this.factory = null;
                }
                this.options = null;
                this.isRestartIce = false;
                RKCloudLog.m121527i(TAG, "Closing peer connection done.");
                PeerConnectionFactory.stopInternalTracingCapture();
                PeerConnectionFactory.shutdownInternalTracer();
                this.events.onPeerConnectionClosed();
                RKCloudLog.m121527i(TAG, "--end_closeInternal--");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createMediaConstraintsInternal() {
        MediaConstraints mediaConstraints = new MediaConstraints();
        this.pcConstraints = mediaConstraints;
        mediaConstraints.optional.add(new MediaConstraints.KeyValuePair(DTLS_SRTP_KEY_AGREEMENT_CONSTRAINT, C40111a.f146200j));
        this.audioConstraints = new MediaConstraints();
        Objects.requireNonNull(this.peerConnectionParameters);
        MediaConstraints mediaConstraints2 = new MediaConstraints();
        this.sdpMediaConstraints = mediaConstraints2;
        mediaConstraints2.mandatory.add(new MediaConstraints.KeyValuePair("OfferToReceiveAudio", C40111a.f146200j));
        if (this.videoCallEnabled) {
            this.sdpMediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("OfferToReceiveVideo", C40111a.f146200j));
        } else {
            this.sdpMediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("OfferToReceiveVideo", "false"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createPeerConnectionInternal(EglBase.Context context) {
        if (this.factory == null || this.isError) {
            RKCloudLog.m121525e(TAG, "Peerconnection factory is not created");
            return;
        }
        RKCloudLog.m121524d(TAG, "Create peer connection.");
        RKCloudLog.m121524d(TAG, "PCConstraints: " + this.pcConstraints.toString());
        if (this.videoConstraints != null) {
            RKCloudLog.m121524d(TAG, "VideoConstraints: " + this.videoConstraints.toString());
        }
        this.queuedRemoteCandidates = new LinkedList<>();
        PeerConnection.RTCConfiguration rTCConfiguration = new PeerConnection.RTCConfiguration(this.signalingParameters.iceServers);
        rTCConfiguration.tcpCandidatePolicy = PeerConnection.TcpCandidatePolicy.DISABLED;
        rTCConfiguration.bundlePolicy = PeerConnection.BundlePolicy.BALANCED;
        rTCConfiguration.rtcpMuxPolicy = PeerConnection.RtcpMuxPolicy.NEGOTIATE;
        rTCConfiguration.keyType = PeerConnection.KeyType.ECDSA;
        rTCConfiguration.iceTransportsType = PeerConnection.IceTransportsType.ALL;
        this.peerConnection = this.factory.createPeerConnection(rTCConfiguration, this.pcConstraints, this.pcObserver);
        this.isInitiator = false;
        MediaStream mediaStreamCreateLocalMediaStream = this.factory.createLocalMediaStream("ARDAMS");
        this.mediaStream = mediaStreamCreateLocalMediaStream;
        PeerConnectionFactory peerConnectionFactory = this.factory;
        mediaStreamCreateLocalMediaStream.addTrack(peerConnectionFactory.createAudioTrack(AUDIO_TRACK_ID, peerConnectionFactory.createAudioSource(this.audioConstraints)));
        this.peerConnection.addStream(this.mediaStream);
        Objects.requireNonNull(this.peerConnectionParameters);
        RKCloudLog.m121524d(TAG, "Peer connection created.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void drainCandidates() {
        if (this.queuedRemoteCandidates != null) {
            RKCloudLog.m121524d(TAG, "Add " + this.queuedRemoteCandidates.size() + " remote candidates");
            Iterator<IceCandidate> it = this.queuedRemoteCandidates.iterator();
            while (it.hasNext()) {
                IceCandidate next = it.next();
                RKCloudLog.m121524d(TAG, "Index : " + next.sdpMLineIndex + ", mid : " + next.sdpMid + ", sdp " + next.sdp);
                this.peerConnection.addIceCandidate(next);
            }
            this.queuedRemoteCandidates = null;
        }
    }

    public static PeerConnectionClient getInstance() {
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getStats() {
        PeerConnection peerConnection = this.peerConnection;
        if (peerConnection == null || this.isError || peerConnection.getStats(new StatsObserver() { // from class: org.appspot.apprtc.PeerConnectionClient.4
            @Override // org.webrtc.StatsObserver
            public void onComplete(StatsReport[] statsReportArr) {
                PeerConnectionClient.this.events.onPeerConnectionStatsReady(statsReportArr);
            }
        }, null)) {
            return;
        }
        RKCloudLog.m121525e(TAG, "getStats() returns false!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String preferCodec(String str, String str2, boolean z11) {
        String[] strArrSplit = str.split("\r\n");
        Pattern patternCompile = Pattern.compile("^a=rtpmap:(\\d+) " + str2 + "(/\\d+)+[\r]?$");
        String str3 = z11 ? "m=audio " : "m=video ";
        String strGroup = null;
        int i11 = -1;
        for (int i12 = 0; i12 < strArrSplit.length && (i11 == -1 || strGroup == null); i12++) {
            if (strArrSplit[i12].startsWith(str3)) {
                i11 = i12;
            } else {
                Matcher matcher = patternCompile.matcher(strArrSplit[i12]);
                if (matcher.matches()) {
                    strGroup = matcher.group(1);
                }
            }
        }
        if (i11 == -1) {
            RKCloudLog.m121529w(TAG, "No " + str3 + " line, so can't prefer " + str2);
            return str;
        }
        if (strGroup == null) {
            RKCloudLog.m121529w(TAG, "No rtpmap for " + str2);
            return str;
        }
        RKCloudLog.m121524d(TAG, "Found " + str2 + " rtpmap " + strGroup + ", prefer at " + strArrSplit[i11]);
        String[] strArrSplit2 = strArrSplit[i11].split(" ");
        if (strArrSplit2.length > 3) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArrSplit2[0]);
            sb2.append(" ");
            sb2.append(strArrSplit2[1]);
            sb2.append(" ");
            sb2.append(strArrSplit2[2]);
            sb2.append(" ");
            sb2.append(strGroup);
            for (int i13 = 3; i13 < strArrSplit2.length; i13++) {
                if (!strArrSplit2[i13].equals(strGroup)) {
                    sb2.append(" ");
                    sb2.append(strArrSplit2[i13]);
                }
            }
            strArrSplit[i11] = sb2.toString();
            RKCloudLog.m121524d(TAG, "Change media description: " + strArrSplit[i11]);
        } else {
            RKCloudLog.m121525e(TAG, "Wrong SDP media description format: " + strArrSplit[i11]);
        }
        StringBuilder sb3 = new StringBuilder();
        for (String str4 : strArrSplit) {
            sb3.append(str4);
            sb3.append("\r\n");
        }
        return sb3.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportError(final String str) {
        RKCloudLog.m121527i(TAG, "Peerconnection error: " + str);
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.15
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!PeerConnectionClient.this.isError) {
                    PeerConnectionClient.this.events.onPeerConnectionError(str);
                    PeerConnectionClient.this.isError = true;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void addRemoteIceCandidate(final IceCandidate iceCandidate) {
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.10
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RKCloudLog.m121527i(PeerConnectionClient.TAG, "--addRemoteIceCandidate--");
                if (PeerConnectionClient.this.peerConnection != null && !PeerConnectionClient.this.isError) {
                    if (PeerConnectionClient.this.queuedRemoteCandidates != null) {
                        RKCloudLog.m121527i(PeerConnectionClient.TAG, "--addRemoteIceCandidate--LinkedList--");
                        PeerConnectionClient.this.queuedRemoteCandidates.add(iceCandidate);
                    } else {
                        RKCloudLog.m121527i(PeerConnectionClient.TAG, "--addRemoteIceCandidate---add----" + iceCandidate.sdp);
                        PeerConnectionClient.this.peerConnection.addIceCandidate(iceCandidate);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void changeCaptureFormat(final int i11, final int i12, final int i13) {
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.17
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PeerConnectionClient.this.changeCaptureFormatInternal(i11, i12, i13);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void close() {
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PeerConnectionClient.this.closeInternal();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void createAnswer() {
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.9
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (PeerConnectionClient.this.peerConnection != null && !PeerConnectionClient.this.isError) {
                    RKCloudLog.m121524d(PeerConnectionClient.TAG, "PC create ANSWER");
                    PeerConnectionClient.this.isInitiator = false;
                    PeerConnectionClient.this.peerConnection.createAnswer(PeerConnectionClient.this.sdpObserver, PeerConnectionClient.this.sdpMediaConstraints);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void createOffer() {
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.8
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (PeerConnectionClient.this.peerConnection != null && !PeerConnectionClient.this.isError) {
                    RKCloudLog.m121524d(PeerConnectionClient.TAG, "PC Create OFFER");
                    PeerConnectionClient.this.isInitiator = true;
                    PeerConnectionClient.this.peerConnection.createOffer(PeerConnectionClient.this.sdpObserver, PeerConnectionClient.this.sdpMediaConstraints);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void createPeerConnection(final EglBase.Context context, SignalingParameters signalingParameters) {
        if (this.peerConnectionParameters == null) {
            RKCloudLog.m121525e(TAG, "Creating peer connection without initializing factory.");
        } else {
            this.signalingParameters = signalingParameters;
            this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    PeerConnectionClient.this.createMediaConstraintsInternal();
                    PeerConnectionClient.this.createPeerConnectionInternal(context);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    public void createPeerConnectionFactory(final Context context, PeerConnectionParameters peerConnectionParameters, PeerConnectionEvents peerConnectionEvents) {
        synchronized (this.isWorking) {
            this.isWorking.set(true);
        }
        this.peerConnectionParameters = peerConnectionParameters;
        this.events = peerConnectionEvents;
        this.videoCallEnabled = peerConnectionParameters.videoCallEnabled;
        this.factory = null;
        this.peerConnection = null;
        this.preferIsac = false;
        this.videoSourceStopped = false;
        this.isError = false;
        this.queuedRemoteCandidates = null;
        this.localSdp = null;
        this.mediaStream = null;
        this.renderVideo = true;
        this.localVideoTrack = null;
        this.remoteVideoTrack = null;
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PeerConnectionClient.this.createPeerConnectionFactoryInternal(context);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void enableStatsEvents(boolean z11, long j11) {
        if (!z11) {
            Timer timer = this.statsTimer;
            if (timer != null) {
                timer.cancel();
                this.statsTimer = null;
                return;
            }
            return;
        }
        try {
            Timer timer2 = this.statsTimer;
            if (timer2 != null) {
                timer2.cancel();
            }
            Timer timer3 = new Timer();
            this.statsTimer = timer3;
            timer3.schedule(new TimerTask() { // from class: org.appspot.apprtc.PeerConnectionClient.5
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    PeerConnectionClient.this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.5.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            PeerConnectionClient.this.getStats();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
            }, 0L, j11);
        } catch (Exception e11) {
            RKCloudLog.m121526e(TAG, "Can not schedule statistics timer", e11);
        }
    }

    public void iceRestart() {
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.7
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (PeerConnectionClient.this.peerConnection != null && !PeerConnectionClient.this.isError) {
                    RKCloudLog.m121524d(PeerConnectionClient.TAG, "PC ICE Restart Create OFFER");
                    PeerConnectionClient.this.localSdp = null;
                    PeerConnectionClient.this.isInitiator = true;
                    PeerConnectionClient.this.isRestartIce = true;
                    PeerConnectionClient.this.sdpMediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("IceRestart", C40111a.f146200j));
                    PeerConnectionClient.this.peerConnection.createOffer(PeerConnectionClient.this.sdpObserver, PeerConnectionClient.this.sdpMediaConstraints);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public boolean isHDVideo() throws NumberFormatException {
        if (!this.videoCallEnabled) {
            return false;
        }
        int i11 = 0;
        int i12 = 0;
        for (MediaConstraints.KeyValuePair keyValuePair : this.videoConstraints.mandatory) {
            if (keyValuePair.getKey().equals(MIN_VIDEO_WIDTH_CONSTRAINT)) {
                try {
                    i11 = Integer.parseInt(keyValuePair.getValue());
                } catch (NumberFormatException unused) {
                    RKCloudLog.m121525e(TAG, "Can not parse video width from video constraints");
                }
            } else if (keyValuePair.getKey().equals(MIN_VIDEO_HEIGHT_CONSTRAINT)) {
                try {
                    i12 = Integer.parseInt(keyValuePair.getValue());
                } catch (NumberFormatException unused2) {
                    RKCloudLog.m121525e(TAG, "Can not parse video height from video constraints");
                }
            }
        }
        return i11 * i12 >= 921600;
    }

    public boolean isVideoCallEnabled() {
        return this.videoCallEnabled;
    }

    public void muteMedia(final boolean z11, final int i11) {
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.12
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                boolean z12 = !z11;
                int i12 = i11;
                if (i12 != 1) {
                    if (i12 == 2 && !PeerConnectionClient.this.mediaStream.videoTracks.isEmpty() && PeerConnectionClient.this.mediaStream.videoTracks.get(0).enabled() != z12) {
                        PeerConnectionClient.this.mediaStream.videoTracks.get(0).setEnabled(z12);
                    }
                } else if (!PeerConnectionClient.this.mediaStream.audioTracks.isEmpty() && PeerConnectionClient.this.mediaStream.audioTracks.get(0).enabled() != z12) {
                    PeerConnectionClient.this.mediaStream.audioTracks.get(0).setEnabled(z12);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void setPeerConnectionFactoryOptions(PeerConnectionFactory.Options options) {
        this.options = options;
    }

    public void setRemoteDescription(final SessionDescription sessionDescription) {
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.11
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (PeerConnectionClient.this.peerConnection != null && !PeerConnectionClient.this.isError) {
                    String startBitrate = sessionDescription.description;
                    if (PeerConnectionClient.this.preferIsac) {
                        startBitrate = PeerConnectionClient.preferCodec(startBitrate, PeerConnectionClient.AUDIO_CODEC_ISAC, true);
                    }
                    if (PeerConnectionClient.this.videoCallEnabled) {
                        startBitrate = PeerConnectionClient.preferCodec(startBitrate, PeerConnectionClient.this.preferredVideoCodec, false);
                    }
                    if (PeerConnectionClient.this.videoCallEnabled) {
                        startBitrate = PeerConnectionClient.setStartBitrate(PeerConnectionClient.VIDEO_CODEC_H264, true, PeerConnectionClient.setStartBitrate(PeerConnectionClient.VIDEO_CODEC_H264, true, PeerConnectionClient.setStartBitrate(PeerConnectionClient.VIDEO_CODEC_H264, true, PeerConnectionClient.setStartBitrate(PeerConnectionClient.VIDEO_CODEC_VP9, true, PeerConnectionClient.setStartBitrate(PeerConnectionClient.VIDEO_CODEC_VP9, true, PeerConnectionClient.setStartBitrate(PeerConnectionClient.VIDEO_CODEC_VP9, true, PeerConnectionClient.setStartBitrate(PeerConnectionClient.VIDEO_CODEC_VP8, true, PeerConnectionClient.setStartBitrate(PeerConnectionClient.VIDEO_CODEC_VP8, true, PeerConnectionClient.setStartBitrate(PeerConnectionClient.VIDEO_CODEC_VP8, true, startBitrate, 300, PeerConnectionClient.VIDEO_CODEC_PARAM_START_BITRATE), 200, PeerConnectionClient.VIDEO_CODEC_PARAM_MIN_BITRATE), 700, PeerConnectionClient.VIDEO_CODEC_PARAM_MAX_BITRATE), 300, PeerConnectionClient.VIDEO_CODEC_PARAM_START_BITRATE), 200, PeerConnectionClient.VIDEO_CODEC_PARAM_MIN_BITRATE), 700, PeerConnectionClient.VIDEO_CODEC_PARAM_MAX_BITRATE), 300, PeerConnectionClient.VIDEO_CODEC_PARAM_START_BITRATE), 200, PeerConnectionClient.VIDEO_CODEC_PARAM_MIN_BITRATE), 700, PeerConnectionClient.VIDEO_CODEC_PARAM_MAX_BITRATE);
                    }
                    if (PeerConnectionClient.this.peerConnectionParameters.audioStartBitrate > 0) {
                        startBitrate = PeerConnectionClient.setStartBitrate(PeerConnectionClient.AUDIO_CODEC_OPUS, false, startBitrate, PeerConnectionClient.this.peerConnectionParameters.audioStartBitrate);
                    }
                    RKCloudLog.m121524d(PeerConnectionClient.TAG, "Set remote SDP.");
                    PeerConnectionClient.this.peerConnection.setRemoteDescription(PeerConnectionClient.this.sdpObserver, new SessionDescription(sessionDescription.type, startBitrate));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void setVideoEnabled(final boolean z11) {
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PeerConnectionClient.this.renderVideo = z11;
                if (PeerConnectionClient.this.localVideoTrack != null) {
                    PeerConnectionClient.this.localVideoTrack.setEnabled(PeerConnectionClient.this.renderVideo);
                }
                if (PeerConnectionClient.this.remoteVideoTrack != null) {
                    PeerConnectionClient.this.remoteVideoTrack.setEnabled(PeerConnectionClient.this.renderVideo);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void startVideoSource() {
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.14
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (PeerConnectionClient.this.videoSource != null && PeerConnectionClient.this.videoSourceStopped) {
                    RKCloudLog.m121524d(PeerConnectionClient.TAG, "Restart video source.");
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void stopVideoSource() {
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.13
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (PeerConnectionClient.this.videoSource != null && !PeerConnectionClient.this.videoSourceStopped) {
                    RKCloudLog.m121524d(PeerConnectionClient.TAG, "Stop video source.");
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void switchCamera() {
        this.executor.execute(new Runnable() { // from class: org.appspot.apprtc.PeerConnectionClient.16
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PeerConnectionClient.this.switchCameraInternal();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private PeerConnectionClient() {
        this.pcObserver = new PCObserver();
        this.sdpObserver = new SDPObserver();
        LooperExecutor looperExecutor = new LooperExecutor();
        this.executor = looperExecutor;
        looperExecutor.setName("rk_native_engine_thread");
        looperExecutor.requestStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createPeerConnectionFactoryInternal(Context context) {
        String str;
        PeerConnectionFactory.initialize(PeerConnectionFactory.InitializationOptions.builder(context).setFieldTrials(null).setEnableInternalTracer(true).setNativeLibraryName("rkrtcmsclient_android").setInjectableLogger(null, Logging.Severity.LS_INFO).createInitializationOptions());
        Objects.requireNonNull(this.peerConnectionParameters);
        RKCloudLog.m121524d(TAG, "Create peer connection factory. Use video: " + this.peerConnectionParameters.videoCallEnabled);
        this.isError = false;
        PeerConnectionFactory.initializeFieldTrials(FIELD_TRIAL_AUTOMATIC_RESIZE);
        this.preferredVideoCodec = VIDEO_CODEC_VP8;
        if (this.videoCallEnabled && (str = this.peerConnectionParameters.videoCodec) != null) {
            if (str.equals(VIDEO_CODEC_VP9)) {
                this.preferredVideoCodec = VIDEO_CODEC_VP9;
            } else if (this.peerConnectionParameters.videoCodec.equals(VIDEO_CODEC_H264)) {
                this.preferredVideoCodec = VIDEO_CODEC_H264;
            }
        }
        RKCloudLog.m121524d(TAG, "Pereferred video codec: " + this.preferredVideoCodec);
        this.preferIsac = false;
        String str2 = this.peerConnectionParameters.audioCodec;
        if (str2 != null && str2.equals(AUDIO_CODEC_ISAC)) {
            this.preferIsac = true;
        }
        Objects.requireNonNull(this.peerConnectionParameters);
        RKCloudLog.m121524d(TAG, "Allow OpenSL ES audio if device supports it");
        WebRtcAudioManager.setBlacklistDeviceForOpenSLESUsage(false);
        C32685a.m132899j(context);
        C32685a.m132894e().mo132913c(context);
        this.adm = AudioDeviceModuleAndroid.builder(context).setCaptureCallback(C32685a.m132894e()).createAudioDeviceModule();
        this.factory = PeerConnectionFactory.builder().setAudioDeviceModule(this.adm).createPeerConnectionFactory();
        C33771f c33771f = new C33771f(context);
        this.rkAudioTrack = c33771f;
        this.adm.setAudioRender(c33771f);
        this.rkAudioTrack.m136733k();
        if (!this.adm.startRecording()) {
            this.adm.startRecording();
        }
        RKCloudLog.m121524d(TAG, "Peer connection factory created.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchCameraInternal() {
    }

    public void setCamera(int i11) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String setStartBitrate(String str, boolean z11, String str2, int i11) {
        boolean z12;
        String strGroup;
        String[] strArrSplit = str2.split("\r\n");
        Pattern patternCompile = Pattern.compile("^a=rtpmap:(\\d+) " + str + "(/\\d+)+[\r]?$");
        int i12 = 0;
        while (true) {
            z12 = true;
            if (i12 >= strArrSplit.length) {
                i12 = -1;
                strGroup = null;
                break;
            }
            Matcher matcher = patternCompile.matcher(strArrSplit[i12]);
            if (matcher.matches()) {
                strGroup = matcher.group(1);
                break;
            }
            i12++;
        }
        if (strGroup == null) {
            RKCloudLog.m121529w(TAG, "No rtpmap for " + str + " codec");
            return str2;
        }
        RKCloudLog.m121524d(TAG, "Found " + str + " rtpmap " + strGroup + " at " + strArrSplit[i12]);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("^a=fmtp:");
        sb2.append(strGroup);
        sb2.append(" \\w+=\\d+.*[\r]?$");
        Pattern patternCompile2 = Pattern.compile(sb2.toString());
        int i13 = 0;
        while (true) {
            if (i13 >= strArrSplit.length) {
                z12 = false;
                break;
            }
            if (patternCompile2.matcher(strArrSplit[i13]).matches()) {
                RKCloudLog.m121524d(TAG, "Found " + str + " " + strArrSplit[i13]);
                if (z11) {
                    strArrSplit[i13] = strArrSplit[i13] + "; x-google-start-bitrate=" + i11;
                } else {
                    strArrSplit[i13] = strArrSplit[i13] + "; maxaveragebitrate=" + (i11 * 1000);
                }
                RKCloudLog.m121524d(TAG, "Update remote SDP line: " + strArrSplit[i13]);
            } else {
                i13++;
            }
        }
        StringBuilder sb3 = new StringBuilder();
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            sb3.append(strArrSplit[i14]);
            sb3.append("\r\n");
            if (!z12 && i14 == i12) {
                String str3 = z11 ? "a=fmtp:" + strGroup + " " + VIDEO_CODEC_PARAM_START_BITRATE + "=" + i11 : "a=fmtp:" + strGroup + " " + AUDIO_CODEC_PARAM_BITRATE + "=" + (i11 * 1000);
                RKCloudLog.m121524d(TAG, "Add remote SDP line: " + str3);
                sb3.append(str3);
                sb3.append("\r\n");
            }
        }
        return sb3.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeCaptureFormatInternal(int i11, int i12, int i13) {
    }
}
