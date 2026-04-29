package com.rongkecloud.p435av.impl;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongke.jni.RongKeJNI;
import com.rongkecloud.foundation.common.util.LooperExecutor;
import com.rongkecloud.p435av.RKCloudAVCallLog;
import com.rongkecloud.p435av.entity.CallEvent;
import com.rongkecloud.p435av.entity.CallInfo;
import com.rongkecloud.p435av.state.CallStateProcess;
import com.rongkecloud.p435av.state.CalledConnectingProcess;
import com.rongkecloud.p435av.state.CalledPrepareProcess;
import com.rongkecloud.p435av.state.CallingPrepareProcess;
import com.rongkecloud.p435av.state.IdleProcess;
import com.rongkecloud.p435av.state.TalkingProcess;
import com.rongkecloud.p435av.util.AVAudioHelper;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CallStateMachine implements RongKeJNI.StatusListener {
    private static final String TAG = "CallStateMachine";
    private CallInfo callInfo;
    private CallState callState;
    private CallStateProcess callStateProcess;
    private LooperExecutor looperExecutor;
    private RongKeJNI mEngine;
    private ScheduledExecutorService scheduledExecutorService;
    private Object stateLock;
    private Map<CallState, CallStateProcess> stateMap = new HashMap();

    public synchronized void innerSynProcessCallEvent(CallEvent callEvent) {
        this.callStateProcess.processCallEvent(callEvent);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rongkecloud.av.impl.CallStateMachine$3 */
    public static /* synthetic */ class C300053 {
        static final /* synthetic */ int[] $SwitchMap$com$rongkecloud$av$impl$CallState;

        static {
            int[] iArr = new int[CallState.values().length];
            $SwitchMap$com$rongkecloud$av$impl$CallState = iArr;
            try {
                iArr[CallState.CALLING_PREPARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$rongkecloud$av$impl$CallState[CallState.CALLED_CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$rongkecloud$av$impl$CallState[CallState.CALLED_PREPARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$rongkecloud$av$impl$CallState[CallState.TALKING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void initStateMap() {
        this.stateMap.put(CallState.IDLE, new IdleProcess(this));
        this.stateMap.put(CallState.CALLING_PREPARE, new CallingPrepareProcess(this));
        this.stateMap.put(CallState.CALLED_PREPARE, new CalledPrepareProcess(this));
        this.stateMap.put(CallState.CALLED_CONNECTING, new CalledConnectingProcess(this));
        this.stateMap.put(CallState.TALKING, new TalkingProcess(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void procesStateEvent(String str) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------procesStateEvent--begin----------");
        RKCloudLog.m121565d(str2, "procesStateEvent--eventStr: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str.replace("[", "^").replace("]", "*"));
            int i11 = jSONObject.has("activity") ? jSONObject.getInt("activity") : -1;
            int i12 = jSONObject.has("callNo") ? jSONObject.getInt("callNo") : -1;
            RKCloudLog.m121565d(str2, "procesStateEvent--iaxNo=" + i12);
            if (i11 == 0) {
                CallState callState = getCallState();
                CallState callState2 = CallState.IDLE;
                if (callState == callState2) {
                    RKCloudLog.m121570w(str2, "current call state was idle, so not process callfree");
                    return;
                }
                CallEvent callEvent = new CallEvent();
                callEvent.action = 12;
                innerSynProcessCallEvent(callEvent);
                int i13 = this.callInfo.hangUpReason;
                if (i13 > 0 && i13 != 3010) {
                    reciveCallFreeAddCallLog();
                }
                if (this.callInfo.hangUpReason > 0) {
                    if (RKCloudAVManagerImpl.getInstance().mCallState != 0 || this.callInfo.isCaller) {
                        RKCloudLog.m121568i(str2, "callfree report callstate");
                        RKCloudAVManagerImpl.getInstance().sendMessage(5, this.callInfo.hangUpReason);
                    } else {
                        RKCloudLog.m121568i(str2, "callfree report misscall");
                        Message messageObtain = Message.obtain();
                        Bundle bundle = new Bundle();
                        bundle.putString("name", this.callInfo.remoteAccount);
                        bundle.putBoolean("isVideoCall", this.callInfo.isVideoCall);
                        bundle.putLong("time", System.currentTimeMillis() / 1000);
                        messageObtain.setData(bundle);
                        messageObtain.what = 1;
                        RKCloudAVManagerImpl.getInstance().sendMessage(messageObtain);
                    }
                }
                RKCloudAVManagerImpl.getInstance().switchToIdle();
                setState(callState2);
            } else {
                if (i11 == 2) {
                    String strOptString = jSONObject.optString("cid");
                    RKCloudLog.m121565d(str2, String.format("procesStateEvent--curr callid=%s, remote callId=%s", this.callInfo.mCallId, strOptString));
                    if (!TextUtils.isEmpty(strOptString) && strOptString.equals(this.callInfo.mCallId)) {
                        this.callInfo.log("caller_sipring");
                        CallEvent callEvent2 = new CallEvent();
                        callEvent2.action = 13;
                        innerSynProcessCallEvent(callEvent2);
                        this.callInfo.iaxNo = i12;
                        RKCloudLog.m121565d(str2, String.format("procesStateEvent--answer iaxno=%s", Integer.valueOf(i12)));
                        this.callInfo.log("caller_set_calleesdp");
                        this.callInfo.log("caller_sipanswer");
                        this.mEngine.answer(i12);
                    }
                    return;
                }
                if (i11 == 4) {
                    this.callInfo.log("sip_in_answer");
                    RKCloudAVManagerImpl.getInstance().mCallState = 4;
                    AVAudioHelper.getInstance().stopAudioPlayer();
                    if (!this.callInfo.isCaller) {
                        RKCloudAVManagerImpl.getInstance().pushCalledAnswerReceivedMessage(RKCloud.getUserName(), this.callInfo.mCallId);
                    }
                    RKCloudAVManagerImpl.getInstance().setAudioMode(true);
                    CallEvent callEvent3 = new CallEvent();
                    callEvent3.action = 11;
                    innerSynProcessCallEvent(callEvent3);
                    this.callInfo.callAnswerTime = System.currentTimeMillis();
                    setState(CallState.TALKING);
                    RKCloudAVManagerImpl.getInstance().sendMessage(4, 3000);
                    if (this.callInfo.isVideoCall) {
                        RKCloudLog.m121568i(str2, "-------------------------------report video init---------------------------------------------");
                        RKCloudAVManagerImpl.getInstance().sendMessage(11, 3000);
                    }
                }
            }
        } catch (Exception e11) {
            RKCloudLog.m121565d(TAG, "procesStateEvent--exception info=" + e11.getMessage());
            RKCloudAVManagerImpl.getInstance().sendMessage(5, 3009);
            RKCloudAVManagerImpl.getInstance().switchToIdle();
            setState(CallState.IDLE);
        }
        RKCloudLog.m121565d(TAG, "----------procesStateEvent--end----------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processControlEvent(String str) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------processControlEvent--begin----------");
        if (CallState.IDLE == getCallState()) {
            RKCloudLog.m121565d(str2, "procesStateEvent--current call status has idle.");
            return;
        }
        RKCloudLog.m121565d(str2, "processControlEvent--eventStr： " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i11 = jSONObject.getInt("type");
            int i12 = jSONObject.getInt("value");
            if (1 == i11) {
                if (i12 == 1) {
                    RKCloudAVManagerImpl.getInstance().sendMessage(11, 3000);
                } else if (i12 == 2) {
                    RKCloudAVManagerImpl.getInstance().sendMessage(12, 3000);
                } else if (i12 == 4) {
                    this.callInfo.mIsCurrVideoOpen = false;
                    RKCloudAVManagerImpl.getInstance().sendMessage(13, 3000);
                }
            }
        } catch (JSONException e11) {
            RKCloudLog.m121567e(TAG, "processControlEvent--exception info： " + str, e11);
        }
        RKCloudLog.m121565d(TAG, "----------processControlEvent--end----------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processLogEvent(String str) {
        RKCloudLog.m121568i(TAG, "IAX LOG:" + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processRegisterEvent(String str) {
        JSONObject jSONObject;
        int iOptInt;
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------processRegisterEvent--begin----------");
        if (CallState.IDLE == getCallState()) {
            RKCloudLog.m121565d(str2, "processRegisterEvent--current call status has idle.");
            return;
        }
        RKCloudLog.m121565d(str2, "processRegisterEvent--eventstring=" + str);
        CallEvent callEvent = new CallEvent();
        callEvent.action = 10;
        try {
            jSONObject = new JSONObject(str);
            iOptInt = jSONObject.optInt("id");
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "processRegisterEvent--exception info=" + e11.getMessage());
            callEvent.put(CallStateProcess.KEY_REGISTER_RESULT, Boolean.FALSE);
            processCallEvent(callEvent);
        }
        if (iOptInt != this.callInfo.regId) {
            RKCloudLog.m121570w(str2, "recive register event, but register id not equals, recId : " + iOptInt + ", regId : " + this.callInfo.regId);
            return;
        }
        int i11 = jSONObject.getInt("reply");
        RKCloudLog.m121565d(str2, "processRegisterEvent--register result=" + i11);
        callEvent.put(CallStateProcess.KEY_REGISTER_RESULT, Boolean.valueOf(i11 == 0));
        processCallEvent(callEvent);
        RKCloudLog.m121565d(TAG, "----------processRegisterEvent--end----------");
    }

    private void reciveCallFreeAddCallLog() {
        RKCloudAVCallLog rKCloudAVCallLog = new RKCloudAVCallLog();
        CallInfo callInfo = this.callInfo;
        rKCloudAVCallLog.realCallId = callInfo.mCallId;
        rKCloudAVCallLog.number = callInfo.remoteAccount;
        rKCloudAVCallLog.isVideoCall = callInfo.isVideoCall;
        rKCloudAVCallLog.start = callInfo.callStartTime;
        int i11 = C300053.$SwitchMap$com$rongkecloud$av$impl$CallState[this.callState.ordinal()];
        if (i11 == 1) {
            rKCloudAVCallLog.callType = 2;
            rKCloudAVCallLog.duration = 0;
        } else if (i11 == 2 || i11 == 3) {
            rKCloudAVCallLog.callType = 1;
            rKCloudAVCallLog.duration = 0;
        } else if (i11 == 4) {
            CallInfo callInfo2 = this.callInfo;
            rKCloudAVCallLog.callType = callInfo2.callType == 0 ? 3 : 2;
            rKCloudAVCallLog.duration = callInfo2.callAnswerTime > 0 ? (int) Math.ceil((System.currentTimeMillis() - this.callInfo.callAnswerTime) / 1000) : 0;
            rKCloudAVCallLog.realStart = this.callInfo.callAnswerTime;
        }
        String str = TAG;
        RKCloudLog.m121565d(str, "add log : " + rKCloudAVCallLog);
        RKCloudLog.m121568i(str, "add calllog result : " + RKCloudAVManagerImpl.getInstance().addCallLog(rKCloudAVCallLog));
    }

    public CallInfo getCallInfo() {
        return this.callInfo;
    }

    public CallState getCallState() {
        CallState callState;
        synchronized (this.stateLock) {
            callState = this.callState;
        }
        return callState;
    }

    public RongKeJNI getRongKeJNI() {
        return this.mEngine;
    }

    @Override // com.rongke.jni.RongKeJNI.StatusListener
    public void onEvent(final int i11, final String str) {
        this.looperExecutor.asyExecute(new Runnable() { // from class: com.rongkecloud.av.impl.CallStateMachine.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws IOException {
                NBSRunnableInstrumentation.preRunMethod(this);
                RKCloudLog.m121568i(CallStateMachine.TAG, String.format("onEvent--type=%s,json=%s", Integer.valueOf(i11), str));
                int i12 = i11;
                if (i12 == 0) {
                    CallStateMachine.this.processRegisterEvent(str);
                } else if (i12 == 1) {
                    CallStateMachine.this.procesStateEvent(str);
                } else if (i12 == 3) {
                    CallStateMachine.this.processLogEvent(str);
                } else if (i12 != 6) {
                    switch (i12) {
                        case 100:
                            CallStateMachine.this.gatheringSDP(str);
                            break;
                        case 101:
                            CallStateMachine.this.callInfo.log("ice_connected");
                            break;
                        case 102:
                            CallEvent callEvent = new CallEvent();
                            callEvent.action = 14;
                            CallStateMachine.this.processCallEvent(callEvent);
                            break;
                    }
                } else {
                    CallStateMachine.this.processControlEvent(str);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void processCallEvent(final CallEvent callEvent) {
        this.looperExecutor.asyExecute(new Runnable() { // from class: com.rongkecloud.av.impl.CallStateMachine.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CallStateMachine.this.innerSynProcessCallEvent(callEvent);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public ScheduledFuture<?> schedule(Runnable runnable, int i11) {
        return this.scheduledExecutorService.schedule(runnable, i11, TimeUnit.SECONDS);
    }

    public void setState(CallState callState) {
        synchronized (this.stateLock) {
            this.callState = callState;
            this.callStateProcess = this.stateMap.get(callState);
        }
    }

    public CallStateMachine(RKCloudAVManagerImpl rKCloudAVManagerImpl, LooperExecutor looperExecutor) {
        CallState callState = CallState.IDLE;
        this.callState = callState;
        this.stateLock = new Object();
        ScheduledExecutorService scheduledExecutorService = this.scheduledExecutorService;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
        this.scheduledExecutorService = Executors.newScheduledThreadPool(1);
        this.looperExecutor = looperExecutor;
        this.callInfo = new CallInfo();
        initStateMap();
        setState(callState);
        this.mEngine = RongKeJNI.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gatheringSDP(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.callInfo.localSdp = str;
        CallEvent callEvent = new CallEvent();
        callEvent.action = 0;
        processCallEvent(callEvent);
    }
}
