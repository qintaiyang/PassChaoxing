package com.rongkecloud.p435av.state;

import android.media.AudioManager;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.p435av.entity.ASR;
import com.rongkecloud.p435av.entity.CallEvent;
import com.rongkecloud.p435av.entity.CallInfo;
import com.rongkecloud.p435av.entity.RJC;
import com.rongkecloud.p435av.entity.RMC;
import com.rongkecloud.p435av.impl.CallState;
import com.rongkecloud.p435av.impl.CallStateMachine;
import com.rongkecloud.p435av.impl.RKCloudAVManagerImpl;
import com.rongkecloud.p435av.util.AVAudioHelper;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CalledPrepareProcess extends CallStateProcess {
    private static final String TAG = "CalledPrepareProcess";
    private static final int WAIT_ANSWER_TIMEOUT = 45;
    private ScheduledFuture<?> waitAnswerTimer;
    private Runnable waitingAnswerTimerTask = new Runnable() { // from class: com.rongkecloud.av.state.CalledPrepareProcess.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RKCloudLog.m121565d(CalledPrepareProcess.TAG, "--waitingAnswerTimerTask wake up--");
            CallEvent callEvent = new CallEvent();
            callEvent.action = 21;
            CalledPrepareProcess.this.callStateMachine.processCallEvent(callEvent);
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

    private void onASR(ASR asr) {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------onASR--begin----------");
        if (!asr.callId.equals(this.callStateMachine.getCallInfo().mCallId)) {
            RKCloudLog.m121565d(str, String.format("onASR -- receive RJC, callId=%s, currCallId=", asr.callId, this.callStateMachine.getCallInfo().mCallId));
            return;
        }
        cancelTimer();
        CallInfo callInfo = this.callStateMachine.getCallInfo();
        if (RKCloudAVManagerImpl.getInstance().mCallState == 3) {
            callInfo.hangUpReason = 3010;
        } else {
            callInfo.hangUpReason = -10000;
        }
        this.callStateMachine.getRongKeJNI().hangup(this.callStateMachine.getCallInfo().iaxNo);
        RKCloudLog.m121565d(str, "----------onASR--end----------");
    }

    private void onRJC(RJC rjc) {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------onRJC--begin----------");
        if (!rjc.callId.equals(this.callStateMachine.getCallInfo().mCallId)) {
            RKCloudLog.m121565d(str, String.format("onRJC -- receive RJC, callId=%s, currCallId=", rjc.callId, this.callStateMachine.getCallInfo().mCallId));
            return;
        }
        cancelTimer();
        this.callStateMachine.getCallInfo().hangUpReason = rjc.cause;
        this.callStateMachine.getRongKeJNI().hangup(this.callStateMachine.getCallInfo().iaxNo);
        RKCloudLog.m121565d(str, "----------onRJC--end----------");
    }

    private void onRMC(RMC rmc) {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------onRMC--begin----------");
        if (rmc.callId.equals(this.callStateMachine.getCallInfo().mCallId)) {
            cancelTimer();
            this.callStateMachine.getCallInfo().hangUpReason = 3008;
            this.callStateMachine.getRongKeJNI().hangup(this.callStateMachine.getCallInfo().iaxNo);
        }
        RKCloudLog.m121565d(str, "----------onRMC--end----------");
    }

    @Override // com.rongkecloud.p435av.state.CallStateProcess
    public void processCallEvent(CallEvent callEvent) throws InterruptedException, IOException {
        CallInfo callInfo = this.callStateMachine.getCallInfo();
        int i11 = callEvent.action;
        if (i11 == 0) {
            callInfo.log("callee_sdp", true);
            ((AudioManager) RKCloud.getContext().getSystemService("audio")).setSpeakerphoneOn(true);
            if (RKCloudAVManagerImpl.getInstance().mCallState == 3) {
                callInfo.iceConnectedFailed = false;
                return;
            }
            RKCloudAVManagerImpl.getInstance().mCallState = 3;
            AVAudioHelper.getInstance().startRingTone(2);
            RKCloudAVManagerImpl.getInstance().sendMessage(3, 3000, Boolean.valueOf(callInfo.isVideoCall));
            this.waitAnswerTimer = this.callStateMachine.schedule(this.waitingAnswerTimerTask, 45);
            return;
        }
        if (i11 == 1) {
            onRMC((RMC) callEvent.get(CallStateProcess.KEY_RMC_MSG));
            return;
        }
        if (i11 == 3) {
            onRJC((RJC) callEvent.get(CallStateProcess.KEY_RJC_MSG));
            return;
        }
        if (i11 == 4) {
            callInfo.log("callee_sipreg");
            callInfo.regId = this.callStateMachine.getRongKeJNI().register(callInfo.mCallId, RKCloud.getUid(), RKCloud.getPwd(), callInfo.f113871rs + Constants.COLON_SEPARATOR + callInfo.rsTcpPort);
            return;
        }
        if (i11 == 5) {
            onASR((ASR) callEvent.get(CallStateProcess.KEY_RMC_ASR));
            return;
        }
        if (i11 == 14) {
            RKCloudLog.m121565d(TAG, "recive ice connect failed");
            callInfo.iceConnectedFailed = true;
            return;
        }
        if (i11 == 20) {
            callInfo.hangUpReason = -10000;
            this.callStateMachine.getRongKeJNI().hangup(callInfo.iaxNo);
            return;
        }
        if (i11 == 21) {
            callInfo.hangUpReason = 3006;
            this.callStateMachine.getRongKeJNI().hangup(callInfo.iaxNo);
            return;
        }
        if (i11 == 31) {
            cancelTimer();
            this.callStateMachine.setState(CallState.CALLED_CONNECTING);
            this.callStateMachine.processCallEvent(callEvent);
            return;
        }
        if (i11 == 32) {
            cancelTimer();
            callInfo.hangUpReason = 3004;
            RKCloudAVManagerImpl.getInstance().pushCalleeRejectMessage(callInfo.remoteAccount, callInfo.mCallId, 3004);
            this.callStateMachine.getRongKeJNI().hangup(callInfo.iaxNo);
            return;
        }
        switch (i11) {
            case 10:
                boolean zBooleanValue = ((Boolean) callEvent.get(CallStateProcess.KEY_REGISTER_RESULT)).booleanValue();
                callInfo.log("callee_sipreg", zBooleanValue);
                if (!zBooleanValue) {
                    callInfo.hangUpReason = -10000;
                    this.callStateMachine.getRongKeJNI().hangup(callInfo.iaxNo);
                    break;
                } else {
                    if (callInfo.isVideoCall) {
                        RKCloudAVManagerImpl.getInstance().createVideoView();
                    }
                    callInfo.log("callee_set_callersdp");
                    callInfo.log("callee_sdp");
                    this.callStateMachine.getRongKeJNI().createAnswer(callInfo.remoteSdp);
                    break;
                }
            case 11:
                cancelTimer();
                break;
            case 12:
                cancelTimer();
                break;
        }
    }

    public CalledPrepareProcess(CallStateMachine callStateMachine) {
        this.callStateMachine = callStateMachine;
    }
}
