package com.landicorp.liu.comm.api;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import anet.channel.entity.EventType;
import com.alibaba.android.arouter.utils.C3734b;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.adapter.CommParameter;
import com.landicorp.robert.comm.api.CalibrateParamCallback;
import com.landicorp.robert.comm.api.CommunicationCallBack;
import com.landicorp.robert.comm.api.CommunicationManagerBase;
import com.landicorp.robert.comm.api.DeviceInfo;
import com.landicorp.utils.Util;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.noties.markwon.html.jsoup.parser.C34293a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35467d2;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"DefaultLocale"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BluetoothManager extends CommunicationManagerBase {

    /* renamed from: $SWITCH_TABLE$com$landicorp$liu$comm$api$BluetoothManager$DownLoadState */
    private static /* synthetic */ int[] f108348xa897a1fe = null;

    /* renamed from: $SWITCH_TABLE$com$landicorp$liu$comm$api$BluetoothManager$FrameState */
    private static /* synthetic */ int[] f108349x45543a0f = null;
    public static final int BTFW = 8;
    private static final String CONNECT_STATE_REQUEST = "android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED";
    public static final int CTRL = 0;
    public static final int DBCFG = 6;
    private static final String DEBUG_TAG = "BluetoothCommManager";
    public static final int DOWNLOAD_ERROR_BLUETOOTH_DISCONNECTED = -11;
    public static final int DOWNLOAD_ERROR_CLEAR_DEVICE_BUFFER_FAILED = -16;
    public static final int DOWNLOAD_ERROR_COM_MODE_NOT_DUPLEX = -17;
    public static final int DOWNLOAD_ERROR_DEVICE_NOT_OPEN = -6;
    public static final int DOWNLOAD_ERROR_EXCHANGE_ERROR_STATE = -10;
    public static final int DOWNLOAD_ERROR_FILEPATH_WRONG = -4;
    public static final int DOWNLOAD_ERROR_FILE_OPERATE_FAILED = -5;
    public static final int DOWNLOAD_ERROR_HANDSHARK_FAILED = -3;
    public static final int DOWNLOAD_ERROR_HANDSHARK_TIMEOUT = -12;
    public static final int DOWNLOAD_ERROR_IS_DOWNLOADING_STATE = -7;
    public static final int DOWNLOAD_ERROR_NOT_FIND_MATCH_FILE = -18;
    public static final int DOWNLOAD_ERROR_NOT_SURPPORT_FILE_TYPE = -1;
    public static final int DOWNLOAD_ERROR_NOT_SURPPORT_FILE_TYPE_IN_UNS = -2;
    public static final int DOWNLOAD_ERROR_NO_RESPOND_ACK = -8;
    public static final int DOWNLOAD_ERROR_SUSPEND_FAILED = -15;
    public static final int DOWNLOAD_ERROR_SUSPEND_OK = -14;
    public static final int DOWNLOAD_ERROR_UNKNOWN_ERROR = -100;
    public static final int DOWNLOAD_ERROR_UNS_FILE_CRC_ERROR = -13;
    public static final int DOWNLOAD_ERROR_WRONG_FRAM = -9;
    private static final byte ETB = 23;
    private static final byte ETX = 3;
    public static final String EXTRA_PAIRING_VARIANT = "android.bluetooth.device.extra.PAIRING_VARIANT";
    public static final int FONT = 4;
    public static final int FRAME_DATA_ERROR = -14;
    public static final int FRAME_ETX_ERROR = -5;
    public static final int FRAME_IGNORE_ERROR = -11;
    public static final int FRAME_LENGTH_ERROR = -2;
    public static final int FRAME_LRC_ERROR = -4;
    public static final int FRAME_NOT_OVER = 1;
    public static final int FRAME_NUMBER_ERROR = -12;
    public static final int FRAME_PROTOCOL_ERROR = -13;
    public static final int FRAME_REPEAT = 11;
    public static final int FRAME_STX_ERROR = -1;
    public static final int FRAME_SUB = 12;
    public static final int FRAME_TYPE_ERROR = -3;

    /* renamed from: GM */
    public static final int f108350GM = 9;
    public static final int MESSAGE_READ = 2;
    public static final int MODE_DUPLEX = 1;
    public static final int MODE_MASTERSLAVE = 0;
    private static final int MSGWHAT_BLUETOOTHADAPTER = 1;
    private static final int MSGWHAT_SEARCH_COMPLETE = 1;
    public static final int NEWLAND = 50;
    public static final int NO_SUPPORT = 51;
    private static final String PAIRING_REQUEST = "android.bluetooth.device.action.PAIRING_REQUEST";
    public static final int PARA = 2;
    private static final String PATH_RESOURCE_STRING = "com/landicorp/liu/comm/api/BluetoothCommParams.xml";
    public static final int PROMPT = 7;
    private static final int REPEAT_TIMES_MAX = 3;
    private static final int STATE_CANCEL = 5;
    private static final int STATE_CLOSING = 6;
    private static final int STATE_CONNECTED = 2;
    private static final int STATE_CONNECTING = 1;
    private static final int STATE_DISCONNECT = 0;
    private static final int STATE_RECVING = 4;
    private static final int STATE_SENDING = 3;
    private static final byte STX = 2;
    private static final String TAG_BLUETOOTH_STRING = "bluetooth";
    public static final int UNS = 3;
    public static final int USCFG = 5;
    public static final int USER = 1;
    private static String libManagerVersion = "1.5.30.0717";
    private static BluetoothManager mBtCommManager;
    private static Context mContext;
    private int AllFileTotalFrame;
    private int BULK_SIZE;
    private final int DOWNLOAD_VENDOR_LANDI;
    private final int DOWNLOAD_VENDOR_NEWLAND;
    private final int SECTOR_SIZE;
    private boolean bDownloadClear;
    private boolean bDownloadSuspend;

    @SuppressLint({"DefaultLocale"})
    private BroadcastReceiver bluetoothPairingRequest;
    private bluetoothSearchHandler btSearchHandler;
    private Object btSearchObjectLock;
    private bluetoothAdapterHandler btaHandler;
    private Object btaObjectLock;
    private byte calcLRC;
    private CommFrame commFrame;
    private FrameState curUnpackState;
    private int currentDownloadFrame;
    private List<Byte> dataArray;
    private ArrayList<Byte> dataList;
    private DownloadCallback dlCallback;
    private DownloadCallback dlCallback_temp;
    private byte[] downloadFinishData;
    private boolean downloadFlag;
    private byte[] downloadRcvData;
    private int downloadRcvLen;
    private boolean downloadSendFramFlag;
    private int downloadVendor;
    private short frameLength;
    private int frameNumber;
    private boolean isBreakOpenProcess;
    private boolean isCalibrating;
    private boolean isStopCalibrate;
    private boolean isUnsFileDownload;
    private BluetoothAdapter mBluetoothAdapter;
    private BluetoothCommParam mBluetoothCommParam;
    private BluetoothCommParam mBluetoothCommParameter;
    private BluetoothAdapter mBtAdapter;
    private CalibrateParamCallback mCpCallback;
    private String mCpCallbackInfo;
    private double mCpCallbackProgress;
    private double mCpCallbackSum;
    private int mDeviceState;
    private int mDeviceState_temp;
    private ConditionVariable mDownLoadCondition;
    private DownLoadState mDownloadState;
    private ExchangeThread mExchangeThread;
    private boolean mOpenState;
    private ConditionVariable mSendFrameBlockConditione;
    private Lock mSendingLock;
    private boolean mSendingState;
    private ConditionVariable mSetupConnectionCondition;
    private SetupConnectionThread mSetupConnectionThread;
    private ConditionVariable mSetupThreadCancelCondition;
    private ConditionVariable mShutDownCondition;
    private boolean needWaitDataTimeout;
    private boolean pairing;
    private ArrayList<Byte> rawDataList;
    private Object reconnectObjectLock;
    private final BroadcastReceiver sBluezStateReceiver;
    private Map<String, String> sBtDevMap;
    private CommunicationManagerBase.DeviceSearchListener sDeviceSearchListener;
    private ConditionVariable sOpenBluetoothCondition;
    private boolean sOpenBluetoothSuccess;
    private final BroadcastReceiver sReceiver;
    private Context sSearchDeviceContext;
    private BluezSearchDeviceState sSearchState;
    private int tempValue1;
    private int tempValue2;
    private Object unpackObjectLock_data;
    private static ConditionVariable mCloseDeviceCondition = new ConditionVariable();
    private static final UUID SPP_UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
    private static boolean ConnectStateReceiverRegistered = false;
    private static boolean readBlockFlag = false;
    private static Handler mCtrlHandler = null;
    private static boolean closeDevice = false;
    private static BluetoothDevice btDeviceCmp = null;
    private static boolean isTestMode = false;
    private static short TestMode_RfCommMethodNum = -1;
    private static short TestMode_needPair = -1;
    private static short TestMode_SleepTime = -1;
    private static boolean TestMode_notDelay = false;
    private static int mOpenFailedBlockCounts = 0;
    public static PasskeyCallBack passkeyCb = null;
    public static int mPassKey = 0;
    private static boolean bNoWaitAclDisconnectBroadcast = false;
    private static BroadcastReceiver bluetoothConnectStateRequest = new BroadcastReceiver() { // from class: com.landicorp.liu.comm.api.BluetoothManager.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "receive disconnect state change broadcast:" + intent.getAction());
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if (bluetoothDevice == null) {
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "device is null");
                return;
            }
            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "BluetoothDevice=" + bluetoothDevice);
            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "btDeviceCmp=" + BluetoothManager.btDeviceCmp);
            if (BluetoothManager.btDeviceCmp == null) {
                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "btDeviceCmp==null,user close, so exit");
                return;
            }
            if (!BluetoothManager.btDeviceCmp.equals(bluetoothDevice)) {
                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "BluetoothDevice is not equal last,exit");
                return;
            }
            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BluetoothDevice equal last,coutinue...");
            if (intent.getAction().equals(BluetoothManager.CONNECT_STATE_REQUEST)) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", Integer.MIN_VALUE);
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "ACTION_CONNECTION_STATE_CHANGED state =" + intExtra);
                if (intExtra == 0) {
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "disconnect state change--STATE_DISCONNECTED");
                    if (BluetoothManager.mCtrlHandler != null) {
                        Message messageObtainMessage = BluetoothManager.mCtrlHandler.obtainMessage();
                        messageObtainMessage.arg1 = 20;
                        messageObtainMessage.obj = null;
                        messageObtainMessage.sendToTarget();
                    }
                } else if (intExtra == 1) {
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "STATE_CONNECTING");
                } else if (intExtra == 2) {
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "STATE_CONNECTED");
                } else if (intExtra == 3) {
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "STATE_DISCONNECTING");
                }
            }
            if (intent.getAction().equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "receive disconnect state change broadcast:android.bluetooth.device.action.ACL_DISCONNECTED");
                if (BluetoothManager.mCtrlHandler != null) {
                    Message messageObtainMessage2 = BluetoothManager.mCtrlHandler.obtainMessage();
                    messageObtainMessage2.arg1 = 20;
                    messageObtainMessage2.obj = null;
                    messageObtainMessage2.sendToTarget();
                }
                if (!BluetoothManager.closeDevice || BluetoothManager.mCloseDeviceCondition == null) {
                    return;
                }
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "ACTION_ACL_DISCONNECTED--closeDevice,open mCloseDeviceCondition block");
                BluetoothManager.mCloseDeviceCondition.open();
            }
        }
    };
    private boolean bAbroadVersion = false;
    private Lock msocketLock = null;
    private boolean mSetupConnectionSuccess = false;
    private ConditionVariable mSetupBondCondition = null;
    private int mCancelCount = 0;
    private int mShutDownCount = 0;
    private long mAckTimeout = 1000;
    private long mDataTimeout = 5000;
    private CommunicationCallBack mCallback = null;
    private HandlerThread broadcastThread = null;
    private Handler broadcastHandler = null;
    private HandlerThread broadcastThreadConnect = null;
    private Handler broadcastHandlerConnect = null;
    private boolean openFailedReturned = false;
    private boolean bondedLastTime = false;
    private boolean lrcError = false;
    private boolean isSearchComplete = false;
    private boolean lastStateIsConnected = false;
    private short rfCommMethod = -1;
    private short sleepTime = -1;
    private short needPair = -1;
    private short needPair_adjust = -1;
    private CtrlThread mCtrlThread = null;
    private UnpackDataThread mUnpackDataThread = null;
    private Handler mUnpackDataHandler = null;
    private int repeatCount = 0;
    private int repeatCount_wrongACK = 0;
    private CommData commdata = null;
    private int mRcvDataFrameNumNow = 75536;
    private int mRcvDataFrameNumLast = 75536;
    private String pinCode = "0000";
    private boolean needSetpin = false;
    private boolean defaultNeedSetpin = false;
    private String identifiers = null;
    private boolean reconnected = false;
    private int reconnectSendRepeatCount = 0;
    private boolean userCloseDevice = false;
    private Timer mWaitAckTimeoutTimer = null;
    private Timer mWaitDataTimeoutTimer = null;
    private long mTransferTimeStart = 0;
    private int commMode = -1;
    private boolean isExchanging = false;
    private boolean isreconnectOpen = false;
    private BluetoothDevice btDevice = null;
    private int creabBondCount = 0;
    private int bondState = 0;
    private boolean isOpenWithPara = false;
    private Timer mScanTimeoutTimer = null;
    private Set<BluetoothDevice> bondedDevices = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum BluezSearchDeviceState {
        NOTSTART,
        START,
        FINISHED;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static BluezSearchDeviceState[] valuesCustom() {
            BluezSearchDeviceState[] bluezSearchDeviceStateArrValuesCustom = values();
            int length = bluezSearchDeviceStateArrValuesCustom.length;
            BluezSearchDeviceState[] bluezSearchDeviceStateArr = new BluezSearchDeviceState[length];
            System.arraycopy(bluezSearchDeviceStateArrValuesCustom, 0, bluezSearchDeviceStateArr, 0, length);
            return bluezSearchDeviceStateArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CtrlThread extends Thread {
        private CtrlThread() {
        }

        public /* synthetic */ CtrlThread(BluetoothManager bluetoothManager, CtrlThread ctrlThread) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            BluetoothManager.mCtrlHandler = new Handler() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Removed duplicated region for block: B:168:0x0972  */
                /* JADX WARN: Removed duplicated region for block: B:177:0x0a53  */
                @Override // android.os.Handler
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void handleMessage(Message message) throws IOException {
                    int frameNumber;
                    int iOpenDeviceForReconnect;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "CtrlThread handleMessage result:" + message.arg1);
                    BluetoothManager.this.mSendingLock.lock();
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "CtrlThread  lock 1");
                    int i11 = message.arg1;
                    int i12 = 0;
                    WaitAckTimeoutTask waitAckTimeoutTask = null;
                    if (i11 == 0) {
                        CommData commData = (CommData) message.obj;
                        if (commData == null) {
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "recvCommData==null");
                        }
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "Device state:" + BluetoothManager.this.getDeviceState());
                        switch (BluetoothManager.this.getDeviceState()) {
                            case 0:
                                BluetoothManager.this.mSendingLock.unlock();
                                break;
                            case 1:
                                BluetoothManager.this.mSendingLock.unlock();
                                break;
                            case 2:
                                BluetoothManager.this.mSendingLock.unlock();
                                break;
                            case 3:
                                if (BluetoothManager.this.commMode != 1 || commData.getType() != 68) {
                                    if (commData.getType() == 65) {
                                        StringBuilder sb2 = new StringBuilder("received ACK:FrameNum=");
                                        sb2.append(commData.getFrameNum());
                                        sb2.append(",last send data framNUM=");
                                        sb2.append(FrameUtil.getSendFrameNumber() - 8);
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, sb2.toString());
                                        if (FrameUtil.getSendFrameNumber() >= 0 && FrameUtil.getSendFrameNumber() <= 7) {
                                            int sendFrameNumber = FrameUtil.getSendFrameNumber();
                                            int i13 = 65528 + sendFrameNumber;
                                            if ((commData.getFrameNum() != 0 || i13 != 65535) && commData.getFrameNum() != sendFrameNumber + 65529) {
                                            }
                                        } else if (commData.getFrameNum() == FrameUtil.getSendFrameNumber() - 7) {
                                            BluetoothManager.this.repeatCount = 0;
                                            BluetoothManager.this.repeatCount_wrongACK = 0;
                                            BluetoothManager.this.mSendingState = false;
                                            BluetoothManager.this.setDeviceState(4);
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "time of from send to received ack =" + (System.currentTimeMillis() - BluetoothManager.this.mTransferTimeStart));
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "send open 2");
                                            BluetoothManager.this.mSendFrameBlockConditione.open();
                                            BluetoothManager.this.reconnected = false;
                                            BluetoothManager.this.repeatCount = 0;
                                            BluetoothManager.this.reconnectSendRepeatCount = 0;
                                            if (BluetoothManager.this.downloadFlag) {
                                                BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_SEND_OK;
                                                if (BluetoothManager.this.downloadSendFramFlag) {
                                                    BluetoothManager.this.mDownLoadCondition.open();
                                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--0");
                                                }
                                            } else {
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.2
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager.this.mCallback != null) {
                                                            BluetoothManager.this.mCallback.onSendOK();
                                                        }
                                                    }
                                                }.start();
                                            }
                                        } else if (BluetoothManager.this.repeatCount_wrongACK >= 3) {
                                            BluetoothManager.this.repeatCount_wrongACK = 0;
                                            BluetoothManager.this.resetSendVar();
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "STATE_SEND - Recv wrong ACK SendData Times too many!- stopResolve");
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "send open 9");
                                            BluetoothManager.this.mSendFrameBlockConditione.open();
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            if (BluetoothManager.this.downloadFlag) {
                                                BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                                BluetoothManager.this.mDownLoadCondition.open();
                                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--1");
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.3
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager.this.dlCallback != null) {
                                                            BluetoothManager.this.dlCallback.onDownloadError(-8);
                                                        }
                                                    }
                                                }.start();
                                            } else {
                                                if (BluetoothManager.this.isExchanging) {
                                                    BluetoothManager.this.isExchanging = false;
                                                }
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.4
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager.this.mCallback != null) {
                                                            BluetoothManager.this.mCallback.onError(8, "Sending StateUnknown Error, call closeResource and open device again.");
                                                        }
                                                    }
                                                }.start();
                                            }
                                        } else {
                                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "received wrong ACK, resend data");
                                            int sendFrameNumber2 = FrameUtil.getSendFrameNumber();
                                            FrameUtil.setSendFrameNumber((short) (sendFrameNumber2 - 8));
                                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "resend data framNumber=" + FrameUtil.getSendFrameNumber());
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            BluetoothManager.this.mWaitAckTimeoutTimer = new Timer();
                                            BluetoothManager.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(BluetoothManager.this, waitAckTimeoutTask), BluetoothManager.this.mAckTimeout);
                                            BluetoothManager.this.exchangeData(BluetoothManager.this.commdata);
                                            FrameUtil.setSendFrameNumber((short) sendFrameNumber2);
                                            BluetoothManager.this.repeatCount_wrongACK++;
                                        }
                                    } else if (commData.getType() == 78) {
                                        if (BluetoothManager.this.repeatCount >= 3) {
                                            BluetoothManager.this.repeatCount = 0;
                                            BluetoothManager.this.resetSendVar();
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "STATE_SEND - Recv NAK SendData Times too many!- stopResolve");
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "send open 3");
                                            BluetoothManager.this.mSendFrameBlockConditione.open();
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            if (BluetoothManager.this.mWaitDataTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitDataTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitDataTimeoutTimer = null;
                                            }
                                            if (BluetoothManager.this.downloadFlag) {
                                                BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                                BluetoothManager.this.mDownLoadCondition.open();
                                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--2");
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.5
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager.this.dlCallback != null) {
                                                            BluetoothManager.this.dlCallback.onDownloadError(-8);
                                                        }
                                                    }
                                                }.start();
                                            } else {
                                                if (BluetoothManager.this.isExchanging) {
                                                    BluetoothManager.this.isExchanging = false;
                                                }
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.6
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager.this.mCallback != null) {
                                                            BluetoothManager.this.mCallback.onError(8, "Sending StateUnknown Error, call closeResource and open device again.");
                                                        }
                                                    }
                                                }.start();
                                            }
                                        } else {
                                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "received NAK, resend data");
                                            int sendFrameNumber3 = FrameUtil.getSendFrameNumber();
                                            FrameUtil.setSendFrameNumber((short) (sendFrameNumber3 - 8));
                                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "resend data framNumber=" + FrameUtil.getSendFrameNumber());
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            BluetoothManager.this.mWaitAckTimeoutTimer = new Timer();
                                            BluetoothManager.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(BluetoothManager.this, waitAckTimeoutTask), BluetoothManager.this.mAckTimeout);
                                            BluetoothManager.this.exchangeData(BluetoothManager.this.commdata);
                                            FrameUtil.setSendFrameNumber((short) sendFrameNumber3);
                                            BluetoothManager.this.repeatCount++;
                                        }
                                    } else if (commData.getType() == 68 || commData.getType() == 77) {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "received data or message in sending state");
                                        if (commData.getType() == 68 && BluetoothManager.this.mRcvDataFrameNumLast == commData.getFrameNum()) {
                                            CommData commData2 = new CommData((byte) 65, null);
                                            int sendFrameNumber4 = FrameUtil.getSendFrameNumber();
                                            FrameUtil.setSendFrameNumber((short) (BluetoothManager.this.mRcvDataFrameNumNow + 1));
                                            BluetoothManager.this.exchangeData(commData2);
                                            FrameUtil.setSendFrameNumber((short) sendFrameNumber4);
                                        }
                                    } else if (commData.getType() == 80) {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "receive paramater fram in sending state,abandon");
                                    } else {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "unknoe commond,abandon...");
                                    }
                                    BluetoothManager.this.mSendingLock.unlock();
                                    break;
                                } else {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "in state_sending--MODE_DUPLEX--receive data");
                                    BluetoothManager.this.mRcvDataFrameNumNow = commData.getFrameNum();
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "recvData framNum=" + BluetoothManager.this.mRcvDataFrameNumNow);
                                    final byte[] bArr = new byte[commData.getData().size()];
                                    while (i12 < commData.getData().size()) {
                                        bArr[i12] = commData.getData().get(i12).byteValue();
                                        i12++;
                                    }
                                    CommData commData3 = new CommData((byte) 65, null);
                                    int sendFrameNumber5 = FrameUtil.getSendFrameNumber();
                                    FrameUtil.setSendFrameNumber((short) (BluetoothManager.this.mRcvDataFrameNumNow + 1));
                                    BluetoothManager.this.exchangeData(commData3);
                                    FrameUtil.setSendFrameNumber((short) sendFrameNumber5);
                                    if (BluetoothManager.this.mRcvDataFrameNumNow == BluetoothManager.this.mRcvDataFrameNumLast) {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "in state_sending--MODE_DUPLEX-received same fram,but we have received it last time,abandon it now");
                                    } else {
                                        BluetoothManager.this.mRcvDataFrameNumLast = BluetoothManager.this.mRcvDataFrameNumNow;
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.1
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager.this.mCallback != null) {
                                                    BluetoothManager.this.mCallback.onReceive(bArr);
                                                }
                                            }
                                        }.start();
                                    }
                                    BluetoothManager.this.mSendingLock.unlock();
                                    break;
                                }
                                break;
                            case 4:
                                if (commData == null) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "recvCommData==null in ctrl thread");
                                }
                                if (commData.getData() == null) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "recvCommData.getData()==null in ctrl thread");
                                }
                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "SUCCESS STATE_RECVING");
                                BluetoothManager.this.mRcvDataFrameNumNow = commData.getFrameNum();
                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "SUCCESS STATE_RECVING,FrameNum= " + BluetoothManager.this.mRcvDataFrameNumNow);
                                if (commData.getType() != 65 && commData.getType() != 78 && commData.getType() != 80) {
                                    if (commData.getType() == 68) {
                                        if (BluetoothManager.this.lastStateIsConnected) {
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "lastStateIsConnected=true,set it false--2");
                                            BluetoothManager.this.lastStateIsConnected = false;
                                        }
                                        int size = commData.getData().size();
                                        final byte[] bArr2 = new byte[size];
                                        for (int i14 = 0; i14 < commData.getData().size(); i14++) {
                                            bArr2[i14] = commData.getData().get(i14).byteValue();
                                            if (BluetoothManager.this.downloadFlag) {
                                                BluetoothManager.this.downloadRcvData[i14] = commData.getData().get(i14).byteValue();
                                            }
                                        }
                                        CommData commData4 = new CommData((byte) 65, null);
                                        int sendFrameNumber6 = FrameUtil.getSendFrameNumber();
                                        FrameUtil.setSendFrameNumber((short) (BluetoothManager.this.mRcvDataFrameNumNow + 1));
                                        BluetoothManager.this.exchangeData(commData4);
                                        FrameUtil.setSendFrameNumber((short) sendFrameNumber6);
                                        if (BluetoothManager.this.mRcvDataFrameNumNow == BluetoothManager.this.mRcvDataFrameNumLast) {
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "received same fram,but we have received it last time,abandon it now");
                                            BluetoothManager.this.resetSendVar();
                                            BluetoothManager.this.mSendingLock.unlock();
                                            break;
                                        } else {
                                            BluetoothManager.this.mRcvDataFrameNumLast = BluetoothManager.this.mRcvDataFrameNumNow;
                                            BluetoothManager.this.resetSendVar();
                                            if (BluetoothManager.this.mWaitDataTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitDataTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitDataTimeoutTimer = null;
                                            }
                                            BluetoothManager.this.mSendingLock.unlock();
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "downloadFlag=" + BluetoothManager.this.downloadFlag + ",commMode=" + BluetoothManager.this.commMode);
                                            if (BluetoothManager.this.downloadFlag) {
                                                BluetoothManager.this.downloadRcvLen = size;
                                                BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_RECEIVE;
                                                BluetoothManager.this.mDownLoadCondition.open();
                                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--3");
                                                break;
                                            } else if (BluetoothManager.this.commMode == 0) {
                                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "CtrlThead:commMode=MODE_MASTERSLAVE,isExchanging=" + BluetoothManager.this.isExchanging);
                                                if (BluetoothManager.this.isExchanging) {
                                                    BluetoothManager.this.isExchanging = false;
                                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.7
                                                        @Override // java.lang.Thread, java.lang.Runnable
                                                        public void run() {
                                                            if (BluetoothManager.this.mCallback != null) {
                                                                BluetoothManager.this.mCallback.onReceive(bArr2);
                                                            }
                                                        }
                                                    }.start();
                                                    break;
                                                }
                                            } else if (BluetoothManager.this.commMode == 1) {
                                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "CtrlThead:commMode=MODE_DUPLEX");
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.8
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager.this.mCallback != null) {
                                                            BluetoothManager.this.mCallback.onReceive(bArr2);
                                                        }
                                                    }
                                                }.start();
                                                break;
                                            }
                                        }
                                    } else if (commData.getType() == 77) {
                                        if (BluetoothManager.this.lastStateIsConnected) {
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "lastStateIsConnected=true,set it false--3");
                                            BluetoothManager.this.lastStateIsConnected = false;
                                        }
                                        final byte[] bArr3 = new byte[commData.getData().size()];
                                        while (i12 < commData.getData().size()) {
                                            bArr3[i12] = commData.getData().get(i12).byteValue();
                                            i12++;
                                        }
                                        if (BluetoothManager.this.downloadFlag) {
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            if (BluetoothManager.this.mWaitDataTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitDataTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitDataTimeoutTimer = null;
                                            }
                                            BluetoothManager.this.resetSendVar();
                                            BluetoothManager.this.mSendingLock.unlock();
                                            BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                            BluetoothManager.this.mDownLoadCondition.open();
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--333");
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.9
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.dlCallback != null) {
                                                        BluetoothManager.this.dlCallback.onDownloadError(-9);
                                                    }
                                                }
                                            }.start();
                                            break;
                                        } else {
                                            BluetoothManager.this.mSendingLock.unlock();
                                            if (BluetoothManager.this.commMode == 0) {
                                                if (BluetoothManager.this.isExchanging) {
                                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.10
                                                        @Override // java.lang.Thread, java.lang.Runnable
                                                        public void run() {
                                                            if (BluetoothManager.this.mCallback != null) {
                                                                BluetoothManager.this.mCallback.onProgress(bArr3);
                                                            }
                                                        }
                                                    }.start();
                                                    break;
                                                }
                                            } else if (BluetoothManager.this.commMode == 1) {
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.11
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager.this.mCallback != null) {
                                                            BluetoothManager.this.mCallback.onProgress(bArr3);
                                                        }
                                                    }
                                                }.start();
                                                break;
                                            }
                                        }
                                    } else {
                                        if (BluetoothManager.this.lastStateIsConnected) {
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "lastStateIsConnected=true,set it false--4");
                                            BluetoothManager.this.lastStateIsConnected = false;
                                        }
                                        if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                            BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                            BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                        }
                                        if (BluetoothManager.this.mWaitDataTimeoutTimer != null) {
                                            BluetoothManager.this.mWaitDataTimeoutTimer.cancel();
                                            BluetoothManager.this.mWaitDataTimeoutTimer = null;
                                        }
                                        BluetoothManager.this.resetSendVar();
                                        BluetoothManager.this.mSendingLock.unlock();
                                        if (BluetoothManager.this.downloadFlag) {
                                            BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                            BluetoothManager.this.mDownLoadCondition.open();
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--4");
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.12
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.dlCallback != null) {
                                                        BluetoothManager.this.dlCallback.onDownloadError(-9);
                                                    }
                                                }
                                            }.start();
                                            break;
                                        } else {
                                            if (BluetoothManager.this.isExchanging) {
                                                BluetoothManager.this.isExchanging = false;
                                            }
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.13
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.mCallback != null) {
                                                        BluetoothManager.this.mCallback.onError(11, "Recving StateExchage state error,prompt send command again.");
                                                    }
                                                }
                                            }.start();
                                            break;
                                        }
                                    }
                                } else {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "COMMAND/NAK/PARAMATER ABANDON");
                                    if (BluetoothManager.this.lastStateIsConnected) {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "lastStateIsConnected=true,set it false--1");
                                        BluetoothManager.this.lastStateIsConnected = false;
                                        BluetoothManager.this.setDeviceState(2);
                                    }
                                    BluetoothManager.this.mSendingLock.unlock();
                                    break;
                                }
                                break;
                            case 5:
                                if (commData.getType() == 67) {
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "cancel success!");
                                    BluetoothManager.this.resetSendVar();
                                    if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                    }
                                    BluetoothManager.this.mSendingLock.unlock();
                                    if (BluetoothManager.this.downloadFlag) {
                                        BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                        BluetoothManager.this.mDownLoadCondition.open();
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--5");
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.14
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager.this.dlCallback != null) {
                                                    BluetoothManager.this.dlCallback.onDownloadError(-10);
                                                }
                                            }
                                        }.start();
                                        break;
                                    } else {
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.15
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager.this.mCallback != null) {
                                                    BluetoothManager.this.mCallback.onError(12, "Cancel success.");
                                                }
                                            }
                                        }.start();
                                        break;
                                    }
                                } else {
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "1--cancell failed!");
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "1--mCancelCount=" + BluetoothManager.this.mCancelCount);
                                    BluetoothManager bluetoothManager = BluetoothManager.this;
                                    bluetoothManager.mCancelCount = bluetoothManager.mCancelCount + 1;
                                    if (BluetoothManager.this.mCancelCount > 2) {
                                        BluetoothManager.this.resetSendVar();
                                        if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                            BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                            BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                        }
                                        BluetoothManager.this.mSendingLock.unlock();
                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "1--Cancel repeat>2, return failed");
                                        if (BluetoothManager.this.downloadFlag) {
                                            BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                            BluetoothManager.this.mDownLoadCondition.open();
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--6");
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.16
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.dlCallback != null) {
                                                        BluetoothManager.this.dlCallback.onDownloadError(-10);
                                                    }
                                                }
                                            }.start();
                                            break;
                                        } else {
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.17
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.mCallback != null) {
                                                        BluetoothManager.this.mCallback.onError(13, "Cancel failed.");
                                                    }
                                                }
                                            }.start();
                                            break;
                                        }
                                    } else {
                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "1--repeat send Cancel ");
                                        BluetoothManager.this.mAckTimeout = 1000L;
                                        CommData commData5 = new CommData((byte) 67, null);
                                        if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                            BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                            BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                        }
                                        BluetoothManager.this.mWaitAckTimeoutTimer = new Timer();
                                        BluetoothManager.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(BluetoothManager.this, waitAckTimeoutTask), BluetoothManager.this.mAckTimeout);
                                        BluetoothManager.this.exchangeData(commData5);
                                        BluetoothManager.this.mSendingLock.unlock();
                                        break;
                                    }
                                }
                            case 6:
                                if (commData.getType() == 83) {
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "shutdown success!");
                                    if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                    }
                                    BluetoothManager.this.mSendingLock.unlock();
                                    BluetoothManager.this.mShutDownCondition.open();
                                } else {
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "shutdown failed!");
                                    BluetoothManager.this.mShutDownCount++;
                                    if (BluetoothManager.this.mShutDownCount > 2) {
                                        if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                            BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                            BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                        }
                                        BluetoothManager.this.mSendingLock.unlock();
                                        BluetoothManager.this.mShutDownCondition.open();
                                    } else {
                                        BluetoothManager.this.mAckTimeout = 1000L;
                                        CommData commData6 = new CommData((byte) 83, null);
                                        if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                            BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                            BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                        }
                                        BluetoothManager.this.mWaitAckTimeoutTimer = new Timer();
                                        BluetoothManager.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(BluetoothManager.this, waitAckTimeoutTask), BluetoothManager.this.mAckTimeout);
                                        BluetoothManager.this.exchangeData(commData6);
                                        BluetoothManager.this.mSendingLock.unlock();
                                    }
                                }
                                if (BluetoothManager.this.downloadFlag) {
                                    BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                    BluetoothManager.this.mDownLoadCondition.open();
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--7");
                                    break;
                                }
                                break;
                        }
                    } else if (i11 != 20) {
                        final ResultCode resultCode = new ResultCode(8, "Unknown Error, call closeResource and open device again.");
                        resultCode.setCode(message.arg1);
                        resultCode.autoDespriction(message.arg1);
                        if (message.arg1 == 7) {
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "ctrlThead--FRAMEFORMAT ERROR,code=" + message.arg1);
                            BluetoothManager.this.mSendingLock.unlock();
                            synchronized (BluetoothManager.this.unpackObjectLock_data) {
                                try {
                                    BluetoothManager.this.curUnpackState = FrameState.STX;
                                    BluetoothManager.this.rawDataList.clear();
                                    BluetoothManager.this.dataList.clear();
                                    frameNumber = BluetoothManager.this.commFrame.getFrameNumber();
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "ctrlThead--FRAMEFORMAT ERROR,frameNum =" + frameNumber);
                                    BluetoothManager.this.commFrame = new CommFrame();
                                    BluetoothManager.this.calcLRC = (byte) 0;
                                } finally {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                            BluetoothManager.this.mSendingLock.lock();
                        } else {
                            frameNumber = 0;
                        }
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "DeviceState=" + BluetoothManager.this.getDeviceState());
                        switch (BluetoothManager.this.getDeviceState()) {
                            case 0:
                                BluetoothManager.this.mSendingLock.unlock();
                                break;
                            case 1:
                                BluetoothManager.this.mSendingLock.unlock();
                                break;
                            case 2:
                                if (message.arg1 == 7) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "STATE_CONNECTED--lrcError=" + BluetoothManager.this.lrcError);
                                    if (BluetoothManager.this.lrcError) {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "STATE_CONNECTED--LRC ERROR,send NAK");
                                        CommData commData7 = new CommData((byte) 78, null);
                                        int sendFrameNumber7 = FrameUtil.getSendFrameNumber();
                                        FrameUtil.setSendFrameNumber((short) (frameNumber + 1));
                                        BluetoothManager.this.exchangeData(commData7);
                                        FrameUtil.setSendFrameNumber((short) sendFrameNumber7);
                                        BluetoothManager.this.lrcError = false;
                                    }
                                    BluetoothManager.this.mSendingLock.unlock();
                                    break;
                                } else {
                                    if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                    }
                                    BluetoothManager.this.mSendingLock.unlock();
                                    if (BluetoothManager.this.downloadFlag) {
                                        BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                        BluetoothManager.this.mDownLoadCondition.open();
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--9");
                                        break;
                                    }
                                }
                                break;
                            case 3:
                                if (message.arg1 == 14) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "wait data timeout--state=STATE_SENDING");
                                    if (!BluetoothManager.this.downloadFlag && BluetoothManager.this.commMode == 0 && BluetoothManager.this.isExchanging) {
                                        BluetoothManager.this.isExchanging = false;
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.28
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager.this.mCallback != null) {
                                                    BluetoothManager.this.mCallback.onTimeout();
                                                }
                                            }
                                        }.start();
                                    }
                                }
                                if (BluetoothManager.this.repeatCount < 3 && !BluetoothManager.this.reconnected) {
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "timeout, resend data");
                                    int sendFrameNumber8 = FrameUtil.getSendFrameNumber();
                                    FrameUtil.setSendFrameNumber((short) (sendFrameNumber8 - 8));
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "resend data framNumber=" + FrameUtil.getSendFrameNumber());
                                    if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                    }
                                    BluetoothManager.this.mWaitAckTimeoutTimer = new Timer();
                                    BluetoothManager.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(BluetoothManager.this, waitAckTimeoutTask), BluetoothManager.this.mAckTimeout);
                                    BluetoothManager.this.exchangeData(BluetoothManager.this.commdata);
                                    FrameUtil.setSendFrameNumber((short) sendFrameNumber8);
                                    BluetoothManager.this.repeatCount++;
                                } else if (!BluetoothManager.this.reconnected) {
                                    BluetoothManager.this.repeatCount = 0;
                                    BluetoothManager.this.resetSendVar();
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "STATE_SEND - Recv timeout SendData Times too many!- stopResolve");
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "send open 7");
                                    BluetoothManager.this.mSendFrameBlockConditione.open();
                                    BluetoothManager.this.mSendingLock.unlock();
                                    synchronized (BluetoothManager.this.reconnectObjectLock) {
                                        try {
                                            BluetoothManager.this.closeResourceForReconnect();
                                            iOpenDeviceForReconnect = BluetoothManager.this.openDeviceForReconnect(BluetoothManager.this.identifiers);
                                        } finally {
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                        }
                                    }
                                    if (iOpenDeviceForReconnect < 0) {
                                        BluetoothManager.this.mSendingLock.lock();
                                        if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                            BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                            BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                        }
                                        if (BluetoothManager.this.mWaitDataTimeoutTimer != null) {
                                            BluetoothManager.this.mWaitDataTimeoutTimer.cancel();
                                            BluetoothManager.this.mWaitDataTimeoutTimer = null;
                                        }
                                        if (BluetoothManager.this.downloadFlag) {
                                            BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                            BluetoothManager.this.mDownLoadCondition.open();
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--10");
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.29
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.dlCallback != null) {
                                                        BluetoothManager.this.dlCallback.onDownloadError(-11);
                                                    }
                                                }
                                            }.start();
                                        } else {
                                            if (BluetoothManager.this.isExchanging) {
                                                BluetoothManager.this.isExchanging = false;
                                            }
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.30
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.mCallback != null) {
                                                        BluetoothManager.this.mCallback.onError(20, "Bluetooth channel disconnected");
                                                    }
                                                }
                                            }.start();
                                        }
                                    } else {
                                        BluetoothManager.this.mSendingLock.lock();
                                        if (BluetoothManager.this.mOpenState) {
                                            BluetoothManager.this.setDeviceState(3);
                                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "reconnect successful--timeout, resend data");
                                            int sendFrameNumber9 = FrameUtil.getSendFrameNumber();
                                            FrameUtil.setSendFrameNumber((short) (sendFrameNumber9 - 8));
                                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "reconnect successful--resend data framNumber=" + FrameUtil.getSendFrameNumber());
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            BluetoothManager.this.mWaitAckTimeoutTimer = new Timer();
                                            BluetoothManager.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(BluetoothManager.this, waitAckTimeoutTask), BluetoothManager.this.mAckTimeout);
                                            BluetoothManager.this.exchangeData(BluetoothManager.this.commdata);
                                            FrameUtil.setSendFrameNumber((short) sendFrameNumber9);
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "set reconnected=true--1");
                                            BluetoothManager.this.reconnected = true;
                                        }
                                    }
                                } else if (BluetoothManager.this.reconnectSendRepeatCount >= 1) {
                                    BluetoothManager.this.reconnectSendRepeatCount = 0;
                                    BluetoothManager.this.resetSendVar();
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "STATE_SEND-reconnect--send reach max 2");
                                    BluetoothManager.this.mSendFrameBlockConditione.open();
                                    BluetoothManager.this.setDeviceState(0);
                                    BluetoothManager.this.reconnected = false;
                                    if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                    }
                                    if (BluetoothManager.this.mWaitDataTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitDataTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitDataTimeoutTimer = null;
                                    }
                                    if (BluetoothManager.this.broadcastThreadConnect != null) {
                                        BluetoothManager.this.broadcastThreadConnect.quit();
                                        BluetoothManager.this.broadcastThreadConnect = null;
                                    } else {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "broadcastThreadConnect=null");
                                    }
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "ctrlThread()--ConnectStateReceiverRegistered=" + BluetoothManager.ConnectStateReceiverRegistered);
                                    if (BluetoothManager.ConnectStateReceiverRegistered) {
                                        try {
                                            BluetoothManager.mContext.unregisterReceiver(BluetoothManager.bluetoothConnectStateRequest);
                                            BluetoothManager.ConnectStateReceiverRegistered = false;
                                        } catch (IllegalArgumentException unused) {
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "Receiver not registered--14--");
                                        } catch (Exception unused2) {
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "--unknown Exception catched--60--");
                                        }
                                    }
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "reconnect--send reach max 2, set STATE_DISCONNECT");
                                    if (BluetoothManager.this.downloadFlag) {
                                        BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                        BluetoothManager.this.mDownLoadCondition.open();
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--11");
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.31
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager.this.dlCallback != null) {
                                                    BluetoothManager.this.dlCallback.onDownloadError(-11);
                                                }
                                            }
                                        }.start();
                                    } else {
                                        if (BluetoothManager.this.isExchanging) {
                                            BluetoothManager.this.isExchanging = false;
                                        }
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.32
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager.this.mCallback != null) {
                                                    BluetoothManager.this.mCallback.onError(20, "Bluetooth channel disconnected");
                                                }
                                            }
                                        }.start();
                                    }
                                    BluetoothManager.this.mSendingLock.unlock();
                                    BluetoothManager.this.closeResource();
                                    BluetoothManager.this.mSendingLock.lock();
                                } else {
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "reconnect successful--timeout, resend data");
                                    int sendFrameNumber10 = FrameUtil.getSendFrameNumber();
                                    FrameUtil.setSendFrameNumber((short) (sendFrameNumber10 - 8));
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "reconnect successful--resend data framNumber=" + FrameUtil.getSendFrameNumber());
                                    if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                    }
                                    BluetoothManager.this.mWaitAckTimeoutTimer = new Timer();
                                    BluetoothManager.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(BluetoothManager.this, waitAckTimeoutTask), BluetoothManager.this.mAckTimeout);
                                    BluetoothManager.this.exchangeData(BluetoothManager.this.commdata);
                                    FrameUtil.setSendFrameNumber((short) sendFrameNumber10);
                                    BluetoothManager.this.reconnectSendRepeatCount++;
                                }
                                BluetoothManager.this.mSendingLock.unlock();
                                break;
                            case 4:
                                if (message.arg1 == 7) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "STATE_RECVING--lrcError=" + BluetoothManager.this.lrcError);
                                    if (BluetoothManager.this.lrcError) {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "STATE_RECVING--LRC ERROR,send NAK");
                                        CommData commData8 = new CommData((byte) 78, null);
                                        int sendFrameNumber11 = FrameUtil.getSendFrameNumber();
                                        FrameUtil.setSendFrameNumber((short) (frameNumber + 1));
                                        BluetoothManager.this.exchangeData(commData8);
                                        FrameUtil.setSendFrameNumber((short) sendFrameNumber11);
                                        BluetoothManager.this.lrcError = false;
                                    }
                                    BluetoothManager.this.mSendingLock.unlock();
                                    break;
                                } else {
                                    BluetoothManager.this.resetSendVar();
                                    if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                    }
                                    if (BluetoothManager.this.mWaitDataTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitDataTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitDataTimeoutTimer = null;
                                    }
                                    BluetoothManager.this.mSendingLock.unlock();
                                    if (message.arg1 == 14) {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "wait data timeout--state=STATE_RECVING");
                                        if (BluetoothManager.this.downloadFlag) {
                                            BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_TIMEOUT;
                                            BluetoothManager.this.mDownLoadCondition.open();
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--12");
                                            break;
                                        } else {
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "ctrlThead:timeout,commMode=" + BluetoothManager.this.commMode + ",isExchanging=" + BluetoothManager.this.isExchanging);
                                            if (BluetoothManager.this.commMode == 0 && BluetoothManager.this.isExchanging) {
                                                BluetoothManager.this.isExchanging = false;
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.33
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager.this.mCallback != null) {
                                                            BluetoothManager.this.mCallback.onTimeout();
                                                        }
                                                    }
                                                }.start();
                                                break;
                                            }
                                        }
                                    } else if (BluetoothManager.this.downloadFlag) {
                                        BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                        BluetoothManager.this.mDownLoadCondition.open();
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--13");
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.34
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager.this.dlCallback != null) {
                                                    BluetoothManager.this.dlCallback.onDownloadError(-100);
                                                }
                                            }
                                        }.start();
                                        break;
                                    } else {
                                        if (BluetoothManager.this.isExchanging) {
                                            BluetoothManager.this.isExchanging = false;
                                        }
                                        if (resultCode.getCode() != 5) {
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.35
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.mCallback != null) {
                                                        BluetoothManager.this.mCallback.onError(resultCode.getCode(), resultCode.getCodeDespriction());
                                                    }
                                                }
                                            }.start();
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 5:
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "2--cancel failed!");
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "2--mCancelCount=" + BluetoothManager.this.mCancelCount);
                                BluetoothManager bluetoothManager2 = BluetoothManager.this;
                                bluetoothManager2.mCancelCount = bluetoothManager2.mCancelCount + 1;
                                if (BluetoothManager.this.mCancelCount > 2) {
                                    BluetoothManager.this.resetSendVar();
                                    if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                    }
                                    if (BluetoothManager.this.mWaitDataTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitDataTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitDataTimeoutTimer = null;
                                    }
                                    BluetoothManager.this.mSendingLock.unlock();
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "2--Cancel repeat>2, return failed");
                                    if (BluetoothManager.this.downloadFlag) {
                                        BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                        BluetoothManager.this.mDownLoadCondition.open();
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--14");
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.36
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager.this.dlCallback != null) {
                                                    BluetoothManager.this.dlCallback.onDownloadError(-10);
                                                }
                                            }
                                        }.start();
                                        break;
                                    } else {
                                        if (BluetoothManager.this.isExchanging) {
                                            BluetoothManager.this.isExchanging = false;
                                        }
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.37
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager.this.mCallback != null) {
                                                    BluetoothManager.this.mCallback.onError(13, "Cancel failed.");
                                                }
                                            }
                                        }.start();
                                        break;
                                    }
                                } else {
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "2--repeat send Cancel ");
                                    BluetoothManager.this.mAckTimeout = 1000L;
                                    CommData commData9 = new CommData((byte) 67, null);
                                    if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                    }
                                    BluetoothManager.this.mWaitAckTimeoutTimer = new Timer();
                                    BluetoothManager.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(BluetoothManager.this, waitAckTimeoutTask), BluetoothManager.this.mAckTimeout);
                                    BluetoothManager.this.exchangeData(commData9);
                                    BluetoothManager.this.mSendingLock.unlock();
                                    break;
                                }
                            case 6:
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "shutdown failed!");
                                BluetoothManager.this.mShutDownCount++;
                                if (BluetoothManager.this.mShutDownCount > 2) {
                                    if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                    }
                                    if (BluetoothManager.this.mWaitDataTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitDataTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitDataTimeoutTimer = null;
                                    }
                                    BluetoothManager.this.mSendingLock.unlock();
                                    BluetoothManager.this.mShutDownCondition.open();
                                    if (BluetoothManager.this.downloadFlag) {
                                        BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                        BluetoothManager.this.mDownLoadCondition.open();
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mDownLoadCondition open--15");
                                        break;
                                    } else if (BluetoothManager.this.isExchanging) {
                                        BluetoothManager.this.isExchanging = false;
                                        break;
                                    }
                                } else {
                                    BluetoothManager.this.mAckTimeout = 1000L;
                                    CommData commData10 = new CommData((byte) 83, null);
                                    if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                        BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                        BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                    }
                                    BluetoothManager.this.mWaitAckTimeoutTimer = new Timer();
                                    BluetoothManager.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(BluetoothManager.this, waitAckTimeoutTask), BluetoothManager.this.mAckTimeout);
                                    BluetoothManager.this.exchangeData(commData10);
                                    BluetoothManager.this.mSendingLock.unlock();
                                    break;
                                }
                                break;
                        }
                    } else {
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "ctrl thread--disconnect,deviceState=" + BluetoothManager.this.getDeviceState());
                        synchronized (BluetoothManager.this.reconnectObjectLock) {
                            try {
                                switch (BluetoothManager.this.getDeviceState()) {
                                    case 0:
                                        BluetoothManager.this.mDeviceState_temp = 0;
                                        BluetoothManager.this.mSendingLock.unlock();
                                        break;
                                    case 1:
                                        BluetoothManager.this.mSetupConnectionSuccess = false;
                                        BluetoothManager.this.mSendingLock.unlock();
                                        BluetoothManager.this.mSetupConnectionCondition.open();
                                        BluetoothManager.this.mDeviceState_temp = 1;
                                        break;
                                    case 2:
                                        if (BluetoothManager.this.mOpenState) {
                                            if (BluetoothManager.this.mSetupConnectionThread != null) {
                                                BluetoothManager.this.mSetupConnectionThread.cancel();
                                                BluetoothManager.this.mSetupConnectionThread = null;
                                            }
                                            if (BluetoothManager.this.mExchangeThread != null) {
                                                BluetoothManager.this.mExchangeThread.cancel();
                                                BluetoothManager.this.mExchangeThread = null;
                                            }
                                            BluetoothManager.mCtrlHandler = null;
                                            BluetoothManager.this.mCtrlThread = null;
                                            if (BluetoothManager.this.mUnpackDataHandler != null) {
                                                BluetoothManager.this.mUnpackDataHandler.removeMessages(0);
                                                BluetoothManager.this.mUnpackDataHandler.getLooper().quit();
                                                BluetoothManager.this.mUnpackDataHandler = null;
                                                BluetoothManager.this.mUnpackDataThread = null;
                                            }
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            getLooper().quit();
                                            BluetoothManager.this.mDeviceState_temp = 2;
                                            BluetoothManager.this.mSendingLock.unlock();
                                            break;
                                        } else {
                                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "already closed device");
                                            BluetoothManager.this.mSendingLock.unlock();
                                            break;
                                        }
                                    case 3:
                                        if (BluetoothManager.this.mOpenState) {
                                            if (BluetoothManager.this.mSetupConnectionThread != null) {
                                                BluetoothManager.this.mSetupConnectionThread.cancel();
                                                BluetoothManager.this.mSetupConnectionThread = null;
                                            }
                                            if (BluetoothManager.this.mExchangeThread != null) {
                                                BluetoothManager.this.mExchangeThread.cancel();
                                                BluetoothManager.this.mExchangeThread = null;
                                            }
                                            BluetoothManager.mCtrlHandler = null;
                                            BluetoothManager.this.mCtrlThread = null;
                                            if (BluetoothManager.this.mUnpackDataHandler != null) {
                                                BluetoothManager.this.mUnpackDataHandler.removeMessages(0);
                                                BluetoothManager.this.mUnpackDataHandler.getLooper().quit();
                                                BluetoothManager.this.mUnpackDataHandler = null;
                                                BluetoothManager.this.mUnpackDataThread = null;
                                            }
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "send open 7");
                                            BluetoothManager.this.mSendFrameBlockConditione.open();
                                            getLooper().quit();
                                            BluetoothManager.this.mSendingLock.unlock();
                                            BluetoothManager.this.mDeviceState_temp = 3;
                                            break;
                                        } else {
                                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "already closed device");
                                            BluetoothManager.this.mSendingLock.unlock();
                                            break;
                                        }
                                    case 4:
                                        if (BluetoothManager.this.mOpenState) {
                                            if (BluetoothManager.this.mSetupConnectionThread != null) {
                                                BluetoothManager.this.mSetupConnectionThread.cancel();
                                                BluetoothManager.this.mSetupConnectionThread = null;
                                            }
                                            if (BluetoothManager.this.mExchangeThread != null) {
                                                BluetoothManager.this.mExchangeThread.cancel();
                                                BluetoothManager.this.mExchangeThread = null;
                                            }
                                            BluetoothManager.mCtrlHandler = null;
                                            BluetoothManager.this.mCtrlThread = null;
                                            if (BluetoothManager.this.mUnpackDataHandler != null) {
                                                BluetoothManager.this.mUnpackDataHandler.removeMessages(0);
                                                BluetoothManager.this.mUnpackDataHandler.getLooper().quit();
                                                BluetoothManager.this.mUnpackDataHandler = null;
                                                BluetoothManager.this.mUnpackDataThread = null;
                                            }
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            getLooper().quit();
                                            BluetoothManager.this.mSendingLock.unlock();
                                            BluetoothManager.this.mDeviceState_temp = 4;
                                            break;
                                        } else {
                                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "already closed device");
                                            BluetoothManager.this.mSendingLock.unlock();
                                            break;
                                        }
                                    case 5:
                                        if (BluetoothManager.this.mOpenState) {
                                            if (BluetoothManager.this.mSetupConnectionThread != null) {
                                                BluetoothManager.this.mSetupConnectionThread.cancel();
                                                BluetoothManager.this.mSetupConnectionThread = null;
                                            }
                                            if (BluetoothManager.this.mExchangeThread != null) {
                                                BluetoothManager.this.mExchangeThread.cancel();
                                                BluetoothManager.this.mExchangeThread = null;
                                            }
                                            BluetoothManager.mCtrlHandler = null;
                                            BluetoothManager.this.mCtrlThread = null;
                                            if (BluetoothManager.this.mUnpackDataHandler != null) {
                                                BluetoothManager.this.mUnpackDataHandler.removeMessages(0);
                                                BluetoothManager.this.mUnpackDataHandler.getLooper().quit();
                                                BluetoothManager.this.mUnpackDataHandler = null;
                                                BluetoothManager.this.mUnpackDataThread = null;
                                            }
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            getLooper().quit();
                                            BluetoothManager.this.mSendingLock.unlock();
                                            BluetoothManager.this.mDeviceState_temp = 5;
                                            break;
                                        } else {
                                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "already closed device");
                                            BluetoothManager.this.mSendingLock.unlock();
                                            break;
                                        }
                                    case 6:
                                        if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                            BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                            BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                        }
                                        BluetoothManager.this.mSendingLock.unlock();
                                        BluetoothManager.this.mShutDownCondition.open();
                                        BluetoothManager.this.mDeviceState_temp = 6;
                                        break;
                                }
                                if (BluetoothManager.this.commMode == 0) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "MODE_MASTERSLAVE--mDeviceState_temp =" + BluetoothManager.this.mDeviceState_temp);
                                    if (BluetoothManager.this.mDeviceState_temp == 3 || BluetoothManager.this.mDeviceState_temp == 4) {
                                        int i15 = BluetoothManager.this.mDeviceState_temp;
                                        BluetoothManager.this.closeResourceForReconnect();
                                        if (BluetoothManager.this.openDeviceForReconnect(BluetoothManager.this.identifiers) < 0) {
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            if (BluetoothManager.this.mWaitDataTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitDataTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitDataTimeoutTimer = null;
                                            }
                                            if (BluetoothManager.this.downloadFlag) {
                                                BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                                BluetoothManager.this.mDownLoadCondition.open();
                                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "MODE_MASTERSLAVE--mDownLoadCondition open--8");
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.18
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager.this.dlCallback != null) {
                                                            BluetoothManager.this.dlCallback.onDownloadError(-11);
                                                        }
                                                    }
                                                }.start();
                                            } else if (BluetoothManager.this.commMode == 0) {
                                                if (BluetoothManager.this.isExchanging) {
                                                    BluetoothManager.this.isExchanging = false;
                                                }
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.19
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "MODE_MASTERSLAVE--openDeviceForReconnect failed--");
                                                        if (BluetoothManager.this.mCallback != null) {
                                                            BluetoothManager.this.mCallback.onError(20, "Bluetooth channel disconnected");
                                                        }
                                                    }
                                                }.start();
                                            } else if (BluetoothManager.this.commMode == 1) {
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.20
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "MODE_DUPLEX--openDeviceForReconnect failed--");
                                                        if (BluetoothManager.this.mCallback != null) {
                                                            BluetoothManager.this.mCallback.onError(20, "Bluetooth channel disconnected");
                                                        }
                                                    }
                                                }.start();
                                            }
                                        } else {
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "MODE_MASTERSLAVE--reconnect successful--not send data again--");
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "MODE_MASTERSLAVE--reconnect successful-set DeviceState to before reconnect,DeviceState=" + i15);
                                            BluetoothManager.this.setDeviceState(i15);
                                            if (i15 == 3) {
                                                if (BluetoothManager.this.commdata == null) {
                                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "MODE_MASTERSLAVE--reconnect successful--commdata==null--1");
                                                } else {
                                                    try {
                                                        BluetoothManager.this.commdata.getFrameNum();
                                                        BluetoothManager.this.setDeviceState(3);
                                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "MODE_MASTERSLAVE--reconnect successful--timeout, resend data");
                                                        int sendFrameNumber12 = FrameUtil.getSendFrameNumber();
                                                        FrameUtil.setSendFrameNumber((short) (sendFrameNumber12 - 8));
                                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "MODE_MASTERSLAVE--reconnect successful--resend data framNumber=" + FrameUtil.getSendFrameNumber());
                                                        if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                            BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                            BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                                        }
                                                        BluetoothManager.this.mWaitAckTimeoutTimer = new Timer();
                                                        BluetoothManager.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(BluetoothManager.this, waitAckTimeoutTask), BluetoothManager.this.mAckTimeout);
                                                        BluetoothManager.this.exchangeData(BluetoothManager.this.commdata);
                                                        FrameUtil.setSendFrameNumber((short) sendFrameNumber12);
                                                        BluetoothManager.this.reconnected = true;
                                                    } catch (NullPointerException unused3) {
                                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "MODE_MASTERSLAVE--reconnect successful--commdata==null--2");
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (BluetoothManager.this.commMode == 0) {
                                            if (BluetoothManager.this.isExchanging) {
                                                BluetoothManager.this.isExchanging = false;
                                            }
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.21
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "--ctrlThread--MODE_MASTERSLAVE--disconnect--");
                                                    if (BluetoothManager.this.mCallback != null) {
                                                        BluetoothManager.this.mCallback.onError(20, "Bluetooth channel disconnected");
                                                    }
                                                }
                                            }.start();
                                        } else if (BluetoothManager.this.commMode == 1) {
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.22
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "--ctrlThread--disconnect--MODE_DUPLEX--commMode=MODE_DUPLEX");
                                                    if (BluetoothManager.this.mCallback != null) {
                                                        BluetoothManager.this.mCallback.onError(20, "Bluetooth channel disconnected");
                                                    }
                                                }
                                            }.start();
                                        }
                                        BluetoothManager.this.closeResource();
                                    }
                                } else if (BluetoothManager.this.commMode == 1) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "MODE_DUPLEX--mDeviceState_temp=" + BluetoothManager.this.mDeviceState_temp);
                                    if (BluetoothManager.this.mDeviceState_temp == 3) {
                                        int i16 = BluetoothManager.this.mDeviceState_temp;
                                        BluetoothManager.this.closeResourceForReconnect();
                                        if (BluetoothManager.this.openDeviceForReconnect(BluetoothManager.this.identifiers) < 0) {
                                            if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                            }
                                            if (BluetoothManager.this.mWaitDataTimeoutTimer != null) {
                                                BluetoothManager.this.mWaitDataTimeoutTimer.cancel();
                                                BluetoothManager.this.mWaitDataTimeoutTimer = null;
                                            }
                                            if (BluetoothManager.this.downloadFlag) {
                                                BluetoothManager.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                                BluetoothManager.this.mDownLoadCondition.open();
                                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "MODE_DUPLEX--mDownLoadCondition open--8");
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.23
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager.this.dlCallback != null) {
                                                            BluetoothManager.this.dlCallback.onDownloadError(-11);
                                                        }
                                                    }
                                                }.start();
                                            } else if (BluetoothManager.this.commMode == 0) {
                                                if (BluetoothManager.this.isExchanging) {
                                                    BluetoothManager.this.isExchanging = false;
                                                }
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.24
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "MODE_MASTERSLAVE--openDeviceForReconnect failed--");
                                                        if (BluetoothManager.this.mCallback != null) {
                                                            BluetoothManager.this.mCallback.onError(20, "Bluetooth channel disconnected");
                                                        }
                                                    }
                                                }.start();
                                            } else if (BluetoothManager.this.commMode == 1) {
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.25
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "MODE_DUPLEX--openDeviceForReconnect failed--");
                                                        if (BluetoothManager.this.mCallback != null) {
                                                            BluetoothManager.this.mCallback.onError(20, "Bluetooth channel disconnected");
                                                        }
                                                    }
                                                }.start();
                                            }
                                        } else {
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "MODE_DUPLEX--reconnect successful--not send data again--");
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "MODE_DUPLEX--reconnect successful-set DeviceState to before reconnect,DeviceState=" + i16);
                                            BluetoothManager.this.setDeviceState(i16);
                                            if (i16 == 3) {
                                                if (BluetoothManager.this.commdata == null) {
                                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "MODE_DUPLEX--reconnect successful--commdata==null--1");
                                                } else {
                                                    try {
                                                        BluetoothManager.this.commdata.getFrameNum();
                                                        BluetoothManager.this.setDeviceState(3);
                                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "MODE_DUPLEX--reconnect successful--timeout, resend data");
                                                        int sendFrameNumber13 = FrameUtil.getSendFrameNumber();
                                                        FrameUtil.setSendFrameNumber((short) (sendFrameNumber13 - 8));
                                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "MODE_DUPLEX--reconnect successful--resend data framNumber=" + FrameUtil.getSendFrameNumber());
                                                        if (BluetoothManager.this.mWaitAckTimeoutTimer != null) {
                                                            BluetoothManager.this.mWaitAckTimeoutTimer.cancel();
                                                            BluetoothManager.this.mWaitAckTimeoutTimer = null;
                                                        }
                                                        BluetoothManager.this.mWaitAckTimeoutTimer = new Timer();
                                                        BluetoothManager.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(BluetoothManager.this, waitAckTimeoutTask), BluetoothManager.this.mAckTimeout);
                                                        BluetoothManager.this.exchangeData(BluetoothManager.this.commdata);
                                                        FrameUtil.setSendFrameNumber((short) sendFrameNumber13);
                                                        BluetoothManager.this.reconnected = true;
                                                    } catch (NullPointerException unused4) {
                                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "MODE_DUPLEX--reconnect successful--commdata==null--2");
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (BluetoothManager.this.commMode == 0) {
                                            if (BluetoothManager.this.isExchanging) {
                                                BluetoothManager.this.isExchanging = false;
                                            }
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.26
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "--ctrlThread--MODE_MASTERSLAVE--disconnect--");
                                                    if (BluetoothManager.this.mCallback != null) {
                                                        BluetoothManager.this.mCallback.onError(20, "Bluetooth channel disconnected");
                                                    }
                                                }
                                            }.start();
                                        } else if (BluetoothManager.this.commMode == 1) {
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.CtrlThread.1.27
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "--ctrlThread--MODE_DUPLEX--disconnect--");
                                                    if (BluetoothManager.this.mCallback != null) {
                                                        BluetoothManager.this.mCallback.onError(20, "Bluetooth channel disconnected");
                                                    }
                                                }
                                            }.start();
                                        }
                                        BluetoothManager.this.closeResource();
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            };
            Looper.loop();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DownLoadState {
        DOWNLOAD_START,
        DOWNLOAD_END,
        DOWNLOAD_SEND_OK,
        DOWNLOAD_RECEIVE,
        DOWNLOAD_TIMEOUT,
        DOWNLOAD_ERROR;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static DownLoadState[] valuesCustom() {
            DownLoadState[] downLoadStateArrValuesCustom = values();
            int length = downLoadStateArrValuesCustom.length;
            DownLoadState[] downLoadStateArr = new DownLoadState[length];
            System.arraycopy(downLoadStateArrValuesCustom, 0, downLoadStateArr, 0, length);
            return downLoadStateArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ExchangeThread extends Thread {
        private final InputStream mmInStream;
        private final OutputStream mmOutStream;
        private BluetoothSocket mmSocket;

        public ExchangeThread(BluetoothSocket bluetoothSocket) throws IOException {
            InputStream inputStream;
            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "create ExchangeThread");
            this.mmSocket = bluetoothSocket;
            OutputStream outputStream = null;
            try {
                inputStream = bluetoothSocket.getInputStream();
            } catch (IOException e11) {
                e = e11;
                inputStream = null;
            } catch (NullPointerException e12) {
                e = e12;
                inputStream = null;
            }
            try {
                outputStream = bluetoothSocket.getOutputStream();
            } catch (IOException e13) {
                e = e13;
                BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "temp sockets not created", e);
                this.mmInStream = inputStream;
                this.mmOutStream = outputStream;
            } catch (NullPointerException e14) {
                e = e14;
                BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "ExchangeThread--socket=null,return now", e);
                this.mmInStream = inputStream;
                this.mmOutStream = outputStream;
            }
            this.mmInStream = inputStream;
            this.mmOutStream = outputStream;
        }

        public void cancel() throws InterruptedException, IOException {
            boolean zTryLock;
            try {
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "ExchangeThread--cancel()");
                if (BluetoothManager.readBlockFlag) {
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "ExchangeThread--cancel()--readBlockFlag=" + BluetoothManager.readBlockFlag);
                    BluetoothSocket bluetoothSocket = this.mmSocket;
                    if (bluetoothSocket != null) {
                        bluetoothSocket.close();
                        this.mmSocket = null;
                        return;
                    }
                    return;
                }
                try {
                    zTryLock = BluetoothManager.this.msocketLock.tryLock(1L, TimeUnit.SECONDS);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                    zTryLock = false;
                }
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "ExchangeThread--cancel()--get socketObjectLock");
                BluetoothSocket bluetoothSocket2 = this.mmSocket;
                if (bluetoothSocket2 != null) {
                    bluetoothSocket2.close();
                    this.mmSocket = null;
                }
                if (zTryLock) {
                    BluetoothManager.this.msocketLock.unlock();
                }
            } catch (IOException e12) {
                BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "close() of connect socket failed", e12);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, IOException {
            byte[] bArr = new byte[4096];
            while (!BluetoothManager.this.userCloseDevice) {
                try {
                    BluetoothManager.this.msocketLock.lock();
                    if (!BluetoothManager.this.mBluetoothAdapter.isEnabled()) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BluetoothAdapter is disabled");
                        if (BluetoothManager.this.msocketLock != null) {
                            try {
                                BluetoothManager.this.msocketLock.unlock();
                            } catch (IllegalMonitorStateException unused) {
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "IllegalMonitorStateException when msocketLock.unlock() in ExchangeThread run()");
                            }
                        }
                        if (BluetoothManager.this.userCloseDevice || BluetoothManager.mCtrlHandler == null) {
                            return;
                        }
                        Message messageObtainMessage = BluetoothManager.mCtrlHandler.obtainMessage();
                        messageObtainMessage.arg1 = 20;
                        messageObtainMessage.obj = null;
                        messageObtainMessage.sendToTarget();
                        return;
                    }
                    if (this.mmSocket == null) {
                        BluetoothManager.this.msocketLock.unlock();
                        return;
                    }
                    if (this.mmInStream.available() != 0) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "begin read");
                        BluetoothManager.readBlockFlag = true;
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "begin read------22222");
                        for (int i11 = 0; i11 < 4096; i11++) {
                            bArr[i11] = 0;
                        }
                        int i12 = this.mmInStream.read(bArr);
                        BluetoothManager.readBlockFlag = false;
                        if (i12 > 0) {
                            byte[] bArr2 = new byte[i12];
                            System.arraycopy(bArr, 0, bArr2, 0, i12);
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "read thread readLen=" + i12);
                            if (BluetoothManager.this.mUnpackDataHandler != null) {
                                BluetoothManager.this.mUnpackDataHandler.obtainMessage(2, i12, -1, bArr2).sendToTarget();
                            }
                        }
                    }
                    BluetoothManager.this.msocketLock.unlock();
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                } catch (IOException unused2) {
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "IOException in ExchangeThread run()");
                    if (BluetoothManager.this.msocketLock != null) {
                        try {
                            BluetoothManager.this.msocketLock.unlock();
                        } catch (IllegalMonitorStateException unused3) {
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "IllegalMonitorStateException when msocketLock.unlock() in ExchangeThread run()");
                        }
                    }
                    if (BluetoothManager.this.userCloseDevice || BluetoothManager.mCtrlHandler == null) {
                        return;
                    }
                    Message messageObtainMessage2 = BluetoothManager.mCtrlHandler.obtainMessage();
                    messageObtainMessage2.arg1 = 20;
                    messageObtainMessage2.obj = null;
                    messageObtainMessage2.sendToTarget();
                    return;
                } catch (NullPointerException e12) {
                    e12.printStackTrace();
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "NullPointerException in ExchangeThread run()");
                    if (BluetoothManager.this.msocketLock != null) {
                        try {
                            BluetoothManager.this.msocketLock.unlock();
                            return;
                        } catch (IllegalMonitorStateException unused4) {
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "IllegalMonitorStateException when msocketLock.unlock() in ExchangeThread run()");
                            return;
                        }
                    }
                    return;
                } catch (Exception e13) {
                    e13.printStackTrace();
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "unknown Exception in ExchangeThread run()");
                    if (BluetoothManager.this.msocketLock != null) {
                        try {
                            BluetoothManager.this.msocketLock.unlock();
                            return;
                        } catch (IllegalMonitorStateException unused5) {
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "IllegalMonitorStateException when msocketLock.unlock() in ExchangeThread run()");
                            return;
                        }
                    }
                    return;
                }
            }
            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "user close device, so exit ExchangeThread");
        }

        public void write(byte[] bArr) throws IOException {
            try {
                this.mmOutStream.write(bArr);
            } catch (IOException e11) {
                BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "Exception during write", e11);
                if (BluetoothManager.mCtrlHandler != null) {
                    Message messageObtainMessage = BluetoothManager.mCtrlHandler.obtainMessage();
                    messageObtainMessage.arg1 = 20;
                    messageObtainMessage.obj = null;
                    messageObtainMessage.sendToTarget();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum FrameState {
        STX,
        FRAMETYPE,
        FRAMENUMBER_HI,
        FRAMENUMBER_LO,
        FRAMELENGTH_HI,
        FRAMELENGTH_LO,
        FRAMEDATA,
        FRAMELRC,
        FRAMEETX;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static FrameState[] valuesCustom() {
            FrameState[] frameStateArrValuesCustom = values();
            int length = frameStateArrValuesCustom.length;
            FrameState[] frameStateArr = new FrameState[length];
            System.arraycopy(frameStateArrValuesCustom, 0, frameStateArr, 0, length);
            return frameStateArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ManufacturerType {
        TYPE_LANDI,
        TYPE_NEWLAND,
        TYPE_PAX;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static ManufacturerType[] valuesCustom() {
            ManufacturerType[] manufacturerTypeArrValuesCustom = values();
            int length = manufacturerTypeArrValuesCustom.length;
            ManufacturerType[] manufacturerTypeArr = new ManufacturerType[length];
            System.arraycopy(manufacturerTypeArrValuesCustom, 0, manufacturerTypeArr, 0, length);
            return manufacturerTypeArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface PasskeyCallBack {
        void onPasskey(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ScanTimeoutTask extends TimerTask {
        private ScanTimeoutTask() {
        }

        public /* synthetic */ ScanTimeoutTask(BluetoothManager bluetoothManager, ScanTimeoutTask scanTimeoutTask) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "ScanTimeoutTask--run()");
            BluetoothManager.this.stopDiscovery();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SetupConnectionThread extends Thread {
        private int RfCommMethodFlag1;
        private int RfCommMethodFlag2;
        private int RfCommMethodFlag3;
        private final BluetoothDevice btdevice;
        private BluetoothSocket mmSocket;

        /* JADX WARN: Removed duplicated region for block: B:195:0x04cd  */
        /* JADX WARN: Removed duplicated region for block: B:197:0x04df  */
        /* JADX WARN: Removed duplicated region for block: B:282:0x0708  */
        /* JADX WARN: Removed duplicated region for block: B:284:0x071a  */
        /* JADX WARN: Removed duplicated region for block: B:359:0x08fd  */
        /* JADX WARN: Removed duplicated region for block: B:361:0x090f  */
        /* JADX WARN: Removed duplicated region for block: B:443:0x0b02  */
        /* JADX WARN: Removed duplicated region for block: B:445:0x0b05  */
        /* JADX WARN: Removed duplicated region for block: B:447:0x0b20  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x019c  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x01ac  */
        @Override // java.lang.Thread, java.lang.Runnable
        @SuppressLint({"NewApi"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws InterruptedException, IOException {
            boolean z11;
            boolean z12;
            BluetoothSocket bluetoothSocketCreateInsecureRfcommSocket;
            BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord;
            BluetoothSocket bluetoothSocketCreateInsecureRfcommSocketToServiceRecord;
            BluetoothSocket bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2;
            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BEGIN ConnectThread ");
            if (BluetoothManager.this.isBreakOpenProcess) {
                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "user BreakOpenProcess--1");
                if (BluetoothManager.this.mSetupConnectionThread != null) {
                    BluetoothManager.this.mSetupConnectionThread = null;
                }
                BluetoothManager.this.mSetupConnectionSuccess = false;
                BluetoothManager.this.mSetupConnectionCondition.open();
                return;
            }
            if (this.mmSocket != null) {
                if (BluetoothManager.this.sleepTime == 1000) {
                    try {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BEGIN mmSocket.connect()--0--sleep 1s--par file indicate sleep 1s");
                        if (BluetoothManager.TestMode_notDelay) {
                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "user set no delay,so no delay--1");
                        } else if (BluetoothManager.this.needPair != 1) {
                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "par file indicate need not pair,so sleep 1s");
                            Thread.sleep(1000L);
                        } else if (BluetoothManager.this.bondedLastTime) {
                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "par file indicate need pair,bonded Last Time,so sleep 1s");
                            Thread.sleep(1000L);
                        } else {
                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "par file indicate need pair,not bonded Last Time,so sleep 3s");
                            Thread.sleep(3000L);
                        }
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BEGIN mmSocket.connect()");
                        this.mmSocket.connect();
                        if (this.RfCommMethodFlag1 == 1) {
                            BluetoothManager.TestMode_RfCommMethodNum = (short) 1;
                        } else if (this.RfCommMethodFlag2 == 1) {
                            BluetoothManager.TestMode_RfCommMethodNum = (short) 2;
                        } else if (this.RfCommMethodFlag3 == 1) {
                            BluetoothManager.TestMode_RfCommMethodNum = (short) 3;
                        }
                        BluetoothManager.this.sleepTime = (short) 1000;
                        if (BluetoothManager.this.needPair_adjust == 0) {
                            BluetoothManager bluetoothManager = BluetoothManager.this;
                            bluetoothManager.needPair = bluetoothManager.needPair_adjust;
                        }
                        try {
                            if (!BluetoothManager.this.saveBluetoothCommParameterToFileSystem(BluetoothManager.mContext, new BluetoothCommParam(BluetoothManager.this.rfCommMethod, BluetoothManager.this.sleepTime, BluetoothManager.this.needPair))) {
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "saveBluetoothCommParameterToFileSystem() failed");
                            }
                            z11 = true;
                        } catch (IOException e11) {
                            e = e11;
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--1--IOException--message=" + e.getMessage());
                            if (BluetoothManager.this.mSetupConnectionThread != null) {
                                BluetoothManager.this.mSetupConnectionThread.cancel();
                            }
                            if (e.getMessage().contains("Host is down")) {
                                BluetoothManager.this.mSetupConnectionThread = null;
                                BluetoothManager.this.mSetupConnectionSuccess = false;
                                BluetoothManager.this.mSetupConnectionCondition.open();
                                return;
                            }
                            z11 = false;
                            if (!BluetoothManager.this.openFailedReturned) {
                            }
                        } catch (InterruptedException e12) {
                            e = e12;
                            e.printStackTrace();
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--1--InterruptedException");
                            if (BluetoothManager.this.mSetupConnectionThread != null) {
                                BluetoothManager.this.mSetupConnectionThread.cancel();
                            }
                            z11 = false;
                            if (!BluetoothManager.this.openFailedReturned) {
                            }
                        } catch (NullPointerException e13) {
                            e = e13;
                            e.printStackTrace();
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--1--NullPointerException");
                            if (BluetoothManager.this.mSetupConnectionThread != null) {
                                BluetoothManager.this.mSetupConnectionThread.cancel();
                            }
                            z11 = false;
                            if (!BluetoothManager.this.openFailedReturned) {
                            }
                        }
                    } catch (IOException e14) {
                        e = e14;
                    } catch (InterruptedException e15) {
                        e = e15;
                    } catch (NullPointerException e16) {
                        e = e16;
                    }
                    if (!BluetoothManager.this.openFailedReturned) {
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "openFailedReturned,setup thread now return--1");
                        BluetoothManager.mOpenFailedBlockCounts++;
                        return;
                    }
                    if (!z11) {
                        if (BluetoothManager.TestMode_notDelay) {
                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "user set no delay,so no try delay 3s--1");
                        } else {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException e17) {
                                e17.printStackTrace();
                            }
                            if (BluetoothManager.this.isBreakOpenProcess || BluetoothManager.this.isCalibrating || BluetoothManager.this.isOpenWithPara) {
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "user BreakOpenProcess--2");
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "isBreakOpenProcess=" + BluetoothManager.this.isBreakOpenProcess + ",isCalibrating=" + BluetoothManager.this.isCalibrating + ",isOpenWithPara=" + BluetoothManager.this.isOpenWithPara + ",pairing=" + BluetoothManager.this.pairing);
                                if (BluetoothManager.this.mSetupConnectionThread != null) {
                                    BluetoothManager.this.mSetupConnectionThread = null;
                                }
                                BluetoothManager.this.mSetupConnectionSuccess = false;
                                BluetoothManager.this.mSetupConnectionCondition.open();
                                return;
                            }
                            try {
                                if (BluetoothManager.this.rfCommMethod == 1) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "sleep 1s failed,try sleep 3s--RfCommMethod=1");
                                    this.RfCommMethodFlag1 = 1;
                                    bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2 = ClsUtils.createInsecureRfcommSocketToServiceRecord(this.btdevice.getClass(), this.btdevice, BluetoothManager.SPP_UUID);
                                } else if (BluetoothManager.this.rfCommMethod == 2) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "sleep 1s failed,try sleep 3s--RfCommMethod=2");
                                    this.RfCommMethodFlag2 = 1;
                                    bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2 = ClsUtils.createInsecureRfcommSocket(this.btdevice.getClass(), this.btdevice, 6);
                                } else if (BluetoothManager.this.rfCommMethod == 3) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "sleep 1s failed,try sleep 3s--RfCommMethod=3");
                                    this.RfCommMethodFlag3 = 1;
                                    bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2 = this.btdevice.createRfcommSocketToServiceRecord(BluetoothManager.SPP_UUID);
                                } else {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "sleep 1s failed,try sleep 3s--RfCommMethod is default");
                                    this.RfCommMethodFlag1 = 1;
                                    bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2 = ClsUtils.createInsecureRfcommSocketToServiceRecord(this.btdevice.getClass(), this.btdevice, BluetoothManager.SPP_UUID);
                                }
                                this.mmSocket = bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2;
                                if (bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2 == null) {
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "mmSocket == null--1--");
                                } else {
                                    Thread.sleep(3000L);
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BEGIN mmSocket.connect()--0--sleep 1s failed,try sleep 3s-- ");
                                    this.mmSocket.connect();
                                    if (this.RfCommMethodFlag1 == 1) {
                                        BluetoothManager.TestMode_RfCommMethodNum = (short) 1;
                                    } else if (this.RfCommMethodFlag2 == 1) {
                                        BluetoothManager.TestMode_RfCommMethodNum = (short) 2;
                                    } else if (this.RfCommMethodFlag3 == 1) {
                                        BluetoothManager.TestMode_RfCommMethodNum = (short) 3;
                                    }
                                    BluetoothManager.this.sleepTime = (short) 3000;
                                    if (BluetoothManager.this.needPair_adjust == 0) {
                                        BluetoothManager bluetoothManager2 = BluetoothManager.this;
                                        bluetoothManager2.needPair = bluetoothManager2.needPair_adjust;
                                    }
                                    if (!BluetoothManager.this.saveBluetoothCommParameterToFileSystem(BluetoothManager.mContext, new BluetoothCommParam(BluetoothManager.this.rfCommMethod, BluetoothManager.this.sleepTime, BluetoothManager.this.needPair))) {
                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "saveBluetoothCommParameterToFileSystem() failed");
                                    }
                                    z11 = true;
                                }
                            } catch (IOException e18) {
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--1--IOException--message=" + e18.getMessage());
                                if (BluetoothManager.this.mSetupConnectionThread != null) {
                                    BluetoothManager.this.mSetupConnectionThread.cancel();
                                }
                                if (e18.getMessage().contains("Host is down")) {
                                    BluetoothManager.this.mSetupConnectionThread = null;
                                    BluetoothManager.this.mSetupConnectionSuccess = false;
                                    BluetoothManager.this.mSetupConnectionCondition.open();
                                    return;
                                }
                            } catch (IllegalAccessException e19) {
                                e19.printStackTrace();
                            } catch (IllegalArgumentException e21) {
                                e21.printStackTrace();
                            } catch (InterruptedException e22) {
                                e22.printStackTrace();
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--1--InterruptedException");
                                if (BluetoothManager.this.mSetupConnectionThread != null) {
                                    BluetoothManager.this.mSetupConnectionThread.cancel();
                                }
                            } catch (NoSuchMethodException e23) {
                                e23.printStackTrace();
                            } catch (NullPointerException e24) {
                                e24.printStackTrace();
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--2--NullPointerException");
                                if (BluetoothManager.this.mSetupConnectionThread != null) {
                                    BluetoothManager.this.mSetupConnectionThread.cancel();
                                }
                            } catch (InvocationTargetException e25) {
                                e25.printStackTrace();
                            }
                        }
                    }
                } else {
                    try {
                        if (BluetoothManager.TestMode_notDelay) {
                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "user set no delay,so no delay--2");
                        } else {
                            Thread.sleep(3000L);
                        }
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BEGIN mmSocket.connect()--0--sleep 3s--par file indicate sleep 3s");
                        this.mmSocket.connect();
                        if (this.RfCommMethodFlag1 == 1) {
                            BluetoothManager.TestMode_RfCommMethodNum = (short) 1;
                        } else if (this.RfCommMethodFlag2 == 1) {
                            BluetoothManager.TestMode_RfCommMethodNum = (short) 2;
                        } else if (this.RfCommMethodFlag3 == 1) {
                            BluetoothManager.TestMode_RfCommMethodNum = (short) 3;
                        }
                        BluetoothManager.this.sleepTime = (short) 3000;
                        if (BluetoothManager.this.needPair_adjust == 0) {
                            BluetoothManager bluetoothManager3 = BluetoothManager.this;
                            bluetoothManager3.needPair = bluetoothManager3.needPair_adjust;
                        }
                        if (!BluetoothManager.this.saveBluetoothCommParameterToFileSystem(BluetoothManager.mContext, new BluetoothCommParam(BluetoothManager.this.rfCommMethod, BluetoothManager.this.sleepTime, BluetoothManager.this.needPair))) {
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "saveBluetoothCommParameterToFileSystem() failed");
                        }
                        z11 = true;
                    } catch (IOException e26) {
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--1--IOException--message=" + e26.getMessage());
                        if (BluetoothManager.this.mSetupConnectionThread != null) {
                            BluetoothManager.this.mSetupConnectionThread.cancel();
                        }
                        if (e26.getMessage().contains("Host is down")) {
                            BluetoothManager.this.mSetupConnectionThread = null;
                            BluetoothManager.this.mSetupConnectionSuccess = false;
                            BluetoothManager.this.mSetupConnectionCondition.open();
                            return;
                        }
                    } catch (InterruptedException e27) {
                        e27.printStackTrace();
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--1--InterruptedException");
                        if (BluetoothManager.this.mSetupConnectionThread != null) {
                            BluetoothManager.this.mSetupConnectionThread.cancel();
                        }
                    } catch (NullPointerException e28) {
                        e28.printStackTrace();
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--3--NullPointerException");
                        if (BluetoothManager.this.mSetupConnectionThread != null) {
                            BluetoothManager.this.mSetupConnectionThread.cancel();
                        }
                    }
                }
                if (!BluetoothManager.this.openFailedReturned) {
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "openFailedReturned,setup thread now return--2");
                    BluetoothManager.mOpenFailedBlockCounts++;
                    return;
                }
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "phone model=" + Build.MODEL);
                if (!z11 && !BluetoothManager.this.isreconnectOpen) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e29) {
                        e29.printStackTrace();
                    }
                    if (BluetoothManager.this.isBreakOpenProcess || BluetoothManager.this.isCalibrating || BluetoothManager.this.isOpenWithPara || (Build.MODEL.equals("MX4") && BluetoothManager.TestMode_notDelay)) {
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "user BreakOpenProcess--4");
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "isBreakOpenProcess=" + BluetoothManager.this.isBreakOpenProcess + ",isCalibrating=" + BluetoothManager.this.isCalibrating + ",isOpenWithPara=" + BluetoothManager.this.isOpenWithPara + ",pairing=" + BluetoothManager.this.pairing);
                        if (BluetoothManager.this.mSetupConnectionThread != null) {
                            BluetoothManager.this.mSetupConnectionThread = null;
                        }
                        BluetoothManager.this.mSetupConnectionSuccess = false;
                        BluetoothManager.this.mSetupConnectionCondition.open();
                        return;
                    }
                    if (this.RfCommMethodFlag1 == 0) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "try connect--RfCommMethod=1--sleep 3s ");
                        try {
                            try {
                                bluetoothSocketCreateInsecureRfcommSocketToServiceRecord = ClsUtils.createInsecureRfcommSocketToServiceRecord(this.btdevice.getClass(), this.btdevice, BluetoothManager.SPP_UUID);
                                this.mmSocket = bluetoothSocketCreateInsecureRfcommSocketToServiceRecord;
                                this.RfCommMethodFlag1 = 1;
                            } catch (IOException e31) {
                                e31.printStackTrace();
                            }
                            try {
                                if (bluetoothSocketCreateInsecureRfcommSocketToServiceRecord == null) {
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "mmSocket == null--2--");
                                } else {
                                    if (BluetoothManager.TestMode_notDelay) {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "user set no delay,so no delay--3");
                                    } else {
                                        Thread.sleep(3000L);
                                    }
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BEGIN mmSocket.connect()---1 ");
                                    this.mmSocket.connect();
                                    if (this.RfCommMethodFlag1 == 1) {
                                        BluetoothManager.TestMode_RfCommMethodNum = (short) 1;
                                    }
                                    BluetoothManager.this.rfCommMethod = (short) 1;
                                    if (BluetoothManager.this.mBluetoothCommParameter.XCP_getSleepTime() == 3000) {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "para file indicate sleep 3s,so save sleep 3s to btCommpara.xml---1 ");
                                        BluetoothManager.this.sleepTime = (short) 3000;
                                    } else {
                                        BluetoothManager.this.sleepTime = (short) 1000;
                                    }
                                    if (BluetoothManager.this.needPair_adjust == 0) {
                                        BluetoothManager bluetoothManager4 = BluetoothManager.this;
                                        bluetoothManager4.needPair = bluetoothManager4.needPair_adjust;
                                    }
                                    if (!BluetoothManager.this.saveBluetoothCommParameterToFileSystem(BluetoothManager.mContext, new BluetoothCommParam(BluetoothManager.this.rfCommMethod, BluetoothManager.this.sleepTime, BluetoothManager.this.needPair))) {
                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "saveBluetoothCommParameterToFileSystem() failed");
                                    }
                                    z11 = true;
                                }
                            } catch (IOException e32) {
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--2--IOException--message=" + e32.getMessage());
                                if (BluetoothManager.this.mSetupConnectionThread != null) {
                                    BluetoothManager.this.mSetupConnectionThread.cancel();
                                }
                                if (e32.getMessage().contains("Host is down")) {
                                    BluetoothManager.this.mSetupConnectionThread = null;
                                    BluetoothManager.this.mSetupConnectionSuccess = false;
                                    BluetoothManager.this.mSetupConnectionCondition.open();
                                    return;
                                }
                                z11 = false;
                                if (!BluetoothManager.this.openFailedReturned) {
                                }
                            } catch (InterruptedException e33) {
                                e33.printStackTrace();
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--2--InterruptedException");
                                if (BluetoothManager.this.mSetupConnectionThread != null) {
                                    BluetoothManager.this.mSetupConnectionThread.cancel();
                                }
                                z11 = false;
                                if (!BluetoothManager.this.openFailedReturned) {
                                }
                            } catch (NullPointerException e34) {
                                e34.printStackTrace();
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--4--NullPointerException");
                                if (BluetoothManager.this.mSetupConnectionThread != null) {
                                    BluetoothManager.this.mSetupConnectionThread.cancel();
                                }
                                z11 = false;
                                if (!BluetoothManager.this.openFailedReturned) {
                                }
                            }
                        } catch (IllegalAccessException e35) {
                            BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "IllegalAccessException-", e35);
                            e35.printStackTrace();
                        } catch (IllegalArgumentException e36) {
                            BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "IllegalArgumentException-", e36);
                            e36.printStackTrace();
                        } catch (NoSuchMethodException e37) {
                            BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "NoSuchMethodException-", e37);
                            e37.printStackTrace();
                        } catch (InvocationTargetException e38) {
                            BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "InvocationTargetException-", e38);
                            e38.printStackTrace();
                        }
                    }
                }
                if (!BluetoothManager.this.openFailedReturned) {
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "openFailedReturned,setup thread now return--3");
                    BluetoothManager.mOpenFailedBlockCounts++;
                    return;
                }
                if (!z11 && !BluetoothManager.this.isreconnectOpen) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e39) {
                        e39.printStackTrace();
                    }
                    if (BluetoothManager.this.isBreakOpenProcess || BluetoothManager.this.isCalibrating || BluetoothManager.this.isOpenWithPara || (Build.MODEL.equals("MX4") && BluetoothManager.TestMode_notDelay)) {
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "isBreakOpenProcess=" + BluetoothManager.this.isBreakOpenProcess + ",isCalibrating=" + BluetoothManager.this.isCalibrating + ",isOpenWithPara=" + BluetoothManager.this.isOpenWithPara + ",pairing=" + BluetoothManager.this.pairing);
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "user BreakOpenProcess--5");
                        if (BluetoothManager.this.mSetupConnectionThread != null) {
                            BluetoothManager.this.mSetupConnectionThread = null;
                        }
                        BluetoothManager.this.mSetupConnectionSuccess = false;
                        BluetoothManager.this.mSetupConnectionCondition.open();
                        return;
                    }
                    if (this.RfCommMethodFlag3 == 0) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "try connect--RfCommMethod=3--sleep 3s ");
                        try {
                            try {
                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "RfCommMethod=3 ");
                                bluetoothSocketCreateRfcommSocketToServiceRecord = this.btdevice.createRfcommSocketToServiceRecord(BluetoothManager.SPP_UUID);
                                this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
                                this.RfCommMethodFlag3 = 1;
                            } catch (IllegalArgumentException e41) {
                                BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "IllegalArgumentException-", e41);
                                e41.printStackTrace();
                            }
                        } catch (IOException e42) {
                            e42.printStackTrace();
                        }
                        try {
                            if (bluetoothSocketCreateRfcommSocketToServiceRecord == null) {
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "mmSocket == null--3--");
                            } else {
                                if (BluetoothManager.TestMode_notDelay) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "user set no delay,so no delay--4");
                                } else {
                                    Thread.sleep(3000L);
                                }
                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BEGIN mmSocket.connect()---3 ");
                                this.mmSocket.connect();
                                if (this.RfCommMethodFlag3 == 1) {
                                    BluetoothManager.TestMode_RfCommMethodNum = (short) 3;
                                }
                                BluetoothManager.this.rfCommMethod = (short) 3;
                                if (BluetoothManager.this.mBluetoothCommParameter.XCP_getSleepTime() == 3000) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "para file indicate sleep 3s,so save sleep 3s to btCommpara.xml---2 ");
                                    BluetoothManager.this.sleepTime = (short) 3000;
                                } else {
                                    BluetoothManager.this.sleepTime = (short) 1000;
                                }
                                if (BluetoothManager.this.needPair_adjust == 0) {
                                    BluetoothManager bluetoothManager5 = BluetoothManager.this;
                                    bluetoothManager5.needPair = bluetoothManager5.needPair_adjust;
                                }
                                if (!BluetoothManager.this.saveBluetoothCommParameterToFileSystem(BluetoothManager.mContext, new BluetoothCommParam(BluetoothManager.this.rfCommMethod, BluetoothManager.this.sleepTime, BluetoothManager.this.needPair))) {
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "saveBluetoothCommParameterToFileSystem() failed");
                                }
                                z11 = true;
                            }
                        } catch (IOException e43) {
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--4--IOException--message=" + e43.getMessage());
                            if (BluetoothManager.this.mSetupConnectionThread != null) {
                                BluetoothManager.this.mSetupConnectionThread.cancel();
                            }
                            if (e43.getMessage().contains("Host is down")) {
                                BluetoothManager.this.mSetupConnectionThread = null;
                                BluetoothManager.this.mSetupConnectionSuccess = false;
                                BluetoothManager.this.mSetupConnectionCondition.open();
                                return;
                            }
                            z11 = false;
                            if (!BluetoothManager.this.openFailedReturned) {
                            }
                        } catch (InterruptedException e44) {
                            e44.printStackTrace();
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--1--InterruptedException");
                            if (BluetoothManager.this.mSetupConnectionThread != null) {
                                BluetoothManager.this.mSetupConnectionThread.cancel();
                            }
                            z11 = false;
                            if (!BluetoothManager.this.openFailedReturned) {
                            }
                        } catch (NullPointerException e45) {
                            e45.printStackTrace();
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--6--NullPointerException");
                            if (BluetoothManager.this.mSetupConnectionThread != null) {
                                BluetoothManager.this.mSetupConnectionThread.cancel();
                            }
                            z11 = false;
                            if (!BluetoothManager.this.openFailedReturned) {
                            }
                        }
                    }
                }
                if (!BluetoothManager.this.openFailedReturned) {
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "openFailedReturned,setup thread now return--4");
                    BluetoothManager.mOpenFailedBlockCounts++;
                    return;
                }
                if (z11 || BluetoothManager.this.isreconnectOpen) {
                    z12 = z11;
                } else {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e46) {
                        e46.printStackTrace();
                    }
                    if (BluetoothManager.this.isBreakOpenProcess || BluetoothManager.this.isCalibrating || BluetoothManager.this.isOpenWithPara || (Build.MODEL.equals("MX4") && BluetoothManager.TestMode_notDelay)) {
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "user BreakOpenProcess--6");
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "isBreakOpenProcess=" + BluetoothManager.this.isBreakOpenProcess + ",isCalibrating=" + BluetoothManager.this.isCalibrating + ",isOpenWithPara=" + BluetoothManager.this.isOpenWithPara + ",pairing=" + BluetoothManager.this.pairing);
                        if (BluetoothManager.this.mSetupConnectionThread != null) {
                            BluetoothManager.this.mSetupConnectionThread = null;
                        }
                        BluetoothManager.this.mSetupConnectionSuccess = false;
                        BluetoothManager.this.mSetupConnectionCondition.open();
                        return;
                    }
                    if (this.RfCommMethodFlag2 == 0) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "try connect--RfCommMethod=2--sleep 3s ");
                        try {
                            try {
                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "RfCommMethod=2 ");
                                bluetoothSocketCreateInsecureRfcommSocket = ClsUtils.createInsecureRfcommSocket(this.btdevice.getClass(), this.btdevice, 6);
                                this.mmSocket = bluetoothSocketCreateInsecureRfcommSocket;
                                this.RfCommMethodFlag2 = 1;
                            } catch (IOException e47) {
                                e47.printStackTrace();
                            }
                            try {
                                if (bluetoothSocketCreateInsecureRfcommSocket == null) {
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "mmSocket == null--4--");
                                    z12 = z11;
                                } else {
                                    if (BluetoothManager.TestMode_notDelay) {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "user set no delay,so no delay--5");
                                    } else {
                                        Thread.sleep(3000L);
                                    }
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BEGIN mmSocket.connect()---2 ");
                                    this.mmSocket.connect();
                                    if (this.RfCommMethodFlag2 == 1) {
                                        BluetoothManager.TestMode_RfCommMethodNum = (short) 2;
                                    }
                                    BluetoothManager.this.rfCommMethod = (short) 2;
                                    if (BluetoothManager.this.mBluetoothCommParameter.XCP_getSleepTime() == 3000) {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "para file indicate sleep 3s,so save sleep 3s to btCommpara.xml---2 ");
                                        BluetoothManager.this.sleepTime = (short) 3000;
                                    } else {
                                        BluetoothManager.this.sleepTime = (short) 1000;
                                    }
                                    if (BluetoothManager.this.needPair_adjust == 0) {
                                        BluetoothManager bluetoothManager6 = BluetoothManager.this;
                                        bluetoothManager6.needPair = bluetoothManager6.needPair_adjust;
                                    }
                                    if (!BluetoothManager.this.saveBluetoothCommParameterToFileSystem(BluetoothManager.mContext, new BluetoothCommParam(BluetoothManager.this.rfCommMethod, BluetoothManager.this.sleepTime, BluetoothManager.this.needPair))) {
                                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "saveBluetoothCommParameterToFileSystem() failed");
                                    }
                                    z12 = true;
                                }
                            } catch (IOException e48) {
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--3--IOException--message=" + e48.getMessage());
                                if (BluetoothManager.this.mSetupConnectionThread != null) {
                                    BluetoothManager.this.mSetupConnectionThread.cancel();
                                }
                                if (e48.getMessage().contains("Host is down")) {
                                    BluetoothManager.this.mSetupConnectionThread = null;
                                    BluetoothManager.this.mSetupConnectionSuccess = false;
                                    BluetoothManager.this.mSetupConnectionCondition.open();
                                    return;
                                }
                                z12 = false;
                                if (z12) {
                                }
                            } catch (InterruptedException e49) {
                                e49.printStackTrace();
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--3--InterruptedException");
                                if (BluetoothManager.this.mSetupConnectionThread != null) {
                                    BluetoothManager.this.mSetupConnectionThread.cancel();
                                }
                                z12 = false;
                                if (z12) {
                                }
                            } catch (NullPointerException e51) {
                                e51.printStackTrace();
                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed--7--NullPointerException");
                                if (BluetoothManager.this.mSetupConnectionThread != null) {
                                    BluetoothManager.this.mSetupConnectionThread.cancel();
                                }
                                z12 = false;
                                if (z12) {
                                }
                            }
                        } catch (IllegalAccessException e52) {
                            e52.printStackTrace();
                        } catch (IllegalArgumentException e53) {
                            e53.printStackTrace();
                        } catch (NoSuchMethodException e54) {
                            e54.printStackTrace();
                        } catch (InvocationTargetException e55) {
                            e55.printStackTrace();
                        }
                    }
                }
                if (z12) {
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "connect failed");
                    BluetoothManager.this.mSetupConnectionThread = null;
                    BluetoothManager.this.mSetupConnectionSuccess = false;
                    BluetoothManager.this.mSetupConnectionCondition.open();
                    return;
                }
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "connect ok");
                if (BluetoothManager.this.mExchangeThread != null) {
                    BluetoothManager.this.mExchangeThread.cancel();
                    BluetoothManager.this.mExchangeThread = null;
                }
                BluetoothManager bluetoothManager7 = BluetoothManager.this;
                bluetoothManager7.mExchangeThread = bluetoothManager7.new ExchangeThread(this.mmSocket);
                BluetoothManager.this.mExchangeThread.start();
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException e56) {
                    e56.printStackTrace();
                }
                if (!BluetoothManager.this.isreconnectOpen) {
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "send PARAMATER");
                    ArrayList arrayList = new ArrayList();
                    byte b11 = (byte) BluetoothManager.this.rfCommMethod;
                    byte b12 = (byte) ((BluetoothManager.this.sleepTime >> 8) & 255);
                    byte b13 = (byte) (BluetoothManager.this.sleepTime & 255);
                    String str = Build.MODEL;
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "phoneModel =" + str + ",rfCommMethod = " + ((int) b11) + ",sleepTemeHi=" + (b12 & 255) + ",sleepTemeLow=" + (b13 & 255));
                    arrayList.add(Byte.valueOf(b11));
                    arrayList.add(Byte.valueOf(b12));
                    arrayList.add(Byte.valueOf(b13));
                    for (int i11 = 0; i11 < str.getBytes().length; i11++) {
                        arrayList.add(Byte.valueOf(str.getBytes()[i11]));
                    }
                    BluetoothManager.this.exchangeData(new CommData((byte) 80, arrayList));
                }
                BluetoothManager.this.mSetupConnectionSuccess = true;
                BluetoothManager.this.mSetupConnectionCondition.open();
                return;
            }
            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "mmSocket=null--0--");
            z11 = false;
            if (!BluetoothManager.this.openFailedReturned) {
            }
        }

        @SuppressLint({"NewApi"})
        public SetupConnectionThread(BluetoothDevice bluetoothDevice) throws IOException {
            BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord;
            this.btdevice = bluetoothDevice;
            this.RfCommMethodFlag1 = 0;
            this.RfCommMethodFlag2 = 0;
            this.RfCommMethodFlag3 = 0;
            BluetoothCommParam bluetoothCommParamLoadBluetoothCommParameterFromFileSystem = BluetoothManager.this.loadBluetoothCommParameterFromFileSystem(BluetoothManager.mContext);
            if (bluetoothCommParamLoadBluetoothCommParameterFromFileSystem == null) {
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "load par from FileSystem failed, load it from base table");
                BluetoothManager.this.rfCommMethod = BluetoothManager.this.mBluetoothCommParameter.XCP_getRfCommMethod();
                BluetoothManager.this.sleepTime = BluetoothManager.this.mBluetoothCommParameter.XCP_getSleepTime();
                BluetoothManager.this.needPair = BluetoothManager.this.mBluetoothCommParameter.XCP_getNeedPair();
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "phone model=" + Build.MODEL + ",RfCommMethod=" + ((int) BluetoothManager.this.rfCommMethod) + ",sleepTime=" + ((int) BluetoothManager.this.sleepTime) + ",needPair=" + ((int) BluetoothManager.this.needPair));
            } else {
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "load par from FileSystem successful");
                BluetoothManager.this.rfCommMethod = bluetoothCommParamLoadBluetoothCommParameterFromFileSystem.XCP_getRfCommMethod();
                BluetoothManager.this.sleepTime = bluetoothCommParamLoadBluetoothCommParameterFromFileSystem.XCP_getSleepTime();
                BluetoothManager.this.needPair = bluetoothCommParamLoadBluetoothCommParameterFromFileSystem.XCP_getNeedPair();
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "phone model=" + Build.MODEL + ",RfCommMethod=" + ((int) BluetoothManager.this.rfCommMethod) + ",sleepTime=" + ((int) BluetoothManager.this.sleepTime) + ",needPair=" + ((int) BluetoothManager.this.needPair));
            }
            if (BluetoothManager.isTestMode) {
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "isTestMode-user parameter:needPair=" + ((int) BluetoothManager.TestMode_needPair) + ",rfCommMethod=" + ((int) BluetoothManager.TestMode_RfCommMethodNum) + ",sleepTime=" + ((int) BluetoothManager.TestMode_SleepTime));
                BluetoothManager.this.needPair = BluetoothManager.TestMode_needPair;
                BluetoothManager.this.rfCommMethod = BluetoothManager.TestMode_RfCommMethodNum;
                BluetoothManager.this.sleepTime = BluetoothManager.TestMode_SleepTime;
            } else {
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "is not in TestMode");
            }
            BluetoothManager.isTestMode = false;
            BluetoothManager.TestMode_needPair = BluetoothManager.this.needPair;
            BluetoothManager.TestMode_SleepTime = BluetoothManager.this.sleepTime;
            BluetoothManager.TestMode_RfCommMethodNum = BluetoothManager.this.rfCommMethod;
            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "Build.VERSION.SDK_INT=" + Build.VERSION.SDK_INT);
            try {
                if (BluetoothManager.this.rfCommMethod == 1) {
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "RfCommMethod=1,phone model=" + Build.MODEL);
                    this.RfCommMethodFlag1 = 1;
                    bluetoothSocketCreateRfcommSocketToServiceRecord = ClsUtils.createInsecureRfcommSocketToServiceRecord(bluetoothDevice.getClass(), bluetoothDevice, BluetoothManager.SPP_UUID);
                } else if (BluetoothManager.this.rfCommMethod == 2) {
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "RfCommMethod=2,phone model=" + Build.MODEL);
                    this.RfCommMethodFlag2 = 1;
                    bluetoothSocketCreateRfcommSocketToServiceRecord = ClsUtils.createInsecureRfcommSocket(bluetoothDevice.getClass(), bluetoothDevice, 6);
                } else if (BluetoothManager.this.rfCommMethod == 3) {
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "RfCommMethod=3,phone model=" + Build.MODEL);
                    this.RfCommMethodFlag3 = 1;
                    bluetoothSocketCreateRfcommSocketToServiceRecord = bluetoothDevice.createRfcommSocketToServiceRecord(BluetoothManager.SPP_UUID);
                } else {
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "RfCommMethod is default,phone model=" + Build.MODEL);
                    this.RfCommMethodFlag3 = 1;
                    BluetoothManager.this.rfCommMethod = (short) 3;
                    bluetoothSocketCreateRfcommSocketToServiceRecord = bluetoothDevice.createRfcommSocketToServiceRecord(BluetoothManager.SPP_UUID);
                }
            } catch (IOException e11) {
                BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "create() failed", e11);
                bluetoothSocketCreateRfcommSocketToServiceRecord = null;
                this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            } catch (IllegalAccessException e12) {
                BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "IllegalAccessException-", e12);
                e12.printStackTrace();
                bluetoothSocketCreateRfcommSocketToServiceRecord = null;
                this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            } catch (IllegalArgumentException e13) {
                BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "IllegalArgumentException-", e13);
                e13.printStackTrace();
                bluetoothSocketCreateRfcommSocketToServiceRecord = null;
                this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            } catch (NoSuchMethodException e14) {
                BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "NoSuchMethodException-", e14);
                e14.printStackTrace();
                bluetoothSocketCreateRfcommSocketToServiceRecord = null;
                this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            } catch (InvocationTargetException e15) {
                BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "InvocationTargetException-", e15);
                e15.printStackTrace();
                bluetoothSocketCreateRfcommSocketToServiceRecord = null;
                this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            }
            this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
        }

        public void cancel() throws InterruptedException, IOException {
            boolean zTryLock;
            try {
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "SetupConnectionThread--cancel()");
                if (BluetoothManager.readBlockFlag) {
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "SetupConnectionThread--cancel()--readBlockFlag=" + BluetoothManager.readBlockFlag);
                    BluetoothSocket bluetoothSocket = this.mmSocket;
                    if (bluetoothSocket != null) {
                        bluetoothSocket.close();
                        this.mmSocket = null;
                        return;
                    }
                    return;
                }
                try {
                    zTryLock = BluetoothManager.this.msocketLock.tryLock(1L, TimeUnit.SECONDS);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                    zTryLock = false;
                }
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "SetupConnectionThread--cancel()--get socketObjectLock");
                BluetoothSocket bluetoothSocket2 = this.mmSocket;
                if (bluetoothSocket2 != null) {
                    bluetoothSocket2.close();
                    this.mmSocket = null;
                }
                if (zTryLock) {
                    BluetoothManager.this.msocketLock.unlock();
                }
            } catch (IOException e12) {
                BluetoothLog.m114695e(BluetoothManager.DEBUG_TAG, "unable to close socket,socket during connection failure", e12);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class UnpackDataThread extends Thread {
        private UnpackDataThread() {
        }

        public /* synthetic */ UnpackDataThread(BluetoothManager bluetoothManager, UnpackDataThread unpackDataThread) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            BluetoothManager.this.mUnpackDataHandler = new Handler() { // from class: com.landicorp.liu.comm.api.BluetoothManager.UnpackDataThread.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "UnpackDataThread handleMessage data len=:" + message.arg1);
                    if (message.what == 2) {
                        byte[] bArr = (byte[]) message.obj;
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "data len=" + bArr.length);
                        try {
                            BluetoothManager.this.UnPackBluetoothFrame(bArr, bArr.length);
                        } catch (FrameParseException e11) {
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, e11.toString());
                            if (BluetoothManager.mCtrlHandler != null) {
                                Message messageObtainMessage = BluetoothManager.mCtrlHandler.obtainMessage();
                                messageObtainMessage.arg1 = 7;
                                messageObtainMessage.obj = null;
                                messageObtainMessage.sendToTarget();
                            }
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            };
            Looper.loop();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class WaitAckTimeoutTask extends TimerTask {
        private WaitAckTimeoutTask() {
        }

        public /* synthetic */ WaitAckTimeoutTask(BluetoothManager bluetoothManager, WaitAckTimeoutTask waitAckTimeoutTask) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            BluetoothManager.this.mSendingLock.lock();
            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "WaitAckTimeoutTask--DeviceState=" + BluetoothManager.this.getDeviceState());
            if ((BluetoothManager.this.getDeviceState() == 3 || BluetoothManager.this.getDeviceState() == 5) && BluetoothManager.mCtrlHandler != null) {
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "WaitAckTimeoutTask-send ack timeout error handle event");
                Message messageObtainMessage = BluetoothManager.mCtrlHandler.obtainMessage();
                messageObtainMessage.arg1 = 5;
                messageObtainMessage.obj = null;
                messageObtainMessage.sendToTarget();
            }
            BluetoothManager.this.mSendingLock.unlock();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class WaitDataTimeoutTask extends TimerTask {
        private WaitDataTimeoutTask() {
        }

        public /* synthetic */ WaitDataTimeoutTask(BluetoothManager bluetoothManager, WaitDataTimeoutTask waitDataTimeoutTask) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            synchronized (BluetoothManager.this.reconnectObjectLock) {
                try {
                    BluetoothManager.this.mSendingLock.lock();
                    if (BluetoothManager.mCtrlHandler != null) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "WaitDataTimeoutTask-send data timeout error handle event");
                        Message messageObtainMessage = BluetoothManager.mCtrlHandler.obtainMessage();
                        messageObtainMessage.arg1 = 14;
                        messageObtainMessage.obj = null;
                        messageObtainMessage.sendToTarget();
                    }
                    BluetoothManager.this.mSendingLock.unlock();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class bluetoothAdapterHandler extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public bluetoothAdapterHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (BluetoothManager.this.btaObjectLock) {
                try {
                    if (message.what == 1) {
                        BluetoothManager.this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
                        BluetoothManager.this.btaObjectLock.notify();
                    }
                } catch (Throwable th2) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class bluetoothSearchHandler extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @SuppressLint({"HandlerLeak"})
        public bluetoothSearchHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (BluetoothManager.this.btSearchObjectLock) {
                try {
                    if (message.what == 1 && BluetoothManager.this.sDeviceSearchListener != null) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "complete search because stopDiscovery or timeout! isSearchComplete:" + BluetoothManager.this.isSearchComplete);
                        if (!BluetoothManager.this.isSearchComplete) {
                            BluetoothManager.this.isSearchComplete = true;
                            BluetoothManager.this.sDeviceSearchListener.discoverComplete();
                        }
                    }
                } catch (Throwable th2) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002b, B:16:0x0033, B:18:0x0040, B:19:0x0050, B:21:0x0054, B:22:0x0064, B:24:0x0068, B:25:0x0078, B:27:0x007c, B:28:0x0081, B:32:0x009b, B:31:0x0086, B:33:0x009d, B:35:0x00a1, B:37:0x00a8, B:41:0x00b0, B:43:0x00b4, B:45:0x00c3, B:47:0x00de, B:51:0x00fb, B:49:0x00e8, B:50:0x00f2, B:44:0x00ba, B:40:0x00ad, B:15:0x0030), top: B:60:0x0001, inners: #1, #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002b, B:16:0x0033, B:18:0x0040, B:19:0x0050, B:21:0x0054, B:22:0x0064, B:24:0x0068, B:25:0x0078, B:27:0x007c, B:28:0x0081, B:32:0x009b, B:31:0x0086, B:33:0x009d, B:35:0x00a1, B:37:0x00a8, B:41:0x00b0, B:43:0x00b4, B:45:0x00c3, B:47:0x00de, B:51:0x00fb, B:49:0x00e8, B:50:0x00f2, B:44:0x00ba, B:40:0x00ad, B:15:0x0030), top: B:60:0x0001, inners: #1, #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002b, B:16:0x0033, B:18:0x0040, B:19:0x0050, B:21:0x0054, B:22:0x0064, B:24:0x0068, B:25:0x0078, B:27:0x007c, B:28:0x0081, B:32:0x009b, B:31:0x0086, B:33:0x009d, B:35:0x00a1, B:37:0x00a8, B:41:0x00b0, B:43:0x00b4, B:45:0x00c3, B:47:0x00de, B:51:0x00fb, B:49:0x00e8, B:50:0x00f2, B:44:0x00ba, B:40:0x00ad, B:15:0x0030), top: B:60:0x0001, inners: #1, #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void closeResourceForReconnect() {
        ExchangeThread exchangeThread;
        HandlerThread handlerThread;
        this.mSendingLock.lock();
        if (!this.mOpenState) {
            BluetoothLog.m114698w(DEBUG_TAG, "closeResourceForReconnect--not open");
            this.mSendingLock.unlock();
            return;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "closeResourceForReconnect");
        this.userCloseDevice = true;
        try {
            Thread.sleep(20L);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        this.reconnected = false;
        this.mSendFrameBlockConditione.open();
        if (this.mWaitAckTimeoutTimer != null) {
            BluetoothLog.m114698w(DEBUG_TAG, "closeResourceForReconnect-cancel mWaitAckTimeoutTimer");
            this.mWaitAckTimeoutTimer.cancel();
            this.mWaitAckTimeoutTimer = null;
        }
        Handler handler = mCtrlHandler;
        if (handler != null) {
            handler.removeMessages(0);
            mCtrlHandler.getLooper().quit();
            mCtrlHandler = null;
            this.mCtrlThread = null;
        }
        Handler handler2 = this.mUnpackDataHandler;
        if (handler2 != null) {
            handler2.removeMessages(0);
            this.mUnpackDataHandler.getLooper().quit();
            this.mUnpackDataHandler = null;
            this.mUnpackDataThread = null;
        }
        SetupConnectionThread setupConnectionThread = this.mSetupConnectionThread;
        if (setupConnectionThread == null) {
            exchangeThread = this.mExchangeThread;
            if (exchangeThread != null) {
            }
            Thread.sleep(500L);
            handlerThread = this.broadcastThreadConnect;
            if (handlerThread == null) {
            }
            BluetoothLog.m114698w(DEBUG_TAG, "closeResource()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
            if (ConnectStateReceiverRegistered) {
            }
            resetOpenVar();
            this.needSetpin = false;
            this.mDeviceState_temp = -1;
            this.isreconnectOpen = false;
            this.msocketLock = null;
            btDeviceCmp = null;
            this.mSendingLock.unlock();
            BluetoothLog.m114698w(DEBUG_TAG, "closeResourceForReconnect end");
            return;
        }
        setupConnectionThread.cancel();
        try {
            this.mSetupConnectionThread.interrupt();
        } catch (Exception e12) {
            BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e12);
        }
        this.mSetupConnectionThread = null;
        exchangeThread = this.mExchangeThread;
        if (exchangeThread != null) {
            exchangeThread.cancel();
            this.mExchangeThread = null;
        }
        try {
            Thread.sleep(500L);
        } catch (InterruptedException e13) {
            e13.printStackTrace();
        }
        handlerThread = this.broadcastThreadConnect;
        if (handlerThread == null) {
            handlerThread.quit();
            this.broadcastThreadConnect = null;
        } else {
            BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
        }
        BluetoothLog.m114698w(DEBUG_TAG, "closeResource()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
        if (ConnectStateReceiverRegistered) {
            try {
                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                ConnectStateReceiverRegistered = false;
            } catch (IllegalArgumentException unused) {
                BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--13--");
            } catch (Exception unused2) {
                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--59--");
            }
        }
        resetOpenVar();
        this.needSetpin = false;
        this.mDeviceState_temp = -1;
        this.isreconnectOpen = false;
        this.msocketLock = null;
        btDeviceCmp = null;
        this.mSendingLock.unlock();
        BluetoothLog.m114698w(DEBUG_TAG, "closeResourceForReconnect end");
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x073a A[LOOP:5: B:124:0x05ff->B:142:0x073a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0611 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0605 A[EDGE_INSN: B:164:0x0605->B:126:0x0605 BREAK  A[LOOP:5: B:124:0x05ff->B:142:0x073a], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int downLoadSingleFile(byte[] bArr, int i11, int i12) throws InterruptedException {
        byte b11;
        byte b12;
        int i13;
        boolean z11;
        int i14;
        byte[] bArr2 = bArr;
        int i15 = i12;
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "begin,type=" + i11);
        this.mDownloadState = DownLoadState.DOWNLOAD_START;
        ?? r62 = 0;
        this.needWaitDataTimeout = false;
        this.downloadSendFramFlag = false;
        this.downloadRcvLen = 0;
        int i16 = 0;
        while (true) {
            byte[] bArr3 = this.downloadRcvData;
            if (i16 >= bArr3.length) {
                break;
            }
            bArr3[i16] = 0;
            i16++;
            bArr2 = bArr;
            i15 = i12;
            r62 = 0;
        }
        this.dataArray.clear();
        this.dataArray.add((byte) 80);
        if (i11 == 0) {
            this.dataArray.add((byte) 67);
        } else if (i11 == 1) {
            this.dataArray.add((byte) 85);
        } else if (i11 == 2) {
            this.dataArray.add((byte) 80);
        } else if (i11 == 4) {
            this.dataArray.add((byte) 68);
        } else if (i11 == 5) {
            this.dataArray.add(Byte.valueOf(InterfaceC3877j.a.f7836i0));
        } else if (i11 == 6) {
            this.dataArray.add(Byte.valueOf(InterfaceC3877j.a.f7838j0));
        } else if (i11 == 7) {
            this.dataArray.add(Byte.valueOf(ASN1.TAG_ApplIdentifier));
        } else if (i11 == 8) {
            this.dataArray.add(Byte.valueOf(ASN1.TAG_ApplPath));
        } else if (i11 == 9) {
            this.dataArray.add((byte) 73);
        } else {
            if (i11 != 50 && i11 != 51) {
                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "no surport type");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.78
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (BluetoothManager.this.dlCallback != null) {
                            BluetoothManager.this.dlCallback.onDownloadError(-1);
                        }
                    }
                }.start();
                return -1;
            }
            this.dataArray.add((byte) 78);
        }
        this.needWaitDataTimeout = true;
        if (downloadSendData(this.dataArray, 5000L) < 0) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed");
            this.dataArray.clear();
            this.downloadFlag = r62;
            this.downloadSendFramFlag = r62;
            this.downloadRcvLen = r62;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.79
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return -1;
        }
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
        this.mDownLoadCondition.block(10000L);
        this.mDownLoadCondition.close();
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
        if (this.mDownloadState != DownLoadState.DOWNLOAD_RECEIVE) {
            int i17 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
            if (i17 == 5) {
                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT");
                this.dataArray.clear();
                this.downloadFlag = r62;
                this.downloadSendFramFlag = r62;
                this.downloadRcvLen = r62;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.80
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (BluetoothManager.this.dlCallback != null) {
                            BluetoothManager.this.dlCallback.onDownloadError(-3);
                        }
                    }
                }.start();
                return -1;
            }
            if (i17 != 6) {
                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR");
                this.dataArray.clear();
                this.downloadFlag = r62;
                this.downloadSendFramFlag = r62;
                this.downloadRcvLen = r62;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.82
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (BluetoothManager.this.dlCallback != null) {
                            BluetoothManager.this.dlCallback.onDownloadError(-3);
                        }
                    }
                }.start();
                return -1;
            }
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR");
            this.dataArray.clear();
            this.downloadFlag = r62;
            this.downloadSendFramFlag = r62;
            this.downloadRcvLen = r62;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.81
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return -1;
        }
        byte[] bArr4 = this.downloadRcvData;
        if (bArr4[r62] != 80) {
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "hand shake failed,tmprcv!=0x50");
            this.dataArray.clear();
            this.downloadFlag = r62;
            this.downloadSendFramFlag = r62;
            this.downloadRcvLen = r62;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.83
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return -1;
        }
        byte b13 = bArr4[1];
        byte b14 = bArr4[2];
        int i18 = ((bArr4[3] * 256) & 65280) + (bArr4[4] & 255);
        if (i18 == 65535) {
            i18 = 0;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(Util.getMethodLine()));
        sb2.append("rcv_CRC16_hi = ");
        sb2.append((int) b13);
        sb2.append(",rcv_CRC16_low=");
        sb2.append((int) b14);
        String str = ",rcvFrameno=";
        sb2.append(",rcvFrameno=");
        sb2.append(i18);
        BluetoothLog.m114698w(DEBUG_TAG, sb2.toString());
        this.dataArray.clear();
        byte[] bArr5 = new byte[20];
        bArr5[0] = 6;
        short crc = new CRC16().getCrc(bArr2);
        byte b15 = (byte) (crc & 255);
        byte b16 = (byte) ((crc >> 8) & 255);
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "data_CRC16 = " + (crc & C35467d2.f133506d) + ",data_CRC16_hi=" + (b16 & 255) + ",data_CRC16_low=" + (b15 & 255));
        boolean z12 = (b16 == b13 && b15 == b14) ? false : true;
        bArr5[1] = b16;
        bArr5[2] = b15;
        int i19 = (i15 + EventType.ALL) / 4096;
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "size = " + i15 + ",totalframe=" + i19 + ",rcvFrameno=" + i18);
        bArr5[3] = (byte) ((i15 >> 24) & 255);
        bArr5[4] = (byte) ((i15 >> 16) & 255);
        bArr5[5] = (byte) ((i15 >> 8) & 255);
        bArr5[6] = (byte) (i15 & 255);
        int i21 = 0;
        while (i21 < 7) {
            this.dataArray.add(Byte.valueOf(bArr5[i21]));
            i21++;
            i19 = i19;
        }
        this.needWaitDataTimeout = true;
        if (downloadSendData(this.dataArray, 5000L) < 0) {
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.84
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return -1;
        }
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
        String str2 = "DOWNLOAD_ERROR";
        this.mDownLoadCondition.block(10000L);
        this.mDownLoadCondition.close();
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
        if (this.mDownloadState != DownLoadState.DOWNLOAD_RECEIVE) {
            int i22 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
            if (i22 == 5) {
                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.85
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (BluetoothManager.this.dlCallback != null) {
                            BluetoothManager.this.dlCallback.onDownloadError(-3);
                        }
                    }
                }.start();
                return -1;
            }
            if (i22 != 6) {
                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.87
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (BluetoothManager.this.dlCallback != null) {
                            BluetoothManager.this.dlCallback.onDownloadError(-3);
                        }
                    }
                }.start();
                return -1;
            }
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str2);
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.86
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return -1;
        }
        String str3 = "DOWNLOAD_TIMEOUT";
        if (this.downloadRcvData[0] != 6) {
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "hand shake failed,tmprcv!=0x06");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.88
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return -1;
        }
        try {
            Thread.sleep(100L);
            int i23 = this.BULK_SIZE;
            byte[] bArr6 = new byte[i23];
            byte[] bArr7 = new byte[i23 + 4];
            int i24 = i12;
            int i25 = 0;
            int i26 = 0;
            while (i25 < i19) {
                boolean z13 = z12;
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "totalFrame=" + i19 + str + i18 + ",i=" + i25);
                int i27 = i24;
                String str4 = str;
                int i28 = i27;
                String str5 = str3;
                i26 = i26;
                int i29 = 0;
                while (i29 < 4096) {
                    this.downloadSendFramFlag = true;
                    int i31 = this.BULK_SIZE;
                    if (i28 <= i31) {
                        i31 = i28;
                    }
                    int i32 = i19;
                    String str6 = str2;
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "h=0,sendLen=" + i26 + ",sendLeft=" + i28);
                    int i33 = 0;
                    while (i33 < i31) {
                        int i34 = i33;
                        bArr6[i34] = bArr[i34 + i26];
                        i33 = i34 + 1;
                    }
                    i26 += i33;
                    i28 = i12 - i26;
                    if ((z13 || i25 >= i18) && i33 > 0) {
                        bArr7[0] = (byte) (i25 / 256);
                        bArr7[1] = (byte) (i25 % 256);
                        int i35 = this.BULK_SIZE;
                        if (i29 == 4096 - i35 || i33 < i35) {
                            b11 = 1;
                        } else {
                            b11 = 1;
                            if (i28 >= 1) {
                                b12 = 0;
                                bArr7[2] = 0;
                            }
                            bArr7[3] = b12;
                            System.arraycopy(bArr6, b12, bArr7, 4, i33);
                            this.dataArray.clear();
                            i13 = 0;
                            z11 = b12;
                            while (true) {
                                i14 = i33;
                                if (i13 < i14 + 4) {
                                    break;
                                }
                                this.dataArray.add(Byte.valueOf(bArr7[i13]));
                                i13++;
                                i33 = i14;
                                z11 = 0;
                            }
                            this.needWaitDataTimeout = z11;
                            if (downloadSendData(this.dataArray, 1000L) >= 0) {
                                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed");
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.90
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-100);
                                        }
                                    }
                                }.start();
                                return -1;
                            }
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                            this.mDownLoadCondition.block(10000L);
                            this.mDownLoadCondition.close();
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
                            if (this.mDownloadState != DownLoadState.DOWNLOAD_SEND_OK) {
                                int i36 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
                                if (i36 == 5) {
                                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str5);
                                    this.dataArray.clear();
                                    this.downloadFlag = false;
                                    this.downloadSendFramFlag = false;
                                    this.downloadRcvLen = 0;
                                    this.needWaitDataTimeout = true;
                                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                    return -1;
                                }
                                if (i36 != 6) {
                                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR");
                                    this.dataArray.clear();
                                    this.downloadFlag = false;
                                    this.downloadSendFramFlag = false;
                                    this.downloadRcvLen = 0;
                                    this.needWaitDataTimeout = true;
                                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                    return -1;
                                }
                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str6);
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                return -1;
                            }
                        }
                        b12 = 0;
                        bArr7[2] = b11;
                        bArr7[3] = b12;
                        System.arraycopy(bArr6, b12, bArr7, 4, i33);
                        this.dataArray.clear();
                        i13 = 0;
                        z11 = b12;
                        while (true) {
                            i14 = i33;
                            if (i13 < i14 + 4) {
                            }
                            this.dataArray.add(Byte.valueOf(bArr7[i13]));
                            i13++;
                            i33 = i14;
                            z11 = 0;
                        }
                        this.needWaitDataTimeout = z11;
                        if (downloadSendData(this.dataArray, 1000L) >= 0) {
                        }
                    }
                    i29 += this.BULK_SIZE;
                    i19 = i32;
                    str2 = str6;
                }
                if (z13 || i25 >= i18) {
                    if (this.isUnsFileDownload) {
                        this.tempValue1 = i25;
                        this.tempValue2 = this.currentDownloadFrame;
                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.91
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (BluetoothManager.this.dlCallback != null) {
                                    int i37 = BluetoothManager.this.tempValue1;
                                    int i38 = BluetoothManager.this.tempValue2;
                                    BluetoothManager.this.dlCallback.onDownloadProgress(i37 + 1 + i38, BluetoothManager.this.AllFileTotalFrame);
                                }
                            }
                        }.start();
                    } else {
                        this.tempValue1 = i25;
                        this.tempValue2 = i19;
                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.92
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (BluetoothManager.this.dlCallback != null) {
                                    int i37 = BluetoothManager.this.tempValue1;
                                    BluetoothManager.this.dlCallback.onDownloadProgress(i37 + 1, BluetoothManager.this.tempValue2);
                                }
                            }
                        }.start();
                    }
                }
                i25++;
                i24 = i28;
                str = str4;
                z12 = z13;
                str3 = str5;
            }
            return i25 == i19 ? 0 : -1;
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad IOException");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.89
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-100);
                    }
                }
            }.start();
            return -1;
        }
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v57 */
    private void downLoad_Abroad(String str, DownloadCallback downloadCallback) throws InterruptedException, IOException {
        int i11;
        boolean z11;
        byte[] bArr;
        int i12;
        String str2;
        String str3;
        this.dlCallback_temp = downloadCallback;
        ?? r42 = 1;
        ?? r62 = 0;
        if (!this.mOpenState) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "Device is not open");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.24
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback_temp != null) {
                        BluetoothManager.this.dlCallback_temp.onDownloadError(-6);
                    }
                }
            }.start();
            return;
        }
        this.dlCallback = downloadCallback;
        this.downloadFlag = true;
        this.mDownloadState = DownLoadState.DOWNLOAD_START;
        this.needWaitDataTimeout = false;
        this.downloadSendFramFlag = false;
        this.downloadRcvLen = 0;
        int i13 = 0;
        while (true) {
            byte[] bArr2 = this.downloadRcvData;
            if (i13 >= bArr2.length) {
                break;
            }
            bArr2[i13] = 0;
            i13++;
        }
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "filePath=" + str);
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                int iAvailable = fileInputStream.available();
                byte[] bArr3 = new byte[iAvailable];
                try {
                    int i14 = fileInputStream.read(bArr3);
                    if (i14 != iAvailable) {
                        BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file size!=readLen,size=" + iAvailable + ",readLen=" + i14);
                        this.dataArray.clear();
                        this.downloadFlag = false;
                        this.downloadSendFramFlag = false;
                        this.downloadRcvLen = 0;
                        this.needWaitDataTimeout = true;
                        this.mDownloadState = DownLoadState.DOWNLOAD_END;
                        try {
                            fileInputStream.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.28
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (BluetoothManager.this.dlCallback != null) {
                                    BluetoothManager.this.dlCallback.onDownloadError(-5);
                                }
                            }
                        }.start();
                        return;
                    }
                    if (i14 < 16) {
                        BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "fileLen<16, no surport this file");
                        this.dataArray.clear();
                        this.downloadFlag = false;
                        this.downloadSendFramFlag = false;
                        this.downloadRcvLen = 0;
                        this.needWaitDataTimeout = true;
                        this.mDownloadState = DownLoadState.DOWNLOAD_END;
                        try {
                            fileInputStream.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.29
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (BluetoothManager.this.dlCallback != null) {
                                    BluetoothManager.this.dlCallback.onDownloadError(-1);
                                }
                            }
                        }.start();
                        return;
                    }
                    try {
                        fileInputStream.close();
                        byte[] bArr4 = new byte[16];
                        int i15 = 0;
                        while (i15 < 16) {
                            bArr4[i15] = bArr3[i15];
                            i15++;
                            iAvailable = iAvailable;
                            r42 = 1;
                            r62 = 0;
                        }
                        try {
                            str3 = new String(bArr4, new String("UTF-8"));
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "fileTypeString=" + str3);
                        } catch (UnsupportedEncodingException e13) {
                            e13.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "UnsupportedEncodingException");
                        }
                        if (!str3.contains("LANDI-UNS")) {
                            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "no surport type");
                            this.dataArray.clear();
                            this.downloadFlag = r62;
                            this.downloadSendFramFlag = r62;
                            this.downloadRcvLen = r62;
                            this.needWaitDataTimeout = r42;
                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.31
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (BluetoothManager.this.dlCallback != null) {
                                        BluetoothManager.this.dlCallback.onDownloadError(-1);
                                    }
                                }
                            }.start();
                            return;
                        }
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is UNS file");
                        String str4 = "DOWNLOAD_TIMEOUT";
                        String str5 = "DOWNLOAD_ERROR";
                        String str6 = "default--DOWNLOAD_ERROR";
                        if (this.bDownloadClear) {
                            BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "clear device buffer");
                            this.dataArray.clear();
                            this.dataArray.add((byte) 48);
                            this.dataArray.add((byte) 67);
                            boolean z12 = false;
                            this.downloadRcvLen = 0;
                            int i16 = 0;
                            while (true) {
                                byte[] bArr5 = this.downloadRcvData;
                                if (i16 >= bArr5.length) {
                                    break;
                                }
                                bArr5[i16] = 0;
                                i16++;
                                z12 = false;
                            }
                            this.downloadSendFramFlag = z12;
                            this.needWaitDataTimeout = r42;
                            if (downloadSendData(this.dataArray, 10000L) < 0) {
                                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed");
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = r42;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                this.bDownloadClear = false;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.32
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-16);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                            this.mDownLoadCondition.block(10000L);
                            this.mDownLoadCondition.close();
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
                            if (this.mDownloadState != DownLoadState.DOWNLOAD_RECEIVE) {
                                int i17 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
                                if (i17 == 5) {
                                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT");
                                    this.dataArray.clear();
                                    this.downloadFlag = false;
                                    this.downloadSendFramFlag = false;
                                    this.downloadRcvLen = 0;
                                    this.needWaitDataTimeout = r42;
                                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                    this.bDownloadClear = false;
                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.33
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() {
                                            if (BluetoothManager.this.dlCallback != null) {
                                                BluetoothManager.this.dlCallback.onDownloadError(-16);
                                            }
                                        }
                                    }.start();
                                    return;
                                }
                                if (i17 != 6) {
                                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR");
                                    this.dataArray.clear();
                                    this.downloadFlag = false;
                                    this.downloadSendFramFlag = false;
                                    this.downloadRcvLen = 0;
                                    this.needWaitDataTimeout = r42;
                                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                    this.bDownloadClear = false;
                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.35
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() {
                                            if (BluetoothManager.this.dlCallback != null) {
                                                BluetoothManager.this.dlCallback.onDownloadError(-16);
                                            }
                                        }
                                    }.start();
                                    return;
                                }
                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR");
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = r42;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                this.bDownloadClear = false;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.34
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-16);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            byte[] bArr6 = this.downloadRcvData;
                            if (bArr6[0] != 48 || bArr6[r42] != 5) {
                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "clear device buf failed");
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = r42;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                this.bDownloadClear = false;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.36
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-16);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "clear device buf successful");
                        }
                        short crc = new CRC16().getCrc(bArr3);
                        byte b11 = (byte) (crc & 255);
                        byte b12 = (byte) ((crc >> 8) & 255);
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "cac_uns_CRC16_hi=" + (b12 & 255) + ",cac_uns_CRC16_low=" + (b11 & 255) + ",cac_uns_CRC16=" + (crc & C35467d2.f133506d));
                        int i18 = (iAvailable + EventType.ALL) / 4096;
                        byte[] bArr7 = new byte[20];
                        bArr7[0] = ISO7816.INS_MANAGE_CHANNEL;
                        bArr7[1] = b12;
                        bArr7[2] = b11;
                        bArr7[3] = (byte) ((iAvailable >> 24) & 255);
                        bArr7[4] = (byte) ((iAvailable >> 16) & 255);
                        bArr7[5] = (byte) ((iAvailable >> 8) & 255);
                        bArr7[6] = (byte) (iAvailable & 255);
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "size=" + iAvailable + ",data[3]=" + (bArr7[3] & 255) + ",data[4]=" + (bArr7[4] & 255) + ",data[5]=" + (bArr7[5] & 255) + ",data[6]=" + (bArr7[6] & 255));
                        this.dataArray.clear();
                        int i19 = 0;
                        while (i19 < 7) {
                            this.dataArray.add(Byte.valueOf(bArr7[i19]));
                            i19++;
                            b11 = b11;
                            str4 = str4;
                            iAvailable = iAvailable;
                            str5 = str5;
                            i18 = i18;
                        }
                        boolean z13 = false;
                        this.downloadRcvLen = 0;
                        int i21 = 0;
                        while (true) {
                            byte[] bArr8 = this.downloadRcvData;
                            i11 = iAvailable;
                            if (i21 >= bArr8.length) {
                                break;
                            }
                            bArr8[i21] = 0;
                            i21++;
                            b11 = b11;
                            str4 = str4;
                            iAvailable = i11;
                            str5 = str5;
                            z13 = false;
                        }
                        this.downloadSendFramFlag = z13;
                        this.needWaitDataTimeout = true;
                        byte b13 = b11;
                        if (downloadSendData(this.dataArray, 10000L) < 0) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed");
                            this.dataArray.clear();
                            this.downloadFlag = false;
                            this.downloadSendFramFlag = false;
                            this.downloadRcvLen = 0;
                            this.needWaitDataTimeout = true;
                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.37
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (BluetoothManager.this.dlCallback != null) {
                                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                        this.mDownLoadCondition.block(10000L);
                        this.mDownLoadCondition.close();
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
                        if (this.mDownloadState != DownLoadState.DOWNLOAD_RECEIVE) {
                            int i22 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
                            if (i22 == 5) {
                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str4);
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.38
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-3);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            if (i22 != 6) {
                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR");
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.40
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-3);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str5);
                            this.dataArray.clear();
                            this.downloadFlag = false;
                            this.downloadSendFramFlag = false;
                            this.downloadRcvLen = 0;
                            this.needWaitDataTimeout = true;
                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.39
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (BluetoothManager.this.dlCallback != null) {
                                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        byte[] bArr9 = this.downloadRcvData;
                        if (bArr9[0] != 112) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "hand shake failed,tmprcv!=0x70");
                            this.dataArray.clear();
                            this.downloadFlag = false;
                            this.downloadSendFramFlag = false;
                            this.downloadRcvLen = 0;
                            this.needWaitDataTimeout = true;
                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.41
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (BluetoothManager.this.dlCallback != null) {
                                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        byte b14 = bArr9[1];
                        byte b15 = bArr9[2];
                        int i23 = (bArr9[4] & 255) + ((bArr9[3] * 256) & 65280);
                        if (i23 == 65535) {
                            i23 = 0;
                        }
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "rcv_CRC16_hi = " + ((int) b14) + ",rcv_CRC16_low=" + ((int) b15) + ",rcvFrameno=" + i23);
                        if (b12 == b14 && b13 == b15) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "receive crc==send crc");
                            z11 = false;
                        } else {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "receive crc!=send crc");
                            z11 = true;
                        }
                        this.dataArray.clear();
                        this.dataArray.add((byte) 6);
                        this.dataArray.add((byte) 66);
                        boolean z14 = false;
                        this.downloadRcvLen = 0;
                        int i24 = 0;
                        while (true) {
                            byte[] bArr10 = this.downloadRcvData;
                            if (i24 >= bArr10.length) {
                                break;
                            }
                            bArr10[i24] = 0;
                            i24++;
                            z11 = z11;
                            i23 = i23;
                            z14 = false;
                        }
                        this.downloadSendFramFlag = z14;
                        this.needWaitDataTimeout = true;
                        boolean z15 = z11;
                        if (downloadSendData(this.dataArray, 10000L) < 0) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed");
                            this.dataArray.clear();
                            this.downloadFlag = false;
                            this.downloadSendFramFlag = false;
                            this.downloadRcvLen = 0;
                            this.needWaitDataTimeout = true;
                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.42
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (BluetoothManager.this.dlCallback != null) {
                                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                        this.mDownLoadCondition.block(10000L);
                        this.mDownLoadCondition.close();
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
                        if (this.mDownloadState != DownLoadState.DOWNLOAD_RECEIVE) {
                            int i25 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
                            if (i25 == 5) {
                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str4);
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.43
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-3);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            if (i25 != 6) {
                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR");
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.45
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-3);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str5);
                            this.dataArray.clear();
                            this.downloadFlag = false;
                            this.downloadSendFramFlag = false;
                            this.downloadRcvLen = 0;
                            this.needWaitDataTimeout = true;
                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.44
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (BluetoothManager.this.dlCallback != null) {
                                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        byte[] bArr11 = this.downloadRcvData;
                        if (bArr11[0] != 6 || bArr11[1] != 66) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "hand shake failed,downloadRcvData[0]!=0x06||downloadRcvData[1]!=B");
                            this.dataArray.clear();
                            this.downloadFlag = false;
                            this.downloadSendFramFlag = false;
                            this.downloadRcvLen = 0;
                            this.needWaitDataTimeout = true;
                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.46
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (BluetoothManager.this.dlCallback != null) {
                                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        try {
                            Thread.sleep(100L);
                            int i26 = this.BULK_SIZE;
                            byte[] bArr12 = new byte[i26];
                            byte[] bArr13 = new byte[i26 + 4];
                            int i27 = i11;
                            int i28 = 0;
                            int i29 = 0;
                            while (i28 < i18) {
                                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "totalFrame=" + i18 + ",rcvFrameno=" + i23 + ",i=" + i28);
                                String str7 = str4;
                                i29 = i29;
                                i27 = i27;
                                int i31 = 0;
                                String str8 = str5;
                                while (i31 < 4096) {
                                    if (this.bDownloadSuspend) {
                                        if (downloadSuspend_internal() == 0) {
                                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoadSuspend ok");
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.48
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.dlCallback != null) {
                                                        BluetoothManager.this.dlCallback.onDownloadError(-14);
                                                    }
                                                }
                                            }.start();
                                        } else {
                                            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoadSuspend failed");
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.49
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.dlCallback != null) {
                                                        BluetoothManager.this.dlCallback.onDownloadError(-15);
                                                    }
                                                }
                                            }.start();
                                        }
                                        this.dataArray.clear();
                                        this.downloadFlag = false;
                                        this.downloadSendFramFlag = false;
                                        this.downloadRcvLen = 0;
                                        this.needWaitDataTimeout = true;
                                        this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                        this.bDownloadSuspend = false;
                                        return;
                                    }
                                    int i32 = this.BULK_SIZE;
                                    if (i27 <= i32) {
                                        i32 = i27;
                                    }
                                    int i33 = i18;
                                    String str9 = str6;
                                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "h=0,sendLen=" + i29 + ",sendLeft=" + i27);
                                    int i34 = 0;
                                    while (i34 < i32) {
                                        bArr12[i34] = bArr3[i34 + i29];
                                        i34++;
                                        i23 = i23;
                                        bArr13 = bArr13;
                                    }
                                    int i35 = i29 + i34;
                                    int i36 = i11 - i35;
                                    if (z15 || i28 >= i23) {
                                        bArr13[0] = (byte) (i28 / 256);
                                        bArr13[1] = (byte) (i28 % 256);
                                        int i37 = this.BULK_SIZE;
                                        if (i31 == 4096 - i37 || i34 < i37) {
                                            bArr13[2] = Byte.MIN_VALUE;
                                        } else {
                                            bArr13[2] = 0;
                                        }
                                        bArr13[3] = 0;
                                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "sendData[2]=" + ((int) bArr13[2]) + ",sendData[3]=" + ((int) bArr13[3]) + ",realsize=" + i34);
                                        System.arraycopy(bArr12, 0, bArr13, 4, i34);
                                        this.dataArray.clear();
                                        int i38 = 0;
                                        while (i38 < i34 + 4) {
                                            byte[] bArr14 = bArr13;
                                            this.dataArray.add(Byte.valueOf(bArr14[i38]));
                                            i38++;
                                            i23 = i23;
                                            bArr13 = bArr14;
                                        }
                                        this.downloadSendFramFlag = true;
                                        this.needWaitDataTimeout = false;
                                        bArr = bArr13;
                                        i12 = i23;
                                        if (downloadSendData(this.dataArray, 1000L) < 0) {
                                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed");
                                            this.dataArray.clear();
                                            this.downloadFlag = false;
                                            this.downloadSendFramFlag = false;
                                            this.downloadRcvLen = 0;
                                            this.needWaitDataTimeout = true;
                                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.50
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.dlCallback != null) {
                                                        BluetoothManager.this.dlCallback.onDownloadError(-100);
                                                    }
                                                }
                                            }.start();
                                            return;
                                        }
                                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                                        this.mDownLoadCondition.block(10000L);
                                        this.mDownLoadCondition.close();
                                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
                                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
                                        if (this.mDownloadState != DownLoadState.DOWNLOAD_SEND_OK) {
                                            int i39 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
                                            if (i39 == 5) {
                                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str7);
                                                this.dataArray.clear();
                                                this.downloadFlag = false;
                                                this.downloadSendFramFlag = false;
                                                this.downloadRcvLen = 0;
                                                this.needWaitDataTimeout = true;
                                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.51
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager.this.dlCallback != null) {
                                                            BluetoothManager.this.dlCallback.onDownloadError(-12);
                                                        }
                                                    }
                                                }.start();
                                                return;
                                            }
                                            if (i39 != 6) {
                                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str9);
                                                this.dataArray.clear();
                                                this.downloadFlag = false;
                                                this.downloadSendFramFlag = false;
                                                this.downloadRcvLen = 0;
                                                this.needWaitDataTimeout = true;
                                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.53
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager.this.dlCallback != null) {
                                                            BluetoothManager.this.dlCallback.onDownloadError(-100);
                                                        }
                                                    }
                                                }.start();
                                                return;
                                            }
                                            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str8);
                                            this.dataArray.clear();
                                            this.downloadFlag = false;
                                            this.downloadSendFramFlag = false;
                                            this.downloadRcvLen = 0;
                                            this.needWaitDataTimeout = true;
                                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.52
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.dlCallback != null) {
                                                        BluetoothManager.this.dlCallback.onDownloadError(-100);
                                                    }
                                                }
                                            }.start();
                                            return;
                                        }
                                        str2 = str7;
                                        try {
                                            Thread.sleep(30L);
                                        } catch (InterruptedException e14) {
                                            e14.printStackTrace();
                                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad IOException");
                                            this.dataArray.clear();
                                            this.downloadFlag = false;
                                            this.downloadSendFramFlag = false;
                                            this.downloadRcvLen = 0;
                                            this.needWaitDataTimeout = true;
                                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.54
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager.this.dlCallback != null) {
                                                        BluetoothManager.this.dlCallback.onDownloadError(-100);
                                                    }
                                                }
                                            }.start();
                                            return;
                                        }
                                    } else {
                                        str2 = str7;
                                        bArr = bArr13;
                                        i12 = i23;
                                    }
                                    i31 += this.BULK_SIZE;
                                    i29 = i35;
                                    i27 = i36;
                                    str7 = str2;
                                    i18 = i33;
                                    i23 = i12;
                                    str6 = str9;
                                    bArr13 = bArr;
                                }
                                if (z15 || i28 >= i23) {
                                    this.tempValue1 = i28;
                                    this.tempValue2 = i18;
                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.55
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() {
                                            if (BluetoothManager.this.dlCallback != null) {
                                                int i41 = BluetoothManager.this.tempValue1;
                                                BluetoothManager.this.dlCallback.onDownloadProgress(i41 + 1, BluetoothManager.this.tempValue2);
                                            }
                                        }
                                    }.start();
                                }
                                i28++;
                                str4 = str7;
                                str5 = str8;
                            }
                            if (i28 != i18) {
                                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "Download failed--" + i28 + " files downloaded");
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.62
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-100);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            this.dataArray.clear();
                            int i41 = 0;
                            while (true) {
                                byte[] bArr15 = this.downloadFinishData;
                                if (i41 >= bArr15.length) {
                                    break;
                                }
                                this.dataArray.add(Byte.valueOf(bArr15[i41]));
                                i41++;
                            }
                            byte b16 = 0;
                            this.downloadRcvLen = 0;
                            int i42 = 0;
                            while (true) {
                                byte[] bArr16 = this.downloadRcvData;
                                if (i42 >= bArr16.length) {
                                    break;
                                }
                                bArr16[i42] = b16;
                                i42++;
                                b16 = 0;
                            }
                            this.downloadSendFramFlag = b16;
                            this.needWaitDataTimeout = true;
                            long j11 = (long) (i11 * 0.04d);
                            long j12 = 6000 + j11;
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "size=" + i11 + ",timeout=" + j12);
                            if (downloadSendData(this.dataArray, j12) < 0) {
                                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed");
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.56
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-100);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                            this.mDownLoadCondition.block(j11 + 6005);
                            this.mDownLoadCondition.close();
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
                            if (this.mDownloadState == DownLoadState.DOWNLOAD_RECEIVE) {
                                byte[] bArr17 = this.downloadRcvData;
                                if (bArr17[0] != 96 || bArr17[1] != 5) {
                                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "download failed,downloadRcvData[0]!=0x60||downloadRcvData[1]!=0x05");
                                    this.dataArray.clear();
                                    this.downloadFlag = false;
                                    this.downloadSendFramFlag = false;
                                    this.downloadRcvLen = 0;
                                    this.needWaitDataTimeout = true;
                                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.60
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() {
                                            if (BluetoothManager.this.dlCallback != null) {
                                                BluetoothManager.this.dlCallback.onDownloadError(-100);
                                            }
                                        }
                                    }.start();
                                    return;
                                }
                                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "Download successful");
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.61
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadComplete();
                                        }
                                    }
                                }.start();
                                closeResource();
                                return;
                            }
                            int i43 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
                            if (i43 == 5) {
                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str4);
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.57
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-100);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            if (i43 != 6) {
                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str6);
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.59
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-100);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + str5);
                            this.dataArray.clear();
                            this.downloadFlag = false;
                            this.downloadSendFramFlag = false;
                            this.downloadRcvLen = 0;
                            this.needWaitDataTimeout = true;
                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.58
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (BluetoothManager.this.dlCallback != null) {
                                        BluetoothManager.this.dlCallback.onDownloadError(-100);
                                    }
                                }
                            }.start();
                        } catch (InterruptedException e15) {
                            e15.printStackTrace();
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad IOException");
                            this.dataArray.clear();
                            this.downloadFlag = false;
                            this.downloadSendFramFlag = false;
                            this.downloadRcvLen = 0;
                            this.needWaitDataTimeout = true;
                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.47
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (BluetoothManager.this.dlCallback != null) {
                                        BluetoothManager.this.dlCallback.onDownloadError(-100);
                                    }
                                }
                            }.start();
                        }
                    } catch (IOException e16) {
                        e16.printStackTrace();
                        BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "is.close() failed--IOException--11--");
                        this.dataArray.clear();
                        this.downloadFlag = false;
                        this.downloadSendFramFlag = false;
                        this.downloadRcvLen = 0;
                        this.needWaitDataTimeout = true;
                        this.mDownloadState = DownLoadState.DOWNLOAD_END;
                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.30
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (BluetoothManager.this.dlCallback != null) {
                                    BluetoothManager.this.dlCallback.onDownloadError(-5);
                                }
                            }
                        }.start();
                    }
                } catch (IOException e17) {
                    e17.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "is.read failed--IOException--");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = true;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    try {
                        fileInputStream.close();
                    } catch (IOException e18) {
                        e18.printStackTrace();
                    }
                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.27
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            if (BluetoothManager.this.dlCallback != null) {
                                BluetoothManager.this.dlCallback.onDownloadError(-5);
                            }
                        }
                    }.start();
                }
            } catch (IOException e19) {
                e19.printStackTrace();
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad IOException--1");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                try {
                    fileInputStream.close();
                } catch (IOException e21) {
                    e21.printStackTrace();
                }
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.26
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (BluetoothManager.this.dlCallback != null) {
                            BluetoothManager.this.dlCallback.onDownloadError(-5);
                        }
                    }
                }.start();
            }
        } catch (FileNotFoundException e22) {
            e22.printStackTrace();
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad FileNotFoundException--1");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.25
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-4);
                    }
                }
            }.start();
        }
    }

    private void downLoad_old(String str, DownloadCallback downloadCallback, ManufacturerType manufacturerType) throws IOException {
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + ",filePath=" + str + ",ManufacturerType=" + manufacturerType);
        this.downloadVendor = 0;
        this.dlCallback_temp = downloadCallback;
        this.dlCallback = downloadCallback;
        if (manufacturerType != null) {
            if (manufacturerType == ManufacturerType.TYPE_LANDI || manufacturerType == ManufacturerType.TYPE_NEWLAND) {
                this.BULK_SIZE = 2048;
            } else if (manufacturerType == ManufacturerType.TYPE_PAX) {
                this.BULK_SIZE = 1024;
            }
            if (manufacturerType == ManufacturerType.TYPE_NEWLAND || manufacturerType == ManufacturerType.TYPE_PAX) {
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "raw download");
                this.downloadVendor = 1;
            }
        } else if (str.endsWith("NLP") || str.endsWith("nlp")) {
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "newLand download--0");
            this.downloadVendor = 1;
        }
        byte[] bArrFile2Bytes = file2Bytes(str);
        int length = bArrFile2Bytes.length;
        if (length != 1) {
            if (length >= 16) {
                downLoad_old(bArrFile2Bytes, downloadCallback);
                return;
            }
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "fileLen<16, no surport this file");
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.65
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-1);
                    }
                }
            }.start();
            return;
        }
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad FileNotFoundException");
        byte b11 = bArrFile2Bytes[0];
        if (b11 == 1) {
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.63
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-4);
                    }
                }
            }.start();
        } else {
            if (b11 != 2) {
                return;
            }
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.64
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-5);
                    }
                }
            }.start();
        }
    }

    public static synchronized BluetoothManager getInstance(Context context) {
        try {
            BluetoothLog.m114698w(DEBUG_TAG, "getInstance(Context ctx) begin!Context=" + context);
            Log.w(DEBUG_TAG, "BluetoothManager version=" + libManagerVersion);
            BluetoothManager bluetoothManager = mBtCommManager;
            if (bluetoothManager == null) {
                BluetoothLog.m114698w(DEBUG_TAG, "mBtCommManager == null, creat a new mBtCommManager!");
                mBtCommManager = new BluetoothManager(context);
            } else if (context != bluetoothManager.getContext()) {
                BluetoothLog.m114698w(DEBUG_TAG, "context is not equal last, refresh it!");
                BluetoothLog.m114698w(DEBUG_TAG, "getInstance()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
                if (ConnectStateReceiverRegistered && bluetoothConnectStateRequest != null) {
                    BluetoothLog.m114698w(DEBUG_TAG, "unregister bluetoothConnectStateRequest Receiver");
                    try {
                        mContext.unregisterReceiver(bluetoothConnectStateRequest);
                        ConnectStateReceiverRegistered = false;
                    } catch (IllegalArgumentException unused) {
                        BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--1--");
                    } catch (Exception unused2) {
                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--1--");
                    }
                }
                mBtCommManager.setContext(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mBtCommManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02ea A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #20 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:11:0x0035, B:15:0x004f, B:17:0x006f, B:20:0x008b, B:22:0x00a1, B:24:0x00c0, B:28:0x00c8, B:29:0x00d7, B:31:0x00df, B:32:0x00e8, B:36:0x0103, B:34:0x00f0, B:35:0x00fa, B:39:0x010d, B:40:0x0117, B:44:0x0132, B:46:0x0139, B:42:0x011f, B:43:0x0129, B:53:0x0144, B:56:0x015a, B:27:0x00c5, B:59:0x0170, B:61:0x0178, B:62:0x0186, B:63:0x01b1, B:64:0x01ba, B:66:0x01d7, B:70:0x01f4, B:71:0x021c, B:72:0x0225, B:77:0x022c, B:78:0x023d, B:82:0x0258, B:80:0x0245, B:81:0x024f, B:85:0x0264, B:86:0x0275, B:90:0x0290, B:88:0x027d, B:89:0x0287, B:93:0x029c, B:94:0x02cb, B:98:0x02e6, B:100:0x02ea, B:102:0x0312, B:106:0x031a, B:105:0x0317, B:109:0x0334, B:111:0x034f, B:113:0x035e, B:117:0x037b, B:119:0x0384, B:120:0x0398, B:124:0x03b2, B:123:0x039d, B:125:0x03b4, B:115:0x0368, B:116:0x0372, B:112:0x0355, B:96:0x02d3, B:97:0x02dd, B:68:0x01e1, B:69:0x01eb, B:137:0x03d2, B:140:0x03ea, B:145:0x0404, B:12:0x0036, B:13:0x004d), top: B:156:0x0001, inners: #1, #4, #6, #16, #21, #24, #25, #24, #23, #22, #21, #20, #19, #18, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0334 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #20 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:11:0x0035, B:15:0x004f, B:17:0x006f, B:20:0x008b, B:22:0x00a1, B:24:0x00c0, B:28:0x00c8, B:29:0x00d7, B:31:0x00df, B:32:0x00e8, B:36:0x0103, B:34:0x00f0, B:35:0x00fa, B:39:0x010d, B:40:0x0117, B:44:0x0132, B:46:0x0139, B:42:0x011f, B:43:0x0129, B:53:0x0144, B:56:0x015a, B:27:0x00c5, B:59:0x0170, B:61:0x0178, B:62:0x0186, B:63:0x01b1, B:64:0x01ba, B:66:0x01d7, B:70:0x01f4, B:71:0x021c, B:72:0x0225, B:77:0x022c, B:78:0x023d, B:82:0x0258, B:80:0x0245, B:81:0x024f, B:85:0x0264, B:86:0x0275, B:90:0x0290, B:88:0x027d, B:89:0x0287, B:93:0x029c, B:94:0x02cb, B:98:0x02e6, B:100:0x02ea, B:102:0x0312, B:106:0x031a, B:105:0x0317, B:109:0x0334, B:111:0x034f, B:113:0x035e, B:117:0x037b, B:119:0x0384, B:120:0x0398, B:124:0x03b2, B:123:0x039d, B:125:0x03b4, B:115:0x0368, B:116:0x0372, B:112:0x0355, B:96:0x02d3, B:97:0x02dd, B:68:0x01e1, B:69:0x01eb, B:137:0x03d2, B:140:0x03ea, B:145:0x0404, B:12:0x0036, B:13:0x004d), top: B:156:0x0001, inners: #1, #4, #6, #16, #21, #24, #25, #24, #23, #22, #21, #20, #19, #18, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0178 A[Catch: all -> 0x0012, TryCatch #20 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:11:0x0035, B:15:0x004f, B:17:0x006f, B:20:0x008b, B:22:0x00a1, B:24:0x00c0, B:28:0x00c8, B:29:0x00d7, B:31:0x00df, B:32:0x00e8, B:36:0x0103, B:34:0x00f0, B:35:0x00fa, B:39:0x010d, B:40:0x0117, B:44:0x0132, B:46:0x0139, B:42:0x011f, B:43:0x0129, B:53:0x0144, B:56:0x015a, B:27:0x00c5, B:59:0x0170, B:61:0x0178, B:62:0x0186, B:63:0x01b1, B:64:0x01ba, B:66:0x01d7, B:70:0x01f4, B:71:0x021c, B:72:0x0225, B:77:0x022c, B:78:0x023d, B:82:0x0258, B:80:0x0245, B:81:0x024f, B:85:0x0264, B:86:0x0275, B:90:0x0290, B:88:0x027d, B:89:0x0287, B:93:0x029c, B:94:0x02cb, B:98:0x02e6, B:100:0x02ea, B:102:0x0312, B:106:0x031a, B:105:0x0317, B:109:0x0334, B:111:0x034f, B:113:0x035e, B:117:0x037b, B:119:0x0384, B:120:0x0398, B:124:0x03b2, B:123:0x039d, B:125:0x03b4, B:115:0x0368, B:116:0x0372, B:112:0x0355, B:96:0x02d3, B:97:0x02dd, B:68:0x01e1, B:69:0x01eb, B:137:0x03d2, B:140:0x03ea, B:145:0x0404, B:12:0x0036, B:13:0x004d), top: B:156:0x0001, inners: #1, #4, #6, #16, #21, #24, #25, #24, #23, #22, #21, #20, #19, #18, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029c A[Catch: all -> 0x0012, TRY_ENTER, TRY_LEAVE, TryCatch #20 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:11:0x0035, B:15:0x004f, B:17:0x006f, B:20:0x008b, B:22:0x00a1, B:24:0x00c0, B:28:0x00c8, B:29:0x00d7, B:31:0x00df, B:32:0x00e8, B:36:0x0103, B:34:0x00f0, B:35:0x00fa, B:39:0x010d, B:40:0x0117, B:44:0x0132, B:46:0x0139, B:42:0x011f, B:43:0x0129, B:53:0x0144, B:56:0x015a, B:27:0x00c5, B:59:0x0170, B:61:0x0178, B:62:0x0186, B:63:0x01b1, B:64:0x01ba, B:66:0x01d7, B:70:0x01f4, B:71:0x021c, B:72:0x0225, B:77:0x022c, B:78:0x023d, B:82:0x0258, B:80:0x0245, B:81:0x024f, B:85:0x0264, B:86:0x0275, B:90:0x0290, B:88:0x027d, B:89:0x0287, B:93:0x029c, B:94:0x02cb, B:98:0x02e6, B:100:0x02ea, B:102:0x0312, B:106:0x031a, B:105:0x0317, B:109:0x0334, B:111:0x034f, B:113:0x035e, B:117:0x037b, B:119:0x0384, B:120:0x0398, B:124:0x03b2, B:123:0x039d, B:125:0x03b4, B:115:0x0368, B:116:0x0372, B:112:0x0355, B:96:0x02d3, B:97:0x02dd, B:68:0x01e1, B:69:0x01eb, B:137:0x03d2, B:140:0x03ea, B:145:0x0404, B:12:0x0036, B:13:0x004d), top: B:156:0x0001, inners: #1, #4, #6, #16, #21, #24, #25, #24, #23, #22, #21, #20, #19, #18, #17 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int openDeviceForReconnect(String str) {
        this.mSendingLock.lock();
        if (this.mOpenState) {
            this.mSendingLock.unlock();
            return 0;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "openDeviceForReconnect(String identifiers)");
        BluetoothLog.m114698w(DEBUG_TAG, "mac=" + str);
        synchronized (this.unpackObjectLock_data) {
            this.curUnpackState = FrameState.STX;
            this.rawDataList.clear();
            this.dataList.clear();
            this.commFrame = new CommFrame();
            this.calcLRC = (byte) 0;
        }
        this.mDeviceState_temp = -1;
        this.isreconnectOpen = true;
        readBlockFlag = false;
        this.msocketLock = new ReentrantLock();
        closeDevice = false;
        this.openFailedReturned = false;
        this.lrcError = false;
        this.bondState = 0;
        this.needPair_adjust = (short) -1;
        this.isOpenWithPara = false;
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            BluetoothLog.m114694e(DEBUG_TAG, "bluetooth device is not legal," + str);
            this.mSendingLock.unlock();
            return -1;
        }
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        this.mBtAdapter = bluetoothAdapter;
        BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
        btDeviceCmp = remoteDevice;
        CtrlThread ctrlThread = null;
        Object[] objArr = 0;
        if (this.mBtAdapter.isEnabled()) {
            if (this.mBtAdapter.isDiscovering()) {
            }
            HandlerThread handlerThread = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
            this.broadcastThread = handlerThread;
            handlerThread.start();
            this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(PAIRING_REQUEST);
            intentFilter.setPriority(Integer.MAX_VALUE);
            mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter, null, this.broadcastHandler);
            this.userCloseDevice = false;
            BluetoothLog.m114698w(DEBUG_TAG, "opendeviceForReconnect()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
            if (ConnectStateReceiverRegistered) {
            }
        } else {
            BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is not open,opening now!");
            HandlerThread handlerThread2 = new HandlerThread("BluetoothOPThread");
            handlerThread2.start();
            Handler handler = new Handler(handlerThread2.getLooper());
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            try {
                mContext.registerReceiver(this.sBluezStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), null, handler);
                if (!this.mBtAdapter.enable()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is opening failed !");
                    try {
                        mContext.unregisterReceiver(this.sBluezStateReceiver);
                    } catch (IllegalArgumentException unused) {
                        BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                    } catch (Exception unused2) {
                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--49--");
                    }
                    handlerThread2.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
                this.sOpenBluetoothCondition.block(10000L);
                this.sOpenBluetoothCondition.close();
                try {
                    mContext.unregisterReceiver(this.sBluezStateReceiver);
                } catch (IllegalArgumentException unused3) {
                    BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                } catch (Exception unused4) {
                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--50--");
                }
                handlerThread2.quit();
                if (!this.sOpenBluetoothSuccess) {
                    this.mSendingLock.unlock();
                    return -2;
                }
                if (this.mBtAdapter.isDiscovering()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "is discovering, cancelDisCovery");
                    this.mBtAdapter.cancelDiscovery();
                }
                HandlerThread handlerThread3 = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
                this.broadcastThread = handlerThread3;
                handlerThread3.start();
                this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction(PAIRING_REQUEST);
                intentFilter2.setPriority(Integer.MAX_VALUE);
                try {
                    mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter2, null, this.broadcastHandler);
                    this.userCloseDevice = false;
                    BluetoothLog.m114698w(DEBUG_TAG, "opendeviceForReconnect()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
                    if (ConnectStateReceiverRegistered) {
                        try {
                            mContext.unregisterReceiver(bluetoothConnectStateRequest);
                            ConnectStateReceiverRegistered = false;
                        } catch (IllegalArgumentException unused5) {
                            BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--10--");
                        } catch (Exception unused6) {
                            BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--51--");
                        }
                        HandlerThread handlerThread4 = new HandlerThread("landibluetoothmangerbroadcastthreadconnect");
                        this.broadcastThreadConnect = handlerThread4;
                        handlerThread4.start();
                        this.broadcastHandlerConnect = new Handler(this.broadcastThreadConnect.getLooper());
                        IntentFilter intentFilter3 = new IntentFilter();
                        intentFilter3.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                        intentFilter3.setPriority(Integer.MAX_VALUE);
                        try {
                            mContext.registerReceiver(bluetoothConnectStateRequest, intentFilter3, null, this.broadcastHandlerConnect);
                            ConnectStateReceiverRegistered = true;
                            this.mSetupConnectionSuccess = false;
                            SetupConnectionThread setupConnectionThread = new SetupConnectionThread(remoteDevice);
                            this.mSetupConnectionThread = setupConnectionThread;
                            setupConnectionThread.setDaemon(true);
                            this.mSetupConnectionThread.start();
                            setDeviceState(1);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            this.mSetupConnectionCondition.block(60000L);
                            this.mSetupConnectionCondition.close();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.broadcastThread.quit();
                            try {
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            } catch (IllegalArgumentException unused7) {
                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--16");
                            } catch (Exception unused8) {
                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--53--");
                            }
                            if (!this.mSetupConnectionSuccess) {
                                BluetoothLog.m114694e(DEBUG_TAG, "creat CtrlThread");
                                CtrlThread ctrlThread2 = new CtrlThread(this, ctrlThread);
                                this.mCtrlThread = ctrlThread2;
                                ctrlThread2.start();
                                BluetoothLog.m114694e(DEBUG_TAG, "creat UnpackDataThread");
                                UnpackDataThread unpackDataThread = new UnpackDataThread(this, objArr == true ? 1 : 0);
                                this.mUnpackDataThread = unpackDataThread;
                                unpackDataThread.start();
                                try {
                                    Thread.sleep(100L);
                                } catch (InterruptedException e12) {
                                    e12.printStackTrace();
                                }
                                this.mOpenState = true;
                                this.mSendingState = false;
                                this.mSetupConnectionThread = null;
                                BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth success");
                                setDeviceState(2);
                                this.mSendingLock.unlock();
                                return 0;
                            }
                            BluetoothLog.m114694e(DEBUG_TAG, "mSetupConnectionSuccess=" + this.mSetupConnectionSuccess);
                            HandlerThread handlerThread5 = this.broadcastThreadConnect;
                            if (handlerThread5 != null) {
                                handlerThread5.quit();
                                this.broadcastThreadConnect = null;
                            } else {
                                BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                            }
                            try {
                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                ConnectStateReceiverRegistered = false;
                            } catch (IllegalArgumentException unused9) {
                                BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                            } catch (Exception unused10) {
                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--54--");
                            }
                            this.openFailedReturned = true;
                            setDeviceState(0);
                            if (this.mSetupConnectionThread != null) {
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.12
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() throws InterruptedException, IOException {
                                        BluetoothManager.this.mSetupConnectionThread.cancel();
                                        BluetoothManager.this.mSetupThreadCancelCondition.open();
                                    }
                                }.start();
                                this.mSetupThreadCancelCondition.block(10000L);
                                this.mSetupThreadCancelCondition.close();
                                try {
                                    this.mSetupConnectionThread.interrupt();
                                } catch (Exception e13) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e13);
                                }
                                this.mSetupConnectionThread = null;
                            }
                            BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed");
                            this.mSendingLock.unlock();
                            return jCurrentTimeMillis2 > 59000 ? -3 : -2;
                        } catch (IllegalStateException e14) {
                            e14.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--3-6-");
                            this.broadcastThread.quit();
                            try {
                                try {
                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                } catch (Exception unused11) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--52--");
                                }
                            } catch (IllegalArgumentException unused12) {
                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-6");
                            }
                            this.broadcastThreadConnect.quit();
                            this.mSendingLock.unlock();
                            return -2;
                        } catch (Exception e15) {
                            e15.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--20--");
                            this.broadcastThread.quit();
                            try {
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            } catch (IllegalArgumentException unused13) {
                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-6");
                            } catch (Exception unused14) {
                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--52--");
                            }
                            this.broadcastThreadConnect.quit();
                            this.mSendingLock.unlock();
                            return -2;
                        }
                    }
                    this.mSetupConnectionSuccess = false;
                    SetupConnectionThread setupConnectionThread2 = new SetupConnectionThread(remoteDevice);
                    this.mSetupConnectionThread = setupConnectionThread2;
                    setupConnectionThread2.setDaemon(true);
                    this.mSetupConnectionThread.start();
                    setDeviceState(1);
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    this.mSetupConnectionCondition.block(60000L);
                    this.mSetupConnectionCondition.close();
                    long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis3;
                    this.broadcastThread.quit();
                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                    if (!this.mSetupConnectionSuccess) {
                    }
                } catch (IllegalStateException e16) {
                    e16.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--2-6-");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                } catch (Exception e17) {
                    e17.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--19--");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
            } catch (IllegalStateException e18) {
                e18.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--1-6-");
                handlerThread2.quit();
                this.mSendingLock.unlock();
                return -2;
            } catch (Exception e19) {
                e19.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--18--");
                handlerThread2.quit();
                this.mSendingLock.unlock();
                return -2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d9 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00df A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0129 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0157 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void closeDevice() {
        ExchangeThread exchangeThread;
        HandlerThread handlerThread;
        this.mSendingLock.lock();
        if (!this.mOpenState) {
            BluetoothLog.m114698w(DEBUG_TAG, "closeDevice--not open");
            this.mSendingLock.unlock();
            return;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "closing device");
        closeDevice = true;
        this.userCloseDevice = true;
        try {
            Thread.sleep(20L);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        this.reconnected = false;
        this.mSendFrameBlockConditione.open();
        Timer timer = this.mWaitDataTimeoutTimer;
        if (timer != null) {
            timer.cancel();
            this.mWaitDataTimeoutTimer = null;
        }
        Timer timer2 = this.mWaitAckTimeoutTimer;
        if (timer2 != null) {
            timer2.cancel();
            this.mWaitAckTimeoutTimer = null;
        }
        Handler handler = mCtrlHandler;
        if (handler != null) {
            handler.removeMessages(0);
            mCtrlHandler.getLooper().quit();
            mCtrlHandler = null;
            this.mCtrlThread = null;
        }
        Handler handler2 = this.mUnpackDataHandler;
        if (handler2 != null) {
            handler2.removeMessages(0);
            this.mUnpackDataHandler.getLooper().quit();
            this.mUnpackDataHandler = null;
            this.mUnpackDataThread = null;
        }
        SetupConnectionThread setupConnectionThread = this.mSetupConnectionThread;
        if (setupConnectionThread != null) {
            setupConnectionThread.cancel();
            try {
                this.mSetupConnectionThread.interrupt();
            } catch (Exception e12) {
                BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e12);
            }
            this.mSetupConnectionThread = null;
            exchangeThread = this.mExchangeThread;
            if (exchangeThread != null) {
                exchangeThread.cancel();
                this.mExchangeThread = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            BluetoothLog.m114698w(DEBUG_TAG, "close--wait ACL disconnect broadcast");
            if (bNoWaitAclDisconnectBroadcast) {
                mCloseDeviceCondition.block(3000L);
            } else {
                mCloseDeviceCondition.block(500L);
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e13) {
                e13.printStackTrace();
            }
            mCloseDeviceCondition.close();
            handlerThread = this.broadcastThreadConnect;
            if (handlerThread == null) {
                handlerThread.quit();
                this.broadcastThreadConnect = null;
            } else {
                BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
            }
            BluetoothLog.m114698w(DEBUG_TAG, "closeResource()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
            if (ConnectStateReceiverRegistered) {
                this.needSetpin = false;
                resetOpenVar();
                if (this.downloadFlag) {
                }
                this.commMode = -1;
                this.isExchanging = false;
                this.mDeviceState_temp = -1;
                this.isreconnectOpen = false;
                btDeviceCmp = null;
                if (this.mScanTimeoutTimer != null) {
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder("tempTime2=");
                sb2.append(jCurrentTimeMillis2);
                sb2.append(",tempTime1=");
                sb2.append(jCurrentTimeMillis);
                sb2.append(",tempTime2-tempTime1=");
                long j11 = jCurrentTimeMillis2 - jCurrentTimeMillis;
                sb2.append(j11);
                BluetoothLog.m114698w(DEBUG_TAG, sb2.toString());
                if (!bNoWaitAclDisconnectBroadcast) {
                    Thread.sleep(1000L);
                }
                bNoWaitAclDisconnectBroadcast = false;
                this.msocketLock = null;
                this.mSendingLock.unlock();
                BluetoothLog.m114698w(DEBUG_TAG, "closing device end");
                return;
            }
            try {
                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                ConnectStateReceiverRegistered = false;
            } catch (IllegalArgumentException unused) {
                BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--13--");
            } catch (Exception unused2) {
                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--55--");
            }
            this.needSetpin = false;
            resetOpenVar();
            if (this.downloadFlag) {
                BluetoothLog.m114694e(DEBUG_TAG, "closeDevice:downloadFlag=true,reset it");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                this.mDownLoadCondition.open();
            }
            this.commMode = -1;
            this.isExchanging = false;
            this.mDeviceState_temp = -1;
            this.isreconnectOpen = false;
            btDeviceCmp = null;
            if (this.mScanTimeoutTimer != null) {
                BluetoothLog.m114698w(DEBUG_TAG, "cancel mScanTimeoutTimer--7");
                this.mScanTimeoutTimer.cancel();
                this.mScanTimeoutTimer = null;
            }
            long jCurrentTimeMillis22 = System.currentTimeMillis();
            StringBuilder sb22 = new StringBuilder("tempTime2=");
            sb22.append(jCurrentTimeMillis22);
            sb22.append(",tempTime1=");
            sb22.append(jCurrentTimeMillis);
            sb22.append(",tempTime2-tempTime1=");
            long j112 = jCurrentTimeMillis22 - jCurrentTimeMillis;
            sb22.append(j112);
            BluetoothLog.m114698w(DEBUG_TAG, sb22.toString());
            if (!bNoWaitAclDisconnectBroadcast && j112 < C23470c.f86893b) {
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e14) {
                    e14.printStackTrace();
                }
            }
            bNoWaitAclDisconnectBroadcast = false;
            this.msocketLock = null;
            this.mSendingLock.unlock();
            BluetoothLog.m114698w(DEBUG_TAG, "closing device end");
            return;
        }
        exchangeThread = this.mExchangeThread;
        if (exchangeThread != null) {
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        BluetoothLog.m114698w(DEBUG_TAG, "close--wait ACL disconnect broadcast");
        if (bNoWaitAclDisconnectBroadcast) {
        }
        Thread.sleep(100L);
        mCloseDeviceCondition.close();
        handlerThread = this.broadcastThreadConnect;
        if (handlerThread == null) {
        }
        BluetoothLog.m114698w(DEBUG_TAG, "closeResource()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
        if (ConnectStateReceiverRegistered) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d9 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00df A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0129 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0157 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:19:0x0047, B:21:0x004b, B:22:0x0050, B:24:0x0054, B:25:0x0064, B:27:0x0068, B:28:0x0078, B:30:0x007c, B:31:0x0081, B:35:0x009b, B:34:0x0086, B:36:0x009d, B:38:0x00a1, B:39:0x00a6, B:41:0x00b7, B:44:0x00c8, B:48:0x00d0, B:50:0x00d9, B:52:0x00e8, B:54:0x0103, B:58:0x0120, B:60:0x0129, B:61:0x0148, B:63:0x0157, B:64:0x0167, B:69:0x019f, B:72:0x01a4, B:73:0x01a7, B:56:0x010d, B:57:0x0117, B:51:0x00df, B:47:0x00cd, B:42:0x00bf, B:15:0x0032), top: B:84:0x0001, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void closeResource() {
        ExchangeThread exchangeThread;
        HandlerThread handlerThread;
        this.mSendingLock.lock();
        if (!this.mOpenState) {
            BluetoothLog.m114698w(DEBUG_TAG, "closeResource--not open");
            this.mSendingLock.unlock();
            return;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "closing Resource");
        closeDevice = true;
        this.userCloseDevice = true;
        try {
            Thread.sleep(20L);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        this.reconnected = false;
        this.mSendFrameBlockConditione.open();
        Timer timer = this.mWaitDataTimeoutTimer;
        if (timer != null) {
            timer.cancel();
            this.mWaitDataTimeoutTimer = null;
        }
        Timer timer2 = this.mWaitAckTimeoutTimer;
        if (timer2 != null) {
            timer2.cancel();
            this.mWaitAckTimeoutTimer = null;
        }
        Handler handler = mCtrlHandler;
        if (handler != null) {
            handler.removeMessages(0);
            mCtrlHandler.getLooper().quit();
            mCtrlHandler = null;
            this.mCtrlThread = null;
        }
        Handler handler2 = this.mUnpackDataHandler;
        if (handler2 != null) {
            handler2.removeMessages(0);
            this.mUnpackDataHandler.getLooper().quit();
            this.mUnpackDataHandler = null;
            this.mUnpackDataThread = null;
        }
        SetupConnectionThread setupConnectionThread = this.mSetupConnectionThread;
        if (setupConnectionThread != null) {
            setupConnectionThread.cancel();
            try {
                this.mSetupConnectionThread.interrupt();
            } catch (Exception e12) {
                BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e12);
            }
            this.mSetupConnectionThread = null;
            exchangeThread = this.mExchangeThread;
            if (exchangeThread != null) {
                exchangeThread.cancel();
                this.mExchangeThread = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            BluetoothLog.m114698w(DEBUG_TAG, "close--wait ACL disconnect broadcast");
            if (bNoWaitAclDisconnectBroadcast) {
                mCloseDeviceCondition.block(3000L);
            } else {
                mCloseDeviceCondition.block(500L);
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e13) {
                e13.printStackTrace();
            }
            mCloseDeviceCondition.close();
            handlerThread = this.broadcastThreadConnect;
            if (handlerThread == null) {
                handlerThread.quit();
                this.broadcastThreadConnect = null;
            } else {
                BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
            }
            BluetoothLog.m114698w(DEBUG_TAG, "closeResource()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
            if (ConnectStateReceiverRegistered) {
                resetOpenVar();
                this.needSetpin = false;
                if (this.downloadFlag) {
                }
                this.commMode = -1;
                this.isExchanging = false;
                this.mDeviceState_temp = -1;
                this.isreconnectOpen = false;
                btDeviceCmp = null;
                if (this.mScanTimeoutTimer != null) {
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder("tempTime2=");
                sb2.append(jCurrentTimeMillis2);
                sb2.append(",tempTime1=");
                sb2.append(jCurrentTimeMillis);
                sb2.append(",tempTime2-tempTime1=");
                long j11 = jCurrentTimeMillis2 - jCurrentTimeMillis;
                sb2.append(j11);
                BluetoothLog.m114698w(DEBUG_TAG, sb2.toString());
                if (!bNoWaitAclDisconnectBroadcast) {
                    Thread.sleep(1000L);
                }
                bNoWaitAclDisconnectBroadcast = false;
                this.msocketLock = null;
                this.mSendingLock.unlock();
                BluetoothLog.m114698w(DEBUG_TAG, "closing Resource end");
                return;
            }
            try {
                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                ConnectStateReceiverRegistered = false;
            } catch (IllegalArgumentException unused) {
                BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--13--");
            } catch (Exception unused2) {
                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--57--");
            }
            resetOpenVar();
            this.needSetpin = false;
            if (this.downloadFlag) {
                BluetoothLog.m114694e(DEBUG_TAG, "closeDevice:downloadFlag=true,reset it");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                this.mDownLoadCondition.open();
            }
            this.commMode = -1;
            this.isExchanging = false;
            this.mDeviceState_temp = -1;
            this.isreconnectOpen = false;
            btDeviceCmp = null;
            if (this.mScanTimeoutTimer != null) {
                BluetoothLog.m114698w(DEBUG_TAG, "cancel mScanTimeoutTimer--9");
                this.mScanTimeoutTimer.cancel();
                this.mScanTimeoutTimer = null;
            }
            long jCurrentTimeMillis22 = System.currentTimeMillis();
            StringBuilder sb22 = new StringBuilder("tempTime2=");
            sb22.append(jCurrentTimeMillis22);
            sb22.append(",tempTime1=");
            sb22.append(jCurrentTimeMillis);
            sb22.append(",tempTime2-tempTime1=");
            long j112 = jCurrentTimeMillis22 - jCurrentTimeMillis;
            sb22.append(j112);
            BluetoothLog.m114698w(DEBUG_TAG, sb22.toString());
            if (!bNoWaitAclDisconnectBroadcast && j112 < C23470c.f86893b) {
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e14) {
                    e14.printStackTrace();
                }
            }
            bNoWaitAclDisconnectBroadcast = false;
            this.msocketLock = null;
            this.mSendingLock.unlock();
            BluetoothLog.m114698w(DEBUG_TAG, "closing Resource end");
            return;
        }
        exchangeThread = this.mExchangeThread;
        if (exchangeThread != null) {
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        BluetoothLog.m114698w(DEBUG_TAG, "close--wait ACL disconnect broadcast");
        if (bNoWaitAclDisconnectBroadcast) {
        }
        Thread.sleep(100L);
        mCloseDeviceCondition.close();
        handlerThread = this.broadcastThreadConnect;
        if (handlerThread == null) {
        }
        BluetoothLog.m114698w(DEBUG_TAG, "closeResource()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
        if (ConnectStateReceiverRegistered) {
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void downLoad(String str, DownloadCallback downloadCallback) throws InterruptedException, IOException {
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad(path, dlCB) begin");
        this.dlCallback_temp = downloadCallback;
        this.bDownloadSuspend = false;
        if (!this.mOpenState) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "Device is not open");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.13
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback_temp != null) {
                        BluetoothManager.this.dlCallback_temp.onDownloadError(-6);
                    }
                }
            }.start();
            return;
        }
        if (this.downloadFlag) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "is downloading state,you cann't download again");
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.14
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback_temp != null) {
                        BluetoothManager.this.dlCallback_temp.onDownloadError(-7);
                    }
                }
            }.start();
            return;
        }
        this.mDownLoadCondition = new ConditionVariable();
        this.dlCallback = downloadCallback;
        this.downloadFlag = true;
        this.mDownloadState = DownLoadState.DOWNLOAD_START;
        this.needWaitDataTimeout = false;
        this.downloadSendFramFlag = false;
        this.downloadRcvLen = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.downloadRcvData;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "filePath=" + str);
        if (!this.bAbroadVersion) {
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "bAbroadVersion=false,old protocal");
            downLoad_old(str, downloadCallback, null);
            return;
        }
        this.dataArray.clear();
        this.dataArray.add(Byte.MIN_VALUE);
        this.downloadSendFramFlag = false;
        this.needWaitDataTimeout = true;
        this.downloadRcvLen = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr2 = this.downloadRcvData;
            if (i12 >= bArr2.length) {
                break;
            }
            bArr2[i12] = 0;
            i12++;
        }
        if (downloadSendData(this.dataArray, C23470c.f86893b) < 0) {
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.15
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return;
        }
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
        this.mDownLoadCondition.block(10000L);
        this.mDownLoadCondition.close();
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
        if (this.mDownloadState != DownLoadState.DOWNLOAD_RECEIVE) {
            int i13 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
            if (i13 == 5) {
                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "old protocal");
                downLoad_old(str, downloadCallback, null);
                return;
            }
            if (i13 != 6) {
                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.17
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (BluetoothManager.this.dlCallback != null) {
                            BluetoothManager.this.dlCallback.onDownloadError(-3);
                        }
                    }
                }.start();
                return;
            }
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.16
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return;
        }
        if (this.downloadRcvLen < 2) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadRcvLen==0");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.18
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return;
        }
        byte[] bArr3 = this.downloadRcvData;
        byte b11 = bArr3[0];
        byte b12 = bArr3[1];
        if (b11 == 128 || b12 == 1) {
            downLoad_Abroad(str, downloadCallback);
            return;
        }
        BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "(tmprcv1!=0x80)&&(tmprcv2!=0x01)");
        this.dataArray.clear();
        this.downloadFlag = false;
        this.downloadSendFramFlag = false;
        this.downloadRcvLen = 0;
        this.needWaitDataTimeout = true;
        this.mDownloadState = DownLoadState.DOWNLOAD_END;
        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.19
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (BluetoothManager.this.dlCallback != null) {
                    BluetoothManager.this.dlCallback.onDownloadError(-3);
                }
            }
        }.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int exchangeData(List<Byte> list, long j11, CommunicationCallBack communicationCallBack) throws IOException {
        this.mSendingLock.lock();
        BluetoothLog.m114694e(DEBUG_TAG, "exchange timeout:" + j11);
        if (!this.mOpenState) {
            BluetoothLog.m114694e(DEBUG_TAG, "exhangeData Device is not open");
            this.mSendingLock.unlock();
            return -2;
        }
        if (this.downloadFlag) {
            BluetoothLog.m114694e(DEBUG_TAG, "exchangeData： is downloading state,you cann't do anything ");
            this.mSendingLock.unlock();
            return -3;
        }
        if (this.mSendingState) {
            BluetoothLog.m114694e(DEBUG_TAG, "exchanging data,can't enter exchanging data");
            this.mSendingLock.unlock();
            return -1;
        }
        this.isExchanging = true;
        this.mTransferTimeStart = System.currentTimeMillis();
        this.mCallback = communicationCallBack;
        BluetoothLog.m114698w(DEBUG_TAG, "Enter Sending!");
        this.mSendingState = true;
        setDeviceState(3);
        byte[] bArr = new byte[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            bArr[i11] = list.get(i11).byteValue();
        }
        this.mAckTimeout = ((list.size() / C34293a.f129747l) * 1000) + 2000;
        BluetoothLog.m114698w(DEBUG_TAG, "mAckTimeout = " + this.mAckTimeout);
        Timer timer = this.mWaitAckTimeoutTimer;
        WaitAckTimeoutTask waitAckTimeoutTask = null;
        Object[] objArr = 0;
        if (timer != null) {
            timer.cancel();
            this.mWaitAckTimeoutTimer = null;
        }
        Timer timer2 = new Timer();
        this.mWaitAckTimeoutTimer = timer2;
        timer2.schedule(new WaitAckTimeoutTask(this, waitAckTimeoutTask), this.mAckTimeout);
        long j12 = this.mAckTimeout;
        if (j11 > j12) {
            this.mDataTimeout = j11;
        } else {
            this.mDataTimeout = j12;
        }
        if (this.commMode == 0 && this.needWaitDataTimeout) {
            Timer timer3 = this.mWaitDataTimeoutTimer;
            if (timer3 != null) {
                timer3.cancel();
                this.mWaitDataTimeoutTimer = null;
            }
            Timer timer4 = new Timer();
            this.mWaitDataTimeoutTimer = timer4;
            timer4.schedule(new WaitDataTimeoutTask(this, objArr == true ? 1 : 0), this.mDataTimeout);
        }
        CommData commData = new CommData((byte) 68, list);
        this.commdata = commData;
        exchangeData(commData);
        this.mSendFrameBlockConditione.close();
        this.mSendingLock.unlock();
        BluetoothLog.m114698w(DEBUG_TAG, "mSendFrameBlockConditione block");
        this.mSendFrameBlockConditione.block();
        BluetoothLog.m114694e(DEBUG_TAG, "mSendFrameBlockConditione block and close...");
        return 0;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized ArrayList<DeviceInfo> getBondedDevices() {
        BluetoothLog.m114698w(DEBUG_TAG, "getBondedDevices() begin!");
        if (mContext == null) {
            BluetoothLog.m114698w(DEBUG_TAG, "ctx==null");
            return null;
        }
        if (!this.mBluetoothAdapter.isEnabled()) {
            BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is not open,opening now!");
            HandlerThread handlerThread = new HandlerThread("getBondedDevices-BluetoothOPThread");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            try {
                mContext.registerReceiver(this.sBluezStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), null, handler);
                if (!this.mBluetoothAdapter.enable()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is opening failed !");
                    try {
                        mContext.unregisterReceiver(this.sBluezStateReceiver);
                    } catch (IllegalArgumentException unused) {
                        BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                    } catch (Exception unused2) {
                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--3--");
                    }
                    handlerThread.quit();
                    return null;
                }
                this.sOpenBluetoothCondition.block(10000L);
                this.sOpenBluetoothCondition.close();
                handlerThread.quit();
                try {
                    try {
                        mContext.unregisterReceiver(this.sBluezStateReceiver);
                    } catch (IllegalArgumentException unused3) {
                        BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                    }
                } catch (Exception unused4) {
                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--4--");
                }
                if (!this.sOpenBluetoothSuccess) {
                    return null;
                }
            } catch (IllegalStateException e12) {
                e12.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "getBondedDevices-IllegalStateException--4-1-");
                handlerThread.quit();
                return null;
            } catch (Exception unused5) {
                BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--1--");
                handlerThread.quit();
                return null;
            }
        }
        ArrayList<DeviceInfo> arrayList = new ArrayList<>();
        Set<BluetoothDevice> bondedDevices = this.mBluetoothAdapter.getBondedDevices();
        if (bondedDevices == null) {
            BluetoothLog.m114698w(DEBUG_TAG, "system method getBondedDevices() return is null");
            return null;
        }
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            BluetoothLog.m114698w(DEBUG_TAG, "bondedDevice:name=" + bluetoothDevice.getName() + ",address=" + bluetoothDevice.getAddress());
            DeviceInfo deviceInfo = new DeviceInfo();
            deviceInfo.setName(bluetoothDevice.getName());
            deviceInfo.setIdentifier(bluetoothDevice.getAddress());
            deviceInfo.setBtPairedStatus(true);
            deviceInfo.setDevChannel(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH);
            arrayList.add(deviceInfo);
        }
        return arrayList;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void newDownload(String str, DownloadCallback downloadCallback) throws InterruptedException, IOException {
        BluetoothLog.m114698w(DEBUG_TAG, "newDownload,set bDownloadClear = true");
        this.bDownloadClear = true;
        downLoad(str, downloadCallback);
        this.bDownloadClear = false;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int openDevice(String str, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode, int i11, int i12) {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0584 A[Catch: all -> 0x0012, TryCatch #32 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0080, B:13:0x0090, B:14:0x0092, B:17:0x00ab, B:19:0x00b1, B:22:0x00cd, B:24:0x00e4, B:26:0x0103, B:30:0x010b, B:31:0x011a, B:33:0x0122, B:34:0x012b, B:38:0x0146, B:36:0x0133, B:37:0x013d, B:41:0x0150, B:42:0x015a, B:46:0x0175, B:48:0x017c, B:44:0x0162, B:45:0x016c, B:55:0x0187, B:58:0x019d, B:29:0x0108, B:61:0x01b3, B:63:0x01bb, B:64:0x01c9, B:65:0x01fa, B:66:0x0203, B:68:0x0220, B:72:0x023d, B:73:0x0265, B:74:0x026e, B:79:0x0275, B:80:0x0286, B:84:0x02a1, B:82:0x028e, B:83:0x0298, B:87:0x02ad, B:88:0x02be, B:92:0x02d9, B:90:0x02c6, B:91:0x02d0, B:95:0x02e5, B:97:0x0319, B:177:0x0548, B:178:0x0565, B:182:0x0580, B:184:0x0584, B:186:0x0588, B:189:0x059b, B:190:0x05c1, B:194:0x05c9, B:193:0x05c6, B:197:0x05e3, B:199:0x05fe, B:201:0x060d, B:205:0x062a, B:207:0x0633, B:208:0x0647, B:212:0x0661, B:211:0x064c, B:213:0x0663, B:217:0x066b, B:216:0x0668, B:203:0x0617, B:204:0x0621, B:200:0x0604, B:180:0x056d, B:181:0x0577, B:98:0x0331, B:100:0x0339, B:101:0x033b, B:103:0x0345, B:106:0x0360, B:108:0x0381, B:109:0x0390, B:112:0x03c1, B:114:0x03d4, B:116:0x03d9, B:117:0x03ea, B:118:0x03ef, B:122:0x040a, B:124:0x040e, B:126:0x041d, B:130:0x043a, B:132:0x0441, B:133:0x0446, B:137:0x0460, B:136:0x044b, B:138:0x0462, B:142:0x046a, B:141:0x0467, B:128:0x0427, B:129:0x0431, B:125:0x0414, B:120:0x03f7, B:121:0x0401, B:145:0x047a, B:147:0x048a, B:148:0x0497, B:149:0x04a5, B:153:0x04c0, B:155:0x04c4, B:157:0x04d3, B:161:0x04f0, B:163:0x04f7, B:164:0x04fc, B:168:0x0516, B:167:0x0501, B:169:0x0518, B:173:0x0520, B:172:0x051d, B:159:0x04dd, B:160:0x04e7, B:156:0x04ca, B:151:0x04ad, B:152:0x04b7, B:176:0x0530, B:70:0x022a, B:71:0x0234, B:229:0x0689, B:232:0x06a1, B:237:0x06bb, B:15:0x0093, B:16:0x00aa), top: B:259:0x0001, inners: #0, #10, #12, #15, #16, #23, #30, #31, #34, #35, #37, #38, #39, #38, #37, #36, #35, #33, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05e3 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #32 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0080, B:13:0x0090, B:14:0x0092, B:17:0x00ab, B:19:0x00b1, B:22:0x00cd, B:24:0x00e4, B:26:0x0103, B:30:0x010b, B:31:0x011a, B:33:0x0122, B:34:0x012b, B:38:0x0146, B:36:0x0133, B:37:0x013d, B:41:0x0150, B:42:0x015a, B:46:0x0175, B:48:0x017c, B:44:0x0162, B:45:0x016c, B:55:0x0187, B:58:0x019d, B:29:0x0108, B:61:0x01b3, B:63:0x01bb, B:64:0x01c9, B:65:0x01fa, B:66:0x0203, B:68:0x0220, B:72:0x023d, B:73:0x0265, B:74:0x026e, B:79:0x0275, B:80:0x0286, B:84:0x02a1, B:82:0x028e, B:83:0x0298, B:87:0x02ad, B:88:0x02be, B:92:0x02d9, B:90:0x02c6, B:91:0x02d0, B:95:0x02e5, B:97:0x0319, B:177:0x0548, B:178:0x0565, B:182:0x0580, B:184:0x0584, B:186:0x0588, B:189:0x059b, B:190:0x05c1, B:194:0x05c9, B:193:0x05c6, B:197:0x05e3, B:199:0x05fe, B:201:0x060d, B:205:0x062a, B:207:0x0633, B:208:0x0647, B:212:0x0661, B:211:0x064c, B:213:0x0663, B:217:0x066b, B:216:0x0668, B:203:0x0617, B:204:0x0621, B:200:0x0604, B:180:0x056d, B:181:0x0577, B:98:0x0331, B:100:0x0339, B:101:0x033b, B:103:0x0345, B:106:0x0360, B:108:0x0381, B:109:0x0390, B:112:0x03c1, B:114:0x03d4, B:116:0x03d9, B:117:0x03ea, B:118:0x03ef, B:122:0x040a, B:124:0x040e, B:126:0x041d, B:130:0x043a, B:132:0x0441, B:133:0x0446, B:137:0x0460, B:136:0x044b, B:138:0x0462, B:142:0x046a, B:141:0x0467, B:128:0x0427, B:129:0x0431, B:125:0x0414, B:120:0x03f7, B:121:0x0401, B:145:0x047a, B:147:0x048a, B:148:0x0497, B:149:0x04a5, B:153:0x04c0, B:155:0x04c4, B:157:0x04d3, B:161:0x04f0, B:163:0x04f7, B:164:0x04fc, B:168:0x0516, B:167:0x0501, B:169:0x0518, B:173:0x0520, B:172:0x051d, B:159:0x04dd, B:160:0x04e7, B:156:0x04ca, B:151:0x04ad, B:152:0x04b7, B:176:0x0530, B:70:0x022a, B:71:0x0234, B:229:0x0689, B:232:0x06a1, B:237:0x06bb, B:15:0x0093, B:16:0x00aa), top: B:259:0x0001, inners: #0, #10, #12, #15, #16, #23, #30, #31, #34, #35, #37, #38, #39, #38, #37, #36, #35, #33, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0680 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0683 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0220 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bb A[Catch: all -> 0x0012, TryCatch #32 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0080, B:13:0x0090, B:14:0x0092, B:17:0x00ab, B:19:0x00b1, B:22:0x00cd, B:24:0x00e4, B:26:0x0103, B:30:0x010b, B:31:0x011a, B:33:0x0122, B:34:0x012b, B:38:0x0146, B:36:0x0133, B:37:0x013d, B:41:0x0150, B:42:0x015a, B:46:0x0175, B:48:0x017c, B:44:0x0162, B:45:0x016c, B:55:0x0187, B:58:0x019d, B:29:0x0108, B:61:0x01b3, B:63:0x01bb, B:64:0x01c9, B:65:0x01fa, B:66:0x0203, B:68:0x0220, B:72:0x023d, B:73:0x0265, B:74:0x026e, B:79:0x0275, B:80:0x0286, B:84:0x02a1, B:82:0x028e, B:83:0x0298, B:87:0x02ad, B:88:0x02be, B:92:0x02d9, B:90:0x02c6, B:91:0x02d0, B:95:0x02e5, B:97:0x0319, B:177:0x0548, B:178:0x0565, B:182:0x0580, B:184:0x0584, B:186:0x0588, B:189:0x059b, B:190:0x05c1, B:194:0x05c9, B:193:0x05c6, B:197:0x05e3, B:199:0x05fe, B:201:0x060d, B:205:0x062a, B:207:0x0633, B:208:0x0647, B:212:0x0661, B:211:0x064c, B:213:0x0663, B:217:0x066b, B:216:0x0668, B:203:0x0617, B:204:0x0621, B:200:0x0604, B:180:0x056d, B:181:0x0577, B:98:0x0331, B:100:0x0339, B:101:0x033b, B:103:0x0345, B:106:0x0360, B:108:0x0381, B:109:0x0390, B:112:0x03c1, B:114:0x03d4, B:116:0x03d9, B:117:0x03ea, B:118:0x03ef, B:122:0x040a, B:124:0x040e, B:126:0x041d, B:130:0x043a, B:132:0x0441, B:133:0x0446, B:137:0x0460, B:136:0x044b, B:138:0x0462, B:142:0x046a, B:141:0x0467, B:128:0x0427, B:129:0x0431, B:125:0x0414, B:120:0x03f7, B:121:0x0401, B:145:0x047a, B:147:0x048a, B:148:0x0497, B:149:0x04a5, B:153:0x04c0, B:155:0x04c4, B:157:0x04d3, B:161:0x04f0, B:163:0x04f7, B:164:0x04fc, B:168:0x0516, B:167:0x0501, B:169:0x0518, B:173:0x0520, B:172:0x051d, B:159:0x04dd, B:160:0x04e7, B:156:0x04ca, B:151:0x04ad, B:152:0x04b7, B:176:0x0530, B:70:0x022a, B:71:0x0234, B:229:0x0689, B:232:0x06a1, B:237:0x06bb, B:15:0x0093, B:16:0x00aa), top: B:259:0x0001, inners: #0, #10, #12, #15, #16, #23, #30, #31, #34, #35, #37, #38, #39, #38, #37, #36, #35, #33, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02e5 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #32 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0080, B:13:0x0090, B:14:0x0092, B:17:0x00ab, B:19:0x00b1, B:22:0x00cd, B:24:0x00e4, B:26:0x0103, B:30:0x010b, B:31:0x011a, B:33:0x0122, B:34:0x012b, B:38:0x0146, B:36:0x0133, B:37:0x013d, B:41:0x0150, B:42:0x015a, B:46:0x0175, B:48:0x017c, B:44:0x0162, B:45:0x016c, B:55:0x0187, B:58:0x019d, B:29:0x0108, B:61:0x01b3, B:63:0x01bb, B:64:0x01c9, B:65:0x01fa, B:66:0x0203, B:68:0x0220, B:72:0x023d, B:73:0x0265, B:74:0x026e, B:79:0x0275, B:80:0x0286, B:84:0x02a1, B:82:0x028e, B:83:0x0298, B:87:0x02ad, B:88:0x02be, B:92:0x02d9, B:90:0x02c6, B:91:0x02d0, B:95:0x02e5, B:97:0x0319, B:177:0x0548, B:178:0x0565, B:182:0x0580, B:184:0x0584, B:186:0x0588, B:189:0x059b, B:190:0x05c1, B:194:0x05c9, B:193:0x05c6, B:197:0x05e3, B:199:0x05fe, B:201:0x060d, B:205:0x062a, B:207:0x0633, B:208:0x0647, B:212:0x0661, B:211:0x064c, B:213:0x0663, B:217:0x066b, B:216:0x0668, B:203:0x0617, B:204:0x0621, B:200:0x0604, B:180:0x056d, B:181:0x0577, B:98:0x0331, B:100:0x0339, B:101:0x033b, B:103:0x0345, B:106:0x0360, B:108:0x0381, B:109:0x0390, B:112:0x03c1, B:114:0x03d4, B:116:0x03d9, B:117:0x03ea, B:118:0x03ef, B:122:0x040a, B:124:0x040e, B:126:0x041d, B:130:0x043a, B:132:0x0441, B:133:0x0446, B:137:0x0460, B:136:0x044b, B:138:0x0462, B:142:0x046a, B:141:0x0467, B:128:0x0427, B:129:0x0431, B:125:0x0414, B:120:0x03f7, B:121:0x0401, B:145:0x047a, B:147:0x048a, B:148:0x0497, B:149:0x04a5, B:153:0x04c0, B:155:0x04c4, B:157:0x04d3, B:161:0x04f0, B:163:0x04f7, B:164:0x04fc, B:168:0x0516, B:167:0x0501, B:169:0x0518, B:173:0x0520, B:172:0x051d, B:159:0x04dd, B:160:0x04e7, B:156:0x04ca, B:151:0x04ad, B:152:0x04b7, B:176:0x0530, B:70:0x022a, B:71:0x0234, B:229:0x0689, B:232:0x06a1, B:237:0x06bb, B:15:0x0093, B:16:0x00aa), top: B:259:0x0001, inners: #0, #10, #12, #15, #16, #23, #30, #31, #34, #35, #37, #38, #39, #38, #37, #36, #35, #33, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0319 A[Catch: all -> 0x0012, TryCatch #32 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0080, B:13:0x0090, B:14:0x0092, B:17:0x00ab, B:19:0x00b1, B:22:0x00cd, B:24:0x00e4, B:26:0x0103, B:30:0x010b, B:31:0x011a, B:33:0x0122, B:34:0x012b, B:38:0x0146, B:36:0x0133, B:37:0x013d, B:41:0x0150, B:42:0x015a, B:46:0x0175, B:48:0x017c, B:44:0x0162, B:45:0x016c, B:55:0x0187, B:58:0x019d, B:29:0x0108, B:61:0x01b3, B:63:0x01bb, B:64:0x01c9, B:65:0x01fa, B:66:0x0203, B:68:0x0220, B:72:0x023d, B:73:0x0265, B:74:0x026e, B:79:0x0275, B:80:0x0286, B:84:0x02a1, B:82:0x028e, B:83:0x0298, B:87:0x02ad, B:88:0x02be, B:92:0x02d9, B:90:0x02c6, B:91:0x02d0, B:95:0x02e5, B:97:0x0319, B:177:0x0548, B:178:0x0565, B:182:0x0580, B:184:0x0584, B:186:0x0588, B:189:0x059b, B:190:0x05c1, B:194:0x05c9, B:193:0x05c6, B:197:0x05e3, B:199:0x05fe, B:201:0x060d, B:205:0x062a, B:207:0x0633, B:208:0x0647, B:212:0x0661, B:211:0x064c, B:213:0x0663, B:217:0x066b, B:216:0x0668, B:203:0x0617, B:204:0x0621, B:200:0x0604, B:180:0x056d, B:181:0x0577, B:98:0x0331, B:100:0x0339, B:101:0x033b, B:103:0x0345, B:106:0x0360, B:108:0x0381, B:109:0x0390, B:112:0x03c1, B:114:0x03d4, B:116:0x03d9, B:117:0x03ea, B:118:0x03ef, B:122:0x040a, B:124:0x040e, B:126:0x041d, B:130:0x043a, B:132:0x0441, B:133:0x0446, B:137:0x0460, B:136:0x044b, B:138:0x0462, B:142:0x046a, B:141:0x0467, B:128:0x0427, B:129:0x0431, B:125:0x0414, B:120:0x03f7, B:121:0x0401, B:145:0x047a, B:147:0x048a, B:148:0x0497, B:149:0x04a5, B:153:0x04c0, B:155:0x04c4, B:157:0x04d3, B:161:0x04f0, B:163:0x04f7, B:164:0x04fc, B:168:0x0516, B:167:0x0501, B:169:0x0518, B:173:0x0520, B:172:0x051d, B:159:0x04dd, B:160:0x04e7, B:156:0x04ca, B:151:0x04ad, B:152:0x04b7, B:176:0x0530, B:70:0x022a, B:71:0x0234, B:229:0x0689, B:232:0x06a1, B:237:0x06bb, B:15:0x0093, B:16:0x00aa), top: B:259:0x0001, inners: #0, #10, #12, #15, #16, #23, #30, #31, #34, #35, #37, #38, #39, #38, #37, #36, #35, #33, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0331 A[Catch: all -> 0x0012, TryCatch #32 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0080, B:13:0x0090, B:14:0x0092, B:17:0x00ab, B:19:0x00b1, B:22:0x00cd, B:24:0x00e4, B:26:0x0103, B:30:0x010b, B:31:0x011a, B:33:0x0122, B:34:0x012b, B:38:0x0146, B:36:0x0133, B:37:0x013d, B:41:0x0150, B:42:0x015a, B:46:0x0175, B:48:0x017c, B:44:0x0162, B:45:0x016c, B:55:0x0187, B:58:0x019d, B:29:0x0108, B:61:0x01b3, B:63:0x01bb, B:64:0x01c9, B:65:0x01fa, B:66:0x0203, B:68:0x0220, B:72:0x023d, B:73:0x0265, B:74:0x026e, B:79:0x0275, B:80:0x0286, B:84:0x02a1, B:82:0x028e, B:83:0x0298, B:87:0x02ad, B:88:0x02be, B:92:0x02d9, B:90:0x02c6, B:91:0x02d0, B:95:0x02e5, B:97:0x0319, B:177:0x0548, B:178:0x0565, B:182:0x0580, B:184:0x0584, B:186:0x0588, B:189:0x059b, B:190:0x05c1, B:194:0x05c9, B:193:0x05c6, B:197:0x05e3, B:199:0x05fe, B:201:0x060d, B:205:0x062a, B:207:0x0633, B:208:0x0647, B:212:0x0661, B:211:0x064c, B:213:0x0663, B:217:0x066b, B:216:0x0668, B:203:0x0617, B:204:0x0621, B:200:0x0604, B:180:0x056d, B:181:0x0577, B:98:0x0331, B:100:0x0339, B:101:0x033b, B:103:0x0345, B:106:0x0360, B:108:0x0381, B:109:0x0390, B:112:0x03c1, B:114:0x03d4, B:116:0x03d9, B:117:0x03ea, B:118:0x03ef, B:122:0x040a, B:124:0x040e, B:126:0x041d, B:130:0x043a, B:132:0x0441, B:133:0x0446, B:137:0x0460, B:136:0x044b, B:138:0x0462, B:142:0x046a, B:141:0x0467, B:128:0x0427, B:129:0x0431, B:125:0x0414, B:120:0x03f7, B:121:0x0401, B:145:0x047a, B:147:0x048a, B:148:0x0497, B:149:0x04a5, B:153:0x04c0, B:155:0x04c4, B:157:0x04d3, B:161:0x04f0, B:163:0x04f7, B:164:0x04fc, B:168:0x0516, B:167:0x0501, B:169:0x0518, B:173:0x0520, B:172:0x051d, B:159:0x04dd, B:160:0x04e7, B:156:0x04ca, B:151:0x04ad, B:152:0x04b7, B:176:0x0530, B:70:0x022a, B:71:0x0234, B:229:0x0689, B:232:0x06a1, B:237:0x06bb, B:15:0x0093, B:16:0x00aa), top: B:259:0x0001, inners: #0, #10, #12, #15, #16, #23, #30, #31, #34, #35, #37, #38, #39, #38, #37, #36, #35, #33, #32, #31, #30, #28 }] */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int openDeviceWithSetpin(String str, String str2, CommunicationCallBack communicationCallBack) {
        this.mSendingLock.lock();
        if (this.mOpenState) {
            this.mSendingLock.unlock();
            return 0;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "openDeviceWithSetpin(identifiers,pinCode,cb)");
        BluetoothLog.m114698w(DEBUG_TAG, "mac=" + str);
        BluetoothLog.m114698w(DEBUG_TAG, "commMode = MODE_DUPLEX");
        this.isSearchComplete = true;
        CommunicationManagerBase.stopSearchDevices();
        this.needSetpin = true;
        this.pinCode = str2;
        this.identifiers = str;
        this.mCallback = communicationCallBack;
        this.reconnected = false;
        this.repeatCount = 0;
        this.reconnectSendRepeatCount = 0;
        this.commMode = 1;
        this.mDeviceState_temp = -1;
        this.isreconnectOpen = false;
        this.mSetupBondCondition = new ConditionVariable();
        this.creabBondCount = 0;
        this.isBreakOpenProcess = false;
        readBlockFlag = false;
        this.pairing = false;
        this.msocketLock = new ReentrantLock();
        closeDevice = false;
        this.openFailedReturned = false;
        this.lrcError = false;
        this.lastStateIsConnected = false;
        this.bondState = 0;
        this.needPair_adjust = (short) -1;
        this.isOpenWithPara = false;
        CtrlThread ctrlThread = null;
        Object[] objArr = 0;
        if (this.mScanTimeoutTimer != null) {
            BluetoothLog.m114698w(DEBUG_TAG, "cancel mScanTimeoutTimer--4");
            this.mScanTimeoutTimer.cancel();
            this.mScanTimeoutTimer = null;
        }
        synchronized (this.unpackObjectLock_data) {
            this.curUnpackState = FrameState.STX;
            this.rawDataList.clear();
            this.dataList.clear();
            this.commFrame = new CommFrame();
            this.calcLRC = (byte) 0;
        }
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            BluetoothLog.m114694e(DEBUG_TAG, "bluetooth device is not legal," + str);
            this.mSendingLock.unlock();
            return -1;
        }
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        this.mBtAdapter = bluetoothAdapter;
        BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
        this.btDevice = remoteDevice;
        btDeviceCmp = remoteDevice;
        if (this.mBtAdapter.isEnabled()) {
            if (this.mBtAdapter.isDiscovering()) {
            }
            HandlerThread handlerThread = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
            this.broadcastThread = handlerThread;
            handlerThread.start();
            this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(PAIRING_REQUEST);
            intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter.setPriority(Integer.MAX_VALUE);
            mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter, null, this.broadcastHandler);
            this.userCloseDevice = false;
            BluetoothLog.m114698w(DEBUG_TAG, "opendeviceWithsetpin()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
            if (ConnectStateReceiverRegistered) {
            }
        } else {
            BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is not open,opening now!");
            HandlerThread handlerThread2 = new HandlerThread("BluetoothOPThread");
            handlerThread2.start();
            Handler handler = new Handler(handlerThread2.getLooper());
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            try {
                try {
                    mContext.registerReceiver(this.sBluezStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), null, handler);
                    if (!this.mBtAdapter.enable()) {
                        BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is opening failed !");
                        try {
                            mContext.unregisterReceiver(this.sBluezStateReceiver);
                        } catch (IllegalArgumentException unused) {
                            BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                        } catch (Exception unused2) {
                            BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--25--");
                        }
                        handlerThread2.quit();
                        this.mSendingLock.unlock();
                        return -2;
                    }
                    this.sOpenBluetoothCondition.block(10000L);
                    this.sOpenBluetoothCondition.close();
                    try {
                        mContext.unregisterReceiver(this.sBluezStateReceiver);
                    } catch (IllegalArgumentException unused3) {
                        BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                    } catch (Exception unused4) {
                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--26--");
                    }
                    handlerThread2.quit();
                    if (!this.sOpenBluetoothSuccess) {
                        this.mSendingLock.unlock();
                        return -2;
                    }
                    if (this.mBtAdapter.isDiscovering()) {
                        BluetoothLog.m114694e(DEBUG_TAG, "is discovering, cancelDisCovery");
                        this.mBtAdapter.cancelDiscovery();
                    }
                    HandlerThread handlerThread3 = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
                    this.broadcastThread = handlerThread3;
                    handlerThread3.start();
                    this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
                    IntentFilter intentFilter2 = new IntentFilter();
                    intentFilter2.addAction(PAIRING_REQUEST);
                    intentFilter2.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
                    intentFilter2.setPriority(Integer.MAX_VALUE);
                    try {
                        try {
                            mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter2, null, this.broadcastHandler);
                            this.userCloseDevice = false;
                            BluetoothLog.m114698w(DEBUG_TAG, "opendeviceWithsetpin()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
                            if (ConnectStateReceiverRegistered) {
                                try {
                                    mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                    ConnectStateReceiverRegistered = false;
                                } catch (IllegalArgumentException unused5) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--9--");
                                } catch (Exception unused6) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--27--");
                                }
                                HandlerThread handlerThread4 = new HandlerThread("landibluetoothmangerbroadcastthreadconnect");
                                this.broadcastThreadConnect = handlerThread4;
                                handlerThread4.start();
                                this.broadcastHandlerConnect = new Handler(this.broadcastThreadConnect.getLooper());
                                IntentFilter intentFilter3 = new IntentFilter();
                                intentFilter3.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                                intentFilter3.setPriority(Integer.MAX_VALUE);
                                try {
                                    mContext.registerReceiver(bluetoothConnectStateRequest, intentFilter3, null, this.broadcastHandlerConnect);
                                    ConnectStateReceiverRegistered = true;
                                    this.mSetupConnectionSuccess = false;
                                    this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                                    BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--cancelDiscovery");
                                    this.mBtAdapter.cancelDiscovery();
                                    BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                                    if (this.needPair != 0) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "par file indicate this phone can not pair here.");
                                        this.mSetupConnectionThread.setDaemon(true);
                                        this.mSetupConnectionThread.start();
                                        setDeviceState(1);
                                    } else if (remoteDevice.getBondState() == 10) {
                                        this.bondedLastTime = false;
                                        try {
                                            if (ClsUtils.createBond(remoteDevice.getClass(), remoteDevice)) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--wait pair");
                                                boolean zBlock = this.mSetupBondCondition.block(40000L);
                                                this.mSetupBondCondition.close();
                                                this.mSetupBondCondition = null;
                                                if (remoteDevice.getBondState() == 12) {
                                                    this.mSetupConnectionThread.setDaemon(true);
                                                    this.mSetupConnectionThread.start();
                                                    setDeviceState(1);
                                                } else {
                                                    BluetoothLog.m114693d(DEBUG_TAG, "pairing=" + this.pairing + ",block ret=" + zBlock + ",creabBondCount=" + this.creabBondCount);
                                                    boolean z11 = this.pairing;
                                                    if (!z11 && !zBlock) {
                                                        this.needPair_adjust = (short) 0;
                                                        this.mSetupConnectionThread.setDaemon(true);
                                                        this.mSetupConnectionThread.start();
                                                        setDeviceState(1);
                                                    } else {
                                                        if (z11 || this.creabBondCount < 6) {
                                                            this.broadcastThread.quit();
                                                            try {
                                                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                                            } catch (IllegalArgumentException unused7) {
                                                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--7");
                                                            } catch (Exception unused8) {
                                                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--29--");
                                                            }
                                                            HandlerThread handlerThread5 = this.broadcastThreadConnect;
                                                            if (handlerThread5 != null) {
                                                                handlerThread5.quit();
                                                                this.broadcastThreadConnect = null;
                                                            } else {
                                                                BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                                            }
                                                            try {
                                                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                                ConnectStateReceiverRegistered = false;
                                                            } catch (IllegalArgumentException unused9) {
                                                                BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                                            } catch (Exception unused10) {
                                                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--30--");
                                                            }
                                                            setDeviceState(0);
                                                            SetupConnectionThread setupConnectionThread = this.mSetupConnectionThread;
                                                            if (setupConnectionThread != null) {
                                                                setupConnectionThread.cancel();
                                                                try {
                                                                    this.mSetupConnectionThread.interrupt();
                                                                } catch (Exception e12) {
                                                                    BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e12);
                                                                }
                                                                this.mSetupConnectionThread = null;
                                                            }
                                                            try {
                                                                Thread.sleep(100L);
                                                            } catch (InterruptedException e13) {
                                                                e13.printStackTrace();
                                                            }
                                                            BluetoothLog.m114694e(DEBUG_TAG, "opendevice--pair timeout or pinCode wrong");
                                                            this.mSendingLock.unlock();
                                                            return -2;
                                                        }
                                                        this.needPair_adjust = (short) 0;
                                                        this.mSetupConnectionThread.setDaemon(true);
                                                        this.mSetupConnectionThread.start();
                                                        setDeviceState(1);
                                                    }
                                                }
                                            } else {
                                                BluetoothLog.m114694e(DEBUG_TAG, "ClsUtils.createBond fail.");
                                                this.mSetupConnectionThread.setDaemon(true);
                                                this.mSetupConnectionThread.start();
                                                setDeviceState(1);
                                            }
                                        } catch (Exception e14) {
                                            e14.printStackTrace();
                                            BluetoothLog.m114694e(DEBUG_TAG, "Exception e--ClsUtils.createBond fail.");
                                            SetupConnectionThread setupConnectionThread2 = this.mSetupConnectionThread;
                                            if (setupConnectionThread2 == null) {
                                                BluetoothLog.m114694e(DEBUG_TAG, "mSetupConnectionThread=null--3--");
                                                this.broadcastThread.quit();
                                                try {
                                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                                } catch (IllegalArgumentException unused11) {
                                                    BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--7");
                                                } catch (Exception unused12) {
                                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--29--");
                                                }
                                                HandlerThread handlerThread6 = this.broadcastThreadConnect;
                                                if (handlerThread6 != null) {
                                                    handlerThread6.quit();
                                                    this.broadcastThreadConnect = null;
                                                } else {
                                                    BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                                }
                                                try {
                                                    mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                    ConnectStateReceiverRegistered = false;
                                                } catch (IllegalArgumentException unused13) {
                                                    BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                                } catch (Exception unused14) {
                                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--30--");
                                                }
                                                setDeviceState(0);
                                                SetupConnectionThread setupConnectionThread3 = this.mSetupConnectionThread;
                                                if (setupConnectionThread3 == null) {
                                                    Thread.sleep(100L);
                                                    BluetoothLog.m114694e(DEBUG_TAG, "opendevice--mSetupConnectionThread=null,return -2");
                                                    this.mSendingLock.unlock();
                                                    return -2;
                                                }
                                                setupConnectionThread3.cancel();
                                                try {
                                                    this.mSetupConnectionThread.interrupt();
                                                } catch (Exception e15) {
                                                    BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e15);
                                                }
                                                this.mSetupConnectionThread = null;
                                                try {
                                                    Thread.sleep(100L);
                                                } catch (InterruptedException e16) {
                                                    e16.printStackTrace();
                                                }
                                                BluetoothLog.m114694e(DEBUG_TAG, "opendevice--mSetupConnectionThread=null,return -2");
                                                this.mSendingLock.unlock();
                                                return -2;
                                            }
                                            setupConnectionThread2.setDaemon(true);
                                            this.mSetupConnectionThread.start();
                                            setDeviceState(1);
                                        }
                                    } else {
                                        this.bondedLastTime = true;
                                        BluetoothLog.m114698w(DEBUG_TAG, "bonded last time, connect directly");
                                        this.mSetupConnectionThread.setDaemon(true);
                                        this.mSetupConnectionThread.start();
                                        setDeviceState(1);
                                    }
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    this.mSetupConnectionCondition.block(60000L);
                                    this.mSetupConnectionCondition.close();
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                    TestMode_notDelay = false;
                                    this.broadcastThread.quit();
                                    try {
                                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                    } catch (IllegalArgumentException unused15) {
                                        BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--9");
                                    } catch (Exception unused16) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--31--");
                                    }
                                    if (!this.mSetupConnectionSuccess) {
                                        if (this.isBreakOpenProcess) {
                                            BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed,beacuse user BreakOpenProcess--3");
                                            closeResourceInner();
                                            this.mSendingLock.unlock();
                                            return -2;
                                        }
                                        BluetoothLog.m114694e(DEBUG_TAG, "creat CtrlThread");
                                        CtrlThread ctrlThread2 = new CtrlThread(this, ctrlThread);
                                        this.mCtrlThread = ctrlThread2;
                                        ctrlThread2.start();
                                        BluetoothLog.m114694e(DEBUG_TAG, "creat UnpackDataThread");
                                        UnpackDataThread unpackDataThread = new UnpackDataThread(this, objArr == true ? 1 : 0);
                                        this.mUnpackDataThread = unpackDataThread;
                                        unpackDataThread.start();
                                        try {
                                            Thread.sleep(100L);
                                        } catch (InterruptedException e17) {
                                            e17.printStackTrace();
                                        }
                                        this.mOpenState = true;
                                        this.mSendingState = false;
                                        setDeviceState(2);
                                        this.mSetupConnectionThread = null;
                                        BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth success");
                                        this.mSendingLock.unlock();
                                        return 0;
                                    }
                                    BluetoothLog.m114694e(DEBUG_TAG, "mSetupConnectionSuccess=" + this.mSetupConnectionSuccess);
                                    HandlerThread handlerThread7 = this.broadcastThreadConnect;
                                    if (handlerThread7 != null) {
                                        handlerThread7.quit();
                                        this.broadcastThreadConnect = null;
                                    } else {
                                        BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                    }
                                    try {
                                        mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                        ConnectStateReceiverRegistered = false;
                                    } catch (IllegalArgumentException unused17) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                    } catch (Exception unused18) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--32--");
                                    }
                                    this.openFailedReturned = true;
                                    setDeviceState(0);
                                    if (this.mSetupConnectionThread != null) {
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.9
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() throws InterruptedException, IOException {
                                                BluetoothManager.this.mSetupConnectionThread.cancel();
                                                BluetoothManager.this.mSetupThreadCancelCondition.open();
                                            }
                                        }.start();
                                        this.mSetupThreadCancelCondition.block(10000L);
                                        this.mSetupThreadCancelCondition.close();
                                        try {
                                            this.mSetupConnectionThread.interrupt();
                                        } catch (Exception e18) {
                                            BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e18);
                                        }
                                        this.mSetupConnectionThread = null;
                                        try {
                                            Thread.sleep(100L);
                                        } catch (InterruptedException e19) {
                                            e19.printStackTrace();
                                        }
                                        BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed");
                                        this.mSendingLock.unlock();
                                        return jCurrentTimeMillis2 <= 59000 ? -3 : -2;
                                    }
                                    Thread.sleep(100L);
                                    BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed");
                                    this.mSendingLock.unlock();
                                    if (jCurrentTimeMillis2 <= 59000) {
                                    }
                                } catch (IllegalStateException e21) {
                                    e21.printStackTrace();
                                    BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--3-3-");
                                    this.broadcastThread.quit();
                                    try {
                                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                    } catch (IllegalArgumentException unused19) {
                                        BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-3");
                                    } catch (Exception unused20) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--28--");
                                    }
                                    this.broadcastThreadConnect.quit();
                                    this.mSendingLock.unlock();
                                    return -2;
                                } catch (Exception e22) {
                                    e22.printStackTrace();
                                    BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--11--");
                                    this.broadcastThread.quit();
                                    try {
                                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                    } catch (IllegalArgumentException unused21) {
                                        BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-3");
                                    } catch (Exception unused22) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--28--");
                                    }
                                    this.broadcastThreadConnect.quit();
                                    this.mSendingLock.unlock();
                                    return -2;
                                }
                            } else {
                                this.mSetupConnectionSuccess = false;
                                this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                                BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--cancelDiscovery");
                                this.mBtAdapter.cancelDiscovery();
                                BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                                if (this.needPair != 0) {
                                }
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                this.mSetupConnectionCondition.block(60000L);
                                this.mSetupConnectionCondition.close();
                                long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                TestMode_notDelay = false;
                                this.broadcastThread.quit();
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                if (!this.mSetupConnectionSuccess) {
                                }
                            }
                        } catch (IllegalStateException e23) {
                            e23.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--2-3-");
                            this.broadcastThread.quit();
                            this.mSendingLock.unlock();
                            return -2;
                        }
                    } catch (Exception e24) {
                        e24.printStackTrace();
                        BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--10--");
                        this.broadcastThread.quit();
                        this.mSendingLock.unlock();
                        return -2;
                    }
                } catch (IllegalStateException e25) {
                    e25.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--1-3-");
                    handlerThread2.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
            } catch (Exception e26) {
                e26.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--9--");
                handlerThread2.quit();
                this.mSendingLock.unlock();
                return -2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x023c A[Catch: all -> 0x003a, LOOP:0: B:61:0x0138->B:104:0x023c, LOOP_END, TRY_ENTER, TryCatch #9 {, blocks: (B:3:0x0001, B:7:0x0024, B:9:0x002a, B:11:0x0030, B:15:0x003d, B:17:0x0043, B:18:0x004d, B:19:0x0056, B:24:0x006b, B:26:0x0073, B:28:0x0092, B:32:0x009a, B:33:0x00a9, B:35:0x00b2, B:36:0x00bb, B:40:0x00d6, B:38:0x00c3, B:39:0x00cd, B:43:0x00db, B:44:0x00ea, B:48:0x0105, B:46:0x00f2, B:47:0x00fc, B:57:0x011b, B:54:0x010d, B:31:0x0097, B:60:0x012c, B:61:0x0138, B:63:0x013e, B:65:0x0146, B:66:0x0154, B:70:0x016f, B:72:0x019e, B:76:0x01a6, B:79:0x01c2, B:81:0x01c6, B:82:0x01d6, B:84:0x01ed, B:86:0x01fa, B:88:0x0204, B:90:0x020a, B:91:0x0214, B:75:0x01a3, B:101:0x022e, B:98:0x0223, B:68:0x015c, B:69:0x0166, B:104:0x023c, B:105:0x026a), top: B:115:0x0001, inners: #2, #6, #10, #11, #14, #16, #17, #16, #15, #14, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b A[Catch: all -> 0x003a, TRY_ENTER, TryCatch #9 {, blocks: (B:3:0x0001, B:7:0x0024, B:9:0x002a, B:11:0x0030, B:15:0x003d, B:17:0x0043, B:18:0x004d, B:19:0x0056, B:24:0x006b, B:26:0x0073, B:28:0x0092, B:32:0x009a, B:33:0x00a9, B:35:0x00b2, B:36:0x00bb, B:40:0x00d6, B:38:0x00c3, B:39:0x00cd, B:43:0x00db, B:44:0x00ea, B:48:0x0105, B:46:0x00f2, B:47:0x00fc, B:57:0x011b, B:54:0x010d, B:31:0x0097, B:60:0x012c, B:61:0x0138, B:63:0x013e, B:65:0x0146, B:66:0x0154, B:70:0x016f, B:72:0x019e, B:76:0x01a6, B:79:0x01c2, B:81:0x01c6, B:82:0x01d6, B:84:0x01ed, B:86:0x01fa, B:88:0x0204, B:90:0x020a, B:91:0x0214, B:75:0x01a3, B:101:0x022e, B:98:0x0223, B:68:0x015c, B:69:0x0166, B:104:0x023c, B:105:0x026a), top: B:115:0x0001, inners: #2, #6, #10, #11, #14, #16, #17, #16, #15, #14, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0146 A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #9 {, blocks: (B:3:0x0001, B:7:0x0024, B:9:0x002a, B:11:0x0030, B:15:0x003d, B:17:0x0043, B:18:0x004d, B:19:0x0056, B:24:0x006b, B:26:0x0073, B:28:0x0092, B:32:0x009a, B:33:0x00a9, B:35:0x00b2, B:36:0x00bb, B:40:0x00d6, B:38:0x00c3, B:39:0x00cd, B:43:0x00db, B:44:0x00ea, B:48:0x0105, B:46:0x00f2, B:47:0x00fc, B:57:0x011b, B:54:0x010d, B:31:0x0097, B:60:0x012c, B:61:0x0138, B:63:0x013e, B:65:0x0146, B:66:0x0154, B:70:0x016f, B:72:0x019e, B:76:0x01a6, B:79:0x01c2, B:81:0x01c6, B:82:0x01d6, B:84:0x01ed, B:86:0x01fa, B:88:0x0204, B:90:0x020a, B:91:0x0214, B:75:0x01a3, B:101:0x022e, B:98:0x0223, B:68:0x015c, B:69:0x0166, B:104:0x023c, B:105:0x026a), top: B:115:0x0001, inners: #2, #6, #10, #11, #14, #16, #17, #16, #15, #14, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c6 A[Catch: all -> 0x003a, TryCatch #9 {, blocks: (B:3:0x0001, B:7:0x0024, B:9:0x002a, B:11:0x0030, B:15:0x003d, B:17:0x0043, B:18:0x004d, B:19:0x0056, B:24:0x006b, B:26:0x0073, B:28:0x0092, B:32:0x009a, B:33:0x00a9, B:35:0x00b2, B:36:0x00bb, B:40:0x00d6, B:38:0x00c3, B:39:0x00cd, B:43:0x00db, B:44:0x00ea, B:48:0x0105, B:46:0x00f2, B:47:0x00fc, B:57:0x011b, B:54:0x010d, B:31:0x0097, B:60:0x012c, B:61:0x0138, B:63:0x013e, B:65:0x0146, B:66:0x0154, B:70:0x016f, B:72:0x019e, B:76:0x01a6, B:79:0x01c2, B:81:0x01c6, B:82:0x01d6, B:84:0x01ed, B:86:0x01fa, B:88:0x0204, B:90:0x020a, B:91:0x0214, B:75:0x01a3, B:101:0x022e, B:98:0x0223, B:68:0x015c, B:69:0x0166, B:104:0x023c, B:105:0x026a), top: B:115:0x0001, inners: #2, #6, #10, #11, #14, #16, #17, #16, #15, #14, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ed A[Catch: all -> 0x003a, TryCatch #9 {, blocks: (B:3:0x0001, B:7:0x0024, B:9:0x002a, B:11:0x0030, B:15:0x003d, B:17:0x0043, B:18:0x004d, B:19:0x0056, B:24:0x006b, B:26:0x0073, B:28:0x0092, B:32:0x009a, B:33:0x00a9, B:35:0x00b2, B:36:0x00bb, B:40:0x00d6, B:38:0x00c3, B:39:0x00cd, B:43:0x00db, B:44:0x00ea, B:48:0x0105, B:46:0x00f2, B:47:0x00fc, B:57:0x011b, B:54:0x010d, B:31:0x0097, B:60:0x012c, B:61:0x0138, B:63:0x013e, B:65:0x0146, B:66:0x0154, B:70:0x016f, B:72:0x019e, B:76:0x01a6, B:79:0x01c2, B:81:0x01c6, B:82:0x01d6, B:84:0x01ed, B:86:0x01fa, B:88:0x0204, B:90:0x020a, B:91:0x0214, B:75:0x01a3, B:101:0x022e, B:98:0x0223, B:68:0x015c, B:69:0x0166, B:104:0x023c, B:105:0x026a), top: B:115:0x0001, inners: #2, #6, #10, #11, #14, #16, #17, #16, #15, #14, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x021f A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int startDiscovery(CommunicationManagerBase.DeviceSearchListener deviceSearchListener, long j11, Context context) {
        BluetoothAdapter bluetoothAdapter;
        Log.d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "begin");
        if (context != null && deviceSearchListener != null) {
            BluezSearchDeviceState bluezSearchDeviceState = this.sSearchState;
            BluezSearchDeviceState bluezSearchDeviceState2 = BluezSearchDeviceState.NOTSTART;
            if (bluezSearchDeviceState != bluezSearchDeviceState2) {
                this.sSearchState = bluezSearchDeviceState2;
                Context context2 = this.sSearchDeviceContext;
                if (context2 == null) {
                    BluetoothLog.m114694e(DEBUG_TAG, "startDiscovery()-1-sSearchDeviceContext==null");
                } else {
                    try {
                        try {
                            context2.unregisterReceiver(this.sReceiver);
                        } catch (IllegalArgumentException unused) {
                            BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--2--");
                        }
                    } catch (Exception unused2) {
                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--2--");
                    }
                }
                this.sSearchDeviceContext = context;
                this.sDeviceSearchListener = deviceSearchListener;
                this.sBtDevMap = new HashMap();
                this.isSearchComplete = false;
                bluetoothAdapter = this.mBluetoothAdapter;
                if (bluetoothAdapter != null) {
                    return -1;
                }
                ScanTimeoutTask scanTimeoutTask = null;
                if (!bluetoothAdapter.isEnabled()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is not open,opening now!");
                    HandlerThread handlerThread = new HandlerThread("BluetoothOPThread");
                    handlerThread.start();
                    Handler handler = new Handler(handlerThread.getLooper());
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    try {
                        this.sSearchDeviceContext.registerReceiver(this.sBluezStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), null, handler);
                        if (!this.mBluetoothAdapter.enable()) {
                            BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is opening failed !");
                            try {
                                try {
                                    this.sSearchDeviceContext.unregisterReceiver(this.sBluezStateReceiver);
                                } catch (IllegalArgumentException unused3) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                                }
                            } catch (Exception unused4) {
                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--3--");
                            }
                            handlerThread.quit();
                            return -2;
                        }
                        this.sOpenBluetoothCondition.block(10000L);
                        this.sOpenBluetoothCondition.close();
                        handlerThread.quit();
                        try {
                            this.sSearchDeviceContext.unregisterReceiver(this.sBluezStateReceiver);
                        } catch (IllegalArgumentException unused5) {
                            BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                        } catch (Exception unused6) {
                            BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--4--");
                        }
                        if (!this.sOpenBluetoothSuccess) {
                            return -2;
                        }
                        Set<BluetoothDevice> bondedDevices = this.mBluetoothAdapter.getBondedDevices();
                        this.bondedDevices = bondedDevices;
                        for (BluetoothDevice bluetoothDevice : bondedDevices) {
                            BluetoothLog.m114698w(DEBUG_TAG, "bondedDevice:name=" + bluetoothDevice.getName() + ",address=" + bluetoothDevice.getAddress());
                        }
                        if (this.mBluetoothAdapter.isDiscovering()) {
                            BluetoothLog.m114694e(DEBUG_TAG, "startDiscovery()--is discovering, cancelDisCovery");
                            this.mBluetoothAdapter.cancelDiscovery();
                        }
                        try {
                            this.sSearchDeviceContext.unregisterReceiver(this.sReceiver);
                        } catch (IllegalArgumentException unused7) {
                            BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--3--");
                        } catch (Exception unused8) {
                            BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--5--");
                        }
                        try {
                            this.sSearchDeviceContext.registerReceiver(this.sReceiver, new IntentFilter("android.bluetooth.device.action.FOUND"));
                            this.sSearchDeviceContext.registerReceiver(this.sReceiver, new IntentFilter("android.bluetooth.adapter.action.DISCOVERY_STARTED"));
                            this.sSearchDeviceContext.registerReceiver(this.sReceiver, new IntentFilter("android.bluetooth.adapter.action.DISCOVERY_FINISHED"));
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException e12) {
                                e12.printStackTrace();
                            }
                            BluetoothLog.m114698w(DEBUG_TAG, "Scanning timeout=" + j11);
                            if (j11 < C23470c.f86893b) {
                                j11 = 2000;
                            }
                            if (this.mScanTimeoutTimer != null) {
                                BluetoothLog.m114698w(DEBUG_TAG, "cancel mScanTimeoutTimer--1");
                                this.mScanTimeoutTimer.cancel();
                                this.mScanTimeoutTimer = null;
                            }
                            Timer timer = new Timer();
                            this.mScanTimeoutTimer = timer;
                            timer.schedule(new ScanTimeoutTask(this, scanTimeoutTask), j11);
                            if (!this.mBluetoothAdapter.startDiscovery()) {
                                return 0;
                            }
                            BluetoothLog.m114694e(DEBUG_TAG, "mBluetoothAdapter.startDiscovery() failed");
                            Context context3 = this.sSearchDeviceContext;
                            if (context3 == null) {
                                BluetoothLog.m114694e(DEBUG_TAG, "startDiscovery()-2-sSearchDeviceContext==null");
                            } else {
                                try {
                                    context3.unregisterReceiver(this.sReceiver);
                                } catch (IllegalArgumentException unused9) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--4--");
                                } catch (Exception unused10) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--6--");
                                }
                            }
                            return -3;
                        } catch (IllegalStateException e13) {
                            e13.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, "startDiscovery-IllegalStateException--4-2-");
                            return -3;
                        } catch (Exception unused11) {
                            BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--2--");
                            return -3;
                        }
                    } catch (IllegalStateException e14) {
                        e14.printStackTrace();
                        BluetoothLog.m114694e(DEBUG_TAG, "startDiscovery-IllegalStateException--4-1-");
                        handlerThread.quit();
                        return -3;
                    } catch (Exception unused12) {
                        BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--1--");
                        handlerThread.quit();
                        return -3;
                    }
                }
                Set<BluetoothDevice> bondedDevices2 = this.mBluetoothAdapter.getBondedDevices();
                this.bondedDevices = bondedDevices2;
                while (r11.hasNext()) {
                }
                if (this.mBluetoothAdapter.isDiscovering()) {
                }
                this.sSearchDeviceContext.unregisterReceiver(this.sReceiver);
                this.sSearchDeviceContext.registerReceiver(this.sReceiver, new IntentFilter("android.bluetooth.device.action.FOUND"));
                this.sSearchDeviceContext.registerReceiver(this.sReceiver, new IntentFilter("android.bluetooth.adapter.action.DISCOVERY_STARTED"));
                this.sSearchDeviceContext.registerReceiver(this.sReceiver, new IntentFilter("android.bluetooth.adapter.action.DISCOVERY_FINISHED"));
                Thread.sleep(100L);
                BluetoothLog.m114698w(DEBUG_TAG, "Scanning timeout=" + j11);
                if (j11 < C23470c.f86893b) {
                }
                if (this.mScanTimeoutTimer != null) {
                }
                Timer timer2 = new Timer();
                this.mScanTimeoutTimer = timer2;
                timer2.schedule(new ScanTimeoutTask(this, scanTimeoutTask), j11);
                if (!this.mBluetoothAdapter.startDiscovery()) {
                }
            } else {
                this.sSearchDeviceContext = context;
                this.sDeviceSearchListener = deviceSearchListener;
                this.sBtDevMap = new HashMap();
                this.isSearchComplete = false;
                bluetoothAdapter = this.mBluetoothAdapter;
                if (bluetoothAdapter != null) {
                }
            }
        }
        Log.e(DEBUG_TAG, "startDiscovery--ctx==null||dsl==null");
        return -4;
    }

    public synchronized void stopDiscovery() {
        try {
            BluetoothLog.m114698w(DEBUG_TAG, "stopDiscovery()--begin--");
            BluetoothLog.m114698w(DEBUG_TAG, "sSearchState=" + this.sSearchState);
            BluezSearchDeviceState bluezSearchDeviceState = this.sSearchState;
            BluezSearchDeviceState bluezSearchDeviceState2 = BluezSearchDeviceState.NOTSTART;
            if (bluezSearchDeviceState != bluezSearchDeviceState2) {
                BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
                if (bluetoothAdapter != null && bluetoothAdapter.isDiscovering()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "stopDiscovery()--is discovering, cancelDisCovery");
                    this.mBluetoothAdapter.cancelDiscovery();
                }
                this.sSearchState = bluezSearchDeviceState2;
                Context context = this.sSearchDeviceContext;
                if (context == null) {
                    BluetoothLog.m114694e(DEBUG_TAG, "stopDiscovery()--sSearchDeviceContext==null");
                } else {
                    try {
                        context.unregisterReceiver(this.sReceiver);
                    } catch (IllegalArgumentException unused) {
                        BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--5--");
                    } catch (Exception unused2) {
                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--7--");
                    }
                }
                this.btSearchHandler.obtainMessage(1).sendToTarget();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0526 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0318, B:169:0x04ec, B:170:0x0507, B:174:0x0522, B:176:0x0526, B:178:0x052a, B:181:0x053d, B:182:0x0563, B:186:0x056b, B:185:0x0568, B:189:0x0585, B:191:0x05a0, B:193:0x05af, B:197:0x05cc, B:199:0x05d5, B:200:0x05e9, B:204:0x0603, B:203:0x05ee, B:205:0x0605, B:209:0x060d, B:208:0x060a, B:195:0x05b9, B:196:0x05c3, B:192:0x05a6, B:172:0x050f, B:173:0x0519, B:98:0x0330, B:100:0x0338, B:101:0x033a, B:103:0x0344, B:106:0x035f, B:108:0x037f, B:109:0x038e, B:110:0x0393, B:114:0x03ae, B:116:0x03b2, B:118:0x03c1, B:122:0x03de, B:124:0x03e5, B:125:0x03ea, B:129:0x0404, B:128:0x03ef, B:130:0x0406, B:134:0x040e, B:133:0x040b, B:120:0x03cb, B:121:0x03d5, B:117:0x03b8, B:112:0x039b, B:113:0x03a5, B:137:0x041e, B:139:0x042e, B:140:0x043b, B:141:0x0449, B:145:0x0464, B:147:0x0468, B:149:0x0477, B:153:0x0494, B:155:0x049b, B:156:0x04a0, B:160:0x04ba, B:159:0x04a5, B:161:0x04bc, B:165:0x04c4, B:164:0x04c1, B:151:0x0481, B:152:0x048b, B:148:0x046e, B:143:0x0451, B:144:0x045b, B:168:0x04d4, B:70:0x0224, B:71:0x022e, B:221:0x062b, B:224:0x0643, B:229:0x065d, B:15:0x008d, B:16:0x00a4), top: B:249:0x0001, inners: #3, #6, #7, #10, #13, #18, #27, #36, #37, #38, #39, #37, #36, #35, #34, #32, #31, #30, #29, #28, #27 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0585 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0318, B:169:0x04ec, B:170:0x0507, B:174:0x0522, B:176:0x0526, B:178:0x052a, B:181:0x053d, B:182:0x0563, B:186:0x056b, B:185:0x0568, B:189:0x0585, B:191:0x05a0, B:193:0x05af, B:197:0x05cc, B:199:0x05d5, B:200:0x05e9, B:204:0x0603, B:203:0x05ee, B:205:0x0605, B:209:0x060d, B:208:0x060a, B:195:0x05b9, B:196:0x05c3, B:192:0x05a6, B:172:0x050f, B:173:0x0519, B:98:0x0330, B:100:0x0338, B:101:0x033a, B:103:0x0344, B:106:0x035f, B:108:0x037f, B:109:0x038e, B:110:0x0393, B:114:0x03ae, B:116:0x03b2, B:118:0x03c1, B:122:0x03de, B:124:0x03e5, B:125:0x03ea, B:129:0x0404, B:128:0x03ef, B:130:0x0406, B:134:0x040e, B:133:0x040b, B:120:0x03cb, B:121:0x03d5, B:117:0x03b8, B:112:0x039b, B:113:0x03a5, B:137:0x041e, B:139:0x042e, B:140:0x043b, B:141:0x0449, B:145:0x0464, B:147:0x0468, B:149:0x0477, B:153:0x0494, B:155:0x049b, B:156:0x04a0, B:160:0x04ba, B:159:0x04a5, B:161:0x04bc, B:165:0x04c4, B:164:0x04c1, B:151:0x0481, B:152:0x048b, B:148:0x046e, B:143:0x0451, B:144:0x045b, B:168:0x04d4, B:70:0x0224, B:71:0x022e, B:221:0x062b, B:224:0x0643, B:229:0x065d, B:15:0x008d, B:16:0x00a4), top: B:249:0x0001, inners: #3, #6, #7, #10, #13, #18, #27, #36, #37, #38, #39, #37, #36, #35, #34, #32, #31, #30, #29, #28, #27 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0622 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0625 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x021a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b5 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0318, B:169:0x04ec, B:170:0x0507, B:174:0x0522, B:176:0x0526, B:178:0x052a, B:181:0x053d, B:182:0x0563, B:186:0x056b, B:185:0x0568, B:189:0x0585, B:191:0x05a0, B:193:0x05af, B:197:0x05cc, B:199:0x05d5, B:200:0x05e9, B:204:0x0603, B:203:0x05ee, B:205:0x0605, B:209:0x060d, B:208:0x060a, B:195:0x05b9, B:196:0x05c3, B:192:0x05a6, B:172:0x050f, B:173:0x0519, B:98:0x0330, B:100:0x0338, B:101:0x033a, B:103:0x0344, B:106:0x035f, B:108:0x037f, B:109:0x038e, B:110:0x0393, B:114:0x03ae, B:116:0x03b2, B:118:0x03c1, B:122:0x03de, B:124:0x03e5, B:125:0x03ea, B:129:0x0404, B:128:0x03ef, B:130:0x0406, B:134:0x040e, B:133:0x040b, B:120:0x03cb, B:121:0x03d5, B:117:0x03b8, B:112:0x039b, B:113:0x03a5, B:137:0x041e, B:139:0x042e, B:140:0x043b, B:141:0x0449, B:145:0x0464, B:147:0x0468, B:149:0x0477, B:153:0x0494, B:155:0x049b, B:156:0x04a0, B:160:0x04ba, B:159:0x04a5, B:161:0x04bc, B:165:0x04c4, B:164:0x04c1, B:151:0x0481, B:152:0x048b, B:148:0x046e, B:143:0x0451, B:144:0x045b, B:168:0x04d4, B:70:0x0224, B:71:0x022e, B:221:0x062b, B:224:0x0643, B:229:0x065d, B:15:0x008d, B:16:0x00a4), top: B:249:0x0001, inners: #3, #6, #7, #10, #13, #18, #27, #36, #37, #38, #39, #37, #36, #35, #34, #32, #31, #30, #29, #28, #27 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02df A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0318, B:169:0x04ec, B:170:0x0507, B:174:0x0522, B:176:0x0526, B:178:0x052a, B:181:0x053d, B:182:0x0563, B:186:0x056b, B:185:0x0568, B:189:0x0585, B:191:0x05a0, B:193:0x05af, B:197:0x05cc, B:199:0x05d5, B:200:0x05e9, B:204:0x0603, B:203:0x05ee, B:205:0x0605, B:209:0x060d, B:208:0x060a, B:195:0x05b9, B:196:0x05c3, B:192:0x05a6, B:172:0x050f, B:173:0x0519, B:98:0x0330, B:100:0x0338, B:101:0x033a, B:103:0x0344, B:106:0x035f, B:108:0x037f, B:109:0x038e, B:110:0x0393, B:114:0x03ae, B:116:0x03b2, B:118:0x03c1, B:122:0x03de, B:124:0x03e5, B:125:0x03ea, B:129:0x0404, B:128:0x03ef, B:130:0x0406, B:134:0x040e, B:133:0x040b, B:120:0x03cb, B:121:0x03d5, B:117:0x03b8, B:112:0x039b, B:113:0x03a5, B:137:0x041e, B:139:0x042e, B:140:0x043b, B:141:0x0449, B:145:0x0464, B:147:0x0468, B:149:0x0477, B:153:0x0494, B:155:0x049b, B:156:0x04a0, B:160:0x04ba, B:159:0x04a5, B:161:0x04bc, B:165:0x04c4, B:164:0x04c1, B:151:0x0481, B:152:0x048b, B:148:0x046e, B:143:0x0451, B:144:0x045b, B:168:0x04d4, B:70:0x0224, B:71:0x022e, B:221:0x062b, B:224:0x0643, B:229:0x065d, B:15:0x008d, B:16:0x00a4), top: B:249:0x0001, inners: #3, #6, #7, #10, #13, #18, #27, #36, #37, #38, #39, #37, #36, #35, #34, #32, #31, #30, #29, #28, #27 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0318 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0318, B:169:0x04ec, B:170:0x0507, B:174:0x0522, B:176:0x0526, B:178:0x052a, B:181:0x053d, B:182:0x0563, B:186:0x056b, B:185:0x0568, B:189:0x0585, B:191:0x05a0, B:193:0x05af, B:197:0x05cc, B:199:0x05d5, B:200:0x05e9, B:204:0x0603, B:203:0x05ee, B:205:0x0605, B:209:0x060d, B:208:0x060a, B:195:0x05b9, B:196:0x05c3, B:192:0x05a6, B:172:0x050f, B:173:0x0519, B:98:0x0330, B:100:0x0338, B:101:0x033a, B:103:0x0344, B:106:0x035f, B:108:0x037f, B:109:0x038e, B:110:0x0393, B:114:0x03ae, B:116:0x03b2, B:118:0x03c1, B:122:0x03de, B:124:0x03e5, B:125:0x03ea, B:129:0x0404, B:128:0x03ef, B:130:0x0406, B:134:0x040e, B:133:0x040b, B:120:0x03cb, B:121:0x03d5, B:117:0x03b8, B:112:0x039b, B:113:0x03a5, B:137:0x041e, B:139:0x042e, B:140:0x043b, B:141:0x0449, B:145:0x0464, B:147:0x0468, B:149:0x0477, B:153:0x0494, B:155:0x049b, B:156:0x04a0, B:160:0x04ba, B:159:0x04a5, B:161:0x04bc, B:165:0x04c4, B:164:0x04c1, B:151:0x0481, B:152:0x048b, B:148:0x046e, B:143:0x0451, B:144:0x045b, B:168:0x04d4, B:70:0x0224, B:71:0x022e, B:221:0x062b, B:224:0x0643, B:229:0x065d, B:15:0x008d, B:16:0x00a4), top: B:249:0x0001, inners: #3, #6, #7, #10, #13, #18, #27, #36, #37, #38, #39, #37, #36, #35, #34, #32, #31, #30, #29, #28, #27 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0330 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0318, B:169:0x04ec, B:170:0x0507, B:174:0x0522, B:176:0x0526, B:178:0x052a, B:181:0x053d, B:182:0x0563, B:186:0x056b, B:185:0x0568, B:189:0x0585, B:191:0x05a0, B:193:0x05af, B:197:0x05cc, B:199:0x05d5, B:200:0x05e9, B:204:0x0603, B:203:0x05ee, B:205:0x0605, B:209:0x060d, B:208:0x060a, B:195:0x05b9, B:196:0x05c3, B:192:0x05a6, B:172:0x050f, B:173:0x0519, B:98:0x0330, B:100:0x0338, B:101:0x033a, B:103:0x0344, B:106:0x035f, B:108:0x037f, B:109:0x038e, B:110:0x0393, B:114:0x03ae, B:116:0x03b2, B:118:0x03c1, B:122:0x03de, B:124:0x03e5, B:125:0x03ea, B:129:0x0404, B:128:0x03ef, B:130:0x0406, B:134:0x040e, B:133:0x040b, B:120:0x03cb, B:121:0x03d5, B:117:0x03b8, B:112:0x039b, B:113:0x03a5, B:137:0x041e, B:139:0x042e, B:140:0x043b, B:141:0x0449, B:145:0x0464, B:147:0x0468, B:149:0x0477, B:153:0x0494, B:155:0x049b, B:156:0x04a0, B:160:0x04ba, B:159:0x04a5, B:161:0x04bc, B:165:0x04c4, B:164:0x04c1, B:151:0x0481, B:152:0x048b, B:148:0x046e, B:143:0x0451, B:144:0x045b, B:168:0x04d4, B:70:0x0224, B:71:0x022e, B:221:0x062b, B:224:0x0643, B:229:0x065d, B:15:0x008d, B:16:0x00a4), top: B:249:0x0001, inners: #3, #6, #7, #10, #13, #18, #27, #36, #37, #38, #39, #37, #36, #35, #34, #32, #31, #30, #29, #28, #27 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int tryOpenDevice(String str, BluetoothCommParam bluetoothCommParam) {
        this.mSendingLock.lock();
        if (this.mOpenState) {
            this.mSendingLock.unlock();
            return 0;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice(String identifiers,BluetoothCommParam bluetoothParam)");
        BluetoothLog.m114698w(DEBUG_TAG, "mac=" + str);
        BluetoothLog.m114698w(DEBUG_TAG, "commMode = MODE_MASTERSLAVE");
        this.isSearchComplete = true;
        CommunicationManagerBase.stopSearchDevices();
        this.identifiers = str;
        this.reconnected = false;
        this.repeatCount = 0;
        this.reconnectSendRepeatCount = 0;
        this.commMode = 0;
        this.mDeviceState_temp = -1;
        this.isreconnectOpen = false;
        this.mSetupBondCondition = new ConditionVariable();
        this.creabBondCount = 0;
        this.isBreakOpenProcess = false;
        readBlockFlag = false;
        this.pairing = false;
        this.msocketLock = new ReentrantLock();
        closeDevice = false;
        this.openFailedReturned = false;
        this.lrcError = false;
        this.lastStateIsConnected = false;
        this.bondState = 0;
        this.needPair_adjust = (short) -1;
        this.isOpenWithPara = true;
        CtrlThread ctrlThread = null;
        Object[] objArr = 0;
        if (this.mScanTimeoutTimer != null) {
            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--cancel mScanTimeoutTimer--2");
            this.mScanTimeoutTimer.cancel();
            this.mScanTimeoutTimer = null;
        }
        synchronized (this.unpackObjectLock_data) {
            this.curUnpackState = FrameState.STX;
            this.rawDataList.clear();
            this.dataList.clear();
            this.commFrame = new CommFrame();
            this.calcLRC = (byte) 0;
        }
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--bluetooth device is not legal," + str);
            this.mSendingLock.unlock();
            return -1;
        }
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        this.mBtAdapter = bluetoothAdapter;
        BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
        this.btDevice = remoteDevice;
        btDeviceCmp = remoteDevice;
        if (this.mBtAdapter.isEnabled()) {
            if (this.mBtAdapter.isDiscovering()) {
            }
            HandlerThread handlerThread = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
            this.broadcastThread = handlerThread;
            handlerThread.start();
            this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(PAIRING_REQUEST);
            intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter.setPriority(Integer.MAX_VALUE);
            mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter, null, this.broadcastHandler);
            this.userCloseDevice = false;
            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
            if (ConnectStateReceiverRegistered) {
            }
        } else {
            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--Bluetooth is not open,opening now!");
            HandlerThread handlerThread2 = new HandlerThread("BluetoothOPThread");
            handlerThread2.start();
            Handler handler = new Handler(handlerThread2.getLooper());
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            try {
                mContext.registerReceiver(this.sBluezStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), null, handler);
                if (!this.mBtAdapter.enable()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--Bluetooth is opening failed !");
                    try {
                        mContext.unregisterReceiver(this.sBluezStateReceiver);
                    } catch (IllegalArgumentException unused) {
                        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--IllegalArgumentException");
                    } catch (Exception unused2) {
                        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----unknown Exception catched--9--");
                    }
                    handlerThread2.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
                this.sOpenBluetoothCondition.block(10000L);
                this.sOpenBluetoothCondition.close();
                try {
                    mContext.unregisterReceiver(this.sBluezStateReceiver);
                } catch (IllegalArgumentException unused3) {
                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--IllegalArgumentException");
                } catch (Exception unused4) {
                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----unknown Exception catched--10--");
                }
                handlerThread2.quit();
                if (!this.sOpenBluetoothSuccess) {
                    this.mSendingLock.unlock();
                    return -2;
                }
                if (this.mBtAdapter.isDiscovering()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--is discovering, cancelDisCovery");
                    this.mBtAdapter.cancelDiscovery();
                }
                HandlerThread handlerThread3 = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
                this.broadcastThread = handlerThread3;
                handlerThread3.start();
                this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction(PAIRING_REQUEST);
                intentFilter2.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
                intentFilter2.setPriority(Integer.MAX_VALUE);
                try {
                    mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter2, null, this.broadcastHandler);
                    this.userCloseDevice = false;
                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
                    if (ConnectStateReceiverRegistered) {
                        try {
                            mContext.unregisterReceiver(bluetoothConnectStateRequest);
                            ConnectStateReceiverRegistered = false;
                        } catch (IllegalArgumentException unused5) {
                            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--Receiver not registered--7--");
                        } catch (Exception unused6) {
                            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----unknown Exception catched--11--");
                        }
                        HandlerThread handlerThread4 = new HandlerThread("landibluetoothmangerbroadcastthreadconnect");
                        this.broadcastThreadConnect = handlerThread4;
                        handlerThread4.start();
                        this.broadcastHandlerConnect = new Handler(this.broadcastThreadConnect.getLooper());
                        IntentFilter intentFilter3 = new IntentFilter();
                        intentFilter3.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                        intentFilter3.setPriority(Integer.MAX_VALUE);
                        try {
                            mContext.registerReceiver(bluetoothConnectStateRequest, intentFilter3, null, this.broadcastHandlerConnect);
                            ConnectStateReceiverRegistered = true;
                            setTestBluetoothParameter(true, bluetoothCommParam.bluetoothParamNumber);
                            this.mSetupConnectionSuccess = false;
                            this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----cancelDiscovery");
                            this.mBtAdapter.cancelDiscovery();
                            BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                            if (this.needPair != 0) {
                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--par file indicate this phone can not pair here.");
                                this.mSetupConnectionThread.setDaemon(true);
                                this.mSetupConnectionThread.start();
                                setDeviceState(1);
                            } else if (remoteDevice.getBondState() == 10) {
                                this.bondedLastTime = false;
                                try {
                                    if (ClsUtils.createBond(remoteDevice.getClass(), remoteDevice)) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----wait pair");
                                        this.mSetupBondCondition.block(40000L);
                                        this.mSetupBondCondition.close();
                                        this.mSetupBondCondition = null;
                                        if (remoteDevice.getBondState() != 12) {
                                            this.broadcastThread.quit();
                                            try {
                                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                            } catch (IllegalArgumentException unused7) {
                                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--1");
                                            } catch (Exception unused8) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----unknown Exception catched--13--");
                                            }
                                            HandlerThread handlerThread5 = this.broadcastThreadConnect;
                                            if (handlerThread5 != null) {
                                                handlerThread5.quit();
                                                this.broadcastThreadConnect = null;
                                            } else {
                                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--broadcastThreadConnect=null");
                                            }
                                            try {
                                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                ConnectStateReceiverRegistered = false;
                                            } catch (IllegalArgumentException unused9) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--Receiver not registered--133--");
                                            } catch (Exception unused10) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----unknown Exception catched--14--");
                                            }
                                            setDeviceState(0);
                                            SetupConnectionThread setupConnectionThread = this.mSetupConnectionThread;
                                            if (setupConnectionThread != null) {
                                                setupConnectionThread.cancel();
                                                try {
                                                    this.mSetupConnectionThread.interrupt();
                                                } catch (Exception e12) {
                                                    BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e12);
                                                }
                                                this.mSetupConnectionThread = null;
                                            }
                                            try {
                                                Thread.sleep(100L);
                                            } catch (InterruptedException e13) {
                                                e13.printStackTrace();
                                            }
                                            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice----pair timeout or pinCode wrong");
                                            this.mSendingLock.unlock();
                                            return -2;
                                        }
                                        this.mSetupConnectionThread.setDaemon(true);
                                        this.mSetupConnectionThread.start();
                                        setDeviceState(1);
                                    } else {
                                        BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--ClsUtils.createBond fail.");
                                        this.mSetupConnectionThread.setDaemon(true);
                                        this.mSetupConnectionThread.start();
                                        setDeviceState(1);
                                    }
                                } catch (Exception e14) {
                                    e14.printStackTrace();
                                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--Exception e--ClsUtils.createBond fail.");
                                    SetupConnectionThread setupConnectionThread2 = this.mSetupConnectionThread;
                                    if (setupConnectionThread2 == null) {
                                        BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--mSetupConnectionThread=null--1--");
                                        this.broadcastThread.quit();
                                        try {
                                            mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                        } catch (IllegalArgumentException unused11) {
                                            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--1");
                                        } catch (Exception unused12) {
                                            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----unknown Exception catched--13--");
                                        }
                                        HandlerThread handlerThread6 = this.broadcastThreadConnect;
                                        if (handlerThread6 != null) {
                                            handlerThread6.quit();
                                            this.broadcastThreadConnect = null;
                                        } else {
                                            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--broadcastThreadConnect=null");
                                        }
                                        try {
                                            try {
                                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                ConnectStateReceiverRegistered = false;
                                            } catch (IllegalArgumentException unused13) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--Receiver not registered--133--");
                                            }
                                        } catch (Exception unused14) {
                                            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----unknown Exception catched--14--");
                                        }
                                        setDeviceState(0);
                                        SetupConnectionThread setupConnectionThread3 = this.mSetupConnectionThread;
                                        if (setupConnectionThread3 == null) {
                                            Thread.sleep(100L);
                                            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice----mSetupConnectionThread=null,return -2");
                                            this.mSendingLock.unlock();
                                            return -2;
                                        }
                                        setupConnectionThread3.cancel();
                                        try {
                                            this.mSetupConnectionThread.interrupt();
                                        } catch (Exception e15) {
                                            BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e15);
                                        }
                                        this.mSetupConnectionThread = null;
                                        try {
                                            Thread.sleep(100L);
                                        } catch (InterruptedException e16) {
                                            e16.printStackTrace();
                                        }
                                        BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice----mSetupConnectionThread=null,return -2");
                                        this.mSendingLock.unlock();
                                        return -2;
                                    }
                                    setupConnectionThread2.setDaemon(true);
                                    this.mSetupConnectionThread.start();
                                    setDeviceState(1);
                                }
                            } else {
                                this.bondedLastTime = true;
                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--bonded last time, connect directly");
                                this.mSetupConnectionThread.setDaemon(true);
                                this.mSetupConnectionThread.start();
                                setDeviceState(1);
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            this.mSetupConnectionCondition.block(60000L);
                            this.mSetupConnectionCondition.close();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.broadcastThread.quit();
                            try {
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            } catch (IllegalArgumentException unused15) {
                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3");
                            } catch (Exception unused16) {
                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----unknown Exception catched--15--");
                            }
                            if (!this.mSetupConnectionSuccess) {
                                if (this.isBreakOpenProcess) {
                                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--connecting bluetooth failed,beacuse user BreakOpenProcess--1");
                                    closeResourceInner();
                                    this.mSendingLock.unlock();
                                    return -2;
                                }
                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--creat CtrlThread");
                                CtrlThread ctrlThread2 = new CtrlThread(this, ctrlThread);
                                this.mCtrlThread = ctrlThread2;
                                ctrlThread2.start();
                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--creat UnpackDataThread");
                                UnpackDataThread unpackDataThread = new UnpackDataThread(this, objArr == true ? 1 : 0);
                                this.mUnpackDataThread = unpackDataThread;
                                unpackDataThread.start();
                                try {
                                    Thread.sleep(100L);
                                } catch (InterruptedException e17) {
                                    e17.printStackTrace();
                                }
                                this.mOpenState = true;
                                this.mSendingState = false;
                                this.mSetupConnectionThread = null;
                                setDeviceState(2);
                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--connecting bluetooth success");
                                this.mSendingLock.unlock();
                                return 0;
                            }
                            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--mSetupConnectionSuccess=" + this.mSetupConnectionSuccess);
                            HandlerThread handlerThread7 = this.broadcastThreadConnect;
                            if (handlerThread7 != null) {
                                handlerThread7.quit();
                                this.broadcastThreadConnect = null;
                            } else {
                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--broadcastThreadConnect=null");
                            }
                            try {
                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                ConnectStateReceiverRegistered = false;
                            } catch (IllegalArgumentException unused17) {
                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--Receiver not registered--133--");
                            } catch (Exception unused18) {
                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----unknown Exception catched--16--");
                            }
                            this.openFailedReturned = true;
                            setDeviceState(0);
                            if (this.mSetupConnectionThread != null) {
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.5
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() throws InterruptedException, IOException {
                                        BluetoothManager.this.mSetupConnectionThread.cancel();
                                        BluetoothManager.this.mSetupThreadCancelCondition.open();
                                    }
                                }.start();
                                this.mSetupThreadCancelCondition.block(10000L);
                                this.mSetupThreadCancelCondition.close();
                                try {
                                    this.mSetupConnectionThread.interrupt();
                                } catch (Exception e18) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e18);
                                }
                                this.mSetupConnectionThread = null;
                                try {
                                    Thread.sleep(100L);
                                } catch (InterruptedException e19) {
                                    e19.printStackTrace();
                                }
                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--connecting bluetooth failed");
                                this.mSendingLock.unlock();
                                return jCurrentTimeMillis2 <= 59000 ? -3 : -2;
                            }
                            Thread.sleep(100L);
                            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--connecting bluetooth failed");
                            this.mSendingLock.unlock();
                            if (jCurrentTimeMillis2 <= 59000) {
                            }
                        } catch (IllegalStateException e21) {
                            e21.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--IllegalStateException--3-1-");
                            this.broadcastThread.quit();
                            try {
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            } catch (IllegalArgumentException unused19) {
                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-1");
                            } catch (Exception unused20) {
                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----unknown Exception catched--12--");
                            }
                            this.broadcastThreadConnect.quit();
                            this.mSendingLock.unlock();
                            return -2;
                        } catch (Exception e22) {
                            e22.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--registerReceiver-unknow Exception catched--5--");
                            this.broadcastThread.quit();
                            try {
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            } catch (IllegalArgumentException unused21) {
                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-1");
                            } catch (Exception unused22) {
                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----unknown Exception catched--12--");
                            }
                            this.broadcastThreadConnect.quit();
                            this.mSendingLock.unlock();
                            return -2;
                        }
                    } else {
                        setTestBluetoothParameter(true, bluetoothCommParam.bluetoothParamNumber);
                        this.mSetupConnectionSuccess = false;
                        this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice----cancelDiscovery");
                        this.mBtAdapter.cancelDiscovery();
                        BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                        if (this.needPair != 0) {
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        this.mSetupConnectionCondition.block(60000L);
                        this.mSetupConnectionCondition.close();
                        long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis3;
                        this.broadcastThread.quit();
                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                        if (!this.mSetupConnectionSuccess) {
                        }
                    }
                } catch (IllegalStateException e23) {
                    e23.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--IllegalStateException--2-1-");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                } catch (Exception e24) {
                    e24.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--registerReceiver-unknow Exception catched--4--");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
            } catch (IllegalStateException e25) {
                e25.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--IllegalStateException--1-1-");
                handlerThread2.quit();
                this.mSendingLock.unlock();
                return -2;
            } catch (Exception e26) {
                e26.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice--registerReceiver-unknow Exception catched--3--");
                handlerThread2.quit();
                this.mSendingLock.unlock();
                return -2;
            }
        }
    }

    /* renamed from: $SWITCH_TABLE$com$landicorp$liu$comm$api$BluetoothManager$DownLoadState */
    public static /* synthetic */ int[] m114699xa897a1fe() {
        int[] iArr = f108348xa897a1fe;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[DownLoadState.valuesCustom().length];
        try {
            iArr2[DownLoadState.DOWNLOAD_END.ordinal()] = 2;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[DownLoadState.DOWNLOAD_ERROR.ordinal()] = 6;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[DownLoadState.DOWNLOAD_RECEIVE.ordinal()] = 4;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[DownLoadState.DOWNLOAD_SEND_OK.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[DownLoadState.DOWNLOAD_START.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[DownLoadState.DOWNLOAD_TIMEOUT.ordinal()] = 5;
        } catch (NoSuchFieldError unused6) {
        }
        f108348xa897a1fe = iArr2;
        return iArr2;
    }

    /* renamed from: $SWITCH_TABLE$com$landicorp$liu$comm$api$BluetoothManager$FrameState */
    public static /* synthetic */ int[] m114700x45543a0f() {
        int[] iArr = f108349x45543a0f;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[FrameState.valuesCustom().length];
        try {
            iArr2[FrameState.FRAMEDATA.ordinal()] = 7;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[FrameState.FRAMEETX.ordinal()] = 9;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[FrameState.FRAMELENGTH_HI.ordinal()] = 5;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[FrameState.FRAMELENGTH_LO.ordinal()] = 6;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[FrameState.FRAMELRC.ordinal()] = 8;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[FrameState.FRAMENUMBER_HI.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[FrameState.FRAMENUMBER_LO.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[FrameState.FRAMETYPE.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[FrameState.STX.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        f108349x45543a0f = iArr2;
        return iArr2;
    }

    private void closeResourceInner() throws InterruptedException, IOException {
        BluetoothLog.m114698w(DEBUG_TAG, "closeResourceInner");
        closeDevice = true;
        this.userCloseDevice = true;
        try {
            Thread.sleep(20L);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        this.reconnected = false;
        this.mSendFrameBlockConditione.open();
        Timer timer = this.mWaitDataTimeoutTimer;
        if (timer != null) {
            timer.cancel();
            this.mWaitDataTimeoutTimer = null;
        }
        Timer timer2 = this.mWaitAckTimeoutTimer;
        if (timer2 != null) {
            timer2.cancel();
            this.mWaitAckTimeoutTimer = null;
        }
        Handler handler = mCtrlHandler;
        if (handler != null) {
            handler.removeMessages(0);
            mCtrlHandler.getLooper().quit();
            mCtrlHandler = null;
            this.mCtrlThread = null;
        }
        Handler handler2 = this.mUnpackDataHandler;
        if (handler2 != null) {
            handler2.removeMessages(0);
            this.mUnpackDataHandler.getLooper().quit();
            this.mUnpackDataHandler = null;
            this.mUnpackDataThread = null;
        }
        SetupConnectionThread setupConnectionThread = this.mSetupConnectionThread;
        if (setupConnectionThread != null) {
            setupConnectionThread.cancel();
            try {
                this.mSetupConnectionThread.interrupt();
            } catch (Exception e12) {
                BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e12);
            }
            this.mSetupConnectionThread = null;
        }
        ExchangeThread exchangeThread = this.mExchangeThread;
        if (exchangeThread != null) {
            exchangeThread.cancel();
            this.mExchangeThread = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        BluetoothLog.m114698w(DEBUG_TAG, "close--wait ACL disconnect broadcast");
        mCloseDeviceCondition.block(3000L);
        try {
            Thread.sleep(100L);
        } catch (InterruptedException e13) {
            e13.printStackTrace();
        }
        mCloseDeviceCondition.close();
        HandlerThread handlerThread = this.broadcastThreadConnect;
        if (handlerThread != null) {
            handlerThread.quit();
            this.broadcastThreadConnect = null;
        } else {
            BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
        }
        BluetoothLog.m114698w(DEBUG_TAG, "closeResource()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
        if (ConnectStateReceiverRegistered) {
            try {
                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                ConnectStateReceiverRegistered = false;
            } catch (IllegalArgumentException unused) {
                BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--13--");
            } catch (Exception unused2) {
                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--58--");
            }
        }
        resetOpenVar();
        this.needSetpin = false;
        if (this.downloadFlag) {
            BluetoothLog.m114694e(DEBUG_TAG, "closeResourceInner:downloadFlag=true,reset it");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            this.mDownLoadCondition.open();
        }
        this.commMode = -1;
        this.isExchanging = false;
        this.mDeviceState_temp = -1;
        this.isreconnectOpen = false;
        btDeviceCmp = null;
        if (this.mScanTimeoutTimer != null) {
            BluetoothLog.m114698w(DEBUG_TAG, "cancel mScanTimeoutTimer--9");
            this.mScanTimeoutTimer.cancel();
            this.mScanTimeoutTimer = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder("tempTime2=");
        sb2.append(jCurrentTimeMillis2);
        sb2.append(",tempTime1=");
        sb2.append(jCurrentTimeMillis);
        sb2.append(",tempTime2-tempTime1=");
        long j11 = jCurrentTimeMillis2 - jCurrentTimeMillis;
        sb2.append(j11);
        BluetoothLog.m114698w(DEBUG_TAG, sb2.toString());
        if (j11 < C23470c.f86893b) {
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e14) {
                e14.printStackTrace();
            }
        }
        this.msocketLock = null;
        BluetoothLog.m114698w(DEBUG_TAG, "closeResourceInner done");
    }

    private void downLoad_cfg(String str, DownloadCallback downloadCallback, String str2) throws IOException {
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "filePath=" + str + ",hardcfg=" + str2);
        this.downloadVendor = 0;
        this.dlCallback_temp = downloadCallback;
        this.dlCallback = downloadCallback;
        if (str.endsWith("NLP") || str.endsWith("nlp")) {
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "newLand download--0");
            this.downloadVendor = 1;
        }
        byte[] bArrFile2Bytes = file2Bytes(str);
        int length = bArrFile2Bytes.length;
        if (length == 1) {
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad FileNotFoundException");
            byte b11 = bArrFile2Bytes[0];
            if (b11 == 1) {
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.74
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (BluetoothManager.this.dlCallback != null) {
                            BluetoothManager.this.dlCallback.onDownloadError(-4);
                        }
                    }
                }.start();
                return;
            } else {
                if (b11 != 2) {
                    return;
                }
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.75
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (BluetoothManager.this.dlCallback != null) {
                            BluetoothManager.this.dlCallback.onDownloadError(-5);
                        }
                    }
                }.start();
                return;
            }
        }
        if (length < 16) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "fileLen<16, no surport this file");
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.76
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-1);
                    }
                }
            }.start();
            return;
        }
        byte[] bArrUnsFileFilter = unsFileFilter(bArrFile2Bytes, str2);
        if (bArrUnsFileFilter.length != 1 || bArrUnsFileFilter[0] != 1) {
            downLoad_old(bArrUnsFileFilter, downloadCallback);
            return;
        }
        BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "NOT_FIND_MATCH_FILE");
        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.77
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (BluetoothManager.this.dlCallback != null) {
                    BluetoothManager.this.dlCallback.onDownloadError(-18);
                }
            }
        }.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int downloadSendData(List<Byte> list, long j11) throws IOException {
        this.mSendingLock.lock();
        BluetoothLog.m114694e(DEBUG_TAG, "exchange timeout:" + j11);
        if (!this.mOpenState) {
            BluetoothLog.m114694e(DEBUG_TAG, "exhangeData Device is not open");
            this.mSendingLock.unlock();
            return -2;
        }
        if (this.mSendingState) {
            BluetoothLog.m114694e(DEBUG_TAG, "exchanging data,can't enter exchanging data");
            this.mSendingLock.unlock();
            return -1;
        }
        this.mTransferTimeStart = System.currentTimeMillis();
        BluetoothLog.m114698w(DEBUG_TAG, "Enter Sending!");
        this.mSendingState = true;
        setDeviceState(3);
        byte[] bArr = new byte[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            bArr[i11] = list.get(i11).byteValue();
        }
        this.mAckTimeout = ((list.size() / C34293a.f129747l) * 1000) + 2000;
        BluetoothLog.m114698w(DEBUG_TAG, "mAckTimeout = " + this.mAckTimeout);
        Timer timer = this.mWaitAckTimeoutTimer;
        WaitAckTimeoutTask waitAckTimeoutTask = null;
        Object[] objArr = 0;
        if (timer != null) {
            timer.cancel();
            this.mWaitAckTimeoutTimer = null;
        }
        Timer timer2 = new Timer();
        this.mWaitAckTimeoutTimer = timer2;
        timer2.schedule(new WaitAckTimeoutTask(this, waitAckTimeoutTask), this.mAckTimeout);
        long j12 = this.mAckTimeout;
        if (j11 > j12) {
            this.mDataTimeout = j11;
        } else {
            this.mDataTimeout = j12;
        }
        if (this.needWaitDataTimeout) {
            Timer timer3 = this.mWaitDataTimeoutTimer;
            if (timer3 != null) {
                timer3.cancel();
                this.mWaitDataTimeoutTimer = null;
            }
            Timer timer4 = new Timer();
            this.mWaitDataTimeoutTimer = timer4;
            timer4.schedule(new WaitDataTimeoutTask(this, objArr == true ? 1 : 0), this.mDataTimeout);
        }
        CommData commData = new CommData((byte) 68, list);
        this.commdata = commData;
        exchangeData(commData);
        this.mSendFrameBlockConditione.close();
        this.mSendingLock.unlock();
        BluetoothLog.m114698w(DEBUG_TAG, "mSendFrameBlockConditione block");
        this.mSendFrameBlockConditione.block();
        BluetoothLog.m114694e(DEBUG_TAG, "mSendFrameBlockConditione block and close...");
        return 0;
    }

    private int downloadSuspend_internal() {
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "download suspend");
        byte[] bArr = new byte[20];
        bArr[0] = -1;
        bArr[1] = -1;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = 83;
        this.dataArray.clear();
        for (int i11 = 0; i11 < 5; i11++) {
            this.dataArray.add(Byte.valueOf(bArr[i11]));
        }
        this.downloadRcvLen = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr2 = this.downloadRcvData;
            if (i12 >= bArr2.length) {
                break;
            }
            bArr2[i12] = 0;
            i12++;
        }
        this.downloadSendFramFlag = false;
        this.needWaitDataTimeout = true;
        if (downloadSendData(this.dataArray, 10000L) < 0) {
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            return -1;
        }
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
        this.mDownLoadCondition.block(10000L);
        this.mDownLoadCondition.close();
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
        if (this.mDownloadState == DownLoadState.DOWNLOAD_RECEIVE) {
            byte[] bArr3 = this.downloadRcvData;
            if (bArr3[0] == 6 && bArr3[1] == 83) {
                return 0;
            }
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadRcvData[0]!=0x06||downloadRcvData[1]!='S'");
            return -1;
        }
        int i13 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
        if (i13 == 5) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            return -1;
        }
        if (i13 != 6) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            return -1;
        }
        BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR");
        this.dataArray.clear();
        this.downloadFlag = false;
        this.downloadSendFramFlag = false;
        this.downloadRcvLen = 0;
        this.needWaitDataTimeout = true;
        this.mDownloadState = DownLoadState.DOWNLOAD_END;
        return -1;
    }

    private byte[] file2Bytes(String str) throws IOException {
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "filePath=" + str);
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                int iAvailable = fileInputStream.available();
                byte[] bArr = new byte[iAvailable];
                try {
                    int i11 = fileInputStream.read(bArr);
                    if (i11 == iAvailable) {
                        try {
                            fileInputStream.close();
                            return bArr;
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "is.close() failed--IOException--");
                            return new byte[]{2};
                        }
                    }
                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file size!=readLen,size=" + iAvailable + ",readLen=" + i11);
                    try {
                        fileInputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                    return new byte[]{2};
                } catch (IOException e13) {
                    e13.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "is.read failed--IOException--");
                    try {
                        fileInputStream.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                    return new byte[]{2};
                }
            } catch (IOException e15) {
                e15.printStackTrace();
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad IOException--1");
                try {
                    fileInputStream.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
                return new byte[]{2};
            }
        } catch (FileNotFoundException e17) {
            e17.printStackTrace();
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad FileNotFoundException--1");
            return new byte[]{1};
        }
    }

    private Context getContext() {
        return mContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDeviceState() {
        return this.mDeviceState;
    }

    public static String getLibVersion() {
        return libManagerVersion;
    }

    public static short getNeedPair() {
        return TestMode_needPair;
    }

    public static int getOpenFailedBlockCounts() {
        return mOpenFailedBlockCounts;
    }

    public static short getRfCommMethodNum() {
        return TestMode_RfCommMethodNum;
    }

    public static short getSleepTime() {
        return TestMode_SleepTime;
    }

    public static boolean getTestMode() {
        return isTestMode;
    }

    public static void initOpenFailedBlockCounts(int i11) {
        mOpenFailedBlockCounts = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BluetoothCommParam loadBluetoothCommParameterFromFileSystem(Context context) {
        CommParameter commParameter = new CommParameter();
        File filesDir = context.getFilesDir();
        StringBuilder sb2 = new StringBuilder(String.valueOf(filesDir.getPath()));
        String str = File.separator;
        sb2.append(str);
        sb2.append("btCommParam");
        new File(sb2.toString());
        File file = new File(String.valueOf(filesDir.getPath()) + str + "btCommParam" + str + "btCommParams.xml");
        if (!file.exists()) {
            BluetoothLog.m114698w(DEBUG_TAG, "load-- " + file.toString() + ",not exist ");
            return null;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "Load path = " + file.getAbsolutePath());
        if (!commParameter.load(file.getAbsolutePath())) {
            BluetoothLog.m114698w(DEBUG_TAG, "load--load path failure!");
            return null;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "load path success!");
        BluetoothLog.m114698w(DEBUG_TAG, "load--commparams = " + commParameter.getBluetoothCommParam().toString());
        return commParameter.getBluetoothCommParam();
    }

    private void resetOpenVar() {
        this.mAckTimeout = 1000L;
        this.mDataTimeout = 5000L;
        setDeviceState(0);
        this.mSendingState = false;
        this.mOpenState = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetSendVar() {
        this.mAckTimeout = 1000L;
        this.mDataTimeout = 5000L;
        setDeviceState(2);
        this.mSendingState = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean saveBluetoothCommParameterToFileSystem(Context context, BluetoothCommParam bluetoothCommParam) throws IOException {
        CommParameter commParameter = new CommParameter(bluetoothCommParam);
        BluetoothLog.m114698w(DEBUG_TAG, "save par to filesystem,BluetoothCommParam.rfCommMethod=" + ((int) bluetoothCommParam.XCP_getRfCommMethod()) + ",BluetoothCommParam.sleepTime=" + ((int) bluetoothCommParam.XCP_getSleepTime()) + ",BluetoothCommParam.needPair=" + ((int) bluetoothCommParam.XCP_getNeedPair()));
        File filesDir = context.getFilesDir();
        StringBuilder sb2 = new StringBuilder(String.valueOf(filesDir.getPath()));
        String str = File.separator;
        sb2.append(str);
        sb2.append("btCommParam");
        File file = new File(sb2.toString());
        File file2 = new File(String.valueOf(filesDir.getPath()) + str + "btCommParam" + str + "btCommParams.xml");
        if (!file.exists()) {
            file.mkdirs();
            try {
                file2.createNewFile();
            } catch (IOException e11) {
                e11.printStackTrace();
                BluetoothLog.m114698w(DEBUG_TAG, "save--btComParFile.createNewFile() failure!---IOException");
                return false;
            }
        }
        BluetoothLog.m114698w(DEBUG_TAG, "save path = " + file2.getAbsolutePath());
        if (commParameter.save(file2.getAbsolutePath())) {
            BluetoothLog.m114698w(DEBUG_TAG, "save path success!");
            return true;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "save path failure!");
        return false;
    }

    public static void setCloseNoWaitAclDisconnectBroadcast(boolean z11) {
        BluetoothLog.m114698w(DEBUG_TAG, "setCloseNoWaitAclDisconnectBroadcast--enable=" + z11);
        bNoWaitAclDisconnectBroadcast = z11;
    }

    private void setContext(Context context) {
        mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceState(int i11) {
        this.mDeviceState = i11;
    }

    public static void setPasskeyCallback(PasskeyCallBack passkeyCallBack) {
        BluetoothLog.m114698w(DEBUG_TAG, "setPasskeyCallback--CallBack=" + passkeyCallBack);
        passkeyCb = passkeyCallBack;
    }

    public static void setTestBluetoothParameter(boolean z11, short s11) {
        BluetoothLog.m114698w(DEBUG_TAG, "setTestBluetoothParameter:testMode=" + z11 + ",para=" + ((int) s11));
        isTestMode = z11;
        if (z11) {
            switch (s11) {
                case 0:
                    isTestMode = false;
                    break;
                case 1:
                    TestMode_needPair = (short) 0;
                    TestMode_RfCommMethodNum = (short) 3;
                    TestMode_SleepTime = (short) 3000;
                    break;
                case 2:
                    TestMode_needPair = (short) 0;
                    TestMode_RfCommMethodNum = (short) 3;
                    TestMode_SleepTime = (short) 1000;
                    break;
                case 3:
                    TestMode_needPair = (short) 1;
                    TestMode_RfCommMethodNum = (short) 3;
                    TestMode_SleepTime = (short) 3000;
                    break;
                case 4:
                    TestMode_needPair = (short) 1;
                    TestMode_RfCommMethodNum = (short) 3;
                    TestMode_SleepTime = (short) 1000;
                    break;
                case 5:
                    TestMode_needPair = (short) 0;
                    TestMode_RfCommMethodNum = (short) 1;
                    TestMode_SleepTime = (short) 3000;
                    break;
                case 6:
                    TestMode_needPair = (short) 0;
                    TestMode_RfCommMethodNum = (short) 1;
                    TestMode_SleepTime = (short) 1000;
                    break;
                case 7:
                    TestMode_needPair = (short) 1;
                    TestMode_RfCommMethodNum = (short) 1;
                    TestMode_SleepTime = (short) 3000;
                    break;
                case 8:
                    TestMode_needPair = (short) 1;
                    TestMode_RfCommMethodNum = (short) 1;
                    TestMode_SleepTime = (short) 1000;
                    break;
                case 9:
                    TestMode_needPair = (short) 0;
                    TestMode_RfCommMethodNum = (short) 2;
                    TestMode_SleepTime = (short) 3000;
                    break;
                case 10:
                    TestMode_needPair = (short) 0;
                    TestMode_RfCommMethodNum = (short) 2;
                    TestMode_SleepTime = (short) 1000;
                    break;
                case 11:
                    TestMode_needPair = (short) 1;
                    TestMode_RfCommMethodNum = (short) 2;
                    TestMode_SleepTime = (short) 3000;
                    break;
                case 12:
                    TestMode_needPair = (short) 1;
                    TestMode_RfCommMethodNum = (short) 2;
                    TestMode_SleepTime = (short) 1000;
                    break;
                case 13:
                    isTestMode = false;
                    TestMode_notDelay = true;
                    BluetoothLog.m114698w(DEBUG_TAG, "setTestBluetoothParameter--user set no delay");
                    break;
                default:
                    isTestMode = false;
                    break;
            }
            BluetoothLog.m114698w(DEBUG_TAG, "user set btParameter:needPair=" + ((int) TestMode_needPair) + ",RfCommMethodNum=" + ((int) TestMode_RfCommMethodNum) + ",SleepTime=" + ((int) TestMode_SleepTime));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0237  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] unsFileFilter(byte[] bArr, String str) {
        char c11;
        String str2;
        int i11;
        int i12;
        int i13;
        byte[] bArr2;
        BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "config=" + str);
        int length = bArr.length;
        int i14 = (bArr[18] & 255) | ((bArr[19] & 255) << 8);
        BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "readLen=" + length + ",fileNum2=" + i14);
        byte[] bArr3 = new byte[length];
        byte[] bArr4 = new byte[length];
        int i15 = 0;
        System.arraycopy(bArr, 0, bArr3, 0, 128);
        int i16 = 1;
        if (str.contains("H1S1")) {
            str2 = "H1S1";
        } else {
            if (!str.contains("H2S2")) {
                if (!str.contains("H3S3")) {
                    BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "the parameter config is illegal");
                    return new byte[]{1};
                }
                if (str.length() < 7) {
                    BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "the parameter config is illegal--config.length()<7");
                    return new byte[]{1};
                }
                String strSubstring = str.substring(5);
                c11 = 19;
                if (strSubstring.length() < 3) {
                    strSubstring = strSubstring + " ";
                }
                str2 = strSubstring;
                i11 = 3;
                BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "strcfg=" + str2);
                byte[] bArr5 = new byte[i11];
                i12 = 0;
                i13 = 0;
                int i17 = 128;
                int i18 = 0;
                while (i13 < i14) {
                    int i19 = i17;
                    int i21 = i18;
                    int i22 = i13 * 32;
                    int i23 = i12;
                    int i24 = i22 + 128;
                    int i25 = i14;
                    int i26 = i13;
                    BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "subFileHead=" + i24);
                    int i27 = ((((((bArr[i22 + 131] & 255) << 8) | (bArr[i22 + 130] & 255)) << 8) | (bArr[i22 + InterfaceC32369r.f125233q0] & 255)) << 8) | (bArr[i24] & 255);
                    byte[] bArr6 = bArr4;
                    BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "addr=" + i27);
                    int i28 = ((((((bArr[i22 + 135] & 255) << 8) | (bArr[i22 + 134] & 255)) << 8) | (bArr[i22 + 133] & 255)) << 8) | (bArr[i22 + InterfaceC32369r.f125242t0] & 255);
                    BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "singleFileLen=" + i28);
                    if (str.compareTo("H1S1") == 0 || str.compareTo("H2S2") == 0) {
                        System.arraycopy(bArr, i27 + 5, bArr5, 0, i11);
                    } else {
                        System.arraycopy(bArr, i27 + 48, bArr5, 0, i11);
                    }
                    try {
                        String str3 = new String(bArr5, new String("UTF-8"));
                        BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "strFileName=" + str3 + C3734b.f7400h);
                        if (str3.compareTo(str2) == 0) {
                            System.arraycopy(bArr, i24, bArr3, i19, 32);
                            int i29 = 0;
                            while (i29 < 4) {
                                bArr2 = bArr6;
                                try {
                                    bArr3[i19] = (byte) ((i21 >> (i29 * 8)) & 255);
                                    i19++;
                                    i29++;
                                    bArr6 = bArr2;
                                } catch (UnsupportedEncodingException e11) {
                                    e = e11;
                                    BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "get hardconfig UnsupportedEncodingException");
                                    e.printStackTrace();
                                    bArr4 = bArr2;
                                    i17 = i19;
                                    i18 = i21;
                                    i12 = i23;
                                    i14 = i25;
                                    i15 = 0;
                                    i16 = 1;
                                    i13 = i26 + 1;
                                }
                            }
                            int i31 = i19 + 28;
                            bArr2 = bArr6;
                            try {
                                System.arraycopy(bArr, i27, bArr2, i21, i28);
                                i21 = i28 + i21;
                                i23++;
                                i19 = i31;
                            } catch (UnsupportedEncodingException e12) {
                                e = e12;
                                i19 = i31;
                                i21 = i21;
                                BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "get hardconfig UnsupportedEncodingException");
                                e.printStackTrace();
                                bArr4 = bArr2;
                                i17 = i19;
                                i18 = i21;
                                i12 = i23;
                                i14 = i25;
                                i15 = 0;
                                i16 = 1;
                                i13 = i26 + 1;
                            }
                        } else {
                            bArr2 = bArr6;
                        }
                    } catch (UnsupportedEncodingException e13) {
                        e = e13;
                        bArr2 = bArr6;
                    }
                    bArr4 = bArr2;
                    i17 = i19;
                    i18 = i21;
                    i12 = i23;
                    i14 = i25;
                    i15 = 0;
                    i16 = 1;
                    i13 = i26 + 1;
                }
                if (i12 >= i16) {
                    BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "not find bin files");
                    byte[] bArr7 = new byte[i16];
                    bArr7[i15] = i16;
                    return bArr7;
                }
                bArr3[18] = (byte) (i12 & 255);
                bArr3[c11] = (byte) ((i12 >> 8) & 255);
                BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "subFileNum=" + i12 + ",newFileData[18]=" + ((int) bArr3[18]) + ",newFileData[19]=" + ((int) bArr3[c11]));
                int i32 = i17;
                int i33 = i18;
                System.arraycopy(bArr4, i15, bArr3, i32, i33);
                int i34 = i32 + i33;
                BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "subFilesLen=" + i33);
                for (int i35 = 0; i35 < i12; i35++) {
                    int i36 = i35 * 32;
                    int i37 = i36 + 128;
                    int i38 = i36 + 131;
                    int i39 = i36 + 130;
                    int i41 = (((bArr3[i38] & 255) << 8) | (bArr3[i39] & 255)) << 8;
                    int i42 = i36 + InterfaceC32369r.f125233q0;
                    int i43 = ((i41 | (bArr3[i42] & 255)) << 8) | (bArr3[i37] & 255);
                    int i44 = i43 + (i12 * 32) + 128;
                    BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "addr=" + i44 + ",subfileLen=" + ((bArr3[i36 + InterfaceC32369r.f125242t0] & 255) | ((((((bArr3[i36 + 135] & 255) << 8) | (bArr3[i36 + 134] & 255)) << 8) | (bArr3[i36 + 133] & 255)) << 8)));
                    bArr3[i38] = (byte) ((i44 >> 24) & 255);
                    bArr3[i39] = (byte) ((i44 >> 16) & 255);
                    bArr3[i42] = (byte) ((i44 >> 8) & 255);
                    bArr3[i37] = (byte) (i44 & 255);
                }
                int i45 = i34 - 18;
                byte[] bArr8 = new byte[i45];
                System.arraycopy(bArr3, 18, bArr8, i15, i45);
                short crc = new CRC16().getCrc(bArr8);
                bArr3[16] = (byte) (crc & 255);
                bArr3[17] = (byte) ((crc >> 8) & 255);
                byte[] bArr9 = new byte[i34];
                System.arraycopy(bArr3, i15, bArr9, i15, i34);
                return bArr9;
            }
            str2 = "H2S2";
        }
        i11 = 4;
        c11 = 19;
        BluetoothLog.m114693d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "strcfg=" + str2);
        byte[] bArr52 = new byte[i11];
        i12 = 0;
        i13 = 0;
        int i172 = 128;
        int i182 = 0;
        while (i13 < i14) {
        }
        if (i12 >= i16) {
        }
    }

    public void UnPackBluetoothFrame(byte[] bArr, int i11) throws FrameParseException {
        synchronized (this.unpackObjectLock_data) {
            for (int i12 = 0; i12 < i11; i12++) {
                try {
                    this.rawDataList.add(Byte.valueOf(bArr[i12]));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            BluetoothLog.m114698w(DEBUG_TAG, "UnPackBluetoothFrame, rawDataList.size=" + this.rawDataList.size() + ",curUnpackState=" + this.curUnpackState);
            while (this.rawDataList.size() != 0) {
                switch (m114700x45543a0f()[this.curUnpackState.ordinal()]) {
                    case 1:
                        BluetoothLog.m114698w(DEBUG_TAG, "STX");
                        if (this.rawDataList.get(0).byteValue() != 2) {
                            BluetoothLog.m114698w(DEBUG_TAG, "STX is wrong!");
                            FrameParseException frameParseException = new FrameParseException("STX is wrong!");
                            frameParseException.setErrorType(-1);
                            throw frameParseException;
                        }
                        this.commFrame.setSTX(this.rawDataList.get(0).byteValue());
                        this.rawDataList.remove(0);
                        this.curUnpackState = FrameState.FRAMETYPE;
                        break;
                    case 2:
                        BluetoothLog.m114698w(DEBUG_TAG, "FRAMETYPE");
                        BluetoothLog.m114698w(DEBUG_TAG, "FRAMETYPE=" + this.rawDataList.get(0));
                        if (this.rawDataList.get(0).byteValue() != 80 && this.rawDataList.get(0).byteValue() != 83 && this.rawDataList.get(0).byteValue() != 65 && this.rawDataList.get(0).byteValue() != 78 && this.rawDataList.get(0).byteValue() != 77 && this.rawDataList.get(0).byteValue() != 68 && this.rawDataList.get(0).byteValue() != 67) {
                            BluetoothLog.m114698w(DEBUG_TAG, "FrameType is wrong!");
                            FrameParseException frameParseException2 = new FrameParseException("FrameType is wrong!");
                            frameParseException2.setErrorType(-3);
                            throw frameParseException2;
                        }
                        this.calcLRC = (byte) (this.calcLRC ^ this.rawDataList.get(0).byteValue());
                        this.commFrame.setFrameType(this.rawDataList.get(0).byteValue());
                        this.rawDataList.remove(0);
                        this.curUnpackState = FrameState.FRAMENUMBER_HI;
                        break;
                    case 3:
                        BluetoothLog.m114698w(DEBUG_TAG, "FRAMENUMBER_HI,FRAMENUMBER_HI=" + (this.rawDataList.get(0).byteValue() & 255));
                        this.calcLRC = (byte) (this.calcLRC ^ this.rawDataList.get(0).byteValue());
                        this.frameNumber = 0;
                        this.frameNumber = (this.rawDataList.get(0).byteValue() << 8) & 65280;
                        this.rawDataList.remove(0);
                        this.curUnpackState = FrameState.FRAMENUMBER_LO;
                        break;
                    case 4:
                        BluetoothLog.m114698w(DEBUG_TAG, "FRAMENUMBER_LO,FRAMENUMBER_LO=" + (this.rawDataList.get(0).byteValue() & 255));
                        this.frameNumber = this.frameNumber | (this.rawDataList.get(0).byteValue() & 255);
                        BluetoothLog.m114698w(DEBUG_TAG, "RcvFrameNumber=" + this.frameNumber);
                        this.calcLRC = (byte) (this.calcLRC ^ this.rawDataList.get(0).byteValue());
                        this.rawDataList.remove(0);
                        this.commFrame.setFrameNumber(this.frameNumber);
                        this.curUnpackState = FrameState.FRAMELENGTH_HI;
                        break;
                    case 5:
                        BluetoothLog.m114698w(DEBUG_TAG, "FRAMELENGTH_HI");
                        this.calcLRC = (byte) (this.calcLRC ^ this.rawDataList.get(0).byteValue());
                        this.frameLength = (short) 0;
                        this.frameLength = (short) (this.rawDataList.get(0).byteValue() << 8);
                        this.rawDataList.remove(0);
                        this.curUnpackState = FrameState.FRAMELENGTH_LO;
                        break;
                    case 6:
                        BluetoothLog.m114698w(DEBUG_TAG, "FRAMELENGTH_LO");
                        this.frameLength = (short) (this.frameLength | (this.rawDataList.get(0).byteValue() & 255));
                        BluetoothLog.m114698w(DEBUG_TAG, "frameLength=" + ((int) this.frameLength));
                        short s11 = this.frameLength;
                        if (s11 < 0 || s11 > 65534) {
                            BluetoothLog.m114698w(DEBUG_TAG, "FrameLength is wrong!");
                            FrameParseException frameParseException3 = new FrameParseException("FrameLength is wrong!");
                            frameParseException3.setErrorType(-2);
                            throw frameParseException3;
                        }
                        this.calcLRC = (byte) (this.calcLRC ^ this.rawDataList.get(0).byteValue());
                        this.rawDataList.remove(0);
                        this.commFrame.setFrameLength(this.frameLength);
                        this.curUnpackState = FrameState.FRAMEDATA;
                        break;
                    case 7:
                        if (this.dataList.size() < this.commFrame.getFrameLength()) {
                            this.calcLRC = (byte) (this.calcLRC ^ this.rawDataList.get(0).byteValue());
                            this.dataList.add(this.rawDataList.get(0));
                            this.rawDataList.remove(0);
                        }
                        if (this.dataList.size() == this.commFrame.getFrameLength()) {
                            BluetoothLog.m114698w(DEBUG_TAG, "FRAMEDATA--read all data=" + this.dataList.size());
                            this.commFrame.setFrameData(this.dataList);
                            this.curUnpackState = FrameState.FRAMELRC;
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        BluetoothLog.m114698w(DEBUG_TAG, "FRAMELRC");
                        byte bByteValue = this.rawDataList.get(0).byteValue();
                        this.rawDataList.remove(0);
                        StringBuilder sb2 = new StringBuilder(" calcLRC:");
                        sb2.append(this.calcLRC & 255);
                        sb2.append(" compareLRC:");
                        int i13 = bByteValue & 255;
                        sb2.append(i13);
                        BluetoothLog.m114698w(DEBUG_TAG, sb2.toString());
                        if (this.calcLRC != bByteValue) {
                            FrameParseException frameParseException4 = new FrameParseException("FrameLRC is wrong! calcLRC:" + (this.calcLRC & 255) + " compareLRC:" + i13);
                            this.mSendingLock.lock();
                            this.lrcError = true;
                            this.mSendingLock.unlock();
                            frameParseException4.setErrorType(-4);
                            throw frameParseException4;
                        }
                        this.commFrame.setFrameLRC(bByteValue);
                        this.calcLRC = (byte) 0;
                        this.curUnpackState = FrameState.FRAMEETX;
                        break;
                    case 9:
                        BluetoothLog.m114698w(DEBUG_TAG, "FRAMEETX");
                        if (this.rawDataList.get(0).byteValue() != 3) {
                            BluetoothLog.m114698w(DEBUG_TAG, "ETX is wrong!");
                            FrameParseException frameParseException5 = new FrameParseException("ETX is wrong!");
                            frameParseException5.setErrorType(-5);
                            throw frameParseException5;
                        }
                        this.commFrame.setETX(this.rawDataList.get(0).byteValue());
                        this.rawDataList.remove(0);
                        BluetoothLog.m114698w(DEBUG_TAG, "rawDataList size=" + this.rawDataList.size());
                        ArrayList arrayList = new ArrayList();
                        for (int i14 = 0; i14 < this.dataList.size(); i14++) {
                            arrayList.add(this.dataList.get(i14));
                        }
                        CommData commData = new CommData(this.commFrame.getFrameType(), arrayList);
                        commData.setFrameNum(this.commFrame.getFrameNumber());
                        this.dataList.clear();
                        this.curUnpackState = FrameState.STX;
                        this.commFrame = new CommFrame();
                        this.mSendingLock.lock();
                        if (mCtrlHandler != null) {
                            if (getDeviceState() == 2) {
                                setDeviceState(4);
                                this.lastStateIsConnected = true;
                            }
                            BluetoothLog.m114698w(DEBUG_TAG, "UnPackBluetoothFrame-send data handle event");
                            Message messageObtainMessage = mCtrlHandler.obtainMessage();
                            messageObtainMessage.arg1 = 0;
                            messageObtainMessage.obj = commData;
                            messageObtainMessage.sendToTarget();
                        }
                        this.mSendingLock.unlock();
                        break;
                }
            }
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void breakOpenProcess() {
        BluetoothLog.m114698w(DEBUG_TAG, "breakOpenProcess");
        this.isBreakOpenProcess = true;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public boolean calibrateCommParameter(String str, CalibrateParamCallback calibrateParamCallback) throws InterruptedException {
        BluetoothLog.m114698w(DEBUG_TAG, "calibrateCommParameter begin!!");
        this.mCpCallback = calibrateParamCallback;
        if (str == null) {
            if (calibrateParamCallback != null) {
                BluetoothLog.m114698w(DEBUG_TAG, "calibrateCommParameter--identifiers==null");
                final String str2 = "identifiers==null";
                this.mCpCallbackInfo = "identifiers==null";
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.94
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        BluetoothManager.this.mCpCallback.onInformation(str2);
                        BluetoothManager.this.mCpCallback.onComplete(-1, null);
                    }
                }.start();
            }
            this.isCalibrating = false;
            return false;
        }
        if (this.isCalibrating) {
            if (calibrateParamCallback != null) {
                BluetoothLog.m114698w(DEBUG_TAG, "calibrateCommParameter--is Calibrating now, can't calibrate again!");
                final String str3 = "is Calibrating now, can't calibrate again!";
                this.mCpCallbackInfo = "is Calibrating now, can't calibrate again!";
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.95
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        BluetoothManager.this.mCpCallback.onInformation(str3);
                        BluetoothManager.this.mCpCallback.onComplete(-2, null);
                    }
                }.start();
            }
            return false;
        }
        this.isCalibrating = true;
        this.isStopCalibrate = false;
        double d11 = 0.0d;
        double d12 = 0.0d;
        for (int i11 = 0; i11 <= 12; i11++) {
            d12 += i11;
        }
        for (int i12 = 0; i12 <= 12; i12++) {
            if (this.isStopCalibrate) {
                BluetoothLog.m114698w(DEBUG_TAG, "calibrateCommParameter--exit beacuse stopCalibrate()");
                if (calibrateParamCallback != null) {
                    final String str4 = "stopCalibrate successful";
                    this.mCpCallbackInfo = "stopCalibrate successful";
                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.96
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            BluetoothManager.this.mCpCallback.onInformation(str4);
                            BluetoothManager.this.mCpCallback.onComplete(-4, null);
                        }
                    }.start();
                }
                this.isCalibrating = false;
                return false;
            }
            this.mBluetoothCommParam = new BluetoothCommParam((short) i12);
            BluetoothLog.m114698w(DEBUG_TAG, "calibrateCommParameter--try use PARAMETER_NUMBER_" + ((int) this.mBluetoothCommParam.getBluetoothParamNumber()));
            d11 += (double) i12;
            if (calibrateParamCallback != null) {
                if (i12 == 0) {
                    this.mCpCallbackInfo = "try use PARAMETER_NUMBER_DEFAULT to open";
                } else {
                    this.mCpCallbackInfo = "try use PARAMETER_NUMBER_" + ((int) this.mBluetoothCommParam.getBluetoothParamNumber()) + " to open";
                }
                this.mCpCallbackProgress = d11;
                this.mCpCallbackSum = d12;
                final String str5 = this.mCpCallbackInfo;
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.97
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        BluetoothManager.this.mCpCallback.onInformation(str5);
                        BluetoothManager.this.mCpCallback.onProgress((BluetoothManager.this.mCpCallbackProgress * 100.0d) / BluetoothManager.this.mCpCallbackSum);
                    }
                }.start();
            }
            closeResource();
            BluetoothDevice remoteDevice = this.mBluetoothAdapter.getRemoteDevice(str);
            if (remoteDevice.getBondState() == 12) {
                try {
                    if (ClsUtils.removeBond(remoteDevice.getClass(), remoteDevice)) {
                        BluetoothLog.m114698w(DEBUG_TAG, "cancel pair Success");
                    } else {
                        BluetoothLog.m114698w(DEBUG_TAG, "cancel pair failed");
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    BluetoothLog.m114698w(DEBUG_TAG, "cancel pair Exception");
                }
            } else {
                BluetoothLog.m114698w(DEBUG_TAG, "not paired");
            }
            try {
                Thread.sleep(3000L);
            } catch (InterruptedException e12) {
                e12.printStackTrace();
            }
            if (tryOpenDevice(str, this.mBluetoothCommParam) == 0) {
                BluetoothLog.m114698w(DEBUG_TAG, "calibrateCommParameter--PARAMETER_NUMBER_" + ((int) this.mBluetoothCommParam.getBluetoothParamNumber()) + " is ok");
                closeResource();
                if (calibrateParamCallback == null) {
                    BluetoothLog.m114698w(DEBUG_TAG, "calibrateCommParameter--cpcb=null,return directly");
                    this.isCalibrating = false;
                    return true;
                }
                if (i12 == 0) {
                    this.mBluetoothCommParam = new BluetoothCommParam(TestMode_RfCommMethodNum, TestMode_SleepTime, TestMode_needPair);
                    this.mCpCallbackInfo = "PARAMETER_NUMBER_DEFAULT is ok";
                } else {
                    this.mCpCallbackInfo = "PARAMETER_NUMBER_" + ((int) this.mBluetoothCommParam.getBluetoothParamNumber()) + " is ok";
                }
                final String str6 = this.mCpCallbackInfo;
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.98
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        BluetoothManager.this.mCpCallback.onInformation(str6);
                        BluetoothManager.this.mCpCallback.onProgress(100.0d);
                        BluetoothManager.this.mCpCallback.onComplete(0, new com.landicorp.robert.comm.adapter.CommParameter(BluetoothManager.this.mBluetoothCommParam, CommParameter.CommParamType.TYPE_BLUETOOTH));
                    }
                }.start();
                this.isCalibrating = false;
                return true;
            }
            BluetoothLog.m114698w(DEBUG_TAG, "calibrateCommParameter--PARAMETER_NUMBER_" + ((int) this.mBluetoothCommParam.getBluetoothParamNumber()) + " is failed");
            if (calibrateParamCallback != null) {
                if (i12 == 0) {
                    this.mCpCallbackInfo = "PARAMETER_NUMBER_DEFAULT is failed";
                } else {
                    this.mCpCallbackInfo = "PARAMETER_NUMBER_" + ((int) this.mBluetoothCommParam.getBluetoothParamNumber()) + " is failed";
                }
                final String str7 = this.mCpCallbackInfo;
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.99
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        BluetoothManager.this.mCpCallback.onInformation(str7);
                    }
                }.start();
            }
        }
        BluetoothLog.m114698w(DEBUG_TAG, "calibrateCommParameter--sorry...all para is failed,");
        if (calibrateParamCallback != null) {
            final String str8 = "all PARAMETER_NUMBER failed";
            this.mCpCallbackInfo = "all PARAMETER_NUMBER failed";
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.100
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    BluetoothManager.this.mCpCallback.onInformation(str8);
                    BluetoothManager.this.mCpCallback.onComplete(-3, null);
                }
            }.start();
        }
        this.isCalibrating = false;
        return false;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void cancelDownload() {
        BluetoothLog.m114698w(DEBUG_TAG, "downloadSuspend,set bDownloadSuspend = true");
        this.bDownloadSuspend = true;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int cancelExchange() throws IOException {
        BluetoothLog.m114698w(DEBUG_TAG, "cancelExchange -- begin");
        this.mSendingLock.lock();
        if (!this.mOpenState) {
            BluetoothLog.m114694e(DEBUG_TAG, "exhangeData Device is not open");
            this.mSendingLock.unlock();
            return -2;
        }
        if (this.downloadFlag) {
            BluetoothLog.m114694e(DEBUG_TAG, "cancelExchange: is downloading state,you cann't do anything ");
            this.mSendingLock.unlock();
            return -4;
        }
        if (getDeviceState() == 5) {
            BluetoothLog.m114694e(DEBUG_TAG, "canceling ,can't cancel exchange again");
            this.mSendingLock.unlock();
            return -3;
        }
        if (this.isExchanging) {
            this.isExchanging = false;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "cancelExchange -- set deviceState to STATE_CANCEL");
        setDeviceState(5);
        this.mSendingState = true;
        this.mCancelCount = 0;
        this.mAckTimeout = 1000L;
        Timer timer = this.mWaitAckTimeoutTimer;
        WaitAckTimeoutTask waitAckTimeoutTask = null;
        if (timer != null) {
            timer.cancel();
            this.mWaitAckTimeoutTimer = null;
        }
        Timer timer2 = new Timer();
        this.mWaitAckTimeoutTimer = timer2;
        timer2.schedule(new WaitAckTimeoutTask(this, waitAckTimeoutTask), this.mAckTimeout);
        exchangeData(new CommData((byte) 67, null));
        this.mSendingLock.unlock();
        BluetoothLog.m114698w(DEBUG_TAG, "cancelExchange -- return");
        return 0;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int getCommunicationMode() {
        BluetoothLog.m114698w(DEBUG_TAG, "getCommunicationMode--commMode=" + this.commMode);
        return this.commMode;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public CommunicationManagerBase.DeviceCommunicationChannel getDeviceCommunicationChannel() {
        return CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public boolean isConnected() {
        return this.mOpenState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x057e A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0313, B:177:0x0542, B:178:0x055f, B:182:0x057a, B:184:0x057e, B:186:0x0582, B:189:0x0595, B:190:0x05bb, B:194:0x05c3, B:193:0x05c0, B:197:0x05dd, B:199:0x05f8, B:201:0x0607, B:205:0x0624, B:207:0x062d, B:208:0x0641, B:212:0x065b, B:211:0x0646, B:213:0x065d, B:217:0x0665, B:216:0x0662, B:203:0x0611, B:204:0x061b, B:200:0x05fe, B:180:0x0567, B:181:0x0571, B:98:0x032b, B:100:0x0333, B:101:0x0335, B:103:0x033f, B:106:0x035a, B:108:0x037b, B:109:0x038a, B:112:0x03bb, B:114:0x03ce, B:116:0x03d3, B:117:0x03e4, B:118:0x03e9, B:122:0x0404, B:124:0x0408, B:126:0x0417, B:130:0x0434, B:132:0x043b, B:133:0x0440, B:137:0x045a, B:136:0x0445, B:138:0x045c, B:142:0x0464, B:141:0x0461, B:128:0x0421, B:129:0x042b, B:125:0x040e, B:120:0x03f1, B:121:0x03fb, B:145:0x0474, B:147:0x0484, B:148:0x0491, B:149:0x049f, B:153:0x04ba, B:155:0x04be, B:157:0x04cd, B:161:0x04ea, B:163:0x04f1, B:164:0x04f6, B:168:0x0510, B:167:0x04fb, B:169:0x0512, B:173:0x051a, B:172:0x0517, B:159:0x04d7, B:160:0x04e1, B:156:0x04c4, B:151:0x04a7, B:152:0x04b1, B:176:0x052a, B:70:0x0224, B:71:0x022e, B:229:0x0683, B:232:0x069b, B:237:0x06b5, B:15:0x008d, B:16:0x00a4), top: B:253:0x0001, inners: #3, #4, #7, #8, #19, #25, #34, #37, #39, #38, #37, #36, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05dd A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0313, B:177:0x0542, B:178:0x055f, B:182:0x057a, B:184:0x057e, B:186:0x0582, B:189:0x0595, B:190:0x05bb, B:194:0x05c3, B:193:0x05c0, B:197:0x05dd, B:199:0x05f8, B:201:0x0607, B:205:0x0624, B:207:0x062d, B:208:0x0641, B:212:0x065b, B:211:0x0646, B:213:0x065d, B:217:0x0665, B:216:0x0662, B:203:0x0611, B:204:0x061b, B:200:0x05fe, B:180:0x0567, B:181:0x0571, B:98:0x032b, B:100:0x0333, B:101:0x0335, B:103:0x033f, B:106:0x035a, B:108:0x037b, B:109:0x038a, B:112:0x03bb, B:114:0x03ce, B:116:0x03d3, B:117:0x03e4, B:118:0x03e9, B:122:0x0404, B:124:0x0408, B:126:0x0417, B:130:0x0434, B:132:0x043b, B:133:0x0440, B:137:0x045a, B:136:0x0445, B:138:0x045c, B:142:0x0464, B:141:0x0461, B:128:0x0421, B:129:0x042b, B:125:0x040e, B:120:0x03f1, B:121:0x03fb, B:145:0x0474, B:147:0x0484, B:148:0x0491, B:149:0x049f, B:153:0x04ba, B:155:0x04be, B:157:0x04cd, B:161:0x04ea, B:163:0x04f1, B:164:0x04f6, B:168:0x0510, B:167:0x04fb, B:169:0x0512, B:173:0x051a, B:172:0x0517, B:159:0x04d7, B:160:0x04e1, B:156:0x04c4, B:151:0x04a7, B:152:0x04b1, B:176:0x052a, B:70:0x0224, B:71:0x022e, B:229:0x0683, B:232:0x069b, B:237:0x06b5, B:15:0x008d, B:16:0x00a4), top: B:253:0x0001, inners: #3, #4, #7, #8, #19, #25, #34, #37, #39, #38, #37, #36, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x067a A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x067d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x021a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b5 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0313, B:177:0x0542, B:178:0x055f, B:182:0x057a, B:184:0x057e, B:186:0x0582, B:189:0x0595, B:190:0x05bb, B:194:0x05c3, B:193:0x05c0, B:197:0x05dd, B:199:0x05f8, B:201:0x0607, B:205:0x0624, B:207:0x062d, B:208:0x0641, B:212:0x065b, B:211:0x0646, B:213:0x065d, B:217:0x0665, B:216:0x0662, B:203:0x0611, B:204:0x061b, B:200:0x05fe, B:180:0x0567, B:181:0x0571, B:98:0x032b, B:100:0x0333, B:101:0x0335, B:103:0x033f, B:106:0x035a, B:108:0x037b, B:109:0x038a, B:112:0x03bb, B:114:0x03ce, B:116:0x03d3, B:117:0x03e4, B:118:0x03e9, B:122:0x0404, B:124:0x0408, B:126:0x0417, B:130:0x0434, B:132:0x043b, B:133:0x0440, B:137:0x045a, B:136:0x0445, B:138:0x045c, B:142:0x0464, B:141:0x0461, B:128:0x0421, B:129:0x042b, B:125:0x040e, B:120:0x03f1, B:121:0x03fb, B:145:0x0474, B:147:0x0484, B:148:0x0491, B:149:0x049f, B:153:0x04ba, B:155:0x04be, B:157:0x04cd, B:161:0x04ea, B:163:0x04f1, B:164:0x04f6, B:168:0x0510, B:167:0x04fb, B:169:0x0512, B:173:0x051a, B:172:0x0517, B:159:0x04d7, B:160:0x04e1, B:156:0x04c4, B:151:0x04a7, B:152:0x04b1, B:176:0x052a, B:70:0x0224, B:71:0x022e, B:229:0x0683, B:232:0x069b, B:237:0x06b5, B:15:0x008d, B:16:0x00a4), top: B:253:0x0001, inners: #3, #4, #7, #8, #19, #25, #34, #37, #39, #38, #37, #36, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02df A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0313, B:177:0x0542, B:178:0x055f, B:182:0x057a, B:184:0x057e, B:186:0x0582, B:189:0x0595, B:190:0x05bb, B:194:0x05c3, B:193:0x05c0, B:197:0x05dd, B:199:0x05f8, B:201:0x0607, B:205:0x0624, B:207:0x062d, B:208:0x0641, B:212:0x065b, B:211:0x0646, B:213:0x065d, B:217:0x0665, B:216:0x0662, B:203:0x0611, B:204:0x061b, B:200:0x05fe, B:180:0x0567, B:181:0x0571, B:98:0x032b, B:100:0x0333, B:101:0x0335, B:103:0x033f, B:106:0x035a, B:108:0x037b, B:109:0x038a, B:112:0x03bb, B:114:0x03ce, B:116:0x03d3, B:117:0x03e4, B:118:0x03e9, B:122:0x0404, B:124:0x0408, B:126:0x0417, B:130:0x0434, B:132:0x043b, B:133:0x0440, B:137:0x045a, B:136:0x0445, B:138:0x045c, B:142:0x0464, B:141:0x0461, B:128:0x0421, B:129:0x042b, B:125:0x040e, B:120:0x03f1, B:121:0x03fb, B:145:0x0474, B:147:0x0484, B:148:0x0491, B:149:0x049f, B:153:0x04ba, B:155:0x04be, B:157:0x04cd, B:161:0x04ea, B:163:0x04f1, B:164:0x04f6, B:168:0x0510, B:167:0x04fb, B:169:0x0512, B:173:0x051a, B:172:0x0517, B:159:0x04d7, B:160:0x04e1, B:156:0x04c4, B:151:0x04a7, B:152:0x04b1, B:176:0x052a, B:70:0x0224, B:71:0x022e, B:229:0x0683, B:232:0x069b, B:237:0x06b5, B:15:0x008d, B:16:0x00a4), top: B:253:0x0001, inners: #3, #4, #7, #8, #19, #25, #34, #37, #39, #38, #37, #36, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0313 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0313, B:177:0x0542, B:178:0x055f, B:182:0x057a, B:184:0x057e, B:186:0x0582, B:189:0x0595, B:190:0x05bb, B:194:0x05c3, B:193:0x05c0, B:197:0x05dd, B:199:0x05f8, B:201:0x0607, B:205:0x0624, B:207:0x062d, B:208:0x0641, B:212:0x065b, B:211:0x0646, B:213:0x065d, B:217:0x0665, B:216:0x0662, B:203:0x0611, B:204:0x061b, B:200:0x05fe, B:180:0x0567, B:181:0x0571, B:98:0x032b, B:100:0x0333, B:101:0x0335, B:103:0x033f, B:106:0x035a, B:108:0x037b, B:109:0x038a, B:112:0x03bb, B:114:0x03ce, B:116:0x03d3, B:117:0x03e4, B:118:0x03e9, B:122:0x0404, B:124:0x0408, B:126:0x0417, B:130:0x0434, B:132:0x043b, B:133:0x0440, B:137:0x045a, B:136:0x0445, B:138:0x045c, B:142:0x0464, B:141:0x0461, B:128:0x0421, B:129:0x042b, B:125:0x040e, B:120:0x03f1, B:121:0x03fb, B:145:0x0474, B:147:0x0484, B:148:0x0491, B:149:0x049f, B:153:0x04ba, B:155:0x04be, B:157:0x04cd, B:161:0x04ea, B:163:0x04f1, B:164:0x04f6, B:168:0x0510, B:167:0x04fb, B:169:0x0512, B:173:0x051a, B:172:0x0517, B:159:0x04d7, B:160:0x04e1, B:156:0x04c4, B:151:0x04a7, B:152:0x04b1, B:176:0x052a, B:70:0x0224, B:71:0x022e, B:229:0x0683, B:232:0x069b, B:237:0x06b5, B:15:0x008d, B:16:0x00a4), top: B:253:0x0001, inners: #3, #4, #7, #8, #19, #25, #34, #37, #39, #38, #37, #36, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x032b A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0313, B:177:0x0542, B:178:0x055f, B:182:0x057a, B:184:0x057e, B:186:0x0582, B:189:0x0595, B:190:0x05bb, B:194:0x05c3, B:193:0x05c0, B:197:0x05dd, B:199:0x05f8, B:201:0x0607, B:205:0x0624, B:207:0x062d, B:208:0x0641, B:212:0x065b, B:211:0x0646, B:213:0x065d, B:217:0x0665, B:216:0x0662, B:203:0x0611, B:204:0x061b, B:200:0x05fe, B:180:0x0567, B:181:0x0571, B:98:0x032b, B:100:0x0333, B:101:0x0335, B:103:0x033f, B:106:0x035a, B:108:0x037b, B:109:0x038a, B:112:0x03bb, B:114:0x03ce, B:116:0x03d3, B:117:0x03e4, B:118:0x03e9, B:122:0x0404, B:124:0x0408, B:126:0x0417, B:130:0x0434, B:132:0x043b, B:133:0x0440, B:137:0x045a, B:136:0x0445, B:138:0x045c, B:142:0x0464, B:141:0x0461, B:128:0x0421, B:129:0x042b, B:125:0x040e, B:120:0x03f1, B:121:0x03fb, B:145:0x0474, B:147:0x0484, B:148:0x0491, B:149:0x049f, B:153:0x04ba, B:155:0x04be, B:157:0x04cd, B:161:0x04ea, B:163:0x04f1, B:164:0x04f6, B:168:0x0510, B:167:0x04fb, B:169:0x0512, B:173:0x051a, B:172:0x0517, B:159:0x04d7, B:160:0x04e1, B:156:0x04c4, B:151:0x04a7, B:152:0x04b1, B:176:0x052a, B:70:0x0224, B:71:0x022e, B:229:0x0683, B:232:0x069b, B:237:0x06b5, B:15:0x008d, B:16:0x00a4), top: B:253:0x0001, inners: #3, #4, #7, #8, #19, #25, #34, #37, #39, #38, #37, #36, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int openDevice(String str) {
        this.mSendingLock.lock();
        if (this.mOpenState) {
            this.mSendingLock.unlock();
            return 0;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "openDevice(String identifiers)");
        BluetoothLog.m114698w(DEBUG_TAG, "mac=" + str);
        BluetoothLog.m114698w(DEBUG_TAG, "commMode = MODE_MASTERSLAVE");
        this.isSearchComplete = true;
        CommunicationManagerBase.stopSearchDevices();
        this.identifiers = str;
        this.reconnected = false;
        this.repeatCount = 0;
        this.reconnectSendRepeatCount = 0;
        this.commMode = 0;
        this.mDeviceState_temp = -1;
        this.isreconnectOpen = false;
        this.mSetupBondCondition = new ConditionVariable();
        this.creabBondCount = 0;
        this.isBreakOpenProcess = false;
        readBlockFlag = false;
        this.pairing = false;
        this.msocketLock = new ReentrantLock();
        closeDevice = false;
        this.openFailedReturned = false;
        this.lrcError = false;
        this.lastStateIsConnected = false;
        this.bondState = 0;
        this.needPair_adjust = (short) -1;
        this.isOpenWithPara = false;
        CtrlThread ctrlThread = null;
        Object[] objArr = 0;
        if (this.mScanTimeoutTimer != null) {
            BluetoothLog.m114698w(DEBUG_TAG, "cancel mScanTimeoutTimer--2");
            this.mScanTimeoutTimer.cancel();
            this.mScanTimeoutTimer = null;
        }
        synchronized (this.unpackObjectLock_data) {
            this.curUnpackState = FrameState.STX;
            this.rawDataList.clear();
            this.dataList.clear();
            this.commFrame = new CommFrame();
            this.calcLRC = (byte) 0;
        }
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            BluetoothLog.m114694e(DEBUG_TAG, "bluetooth device is not legal," + str);
            this.mSendingLock.unlock();
            return -1;
        }
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        this.mBtAdapter = bluetoothAdapter;
        BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
        this.btDevice = remoteDevice;
        btDeviceCmp = remoteDevice;
        if (this.mBtAdapter.isEnabled()) {
            if (this.mBtAdapter.isDiscovering()) {
            }
            HandlerThread handlerThread = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
            this.broadcastThread = handlerThread;
            handlerThread.start();
            this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(PAIRING_REQUEST);
            intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter.setPriority(Integer.MAX_VALUE);
            mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter, null, this.broadcastHandler);
            this.userCloseDevice = false;
            BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
            if (ConnectStateReceiverRegistered) {
            }
        } else {
            BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is not open,opening now!");
            HandlerThread handlerThread2 = new HandlerThread("BluetoothOPThread");
            handlerThread2.start();
            Handler handler = new Handler(handlerThread2.getLooper());
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            try {
                mContext.registerReceiver(this.sBluezStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), null, handler);
                if (!this.mBtAdapter.enable()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is opening failed !");
                    try {
                        mContext.unregisterReceiver(this.sBluezStateReceiver);
                    } catch (IllegalArgumentException unused) {
                        BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                    } catch (Exception unused2) {
                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--9--");
                    }
                    handlerThread2.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
                this.sOpenBluetoothCondition.block(10000L);
                this.sOpenBluetoothCondition.close();
                try {
                    mContext.unregisterReceiver(this.sBluezStateReceiver);
                } catch (IllegalArgumentException unused3) {
                    BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                } catch (Exception unused4) {
                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--10--");
                }
                handlerThread2.quit();
                if (!this.sOpenBluetoothSuccess) {
                    this.mSendingLock.unlock();
                    return -2;
                }
                if (this.mBtAdapter.isDiscovering()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "is discovering, cancelDisCovery");
                    this.mBtAdapter.cancelDiscovery();
                }
                HandlerThread handlerThread3 = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
                this.broadcastThread = handlerThread3;
                handlerThread3.start();
                this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction(PAIRING_REQUEST);
                intentFilter2.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
                intentFilter2.setPriority(Integer.MAX_VALUE);
                try {
                    mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter2, null, this.broadcastHandler);
                    this.userCloseDevice = false;
                    BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
                    if (ConnectStateReceiverRegistered) {
                        try {
                            mContext.unregisterReceiver(bluetoothConnectStateRequest);
                            ConnectStateReceiverRegistered = false;
                        } catch (IllegalArgumentException unused5) {
                            BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--7--");
                        } catch (Exception unused6) {
                            BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--11--");
                        }
                        HandlerThread handlerThread4 = new HandlerThread("landibluetoothmangerbroadcastthreadconnect");
                        this.broadcastThreadConnect = handlerThread4;
                        handlerThread4.start();
                        this.broadcastHandlerConnect = new Handler(this.broadcastThreadConnect.getLooper());
                        IntentFilter intentFilter3 = new IntentFilter();
                        intentFilter3.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                        intentFilter3.setPriority(Integer.MAX_VALUE);
                        try {
                            mContext.registerReceiver(bluetoothConnectStateRequest, intentFilter3, null, this.broadcastHandlerConnect);
                            ConnectStateReceiverRegistered = true;
                            this.mSetupConnectionSuccess = false;
                            this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                            BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--cancelDiscovery");
                            this.mBtAdapter.cancelDiscovery();
                            BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                            if (this.needPair != 0) {
                                BluetoothLog.m114698w(DEBUG_TAG, "par file indicate this phone can not pair here.");
                                this.mSetupConnectionThread.setDaemon(true);
                                this.mSetupConnectionThread.start();
                                setDeviceState(1);
                            } else if (remoteDevice.getBondState() == 10) {
                                this.bondedLastTime = false;
                                try {
                                    if (ClsUtils.createBond(remoteDevice.getClass(), remoteDevice)) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--wait pair");
                                        boolean zBlock = this.mSetupBondCondition.block(40000L);
                                        this.mSetupBondCondition.close();
                                        this.mSetupBondCondition = null;
                                        if (remoteDevice.getBondState() == 12) {
                                            this.mSetupConnectionThread.setDaemon(true);
                                            this.mSetupConnectionThread.start();
                                            setDeviceState(1);
                                        } else {
                                            BluetoothLog.m114693d(DEBUG_TAG, "pairing=" + this.pairing + ",block ret=" + zBlock + ",creabBondCount=" + this.creabBondCount);
                                            boolean z11 = this.pairing;
                                            if (!z11 && !zBlock) {
                                                this.needPair_adjust = (short) 0;
                                                this.mSetupConnectionThread.setDaemon(true);
                                                this.mSetupConnectionThread.start();
                                                setDeviceState(1);
                                            } else {
                                                if (z11 || this.creabBondCount < 6) {
                                                    this.broadcastThread.quit();
                                                    try {
                                                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                                    } catch (IllegalArgumentException unused7) {
                                                        BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--1");
                                                    } catch (Exception unused8) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--13--");
                                                    }
                                                    HandlerThread handlerThread5 = this.broadcastThreadConnect;
                                                    if (handlerThread5 != null) {
                                                        handlerThread5.quit();
                                                        this.broadcastThreadConnect = null;
                                                    } else {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                                    }
                                                    try {
                                                        mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                        ConnectStateReceiverRegistered = false;
                                                    } catch (IllegalArgumentException unused9) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                                    } catch (Exception unused10) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--14--");
                                                    }
                                                    setDeviceState(0);
                                                    SetupConnectionThread setupConnectionThread = this.mSetupConnectionThread;
                                                    if (setupConnectionThread != null) {
                                                        setupConnectionThread.cancel();
                                                        try {
                                                            this.mSetupConnectionThread.interrupt();
                                                        } catch (Exception e12) {
                                                            BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e12);
                                                        }
                                                        this.mSetupConnectionThread = null;
                                                    }
                                                    try {
                                                        Thread.sleep(100L);
                                                    } catch (InterruptedException e13) {
                                                        e13.printStackTrace();
                                                    }
                                                    BluetoothLog.m114694e(DEBUG_TAG, "opendevice--pair timeout or pinCode wrong");
                                                    this.mSendingLock.unlock();
                                                    return -2;
                                                }
                                                this.needPair_adjust = (short) 0;
                                                this.mSetupConnectionThread.setDaemon(true);
                                                this.mSetupConnectionThread.start();
                                                setDeviceState(1);
                                            }
                                        }
                                    } else {
                                        BluetoothLog.m114694e(DEBUG_TAG, "ClsUtils.createBond fail.");
                                        this.mSetupConnectionThread.setDaemon(true);
                                        this.mSetupConnectionThread.start();
                                        setDeviceState(1);
                                    }
                                } catch (Exception e14) {
                                    e14.printStackTrace();
                                    BluetoothLog.m114694e(DEBUG_TAG, "Exception e--ClsUtils.createBond fail.");
                                    SetupConnectionThread setupConnectionThread2 = this.mSetupConnectionThread;
                                    if (setupConnectionThread2 == null) {
                                        BluetoothLog.m114694e(DEBUG_TAG, "mSetupConnectionThread=null--1--");
                                        this.broadcastThread.quit();
                                        try {
                                            mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                        } catch (IllegalArgumentException unused11) {
                                            BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--1");
                                        } catch (Exception unused12) {
                                            BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--13--");
                                        }
                                        HandlerThread handlerThread6 = this.broadcastThreadConnect;
                                        if (handlerThread6 != null) {
                                            handlerThread6.quit();
                                            this.broadcastThreadConnect = null;
                                        } else {
                                            BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                        }
                                        try {
                                            mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                            ConnectStateReceiverRegistered = false;
                                        } catch (IllegalArgumentException unused13) {
                                            BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                        } catch (Exception unused14) {
                                            BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--14--");
                                        }
                                        setDeviceState(0);
                                        SetupConnectionThread setupConnectionThread3 = this.mSetupConnectionThread;
                                        if (setupConnectionThread3 == null) {
                                            Thread.sleep(100L);
                                            BluetoothLog.m114694e(DEBUG_TAG, "opendevice--mSetupConnectionThread=null,return -2");
                                            this.mSendingLock.unlock();
                                            return -2;
                                        }
                                        setupConnectionThread3.cancel();
                                        try {
                                            this.mSetupConnectionThread.interrupt();
                                        } catch (Exception e15) {
                                            BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e15);
                                        }
                                        this.mSetupConnectionThread = null;
                                        try {
                                            Thread.sleep(100L);
                                        } catch (InterruptedException e16) {
                                            e16.printStackTrace();
                                        }
                                        BluetoothLog.m114694e(DEBUG_TAG, "opendevice--mSetupConnectionThread=null,return -2");
                                        this.mSendingLock.unlock();
                                        return -2;
                                    }
                                    setupConnectionThread2.setDaemon(true);
                                    this.mSetupConnectionThread.start();
                                    setDeviceState(1);
                                }
                            } else {
                                this.bondedLastTime = true;
                                BluetoothLog.m114698w(DEBUG_TAG, "bonded last time, connect directly");
                                this.mSetupConnectionThread.setDaemon(true);
                                this.mSetupConnectionThread.start();
                                setDeviceState(1);
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            this.mSetupConnectionCondition.block(60000L);
                            this.mSetupConnectionCondition.close();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            TestMode_notDelay = false;
                            this.broadcastThread.quit();
                            try {
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            } catch (IllegalArgumentException unused15) {
                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3");
                            } catch (Exception unused16) {
                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--15--");
                            }
                            if (!this.mSetupConnectionSuccess) {
                                if (this.isBreakOpenProcess) {
                                    BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed,beacuse user BreakOpenProcess--1");
                                    closeResourceInner();
                                    this.mSendingLock.unlock();
                                    return -2;
                                }
                                BluetoothLog.m114694e(DEBUG_TAG, "creat CtrlThread");
                                CtrlThread ctrlThread2 = new CtrlThread(this, ctrlThread);
                                this.mCtrlThread = ctrlThread2;
                                ctrlThread2.start();
                                BluetoothLog.m114694e(DEBUG_TAG, "creat UnpackDataThread");
                                UnpackDataThread unpackDataThread = new UnpackDataThread(this, objArr == true ? 1 : 0);
                                this.mUnpackDataThread = unpackDataThread;
                                unpackDataThread.start();
                                try {
                                    Thread.sleep(100L);
                                } catch (InterruptedException e17) {
                                    e17.printStackTrace();
                                }
                                this.mOpenState = true;
                                this.mSendingState = false;
                                this.mSetupConnectionThread = null;
                                setDeviceState(2);
                                BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth success");
                                this.mSendingLock.unlock();
                                return 0;
                            }
                            BluetoothLog.m114694e(DEBUG_TAG, "mSetupConnectionSuccess=" + this.mSetupConnectionSuccess);
                            HandlerThread handlerThread7 = this.broadcastThreadConnect;
                            if (handlerThread7 != null) {
                                handlerThread7.quit();
                                this.broadcastThreadConnect = null;
                            } else {
                                BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                            }
                            try {
                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                ConnectStateReceiverRegistered = false;
                            } catch (IllegalArgumentException unused17) {
                                BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                            } catch (Exception unused18) {
                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--16--");
                            }
                            this.openFailedReturned = true;
                            setDeviceState(0);
                            if (this.mSetupConnectionThread != null) {
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.7
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() throws InterruptedException, IOException {
                                        BluetoothManager.this.mSetupConnectionThread.cancel();
                                        BluetoothManager.this.mSetupThreadCancelCondition.open();
                                    }
                                }.start();
                                this.mSetupThreadCancelCondition.block(10000L);
                                this.mSetupThreadCancelCondition.close();
                                try {
                                    this.mSetupConnectionThread.interrupt();
                                } catch (Exception e18) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e18);
                                }
                                this.mSetupConnectionThread = null;
                                try {
                                    Thread.sleep(100L);
                                } catch (InterruptedException e19) {
                                    e19.printStackTrace();
                                }
                                BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed");
                                this.mSendingLock.unlock();
                                return jCurrentTimeMillis2 <= 59000 ? -3 : -2;
                            }
                            Thread.sleep(100L);
                            BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed");
                            this.mSendingLock.unlock();
                            if (jCurrentTimeMillis2 <= 59000) {
                            }
                        } catch (IllegalStateException e21) {
                            e21.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--3-1-");
                            this.broadcastThread.quit();
                            try {
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            } catch (IllegalArgumentException unused19) {
                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-1");
                            } catch (Exception unused20) {
                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--12--");
                            }
                            this.broadcastThreadConnect.quit();
                            this.mSendingLock.unlock();
                            return -2;
                        } catch (Exception e22) {
                            e22.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--5--");
                            this.broadcastThread.quit();
                            try {
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            } catch (IllegalArgumentException unused21) {
                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-1");
                            } catch (Exception unused22) {
                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--12--");
                            }
                            this.broadcastThreadConnect.quit();
                            this.mSendingLock.unlock();
                            return -2;
                        }
                    } else {
                        this.mSetupConnectionSuccess = false;
                        this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                        BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--cancelDiscovery");
                        this.mBtAdapter.cancelDiscovery();
                        BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                        if (this.needPair != 0) {
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        this.mSetupConnectionCondition.block(60000L);
                        this.mSetupConnectionCondition.close();
                        long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis3;
                        TestMode_notDelay = false;
                        this.broadcastThread.quit();
                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                        if (!this.mSetupConnectionSuccess) {
                        }
                    }
                } catch (IllegalStateException e23) {
                    e23.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--2-1-");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                } catch (Exception e24) {
                    e24.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--4--");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
            } catch (IllegalStateException e25) {
                e25.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--1-1-");
                handlerThread2.quit();
                this.mSendingLock.unlock();
                return -2;
            } catch (Exception e26) {
                e26.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--3--");
                handlerThread2.quit();
                this.mSendingLock.unlock();
                return -2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void stopCalibrate() {
        BluetoothLog.m114698w(DEBUG_TAG, "stopCalibrate()");
        this.isStopCalibrate = true;
    }

    private BluetoothManager(Context context) {
        this.mSendingLock = null;
        this.mOpenState = false;
        this.mSendingState = false;
        this.mSetupConnectionCondition = null;
        this.mShutDownCondition = null;
        this.mSetupThreadCancelCondition = null;
        this.mBluetoothCommParameter = null;
        this.mSendFrameBlockConditione = null;
        FrameState frameState = FrameState.STX;
        this.curUnpackState = frameState;
        this.rawDataList = new ArrayList<>();
        this.dataList = new ArrayList<>();
        this.commFrame = null;
        this.calcLRC = (byte) 0;
        this.unpackObjectLock_data = new Object();
        this.reconnectObjectLock = new Object();
        this.needWaitDataTimeout = true;
        this.isBreakOpenProcess = false;
        this.pairing = false;
        this.mDeviceState_temp = -1;
        this.sDeviceSearchListener = null;
        this.sBtDevMap = null;
        this.sOpenBluetoothSuccess = false;
        this.sOpenBluetoothCondition = null;
        this.sSearchDeviceContext = null;
        this.sSearchState = BluezSearchDeviceState.NOTSTART;
        this.mBluetoothAdapter = null;
        this.btaHandler = new bluetoothAdapterHandler(Looper.getMainLooper());
        this.btaObjectLock = new Object();
        this.btSearchHandler = new bluetoothSearchHandler(Looper.getMainLooper());
        this.btSearchObjectLock = new Object();
        this.sReceiver = new BroadcastReceiver() { // from class: com.landicorp.liu.comm.api.BluetoothManager.1
            @Override // android.content.BroadcastReceiver
            @SuppressLint({"NewApi"})
            public void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                BluezSearchDeviceState bluezSearchDeviceState = BluetoothManager.this.sSearchState;
                BluezSearchDeviceState bluezSearchDeviceState2 = BluezSearchDeviceState.START;
                if (bluezSearchDeviceState == bluezSearchDeviceState2 && "android.bluetooth.device.action.FOUND".equals(action)) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "find Device:" + bluetoothDevice.getName() + ",address:" + bluetoothDevice.getAddress());
                    int i11 = Build.VERSION.SDK_INT;
                    StringBuilder sb2 = new StringBuilder(" api level>=18,level=:");
                    sb2.append(i11);
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, sb2.toString());
                    int type = bluetoothDevice.getType();
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, " device type:" + type);
                    if (type != 0 && type != 1 && type != 3) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "isTestMode=" + BluetoothManager.isTestMode);
                        if (BluetoothManager.isTestMode) {
                            String str = "" + bluetoothDevice.getName() + "-LE-4.0";
                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "find Device:" + str + ",address:" + bluetoothDevice.getAddress());
                            if (!BluetoothManager.this.sBtDevMap.containsValue(bluetoothDevice.getAddress())) {
                                if (BluetoothManager.this.sDeviceSearchListener != null) {
                                    DeviceInfo deviceInfo = new DeviceInfo();
                                    deviceInfo.setDevChannel(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH);
                                    deviceInfo.setName(str);
                                    deviceInfo.setIdentifier(bluetoothDevice.getAddress());
                                    if (BluetoothManager.this.bondedDevices != null) {
                                        if (BluetoothManager.this.bondedDevices.contains(bluetoothDevice)) {
                                            deviceInfo.setBtPairedStatus(true);
                                            BluetoothLog.m114693d(BluetoothManager.DEBUG_TAG, "this device paired");
                                        } else {
                                            deviceInfo.setBtPairedStatus(false);
                                            BluetoothLog.m114693d(BluetoothManager.DEBUG_TAG, "this device not paired");
                                        }
                                    } else {
                                        BluetoothLog.m114693d(BluetoothManager.DEBUG_TAG, "bondedDevices=null");
                                    }
                                    BluetoothManager.this.sDeviceSearchListener.discoverOneDevice(deviceInfo);
                                    BluetoothManager.this.sBtDevMap.put(str, bluetoothDevice.getAddress());
                                    return;
                                }
                                return;
                            }
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "Repeat find Device:" + str);
                            return;
                        }
                        return;
                    }
                    if (!BluetoothManager.this.sBtDevMap.containsValue(bluetoothDevice.getAddress())) {
                        if (BluetoothManager.this.sDeviceSearchListener != null) {
                            DeviceInfo deviceInfo2 = new DeviceInfo();
                            deviceInfo2.setDevChannel(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH);
                            deviceInfo2.setName(bluetoothDevice.getName());
                            deviceInfo2.setIdentifier(bluetoothDevice.getAddress());
                            if (BluetoothManager.this.bondedDevices != null) {
                                if (BluetoothManager.this.bondedDevices.contains(bluetoothDevice)) {
                                    deviceInfo2.setBtPairedStatus(true);
                                    BluetoothLog.m114693d(BluetoothManager.DEBUG_TAG, "this device paired");
                                } else {
                                    deviceInfo2.setBtPairedStatus(false);
                                    BluetoothLog.m114693d(BluetoothManager.DEBUG_TAG, "this device not paired");
                                }
                            } else {
                                BluetoothLog.m114693d(BluetoothManager.DEBUG_TAG, "bondedDevices=null");
                            }
                            BluetoothManager.this.sDeviceSearchListener.discoverOneDevice(deviceInfo2);
                            BluetoothManager.this.sBtDevMap.put(bluetoothDevice.getName(), bluetoothDevice.getAddress());
                            return;
                        }
                        return;
                    }
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "Repeat find Device:" + bluetoothDevice.getName());
                    return;
                }
                if ("android.bluetooth.adapter.action.DISCOVERY_STARTED".equals(action)) {
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "start search!");
                    BluetoothManager.this.sSearchState = bluezSearchDeviceState2;
                    return;
                }
                if (BluetoothManager.this.sSearchState == bluezSearchDeviceState2 && "android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                    if (BluetoothManager.this.mScanTimeoutTimer != null) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "cancel mScanTimeoutTimer--11");
                        BluetoothManager.this.mScanTimeoutTimer.cancel();
                        BluetoothManager.this.mScanTimeoutTimer = null;
                    }
                    if (BluetoothManager.this.sSearchDeviceContext == null) {
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "BroadcastReceiver sReceiver()--sSearchDeviceContext==null");
                    } else {
                        try {
                            BluetoothManager.this.sSearchDeviceContext.unregisterReceiver(BluetoothManager.this.sReceiver);
                        } catch (IllegalArgumentException unused) {
                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "Receiver not registered--6--");
                        } catch (Exception unused2) {
                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "--unknown Exception catched--8--");
                        }
                    }
                    BluetoothManager.this.sSearchState = BluezSearchDeviceState.NOTSTART;
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BluetoothAdapter.ACTION_DISCOVERY_FINISHED! isSearchComplete:" + BluetoothManager.this.isSearchComplete);
                    if (BluetoothManager.this.sDeviceSearchListener != null && !BluetoothManager.this.isSearchComplete) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "complete search!");
                        BluetoothManager.this.isSearchComplete = true;
                        BluetoothManager.this.sDeviceSearchListener.discoverComplete();
                    }
                }
            }
        };
        this.sBluezStateReceiver = new BroadcastReceiver() { // from class: com.landicorp.liu.comm.api.BluetoothManager.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent.getAction().equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                    switch (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE)) {
                        case 10:
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "STATE_OFF");
                            break;
                        case 11:
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "STATE_TURNING_ON");
                            break;
                        case 12:
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "STATE_ON");
                            BluetoothManager.this.sOpenBluetoothSuccess = true;
                            BluetoothManager.this.sOpenBluetoothCondition.open();
                            break;
                        case 13:
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "STATE_TURNING_OFF");
                            break;
                    }
                }
            }
        };
        this.bluetoothPairingRequest = new BroadcastReceiver() { // from class: com.landicorp.liu.comm.api.BluetoothManager.4
            @Override // android.content.BroadcastReceiver
            @SuppressLint({"DefaultLocale"})
            public void onReceive(Context context2, Intent intent) throws InterruptedException {
                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "receive PairingRequest Broadcast:" + intent.getAction());
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                if (bluetoothDevice == null) {
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "device is null");
                    return;
                }
                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "BluetoothDevice=" + bluetoothDevice);
                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "btDeviceCmp=" + BluetoothManager.btDeviceCmp);
                if (BluetoothManager.btDeviceCmp == null) {
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "btDeviceCmp==null,user close, so exit");
                    return;
                }
                if (!BluetoothManager.btDeviceCmp.equals(bluetoothDevice)) {
                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "BluetoothDevice is not equal last,exit");
                    return;
                }
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BluetoothDevice equal last,coutinue...");
                if (!intent.getAction().equals(BluetoothManager.PAIRING_REQUEST)) {
                    if (intent.getAction().equals("android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "ACTION_BOND_STATE_CHANGED--device.getBondState()=" + bluetoothDevice.getBondState());
                        switch (bluetoothDevice.getBondState()) {
                            case 10:
                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_NONE--no bonded");
                                BluetoothManager.this.bondState = 10;
                                if (!BluetoothManager.this.isBreakOpenProcess) {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_NONE--no bonded--isBreakOpenProcess=" + BluetoothManager.this.isBreakOpenProcess);
                                    try {
                                        Thread.sleep(1000L);
                                    } catch (InterruptedException e11) {
                                        e11.printStackTrace();
                                    }
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_NONE--no bonded--pairing=" + BluetoothManager.this.pairing);
                                    if (!BluetoothManager.this.pairing) {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_NONE--no bonded--creatBondCount=" + BluetoothManager.this.creabBondCount);
                                        if (BluetoothManager.this.creabBondCount >= 6) {
                                            if (BluetoothManager.this.mSetupBondCondition != null) {
                                                BluetoothManager.this.mSetupBondCondition.open();
                                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_NONE--mSetupBondCondition.open");
                                                break;
                                            }
                                        } else {
                                            try {
                                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_NONE--no bonded--createBond again...");
                                                BluetoothManager.this.creabBondCount++;
                                                if (!ClsUtils.createBond(BluetoothManager.this.btDevice.getClass(), BluetoothManager.this.btDevice)) {
                                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "ClsUtils.createBond fail in bluetoothPairingRequest BroadcastReceiver()");
                                                    break;
                                                }
                                            } catch (Exception e12) {
                                                e12.printStackTrace();
                                                BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "BOND_NONE--no bonded--ClsUtils.createBond Exception e");
                                                return;
                                            }
                                        }
                                    } else {
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_NONE--no bonded--pairing, no createBond again");
                                        if (BluetoothManager.this.mSetupBondCondition != null) {
                                            BluetoothManager.this.mSetupBondCondition.open();
                                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_NONE--mSetupBondCondition.open");
                                            break;
                                        }
                                    }
                                } else {
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_NONE--no bonded--isBreakOpenProcess=" + BluetoothManager.this.isBreakOpenProcess);
                                    if (BluetoothManager.this.mSetupBondCondition != null) {
                                        BluetoothManager.this.mSetupBondCondition.open();
                                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_NONE--mSetupBondCondition.open");
                                        break;
                                    }
                                }
                                break;
                            case 11:
                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_BONDING--is bonding......");
                                BluetoothManager.this.bondState = 11;
                                break;
                            case 12:
                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_BONDED--finish bonding");
                                BluetoothManager.this.bondState = 12;
                                if (BluetoothManager.this.mSetupBondCondition != null) {
                                    BluetoothManager.this.mSetupBondCondition.open();
                                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "BOND_BONDED--mSetupBondCondition.open");
                                    break;
                                }
                                break;
                        }
                        return;
                    }
                    return;
                }
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "PairingRequest");
                BluetoothManager.this.pairing = true;
                int intExtra = intent.getIntExtra("android.bluetooth.device.extra.PAIRING_VARIANT", Integer.MIN_VALUE);
                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "Pair type=" + intExtra);
                if (intExtra == 2 || intExtra == 4) {
                    int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.PASSKEY", Integer.MIN_VALUE);
                    if (intExtra2 == Integer.MIN_VALUE) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "android.bluetooth.device.extra.PASSKEY--Invalid ConfirmationPasskey received");
                        int intExtra3 = intent.getIntExtra("android.bluetooth.device.extra.PAIRING_KEY", Integer.MIN_VALUE);
                        if (intExtra3 == Integer.MIN_VALUE) {
                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "android.bluetooth.device.extra.PAIRING_KEY--Invalid ConfirmationPasskey received");
                        } else {
                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "strPasskey=" + String.format("%06d", Integer.valueOf(intExtra3)));
                            if (BluetoothManager.passkeyCb != null) {
                                BluetoothManager.mPassKey = intExtra3;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.4.1
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        BluetoothManager.passkeyCb.onPasskey(BluetoothManager.mPassKey);
                                    }
                                }.start();
                            } else {
                                BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "passkeyCb=null");
                            }
                        }
                    } else {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "strPasskey=" + String.format("%06d", Integer.valueOf(intExtra2)));
                        if (BluetoothManager.passkeyCb != null) {
                            BluetoothManager.mPassKey = intExtra2;
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.4.2
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    BluetoothManager.passkeyCb.onPasskey(BluetoothManager.mPassKey);
                                }
                            }.start();
                        } else {
                            BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "passkeyCb=null");
                        }
                    }
                }
                try {
                    if (BluetoothManager.this.needSetpin) {
                        String str = BluetoothManager.this.pinCode;
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "needSetpin=true--user ready setpin");
                        if (intExtra == 0) {
                            if (ClsUtils.setPin(bluetoothDevice.getClass(), bluetoothDevice, str)) {
                                return;
                            }
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "setPin fail");
                            return;
                        }
                        if (intExtra == 1) {
                            if (ClsUtils.setPasskey(bluetoothDevice.getClass(), bluetoothDevice, str)) {
                                return;
                            }
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "setPasskey fail");
                            return;
                        }
                        if (intExtra == 2) {
                            if (ClsUtils.setPairingConfirmation(bluetoothDevice.getClass(), bluetoothDevice, true)) {
                                return;
                            }
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "setPairingConfirmation fail");
                            return;
                        } else if (intExtra == 3) {
                            if (ClsUtils.setPairingConfirmation(bluetoothDevice.getClass(), bluetoothDevice, true)) {
                                return;
                            }
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "setPairingConfirmation fail");
                            return;
                        } else {
                            if (intExtra != 4) {
                                if (intExtra != 5) {
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "Incorrect pairing type received");
                                    return;
                                } else {
                                    if (ClsUtils.setRemoteOutOfBandData(bluetoothDevice.getClass(), bluetoothDevice, str)) {
                                        return;
                                    }
                                    BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "setRemoteOutOfBandData fail");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    if (!BluetoothManager.this.defaultNeedSetpin) {
                        BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "defaultNeedSetpin=false--not setpin");
                        return;
                    }
                    String strSubstring = bluetoothDevice.getName().substring(bluetoothDevice.getName().length() - 4);
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "defaultNeedSetpin=true--ready setpin");
                    if (intExtra == 0) {
                        if (ClsUtils.setPin(bluetoothDevice.getClass(), bluetoothDevice, strSubstring)) {
                            return;
                        }
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "setPin fail");
                        return;
                    }
                    if (intExtra == 1) {
                        if (ClsUtils.setPasskey(bluetoothDevice.getClass(), bluetoothDevice, strSubstring)) {
                            return;
                        }
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "setPasskey fail");
                        return;
                    }
                    if (intExtra == 2) {
                        if (ClsUtils.setPairingConfirmation(bluetoothDevice.getClass(), bluetoothDevice, true)) {
                            return;
                        }
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "setPairingConfirmation fail");
                    } else if (intExtra == 3) {
                        if (ClsUtils.setPairingConfirmation(bluetoothDevice.getClass(), bluetoothDevice, true)) {
                            return;
                        }
                        BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "setPairingConfirmation fail");
                    } else if (intExtra != 4) {
                        if (intExtra != 5) {
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "Incorrect pairing type received");
                        } else {
                            if (ClsUtils.setRemoteOutOfBandData(bluetoothDevice.getClass(), bluetoothDevice, strSubstring)) {
                                return;
                            }
                            BluetoothLog.m114694e(BluetoothManager.DEBUG_TAG, "setRemoteOutOfBandData fail");
                        }
                    }
                } catch (Exception e13) {
                    BluetoothLog.m114698w(BluetoothManager.DEBUG_TAG, "PAIRING failed");
                    e13.printStackTrace();
                }
            }
        };
        this.SECTOR_SIZE = 4096;
        this.BULK_SIZE = 2048;
        this.DOWNLOAD_VENDOR_LANDI = 0;
        this.DOWNLOAD_VENDOR_NEWLAND = 1;
        this.downloadVendor = 0;
        this.dataArray = new ArrayList();
        this.mDownLoadCondition = null;
        this.downloadRcvData = new byte[512];
        this.downloadRcvLen = 0;
        this.downloadFlag = false;
        this.downloadSendFramFlag = false;
        this.dlCallback = null;
        this.dlCallback_temp = null;
        this.AllFileTotalFrame = 0;
        this.currentDownloadFrame = 0;
        this.isUnsFileDownload = false;
        this.tempValue1 = 0;
        this.tempValue2 = 0;
        this.bDownloadSuspend = false;
        this.bDownloadClear = false;
        this.downloadFinishData = new byte[]{96, 85, 85, 85, 85};
        this.mDownloadState = DownLoadState.DOWNLOAD_START;
        this.frameLength = (short) 0;
        this.frameNumber = 0;
        this.mCpCallback = null;
        this.mCpCallbackInfo = null;
        this.mCpCallbackProgress = 0.0d;
        this.mCpCallbackSum = 0.0d;
        this.mBluetoothCommParam = null;
        this.isCalibrating = false;
        this.isStopCalibrate = false;
        Log.w(DEBUG_TAG, "BluetoothManager version=" + libManagerVersion);
        mContext = context;
        this.mSendingLock = new ReentrantLock();
        this.sOpenBluetoothCondition = new ConditionVariable();
        this.mSetupConnectionCondition = new ConditionVariable();
        this.mSetupThreadCancelCondition = new ConditionVariable();
        this.mShutDownCondition = new ConditionVariable();
        this.sOpenBluetoothSuccess = false;
        this.mOpenState = false;
        this.mSendingState = false;
        this.curUnpackState = frameState;
        this.rawDataList.clear();
        this.dataList.clear();
        this.calcLRC = (byte) 0;
        this.mBluetoothCommParameter = (BluetoothCommParam) new CommParamLoader("bluetooth").LoadFromResource(PATH_RESOURCE_STRING);
        BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL + ",rfCommMethod=" + ((int) this.mBluetoothCommParameter.XCP_getRfCommMethod()) + ",SleepTime=" + ((int) this.mBluetoothCommParameter.XCP_getSleepTime()) + ",needPair=" + ((int) this.mBluetoothCommParameter.XCP_getNeedPair()));
        this.mSendFrameBlockConditione = new ConditionVariable();
        try {
            byte bNextInt = (byte) (new Random(256L).nextInt() % 256);
            BluetoothLog.m114698w(DEBUG_TAG, "creator fun--framNum =" + ((int) bNextInt));
            FrameUtil.init(2048, (short) bNextInt, (short) 0, (byte) 1);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
            return;
        }
        synchronized (this.btaObjectLock) {
            this.btaHandler.obtainMessage(1).sendToTarget();
            try {
                this.btaObjectLock.wait();
            } catch (InterruptedException e12) {
                e12.printStackTrace();
            }
        }
    }

    public void newDownload(String str, DownloadCallback downloadCallback, ManufacturerType manufacturerType) throws IOException {
        BluetoothLog.m114698w(DEBUG_TAG, "newDownload, ManufacturerType=" + manufacturerType);
        this.bDownloadClear = true;
        downLoad(str, downloadCallback, manufacturerType);
        this.bDownloadClear = false;
    }

    public static BluetoothManager getInstance() {
        BluetoothLog.m114698w(DEBUG_TAG, "getInstance() begin!");
        Log.w(DEBUG_TAG, "BluetoothManager version=" + libManagerVersion);
        BluetoothManager bluetoothManager = mBtCommManager;
        if (bluetoothManager == null) {
            return null;
        }
        return bluetoothManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0de9  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0e1f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void downLoad_old(byte[] bArr, DownloadCallback downloadCallback) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str;
        this.dlCallback_temp = downloadCallback;
        boolean z11 = true;
        if (!this.mOpenState) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + " Device is not open");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.66
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback_temp != null) {
                        BluetoothManager.this.dlCallback_temp.onDownloadError(-6);
                    }
                }
            }.start();
            return;
        }
        this.dlCallback = downloadCallback;
        this.downloadFlag = true;
        this.mDownloadState = DownLoadState.DOWNLOAD_START;
        this.needWaitDataTimeout = false;
        this.downloadSendFramFlag = false;
        this.downloadRcvLen = 0;
        int i18 = 0;
        while (true) {
            byte[] bArr2 = this.downloadRcvData;
            if (i18 >= bArr2.length) {
                break;
            }
            bArr2[i18] = 0;
            i18++;
        }
        int length = bArr.length;
        byte[] bArr3 = new byte[16];
        int i19 = this.downloadVendor;
        int i21 = 6;
        int i22 = 5;
        if (i19 == 0) {
            for (int i23 = 0; i23 < 16; i23++) {
                bArr3[i23] = bArr[i23];
            }
            try {
                String str2 = new String(bArr3, new String("UTF-8"));
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "fileTypeString=" + str2);
                if (str2.contains("CTRL")) {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is CTRL file");
                    i11 = 0;
                } else if (str2.contains("USER")) {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is USER file");
                    i11 = 1;
                } else if (str2.contains("PAR")) {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is PARA file");
                    i11 = 2;
                } else if (str2.contains("LANDI-UNS")) {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is UNS file");
                    i11 = 3;
                } else if (str2.contains("FONT")) {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is FONT file");
                    i11 = 4;
                } else if (str2.contains("USCFG")) {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is USCFG file");
                    i11 = 5;
                } else if (str2.contains("DBCFG")) {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is DBCFG file");
                    i11 = 6;
                } else if (str2.contains("PMPT")) {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is PROMPT file");
                    i11 = 7;
                } else if (str2.contains("BTFW")) {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is BTFW file");
                    i11 = 8;
                } else if (str2.contains("GM")) {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is GM file");
                    i11 = 9;
                } else {
                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "no surport type, set type=NO_SUPPORT, then download it to mPOS directly");
                    i11 = 51;
                }
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "download:UnsupportedEncodingException");
            }
        } else {
            i11 = i19 == 1 ? 50 : -1;
        }
        if (i11 == 3) {
            this.isUnsFileDownload = true;
            byte b11 = bArr[16];
            byte b12 = bArr[17];
            i12 = (bArr[18] & 255) + ((bArr[19] * 256) & 65280);
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "rawFileData[16]=" + ((int) bArr[16]) + ",rawFileData[17]=" + ((int) bArr[17]) + ",rawFileData[18]=" + ((int) bArr[18]) + ",rawFileData[19]=" + ((int) bArr[19]));
            StringBuilder sb2 = new StringBuilder(String.valueOf(Util.getMethodLine()));
            sb2.append("((int)rawFileData[18])&0xff=");
            sb2.append(bArr[18] & 255);
            BluetoothLog.m114698w(DEBUG_TAG, sb2.toString());
            StringBuilder sb3 = new StringBuilder(String.valueOf(Util.getMethodLine()));
            sb3.append("fileNum=");
            sb3.append(i12);
            BluetoothLog.m114698w(DEBUG_TAG, sb3.toString());
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "uns_CRC16_hi=" + ((int) b12) + ",uns_CRC16_low=" + ((int) b11));
            byte[] bArr4 = new byte[length + (-18)];
            int i24 = 18;
            while (i24 < length) {
                bArr4[i24 - 18] = bArr[i24];
                i24++;
                z11 = true;
                i21 = 6;
                i22 = 5;
            }
            short crc = new CRC16().getCrc(bArr4);
            byte b13 = (byte) (crc & 255);
            byte b14 = (byte) ((crc >> 8) & 255);
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "cac_uns_CRC16_hi=" + (b14 & 255) + ",cac_uns_CRC16_low=" + (b13 & 255) + ",cac_uns_CRC16=" + (crc & C35467d2.f133506d));
            if (b13 == b11 && b14 == b12) {
                this.AllFileTotalFrame = 0;
                this.currentDownloadFrame = 0;
                int i25 = 0;
                while (i25 < i12) {
                    int i26 = i25 * 32;
                    int i27 = ((bArr[i26 + 131] * 16777216) & (-16777216)) + ((bArr[i26 + 130] * 65536) & 16711680) + ((bArr[i26 + InterfaceC32369r.f125233q0] * 256) & 65280) + (bArr[i26 + 128] & 255);
                    int i28 = ((bArr[i26 + 135] * 16777216) & (-16777216)) + ((bArr[i26 + 134] * 65536) & 16711680) + ((bArr[i26 + 133] * 256) & 65280) + (bArr[i26 + InterfaceC32369r.f125242t0] & 255);
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",fileOffSet=" + i27 + ",fileLen=" + i28);
                    for (int i29 = 0; i29 < 16; i29++) {
                        bArr3[i29] = bArr[i29 + i27];
                    }
                    try {
                        String str3 = new String(bArr3, new String("UTF-8"));
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",fileTypeString=" + str3);
                        if (str3.contains("CTRL")) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",file is CTRL file");
                        } else if (str3.contains("USER")) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",file is USER file");
                        } else if (str3.contains("PAR")) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",file is PARA file");
                            if (i28 > 8192) {
                                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",PARA file--fileLen=" + i28 + ",set it to 8192");
                                i28 = 8192;
                            } else {
                                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",PARA file--fileLen=" + i28);
                            }
                        } else if (str3.contains("FONT")) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",file is FONT file");
                        } else if (str3.contains("USCFG")) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",file is USCFG file");
                        } else if (str3.contains("DBCFG")) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",file is DBCFG file");
                        } else if (str3.contains("PMPT")) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",file is PROMPT file");
                        } else if (str3.contains("BTFW")) {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",file is BTFW file");
                        } else {
                            if (!str3.contains("GM")) {
                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",no surport type--0");
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.68
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (BluetoothManager.this.dlCallback != null) {
                                            BluetoothManager.this.dlCallback.onDownloadError(-2);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",file is GM file");
                        }
                    } catch (UnsupportedEncodingException e12) {
                        e12.printStackTrace();
                        BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=0,UnsupportedEncodingException--11");
                    }
                    int i31 = (i28 + EventType.ALL) / 4096;
                    this.AllFileTotalFrame += i31;
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i25 + ",fileLen=" + i28 + ",singleFileTotalFrame=" + i31);
                    i25++;
                    z11 = true;
                    i21 = 6;
                    i22 = 5;
                }
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "AllFileTotalFrame=" + this.AllFileTotalFrame);
                this.dataArray.clear();
                this.dataArray.add(Byte.valueOf(ISO7816.INS_MANAGE_CHANNEL));
                this.dataArray.add(Byte.valueOf(b12));
                this.dataArray.add(Byte.valueOf(b11));
                this.downloadSendFramFlag = z11;
                this.needWaitDataTimeout = false;
                if (downloadSendData(this.dataArray, 1000L) < 0) {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = z11;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.69
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            if (BluetoothManager.this.dlCallback != null) {
                                BluetoothManager.this.dlCallback.onDownloadError(-3);
                            }
                        }
                    }.start();
                    return;
                }
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                this.mDownLoadCondition.block(10000L);
                this.mDownLoadCondition.close();
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
                if (this.mDownloadState != DownLoadState.DOWNLOAD_SEND_OK) {
                    int i32 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
                    if (i32 == i22) {
                        BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT");
                        this.dataArray.clear();
                        this.downloadFlag = false;
                        this.downloadSendFramFlag = false;
                        this.downloadRcvLen = 0;
                        this.needWaitDataTimeout = z11;
                        this.mDownloadState = DownLoadState.DOWNLOAD_END;
                        return;
                    }
                    if (i32 != i21) {
                        BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR");
                        this.dataArray.clear();
                        this.downloadFlag = false;
                        this.downloadSendFramFlag = false;
                        this.downloadRcvLen = 0;
                        this.needWaitDataTimeout = z11;
                        this.mDownloadState = DownLoadState.DOWNLOAD_END;
                        return;
                    }
                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = z11;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    return;
                }
                i13 = 0;
                while (i13 < i12) {
                    int i33 = i13 * 32;
                    int i34 = ((bArr[i33 + 131] * 16777216) & (-16777216)) + ((bArr[i33 + 130] * 65536) & 16711680) + ((bArr[i33 + InterfaceC32369r.f125233q0] * 256) & 65280) + (bArr[i33 + 128] & 255);
                    int i35 = ((bArr[i33 + 135] * 16777216) & (-16777216)) + ((bArr[i33 + 134] * 65536) & 16711680) + ((bArr[i33 + 133] * 256) & 65280) + (bArr[i33 + InterfaceC32369r.f125242t0] & 255);
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",fileOffSet=" + i34 + ",fileLen=" + i35);
                    byte[] bArr5 = new byte[i35];
                    for (int i36 = i34; i36 < i34 + i35; i36++) {
                        bArr5[i36 - i34] = bArr[i36];
                    }
                    for (int i37 = 0; i37 < 16; i37++) {
                        bArr3[i37] = bArr5[i37];
                    }
                    try {
                        str = new String(bArr3, new String("UTF-8"));
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",fileTypeString=" + str);
                    } catch (UnsupportedEncodingException e13) {
                        e = e13;
                        i15 = -1;
                    }
                    if (str.contains("CTRL")) {
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",file is CTRL file");
                        i16 = 0;
                    } else if (str.contains("USER")) {
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",file is USER file");
                        i16 = 1;
                    } else if (str.contains("PAR")) {
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",file is PARA file");
                        if (i35 > 8192) {
                            try {
                                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",PARA file--fileLen=" + i35 + ",set it to 8192");
                                i16 = 2;
                                i17 = 2;
                                i35 = 8192;
                            } catch (UnsupportedEncodingException e14) {
                                e = e14;
                                i15 = 2;
                                e.printStackTrace();
                                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",UnsupportedEncodingException--11");
                                i16 = i15;
                                i17 = 2;
                                if (i16 == i17) {
                                }
                            }
                            if (i16 == i17) {
                                byte[] bArr6 = new byte[i35];
                                for (int i38 = 0; i38 < i35; i38++) {
                                    bArr6[i38] = bArr5[i38];
                                }
                                if (downLoadSingleFile(bArr6, i16, i35) != 0) {
                                    break;
                                }
                                this.currentDownloadFrame += (i35 + EventType.ALL) / 4096;
                                i13++;
                            } else {
                                if (downLoadSingleFile(bArr5, i16, i35) != 0) {
                                    break;
                                }
                                this.currentDownloadFrame += (i35 + EventType.ALL) / 4096;
                                i13++;
                            }
                        } else {
                            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",PARA file--fileLen=" + i35);
                            i16 = 2;
                        }
                    } else if (str.contains("FONT")) {
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",file is FONT file");
                        i16 = 4;
                    } else if (str.contains("USCFG")) {
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",file is USCFG file");
                        i16 = 5;
                    } else if (str.contains("DBCFG")) {
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",file is DBCFG file");
                        i16 = 6;
                    } else if (str.contains("PMPT")) {
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",file is PROMPT file");
                        i16 = 7;
                    } else if (str.contains("BTFW")) {
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",file is BTFW file");
                        i16 = 8;
                    } else {
                        if (!str.contains("GM")) {
                            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",no surport type--0");
                            this.dataArray.clear();
                            this.downloadFlag = false;
                            this.downloadSendFramFlag = false;
                            this.downloadRcvLen = 0;
                            this.needWaitDataTimeout = z11;
                            this.mDownloadState = DownLoadState.DOWNLOAD_END;
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.70
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (BluetoothManager.this.dlCallback != null) {
                                        BluetoothManager.this.dlCallback.onDownloadError(-2);
                                    }
                                }
                            }.start();
                            return;
                        }
                        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i13 + ",file is GM file");
                        i16 = 9;
                    }
                    i17 = 2;
                    if (i16 == i17) {
                    }
                }
            } else {
                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "uns CRC wrong");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.67
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (BluetoothManager.this.dlCallback != null) {
                            BluetoothManager.this.dlCallback.onDownloadError(-13);
                        }
                    }
                }.start();
                return;
            }
        } else {
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + " not uns file");
            short crc2 = new CRC16().getCrc(bArr);
            byte b15 = (byte) (crc2 & 255);
            byte b16 = (byte) ((crc2 >> 8) & 255);
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "0x70+crc-- data_CRC16 = " + (crc2 & C35467d2.f133506d) + ",data_CRC16_hi=" + (b16 & 255) + ",data_CRC16_low=" + (b15 & 255));
            this.dataArray.clear();
            this.dataArray.add(Byte.valueOf(ISO7816.INS_MANAGE_CHANNEL));
            this.dataArray.add(Byte.valueOf(b16));
            this.dataArray.add(Byte.valueOf(b15));
            this.downloadSendFramFlag = true;
            this.needWaitDataTimeout = false;
            if (downloadSendData(this.dataArray, 1000L) < 0) {
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed-");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.71
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (BluetoothManager.this.dlCallback != null) {
                            BluetoothManager.this.dlCallback.onDownloadError(-3);
                        }
                    }
                }.start();
                return;
            }
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
            this.mDownLoadCondition.block(10000L);
            this.mDownLoadCondition.close();
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
            if (this.mDownloadState != DownLoadState.DOWNLOAD_SEND_OK) {
                int i39 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
                if (i39 == 5) {
                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = true;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    return;
                }
                if (i39 != 6) {
                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = true;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    return;
                }
                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                return;
            }
            this.currentDownloadFrame = 0;
            this.isUnsFileDownload = false;
            if (i11 == 2) {
                if (length > 8192) {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "PARA file--size=" + length + ",set it to 8192");
                    i14 = 8192;
                } else {
                    BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "PARA file--fileLen=" + length);
                    i14 = length;
                }
                this.AllFileTotalFrame = (i14 + EventType.ALL) / 4096;
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "AllFileTotalFrame=" + this.AllFileTotalFrame);
                byte[] bArr7 = new byte[i14];
                for (int i41 = 0; i41 < i14; i41++) {
                    bArr7[i41] = bArr[i41];
                }
                if (downLoadSingleFile(bArr7, i11, i14) == 0) {
                    i12 = 1;
                    i13 = 1;
                } else {
                    i12 = 1;
                    i13 = 0;
                }
            } else {
                this.AllFileTotalFrame = (length + EventType.ALL) / 4096;
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "AllFileTotalFrame=" + this.AllFileTotalFrame);
                if (downLoadSingleFile(bArr, i11, length) == 0) {
                }
            }
        }
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "fileNum=" + i12 + ",i=" + i13);
        if (i13 == i12) {
            this.dataArray.clear();
            int i42 = 0;
            while (true) {
                byte[] bArr8 = this.downloadFinishData;
                if (i42 >= bArr8.length) {
                    break;
                }
                this.dataArray.add(Byte.valueOf(bArr8[i42]));
                i42++;
            }
            this.downloadSendFramFlag = true;
            this.needWaitDataTimeout = false;
            if (downloadSendData(this.dataArray, 1000L) < 0) {
                BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.72
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (BluetoothManager.this.dlCallback != null) {
                            BluetoothManager.this.dlCallback.onDownloadError(-100);
                        }
                    }
                }.start();
                return;
            }
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
            this.mDownLoadCondition.block(10000L);
            this.mDownLoadCondition.close();
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
            if (this.mDownloadState != DownLoadState.DOWNLOAD_SEND_OK) {
                int i43 = m114699xa897a1fe()[this.mDownloadState.ordinal()];
                if (i43 == 5) {
                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = true;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    return;
                }
                if (i43 != 6) {
                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = true;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    return;
                }
                BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                return;
            }
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "Download successful");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.73
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadComplete();
                    }
                }
            }.start();
            closeResource();
            return;
        }
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "Download failed--" + i13 + " files downloaded");
        this.dataArray.clear();
        this.downloadFlag = false;
        this.downloadSendFramFlag = false;
        this.downloadRcvLen = 0;
        this.needWaitDataTimeout = true;
        this.mDownloadState = DownLoadState.DOWNLOAD_END;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int exchangeData(List<Byte> list, long j11) throws IOException {
        this.mSendingLock.lock();
        BluetoothLog.m114694e(DEBUG_TAG, "exchange timeout:" + j11);
        if (!this.mOpenState) {
            BluetoothLog.m114694e(DEBUG_TAG, "exhangeData Device is not open");
            this.mSendingLock.unlock();
            return -2;
        }
        if (this.downloadFlag) {
            BluetoothLog.m114694e(DEBUG_TAG, "exchangeData： is downloading state,you cann't do anything ");
            this.mSendingLock.unlock();
            return -3;
        }
        if (this.mSendingState) {
            BluetoothLog.m114694e(DEBUG_TAG, "exchanging data,can't enter exchanging data");
            this.mSendingLock.unlock();
            return -1;
        }
        this.isExchanging = true;
        this.mTransferTimeStart = System.currentTimeMillis();
        BluetoothLog.m114698w(DEBUG_TAG, "Enter Sending!");
        this.mSendingState = true;
        setDeviceState(3);
        byte[] bArr = new byte[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            bArr[i11] = list.get(i11).byteValue();
        }
        this.mAckTimeout = ((list.size() / C34293a.f129747l) * 1000) + 2000;
        BluetoothLog.m114698w(DEBUG_TAG, "mAckTimeout = " + this.mAckTimeout);
        Timer timer = this.mWaitAckTimeoutTimer;
        WaitAckTimeoutTask waitAckTimeoutTask = null;
        Object[] objArr = 0;
        if (timer != null) {
            timer.cancel();
            this.mWaitAckTimeoutTimer = null;
        }
        Timer timer2 = new Timer();
        this.mWaitAckTimeoutTimer = timer2;
        timer2.schedule(new WaitAckTimeoutTask(this, waitAckTimeoutTask), this.mAckTimeout);
        long j12 = this.mAckTimeout;
        if (j11 > j12) {
            this.mDataTimeout = j11;
        } else {
            this.mDataTimeout = j12;
        }
        if (this.commMode == 0 && this.needWaitDataTimeout) {
            Timer timer3 = this.mWaitDataTimeoutTimer;
            if (timer3 != null) {
                timer3.cancel();
                this.mWaitDataTimeoutTimer = null;
            }
            Timer timer4 = new Timer();
            this.mWaitDataTimeoutTimer = timer4;
            timer4.schedule(new WaitDataTimeoutTask(this, objArr == true ? 1 : 0), this.mDataTimeout);
        }
        CommData commData = new CommData((byte) 68, list);
        this.commdata = commData;
        exchangeData(commData);
        this.mSendFrameBlockConditione.close();
        this.mSendingLock.unlock();
        BluetoothLog.m114698w(DEBUG_TAG, "mSendFrameBlockConditione block");
        this.mSendFrameBlockConditione.block();
        BluetoothLog.m114694e(DEBUG_TAG, "mSendFrameBlockConditione block and close...");
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int exchangeData(CommData commData) throws IOException {
        try {
            this.mExchangeThread.write(FrameUtil.PackBluetoothFrame(commData).toByteArray());
            return 0;
        } catch (NullPointerException unused) {
            BluetoothLog.m114694e(DEBUG_TAG, "exchangeData(CommData commdata)--NullPointerException");
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.93
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws InterruptedException {
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    BluetoothManager.this.mSendFrameBlockConditione.open();
                    if (BluetoothManager.this.dlCallback != null) {
                        BluetoothManager.this.dlCallback.onDownloadError(-100);
                    }
                }
            }.start();
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:20:0x0046, B:21:0x0048, B:23:0x005d, B:24:0x0062, B:25:0x008a, B:27:0x008e, B:28:0x0093, B:30:0x0097, B:31:0x009c, B:33:0x00a0, B:34:0x00b0, B:36:0x00b4, B:37:0x00c4, B:39:0x00c8, B:40:0x00cd, B:44:0x00e7, B:43:0x00d2, B:45:0x00e9, B:47:0x00ed, B:48:0x00f2, B:50:0x0103, B:53:0x0114, B:57:0x011c, B:59:0x0125, B:61:0x0134, B:63:0x014f, B:67:0x016c, B:69:0x0175, B:70:0x0194, B:72:0x01a3, B:73:0x01b3, B:77:0x01e9, B:80:0x01ee, B:81:0x01f1, B:65:0x0159, B:66:0x0163, B:60:0x012b, B:56:0x0119, B:51:0x010b, B:15:0x0032), top: B:90:0x0001, inners: #1, #3, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0103 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:20:0x0046, B:21:0x0048, B:23:0x005d, B:24:0x0062, B:25:0x008a, B:27:0x008e, B:28:0x0093, B:30:0x0097, B:31:0x009c, B:33:0x00a0, B:34:0x00b0, B:36:0x00b4, B:37:0x00c4, B:39:0x00c8, B:40:0x00cd, B:44:0x00e7, B:43:0x00d2, B:45:0x00e9, B:47:0x00ed, B:48:0x00f2, B:50:0x0103, B:53:0x0114, B:57:0x011c, B:59:0x0125, B:61:0x0134, B:63:0x014f, B:67:0x016c, B:69:0x0175, B:70:0x0194, B:72:0x01a3, B:73:0x01b3, B:77:0x01e9, B:80:0x01ee, B:81:0x01f1, B:65:0x0159, B:66:0x0163, B:60:0x012b, B:56:0x0119, B:51:0x010b, B:15:0x0032), top: B:90:0x0001, inners: #1, #3, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010b A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:20:0x0046, B:21:0x0048, B:23:0x005d, B:24:0x0062, B:25:0x008a, B:27:0x008e, B:28:0x0093, B:30:0x0097, B:31:0x009c, B:33:0x00a0, B:34:0x00b0, B:36:0x00b4, B:37:0x00c4, B:39:0x00c8, B:40:0x00cd, B:44:0x00e7, B:43:0x00d2, B:45:0x00e9, B:47:0x00ed, B:48:0x00f2, B:50:0x0103, B:53:0x0114, B:57:0x011c, B:59:0x0125, B:61:0x0134, B:63:0x014f, B:67:0x016c, B:69:0x0175, B:70:0x0194, B:72:0x01a3, B:73:0x01b3, B:77:0x01e9, B:80:0x01ee, B:81:0x01f1, B:65:0x0159, B:66:0x0163, B:60:0x012b, B:56:0x0119, B:51:0x010b, B:15:0x0032), top: B:90:0x0001, inners: #1, #3, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0125 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:20:0x0046, B:21:0x0048, B:23:0x005d, B:24:0x0062, B:25:0x008a, B:27:0x008e, B:28:0x0093, B:30:0x0097, B:31:0x009c, B:33:0x00a0, B:34:0x00b0, B:36:0x00b4, B:37:0x00c4, B:39:0x00c8, B:40:0x00cd, B:44:0x00e7, B:43:0x00d2, B:45:0x00e9, B:47:0x00ed, B:48:0x00f2, B:50:0x0103, B:53:0x0114, B:57:0x011c, B:59:0x0125, B:61:0x0134, B:63:0x014f, B:67:0x016c, B:69:0x0175, B:70:0x0194, B:72:0x01a3, B:73:0x01b3, B:77:0x01e9, B:80:0x01ee, B:81:0x01f1, B:65:0x0159, B:66:0x0163, B:60:0x012b, B:56:0x0119, B:51:0x010b, B:15:0x0032), top: B:90:0x0001, inners: #1, #3, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012b A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:20:0x0046, B:21:0x0048, B:23:0x005d, B:24:0x0062, B:25:0x008a, B:27:0x008e, B:28:0x0093, B:30:0x0097, B:31:0x009c, B:33:0x00a0, B:34:0x00b0, B:36:0x00b4, B:37:0x00c4, B:39:0x00c8, B:40:0x00cd, B:44:0x00e7, B:43:0x00d2, B:45:0x00e9, B:47:0x00ed, B:48:0x00f2, B:50:0x0103, B:53:0x0114, B:57:0x011c, B:59:0x0125, B:61:0x0134, B:63:0x014f, B:67:0x016c, B:69:0x0175, B:70:0x0194, B:72:0x01a3, B:73:0x01b3, B:77:0x01e9, B:80:0x01ee, B:81:0x01f1, B:65:0x0159, B:66:0x0163, B:60:0x012b, B:56:0x0119, B:51:0x010b, B:15:0x0032), top: B:90:0x0001, inners: #1, #3, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016c A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:20:0x0046, B:21:0x0048, B:23:0x005d, B:24:0x0062, B:25:0x008a, B:27:0x008e, B:28:0x0093, B:30:0x0097, B:31:0x009c, B:33:0x00a0, B:34:0x00b0, B:36:0x00b4, B:37:0x00c4, B:39:0x00c8, B:40:0x00cd, B:44:0x00e7, B:43:0x00d2, B:45:0x00e9, B:47:0x00ed, B:48:0x00f2, B:50:0x0103, B:53:0x0114, B:57:0x011c, B:59:0x0125, B:61:0x0134, B:63:0x014f, B:67:0x016c, B:69:0x0175, B:70:0x0194, B:72:0x01a3, B:73:0x01b3, B:77:0x01e9, B:80:0x01ee, B:81:0x01f1, B:65:0x0159, B:66:0x0163, B:60:0x012b, B:56:0x0119, B:51:0x010b, B:15:0x0032), top: B:90:0x0001, inners: #1, #3, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0175 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:20:0x0046, B:21:0x0048, B:23:0x005d, B:24:0x0062, B:25:0x008a, B:27:0x008e, B:28:0x0093, B:30:0x0097, B:31:0x009c, B:33:0x00a0, B:34:0x00b0, B:36:0x00b4, B:37:0x00c4, B:39:0x00c8, B:40:0x00cd, B:44:0x00e7, B:43:0x00d2, B:45:0x00e9, B:47:0x00ed, B:48:0x00f2, B:50:0x0103, B:53:0x0114, B:57:0x011c, B:59:0x0125, B:61:0x0134, B:63:0x014f, B:67:0x016c, B:69:0x0175, B:70:0x0194, B:72:0x01a3, B:73:0x01b3, B:77:0x01e9, B:80:0x01ee, B:81:0x01f1, B:65:0x0159, B:66:0x0163, B:60:0x012b, B:56:0x0119, B:51:0x010b, B:15:0x0032), top: B:90:0x0001, inners: #1, #3, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a3 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x0042, B:20:0x0046, B:21:0x0048, B:23:0x005d, B:24:0x0062, B:25:0x008a, B:27:0x008e, B:28:0x0093, B:30:0x0097, B:31:0x009c, B:33:0x00a0, B:34:0x00b0, B:36:0x00b4, B:37:0x00c4, B:39:0x00c8, B:40:0x00cd, B:44:0x00e7, B:43:0x00d2, B:45:0x00e9, B:47:0x00ed, B:48:0x00f2, B:50:0x0103, B:53:0x0114, B:57:0x011c, B:59:0x0125, B:61:0x0134, B:63:0x014f, B:67:0x016c, B:69:0x0175, B:70:0x0194, B:72:0x01a3, B:73:0x01b3, B:77:0x01e9, B:80:0x01ee, B:81:0x01f1, B:65:0x0159, B:66:0x0163, B:60:0x012b, B:56:0x0119, B:51:0x010b, B:15:0x0032), top: B:90:0x0001, inners: #1, #3, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void closeDevice(boolean z11) {
        ExchangeThread exchangeThread;
        HandlerThread handlerThread;
        this.mSendingLock.lock();
        if (!this.mOpenState) {
            BluetoothLog.m114698w(DEBUG_TAG, "closeDevice(boolean needShutDown)--not open");
            this.mSendingLock.unlock();
            return;
        }
        BluetoothLog.m114694e(DEBUG_TAG, "closing device");
        closeDevice = true;
        this.userCloseDevice = true;
        try {
            Thread.sleep(20L);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        this.reconnected = false;
        this.mSendFrameBlockConditione.open();
        WaitAckTimeoutTask waitAckTimeoutTask = null;
        if (z11) {
            if (this.isExchanging) {
                this.isExchanging = false;
            }
            setDeviceState(6);
            this.mSendingState = true;
            this.mShutDownCount = 0;
            CommData commData = new CommData((byte) 83, null);
            this.mAckTimeout = 1000L;
            Timer timer = this.mWaitAckTimeoutTimer;
            if (timer != null) {
                timer.cancel();
                this.mWaitAckTimeoutTimer = null;
            }
            Timer timer2 = new Timer();
            this.mWaitAckTimeoutTimer = timer2;
            timer2.schedule(new WaitAckTimeoutTask(this, waitAckTimeoutTask), this.mAckTimeout);
            exchangeData(commData);
            this.mSendingLock.unlock();
            this.mShutDownCondition.block();
            this.mShutDownCondition.close();
            this.mSendingLock.lock();
        }
        Timer timer3 = this.mWaitDataTimeoutTimer;
        if (timer3 != null) {
            timer3.cancel();
            this.mWaitDataTimeoutTimer = null;
        }
        Timer timer4 = this.mWaitAckTimeoutTimer;
        if (timer4 != null) {
            timer4.cancel();
            this.mWaitAckTimeoutTimer = null;
        }
        Handler handler = mCtrlHandler;
        if (handler != null) {
            handler.removeMessages(0);
            mCtrlHandler.getLooper().quit();
            mCtrlHandler = null;
            this.mCtrlThread = null;
        }
        Handler handler2 = this.mUnpackDataHandler;
        if (handler2 != null) {
            handler2.removeMessages(0);
            this.mUnpackDataHandler.getLooper().quit();
            this.mUnpackDataHandler = null;
            this.mUnpackDataThread = null;
        }
        SetupConnectionThread setupConnectionThread = this.mSetupConnectionThread;
        if (setupConnectionThread != null) {
            setupConnectionThread.cancel();
            try {
                this.mSetupConnectionThread.interrupt();
            } catch (Exception e12) {
                BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e12);
            }
            this.mSetupConnectionThread = null;
            exchangeThread = this.mExchangeThread;
            if (exchangeThread != null) {
                exchangeThread.cancel();
                this.mExchangeThread = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            BluetoothLog.m114698w(DEBUG_TAG, "close--wait ACL disconnect broadcast");
            if (bNoWaitAclDisconnectBroadcast) {
                mCloseDeviceCondition.block(3000L);
            } else {
                mCloseDeviceCondition.block(500L);
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e13) {
                e13.printStackTrace();
            }
            mCloseDeviceCondition.close();
            handlerThread = this.broadcastThreadConnect;
            if (handlerThread == null) {
                handlerThread.quit();
                this.broadcastThreadConnect = null;
            } else {
                BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
            }
            BluetoothLog.m114698w(DEBUG_TAG, "closeResource()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
            if (!ConnectStateReceiverRegistered) {
                try {
                    mContext.unregisterReceiver(bluetoothConnectStateRequest);
                    ConnectStateReceiverRegistered = false;
                } catch (IllegalArgumentException unused) {
                    BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--13--");
                } catch (Exception unused2) {
                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--56--");
                }
                this.needSetpin = false;
                resetOpenVar();
                if (this.downloadFlag) {
                    BluetoothLog.m114694e(DEBUG_TAG, "closeDevice:downloadFlag=true,reset it");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = true;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    this.mDownLoadCondition.open();
                }
                this.commMode = -1;
                this.isExchanging = false;
                this.mDeviceState_temp = -1;
                this.isreconnectOpen = false;
                btDeviceCmp = null;
                if (this.mScanTimeoutTimer != null) {
                    BluetoothLog.m114698w(DEBUG_TAG, "cancel mScanTimeoutTimer--8");
                    this.mScanTimeoutTimer.cancel();
                    this.mScanTimeoutTimer = null;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder("tempTime2=");
                sb2.append(jCurrentTimeMillis2);
                sb2.append(",tempTime1=");
                sb2.append(jCurrentTimeMillis);
                sb2.append(",tempTime2-tempTime1=");
                long j11 = jCurrentTimeMillis2 - jCurrentTimeMillis;
                sb2.append(j11);
                BluetoothLog.m114698w(DEBUG_TAG, sb2.toString());
                if (!bNoWaitAclDisconnectBroadcast && j11 < C23470c.f86893b) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e14) {
                        e14.printStackTrace();
                    }
                }
                bNoWaitAclDisconnectBroadcast = false;
                this.msocketLock = null;
                this.mSendingLock.unlock();
                BluetoothLog.m114698w(DEBUG_TAG, "closing device end");
                return;
            }
            this.needSetpin = false;
            resetOpenVar();
            if (this.downloadFlag) {
            }
            this.commMode = -1;
            this.isExchanging = false;
            this.mDeviceState_temp = -1;
            this.isreconnectOpen = false;
            btDeviceCmp = null;
            if (this.mScanTimeoutTimer != null) {
            }
            long jCurrentTimeMillis22 = System.currentTimeMillis();
            StringBuilder sb22 = new StringBuilder("tempTime2=");
            sb22.append(jCurrentTimeMillis22);
            sb22.append(",tempTime1=");
            sb22.append(jCurrentTimeMillis);
            sb22.append(",tempTime2-tempTime1=");
            long j112 = jCurrentTimeMillis22 - jCurrentTimeMillis;
            sb22.append(j112);
            BluetoothLog.m114698w(DEBUG_TAG, sb22.toString());
            if (!bNoWaitAclDisconnectBroadcast) {
                Thread.sleep(1000L);
            }
            bNoWaitAclDisconnectBroadcast = false;
            this.msocketLock = null;
            this.mSendingLock.unlock();
            BluetoothLog.m114698w(DEBUG_TAG, "closing device end");
            return;
        }
        exchangeThread = this.mExchangeThread;
        if (exchangeThread != null) {
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        BluetoothLog.m114698w(DEBUG_TAG, "close--wait ACL disconnect broadcast");
        if (bNoWaitAclDisconnectBroadcast) {
        }
        Thread.sleep(100L);
        mCloseDeviceCondition.close();
        handlerThread = this.broadcastThreadConnect;
        if (handlerThread == null) {
        }
        BluetoothLog.m114698w(DEBUG_TAG, "closeResource()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
        if (!ConnectStateReceiverRegistered) {
        }
    }

    public void downLoad(String str, DownloadCallback downloadCallback, ManufacturerType manufacturerType) throws IOException {
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad(path, dlCB, mType) begin");
        this.dlCallback_temp = downloadCallback;
        this.bDownloadSuspend = false;
        if (!this.mOpenState) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "Device is not open");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.20
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback_temp != null) {
                        BluetoothManager.this.dlCallback_temp.onDownloadError(-6);
                    }
                }
            }.start();
            return;
        }
        if (this.downloadFlag) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "is downloading state,you cann't download again");
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.21
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback_temp != null) {
                        BluetoothManager.this.dlCallback_temp.onDownloadError(-7);
                    }
                }
            }.start();
            return;
        }
        this.mDownLoadCondition = new ConditionVariable();
        this.dlCallback = downloadCallback;
        this.downloadFlag = true;
        this.mDownloadState = DownLoadState.DOWNLOAD_START;
        this.needWaitDataTimeout = false;
        this.downloadSendFramFlag = false;
        this.downloadRcvLen = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.downloadRcvData;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "filePath=" + str);
        if (this.bAbroadVersion) {
            return;
        }
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "bAbroadVersion=false,old protocal");
        downLoad_old(str, downloadCallback, manufacturerType);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void downLoad(String str, DownloadCallback downloadCallback, String str2) throws IOException {
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad(path, dlCB, hardcfg) begin");
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "filePath=" + str + ",hardcfg=" + str2);
        this.dlCallback_temp = downloadCallback;
        this.bDownloadSuspend = false;
        if (!this.mOpenState) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "Device is not open");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.22
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback_temp != null) {
                        BluetoothManager.this.dlCallback_temp.onDownloadError(-6);
                    }
                }
            }.start();
            return;
        }
        if (this.downloadFlag) {
            BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "is downloading state,you cann't download again");
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.23
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager.this.dlCallback_temp != null) {
                        BluetoothManager.this.dlCallback_temp.onDownloadError(-7);
                    }
                }
            }.start();
            return;
        }
        this.mDownLoadCondition = new ConditionVariable();
        this.dlCallback = downloadCallback;
        this.downloadFlag = true;
        if (!this.bAbroadVersion) {
            BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "bAbroadVersion=false,old protocal");
            downLoad_cfg(str, downloadCallback, str2);
            return;
        }
        BluetoothLog.m114698w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "no support");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02f6 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0091, B:19:0x00a1, B:20:0x00a3, B:23:0x00bc, B:25:0x00c2, B:28:0x00de, B:30:0x00f5, B:32:0x0114, B:36:0x011c, B:37:0x012b, B:39:0x0133, B:40:0x013c, B:44:0x0157, B:42:0x0144, B:43:0x014e, B:47:0x0161, B:48:0x016b, B:52:0x0186, B:54:0x018d, B:50:0x0173, B:51:0x017d, B:61:0x0198, B:64:0x01ae, B:35:0x0119, B:67:0x01c4, B:69:0x01cc, B:70:0x01da, B:71:0x020b, B:72:0x0214, B:74:0x0231, B:78:0x024e, B:79:0x0276, B:80:0x027f, B:85:0x0286, B:86:0x0297, B:90:0x02b2, B:88:0x029f, B:89:0x02a9, B:93:0x02be, B:94:0x02cf, B:98:0x02ea, B:96:0x02d7, B:97:0x02e1, B:101:0x02f6, B:103:0x0373, B:183:0x05a2, B:184:0x05bd, B:188:0x05d8, B:190:0x05dc, B:192:0x05e0, B:195:0x05f3, B:196:0x0619, B:200:0x0621, B:199:0x061e, B:203:0x063b, B:205:0x0656, B:207:0x0665, B:211:0x0682, B:213:0x068b, B:214:0x069f, B:218:0x06b9, B:217:0x06a4, B:219:0x06bb, B:223:0x06c3, B:222:0x06c0, B:209:0x066f, B:210:0x0679, B:206:0x065c, B:186:0x05c5, B:187:0x05cf, B:104:0x038b, B:106:0x0393, B:107:0x0395, B:109:0x039f, B:112:0x03ba, B:114:0x03db, B:115:0x03ea, B:118:0x041b, B:120:0x042e, B:122:0x0433, B:123:0x0444, B:124:0x0449, B:128:0x0464, B:130:0x0468, B:132:0x0477, B:136:0x0494, B:138:0x049b, B:139:0x04a0, B:143:0x04ba, B:142:0x04a5, B:144:0x04bc, B:148:0x04c4, B:147:0x04c1, B:134:0x0481, B:135:0x048b, B:131:0x046e, B:126:0x0451, B:127:0x045b, B:151:0x04d4, B:153:0x04e4, B:154:0x04f1, B:155:0x04ff, B:159:0x051a, B:161:0x051e, B:163:0x052d, B:167:0x054a, B:169:0x0551, B:170:0x0556, B:174:0x0570, B:173:0x055b, B:175:0x0572, B:179:0x057a, B:178:0x0577, B:165:0x0537, B:166:0x0541, B:162:0x0524, B:157:0x0507, B:158:0x0511, B:182:0x058a, B:76:0x023b, B:77:0x0245, B:234:0x06e0, B:237:0x06f8, B:242:0x0712, B:13:0x0045, B:15:0x0049, B:243:0x0713, B:21:0x00a4, B:22:0x00bb), top: B:267:0x0001, inners: #5, #8, #13, #15, #17, #18, #26, #27, #29, #30, #31, #37, #39, #38, #37, #36, #35, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0373 A[Catch: all -> 0x0012, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0091, B:19:0x00a1, B:20:0x00a3, B:23:0x00bc, B:25:0x00c2, B:28:0x00de, B:30:0x00f5, B:32:0x0114, B:36:0x011c, B:37:0x012b, B:39:0x0133, B:40:0x013c, B:44:0x0157, B:42:0x0144, B:43:0x014e, B:47:0x0161, B:48:0x016b, B:52:0x0186, B:54:0x018d, B:50:0x0173, B:51:0x017d, B:61:0x0198, B:64:0x01ae, B:35:0x0119, B:67:0x01c4, B:69:0x01cc, B:70:0x01da, B:71:0x020b, B:72:0x0214, B:74:0x0231, B:78:0x024e, B:79:0x0276, B:80:0x027f, B:85:0x0286, B:86:0x0297, B:90:0x02b2, B:88:0x029f, B:89:0x02a9, B:93:0x02be, B:94:0x02cf, B:98:0x02ea, B:96:0x02d7, B:97:0x02e1, B:101:0x02f6, B:103:0x0373, B:183:0x05a2, B:184:0x05bd, B:188:0x05d8, B:190:0x05dc, B:192:0x05e0, B:195:0x05f3, B:196:0x0619, B:200:0x0621, B:199:0x061e, B:203:0x063b, B:205:0x0656, B:207:0x0665, B:211:0x0682, B:213:0x068b, B:214:0x069f, B:218:0x06b9, B:217:0x06a4, B:219:0x06bb, B:223:0x06c3, B:222:0x06c0, B:209:0x066f, B:210:0x0679, B:206:0x065c, B:186:0x05c5, B:187:0x05cf, B:104:0x038b, B:106:0x0393, B:107:0x0395, B:109:0x039f, B:112:0x03ba, B:114:0x03db, B:115:0x03ea, B:118:0x041b, B:120:0x042e, B:122:0x0433, B:123:0x0444, B:124:0x0449, B:128:0x0464, B:130:0x0468, B:132:0x0477, B:136:0x0494, B:138:0x049b, B:139:0x04a0, B:143:0x04ba, B:142:0x04a5, B:144:0x04bc, B:148:0x04c4, B:147:0x04c1, B:134:0x0481, B:135:0x048b, B:131:0x046e, B:126:0x0451, B:127:0x045b, B:151:0x04d4, B:153:0x04e4, B:154:0x04f1, B:155:0x04ff, B:159:0x051a, B:161:0x051e, B:163:0x052d, B:167:0x054a, B:169:0x0551, B:170:0x0556, B:174:0x0570, B:173:0x055b, B:175:0x0572, B:179:0x057a, B:178:0x0577, B:165:0x0537, B:166:0x0541, B:162:0x0524, B:157:0x0507, B:158:0x0511, B:182:0x058a, B:76:0x023b, B:77:0x0245, B:234:0x06e0, B:237:0x06f8, B:242:0x0712, B:13:0x0045, B:15:0x0049, B:243:0x0713, B:21:0x00a4, B:22:0x00bb), top: B:267:0x0001, inners: #5, #8, #13, #15, #17, #18, #26, #27, #29, #30, #31, #37, #39, #38, #37, #36, #35, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x038b A[Catch: all -> 0x0012, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0091, B:19:0x00a1, B:20:0x00a3, B:23:0x00bc, B:25:0x00c2, B:28:0x00de, B:30:0x00f5, B:32:0x0114, B:36:0x011c, B:37:0x012b, B:39:0x0133, B:40:0x013c, B:44:0x0157, B:42:0x0144, B:43:0x014e, B:47:0x0161, B:48:0x016b, B:52:0x0186, B:54:0x018d, B:50:0x0173, B:51:0x017d, B:61:0x0198, B:64:0x01ae, B:35:0x0119, B:67:0x01c4, B:69:0x01cc, B:70:0x01da, B:71:0x020b, B:72:0x0214, B:74:0x0231, B:78:0x024e, B:79:0x0276, B:80:0x027f, B:85:0x0286, B:86:0x0297, B:90:0x02b2, B:88:0x029f, B:89:0x02a9, B:93:0x02be, B:94:0x02cf, B:98:0x02ea, B:96:0x02d7, B:97:0x02e1, B:101:0x02f6, B:103:0x0373, B:183:0x05a2, B:184:0x05bd, B:188:0x05d8, B:190:0x05dc, B:192:0x05e0, B:195:0x05f3, B:196:0x0619, B:200:0x0621, B:199:0x061e, B:203:0x063b, B:205:0x0656, B:207:0x0665, B:211:0x0682, B:213:0x068b, B:214:0x069f, B:218:0x06b9, B:217:0x06a4, B:219:0x06bb, B:223:0x06c3, B:222:0x06c0, B:209:0x066f, B:210:0x0679, B:206:0x065c, B:186:0x05c5, B:187:0x05cf, B:104:0x038b, B:106:0x0393, B:107:0x0395, B:109:0x039f, B:112:0x03ba, B:114:0x03db, B:115:0x03ea, B:118:0x041b, B:120:0x042e, B:122:0x0433, B:123:0x0444, B:124:0x0449, B:128:0x0464, B:130:0x0468, B:132:0x0477, B:136:0x0494, B:138:0x049b, B:139:0x04a0, B:143:0x04ba, B:142:0x04a5, B:144:0x04bc, B:148:0x04c4, B:147:0x04c1, B:134:0x0481, B:135:0x048b, B:131:0x046e, B:126:0x0451, B:127:0x045b, B:151:0x04d4, B:153:0x04e4, B:154:0x04f1, B:155:0x04ff, B:159:0x051a, B:161:0x051e, B:163:0x052d, B:167:0x054a, B:169:0x0551, B:170:0x0556, B:174:0x0570, B:173:0x055b, B:175:0x0572, B:179:0x057a, B:178:0x0577, B:165:0x0537, B:166:0x0541, B:162:0x0524, B:157:0x0507, B:158:0x0511, B:182:0x058a, B:76:0x023b, B:77:0x0245, B:234:0x06e0, B:237:0x06f8, B:242:0x0712, B:13:0x0045, B:15:0x0049, B:243:0x0713, B:21:0x00a4, B:22:0x00bb), top: B:267:0x0001, inners: #5, #8, #13, #15, #17, #18, #26, #27, #29, #30, #31, #37, #39, #38, #37, #36, #35, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x05dc A[Catch: all -> 0x0012, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0091, B:19:0x00a1, B:20:0x00a3, B:23:0x00bc, B:25:0x00c2, B:28:0x00de, B:30:0x00f5, B:32:0x0114, B:36:0x011c, B:37:0x012b, B:39:0x0133, B:40:0x013c, B:44:0x0157, B:42:0x0144, B:43:0x014e, B:47:0x0161, B:48:0x016b, B:52:0x0186, B:54:0x018d, B:50:0x0173, B:51:0x017d, B:61:0x0198, B:64:0x01ae, B:35:0x0119, B:67:0x01c4, B:69:0x01cc, B:70:0x01da, B:71:0x020b, B:72:0x0214, B:74:0x0231, B:78:0x024e, B:79:0x0276, B:80:0x027f, B:85:0x0286, B:86:0x0297, B:90:0x02b2, B:88:0x029f, B:89:0x02a9, B:93:0x02be, B:94:0x02cf, B:98:0x02ea, B:96:0x02d7, B:97:0x02e1, B:101:0x02f6, B:103:0x0373, B:183:0x05a2, B:184:0x05bd, B:188:0x05d8, B:190:0x05dc, B:192:0x05e0, B:195:0x05f3, B:196:0x0619, B:200:0x0621, B:199:0x061e, B:203:0x063b, B:205:0x0656, B:207:0x0665, B:211:0x0682, B:213:0x068b, B:214:0x069f, B:218:0x06b9, B:217:0x06a4, B:219:0x06bb, B:223:0x06c3, B:222:0x06c0, B:209:0x066f, B:210:0x0679, B:206:0x065c, B:186:0x05c5, B:187:0x05cf, B:104:0x038b, B:106:0x0393, B:107:0x0395, B:109:0x039f, B:112:0x03ba, B:114:0x03db, B:115:0x03ea, B:118:0x041b, B:120:0x042e, B:122:0x0433, B:123:0x0444, B:124:0x0449, B:128:0x0464, B:130:0x0468, B:132:0x0477, B:136:0x0494, B:138:0x049b, B:139:0x04a0, B:143:0x04ba, B:142:0x04a5, B:144:0x04bc, B:148:0x04c4, B:147:0x04c1, B:134:0x0481, B:135:0x048b, B:131:0x046e, B:126:0x0451, B:127:0x045b, B:151:0x04d4, B:153:0x04e4, B:154:0x04f1, B:155:0x04ff, B:159:0x051a, B:161:0x051e, B:163:0x052d, B:167:0x054a, B:169:0x0551, B:170:0x0556, B:174:0x0570, B:173:0x055b, B:175:0x0572, B:179:0x057a, B:178:0x0577, B:165:0x0537, B:166:0x0541, B:162:0x0524, B:157:0x0507, B:158:0x0511, B:182:0x058a, B:76:0x023b, B:77:0x0245, B:234:0x06e0, B:237:0x06f8, B:242:0x0712, B:13:0x0045, B:15:0x0049, B:243:0x0713, B:21:0x00a4, B:22:0x00bb), top: B:267:0x0001, inners: #5, #8, #13, #15, #17, #18, #26, #27, #29, #30, #31, #37, #39, #38, #37, #36, #35, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x063b A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0091, B:19:0x00a1, B:20:0x00a3, B:23:0x00bc, B:25:0x00c2, B:28:0x00de, B:30:0x00f5, B:32:0x0114, B:36:0x011c, B:37:0x012b, B:39:0x0133, B:40:0x013c, B:44:0x0157, B:42:0x0144, B:43:0x014e, B:47:0x0161, B:48:0x016b, B:52:0x0186, B:54:0x018d, B:50:0x0173, B:51:0x017d, B:61:0x0198, B:64:0x01ae, B:35:0x0119, B:67:0x01c4, B:69:0x01cc, B:70:0x01da, B:71:0x020b, B:72:0x0214, B:74:0x0231, B:78:0x024e, B:79:0x0276, B:80:0x027f, B:85:0x0286, B:86:0x0297, B:90:0x02b2, B:88:0x029f, B:89:0x02a9, B:93:0x02be, B:94:0x02cf, B:98:0x02ea, B:96:0x02d7, B:97:0x02e1, B:101:0x02f6, B:103:0x0373, B:183:0x05a2, B:184:0x05bd, B:188:0x05d8, B:190:0x05dc, B:192:0x05e0, B:195:0x05f3, B:196:0x0619, B:200:0x0621, B:199:0x061e, B:203:0x063b, B:205:0x0656, B:207:0x0665, B:211:0x0682, B:213:0x068b, B:214:0x069f, B:218:0x06b9, B:217:0x06a4, B:219:0x06bb, B:223:0x06c3, B:222:0x06c0, B:209:0x066f, B:210:0x0679, B:206:0x065c, B:186:0x05c5, B:187:0x05cf, B:104:0x038b, B:106:0x0393, B:107:0x0395, B:109:0x039f, B:112:0x03ba, B:114:0x03db, B:115:0x03ea, B:118:0x041b, B:120:0x042e, B:122:0x0433, B:123:0x0444, B:124:0x0449, B:128:0x0464, B:130:0x0468, B:132:0x0477, B:136:0x0494, B:138:0x049b, B:139:0x04a0, B:143:0x04ba, B:142:0x04a5, B:144:0x04bc, B:148:0x04c4, B:147:0x04c1, B:134:0x0481, B:135:0x048b, B:131:0x046e, B:126:0x0451, B:127:0x045b, B:151:0x04d4, B:153:0x04e4, B:154:0x04f1, B:155:0x04ff, B:159:0x051a, B:161:0x051e, B:163:0x052d, B:167:0x054a, B:169:0x0551, B:170:0x0556, B:174:0x0570, B:173:0x055b, B:175:0x0572, B:179:0x057a, B:178:0x0577, B:165:0x0537, B:166:0x0541, B:162:0x0524, B:157:0x0507, B:158:0x0511, B:182:0x058a, B:76:0x023b, B:77:0x0245, B:234:0x06e0, B:237:0x06f8, B:242:0x0712, B:13:0x0045, B:15:0x0049, B:243:0x0713, B:21:0x00a4, B:22:0x00bb), top: B:267:0x0001, inners: #5, #8, #13, #15, #17, #18, #26, #27, #29, #30, #31, #37, #39, #38, #37, #36, #35, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x06d8 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06da A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01cc A[Catch: all -> 0x0012, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0091, B:19:0x00a1, B:20:0x00a3, B:23:0x00bc, B:25:0x00c2, B:28:0x00de, B:30:0x00f5, B:32:0x0114, B:36:0x011c, B:37:0x012b, B:39:0x0133, B:40:0x013c, B:44:0x0157, B:42:0x0144, B:43:0x014e, B:47:0x0161, B:48:0x016b, B:52:0x0186, B:54:0x018d, B:50:0x0173, B:51:0x017d, B:61:0x0198, B:64:0x01ae, B:35:0x0119, B:67:0x01c4, B:69:0x01cc, B:70:0x01da, B:71:0x020b, B:72:0x0214, B:74:0x0231, B:78:0x024e, B:79:0x0276, B:80:0x027f, B:85:0x0286, B:86:0x0297, B:90:0x02b2, B:88:0x029f, B:89:0x02a9, B:93:0x02be, B:94:0x02cf, B:98:0x02ea, B:96:0x02d7, B:97:0x02e1, B:101:0x02f6, B:103:0x0373, B:183:0x05a2, B:184:0x05bd, B:188:0x05d8, B:190:0x05dc, B:192:0x05e0, B:195:0x05f3, B:196:0x0619, B:200:0x0621, B:199:0x061e, B:203:0x063b, B:205:0x0656, B:207:0x0665, B:211:0x0682, B:213:0x068b, B:214:0x069f, B:218:0x06b9, B:217:0x06a4, B:219:0x06bb, B:223:0x06c3, B:222:0x06c0, B:209:0x066f, B:210:0x0679, B:206:0x065c, B:186:0x05c5, B:187:0x05cf, B:104:0x038b, B:106:0x0393, B:107:0x0395, B:109:0x039f, B:112:0x03ba, B:114:0x03db, B:115:0x03ea, B:118:0x041b, B:120:0x042e, B:122:0x0433, B:123:0x0444, B:124:0x0449, B:128:0x0464, B:130:0x0468, B:132:0x0477, B:136:0x0494, B:138:0x049b, B:139:0x04a0, B:143:0x04ba, B:142:0x04a5, B:144:0x04bc, B:148:0x04c4, B:147:0x04c1, B:134:0x0481, B:135:0x048b, B:131:0x046e, B:126:0x0451, B:127:0x045b, B:151:0x04d4, B:153:0x04e4, B:154:0x04f1, B:155:0x04ff, B:159:0x051a, B:161:0x051e, B:163:0x052d, B:167:0x054a, B:169:0x0551, B:170:0x0556, B:174:0x0570, B:173:0x055b, B:175:0x0572, B:179:0x057a, B:178:0x0577, B:165:0x0537, B:166:0x0541, B:162:0x0524, B:157:0x0507, B:158:0x0511, B:182:0x058a, B:76:0x023b, B:77:0x0245, B:234:0x06e0, B:237:0x06f8, B:242:0x0712, B:13:0x0045, B:15:0x0049, B:243:0x0713, B:21:0x00a4, B:22:0x00bb), top: B:267:0x0001, inners: #5, #8, #13, #15, #17, #18, #26, #27, #29, #30, #31, #37, #39, #38, #37, #36, #35, #33, #32, #31, #30, #29 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int tryOpenDevice(String str, BluetoothCommParam bluetoothCommParam, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode) {
        this.mSendingLock.lock();
        if (this.mOpenState) {
            this.mSendingLock.unlock();
            return 0;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice(identifiers,bluetoothParam,cb,mode)");
        BluetoothLog.m114698w(DEBUG_TAG, "mac=" + str);
        if (communicationMode == CommunicationManagerBase.CommunicationMode.MODE_DUPLEX) {
            this.commMode = 1;
            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--CommunicationMode=MODE_DUPLEX");
        } else if (communicationMode == CommunicationManagerBase.CommunicationMode.MODE_MASTERSLAVE) {
            this.commMode = 0;
            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--CommunicationMode=MODE_MASTERSLAVE");
        } else {
            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--CommunicationMode error");
            this.mSendingLock.unlock();
            return -3;
        }
        this.isSearchComplete = true;
        CommunicationManagerBase.stopSearchDevices();
        this.identifiers = str;
        this.mCallback = communicationCallBack;
        this.reconnected = false;
        this.repeatCount = 0;
        this.reconnectSendRepeatCount = 0;
        this.mDeviceState_temp = -1;
        this.isreconnectOpen = false;
        this.mSetupBondCondition = new ConditionVariable();
        this.creabBondCount = 0;
        this.isBreakOpenProcess = false;
        readBlockFlag = false;
        this.pairing = false;
        this.msocketLock = new ReentrantLock();
        closeDevice = false;
        this.openFailedReturned = false;
        this.lrcError = false;
        this.lastStateIsConnected = false;
        this.bondState = 0;
        this.needPair_adjust = (short) -1;
        this.isOpenWithPara = true;
        CtrlThread ctrlThread = null;
        Object[] objArr = 0;
        if (this.mScanTimeoutTimer != null) {
            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--cancel mScanTimeoutTimer--6");
            this.mScanTimeoutTimer.cancel();
            this.mScanTimeoutTimer = null;
        }
        synchronized (this.unpackObjectLock_data) {
            this.curUnpackState = FrameState.STX;
            this.rawDataList.clear();
            this.dataList.clear();
            this.commFrame = new CommFrame();
            this.calcLRC = (byte) 0;
        }
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--bluetooth device is not legal," + str);
            this.mSendingLock.unlock();
            return -1;
        }
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        this.mBtAdapter = bluetoothAdapter;
        BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
        this.btDevice = remoteDevice;
        btDeviceCmp = remoteDevice;
        if (!this.mBtAdapter.isEnabled()) {
            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--Bluetooth is not open,opening now!");
            HandlerThread handlerThread = new HandlerThread("BluetoothOPThread");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            try {
                mContext.registerReceiver(this.sBluezStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), null, handler);
                if (!this.mBtAdapter.enable()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--Bluetooth is opening failed !");
                    try {
                        mContext.unregisterReceiver(this.sBluezStateReceiver);
                    } catch (IllegalArgumentException unused) {
                        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--IllegalArgumentException");
                    } catch (Exception unused2) {
                        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--unknown Exception catched--41--");
                    }
                    handlerThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
                this.sOpenBluetoothCondition.block(10000L);
                this.sOpenBluetoothCondition.close();
                try {
                    mContext.unregisterReceiver(this.sBluezStateReceiver);
                } catch (IllegalArgumentException unused3) {
                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--IllegalArgumentException");
                } catch (Exception unused4) {
                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--unknown Exception catched--42--");
                }
                handlerThread.quit();
                if (!this.sOpenBluetoothSuccess) {
                    this.mSendingLock.unlock();
                    return -2;
                }
                if (this.mBtAdapter.isDiscovering()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--is discovering, cancelDisCovery");
                    this.mBtAdapter.cancelDiscovery();
                }
                HandlerThread handlerThread2 = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
                this.broadcastThread = handlerThread2;
                handlerThread2.start();
                this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(PAIRING_REQUEST);
                intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
                intentFilter.setPriority(Integer.MAX_VALUE);
                try {
                    mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter, null, this.broadcastHandler);
                    this.userCloseDevice = false;
                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
                    if (ConnectStateReceiverRegistered) {
                        try {
                            try {
                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                ConnectStateReceiverRegistered = false;
                            } catch (IllegalArgumentException unused5) {
                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--Receiver not registered--8--");
                            }
                        } catch (Exception unused6) {
                            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--unknown Exception catched--43--");
                        }
                        HandlerThread handlerThread3 = new HandlerThread("landibluetoothmangerbroadcastthreadconnect");
                        this.broadcastThreadConnect = handlerThread3;
                        handlerThread3.start();
                        this.broadcastHandlerConnect = new Handler(this.broadcastThreadConnect.getLooper());
                        IntentFilter intentFilter2 = new IntentFilter();
                        intentFilter2.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                        intentFilter2.setPriority(Integer.MAX_VALUE);
                        try {
                            try {
                                mContext.registerReceiver(bluetoothConnectStateRequest, intentFilter2, null, this.broadcastHandlerConnect);
                                ConnectStateReceiverRegistered = true;
                                BluetoothLog.m114698w(DEBUG_TAG, "user indicate para:RfCommMethod=" + ((int) bluetoothCommParam.XCP_getRfCommMethod()) + ",SleepTime=" + ((int) bluetoothCommParam.XCP_getSleepTime()) + ",NeedPair=" + ((int) bluetoothCommParam.XCP_getNeedPair()));
                                setTestBluetoothParameter(true, new BluetoothCommParam(bluetoothCommParam.XCP_getRfCommMethod(), bluetoothCommParam.XCP_getSleepTime(), bluetoothCommParam.XCP_getNeedPair()).bluetoothParamNumber);
                                this.mSetupConnectionSuccess = false;
                                this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback----cancelDiscovery");
                                this.mBtAdapter.cancelDiscovery();
                                BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                                if (this.needPair != 0) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--par file indicate this phone can not pair here.");
                                    this.mSetupConnectionThread.setDaemon(true);
                                    this.mSetupConnectionThread.start();
                                    setDeviceState(1);
                                } else if (remoteDevice.getBondState() == 10) {
                                    this.bondedLastTime = false;
                                    try {
                                        if (!ClsUtils.createBond(remoteDevice.getClass(), remoteDevice)) {
                                            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--ClsUtils.createBond fail.");
                                            this.mSetupConnectionThread.setDaemon(true);
                                            this.mSetupConnectionThread.start();
                                            setDeviceState(1);
                                        } else {
                                            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--wait pair");
                                            boolean zBlock = this.mSetupBondCondition.block(40000L);
                                            this.mSetupBondCondition.close();
                                            this.mSetupBondCondition = null;
                                            if (remoteDevice.getBondState() == 12) {
                                                this.mSetupConnectionThread.setDaemon(true);
                                                this.mSetupConnectionThread.start();
                                                setDeviceState(1);
                                            } else {
                                                BluetoothLog.m114693d(DEBUG_TAG, "pairing=" + this.pairing + ",block ret=" + zBlock + ",creabBondCount=" + this.creabBondCount);
                                                boolean z11 = this.pairing;
                                                if (!z11 && !zBlock) {
                                                    this.needPair_adjust = (short) 0;
                                                    this.mSetupConnectionThread.setDaemon(true);
                                                    this.mSetupConnectionThread.start();
                                                    setDeviceState(1);
                                                } else if (!z11 && this.creabBondCount >= 6) {
                                                    this.needPair_adjust = (short) 0;
                                                    this.mSetupConnectionThread.setDaemon(true);
                                                    this.mSetupConnectionThread.start();
                                                    setDeviceState(1);
                                                } else {
                                                    this.broadcastThread.quit();
                                                    try {
                                                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                                    } catch (IllegalArgumentException unused7) {
                                                        BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--13");
                                                    } catch (Exception unused8) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--unknown Exception catched--45--");
                                                    }
                                                    HandlerThread handlerThread4 = this.broadcastThreadConnect;
                                                    if (handlerThread4 != null) {
                                                        handlerThread4.quit();
                                                        this.broadcastThreadConnect = null;
                                                    } else {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--broadcastThreadConnect=null");
                                                    }
                                                    try {
                                                        mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                        ConnectStateReceiverRegistered = false;
                                                    } catch (IllegalArgumentException unused9) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--Receiver not registered--133--");
                                                    } catch (Exception unused10) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--unknown Exception catched--46--");
                                                    }
                                                    setDeviceState(0);
                                                    SetupConnectionThread setupConnectionThread = this.mSetupConnectionThread;
                                                    if (setupConnectionThread != null) {
                                                        setupConnectionThread.cancel();
                                                        try {
                                                            this.mSetupConnectionThread.interrupt();
                                                        } catch (Exception e12) {
                                                            BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e12);
                                                        }
                                                        this.mSetupConnectionThread = null;
                                                    }
                                                    try {
                                                        Thread.sleep(100L);
                                                    } catch (InterruptedException e13) {
                                                        e13.printStackTrace();
                                                    }
                                                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--pair timeout or pinCode wrong");
                                                    this.mSendingLock.unlock();
                                                    return -2;
                                                }
                                            }
                                        }
                                    } catch (Exception e14) {
                                        e14.printStackTrace();
                                        BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--Exception e--ClsUtils.createBond fail.");
                                        SetupConnectionThread setupConnectionThread2 = this.mSetupConnectionThread;
                                        if (setupConnectionThread2 != null) {
                                            setupConnectionThread2.setDaemon(true);
                                            this.mSetupConnectionThread.start();
                                            setDeviceState(1);
                                        } else {
                                            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--mSetupConnectionThread=null--5--");
                                            this.broadcastThread.quit();
                                            try {
                                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                            } catch (IllegalArgumentException unused11) {
                                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--13");
                                            } catch (Exception unused12) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--unknown Exception catched--45--");
                                            }
                                            HandlerThread handlerThread5 = this.broadcastThreadConnect;
                                            if (handlerThread5 != null) {
                                                handlerThread5.quit();
                                                this.broadcastThreadConnect = null;
                                            } else {
                                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--broadcastThreadConnect=null");
                                            }
                                            try {
                                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                ConnectStateReceiverRegistered = false;
                                            } catch (IllegalArgumentException unused13) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--Receiver not registered--133--");
                                            } catch (Exception unused14) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--unknown Exception catched--46--");
                                            }
                                            setDeviceState(0);
                                            SetupConnectionThread setupConnectionThread3 = this.mSetupConnectionThread;
                                            if (setupConnectionThread3 != null) {
                                                setupConnectionThread3.cancel();
                                                try {
                                                    this.mSetupConnectionThread.interrupt();
                                                } catch (Exception e15) {
                                                    BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e15);
                                                }
                                                this.mSetupConnectionThread = null;
                                                try {
                                                    Thread.sleep(100L);
                                                } catch (InterruptedException e16) {
                                                    e16.printStackTrace();
                                                }
                                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--mSetupConnectionThread=null,return -2");
                                                this.mSendingLock.unlock();
                                                return -2;
                                            }
                                            Thread.sleep(100L);
                                            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--mSetupConnectionThread=null,return -2");
                                            this.mSendingLock.unlock();
                                            return -2;
                                        }
                                    }
                                } else {
                                    this.bondedLastTime = true;
                                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--bonded last time, connect directly");
                                    this.mSetupConnectionThread.setDaemon(true);
                                    this.mSetupConnectionThread.start();
                                    setDeviceState(1);
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                this.mSetupConnectionCondition.block(60000L);
                                this.mSetupConnectionCondition.close();
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                this.broadcastThread.quit();
                                try {
                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                } catch (IllegalArgumentException unused15) {
                                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--15");
                                } catch (Exception unused16) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--unknown Exception catched--47--");
                                }
                                if (!this.mSetupConnectionSuccess) {
                                    if (this.isBreakOpenProcess) {
                                        BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--connecting bluetooth failed,beacuse user BreakOpenProcess--5");
                                        closeResourceInner();
                                        this.mSendingLock.unlock();
                                        return -2;
                                    }
                                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--creat CtrlThread");
                                    CtrlThread ctrlThread2 = new CtrlThread(this, ctrlThread);
                                    this.mCtrlThread = ctrlThread2;
                                    ctrlThread2.start();
                                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--creat UnpackDataThread");
                                    UnpackDataThread unpackDataThread = new UnpackDataThread(this, objArr == true ? 1 : 0);
                                    this.mUnpackDataThread = unpackDataThread;
                                    unpackDataThread.start();
                                    try {
                                        Thread.sleep(100L);
                                    } catch (InterruptedException e17) {
                                        e17.printStackTrace();
                                    }
                                    this.mOpenState = true;
                                    this.mSendingState = false;
                                    setDeviceState(2);
                                    this.mSetupConnectionThread = null;
                                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--connecting bluetooth success");
                                    this.mSendingLock.unlock();
                                    return 0;
                                }
                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--mSetupConnectionSuccess=" + this.mSetupConnectionSuccess);
                                HandlerThread handlerThread6 = this.broadcastThreadConnect;
                                if (handlerThread6 != null) {
                                    handlerThread6.quit();
                                    this.broadcastThreadConnect = null;
                                } else {
                                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--broadcastThreadConnect=null");
                                }
                                try {
                                    mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                    ConnectStateReceiverRegistered = false;
                                } catch (IllegalArgumentException unused17) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--Receiver not registered--133--");
                                } catch (Exception unused18) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--unknown Exception catched--48--");
                                }
                                this.openFailedReturned = true;
                                setDeviceState(0);
                                if (this.mSetupConnectionThread != null) {
                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.6
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() throws InterruptedException, IOException {
                                            BluetoothManager.this.mSetupConnectionThread.cancel();
                                            BluetoothManager.this.mSetupThreadCancelCondition.open();
                                        }
                                    }.start();
                                    this.mSetupThreadCancelCondition.block(10000L);
                                    this.mSetupThreadCancelCondition.close();
                                    try {
                                        this.mSetupConnectionThread.interrupt();
                                    } catch (Exception e18) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e18);
                                    }
                                    this.mSetupConnectionThread = null;
                                    try {
                                        Thread.sleep(100L);
                                    } catch (InterruptedException e19) {
                                        e19.printStackTrace();
                                    }
                                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--connecting bluetooth failed");
                                    this.mSendingLock.unlock();
                                    return jCurrentTimeMillis2 <= 59000 ? -3 : -2;
                                }
                                Thread.sleep(100L);
                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--connecting bluetooth failed");
                                this.mSendingLock.unlock();
                                if (jCurrentTimeMillis2 <= 59000) {
                                }
                            } catch (IllegalStateException e21) {
                                e21.printStackTrace();
                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--IllegalStateException--3-5-");
                                this.broadcastThread.quit();
                                try {
                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                } catch (IllegalArgumentException unused19) {
                                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-5");
                                } catch (Exception unused20) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--unknown Exception catched--44--");
                                }
                                this.broadcastThreadConnect.quit();
                                this.mSendingLock.unlock();
                                return -2;
                            }
                        } catch (Exception e22) {
                            e22.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--registerReceiver-unknow Exception catched--17--");
                            this.broadcastThread.quit();
                            try {
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            } catch (IllegalArgumentException unused21) {
                                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-5");
                            } catch (Exception unused22) {
                                BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--unknown Exception catched--44--");
                            }
                            this.broadcastThreadConnect.quit();
                            this.mSendingLock.unlock();
                            return -2;
                        }
                    } else {
                        BluetoothLog.m114698w(DEBUG_TAG, "user indicate para:RfCommMethod=" + ((int) bluetoothCommParam.XCP_getRfCommMethod()) + ",SleepTime=" + ((int) bluetoothCommParam.XCP_getSleepTime()) + ",NeedPair=" + ((int) bluetoothCommParam.XCP_getNeedPair()));
                        setTestBluetoothParameter(true, new BluetoothCommParam(bluetoothCommParam.XCP_getRfCommMethod(), bluetoothCommParam.XCP_getSleepTime(), bluetoothCommParam.XCP_getNeedPair()).bluetoothParamNumber);
                        this.mSetupConnectionSuccess = false;
                        this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                        BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback----cancelDiscovery");
                        this.mBtAdapter.cancelDiscovery();
                        BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                        if (this.needPair != 0) {
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        this.mSetupConnectionCondition.block(60000L);
                        this.mSetupConnectionCondition.close();
                        long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis3;
                        this.broadcastThread.quit();
                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                        if (!this.mSetupConnectionSuccess) {
                        }
                    }
                } catch (IllegalStateException e23) {
                    e23.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--IllegalStateException--2-5-");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                } catch (Exception e24) {
                    e24.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--registerReceiver-unknow Exception catched--16--");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
            } catch (IllegalStateException e25) {
                e25.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--IllegalStateException--1-5-");
                handlerThread.quit();
                this.mSendingLock.unlock();
                return -2;
            } catch (Exception e26) {
                e26.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--registerReceiver-unknow Exception catched--15--");
                handlerThread.quit();
                this.mSendingLock.unlock();
                return -2;
            }
        } else {
            if (this.mBtAdapter.isDiscovering()) {
            }
            HandlerThread handlerThread22 = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
            this.broadcastThread = handlerThread22;
            handlerThread22.start();
            this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
            IntentFilter intentFilter3 = new IntentFilter();
            intentFilter3.addAction(PAIRING_REQUEST);
            intentFilter3.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter3.setPriority(Integer.MAX_VALUE);
            mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter3, null, this.broadcastHandler);
            this.userCloseDevice = false;
            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
            if (ConnectStateReceiverRegistered) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0580 A[Catch: all -> 0x0012, TryCatch #30 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007c, B:13:0x008c, B:14:0x008e, B:17:0x00a7, B:19:0x00ad, B:22:0x00c9, B:24:0x00e0, B:26:0x00ff, B:30:0x0107, B:31:0x0116, B:33:0x011e, B:34:0x0127, B:38:0x0142, B:36:0x012f, B:37:0x0139, B:41:0x014c, B:42:0x0156, B:46:0x0171, B:48:0x0178, B:44:0x015e, B:45:0x0168, B:55:0x0183, B:58:0x0199, B:29:0x0104, B:61:0x01af, B:63:0x01b7, B:64:0x01c5, B:65:0x01f6, B:66:0x01ff, B:68:0x021c, B:72:0x0239, B:73:0x0261, B:74:0x026a, B:79:0x0271, B:80:0x0282, B:84:0x029d, B:82:0x028a, B:83:0x0294, B:87:0x02a9, B:88:0x02ba, B:92:0x02d5, B:90:0x02c2, B:91:0x02cc, B:95:0x02e1, B:97:0x0315, B:177:0x0544, B:178:0x0561, B:182:0x057c, B:184:0x0580, B:186:0x0584, B:189:0x0597, B:190:0x05bd, B:194:0x05c5, B:193:0x05c2, B:197:0x05df, B:199:0x05fa, B:201:0x0609, B:205:0x0626, B:207:0x062f, B:208:0x0643, B:212:0x065d, B:211:0x0648, B:213:0x065f, B:217:0x0667, B:216:0x0664, B:203:0x0613, B:204:0x061d, B:200:0x0600, B:180:0x0569, B:181:0x0573, B:98:0x032d, B:100:0x0335, B:101:0x0337, B:103:0x0341, B:106:0x035c, B:108:0x037d, B:109:0x038c, B:112:0x03bd, B:114:0x03d0, B:116:0x03d5, B:117:0x03e6, B:118:0x03eb, B:122:0x0406, B:124:0x040a, B:126:0x0419, B:130:0x0436, B:132:0x043d, B:133:0x0442, B:137:0x045c, B:136:0x0447, B:138:0x045e, B:142:0x0466, B:141:0x0463, B:128:0x0423, B:129:0x042d, B:125:0x0410, B:120:0x03f3, B:121:0x03fd, B:145:0x0476, B:147:0x0486, B:148:0x0493, B:149:0x04a1, B:153:0x04bc, B:155:0x04c0, B:157:0x04cf, B:161:0x04ec, B:163:0x04f3, B:164:0x04f8, B:168:0x0512, B:167:0x04fd, B:169:0x0514, B:173:0x051c, B:172:0x0519, B:159:0x04d9, B:160:0x04e3, B:156:0x04c6, B:151:0x04a9, B:152:0x04b3, B:176:0x052c, B:70:0x0226, B:71:0x0230, B:229:0x0685, B:232:0x069d, B:237:0x06b7, B:15:0x008f, B:16:0x00a6), top: B:253:0x0001, inners: #4, #5, #12, #14, #18, #22, #32, #33, #34, #36, #37, #38, #39, #38, #37, #36, #35, #34, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05df A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #30 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007c, B:13:0x008c, B:14:0x008e, B:17:0x00a7, B:19:0x00ad, B:22:0x00c9, B:24:0x00e0, B:26:0x00ff, B:30:0x0107, B:31:0x0116, B:33:0x011e, B:34:0x0127, B:38:0x0142, B:36:0x012f, B:37:0x0139, B:41:0x014c, B:42:0x0156, B:46:0x0171, B:48:0x0178, B:44:0x015e, B:45:0x0168, B:55:0x0183, B:58:0x0199, B:29:0x0104, B:61:0x01af, B:63:0x01b7, B:64:0x01c5, B:65:0x01f6, B:66:0x01ff, B:68:0x021c, B:72:0x0239, B:73:0x0261, B:74:0x026a, B:79:0x0271, B:80:0x0282, B:84:0x029d, B:82:0x028a, B:83:0x0294, B:87:0x02a9, B:88:0x02ba, B:92:0x02d5, B:90:0x02c2, B:91:0x02cc, B:95:0x02e1, B:97:0x0315, B:177:0x0544, B:178:0x0561, B:182:0x057c, B:184:0x0580, B:186:0x0584, B:189:0x0597, B:190:0x05bd, B:194:0x05c5, B:193:0x05c2, B:197:0x05df, B:199:0x05fa, B:201:0x0609, B:205:0x0626, B:207:0x062f, B:208:0x0643, B:212:0x065d, B:211:0x0648, B:213:0x065f, B:217:0x0667, B:216:0x0664, B:203:0x0613, B:204:0x061d, B:200:0x0600, B:180:0x0569, B:181:0x0573, B:98:0x032d, B:100:0x0335, B:101:0x0337, B:103:0x0341, B:106:0x035c, B:108:0x037d, B:109:0x038c, B:112:0x03bd, B:114:0x03d0, B:116:0x03d5, B:117:0x03e6, B:118:0x03eb, B:122:0x0406, B:124:0x040a, B:126:0x0419, B:130:0x0436, B:132:0x043d, B:133:0x0442, B:137:0x045c, B:136:0x0447, B:138:0x045e, B:142:0x0466, B:141:0x0463, B:128:0x0423, B:129:0x042d, B:125:0x0410, B:120:0x03f3, B:121:0x03fd, B:145:0x0476, B:147:0x0486, B:148:0x0493, B:149:0x04a1, B:153:0x04bc, B:155:0x04c0, B:157:0x04cf, B:161:0x04ec, B:163:0x04f3, B:164:0x04f8, B:168:0x0512, B:167:0x04fd, B:169:0x0514, B:173:0x051c, B:172:0x0519, B:159:0x04d9, B:160:0x04e3, B:156:0x04c6, B:151:0x04a9, B:152:0x04b3, B:176:0x052c, B:70:0x0226, B:71:0x0230, B:229:0x0685, B:232:0x069d, B:237:0x06b7, B:15:0x008f, B:16:0x00a6), top: B:253:0x0001, inners: #4, #5, #12, #14, #18, #22, #32, #33, #34, #36, #37, #38, #39, #38, #37, #36, #35, #34, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x067c A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x067f A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x021c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b7 A[Catch: all -> 0x0012, TryCatch #30 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007c, B:13:0x008c, B:14:0x008e, B:17:0x00a7, B:19:0x00ad, B:22:0x00c9, B:24:0x00e0, B:26:0x00ff, B:30:0x0107, B:31:0x0116, B:33:0x011e, B:34:0x0127, B:38:0x0142, B:36:0x012f, B:37:0x0139, B:41:0x014c, B:42:0x0156, B:46:0x0171, B:48:0x0178, B:44:0x015e, B:45:0x0168, B:55:0x0183, B:58:0x0199, B:29:0x0104, B:61:0x01af, B:63:0x01b7, B:64:0x01c5, B:65:0x01f6, B:66:0x01ff, B:68:0x021c, B:72:0x0239, B:73:0x0261, B:74:0x026a, B:79:0x0271, B:80:0x0282, B:84:0x029d, B:82:0x028a, B:83:0x0294, B:87:0x02a9, B:88:0x02ba, B:92:0x02d5, B:90:0x02c2, B:91:0x02cc, B:95:0x02e1, B:97:0x0315, B:177:0x0544, B:178:0x0561, B:182:0x057c, B:184:0x0580, B:186:0x0584, B:189:0x0597, B:190:0x05bd, B:194:0x05c5, B:193:0x05c2, B:197:0x05df, B:199:0x05fa, B:201:0x0609, B:205:0x0626, B:207:0x062f, B:208:0x0643, B:212:0x065d, B:211:0x0648, B:213:0x065f, B:217:0x0667, B:216:0x0664, B:203:0x0613, B:204:0x061d, B:200:0x0600, B:180:0x0569, B:181:0x0573, B:98:0x032d, B:100:0x0335, B:101:0x0337, B:103:0x0341, B:106:0x035c, B:108:0x037d, B:109:0x038c, B:112:0x03bd, B:114:0x03d0, B:116:0x03d5, B:117:0x03e6, B:118:0x03eb, B:122:0x0406, B:124:0x040a, B:126:0x0419, B:130:0x0436, B:132:0x043d, B:133:0x0442, B:137:0x045c, B:136:0x0447, B:138:0x045e, B:142:0x0466, B:141:0x0463, B:128:0x0423, B:129:0x042d, B:125:0x0410, B:120:0x03f3, B:121:0x03fd, B:145:0x0476, B:147:0x0486, B:148:0x0493, B:149:0x04a1, B:153:0x04bc, B:155:0x04c0, B:157:0x04cf, B:161:0x04ec, B:163:0x04f3, B:164:0x04f8, B:168:0x0512, B:167:0x04fd, B:169:0x0514, B:173:0x051c, B:172:0x0519, B:159:0x04d9, B:160:0x04e3, B:156:0x04c6, B:151:0x04a9, B:152:0x04b3, B:176:0x052c, B:70:0x0226, B:71:0x0230, B:229:0x0685, B:232:0x069d, B:237:0x06b7, B:15:0x008f, B:16:0x00a6), top: B:253:0x0001, inners: #4, #5, #12, #14, #18, #22, #32, #33, #34, #36, #37, #38, #39, #38, #37, #36, #35, #34, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02e1 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #30 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007c, B:13:0x008c, B:14:0x008e, B:17:0x00a7, B:19:0x00ad, B:22:0x00c9, B:24:0x00e0, B:26:0x00ff, B:30:0x0107, B:31:0x0116, B:33:0x011e, B:34:0x0127, B:38:0x0142, B:36:0x012f, B:37:0x0139, B:41:0x014c, B:42:0x0156, B:46:0x0171, B:48:0x0178, B:44:0x015e, B:45:0x0168, B:55:0x0183, B:58:0x0199, B:29:0x0104, B:61:0x01af, B:63:0x01b7, B:64:0x01c5, B:65:0x01f6, B:66:0x01ff, B:68:0x021c, B:72:0x0239, B:73:0x0261, B:74:0x026a, B:79:0x0271, B:80:0x0282, B:84:0x029d, B:82:0x028a, B:83:0x0294, B:87:0x02a9, B:88:0x02ba, B:92:0x02d5, B:90:0x02c2, B:91:0x02cc, B:95:0x02e1, B:97:0x0315, B:177:0x0544, B:178:0x0561, B:182:0x057c, B:184:0x0580, B:186:0x0584, B:189:0x0597, B:190:0x05bd, B:194:0x05c5, B:193:0x05c2, B:197:0x05df, B:199:0x05fa, B:201:0x0609, B:205:0x0626, B:207:0x062f, B:208:0x0643, B:212:0x065d, B:211:0x0648, B:213:0x065f, B:217:0x0667, B:216:0x0664, B:203:0x0613, B:204:0x061d, B:200:0x0600, B:180:0x0569, B:181:0x0573, B:98:0x032d, B:100:0x0335, B:101:0x0337, B:103:0x0341, B:106:0x035c, B:108:0x037d, B:109:0x038c, B:112:0x03bd, B:114:0x03d0, B:116:0x03d5, B:117:0x03e6, B:118:0x03eb, B:122:0x0406, B:124:0x040a, B:126:0x0419, B:130:0x0436, B:132:0x043d, B:133:0x0442, B:137:0x045c, B:136:0x0447, B:138:0x045e, B:142:0x0466, B:141:0x0463, B:128:0x0423, B:129:0x042d, B:125:0x0410, B:120:0x03f3, B:121:0x03fd, B:145:0x0476, B:147:0x0486, B:148:0x0493, B:149:0x04a1, B:153:0x04bc, B:155:0x04c0, B:157:0x04cf, B:161:0x04ec, B:163:0x04f3, B:164:0x04f8, B:168:0x0512, B:167:0x04fd, B:169:0x0514, B:173:0x051c, B:172:0x0519, B:159:0x04d9, B:160:0x04e3, B:156:0x04c6, B:151:0x04a9, B:152:0x04b3, B:176:0x052c, B:70:0x0226, B:71:0x0230, B:229:0x0685, B:232:0x069d, B:237:0x06b7, B:15:0x008f, B:16:0x00a6), top: B:253:0x0001, inners: #4, #5, #12, #14, #18, #22, #32, #33, #34, #36, #37, #38, #39, #38, #37, #36, #35, #34, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0315 A[Catch: all -> 0x0012, TryCatch #30 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007c, B:13:0x008c, B:14:0x008e, B:17:0x00a7, B:19:0x00ad, B:22:0x00c9, B:24:0x00e0, B:26:0x00ff, B:30:0x0107, B:31:0x0116, B:33:0x011e, B:34:0x0127, B:38:0x0142, B:36:0x012f, B:37:0x0139, B:41:0x014c, B:42:0x0156, B:46:0x0171, B:48:0x0178, B:44:0x015e, B:45:0x0168, B:55:0x0183, B:58:0x0199, B:29:0x0104, B:61:0x01af, B:63:0x01b7, B:64:0x01c5, B:65:0x01f6, B:66:0x01ff, B:68:0x021c, B:72:0x0239, B:73:0x0261, B:74:0x026a, B:79:0x0271, B:80:0x0282, B:84:0x029d, B:82:0x028a, B:83:0x0294, B:87:0x02a9, B:88:0x02ba, B:92:0x02d5, B:90:0x02c2, B:91:0x02cc, B:95:0x02e1, B:97:0x0315, B:177:0x0544, B:178:0x0561, B:182:0x057c, B:184:0x0580, B:186:0x0584, B:189:0x0597, B:190:0x05bd, B:194:0x05c5, B:193:0x05c2, B:197:0x05df, B:199:0x05fa, B:201:0x0609, B:205:0x0626, B:207:0x062f, B:208:0x0643, B:212:0x065d, B:211:0x0648, B:213:0x065f, B:217:0x0667, B:216:0x0664, B:203:0x0613, B:204:0x061d, B:200:0x0600, B:180:0x0569, B:181:0x0573, B:98:0x032d, B:100:0x0335, B:101:0x0337, B:103:0x0341, B:106:0x035c, B:108:0x037d, B:109:0x038c, B:112:0x03bd, B:114:0x03d0, B:116:0x03d5, B:117:0x03e6, B:118:0x03eb, B:122:0x0406, B:124:0x040a, B:126:0x0419, B:130:0x0436, B:132:0x043d, B:133:0x0442, B:137:0x045c, B:136:0x0447, B:138:0x045e, B:142:0x0466, B:141:0x0463, B:128:0x0423, B:129:0x042d, B:125:0x0410, B:120:0x03f3, B:121:0x03fd, B:145:0x0476, B:147:0x0486, B:148:0x0493, B:149:0x04a1, B:153:0x04bc, B:155:0x04c0, B:157:0x04cf, B:161:0x04ec, B:163:0x04f3, B:164:0x04f8, B:168:0x0512, B:167:0x04fd, B:169:0x0514, B:173:0x051c, B:172:0x0519, B:159:0x04d9, B:160:0x04e3, B:156:0x04c6, B:151:0x04a9, B:152:0x04b3, B:176:0x052c, B:70:0x0226, B:71:0x0230, B:229:0x0685, B:232:0x069d, B:237:0x06b7, B:15:0x008f, B:16:0x00a6), top: B:253:0x0001, inners: #4, #5, #12, #14, #18, #22, #32, #33, #34, #36, #37, #38, #39, #38, #37, #36, #35, #34, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x032d A[Catch: all -> 0x0012, TryCatch #30 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007c, B:13:0x008c, B:14:0x008e, B:17:0x00a7, B:19:0x00ad, B:22:0x00c9, B:24:0x00e0, B:26:0x00ff, B:30:0x0107, B:31:0x0116, B:33:0x011e, B:34:0x0127, B:38:0x0142, B:36:0x012f, B:37:0x0139, B:41:0x014c, B:42:0x0156, B:46:0x0171, B:48:0x0178, B:44:0x015e, B:45:0x0168, B:55:0x0183, B:58:0x0199, B:29:0x0104, B:61:0x01af, B:63:0x01b7, B:64:0x01c5, B:65:0x01f6, B:66:0x01ff, B:68:0x021c, B:72:0x0239, B:73:0x0261, B:74:0x026a, B:79:0x0271, B:80:0x0282, B:84:0x029d, B:82:0x028a, B:83:0x0294, B:87:0x02a9, B:88:0x02ba, B:92:0x02d5, B:90:0x02c2, B:91:0x02cc, B:95:0x02e1, B:97:0x0315, B:177:0x0544, B:178:0x0561, B:182:0x057c, B:184:0x0580, B:186:0x0584, B:189:0x0597, B:190:0x05bd, B:194:0x05c5, B:193:0x05c2, B:197:0x05df, B:199:0x05fa, B:201:0x0609, B:205:0x0626, B:207:0x062f, B:208:0x0643, B:212:0x065d, B:211:0x0648, B:213:0x065f, B:217:0x0667, B:216:0x0664, B:203:0x0613, B:204:0x061d, B:200:0x0600, B:180:0x0569, B:181:0x0573, B:98:0x032d, B:100:0x0335, B:101:0x0337, B:103:0x0341, B:106:0x035c, B:108:0x037d, B:109:0x038c, B:112:0x03bd, B:114:0x03d0, B:116:0x03d5, B:117:0x03e6, B:118:0x03eb, B:122:0x0406, B:124:0x040a, B:126:0x0419, B:130:0x0436, B:132:0x043d, B:133:0x0442, B:137:0x045c, B:136:0x0447, B:138:0x045e, B:142:0x0466, B:141:0x0463, B:128:0x0423, B:129:0x042d, B:125:0x0410, B:120:0x03f3, B:121:0x03fd, B:145:0x0476, B:147:0x0486, B:148:0x0493, B:149:0x04a1, B:153:0x04bc, B:155:0x04c0, B:157:0x04cf, B:161:0x04ec, B:163:0x04f3, B:164:0x04f8, B:168:0x0512, B:167:0x04fd, B:169:0x0514, B:173:0x051c, B:172:0x0519, B:159:0x04d9, B:160:0x04e3, B:156:0x04c6, B:151:0x04a9, B:152:0x04b3, B:176:0x052c, B:70:0x0226, B:71:0x0230, B:229:0x0685, B:232:0x069d, B:237:0x06b7, B:15:0x008f, B:16:0x00a6), top: B:253:0x0001, inners: #4, #5, #12, #14, #18, #22, #32, #33, #34, #36, #37, #38, #39, #38, #37, #36, #35, #34, #32, #31, #30, #28 }] */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int openDevice(String str, CommunicationCallBack communicationCallBack) {
        this.mSendingLock.lock();
        if (this.mOpenState) {
            this.mSendingLock.unlock();
            return 0;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "openDevice(identifiers,cb)");
        BluetoothLog.m114698w(DEBUG_TAG, "mac=" + str);
        BluetoothLog.m114698w(DEBUG_TAG, "commMode = MODE_DUPLEX");
        this.isSearchComplete = true;
        CommunicationManagerBase.stopSearchDevices();
        this.identifiers = str;
        this.mCallback = communicationCallBack;
        this.reconnected = false;
        this.repeatCount = 0;
        this.reconnectSendRepeatCount = 0;
        this.commMode = 1;
        this.mDeviceState_temp = -1;
        this.isreconnectOpen = false;
        this.mSetupBondCondition = new ConditionVariable();
        this.creabBondCount = 0;
        this.isBreakOpenProcess = false;
        readBlockFlag = false;
        this.pairing = false;
        this.msocketLock = new ReentrantLock();
        closeDevice = false;
        this.openFailedReturned = false;
        this.lrcError = false;
        this.lastStateIsConnected = false;
        this.bondState = 0;
        this.needPair_adjust = (short) -1;
        this.isOpenWithPara = false;
        CtrlThread ctrlThread = null;
        Object[] objArr = 0;
        if (this.mScanTimeoutTimer != null) {
            BluetoothLog.m114698w(DEBUG_TAG, "cancel mScanTimeoutTimer--3");
            this.mScanTimeoutTimer.cancel();
            this.mScanTimeoutTimer = null;
        }
        synchronized (this.unpackObjectLock_data) {
            this.curUnpackState = FrameState.STX;
            this.rawDataList.clear();
            this.dataList.clear();
            this.commFrame = new CommFrame();
            this.calcLRC = (byte) 0;
        }
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            BluetoothLog.m114694e(DEBUG_TAG, "bluetooth device is not legal," + str);
            this.mSendingLock.unlock();
            return -1;
        }
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        this.mBtAdapter = bluetoothAdapter;
        BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
        this.btDevice = remoteDevice;
        btDeviceCmp = remoteDevice;
        if (!this.mBtAdapter.isEnabled()) {
            BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is not open,opening now!");
            HandlerThread handlerThread = new HandlerThread("BluetoothOPThread");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            try {
                mContext.registerReceiver(this.sBluezStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), null, handler);
                if (!this.mBtAdapter.enable()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is opening failed !");
                    try {
                        mContext.unregisterReceiver(this.sBluezStateReceiver);
                    } catch (IllegalArgumentException unused) {
                        BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                    } catch (Exception unused2) {
                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--17--");
                    }
                    handlerThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
                this.sOpenBluetoothCondition.block(10000L);
                this.sOpenBluetoothCondition.close();
                try {
                    mContext.unregisterReceiver(this.sBluezStateReceiver);
                } catch (IllegalArgumentException unused3) {
                    BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                } catch (Exception unused4) {
                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--18--");
                }
                handlerThread.quit();
                if (!this.sOpenBluetoothSuccess) {
                    this.mSendingLock.unlock();
                    return -2;
                }
                if (this.mBtAdapter.isDiscovering()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "is discovering, cancelDisCovery");
                    this.mBtAdapter.cancelDiscovery();
                }
                HandlerThread handlerThread2 = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
                this.broadcastThread = handlerThread2;
                handlerThread2.start();
                this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(PAIRING_REQUEST);
                intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
                intentFilter.setPriority(Integer.MAX_VALUE);
                try {
                    try {
                        mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter, null, this.broadcastHandler);
                        this.userCloseDevice = false;
                        BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
                        if (ConnectStateReceiverRegistered) {
                            try {
                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                ConnectStateReceiverRegistered = false;
                            } catch (IllegalArgumentException unused5) {
                                BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--8--");
                            } catch (Exception unused6) {
                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--19--");
                            }
                            HandlerThread handlerThread3 = new HandlerThread("landibluetoothmangerbroadcastthreadconnect");
                            this.broadcastThreadConnect = handlerThread3;
                            handlerThread3.start();
                            this.broadcastHandlerConnect = new Handler(this.broadcastThreadConnect.getLooper());
                            IntentFilter intentFilter2 = new IntentFilter();
                            intentFilter2.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                            intentFilter2.setPriority(Integer.MAX_VALUE);
                            try {
                                mContext.registerReceiver(bluetoothConnectStateRequest, intentFilter2, null, this.broadcastHandlerConnect);
                                ConnectStateReceiverRegistered = true;
                                this.mSetupConnectionSuccess = false;
                                this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                                BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--cancelDiscovery");
                                this.mBtAdapter.cancelDiscovery();
                                BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                                if (this.needPair != 0) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "par file indicate this phone can not pair here.");
                                    this.mSetupConnectionThread.setDaemon(true);
                                    this.mSetupConnectionThread.start();
                                    setDeviceState(1);
                                } else if (remoteDevice.getBondState() == 10) {
                                    this.bondedLastTime = false;
                                    try {
                                        if (!ClsUtils.createBond(remoteDevice.getClass(), remoteDevice)) {
                                            BluetoothLog.m114694e(DEBUG_TAG, "ClsUtils.createBond fail.");
                                            this.mSetupConnectionThread.setDaemon(true);
                                            this.mSetupConnectionThread.start();
                                            setDeviceState(1);
                                        } else {
                                            BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--wait pair");
                                            boolean zBlock = this.mSetupBondCondition.block(40000L);
                                            this.mSetupBondCondition.close();
                                            this.mSetupBondCondition = null;
                                            if (remoteDevice.getBondState() == 12) {
                                                this.mSetupConnectionThread.setDaemon(true);
                                                this.mSetupConnectionThread.start();
                                                setDeviceState(1);
                                            } else {
                                                BluetoothLog.m114693d(DEBUG_TAG, "pairing=" + this.pairing + ",block ret=" + zBlock + ",creabBondCount=" + this.creabBondCount);
                                                boolean z11 = this.pairing;
                                                if (!z11 && !zBlock) {
                                                    this.needPair_adjust = (short) 0;
                                                    this.mSetupConnectionThread.setDaemon(true);
                                                    this.mSetupConnectionThread.start();
                                                    setDeviceState(1);
                                                } else if (!z11 && this.creabBondCount >= 6) {
                                                    this.needPair_adjust = (short) 0;
                                                    this.mSetupConnectionThread.setDaemon(true);
                                                    this.mSetupConnectionThread.start();
                                                    setDeviceState(1);
                                                } else {
                                                    this.broadcastThread.quit();
                                                    try {
                                                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                                    } catch (IllegalArgumentException unused7) {
                                                        BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--4");
                                                    } catch (Exception unused8) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--21--");
                                                    }
                                                    HandlerThread handlerThread4 = this.broadcastThreadConnect;
                                                    if (handlerThread4 != null) {
                                                        handlerThread4.quit();
                                                        this.broadcastThreadConnect = null;
                                                    } else {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                                    }
                                                    try {
                                                        mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                        ConnectStateReceiverRegistered = false;
                                                    } catch (IllegalArgumentException unused9) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                                    } catch (Exception unused10) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--22--");
                                                    }
                                                    setDeviceState(0);
                                                    SetupConnectionThread setupConnectionThread = this.mSetupConnectionThread;
                                                    if (setupConnectionThread != null) {
                                                        setupConnectionThread.cancel();
                                                        try {
                                                            this.mSetupConnectionThread.interrupt();
                                                        } catch (Exception e12) {
                                                            BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e12);
                                                        }
                                                        this.mSetupConnectionThread = null;
                                                    }
                                                    try {
                                                        Thread.sleep(100L);
                                                    } catch (InterruptedException e13) {
                                                        e13.printStackTrace();
                                                    }
                                                    BluetoothLog.m114694e(DEBUG_TAG, "opendevice--pair timeout or pinCode wrong");
                                                    this.mSendingLock.unlock();
                                                    return -2;
                                                }
                                            }
                                        }
                                    } catch (Exception e14) {
                                        e14.printStackTrace();
                                        BluetoothLog.m114694e(DEBUG_TAG, "Exception e--ClsUtils.createBond fail.");
                                        SetupConnectionThread setupConnectionThread2 = this.mSetupConnectionThread;
                                        if (setupConnectionThread2 != null) {
                                            setupConnectionThread2.setDaemon(true);
                                            this.mSetupConnectionThread.start();
                                            setDeviceState(1);
                                        } else {
                                            BluetoothLog.m114694e(DEBUG_TAG, "mSetupConnectionThread=null--2--");
                                            this.broadcastThread.quit();
                                            try {
                                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                            } catch (IllegalArgumentException unused11) {
                                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--4");
                                            } catch (Exception unused12) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--21--");
                                            }
                                            HandlerThread handlerThread5 = this.broadcastThreadConnect;
                                            if (handlerThread5 != null) {
                                                handlerThread5.quit();
                                                this.broadcastThreadConnect = null;
                                            } else {
                                                BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                            }
                                            try {
                                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                ConnectStateReceiverRegistered = false;
                                            } catch (IllegalArgumentException unused13) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                            } catch (Exception unused14) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--22--");
                                            }
                                            setDeviceState(0);
                                            SetupConnectionThread setupConnectionThread3 = this.mSetupConnectionThread;
                                            if (setupConnectionThread3 != null) {
                                                setupConnectionThread3.cancel();
                                                try {
                                                    this.mSetupConnectionThread.interrupt();
                                                } catch (Exception e15) {
                                                    BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e15);
                                                }
                                                this.mSetupConnectionThread = null;
                                                try {
                                                    Thread.sleep(100L);
                                                } catch (InterruptedException e16) {
                                                    e16.printStackTrace();
                                                }
                                                BluetoothLog.m114694e(DEBUG_TAG, "opendevice--mSetupConnectionThread=null,return -2");
                                                this.mSendingLock.unlock();
                                                return -2;
                                            }
                                            Thread.sleep(100L);
                                            BluetoothLog.m114694e(DEBUG_TAG, "opendevice--mSetupConnectionThread=null,return -2");
                                            this.mSendingLock.unlock();
                                            return -2;
                                        }
                                    }
                                } else {
                                    this.bondedLastTime = true;
                                    BluetoothLog.m114698w(DEBUG_TAG, "bonded last time, connect directly");
                                    this.mSetupConnectionThread.setDaemon(true);
                                    this.mSetupConnectionThread.start();
                                    setDeviceState(1);
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                this.mSetupConnectionCondition.block(60000L);
                                this.mSetupConnectionCondition.close();
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                TestMode_notDelay = false;
                                this.broadcastThread.quit();
                                try {
                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                } catch (IllegalArgumentException unused15) {
                                    BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--6");
                                } catch (Exception unused16) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--23--");
                                }
                                if (!this.mSetupConnectionSuccess) {
                                    if (this.isBreakOpenProcess) {
                                        BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed,beacuse user BreakOpenProcess--2");
                                        closeResourceInner();
                                        this.mSendingLock.unlock();
                                        return -2;
                                    }
                                    BluetoothLog.m114694e(DEBUG_TAG, "creat CtrlThread");
                                    CtrlThread ctrlThread2 = new CtrlThread(this, ctrlThread);
                                    this.mCtrlThread = ctrlThread2;
                                    ctrlThread2.start();
                                    BluetoothLog.m114694e(DEBUG_TAG, "creat UnpackDataThread");
                                    UnpackDataThread unpackDataThread = new UnpackDataThread(this, objArr == true ? 1 : 0);
                                    this.mUnpackDataThread = unpackDataThread;
                                    unpackDataThread.start();
                                    try {
                                        Thread.sleep(100L);
                                    } catch (InterruptedException e17) {
                                        e17.printStackTrace();
                                    }
                                    this.mOpenState = true;
                                    this.mSendingState = false;
                                    setDeviceState(2);
                                    this.mSetupConnectionThread = null;
                                    BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth success");
                                    this.mSendingLock.unlock();
                                    return 0;
                                }
                                BluetoothLog.m114694e(DEBUG_TAG, "mSetupConnectionSuccess=" + this.mSetupConnectionSuccess);
                                HandlerThread handlerThread6 = this.broadcastThreadConnect;
                                if (handlerThread6 != null) {
                                    handlerThread6.quit();
                                    this.broadcastThreadConnect = null;
                                } else {
                                    BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                }
                                try {
                                    mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                    ConnectStateReceiverRegistered = false;
                                } catch (IllegalArgumentException unused17) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                } catch (Exception unused18) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--24--");
                                }
                                this.openFailedReturned = true;
                                setDeviceState(0);
                                if (this.mSetupConnectionThread != null) {
                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.8
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() throws InterruptedException, IOException {
                                            BluetoothManager.this.mSetupConnectionThread.cancel();
                                            BluetoothManager.this.mSetupThreadCancelCondition.open();
                                        }
                                    }.start();
                                    this.mSetupThreadCancelCondition.block(10000L);
                                    this.mSetupThreadCancelCondition.close();
                                    try {
                                        this.mSetupConnectionThread.interrupt();
                                    } catch (Exception e18) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e18);
                                    }
                                    this.mSetupConnectionThread = null;
                                    try {
                                        Thread.sleep(100L);
                                    } catch (InterruptedException e19) {
                                        e19.printStackTrace();
                                    }
                                    BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed");
                                    this.mSendingLock.unlock();
                                    return jCurrentTimeMillis2 <= 59000 ? -3 : -2;
                                }
                                Thread.sleep(100L);
                                BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed");
                                this.mSendingLock.unlock();
                                if (jCurrentTimeMillis2 <= 59000) {
                                }
                            } catch (IllegalStateException e21) {
                                e21.printStackTrace();
                                BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--3-2-");
                                this.broadcastThread.quit();
                                try {
                                    try {
                                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                    } catch (IllegalArgumentException unused19) {
                                        BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-2");
                                    }
                                } catch (Exception unused20) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--20--");
                                }
                                this.broadcastThreadConnect.quit();
                                this.mSendingLock.unlock();
                                return -2;
                            } catch (Exception e22) {
                                e22.printStackTrace();
                                BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--8--");
                                this.broadcastThread.quit();
                                try {
                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                } catch (IllegalArgumentException unused21) {
                                    BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-2");
                                } catch (Exception unused22) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--20--");
                                }
                                this.broadcastThreadConnect.quit();
                                this.mSendingLock.unlock();
                                return -2;
                            }
                        } else {
                            this.mSetupConnectionSuccess = false;
                            this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                            BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--cancelDiscovery");
                            this.mBtAdapter.cancelDiscovery();
                            BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                            if (this.needPair != 0) {
                            }
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            this.mSetupConnectionCondition.block(60000L);
                            this.mSetupConnectionCondition.close();
                            long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis3;
                            TestMode_notDelay = false;
                            this.broadcastThread.quit();
                            mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            if (!this.mSetupConnectionSuccess) {
                            }
                        }
                    } catch (IllegalStateException e23) {
                        e23.printStackTrace();
                        BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--2-2-");
                        this.broadcastThread.quit();
                        this.mSendingLock.unlock();
                        return -2;
                    }
                } catch (Exception e24) {
                    e24.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--7--");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
            } catch (IllegalStateException e25) {
                e25.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--1-2-");
                handlerThread.quit();
                this.mSendingLock.unlock();
                return -2;
            } catch (Exception e26) {
                e26.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--6--");
                handlerThread.quit();
                this.mSendingLock.unlock();
                return -2;
            }
        } else {
            if (this.mBtAdapter.isDiscovering()) {
            }
            HandlerThread handlerThread22 = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
            this.broadcastThread = handlerThread22;
            handlerThread22.start();
            this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
            IntentFilter intentFilter3 = new IntentFilter();
            intentFilter3.addAction(PAIRING_REQUEST);
            intentFilter3.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter3.setPriority(Integer.MAX_VALUE);
            mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter3, null, this.broadcastHandler);
            this.userCloseDevice = false;
            BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
            if (ConnectStateReceiverRegistered) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02fa A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #24 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0095, B:19:0x00a5, B:20:0x00a7, B:23:0x00c0, B:25:0x00c6, B:28:0x00e2, B:30:0x00f9, B:32:0x0118, B:36:0x0120, B:37:0x012f, B:39:0x0137, B:40:0x0140, B:44:0x015b, B:42:0x0148, B:43:0x0152, B:47:0x0165, B:48:0x016f, B:52:0x018a, B:54:0x0191, B:50:0x0177, B:51:0x0181, B:61:0x019c, B:64:0x01b2, B:35:0x011d, B:67:0x01c8, B:69:0x01d0, B:70:0x01de, B:71:0x020f, B:72:0x0218, B:74:0x0235, B:78:0x0252, B:79:0x027a, B:80:0x0283, B:85:0x028a, B:86:0x029b, B:90:0x02b6, B:88:0x02a3, B:89:0x02ad, B:93:0x02c2, B:94:0x02d3, B:98:0x02ee, B:96:0x02db, B:97:0x02e5, B:101:0x02fa, B:103:0x032e, B:183:0x055d, B:184:0x057a, B:188:0x0595, B:190:0x0599, B:192:0x059d, B:195:0x05b0, B:196:0x05d6, B:200:0x05de, B:199:0x05db, B:203:0x05f8, B:205:0x0613, B:207:0x0622, B:211:0x063f, B:213:0x0648, B:214:0x065c, B:218:0x0676, B:217:0x0661, B:219:0x0678, B:223:0x0680, B:222:0x067d, B:209:0x062c, B:210:0x0636, B:206:0x0619, B:186:0x0582, B:187:0x058c, B:104:0x0346, B:106:0x034e, B:107:0x0350, B:109:0x035a, B:112:0x0375, B:114:0x0396, B:115:0x03a5, B:118:0x03d6, B:120:0x03e9, B:122:0x03ee, B:123:0x03ff, B:124:0x0404, B:128:0x041f, B:130:0x0423, B:132:0x0432, B:136:0x044f, B:138:0x0456, B:139:0x045b, B:143:0x0475, B:142:0x0460, B:144:0x0477, B:148:0x047f, B:147:0x047c, B:134:0x043c, B:135:0x0446, B:131:0x0429, B:126:0x040c, B:127:0x0416, B:151:0x048f, B:153:0x049f, B:154:0x04ac, B:155:0x04ba, B:159:0x04d5, B:161:0x04d9, B:163:0x04e8, B:167:0x0505, B:169:0x050c, B:170:0x0511, B:174:0x052b, B:173:0x0516, B:175:0x052d, B:179:0x0535, B:178:0x0532, B:165:0x04f2, B:166:0x04fc, B:162:0x04df, B:157:0x04c2, B:158:0x04cc, B:182:0x0545, B:76:0x023f, B:77:0x0249, B:234:0x069d, B:237:0x06b5, B:242:0x06cf, B:13:0x0045, B:15:0x0049, B:243:0x06d0, B:21:0x00a8, B:22:0x00bf), top: B:261:0x0001, inners: #5, #6, #11, #13, #18, #22, #26, #29, #30, #31, #32, #33, #36, #37, #39, #38, #37, #35, #34, #33, #32, #31, #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x032e A[Catch: all -> 0x0012, TryCatch #24 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0095, B:19:0x00a5, B:20:0x00a7, B:23:0x00c0, B:25:0x00c6, B:28:0x00e2, B:30:0x00f9, B:32:0x0118, B:36:0x0120, B:37:0x012f, B:39:0x0137, B:40:0x0140, B:44:0x015b, B:42:0x0148, B:43:0x0152, B:47:0x0165, B:48:0x016f, B:52:0x018a, B:54:0x0191, B:50:0x0177, B:51:0x0181, B:61:0x019c, B:64:0x01b2, B:35:0x011d, B:67:0x01c8, B:69:0x01d0, B:70:0x01de, B:71:0x020f, B:72:0x0218, B:74:0x0235, B:78:0x0252, B:79:0x027a, B:80:0x0283, B:85:0x028a, B:86:0x029b, B:90:0x02b6, B:88:0x02a3, B:89:0x02ad, B:93:0x02c2, B:94:0x02d3, B:98:0x02ee, B:96:0x02db, B:97:0x02e5, B:101:0x02fa, B:103:0x032e, B:183:0x055d, B:184:0x057a, B:188:0x0595, B:190:0x0599, B:192:0x059d, B:195:0x05b0, B:196:0x05d6, B:200:0x05de, B:199:0x05db, B:203:0x05f8, B:205:0x0613, B:207:0x0622, B:211:0x063f, B:213:0x0648, B:214:0x065c, B:218:0x0676, B:217:0x0661, B:219:0x0678, B:223:0x0680, B:222:0x067d, B:209:0x062c, B:210:0x0636, B:206:0x0619, B:186:0x0582, B:187:0x058c, B:104:0x0346, B:106:0x034e, B:107:0x0350, B:109:0x035a, B:112:0x0375, B:114:0x0396, B:115:0x03a5, B:118:0x03d6, B:120:0x03e9, B:122:0x03ee, B:123:0x03ff, B:124:0x0404, B:128:0x041f, B:130:0x0423, B:132:0x0432, B:136:0x044f, B:138:0x0456, B:139:0x045b, B:143:0x0475, B:142:0x0460, B:144:0x0477, B:148:0x047f, B:147:0x047c, B:134:0x043c, B:135:0x0446, B:131:0x0429, B:126:0x040c, B:127:0x0416, B:151:0x048f, B:153:0x049f, B:154:0x04ac, B:155:0x04ba, B:159:0x04d5, B:161:0x04d9, B:163:0x04e8, B:167:0x0505, B:169:0x050c, B:170:0x0511, B:174:0x052b, B:173:0x0516, B:175:0x052d, B:179:0x0535, B:178:0x0532, B:165:0x04f2, B:166:0x04fc, B:162:0x04df, B:157:0x04c2, B:158:0x04cc, B:182:0x0545, B:76:0x023f, B:77:0x0249, B:234:0x069d, B:237:0x06b5, B:242:0x06cf, B:13:0x0045, B:15:0x0049, B:243:0x06d0, B:21:0x00a8, B:22:0x00bf), top: B:261:0x0001, inners: #5, #6, #11, #13, #18, #22, #26, #29, #30, #31, #32, #33, #36, #37, #39, #38, #37, #35, #34, #33, #32, #31, #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0346 A[Catch: all -> 0x0012, TryCatch #24 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0095, B:19:0x00a5, B:20:0x00a7, B:23:0x00c0, B:25:0x00c6, B:28:0x00e2, B:30:0x00f9, B:32:0x0118, B:36:0x0120, B:37:0x012f, B:39:0x0137, B:40:0x0140, B:44:0x015b, B:42:0x0148, B:43:0x0152, B:47:0x0165, B:48:0x016f, B:52:0x018a, B:54:0x0191, B:50:0x0177, B:51:0x0181, B:61:0x019c, B:64:0x01b2, B:35:0x011d, B:67:0x01c8, B:69:0x01d0, B:70:0x01de, B:71:0x020f, B:72:0x0218, B:74:0x0235, B:78:0x0252, B:79:0x027a, B:80:0x0283, B:85:0x028a, B:86:0x029b, B:90:0x02b6, B:88:0x02a3, B:89:0x02ad, B:93:0x02c2, B:94:0x02d3, B:98:0x02ee, B:96:0x02db, B:97:0x02e5, B:101:0x02fa, B:103:0x032e, B:183:0x055d, B:184:0x057a, B:188:0x0595, B:190:0x0599, B:192:0x059d, B:195:0x05b0, B:196:0x05d6, B:200:0x05de, B:199:0x05db, B:203:0x05f8, B:205:0x0613, B:207:0x0622, B:211:0x063f, B:213:0x0648, B:214:0x065c, B:218:0x0676, B:217:0x0661, B:219:0x0678, B:223:0x0680, B:222:0x067d, B:209:0x062c, B:210:0x0636, B:206:0x0619, B:186:0x0582, B:187:0x058c, B:104:0x0346, B:106:0x034e, B:107:0x0350, B:109:0x035a, B:112:0x0375, B:114:0x0396, B:115:0x03a5, B:118:0x03d6, B:120:0x03e9, B:122:0x03ee, B:123:0x03ff, B:124:0x0404, B:128:0x041f, B:130:0x0423, B:132:0x0432, B:136:0x044f, B:138:0x0456, B:139:0x045b, B:143:0x0475, B:142:0x0460, B:144:0x0477, B:148:0x047f, B:147:0x047c, B:134:0x043c, B:135:0x0446, B:131:0x0429, B:126:0x040c, B:127:0x0416, B:151:0x048f, B:153:0x049f, B:154:0x04ac, B:155:0x04ba, B:159:0x04d5, B:161:0x04d9, B:163:0x04e8, B:167:0x0505, B:169:0x050c, B:170:0x0511, B:174:0x052b, B:173:0x0516, B:175:0x052d, B:179:0x0535, B:178:0x0532, B:165:0x04f2, B:166:0x04fc, B:162:0x04df, B:157:0x04c2, B:158:0x04cc, B:182:0x0545, B:76:0x023f, B:77:0x0249, B:234:0x069d, B:237:0x06b5, B:242:0x06cf, B:13:0x0045, B:15:0x0049, B:243:0x06d0, B:21:0x00a8, B:22:0x00bf), top: B:261:0x0001, inners: #5, #6, #11, #13, #18, #22, #26, #29, #30, #31, #32, #33, #36, #37, #39, #38, #37, #35, #34, #33, #32, #31, #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0599 A[Catch: all -> 0x0012, TryCatch #24 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0095, B:19:0x00a5, B:20:0x00a7, B:23:0x00c0, B:25:0x00c6, B:28:0x00e2, B:30:0x00f9, B:32:0x0118, B:36:0x0120, B:37:0x012f, B:39:0x0137, B:40:0x0140, B:44:0x015b, B:42:0x0148, B:43:0x0152, B:47:0x0165, B:48:0x016f, B:52:0x018a, B:54:0x0191, B:50:0x0177, B:51:0x0181, B:61:0x019c, B:64:0x01b2, B:35:0x011d, B:67:0x01c8, B:69:0x01d0, B:70:0x01de, B:71:0x020f, B:72:0x0218, B:74:0x0235, B:78:0x0252, B:79:0x027a, B:80:0x0283, B:85:0x028a, B:86:0x029b, B:90:0x02b6, B:88:0x02a3, B:89:0x02ad, B:93:0x02c2, B:94:0x02d3, B:98:0x02ee, B:96:0x02db, B:97:0x02e5, B:101:0x02fa, B:103:0x032e, B:183:0x055d, B:184:0x057a, B:188:0x0595, B:190:0x0599, B:192:0x059d, B:195:0x05b0, B:196:0x05d6, B:200:0x05de, B:199:0x05db, B:203:0x05f8, B:205:0x0613, B:207:0x0622, B:211:0x063f, B:213:0x0648, B:214:0x065c, B:218:0x0676, B:217:0x0661, B:219:0x0678, B:223:0x0680, B:222:0x067d, B:209:0x062c, B:210:0x0636, B:206:0x0619, B:186:0x0582, B:187:0x058c, B:104:0x0346, B:106:0x034e, B:107:0x0350, B:109:0x035a, B:112:0x0375, B:114:0x0396, B:115:0x03a5, B:118:0x03d6, B:120:0x03e9, B:122:0x03ee, B:123:0x03ff, B:124:0x0404, B:128:0x041f, B:130:0x0423, B:132:0x0432, B:136:0x044f, B:138:0x0456, B:139:0x045b, B:143:0x0475, B:142:0x0460, B:144:0x0477, B:148:0x047f, B:147:0x047c, B:134:0x043c, B:135:0x0446, B:131:0x0429, B:126:0x040c, B:127:0x0416, B:151:0x048f, B:153:0x049f, B:154:0x04ac, B:155:0x04ba, B:159:0x04d5, B:161:0x04d9, B:163:0x04e8, B:167:0x0505, B:169:0x050c, B:170:0x0511, B:174:0x052b, B:173:0x0516, B:175:0x052d, B:179:0x0535, B:178:0x0532, B:165:0x04f2, B:166:0x04fc, B:162:0x04df, B:157:0x04c2, B:158:0x04cc, B:182:0x0545, B:76:0x023f, B:77:0x0249, B:234:0x069d, B:237:0x06b5, B:242:0x06cf, B:13:0x0045, B:15:0x0049, B:243:0x06d0, B:21:0x00a8, B:22:0x00bf), top: B:261:0x0001, inners: #5, #6, #11, #13, #18, #22, #26, #29, #30, #31, #32, #33, #36, #37, #39, #38, #37, #35, #34, #33, #32, #31, #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05f8 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #24 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0095, B:19:0x00a5, B:20:0x00a7, B:23:0x00c0, B:25:0x00c6, B:28:0x00e2, B:30:0x00f9, B:32:0x0118, B:36:0x0120, B:37:0x012f, B:39:0x0137, B:40:0x0140, B:44:0x015b, B:42:0x0148, B:43:0x0152, B:47:0x0165, B:48:0x016f, B:52:0x018a, B:54:0x0191, B:50:0x0177, B:51:0x0181, B:61:0x019c, B:64:0x01b2, B:35:0x011d, B:67:0x01c8, B:69:0x01d0, B:70:0x01de, B:71:0x020f, B:72:0x0218, B:74:0x0235, B:78:0x0252, B:79:0x027a, B:80:0x0283, B:85:0x028a, B:86:0x029b, B:90:0x02b6, B:88:0x02a3, B:89:0x02ad, B:93:0x02c2, B:94:0x02d3, B:98:0x02ee, B:96:0x02db, B:97:0x02e5, B:101:0x02fa, B:103:0x032e, B:183:0x055d, B:184:0x057a, B:188:0x0595, B:190:0x0599, B:192:0x059d, B:195:0x05b0, B:196:0x05d6, B:200:0x05de, B:199:0x05db, B:203:0x05f8, B:205:0x0613, B:207:0x0622, B:211:0x063f, B:213:0x0648, B:214:0x065c, B:218:0x0676, B:217:0x0661, B:219:0x0678, B:223:0x0680, B:222:0x067d, B:209:0x062c, B:210:0x0636, B:206:0x0619, B:186:0x0582, B:187:0x058c, B:104:0x0346, B:106:0x034e, B:107:0x0350, B:109:0x035a, B:112:0x0375, B:114:0x0396, B:115:0x03a5, B:118:0x03d6, B:120:0x03e9, B:122:0x03ee, B:123:0x03ff, B:124:0x0404, B:128:0x041f, B:130:0x0423, B:132:0x0432, B:136:0x044f, B:138:0x0456, B:139:0x045b, B:143:0x0475, B:142:0x0460, B:144:0x0477, B:148:0x047f, B:147:0x047c, B:134:0x043c, B:135:0x0446, B:131:0x0429, B:126:0x040c, B:127:0x0416, B:151:0x048f, B:153:0x049f, B:154:0x04ac, B:155:0x04ba, B:159:0x04d5, B:161:0x04d9, B:163:0x04e8, B:167:0x0505, B:169:0x050c, B:170:0x0511, B:174:0x052b, B:173:0x0516, B:175:0x052d, B:179:0x0535, B:178:0x0532, B:165:0x04f2, B:166:0x04fc, B:162:0x04df, B:157:0x04c2, B:158:0x04cc, B:182:0x0545, B:76:0x023f, B:77:0x0249, B:234:0x069d, B:237:0x06b5, B:242:0x06cf, B:13:0x0045, B:15:0x0049, B:243:0x06d0, B:21:0x00a8, B:22:0x00bf), top: B:261:0x0001, inners: #5, #6, #11, #13, #18, #22, #26, #29, #30, #31, #32, #33, #36, #37, #39, #38, #37, #35, #34, #33, #32, #31, #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0695 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0697 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0235 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d0 A[Catch: all -> 0x0012, TryCatch #24 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0095, B:19:0x00a5, B:20:0x00a7, B:23:0x00c0, B:25:0x00c6, B:28:0x00e2, B:30:0x00f9, B:32:0x0118, B:36:0x0120, B:37:0x012f, B:39:0x0137, B:40:0x0140, B:44:0x015b, B:42:0x0148, B:43:0x0152, B:47:0x0165, B:48:0x016f, B:52:0x018a, B:54:0x0191, B:50:0x0177, B:51:0x0181, B:61:0x019c, B:64:0x01b2, B:35:0x011d, B:67:0x01c8, B:69:0x01d0, B:70:0x01de, B:71:0x020f, B:72:0x0218, B:74:0x0235, B:78:0x0252, B:79:0x027a, B:80:0x0283, B:85:0x028a, B:86:0x029b, B:90:0x02b6, B:88:0x02a3, B:89:0x02ad, B:93:0x02c2, B:94:0x02d3, B:98:0x02ee, B:96:0x02db, B:97:0x02e5, B:101:0x02fa, B:103:0x032e, B:183:0x055d, B:184:0x057a, B:188:0x0595, B:190:0x0599, B:192:0x059d, B:195:0x05b0, B:196:0x05d6, B:200:0x05de, B:199:0x05db, B:203:0x05f8, B:205:0x0613, B:207:0x0622, B:211:0x063f, B:213:0x0648, B:214:0x065c, B:218:0x0676, B:217:0x0661, B:219:0x0678, B:223:0x0680, B:222:0x067d, B:209:0x062c, B:210:0x0636, B:206:0x0619, B:186:0x0582, B:187:0x058c, B:104:0x0346, B:106:0x034e, B:107:0x0350, B:109:0x035a, B:112:0x0375, B:114:0x0396, B:115:0x03a5, B:118:0x03d6, B:120:0x03e9, B:122:0x03ee, B:123:0x03ff, B:124:0x0404, B:128:0x041f, B:130:0x0423, B:132:0x0432, B:136:0x044f, B:138:0x0456, B:139:0x045b, B:143:0x0475, B:142:0x0460, B:144:0x0477, B:148:0x047f, B:147:0x047c, B:134:0x043c, B:135:0x0446, B:131:0x0429, B:126:0x040c, B:127:0x0416, B:151:0x048f, B:153:0x049f, B:154:0x04ac, B:155:0x04ba, B:159:0x04d5, B:161:0x04d9, B:163:0x04e8, B:167:0x0505, B:169:0x050c, B:170:0x0511, B:174:0x052b, B:173:0x0516, B:175:0x052d, B:179:0x0535, B:178:0x0532, B:165:0x04f2, B:166:0x04fc, B:162:0x04df, B:157:0x04c2, B:158:0x04cc, B:182:0x0545, B:76:0x023f, B:77:0x0249, B:234:0x069d, B:237:0x06b5, B:242:0x06cf, B:13:0x0045, B:15:0x0049, B:243:0x06d0, B:21:0x00a8, B:22:0x00bf), top: B:261:0x0001, inners: #5, #6, #11, #13, #18, #22, #26, #29, #30, #31, #32, #33, #36, #37, #39, #38, #37, #35, #34, #33, #32, #31, #30 }] */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int openDeviceWithSetpin(String str, String str2, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode) {
        this.mSendingLock.lock();
        if (this.mOpenState) {
            this.mSendingLock.unlock();
            return 0;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "openDeviceWithSetpin(identifiers,pinCode,cb,mode)");
        BluetoothLog.m114698w(DEBUG_TAG, "mac=" + str);
        if (communicationMode == CommunicationManagerBase.CommunicationMode.MODE_DUPLEX) {
            this.commMode = 1;
            BluetoothLog.m114698w(DEBUG_TAG, "opening device--CommunicationMode=MODE_DUPLEX");
        } else if (communicationMode == CommunicationManagerBase.CommunicationMode.MODE_MASTERSLAVE) {
            this.commMode = 0;
            BluetoothLog.m114698w(DEBUG_TAG, "opening device--CommunicationMode=MODE_MASTERSLAVE");
        } else {
            BluetoothLog.m114698w(DEBUG_TAG, "opening device--CommunicationMode error");
            this.mSendingLock.unlock();
            return -3;
        }
        this.isSearchComplete = true;
        CommunicationManagerBase.stopSearchDevices();
        this.needSetpin = true;
        this.pinCode = str2;
        this.identifiers = str;
        this.mCallback = communicationCallBack;
        this.reconnected = false;
        this.repeatCount = 0;
        this.reconnectSendRepeatCount = 0;
        this.mDeviceState_temp = -1;
        this.isreconnectOpen = false;
        this.mSetupBondCondition = new ConditionVariable();
        this.creabBondCount = 0;
        this.isBreakOpenProcess = false;
        readBlockFlag = false;
        this.pairing = false;
        this.msocketLock = new ReentrantLock();
        closeDevice = false;
        this.openFailedReturned = false;
        this.lrcError = false;
        this.lastStateIsConnected = false;
        this.bondState = 0;
        this.needPair_adjust = (short) -1;
        this.isOpenWithPara = false;
        CtrlThread ctrlThread = null;
        Object[] objArr = 0;
        if (this.mScanTimeoutTimer != null) {
            BluetoothLog.m114698w(DEBUG_TAG, "cancel mScanTimeoutTimer--5");
            this.mScanTimeoutTimer.cancel();
            this.mScanTimeoutTimer = null;
        }
        synchronized (this.unpackObjectLock_data) {
            this.curUnpackState = FrameState.STX;
            this.rawDataList.clear();
            this.dataList.clear();
            this.commFrame = new CommFrame();
            this.calcLRC = (byte) 0;
        }
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            BluetoothLog.m114694e(DEBUG_TAG, "bluetooth device is not legal," + str);
            this.mSendingLock.unlock();
            return -1;
        }
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        this.mBtAdapter = bluetoothAdapter;
        BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
        this.btDevice = remoteDevice;
        btDeviceCmp = remoteDevice;
        if (!this.mBtAdapter.isEnabled()) {
            BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is not open,opening now!");
            HandlerThread handlerThread = new HandlerThread("BluetoothOPThread");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            try {
                mContext.registerReceiver(this.sBluezStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), null, handler);
                if (!this.mBtAdapter.enable()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is opening failed !");
                    try {
                        mContext.unregisterReceiver(this.sBluezStateReceiver);
                    } catch (IllegalArgumentException unused) {
                        BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                    } catch (Exception unused2) {
                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--33--");
                    }
                    handlerThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
                this.sOpenBluetoothCondition.block(10000L);
                this.sOpenBluetoothCondition.close();
                try {
                    mContext.unregisterReceiver(this.sBluezStateReceiver);
                } catch (IllegalArgumentException unused3) {
                    BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                } catch (Exception unused4) {
                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--34--");
                }
                handlerThread.quit();
                if (!this.sOpenBluetoothSuccess) {
                    this.mSendingLock.unlock();
                    return -2;
                }
                if (this.mBtAdapter.isDiscovering()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "is discovering, cancelDisCovery");
                    this.mBtAdapter.cancelDiscovery();
                }
                HandlerThread handlerThread2 = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
                this.broadcastThread = handlerThread2;
                handlerThread2.start();
                this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(PAIRING_REQUEST);
                intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
                intentFilter.setPriority(Integer.MAX_VALUE);
                try {
                    mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter, null, this.broadcastHandler);
                    this.userCloseDevice = false;
                    BluetoothLog.m114698w(DEBUG_TAG, "opendeviceWithsetpin()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
                    if (ConnectStateReceiverRegistered) {
                        try {
                            mContext.unregisterReceiver(bluetoothConnectStateRequest);
                            ConnectStateReceiverRegistered = false;
                        } catch (IllegalArgumentException unused5) {
                            BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--9--");
                        } catch (Exception unused6) {
                            BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--35--");
                        }
                        HandlerThread handlerThread3 = new HandlerThread("landibluetoothmangerbroadcastthreadconnect");
                        this.broadcastThreadConnect = handlerThread3;
                        handlerThread3.start();
                        this.broadcastHandlerConnect = new Handler(this.broadcastThreadConnect.getLooper());
                        IntentFilter intentFilter2 = new IntentFilter();
                        intentFilter2.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                        intentFilter2.setPriority(Integer.MAX_VALUE);
                        try {
                            try {
                                mContext.registerReceiver(bluetoothConnectStateRequest, intentFilter2, null, this.broadcastHandlerConnect);
                                ConnectStateReceiverRegistered = true;
                                this.mSetupConnectionSuccess = false;
                                this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                                BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--cancelDiscovery");
                                this.mBtAdapter.cancelDiscovery();
                                BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                                if (this.needPair != 0) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "par file indicate this phone can not pair here.");
                                    this.mSetupConnectionThread.setDaemon(true);
                                    this.mSetupConnectionThread.start();
                                    setDeviceState(1);
                                } else if (remoteDevice.getBondState() == 10) {
                                    this.bondedLastTime = false;
                                    try {
                                        if (!ClsUtils.createBond(remoteDevice.getClass(), remoteDevice)) {
                                            BluetoothLog.m114694e(DEBUG_TAG, "ClsUtils.createBond fail.");
                                            this.mSetupConnectionThread.setDaemon(true);
                                            this.mSetupConnectionThread.start();
                                            setDeviceState(1);
                                        } else {
                                            BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--wait pair");
                                            boolean zBlock = this.mSetupBondCondition.block(40000L);
                                            this.mSetupBondCondition.close();
                                            this.mSetupBondCondition = null;
                                            if (remoteDevice.getBondState() == 12) {
                                                this.mSetupConnectionThread.setDaemon(true);
                                                this.mSetupConnectionThread.start();
                                                setDeviceState(1);
                                            } else {
                                                BluetoothLog.m114693d(DEBUG_TAG, "pairing=" + this.pairing + ",block ret=" + zBlock + ",creabBondCount=" + this.creabBondCount);
                                                boolean z11 = this.pairing;
                                                if (!z11 && !zBlock) {
                                                    this.needPair_adjust = (short) 0;
                                                    this.mSetupConnectionThread.setDaemon(true);
                                                    this.mSetupConnectionThread.start();
                                                    setDeviceState(1);
                                                } else if (!z11 && this.creabBondCount >= 6) {
                                                    this.needPair_adjust = (short) 0;
                                                    this.mSetupConnectionThread.setDaemon(true);
                                                    this.mSetupConnectionThread.start();
                                                    setDeviceState(1);
                                                } else {
                                                    this.broadcastThread.quit();
                                                    try {
                                                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                                    } catch (IllegalArgumentException unused7) {
                                                        BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--10");
                                                    } catch (Exception unused8) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--37--");
                                                    }
                                                    HandlerThread handlerThread4 = this.broadcastThreadConnect;
                                                    if (handlerThread4 != null) {
                                                        handlerThread4.quit();
                                                        this.broadcastThreadConnect = null;
                                                    } else {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                                    }
                                                    try {
                                                        mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                        ConnectStateReceiverRegistered = false;
                                                    } catch (IllegalArgumentException unused9) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                                    } catch (Exception unused10) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--38--");
                                                    }
                                                    setDeviceState(0);
                                                    SetupConnectionThread setupConnectionThread = this.mSetupConnectionThread;
                                                    if (setupConnectionThread != null) {
                                                        setupConnectionThread.cancel();
                                                        try {
                                                            this.mSetupConnectionThread.interrupt();
                                                        } catch (Exception e12) {
                                                            BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e12);
                                                        }
                                                        this.mSetupConnectionThread = null;
                                                    }
                                                    try {
                                                        Thread.sleep(100L);
                                                    } catch (InterruptedException e13) {
                                                        e13.printStackTrace();
                                                    }
                                                    BluetoothLog.m114694e(DEBUG_TAG, "opendevice--pair timeout or pinCode wrong");
                                                    this.mSendingLock.unlock();
                                                    return -2;
                                                }
                                            }
                                        }
                                    } catch (Exception e14) {
                                        e14.printStackTrace();
                                        BluetoothLog.m114694e(DEBUG_TAG, "Exception e--ClsUtils.createBond fail.");
                                        SetupConnectionThread setupConnectionThread2 = this.mSetupConnectionThread;
                                        if (setupConnectionThread2 != null) {
                                            setupConnectionThread2.setDaemon(true);
                                            this.mSetupConnectionThread.start();
                                            setDeviceState(1);
                                        } else {
                                            BluetoothLog.m114694e(DEBUG_TAG, "mSetupConnectionThread=null--4--");
                                            this.broadcastThread.quit();
                                            try {
                                                try {
                                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                                } catch (IllegalArgumentException unused11) {
                                                    BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--10");
                                                }
                                            } catch (Exception unused12) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--37--");
                                            }
                                            HandlerThread handlerThread5 = this.broadcastThreadConnect;
                                            if (handlerThread5 != null) {
                                                handlerThread5.quit();
                                                this.broadcastThreadConnect = null;
                                            } else {
                                                BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                            }
                                            try {
                                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                ConnectStateReceiverRegistered = false;
                                            } catch (IllegalArgumentException unused13) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                            } catch (Exception unused14) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--38--");
                                            }
                                            setDeviceState(0);
                                            SetupConnectionThread setupConnectionThread3 = this.mSetupConnectionThread;
                                            if (setupConnectionThread3 != null) {
                                                setupConnectionThread3.cancel();
                                                try {
                                                    this.mSetupConnectionThread.interrupt();
                                                } catch (Exception e15) {
                                                    BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e15);
                                                }
                                                this.mSetupConnectionThread = null;
                                                try {
                                                    Thread.sleep(100L);
                                                } catch (InterruptedException e16) {
                                                    e16.printStackTrace();
                                                }
                                                BluetoothLog.m114694e(DEBUG_TAG, "opendevice--mSetupConnectionThread=null,return -2");
                                                this.mSendingLock.unlock();
                                                return -2;
                                            }
                                            Thread.sleep(100L);
                                            BluetoothLog.m114694e(DEBUG_TAG, "opendevice--mSetupConnectionThread=null,return -2");
                                            this.mSendingLock.unlock();
                                            return -2;
                                        }
                                    }
                                } else {
                                    this.bondedLastTime = true;
                                    BluetoothLog.m114698w(DEBUG_TAG, "bonded last time, connect directly");
                                    this.mSetupConnectionThread.setDaemon(true);
                                    this.mSetupConnectionThread.start();
                                    setDeviceState(1);
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                this.mSetupConnectionCondition.block(60000L);
                                this.mSetupConnectionCondition.close();
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                TestMode_notDelay = false;
                                this.broadcastThread.quit();
                                try {
                                    try {
                                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                    } catch (IllegalArgumentException unused15) {
                                        BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--12");
                                    }
                                } catch (Exception unused16) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--39--");
                                }
                                if (!this.mSetupConnectionSuccess) {
                                    if (this.isBreakOpenProcess) {
                                        BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed,beacuse user BreakOpenProcess--4");
                                        closeResourceInner();
                                        this.mSendingLock.unlock();
                                        return -2;
                                    }
                                    BluetoothLog.m114694e(DEBUG_TAG, "creat CtrlThread");
                                    CtrlThread ctrlThread2 = new CtrlThread(this, ctrlThread);
                                    this.mCtrlThread = ctrlThread2;
                                    ctrlThread2.start();
                                    BluetoothLog.m114694e(DEBUG_TAG, "creat UnpackDataThread");
                                    UnpackDataThread unpackDataThread = new UnpackDataThread(this, objArr == true ? 1 : 0);
                                    this.mUnpackDataThread = unpackDataThread;
                                    unpackDataThread.start();
                                    try {
                                        Thread.sleep(100L);
                                    } catch (InterruptedException e17) {
                                        e17.printStackTrace();
                                    }
                                    this.mOpenState = true;
                                    this.mSendingState = false;
                                    setDeviceState(2);
                                    this.mSetupConnectionThread = null;
                                    BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth success");
                                    this.mSendingLock.unlock();
                                    return 0;
                                }
                                BluetoothLog.m114694e(DEBUG_TAG, "mSetupConnectionSuccess=" + this.mSetupConnectionSuccess);
                                HandlerThread handlerThread6 = this.broadcastThreadConnect;
                                if (handlerThread6 != null) {
                                    handlerThread6.quit();
                                    this.broadcastThreadConnect = null;
                                } else {
                                    BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                }
                                try {
                                    mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                    ConnectStateReceiverRegistered = false;
                                } catch (IllegalArgumentException unused17) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                } catch (Exception unused18) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--40--");
                                }
                                this.openFailedReturned = true;
                                setDeviceState(0);
                                if (this.mSetupConnectionThread != null) {
                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.10
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() throws InterruptedException, IOException {
                                            BluetoothManager.this.mSetupConnectionThread.cancel();
                                            BluetoothManager.this.mSetupThreadCancelCondition.open();
                                        }
                                    }.start();
                                    this.mSetupThreadCancelCondition.block(10000L);
                                    this.mSetupThreadCancelCondition.close();
                                    try {
                                        this.mSetupConnectionThread.interrupt();
                                    } catch (Exception e18) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e18);
                                    }
                                    this.mSetupConnectionThread = null;
                                    try {
                                        Thread.sleep(100L);
                                    } catch (InterruptedException e19) {
                                        e19.printStackTrace();
                                    }
                                    BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed");
                                    this.mSendingLock.unlock();
                                    return jCurrentTimeMillis2 <= 59000 ? -3 : -2;
                                }
                                Thread.sleep(100L);
                                BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed");
                                this.mSendingLock.unlock();
                                if (jCurrentTimeMillis2 <= 59000) {
                                }
                            } catch (IllegalStateException e21) {
                                e21.printStackTrace();
                                BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--3-4-");
                                this.broadcastThread.quit();
                                try {
                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                } catch (IllegalArgumentException unused19) {
                                    BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-4");
                                } catch (Exception unused20) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--36--");
                                }
                                this.broadcastThreadConnect.quit();
                                this.mSendingLock.unlock();
                                return -2;
                            }
                        } catch (Exception e22) {
                            e22.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--14--");
                            this.broadcastThread.quit();
                            try {
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            } catch (IllegalArgumentException unused21) {
                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-4");
                            } catch (Exception unused22) {
                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--36--");
                            }
                            this.broadcastThreadConnect.quit();
                            this.mSendingLock.unlock();
                            return -2;
                        }
                    } else {
                        this.mSetupConnectionSuccess = false;
                        this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                        BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--cancelDiscovery");
                        this.mBtAdapter.cancelDiscovery();
                        BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                        if (this.needPair != 0) {
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        this.mSetupConnectionCondition.block(60000L);
                        this.mSetupConnectionCondition.close();
                        long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis3;
                        TestMode_notDelay = false;
                        this.broadcastThread.quit();
                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                        if (!this.mSetupConnectionSuccess) {
                        }
                    }
                } catch (IllegalStateException e23) {
                    e23.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--2-4-");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                } catch (Exception e24) {
                    e24.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--12--");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
            } catch (IllegalStateException e25) {
                e25.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--1-4-");
                handlerThread.quit();
                this.mSendingLock.unlock();
                return -2;
            } catch (Exception e26) {
                e26.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--11--");
                handlerThread.quit();
                this.mSendingLock.unlock();
                return -2;
            }
        } else {
            if (this.mBtAdapter.isDiscovering()) {
            }
            HandlerThread handlerThread22 = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
            this.broadcastThread = handlerThread22;
            handlerThread22.start();
            this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
            IntentFilter intentFilter3 = new IntentFilter();
            intentFilter3.addAction(PAIRING_REQUEST);
            intentFilter3.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter3.setPriority(Integer.MAX_VALUE);
            mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter3, null, this.broadcastHandler);
            this.userCloseDevice = false;
            BluetoothLog.m114698w(DEBUG_TAG, "opendeviceWithsetpin()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
            if (ConnectStateReceiverRegistered) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02f6 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0091, B:19:0x00a1, B:20:0x00a3, B:23:0x00bc, B:25:0x00c2, B:28:0x00de, B:30:0x00f5, B:32:0x0114, B:36:0x011c, B:37:0x012b, B:39:0x0133, B:40:0x013c, B:44:0x0157, B:42:0x0144, B:43:0x014e, B:47:0x0161, B:48:0x016b, B:52:0x0186, B:54:0x018d, B:50:0x0173, B:51:0x017d, B:61:0x0198, B:64:0x01ae, B:35:0x0119, B:67:0x01c4, B:69:0x01cc, B:70:0x01da, B:71:0x020b, B:72:0x0214, B:74:0x0231, B:78:0x024e, B:79:0x0276, B:80:0x027f, B:85:0x0286, B:86:0x0297, B:90:0x02b2, B:88:0x029f, B:89:0x02a9, B:93:0x02be, B:94:0x02cf, B:98:0x02ea, B:96:0x02d7, B:97:0x02e1, B:101:0x02f6, B:103:0x032a, B:183:0x0559, B:184:0x0576, B:188:0x0591, B:190:0x0595, B:192:0x0599, B:195:0x05ac, B:196:0x05d2, B:200:0x05da, B:199:0x05d7, B:203:0x05f4, B:205:0x060f, B:207:0x061e, B:211:0x063b, B:213:0x0644, B:214:0x0658, B:218:0x0672, B:217:0x065d, B:219:0x0674, B:223:0x067c, B:222:0x0679, B:209:0x0628, B:210:0x0632, B:206:0x0615, B:186:0x057e, B:187:0x0588, B:104:0x0342, B:106:0x034a, B:107:0x034c, B:109:0x0356, B:112:0x0371, B:114:0x0392, B:115:0x03a1, B:118:0x03d2, B:120:0x03e5, B:122:0x03ea, B:123:0x03fb, B:124:0x0400, B:128:0x041b, B:130:0x041f, B:132:0x042e, B:136:0x044b, B:138:0x0452, B:139:0x0457, B:143:0x0471, B:142:0x045c, B:144:0x0473, B:148:0x047b, B:147:0x0478, B:134:0x0438, B:135:0x0442, B:131:0x0425, B:126:0x0408, B:127:0x0412, B:151:0x048b, B:153:0x049b, B:154:0x04a8, B:155:0x04b6, B:159:0x04d1, B:161:0x04d5, B:163:0x04e4, B:167:0x0501, B:169:0x0508, B:170:0x050d, B:174:0x0527, B:173:0x0512, B:175:0x0529, B:179:0x0531, B:178:0x052e, B:165:0x04ee, B:166:0x04f8, B:162:0x04db, B:157:0x04be, B:158:0x04c8, B:182:0x0541, B:76:0x023b, B:77:0x0245, B:234:0x0699, B:237:0x06b1, B:242:0x06cb, B:13:0x0045, B:15:0x0049, B:243:0x06cc, B:21:0x00a4, B:22:0x00bb), top: B:263:0x0001, inners: #2, #6, #8, #12, #16, #19, #24, #29, #30, #31, #35, #37, #38, #37, #35, #34, #33, #32, #31, #30, #29, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x032a A[Catch: all -> 0x0012, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0091, B:19:0x00a1, B:20:0x00a3, B:23:0x00bc, B:25:0x00c2, B:28:0x00de, B:30:0x00f5, B:32:0x0114, B:36:0x011c, B:37:0x012b, B:39:0x0133, B:40:0x013c, B:44:0x0157, B:42:0x0144, B:43:0x014e, B:47:0x0161, B:48:0x016b, B:52:0x0186, B:54:0x018d, B:50:0x0173, B:51:0x017d, B:61:0x0198, B:64:0x01ae, B:35:0x0119, B:67:0x01c4, B:69:0x01cc, B:70:0x01da, B:71:0x020b, B:72:0x0214, B:74:0x0231, B:78:0x024e, B:79:0x0276, B:80:0x027f, B:85:0x0286, B:86:0x0297, B:90:0x02b2, B:88:0x029f, B:89:0x02a9, B:93:0x02be, B:94:0x02cf, B:98:0x02ea, B:96:0x02d7, B:97:0x02e1, B:101:0x02f6, B:103:0x032a, B:183:0x0559, B:184:0x0576, B:188:0x0591, B:190:0x0595, B:192:0x0599, B:195:0x05ac, B:196:0x05d2, B:200:0x05da, B:199:0x05d7, B:203:0x05f4, B:205:0x060f, B:207:0x061e, B:211:0x063b, B:213:0x0644, B:214:0x0658, B:218:0x0672, B:217:0x065d, B:219:0x0674, B:223:0x067c, B:222:0x0679, B:209:0x0628, B:210:0x0632, B:206:0x0615, B:186:0x057e, B:187:0x0588, B:104:0x0342, B:106:0x034a, B:107:0x034c, B:109:0x0356, B:112:0x0371, B:114:0x0392, B:115:0x03a1, B:118:0x03d2, B:120:0x03e5, B:122:0x03ea, B:123:0x03fb, B:124:0x0400, B:128:0x041b, B:130:0x041f, B:132:0x042e, B:136:0x044b, B:138:0x0452, B:139:0x0457, B:143:0x0471, B:142:0x045c, B:144:0x0473, B:148:0x047b, B:147:0x0478, B:134:0x0438, B:135:0x0442, B:131:0x0425, B:126:0x0408, B:127:0x0412, B:151:0x048b, B:153:0x049b, B:154:0x04a8, B:155:0x04b6, B:159:0x04d1, B:161:0x04d5, B:163:0x04e4, B:167:0x0501, B:169:0x0508, B:170:0x050d, B:174:0x0527, B:173:0x0512, B:175:0x0529, B:179:0x0531, B:178:0x052e, B:165:0x04ee, B:166:0x04f8, B:162:0x04db, B:157:0x04be, B:158:0x04c8, B:182:0x0541, B:76:0x023b, B:77:0x0245, B:234:0x0699, B:237:0x06b1, B:242:0x06cb, B:13:0x0045, B:15:0x0049, B:243:0x06cc, B:21:0x00a4, B:22:0x00bb), top: B:263:0x0001, inners: #2, #6, #8, #12, #16, #19, #24, #29, #30, #31, #35, #37, #38, #37, #35, #34, #33, #32, #31, #30, #29, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0342 A[Catch: all -> 0x0012, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0091, B:19:0x00a1, B:20:0x00a3, B:23:0x00bc, B:25:0x00c2, B:28:0x00de, B:30:0x00f5, B:32:0x0114, B:36:0x011c, B:37:0x012b, B:39:0x0133, B:40:0x013c, B:44:0x0157, B:42:0x0144, B:43:0x014e, B:47:0x0161, B:48:0x016b, B:52:0x0186, B:54:0x018d, B:50:0x0173, B:51:0x017d, B:61:0x0198, B:64:0x01ae, B:35:0x0119, B:67:0x01c4, B:69:0x01cc, B:70:0x01da, B:71:0x020b, B:72:0x0214, B:74:0x0231, B:78:0x024e, B:79:0x0276, B:80:0x027f, B:85:0x0286, B:86:0x0297, B:90:0x02b2, B:88:0x029f, B:89:0x02a9, B:93:0x02be, B:94:0x02cf, B:98:0x02ea, B:96:0x02d7, B:97:0x02e1, B:101:0x02f6, B:103:0x032a, B:183:0x0559, B:184:0x0576, B:188:0x0591, B:190:0x0595, B:192:0x0599, B:195:0x05ac, B:196:0x05d2, B:200:0x05da, B:199:0x05d7, B:203:0x05f4, B:205:0x060f, B:207:0x061e, B:211:0x063b, B:213:0x0644, B:214:0x0658, B:218:0x0672, B:217:0x065d, B:219:0x0674, B:223:0x067c, B:222:0x0679, B:209:0x0628, B:210:0x0632, B:206:0x0615, B:186:0x057e, B:187:0x0588, B:104:0x0342, B:106:0x034a, B:107:0x034c, B:109:0x0356, B:112:0x0371, B:114:0x0392, B:115:0x03a1, B:118:0x03d2, B:120:0x03e5, B:122:0x03ea, B:123:0x03fb, B:124:0x0400, B:128:0x041b, B:130:0x041f, B:132:0x042e, B:136:0x044b, B:138:0x0452, B:139:0x0457, B:143:0x0471, B:142:0x045c, B:144:0x0473, B:148:0x047b, B:147:0x0478, B:134:0x0438, B:135:0x0442, B:131:0x0425, B:126:0x0408, B:127:0x0412, B:151:0x048b, B:153:0x049b, B:154:0x04a8, B:155:0x04b6, B:159:0x04d1, B:161:0x04d5, B:163:0x04e4, B:167:0x0501, B:169:0x0508, B:170:0x050d, B:174:0x0527, B:173:0x0512, B:175:0x0529, B:179:0x0531, B:178:0x052e, B:165:0x04ee, B:166:0x04f8, B:162:0x04db, B:157:0x04be, B:158:0x04c8, B:182:0x0541, B:76:0x023b, B:77:0x0245, B:234:0x0699, B:237:0x06b1, B:242:0x06cb, B:13:0x0045, B:15:0x0049, B:243:0x06cc, B:21:0x00a4, B:22:0x00bb), top: B:263:0x0001, inners: #2, #6, #8, #12, #16, #19, #24, #29, #30, #31, #35, #37, #38, #37, #35, #34, #33, #32, #31, #30, #29, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0595 A[Catch: all -> 0x0012, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0091, B:19:0x00a1, B:20:0x00a3, B:23:0x00bc, B:25:0x00c2, B:28:0x00de, B:30:0x00f5, B:32:0x0114, B:36:0x011c, B:37:0x012b, B:39:0x0133, B:40:0x013c, B:44:0x0157, B:42:0x0144, B:43:0x014e, B:47:0x0161, B:48:0x016b, B:52:0x0186, B:54:0x018d, B:50:0x0173, B:51:0x017d, B:61:0x0198, B:64:0x01ae, B:35:0x0119, B:67:0x01c4, B:69:0x01cc, B:70:0x01da, B:71:0x020b, B:72:0x0214, B:74:0x0231, B:78:0x024e, B:79:0x0276, B:80:0x027f, B:85:0x0286, B:86:0x0297, B:90:0x02b2, B:88:0x029f, B:89:0x02a9, B:93:0x02be, B:94:0x02cf, B:98:0x02ea, B:96:0x02d7, B:97:0x02e1, B:101:0x02f6, B:103:0x032a, B:183:0x0559, B:184:0x0576, B:188:0x0591, B:190:0x0595, B:192:0x0599, B:195:0x05ac, B:196:0x05d2, B:200:0x05da, B:199:0x05d7, B:203:0x05f4, B:205:0x060f, B:207:0x061e, B:211:0x063b, B:213:0x0644, B:214:0x0658, B:218:0x0672, B:217:0x065d, B:219:0x0674, B:223:0x067c, B:222:0x0679, B:209:0x0628, B:210:0x0632, B:206:0x0615, B:186:0x057e, B:187:0x0588, B:104:0x0342, B:106:0x034a, B:107:0x034c, B:109:0x0356, B:112:0x0371, B:114:0x0392, B:115:0x03a1, B:118:0x03d2, B:120:0x03e5, B:122:0x03ea, B:123:0x03fb, B:124:0x0400, B:128:0x041b, B:130:0x041f, B:132:0x042e, B:136:0x044b, B:138:0x0452, B:139:0x0457, B:143:0x0471, B:142:0x045c, B:144:0x0473, B:148:0x047b, B:147:0x0478, B:134:0x0438, B:135:0x0442, B:131:0x0425, B:126:0x0408, B:127:0x0412, B:151:0x048b, B:153:0x049b, B:154:0x04a8, B:155:0x04b6, B:159:0x04d1, B:161:0x04d5, B:163:0x04e4, B:167:0x0501, B:169:0x0508, B:170:0x050d, B:174:0x0527, B:173:0x0512, B:175:0x0529, B:179:0x0531, B:178:0x052e, B:165:0x04ee, B:166:0x04f8, B:162:0x04db, B:157:0x04be, B:158:0x04c8, B:182:0x0541, B:76:0x023b, B:77:0x0245, B:234:0x0699, B:237:0x06b1, B:242:0x06cb, B:13:0x0045, B:15:0x0049, B:243:0x06cc, B:21:0x00a4, B:22:0x00bb), top: B:263:0x0001, inners: #2, #6, #8, #12, #16, #19, #24, #29, #30, #31, #35, #37, #38, #37, #35, #34, #33, #32, #31, #30, #29, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05f4 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0091, B:19:0x00a1, B:20:0x00a3, B:23:0x00bc, B:25:0x00c2, B:28:0x00de, B:30:0x00f5, B:32:0x0114, B:36:0x011c, B:37:0x012b, B:39:0x0133, B:40:0x013c, B:44:0x0157, B:42:0x0144, B:43:0x014e, B:47:0x0161, B:48:0x016b, B:52:0x0186, B:54:0x018d, B:50:0x0173, B:51:0x017d, B:61:0x0198, B:64:0x01ae, B:35:0x0119, B:67:0x01c4, B:69:0x01cc, B:70:0x01da, B:71:0x020b, B:72:0x0214, B:74:0x0231, B:78:0x024e, B:79:0x0276, B:80:0x027f, B:85:0x0286, B:86:0x0297, B:90:0x02b2, B:88:0x029f, B:89:0x02a9, B:93:0x02be, B:94:0x02cf, B:98:0x02ea, B:96:0x02d7, B:97:0x02e1, B:101:0x02f6, B:103:0x032a, B:183:0x0559, B:184:0x0576, B:188:0x0591, B:190:0x0595, B:192:0x0599, B:195:0x05ac, B:196:0x05d2, B:200:0x05da, B:199:0x05d7, B:203:0x05f4, B:205:0x060f, B:207:0x061e, B:211:0x063b, B:213:0x0644, B:214:0x0658, B:218:0x0672, B:217:0x065d, B:219:0x0674, B:223:0x067c, B:222:0x0679, B:209:0x0628, B:210:0x0632, B:206:0x0615, B:186:0x057e, B:187:0x0588, B:104:0x0342, B:106:0x034a, B:107:0x034c, B:109:0x0356, B:112:0x0371, B:114:0x0392, B:115:0x03a1, B:118:0x03d2, B:120:0x03e5, B:122:0x03ea, B:123:0x03fb, B:124:0x0400, B:128:0x041b, B:130:0x041f, B:132:0x042e, B:136:0x044b, B:138:0x0452, B:139:0x0457, B:143:0x0471, B:142:0x045c, B:144:0x0473, B:148:0x047b, B:147:0x0478, B:134:0x0438, B:135:0x0442, B:131:0x0425, B:126:0x0408, B:127:0x0412, B:151:0x048b, B:153:0x049b, B:154:0x04a8, B:155:0x04b6, B:159:0x04d1, B:161:0x04d5, B:163:0x04e4, B:167:0x0501, B:169:0x0508, B:170:0x050d, B:174:0x0527, B:173:0x0512, B:175:0x0529, B:179:0x0531, B:178:0x052e, B:165:0x04ee, B:166:0x04f8, B:162:0x04db, B:157:0x04be, B:158:0x04c8, B:182:0x0541, B:76:0x023b, B:77:0x0245, B:234:0x0699, B:237:0x06b1, B:242:0x06cb, B:13:0x0045, B:15:0x0049, B:243:0x06cc, B:21:0x00a4, B:22:0x00bb), top: B:263:0x0001, inners: #2, #6, #8, #12, #16, #19, #24, #29, #30, #31, #35, #37, #38, #37, #35, #34, #33, #32, #31, #30, #29, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0691 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0693 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01cc A[Catch: all -> 0x0012, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0091, B:19:0x00a1, B:20:0x00a3, B:23:0x00bc, B:25:0x00c2, B:28:0x00de, B:30:0x00f5, B:32:0x0114, B:36:0x011c, B:37:0x012b, B:39:0x0133, B:40:0x013c, B:44:0x0157, B:42:0x0144, B:43:0x014e, B:47:0x0161, B:48:0x016b, B:52:0x0186, B:54:0x018d, B:50:0x0173, B:51:0x017d, B:61:0x0198, B:64:0x01ae, B:35:0x0119, B:67:0x01c4, B:69:0x01cc, B:70:0x01da, B:71:0x020b, B:72:0x0214, B:74:0x0231, B:78:0x024e, B:79:0x0276, B:80:0x027f, B:85:0x0286, B:86:0x0297, B:90:0x02b2, B:88:0x029f, B:89:0x02a9, B:93:0x02be, B:94:0x02cf, B:98:0x02ea, B:96:0x02d7, B:97:0x02e1, B:101:0x02f6, B:103:0x032a, B:183:0x0559, B:184:0x0576, B:188:0x0591, B:190:0x0595, B:192:0x0599, B:195:0x05ac, B:196:0x05d2, B:200:0x05da, B:199:0x05d7, B:203:0x05f4, B:205:0x060f, B:207:0x061e, B:211:0x063b, B:213:0x0644, B:214:0x0658, B:218:0x0672, B:217:0x065d, B:219:0x0674, B:223:0x067c, B:222:0x0679, B:209:0x0628, B:210:0x0632, B:206:0x0615, B:186:0x057e, B:187:0x0588, B:104:0x0342, B:106:0x034a, B:107:0x034c, B:109:0x0356, B:112:0x0371, B:114:0x0392, B:115:0x03a1, B:118:0x03d2, B:120:0x03e5, B:122:0x03ea, B:123:0x03fb, B:124:0x0400, B:128:0x041b, B:130:0x041f, B:132:0x042e, B:136:0x044b, B:138:0x0452, B:139:0x0457, B:143:0x0471, B:142:0x045c, B:144:0x0473, B:148:0x047b, B:147:0x0478, B:134:0x0438, B:135:0x0442, B:131:0x0425, B:126:0x0408, B:127:0x0412, B:151:0x048b, B:153:0x049b, B:154:0x04a8, B:155:0x04b6, B:159:0x04d1, B:161:0x04d5, B:163:0x04e4, B:167:0x0501, B:169:0x0508, B:170:0x050d, B:174:0x0527, B:173:0x0512, B:175:0x0529, B:179:0x0531, B:178:0x052e, B:165:0x04ee, B:166:0x04f8, B:162:0x04db, B:157:0x04be, B:158:0x04c8, B:182:0x0541, B:76:0x023b, B:77:0x0245, B:234:0x0699, B:237:0x06b1, B:242:0x06cb, B:13:0x0045, B:15:0x0049, B:243:0x06cc, B:21:0x00a4, B:22:0x00bb), top: B:263:0x0001, inners: #2, #6, #8, #12, #16, #19, #24, #29, #30, #31, #35, #37, #38, #37, #35, #34, #33, #32, #31, #30, #29, #28 }] */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int openDevice(String str, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode) {
        this.mSendingLock.lock();
        if (this.mOpenState) {
            this.mSendingLock.unlock();
            return 0;
        }
        BluetoothLog.m114698w(DEBUG_TAG, "openDevice(identifiers,cb,mode)");
        BluetoothLog.m114698w(DEBUG_TAG, "mac=" + str);
        if (communicationMode == CommunicationManagerBase.CommunicationMode.MODE_DUPLEX) {
            this.commMode = 1;
            BluetoothLog.m114698w(DEBUG_TAG, "opening device--CommunicationMode=MODE_DUPLEX");
        } else if (communicationMode == CommunicationManagerBase.CommunicationMode.MODE_MASTERSLAVE) {
            this.commMode = 0;
            BluetoothLog.m114698w(DEBUG_TAG, "opening device--CommunicationMode=MODE_MASTERSLAVE");
        } else {
            BluetoothLog.m114698w(DEBUG_TAG, "opening device--CommunicationMode error");
            this.mSendingLock.unlock();
            return -3;
        }
        this.isSearchComplete = true;
        CommunicationManagerBase.stopSearchDevices();
        this.identifiers = str;
        this.mCallback = communicationCallBack;
        this.reconnected = false;
        this.repeatCount = 0;
        this.reconnectSendRepeatCount = 0;
        this.mDeviceState_temp = -1;
        this.isreconnectOpen = false;
        this.mSetupBondCondition = new ConditionVariable();
        this.creabBondCount = 0;
        this.isBreakOpenProcess = false;
        readBlockFlag = false;
        this.pairing = false;
        this.msocketLock = new ReentrantLock();
        closeDevice = false;
        this.openFailedReturned = false;
        this.lrcError = false;
        this.lastStateIsConnected = false;
        this.bondState = 0;
        this.needPair_adjust = (short) -1;
        this.isOpenWithPara = false;
        CtrlThread ctrlThread = null;
        Object[] objArr = 0;
        if (this.mScanTimeoutTimer != null) {
            BluetoothLog.m114698w(DEBUG_TAG, "cancel mScanTimeoutTimer--6");
            this.mScanTimeoutTimer.cancel();
            this.mScanTimeoutTimer = null;
        }
        synchronized (this.unpackObjectLock_data) {
            this.curUnpackState = FrameState.STX;
            this.rawDataList.clear();
            this.dataList.clear();
            this.commFrame = new CommFrame();
            this.calcLRC = (byte) 0;
        }
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            BluetoothLog.m114694e(DEBUG_TAG, "bluetooth device is not legal," + str);
            this.mSendingLock.unlock();
            return -1;
        }
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        this.mBtAdapter = bluetoothAdapter;
        BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
        this.btDevice = remoteDevice;
        btDeviceCmp = remoteDevice;
        if (!this.mBtAdapter.isEnabled()) {
            BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is not open,opening now!");
            HandlerThread handlerThread = new HandlerThread("BluetoothOPThread");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            try {
                mContext.registerReceiver(this.sBluezStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), null, handler);
                if (!this.mBtAdapter.enable()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "Bluetooth is opening failed !");
                    try {
                        mContext.unregisterReceiver(this.sBluezStateReceiver);
                    } catch (IllegalArgumentException unused) {
                        BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                    } catch (Exception unused2) {
                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--41--");
                    }
                    handlerThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
                this.sOpenBluetoothCondition.block(10000L);
                this.sOpenBluetoothCondition.close();
                try {
                    mContext.unregisterReceiver(this.sBluezStateReceiver);
                } catch (IllegalArgumentException unused3) {
                    BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                } catch (Exception unused4) {
                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--42--");
                }
                handlerThread.quit();
                if (!this.sOpenBluetoothSuccess) {
                    this.mSendingLock.unlock();
                    return -2;
                }
                if (this.mBtAdapter.isDiscovering()) {
                    BluetoothLog.m114694e(DEBUG_TAG, "is discovering, cancelDisCovery");
                    this.mBtAdapter.cancelDiscovery();
                }
                HandlerThread handlerThread2 = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
                this.broadcastThread = handlerThread2;
                handlerThread2.start();
                this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(PAIRING_REQUEST);
                intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
                intentFilter.setPriority(Integer.MAX_VALUE);
                try {
                    mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter, null, this.broadcastHandler);
                    this.userCloseDevice = false;
                    BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
                    if (ConnectStateReceiverRegistered) {
                        try {
                            try {
                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                ConnectStateReceiverRegistered = false;
                            } catch (IllegalArgumentException unused5) {
                                BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--8--");
                            }
                        } catch (Exception unused6) {
                            BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--43--");
                        }
                        HandlerThread handlerThread3 = new HandlerThread("landibluetoothmangerbroadcastthreadconnect");
                        this.broadcastThreadConnect = handlerThread3;
                        handlerThread3.start();
                        this.broadcastHandlerConnect = new Handler(this.broadcastThreadConnect.getLooper());
                        IntentFilter intentFilter2 = new IntentFilter();
                        intentFilter2.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                        intentFilter2.setPriority(Integer.MAX_VALUE);
                        try {
                            try {
                                mContext.registerReceiver(bluetoothConnectStateRequest, intentFilter2, null, this.broadcastHandlerConnect);
                                ConnectStateReceiverRegistered = true;
                                this.mSetupConnectionSuccess = false;
                                this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                                BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--cancelDiscovery");
                                this.mBtAdapter.cancelDiscovery();
                                BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                                if (this.needPair != 0) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "par file indicate this phone can not pair here.");
                                    this.mSetupConnectionThread.setDaemon(true);
                                    this.mSetupConnectionThread.start();
                                    setDeviceState(1);
                                } else if (remoteDevice.getBondState() == 10) {
                                    this.bondedLastTime = false;
                                    try {
                                        if (!ClsUtils.createBond(remoteDevice.getClass(), remoteDevice)) {
                                            BluetoothLog.m114694e(DEBUG_TAG, "ClsUtils.createBond fail.");
                                            this.mSetupConnectionThread.setDaemon(true);
                                            this.mSetupConnectionThread.start();
                                            setDeviceState(1);
                                        } else {
                                            BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--wait pair");
                                            boolean zBlock = this.mSetupBondCondition.block(40000L);
                                            this.mSetupBondCondition.close();
                                            this.mSetupBondCondition = null;
                                            if (remoteDevice.getBondState() == 12) {
                                                this.mSetupConnectionThread.setDaemon(true);
                                                this.mSetupConnectionThread.start();
                                                setDeviceState(1);
                                            } else {
                                                BluetoothLog.m114693d(DEBUG_TAG, "pairing=" + this.pairing + ",block ret=" + zBlock + ",creabBondCount=" + this.creabBondCount);
                                                boolean z11 = this.pairing;
                                                if (!z11 && !zBlock) {
                                                    this.needPair_adjust = (short) 0;
                                                    this.mSetupConnectionThread.setDaemon(true);
                                                    this.mSetupConnectionThread.start();
                                                    setDeviceState(1);
                                                } else if (!z11 && this.creabBondCount >= 6) {
                                                    this.needPair_adjust = (short) 0;
                                                    this.mSetupConnectionThread.setDaemon(true);
                                                    this.mSetupConnectionThread.start();
                                                    setDeviceState(1);
                                                } else {
                                                    this.broadcastThread.quit();
                                                    try {
                                                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                                    } catch (IllegalArgumentException unused7) {
                                                        BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--13");
                                                    } catch (Exception unused8) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--45--");
                                                    }
                                                    HandlerThread handlerThread4 = this.broadcastThreadConnect;
                                                    if (handlerThread4 != null) {
                                                        handlerThread4.quit();
                                                        this.broadcastThreadConnect = null;
                                                    } else {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                                    }
                                                    try {
                                                        mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                        ConnectStateReceiverRegistered = false;
                                                    } catch (IllegalArgumentException unused9) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                                    } catch (Exception unused10) {
                                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--46--");
                                                    }
                                                    setDeviceState(0);
                                                    SetupConnectionThread setupConnectionThread = this.mSetupConnectionThread;
                                                    if (setupConnectionThread != null) {
                                                        setupConnectionThread.cancel();
                                                        try {
                                                            this.mSetupConnectionThread.interrupt();
                                                        } catch (Exception e12) {
                                                            BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e12);
                                                        }
                                                        this.mSetupConnectionThread = null;
                                                    }
                                                    try {
                                                        Thread.sleep(100L);
                                                    } catch (InterruptedException e13) {
                                                        e13.printStackTrace();
                                                    }
                                                    BluetoothLog.m114694e(DEBUG_TAG, "opendevice--pair timeout or pinCode wrong");
                                                    this.mSendingLock.unlock();
                                                    return -2;
                                                }
                                            }
                                        }
                                    } catch (Exception e14) {
                                        e14.printStackTrace();
                                        BluetoothLog.m114694e(DEBUG_TAG, "Exception e--ClsUtils.createBond fail.");
                                        SetupConnectionThread setupConnectionThread2 = this.mSetupConnectionThread;
                                        if (setupConnectionThread2 != null) {
                                            setupConnectionThread2.setDaemon(true);
                                            this.mSetupConnectionThread.start();
                                            setDeviceState(1);
                                        } else {
                                            BluetoothLog.m114694e(DEBUG_TAG, "mSetupConnectionThread=null--5--");
                                            this.broadcastThread.quit();
                                            try {
                                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                            } catch (IllegalArgumentException unused11) {
                                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--13");
                                            } catch (Exception unused12) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--45--");
                                            }
                                            HandlerThread handlerThread5 = this.broadcastThreadConnect;
                                            if (handlerThread5 != null) {
                                                handlerThread5.quit();
                                                this.broadcastThreadConnect = null;
                                            } else {
                                                BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                            }
                                            try {
                                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                                ConnectStateReceiverRegistered = false;
                                            } catch (IllegalArgumentException unused13) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                            } catch (Exception unused14) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--46--");
                                            }
                                            setDeviceState(0);
                                            SetupConnectionThread setupConnectionThread3 = this.mSetupConnectionThread;
                                            if (setupConnectionThread3 != null) {
                                                setupConnectionThread3.cancel();
                                                try {
                                                    this.mSetupConnectionThread.interrupt();
                                                } catch (Exception e15) {
                                                    BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e15);
                                                }
                                                this.mSetupConnectionThread = null;
                                                try {
                                                    Thread.sleep(100L);
                                                } catch (InterruptedException e16) {
                                                    e16.printStackTrace();
                                                }
                                                BluetoothLog.m114694e(DEBUG_TAG, "opendevice--mSetupConnectionThread=null,return -2");
                                                this.mSendingLock.unlock();
                                                return -2;
                                            }
                                            Thread.sleep(100L);
                                            BluetoothLog.m114694e(DEBUG_TAG, "opendevice--mSetupConnectionThread=null,return -2");
                                            this.mSendingLock.unlock();
                                            return -2;
                                        }
                                    }
                                } else {
                                    this.bondedLastTime = true;
                                    BluetoothLog.m114698w(DEBUG_TAG, "bonded last time, connect directly");
                                    this.mSetupConnectionThread.setDaemon(true);
                                    this.mSetupConnectionThread.start();
                                    setDeviceState(1);
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                this.mSetupConnectionCondition.block(60000L);
                                this.mSetupConnectionCondition.close();
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                TestMode_notDelay = false;
                                this.broadcastThread.quit();
                                try {
                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                } catch (IllegalArgumentException unused15) {
                                    BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--15");
                                } catch (Exception unused16) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--47--");
                                }
                                if (!this.mSetupConnectionSuccess) {
                                    if (this.isBreakOpenProcess) {
                                        BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed,beacuse user BreakOpenProcess--5");
                                        closeResourceInner();
                                        this.mSendingLock.unlock();
                                        return -2;
                                    }
                                    BluetoothLog.m114694e(DEBUG_TAG, "creat CtrlThread");
                                    CtrlThread ctrlThread2 = new CtrlThread(this, ctrlThread);
                                    this.mCtrlThread = ctrlThread2;
                                    ctrlThread2.start();
                                    BluetoothLog.m114694e(DEBUG_TAG, "creat UnpackDataThread");
                                    UnpackDataThread unpackDataThread = new UnpackDataThread(this, objArr == true ? 1 : 0);
                                    this.mUnpackDataThread = unpackDataThread;
                                    unpackDataThread.start();
                                    try {
                                        Thread.sleep(100L);
                                    } catch (InterruptedException e17) {
                                        e17.printStackTrace();
                                    }
                                    this.mOpenState = true;
                                    this.mSendingState = false;
                                    setDeviceState(2);
                                    this.mSetupConnectionThread = null;
                                    BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth success");
                                    this.mSendingLock.unlock();
                                    return 0;
                                }
                                BluetoothLog.m114694e(DEBUG_TAG, "mSetupConnectionSuccess=" + this.mSetupConnectionSuccess);
                                HandlerThread handlerThread6 = this.broadcastThreadConnect;
                                if (handlerThread6 != null) {
                                    handlerThread6.quit();
                                    this.broadcastThreadConnect = null;
                                } else {
                                    BluetoothLog.m114698w(DEBUG_TAG, "broadcastThreadConnect=null");
                                }
                                try {
                                    mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                    ConnectStateReceiverRegistered = false;
                                } catch (IllegalArgumentException unused17) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--133--");
                                } catch (Exception unused18) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--48--");
                                }
                                this.openFailedReturned = true;
                                setDeviceState(0);
                                if (this.mSetupConnectionThread != null) {
                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager.11
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() throws InterruptedException, IOException {
                                            BluetoothManager.this.mSetupConnectionThread.cancel();
                                            BluetoothManager.this.mSetupThreadCancelCondition.open();
                                        }
                                    }.start();
                                    this.mSetupThreadCancelCondition.block(10000L);
                                    this.mSetupThreadCancelCondition.close();
                                    try {
                                        this.mSetupConnectionThread.interrupt();
                                    } catch (Exception e18) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "Exception-1-thread_temp.interrupt Exception:" + e18);
                                    }
                                    this.mSetupConnectionThread = null;
                                    try {
                                        Thread.sleep(100L);
                                    } catch (InterruptedException e19) {
                                        e19.printStackTrace();
                                    }
                                    BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed");
                                    this.mSendingLock.unlock();
                                    return jCurrentTimeMillis2 <= 59000 ? -3 : -2;
                                }
                                Thread.sleep(100L);
                                BluetoothLog.m114694e(DEBUG_TAG, "connecting bluetooth failed");
                                this.mSendingLock.unlock();
                                if (jCurrentTimeMillis2 <= 59000) {
                                }
                            } catch (IllegalStateException e21) {
                                e21.printStackTrace();
                                BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--3-5-");
                                this.broadcastThread.quit();
                                try {
                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                } catch (IllegalArgumentException unused19) {
                                    BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-5");
                                } catch (Exception unused20) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--44--");
                                }
                                this.broadcastThreadConnect.quit();
                                this.mSendingLock.unlock();
                                return -2;
                            }
                        } catch (Exception e22) {
                            e22.printStackTrace();
                            BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--17--");
                            this.broadcastThread.quit();
                            try {
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            } catch (IllegalArgumentException unused21) {
                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-5");
                            } catch (Exception unused22) {
                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--44--");
                            }
                            this.broadcastThreadConnect.quit();
                            this.mSendingLock.unlock();
                            return -2;
                        }
                    } else {
                        this.mSetupConnectionSuccess = false;
                        this.mSetupConnectionThread = new SetupConnectionThread(remoteDevice);
                        BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--cancelDiscovery");
                        this.mBtAdapter.cancelDiscovery();
                        BluetoothLog.m114698w(DEBUG_TAG, "phone model=" + Build.MODEL);
                        if (this.needPair != 0) {
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        this.mSetupConnectionCondition.block(60000L);
                        this.mSetupConnectionCondition.close();
                        long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis3;
                        TestMode_notDelay = false;
                        this.broadcastThread.quit();
                        mContext.unregisterReceiver(this.bluetoothPairingRequest);
                        if (!this.mSetupConnectionSuccess) {
                        }
                    }
                } catch (IllegalStateException e23) {
                    e23.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--2-5-");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                } catch (Exception e24) {
                    e24.printStackTrace();
                    BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--16--");
                    this.broadcastThread.quit();
                    this.mSendingLock.unlock();
                    return -2;
                }
            } catch (IllegalStateException e25) {
                e25.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "IllegalStateException--1-5-");
                handlerThread.quit();
                this.mSendingLock.unlock();
                return -2;
            } catch (Exception e26) {
                e26.printStackTrace();
                BluetoothLog.m114694e(DEBUG_TAG, "registerReceiver-unknow Exception catched--15--");
                handlerThread.quit();
                this.mSendingLock.unlock();
                return -2;
            }
        } else {
            if (this.mBtAdapter.isDiscovering()) {
            }
            HandlerThread handlerThread22 = new HandlerThread("landirobertbluetoothmangerbroadcastthread");
            this.broadcastThread = handlerThread22;
            handlerThread22.start();
            this.broadcastHandler = new Handler(this.broadcastThread.getLooper());
            IntentFilter intentFilter3 = new IntentFilter();
            intentFilter3.addAction(PAIRING_REQUEST);
            intentFilter3.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter3.setPriority(Integer.MAX_VALUE);
            mContext.registerReceiver(this.bluetoothPairingRequest, intentFilter3, null, this.broadcastHandler);
            this.userCloseDevice = false;
            BluetoothLog.m114698w(DEBUG_TAG, "opendevice()--ConnectStateReceiverRegistered=" + ConnectStateReceiverRegistered);
            if (ConnectStateReceiverRegistered) {
            }
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int openDevice(String str, com.landicorp.robert.comm.adapter.CommParameter commParameter) {
        BluetoothLog.m114698w(DEBUG_TAG, "openDevice(identifier, param) begin!");
        return tryOpenDevice(str, commParameter.getBluetoothCommParam());
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int openDevice(String str, com.landicorp.robert.comm.adapter.CommParameter commParameter, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode) {
        BluetoothLog.m114698w(DEBUG_TAG, "openDevice(identifier,param, cb, mode) begin!");
        return tryOpenDevice(str, commParameter.getBluetoothCommParam(), communicationCallBack, communicationMode);
    }
}
