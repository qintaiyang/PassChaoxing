package com.rongke.jni.impl;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongke.jni.RongKeJNI;
import com.rongke.jni.impl.CallInfo;
import com.rongke.jni.interfaces.RKCallStatisticalCallBack;
import com.rongke.sipjni.RongKeSipJNI;
import com.rongkecloud.foundation.common.util.RKCloudLog;
import com.xiaomi.mipush.sdk.Constants;
import org.appspot.apprtc.PeerConnectionClient;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.NetworkMonitorAutoDetect;
import org.webrtc.SessionDescription;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RongKeJNIImpl extends AbstractRongKeJNI implements NetworkMonitorAutoDetect.Observer {
    private static final RongKeJNIImpl INSTANCE = new RongKeJNIImpl();
    protected RKCallStatisticalCallBack rkCallStatisticalCallBack;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rongke.jni.impl.RongKeJNIImpl$2 */
    public static /* synthetic */ class C299882 {
        static final /* synthetic */ int[] $SwitchMap$org$webrtc$NetworkMonitorAutoDetect$ConnectionType;

        static {
            int[] iArr = new int[NetworkMonitorAutoDetect.ConnectionType.values().length];
            $SwitchMap$org$webrtc$NetworkMonitorAutoDetect$ConnectionType = iArr;
            try {
                iArr[NetworkMonitorAutoDetect.ConnectionType.CONNECTION_WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$webrtc$NetworkMonitorAutoDetect$ConnectionType[NetworkMonitorAutoDetect.ConnectionType.CONNECTION_4G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static RongKeJNIImpl getInnerInstance() {
        return INSTANCE;
    }

    public static RongKeJNI getInstance() {
        return INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processCallState(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i11 = jSONObject.getInt("callNo");
            int i12 = jSONObject.getInt("state");
            RKCloudLog.m121527i(this.TAG, "--callNo : " + i11 + ", state : " + i12 + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            JSONObject jSONObject2 = new JSONObject();
            boolean z11 = false;
            if (i12 != 0) {
                if (i12 == 1) {
                    RKCloudLog.m121527i(this.TAG, "--call_out_going-" + str);
                } else if (i12 == 2) {
                    RKCloudLog.m121527i(this.TAG, "--call_ring-");
                    String string = jSONObject.getString(C39569b.a.f143600m);
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    String[] strArrSplit = string.split("\r\n");
                    String[] strArrSplit2 = strArrSplit[strArrSplit.length - 1].split("=");
                    if (strArrSplit2 != null && 2 == strArrSplit2.length && "i".equals(strArrSplit2[0])) {
                        String str2 = strArrSplit2[1];
                        RKCloudLog.m121527i(this.TAG, "--callIdJson-Json-" + str2);
                        JSONObject jSONObject3 = new JSONObject(str2);
                        String strOptString = jSONObject3.optString("cid", "");
                        this.callInfo.called = jSONObject3.optString("uid", "");
                        RKCloudLog.m121527i(this.TAG, "--callId-" + strOptString);
                        jSONObject2.put("cid", strOptString);
                    }
                    CallInfo callInfo = this.callInfo;
                    callInfo.veCallNo = i11;
                    callInfo.remoteSdp = string;
                    RKCloudLog.m121527i(this.TAG, "--call_ring-veCallNo-" + this.callInfo.veCallNo);
                } else if (i12 == 3) {
                    RKCloudLog.m121527i(this.TAG, "--call_ring_back-" + str);
                } else if (i12 != 4) {
                    RKCloudLog.m121529w(this.TAG, "--call_other_event--" + str);
                } else {
                    RKCloudLog.m121527i(this.TAG, "--in_answer--");
                    if (this.callInfo.veCallNo != i11) {
                        RKCloudLog.m121529w(this.TAG, "--reciver in answer, but callNo not equals.");
                        return;
                    }
                    String strOptString2 = jSONObject.optString(C39569b.a.f143600m, "");
                    if (!TextUtils.isEmpty(strOptString2) && strOptString2.startsWith("v=")) {
                        synchronized (this.callInfo) {
                            try {
                                PeerConnectionClient peerConnectionClient = this.callInfo.peerConnectionClient;
                                if (peerConnectionClient != null) {
                                    this.callInfo.remoteSdp = strOptString2;
                                    peerConnectionClient.setRemoteDescription(new SessionDescription(SessionDescription.Type.fromCanonicalForm(SessionDescription.Type.ANSWER.name()), strOptString2));
                                }
                            } finally {
                            }
                        }
                    }
                    CallInfo callInfo2 = this.callInfo;
                    CallInfo.CallState callState = callInfo2.callState;
                    CallInfo.CallState callState2 = CallInfo.CallState.CALL_CONNECTED_STATE;
                    if (callState != callState2) {
                        callInfo2.callState = callState2;
                    }
                }
                z11 = true;
            } else {
                RKCloudLog.m121527i(this.TAG, "--call_free-" + str);
                CallInfo callInfo3 = this.callInfo;
                if (callInfo3.veCallNo != i11) {
                    RKCloudLog.m121529w(this.TAG, "--reciver call free, but callNo not equals.");
                    return;
                }
                callInfo3.veCallNo = -1;
                int i13 = callInfo3.regId;
                if (i13 > -1) {
                    this.rongKeSipJni.rk_unregister(i13);
                    this.callInfo.regId = -1;
                }
                unInitializeVe();
                synchronized (this.callInfo) {
                    try {
                        PeerConnectionClient peerConnectionClient2 = this.callInfo.peerConnectionClient;
                        RKCloudLog.m121527i(this.TAG, "--callfree--peerConnectionClient.close()-step 1-");
                        this.callInfo.peerConnectionClient = null;
                        if (peerConnectionClient2 != null) {
                            this.callInfo.webrtcState = CallInfo.WebRtcState.STATE_CLOSING;
                            RKCloudLog.m121527i(this.TAG, "--callfree--peerConnectionClient.close()--step 2-");
                            peerConnectionClient2.close();
                        } else {
                            z11 = true;
                        }
                    } finally {
                    }
                }
                this.callInfo.clear();
            }
            if (z11) {
                jSONObject2.put("activity", i12);
                jSONObject2.put("callNo", this.callInfo.veCallNo);
                RongKeJNI.StatusListener statusListener = this.listener;
                if (statusListener != null) {
                    statusListener.onEvent(1, jSONObject2.toString());
                }
            }
        } catch (JSONException e11) {
            RKCloudLog.m121527i(this.TAG, "--parse error event = " + str);
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processConfEvent(String str) {
        RKCloudLog.m121527i(this.TAG, "--onRecive conf Event-" + str);
        RongKeJNI.StatusListener statusListener = this.listener;
        if (statusListener != null) {
            statusListener.onEvent(4, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processRegisterEvent(String str) {
        RKCloudLog.m121527i(this.TAG, "--register eventJson = " + str);
        if (this.callInfo.isReciveRegisterEvent) {
            RKCloudLog.m121527i(this.TAG, "--recive register event, but processed....");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i11 = jSONObject.getInt("regid");
            CallInfo callInfo = this.callInfo;
            if (i11 != callInfo.regId) {
                return;
            }
            if (!TextUtils.isEmpty(callInfo.callerUid) && !TextUtils.isEmpty(this.callInfo.callerName)) {
                RongKeSipJNI rongKeSipJNI = this.rongKeSipJni;
                CallInfo callInfo2 = this.callInfo;
                rongKeSipJNI.rk_set_callerid(callInfo2.callerUid, callInfo2.callerName);
            }
            this.callInfo.isReciveRegisterEvent = true;
            int i12 = jSONObject.getInt("state");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("reply", i12);
            jSONObject2.put("id", i11);
            RongKeJNI.StatusListener statusListener = this.listener;
            if (statusListener != null) {
                statusListener.onEvent(0, jSONObject2.toString());
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.rongke.jni.RongKeJNI
    public void getStatisticalData(boolean z11, RKCallStatisticalCallBack rKCallStatisticalCallBack, long j11) {
        if (z11) {
            this.rkCallStatisticalCallBack = rKCallStatisticalCallBack;
        } else {
            this.rkCallStatisticalCallBack = null;
        }
        if (this.callInfo.peerConnectionClient != null) {
            this.callInfo.peerConnectionClient.enableStatsEvents(z11, j11);
        }
    }

    @Override // org.webrtc.NetworkMonitorAutoDetect.Observer
    public void onConnectionTypeChanged(NetworkMonitorAutoDetect.ConnectionType connectionType) {
        RKCloudLog.m121524d(this.TAG, "onConnectionTypeChanged  newConnectionType : " + connectionType);
        int i11 = C299882.$SwitchMap$org$webrtc$NetworkMonitorAutoDetect$ConnectionType[connectionType.ordinal()];
        if (i11 == 1) {
            reInvite();
        } else {
            if (i11 != 2) {
                return;
            }
            reInvite();
        }
    }

    @Override // com.rongke.sipjni.RongKeSipJNI.StatusListener
    public void onEvent(final int i11, final String str) {
        RKCloudLog.m121524d(this.TAG, "--onEvent  type : " + i11 + ", jsonEvent : " + str);
        if (i11 == 3) {
            return;
        }
        this.looperExecutor.asyExecute(new Runnable() { // from class: com.rongke.jni.impl.RongKeJNIImpl.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                RongKeJNI.StatusListener statusListener;
                NBSRunnableInstrumentation.preRunMethod(this);
                int i12 = i11;
                if (i12 == 0) {
                    RongKeJNIImpl.this.processRegisterEvent(str);
                } else if (i12 == 1) {
                    RongKeJNIImpl.this.processCallState(str);
                } else if (i12 == 2) {
                    RongKeJNIImpl.this.processCallMessage(str);
                } else if (i12 != 3) {
                    if (i12 == 4) {
                        RongKeJNIImpl.this.processConfEvent(str);
                    } else if (i12 != 5 && (statusListener = RongKeJNIImpl.this.listener) != null) {
                        statusListener.onEvent(i12, str);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // org.webrtc.NetworkMonitorAutoDetect.Observer
    public void onNetworkConnect(NetworkMonitorAutoDetect.NetworkInformation networkInformation) {
        RKCloudLog.m121524d(this.TAG, "onNetworkConnect networkInfo : " + networkInformation);
    }

    public void reInvite() {
        PeerConnectionClient peerConnectionClient = this.callInfo.peerConnectionClient;
        RKCloudLog.m121527i(this.TAG, "netWorkChanged reInvite ");
        this.callInfo.netWorkChanged = true;
        if (peerConnectionClient != null) {
            peerConnectionClient.iceRestart();
        }
    }

    public void reInviteWithSDP() {
        String str = this.callInfo.localSdp;
        RKCloudLog.m121525e(this.TAG, "---------------------------------------modify-------------------------------------------");
        RongKeSipJNI rongKeSipJNI = this.rongKeSipJni;
        CallInfo callInfo = this.callInfo;
        rongKeSipJNI.rk_set_callerid(callInfo.callerUid, callInfo.callerName);
        this.rongKeSipJni.rk_modify_call(this.callInfo.veCallNo, str);
    }

    private RongKeJNIImpl() {
        this.peerConnectionEvent = new ConnectionEvent(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processCallMessage(String str) {
        RKCloudLog.m121527i(this.TAG, "--receive call message : " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.getInt("callNo");
            String string = jSONObject.getString(C39569b.a.f143600m);
            if (this.callInfo.sipMessage.contains(string)) {
                RKCloudLog.m121529w(this.TAG, "--reciver call message, but message was recived.");
                return;
            }
            this.callInfo.sipMessage.add(string);
            JSONObject jSONObject2 = new JSONObject(string);
            int i11 = jSONObject2.getInt("type");
            if (i11 == 1) {
                int i12 = jSONObject2.getInt("value");
                if (2 == i12) {
                    RKCloudLog.m121527i(this.TAG, "receive call message video start.");
                    if (this.callInfo.peerConnectionClient != null) {
                        this.callInfo.peerConnectionClient.startVideoSource();
                    }
                } else if (4 == i12) {
                    RKCloudLog.m121527i(this.TAG, "receive call message video stop.");
                    if (this.callInfo.peerConnectionClient != null) {
                        this.callInfo.peerConnectionClient.stopVideoSource();
                    }
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("type", i11);
                jSONObject3.put("value", i12);
                jSONObject3.put("callNo", this.callInfo.veCallNo);
                RongKeJNI.StatusListener statusListener = this.listener;
                if (statusListener != null) {
                    statusListener.onEvent(6, jSONObject3.toString());
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // org.webrtc.NetworkMonitorAutoDetect.Observer
    public void onNetworkDisconnect(long j11) {
    }
}
