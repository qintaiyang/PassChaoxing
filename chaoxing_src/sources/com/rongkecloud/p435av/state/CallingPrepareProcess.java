package com.rongkecloud.p435av.state;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.p435av.entity.CallEvent;
import com.rongkecloud.p435av.entity.CallInfo;
import com.rongkecloud.p435av.entity.RJC;
import com.rongkecloud.p435av.impl.AVHttpRequestType;
import com.rongkecloud.p435av.impl.AVHttpRequestUrl;
import com.rongkecloud.p435av.impl.CallState;
import com.rongkecloud.p435av.impl.CallStateMachine;
import com.rongkecloud.p435av.impl.RKCloudAVManagerImpl;
import com.rongkecloud.sdkbase.HttpCallback;
import com.rongkecloud.sdkbase.Progress;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.rongkecloud.sdkbase.Request;
import com.rongkecloud.sdkbase.Result;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CallingPrepareProcess extends CallStateProcess {
    private static final int WAIT_ANSWER_TIMEOUT = 45;
    private ScheduledFuture<?> waitAnswerTimer;
    private String TAG = getClass().getSimpleName();
    private Runnable registerTimerTask = new Runnable() { // from class: com.rongkecloud.av.state.CallingPrepareProcess.3
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RKCloudLog.m121565d(CallingPrepareProcess.this.TAG, "--registerTimerTask wake up--");
            CallEvent callEvent = new CallEvent();
            callEvent.action = 20;
            CallingPrepareProcess.this.callStateMachine.processCallEvent(callEvent);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };
    private Runnable waitingAnswerTimerTask = new Runnable() { // from class: com.rongkecloud.av.state.CallingPrepareProcess.4
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RKCloudLog.m121565d(CallingPrepareProcess.this.TAG, "--waitingAnswerTimerTask wake up--");
            CallEvent callEvent = new CallEvent();
            callEvent.action = 21;
            CallingPrepareProcess.this.callStateMachine.processCallEvent(callEvent);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    private void cancelTimer() {
        ScheduledFuture<?> scheduledFuture = this.waitAnswerTimer;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.waitAnswerTimer = null;
        }
    }

    private void getRs() throws IOException {
        CallInfo callInfo = this.callStateMachine.getCallInfo();
        RKCloudLog.m121565d(this.TAG, "----------getRs--begin----------");
        callInfo.log("caller_getrs");
        Request request = new Request(AVHttpRequestType.AV_GET_RS, RKCloud.getAPIHost(), AVHttpRequestUrl.GET_RS);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put("dest", callInfo.remoteAccount);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.av.state.CallingPrepareProcess.1
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) throws IOException {
                if (CallState.CALLING_PREPARE != CallingPrepareProcess.this.callStateMachine.getCallState()) {
                    RKCloudLog.m121568i(CallingPrepareProcess.this.TAG, "recive get rs result, but current state : " + CallingPrepareProcess.this.callStateMachine.getCallState());
                    return;
                }
                if (result.getResultCode() != 0) {
                    CallingPrepareProcess.this.callStateMachine.getCallInfo().log("caller_getrs", false);
                    CallingPrepareProcess.this.callStateMachine.getCallInfo().hangUpReason = 3009;
                    CallingPrepareProcess.this.callStateMachine.getRongKeJNI().hangup(-1);
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(result.getJsonResult());
                    int i11 = jSONObject.has("status") ? Integer.parseInt(jSONObject.getString("status")) : 0;
                    RKCloudLog.m121565d(CallingPrepareProcess.this.TAG, "----------mCallIdmCallIdmCallIdmCallIdmCallId---------->" + CallingPrepareProcess.this.callStateMachine.getCallInfo().mCallId);
                    if (i11 == 0) {
                        CallingPrepareProcess.this.callStateMachine.getCallInfo().hangUpReason = 3003;
                        CallingPrepareProcess.this.callStateMachine.getRongKeJNI().hangup(-1);
                        return;
                    }
                    CallInfo callInfo2 = CallingPrepareProcess.this.callStateMachine.getCallInfo();
                    callInfo2.f113871rs = jSONObject.has("rs") ? jSONObject.getString("rs") : "";
                    callInfo2.rsTcpPort = jSONObject.optString("tcp");
                    callInfo2.rsWssPort = jSONObject.optString("wss");
                    callInfo2.rsTlsPort = jSONObject.optString("tls");
                    callInfo2.iceServer = jSONObject.getString("ice");
                    callInfo2.iceUser = jSONObject.getString("authnm");
                    callInfo2.icePwd = jSONObject.getString("authpwd");
                    CallingPrepareProcess.this.callStateMachine.getRongKeJNI().initMediaServer(callInfo2.iceServer, callInfo2.iceUser, callInfo2.icePwd);
                    CallingPrepareProcess.this.callStateMachine.getRongKeJNI().rkcall_media_rtcp(false);
                    callInfo2.log("caller_getrs", true);
                    callInfo2.log("caller_sipreg");
                    callInfo2.regId = CallingPrepareProcess.this.callStateMachine.getRongKeJNI().register(callInfo2.mCallId, RKCloud.getUid(), RKCloud.getPwd(), callInfo2.f113871rs + Constants.COLON_SEPARATOR + callInfo2.rsTcpPort);
                    RKCloudLog.m121565d(CallingPrepareProcess.this.TAG, String.format("getRs--register info: username=%s, useruid=%s, pwd=%s, callId=%s, rs=%s, regid=%s", RKCloud.getUserName(), RKCloud.getUid(), RKCloud.getPwd(), callInfo2.mCallId, callInfo2.f113871rs, Integer.valueOf(callInfo2.regId)));
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.multiVoiceRequest(request);
        RKCloudLog.m121565d(this.TAG, "----------getRs--end----------");
    }

    private void newCall(String str) throws IOException {
        this.callStateMachine.getCallInfo().log("caller_newcall");
        RKCloudLog.m121565d(this.TAG, "----------newCall--begin----------");
        Request request = new Request(AVHttpRequestType.AV_NEW_CALL, RKCloud.getAPIHost(), AVHttpRequestUrl.NEW_CALL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put("rs", this.callStateMachine.getCallInfo().f113871rs);
        request.params.put("dest", this.callStateMachine.getCallInfo().remoteAccount);
        request.params.put("id", this.callStateMachine.getCallInfo().mCallId);
        request.params.put("isvideo", this.callStateMachine.getCallInfo().isVideoCall ? "1" : "0");
        request.params.put("ice", this.callStateMachine.getCallInfo().iceServer);
        request.params.put("authnm", this.callStateMachine.getCallInfo().iceUser);
        String strNotificationDisplayName = RKCloud.notificationDisplayName();
        HashMap<String, String> map2 = request.params;
        if (TextUtils.isEmpty(strNotificationDisplayName)) {
            strNotificationDisplayName = "";
        }
        map2.put("srcname", strNotificationDisplayName);
        request.params.put("wss", this.callStateMachine.getCallInfo().rsWssPort);
        request.params.put("tcp", this.callStateMachine.getCallInfo().rsTcpPort);
        request.params.put("tls", this.callStateMachine.getCallInfo().rsTlsPort);
        request.params.put("authpwd", this.callStateMachine.getCallInfo().icePwd);
        request.params.put("sdp", str);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.av.state.CallingPrepareProcess.2
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                CallingPrepareProcess.this.callStateMachine.getCallInfo().log("caller_newcall", result.getResultCode() == 0);
                if (result.getResultCode() == 0) {
                    RKCloudLog.m121565d(CallingPrepareProcess.this.TAG, "newCall--send sucess.");
                    RKCloudAVManagerImpl.getInstance().sendMessage(2, 3000);
                    CallingPrepareProcess callingPrepareProcess = CallingPrepareProcess.this;
                    callingPrepareProcess.waitAnswerTimer = callingPrepareProcess.callStateMachine.schedule(callingPrepareProcess.waitingAnswerTimerTask, 45);
                    return;
                }
                if (1006 == result.getResultCode()) {
                    CallingPrepareProcess.this.callStateMachine.getCallInfo().hangUpReason = 5;
                    CallingPrepareProcess.this.callStateMachine.getRongKeJNI().hangup(-1);
                    return;
                }
                RKCloudLog.m121565d(CallingPrepareProcess.this.TAG, "newCall--send failed, errorcode=" + result.getResultCode());
                CallingPrepareProcess.this.callStateMachine.getCallInfo().hangUpReason = 3009;
                CallingPrepareProcess.this.callStateMachine.getRongKeJNI().hangup(-1);
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.avRequest(request);
        RKCloudLog.m121565d(this.TAG, "----------newCall--end----------");
    }

    private void onRJC(RJC rjc) {
        RKCloudLog.m121565d(this.TAG, "----------onRJC--begin----------");
        if (!rjc.callId.equals(this.callStateMachine.getCallInfo().mCallId)) {
            RKCloudLog.m121565d(this.TAG, String.format("onRJC -- receive RJC, callId=%s, currCallId=", rjc.callId, this.callStateMachine.getCallInfo().mCallId));
            return;
        }
        cancelTimer();
        this.callStateMachine.getCallInfo().hangUpReason = rjc.cause;
        this.callStateMachine.getRongKeJNI().hangup(this.callStateMachine.getCallInfo().iaxNo);
        RKCloudLog.m121565d(this.TAG, "----------onRJC--end----------");
    }

    @Override // com.rongkecloud.p435av.state.CallStateProcess
    public void processCallEvent(CallEvent callEvent) throws InterruptedException, IOException {
        CallInfo callInfo = this.callStateMachine.getCallInfo();
        int i11 = callEvent.action;
        if (i11 == 0) {
            callInfo.log("caller_sdp", true);
            RKCloudAVManagerImpl.getInstance().mCallState = 2;
            newCall(this.callStateMachine.getCallInfo().localSdp);
            return;
        }
        if (i11 == 2) {
            onRJC((RJC) callEvent.get(CallStateProcess.KEY_RJC_MSG));
            return;
        }
        if (i11 == 30) {
            getRs();
            return;
        }
        if (i11 == 32) {
            cancelTimer();
            this.callStateMachine.getCallInfo().hangUpReason = 3008;
            if (2 == RKCloudAVManagerImpl.getInstance().mCallState) {
                RKCloudAVManagerImpl.getInstance().pushCallerRejectMessage(this.callStateMachine.getCallInfo().remoteAccount, this.callStateMachine.getCallInfo().mCallId);
            }
            this.callStateMachine.getRongKeJNI().hangup(this.callStateMachine.getCallInfo().iaxNo);
            return;
        }
        if (i11 == 20) {
            this.callStateMachine.getCallInfo().hangUpReason = 3009;
            this.callStateMachine.getRongKeJNI().hangup(-1);
            return;
        }
        if (i11 == 21) {
            cancelTimer();
            RKCloudAVManagerImpl.getInstance().pushCallerRejectMessage(this.callStateMachine.getCallInfo().remoteAccount, this.callStateMachine.getCallInfo().mCallId);
            this.callStateMachine.getCallInfo().hangUpReason = 3006;
            this.callStateMachine.getRongKeJNI().hangup(this.callStateMachine.getCallInfo().iaxNo);
            return;
        }
        switch (i11) {
            case 10:
                boolean zBooleanValue = ((Boolean) callEvent.get(CallStateProcess.KEY_REGISTER_RESULT)).booleanValue();
                callInfo.log("caller_sipreg", zBooleanValue);
                if (!zBooleanValue) {
                    this.callStateMachine.getCallInfo().hangUpReason = 3009;
                    this.callStateMachine.getRongKeJNI().hangup(-1);
                    break;
                } else {
                    if (this.callStateMachine.getCallInfo().isVideoCall) {
                        RKCloudAVManagerImpl.getInstance().createVideoView();
                    }
                    callInfo.log("caller_sdp");
                    this.callStateMachine.getRongKeJNI().createOffer(this.callStateMachine.getCallInfo().isVideoCall);
                    break;
                }
            case 11:
            case 12:
                cancelTimer();
                break;
        }
    }

    public CallingPrepareProcess(CallStateMachine callStateMachine) {
        this.callStateMachine = callStateMachine;
    }
}
