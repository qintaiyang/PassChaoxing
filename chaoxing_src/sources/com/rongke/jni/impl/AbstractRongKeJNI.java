package com.rongke.jni.impl;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongke.jni.RongKeJNI;
import com.rongke.jni.impl.CallInfo;
import com.rongke.sipjni.RongKeSipJNI;
import com.rongkecloud.foundation.common.util.LooperExecutor;
import com.rongkecloud.foundation.common.util.RKCloudLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.appspot.apprtc.PeerConnectionClient;
import org.appspot.apprtc.PeerConnectionParameters;
import org.appspot.apprtc.SignalingParameters;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.C38796j;
import org.webrtc.EglBase;
import org.webrtc.PeerConnection;
import org.webrtc.SessionDescription;
import org.webrtc.SurfaceViewRenderer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractRongKeJNI extends RongKeJNI implements RongKeSipJNI.StatusListener {
    protected Context context;
    protected RongKeJNI.StatusListener listener;
    protected LooperExecutor looperExecutor;
    protected ConnectionEvent peerConnectionEvent;
    protected RongKeSipJNI rongKeSipJni;
    protected String TAG = getClass().getSimpleName();
    protected AtomicBoolean isInit = new AtomicBoolean(false);
    protected CallInfo callInfo = new CallInfo();

    @Override // com.rongke.jni.RongKeJNI
    public int PreviewVideo(boolean z11, int i11, int i12) {
        return 0;
    }

    @Override // com.rongke.jni.RongKeJNI
    public int SetRotation(int i11) {
        return 0;
    }

    @Override // com.rongke.jni.RongKeJNI
    public void createAnswer(String str) {
        createAnswer(str, false);
    }

    @Override // com.rongke.jni.RongKeJNI
    public String getCallInfo(int i11) {
        return null;
    }

    @Override // com.rongke.jni.RongKeJNI
    public int getNetLevel(int i11) {
        return 0;
    }

    @Override // com.rongke.jni.RongKeJNI
    public String getNetStat(int i11) {
        return null;
    }

    @Override // com.rongke.jni.RongKeJNI
    public int register(String str, String str2, String str3, String str4) {
        return register(str, str2, str3, str4, 30);
    }

    @Override // com.rongke.jni.RongKeJNI
    public int setCodecFormat(int i11, int i12) {
        return 0;
    }

    @Override // com.rongke.jni.RongKeJNI
    public int setLayout(int i11) {
        return 0;
    }

    @Override // com.rongke.jni.RongKeJNI
    public void unregister(int i11) {
        if (i11 > -1) {
            RKCloudLog.m121527i(this.TAG, "--rk_unregister-" + this.callInfo.regId);
            this.rongKeSipJni.rk_unregister(i11);
            this.callInfo.regId = -1;
        }
        this.callInfo.callState = CallInfo.CallState.CALL_FREE_STATE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initializeVe() {
        synchronized (this.isInit) {
            try {
                if (this.rongKeSipJni == null) {
                    this.rongKeSipJni = RongKeSipJNI.getInstance();
                }
                if (!this.isInit.get()) {
                    this.isInit.set(true);
                    RKCloudLog.m121527i(this.TAG, "--rk_initialize-");
                    this.rongKeSipJni.rk_initialize(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private int register(String str, String str2, String str3, String str4, int i11) {
        RKCloudLog.m121527i(this.TAG, String.format("--register--callId : %s, uid : %s, pwd : %s, host : %s，keepalive : %d--", str, str2, str3, str4, Integer.valueOf(i11)));
        CallInfo callInfo = this.callInfo;
        callInfo.callId = str;
        callInfo.signalServer = str4;
        callInfo.callerId = str2;
        callInfo.callerPwd = str3;
        initializeVe();
        String[] strArrSplit = str4.split(Constants.COLON_SEPARATOR);
        CallInfo callInfo2 = this.callInfo;
        callInfo2.callState = CallInfo.CallState.CALL_SETUP_STATE;
        callInfo2.regId = this.rongKeSipJni.rk_register(str2, str3, i11, strArrSplit[0], Integer.parseInt(strArrSplit[1]), 1, 35);
        return this.callInfo.regId;
    }

    @Override // com.rongke.jni.RongKeJNI
    public int ConfigVideo(int i11, int i12, int i13, int i14) {
        CallInfo callInfo = this.callInfo;
        callInfo.viedeoCaptureWidth = i12;
        callInfo.viedeoCaptureHeight = i13;
        callInfo.captureFrameRate = i14;
        RKCloudLog.m121527i(this.TAG, String.format("--ConfigVideo--width : %d, height : %d, rate : %d", Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)));
        return 0;
    }

    @Override // com.rongke.jni.RongKeJNI
    public int SendText(int i11, String str) {
        if (this.callInfo.veCallNo <= -1) {
            return 0;
        }
        RKCloudLog.m121527i(this.TAG, "--real_send_text-" + str + ", veCallNo : " + this.callInfo.veCallNo + ", called : " + this.callInfo.called + ", signalServer : " + this.callInfo.signalServer);
        RongKeSipJNI rongKeSipJNI = this.rongKeSipJni;
        CallInfo callInfo = this.callInfo;
        int i12 = callInfo.veCallNo;
        String str2 = callInfo.called;
        if (str2 == null) {
            str2 = "";
        }
        rongKeSipJNI.rk_send_text(i12, str2, callInfo.signalServer, str);
        return 0;
    }

    @Override // com.rongke.jni.RongKeJNI
    public int SetCamera(int i11, int i12, int i13) {
        if (this.callInfo.peerConnectionClient == null) {
            return 0;
        }
        this.callInfo.peerConnectionClient.setCamera(i12);
        return 0;
    }

    @Override // com.rongke.jni.RongKeJNI
    public int StartVideo(int i11, int i12) {
        if (this.callInfo.peerConnectionClient != null) {
            CallInfo callInfo = this.callInfo;
            if (callInfo.veCallNo > -1 && callInfo.callState == CallInfo.CallState.CALL_CONNECTED_STATE) {
                callInfo.peerConnectionClient.startVideoSource();
                SendText(this.callInfo.veCallNo, String.format(Locale.US, "{\\\"type\\\":1,\\\"value\\\":2,\\\"time\\\":%d}", Long.valueOf(System.currentTimeMillis())));
            }
        }
        return 0;
    }

    @Override // com.rongke.jni.RongKeJNI
    public int StopVideo(int i11, int i12) {
        if (this.callInfo.peerConnectionClient != null) {
            CallInfo callInfo = this.callInfo;
            if (callInfo.veCallNo > -1 && callInfo.callState == CallInfo.CallState.CALL_CONNECTED_STATE) {
                callInfo.peerConnectionClient.stopVideoSource();
                SendText(this.callInfo.veCallNo, String.format(Locale.US, "{\\\"type\\\":1,\\\"value\\\":4,\\\"time\\\":%d}", Long.valueOf(System.currentTimeMillis())));
            }
        }
        return 0;
    }

    @Override // com.rongke.jni.RongKeJNI
    public void answer(int i11) {
        this.looperExecutor.execute(new Runnable() { // from class: com.rongke.jni.impl.AbstractRongKeJNI.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                synchronized (AbstractRongKeJNI.this.callInfo) {
                    try {
                        PeerConnectionClient peerConnectionClient = AbstractRongKeJNI.this.callInfo.peerConnectionClient;
                        if (peerConnectionClient != null) {
                            peerConnectionClient.setRemoteDescription(new SessionDescription(SessionDescription.Type.fromCanonicalForm(SessionDescription.Type.ANSWER.name()), AbstractRongKeJNI.this.callInfo.remoteSdp));
                            AbstractRongKeJNI abstractRongKeJNI = AbstractRongKeJNI.this;
                            abstractRongKeJNI.rongKeSipJni.rk_answer(abstractRongKeJNI.callInfo.veCallNo, " ", 20);
                        }
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // com.rongke.jni.RongKeJNI
    public boolean changeListener(RongKeJNI.StatusListener statusListener, Context context) {
        if (statusListener != null) {
            this.listener = statusListener;
        }
        if (context == null) {
            return true;
        }
        this.context = context.getApplicationContext();
        return true;
    }

    @Override // com.rongke.jni.RongKeJNI
    public void createAnswer(String str, boolean z11) {
        ConnectionEvent connectionEvent;
        if (z11 && (connectionEvent = this.peerConnectionEvent) != null) {
            connectionEvent.close();
        }
        this.callInfo.isVideoCall = str.contains("m=video");
        this.callInfo.remoteSdp = str;
        createConnectedToInternal(new SignalingParameters(getIceServers(), false, new SessionDescription(SessionDescription.Type.fromCanonicalForm(SessionDescription.Type.OFFER.name()), this.callInfo.remoteSdp)));
    }

    @Override // com.rongke.jni.RongKeJNI
    public void createOffer(boolean z11) {
        this.callInfo.isVideoCall = z11;
        createConnectedToInternal(new SignalingParameters(getIceServers(), true, null));
    }

    @Override // com.rongke.jni.RongKeJNI
    public int dail(final String str, final String str2, final String str3, final String str4, final String str5, final String str6) throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.looperExecutor.execute(new Runnable() { // from class: com.rongke.jni.impl.AbstractRongKeJNI.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (AbstractRongKeJNI.this.callInfo.peerConnectionClient != null) {
                    RKCloudLog.m121527i(AbstractRongKeJNI.this.TAG, String.format("--dail--destUid : %s, registerUserinfo : %s, cid : %s, host : %s, ext : %s--", str, str3, str4, str2, str5));
                    AbstractRongKeJNI abstractRongKeJNI = AbstractRongKeJNI.this;
                    CallInfo callInfo = abstractRongKeJNI.callInfo;
                    callInfo.netWorkChanged = false;
                    callInfo.isCaller = true;
                    String str7 = str;
                    callInfo.called = str7;
                    callInfo.ext = str5;
                    callInfo.callId = str4;
                    callInfo.veCallNo = abstractRongKeJNI.rongKeSipJni.rk_dial(str7, callInfo.signalServer, str6, 60);
                }
                countDownLatch.countDown();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.callInfo.veCallNo;
    }

    @Override // com.rongke.jni.RongKeJNI
    public int directCall(final String str, final String str2, final String str3, final String str4, final int i11, final String str5, final String str6) throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.looperExecutor.execute(new Runnable() { // from class: com.rongke.jni.impl.AbstractRongKeJNI.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (AbstractRongKeJNI.this.callInfo.peerConnectionClient != null) {
                    RKCloudLog.m121527i(AbstractRongKeJNI.this.TAG, String.format("--direct--dail--localName : %s, localPwd : %s  destUid : %s, signalServer : %s, signalPort : %d, cid : %s", str2, str3, str5, str4, Integer.valueOf(i11), str));
                    AbstractRongKeJNI.this.initializeVe();
                    CallInfo callInfo = AbstractRongKeJNI.this.callInfo;
                    callInfo.netWorkChanged = false;
                    callInfo.isCaller = true;
                    callInfo.callerId = str2;
                    callInfo.callerPwd = str3;
                    callInfo.signalServer = str4 + Constants.COLON_SEPARATOR + i11;
                    AbstractRongKeJNI abstractRongKeJNI = AbstractRongKeJNI.this;
                    CallInfo callInfo2 = abstractRongKeJNI.callInfo;
                    callInfo2.called = str5;
                    callInfo2.callId = str;
                    abstractRongKeJNI.rongKeSipJni.rk_set_callerid(callInfo2.callerUid, callInfo2.callerName);
                    AbstractRongKeJNI abstractRongKeJNI2 = AbstractRongKeJNI.this;
                    abstractRongKeJNI2.callInfo.veCallNo = abstractRongKeJNI2.rongKeSipJni.rk_dial_direct(str2, str3, str4, i11, 1, str5, str6, 35);
                }
                countDownLatch.countDown();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.callInfo.veCallNo;
    }

    public CallInfo getCallInfo() {
        return this.callInfo;
    }

    @Override // com.rongke.jni.RongKeJNI
    public int getCurrentCallno() {
        synchronized (this.callInfo) {
            try {
                RKCloudLog.m121527i(this.TAG, "--getCurrentCallno-WebRTCClostState-" + this.callInfo.webrtcState);
                if (CallInfo.WebRtcState.STATE_CLOSED != this.callInfo.webrtcState) {
                    return 1;
                }
                RKCloudLog.m121524d(this.TAG, "--getCurrentCallno-callVE = " + this.callInfo.veCallNo + ", regId = " + this.callInfo.regId);
                CallInfo callInfo = this.callInfo;
                int i11 = callInfo.regId;
                return i11 > -1 ? i11 : callInfo.veCallNo;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public List<PeerConnection.IceServer> getIceServers() {
        if (TextUtils.isEmpty(this.callInfo.iceServer)) {
            return new ArrayList();
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(new PeerConnection.IceServer("stun:" + this.callInfo.iceServer));
        String str = "turn:" + this.callInfo.iceServer;
        CallInfo callInfo = this.callInfo;
        linkedList.add(new PeerConnection.IceServer(str, callInfo.iceUser, callInfo.icePwd));
        return linkedList;
    }

    public PeerConnectionParameters getPeerConnectionParameters() {
        CallInfo callInfo = this.callInfo;
        return new PeerConnectionParameters(callInfo.isVideoCall, callInfo.viedeoCaptureWidth, callInfo.viedeoCaptureHeight, callInfo.captureFrameRate, 0, "VP8", 0, "OPUS", callInfo.rtcpConnection);
    }

    @Override // com.rongke.jni.RongKeJNI
    public void hangup(int i11) {
        this.looperExecutor.execute(new Runnable() { // from class: com.rongke.jni.impl.AbstractRongKeJNI.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ConnectionEvent connectionEvent = AbstractRongKeJNI.this.peerConnectionEvent;
                if (connectionEvent != null) {
                    connectionEvent.cancelTimer();
                }
                synchronized (AbstractRongKeJNI.this.callInfo) {
                    try {
                        if (AbstractRongKeJNI.this.callInfo.peerConnectionClient == null) {
                            AbstractRongKeJNI abstractRongKeJNI = AbstractRongKeJNI.this;
                            CallInfo callInfo = abstractRongKeJNI.callInfo;
                            if (callInfo.veCallNo <= -1) {
                                abstractRongKeJNI.unregister(callInfo.regId);
                                AbstractRongKeJNI.this.unInitializeVe();
                                AbstractRongKeJNI.this.notifyCallFree();
                                RKCloudLog.m121527i(AbstractRongKeJNI.this.TAG, "--rk_hangup, not any call so just free anything-");
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                        }
                        RKCloudLog.m121524d(AbstractRongKeJNI.this.TAG, "--rk_hangup---" + AbstractRongKeJNI.this.callInfo.veCallNo);
                        AbstractRongKeJNI abstractRongKeJNI2 = AbstractRongKeJNI.this;
                        int i12 = abstractRongKeJNI2.callInfo.veCallNo;
                        if (i12 > -1) {
                            abstractRongKeJNI2.rongKeSipJni.rk_hangup(i12);
                        }
                        AbstractRongKeJNI abstractRongKeJNI3 = AbstractRongKeJNI.this;
                        CallInfo callInfo2 = abstractRongKeJNI3.callInfo;
                        callInfo2.veCallNo = -1;
                        callInfo2.netWorkChanged = false;
                        abstractRongKeJNI3.unregister(callInfo2.regId);
                        synchronized (AbstractRongKeJNI.this.callInfo) {
                            try {
                                PeerConnectionClient peerConnectionClient = AbstractRongKeJNI.this.callInfo.peerConnectionClient;
                                AbstractRongKeJNI.this.callInfo.peerConnectionClient = null;
                                RKCloudLog.m121524d(AbstractRongKeJNI.this.TAG, "--peerConnectionClient.close()-");
                                if (peerConnectionClient != null) {
                                    RKCloudLog.m121524d(AbstractRongKeJNI.this.TAG, "--peerConnectionClient.close()-step two");
                                    AbstractRongKeJNI.this.callInfo.webrtcState = CallInfo.WebRtcState.STATE_CLOSING;
                                    peerConnectionClient.close();
                                } else {
                                    AbstractRongKeJNI.this.notifyCallFree();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        AbstractRongKeJNI.this.unInitializeVe();
                        AbstractRongKeJNI.this.callInfo.clear();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } finally {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }
        });
    }

    @Override // com.rongke.jni.RongKeJNI
    public void initMediaServer(String str, String str2, String str3) {
        this.callInfo.clear();
        CallInfo callInfo = this.callInfo;
        callInfo.iceServer = str;
        callInfo.iceUser = str2;
        callInfo.icePwd = str3;
    }

    @Override // com.rongke.jni.RongKeJNI
    public boolean initialize(RongKeJNI.StatusListener statusListener, Context context) {
        if (statusListener != null) {
            this.listener = statusListener;
        }
        if (context == null) {
            return true;
        }
        this.context = context.getApplicationContext();
        return true;
    }

    @Override // com.rongke.jni.RongKeJNI
    public void mute(boolean z11, int i11) {
        if (this.callInfo.peerConnectionClient != null) {
            CallInfo callInfo = this.callInfo;
            if (callInfo.veCallNo <= -1 || callInfo.callState != CallInfo.CallState.CALL_CONNECTED_STATE) {
                return;
            }
            callInfo.peerConnectionClient.muteMedia(z11, i11);
        }
    }

    public void notifyCallFree() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity", 0);
            jSONObject.put("callNo", this.callInfo.veCallNo);
            RongKeJNI.StatusListener statusListener = this.listener;
            if (statusListener != null) {
                statusListener.onEvent(1, jSONObject.toString());
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void notifyIceConnected() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity", 0);
            jSONObject.put("callNo", this.callInfo.veCallNo);
            RongKeJNI.StatusListener statusListener = this.listener;
            if (statusListener != null) {
                statusListener.onEvent(101, jSONObject.toString());
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void notifyIceConnectfailed() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity", 0);
            jSONObject.put("callNo", this.callInfo.veCallNo);
            RongKeJNI.StatusListener statusListener = this.listener;
            if (statusListener != null) {
                statusListener.onEvent(102, jSONObject.toString());
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void notifyInAnswer() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity", 4);
            jSONObject.put("callNo", this.callInfo.veCallNo);
            RongKeJNI.StatusListener statusListener = this.listener;
            if (statusListener != null) {
                statusListener.onEvent(1, jSONObject.toString());
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.rongke.jni.RongKeJNI
    public void rkcall_media_rtcp(boolean z11) {
        this.callInfo.rtcpConnection = z11;
    }

    @Override // com.rongke.jni.RongKeJNI
    public int setVideoDisplay(SurfaceViewRenderer surfaceViewRenderer, SurfaceViewRenderer surfaceViewRenderer2) {
        CallInfo callInfo = this.callInfo;
        callInfo.localRender = surfaceViewRenderer;
        callInfo.remoteRender = surfaceViewRenderer2;
        return 0;
    }

    @Override // com.rongke.jni.RongKeJNI
    public void setcallerid(String str, String str2) {
        RKCloudLog.m121527i(this.TAG, "--setcallerid name : " + str + ", users : " + str2);
        initializeVe();
        CallInfo callInfo = this.callInfo;
        callInfo.callerName = str;
        callInfo.callerUid = str2;
    }

    public void unInitializeVe() {
        synchronized (this.isInit) {
            try {
                if (this.rongKeSipJni == null) {
                    this.rongKeSipJni = RongKeSipJNI.getInstance();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public AbstractRongKeJNI() {
        LooperExecutor looperExecutor = new LooperExecutor();
        this.looperExecutor = looperExecutor;
        looperExecutor.setName("rk_native_thread");
        this.looperExecutor.requestStart();
    }

    public void createConnectedToInternal(SignalingParameters signalingParameters) {
        EglBase eglBaseM158562b = C38796j.m158562b();
        CallInfo callInfo = this.callInfo;
        callInfo.eglBase = eglBaseM158562b;
        SurfaceViewRenderer surfaceViewRenderer = callInfo.localRender;
        if (surfaceViewRenderer != null) {
            surfaceViewRenderer.init(eglBaseM158562b.getEglBaseContext(), null);
        }
        SurfaceViewRenderer surfaceViewRenderer2 = this.callInfo.remoteRender;
        if (surfaceViewRenderer2 != null) {
            surfaceViewRenderer2.init(eglBaseM158562b.getEglBaseContext(), null);
        }
        this.callInfo.peerConnectionClient = PeerConnectionClient.getInstance();
        this.callInfo.peerConnectionClient.createPeerConnectionFactory(this.context, getPeerConnectionParameters(), this.peerConnectionEvent);
        this.callInfo.peerConnectionClient.createPeerConnection(eglBaseM158562b.getEglBaseContext(), signalingParameters);
        if (signalingParameters.initiator) {
            this.callInfo.reciveCandidates.clear();
            this.callInfo.sendCandidates.clear();
            RKCloudLog.m121527i(this.TAG, "--createOffer()-");
            this.callInfo.peerConnectionClient.createOffer();
            return;
        }
        this.callInfo.sendCandidates.clear();
        RKCloudLog.m121527i(this.TAG, "--createAnswer()-");
        this.callInfo.peerConnectionClient.setRemoteDescription(signalingParameters.offerSdp);
        this.callInfo.peerConnectionClient.createAnswer();
    }

    @Override // com.rongke.jni.RongKeJNI
    public void shutdown() {
    }

    @Override // com.rongke.jni.RongKeJNI
    public void updateNetStauts() {
    }

    @Override // com.rongke.jni.RongKeJNI
    public void setIaxRegInterval(int i11) {
    }

    @Override // com.rongke.jni.RongKeJNI
    public void hold(int i11, int i12) {
    }

    @Override // com.rongke.jni.RongKeJNI
    public void sendDtmf(int i11, String str, int i12) {
    }
}
