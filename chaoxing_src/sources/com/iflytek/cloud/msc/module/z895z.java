package com.iflytek.cloud.msc.module;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechUtility;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.HashSet;
import m90.C37700a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class z895z extends Handler {
    protected static final int MSG_CLEAR = 20;
    protected static final int MSG_DOWNLOAD = 11;
    protected static final int MSG_END = 21;
    protected static final int MSG_ISV_REQUEST = 13;
    protected static final int MSG_NET_PERF = 7;
    protected static final int MSG_NET_TIMEOUT = 8;
    protected static final int MSG_RECORD_AUDIO = 2;
    protected static final int MSG_RECORD_STOPD = 3;
    protected static final int MSG_REQUEST_RESULT = 22;
    protected static final int MSG_RESULT = 4;
    protected static final int MSG_SEARCH = 12;
    protected static final int MSG_SESSION_BEGIN = 1;
    protected static final int MSG_SPEECH_TIMEOUT = 9;
    protected static final int MSG_START = 0;
    protected static final int MSG_TTS_AUDIO = 5;
    protected static final int MSG_UPLOAD = 10;
    public static final String TAG_DOWNFLOW = "downflow";
    public static final String TAG_LOGIN_ID = "loginid";
    public static final String TAG_NETPERF = "netperf";
    public static final String TAG_UPFLOW = "upflow";
    protected static final HashSet<z895z> sInstances = new HashSet<>();
    protected Context mContext;
    protected int mNetTimeOut;
    private C37700a mParam;
    public int mSampleRate;
    protected int mSpeechTimeOut;
    private volatile z235z mStatus;
    protected long mStatusBegin;
    private HandlerThread mThread;
    protected volatile boolean mUserCancel;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum z235z {
        init,
        start,
        recording,
        waitresult,
        exiting,
        exited
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.iflytek.cloud.msc.module.z895z$z895z, reason: collision with other inner class name */
    public enum EnumC42215z895z {
        max,
        normal
    }

    public z895z(Context context, HandlerThread handlerThread) {
        super(handlerThread.getLooper());
        this.mSpeechTimeOut = 60000;
        this.mSampleRate = 16000;
        this.mContext = null;
        this.mParam = new C37700a();
        this.mUserCancel = false;
        this.mStatus = z235z.init;
        this.mStatusBegin = 0L;
        this.mNetTimeOut = 20000;
        this.mThread = handlerThread;
        this.mContext = context;
        this.mUserCancel = false;
        sInstances.add(this);
    }

    public void cancel(boolean z11) {
        this.mUserCancel = true;
        clearAllMsg();
        exit(null);
    }

    public synchronized void exit(SpeechError speechError) {
        if (speechError != null) {
            try {
                clearAllMsg();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        sendMsg(obtainMessage(21, speechError));
    }

    public abstract String getClientID();

    public abstract String getSessionID();

    public synchronized z235z getStatus() {
        return this.mStatus;
    }

    public boolean isLongInput() {
        return false;
    }

    public void sendMsg(int i11) {
        sendMsg(obtainMessage(i11), EnumC42215z895z.normal, false, 0);
    }

    public synchronized void setStatus(z235z z235zVar) {
        DebugLog.LogD("curStatus=" + this.mStatus + ",setStatus=" + z235zVar);
        z235z z235zVar2 = this.mStatus;
        z235z z235zVar3 = z235z.exited;
        if (z235zVar2 == z235zVar3) {
            return;
        }
        if (this.mStatus != z235z.exiting || z235zVar == z235zVar3) {
            DebugLog.LogD("setStatus success=" + z235zVar);
            this.mStatus = z235zVar;
            this.mStatusBegin = SystemClock.elapsedRealtime();
        }
    }

    private void destroyThread() {
        Looper mainLooper;
        HandlerThread handlerThread = this.mThread;
        if (handlerThread != null && handlerThread.isAlive()) {
            clearAllMsg();
            Context context = this.mContext;
            Thread thread = (context == null || (mainLooper = context.getMainLooper()) == null) ? null : mainLooper.getThread();
            if (this.mContext == null || !this.mThread.equals(thread)) {
                this.mThread.quit();
                DebugLog.LogD("quit current Msc Handler thread");
            }
            this.mThread = null;
        }
        sInstances.remove(this);
    }

    public static boolean isEmpty() {
        return sInstances.isEmpty();
    }

    public void clearAllMsg() {
        DebugLog.LogD("clear all message");
        for (int i11 = 0; i11 < 20; i11++) {
            removeMessages(i11);
        }
    }

    public C37700a getParam() {
        return this.mParam;
    }

    public String getParamEncoding() {
        return this.mParam.m154841d("pte", "utf-8");
    }

    public int getPcmDataCheckDuration() {
        return this.mParam.m154838a(SpeechConstant.AUDIO_PCM_DATA_CHECK_DURATION, 1000);
    }

    public String getResultEncoding() {
        return this.mParam.m154841d("rse", "utf-8");
    }

    public int getSampleRate() {
        return this.mSampleRate;
    }

    public String getTextEncoding() {
        return this.mParam.m154841d(SpeechConstant.TEXT_ENCODING, "utf-8");
    }

    public boolean isRunning() {
        return (this.mStatus == z235z.exited || this.mStatus == z235z.exiting || this.mStatus == z235z.init) ? false : true;
    }

    public void onEnd(SpeechError speechError) {
        setStatus(z235z.exited);
        clearAllMsg();
    }

    public void onParseParam() {
        this.mNetTimeOut = this.mParam.m154838a("timeout", this.mNetTimeOut);
        this.mSampleRate = this.mParam.m154838a("sample_rate", this.mSampleRate);
    }

    public void sendMsg(Message message) {
        sendMsg(message, EnumC42215z895z.normal, false, 0);
    }

    public void start() {
        sendMsg(0, EnumC42215z895z.max, false, 0);
    }

    public void startBluetooth() throws SecurityException {
        DebugLog.LogD("startBluetooth enter");
        AudioManager audioManager = (AudioManager) this.mContext.getSystemService("audio");
        audioManager.setBluetoothScoOn(true);
        audioManager.startBluetoothSco();
    }

    public void stopBluetooth() {
        DebugLog.LogD("stopBluetooth enter");
        try {
            AudioManager audioManager = (AudioManager) this.mContext.getSystemService("audio");
            audioManager.setBluetoothScoOn(false);
            audioManager.stopBluetoothSco();
        } catch (SecurityException e11) {
            DebugLog.LogE(e11);
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
        }
    }

    public void updateTimeoutMsg() {
        removeMessages(8);
        sendMsg(8, EnumC42215z895z.normal, false, this.mNetTimeOut);
    }

    public static void timeOutCheck(long j11, int i11) throws SpeechError {
        if (SystemClock.elapsedRealtime() - j11 <= i11) {
        } else {
            throw new SpeechError(20002);
        }
    }

    public String getTag() {
        return getClass().toString();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = message.what;
        if (i11 != 21) {
            try {
                try {
                    try {
                        try {
                            try {
                                if (i11 != 8) {
                                    if (SpeechUtility.getUtility() == null && 1 == message.what) {
                                        DebugLog.LogE("SDK is not init while session begin");
                                        SpeechError speechError = new SpeechError(ErrorCode.ERROR_LOGIN);
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        throw speechError;
                                    }
                                    onMsgProcess(message);
                                } else {
                                    SpeechError speechError2 = new SpeechError(20002);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    throw speechError2;
                                }
                            } catch (SpeechError e11) {
                                DebugLog.LogE(e11);
                                DebugLog.LogD(getTag() + " occur Error = " + e11.toString());
                                exit(e11);
                            }
                        } catch (Throwable th2) {
                            DebugLog.LogE(th2);
                            SpeechError speechError3 = new SpeechError(ErrorCode.ERROR_UNKNOWN);
                            DebugLog.LogD(getTag() + " occur Error = " + speechError3.toString());
                            exit(speechError3);
                        }
                    } catch (Exception e12) {
                        DebugLog.LogE(e12);
                        SpeechError speechError4 = new SpeechError(e12);
                        DebugLog.LogD(getTag() + " occur Error = " + speechError4.toString());
                        exit(speechError4);
                    }
                } catch (IOException e13) {
                    DebugLog.LogE(e13);
                    SpeechError speechError5 = new SpeechError(20010);
                    DebugLog.LogD(getTag() + " occur Error = " + speechError5.toString());
                    exit(speechError5);
                } catch (UnsatisfiedLinkError e14) {
                    DebugLog.LogE(e14);
                    SpeechError speechError6 = new SpeechError(ErrorCode.ERROR_UNSATISFIED_LINK);
                    DebugLog.LogD(getTag() + " occur Error = " + speechError6.toString());
                    exit(speechError6);
                }
            } catch (Throwable th3) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th3;
            }
        } else {
            onEnd((SpeechError) message.obj);
            destroyThread();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public void sendMsg(int i11, EnumC42215z895z enumC42215z895z, boolean z11, int i12) {
        sendMsg(obtainMessage(i11), enumC42215z895z, z11, i12);
    }

    public void setParams(C37700a c37700a) {
        this.mParam = c37700a.clone();
        onParseParam();
    }

    public void sendMsg(Message message, EnumC42215z895z enumC42215z895z, boolean z11, int i11) {
        if (getStatus() != z235z.exited) {
            z235z status = getStatus();
            z235z z235zVar = z235z.exiting;
            if (status != z235zVar) {
                int i12 = message.what;
                if (i12 == 0) {
                    setStatus(z235z.start);
                } else if (i12 == 3) {
                    setStatus(z235z.waitresult);
                } else if (i12 == 21) {
                    setStatus(z235zVar);
                }
                if (z11) {
                    removeMessages(message.what);
                }
                if (enumC42215z895z == EnumC42215z895z.max && i11 <= 0) {
                    sendMessageAtFrontOfQueue(message);
                    return;
                } else {
                    sendMessageDelayed(message, i11);
                    return;
                }
            }
        }
        DebugLog.LogD("send msg failed while status is " + getStatus());
    }

    public z895z(Context context) {
        super(context.getMainLooper());
        this.mSpeechTimeOut = 60000;
        this.mSampleRate = 16000;
        this.mContext = null;
        this.mParam = new C37700a();
        this.mUserCancel = false;
        this.mStatus = z235z.init;
        this.mStatusBegin = 0L;
        this.mNetTimeOut = 20000;
        this.mContext = context;
        this.mUserCancel = false;
    }

    public void onMsgProcess(Message message) throws Throwable {
    }
}
