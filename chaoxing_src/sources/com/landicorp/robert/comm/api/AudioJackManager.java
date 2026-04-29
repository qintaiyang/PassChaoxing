package com.landicorp.robert.comm.api;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.landicorp.liu.comm.api.DownloadCallback;
import com.landicorp.robert.comm.adapter.AudioCommAdapter;
import com.landicorp.robert.comm.adapter.CommAdapter;
import com.landicorp.robert.comm.adapter.CommParameter;
import com.landicorp.robert.comm.api.CommunicationManagerBase;
import com.landicorp.robert.comm.control.CCommController;
import com.landicorp.robert.comm.control.CCommControllerEx;
import com.landicorp.robert.comm.control.ICommDebug;
import com.landicorp.robert.comm.control.Logger;
import com.landicorp.robert.comm.setting.AudioCommParam;
import com.landicorp.robert.comm.util.StringUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioJackManager extends CommunicationManagerBase implements CCommController.ICommControllerListener, CommAdapter.ICommAdapterListener<AudioCommParam> {
    private static final long CANCEL_TIMEOUT = 8000;
    public static final int ERROR_AUDIOJACK_AUDIOFOCUSLOSS = 15;
    public static final int ERROR_AUDIOJACK_BE_CANCELING = -3;
    public static final int ERROR_AUDIOJACK_BYTE_FORMAT_ERROR = 6;
    public static final int ERROR_AUDIOJACK_CANCEL_FAIL = 13;
    public static final int ERROR_AUDIOJACK_CANCEL_NOT_NEED = -1;
    public static final int ERROR_AUDIOJACK_CANCEL_SUCCESS = 12;
    public static final int ERROR_AUDIOJACK_DECODE_WAVE_FAIL = 3;
    public static final int ERROR_AUDIOJACK_DEVICE_NOT_OPEN = -2;
    public static final int ERROR_AUDIOJACK_EXCHANGE_NOT_COMPLETE = -1;
    public static final int ERROR_AUDIOJACK_EXCHANGE_STATE_ERROR = 11;
    public static final int ERROR_AUDIOJACK_FRAME_FORMAT_ERROR = 7;
    public static final int ERROR_AUDIOJACK_INIT_AUDIORECORD_FAIL = -2;
    public static final int ERROR_AUDIOJACK_INIT_AUDIOTRACK_FAIL = -1;
    public static final int ERROR_AUDIOJACK_MEMORY_NOT_ENOUGH = 4;
    public static final int ERROR_AUDIOJACK_NODEVICEDETECT = 14;
    public static final int ERROR_AUDIOJACK_NO_DEVICE_DETECTED = -4;
    public static final int ERROR_AUDIOJACK_READ_DATA_ERROR = 10;
    public static final int ERROR_AUDIOJACK_SHAKE_FAIL = -3;
    public static final int ERROR_AUDIOJACK_SUCCESS = 0;
    public static final int ERROR_AUDIOJACK_TIMEOUT = 5;
    public static final int ERROR_AUDIOJACK_UNKNOW_ERROR = 8;
    public static final int ERROR_AUDIOJACK_WRITE_DATA_ERROR = 9;
    private static final String LOG_FILENAME = "I-AudioJackManger.txt";
    private static final int SLEEP_TIME_JOIN_THREADEXIT = 10000;
    public static final String STR_CANCEL_FAILURE = "Cancel exchange failure.";
    public static final String STR_CANCEL_SUCCESS = "Cancel exchange success.";
    private static final int WAIT_TIMEOUT = 12000;
    private static final String libVersion = "2.2.23.0922";
    private static AudioJackManager mManagerInstance;
    private AudioCommAdapter mAudioCommAdapter;
    private CCommController mCommController;
    private Context mContext;
    private CommunicationCallBack mCallBack = null;
    private boolean mWaitFlag = false;
    private Object mWaitLock = new Object();
    private boolean mOpenFlag = false;
    private Timer mExchangeTimer = null;
    private CalibrateParamCallback mCalibrateCallback = null;
    private List<byte[]> mMessageList = new ArrayList();
    private List<byte[]> mDataList = new ArrayList();
    private CommunicationManagerBase.CommunicationMode mCommMode = CommunicationManagerBase.CommunicationMode.MODE_DUPLEX;
    private CommunicationState mCommState = CommunicationState.STATE_CLOSED;
    private CallBackHandler mCallBackHandler = null;
    private HandlerThread mCallBackThread = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class CallBackHandler extends Handler {
        public static final int CALLBACK_ON_ERROR = 5;
        public static final int CALLBACK_ON_PROGRESS = 2;
        public static final int CALLBACK_ON_RECEIVE = 3;
        public static final int CALLBACK_ON_SENDOK = 1;
        public static final int CALLBACK_ON_TIMEOUT = 4;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public class CallBackParams {

            /* renamed from: cb */
            public CommunicationCallBack f108355cb;
            public byte[] data = null;
            public int code = 0;
            public String details = null;

            public CallBackParams(CommunicationCallBack communicationCallBack) {
                this.f108355cb = communicationCallBack;
            }
        }

        public CallBackHandler(Looper looper) {
            super(looper);
        }

        public void PostMessageForError(int i11, String str, CommunicationCallBack communicationCallBack) {
            CallBackParams callBackParams = new CallBackParams(communicationCallBack);
            callBackParams.code = i11;
            callBackParams.details = str;
            obtainMessage(5, callBackParams).sendToTarget();
        }

        public void PostMessageForProgress(byte[] bArr, CommunicationCallBack communicationCallBack) {
            CallBackParams callBackParams = new CallBackParams(communicationCallBack);
            callBackParams.data = bArr;
            obtainMessage(2, callBackParams).sendToTarget();
        }

        public void PostMessageForReceive(byte[] bArr, CommunicationCallBack communicationCallBack) {
            CallBackParams callBackParams = new CallBackParams(communicationCallBack);
            callBackParams.data = bArr;
            obtainMessage(3, callBackParams).sendToTarget();
        }

        public void PostMessageForSendOK(CommunicationCallBack communicationCallBack) {
            obtainMessage(1, new CallBackParams(communicationCallBack)).sendToTarget();
        }

        public void PostMessageForTimeout(CommunicationCallBack communicationCallBack) {
            obtainMessage(4, new CallBackParams(communicationCallBack)).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            CallBackParams callBackParams = (CallBackParams) message.obj;
            if (callBackParams == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            CommunicationCallBack communicationCallBack = callBackParams.f108355cb;
            if (communicationCallBack == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = message.what;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                communicationCallBack.onError(callBackParams.code, callBackParams.details);
                            }
                        } else {
                            communicationCallBack.onTimeout();
                        }
                    } else {
                        communicationCallBack.onReceive(callBackParams.data);
                    }
                } else {
                    communicationCallBack.onProgress(callBackParams.data);
                }
            } else {
                communicationCallBack.onSendOK();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CommunicationState {
        STATE_CLOSED,
        STATE_OPENING,
        STATE_IDLE,
        STATE_SENDING,
        STATE_RECVING,
        STATE_CANCELING,
        STATE_CLOSING;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static CommunicationState[] valuesCustom() {
            CommunicationState[] communicationStateArrValuesCustom = values();
            int length = communicationStateArrValuesCustom.length;
            CommunicationState[] communicationStateArr = new CommunicationState[length];
            System.arraycopy(communicationStateArrValuesCustom, 0, communicationStateArr, 0, length);
            return communicationStateArr;
        }
    }

    public static synchronized AudioJackManager getInstance(Context context) {
        AudioJackManager audioJackManager = mManagerInstance;
        if (audioJackManager != null) {
            return audioJackManager;
        }
        if (context == null) {
            return null;
        }
        AudioJackManager audioJackManager2 = new AudioJackManager(context);
        mManagerInstance = audioJackManager2;
        return audioJackManager2;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized boolean calibrateCommParameter(String str, CalibrateParamCallback calibrateParamCallback) {
        if (calibrateParamCallback == null) {
            return false;
        }
        this.mCalibrateCallback = calibrateParamCallback;
        return this.mAudioCommAdapter.startAdapt();
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int cancelExchange() {
        synchronized (this.mWaitLock) {
            if (!this.mCommController.isOpened() || !this.mOpenFlag) {
                return -2;
            }
            if (!isWiredHeadsetOn()) {
                return -4;
            }
            if (CommunicationManagerBase.CommunicationMode.MODE_DUPLEX != this.mCommMode && CommunicationState.STATE_CANCELING == this.mCommState) {
                return -3;
            }
            cancelExchangeTimer();
            if (this.mCommController.SendCancel() != 0) {
                Logger.shareInstance().writeLog(LOG_FILENAME, "SendCancel Fail...");
                return -2;
            }
            this.mCommState = CommunicationState.STATE_CANCELING;
            launchExchangeTimer(new TimerTask() { // from class: com.landicorp.robert.comm.api.AudioJackManager.2
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    synchronized (AudioJackManager.this.mWaitLock) {
                        try {
                            if (CommunicationManagerBase.CommunicationMode.MODE_DUPLEX != AudioJackManager.this.mCommMode && CommunicationState.STATE_CANCELING == AudioJackManager.this.mCommState) {
                                AudioJackManager.this.mCommController.flushSending();
                                AudioJackManager.this.mCommState = CommunicationState.STATE_IDLE;
                                if (AudioJackManager.this.mCallBack != null && AudioJackManager.this.mCallBackHandler != null) {
                                    AudioJackManager.this.mCallBackHandler.PostMessageForError(13, AudioJackManager.STR_CANCEL_FAILURE, AudioJackManager.this.mCallBack);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }, CANCEL_TIMEOUT);
            return 0;
        }
    }

    public synchronized void closeAudioResource() {
        closeResource();
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized void closeDevice() {
        synchronized (this.mWaitLock) {
            try {
                if (this.mCommController.isOpened() && this.mOpenFlag) {
                    cancelExchangeTimer();
                    if (isWiredHeadsetOn()) {
                        this.mCommState = CommunicationState.STATE_CLOSING;
                        if (this.mCommController.SendShutDown() == 0 && !waitfor(12000L)) {
                            Logger.shareInstance().writeLog(LOG_FILENAME, "closeDevice waitfor timeout...");
                        }
                    }
                }
                closeResource();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized void closeResource() {
        this.mCommController.Close();
        cancelExchangeTimer();
        synchronized (this.mWaitLock) {
            this.mOpenFlag = false;
            this.mCommState = CommunicationState.STATE_CLOSED;
            HandlerThread handlerThread = this.mCallBackThread;
            if (handlerThread != null) {
                handlerThread.quit();
                if (this.mCallBackThread.getId() != Thread.currentThread().getId()) {
                    try {
                        this.mCallBackThread.join(10000L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
                this.mCallBackThread = null;
                this.mCallBackHandler = null;
            }
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void downLoad(String str, DownloadCallback downloadCallback) {
        throw new UnsupportedOperationException();
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int exchangeData(List<Byte> list, long j11, CommunicationCallBack communicationCallBack) {
        synchronized (this.mWaitLock) {
            if (!this.mCommController.isOpened() || !this.mOpenFlag) {
                return -2;
            }
            if (!isWiredHeadsetOn()) {
                return -4;
            }
            if (CommunicationState.STATE_IDLE != this.mCommState && CommunicationManagerBase.CommunicationMode.MODE_DUPLEX != this.mCommMode) {
                return -1;
            }
            this.mCallBack = communicationCallBack;
            cancelExchangeTimer();
            this.mDataList.clear();
            this.mMessageList.clear();
            if (this.mCommController.SendData(StringUtil.ByteList2byteArray(list)) != 0) {
                Logger.shareInstance().writeLog(LOG_FILENAME, "SendData Fail...");
                return -2;
            }
            this.mCommState = CommunicationState.STATE_SENDING;
            launchExchangeTimer(new TimerTask() { // from class: com.landicorp.robert.comm.api.AudioJackManager.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    synchronized (AudioJackManager.this.mWaitLock) {
                        try {
                            if (CommunicationState.STATE_RECVING == AudioJackManager.this.mCommState || CommunicationState.STATE_SENDING == AudioJackManager.this.mCommState) {
                                if (CommunicationManagerBase.CommunicationMode.MODE_MASTERSLAVE == AudioJackManager.this.mCommMode) {
                                    AudioJackManager.this.mCommController.flushSending();
                                    AudioJackManager.this.mCommState = CommunicationState.STATE_IDLE;
                                    if (AudioJackManager.this.mCallBack != null && AudioJackManager.this.mCallBackHandler != null) {
                                        AudioJackManager.this.mCallBackHandler.PostMessageForTimeout(AudioJackManager.this.mCallBack);
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }, j11);
            return 0;
        }
    }

    public synchronized ICommDebug getDebugCtrl() {
        return Logger.shareInstance();
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized boolean isConnected() {
        synchronized (this.mWaitLock) {
            if (!this.mCommController.isOpened() || !this.mOpenFlag) {
                return false;
            }
            return isWiredHeadsetOn();
        }
    }

    @Override // com.landicorp.robert.comm.adapter.CommAdapter.ICommAdapterListener
    public void onProgress(double d11) {
        synchronized (this) {
            try {
                CalibrateParamCallback calibrateParamCallback = this.mCalibrateCallback;
                if (calibrateParamCallback != null) {
                    calibrateParamCallback.onProgress(d11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int openDevice(String str, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode, int i11, int i12) {
        return 0;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int openDeviceWithSetpin(String str, String str2, CommunicationCallBack communicationCallBack) {
        return openDevice(str, communicationCallBack);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized void stopCalibrate() {
        this.mAudioCommAdapter.stopAdapt();
    }

    public static String getLibVersion() {
        return libVersion;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void breakOpenProcess() {
        throw new UnsupportedOperationException();
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void cancelDownload() {
        throw new UnsupportedOperationException();
    }

    public void cancelExchangeTimer() {
        synchronized (this.mWaitLock) {
            try {
                Timer timer = this.mExchangeTimer;
                if (timer != null) {
                    timer.cancel();
                    this.mExchangeTimer = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void downLoad(String str, DownloadCallback downloadCallback, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public ArrayList<DeviceInfo> getBondedDevices() {
        throw new UnsupportedOperationException();
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int getCommunicationMode() {
        return this.mCommMode == CommunicationManagerBase.CommunicationMode.MODE_DUPLEX ? 1 : 0;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public CommunicationManagerBase.DeviceCommunicationChannel getDeviceCommunicationChannel() {
        return CommunicationManagerBase.DeviceCommunicationChannel.AUDIOJACK;
    }

    public boolean isWiredHeadsetOn() {
        Context context = this.mContext;
        if (context != null) {
            return ((AudioManager) context.getSystemService("audio")).isWiredHeadsetOn();
        }
        return false;
    }

    public void launchExchangeTimer(TimerTask timerTask, long j11) {
        synchronized (this.mWaitLock) {
            if (timerTask != null && j11 > 0) {
                try {
                    Timer timer = this.mExchangeTimer;
                    if (timer != null) {
                        timer.cancel();
                    }
                    Timer timer2 = new Timer("Robert.AudioJackManager.Exchange.Timer", true);
                    this.mExchangeTimer = timer2;
                    timer2.schedule(timerTask, j11);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void newDownload(String str, DownloadCallback downloadCallback) {
        throw new UnsupportedOperationException();
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onCancel(byte[] bArr) {
        synchronized (this.mWaitLock) {
            try {
                if (this.mOpenFlag) {
                    CommunicationState communicationState = CommunicationState.STATE_CANCELING;
                    CommunicationState communicationState2 = this.mCommState;
                    if (communicationState == communicationState2 || (CommunicationManagerBase.CommunicationMode.MODE_DUPLEX == this.mCommMode && CommunicationState.STATE_CLOSING != communicationState2 && CommunicationState.STATE_CLOSED != communicationState2)) {
                        cancelExchangeTimer();
                        this.mCommState = CommunicationState.STATE_IDLE;
                        if (this.mCallBack != null) {
                            Logger.shareInstance().writeLog(LOG_FILENAME, "onCancel : onError cancel success.");
                            CallBackHandler callBackHandler = this.mCallBackHandler;
                            if (callBackHandler != null) {
                                callBackHandler.PostMessageForError(12, STR_CANCEL_SUCCESS, this.mCallBack);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.adapter.CommAdapter.ICommAdapterListener
    public void onComplete(int i11, AudioCommParam audioCommParam) {
        synchronized (this) {
            try {
                CalibrateParamCallback calibrateParamCallback = this.mCalibrateCallback;
                if (calibrateParamCallback != null) {
                    calibrateParamCallback.onComplete(i11, new CommParameter(audioCommParam, CommParameter.CommParamType.TYPE_AUDIOJACK));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onData(byte[] bArr) {
        synchronized (this.mWaitLock) {
            try {
                if (this.mOpenFlag) {
                    CommunicationState communicationState = CommunicationState.STATE_RECVING;
                    CommunicationState communicationState2 = this.mCommState;
                    if (communicationState == communicationState2 || !(CommunicationManagerBase.CommunicationMode.MODE_DUPLEX != this.mCommMode || CommunicationState.STATE_CLOSING == communicationState2 || CommunicationState.STATE_CLOSED == communicationState2)) {
                        cancelExchangeTimer();
                        this.mCommState = CommunicationState.STATE_IDLE;
                        if (this.mCallBack != null) {
                            Logger.shareInstance().writeLog(LOG_FILENAME, "onData : onReceive = " + bArr.length);
                            CallBackHandler callBackHandler = this.mCallBackHandler;
                            if (callBackHandler != null) {
                                callBackHandler.PostMessageForReceive(bArr, this.mCallBack);
                            }
                        }
                    } else if (CommunicationState.STATE_SENDING == communicationState2) {
                        this.mDataList.clear();
                        this.mDataList.add(bArr);
                        Logger.shareInstance().writeLog(LOG_FILENAME, "onData : sending but recv data,then add to dataList");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onError(int i11, String str) {
        synchronized (this.mWaitLock) {
            int i12 = 9;
            try {
                switch (i11) {
                    case -11:
                        return;
                    case -10:
                        i12 = 14;
                        break;
                    case -9:
                        i12 = 15;
                        break;
                    case -8:
                    case -7:
                    default:
                        i12 = 8;
                        break;
                    case -6:
                        i12 = -1;
                        break;
                    case -5:
                        i12 = -2;
                        break;
                    case -4:
                        i12 = 10;
                        break;
                    case -3:
                    case -1:
                        break;
                    case -2:
                        i12 = 5;
                        break;
                }
                if (this.mOpenFlag) {
                    if (14 == i12) {
                        this.mOpenFlag = false;
                    }
                    CommunicationState communicationState = CommunicationState.STATE_RECVING;
                    CommunicationState communicationState2 = this.mCommState;
                    if (communicationState == communicationState2 || CommunicationState.STATE_SENDING == communicationState2 || ((CommunicationState.STATE_CANCELING == communicationState2 && CommunicationManagerBase.CommunicationMode.MODE_MASTERSLAVE == this.mCommMode) || (CommunicationManagerBase.CommunicationMode.MODE_DUPLEX == this.mCommMode && CommunicationState.STATE_CLOSING != communicationState2 && CommunicationState.STATE_CLOSED != communicationState2))) {
                        cancelExchangeTimer();
                        this.mCommState = CommunicationState.STATE_IDLE;
                        if (this.mCallBack != null) {
                            Logger.shareInstance().writeLog(LOG_FILENAME, "onError : onError [" + i12 + "] " + str);
                            CallBackHandler callBackHandler = this.mCallBackHandler;
                            if (callBackHandler != null) {
                                callBackHandler.PostMessageForError(i12, str, this.mCallBack);
                            }
                        }
                    }
                }
                signalfor();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.adapter.CommAdapter.ICommAdapterListener
    public void onInformation(String str, AudioCommParam audioCommParam) {
        synchronized (this) {
            try {
                CalibrateParamCallback calibrateParamCallback = this.mCalibrateCallback;
                if (calibrateParamCallback != null) {
                    calibrateParamCallback.onInformation(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onMessage(byte[] bArr) {
        CallBackHandler callBackHandler;
        synchronized (this.mWaitLock) {
            try {
                if (this.mOpenFlag) {
                    CommunicationState communicationState = CommunicationState.STATE_RECVING;
                    CommunicationState communicationState2 = this.mCommState;
                    if (communicationState == communicationState2 || !(CommunicationManagerBase.CommunicationMode.MODE_DUPLEX != this.mCommMode || CommunicationState.STATE_CLOSING == communicationState2 || CommunicationState.STATE_CLOSED == communicationState2)) {
                        CommunicationCallBack communicationCallBack = this.mCallBack;
                        if (communicationCallBack != null && (callBackHandler = this.mCallBackHandler) != null) {
                            callBackHandler.PostMessageForProgress(bArr, communicationCallBack);
                        }
                    } else if (CommunicationState.STATE_SENDING == communicationState2) {
                        this.mMessageList.add(bArr);
                        Logger.shareInstance().writeLog(LOG_FILENAME, "onData : sending but recv message,then add to messageList = " + this.mMessageList.size());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onParameter(byte[] bArr) {
        synchronized (this.mWaitLock) {
            try {
                if (this.mWaitFlag && CommunicationState.STATE_OPENING == this.mCommState) {
                    cancelExchangeTimer();
                    this.mOpenFlag = true;
                    Logger.shareInstance().writeLog(LOG_FILENAME, "onParameter : open success");
                    signalfor();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onSend(byte b11) {
        synchronized (this.mWaitLock) {
            try {
                if (this.mOpenFlag) {
                    if (b11 == 68) {
                        CommunicationState communicationState = CommunicationState.STATE_SENDING;
                        CommunicationState communicationState2 = this.mCommState;
                        if (communicationState == communicationState2 || (CommunicationManagerBase.CommunicationMode.MODE_DUPLEX == this.mCommMode && CommunicationState.STATE_CLOSING != communicationState2 && CommunicationState.STATE_CLOSED != communicationState2)) {
                            this.mCommState = CommunicationState.STATE_RECVING;
                            if (this.mCallBack != null) {
                                Logger.shareInstance().writeLog(LOG_FILENAME, "onSend : onSendOK");
                                CallBackHandler callBackHandler = this.mCallBackHandler;
                                if (callBackHandler != null) {
                                    callBackHandler.PostMessageForSendOK(this.mCallBack);
                                }
                                if (this.mMessageList.size() > 0) {
                                    Logger.shareInstance().writeLog(LOG_FILENAME, "onSend : onProgress = " + this.mMessageList.size());
                                    if (this.mCallBackHandler != null) {
                                        for (int i11 = 0; i11 < this.mMessageList.size(); i11++) {
                                            this.mCallBackHandler.PostMessageForProgress(this.mMessageList.get(i11), this.mCallBack);
                                        }
                                    }
                                    this.mMessageList.clear();
                                }
                                if (this.mDataList.size() > 0) {
                                    cancelExchangeTimer();
                                    this.mCommState = CommunicationState.STATE_IDLE;
                                    Logger.shareInstance().writeLog(LOG_FILENAME, "onSend : onReceive = " + this.mDataList.size());
                                    CallBackHandler callBackHandler2 = this.mCallBackHandler;
                                    if (callBackHandler2 != null) {
                                        callBackHandler2.PostMessageForReceive(this.mDataList.get(r1.size() - 1), this.mCallBack);
                                    }
                                    this.mDataList.clear();
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onShutdown(byte[] bArr) {
        synchronized (this.mWaitLock) {
            try {
                if (this.mWaitFlag && CommunicationState.STATE_CLOSING == this.mCommState) {
                    cancelExchangeTimer();
                    this.mCommState = CommunicationState.STATE_CLOSED;
                    Logger.shareInstance().writeLog(LOG_FILENAME, "onShutdown : close success");
                    signalfor();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x003a, code lost:
    
        if (r1 == (-5)) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x003c, code lost:
    
        closeResource();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0040, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x004d, code lost:
    
        if (r2 == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0050, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0051, code lost:
    
        r6 = r5.mWaitLock;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0053, code lost:
    
        monitor-enter(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0054, code lost:
    
        r5.mCallBack = r8;
        r5.mCommMode = r9;
        cancelExchangeTimer();
        r5.mOpenFlag = false;
        r7 = new android.os.HandlerThread("Robert.AudioJackManager.CallBackThread");
        r5.mCallBackThread = r7;
        r7.start();
        r5.mCallBackHandler = new com.landicorp.robert.comm.api.AudioJackManager.CallBackHandler(r5, r5.mCallBackThread.getLooper());
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007e, code lost:
    
        if (r5.mCommController.SendParameter() == 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0080, code lost:
    
        closeResource();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0083, code lost:
    
        monitor-exit(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0085, code lost:
    
        return -3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0088, code lost:
    
        r5.mCommState = com.landicorp.robert.comm.api.AudioJackManager.CommunicationState.STATE_OPENING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0092, code lost:
    
        if (waitfor(12000) != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0094, code lost:
    
        com.landicorp.robert.comm.control.Logger.shareInstance().writeLog(com.landicorp.robert.comm.api.AudioJackManager.LOG_FILENAME, "openDevice waitfor timeout...");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a3, code lost:
    
        if (r5.mOpenFlag == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a5, code lost:
    
        r5.mCommState = com.landicorp.robert.comm.api.AudioJackManager.CommunicationState.STATE_IDLE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a9, code lost:
    
        monitor-exit(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ab, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ac, code lost:
    
        closeResource();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00af, code lost:
    
        monitor-exit(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b1, code lost:
    
        return -3;
     */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int openDevice(String str, CommParameter commParameter, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode) {
        int i11;
        closeResource();
        if (!isWiredHeadsetOn()) {
            return -4;
        }
        AudioCommParam audioCommParam = commParameter != null ? commParameter.getAudioCommParam() : null;
        int i12 = 0;
        loop0: while (true) {
            int i13 = -2;
            while (true) {
                i11 = i12 + 1;
                if (i12 < 3) {
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    int iOpen = this.mCommController.Open(audioCommParam, this.mContext, this);
                    if (iOpen == 0) {
                        i13 = 0;
                        break loop0;
                    }
                    if (iOpen != -6) {
                        break;
                    }
                    closeResource();
                    i13 = -1;
                    i12 = i11;
                } else {
                    break loop0;
                }
            }
            closeResource();
            i12 = i11;
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int openDeviceWithSetpin(String str, String str2, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode) {
        return openDevice(str, communicationCallBack, communicationMode);
    }

    public void signalfor() {
        synchronized (this.mWaitLock) {
            this.mWaitFlag = false;
            this.mWaitLock.notify();
        }
    }

    public boolean waitfor(long j11) {
        synchronized (this.mWaitLock) {
            try {
                this.mWaitFlag = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                do {
                    try {
                        this.mWaitLock.wait(j11);
                        if (System.currentTimeMillis() - jCurrentTimeMillis >= j11) {
                            this.mWaitFlag = false;
                            return false;
                        }
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                } while (this.mWaitFlag);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private AudioJackManager(Context context) {
        this.mContext = null;
        this.mCommController = null;
        this.mAudioCommAdapter = null;
        this.mContext = context;
        CCommControllerEx cCommControllerEx = new CCommControllerEx();
        this.mCommController = cCommControllerEx;
        AudioCommAdapter audioCommAdapter = new AudioCommAdapter(cCommControllerEx, this.mContext);
        this.mAudioCommAdapter = audioCommAdapter;
        audioCommAdapter.registerAdapterListener(this);
    }

    public static synchronized AudioJackManager getInstance() {
        AudioJackManager audioJackManager = mManagerInstance;
        if (audioJackManager != null) {
            return audioJackManager;
        }
        return null;
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onDevicePlugged() {
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onDeviceUnplugged() {
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int exchangeData(List<Byte> list, long j11) {
        return exchangeData(list, j11, this.mCallBack);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int openDevice(String str, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode) {
        return openDevice(str, null, communicationCallBack, communicationMode);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int openDevice(String str) {
        return openDevice(str, (CommParameter) null);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int openDevice(String str, CommParameter commParameter) {
        return openDevice(str, commParameter, null, CommunicationManagerBase.CommunicationMode.MODE_MASTERSLAVE);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int openDevice(String str, CommunicationCallBack communicationCallBack) {
        return openDevice(str, null, communicationCallBack, CommunicationManagerBase.CommunicationMode.MODE_DUPLEX);
    }
}
