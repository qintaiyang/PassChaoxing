package com.umeng.commonsdk.framework;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.UMUtils;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMWorkDispatch {
    public static final String GENERAL_CONTENT = "content";
    public static final String GENERAL_HEADER = "header";
    public static final String KEY_EXCEPTION = "exception";
    private static final int MSG_AUTO_PROCESS = 769;
    private static final int MSG_CHECKER_TIMER = 771;
    private static final int MSG_DELAY_PROCESS = 770;
    private static final int MSG_QUIT = 784;
    private static final int MSG_SEND_EVENT = 768;
    private static HandlerThread mNetTask;
    private static C30900a mSender;
    private static Object mSenderInitLock = new Object();
    private static Handler mTaskHandler;

    public static synchronized boolean eventHasExist(int i11) {
        Handler handler = mTaskHandler;
        if (handler == null) {
            return false;
        }
        return handler.hasMessages(i11);
    }

    public static synchronized void removeEvent() {
        Handler handler = mTaskHandler;
        if (handler == null) {
            return;
        }
        handler.removeMessages(MSG_CHECKER_TIMER);
    }

    public static void sendEvent(Context context, int i11, UMLogDataProtocol uMLogDataProtocol, Object obj) {
        sendEventInternal(context, 768, i11, uMLogDataProtocol, obj, 0L);
    }

    public static void Quit() {
        Handler handler = mTaskHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.what = MSG_QUIT;
            mTaskHandler.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void delayProcess() {
        JSONObject jSONObject;
        JSONObject jSONObjectBuildEnvelopeWithExtHeader;
        ULog.m126166d("--->>> delayProcess Enter...");
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> delayProcess Enter...");
        Context appContext = UMModuleRegister.getAppContext();
        if (appContext == null || !UMFrUtils.isOnline(appContext)) {
            return;
        }
        long jMaxDataSpace = UMEnvelopeBuild.maxDataSpace(appContext);
        UMLogDataProtocol callbackFromModuleName = UMModuleRegister.getCallbackFromModuleName("analytics");
        if (callbackFromModuleName != null) {
            try {
                jSONObject = callbackFromModuleName.setupReportData(jMaxDataSpace);
                if (jSONObject == null) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> analyticsCB.setupReportData() return null");
                    return;
                }
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(appContext, th2);
                return;
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        JSONObject jSONObject2 = (JSONObject) jSONObject.opt("header");
        JSONObject jSONObject3 = (JSONObject) jSONObject.opt("content");
        if (jSONObject2 == null || jSONObject3 == null || (jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(appContext, jSONObject2, jSONObject3)) == null) {
            return;
        }
        try {
            if (jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> autoProcess: Build envelope error code: " + jSONObjectBuildEnvelopeWithExtHeader.getInt("exception"));
            }
        } catch (Throwable unused) {
        }
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> autoProcess: removeCacheData ... ");
        callbackFromModuleName.removeCacheData(jSONObjectBuildEnvelopeWithExtHeader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleEvent(Message message) {
        int i11 = message.arg1;
        Object obj = message.obj;
        UMLogDataProtocol callbackFromModuleName = UMModuleRegister.getCallbackFromModuleName(UMModuleRegister.eventType2ModuleName(i11));
        if (callbackFromModuleName != null) {
            ULog.m126166d("--->>> dispatch:handleEvent: call back workEvent with msg type [ 0x" + Integer.toHexString(i11) + "]");
            callbackFromModuleName.workEvent(obj, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleQuit() {
        if (mSender == null || mNetTask == null) {
            return;
        }
        C30900a.m125973c();
        ULog.m126166d("--->>> handleQuit: Quit dispatch thread.");
        mNetTask.quit();
        teardown();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034 A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:13:0x0034, B:12:0x002d, B:5:0x0009, B:7:0x000d, B:9:0x001e), top: B:21:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static synchronized void init() {
        ULog.m126166d("--->>> Dispatch: init Enter...");
        try {
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(UMModuleRegister.getAppContext(), th2);
        }
        if (mNetTask == null) {
            HandlerThread handlerThread = new HandlerThread("work_thread");
            mNetTask = handlerThread;
            handlerThread.start();
            if (mTaskHandler == null) {
                mTaskHandler = new Handler(mNetTask.getLooper()) { // from class: com.umeng.commonsdk.framework.UMWorkDispatch.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        int i11 = message.what;
                        if (i11 == 768) {
                            UMWorkDispatch.handleEvent(message);
                        } else if (i11 == UMWorkDispatch.MSG_QUIT) {
                            UMWorkDispatch.handleQuit();
                        } else if (i11 == UMWorkDispatch.MSG_DELAY_PROCESS) {
                            UMWorkDispatch.delayProcess();
                        } else if (i11 == UMWorkDispatch.MSG_CHECKER_TIMER) {
                            UMWorkDispatch.handleEvent(message);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                };
                ULog.m126166d("--->>> Dispatch: init Exit...");
            } else {
                ULog.m126166d("--->>> Dispatch: init Exit...");
            }
        }
    }

    public static void registerConnStateObserver(UMSenderStateNotify uMSenderStateNotify) {
        if (mSender != null) {
            C30900a.m125967a(uMSenderStateNotify);
        }
    }

    public static void sendDelayProcessMsg(long j11) {
        Handler handler = mTaskHandler;
        if (handler != null) {
            if (handler.hasMessages(MSG_DELAY_PROCESS)) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> MSG_DELAY_PROCESS has exist. do nothing.");
                return;
            }
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> MSG_DELAY_PROCESS not exist. send it.");
            Message messageObtainMessage = mTaskHandler.obtainMessage();
            messageObtainMessage.what = MSG_DELAY_PROCESS;
            mTaskHandler.sendMessageDelayed(messageObtainMessage, j11);
        }
    }

    public static void sendEvent(Context context, int i11, UMLogDataProtocol uMLogDataProtocol, Object obj, long j11) {
        sendEventInternal(context, 768, i11, uMLogDataProtocol, obj, j11);
    }

    public static void sendEventEx(Context context, int i11, UMLogDataProtocol uMLogDataProtocol, Object obj, long j11) {
        sendEventInternal(context, MSG_CHECKER_TIMER, i11, uMLogDataProtocol, obj, j11);
    }

    public static void sendEventInternal(Context context, int i11, int i12, UMLogDataProtocol uMLogDataProtocol, Object obj, long j11) {
        if (context == null || uMLogDataProtocol == null) {
            ULog.m126166d("--->>> Context or UMLogDataProtocol parameter cannot be null!");
            return;
        }
        UMModuleRegister.registerAppContext(context.getApplicationContext());
        if (UMModuleRegister.registerCallback(i12, uMLogDataProtocol)) {
            if (mNetTask == null || mTaskHandler == null) {
                init();
            }
            try {
                if (mTaskHandler != null) {
                    if (UMUtils.isMainProgress(context)) {
                        synchronized (mSenderInitLock) {
                            try {
                                if (mSender == null) {
                                    UMFrUtils.syncLegacyEnvelopeIfNeeded(context);
                                    mSender = new C30900a(context, mTaskHandler);
                                }
                            } finally {
                            }
                        }
                    }
                    Message messageObtainMessage = mTaskHandler.obtainMessage();
                    messageObtainMessage.what = i11;
                    messageObtainMessage.arg1 = i12;
                    messageObtainMessage.obj = obj;
                    mTaskHandler.sendMessageDelayed(messageObtainMessage, j11);
                }
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(UMModuleRegister.getAppContext(), th2);
            }
        }
    }

    private static void teardown() {
        if (mNetTask != null) {
            mNetTask = null;
        }
        if (mTaskHandler != null) {
            mTaskHandler = null;
        }
        if (mSender != null) {
            mSender = null;
        }
    }

    private UMWorkDispatch() {
    }

    public static synchronized boolean eventHasExist() {
        Handler handler = mTaskHandler;
        if (handler == null) {
            return false;
        }
        return handler.hasMessages(MSG_CHECKER_TIMER);
    }

    public static synchronized void removeEvent(int i11) {
        Handler handler = mTaskHandler;
        if (handler == null) {
            return;
        }
        handler.removeMessages(i11);
    }
}
