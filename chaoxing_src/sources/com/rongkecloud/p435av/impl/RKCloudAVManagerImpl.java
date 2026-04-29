package com.rongkecloud.p435av.impl;

import android.annotation.SuppressLint;
import android.hardware.Camera;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceView;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongke.jni.RongKeJNI;
import com.rongkecloud.foundation.common.util.LooperExecutor;
import com.rongkecloud.p435av.RKCloudAVCallInfo;
import com.rongkecloud.p435av.RKCloudAVCallLog;
import com.rongkecloud.p435av.RKCloudAVManager;
import com.rongkecloud.p435av.entity.ASR;
import com.rongkecloud.p435av.entity.AVPushMsg;
import com.rongkecloud.p435av.entity.CallEvent;
import com.rongkecloud.p435av.entity.NCR;
import com.rongkecloud.p435av.entity.RJC;
import com.rongkecloud.p435av.entity.RMC;
import com.rongkecloud.p435av.entity.VideoQuality;
import com.rongkecloud.p435av.interfaces.RKCloudAVNewCallCallBack;
import com.rongkecloud.p435av.interfaces.RKCloudAVStateCallBack;
import com.rongkecloud.p435av.p436db.AVCallLogDao;
import com.rongkecloud.p435av.state.CallStateProcess;
import com.rongkecloud.p435av.util.AVAudioHelper;
import com.rongkecloud.p435av.util.AVAudioUtils;
import com.rongkecloud.p435av.util.Util;
import com.rongkecloud.sdkbase.HttpCallback;
import com.rongkecloud.sdkbase.Progress;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.rongkecloud.sdkbase.Request;
import com.rongkecloud.sdkbase.Result;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.webrtc.SurfaceViewRenderer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKCloudAVManagerImpl extends RKCloudAVManager implements RKCloud.MessageCallBack {
    private static final int CALLTYPE_OUTGOING = 1;
    private static final int DEV_VIDEO_BOTH = 5;
    private static final int DEV_VIDEO_INPUT = 4;
    private static final int LANDSCAPE_CAMERA_RATATION = 0;
    public static final int MSG_WHAT_MISSED_CALL = 1;
    private static final int PORTRAIT_CAMERA_BACK_RATATION = 90;
    private static final int PORTRAIT_CAMERA_FRONT_RATATION = 270;
    private static final String TAG = "RKCloudAVManagerImpl";
    private static AVCallLogDao mCallLogDao;
    private static int mCaptureFrameRate;
    private static int mCaptureHeight;
    private static int mCaptureWidth;
    private static String mLastUserAccount;
    private static RKCloudAVManagerImpl mRKCloudAVManager;
    private static List<String> mSupportedRingFilePostfix;
    private CallStateMachine callStateMachine;
    public CountDownLatch countDownLatch;
    private LooperExecutor looperExecutor;
    private AVConfigManager mAVConfig;
    private AudioManager mAudioManager;
    private RongKeJNI mEngine;
    private SurfaceViewRenderer mLocalSurfaceView;
    public RKCloudAVNewCallCallBack mNewCallCallBack;
    public RKCloudAVStateCallBack mRKCLoudAVStateCallBack;
    private SurfaceViewRenderer mRemoteSurfaceView;
    public int mCallState = 0;
    private int mCameraId = -1;
    private int mOrientation = 1;
    private Handler handler = new Handler(RKCloud.getContext().getMainLooper(), new Handler.Callback() { // from class: com.rongkecloud.av.impl.RKCloudAVManagerImpl.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (1 != message.what) {
                int i11 = message.arg1;
                if (2 == i11) {
                    RKCloudLog.m121568i(RKCloudAVManagerImpl.TAG, "app_report AV_CALL_STATE_RINGBACK");
                    AVAudioHelper.getInstance().startRingTone(1);
                    RKCloudLog.m121568i(RKCloudAVManagerImpl.TAG, String.format(Locale.US, "app_report onStateCallBack state : %d, stateReason : %d", Integer.valueOf(message.arg1), Integer.valueOf(message.arg2)));
                    RKCloudAVManagerImpl.this.mRKCLoudAVStateCallBack.onStateCallBack(message.arg1, message.arg2);
                } else if (3 == i11) {
                    RKCloudAVManagerImpl rKCloudAVManagerImpl = RKCloudAVManagerImpl.this;
                    if (rKCloudAVManagerImpl.mNewCallCallBack != null) {
                        RKCloudLog.m121568i(RKCloudAVManagerImpl.TAG, String.format(Locale.US, "app_report onNewCall account : %s, isVideo : %b", rKCloudAVManagerImpl.callStateMachine.getCallInfo().remoteAccount, Boolean.valueOf(RKCloudAVManagerImpl.this.callStateMachine.getCallInfo().isVideoCall)));
                        RKCloudAVManagerImpl rKCloudAVManagerImpl2 = RKCloudAVManagerImpl.this;
                        rKCloudAVManagerImpl2.mNewCallCallBack.onNewCall(rKCloudAVManagerImpl2.callStateMachine.getCallInfo().remoteAccount, RKCloudAVManagerImpl.this.callStateMachine.getCallInfo().isVideoCall);
                    }
                } else if (RKCloudAVManagerImpl.this.mRKCLoudAVStateCallBack != null) {
                    RKCloudLog.m121568i(RKCloudAVManagerImpl.TAG, String.format(Locale.US, "app_report onStateCallBack state : %d, stateReason : %d", Integer.valueOf(i11), Integer.valueOf(message.arg2)));
                    RKCloudAVManagerImpl.this.mRKCLoudAVStateCallBack.onStateCallBack(message.arg1, message.arg2);
                }
            } else if (RKCloudAVManagerImpl.this.mNewCallCallBack != null) {
                RKCloudLog.m121568i(RKCloudAVManagerImpl.TAG, String.format(Locale.US, "app_report onMissedCall account : %s, isVideo : %b, time : %d", message.getData().getString("name"), Boolean.valueOf(message.getData().getBoolean("isVideoCall")), Long.valueOf(message.getData().getLong("time"))));
                RKCloudAVManagerImpl.this.mNewCallCallBack.onMissedCall(message.getData().getString("name"), message.getData().getBoolean("isVideoCall"), message.getData().getLong("time"));
            }
            return false;
        }
    });

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public synchronized void dial(String str, boolean z11, RKCloudAVStateCallBack rKCloudAVStateCallBack) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------dial--begin----------");
        if (!TextUtils.isEmpty(str) && str.length() <= 50 && rKCloudAVStateCallBack != null) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (!RKCloud.isSDKInitSuccess()) {
                RKCloudLog.m121570w(str2, "dial--SDK has not been initialized.");
                rKCloudAVStateCallBack.onStateCallBack(5, 4);
                return;
            }
            if (lowerCase.equalsIgnoreCase(RKCloud.getUserName())) {
                RKCloudLog.m121570w(str2, "dial--forbid dial to yourself.");
                rKCloudAVStateCallBack.onStateCallBack(5, 3001);
                return;
            }
            int i11 = 8;
            if (CallState.IDLE != this.callStateMachine.getCallState()) {
                RKCloudLog.m121565d(str2, String.format("dial--cur state is %d,so return", Integer.valueOf(this.mCallState)));
                rKCloudAVStateCallBack.onStateCallBack(5, 8);
                return;
            }
            int currentCallno = this.mEngine.getCurrentCallno();
            if (currentCallno >= 0) {
                if (this.mCallState != 0) {
                    RKCloudLog.m121570w(str2, String.format("dial--curr time has av call, iaxNo=%d, so return.", Integer.valueOf(currentCallno)));
                } else {
                    RKCloudLog.m121570w(str2, String.format("dial--curr time has meeting, iaxNo=%d, so return.", Integer.valueOf(currentCallno)));
                    i11 = 9;
                }
                rKCloudAVStateCallBack.onStateCallBack(5, i11);
                return;
            }
            this.mCallState = 1;
            this.mRKCLoudAVStateCallBack = rKCloudAVStateCallBack;
            this.callStateMachine.getCallInfo().reset();
            this.callStateMachine.getRongKeJNI().changeListener(this.callStateMachine, RKCloud.getContext());
            this.callStateMachine.getCallInfo().callStartTime = System.currentTimeMillis();
            this.callStateMachine.getCallInfo().callType = 1;
            this.callStateMachine.getCallInfo().isCaller = true;
            this.callStateMachine.getCallInfo().lastDialTime = System.currentTimeMillis();
            this.callStateMachine.getCallInfo().callStartTime = System.currentTimeMillis();
            this.callStateMachine.getCallInfo().remoteAccount = lowerCase;
            this.callStateMachine.getCallInfo().isVideoCall = z11;
            this.callStateMachine.getCallInfo().mCallId = Util.createNewCallId();
            this.callStateMachine.getCallInfo().mIsCurrVideoOpen = z11;
            this.callStateMachine.setState(CallState.CALLING_PREPARE);
            CallEvent callEvent = new CallEvent();
            callEvent.action = 30;
            this.callStateMachine.processCallEvent(callEvent);
            rKCloudAVStateCallBack.onStateCallBack(this.mCallState, 3000);
            return;
        }
        RKCloudLog.m121570w(str2, "dial--callee account can not be null, and statecallback is not be null also.");
        if (rKCloudAVStateCallBack != null) {
            rKCloudAVStateCallBack.onStateCallBack(5, 3);
        }
    }

    public void sendMessage(int i11, int i12) {
        Message messageObtainMessage = this.handler.obtainMessage();
        messageObtainMessage.arg1 = i11;
        messageObtainMessage.arg2 = i12;
        this.handler.sendMessage(messageObtainMessage);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rongkecloud.av.impl.RKCloudAVManagerImpl$6 */
    public static /* synthetic */ class C300116 {
        static final /* synthetic */ int[] $SwitchMap$com$rongkecloud$av$entity$VideoQuality;

        static {
            int[] iArr = new int[VideoQuality.values().length];
            $SwitchMap$com$rongkecloud$av$entity$VideoQuality = iArr;
            try {
                iArr[VideoQuality.VIDEO_QUALITY_LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$rongkecloud$av$entity$VideoQuality[VideoQuality.VIDEO_QUALITY_MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$rongkecloud$av$entity$VideoQuality[VideoQuality.VIDEO_QUALITY_HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        mSupportedRingFilePostfix = arrayList;
        arrayList.clear();
        mSupportedRingFilePostfix.add("MP3");
        mSupportedRingFilePostfix.add("M4A");
        mSupportedRingFilePostfix.add("WAV");
        mSupportedRingFilePostfix.add("AMR");
        mSupportedRingFilePostfix.add("AWB");
        mSupportedRingFilePostfix.add("WMA");
        mSupportedRingFilePostfix.add("OGG");
    }

    public static synchronized RKCloudAVManagerImpl getInstance() {
        try {
            if (mRKCloudAVManager == null) {
                mRKCloudAVManager = new RKCloudAVManagerImpl();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mRKCloudAVManager;
    }

    private int getRotation(int i11) {
        int i12 = this.mOrientation;
        if (i12 == 0 || i12 != 1) {
            return 0;
        }
        if (1 == i11) {
            return 270;
        }
        return i11 == 0 ? 90 : 0;
    }

    private void hold(final boolean z11) {
        if (-1 == this.callStateMachine.getCallInfo().iaxNo) {
            return;
        }
        this.looperExecutor.execute(new Runnable() { // from class: com.rongkecloud.av.impl.RKCloudAVManagerImpl.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = RKCloudAVManagerImpl.this.callStateMachine.getCallInfo().iaxNo;
                if (-1 == i11) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                RKCloudLog.m121565d(RKCloudAVManagerImpl.TAG, String.format("hold--iaxno=%s, holdstatus=%s", Integer.valueOf(i11), Boolean.valueOf(z11)));
                RKCloudAVManagerImpl.this.mEngine.hold(i11, z11 ? 1 : 0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private void initCallStateMachine() {
        LooperExecutor looperExecutor = this.looperExecutor;
        if (looperExecutor != null) {
            looperExecutor.requestStop();
        }
        LooperExecutor looperExecutor2 = new LooperExecutor();
        this.looperExecutor = looperExecutor2;
        looperExecutor2.setName("av_call_event_dispatcher");
        this.looperExecutor.requestStart();
        this.callStateMachine = new CallStateMachine(this, this.looperExecutor);
    }

    private void onNCR(NCR ncr) {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------onNCR--begin----------");
        if (ncr.srcname.equals(RKCloud.getUserName())) {
            RKCloudLog.m121565d(str, "receiver ncr but src was owner.");
            return;
        }
        int currentCallno = this.mEngine.getCurrentCallno();
        RKCloudLog.m121570w(str, "--------onNCR--callSTATE-------." + this.mCallState + "-------------callNo-------(" + currentCallno);
        if (currentCallno >= 0 || this.callStateMachine.getCallState() != CallState.IDLE) {
            RKCloudLog.m121570w(str, String.format("onNCR--curr time has av call, iaxNo=%d, so callee reject. callState : " + this.callStateMachine.getCallState(), Integer.valueOf(currentCallno)));
            pushCalleeRejectMessage(ncr.srcname, ncr.callId, 3005);
            RKCloudAVCallLog rKCloudAVCallLog = new RKCloudAVCallLog();
            rKCloudAVCallLog.realCallId = ncr.callId;
            rKCloudAVCallLog.callType = 1;
            rKCloudAVCallLog.number = ncr.srcname;
            rKCloudAVCallLog.duration = 0;
            rKCloudAVCallLog.start = ncr.time * 1000;
            rKCloudAVCallLog.realStart = 0L;
            rKCloudAVCallLog.isVideoCall = ncr.isVideoCall;
            addCallLog(rKCloudAVCallLog);
            RKCloudLog.m121565d(str, String.format("onNCR--received new call, but your busy, so reject. username=%s, callId=%s", ncr.srcname, ncr.callId));
            Message messageObtainMessage = this.handler.obtainMessage();
            Bundle bundle = new Bundle();
            bundle.putString("name", ncr.srcname);
            bundle.putBoolean("isVideoCall", ncr.isVideoCall);
            bundle.putLong("time", ncr.time);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.what = 1;
            this.handler.sendMessage(messageObtainMessage);
        } else {
            startMonitor();
            this.callStateMachine.getCallInfo().reset();
            this.callStateMachine.getCallInfo().callStartTime = System.currentTimeMillis();
            this.callStateMachine.getCallInfo().callType = 0;
            this.callStateMachine.getCallInfo().f113871rs = ncr.f113872rs;
            this.callStateMachine.getCallInfo().mCallId = ncr.callId;
            this.callStateMachine.getCallInfo().remoteAccount = ncr.srcname;
            this.callStateMachine.getCallInfo().remoteUid = ncr.src;
            this.callStateMachine.getCallInfo().isVideoCall = ncr.isVideoCall;
            this.callStateMachine.getCallInfo().isCaller = false;
            this.callStateMachine.getCallInfo().mIsCurrVideoOpen = ncr.isVideoCall;
            this.callStateMachine.getCallInfo().iceServer = ncr.iceServer;
            this.callStateMachine.getCallInfo().iceUser = ncr.authName;
            this.callStateMachine.getCallInfo().icePwd = ncr.authPwd;
            this.callStateMachine.getCallInfo().rsTcpPort = ncr.rsTcpPort;
            this.callStateMachine.getCallInfo().rsTlsPort = ncr.rsTlsPort;
            this.callStateMachine.getCallInfo().rsWssPort = ncr.rsWssPort;
            this.callStateMachine.getCallInfo().remoteSdp = ncr.sdp;
            this.callStateMachine.getRongKeJNI().changeListener(this.callStateMachine, RKCloud.getContext());
            CallEvent callEvent = new CallEvent();
            callEvent.action = 4;
            this.callStateMachine.getRongKeJNI().initMediaServer(this.callStateMachine.getCallInfo().iceServer, this.callStateMachine.getCallInfo().iceUser, this.callStateMachine.getCallInfo().icePwd);
            this.callStateMachine.getRongKeJNI().rkcall_media_rtcp(false);
            this.callStateMachine.setState(CallState.CALLED_PREPARE);
            this.callStateMachine.processCallEvent(callEvent);
            RKCloudLog.m121565d(str, "----------onNCR--Notify APP New Call----------");
        }
        RKCloudLog.m121565d(str, "----------onNCR--end----------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processReceivedMsgs(List<String> list) {
        RKCloudLog.m121565d(TAG, "----------processReceivedMsgs--begin----------");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            AVPushMsg aVPushMsgBuild = AVPushMsg.build(new String(it.next()));
            if (aVPushMsgBuild != null) {
                String type = aVPushMsgBuild.getType();
                String str = TAG;
                RKCloudLog.m121565d(str, String.format("processReceivedMsgs-- av received msg: type=%s msg=%s", type, aVPushMsgBuild.getJson()));
                if (NCR.TYPE.equals(type)) {
                    onNCR((NCR) aVPushMsgBuild);
                } else if (RJC.TYPE.equals(type)) {
                    CallEvent callEvent = new CallEvent();
                    if (((RJC) aVPushMsgBuild).destname.equals(RKCloud.getUserName())) {
                        callEvent.action = 3;
                    } else {
                        callEvent.action = 2;
                    }
                    callEvent.put(CallStateProcess.KEY_RJC_MSG, aVPushMsgBuild);
                    this.callStateMachine.processCallEvent(callEvent);
                } else if (RMC.TYPE.equals(type)) {
                    RMC rmc = (RMC) aVPushMsgBuild;
                    if (!TextUtils.isEmpty(RKCloud.getUserName()) && RKCloud.getUserName().equals(rmc.srcname)) {
                        RKCloudLog.m121565d(str, "receiver rmc but src was owner.");
                        return;
                    }
                    CallEvent callEvent2 = new CallEvent();
                    callEvent2.action = 1;
                    callEvent2.put(CallStateProcess.KEY_RMC_MSG, aVPushMsgBuild);
                    this.callStateMachine.processCallEvent(callEvent2);
                } else if (ASR.TYPE.equals(type)) {
                    ASR asr = (ASR) aVPushMsgBuild;
                    if (!TextUtils.isEmpty(RKCloud.getUserName()) && RKCloud.getUserName().equals(asr.srcname)) {
                        RKCloudLog.m121565d(str, "receiver asr but src was owner.");
                        return;
                    }
                    CallEvent callEvent3 = new CallEvent();
                    callEvent3.action = 5;
                    callEvent3.put(CallStateProcess.KEY_RMC_ASR, aVPushMsgBuild);
                    this.callStateMachine.processCallEvent(callEvent3);
                } else {
                    continue;
                }
            }
        }
        RKCloudLog.m121565d(TAG, "----------processReceivedMsgs--end----------");
    }

    private void sendAVPushMessage(String str, final AVPushMsg aVPushMsg) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------sendAVPushMessage--begin----------");
        Request request = new Request(AVHttpRequestType.AV_PUSH_AV_CMD, RKCloud.getAPIHost(), "/3.0/pushMessage.do");
        request.method = Request.Method.POST;
        HashMap<String, String> map = new HashMap<>();
        map.put("dest", str);
        map.put("text", aVPushMsg.getJson());
        map.put("type", aVPushMsg.getType());
        request.params = map;
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.av.impl.RKCloudAVManagerImpl.4
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                RKCloudLog.m121565d(RKCloudAVManagerImpl.TAG, String.format("SEND_AV_PUSH_MSG--result=%s, json=%s", Integer.valueOf(result.getResultCode()), aVPushMsg.getJson()));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.avRequest(request);
        RKCloudLog.m121565d(str2, "----------sendAVPushMessage--end----------");
    }

    public boolean addCallLog(RKCloudAVCallLog rKCloudAVCallLog) {
        AVCallLogDao aVCallLogDao = mCallLogDao;
        if (aVCallLogDao == null) {
            return false;
        }
        return aVCallLogDao.addCallLog(rKCloudAVCallLog);
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public void answer() {
        if (6 == this.mCallState) {
            RKCloudLog.m121568i(TAG, "current AV_CALL_STATE_CONNECTING so answer do nothing.");
            return;
        }
        this.mCallState = 6;
        CallEvent callEvent = new CallEvent();
        callEvent.action = 31;
        this.callStateMachine.processCallEvent(callEvent);
    }

    public void createVideoView() throws InterruptedException {
        this.countDownLatch = new CountDownLatch(1);
        this.handler.post(new Runnable() { // from class: com.rongkecloud.av.impl.RKCloudAVManagerImpl.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RKCloudAVManagerImpl.this.mEngine.setVideoDisplay(RKCloudAVManagerImpl.this.mLocalSurfaceView, RKCloudAVManagerImpl.this.mRemoteSurfaceView);
                int iMin = Math.min(RKCloudAVManagerImpl.mCaptureWidth, RKCloudAVManagerImpl.mCaptureHeight);
                int iMax = Math.max(RKCloudAVManagerImpl.mCaptureWidth, RKCloudAVManagerImpl.mCaptureHeight);
                if (1 == RKCloudAVManagerImpl.this.mOrientation) {
                    RKCloudAVManagerImpl.mCaptureWidth = iMin;
                    RKCloudAVManagerImpl.mCaptureHeight = iMax;
                } else {
                    RKCloudAVManagerImpl.mCaptureWidth = iMax;
                    RKCloudAVManagerImpl.mCaptureHeight = iMin;
                }
                if (RKCloudAVManagerImpl.this.countDownLatch != null) {
                    RKCloudLog.m121565d(RKCloudAVManagerImpl.TAG, "------------------------------------createview ui thread was called-------------------------------------");
                    RKCloudAVManagerImpl.this.countDownLatch.countDown();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        try {
            RKCloudLog.m121565d(TAG, "------------------------------------waiting createview ui thread was called-------------------------------------");
            this.countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public boolean delAllCallLog() {
        AVCallLogDao aVCallLogDao = mCallLogDao;
        if (aVCallLogDao == null) {
            return false;
        }
        return aVCallLogDao.deleteAllCallLog();
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public boolean delCallLogByAccount(String str) {
        if (mCallLogDao == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return mCallLogDao.deleteCallLog(str.toLowerCase(Locale.US));
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public boolean delCallLogById(long j11) {
        AVCallLogDao aVCallLogDao = mCallLogDao;
        if (aVCallLogDao == null) {
            return false;
        }
        return aVCallLogDao.deleteCallLog(j11);
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public RKCloudAVCallInfo getAVCallInfo() {
        RKCloudAVCallInfo rKCloudAVCallInfo = new RKCloudAVCallInfo();
        rKCloudAVCallInfo.peerAccount = this.callStateMachine.getCallInfo().remoteAccount;
        rKCloudAVCallInfo.isCaller = this.callStateMachine.getCallInfo().callType == 1;
        rKCloudAVCallInfo.callState = this.mCallState;
        rKCloudAVCallInfo.callStartTime = this.callStateMachine.getCallInfo().callStartTime;
        rKCloudAVCallInfo.callAnswerTime = this.callStateMachine.getCallInfo().callAnswerTime;
        rKCloudAVCallInfo.isVideoCall = this.callStateMachine.getCallInfo().isVideoCall;
        rKCloudAVCallInfo.isCurrVideoOpen = this.callStateMachine.getCallInfo().mIsCurrVideoOpen;
        if (this.callStateMachine.getCallState() == CallState.IDLE) {
            rKCloudAVCallInfo.callState = 0;
        }
        return rKCloudAVCallInfo;
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public List<RKCloudAVCallLog> getAllCallLogs() {
        AVCallLogDao aVCallLogDao = mCallLogDao;
        return aVCallLogDao == null ? new ArrayList() : aVCallLogDao.queryAllCallLog();
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public String getInCallRing() {
        AVConfigManager aVConfigManager = this.mAVConfig;
        return aVConfigManager == null ? "" : aVConfigManager.getInCallRing();
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public SurfaceView getLocalRenderer() {
        return this.mLocalSurfaceView;
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public String getOutCallRing() {
        AVConfigManager aVConfigManager = this.mAVConfig;
        return aVConfigManager == null ? "" : aVConfigManager.getOutCallRing();
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public SurfaceView getRemoteRenderer() {
        return this.mRemoteSurfaceView;
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public void hangup() {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------hangup--begin----------");
        CallEvent callEvent = new CallEvent();
        callEvent.action = 32;
        this.callStateMachine.processCallEvent(callEvent);
        RKCloudLog.m121565d(str, "----------hangup--end----------");
    }

    public void init() {
        if (this.mAudioManager == null) {
            this.mAudioManager = (AudioManager) RKCloud.getContext().getSystemService("audio");
        }
        initCallStateMachine();
        String userName = !TextUtils.isEmpty(RKCloud.getUserName()) ? RKCloud.getUserName() : "";
        mLastUserAccount = userName;
        if (!TextUtils.isEmpty(userName)) {
            AVCallLogDao aVCallLogDao = new AVCallLogDao(RKCloud.getContext());
            mCallLogDao = aVCallLogDao;
            aVCallLogDao.openDB(String.format(Locale.US, "rkcloud_avsdk_db_%s", mLastUserAccount));
        }
        if (!TextUtils.isEmpty(RKCloud.getUserName())) {
            this.mAVConfig = new AVConfigManager(RKCloud.getContext(), RKCloud.getUserName());
        }
        this.mCameraId = getDefaultCameraId();
        RKCloudLog.m121565d(TAG, "constructor created");
        RKCloud.setMessageCallBack(2, this);
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public void initVideoInfo() {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------initVideoInfo--begin----------");
        RKCloudLog.m121565d(str, "----------initVideoInfo--end----------");
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public void mute(boolean z11) {
        int i11;
        String str = TAG;
        RKCloudLog.m121565d(str, "----------mute--begin----------");
        if (-1 == this.callStateMachine.getCallInfo().iaxNo || -1 == (i11 = this.callStateMachine.getCallInfo().iaxNo)) {
            return;
        }
        RKCloudLog.m121565d(str, String.format("mute--iaxno=%s, mutestatus=%s", Integer.valueOf(i11), Boolean.valueOf(z11)));
        this.mAudioManager.setMicrophoneMute(z11);
        RKCloudLog.m121565d(str, "----------mute--end----------");
    }

    @Override // com.rongkecloud.sdkbase.RKCloud.MessageCallBack
    public void onMessageReceive(final ArrayList<String> arrayList) {
        this.looperExecutor.execute(new Runnable() { // from class: com.rongkecloud.av.impl.RKCloudAVManagerImpl.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.addAll(arrayList);
                    RKCloudAVManagerImpl.this.processReceivedMsgs(arrayList3);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void pushCalledAnswerReceivedMessage(String str, String str2) {
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "----------pushCalledAnswerReceivedMessage--begin----------");
        ASR asr = new ASR();
        asr.callId = str2;
        asr.time = System.currentTimeMillis() / 1000;
        asr.srcname = RKCloud.getUserName();
        asr.destname = RKCloud.getUserName();
        sendAVPushMessage(str, asr);
        RKCloudLog.m121565d(str3, "----------pushCalledAnswerReceivedMessage--end----------");
    }

    public void pushCalleeRejectMessage(String str, String str2, int i11) {
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "----------pushCalleeRejectMessage--begin----------");
        RJC rjc = new RJC();
        rjc.callId = str2;
        rjc.time = System.currentTimeMillis() / 1000;
        rjc.srcname = RKCloud.getUserName();
        rjc.src = RKCloud.getUid() + "";
        rjc.cause = i11;
        rjc.destname = RKCloud.getUserName();
        sendAVPushMessage(str, rjc);
        RKCloudLog.m121565d(str3, "----------pushCalleeRejectMessage--end----------");
    }

    public void pushCallerRejectMessage(String str, String str2) {
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "----------pushCallerRejectMessage--begin----------");
        if (TextUtils.isEmpty(str2)) {
            RKCloudLog.m121565d(str3, "pushCallerRejectMessage-- curr callId has null");
            return;
        }
        RMC rmc = new RMC();
        rmc.callId = str2;
        rmc.time = System.currentTimeMillis() / 1000;
        rmc.srcname = RKCloud.getUserName();
        rmc.src = RKCloud.getUid();
        rmc.isVideoCall = this.callStateMachine.getCallInfo().isVideoCall;
        sendAVPushMessage(str, rmc);
        RKCloudLog.m121565d(str3, "----------pushCallerRejectMessage--end----------");
    }

    public void setAudioMode(boolean z11) {
        this.mAudioManager.setMicrophoneMute(false);
        if (!z11) {
            this.mAudioManager.setMode(0);
            this.mAudioManager.setSpeakerphoneOn(false);
        } else {
            int audioMode = AVAudioUtils.getAudioMode();
            if (this.mAudioManager.getMode() != audioMode) {
                this.mAudioManager.setMode(audioMode);
            }
            this.mAudioManager.setSpeakerphoneOn(false);
        }
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public void setCamera(int i11) {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------setCamera--begin----------");
        int i12 = this.callStateMachine.getCallInfo().iaxNo;
        if (-1 == i12) {
            RKCloudLog.m121570w(str, "setCamera--current time has not call.");
            return;
        }
        if (1 != i11 && i11 != 0) {
            RKCloudLog.m121570w(str, "setCamera--param is error.");
            return;
        }
        if (!Util.checkCameraHardware()) {
            RKCloudLog.m121570w(str, "setCamera--has not camera hardware.");
            return;
        }
        RKCloudLog.m121565d(str, String.format("setCamera--iaxno=%s,cameraId=%s", Integer.valueOf(i12), Integer.valueOf(i11)));
        this.mEngine.SetCamera(i12, i11, this.mOrientation);
        this.mCameraId = i11;
        RKCloudLog.m121565d(str, "----------setCamera--end----------");
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public boolean setInCallRing(String str) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------setInCallRing--begin----------");
        if (this.mAVConfig == null) {
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            int iLastIndexOf = str.lastIndexOf(C3734b.f7400h);
            if (-1 == iLastIndexOf) {
                RKCloudLog.m121570w(str2, "setInCallRing--unsupport file type.");
                return false;
            }
            if (!mSupportedRingFilePostfix.contains(str.substring(iLastIndexOf + 1).toUpperCase(Locale.US))) {
                RKCloudLog.m121570w(str2, "setInCallRing--unsupport file type.");
                return false;
            }
        }
        this.mAVConfig.setInCallRing(str);
        RKCloudLog.m121565d(str2, "----------setInCallRing--end----------");
        return true;
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public void setNewCallCallBack(RKCloudAVNewCallCallBack rKCloudAVNewCallCallBack) {
        this.mNewCallCallBack = rKCloudAVNewCallCallBack;
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public void setOrientation(boolean z11) {
        this.mOrientation = z11 ? 1 : 0;
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public boolean setOutCallRing(String str) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------setOutCallRing--begin----------");
        if (this.mAVConfig == null) {
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            int iLastIndexOf = str.lastIndexOf(C3734b.f7400h);
            if (-1 == iLastIndexOf) {
                RKCloudLog.m121570w(str2, "setOutCallRing--unsupport file type.");
                return false;
            }
            if (!mSupportedRingFilePostfix.contains(str.substring(iLastIndexOf + 1).toUpperCase(Locale.US))) {
                RKCloudLog.m121570w(str2, "setOutCallRing--unsupport file type.");
                return false;
            }
        }
        this.mAVConfig.setOutCallRing(str);
        RKCloudLog.m121565d(str2, "----------setOutCallRing--end----------");
        return true;
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public void setRKCloudAVStateCallBack(RKCloudAVStateCallBack rKCloudAVStateCallBack) {
        this.mRKCLoudAVStateCallBack = rKCloudAVStateCallBack;
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public void setVideoQuality(VideoQuality videoQuality) {
        RKCloudLog.m121568i(TAG, "---------ConfigVideo------------videoQuality : " + videoQuality);
        int i11 = C300116.$SwitchMap$com$rongkecloud$av$entity$VideoQuality[videoQuality.ordinal()];
        if (i11 == 1) {
            this.mEngine.ConfigVideo(this.callStateMachine.getCallInfo().iaxNo, 352, 288, 15);
        } else if (i11 == 2) {
            this.mEngine.ConfigVideo(this.callStateMachine.getCallInfo().iaxNo, 640, 480, 15);
        } else {
            if (i11 != 3) {
                return;
            }
            this.mEngine.ConfigVideo(this.callStateMachine.getCallInfo().iaxNo, 1280, 720, 15);
        }
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public void startVideo() {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------startVideo--begin----------");
        int i11 = this.callStateMachine.getCallInfo().iaxNo;
        if (-1 != i11) {
            RKCloudLog.m121565d(str, String.format("startVideo--capture config info: width:%d, height:%d, framerate:%d", Integer.valueOf(mCaptureWidth), Integer.valueOf(mCaptureHeight), Integer.valueOf(mCaptureFrameRate)));
            this.mEngine.StartVideo(i11, 5);
        }
        RKCloudLog.m121565d(str, "----------startVideo--end----------");
    }

    @Override // com.rongkecloud.p435av.RKCloudAVManager
    public void stopVideo() {
        int i11 = this.callStateMachine.getCallInfo().iaxNo;
        if (-1 == i11 || !this.callStateMachine.getCallInfo().mIsCurrVideoOpen) {
            return;
        }
        this.callStateMachine.getCallInfo().mIsCurrVideoOpen = false;
        this.mEngine.StopVideo(i11, 4);
    }

    public void unInit() {
        if (mCallLogDao != null) {
            mCallLogDao = null;
        }
        hangup();
    }

    private RKCloudAVManagerImpl() {
        this.mEngine = null;
        this.mEngine = RongKeJNI.getInstance();
    }

    private void exportChatSdkDB(String str) throws Throwable {
        FileInputStream fileInputStream;
        if (RKCloud.getContext() != null && !TextUtils.isEmpty(str)) {
            String str2 = String.format("rkcloud_avsdk_db_%s", str);
            RKCloud.getContext().getPackageName();
            String str3 = String.format("%s/com.rongkecloud.sdk/%s/av/%s.db", getSdCardPath(), RKCloud.getContext().getPackageName(), str2);
            File file = new File(str3);
            if (file.getParentFile().exists() || file.getParentFile().mkdirs()) {
                if (file.exists()) {
                    file.delete();
                }
                try {
                    if (file.createNewFile()) {
                        FileOutputStream fileOutputStream = null;
                        try {
                            fileInputStream = new FileInputStream(RKCloud.getContext().getDatabasePath(str2));
                            try {
                                FileOutputStream fileOutputStream2 = new FileOutputStream(str3);
                                try {
                                    byte[] bArr = new byte[4089];
                                    while (true) {
                                        int i11 = fileInputStream.read(bArr);
                                        if (i11 > 0) {
                                            fileOutputStream2.write(bArr, 0, i11);
                                        } else {
                                            try {
                                                break;
                                            } catch (IOException unused) {
                                            }
                                        }
                                    }
                                    fileOutputStream2.flush();
                                    fileOutputStream2.close();
                                } catch (Exception unused2) {
                                    fileOutputStream = fileOutputStream2;
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.flush();
                                            fileOutputStream.close();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    if (fileInputStream == null) {
                                        return;
                                    }
                                    fileInputStream.close();
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = fileOutputStream2;
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.flush();
                                            fileOutputStream.close();
                                        } catch (IOException unused4) {
                                        }
                                    }
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                            throw th;
                                        } catch (IOException unused5) {
                                            throw th;
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Exception unused6) {
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Exception unused7) {
                            fileInputStream = null;
                        } catch (Throwable th4) {
                            th = th4;
                            fileInputStream = null;
                        }
                        fileInputStream.close();
                    }
                } catch (IOException unused8) {
                }
            }
        }
    }

    @SuppressLint({"NewApi"})
    private int getDefaultCameraId() {
        if (Util.checkCameraHardware()) {
            if (Camera.getNumberOfCameras() > 1) {
                return 1;
            }
            return 0;
        }
        return -1;
    }

    private static String getSdCardPath() {
        if (Environment.getExternalStorageState().equals("mounted")) {
            return Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        return Environment.getRootDirectory().getAbsolutePath();
    }

    public void switchToIdle() {
        stopMonitor();
        this.mCallState = 0;
        AVAudioHelper.getInstance().stopAudioPlayer();
        setAudioMode(false);
        this.mCameraId = getDefaultCameraId();
        this.mLocalSurfaceView = null;
        this.mRemoteSurfaceView = null;
        this.mOrientation = 1;
    }

    public void sendMessage(Message message) {
        this.handler.sendMessage(message);
    }

    public void sendMessage(int i11, int i12, Object obj) {
        Message messageObtainMessage = this.handler.obtainMessage();
        messageObtainMessage.arg1 = i11;
        messageObtainMessage.arg2 = i12;
        messageObtainMessage.obj = obj;
        this.handler.sendMessage(messageObtainMessage);
    }

    private void startMonitor() {
    }

    private void stopMonitor() {
    }
}
