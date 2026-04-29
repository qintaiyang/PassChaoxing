package com.rongke.jni.impl;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongke.jni.impl.CallInfo;
import com.rongke.jni.interfaces.RKCallStatisticalCallBack;
import com.rongkecloud.foundation.common.util.RKCloudLog;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import org.appspot.apprtc.PeerConnectionEvents;
import org.webrtc.IceCandidate;
import org.webrtc.PeerConnection;
import org.webrtc.SessionDescription;
import org.webrtc.StatsReport;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ConnectionEvent implements PeerConnectionEvents {
    private static final long GATHERING_TIMEOUT = 3000;
    protected final RongKeJNIImpl rongKeJNIImpl;
    private Timer timer;
    protected String TAG = getClass().getSimpleName();
    private AtomicBoolean isReportSDP = new AtomicBoolean(false);
    private AtomicBoolean isReport = new AtomicBoolean(true);

    public void cancelTimer() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
    }

    public void close() {
        if (this.rongKeJNIImpl.callInfo.peerConnectionClient == null) {
            return;
        }
        this.rongKeJNIImpl.callInfo.peerConnectionClient.close();
        RKCloudLog.m121527i(this.TAG, "--wait peerconnection closeed end.");
        synchronized (this.isReport) {
            this.isReport.set(false);
            try {
                this.isReport.wait();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        RKCloudLog.m121527i(this.TAG, "--wait peerconnection closeed end.");
    }

    @Override // org.appspot.apprtc.PeerConnectionEvents
    public void onIceCandidate(final IceCandidate iceCandidate) {
        this.rongKeJNIImpl.looperExecutor.execute(new Runnable() { // from class: com.rongke.jni.impl.ConnectionEvent.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                int iIndexOf;
                int i11;
                NBSRunnableInstrumentation.preRunMethod(this);
                RKCloudLog.m121527i(ConnectionEvent.this.TAG, "--onIceCandidate--mid = " + iceCandidate.sdpMid + ",  sdp = " + iceCandidate.sdp);
                String str = ConnectionEvent.this.rongKeJNIImpl.callInfo.localSdp;
                if (TextUtils.isEmpty(str)) {
                    RKCloudLog.m121529w(ConnectionEvent.this.TAG, "--Local SDP was null--");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (iceCandidate.sdpMid.compareTo("audio") == 0) {
                    iIndexOf = str.indexOf("m=audio");
                } else {
                    iIndexOf = -1;
                }
                if (iceCandidate.sdpMid.compareTo("video") == 0) {
                    iIndexOf = str.indexOf("m=video");
                }
                if (iIndexOf > 0) {
                    int iIndexOf2 = str.indexOf("\r\n", str.indexOf("\r\n", str.indexOf("\r\n", iIndexOf) + 2) + 2);
                    while (true) {
                        i11 = iIndexOf2 + 2;
                        if (str.substring(i11, i11 + 11).compareTo("a=candidate") != 0) {
                            break;
                        } else {
                            iIndexOf2 = str.indexOf("\r\n", i11);
                        }
                    }
                    str = str.substring(0, i11) + "a=" + iceCandidate.sdp + "\r\n" + str.substring(i11, str.length());
                }
                ConnectionEvent.this.rongKeJNIImpl.callInfo.localSdp = str;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // org.appspot.apprtc.PeerConnectionEvents
    public void onIceConnected() {
        this.rongKeJNIImpl.looperExecutor.execute(new Runnable() { // from class: com.rongke.jni.impl.ConnectionEvent.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RKCloudLog.m121527i(ConnectionEvent.this.TAG, "--onIceConnected-");
                ConnectionEvent.this.rongKeJNIImpl.notifyIceConnected();
                if (ConnectionEvent.this.rongKeJNIImpl.callInfo.peerConnectionClient != null) {
                    RongKeJNIImpl rongKeJNIImpl = ConnectionEvent.this.rongKeJNIImpl;
                    CallInfo callInfo = rongKeJNIImpl.callInfo;
                    if (callInfo.veCallNo > -1) {
                        callInfo.webrtcState = CallInfo.WebRtcState.STATE_CONNECTED;
                        CallInfo.CallState callState = callInfo.callState;
                        CallInfo.CallState callState2 = CallInfo.CallState.CALL_CONNECTED_STATE;
                        if (callState != callState2) {
                            callInfo.callState = callState2;
                            rongKeJNIImpl.notifyInAnswer();
                        }
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // org.appspot.apprtc.PeerConnectionEvents
    public void onIceGatheringStateChange(final PeerConnection.IceGatheringState iceGatheringState) {
        this.rongKeJNIImpl.looperExecutor.execute(new Runnable() { // from class: com.rongke.jni.impl.ConnectionEvent.7
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RKCloudLog.m121527i(ConnectionEvent.this.TAG, "--onIceGatheringStateChange--state--" + iceGatheringState);
                ConnectionEvent connectionEvent = ConnectionEvent.this;
                CallInfo callInfo = connectionEvent.rongKeJNIImpl.callInfo;
                PeerConnection.IceGatheringState iceGatheringState2 = iceGatheringState;
                callInfo.iceGatheringState = iceGatheringState2;
                if (callInfo.netWorkChanged) {
                    if (iceGatheringState2 == PeerConnection.IceGatheringState.COMPLETE) {
                        if (connectionEvent.isReportSDP.get()) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        ConnectionEvent.this.isReportSDP.set(true);
                        if (ConnectionEvent.this.timer != null) {
                            ConnectionEvent.this.timer.cancel();
                            ConnectionEvent.this.timer = null;
                        }
                        ConnectionEvent.this.rongKeJNIImpl.reInviteWithSDP();
                    } else if (PeerConnection.IceGatheringState.GATHERING == iceGatheringState2) {
                        connectionEvent.isReportSDP.set(false);
                        if (ConnectionEvent.this.timer != null) {
                            ConnectionEvent.this.timer.cancel();
                        }
                        ConnectionEvent.this.timer = new Timer();
                        ConnectionEvent.this.timer.schedule(new TimerTask() { // from class: com.rongke.jni.impl.ConnectionEvent.7.1
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public void run() {
                                if (ConnectionEvent.this.isReportSDP.get()) {
                                    return;
                                }
                                ConnectionEvent.this.isReportSDP.set(true);
                                ConnectionEvent.this.rongKeJNIImpl.reInviteWithSDP();
                            }
                        }, 3000L);
                    }
                } else if (iceGatheringState2 == PeerConnection.IceGatheringState.COMPLETE) {
                    if (connectionEvent.isReportSDP.get()) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    ConnectionEvent.this.isReportSDP.set(true);
                    if (ConnectionEvent.this.timer != null) {
                        ConnectionEvent.this.timer.cancel();
                        ConnectionEvent.this.timer = null;
                    }
                    RongKeJNIImpl rongKeJNIImpl = ConnectionEvent.this.rongKeJNIImpl;
                    CallInfo callInfo2 = rongKeJNIImpl.callInfo;
                    String str = callInfo2.localSdp;
                    if (rongKeJNIImpl.listener != null && callInfo2.peerConnectionClient != null) {
                        ConnectionEvent.this.rongKeJNIImpl.listener.onEvent(100, str);
                    }
                } else if (PeerConnection.IceGatheringState.GATHERING == iceGatheringState2) {
                    connectionEvent.isReportSDP.set(false);
                    if (ConnectionEvent.this.timer != null) {
                        ConnectionEvent.this.timer.cancel();
                    }
                    ConnectionEvent.this.timer = new Timer();
                    ConnectionEvent.this.timer.schedule(new TimerTask() { // from class: com.rongke.jni.impl.ConnectionEvent.7.2
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            if (ConnectionEvent.this.isReportSDP.get()) {
                                return;
                            }
                            ConnectionEvent.this.isReportSDP.set(true);
                            RongKeJNIImpl rongKeJNIImpl2 = ConnectionEvent.this.rongKeJNIImpl;
                            CallInfo callInfo3 = rongKeJNIImpl2.callInfo;
                            String str2 = callInfo3.localSdp;
                            if (rongKeJNIImpl2.listener == null || callInfo3.peerConnectionClient == null) {
                                return;
                            }
                            ConnectionEvent.this.rongKeJNIImpl.listener.onEvent(100, str2);
                        }
                    }, 3000L);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // org.appspot.apprtc.PeerConnectionEvents
    public void onLocalDescription(final SessionDescription sessionDescription) {
        this.rongKeJNIImpl.looperExecutor.execute(new Runnable() { // from class: com.rongke.jni.impl.ConnectionEvent.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ConnectionEvent connectionEvent = ConnectionEvent.this;
                connectionEvent.rongKeJNIImpl.callInfo.localSdp = sessionDescription.description;
                RKCloudLog.m121527i(connectionEvent.TAG, "--onLocalDescription sdp : " + ConnectionEvent.this.rongKeJNIImpl.callInfo.localSdp);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // org.appspot.apprtc.PeerConnectionEvents
    public void onPeerConnectionClosed() {
        synchronized (this.isReport) {
            try {
                if (this.isReport.get()) {
                    this.rongKeJNIImpl.looperExecutor.execute(new Runnable() { // from class: com.rongke.jni.impl.ConnectionEvent.3
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            RKCloudLog.m121527i(ConnectionEvent.this.TAG, "--onPeerConnectionClosed--");
                            ConnectionEvent connectionEvent = ConnectionEvent.this;
                            CallInfo callInfo = connectionEvent.rongKeJNIImpl.callInfo;
                            callInfo.webrtcState = CallInfo.WebRtcState.STATE_CLOSED;
                            if (callInfo.veCallNo > -1) {
                                RKCloudLog.m121527i(connectionEvent.TAG, "--rk_hangup--" + ConnectionEvent.this.rongKeJNIImpl.callInfo.veCallNo);
                                RongKeJNIImpl rongKeJNIImpl = ConnectionEvent.this.rongKeJNIImpl;
                                rongKeJNIImpl.rongKeSipJni.rk_hangup(rongKeJNIImpl.callInfo.veCallNo);
                                ConnectionEvent.this.rongKeJNIImpl.callInfo.veCallNo = -1;
                            }
                            ConnectionEvent.this.rongKeJNIImpl.notifyCallFree();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                    return;
                }
                this.isReport.set(true);
                this.rongKeJNIImpl.callInfo.webrtcState = CallInfo.WebRtcState.STATE_CLOSED;
                RKCloudLog.m121527i(this.TAG, "onPeerConnectionClosed was called notifyAll.");
                this.isReport.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.appspot.apprtc.PeerConnectionEvents
    public void onPeerConnectionError(final String str) {
        this.rongKeJNIImpl.looperExecutor.execute(new Runnable() { // from class: com.rongke.jni.impl.ConnectionEvent.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                ConnectionEvent connectionEvent;
                RongKeJNIImpl rongKeJNIImpl;
                int i11;
                NBSRunnableInstrumentation.preRunMethod(this);
                RKCloudLog.m121527i(ConnectionEvent.this.TAG, "--onPeerConnectionError--" + str);
                synchronized (ConnectionEvent.this.rongKeJNIImpl.callInfo) {
                    try {
                        connectionEvent = ConnectionEvent.this;
                        rongKeJNIImpl = connectionEvent.rongKeJNIImpl;
                        i11 = rongKeJNIImpl.callInfo.veCallNo;
                    } finally {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
                if (i11 > -1) {
                    rongKeJNIImpl.hangup(i11);
                } else {
                    RKCloudLog.m121527i(connectionEvent.TAG, "--recive ice error, report app level");
                    ConnectionEvent.this.rongKeJNIImpl.notifyIceConnectfailed();
                }
            }
        });
    }

    @Override // org.appspot.apprtc.PeerConnectionEvents
    public void onPeerConnectionStatsReady(final StatsReport[] statsReportArr) {
        this.rongKeJNIImpl.looperExecutor.execute(new Runnable() { // from class: com.rongke.jni.impl.ConnectionEvent.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RKCallStatisticalCallBack rKCallStatisticalCallBack = ConnectionEvent.this.rongKeJNIImpl.rkCallStatisticalCallBack;
                if (rKCallStatisticalCallBack != null) {
                    rKCallStatisticalCallBack.onStatisticalDataReciver(statsReportArr);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public ConnectionEvent(RongKeJNIImpl rongKeJNIImpl) {
        this.rongKeJNIImpl = rongKeJNIImpl;
    }

    @Override // org.appspot.apprtc.PeerConnectionEvents
    public void onIceDisconnected() {
    }
}
