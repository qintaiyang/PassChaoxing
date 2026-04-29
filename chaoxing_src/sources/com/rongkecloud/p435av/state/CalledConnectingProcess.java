package com.rongkecloud.p435av.state;

import android.os.Bundle;
import android.os.Message;
import com.rongkecloud.p435av.RKCloudAVCallLog;
import com.rongkecloud.p435av.entity.ASR;
import com.rongkecloud.p435av.entity.CallEvent;
import com.rongkecloud.p435av.entity.CallInfo;
import com.rongkecloud.p435av.entity.RJC;
import com.rongkecloud.p435av.entity.RMC;
import com.rongkecloud.p435av.impl.CallStateMachine;
import com.rongkecloud.p435av.impl.RKCloudAVManagerImpl;
import com.rongkecloud.p435av.util.AVAudioHelper;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CalledConnectingProcess extends CallStateProcess {
    private String TAG = getClass().getSimpleName();

    private void onASR(ASR asr) {
        RKCloudLog.m121565d(this.TAG, "----------onASR--begin----------");
        if (!asr.callId.equals(this.callStateMachine.getCallInfo().mCallId)) {
            RKCloudLog.m121565d(this.TAG, String.format("onASR -- receive RJC, callId=%s, currCallId=", asr.callId, this.callStateMachine.getCallInfo().mCallId));
            return;
        }
        this.callStateMachine.getCallInfo().hangUpReason = 3010;
        this.callStateMachine.getRongKeJNI().hangup(this.callStateMachine.getCallInfo().iaxNo);
        RKCloudLog.m121565d(this.TAG, "----------onASR--end----------");
    }

    private void onRJC(RJC rjc) {
        RKCloudLog.m121565d(this.TAG, "----------onRJC--begin----------");
        if (!rjc.callId.equals(this.callStateMachine.getCallInfo().mCallId)) {
            RKCloudLog.m121565d(this.TAG, String.format("onRJC -- receive RJC, callId=%s, currCallId=", rjc.callId, this.callStateMachine.getCallInfo().mCallId));
            return;
        }
        this.callStateMachine.getCallInfo().hangUpReason = rjc.cause;
        this.callStateMachine.getRongKeJNI().hangup(this.callStateMachine.getCallInfo().iaxNo);
        RKCloudLog.m121565d(this.TAG, "----------onRJC--end----------");
    }

    private void onRMC(RMC rmc) {
        RKCloudLog.m121565d(this.TAG, "----------onRMC--begin----------");
        if (rmc.callId.equals(this.callStateMachine.getCallInfo().mCallId)) {
            this.callStateMachine.getCallInfo().hangUpReason = 3008;
            this.callStateMachine.getRongKeJNI().hangup(this.callStateMachine.getCallInfo().iaxNo);
        } else {
            RKCloudAVCallLog rKCloudAVCallLog = new RKCloudAVCallLog();
            rKCloudAVCallLog.realCallId = rmc.callId;
            rKCloudAVCallLog.callType = 1;
            rKCloudAVCallLog.number = rmc.srcname;
            rKCloudAVCallLog.duration = 0;
            rKCloudAVCallLog.start = rmc.time * 1000;
            rKCloudAVCallLog.realStart = 0L;
            rKCloudAVCallLog.isVideoCall = rmc.isVideoCall;
            if (RKCloudAVManagerImpl.getInstance().addCallLog(rKCloudAVCallLog) && RKCloudAVManagerImpl.getInstance().mNewCallCallBack != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString("name", rmc.srcname);
                bundle.putBoolean("isVideoCall", rmc.isVideoCall);
                bundle.putLong("time", rmc.time);
                messageObtain.setData(bundle);
                messageObtain.what = 1;
                RKCloudAVManagerImpl.getInstance().sendMessage(messageObtain);
            }
        }
        RKCloudLog.m121565d(this.TAG, "----------onRMC--end----------");
    }

    @Override // com.rongkecloud.p435av.state.CallStateProcess
    public void processCallEvent(CallEvent callEvent) throws IOException {
        CallInfo callInfo = this.callStateMachine.getCallInfo();
        int i11 = callEvent.action;
        if (i11 == 0) {
            RKCloudLog.m121568i(this.TAG, "recive sdp gather complete.");
            callInfo.log("callee_dial");
            String str = callInfo.localSdp + String.format(Locale.US, "i={\\\"cid\\\":\\\"%s\\\",\\\"uid\\\":\\\"%s\\\"}\r\n", this.callStateMachine.getCallInfo().mCallId, RKCloud.getUid());
            callInfo.iaxNo = this.callStateMachine.getRongKeJNI().dail(callInfo.remoteUid, callInfo.f113871rs + Constants.COLON_SEPARATOR + callInfo.rsTcpPort, RKCloud.getUid() + Constants.COLON_SEPARATOR + RKCloud.getPwd(), callInfo.mCallId, "", str);
            RKCloudLog.m121565d(this.TAG, String.format("answer--callerUid=%s,rs=%s,userinfo=%s,cid=%s, iaxno=%s", callInfo.remoteUid, callInfo.f113871rs, RKCloud.getUid() + Constants.COLON_SEPARATOR + RKCloud.getPwd(), callInfo.mCallId, Integer.valueOf(callInfo.iaxNo)));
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
        if (i11 == 5) {
            onASR((ASR) callEvent.get(CallStateProcess.KEY_RMC_ASR));
            return;
        }
        if (i11 == 12) {
            callInfo.hangUpReason = 3007;
            return;
        }
        if (i11 == 14) {
            RKCloudLog.m121568i(this.TAG, "recive ice connect failed.");
            callInfo.hangUpReason = 3007;
            this.callStateMachine.getRongKeJNI().hangup(this.callStateMachine.getCallInfo().iaxNo);
            return;
        }
        if (i11 != 31) {
            if (i11 != 32) {
                return;
            }
            callInfo.hangUpReason = 3004;
            RKCloudAVManagerImpl.getInstance().pushCalleeRejectMessage(callInfo.remoteAccount, callInfo.mCallId, 3004);
            this.callStateMachine.getRongKeJNI().hangup(this.callStateMachine.getCallInfo().iaxNo);
            return;
        }
        if (callInfo.iceConnectedFailed) {
            RKCloudLog.m121568i(this.TAG, "CalledConnectingProcess ui answer, but ice connectedFailed.");
            AVAudioHelper.getInstance().stopAudioPlayer();
            this.callStateMachine.getRongKeJNI().createAnswer(callInfo.remoteSdp, true);
            return;
        }
        callInfo.log("callee_dial");
        String str2 = callInfo.localSdp + String.format(Locale.US, "i={\\\"cid\\\":\\\"%s\\\",\\\"uid\\\":\\\"%s\\\"}\r\n", this.callStateMachine.getCallInfo().mCallId, RKCloud.getUid());
        callInfo.iaxNo = this.callStateMachine.getRongKeJNI().dail(callInfo.remoteUid, callInfo.f113871rs + Constants.COLON_SEPARATOR + callInfo.rsTcpPort, RKCloud.getUid() + Constants.COLON_SEPARATOR + RKCloud.getPwd(), callInfo.mCallId, "", str2);
        RKCloudLog.m121565d(this.TAG, String.format("answer--callerUid=%s,rs=%s,userinfo=%s,cid=%s, iaxno=%s", callInfo.remoteUid, callInfo.f113871rs, RKCloud.getUid() + Constants.COLON_SEPARATOR + RKCloud.getPwd(), callInfo.mCallId, Integer.valueOf(callInfo.iaxNo)));
    }

    public CalledConnectingProcess(CallStateMachine callStateMachine) {
        this.callStateMachine = callStateMachine;
    }
}
