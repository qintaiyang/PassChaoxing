package com.rongke.jni.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.appspot.apprtc.PeerConnectionClient;
import org.webrtc.EglBase;
import org.webrtc.IceCandidate;
import org.webrtc.PeerConnection;
import org.webrtc.SurfaceViewRenderer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CallInfo {
    public static final int CAMERA_FACING_BACK = 0;
    public static final int CAMERA_FACING_FRONT = 1;
    private static int GLOBAL_CALL_NUM = 1;
    private static int GLOBAL_REG_NUM = 1;
    public String callId;
    public String called;
    public String callerId;
    public String callerPwd;
    public EglBase eglBase;
    public String ext;
    public String icePwd;
    public String iceServer;
    public String iceUser;
    public SurfaceViewRenderer localRender;
    public String localSdp;
    public volatile PeerConnectionClient peerConnectionClient;
    public SurfaceViewRenderer remoteRender;
    public String remoteSdp;
    public String signalServer;
    public CallState callState = CallState.CALL_FREE_STATE;
    public int regId = -1;
    public int veCallNo = -1;
    public PeerConnection.IceGatheringState iceGatheringState = PeerConnection.IceGatheringState.NEW;
    public boolean isCaller = false;
    public boolean isVideoCall = false;
    public boolean isReciveRegisterEvent = false;
    public int cameraId = 1;
    public WebRtcState webrtcState = WebRtcState.STATE_CLOSED;
    public int viedeoCaptureWidth = 640;
    public int viedeoCaptureHeight = 480;
    public int captureFrameRate = 15;
    public List<IceCandidate> reciveCandidates = new ArrayList();
    public List<IceCandidate> sendCandidates = new ArrayList();
    public Set<String> sipMessage = new HashSet();
    public String callerName = "";
    public String callerUid = "";
    public List<IceCandidate> ices = new ArrayList();
    public boolean rtcpConnection = true;
    public boolean netWorkChanged = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CallState {
        CALL_SETUP_STATE,
        CALL_FREE_STATE,
        CALL_CONNECTED_STATE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum WebRtcState {
        STATE_CONNECTED,
        STATE_CLOSING,
        STATE_CLOSED
    }

    public void clear() {
        this.regId = -1;
        this.veCallNo = -1;
        this.localSdp = null;
        this.remoteSdp = null;
        this.localRender = null;
        this.remoteRender = null;
        this.iceGatheringState = PeerConnection.IceGatheringState.NEW;
        this.iceServer = null;
        this.iceUser = null;
        this.icePwd = null;
        this.isCaller = false;
        this.isVideoCall = false;
        this.called = null;
        this.signalServer = null;
        this.ext = null;
        this.peerConnectionClient = null;
        this.eglBase = null;
        this.callId = null;
        this.callerId = null;
        this.callerPwd = null;
        this.isReciveRegisterEvent = false;
        this.cameraId = 1;
        this.callState = CallState.CALL_FREE_STATE;
        this.rtcpConnection = true;
        this.viedeoCaptureWidth = 640;
        this.viedeoCaptureHeight = 480;
        this.captureFrameRate = 15;
        this.reciveCandidates.clear();
        this.sendCandidates.clear();
        this.sipMessage.clear();
    }

    public static synchronized int getNextCallNo() {
        int i11;
        i11 = GLOBAL_CALL_NUM;
        GLOBAL_CALL_NUM = i11 + 1;
        return i11;
    }

    public static synchronized int getNextRegNo() {
        int i11;
        i11 = GLOBAL_REG_NUM;
        GLOBAL_REG_NUM = i11 + 1;
        return i11;
    }
}
