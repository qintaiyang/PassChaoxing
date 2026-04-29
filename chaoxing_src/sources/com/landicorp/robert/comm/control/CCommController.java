package com.landicorp.robert.comm.control;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import com.landicorp.robert.comm.link.CRoutineHandler;
import com.landicorp.robert.comm.link.CommPackage;
import com.landicorp.robert.comm.link.DecodeThread;
import com.landicorp.robert.comm.link.IToolPack;
import com.landicorp.robert.comm.link.IToolPackContext;
import com.landicorp.robert.comm.link.IToolUnPack;
import com.landicorp.robert.comm.link.PackageTool;
import com.landicorp.robert.comm.link.PlayThread;
import com.landicorp.robert.comm.link.SyncQueue;
import com.landicorp.robert.comm.setting.AudioCommParam;
import com.landicorp.robert.comm.setting.CSetting;
import com.landicorp.robert.comm.setting.CSettingFactory;
import com.landicorp.robert.comm.util.StringUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CCommController {
    public static final int ERROR_CTRL_AUDIORECORD_INIT = -5;
    public static final int ERROR_CTRL_AUDIORECORD_READ = -4;
    public static final int ERROR_CTRL_AUDIOTRACK_INIT = -6;
    public static final int ERROR_CTRL_AUDIOTRACK_WRITE = -3;
    public static final int ERROR_CTRL_ILLEGALARGUMENTS = -8;
    public static final int ERROR_CTRL_LOSSAUDIOFOCUS = -9;
    public static final int ERROR_CTRL_NODEVICEDETECTED = -10;
    public static final int ERROR_CTRL_SEND_DATA_FAIL = -1;
    public static final int ERROR_CTRL_SEND_DATA_TIMEOUT = -2;
    public static final int ERROR_CTRL_UNKNOWE = -3000;
    public static final int ERROR_CTRL_UNOPEN = -7;
    public static final int ERROR_CTRL_UNPACK = -11;
    public static final int ERROR_SUCCESS = 0;
    private static final String LOG_FILENAME = "I-CCommController.txt";
    protected static final int SLEEP_TIME_JOIN_THREADEXIT = 10000;
    protected static final String STR_ERROR_AUDIORECORD_INIT = "Initial or start AudioRecord occur error.";
    protected static final String STR_ERROR_AUDIORECORD_READ = "AudioRecord record data fail.";
    protected static final String STR_ERROR_AUDIOTRACK_INIT = "Initial or start AudioTrack occur error.";
    protected static final String STR_ERROR_AUDIOTRACK_WRITE = "AudioTrack write data fail.";
    protected static final String STR_ERROR_LOSSAUDIOFOCUS = "Can't keep holding the AudioFocus.";
    protected static final String STR_ERROR_NODEVICEDETECTED = "No device detected.";
    protected static final String STR_ERROR_SEND_DEAL_ACK_ERROR = "Deal with ACK of sended sub data wrong.";
    protected static final String STR_ERROR_SEND_WAIT_ACK_TIIMEOUT = "Wait ack of sended sub data timeout.";
    protected static final String STR_ERROR_UNKNOW = "Unknow error.";
    protected static final String STR_ERROR_UNPACK = "Unpack data failure.";
    protected ICommControllerListener mListener = null;
    protected Context mContext = null;
    protected AudioManager mAudioManager = null;
    protected Handler mListenHandler = null;
    protected HandlerThread mListenThread = null;
    protected PlayThread mPlayThread = null;
    protected DecodeThread mDecodeThread = null;
    protected CSetting mSetting = null;
    protected Handler mRoutiHandler = null;
    protected boolean mHaveOpened = false;
    protected HandlerThread mSendThread = null;
    protected SendHandler mSendHandler = null;
    protected RecvThread mRecvThread = null;
    protected SyncQueue<HandoutNotify> mHandoutNotifyQueue = new SyncQueue<>();
    protected Object mListenerProtectLock = new Object();
    protected int mPreSysMediaVolume = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CCtrlRoutineHandler extends CRoutineHandler {
        public CCtrlRoutineHandler(Looper looper) {
            super(looper);
        }

        @Override // com.landicorp.robert.comm.link.CRoutineHandler, android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i11 = message.what;
            if (i11 != -4) {
                if (i11 != -2) {
                    if (i11 != -1) {
                        if (i11 == 0) {
                            Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "CCtrlRoutineHandler - EVENT_PLAY_WRITE_COMPLETE");
                            int i12 = message.arg1;
                            if (i12 != -1 && i12 != 65 && i12 != 78) {
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "EVENT_PLAY_WRITE_COMPLETE - write ok but no send to listenHandler!");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "CCtrlRoutineHandler - EVENT_PLAY_WRITE_FAIL");
                    return;
                }
                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "CCtrlRoutineHandler - EVENT_RECORD_INIT_FAIL:Initial or start AudioRecord occur error.");
                CCommController.this.mListenHandler.obtainMessage(6, -5, 0, CCommController.STR_ERROR_AUDIORECORD_INIT).sendToTarget();
                return;
            }
            Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "CCtrlRoutineHandler - EVENT_PLAY_INIT_FAIL:Initial or start AudioTrack occur error.");
            CCommController.this.mListenHandler.obtainMessage(6, -6, 0, CCommController.STR_ERROR_AUDIOTRACK_INIT).sendToTarget();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CTRL_STATE {
        STATE_SENDING,
        STATE_IDLE,
        STATE_CLOSE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static CTRL_STATE[] valuesCustom() {
            CTRL_STATE[] ctrl_stateArrValuesCustom = values();
            int length = ctrl_stateArrValuesCustom.length;
            CTRL_STATE[] ctrl_stateArr = new CTRL_STATE[length];
            System.arraycopy(ctrl_stateArrValuesCustom, 0, ctrl_stateArr, 0, length);
            return ctrl_stateArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class HandoutNotify {
        public static final int PARAM_INVALID = -1;
        public static final int REQ_EXIT = 3;
        public static final int REQ_READ_FAIL = 2;
        public static final int REQ_SUCC = 0;
        public static final int REQ_WRITE_FAIL = 1;
        private byte[] mData;
        private int mPackNum;
        private int mPackType;
        private int mRequest;

        public HandoutNotify(int i11, int i12, int i13, byte[] bArr) {
            this.mRequest = i11;
            this.mPackType = i12;
            this.mPackNum = i13;
            this.mData = bArr;
        }

        public byte[] GetPackData() {
            return this.mData;
        }

        public int GetPackNum() {
            return this.mPackNum;
        }

        public int GetPackType() {
            return this.mPackType;
        }

        public int GetRequest() {
            return this.mRequest;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ICommControllerListener {
        void onCancel(byte[] bArr);

        void onData(byte[] bArr);

        void onDevicePlugged();

        void onDeviceUnplugged();

        void onError(int i11, String str);

        void onMessage(byte[] bArr);

        void onParameter(byte[] bArr);

        void onSend(byte b11);

        void onShutdown(byte[] bArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class ListenHandler extends Handler {
        public static final int LISTEN_CALLBACK_DEVICEPLUGGED = 7;
        public static final int LISTEN_CALLBACK_DEVICEUNPLUGGED = 8;
        public static final int LISTEN_CALLBACK_ONCANCEL = 3;
        public static final int LISTEN_CALLBACK_ONDATA = 2;
        public static final int LISTEN_CALLBACK_ONERROR = 6;
        public static final int LISTEN_CALLBACK_ONMESSAGE = 5;
        public static final int LISTEN_CALLBACK_ONPARAMETER = 1;
        public static final int LISTEN_CALLBACK_ONSEND = 0;
        public static final int LISTEN_CALLBACK_ONSHUTDOWN = 4;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public ListenHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            synchronized (CCommController.this.mListenerProtectLock) {
                try {
                    CCommController cCommController = CCommController.this;
                    ICommControllerListener iCommControllerListener = cCommController.mListener;
                    if (iCommControllerListener != null && cCommController.mHaveOpened) {
                        if (iCommControllerListener == null) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        switch (message.what) {
                            case 0:
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "ListenCallback - onSend - ");
                                iCommControllerListener.onSend((byte) message.arg1);
                                break;
                            case 1:
                                Object obj = message.obj;
                                if (obj == null) {
                                    obj = new byte[0];
                                }
                                byte[] bArr = (byte[]) obj;
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "ListenCallback - onParameter - " + bArr.length + " " + bArr);
                                iCommControllerListener.onParameter(bArr);
                                break;
                            case 2:
                                Object obj2 = message.obj;
                                if (obj2 == null) {
                                    obj2 = new byte[0];
                                }
                                byte[] bArr2 = (byte[]) obj2;
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "ListenCallback - onData - " + bArr2.length + " " + bArr2);
                                iCommControllerListener.onData(bArr2);
                                break;
                            case 3:
                                Object obj3 = message.obj;
                                if (obj3 == null) {
                                    obj3 = new byte[0];
                                }
                                byte[] bArr3 = (byte[]) obj3;
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "ListenCallback - onCancel - " + bArr3.length + " " + bArr3);
                                iCommControllerListener.onCancel(bArr3);
                                break;
                            case 4:
                                Object obj4 = message.obj;
                                if (obj4 == null) {
                                    obj4 = new byte[0];
                                }
                                byte[] bArr4 = (byte[]) obj4;
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "ListenCallback - onShutDown - " + bArr4.length + " " + bArr4);
                                iCommControllerListener.onShutdown(bArr4);
                                break;
                            case 5:
                                Object obj5 = message.obj;
                                if (obj5 == null) {
                                    obj5 = new byte[0];
                                }
                                byte[] bArr5 = (byte[]) obj5;
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "ListenCallback - onMessage - " + bArr5.length + " " + bArr5);
                                iCommControllerListener.onMessage(bArr5);
                                break;
                            case 6:
                                Object str = message.obj;
                                if (str == null) {
                                    str = new String(CCommController.STR_ERROR_UNKNOW);
                                }
                                String str2 = (String) str;
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "ListenCallback - onError - " + str2);
                                iCommControllerListener.onError(message.arg1, str2);
                                break;
                            case 7:
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "ListenCallback - devicePlugged");
                                iCommControllerListener.onDevicePlugged();
                                break;
                            case 8:
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "ListenCallback - deviceUnplugged");
                                iCommControllerListener.onDeviceUnplugged();
                                break;
                        }
                        return;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } finally {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class RecvThread extends Thread {
        protected static final long PACK_WAIT_ALWAYSE = 0;
        protected PackageTool mPackageTool;
        protected IToolPack mToolPack;
        protected IToolPackContext mToolPackContext;
        protected IToolUnPack mToolUnPack;
        protected IToolPackContext mToolUnPackContext;
        protected boolean mExit = false;
        protected PackageTool mUnPackageTool = new PackageTool();

        public void Exit() {
            this.mExit = true;
            interrupt();
        }

        public RecvThread() {
            PackageTool packageTool = new PackageTool();
            this.mPackageTool = packageTool;
            PackageTool packageTool2 = this.mUnPackageTool;
            this.mToolUnPack = packageTool2;
            this.mToolUnPackContext = packageTool2;
            this.mToolPack = packageTool;
            this.mToolPackContext = packageTool;
        }

        private void SendDataWithoutACK(byte b11, short s11, byte[] bArr) {
            Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "RecvThread SendDataWithoutACK [" + ((int) b11) + "][" + ((int) s11) + "]");
            this.mToolPackContext.ResetContext();
            this.mToolPackContext.SetPackSize(CCommController.this.mSetting.getFrameMaxLength());
            this.mToolPackContext.SetPackNum(s11);
            int iPackData = this.mToolPack.PackData(b11, bArr);
            for (int i11 = 0; i11 < iPackData; i11++) {
                CCommController.this.mPlayThread.Play(this.mToolPack.GetPackByIndex(i11).getPackData());
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            CCommController.this.mDecodeThread.Reset();
            do {
                byte[] bArrGetDataFromDecodeQueue = CCommController.this.mDecodeThread.GetDataFromDecodeQueue(0L);
                if (bArrGetDataFromDecodeQueue != null) {
                    CommPackage commPackage = new CommPackage(bArrGetDataFromDecodeQueue);
                    int iAddPack = this.mToolUnPack.AddPack(commPackage);
                    byte frameType = commPackage.getFrameType();
                    short frameNumber = commPackage.getFrameNumber();
                    commPackage.getFrameData();
                    commPackage.getFrameLength();
                    if (iAddPack == 0) {
                        byte[] bArrUnPackData = this.mToolUnPack.UnPackData();
                        Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "RecvThread - FRAME_SUCCESS - " + ((int) frameType));
                        CCommController cCommController = CCommController.this;
                        cCommController.mHandoutNotifyQueue.increase(cCommController.new HandoutNotify(0, frameType, frameNumber, bArrUnPackData));
                        if (frameType == 77) {
                            CCommController.this.mListenHandler.obtainMessage(5, bArrUnPackData).sendToTarget();
                        } else if (frameType == 68) {
                            SendDataWithoutACK((byte) 65, (short) (frameNumber + 1), null);
                            CCommController.this.mListenHandler.obtainMessage(2, bArrUnPackData).sendToTarget();
                        } else {
                            Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "RecvThread - FRAME_SUCCESS - ??? " + ((int) frameType));
                        }
                    } else if (-10 != iAddPack && -11 != iAddPack) {
                        Logger loggerShareInstance = Logger.shareInstance();
                        StringBuilder sb2 = new StringBuilder("RecvThread - FRAME_FAIL ");
                        sb2.append(iAddPack);
                        sb2.append(" and SEND NAK ");
                        int i11 = frameNumber + 1;
                        sb2.append(i11);
                        loggerShareInstance.writeLog(CCommController.LOG_FILENAME, sb2.toString());
                        if (commPackage.getFrameType() == 68) {
                            SendDataWithoutACK((byte) 78, (short) i11, null);
                        }
                        CCommController.this.mListenHandler.obtainMessage(6, -11, 0, CCommController.STR_ERROR_UNPACK).sendToTarget();
                    } else {
                        Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "RecvThread - FRAME_NOT_OVER or REPEAT " + iAddPack);
                        if (commPackage.getFrameType() == 68) {
                            SendDataWithoutACK((byte) 65, (short) (frameNumber + 1), null);
                        }
                    }
                }
            } while (!this.mExit);
            CCommController cCommController2 = CCommController.this;
            cCommController2.mHandoutNotifyQueue.increase(cCommController2.new HandoutNotify(3, -1, -1, null));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class SendHandler extends Handler {
        private static final int ACK_WAIT_TIME = 2000;
        private static final short PACK_NUM_ADD = 8;
        private static final int SEND_RETRY_TIMES = 3;
        private boolean mExit;
        private short mPackNum;
        private PackageTool mPackTool;
        private int mSendRetryTimes;
        private IToolPackContext mToolContext;
        private IToolPack mToolPack;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public void Exit() {
            this.mExit = true;
            getLooper().getThread().interrupt();
            CCommController cCommController = CCommController.this;
            cCommController.mHandoutNotifyQueue.increase(cCommController.new HandoutNotify(3, -1, -1, null));
            Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "curThreadID = " + getLooper().getThread().getId() + " name:" + getLooper().getThread().getName());
        }

        public SendHandler(Looper looper) {
            super(looper);
            this.mExit = false;
            this.mPackNum = (short) 0;
            this.mSendRetryTimes = 3;
            PackageTool packageTool = new PackageTool();
            this.mPackTool = packageTool;
            this.mToolPack = packageTool;
            this.mToolContext = packageTool;
        }

        public void enableRetry(boolean z11) {
            if (z11) {
                this.mSendRetryTimes = 3;
            } else {
                this.mSendRetryTimes = 0;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:69:0x0239, code lost:
        
            r9 = r16;
         */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void handleMessage(Message message) throws IllegalArgumentException {
            byte[] bArr;
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            if (this.mExit) {
                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - mExit is true,return and loss all msgs");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            byte[] bArr2 = (byte[]) message.obj;
            int i11 = message.what;
            byte b11 = 83;
            byte b12 = 80;
            byte b13 = 67;
            if (i11 != 67 && i11 != 68 && i11 != 80 && i11 != 83) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            byte b14 = (byte) i11;
            this.mToolContext.ResetContext();
            this.mToolContext.SetPackSize(CCommController.this.mSetting.getFrameMaxLength());
            this.mToolContext.SetPackNum(this.mPackNum);
            int iPackData = this.mToolPack.PackData(b14, bArr2);
            this.mPackNum = (short) (this.mToolContext.GetPackNum() + 8);
            if (!CCommController.this.checkDeviceExist()) {
                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - Ready send but isDevicePresent = false,return");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "ready clear NotifyQueue.");
            CCommController.this.mHandoutNotifyQueue.clear();
            Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "clear NotifyQueue complete.");
            int i12 = 0;
            byte[] bArr3 = null;
            int i13 = 0;
            while (true) {
                int i14 = 3;
                if (i13 >= iPackData) {
                    CCommController.this.mListenHandler.obtainMessage(i12, b14, i12).sendToTarget();
                    if (b14 != b13) {
                        if (b14 == b12) {
                            i14 = 1;
                        } else {
                            if (b14 != b11) {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            i14 = 4;
                        }
                    }
                    CCommController.this.mListenHandler.obtainMessage(i14, bArr3).sendToTarget();
                    Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - send to ListenHandler - " + i14);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                short[] sArrEncodeData = CCommController.this.mPlayThread.EncodeData(this.mToolPack.GetPackByIndex(i13).getPackData());
                int iPlayTime = CCommController.this.mPlayThread.PlayTime(sArrEncodeData) + 2000;
                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - sub frame data [" + i13 + "]:" + StringUtil.byte2HexStr(this.mToolPack.GetPackByIndex(i13).getPackData(), true));
                int i15 = 0;
                while (true) {
                    CCommController.this.initSysMediaVolumn();
                    if (!CCommController.this.checkDeviceExist()) {
                        Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - Sending but isDevicePresent = false,return");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "ready play [" + i13 + "]" + this.mToolPack.GetPackByIndex(i13));
                    CCommController.this.mPlayThread.Play(sArrEncodeData, b14, this.mToolPack.GetPackByIndex(i13).getFrameNumber());
                    Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "play ok to queue");
                    if (b14 == 65 || b14 == 78) {
                        bArr = bArr3;
                    } else {
                        bArr = bArr3;
                        HandoutNotify handoutNotifyDecrease = CCommController.this.mHandoutNotifyQueue.decrease(iPlayTime);
                        boolean z11 = this.mExit;
                        if (z11) {
                            Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - mExit is true,return");
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (handoutNotifyDecrease != null) {
                            if (handoutNotifyDecrease.GetRequest() == 3) {
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - HanoutNotify.REQ_EXIT");
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            if (handoutNotifyDecrease.GetRequest() == 0) {
                                if (b14 != 68 || handoutNotifyDecrease.GetPackType() != 65 || handoutNotifyDecrease.GetPackNum() != ((short) (this.mToolPack.GetPackByIndex(i13).getFrameNumber() + 1))) {
                                    if (b14 != 68 && b14 == handoutNotifyDecrease.GetPackType()) {
                                        byte[] bArrGetPackData = handoutNotifyDecrease.GetPackData();
                                        Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - HanoutNotify.REQ_SUCC recv " + ((int) b14));
                                        bArr3 = bArrGetPackData;
                                        break;
                                    }
                                    if (b14 == 68 && ((handoutNotifyDecrease.GetPackType() == 68 || handoutNotifyDecrease.GetPackType() == 77) && iPackData - i13 <= 1)) {
                                        Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - HanoutNotify.REQ_SUCC recv D/M " + handoutNotifyDecrease.GetPackType());
                                        break;
                                    }
                                } else {
                                    Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - HanoutNotify.REQ_SUCC recv ACK");
                                    break;
                                }
                            } else {
                                if (handoutNotifyDecrease.GetRequest() == 1) {
                                    CCommController.this.mListenHandler.obtainMessage(6, -3, 0, CCommController.STR_ERROR_AUDIOTRACK_WRITE).sendToTarget();
                                    Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - HanoutNotify.REQ_WRITE_FAIL");
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - HanoutNotify.FAIL");
                            }
                        } else {
                            if (z11) {
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - mHandoutNotifyQueue.decrease null but mExit = true");
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - mHandoutNotifyQueue.decrease null but mExit = false");
                        }
                        i15++;
                        if (i15 > this.mSendRetryTimes) {
                            if (handoutNotifyDecrease == null) {
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - resend max times - timeout");
                                CCommController.this.mListenHandler.obtainMessage(6, -2, 0, CCommController.STR_ERROR_SEND_WAIT_ACK_TIIMEOUT).sendToTarget();
                            } else {
                                Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - resend max times - ACK ERROR");
                                CCommController.this.mListenHandler.obtainMessage(6, -1, 0, CCommController.STR_ERROR_SEND_DEAL_ACK_ERROR).sendToTarget();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        Logger.shareInstance().writeLog(CCommController.LOG_FILENAME, "SendHandler - resend - " + i15);
                    }
                    bArr3 = bArr;
                }
                i13++;
                b11 = 83;
                b12 = 80;
                b13 = 67;
                i12 = 0;
            }
        }
    }

    public synchronized void Close() {
        if (this.mHaveOpened) {
            release();
            this.mHaveOpened = false;
        }
    }

    public synchronized boolean EnableRetry(boolean z11) {
        SendHandler sendHandler;
        if (!this.mHaveOpened || (sendHandler = this.mSendHandler) == null) {
            return false;
        }
        sendHandler.enableRetry(z11);
        return true;
    }

    public synchronized CTRL_STATE GetCurrentState() {
        if (!this.mHaveOpened) {
            return CTRL_STATE.STATE_CLOSE;
        }
        for (byte b11 : CommPackage.COMMPACKTYPE) {
            if (b11 != 65 && b11 != 78 && this.mSendHandler.hasMessages(b11)) {
                return CTRL_STATE.STATE_SENDING;
            }
        }
        return CTRL_STATE.STATE_IDLE;
    }

    public synchronized int Open(AudioCommParam audioCommParam, Context context, ICommControllerListener iCommControllerListener) {
        int iInit;
        try {
            if (iCommControllerListener == null || context == null) {
                throw new IllegalArgumentException("CCommController : Open arguments are invalid ; listener=" + iCommControllerListener + " cx=" + context);
            }
            if (this.mHaveOpened) {
                Close();
            }
            iInit = init(audioCommParam, context, iCommControllerListener);
            if (iInit == 0) {
                this.mHaveOpened = true;
            } else {
                release();
                this.mHaveOpened = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return iInit;
    }

    public synchronized int Send(byte b11, byte[] bArr) {
        try {
            if (!this.mHaveOpened) {
                return -7;
            }
            if (!checkDeviceExist()) {
                return -10;
            }
            for (byte b12 : CommPackage.COMMPACKTYPE) {
                if (b12 == b11 && b12 != 65 && b12 != 78) {
                    this.mSendHandler.obtainMessage(b11, bArr != null ? (byte[]) bArr.clone() : null).sendToTarget();
                    return 0;
                }
            }
            return -8;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized int SendCancel() {
        return SendNow((byte) 67, null);
    }

    public synchronized int SendData(byte[] bArr) {
        return SendNow((byte) 68, bArr);
    }

    public synchronized int SendNow(byte b11, byte[] bArr) {
        flushSending();
        return Send(b11, bArr);
    }

    public synchronized int SendParameter() {
        byte[] bytes = Build.MODEL.getBytes();
        int length = bytes.length;
        int i11 = length + 10;
        if (i11 > 64) {
            int i12 = length - 54;
            length -= i12;
            if (length < 0) {
                Logger.shareInstance().writeLog(LOG_FILENAME, "SendParameter model len is negative!");
                return -3000;
            }
            i11 -= i12;
        }
        byte[] bArr = new byte[i11];
        bArr[0] = 0;
        bArr[1] = (byte) ((this.mSetting.getPlayBaudRate() >> 8) & 255);
        bArr[2] = (byte) (this.mSetting.getPlayBaudRate() & 255);
        bArr[3] = (byte) ((this.mSetting.getRecordBaudRate() >> 8) & 255);
        bArr[4] = (byte) (this.mSetting.getRecordBaudRate() & 255);
        bArr[5] = (byte) ((this.mSetting.getDeviceOuputVoltage() >> 8) & 255);
        bArr[6] = (byte) (this.mSetting.getDeviceOuputVoltage() & 255);
        bArr[7] = 1;
        bArr[8] = (byte) ((this.mSetting.getFrameMaxLength() >> 8) & 255);
        bArr[9] = (byte) (this.mSetting.getFrameMaxLength() & 255);
        System.arraycopy(bytes, 0, bArr, 10, length);
        return SendNow((byte) 80, bArr);
    }

    public synchronized int SendShutDown() {
        return SendNow((byte) 83, null);
    }

    public synchronized void flushSending() {
        flushForSend();
    }

    public synchronized boolean isDevicePresent() {
        Logger.shareInstance().writeLog(LOG_FILENAME, "isDevicePresent");
        return checkDeviceExist();
    }

    public synchronized boolean isOpened() {
        return this.mHaveOpened;
    }

    private void setMediaStreamVolumn(int i11) {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager == null || i11 == audioManager.getStreamVolume(3)) {
            return;
        }
        this.mAudioManager.setStreamVolume(3, i11, 0);
        int streamVolume = this.mAudioManager.getStreamVolume(3);
        if (streamVolume != i11) {
            int iAbs = Math.abs(streamVolume - i11);
            int i12 = streamVolume < i11 ? 1 : -1;
            for (int i13 = 0; i13 < iAbs; i13++) {
                this.mAudioManager.adjustStreamVolume(3, i12, 0);
            }
        }
        if (this.mAudioManager.getStreamVolume(3) != i11) {
            Logger.shareInstance().writeLog(LOG_FILENAME, "setMediaStreamVolumn fail." + i11);
        }
    }

    public void flushForSend() {
        SendHandler sendHandler;
        if (this.mHaveOpened) {
            for (byte b11 : CommPackage.COMMPACKTYPE) {
                if (b11 != 65 && b11 != 78 && (sendHandler = this.mSendHandler) != null) {
                    sendHandler.removeMessages(b11);
                }
            }
            SyncQueue<HandoutNotify> syncQueue = this.mHandoutNotifyQueue;
            if (syncQueue != null) {
                syncQueue.increase(new HandoutNotify(3, -1, -1, null));
            }
        }
    }

    public int init(AudioCommParam audioCommParam, Context context, ICommControllerListener iCommControllerListener) throws SecurityException, IllegalArgumentException {
        this.mContext = context;
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
        saveCurrentSysMediaVolumn();
        synchronized (this.mListenerProtectLock) {
            this.mListener = iCommControllerListener;
        }
        this.mSetting = CSettingFactory.create(audioCommParam);
        CCtrlRoutineHandler cCtrlRoutineHandler = new CCtrlRoutineHandler(Looper.getMainLooper());
        this.mRoutiHandler = cCtrlRoutineHandler;
        this.mSetting.setRoutineHandler(cCtrlRoutineHandler);
        this.mPlayThread = this.mSetting.getPlayThread();
        this.mDecodeThread = this.mSetting.getDecodeThread();
        this.mPlayThread.setDaemon(true);
        this.mDecodeThread.setDaemon(true);
        HandlerThread handlerThread = new HandlerThread("Robert.CCommController.ListenThread");
        this.mListenThread = handlerThread;
        handlerThread.setDaemon(true);
        this.mListenThread.start();
        this.mListenHandler = new ListenHandler(this.mListenThread.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("Robert.CCommController.SendThread");
        this.mSendThread = handlerThread2;
        handlerThread2.setDaemon(true);
        this.mSendThread.start();
        this.mSendHandler = new SendHandler(this.mSendThread.getLooper());
        Process.setThreadPriority(this.mSendThread.getThreadId(), -1);
        RecvThread recvThread = new RecvThread();
        this.mRecvThread = recvThread;
        recvThread.setDaemon(true);
        this.mRecvThread.start();
        this.mPlayThread.Reset();
        this.mPlayThread.start();
        this.mDecodeThread.start();
        if (this.mPlayThread.ResumePlay()) {
            return !this.mDecodeThread.ResumeDecode() ? -5 : 0;
        }
        return -6;
    }

    public void initSysMediaVolumn() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager == null) {
            return;
        }
        setMediaStreamVolumn(audioManager.getStreamMaxVolume(3));
        Logger.shareInstance().writeLog(LOG_FILENAME, "initSysMediaVolumn complete.");
    }

    public void release() throws InterruptedException {
        if (this.mDecodeThread != null) {
            Logger.shareInstance().writeLog(LOG_FILENAME, "ready release decodeThread");
            this.mDecodeThread.Stop();
            try {
                this.mDecodeThread.join(10000L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        if (this.mSendThread != null) {
            Logger.shareInstance().writeLog(LOG_FILENAME, "ready release sendThread");
            this.mSendHandler.getLooper().quit();
            this.mSendHandler.Exit();
            try {
                this.mSendThread.join(10000L);
            } catch (InterruptedException e12) {
                e12.printStackTrace();
            }
        }
        if (this.mRecvThread != null) {
            Logger.shareInstance().writeLog(LOG_FILENAME, "ready release recvThread");
            this.mRecvThread.Exit();
            try {
                this.mRecvThread.join(10000L);
            } catch (InterruptedException e13) {
                e13.printStackTrace();
            }
        }
        if (this.mPlayThread != null) {
            Logger.shareInstance().writeLog(LOG_FILENAME, "ready release playThread");
            this.mPlayThread.Flush();
            this.mPlayThread.Stop();
            try {
                this.mPlayThread.join(10000L);
            } catch (InterruptedException e14) {
                e14.printStackTrace();
            }
        }
        if (this.mListenThread != null) {
            Logger.shareInstance().writeLog(LOG_FILENAME, "ready release listenThread");
            this.mListenThread.getLooper().quit();
        }
        this.mPlayThread = null;
        this.mDecodeThread = null;
        this.mSendHandler = null;
        this.mSendThread = null;
        this.mRecvThread = null;
        restoreSysMediaVolumn();
        this.mContext = null;
        Logger.shareInstance().writeLog(LOG_FILENAME, "ready wait listenThread quit");
        synchronized (this.mListenerProtectLock) {
            this.mListener = null;
        }
        Logger.shareInstance().writeLog(LOG_FILENAME, "release complete.");
    }

    public void restoreSysMediaVolumn() {
        if (this.mAudioManager == null) {
            return;
        }
        setMediaStreamVolumn(this.mPreSysMediaVolume);
    }

    public void saveCurrentSysMediaVolumn() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager == null) {
            return;
        }
        this.mPreSysMediaVolume = audioManager.getStreamVolume(3);
    }

    public boolean checkDeviceExist() {
        Logger.shareInstance().writeLog(LOG_FILENAME, "checkDeviceExist");
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            return audioManager.isWiredHeadsetOn();
        }
        return false;
    }
}
