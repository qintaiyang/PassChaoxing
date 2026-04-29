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
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.landicorp.robert.comm.adapter.CommParameter;
import com.landicorp.robert.comm.api.CalibrateParamCallback;
import com.landicorp.robert.comm.api.CommunicationCallBack;
import com.landicorp.robert.comm.api.CommunicationManagerBase;
import com.landicorp.robert.comm.api.DeviceInfo;
import com.landicorp.tms_for_noack.L_BluetoothLog;
import com.landicorp.tms_for_noack.L_landiDownload;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.noties.markwon.html.jsoup.parser.C34293a;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BluetoothManager_noAck extends CommunicationManagerBase {

    /* renamed from: $SWITCH_TABLE$com$landicorp$liu$comm$api$BluetoothManager_noAck$FrameState */
    private static /* synthetic */ int[] f108351xe2e83f26 = null;
    private static final String CONNECT_STATE_REQUEST = "android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED";
    private static final String DEBUG_TAG = "BluetoothCommManager_noAck";
    private static final byte ETB = 23;
    private static final byte ETX = 3;
    public static final String EXTRA_PAIRING_VARIANT = "android.bluetooth.device.extra.PAIRING_VARIANT";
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
    public static final int MESSAGE_READ = 2;
    private static final int MSGWHAT_BLUETOOTHADAPTER = 1;
    private static final int MSGWHAT_SEARCH_COMPLETE = 1;
    private static final String PAIRING_REQUEST = "android.bluetooth.device.action.PAIRING_REQUEST";
    private static final String PATH_RESOURCE_STRING = "com/landicorp/liu/comm/api/BluetoothCommParams.xml";
    private static final int STATE_CANCEL = 5;
    private static final int STATE_CLOSING = 6;
    private static final int STATE_CONNECTED = 2;
    private static final int STATE_CONNECTING = 1;
    private static final int STATE_DISCONNECT = 0;
    private static final int STATE_RECVING = 4;
    private static final int STATE_SENDING = 3;
    private static final byte STX = 2;
    private static final String TAG_BLUETOOTH_STRING = "bluetooth";
    private static String libManagerVersion = "btNoACK_1.1.4.0804";
    private static BluetoothManager_noAck mBtCommManager;
    private static Context mContext;
    private BroadcastReceiver bluetoothPairingRequest;
    private bluetoothSearchHandler btSearchHandler;
    private Object btSearchObjectLock;
    private bluetoothAdapterHandler btaHandler;
    private Object btaObjectLock;
    private byte calcLRC;
    private CommFrame commFrame;
    private FrameState curUnpackState;
    private ArrayList<Byte> dataList;
    private short frameLength;
    private int frameNumber;
    private boolean isBreakOpenProcess;
    private boolean isCalibrating;
    private boolean isStopCalibrate;
    private BluetoothAdapter mBluetoothAdapter;
    private BluetoothCommParam mBluetoothCommParam;
    private BluetoothCommParam mBluetoothCommParameter;
    private BluetoothSocket mBluetoothSocket;
    private BluetoothAdapter mBtAdapter;
    private CalibrateParamCallback mCpCallback;
    private String mCpCallbackInfo;
    private double mCpCallbackProgress;
    private double mCpCallbackSum;
    private int mDeviceState;
    private int mDeviceState_temp;
    private ExchangeThread mExchangeThread;
    private boolean mOpenState;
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
    private static boolean bNoWaitAclDisconnectBroadcast = false;
    private static BroadcastReceiver bluetoothConnectStateRequest = new BroadcastReceiver() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "receive disconnect state change broadcast:" + intent.getAction());
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if (bluetoothDevice == null) {
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "device is null");
                return;
            }
            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "BluetoothDevice=" + bluetoothDevice);
            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "btDeviceCmp=" + BluetoothManager_noAck.btDeviceCmp);
            if (!BluetoothManager_noAck.btDeviceCmp.equals(bluetoothDevice)) {
                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "BluetoothDevice is not equal last,exit");
                return;
            }
            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BluetoothDevice equal last,coutinue...");
            if (intent.getAction().equals(BluetoothManager_noAck.CONNECT_STATE_REQUEST)) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", Integer.MIN_VALUE);
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "ACTION_CONNECTION_STATE_CHANGED state =" + intExtra);
                if (intExtra == 0) {
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "disconnect state change--STATE_DISCONNECTED");
                    if (BluetoothManager_noAck.mCtrlHandler != null) {
                        Message messageObtainMessage = BluetoothManager_noAck.mCtrlHandler.obtainMessage();
                        messageObtainMessage.arg1 = 20;
                        messageObtainMessage.obj = null;
                        messageObtainMessage.sendToTarget();
                    }
                } else if (intExtra == 1) {
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "STATE_CONNECTING");
                } else if (intExtra == 2) {
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "STATE_CONNECTED");
                } else if (intExtra == 3) {
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "STATE_DISCONNECTING");
                }
            }
            if (intent.getAction().equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "receive disconnect state change broadcast:android.bluetooth.device.action.ACL_DISCONNECTED");
                if (BluetoothManager_noAck.mCtrlHandler != null) {
                    Message messageObtainMessage2 = BluetoothManager_noAck.mCtrlHandler.obtainMessage();
                    messageObtainMessage2.arg1 = 20;
                    messageObtainMessage2.obj = null;
                    messageObtainMessage2.sendToTarget();
                }
                if (!BluetoothManager_noAck.closeDevice || BluetoothManager_noAck.mCloseDeviceCondition == null) {
                    return;
                }
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "ACTION_ACL_DISCONNECTED--closeDevice,open mCloseDeviceCondition block");
                BluetoothManager_noAck.mCloseDeviceCondition.open();
            }
        }
    };
    private boolean bAbroadVersion = false;
    private Lock msocketLock = null;
    private boolean mTimeoutAvailable = false;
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
    private Timer mWaitDataTimeoutTimer = null;
    private long mTransferTimeStart = 0;
    private int commMode = -1;
    private final int MODE_MASTERSLAVE = 0;
    private final int MODE_DUPLEX = 1;
    private boolean isExchanging = false;
    private boolean isreconnectOpen = false;
    private BluetoothDevice btDevice = null;
    private int creabBondCount = 0;
    private int bondState = 0;
    private boolean isOpenWithPara = false;
    private Timer mScanTimeoutTimer = null;
    private Set<BluetoothDevice> bondedDevices = null;
    private L_landiDownload landi_download = null;
    private DownloadCallback dlCallback_temp = null;
    private boolean downloadFlag = false;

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

        public /* synthetic */ CtrlThread(BluetoothManager_noAck bluetoothManager_noAck, CtrlThread ctrlThread) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            BluetoothManager_noAck.mCtrlHandler = new Handler() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // android.os.Handler
                public void handleMessage(Message message) throws IOException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "CtrlThread handleMessage result:" + message.arg1);
                    BluetoothManager_noAck.this.mSendingLock.lock();
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "CtrlThread  lock 1");
                    int i11 = message.arg1;
                    int i12 = 0;
                    if (i11 == 0) {
                        CommData commData = (CommData) message.obj;
                        if (commData == null) {
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "recvCommData==null");
                        }
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "Device state:" + BluetoothManager_noAck.this.getDeviceState());
                        switch (BluetoothManager_noAck.this.getDeviceState()) {
                            case 0:
                                BluetoothManager_noAck.this.mSendingLock.unlock();
                                break;
                            case 1:
                                BluetoothManager_noAck.this.mSendingLock.unlock();
                                break;
                            case 2:
                                BluetoothManager_noAck.this.mSendingLock.unlock();
                                break;
                            case 3:
                                BluetoothManager_noAck.this.mSendingLock.unlock();
                                break;
                            case 4:
                                if (commData == null) {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "recvCommData==null in ctrl thread");
                                }
                                if (commData.getData() == null) {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "recvCommData.getData()==null in ctrl thread");
                                }
                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "SUCCESS STATE_RECVING");
                                BluetoothManager_noAck.this.mRcvDataFrameNumNow = commData.getFrameNum();
                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "SUCCESS STATE_RECVING,FrameNum= " + BluetoothManager_noAck.this.mRcvDataFrameNumNow);
                                if (commData.getType() != 65 && commData.getType() != 78 && commData.getType() != 80) {
                                    if (commData.getType() == 68) {
                                        if (BluetoothManager_noAck.this.lastStateIsConnected) {
                                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "lastStateIsConnected=true,set it false--2");
                                            BluetoothManager_noAck.this.lastStateIsConnected = false;
                                        }
                                        final byte[] bArr = new byte[commData.getData().size()];
                                        for (int i13 = 0; i13 < commData.getData().size(); i13++) {
                                            bArr[i13] = commData.getData().get(i13).byteValue();
                                        }
                                        BluetoothManager_noAck.this.mRcvDataFrameNumLast = BluetoothManager_noAck.this.mRcvDataFrameNumNow;
                                        BluetoothManager_noAck.this.resetSendVar();
                                        if (BluetoothManager_noAck.this.mWaitDataTimeoutTimer != null) {
                                            BluetoothManager_noAck.this.mWaitDataTimeoutTimer.cancel();
                                            BluetoothManager_noAck.this.mWaitDataTimeoutTimer = null;
                                        }
                                        BluetoothManager_noAck.this.mSendingLock.unlock();
                                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "downloadFlag=" + BluetoothManager_noAck.this.downloadFlag + ",commMode=" + BluetoothManager_noAck.this.commMode);
                                        if (!BluetoothManager_noAck.this.downloadFlag) {
                                            if (BluetoothManager_noAck.this.commMode == 0) {
                                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "CtrlThead:commMode=MODE_MASTERSLAVE,isExchanging=" + BluetoothManager_noAck.this.isExchanging);
                                                if (BluetoothManager_noAck.this.isExchanging) {
                                                    BluetoothManager_noAck.this.isExchanging = false;
                                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.1
                                                        @Override // java.lang.Thread, java.lang.Runnable
                                                        public void run() {
                                                            if (BluetoothManager_noAck.this.mCallback != null) {
                                                                BluetoothManager_noAck.this.mCallback.onReceive(bArr);
                                                            }
                                                        }
                                                    }.start();
                                                    break;
                                                }
                                            } else if (BluetoothManager_noAck.this.commMode == 1) {
                                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "CtrlThead:commMode=MODE_DUPLEX");
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.2
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager_noAck.this.mCallback != null) {
                                                            BluetoothManager_noAck.this.mCallback.onReceive(bArr);
                                                        }
                                                    }
                                                }.start();
                                                break;
                                            }
                                        }
                                    } else if (commData.getType() == 77) {
                                        if (BluetoothManager_noAck.this.lastStateIsConnected) {
                                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "lastStateIsConnected=true,set it false--3");
                                            BluetoothManager_noAck.this.lastStateIsConnected = false;
                                        }
                                        final byte[] bArr2 = new byte[commData.getData().size()];
                                        while (i12 < commData.getData().size()) {
                                            bArr2[i12] = commData.getData().get(i12).byteValue();
                                            i12++;
                                        }
                                        if (!BluetoothManager_noAck.this.downloadFlag) {
                                            BluetoothManager_noAck.this.mSendingLock.unlock();
                                            if (BluetoothManager_noAck.this.commMode == 0) {
                                                if (BluetoothManager_noAck.this.isExchanging) {
                                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.3
                                                        @Override // java.lang.Thread, java.lang.Runnable
                                                        public void run() {
                                                            if (BluetoothManager_noAck.this.mCallback != null) {
                                                                BluetoothManager_noAck.this.mCallback.onProgress(bArr2);
                                                            }
                                                        }
                                                    }.start();
                                                    break;
                                                }
                                            } else if (BluetoothManager_noAck.this.commMode == 1) {
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.4
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager_noAck.this.mCallback != null) {
                                                            BluetoothManager_noAck.this.mCallback.onProgress(bArr2);
                                                        }
                                                    }
                                                }.start();
                                                break;
                                            }
                                        }
                                    } else {
                                        if (BluetoothManager_noAck.this.lastStateIsConnected) {
                                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "lastStateIsConnected=true,set it false--4");
                                            BluetoothManager_noAck.this.lastStateIsConnected = false;
                                        }
                                        if (BluetoothManager_noAck.this.mWaitDataTimeoutTimer != null) {
                                            BluetoothManager_noAck.this.mWaitDataTimeoutTimer.cancel();
                                            BluetoothManager_noAck.this.mWaitDataTimeoutTimer = null;
                                        }
                                        BluetoothManager_noAck.this.resetSendVar();
                                        BluetoothManager_noAck.this.mSendingLock.unlock();
                                        if (!BluetoothManager_noAck.this.downloadFlag) {
                                            if (BluetoothManager_noAck.this.isExchanging) {
                                                BluetoothManager_noAck.this.isExchanging = false;
                                            }
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.5
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager_noAck.this.mCallback != null) {
                                                        BluetoothManager_noAck.this.mCallback.onError(11, "Recving StateExchage state error,prompt send command again.");
                                                    }
                                                }
                                            }.start();
                                            break;
                                        }
                                    }
                                } else {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "COMMAND/NAK/PARAMATER ABANDON");
                                    if (BluetoothManager_noAck.this.lastStateIsConnected) {
                                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "lastStateIsConnected=true,set it false--1");
                                        BluetoothManager_noAck.this.lastStateIsConnected = false;
                                        BluetoothManager_noAck.this.setDeviceState(2);
                                    }
                                    BluetoothManager_noAck.this.mSendingLock.unlock();
                                    break;
                                }
                                break;
                            case 5:
                                if (commData.getType() == 67) {
                                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "cancel success!");
                                    BluetoothManager_noAck.this.resetSendVar();
                                    BluetoothManager_noAck.this.mSendingLock.unlock();
                                    if (!BluetoothManager_noAck.this.downloadFlag) {
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.6
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager_noAck.this.mCallback != null) {
                                                    BluetoothManager_noAck.this.mCallback.onError(12, "Cancel success.");
                                                }
                                            }
                                        }.start();
                                        break;
                                    }
                                } else {
                                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "cancell failed!");
                                    if (commData.getType() == 68) {
                                        final byte[] bArr3 = new byte[commData.getData().size()];
                                        while (i12 < commData.getData().size()) {
                                            bArr3[i12] = commData.getData().get(i12).byteValue();
                                            i12++;
                                        }
                                        BluetoothManager_noAck.this.mRcvDataFrameNumNow = commData.getFrameNum();
                                        BluetoothManager_noAck.this.mRcvDataFrameNumLast = BluetoothManager_noAck.this.mRcvDataFrameNumNow;
                                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "downloadFlag=" + BluetoothManager_noAck.this.downloadFlag + ",commMode=" + BluetoothManager_noAck.this.commMode);
                                        if (!BluetoothManager_noAck.this.downloadFlag) {
                                            if (BluetoothManager_noAck.this.commMode == 0) {
                                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "CtrlThead:commMode=MODE_MASTERSLAVE");
                                            } else if (BluetoothManager_noAck.this.commMode == 1) {
                                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "CtrlThead:commMode=MODE_DUPLEX");
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.7
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager_noAck.this.mCallback != null) {
                                                            BluetoothManager_noAck.this.mCallback.onReceive(bArr3);
                                                        }
                                                    }
                                                }.start();
                                            }
                                        }
                                    }
                                    BluetoothManager_noAck.this.mCancelCount++;
                                    if (BluetoothManager_noAck.this.mCancelCount > 2) {
                                        BluetoothManager_noAck.this.resetSendVar();
                                        BluetoothManager_noAck.this.mSendingLock.unlock();
                                        if (!BluetoothManager_noAck.this.downloadFlag) {
                                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.8
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (BluetoothManager_noAck.this.mCallback != null) {
                                                        BluetoothManager_noAck.this.mCallback.onError(13, "Cancel failed.");
                                                    }
                                                }
                                            }.start();
                                            break;
                                        }
                                    } else {
                                        BluetoothManager_noAck.this.mAckTimeout = 1000L;
                                        BluetoothManager_noAck.this.exchangeData(new CommData((byte) 67, null));
                                        BluetoothManager_noAck.this.mSendingLock.unlock();
                                        break;
                                    }
                                }
                                break;
                            case 6:
                                if (commData.getType() == 83) {
                                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "shutdown success!");
                                    BluetoothManager_noAck.this.mSendingLock.unlock();
                                    BluetoothManager_noAck.this.mShutDownCondition.open();
                                    break;
                                } else {
                                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "shutdown failed!");
                                    BluetoothManager_noAck.this.mShutDownCount++;
                                    if (BluetoothManager_noAck.this.mShutDownCount > 2) {
                                        BluetoothManager_noAck.this.mSendingLock.unlock();
                                        BluetoothManager_noAck.this.mShutDownCondition.open();
                                        break;
                                    } else {
                                        BluetoothManager_noAck.this.mAckTimeout = 1000L;
                                        BluetoothManager_noAck.this.exchangeData(new CommData((byte) 83, null));
                                        BluetoothManager_noAck.this.mSendingLock.unlock();
                                        break;
                                    }
                                }
                        }
                    } else if (i11 != 20) {
                        final ResultCode resultCode = new ResultCode(8, "Unknown Error, call closeResource and open device again.");
                        resultCode.setCode(message.arg1);
                        resultCode.autoDespriction(message.arg1);
                        if (message.arg1 == 7) {
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "ctrlThead--FRAMEFORMAT ERROR,code=" + message.arg1);
                            BluetoothManager_noAck.this.mSendingLock.unlock();
                            synchronized (BluetoothManager_noAck.this.unpackObjectLock_data) {
                                try {
                                    BluetoothManager_noAck.this.curUnpackState = FrameState.STX;
                                    BluetoothManager_noAck.this.rawDataList.clear();
                                    BluetoothManager_noAck.this.dataList.clear();
                                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "ctrlThead--FRAMEFORMAT ERROR,frameNum =" + BluetoothManager_noAck.this.commFrame.getFrameNumber());
                                    BluetoothManager_noAck.this.commFrame = new CommFrame();
                                    BluetoothManager_noAck.this.calcLRC = (byte) 0;
                                } finally {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                            BluetoothManager_noAck.this.mSendingLock.lock();
                        }
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "DeviceState=" + BluetoothManager_noAck.this.getDeviceState());
                        switch (BluetoothManager_noAck.this.getDeviceState()) {
                            case 0:
                                BluetoothManager_noAck.this.mSendingLock.unlock();
                                break;
                            case 1:
                                BluetoothManager_noAck.this.mSendingLock.unlock();
                                break;
                            case 2:
                                if (message.arg1 == 7) {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "STATE_CONNECTED--lrcError=" + BluetoothManager_noAck.this.lrcError);
                                    if (BluetoothManager_noAck.this.lrcError) {
                                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "STATE_CONNECTED--LRC ERROR,send NAK");
                                        BluetoothManager_noAck.this.lrcError = false;
                                    }
                                    BluetoothManager_noAck.this.mSendingLock.unlock();
                                    break;
                                } else {
                                    BluetoothManager_noAck.this.mSendingLock.unlock();
                                    break;
                                }
                            case 3:
                                if (message.arg1 == 14) {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "wait data timeout--state=STATE_SENDING");
                                    if (!BluetoothManager_noAck.this.downloadFlag && BluetoothManager_noAck.this.commMode == 0 && BluetoothManager_noAck.this.isExchanging) {
                                        BluetoothManager_noAck.this.isExchanging = false;
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.11
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager_noAck.this.mCallback != null) {
                                                    BluetoothManager_noAck.this.mCallback.onTimeout();
                                                }
                                            }
                                        }.start();
                                    }
                                }
                                BluetoothManager_noAck.this.mSendingLock.unlock();
                                break;
                            case 4:
                                if (message.arg1 == 7) {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "STATE_RECVING--lrcError=" + BluetoothManager_noAck.this.lrcError);
                                    if (BluetoothManager_noAck.this.lrcError) {
                                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "STATE_RECVING--LRC ERROR,send NAK");
                                        BluetoothManager_noAck.this.lrcError = false;
                                    }
                                    BluetoothManager_noAck.this.mSendingLock.unlock();
                                    break;
                                } else {
                                    BluetoothManager_noAck.this.resetSendVar();
                                    if (BluetoothManager_noAck.this.mWaitDataTimeoutTimer != null) {
                                        BluetoothManager_noAck.this.mWaitDataTimeoutTimer.cancel();
                                        BluetoothManager_noAck.this.mWaitDataTimeoutTimer = null;
                                    }
                                    BluetoothManager_noAck.this.mSendingLock.unlock();
                                    if (message.arg1 == 14) {
                                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "wait data timeout--state=STATE_RECVING");
                                        if (!BluetoothManager_noAck.this.downloadFlag) {
                                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "ctrlThead:timeout,commMode=" + BluetoothManager_noAck.this.commMode + ",isExchanging=" + BluetoothManager_noAck.this.isExchanging);
                                            if (BluetoothManager_noAck.this.commMode == 0 && BluetoothManager_noAck.this.isExchanging) {
                                                BluetoothManager_noAck.this.isExchanging = false;
                                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.12
                                                    @Override // java.lang.Thread, java.lang.Runnable
                                                    public void run() {
                                                        if (BluetoothManager_noAck.this.mCallback != null) {
                                                            BluetoothManager_noAck.this.mCallback.onTimeout();
                                                        }
                                                    }
                                                }.start();
                                                break;
                                            }
                                        }
                                    } else if (!BluetoothManager_noAck.this.downloadFlag) {
                                        if (BluetoothManager_noAck.this.isExchanging) {
                                            BluetoothManager_noAck.this.isExchanging = false;
                                        }
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.13
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager_noAck.this.mCallback != null) {
                                                    BluetoothManager_noAck.this.mCallback.onError(resultCode.getCode(), resultCode.getCodeDespriction());
                                                }
                                            }
                                        }.start();
                                        break;
                                    }
                                }
                                break;
                            case 5:
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "cancel failed!");
                                BluetoothManager_noAck.this.mCancelCount++;
                                if (BluetoothManager_noAck.this.mCancelCount > 2) {
                                    BluetoothManager_noAck.this.resetSendVar();
                                    if (BluetoothManager_noAck.this.mWaitDataTimeoutTimer != null) {
                                        BluetoothManager_noAck.this.mWaitDataTimeoutTimer.cancel();
                                        BluetoothManager_noAck.this.mWaitDataTimeoutTimer = null;
                                    }
                                    BluetoothManager_noAck.this.mSendingLock.unlock();
                                    if (!BluetoothManager_noAck.this.downloadFlag) {
                                        if (BluetoothManager_noAck.this.isExchanging) {
                                            BluetoothManager_noAck.this.isExchanging = false;
                                        }
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.14
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (BluetoothManager_noAck.this.mCallback != null) {
                                                    BluetoothManager_noAck.this.mCallback.onError(13, "Cancel failed.");
                                                }
                                            }
                                        }.start();
                                        break;
                                    }
                                } else {
                                    BluetoothManager_noAck.this.mAckTimeout = 1000L;
                                    BluetoothManager_noAck.this.exchangeData(new CommData((byte) 67, null));
                                    BluetoothManager_noAck.this.mSendingLock.unlock();
                                    break;
                                }
                                break;
                            case 6:
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "shutdown failed!");
                                BluetoothManager_noAck.this.mShutDownCount++;
                                if (BluetoothManager_noAck.this.mShutDownCount > 2) {
                                    if (BluetoothManager_noAck.this.mWaitDataTimeoutTimer != null) {
                                        BluetoothManager_noAck.this.mWaitDataTimeoutTimer.cancel();
                                        BluetoothManager_noAck.this.mWaitDataTimeoutTimer = null;
                                    }
                                    BluetoothManager_noAck.this.mSendingLock.unlock();
                                    BluetoothManager_noAck.this.mShutDownCondition.open();
                                    if (!BluetoothManager_noAck.this.downloadFlag && BluetoothManager_noAck.this.isExchanging) {
                                        BluetoothManager_noAck.this.isExchanging = false;
                                        break;
                                    }
                                } else {
                                    BluetoothManager_noAck.this.mAckTimeout = 1000L;
                                    BluetoothManager_noAck.this.exchangeData(new CommData((byte) 83, null));
                                    BluetoothManager_noAck.this.mSendingLock.unlock();
                                    break;
                                }
                                break;
                        }
                    } else {
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "ctrl thread--disconnect,deviceState=" + BluetoothManager_noAck.this.getDeviceState());
                        BluetoothManager_noAck.this.mSendingLock.unlock();
                        if (BluetoothManager_noAck.this.downloadFlag) {
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "ctrl thread--disconnect,is download");
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.9
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (BluetoothManager_noAck.this.dlCallback_temp != null) {
                                        BluetoothManager_noAck.this.dlCallback_temp.onDownloadError(-11);
                                    }
                                }
                            }.start();
                        } else {
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "ctrl thread--disconnect,is not download");
                            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.CtrlThread.1.10
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (BluetoothManager_noAck.this.mCallback != null) {
                                        BluetoothManager_noAck.this.mCallback.onError(20, "Bluetooth channel disconnected");
                                    }
                                }
                            }.start();
                        }
                        BluetoothManager_noAck.this.closeResource();
                    }
                }
            };
            Looper.loop();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ExchangeThread extends Thread {
        private final InputStream mmInStream;
        private final OutputStream mmOutStream;
        private BluetoothSocket mmSocket;

        public ExchangeThread(BluetoothSocket bluetoothSocket) throws IOException {
            InputStream inputStream;
            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "create ExchangeThread");
            this.mmSocket = bluetoothSocket;
            OutputStream outputStream = null;
            try {
                inputStream = bluetoothSocket.getInputStream();
                try {
                    outputStream = bluetoothSocket.getOutputStream();
                } catch (IOException e11) {
                    e = e11;
                    BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "temp sockets not created", e);
                    this.mmInStream = inputStream;
                    this.mmOutStream = outputStream;
                }
            } catch (IOException e12) {
                e = e12;
                inputStream = null;
            }
            this.mmInStream = inputStream;
            this.mmOutStream = outputStream;
        }

        public void cancel() throws InterruptedException, IOException {
            try {
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "ExchangeThread--cancel()");
                if (BluetoothManager_noAck.readBlockFlag) {
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "ExchangeThread--cancel()--readBlockFlag=" + BluetoothManager_noAck.readBlockFlag);
                    BluetoothSocket bluetoothSocket = this.mmSocket;
                    if (bluetoothSocket != null) {
                        bluetoothSocket.close();
                        this.mmSocket = null;
                        return;
                    }
                    return;
                }
                boolean zTryLock = false;
                try {
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "time0=" + System.currentTimeMillis());
                    zTryLock = BluetoothManager_noAck.this.msocketLock.tryLock(1L, TimeUnit.SECONDS);
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "time1=" + System.currentTimeMillis());
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "ExchangeThread--cancel()--get socketObjectLock");
                BluetoothSocket bluetoothSocket2 = this.mmSocket;
                if (bluetoothSocket2 != null) {
                    bluetoothSocket2.close();
                    this.mmSocket = null;
                }
                if (zTryLock) {
                    BluetoothManager_noAck.this.msocketLock.unlock();
                }
            } catch (IOException e12) {
                BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "close() of connect socket failed", e12);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            byte[] bArr = new byte[4096];
            while (!BluetoothManager_noAck.this.userCloseDevice) {
                try {
                    BluetoothManager_noAck.this.msocketLock.lock();
                    if (!BluetoothManager_noAck.this.mBluetoothAdapter.isEnabled()) {
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BluetoothAdapter is disabled");
                        if (BluetoothManager_noAck.this.msocketLock != null) {
                            try {
                                BluetoothManager_noAck.this.msocketLock.unlock();
                            } catch (IllegalMonitorStateException unused) {
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "IllegalMonitorStateException when msocketLock.unlock() in ExchangeThread run()");
                            }
                        }
                        if (BluetoothManager_noAck.this.userCloseDevice || BluetoothManager_noAck.mCtrlHandler == null) {
                            return;
                        }
                        Message messageObtainMessage = BluetoothManager_noAck.mCtrlHandler.obtainMessage();
                        messageObtainMessage.arg1 = 20;
                        messageObtainMessage.obj = null;
                        messageObtainMessage.sendToTarget();
                        return;
                    }
                    if (this.mmSocket == null) {
                        BluetoothManager_noAck.this.msocketLock.unlock();
                        return;
                    }
                    if (this.mmInStream.available() != 0) {
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "begin read");
                        BluetoothManager_noAck.readBlockFlag = true;
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "begin read------22222");
                        for (int i11 = 0; i11 < 4096; i11++) {
                            bArr[i11] = 0;
                        }
                        int i12 = this.mmInStream.read(bArr);
                        BluetoothManager_noAck.readBlockFlag = false;
                        if (i12 > 0) {
                            byte[] bArr2 = new byte[i12];
                            System.arraycopy(bArr, 0, bArr2, 0, i12);
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "read thread readLen=" + i12);
                            if (BluetoothManager_noAck.this.downloadFlag) {
                                if (BluetoothManager_noAck.this.landi_download != null && BluetoothManager_noAck.this.landi_download.mUnpackDataHandler != null) {
                                    BluetoothManager_noAck.this.landi_download.mUnpackDataHandler.obtainMessage(2, i12, -1, bArr2).sendToTarget();
                                }
                            } else if (BluetoothManager_noAck.this.mUnpackDataHandler != null) {
                                BluetoothManager_noAck.this.mUnpackDataHandler.obtainMessage(2, i12, -1, bArr2).sendToTarget();
                            }
                        }
                    }
                    BluetoothManager_noAck.this.msocketLock.unlock();
                } catch (IOException unused2) {
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "IOException in ExchangeThread run()");
                    if (BluetoothManager_noAck.this.msocketLock != null) {
                        try {
                            BluetoothManager_noAck.this.msocketLock.unlock();
                        } catch (IllegalMonitorStateException unused3) {
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "IllegalMonitorStateException when msocketLock.unlock() in ExchangeThread run()");
                        }
                    }
                    if (BluetoothManager_noAck.this.userCloseDevice || BluetoothManager_noAck.mCtrlHandler == null) {
                        return;
                    }
                    Message messageObtainMessage2 = BluetoothManager_noAck.mCtrlHandler.obtainMessage();
                    messageObtainMessage2.arg1 = 20;
                    messageObtainMessage2.obj = null;
                    messageObtainMessage2.sendToTarget();
                    return;
                } catch (NullPointerException e11) {
                    e11.printStackTrace();
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "NullPointerException in ExchangeThread run()");
                    if (BluetoothManager_noAck.this.msocketLock != null) {
                        try {
                            BluetoothManager_noAck.this.msocketLock.unlock();
                            return;
                        } catch (IllegalMonitorStateException unused4) {
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "IllegalMonitorStateException when msocketLock.unlock() in ExchangeThread run()");
                            return;
                        }
                    }
                    return;
                } catch (Exception e12) {
                    e12.printStackTrace();
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "unknown Exception in ExchangeThread run()");
                    if (BluetoothManager_noAck.this.msocketLock != null) {
                        try {
                            BluetoothManager_noAck.this.msocketLock.unlock();
                            return;
                        } catch (IllegalMonitorStateException unused5) {
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "IllegalMonitorStateException when msocketLock.unlock() in ExchangeThread run()");
                            return;
                        }
                    }
                    return;
                }
            }
            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "user close device, so exit ExchangeThread");
        }

        public void write(byte[] bArr) throws IOException {
            try {
                this.mmOutStream.write(bArr);
            } catch (IOException e11) {
                BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "Exception during write", e11);
                if (BluetoothManager_noAck.mCtrlHandler != null) {
                    Message messageObtainMessage = BluetoothManager_noAck.mCtrlHandler.obtainMessage();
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
    public class ScanTimeoutTask extends TimerTask {
        private ScanTimeoutTask() {
        }

        public /* synthetic */ ScanTimeoutTask(BluetoothManager_noAck bluetoothManager_noAck, ScanTimeoutTask scanTimeoutTask) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "ScanTimeoutTask--run()");
            BluetoothManager_noAck.this.stopDiscovery();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SetupConnectionThread extends Thread {
        private int RfCommMethodFlag1;
        private int RfCommMethodFlag2;
        private int RfCommMethodFlag3;
        private final BluetoothDevice btdevice;
        private BluetoothSocket mmSocket;

        /* JADX WARN: Removed duplicated region for block: B:197:0x04d5  */
        /* JADX WARN: Removed duplicated region for block: B:199:0x04e7  */
        /* JADX WARN: Removed duplicated region for block: B:286:0x0718  */
        /* JADX WARN: Removed duplicated region for block: B:288:0x072a  */
        /* JADX WARN: Removed duplicated region for block: B:365:0x0915  */
        /* JADX WARN: Removed duplicated region for block: B:367:0x0927  */
        /* JADX WARN: Removed duplicated region for block: B:450:0x0b22  */
        /* JADX WARN: Removed duplicated region for block: B:452:0x0b25  */
        /* JADX WARN: Removed duplicated region for block: B:454:0x0b40  */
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
            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BEGIN ConnectThread ");
            if (BluetoothManager_noAck.this.isBreakOpenProcess) {
                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "user BreakOpenProcess--1");
                if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                    BluetoothManager_noAck.this.mSetupConnectionThread = null;
                }
                BluetoothManager_noAck.this.mSetupConnectionSuccess = false;
                BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                return;
            }
            if (this.mmSocket != null) {
                if (BluetoothManager_noAck.this.sleepTime == 1000) {
                    try {
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BEGIN mmSocket.connect()--0--sleep 1s--par file indicate sleep 1s");
                        if (BluetoothManager_noAck.TestMode_notDelay) {
                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "user set no delay,so no delay--1");
                        } else if (BluetoothManager_noAck.this.needPair != 1) {
                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "par file indicate need not pair,so sleep 1s");
                            Thread.sleep(1000L);
                        } else if (BluetoothManager_noAck.this.bondedLastTime) {
                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "par file indicate need pair,bonded Last Time,so sleep 1s");
                            Thread.sleep(1000L);
                        } else {
                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "par file indicate need pair,not bonded Last Time,so sleep 3s");
                            Thread.sleep(3000L);
                        }
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BEGIN mmSocket.connect()");
                        this.mmSocket.connect();
                        if (this.RfCommMethodFlag1 == 1) {
                            BluetoothManager_noAck.TestMode_RfCommMethodNum = (short) 1;
                        } else if (this.RfCommMethodFlag2 == 1) {
                            BluetoothManager_noAck.TestMode_RfCommMethodNum = (short) 2;
                        } else if (this.RfCommMethodFlag3 == 1) {
                            BluetoothManager_noAck.TestMode_RfCommMethodNum = (short) 3;
                        }
                        BluetoothManager_noAck.this.sleepTime = (short) 1000;
                        if (BluetoothManager_noAck.this.needPair_adjust == 0) {
                            BluetoothManager_noAck bluetoothManager_noAck = BluetoothManager_noAck.this;
                            bluetoothManager_noAck.needPair = bluetoothManager_noAck.needPair_adjust;
                        }
                        try {
                            if (!BluetoothManager_noAck.this.saveBluetoothCommParameterToFileSystem(BluetoothManager_noAck.mContext, new BluetoothCommParam(BluetoothManager_noAck.this.rfCommMethod, BluetoothManager_noAck.this.sleepTime, BluetoothManager_noAck.this.needPair))) {
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "saveBluetoothCommParameterToFileSystem() failed");
                            }
                            z11 = true;
                        } catch (IOException e11) {
                            e = e11;
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--1--IOException--message=" + e.getMessage());
                            if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                            }
                            if (e.getMessage().contains("Host is down")) {
                                BluetoothManager_noAck.this.mSetupConnectionThread = null;
                                BluetoothManager_noAck.this.mSetupConnectionSuccess = false;
                                BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                                return;
                            }
                            z11 = false;
                            if (!BluetoothManager_noAck.this.openFailedReturned) {
                            }
                        } catch (InterruptedException e12) {
                            e = e12;
                            e.printStackTrace();
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--1--InterruptedException");
                            if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                            }
                            z11 = false;
                            if (!BluetoothManager_noAck.this.openFailedReturned) {
                            }
                        } catch (NullPointerException e13) {
                            e = e13;
                            e.printStackTrace();
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--1--NullPointerException");
                            if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                            }
                            z11 = false;
                            if (!BluetoothManager_noAck.this.openFailedReturned) {
                            }
                        }
                    } catch (IOException e14) {
                        e = e14;
                    } catch (InterruptedException e15) {
                        e = e15;
                    } catch (NullPointerException e16) {
                        e = e16;
                    }
                    if (!BluetoothManager_noAck.this.openFailedReturned) {
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "openFailedReturned,setup thread now return--1");
                        BluetoothManager_noAck.mOpenFailedBlockCounts++;
                        return;
                    }
                    if (!z11) {
                        if (BluetoothManager_noAck.TestMode_notDelay) {
                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "user set no delay,so no try delay 3s--1");
                        } else {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException e17) {
                                e17.printStackTrace();
                            }
                            if (BluetoothManager_noAck.this.isBreakOpenProcess || BluetoothManager_noAck.this.isCalibrating || BluetoothManager_noAck.this.isOpenWithPara || BluetoothManager_noAck.this.pairing) {
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "user BreakOpenProcess--2");
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "isBreakOpenProcess=" + BluetoothManager_noAck.this.isBreakOpenProcess + ",isCalibrating=" + BluetoothManager_noAck.this.isCalibrating + ",isOpenWithPara=" + BluetoothManager_noAck.this.isOpenWithPara + ",pairing=" + BluetoothManager_noAck.this.pairing);
                                if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread = null;
                                }
                                BluetoothManager_noAck.this.mSetupConnectionSuccess = false;
                                BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                                return;
                            }
                            try {
                                if (BluetoothManager_noAck.this.rfCommMethod == 1) {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "sleep 1s failed,try sleep 3s--RfCommMethod=1");
                                    this.RfCommMethodFlag1 = 1;
                                    bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2 = ClsUtils.createInsecureRfcommSocketToServiceRecord(this.btdevice.getClass(), this.btdevice, BluetoothManager_noAck.SPP_UUID);
                                } else if (BluetoothManager_noAck.this.rfCommMethod == 2) {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "sleep 1s failed,try sleep 3s--RfCommMethod=2");
                                    this.RfCommMethodFlag2 = 1;
                                    bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2 = ClsUtils.createInsecureRfcommSocket(this.btdevice.getClass(), this.btdevice, 6);
                                } else if (BluetoothManager_noAck.this.rfCommMethod == 3) {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "sleep 1s failed,try sleep 3s--RfCommMethod=3");
                                    this.RfCommMethodFlag3 = 1;
                                    bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2 = this.btdevice.createRfcommSocketToServiceRecord(BluetoothManager_noAck.SPP_UUID);
                                } else {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "sleep 1s failed,try sleep 3s--RfCommMethod is default");
                                    this.RfCommMethodFlag1 = 1;
                                    bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2 = ClsUtils.createInsecureRfcommSocketToServiceRecord(this.btdevice.getClass(), this.btdevice, BluetoothManager_noAck.SPP_UUID);
                                }
                                this.mmSocket = bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2;
                                if (bluetoothSocketCreateInsecureRfcommSocketToServiceRecord2 == null) {
                                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "mmSocket == null--1--");
                                } else {
                                    Thread.sleep(3000L);
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BEGIN mmSocket.connect()--0--sleep 1s failed,try sleep 3s-- ");
                                    this.mmSocket.connect();
                                    if (this.RfCommMethodFlag1 == 1) {
                                        BluetoothManager_noAck.TestMode_RfCommMethodNum = (short) 1;
                                    } else if (this.RfCommMethodFlag2 == 1) {
                                        BluetoothManager_noAck.TestMode_RfCommMethodNum = (short) 2;
                                    } else if (this.RfCommMethodFlag3 == 1) {
                                        BluetoothManager_noAck.TestMode_RfCommMethodNum = (short) 3;
                                    }
                                    BluetoothManager_noAck.this.sleepTime = (short) 3000;
                                    if (BluetoothManager_noAck.this.needPair_adjust == 0) {
                                        BluetoothManager_noAck bluetoothManager_noAck2 = BluetoothManager_noAck.this;
                                        bluetoothManager_noAck2.needPair = bluetoothManager_noAck2.needPair_adjust;
                                    }
                                    if (!BluetoothManager_noAck.this.saveBluetoothCommParameterToFileSystem(BluetoothManager_noAck.mContext, new BluetoothCommParam(BluetoothManager_noAck.this.rfCommMethod, BluetoothManager_noAck.this.sleepTime, BluetoothManager_noAck.this.needPair))) {
                                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "saveBluetoothCommParameterToFileSystem() failed");
                                    }
                                    z11 = true;
                                }
                            } catch (IOException e18) {
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--1--IOException--message=" + e18.getMessage());
                                if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                }
                                if (e18.getMessage().contains("Host is down")) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread = null;
                                    BluetoothManager_noAck.this.mSetupConnectionSuccess = false;
                                    BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                                    return;
                                }
                            } catch (IllegalAccessException e19) {
                                e19.printStackTrace();
                            } catch (IllegalArgumentException e21) {
                                e21.printStackTrace();
                            } catch (InterruptedException e22) {
                                e22.printStackTrace();
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--1--InterruptedException");
                                if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                }
                            } catch (NoSuchMethodException e23) {
                                e23.printStackTrace();
                            } catch (NullPointerException e24) {
                                e24.printStackTrace();
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--2--NullPointerException");
                                if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                }
                            } catch (InvocationTargetException e25) {
                                e25.printStackTrace();
                            }
                        }
                    }
                } else {
                    try {
                        if (BluetoothManager_noAck.TestMode_notDelay) {
                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "user set no delay,so no delay--2");
                        } else {
                            Thread.sleep(3000L);
                        }
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BEGIN mmSocket.connect()--0--sleep 3s--par file indicate sleep 3s");
                        this.mmSocket.connect();
                        if (this.RfCommMethodFlag1 == 1) {
                            BluetoothManager_noAck.TestMode_RfCommMethodNum = (short) 1;
                        } else if (this.RfCommMethodFlag2 == 1) {
                            BluetoothManager_noAck.TestMode_RfCommMethodNum = (short) 2;
                        } else if (this.RfCommMethodFlag3 == 1) {
                            BluetoothManager_noAck.TestMode_RfCommMethodNum = (short) 3;
                        }
                        BluetoothManager_noAck.this.sleepTime = (short) 3000;
                        if (BluetoothManager_noAck.this.needPair_adjust == 0) {
                            BluetoothManager_noAck bluetoothManager_noAck3 = BluetoothManager_noAck.this;
                            bluetoothManager_noAck3.needPair = bluetoothManager_noAck3.needPair_adjust;
                        }
                        if (!BluetoothManager_noAck.this.saveBluetoothCommParameterToFileSystem(BluetoothManager_noAck.mContext, new BluetoothCommParam(BluetoothManager_noAck.this.rfCommMethod, BluetoothManager_noAck.this.sleepTime, BluetoothManager_noAck.this.needPair))) {
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "saveBluetoothCommParameterToFileSystem() failed");
                        }
                        z11 = true;
                    } catch (IOException e26) {
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--1--IOException--message=" + e26.getMessage());
                        if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                            BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                        }
                        if (e26.getMessage().contains("Host is down")) {
                            BluetoothManager_noAck.this.mSetupConnectionThread = null;
                            BluetoothManager_noAck.this.mSetupConnectionSuccess = false;
                            BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                            return;
                        }
                    } catch (InterruptedException e27) {
                        e27.printStackTrace();
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--1--InterruptedException");
                        if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                            BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                        }
                    } catch (NullPointerException e28) {
                        e28.printStackTrace();
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--3--NullPointerException");
                        if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                            BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                        }
                    }
                }
                if (!BluetoothManager_noAck.this.openFailedReturned) {
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "openFailedReturned,setup thread now return--2");
                    BluetoothManager_noAck.mOpenFailedBlockCounts++;
                    return;
                }
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "phone model=" + Build.MODEL);
                if (!z11 && !BluetoothManager_noAck.this.isreconnectOpen) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e29) {
                        e29.printStackTrace();
                    }
                    if (BluetoothManager_noAck.this.isBreakOpenProcess || BluetoothManager_noAck.this.isCalibrating || BluetoothManager_noAck.this.isOpenWithPara || BluetoothManager_noAck.this.pairing || (Build.MODEL.equals("MX4") && BluetoothManager_noAck.TestMode_notDelay)) {
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "user BreakOpenProcess--4");
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "isBreakOpenProcess=" + BluetoothManager_noAck.this.isBreakOpenProcess + ",isCalibrating=" + BluetoothManager_noAck.this.isCalibrating + ",isOpenWithPara=" + BluetoothManager_noAck.this.isOpenWithPara + ",pairing=" + BluetoothManager_noAck.this.pairing);
                        if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                            BluetoothManager_noAck.this.mSetupConnectionThread = null;
                        }
                        BluetoothManager_noAck.this.mSetupConnectionSuccess = false;
                        BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                        return;
                    }
                    if (this.RfCommMethodFlag1 == 0) {
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "try connect--RfCommMethod=1--sleep 3s ");
                        try {
                            try {
                                bluetoothSocketCreateInsecureRfcommSocketToServiceRecord = ClsUtils.createInsecureRfcommSocketToServiceRecord(this.btdevice.getClass(), this.btdevice, BluetoothManager_noAck.SPP_UUID);
                                this.mmSocket = bluetoothSocketCreateInsecureRfcommSocketToServiceRecord;
                                this.RfCommMethodFlag1 = 1;
                            } catch (IOException e31) {
                                e31.printStackTrace();
                            }
                            try {
                                if (bluetoothSocketCreateInsecureRfcommSocketToServiceRecord == null) {
                                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "mmSocket == null--2--");
                                } else {
                                    if (BluetoothManager_noAck.TestMode_notDelay) {
                                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "user set no delay,so no delay--3");
                                    } else {
                                        Thread.sleep(3000L);
                                    }
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BEGIN mmSocket.connect()---1 ");
                                    this.mmSocket.connect();
                                    if (this.RfCommMethodFlag1 == 1) {
                                        BluetoothManager_noAck.TestMode_RfCommMethodNum = (short) 1;
                                    }
                                    BluetoothManager_noAck.this.rfCommMethod = (short) 1;
                                    if (BluetoothManager_noAck.this.mBluetoothCommParameter.XCP_getSleepTime() == 3000) {
                                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "para file indicate sleep 3s,so save sleep 3s to btCommpara.xml---1 ");
                                        BluetoothManager_noAck.this.sleepTime = (short) 3000;
                                    } else {
                                        BluetoothManager_noAck.this.sleepTime = (short) 1000;
                                    }
                                    if (BluetoothManager_noAck.this.needPair_adjust == 0) {
                                        BluetoothManager_noAck bluetoothManager_noAck4 = BluetoothManager_noAck.this;
                                        bluetoothManager_noAck4.needPair = bluetoothManager_noAck4.needPair_adjust;
                                    }
                                    if (!BluetoothManager_noAck.this.saveBluetoothCommParameterToFileSystem(BluetoothManager_noAck.mContext, new BluetoothCommParam(BluetoothManager_noAck.this.rfCommMethod, BluetoothManager_noAck.this.sleepTime, BluetoothManager_noAck.this.needPair))) {
                                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "saveBluetoothCommParameterToFileSystem() failed");
                                    }
                                    z11 = true;
                                }
                            } catch (IOException e32) {
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--2--IOException--message=" + e32.getMessage());
                                if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                }
                                if (e32.getMessage().contains("Host is down")) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread = null;
                                    BluetoothManager_noAck.this.mSetupConnectionSuccess = false;
                                    BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                                    return;
                                }
                                z11 = false;
                                if (!BluetoothManager_noAck.this.openFailedReturned) {
                                }
                            } catch (InterruptedException e33) {
                                e33.printStackTrace();
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--2--InterruptedException");
                                if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                }
                                z11 = false;
                                if (!BluetoothManager_noAck.this.openFailedReturned) {
                                }
                            } catch (NullPointerException e34) {
                                e34.printStackTrace();
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--4--NullPointerException");
                                if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                }
                                z11 = false;
                                if (!BluetoothManager_noAck.this.openFailedReturned) {
                                }
                            }
                        } catch (IllegalAccessException e35) {
                            BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "IllegalAccessException-", e35);
                            e35.printStackTrace();
                        } catch (IllegalArgumentException e36) {
                            BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "IllegalArgumentException-", e36);
                            e36.printStackTrace();
                        } catch (NoSuchMethodException e37) {
                            BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "NoSuchMethodException-", e37);
                            e37.printStackTrace();
                        } catch (InvocationTargetException e38) {
                            BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "InvocationTargetException-", e38);
                            e38.printStackTrace();
                        }
                    }
                }
                if (!BluetoothManager_noAck.this.openFailedReturned) {
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "openFailedReturned,setup thread now return--3");
                    BluetoothManager_noAck.mOpenFailedBlockCounts++;
                    return;
                }
                if (!z11 && !BluetoothManager_noAck.this.isreconnectOpen) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e39) {
                        e39.printStackTrace();
                    }
                    if (BluetoothManager_noAck.this.isBreakOpenProcess || BluetoothManager_noAck.this.isCalibrating || BluetoothManager_noAck.this.isOpenWithPara || BluetoothManager_noAck.this.pairing || (Build.MODEL.equals("MX4") && BluetoothManager_noAck.TestMode_notDelay)) {
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "isBreakOpenProcess=" + BluetoothManager_noAck.this.isBreakOpenProcess + ",isCalibrating=" + BluetoothManager_noAck.this.isCalibrating + ",isOpenWithPara=" + BluetoothManager_noAck.this.isOpenWithPara + ",pairing=" + BluetoothManager_noAck.this.pairing);
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "user BreakOpenProcess--5");
                        if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                            BluetoothManager_noAck.this.mSetupConnectionThread = null;
                        }
                        BluetoothManager_noAck.this.mSetupConnectionSuccess = false;
                        BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                        return;
                    }
                    if (this.RfCommMethodFlag3 == 0) {
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "try connect--RfCommMethod=3--sleep 3s ");
                        try {
                            try {
                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "RfCommMethod=3 ");
                                bluetoothSocketCreateRfcommSocketToServiceRecord = this.btdevice.createRfcommSocketToServiceRecord(BluetoothManager_noAck.SPP_UUID);
                                this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
                                this.RfCommMethodFlag3 = 1;
                            } catch (IllegalArgumentException e41) {
                                BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "IllegalArgumentException-", e41);
                                e41.printStackTrace();
                            }
                        } catch (IOException e42) {
                            e42.printStackTrace();
                        }
                        try {
                            if (bluetoothSocketCreateRfcommSocketToServiceRecord == null) {
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "mmSocket == null--3--");
                            } else {
                                if (BluetoothManager_noAck.TestMode_notDelay) {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "user set no delay,so no delay--4");
                                } else {
                                    Thread.sleep(3000L);
                                }
                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BEGIN mmSocket.connect()---3 ");
                                this.mmSocket.connect();
                                if (this.RfCommMethodFlag3 == 1) {
                                    BluetoothManager_noAck.TestMode_RfCommMethodNum = (short) 3;
                                }
                                BluetoothManager_noAck.this.rfCommMethod = (short) 3;
                                if (BluetoothManager_noAck.this.mBluetoothCommParameter.XCP_getSleepTime() == 3000) {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "para file indicate sleep 3s,so save sleep 3s to btCommpara.xml---2 ");
                                    BluetoothManager_noAck.this.sleepTime = (short) 3000;
                                } else {
                                    BluetoothManager_noAck.this.sleepTime = (short) 1000;
                                }
                                if (BluetoothManager_noAck.this.needPair_adjust == 0) {
                                    BluetoothManager_noAck bluetoothManager_noAck5 = BluetoothManager_noAck.this;
                                    bluetoothManager_noAck5.needPair = bluetoothManager_noAck5.needPair_adjust;
                                }
                                if (!BluetoothManager_noAck.this.saveBluetoothCommParameterToFileSystem(BluetoothManager_noAck.mContext, new BluetoothCommParam(BluetoothManager_noAck.this.rfCommMethod, BluetoothManager_noAck.this.sleepTime, BluetoothManager_noAck.this.needPair))) {
                                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "saveBluetoothCommParameterToFileSystem() failed");
                                }
                                z11 = true;
                            }
                        } catch (IOException e43) {
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--4--IOException--message=" + e43.getMessage());
                            if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                            }
                            if (e43.getMessage().contains("Host is down")) {
                                BluetoothManager_noAck.this.mSetupConnectionThread = null;
                                BluetoothManager_noAck.this.mSetupConnectionSuccess = false;
                                BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                                return;
                            }
                            z11 = false;
                            if (!BluetoothManager_noAck.this.openFailedReturned) {
                            }
                        } catch (InterruptedException e44) {
                            e44.printStackTrace();
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--1--InterruptedException");
                            if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                            }
                            z11 = false;
                            if (!BluetoothManager_noAck.this.openFailedReturned) {
                            }
                        } catch (NullPointerException e45) {
                            e45.printStackTrace();
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--6--NullPointerException");
                            if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                            }
                            z11 = false;
                            if (!BluetoothManager_noAck.this.openFailedReturned) {
                            }
                        }
                    }
                }
                if (!BluetoothManager_noAck.this.openFailedReturned) {
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "openFailedReturned,setup thread now return--4");
                    BluetoothManager_noAck.mOpenFailedBlockCounts++;
                    return;
                }
                if (z11 || BluetoothManager_noAck.this.isreconnectOpen) {
                    z12 = z11;
                } else {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e46) {
                        e46.printStackTrace();
                    }
                    if (BluetoothManager_noAck.this.isBreakOpenProcess || BluetoothManager_noAck.this.isCalibrating || BluetoothManager_noAck.this.isOpenWithPara || BluetoothManager_noAck.this.pairing || (Build.MODEL.equals("MX4") && BluetoothManager_noAck.TestMode_notDelay)) {
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "user BreakOpenProcess--6");
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "isBreakOpenProcess=" + BluetoothManager_noAck.this.isBreakOpenProcess + ",isCalibrating=" + BluetoothManager_noAck.this.isCalibrating + ",isOpenWithPara=" + BluetoothManager_noAck.this.isOpenWithPara + ",pairing=" + BluetoothManager_noAck.this.pairing);
                        if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                            BluetoothManager_noAck.this.mSetupConnectionThread = null;
                        }
                        BluetoothManager_noAck.this.mSetupConnectionSuccess = false;
                        BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                        return;
                    }
                    if (this.RfCommMethodFlag2 == 0) {
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "try connect--RfCommMethod=2--sleep 3s ");
                        try {
                            try {
                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "RfCommMethod=2 ");
                                bluetoothSocketCreateInsecureRfcommSocket = ClsUtils.createInsecureRfcommSocket(this.btdevice.getClass(), this.btdevice, 6);
                                this.mmSocket = bluetoothSocketCreateInsecureRfcommSocket;
                                this.RfCommMethodFlag2 = 1;
                            } catch (IOException e47) {
                                e47.printStackTrace();
                            }
                            try {
                                if (bluetoothSocketCreateInsecureRfcommSocket == null) {
                                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "mmSocket == null--4--");
                                    z12 = z11;
                                } else {
                                    if (BluetoothManager_noAck.TestMode_notDelay) {
                                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "user set no delay,so no delay--5");
                                    } else {
                                        Thread.sleep(3000L);
                                    }
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BEGIN mmSocket.connect()---2 ");
                                    this.mmSocket.connect();
                                    if (this.RfCommMethodFlag2 == 1) {
                                        BluetoothManager_noAck.TestMode_RfCommMethodNum = (short) 2;
                                    }
                                    if (BluetoothManager_noAck.this.needPair_adjust == 0) {
                                        BluetoothManager_noAck bluetoothManager_noAck6 = BluetoothManager_noAck.this;
                                        bluetoothManager_noAck6.needPair = bluetoothManager_noAck6.needPair_adjust;
                                        BluetoothManager_noAck.this.rfCommMethod = (short) 1;
                                        if (BluetoothManager_noAck.this.mBluetoothCommParameter.XCP_getSleepTime() == 3000) {
                                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "para file indicate sleep 3s,so save sleep 3s to btCommpara.xml---3 ");
                                            BluetoothManager_noAck.this.sleepTime = (short) 3000;
                                        } else {
                                            BluetoothManager_noAck.this.sleepTime = (short) 1000;
                                        }
                                        if (!BluetoothManager_noAck.this.saveBluetoothCommParameterToFileSystem(BluetoothManager_noAck.mContext, new BluetoothCommParam(BluetoothManager_noAck.this.rfCommMethod, BluetoothManager_noAck.this.sleepTime, BluetoothManager_noAck.this.needPair))) {
                                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "saveBluetoothCommParameterToFileSystem() failed");
                                        }
                                    }
                                    z12 = true;
                                }
                            } catch (IOException e48) {
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--3--IOException--message=" + e48.getMessage());
                                if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                }
                                if (e48.getMessage().contains("Host is down")) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread = null;
                                    BluetoothManager_noAck.this.mSetupConnectionSuccess = false;
                                    BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                                    return;
                                }
                                z12 = false;
                                if (z12) {
                                }
                            } catch (InterruptedException e49) {
                                e49.printStackTrace();
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--3--InterruptedException");
                                if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                }
                                z12 = false;
                                if (z12) {
                                }
                            } catch (NullPointerException e51) {
                                e51.printStackTrace();
                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed--7--NullPointerException");
                                if (BluetoothManager_noAck.this.mSetupConnectionThread != null) {
                                    BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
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
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "connect failed");
                    BluetoothManager_noAck.this.mSetupConnectionThread = null;
                    BluetoothManager_noAck.this.mSetupConnectionSuccess = false;
                    BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                    return;
                }
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "connect ok");
                BluetoothManager_noAck.this.mBluetoothSocket = this.mmSocket;
                BluetoothManager_noAck.this.mSetupConnectionThread = null;
                if (BluetoothManager_noAck.this.mExchangeThread != null) {
                    BluetoothManager_noAck.this.mExchangeThread.cancel();
                    BluetoothManager_noAck.this.mExchangeThread = null;
                }
                BluetoothManager_noAck bluetoothManager_noAck7 = BluetoothManager_noAck.this;
                bluetoothManager_noAck7.mExchangeThread = bluetoothManager_noAck7.new ExchangeThread(this.mmSocket);
                BluetoothManager_noAck.this.mExchangeThread.start();
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException e56) {
                    e56.printStackTrace();
                }
                BluetoothManager_noAck.this.mSetupConnectionSuccess = true;
                BluetoothManager_noAck.this.mSetupConnectionCondition.open();
                return;
            }
            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "mmSocket=null--0--");
            z11 = false;
            if (!BluetoothManager_noAck.this.openFailedReturned) {
            }
        }

        @SuppressLint({"NewApi"})
        public SetupConnectionThread(BluetoothDevice bluetoothDevice) throws IOException {
            BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord;
            this.btdevice = bluetoothDevice;
            this.RfCommMethodFlag1 = 0;
            this.RfCommMethodFlag2 = 0;
            this.RfCommMethodFlag3 = 0;
            BluetoothCommParam bluetoothCommParamLoadBluetoothCommParameterFromFileSystem = BluetoothManager_noAck.this.loadBluetoothCommParameterFromFileSystem(BluetoothManager_noAck.mContext);
            if (bluetoothCommParamLoadBluetoothCommParameterFromFileSystem == null) {
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "load par from FileSystem failed, load it from base table");
                BluetoothManager_noAck.this.rfCommMethod = BluetoothManager_noAck.this.mBluetoothCommParameter.XCP_getRfCommMethod();
                BluetoothManager_noAck.this.sleepTime = BluetoothManager_noAck.this.mBluetoothCommParameter.XCP_getSleepTime();
                BluetoothManager_noAck.this.needPair = BluetoothManager_noAck.this.mBluetoothCommParameter.XCP_getNeedPair();
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "phone model=" + Build.MODEL + ",RfCommMethod=" + ((int) BluetoothManager_noAck.this.rfCommMethod) + ",sleepTime=" + ((int) BluetoothManager_noAck.this.sleepTime) + ",needPair=" + ((int) BluetoothManager_noAck.this.needPair));
            } else {
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "load par from FileSystem successful");
                BluetoothManager_noAck.this.rfCommMethod = bluetoothCommParamLoadBluetoothCommParameterFromFileSystem.XCP_getRfCommMethod();
                BluetoothManager_noAck.this.sleepTime = bluetoothCommParamLoadBluetoothCommParameterFromFileSystem.XCP_getSleepTime();
                BluetoothManager_noAck.this.needPair = bluetoothCommParamLoadBluetoothCommParameterFromFileSystem.XCP_getNeedPair();
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "phone model=" + Build.MODEL + ",RfCommMethod=" + ((int) BluetoothManager_noAck.this.rfCommMethod) + ",sleepTime=" + ((int) BluetoothManager_noAck.this.sleepTime) + ",needPair=" + ((int) BluetoothManager_noAck.this.needPair));
            }
            if (BluetoothManager_noAck.isTestMode) {
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "isTestMode-user parameter:needPair=" + ((int) BluetoothManager_noAck.TestMode_needPair) + ",rfCommMethod=" + ((int) BluetoothManager_noAck.TestMode_RfCommMethodNum) + ",sleepTime=" + ((int) BluetoothManager_noAck.TestMode_SleepTime));
                BluetoothManager_noAck.this.needPair = BluetoothManager_noAck.TestMode_needPair;
                BluetoothManager_noAck.this.rfCommMethod = BluetoothManager_noAck.TestMode_RfCommMethodNum;
                BluetoothManager_noAck.this.sleepTime = BluetoothManager_noAck.TestMode_SleepTime;
            } else {
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "is not in TestMode");
            }
            BluetoothManager_noAck.isTestMode = false;
            BluetoothManager_noAck.TestMode_needPair = BluetoothManager_noAck.this.needPair;
            BluetoothManager_noAck.TestMode_SleepTime = BluetoothManager_noAck.this.sleepTime;
            BluetoothManager_noAck.TestMode_RfCommMethodNum = BluetoothManager_noAck.this.rfCommMethod;
            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "Build.VERSION.SDK_INT=" + Build.VERSION.SDK_INT);
            try {
                if (BluetoothManager_noAck.this.rfCommMethod == 1) {
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "RfCommMethod=1,phone model=" + Build.MODEL);
                    this.RfCommMethodFlag1 = 1;
                    bluetoothSocketCreateRfcommSocketToServiceRecord = ClsUtils.createInsecureRfcommSocketToServiceRecord(bluetoothDevice.getClass(), bluetoothDevice, BluetoothManager_noAck.SPP_UUID);
                } else if (BluetoothManager_noAck.this.rfCommMethod == 2) {
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "RfCommMethod=2,phone model=" + Build.MODEL);
                    this.RfCommMethodFlag2 = 1;
                    bluetoothSocketCreateRfcommSocketToServiceRecord = ClsUtils.createInsecureRfcommSocket(bluetoothDevice.getClass(), bluetoothDevice, 6);
                } else if (BluetoothManager_noAck.this.rfCommMethod == 3) {
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "RfCommMethod=3,phone model=" + Build.MODEL);
                    this.RfCommMethodFlag3 = 1;
                    bluetoothSocketCreateRfcommSocketToServiceRecord = bluetoothDevice.createRfcommSocketToServiceRecord(BluetoothManager_noAck.SPP_UUID);
                } else {
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "RfCommMethod is default,phone model=" + Build.MODEL);
                    this.RfCommMethodFlag3 = 1;
                    BluetoothManager_noAck.this.rfCommMethod = (short) 3;
                    bluetoothSocketCreateRfcommSocketToServiceRecord = bluetoothDevice.createRfcommSocketToServiceRecord(BluetoothManager_noAck.SPP_UUID);
                }
            } catch (IOException e11) {
                BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "create() failed", e11);
                bluetoothSocketCreateRfcommSocketToServiceRecord = null;
                this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            } catch (IllegalAccessException e12) {
                BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "IllegalAccessException-", e12);
                e12.printStackTrace();
                bluetoothSocketCreateRfcommSocketToServiceRecord = null;
                this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            } catch (IllegalArgumentException e13) {
                BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "IllegalArgumentException-", e13);
                e13.printStackTrace();
                bluetoothSocketCreateRfcommSocketToServiceRecord = null;
                this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            } catch (NoSuchMethodException e14) {
                BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "NoSuchMethodException-", e14);
                e14.printStackTrace();
                bluetoothSocketCreateRfcommSocketToServiceRecord = null;
                this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            } catch (InvocationTargetException e15) {
                BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "InvocationTargetException-", e15);
                e15.printStackTrace();
                bluetoothSocketCreateRfcommSocketToServiceRecord = null;
                this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            }
            this.mmSocket = bluetoothSocketCreateRfcommSocketToServiceRecord;
        }

        public void cancel() throws InterruptedException, IOException {
            boolean zTryLock;
            try {
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "SetupConnectionThread--cancel()");
                if (BluetoothManager_noAck.readBlockFlag) {
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "SetupConnectionThread--cancel()--readBlockFlag=" + BluetoothManager_noAck.readBlockFlag);
                    BluetoothSocket bluetoothSocket = this.mmSocket;
                    if (bluetoothSocket != null) {
                        bluetoothSocket.close();
                        this.mmSocket = null;
                        return;
                    }
                    return;
                }
                try {
                    zTryLock = BluetoothManager_noAck.this.msocketLock.tryLock(1L, TimeUnit.SECONDS);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                    zTryLock = false;
                }
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "SetupConnectionThread--cancel()--get socketObjectLock");
                BluetoothSocket bluetoothSocket2 = this.mmSocket;
                if (bluetoothSocket2 != null) {
                    bluetoothSocket2.close();
                    this.mmSocket = null;
                }
                if (zTryLock) {
                    BluetoothManager_noAck.this.msocketLock.unlock();
                }
            } catch (IOException e12) {
                BluetoothLog.m114695e(BluetoothManager_noAck.DEBUG_TAG, "unable to close socket,socket during connection failure", e12);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class UnpackDataThread extends Thread {
        private UnpackDataThread() {
        }

        public /* synthetic */ UnpackDataThread(BluetoothManager_noAck bluetoothManager_noAck, UnpackDataThread unpackDataThread) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            BluetoothManager_noAck.this.mUnpackDataHandler = new Handler() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.UnpackDataThread.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "UnpackDataThread handleMessage data len=:" + message.arg1);
                    if (message.what == 2) {
                        byte[] bArr = (byte[]) message.obj;
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "data len=" + bArr.length);
                        try {
                            BluetoothManager_noAck.this.UnPackBluetoothFrame(bArr, bArr.length);
                        } catch (FrameParseException e11) {
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, e11.toString());
                            if (BluetoothManager_noAck.mCtrlHandler != null) {
                                Message messageObtainMessage = BluetoothManager_noAck.mCtrlHandler.obtainMessage();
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
    public class WaitDataTimeoutTask extends TimerTask {
        private WaitDataTimeoutTask() {
        }

        public /* synthetic */ WaitDataTimeoutTask(BluetoothManager_noAck bluetoothManager_noAck, WaitDataTimeoutTask waitDataTimeoutTask) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            synchronized (BluetoothManager_noAck.this.reconnectObjectLock) {
                try {
                    BluetoothManager_noAck.this.mSendingLock.lock();
                    if (BluetoothManager_noAck.mCtrlHandler != null) {
                        Message messageObtainMessage = BluetoothManager_noAck.mCtrlHandler.obtainMessage();
                        messageObtainMessage.arg1 = 14;
                        messageObtainMessage.obj = null;
                        messageObtainMessage.sendToTarget();
                    }
                    BluetoothManager_noAck.this.mSendingLock.unlock();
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
            synchronized (BluetoothManager_noAck.this.btaObjectLock) {
                try {
                    if (message.what == 1) {
                        BluetoothManager_noAck.this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
                        BluetoothManager_noAck.this.btaObjectLock.notify();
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
            synchronized (BluetoothManager_noAck.this.btSearchObjectLock) {
                try {
                    if (message.what == 1 && BluetoothManager_noAck.this.sDeviceSearchListener != null) {
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "complete search because stopDiscovery or timeout");
                        if (!BluetoothManager_noAck.this.isSearchComplete) {
                            BluetoothManager_noAck.this.sDeviceSearchListener.discoverComplete();
                            BluetoothManager_noAck.this.isSearchComplete = true;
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

    /* JADX WARN: Removed duplicated region for block: B:32:0x0088 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002b, B:16:0x0033, B:18:0x003b, B:19:0x004b, B:21:0x004f, B:22:0x005f, B:24:0x0063, B:25:0x0068, B:29:0x0082, B:28:0x006d, B:30:0x0084, B:32:0x0088, B:34:0x008f, B:38:0x0097, B:40:0x009b, B:42:0x00aa, B:44:0x00c5, B:48:0x00e2, B:46:0x00cf, B:47:0x00d9, B:41:0x00a1, B:37:0x0094, B:15:0x0030), top: B:59:0x0001, inners: #1, #2, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002b, B:16:0x0033, B:18:0x003b, B:19:0x004b, B:21:0x004f, B:22:0x005f, B:24:0x0063, B:25:0x0068, B:29:0x0082, B:28:0x006d, B:30:0x0084, B:32:0x0088, B:34:0x008f, B:38:0x0097, B:40:0x009b, B:42:0x00aa, B:44:0x00c5, B:48:0x00e2, B:46:0x00cf, B:47:0x00d9, B:41:0x00a1, B:37:0x0094, B:15:0x0030), top: B:59:0x0001, inners: #1, #2, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002b, B:16:0x0033, B:18:0x003b, B:19:0x004b, B:21:0x004f, B:22:0x005f, B:24:0x0063, B:25:0x0068, B:29:0x0082, B:28:0x006d, B:30:0x0084, B:32:0x0088, B:34:0x008f, B:38:0x0097, B:40:0x009b, B:42:0x00aa, B:44:0x00c5, B:48:0x00e2, B:46:0x00cf, B:47:0x00d9, B:41:0x00a1, B:37:0x0094, B:15:0x0030), top: B:59:0x0001, inners: #1, #2, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void closeResourceForReconnect() {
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

    public static synchronized BluetoothManager_noAck getInstance(Context context) {
        try {
            BluetoothLog.m114698w(DEBUG_TAG, "getInstance(Context ctx) begin!Context=" + context);
            Log.w(DEBUG_TAG, "BluetoothManager version=" + libManagerVersion);
            BluetoothManager_noAck bluetoothManager_noAck = mBtCommManager;
            if (bluetoothManager_noAck == null) {
                BluetoothLog.m114698w(DEBUG_TAG, "mBtCommManager == null, creat a new mBtCommManager!");
                mBtCommManager = new BluetoothManager_noAck(context);
            } else if (context != bluetoothManager_noAck.getContext()) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02ea A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #20 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:11:0x0035, B:15:0x004f, B:17:0x006f, B:20:0x008b, B:22:0x00a1, B:24:0x00c0, B:28:0x00c8, B:29:0x00d7, B:31:0x00df, B:32:0x00e8, B:36:0x0103, B:34:0x00f0, B:35:0x00fa, B:39:0x010d, B:40:0x0117, B:44:0x0132, B:46:0x0139, B:42:0x011f, B:43:0x0129, B:53:0x0144, B:56:0x015a, B:27:0x00c5, B:59:0x0170, B:61:0x0178, B:62:0x0186, B:63:0x01b1, B:64:0x01ba, B:66:0x01d7, B:70:0x01f4, B:71:0x021c, B:72:0x0225, B:77:0x022c, B:78:0x023d, B:82:0x0258, B:80:0x0245, B:81:0x024f, B:85:0x0264, B:86:0x0275, B:90:0x0290, B:88:0x027d, B:89:0x0287, B:93:0x029c, B:94:0x02cb, B:98:0x02e6, B:100:0x02ea, B:102:0x0312, B:106:0x031a, B:105:0x0317, B:109:0x0332, B:111:0x034d, B:113:0x035c, B:117:0x0379, B:119:0x0382, B:120:0x0396, B:124:0x03b0, B:123:0x039b, B:125:0x03b2, B:115:0x0366, B:116:0x0370, B:112:0x0353, B:96:0x02d3, B:97:0x02dd, B:68:0x01e1, B:69:0x01eb, B:137:0x03d0, B:140:0x03e8, B:145:0x0402, B:12:0x0036, B:13:0x004d), top: B:156:0x0001, inners: #1, #4, #6, #14, #21, #24, #25, #24, #23, #22, #21, #20, #19, #18, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0332 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #20 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:11:0x0035, B:15:0x004f, B:17:0x006f, B:20:0x008b, B:22:0x00a1, B:24:0x00c0, B:28:0x00c8, B:29:0x00d7, B:31:0x00df, B:32:0x00e8, B:36:0x0103, B:34:0x00f0, B:35:0x00fa, B:39:0x010d, B:40:0x0117, B:44:0x0132, B:46:0x0139, B:42:0x011f, B:43:0x0129, B:53:0x0144, B:56:0x015a, B:27:0x00c5, B:59:0x0170, B:61:0x0178, B:62:0x0186, B:63:0x01b1, B:64:0x01ba, B:66:0x01d7, B:70:0x01f4, B:71:0x021c, B:72:0x0225, B:77:0x022c, B:78:0x023d, B:82:0x0258, B:80:0x0245, B:81:0x024f, B:85:0x0264, B:86:0x0275, B:90:0x0290, B:88:0x027d, B:89:0x0287, B:93:0x029c, B:94:0x02cb, B:98:0x02e6, B:100:0x02ea, B:102:0x0312, B:106:0x031a, B:105:0x0317, B:109:0x0332, B:111:0x034d, B:113:0x035c, B:117:0x0379, B:119:0x0382, B:120:0x0396, B:124:0x03b0, B:123:0x039b, B:125:0x03b2, B:115:0x0366, B:116:0x0370, B:112:0x0353, B:96:0x02d3, B:97:0x02dd, B:68:0x01e1, B:69:0x01eb, B:137:0x03d0, B:140:0x03e8, B:145:0x0402, B:12:0x0036, B:13:0x004d), top: B:156:0x0001, inners: #1, #4, #6, #14, #21, #24, #25, #24, #23, #22, #21, #20, #19, #18, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0178 A[Catch: all -> 0x0012, TryCatch #20 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:11:0x0035, B:15:0x004f, B:17:0x006f, B:20:0x008b, B:22:0x00a1, B:24:0x00c0, B:28:0x00c8, B:29:0x00d7, B:31:0x00df, B:32:0x00e8, B:36:0x0103, B:34:0x00f0, B:35:0x00fa, B:39:0x010d, B:40:0x0117, B:44:0x0132, B:46:0x0139, B:42:0x011f, B:43:0x0129, B:53:0x0144, B:56:0x015a, B:27:0x00c5, B:59:0x0170, B:61:0x0178, B:62:0x0186, B:63:0x01b1, B:64:0x01ba, B:66:0x01d7, B:70:0x01f4, B:71:0x021c, B:72:0x0225, B:77:0x022c, B:78:0x023d, B:82:0x0258, B:80:0x0245, B:81:0x024f, B:85:0x0264, B:86:0x0275, B:90:0x0290, B:88:0x027d, B:89:0x0287, B:93:0x029c, B:94:0x02cb, B:98:0x02e6, B:100:0x02ea, B:102:0x0312, B:106:0x031a, B:105:0x0317, B:109:0x0332, B:111:0x034d, B:113:0x035c, B:117:0x0379, B:119:0x0382, B:120:0x0396, B:124:0x03b0, B:123:0x039b, B:125:0x03b2, B:115:0x0366, B:116:0x0370, B:112:0x0353, B:96:0x02d3, B:97:0x02dd, B:68:0x01e1, B:69:0x01eb, B:137:0x03d0, B:140:0x03e8, B:145:0x0402, B:12:0x0036, B:13:0x004d), top: B:156:0x0001, inners: #1, #4, #6, #14, #21, #24, #25, #24, #23, #22, #21, #20, #19, #18, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029c A[Catch: all -> 0x0012, TRY_ENTER, TRY_LEAVE, TryCatch #20 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:11:0x0035, B:15:0x004f, B:17:0x006f, B:20:0x008b, B:22:0x00a1, B:24:0x00c0, B:28:0x00c8, B:29:0x00d7, B:31:0x00df, B:32:0x00e8, B:36:0x0103, B:34:0x00f0, B:35:0x00fa, B:39:0x010d, B:40:0x0117, B:44:0x0132, B:46:0x0139, B:42:0x011f, B:43:0x0129, B:53:0x0144, B:56:0x015a, B:27:0x00c5, B:59:0x0170, B:61:0x0178, B:62:0x0186, B:63:0x01b1, B:64:0x01ba, B:66:0x01d7, B:70:0x01f4, B:71:0x021c, B:72:0x0225, B:77:0x022c, B:78:0x023d, B:82:0x0258, B:80:0x0245, B:81:0x024f, B:85:0x0264, B:86:0x0275, B:90:0x0290, B:88:0x027d, B:89:0x0287, B:93:0x029c, B:94:0x02cb, B:98:0x02e6, B:100:0x02ea, B:102:0x0312, B:106:0x031a, B:105:0x0317, B:109:0x0332, B:111:0x034d, B:113:0x035c, B:117:0x0379, B:119:0x0382, B:120:0x0396, B:124:0x03b0, B:123:0x039b, B:125:0x03b2, B:115:0x0366, B:116:0x0370, B:112:0x0353, B:96:0x02d3, B:97:0x02dd, B:68:0x01e1, B:69:0x01eb, B:137:0x03d0, B:140:0x03e8, B:145:0x0402, B:12:0x0036, B:13:0x004d), top: B:156:0x0001, inners: #1, #4, #6, #14, #21, #24, #25, #24, #23, #22, #21, #20, #19, #18, #17 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized int openDeviceForReconnect(String str) {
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
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.12
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() throws InterruptedException, IOException {
                                        BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                        BluetoothManager_noAck.this.mSetupThreadCancelCondition.open();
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

    /* JADX WARN: Removed duplicated region for block: B:40:0x009e A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d6 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dc A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011d A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0126 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0144 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void closeDevice() {
        ExchangeThread exchangeThread;
        HandlerThread handlerThread;
        L_landiDownload l_landiDownload;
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
        if (this.downloadFlag && (l_landiDownload = this.landi_download) != null) {
            l_landiDownload.downloadEnd();
        }
        Timer timer = this.mWaitDataTimeoutTimer;
        if (timer != null) {
            timer.cancel();
            this.mWaitDataTimeoutTimer = null;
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
                this.downloadFlag = false;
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
                this.downloadFlag = false;
                this.needWaitDataTimeout = true;
            }
            this.commMode = -1;
            this.isExchanging = false;
            this.mDeviceState_temp = -1;
            this.isreconnectOpen = false;
            btDeviceCmp = null;
            this.downloadFlag = false;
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

    /* JADX WARN: Removed duplicated region for block: B:40:0x009e A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d6 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dc A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011d A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0126 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0144 A[Catch: all -> 0x001a, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:21:0x0043, B:23:0x0048, B:24:0x004d, B:26:0x0051, B:27:0x0061, B:29:0x0065, B:30:0x0075, B:32:0x0079, B:33:0x007e, B:37:0x0098, B:36:0x0083, B:38:0x009a, B:40:0x009e, B:41:0x00a3, B:43:0x00b4, B:46:0x00c5, B:50:0x00cd, B:52:0x00d6, B:54:0x00e5, B:56:0x0100, B:60:0x011d, B:62:0x0126, B:63:0x0133, B:65:0x0144, B:66:0x0154, B:71:0x018c, B:74:0x0191, B:75:0x0194, B:58:0x010a, B:59:0x0114, B:53:0x00dc, B:49:0x00ca, B:44:0x00bc, B:15:0x0032), top: B:84:0x0001, inners: #1, #2, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void closeResource() {
        ExchangeThread exchangeThread;
        HandlerThread handlerThread;
        L_landiDownload l_landiDownload;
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
        if (this.downloadFlag && (l_landiDownload = this.landi_download) != null) {
            l_landiDownload.downloadEnd();
        }
        Timer timer = this.mWaitDataTimeoutTimer;
        if (timer != null) {
            timer.cancel();
            this.mWaitDataTimeoutTimer = null;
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
                this.downloadFlag = false;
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
                this.downloadFlag = false;
                this.needWaitDataTimeout = true;
            }
            this.commMode = -1;
            this.isExchanging = false;
            this.mDeviceState_temp = -1;
            this.isreconnectOpen = false;
            btDeviceCmp = null;
            this.downloadFlag = false;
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
    public void downLoad(String str, DownloadCallback downloadCallback, String str2) throws IOException {
        this.dlCallback_temp = downloadCallback;
        if (!this.mOpenState) {
            BluetoothLog.m114694e(DEBUG_TAG, "downLoad-1-: Device is not open");
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.21
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager_noAck.this.dlCallback_temp != null) {
                        BluetoothManager_noAck.this.dlCallback_temp.onDownloadError(-6);
                    }
                }
            }.start();
            return;
        }
        if (this.downloadFlag) {
            BluetoothLog.m114694e(DEBUG_TAG, "downLoad-2-: is downloading state,you cann't download again");
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.22
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager_noAck.this.dlCallback_temp != null) {
                        BluetoothManager_noAck.this.dlCallback_temp.onDownloadError(-7);
                    }
                }
            }.start();
            return;
        }
        this.downloadFlag = true;
        L_landiDownload l_landiDownload = new L_landiDownload(this.mBluetoothSocket, str);
        this.landi_download = l_landiDownload;
        int iDownLoad = l_landiDownload.downLoad(str, downloadCallback, str2);
        if (iDownLoad != 0) {
            L_BluetoothLog.m114704e(DEBUG_TAG, "landi_download.downLoad failed,ret=" + iDownLoad);
            if (iDownLoad == -8) {
                BluetoothLog.m114698w(DEBUG_TAG, "unknown error");
            } else if (iDownLoad == -7) {
                BluetoothLog.m114698w(DEBUG_TAG, "it is downloading currently, it can not download now.");
            } else if (iDownLoad == -5) {
                BluetoothLog.m114698w(DEBUG_TAG, "file transmit error");
            } else if (iDownLoad == -4) {
                BluetoothLog.m114698w(DEBUG_TAG, "Failed to operate the file");
            } else if (iDownLoad == -3) {
                BluetoothLog.m114698w(DEBUG_TAG, "file path error");
            } else if (iDownLoad == -2) {
                BluetoothLog.m114698w(DEBUG_TAG, "handshark error");
            } else if (iDownLoad != -1) {
                BluetoothLog.m114698w(DEBUG_TAG, "unknown error");
            } else {
                BluetoothLog.m114698w(DEBUG_TAG, "unsurpported file error");
            }
        } else {
            BluetoothLog.m114698w(DEBUG_TAG, "tmsSend successful");
        }
        setCloseNoWaitAclDisconnectBroadcast(true);
        closeResource();
        this.landi_download.downloadEnd();
        this.downloadFlag = false;
        this.landi_download = null;
    }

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
        this.mAckTimeout = ((list.size() / C34293a.f129747l) * 1000) + 1500;
        BluetoothLog.m114698w(DEBUG_TAG, "mAckTimeout = " + this.mAckTimeout);
        long j12 = this.mAckTimeout;
        if (j11 > j12) {
            this.mDataTimeout = j11;
        } else {
            this.mDataTimeout = j12;
        }
        if (this.needWaitDataTimeout && this.commMode == 0) {
            Timer timer = this.mWaitDataTimeoutTimer;
            WaitDataTimeoutTask waitDataTimeoutTask = null;
            if (timer != null) {
                timer.cancel();
                this.mWaitDataTimeoutTimer = null;
            }
            Timer timer2 = new Timer();
            this.mWaitDataTimeoutTimer = timer2;
            timer2.schedule(new WaitDataTimeoutTask(this, waitDataTimeoutTask), this.mDataTimeout);
        }
        CommData commData = new CommData((byte) 68, list);
        this.commdata = commData;
        exchangeData(commData);
        CommunicationCallBack communicationCallBack2 = this.mCallback;
        if (communicationCallBack2 != null) {
            communicationCallBack2.onSendOK();
        }
        setDeviceState(4);
        this.mSendingState = false;
        Log.d(DEBUG_TAG, "mSendingLock.unlock()");
        this.mSendingLock.unlock();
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
    public int getCommunicationMode() {
        return 0;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int openDevice(String str, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode, int i11, int i12) {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0582 A[Catch: all -> 0x0012, TryCatch #30 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007e, B:13:0x008e, B:14:0x0090, B:17:0x00a9, B:19:0x00af, B:22:0x00cb, B:24:0x00e2, B:26:0x0101, B:30:0x0109, B:31:0x0118, B:33:0x0120, B:34:0x0129, B:38:0x0144, B:36:0x0131, B:37:0x013b, B:41:0x014e, B:42:0x0158, B:46:0x0173, B:48:0x017a, B:44:0x0160, B:45:0x016a, B:55:0x0185, B:58:0x019b, B:29:0x0106, B:61:0x01b1, B:63:0x01b9, B:64:0x01c7, B:65:0x01f8, B:66:0x0201, B:68:0x021e, B:72:0x023b, B:73:0x0263, B:74:0x026c, B:79:0x0273, B:80:0x0284, B:84:0x029f, B:82:0x028c, B:83:0x0296, B:87:0x02ab, B:88:0x02bc, B:92:0x02d7, B:90:0x02c4, B:91:0x02ce, B:95:0x02e3, B:97:0x0317, B:177:0x0546, B:178:0x0563, B:182:0x057e, B:184:0x0582, B:186:0x0586, B:189:0x0599, B:190:0x05bf, B:194:0x05c7, B:193:0x05c4, B:197:0x05df, B:199:0x05fa, B:201:0x0609, B:205:0x0626, B:207:0x062f, B:208:0x0643, B:212:0x065d, B:211:0x0648, B:213:0x065f, B:217:0x0667, B:216:0x0664, B:203:0x0613, B:204:0x061d, B:200:0x0600, B:180:0x056b, B:181:0x0575, B:98:0x032f, B:100:0x0337, B:101:0x0339, B:103:0x0343, B:106:0x035e, B:108:0x037f, B:109:0x038e, B:112:0x03bf, B:114:0x03d2, B:116:0x03d7, B:117:0x03e8, B:118:0x03ed, B:122:0x0408, B:124:0x040c, B:126:0x041b, B:130:0x0438, B:132:0x043f, B:133:0x0444, B:137:0x045e, B:136:0x0449, B:138:0x0460, B:142:0x0468, B:141:0x0465, B:128:0x0425, B:129:0x042f, B:125:0x0412, B:120:0x03f5, B:121:0x03ff, B:145:0x0478, B:147:0x0488, B:148:0x0495, B:149:0x04a3, B:153:0x04be, B:155:0x04c2, B:157:0x04d1, B:161:0x04ee, B:163:0x04f5, B:164:0x04fa, B:168:0x0514, B:167:0x04ff, B:169:0x0516, B:173:0x051e, B:172:0x051b, B:159:0x04db, B:160:0x04e5, B:156:0x04c8, B:151:0x04ab, B:152:0x04b5, B:176:0x052e, B:70:0x0228, B:71:0x0232, B:229:0x0685, B:232:0x069d, B:237:0x06b7, B:15:0x0091, B:16:0x00a8), top: B:255:0x0001, inners: #1, #2, #14, #15, #19, #23, #29, #32, #33, #35, #37, #38, #39, #38, #37, #36, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05df A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #30 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007e, B:13:0x008e, B:14:0x0090, B:17:0x00a9, B:19:0x00af, B:22:0x00cb, B:24:0x00e2, B:26:0x0101, B:30:0x0109, B:31:0x0118, B:33:0x0120, B:34:0x0129, B:38:0x0144, B:36:0x0131, B:37:0x013b, B:41:0x014e, B:42:0x0158, B:46:0x0173, B:48:0x017a, B:44:0x0160, B:45:0x016a, B:55:0x0185, B:58:0x019b, B:29:0x0106, B:61:0x01b1, B:63:0x01b9, B:64:0x01c7, B:65:0x01f8, B:66:0x0201, B:68:0x021e, B:72:0x023b, B:73:0x0263, B:74:0x026c, B:79:0x0273, B:80:0x0284, B:84:0x029f, B:82:0x028c, B:83:0x0296, B:87:0x02ab, B:88:0x02bc, B:92:0x02d7, B:90:0x02c4, B:91:0x02ce, B:95:0x02e3, B:97:0x0317, B:177:0x0546, B:178:0x0563, B:182:0x057e, B:184:0x0582, B:186:0x0586, B:189:0x0599, B:190:0x05bf, B:194:0x05c7, B:193:0x05c4, B:197:0x05df, B:199:0x05fa, B:201:0x0609, B:205:0x0626, B:207:0x062f, B:208:0x0643, B:212:0x065d, B:211:0x0648, B:213:0x065f, B:217:0x0667, B:216:0x0664, B:203:0x0613, B:204:0x061d, B:200:0x0600, B:180:0x056b, B:181:0x0575, B:98:0x032f, B:100:0x0337, B:101:0x0339, B:103:0x0343, B:106:0x035e, B:108:0x037f, B:109:0x038e, B:112:0x03bf, B:114:0x03d2, B:116:0x03d7, B:117:0x03e8, B:118:0x03ed, B:122:0x0408, B:124:0x040c, B:126:0x041b, B:130:0x0438, B:132:0x043f, B:133:0x0444, B:137:0x045e, B:136:0x0449, B:138:0x0460, B:142:0x0468, B:141:0x0465, B:128:0x0425, B:129:0x042f, B:125:0x0412, B:120:0x03f5, B:121:0x03ff, B:145:0x0478, B:147:0x0488, B:148:0x0495, B:149:0x04a3, B:153:0x04be, B:155:0x04c2, B:157:0x04d1, B:161:0x04ee, B:163:0x04f5, B:164:0x04fa, B:168:0x0514, B:167:0x04ff, B:169:0x0516, B:173:0x051e, B:172:0x051b, B:159:0x04db, B:160:0x04e5, B:156:0x04c8, B:151:0x04ab, B:152:0x04b5, B:176:0x052e, B:70:0x0228, B:71:0x0232, B:229:0x0685, B:232:0x069d, B:237:0x06b7, B:15:0x0091, B:16:0x00a8), top: B:255:0x0001, inners: #1, #2, #14, #15, #19, #23, #29, #32, #33, #35, #37, #38, #39, #38, #37, #36, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x067c A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x067f A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x021e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b9 A[Catch: all -> 0x0012, TryCatch #30 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007e, B:13:0x008e, B:14:0x0090, B:17:0x00a9, B:19:0x00af, B:22:0x00cb, B:24:0x00e2, B:26:0x0101, B:30:0x0109, B:31:0x0118, B:33:0x0120, B:34:0x0129, B:38:0x0144, B:36:0x0131, B:37:0x013b, B:41:0x014e, B:42:0x0158, B:46:0x0173, B:48:0x017a, B:44:0x0160, B:45:0x016a, B:55:0x0185, B:58:0x019b, B:29:0x0106, B:61:0x01b1, B:63:0x01b9, B:64:0x01c7, B:65:0x01f8, B:66:0x0201, B:68:0x021e, B:72:0x023b, B:73:0x0263, B:74:0x026c, B:79:0x0273, B:80:0x0284, B:84:0x029f, B:82:0x028c, B:83:0x0296, B:87:0x02ab, B:88:0x02bc, B:92:0x02d7, B:90:0x02c4, B:91:0x02ce, B:95:0x02e3, B:97:0x0317, B:177:0x0546, B:178:0x0563, B:182:0x057e, B:184:0x0582, B:186:0x0586, B:189:0x0599, B:190:0x05bf, B:194:0x05c7, B:193:0x05c4, B:197:0x05df, B:199:0x05fa, B:201:0x0609, B:205:0x0626, B:207:0x062f, B:208:0x0643, B:212:0x065d, B:211:0x0648, B:213:0x065f, B:217:0x0667, B:216:0x0664, B:203:0x0613, B:204:0x061d, B:200:0x0600, B:180:0x056b, B:181:0x0575, B:98:0x032f, B:100:0x0337, B:101:0x0339, B:103:0x0343, B:106:0x035e, B:108:0x037f, B:109:0x038e, B:112:0x03bf, B:114:0x03d2, B:116:0x03d7, B:117:0x03e8, B:118:0x03ed, B:122:0x0408, B:124:0x040c, B:126:0x041b, B:130:0x0438, B:132:0x043f, B:133:0x0444, B:137:0x045e, B:136:0x0449, B:138:0x0460, B:142:0x0468, B:141:0x0465, B:128:0x0425, B:129:0x042f, B:125:0x0412, B:120:0x03f5, B:121:0x03ff, B:145:0x0478, B:147:0x0488, B:148:0x0495, B:149:0x04a3, B:153:0x04be, B:155:0x04c2, B:157:0x04d1, B:161:0x04ee, B:163:0x04f5, B:164:0x04fa, B:168:0x0514, B:167:0x04ff, B:169:0x0516, B:173:0x051e, B:172:0x051b, B:159:0x04db, B:160:0x04e5, B:156:0x04c8, B:151:0x04ab, B:152:0x04b5, B:176:0x052e, B:70:0x0228, B:71:0x0232, B:229:0x0685, B:232:0x069d, B:237:0x06b7, B:15:0x0091, B:16:0x00a8), top: B:255:0x0001, inners: #1, #2, #14, #15, #19, #23, #29, #32, #33, #35, #37, #38, #39, #38, #37, #36, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02e3 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #30 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007e, B:13:0x008e, B:14:0x0090, B:17:0x00a9, B:19:0x00af, B:22:0x00cb, B:24:0x00e2, B:26:0x0101, B:30:0x0109, B:31:0x0118, B:33:0x0120, B:34:0x0129, B:38:0x0144, B:36:0x0131, B:37:0x013b, B:41:0x014e, B:42:0x0158, B:46:0x0173, B:48:0x017a, B:44:0x0160, B:45:0x016a, B:55:0x0185, B:58:0x019b, B:29:0x0106, B:61:0x01b1, B:63:0x01b9, B:64:0x01c7, B:65:0x01f8, B:66:0x0201, B:68:0x021e, B:72:0x023b, B:73:0x0263, B:74:0x026c, B:79:0x0273, B:80:0x0284, B:84:0x029f, B:82:0x028c, B:83:0x0296, B:87:0x02ab, B:88:0x02bc, B:92:0x02d7, B:90:0x02c4, B:91:0x02ce, B:95:0x02e3, B:97:0x0317, B:177:0x0546, B:178:0x0563, B:182:0x057e, B:184:0x0582, B:186:0x0586, B:189:0x0599, B:190:0x05bf, B:194:0x05c7, B:193:0x05c4, B:197:0x05df, B:199:0x05fa, B:201:0x0609, B:205:0x0626, B:207:0x062f, B:208:0x0643, B:212:0x065d, B:211:0x0648, B:213:0x065f, B:217:0x0667, B:216:0x0664, B:203:0x0613, B:204:0x061d, B:200:0x0600, B:180:0x056b, B:181:0x0575, B:98:0x032f, B:100:0x0337, B:101:0x0339, B:103:0x0343, B:106:0x035e, B:108:0x037f, B:109:0x038e, B:112:0x03bf, B:114:0x03d2, B:116:0x03d7, B:117:0x03e8, B:118:0x03ed, B:122:0x0408, B:124:0x040c, B:126:0x041b, B:130:0x0438, B:132:0x043f, B:133:0x0444, B:137:0x045e, B:136:0x0449, B:138:0x0460, B:142:0x0468, B:141:0x0465, B:128:0x0425, B:129:0x042f, B:125:0x0412, B:120:0x03f5, B:121:0x03ff, B:145:0x0478, B:147:0x0488, B:148:0x0495, B:149:0x04a3, B:153:0x04be, B:155:0x04c2, B:157:0x04d1, B:161:0x04ee, B:163:0x04f5, B:164:0x04fa, B:168:0x0514, B:167:0x04ff, B:169:0x0516, B:173:0x051e, B:172:0x051b, B:159:0x04db, B:160:0x04e5, B:156:0x04c8, B:151:0x04ab, B:152:0x04b5, B:176:0x052e, B:70:0x0228, B:71:0x0232, B:229:0x0685, B:232:0x069d, B:237:0x06b7, B:15:0x0091, B:16:0x00a8), top: B:255:0x0001, inners: #1, #2, #14, #15, #19, #23, #29, #32, #33, #35, #37, #38, #39, #38, #37, #36, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0317 A[Catch: all -> 0x0012, TryCatch #30 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007e, B:13:0x008e, B:14:0x0090, B:17:0x00a9, B:19:0x00af, B:22:0x00cb, B:24:0x00e2, B:26:0x0101, B:30:0x0109, B:31:0x0118, B:33:0x0120, B:34:0x0129, B:38:0x0144, B:36:0x0131, B:37:0x013b, B:41:0x014e, B:42:0x0158, B:46:0x0173, B:48:0x017a, B:44:0x0160, B:45:0x016a, B:55:0x0185, B:58:0x019b, B:29:0x0106, B:61:0x01b1, B:63:0x01b9, B:64:0x01c7, B:65:0x01f8, B:66:0x0201, B:68:0x021e, B:72:0x023b, B:73:0x0263, B:74:0x026c, B:79:0x0273, B:80:0x0284, B:84:0x029f, B:82:0x028c, B:83:0x0296, B:87:0x02ab, B:88:0x02bc, B:92:0x02d7, B:90:0x02c4, B:91:0x02ce, B:95:0x02e3, B:97:0x0317, B:177:0x0546, B:178:0x0563, B:182:0x057e, B:184:0x0582, B:186:0x0586, B:189:0x0599, B:190:0x05bf, B:194:0x05c7, B:193:0x05c4, B:197:0x05df, B:199:0x05fa, B:201:0x0609, B:205:0x0626, B:207:0x062f, B:208:0x0643, B:212:0x065d, B:211:0x0648, B:213:0x065f, B:217:0x0667, B:216:0x0664, B:203:0x0613, B:204:0x061d, B:200:0x0600, B:180:0x056b, B:181:0x0575, B:98:0x032f, B:100:0x0337, B:101:0x0339, B:103:0x0343, B:106:0x035e, B:108:0x037f, B:109:0x038e, B:112:0x03bf, B:114:0x03d2, B:116:0x03d7, B:117:0x03e8, B:118:0x03ed, B:122:0x0408, B:124:0x040c, B:126:0x041b, B:130:0x0438, B:132:0x043f, B:133:0x0444, B:137:0x045e, B:136:0x0449, B:138:0x0460, B:142:0x0468, B:141:0x0465, B:128:0x0425, B:129:0x042f, B:125:0x0412, B:120:0x03f5, B:121:0x03ff, B:145:0x0478, B:147:0x0488, B:148:0x0495, B:149:0x04a3, B:153:0x04be, B:155:0x04c2, B:157:0x04d1, B:161:0x04ee, B:163:0x04f5, B:164:0x04fa, B:168:0x0514, B:167:0x04ff, B:169:0x0516, B:173:0x051e, B:172:0x051b, B:159:0x04db, B:160:0x04e5, B:156:0x04c8, B:151:0x04ab, B:152:0x04b5, B:176:0x052e, B:70:0x0228, B:71:0x0232, B:229:0x0685, B:232:0x069d, B:237:0x06b7, B:15:0x0091, B:16:0x00a8), top: B:255:0x0001, inners: #1, #2, #14, #15, #19, #23, #29, #32, #33, #35, #37, #38, #39, #38, #37, #36, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x032f A[Catch: all -> 0x0012, TryCatch #30 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007e, B:13:0x008e, B:14:0x0090, B:17:0x00a9, B:19:0x00af, B:22:0x00cb, B:24:0x00e2, B:26:0x0101, B:30:0x0109, B:31:0x0118, B:33:0x0120, B:34:0x0129, B:38:0x0144, B:36:0x0131, B:37:0x013b, B:41:0x014e, B:42:0x0158, B:46:0x0173, B:48:0x017a, B:44:0x0160, B:45:0x016a, B:55:0x0185, B:58:0x019b, B:29:0x0106, B:61:0x01b1, B:63:0x01b9, B:64:0x01c7, B:65:0x01f8, B:66:0x0201, B:68:0x021e, B:72:0x023b, B:73:0x0263, B:74:0x026c, B:79:0x0273, B:80:0x0284, B:84:0x029f, B:82:0x028c, B:83:0x0296, B:87:0x02ab, B:88:0x02bc, B:92:0x02d7, B:90:0x02c4, B:91:0x02ce, B:95:0x02e3, B:97:0x0317, B:177:0x0546, B:178:0x0563, B:182:0x057e, B:184:0x0582, B:186:0x0586, B:189:0x0599, B:190:0x05bf, B:194:0x05c7, B:193:0x05c4, B:197:0x05df, B:199:0x05fa, B:201:0x0609, B:205:0x0626, B:207:0x062f, B:208:0x0643, B:212:0x065d, B:211:0x0648, B:213:0x065f, B:217:0x0667, B:216:0x0664, B:203:0x0613, B:204:0x061d, B:200:0x0600, B:180:0x056b, B:181:0x0575, B:98:0x032f, B:100:0x0337, B:101:0x0339, B:103:0x0343, B:106:0x035e, B:108:0x037f, B:109:0x038e, B:112:0x03bf, B:114:0x03d2, B:116:0x03d7, B:117:0x03e8, B:118:0x03ed, B:122:0x0408, B:124:0x040c, B:126:0x041b, B:130:0x0438, B:132:0x043f, B:133:0x0444, B:137:0x045e, B:136:0x0449, B:138:0x0460, B:142:0x0468, B:141:0x0465, B:128:0x0425, B:129:0x042f, B:125:0x0412, B:120:0x03f5, B:121:0x03ff, B:145:0x0478, B:147:0x0488, B:148:0x0495, B:149:0x04a3, B:153:0x04be, B:155:0x04c2, B:157:0x04d1, B:161:0x04ee, B:163:0x04f5, B:164:0x04fa, B:168:0x0514, B:167:0x04ff, B:169:0x0516, B:173:0x051e, B:172:0x051b, B:159:0x04db, B:160:0x04e5, B:156:0x04c8, B:151:0x04ab, B:152:0x04b5, B:176:0x052e, B:70:0x0228, B:71:0x0232, B:229:0x0685, B:232:0x069d, B:237:0x06b7, B:15:0x0091, B:16:0x00a8), top: B:255:0x0001, inners: #1, #2, #14, #15, #19, #23, #29, #32, #33, #35, #37, #38, #39, #38, #37, #36, #34, #33, #32, #31, #30, #29 }] */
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
                                        new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.9
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() throws InterruptedException, IOException {
                                                BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                                BluetoothManager_noAck.this.mSetupThreadCancelCondition.open();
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[Catch: all -> 0x0026, TRY_ENTER, TryCatch #5 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0016, B:11:0x001c, B:15:0x0029, B:17:0x002f, B:18:0x0039, B:19:0x0042, B:24:0x0057, B:25:0x0061, B:27:0x0067, B:29:0x0071, B:31:0x0090, B:35:0x0098, B:36:0x00a7, B:38:0x00b0, B:39:0x00b9, B:43:0x00d4, B:41:0x00c1, B:42:0x00cb, B:46:0x00d9, B:47:0x00e8, B:51:0x0103, B:49:0x00f0, B:50:0x00fa, B:60:0x0119, B:57:0x010b, B:34:0x0095, B:63:0x012a, B:65:0x0132, B:66:0x0140, B:70:0x015b, B:72:0x018a, B:76:0x0192, B:79:0x01ae, B:81:0x01b2, B:82:0x01c2, B:84:0x01d9, B:86:0x01e6, B:88:0x01f0, B:90:0x01f6, B:91:0x0200, B:75:0x018f, B:101:0x021a, B:98:0x020f, B:68:0x0148, B:69:0x0152, B:104:0x0228, B:105:0x0256), top: B:111:0x0001, inners: #6, #8, #10, #11, #13, #16, #17, #16, #15, #14, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0132 A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #5 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0016, B:11:0x001c, B:15:0x0029, B:17:0x002f, B:18:0x0039, B:19:0x0042, B:24:0x0057, B:25:0x0061, B:27:0x0067, B:29:0x0071, B:31:0x0090, B:35:0x0098, B:36:0x00a7, B:38:0x00b0, B:39:0x00b9, B:43:0x00d4, B:41:0x00c1, B:42:0x00cb, B:46:0x00d9, B:47:0x00e8, B:51:0x0103, B:49:0x00f0, B:50:0x00fa, B:60:0x0119, B:57:0x010b, B:34:0x0095, B:63:0x012a, B:65:0x0132, B:66:0x0140, B:70:0x015b, B:72:0x018a, B:76:0x0192, B:79:0x01ae, B:81:0x01b2, B:82:0x01c2, B:84:0x01d9, B:86:0x01e6, B:88:0x01f0, B:90:0x01f6, B:91:0x0200, B:75:0x018f, B:101:0x021a, B:98:0x020f, B:68:0x0148, B:69:0x0152, B:104:0x0228, B:105:0x0256), top: B:111:0x0001, inners: #6, #8, #10, #11, #13, #16, #17, #16, #15, #14, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b2 A[Catch: all -> 0x0026, TryCatch #5 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0016, B:11:0x001c, B:15:0x0029, B:17:0x002f, B:18:0x0039, B:19:0x0042, B:24:0x0057, B:25:0x0061, B:27:0x0067, B:29:0x0071, B:31:0x0090, B:35:0x0098, B:36:0x00a7, B:38:0x00b0, B:39:0x00b9, B:43:0x00d4, B:41:0x00c1, B:42:0x00cb, B:46:0x00d9, B:47:0x00e8, B:51:0x0103, B:49:0x00f0, B:50:0x00fa, B:60:0x0119, B:57:0x010b, B:34:0x0095, B:63:0x012a, B:65:0x0132, B:66:0x0140, B:70:0x015b, B:72:0x018a, B:76:0x0192, B:79:0x01ae, B:81:0x01b2, B:82:0x01c2, B:84:0x01d9, B:86:0x01e6, B:88:0x01f0, B:90:0x01f6, B:91:0x0200, B:75:0x018f, B:101:0x021a, B:98:0x020f, B:68:0x0148, B:69:0x0152, B:104:0x0228, B:105:0x0256), top: B:111:0x0001, inners: #6, #8, #10, #11, #13, #16, #17, #16, #15, #14, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d9 A[Catch: all -> 0x0026, TryCatch #5 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0016, B:11:0x001c, B:15:0x0029, B:17:0x002f, B:18:0x0039, B:19:0x0042, B:24:0x0057, B:25:0x0061, B:27:0x0067, B:29:0x0071, B:31:0x0090, B:35:0x0098, B:36:0x00a7, B:38:0x00b0, B:39:0x00b9, B:43:0x00d4, B:41:0x00c1, B:42:0x00cb, B:46:0x00d9, B:47:0x00e8, B:51:0x0103, B:49:0x00f0, B:50:0x00fa, B:60:0x0119, B:57:0x010b, B:34:0x0095, B:63:0x012a, B:65:0x0132, B:66:0x0140, B:70:0x015b, B:72:0x018a, B:76:0x0192, B:79:0x01ae, B:81:0x01b2, B:82:0x01c2, B:84:0x01d9, B:86:0x01e6, B:88:0x01f0, B:90:0x01f6, B:91:0x0200, B:75:0x018f, B:101:0x021a, B:98:0x020f, B:68:0x0148, B:69:0x0152, B:104:0x0228, B:105:0x0256), top: B:111:0x0001, inners: #6, #8, #10, #11, #13, #16, #17, #16, #15, #14, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020b A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int startDiscovery(CommunicationManagerBase.DeviceSearchListener deviceSearchListener, long j11, Context context) {
        BluetoothAdapter bluetoothAdapter;
        Log.d(DEBUG_TAG, "startDiscovery() begin");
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
                        context2.unregisterReceiver(this.sReceiver);
                    } catch (IllegalArgumentException unused) {
                        BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--2--");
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
                Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
                this.bondedDevices = bondedDevices;
                for (BluetoothDevice bluetoothDevice : bondedDevices) {
                    BluetoothLog.m114698w(DEBUG_TAG, "bondedDevice:name=" + bluetoothDevice.getName() + ",address=" + bluetoothDevice.getAddress());
                }
                ScanTimeoutTask scanTimeoutTask = null;
                if (!this.mBluetoothAdapter.isEnabled()) {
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
                                    try {
                                        context3.unregisterReceiver(this.sReceiver);
                                    } catch (Exception unused9) {
                                        BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--6--");
                                    }
                                } catch (IllegalArgumentException unused10) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--4--");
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
            }
            this.btSearchHandler.obtainMessage(1).sendToTarget();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0524 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0078, B:13:0x0088, B:14:0x008a, B:17:0x00a3, B:19:0x00a9, B:22:0x00c5, B:24:0x00dc, B:26:0x00fb, B:30:0x0103, B:31:0x0112, B:33:0x011a, B:34:0x0123, B:38:0x013e, B:36:0x012b, B:37:0x0135, B:41:0x0148, B:42:0x0152, B:46:0x016d, B:48:0x0174, B:44:0x015a, B:45:0x0164, B:55:0x017f, B:58:0x0195, B:29:0x0100, B:61:0x01ab, B:63:0x01b3, B:64:0x01c1, B:65:0x01f2, B:66:0x01fb, B:68:0x0218, B:72:0x0235, B:73:0x025d, B:74:0x0266, B:79:0x026d, B:80:0x027e, B:84:0x0299, B:82:0x0286, B:83:0x0290, B:87:0x02a5, B:88:0x02b6, B:92:0x02d1, B:90:0x02be, B:91:0x02c8, B:95:0x02dd, B:97:0x0316, B:169:0x04ea, B:170:0x0505, B:174:0x0520, B:176:0x0524, B:178:0x0528, B:181:0x053b, B:182:0x0561, B:186:0x0569, B:185:0x0566, B:189:0x0581, B:191:0x059c, B:193:0x05ab, B:197:0x05c8, B:199:0x05d1, B:200:0x05e5, B:204:0x05ff, B:203:0x05ea, B:205:0x0601, B:209:0x0609, B:208:0x0606, B:195:0x05b5, B:196:0x05bf, B:192:0x05a2, B:172:0x050d, B:173:0x0517, B:98:0x032e, B:100:0x0336, B:101:0x0338, B:103:0x0342, B:106:0x035d, B:108:0x037d, B:109:0x038c, B:110:0x0391, B:114:0x03ac, B:116:0x03b0, B:118:0x03bf, B:122:0x03dc, B:124:0x03e3, B:125:0x03e8, B:129:0x0402, B:128:0x03ed, B:130:0x0404, B:134:0x040c, B:133:0x0409, B:120:0x03c9, B:121:0x03d3, B:117:0x03b6, B:112:0x0399, B:113:0x03a3, B:137:0x041c, B:139:0x042c, B:140:0x0439, B:141:0x0447, B:145:0x0462, B:147:0x0466, B:149:0x0475, B:153:0x0492, B:155:0x0499, B:156:0x049e, B:160:0x04b8, B:159:0x04a3, B:161:0x04ba, B:165:0x04c2, B:164:0x04bf, B:151:0x047f, B:152:0x0489, B:148:0x046c, B:143:0x044f, B:144:0x0459, B:168:0x04d2, B:70:0x0222, B:71:0x022c, B:221:0x0627, B:224:0x063f, B:229:0x0659, B:15:0x008b, B:16:0x00a2), top: B:247:0x0001, inners: #1, #5, #7, #15, #22, #25, #34, #35, #38, #37, #36, #35, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0581 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0078, B:13:0x0088, B:14:0x008a, B:17:0x00a3, B:19:0x00a9, B:22:0x00c5, B:24:0x00dc, B:26:0x00fb, B:30:0x0103, B:31:0x0112, B:33:0x011a, B:34:0x0123, B:38:0x013e, B:36:0x012b, B:37:0x0135, B:41:0x0148, B:42:0x0152, B:46:0x016d, B:48:0x0174, B:44:0x015a, B:45:0x0164, B:55:0x017f, B:58:0x0195, B:29:0x0100, B:61:0x01ab, B:63:0x01b3, B:64:0x01c1, B:65:0x01f2, B:66:0x01fb, B:68:0x0218, B:72:0x0235, B:73:0x025d, B:74:0x0266, B:79:0x026d, B:80:0x027e, B:84:0x0299, B:82:0x0286, B:83:0x0290, B:87:0x02a5, B:88:0x02b6, B:92:0x02d1, B:90:0x02be, B:91:0x02c8, B:95:0x02dd, B:97:0x0316, B:169:0x04ea, B:170:0x0505, B:174:0x0520, B:176:0x0524, B:178:0x0528, B:181:0x053b, B:182:0x0561, B:186:0x0569, B:185:0x0566, B:189:0x0581, B:191:0x059c, B:193:0x05ab, B:197:0x05c8, B:199:0x05d1, B:200:0x05e5, B:204:0x05ff, B:203:0x05ea, B:205:0x0601, B:209:0x0609, B:208:0x0606, B:195:0x05b5, B:196:0x05bf, B:192:0x05a2, B:172:0x050d, B:173:0x0517, B:98:0x032e, B:100:0x0336, B:101:0x0338, B:103:0x0342, B:106:0x035d, B:108:0x037d, B:109:0x038c, B:110:0x0391, B:114:0x03ac, B:116:0x03b0, B:118:0x03bf, B:122:0x03dc, B:124:0x03e3, B:125:0x03e8, B:129:0x0402, B:128:0x03ed, B:130:0x0404, B:134:0x040c, B:133:0x0409, B:120:0x03c9, B:121:0x03d3, B:117:0x03b6, B:112:0x0399, B:113:0x03a3, B:137:0x041c, B:139:0x042c, B:140:0x0439, B:141:0x0447, B:145:0x0462, B:147:0x0466, B:149:0x0475, B:153:0x0492, B:155:0x0499, B:156:0x049e, B:160:0x04b8, B:159:0x04a3, B:161:0x04ba, B:165:0x04c2, B:164:0x04bf, B:151:0x047f, B:152:0x0489, B:148:0x046c, B:143:0x044f, B:144:0x0459, B:168:0x04d2, B:70:0x0222, B:71:0x022c, B:221:0x0627, B:224:0x063f, B:229:0x0659, B:15:0x008b, B:16:0x00a2), top: B:247:0x0001, inners: #1, #5, #7, #15, #22, #25, #34, #35, #38, #37, #36, #35, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x061e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0621 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0218 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b3 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0078, B:13:0x0088, B:14:0x008a, B:17:0x00a3, B:19:0x00a9, B:22:0x00c5, B:24:0x00dc, B:26:0x00fb, B:30:0x0103, B:31:0x0112, B:33:0x011a, B:34:0x0123, B:38:0x013e, B:36:0x012b, B:37:0x0135, B:41:0x0148, B:42:0x0152, B:46:0x016d, B:48:0x0174, B:44:0x015a, B:45:0x0164, B:55:0x017f, B:58:0x0195, B:29:0x0100, B:61:0x01ab, B:63:0x01b3, B:64:0x01c1, B:65:0x01f2, B:66:0x01fb, B:68:0x0218, B:72:0x0235, B:73:0x025d, B:74:0x0266, B:79:0x026d, B:80:0x027e, B:84:0x0299, B:82:0x0286, B:83:0x0290, B:87:0x02a5, B:88:0x02b6, B:92:0x02d1, B:90:0x02be, B:91:0x02c8, B:95:0x02dd, B:97:0x0316, B:169:0x04ea, B:170:0x0505, B:174:0x0520, B:176:0x0524, B:178:0x0528, B:181:0x053b, B:182:0x0561, B:186:0x0569, B:185:0x0566, B:189:0x0581, B:191:0x059c, B:193:0x05ab, B:197:0x05c8, B:199:0x05d1, B:200:0x05e5, B:204:0x05ff, B:203:0x05ea, B:205:0x0601, B:209:0x0609, B:208:0x0606, B:195:0x05b5, B:196:0x05bf, B:192:0x05a2, B:172:0x050d, B:173:0x0517, B:98:0x032e, B:100:0x0336, B:101:0x0338, B:103:0x0342, B:106:0x035d, B:108:0x037d, B:109:0x038c, B:110:0x0391, B:114:0x03ac, B:116:0x03b0, B:118:0x03bf, B:122:0x03dc, B:124:0x03e3, B:125:0x03e8, B:129:0x0402, B:128:0x03ed, B:130:0x0404, B:134:0x040c, B:133:0x0409, B:120:0x03c9, B:121:0x03d3, B:117:0x03b6, B:112:0x0399, B:113:0x03a3, B:137:0x041c, B:139:0x042c, B:140:0x0439, B:141:0x0447, B:145:0x0462, B:147:0x0466, B:149:0x0475, B:153:0x0492, B:155:0x0499, B:156:0x049e, B:160:0x04b8, B:159:0x04a3, B:161:0x04ba, B:165:0x04c2, B:164:0x04bf, B:151:0x047f, B:152:0x0489, B:148:0x046c, B:143:0x044f, B:144:0x0459, B:168:0x04d2, B:70:0x0222, B:71:0x022c, B:221:0x0627, B:224:0x063f, B:229:0x0659, B:15:0x008b, B:16:0x00a2), top: B:247:0x0001, inners: #1, #5, #7, #15, #22, #25, #34, #35, #38, #37, #36, #35, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02dd A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0078, B:13:0x0088, B:14:0x008a, B:17:0x00a3, B:19:0x00a9, B:22:0x00c5, B:24:0x00dc, B:26:0x00fb, B:30:0x0103, B:31:0x0112, B:33:0x011a, B:34:0x0123, B:38:0x013e, B:36:0x012b, B:37:0x0135, B:41:0x0148, B:42:0x0152, B:46:0x016d, B:48:0x0174, B:44:0x015a, B:45:0x0164, B:55:0x017f, B:58:0x0195, B:29:0x0100, B:61:0x01ab, B:63:0x01b3, B:64:0x01c1, B:65:0x01f2, B:66:0x01fb, B:68:0x0218, B:72:0x0235, B:73:0x025d, B:74:0x0266, B:79:0x026d, B:80:0x027e, B:84:0x0299, B:82:0x0286, B:83:0x0290, B:87:0x02a5, B:88:0x02b6, B:92:0x02d1, B:90:0x02be, B:91:0x02c8, B:95:0x02dd, B:97:0x0316, B:169:0x04ea, B:170:0x0505, B:174:0x0520, B:176:0x0524, B:178:0x0528, B:181:0x053b, B:182:0x0561, B:186:0x0569, B:185:0x0566, B:189:0x0581, B:191:0x059c, B:193:0x05ab, B:197:0x05c8, B:199:0x05d1, B:200:0x05e5, B:204:0x05ff, B:203:0x05ea, B:205:0x0601, B:209:0x0609, B:208:0x0606, B:195:0x05b5, B:196:0x05bf, B:192:0x05a2, B:172:0x050d, B:173:0x0517, B:98:0x032e, B:100:0x0336, B:101:0x0338, B:103:0x0342, B:106:0x035d, B:108:0x037d, B:109:0x038c, B:110:0x0391, B:114:0x03ac, B:116:0x03b0, B:118:0x03bf, B:122:0x03dc, B:124:0x03e3, B:125:0x03e8, B:129:0x0402, B:128:0x03ed, B:130:0x0404, B:134:0x040c, B:133:0x0409, B:120:0x03c9, B:121:0x03d3, B:117:0x03b6, B:112:0x0399, B:113:0x03a3, B:137:0x041c, B:139:0x042c, B:140:0x0439, B:141:0x0447, B:145:0x0462, B:147:0x0466, B:149:0x0475, B:153:0x0492, B:155:0x0499, B:156:0x049e, B:160:0x04b8, B:159:0x04a3, B:161:0x04ba, B:165:0x04c2, B:164:0x04bf, B:151:0x047f, B:152:0x0489, B:148:0x046c, B:143:0x044f, B:144:0x0459, B:168:0x04d2, B:70:0x0222, B:71:0x022c, B:221:0x0627, B:224:0x063f, B:229:0x0659, B:15:0x008b, B:16:0x00a2), top: B:247:0x0001, inners: #1, #5, #7, #15, #22, #25, #34, #35, #38, #37, #36, #35, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0316 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0078, B:13:0x0088, B:14:0x008a, B:17:0x00a3, B:19:0x00a9, B:22:0x00c5, B:24:0x00dc, B:26:0x00fb, B:30:0x0103, B:31:0x0112, B:33:0x011a, B:34:0x0123, B:38:0x013e, B:36:0x012b, B:37:0x0135, B:41:0x0148, B:42:0x0152, B:46:0x016d, B:48:0x0174, B:44:0x015a, B:45:0x0164, B:55:0x017f, B:58:0x0195, B:29:0x0100, B:61:0x01ab, B:63:0x01b3, B:64:0x01c1, B:65:0x01f2, B:66:0x01fb, B:68:0x0218, B:72:0x0235, B:73:0x025d, B:74:0x0266, B:79:0x026d, B:80:0x027e, B:84:0x0299, B:82:0x0286, B:83:0x0290, B:87:0x02a5, B:88:0x02b6, B:92:0x02d1, B:90:0x02be, B:91:0x02c8, B:95:0x02dd, B:97:0x0316, B:169:0x04ea, B:170:0x0505, B:174:0x0520, B:176:0x0524, B:178:0x0528, B:181:0x053b, B:182:0x0561, B:186:0x0569, B:185:0x0566, B:189:0x0581, B:191:0x059c, B:193:0x05ab, B:197:0x05c8, B:199:0x05d1, B:200:0x05e5, B:204:0x05ff, B:203:0x05ea, B:205:0x0601, B:209:0x0609, B:208:0x0606, B:195:0x05b5, B:196:0x05bf, B:192:0x05a2, B:172:0x050d, B:173:0x0517, B:98:0x032e, B:100:0x0336, B:101:0x0338, B:103:0x0342, B:106:0x035d, B:108:0x037d, B:109:0x038c, B:110:0x0391, B:114:0x03ac, B:116:0x03b0, B:118:0x03bf, B:122:0x03dc, B:124:0x03e3, B:125:0x03e8, B:129:0x0402, B:128:0x03ed, B:130:0x0404, B:134:0x040c, B:133:0x0409, B:120:0x03c9, B:121:0x03d3, B:117:0x03b6, B:112:0x0399, B:113:0x03a3, B:137:0x041c, B:139:0x042c, B:140:0x0439, B:141:0x0447, B:145:0x0462, B:147:0x0466, B:149:0x0475, B:153:0x0492, B:155:0x0499, B:156:0x049e, B:160:0x04b8, B:159:0x04a3, B:161:0x04ba, B:165:0x04c2, B:164:0x04bf, B:151:0x047f, B:152:0x0489, B:148:0x046c, B:143:0x044f, B:144:0x0459, B:168:0x04d2, B:70:0x0222, B:71:0x022c, B:221:0x0627, B:224:0x063f, B:229:0x0659, B:15:0x008b, B:16:0x00a2), top: B:247:0x0001, inners: #1, #5, #7, #15, #22, #25, #34, #35, #38, #37, #36, #35, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x032e A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0078, B:13:0x0088, B:14:0x008a, B:17:0x00a3, B:19:0x00a9, B:22:0x00c5, B:24:0x00dc, B:26:0x00fb, B:30:0x0103, B:31:0x0112, B:33:0x011a, B:34:0x0123, B:38:0x013e, B:36:0x012b, B:37:0x0135, B:41:0x0148, B:42:0x0152, B:46:0x016d, B:48:0x0174, B:44:0x015a, B:45:0x0164, B:55:0x017f, B:58:0x0195, B:29:0x0100, B:61:0x01ab, B:63:0x01b3, B:64:0x01c1, B:65:0x01f2, B:66:0x01fb, B:68:0x0218, B:72:0x0235, B:73:0x025d, B:74:0x0266, B:79:0x026d, B:80:0x027e, B:84:0x0299, B:82:0x0286, B:83:0x0290, B:87:0x02a5, B:88:0x02b6, B:92:0x02d1, B:90:0x02be, B:91:0x02c8, B:95:0x02dd, B:97:0x0316, B:169:0x04ea, B:170:0x0505, B:174:0x0520, B:176:0x0524, B:178:0x0528, B:181:0x053b, B:182:0x0561, B:186:0x0569, B:185:0x0566, B:189:0x0581, B:191:0x059c, B:193:0x05ab, B:197:0x05c8, B:199:0x05d1, B:200:0x05e5, B:204:0x05ff, B:203:0x05ea, B:205:0x0601, B:209:0x0609, B:208:0x0606, B:195:0x05b5, B:196:0x05bf, B:192:0x05a2, B:172:0x050d, B:173:0x0517, B:98:0x032e, B:100:0x0336, B:101:0x0338, B:103:0x0342, B:106:0x035d, B:108:0x037d, B:109:0x038c, B:110:0x0391, B:114:0x03ac, B:116:0x03b0, B:118:0x03bf, B:122:0x03dc, B:124:0x03e3, B:125:0x03e8, B:129:0x0402, B:128:0x03ed, B:130:0x0404, B:134:0x040c, B:133:0x0409, B:120:0x03c9, B:121:0x03d3, B:117:0x03b6, B:112:0x0399, B:113:0x03a3, B:137:0x041c, B:139:0x042c, B:140:0x0439, B:141:0x0447, B:145:0x0462, B:147:0x0466, B:149:0x0475, B:153:0x0492, B:155:0x0499, B:156:0x049e, B:160:0x04b8, B:159:0x04a3, B:161:0x04ba, B:165:0x04c2, B:164:0x04bf, B:151:0x047f, B:152:0x0489, B:148:0x046c, B:143:0x044f, B:144:0x0459, B:168:0x04d2, B:70:0x0222, B:71:0x022c, B:221:0x0627, B:224:0x063f, B:229:0x0659, B:15:0x008b, B:16:0x00a2), top: B:247:0x0001, inners: #1, #5, #7, #15, #22, #25, #34, #35, #38, #37, #36, #35, #34, #33, #32, #30, #29, #28, #27, #26 }] */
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
                                            mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                            ConnectStateReceiverRegistered = false;
                                        } catch (IllegalArgumentException unused13) {
                                            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice--Receiver not registered--133--");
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
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.5
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() throws InterruptedException, IOException {
                                        BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                        BluetoothManager_noAck.this.mSetupThreadCancelCondition.open();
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

    /* renamed from: $SWITCH_TABLE$com$landicorp$liu$comm$api$BluetoothManager_noAck$FrameState */
    public static /* synthetic */ int[] m114701xe2e83f26() {
        int[] iArr = f108351xe2e83f26;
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
        f108351xe2e83f26 = iArr2;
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
        Timer timer = this.mWaitDataTimeoutTimer;
        if (timer != null) {
            timer.cancel();
            this.mWaitDataTimeoutTimer = null;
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
            this.downloadFlag = false;
            this.needWaitDataTimeout = true;
        }
        this.commMode = -1;
        this.isExchanging = false;
        this.mDeviceState_temp = -1;
        this.isreconnectOpen = false;
        btDeviceCmp = null;
        this.downloadFlag = false;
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
                switch (m114701xe2e83f26()[this.curUnpackState.ordinal()]) {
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
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.14
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        BluetoothManager_noAck.this.mCpCallback.onInformation(str2);
                        BluetoothManager_noAck.this.mCpCallback.onComplete(-1, null);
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
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.15
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        BluetoothManager_noAck.this.mCpCallback.onInformation(str3);
                        BluetoothManager_noAck.this.mCpCallback.onComplete(-2, null);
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
                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.16
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            BluetoothManager_noAck.this.mCpCallback.onInformation(str4);
                            BluetoothManager_noAck.this.mCpCallback.onComplete(-4, null);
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
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.17
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        BluetoothManager_noAck.this.mCpCallback.onInformation(str5);
                        BluetoothManager_noAck.this.mCpCallback.onProgress((BluetoothManager_noAck.this.mCpCallbackProgress * 100.0d) / BluetoothManager_noAck.this.mCpCallbackSum);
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
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.18
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        BluetoothManager_noAck.this.mCpCallback.onInformation(str6);
                        BluetoothManager_noAck.this.mCpCallback.onProgress(100.0d);
                        BluetoothManager_noAck.this.mCpCallback.onComplete(0, new com.landicorp.robert.comm.adapter.CommParameter(BluetoothManager_noAck.this.mBluetoothCommParam, CommParameter.CommParamType.TYPE_BLUETOOTH));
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
                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.19
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        BluetoothManager_noAck.this.mCpCallback.onInformation(str7);
                    }
                }.start();
            }
        }
        BluetoothLog.m114698w(DEBUG_TAG, "calibrateCommParameter--sorry...all para is failed,");
        if (calibrateParamCallback != null) {
            final String str8 = "all PARAMETER_NUMBER failed";
            this.mCpCallbackInfo = "all PARAMETER_NUMBER failed";
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.20
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    BluetoothManager_noAck.this.mCpCallback.onInformation(str8);
                    BluetoothManager_noAck.this.mCpCallback.onComplete(-3, null);
                }
            }.start();
        }
        this.isCalibrating = false;
        return false;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int cancelExchange() throws IOException {
        this.mSendingLock.lock();
        BluetoothLog.m114694e(DEBUG_TAG, "cancelExchange");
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
        setDeviceState(5);
        this.mSendingState = true;
        this.mCancelCount = 0;
        this.mAckTimeout = 1000L;
        exchangeData(new CommData((byte) 67, null));
        this.mSendingLock.unlock();
        return 0;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public CommunicationManagerBase.DeviceCommunicationChannel getDeviceCommunicationChannel() {
        return CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_WITH_PROTOCOL_NO_ACK;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public boolean isConnected() {
        return this.mOpenState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x057c A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0078, B:13:0x0088, B:14:0x008a, B:17:0x00a3, B:19:0x00a9, B:22:0x00c5, B:24:0x00dc, B:26:0x00fb, B:30:0x0103, B:31:0x0112, B:33:0x011a, B:34:0x0123, B:38:0x013e, B:36:0x012b, B:37:0x0135, B:41:0x0148, B:42:0x0152, B:46:0x016d, B:48:0x0174, B:44:0x015a, B:45:0x0164, B:55:0x017f, B:58:0x0195, B:29:0x0100, B:61:0x01ab, B:63:0x01b3, B:64:0x01c1, B:65:0x01f2, B:66:0x01fb, B:68:0x0218, B:72:0x0235, B:73:0x025d, B:74:0x0266, B:79:0x026d, B:80:0x027e, B:84:0x0299, B:82:0x0286, B:83:0x0290, B:87:0x02a5, B:88:0x02b6, B:92:0x02d1, B:90:0x02be, B:91:0x02c8, B:95:0x02dd, B:97:0x0311, B:177:0x0540, B:178:0x055d, B:182:0x0578, B:184:0x057c, B:186:0x0580, B:189:0x0593, B:190:0x05b9, B:194:0x05c1, B:193:0x05be, B:197:0x05d9, B:199:0x05f4, B:201:0x0603, B:205:0x0620, B:207:0x0629, B:208:0x063d, B:212:0x0657, B:211:0x0642, B:213:0x0659, B:217:0x0661, B:216:0x065e, B:203:0x060d, B:204:0x0617, B:200:0x05fa, B:180:0x0565, B:181:0x056f, B:98:0x0329, B:100:0x0331, B:101:0x0333, B:103:0x033d, B:106:0x0358, B:108:0x0379, B:109:0x0388, B:112:0x03b9, B:114:0x03cc, B:116:0x03d1, B:117:0x03e2, B:118:0x03e7, B:122:0x0402, B:124:0x0406, B:126:0x0415, B:130:0x0432, B:132:0x0439, B:133:0x043e, B:137:0x0458, B:136:0x0443, B:138:0x045a, B:142:0x0462, B:141:0x045f, B:128:0x041f, B:129:0x0429, B:125:0x040c, B:120:0x03ef, B:121:0x03f9, B:145:0x0472, B:147:0x0482, B:148:0x048f, B:149:0x049d, B:153:0x04b8, B:155:0x04bc, B:157:0x04cb, B:161:0x04e8, B:163:0x04ef, B:164:0x04f4, B:168:0x050e, B:167:0x04f9, B:169:0x0510, B:173:0x0518, B:172:0x0515, B:159:0x04d5, B:160:0x04df, B:156:0x04c2, B:151:0x04a5, B:152:0x04af, B:176:0x0528, B:70:0x0222, B:71:0x022c, B:229:0x067f, B:232:0x0697, B:237:0x06b1, B:15:0x008b, B:16:0x00a2), top: B:253:0x0001, inners: #4, #5, #9, #11, #16, #28, #34, #38, #38, #37, #36, #35, #34, #33, #31, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05d9 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0078, B:13:0x0088, B:14:0x008a, B:17:0x00a3, B:19:0x00a9, B:22:0x00c5, B:24:0x00dc, B:26:0x00fb, B:30:0x0103, B:31:0x0112, B:33:0x011a, B:34:0x0123, B:38:0x013e, B:36:0x012b, B:37:0x0135, B:41:0x0148, B:42:0x0152, B:46:0x016d, B:48:0x0174, B:44:0x015a, B:45:0x0164, B:55:0x017f, B:58:0x0195, B:29:0x0100, B:61:0x01ab, B:63:0x01b3, B:64:0x01c1, B:65:0x01f2, B:66:0x01fb, B:68:0x0218, B:72:0x0235, B:73:0x025d, B:74:0x0266, B:79:0x026d, B:80:0x027e, B:84:0x0299, B:82:0x0286, B:83:0x0290, B:87:0x02a5, B:88:0x02b6, B:92:0x02d1, B:90:0x02be, B:91:0x02c8, B:95:0x02dd, B:97:0x0311, B:177:0x0540, B:178:0x055d, B:182:0x0578, B:184:0x057c, B:186:0x0580, B:189:0x0593, B:190:0x05b9, B:194:0x05c1, B:193:0x05be, B:197:0x05d9, B:199:0x05f4, B:201:0x0603, B:205:0x0620, B:207:0x0629, B:208:0x063d, B:212:0x0657, B:211:0x0642, B:213:0x0659, B:217:0x0661, B:216:0x065e, B:203:0x060d, B:204:0x0617, B:200:0x05fa, B:180:0x0565, B:181:0x056f, B:98:0x0329, B:100:0x0331, B:101:0x0333, B:103:0x033d, B:106:0x0358, B:108:0x0379, B:109:0x0388, B:112:0x03b9, B:114:0x03cc, B:116:0x03d1, B:117:0x03e2, B:118:0x03e7, B:122:0x0402, B:124:0x0406, B:126:0x0415, B:130:0x0432, B:132:0x0439, B:133:0x043e, B:137:0x0458, B:136:0x0443, B:138:0x045a, B:142:0x0462, B:141:0x045f, B:128:0x041f, B:129:0x0429, B:125:0x040c, B:120:0x03ef, B:121:0x03f9, B:145:0x0472, B:147:0x0482, B:148:0x048f, B:149:0x049d, B:153:0x04b8, B:155:0x04bc, B:157:0x04cb, B:161:0x04e8, B:163:0x04ef, B:164:0x04f4, B:168:0x050e, B:167:0x04f9, B:169:0x0510, B:173:0x0518, B:172:0x0515, B:159:0x04d5, B:160:0x04df, B:156:0x04c2, B:151:0x04a5, B:152:0x04af, B:176:0x0528, B:70:0x0222, B:71:0x022c, B:229:0x067f, B:232:0x0697, B:237:0x06b1, B:15:0x008b, B:16:0x00a2), top: B:253:0x0001, inners: #4, #5, #9, #11, #16, #28, #34, #38, #38, #37, #36, #35, #34, #33, #31, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0676 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0679 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0218 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b3 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0078, B:13:0x0088, B:14:0x008a, B:17:0x00a3, B:19:0x00a9, B:22:0x00c5, B:24:0x00dc, B:26:0x00fb, B:30:0x0103, B:31:0x0112, B:33:0x011a, B:34:0x0123, B:38:0x013e, B:36:0x012b, B:37:0x0135, B:41:0x0148, B:42:0x0152, B:46:0x016d, B:48:0x0174, B:44:0x015a, B:45:0x0164, B:55:0x017f, B:58:0x0195, B:29:0x0100, B:61:0x01ab, B:63:0x01b3, B:64:0x01c1, B:65:0x01f2, B:66:0x01fb, B:68:0x0218, B:72:0x0235, B:73:0x025d, B:74:0x0266, B:79:0x026d, B:80:0x027e, B:84:0x0299, B:82:0x0286, B:83:0x0290, B:87:0x02a5, B:88:0x02b6, B:92:0x02d1, B:90:0x02be, B:91:0x02c8, B:95:0x02dd, B:97:0x0311, B:177:0x0540, B:178:0x055d, B:182:0x0578, B:184:0x057c, B:186:0x0580, B:189:0x0593, B:190:0x05b9, B:194:0x05c1, B:193:0x05be, B:197:0x05d9, B:199:0x05f4, B:201:0x0603, B:205:0x0620, B:207:0x0629, B:208:0x063d, B:212:0x0657, B:211:0x0642, B:213:0x0659, B:217:0x0661, B:216:0x065e, B:203:0x060d, B:204:0x0617, B:200:0x05fa, B:180:0x0565, B:181:0x056f, B:98:0x0329, B:100:0x0331, B:101:0x0333, B:103:0x033d, B:106:0x0358, B:108:0x0379, B:109:0x0388, B:112:0x03b9, B:114:0x03cc, B:116:0x03d1, B:117:0x03e2, B:118:0x03e7, B:122:0x0402, B:124:0x0406, B:126:0x0415, B:130:0x0432, B:132:0x0439, B:133:0x043e, B:137:0x0458, B:136:0x0443, B:138:0x045a, B:142:0x0462, B:141:0x045f, B:128:0x041f, B:129:0x0429, B:125:0x040c, B:120:0x03ef, B:121:0x03f9, B:145:0x0472, B:147:0x0482, B:148:0x048f, B:149:0x049d, B:153:0x04b8, B:155:0x04bc, B:157:0x04cb, B:161:0x04e8, B:163:0x04ef, B:164:0x04f4, B:168:0x050e, B:167:0x04f9, B:169:0x0510, B:173:0x0518, B:172:0x0515, B:159:0x04d5, B:160:0x04df, B:156:0x04c2, B:151:0x04a5, B:152:0x04af, B:176:0x0528, B:70:0x0222, B:71:0x022c, B:229:0x067f, B:232:0x0697, B:237:0x06b1, B:15:0x008b, B:16:0x00a2), top: B:253:0x0001, inners: #4, #5, #9, #11, #16, #28, #34, #38, #38, #37, #36, #35, #34, #33, #31, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02dd A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0078, B:13:0x0088, B:14:0x008a, B:17:0x00a3, B:19:0x00a9, B:22:0x00c5, B:24:0x00dc, B:26:0x00fb, B:30:0x0103, B:31:0x0112, B:33:0x011a, B:34:0x0123, B:38:0x013e, B:36:0x012b, B:37:0x0135, B:41:0x0148, B:42:0x0152, B:46:0x016d, B:48:0x0174, B:44:0x015a, B:45:0x0164, B:55:0x017f, B:58:0x0195, B:29:0x0100, B:61:0x01ab, B:63:0x01b3, B:64:0x01c1, B:65:0x01f2, B:66:0x01fb, B:68:0x0218, B:72:0x0235, B:73:0x025d, B:74:0x0266, B:79:0x026d, B:80:0x027e, B:84:0x0299, B:82:0x0286, B:83:0x0290, B:87:0x02a5, B:88:0x02b6, B:92:0x02d1, B:90:0x02be, B:91:0x02c8, B:95:0x02dd, B:97:0x0311, B:177:0x0540, B:178:0x055d, B:182:0x0578, B:184:0x057c, B:186:0x0580, B:189:0x0593, B:190:0x05b9, B:194:0x05c1, B:193:0x05be, B:197:0x05d9, B:199:0x05f4, B:201:0x0603, B:205:0x0620, B:207:0x0629, B:208:0x063d, B:212:0x0657, B:211:0x0642, B:213:0x0659, B:217:0x0661, B:216:0x065e, B:203:0x060d, B:204:0x0617, B:200:0x05fa, B:180:0x0565, B:181:0x056f, B:98:0x0329, B:100:0x0331, B:101:0x0333, B:103:0x033d, B:106:0x0358, B:108:0x0379, B:109:0x0388, B:112:0x03b9, B:114:0x03cc, B:116:0x03d1, B:117:0x03e2, B:118:0x03e7, B:122:0x0402, B:124:0x0406, B:126:0x0415, B:130:0x0432, B:132:0x0439, B:133:0x043e, B:137:0x0458, B:136:0x0443, B:138:0x045a, B:142:0x0462, B:141:0x045f, B:128:0x041f, B:129:0x0429, B:125:0x040c, B:120:0x03ef, B:121:0x03f9, B:145:0x0472, B:147:0x0482, B:148:0x048f, B:149:0x049d, B:153:0x04b8, B:155:0x04bc, B:157:0x04cb, B:161:0x04e8, B:163:0x04ef, B:164:0x04f4, B:168:0x050e, B:167:0x04f9, B:169:0x0510, B:173:0x0518, B:172:0x0515, B:159:0x04d5, B:160:0x04df, B:156:0x04c2, B:151:0x04a5, B:152:0x04af, B:176:0x0528, B:70:0x0222, B:71:0x022c, B:229:0x067f, B:232:0x0697, B:237:0x06b1, B:15:0x008b, B:16:0x00a2), top: B:253:0x0001, inners: #4, #5, #9, #11, #16, #28, #34, #38, #38, #37, #36, #35, #34, #33, #31, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0311 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0078, B:13:0x0088, B:14:0x008a, B:17:0x00a3, B:19:0x00a9, B:22:0x00c5, B:24:0x00dc, B:26:0x00fb, B:30:0x0103, B:31:0x0112, B:33:0x011a, B:34:0x0123, B:38:0x013e, B:36:0x012b, B:37:0x0135, B:41:0x0148, B:42:0x0152, B:46:0x016d, B:48:0x0174, B:44:0x015a, B:45:0x0164, B:55:0x017f, B:58:0x0195, B:29:0x0100, B:61:0x01ab, B:63:0x01b3, B:64:0x01c1, B:65:0x01f2, B:66:0x01fb, B:68:0x0218, B:72:0x0235, B:73:0x025d, B:74:0x0266, B:79:0x026d, B:80:0x027e, B:84:0x0299, B:82:0x0286, B:83:0x0290, B:87:0x02a5, B:88:0x02b6, B:92:0x02d1, B:90:0x02be, B:91:0x02c8, B:95:0x02dd, B:97:0x0311, B:177:0x0540, B:178:0x055d, B:182:0x0578, B:184:0x057c, B:186:0x0580, B:189:0x0593, B:190:0x05b9, B:194:0x05c1, B:193:0x05be, B:197:0x05d9, B:199:0x05f4, B:201:0x0603, B:205:0x0620, B:207:0x0629, B:208:0x063d, B:212:0x0657, B:211:0x0642, B:213:0x0659, B:217:0x0661, B:216:0x065e, B:203:0x060d, B:204:0x0617, B:200:0x05fa, B:180:0x0565, B:181:0x056f, B:98:0x0329, B:100:0x0331, B:101:0x0333, B:103:0x033d, B:106:0x0358, B:108:0x0379, B:109:0x0388, B:112:0x03b9, B:114:0x03cc, B:116:0x03d1, B:117:0x03e2, B:118:0x03e7, B:122:0x0402, B:124:0x0406, B:126:0x0415, B:130:0x0432, B:132:0x0439, B:133:0x043e, B:137:0x0458, B:136:0x0443, B:138:0x045a, B:142:0x0462, B:141:0x045f, B:128:0x041f, B:129:0x0429, B:125:0x040c, B:120:0x03ef, B:121:0x03f9, B:145:0x0472, B:147:0x0482, B:148:0x048f, B:149:0x049d, B:153:0x04b8, B:155:0x04bc, B:157:0x04cb, B:161:0x04e8, B:163:0x04ef, B:164:0x04f4, B:168:0x050e, B:167:0x04f9, B:169:0x0510, B:173:0x0518, B:172:0x0515, B:159:0x04d5, B:160:0x04df, B:156:0x04c2, B:151:0x04a5, B:152:0x04af, B:176:0x0528, B:70:0x0222, B:71:0x022c, B:229:0x067f, B:232:0x0697, B:237:0x06b1, B:15:0x008b, B:16:0x00a2), top: B:253:0x0001, inners: #4, #5, #9, #11, #16, #28, #34, #38, #38, #37, #36, #35, #34, #33, #31, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0329 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0078, B:13:0x0088, B:14:0x008a, B:17:0x00a3, B:19:0x00a9, B:22:0x00c5, B:24:0x00dc, B:26:0x00fb, B:30:0x0103, B:31:0x0112, B:33:0x011a, B:34:0x0123, B:38:0x013e, B:36:0x012b, B:37:0x0135, B:41:0x0148, B:42:0x0152, B:46:0x016d, B:48:0x0174, B:44:0x015a, B:45:0x0164, B:55:0x017f, B:58:0x0195, B:29:0x0100, B:61:0x01ab, B:63:0x01b3, B:64:0x01c1, B:65:0x01f2, B:66:0x01fb, B:68:0x0218, B:72:0x0235, B:73:0x025d, B:74:0x0266, B:79:0x026d, B:80:0x027e, B:84:0x0299, B:82:0x0286, B:83:0x0290, B:87:0x02a5, B:88:0x02b6, B:92:0x02d1, B:90:0x02be, B:91:0x02c8, B:95:0x02dd, B:97:0x0311, B:177:0x0540, B:178:0x055d, B:182:0x0578, B:184:0x057c, B:186:0x0580, B:189:0x0593, B:190:0x05b9, B:194:0x05c1, B:193:0x05be, B:197:0x05d9, B:199:0x05f4, B:201:0x0603, B:205:0x0620, B:207:0x0629, B:208:0x063d, B:212:0x0657, B:211:0x0642, B:213:0x0659, B:217:0x0661, B:216:0x065e, B:203:0x060d, B:204:0x0617, B:200:0x05fa, B:180:0x0565, B:181:0x056f, B:98:0x0329, B:100:0x0331, B:101:0x0333, B:103:0x033d, B:106:0x0358, B:108:0x0379, B:109:0x0388, B:112:0x03b9, B:114:0x03cc, B:116:0x03d1, B:117:0x03e2, B:118:0x03e7, B:122:0x0402, B:124:0x0406, B:126:0x0415, B:130:0x0432, B:132:0x0439, B:133:0x043e, B:137:0x0458, B:136:0x0443, B:138:0x045a, B:142:0x0462, B:141:0x045f, B:128:0x041f, B:129:0x0429, B:125:0x040c, B:120:0x03ef, B:121:0x03f9, B:145:0x0472, B:147:0x0482, B:148:0x048f, B:149:0x049d, B:153:0x04b8, B:155:0x04bc, B:157:0x04cb, B:161:0x04e8, B:163:0x04ef, B:164:0x04f4, B:168:0x050e, B:167:0x04f9, B:169:0x0510, B:173:0x0518, B:172:0x0515, B:159:0x04d5, B:160:0x04df, B:156:0x04c2, B:151:0x04a5, B:152:0x04af, B:176:0x0528, B:70:0x0222, B:71:0x022c, B:229:0x067f, B:232:0x0697, B:237:0x06b1, B:15:0x008b, B:16:0x00a2), top: B:253:0x0001, inners: #4, #5, #9, #11, #16, #28, #34, #38, #38, #37, #36, #35, #34, #33, #31, #30, #29, #28, #27, #26 }] */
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
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.7
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() throws InterruptedException, IOException {
                                        BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                        BluetoothManager_noAck.this.mSetupThreadCancelCondition.open();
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

    private BluetoothManager_noAck(Context context) {
        this.mSendingLock = null;
        this.mOpenState = false;
        this.mSendingState = false;
        this.mSetupConnectionCondition = null;
        this.mShutDownCondition = null;
        this.mSetupThreadCancelCondition = null;
        this.mBluetoothCommParameter = null;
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
        this.sReceiver = new BroadcastReceiver() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.1
            @Override // android.content.BroadcastReceiver
            @SuppressLint({"NewApi"})
            public void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                BluezSearchDeviceState bluezSearchDeviceState = BluetoothManager_noAck.this.sSearchState;
                BluezSearchDeviceState bluezSearchDeviceState2 = BluezSearchDeviceState.START;
                if (bluezSearchDeviceState == bluezSearchDeviceState2 && "android.bluetooth.device.action.FOUND".equals(action)) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "find Device:" + bluetoothDevice.getName() + ",address:" + bluetoothDevice.getAddress());
                    int i11 = Build.VERSION.SDK_INT;
                    StringBuilder sb2 = new StringBuilder(" api level>=18,level=:");
                    sb2.append(i11);
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, sb2.toString());
                    int type = bluetoothDevice.getType();
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, " device type:" + type);
                    if (type != 0 && type != 1 && type != 3) {
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "isTestMode=" + BluetoothManager_noAck.isTestMode);
                        if (BluetoothManager_noAck.isTestMode) {
                            String str = "" + bluetoothDevice.getName() + "-LE-4.0";
                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "find Device:" + str + ",address:" + bluetoothDevice.getAddress());
                            if (!BluetoothManager_noAck.this.sBtDevMap.containsKey(str)) {
                                if (BluetoothManager_noAck.this.sDeviceSearchListener != null) {
                                    DeviceInfo deviceInfo = new DeviceInfo();
                                    deviceInfo.setDevChannel(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH);
                                    deviceInfo.setName(str);
                                    deviceInfo.setIdentifier(bluetoothDevice.getAddress());
                                    if (BluetoothManager_noAck.this.bondedDevices != null) {
                                        if (BluetoothManager_noAck.this.bondedDevices.contains(bluetoothDevice)) {
                                            deviceInfo.setBtPairedStatus(true);
                                            BluetoothLog.m114693d(BluetoothManager_noAck.DEBUG_TAG, "this device paired");
                                        } else {
                                            deviceInfo.setBtPairedStatus(false);
                                            BluetoothLog.m114693d(BluetoothManager_noAck.DEBUG_TAG, "this device not paired");
                                        }
                                    } else {
                                        BluetoothLog.m114693d(BluetoothManager_noAck.DEBUG_TAG, "bondedDevices=null");
                                    }
                                    BluetoothManager_noAck.this.sDeviceSearchListener.discoverOneDevice(deviceInfo);
                                    BluetoothManager_noAck.this.sBtDevMap.put(str, bluetoothDevice.getAddress());
                                    return;
                                }
                                return;
                            }
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "Repeat find Device:" + str);
                            return;
                        }
                        return;
                    }
                    if (!BluetoothManager_noAck.this.sBtDevMap.containsKey(bluetoothDevice.getName())) {
                        if (BluetoothManager_noAck.this.sDeviceSearchListener != null) {
                            DeviceInfo deviceInfo2 = new DeviceInfo();
                            deviceInfo2.setDevChannel(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH);
                            deviceInfo2.setName(bluetoothDevice.getName());
                            deviceInfo2.setIdentifier(bluetoothDevice.getAddress());
                            if (BluetoothManager_noAck.this.bondedDevices != null) {
                                if (BluetoothManager_noAck.this.bondedDevices.contains(bluetoothDevice)) {
                                    deviceInfo2.setBtPairedStatus(true);
                                    BluetoothLog.m114693d(BluetoothManager_noAck.DEBUG_TAG, "this device paired");
                                } else {
                                    deviceInfo2.setBtPairedStatus(false);
                                    BluetoothLog.m114693d(BluetoothManager_noAck.DEBUG_TAG, "this device not paired");
                                }
                            } else {
                                BluetoothLog.m114693d(BluetoothManager_noAck.DEBUG_TAG, "bondedDevices=null");
                            }
                            BluetoothManager_noAck.this.sDeviceSearchListener.discoverOneDevice(deviceInfo2);
                            BluetoothManager_noAck.this.sBtDevMap.put(bluetoothDevice.getName(), bluetoothDevice.getAddress());
                            return;
                        }
                        return;
                    }
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "Repeat find Device:" + bluetoothDevice.getName());
                    return;
                }
                if ("android.bluetooth.adapter.action.DISCOVERY_STARTED".equals(action)) {
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "start search!");
                    BluetoothManager_noAck.this.sSearchState = bluezSearchDeviceState2;
                    return;
                }
                if (BluetoothManager_noAck.this.sSearchState == bluezSearchDeviceState2 && "android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "BluetoothAdapter.ACTION_DISCOVERY_FINISHED!");
                    BluetoothManager_noAck.this.sSearchState = BluezSearchDeviceState.NOTSTART;
                    if (BluetoothManager_noAck.this.sDeviceSearchListener != null && !BluetoothManager_noAck.this.isSearchComplete) {
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "complete search!");
                        BluetoothManager_noAck.this.sDeviceSearchListener.discoverComplete();
                        BluetoothManager_noAck.this.isSearchComplete = true;
                    }
                    if (BluetoothManager_noAck.this.sSearchDeviceContext == null) {
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "BroadcastReceiver sReceiver()--sSearchDeviceContext==null");
                        return;
                    }
                    try {
                        BluetoothManager_noAck.this.sSearchDeviceContext.unregisterReceiver(BluetoothManager_noAck.this.sReceiver);
                    } catch (IllegalArgumentException unused) {
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "Receiver not registered--6--");
                    } catch (Exception unused2) {
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "--unknown Exception catched--8--");
                    }
                }
            }
        };
        this.sBluezStateReceiver = new BroadcastReceiver() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent.getAction().equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                    switch (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE)) {
                        case 10:
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "STATE_OFF");
                            break;
                        case 11:
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "STATE_TURNING_ON");
                            break;
                        case 12:
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "STATE_ON");
                            BluetoothManager_noAck.this.sOpenBluetoothSuccess = true;
                            BluetoothManager_noAck.this.sOpenBluetoothCondition.open();
                            break;
                        case 13:
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "STATE_TURNING_OFF");
                            break;
                    }
                }
            }
        };
        this.bluetoothPairingRequest = new BroadcastReceiver() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.4
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) throws InterruptedException {
                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "receive PairingRequest Broadcast:" + intent.getAction());
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                if (bluetoothDevice == null) {
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "device is null");
                    return;
                }
                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "BluetoothDevice=" + bluetoothDevice);
                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "btDeviceCmp=" + BluetoothManager_noAck.btDeviceCmp);
                if (!BluetoothManager_noAck.btDeviceCmp.equals(bluetoothDevice)) {
                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "BluetoothDevice is not equal last,exit");
                    return;
                }
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BluetoothDevice equal last,coutinue...");
                if (!intent.getAction().equals(BluetoothManager_noAck.PAIRING_REQUEST)) {
                    if (intent.getAction().equals("android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "ACTION_BOND_STATE_CHANGED--device.getBondState()=" + bluetoothDevice.getBondState());
                        switch (bluetoothDevice.getBondState()) {
                            case 10:
                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_NONE--no bonded");
                                BluetoothManager_noAck.this.bondState = 10;
                                if (!BluetoothManager_noAck.this.isBreakOpenProcess) {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_NONE--no bonded--isBreakOpenProcess=" + BluetoothManager_noAck.this.isBreakOpenProcess);
                                    try {
                                        Thread.sleep(1000L);
                                    } catch (InterruptedException e11) {
                                        e11.printStackTrace();
                                    }
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_NONE--no bonded--pairing=" + BluetoothManager_noAck.this.pairing);
                                    if (!BluetoothManager_noAck.this.pairing) {
                                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_NONE--no bonded--creatBondCount=" + BluetoothManager_noAck.this.creabBondCount);
                                        if (BluetoothManager_noAck.this.creabBondCount >= 6) {
                                            if (BluetoothManager_noAck.this.mSetupBondCondition != null) {
                                                BluetoothManager_noAck.this.mSetupBondCondition.open();
                                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_NONE--mSetupBondCondition.open");
                                                break;
                                            }
                                        } else {
                                            try {
                                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_NONE--no bonded--createBond again...");
                                                BluetoothManager_noAck.this.creabBondCount++;
                                                if (!ClsUtils.createBond(BluetoothManager_noAck.this.btDevice.getClass(), BluetoothManager_noAck.this.btDevice)) {
                                                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "ClsUtils.createBond fail in bluetoothPairingRequest BroadcastReceiver()");
                                                    break;
                                                }
                                            } catch (Exception e12) {
                                                e12.printStackTrace();
                                                BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "BOND_NONE--no bonded--ClsUtils.createBond Exception e");
                                                return;
                                            }
                                        }
                                    } else {
                                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_NONE--no bonded--pairing, no createBond again");
                                        if (BluetoothManager_noAck.this.mSetupBondCondition != null) {
                                            BluetoothManager_noAck.this.mSetupBondCondition.open();
                                            BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_NONE--mSetupBondCondition.open");
                                            break;
                                        }
                                    }
                                } else {
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_NONE--no bonded--isBreakOpenProcess=" + BluetoothManager_noAck.this.isBreakOpenProcess);
                                    if (BluetoothManager_noAck.this.mSetupBondCondition != null) {
                                        BluetoothManager_noAck.this.mSetupBondCondition.open();
                                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_NONE--mSetupBondCondition.open");
                                        break;
                                    }
                                }
                                break;
                            case 11:
                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_BONDING--is bonding......");
                                BluetoothManager_noAck.this.bondState = 11;
                                break;
                            case 12:
                                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_BONDED--finish bonding");
                                BluetoothManager_noAck.this.bondState = 12;
                                if (BluetoothManager_noAck.this.mSetupBondCondition != null) {
                                    BluetoothManager_noAck.this.mSetupBondCondition.open();
                                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "BOND_BONDED--mSetupBondCondition.open");
                                    break;
                                }
                                break;
                        }
                        return;
                    }
                    return;
                }
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "PairingRequest");
                BluetoothManager_noAck.this.pairing = true;
                int intExtra = intent.getIntExtra("android.bluetooth.device.extra.PAIRING_VARIANT", Integer.MIN_VALUE);
                BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "Pair type=" + intExtra);
                try {
                    if (BluetoothManager_noAck.this.needSetpin) {
                        String str = BluetoothManager_noAck.this.pinCode;
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "needSetpin=true--user ready setpin");
                        if (intExtra == 0) {
                            if (ClsUtils.setPin(bluetoothDevice.getClass(), bluetoothDevice, str)) {
                                return;
                            }
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "setPin fail");
                            return;
                        }
                        if (intExtra == 1) {
                            if (ClsUtils.setPasskey(bluetoothDevice.getClass(), bluetoothDevice, str)) {
                                return;
                            }
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "setPasskey fail");
                            return;
                        }
                        if (intExtra == 2) {
                            if (ClsUtils.setPairingConfirmation(bluetoothDevice.getClass(), bluetoothDevice, true)) {
                                return;
                            }
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "setPairingConfirmation fail");
                            return;
                        } else if (intExtra == 3) {
                            if (ClsUtils.setPairingConfirmation(bluetoothDevice.getClass(), bluetoothDevice, true)) {
                                return;
                            }
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "setPairingConfirmation fail");
                            return;
                        } else {
                            if (intExtra != 4) {
                                if (intExtra != 5) {
                                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "Incorrect pairing type received");
                                    return;
                                } else {
                                    if (ClsUtils.setRemoteOutOfBandData(bluetoothDevice.getClass(), bluetoothDevice, str)) {
                                        return;
                                    }
                                    BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "setRemoteOutOfBandData fail");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    if (!BluetoothManager_noAck.this.defaultNeedSetpin) {
                        BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "defaultNeedSetpin=false--not setpin");
                        return;
                    }
                    String strSubstring = bluetoothDevice.getName().substring(bluetoothDevice.getName().length() - 4);
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "defaultNeedSetpin=true--ready setpin");
                    if (intExtra == 0) {
                        if (ClsUtils.setPin(bluetoothDevice.getClass(), bluetoothDevice, strSubstring)) {
                            return;
                        }
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "setPin fail");
                        return;
                    }
                    if (intExtra == 1) {
                        if (ClsUtils.setPasskey(bluetoothDevice.getClass(), bluetoothDevice, strSubstring)) {
                            return;
                        }
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "setPasskey fail");
                        return;
                    }
                    if (intExtra == 2) {
                        if (ClsUtils.setPairingConfirmation(bluetoothDevice.getClass(), bluetoothDevice, true)) {
                            return;
                        }
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "setPairingConfirmation fail");
                    } else if (intExtra == 3) {
                        if (ClsUtils.setPairingConfirmation(bluetoothDevice.getClass(), bluetoothDevice, true)) {
                            return;
                        }
                        BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "setPairingConfirmation fail");
                    } else if (intExtra != 4) {
                        if (intExtra != 5) {
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "Incorrect pairing type received");
                        } else {
                            if (ClsUtils.setRemoteOutOfBandData(bluetoothDevice.getClass(), bluetoothDevice, strSubstring)) {
                                return;
                            }
                            BluetoothLog.m114694e(BluetoothManager_noAck.DEBUG_TAG, "setRemoteOutOfBandData fail");
                        }
                    }
                } catch (Exception e13) {
                    BluetoothLog.m114698w(BluetoothManager_noAck.DEBUG_TAG, "PAIRING failed");
                    e13.printStackTrace();
                }
            }
        };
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

    public static BluetoothManager_noAck getInstance() {
        BluetoothLog.m114698w(DEBUG_TAG, "getInstance() begin!");
        Log.w(DEBUG_TAG, "BluetoothManager version=" + libManagerVersion);
        BluetoothManager_noAck bluetoothManager_noAck = mBtCommManager;
        if (bluetoothManager_noAck == null) {
            return null;
        }
        return bluetoothManager_noAck;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void cancelDownload() {
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void downLoad(String str, DownloadCallback downloadCallback) throws IOException {
        this.dlCallback_temp = downloadCallback;
        if (!this.mOpenState) {
            BluetoothLog.m114694e(DEBUG_TAG, "downLoad-1-: Device is not open");
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.23
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager_noAck.this.dlCallback_temp != null) {
                        BluetoothManager_noAck.this.dlCallback_temp.onDownloadError(-6);
                    }
                }
            }.start();
            return;
        }
        if (this.downloadFlag) {
            BluetoothLog.m114694e(DEBUG_TAG, "downLoad-2-: is downloading state,you cann't download again");
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.24
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (BluetoothManager_noAck.this.dlCallback_temp != null) {
                        BluetoothManager_noAck.this.dlCallback_temp.onDownloadError(-7);
                    }
                }
            }.start();
            return;
        }
        this.downloadFlag = true;
        L_landiDownload l_landiDownload = new L_landiDownload(this.mBluetoothSocket, str);
        this.landi_download = l_landiDownload;
        int iDownLoad = l_landiDownload.downLoad(str, downloadCallback);
        if (iDownLoad != 0) {
            L_BluetoothLog.m114704e(DEBUG_TAG, "landi_download.downLoad failed,ret=" + iDownLoad);
            if (iDownLoad == -8) {
                BluetoothLog.m114698w(DEBUG_TAG, "unknown error");
            } else if (iDownLoad == -7) {
                BluetoothLog.m114698w(DEBUG_TAG, "it is downloading currently, it can not download now.");
            } else if (iDownLoad == -5) {
                BluetoothLog.m114698w(DEBUG_TAG, "file transmit error");
            } else if (iDownLoad == -4) {
                BluetoothLog.m114698w(DEBUG_TAG, "Failed to operate the file");
            } else if (iDownLoad == -3) {
                BluetoothLog.m114698w(DEBUG_TAG, "file path error");
            } else if (iDownLoad == -2) {
                BluetoothLog.m114698w(DEBUG_TAG, "handshark error");
            } else if (iDownLoad != -1) {
                BluetoothLog.m114698w(DEBUG_TAG, "unknown error");
            } else {
                BluetoothLog.m114698w(DEBUG_TAG, "unsurpported file error");
            }
        } else {
            BluetoothLog.m114698w(DEBUG_TAG, "tmsSend successful");
        }
        setCloseNoWaitAclDisconnectBroadcast(true);
        closeResource();
        this.landi_download.downloadEnd();
        this.downloadFlag = false;
        this.landi_download = null;
    }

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
        this.mAckTimeout = ((list.size() / C34293a.f129747l) * 1000) + 1500;
        BluetoothLog.m114698w(DEBUG_TAG, "mAckTimeout = " + this.mAckTimeout);
        long j12 = this.mAckTimeout;
        if (j11 > j12) {
            this.mDataTimeout = j11;
        } else {
            this.mDataTimeout = j12;
        }
        if (this.needWaitDataTimeout && this.commMode == 0) {
            Timer timer = this.mWaitDataTimeoutTimer;
            WaitDataTimeoutTask waitDataTimeoutTask = null;
            if (timer != null) {
                timer.cancel();
                this.mWaitDataTimeoutTimer = null;
            }
            Timer timer2 = new Timer();
            this.mWaitDataTimeoutTimer = timer2;
            timer2.schedule(new WaitDataTimeoutTask(this, waitDataTimeoutTask), this.mDataTimeout);
        }
        CommData commData = new CommData((byte) 68, list);
        this.commdata = commData;
        exchangeData(commData);
        CommunicationCallBack communicationCallBack = this.mCallback;
        if (communicationCallBack != null) {
            communicationCallBack.onSendOK();
        }
        setDeviceState(4);
        this.mSendingState = false;
        Log.d(DEBUG_TAG, "mSendingLock.unlock()");
        this.mSendingLock.unlock();
        return 0;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void newDownload(String str, DownloadCallback downloadCallback) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int exchangeData(CommData commData) throws IOException {
        try {
            this.mExchangeThread.write(FrameUtil.PackBluetoothFrame(commData).toByteArray());
            return 0;
        } catch (NullPointerException unused) {
            BluetoothLog.m114694e(DEBUG_TAG, "exchangeData(CommData commdata)--NullPointerException");
            new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.13
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws InterruptedException {
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
            }.start();
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0 A[Catch: all -> 0x001a, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:23:0x0048, B:25:0x004c, B:26:0x004e, B:27:0x0076, B:29:0x007a, B:30:0x007f, B:32:0x0083, B:33:0x0093, B:35:0x0097, B:36:0x00a7, B:38:0x00ab, B:39:0x00b0, B:43:0x00ca, B:42:0x00b5, B:44:0x00cc, B:46:0x00d0, B:47:0x00d5, B:49:0x00e6, B:52:0x00f7, B:56:0x00ff, B:58:0x0108, B:60:0x0117, B:62:0x0132, B:66:0x014f, B:68:0x0158, B:69:0x0165, B:71:0x0176, B:72:0x0186, B:76:0x01bc, B:79:0x01c1, B:80:0x01c4, B:64:0x013c, B:65:0x0146, B:59:0x010e, B:55:0x00fc, B:50:0x00ee, B:15:0x0032), top: B:89:0x0001, inners: #1, #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6 A[Catch: all -> 0x001a, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:23:0x0048, B:25:0x004c, B:26:0x004e, B:27:0x0076, B:29:0x007a, B:30:0x007f, B:32:0x0083, B:33:0x0093, B:35:0x0097, B:36:0x00a7, B:38:0x00ab, B:39:0x00b0, B:43:0x00ca, B:42:0x00b5, B:44:0x00cc, B:46:0x00d0, B:47:0x00d5, B:49:0x00e6, B:52:0x00f7, B:56:0x00ff, B:58:0x0108, B:60:0x0117, B:62:0x0132, B:66:0x014f, B:68:0x0158, B:69:0x0165, B:71:0x0176, B:72:0x0186, B:76:0x01bc, B:79:0x01c1, B:80:0x01c4, B:64:0x013c, B:65:0x0146, B:59:0x010e, B:55:0x00fc, B:50:0x00ee, B:15:0x0032), top: B:89:0x0001, inners: #1, #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ee A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:23:0x0048, B:25:0x004c, B:26:0x004e, B:27:0x0076, B:29:0x007a, B:30:0x007f, B:32:0x0083, B:33:0x0093, B:35:0x0097, B:36:0x00a7, B:38:0x00ab, B:39:0x00b0, B:43:0x00ca, B:42:0x00b5, B:44:0x00cc, B:46:0x00d0, B:47:0x00d5, B:49:0x00e6, B:52:0x00f7, B:56:0x00ff, B:58:0x0108, B:60:0x0117, B:62:0x0132, B:66:0x014f, B:68:0x0158, B:69:0x0165, B:71:0x0176, B:72:0x0186, B:76:0x01bc, B:79:0x01c1, B:80:0x01c4, B:64:0x013c, B:65:0x0146, B:59:0x010e, B:55:0x00fc, B:50:0x00ee, B:15:0x0032), top: B:89:0x0001, inners: #1, #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0108 A[Catch: all -> 0x001a, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:23:0x0048, B:25:0x004c, B:26:0x004e, B:27:0x0076, B:29:0x007a, B:30:0x007f, B:32:0x0083, B:33:0x0093, B:35:0x0097, B:36:0x00a7, B:38:0x00ab, B:39:0x00b0, B:43:0x00ca, B:42:0x00b5, B:44:0x00cc, B:46:0x00d0, B:47:0x00d5, B:49:0x00e6, B:52:0x00f7, B:56:0x00ff, B:58:0x0108, B:60:0x0117, B:62:0x0132, B:66:0x014f, B:68:0x0158, B:69:0x0165, B:71:0x0176, B:72:0x0186, B:76:0x01bc, B:79:0x01c1, B:80:0x01c4, B:64:0x013c, B:65:0x0146, B:59:0x010e, B:55:0x00fc, B:50:0x00ee, B:15:0x0032), top: B:89:0x0001, inners: #1, #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010e A[Catch: all -> 0x001a, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:23:0x0048, B:25:0x004c, B:26:0x004e, B:27:0x0076, B:29:0x007a, B:30:0x007f, B:32:0x0083, B:33:0x0093, B:35:0x0097, B:36:0x00a7, B:38:0x00ab, B:39:0x00b0, B:43:0x00ca, B:42:0x00b5, B:44:0x00cc, B:46:0x00d0, B:47:0x00d5, B:49:0x00e6, B:52:0x00f7, B:56:0x00ff, B:58:0x0108, B:60:0x0117, B:62:0x0132, B:66:0x014f, B:68:0x0158, B:69:0x0165, B:71:0x0176, B:72:0x0186, B:76:0x01bc, B:79:0x01c1, B:80:0x01c4, B:64:0x013c, B:65:0x0146, B:59:0x010e, B:55:0x00fc, B:50:0x00ee, B:15:0x0032), top: B:89:0x0001, inners: #1, #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014f A[Catch: all -> 0x001a, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:23:0x0048, B:25:0x004c, B:26:0x004e, B:27:0x0076, B:29:0x007a, B:30:0x007f, B:32:0x0083, B:33:0x0093, B:35:0x0097, B:36:0x00a7, B:38:0x00ab, B:39:0x00b0, B:43:0x00ca, B:42:0x00b5, B:44:0x00cc, B:46:0x00d0, B:47:0x00d5, B:49:0x00e6, B:52:0x00f7, B:56:0x00ff, B:58:0x0108, B:60:0x0117, B:62:0x0132, B:66:0x014f, B:68:0x0158, B:69:0x0165, B:71:0x0176, B:72:0x0186, B:76:0x01bc, B:79:0x01c1, B:80:0x01c4, B:64:0x013c, B:65:0x0146, B:59:0x010e, B:55:0x00fc, B:50:0x00ee, B:15:0x0032), top: B:89:0x0001, inners: #1, #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0158 A[Catch: all -> 0x001a, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:23:0x0048, B:25:0x004c, B:26:0x004e, B:27:0x0076, B:29:0x007a, B:30:0x007f, B:32:0x0083, B:33:0x0093, B:35:0x0097, B:36:0x00a7, B:38:0x00ab, B:39:0x00b0, B:43:0x00ca, B:42:0x00b5, B:44:0x00cc, B:46:0x00d0, B:47:0x00d5, B:49:0x00e6, B:52:0x00f7, B:56:0x00ff, B:58:0x0108, B:60:0x0117, B:62:0x0132, B:66:0x014f, B:68:0x0158, B:69:0x0165, B:71:0x0176, B:72:0x0186, B:76:0x01bc, B:79:0x01c1, B:80:0x01c4, B:64:0x013c, B:65:0x0146, B:59:0x010e, B:55:0x00fc, B:50:0x00ee, B:15:0x0032), top: B:89:0x0001, inners: #1, #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0176 A[Catch: all -> 0x001a, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x001d, B:12:0x002d, B:16:0x0035, B:18:0x003c, B:20:0x0040, B:23:0x0048, B:25:0x004c, B:26:0x004e, B:27:0x0076, B:29:0x007a, B:30:0x007f, B:32:0x0083, B:33:0x0093, B:35:0x0097, B:36:0x00a7, B:38:0x00ab, B:39:0x00b0, B:43:0x00ca, B:42:0x00b5, B:44:0x00cc, B:46:0x00d0, B:47:0x00d5, B:49:0x00e6, B:52:0x00f7, B:56:0x00ff, B:58:0x0108, B:60:0x0117, B:62:0x0132, B:66:0x014f, B:68:0x0158, B:69:0x0165, B:71:0x0176, B:72:0x0186, B:76:0x01bc, B:79:0x01c1, B:80:0x01c4, B:64:0x013c, B:65:0x0146, B:59:0x010e, B:55:0x00fc, B:50:0x00ee, B:15:0x0032), top: B:89:0x0001, inners: #1, #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void closeDevice(boolean z11) {
        ExchangeThread exchangeThread;
        HandlerThread handlerThread;
        L_landiDownload l_landiDownload;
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
        if (this.downloadFlag && (l_landiDownload = this.landi_download) != null) {
            l_landiDownload.downloadEnd();
        }
        if (z11) {
            if (this.isExchanging) {
                this.isExchanging = false;
            }
            setDeviceState(6);
            this.mSendingState = true;
            this.mShutDownCount = 0;
            CommData commData = new CommData((byte) 83, null);
            this.mAckTimeout = 1000L;
            exchangeData(commData);
            this.mSendingLock.unlock();
            this.mShutDownCondition.block();
            this.mShutDownCondition.close();
            this.mSendingLock.lock();
        }
        Timer timer = this.mWaitDataTimeoutTimer;
        if (timer != null) {
            timer.cancel();
            this.mWaitDataTimeoutTimer = null;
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
                    this.downloadFlag = false;
                    this.needWaitDataTimeout = true;
                }
                this.commMode = -1;
                this.isExchanging = false;
                this.mDeviceState_temp = -1;
                this.isreconnectOpen = false;
                btDeviceCmp = null;
                this.downloadFlag = false;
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
            this.downloadFlag = false;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02f4 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #27 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x008f, B:19:0x009f, B:20:0x00a1, B:23:0x00ba, B:25:0x00c0, B:28:0x00dc, B:30:0x00f3, B:32:0x0112, B:36:0x011a, B:37:0x0129, B:39:0x0131, B:40:0x013a, B:44:0x0155, B:42:0x0142, B:43:0x014c, B:47:0x015f, B:48:0x0169, B:52:0x0184, B:54:0x018b, B:50:0x0171, B:51:0x017b, B:61:0x0196, B:64:0x01ac, B:35:0x0117, B:67:0x01c2, B:69:0x01ca, B:70:0x01d8, B:71:0x0209, B:72:0x0212, B:74:0x022f, B:78:0x024c, B:79:0x0274, B:80:0x027d, B:85:0x0284, B:86:0x0295, B:90:0x02b0, B:88:0x029d, B:89:0x02a7, B:93:0x02bc, B:94:0x02cd, B:98:0x02e8, B:96:0x02d5, B:97:0x02df, B:101:0x02f4, B:103:0x0371, B:183:0x05a0, B:184:0x05bb, B:188:0x05d6, B:190:0x05da, B:192:0x05de, B:195:0x05f1, B:196:0x0617, B:200:0x061f, B:199:0x061c, B:203:0x0637, B:205:0x0652, B:207:0x0661, B:211:0x067e, B:213:0x0687, B:214:0x069b, B:218:0x06b5, B:217:0x06a0, B:219:0x06b7, B:223:0x06bf, B:222:0x06bc, B:209:0x066b, B:210:0x0675, B:206:0x0658, B:186:0x05c3, B:187:0x05cd, B:104:0x0389, B:106:0x0391, B:107:0x0393, B:109:0x039d, B:112:0x03b8, B:114:0x03d9, B:115:0x03e8, B:118:0x0419, B:120:0x042c, B:122:0x0431, B:123:0x0442, B:124:0x0447, B:128:0x0462, B:130:0x0466, B:132:0x0475, B:136:0x0492, B:138:0x0499, B:139:0x049e, B:143:0x04b8, B:142:0x04a3, B:144:0x04ba, B:148:0x04c2, B:147:0x04bf, B:134:0x047f, B:135:0x0489, B:131:0x046c, B:126:0x044f, B:127:0x0459, B:151:0x04d2, B:153:0x04e2, B:154:0x04ef, B:155:0x04fd, B:159:0x0518, B:161:0x051c, B:163:0x052b, B:167:0x0548, B:169:0x054f, B:170:0x0554, B:174:0x056e, B:173:0x0559, B:175:0x0570, B:179:0x0578, B:178:0x0575, B:165:0x0535, B:166:0x053f, B:162:0x0522, B:157:0x0505, B:158:0x050f, B:182:0x0588, B:76:0x0239, B:77:0x0243, B:234:0x06dc, B:237:0x06f4, B:242:0x070e, B:13:0x0045, B:15:0x0049, B:243:0x070f, B:21:0x00a2, B:22:0x00b9), top: B:263:0x0001, inners: #3, #6, #7, #10, #16, #21, #26, #32, #34, #35, #36, #37, #39, #38, #37, #35, #34, #33, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0371 A[Catch: all -> 0x0012, TryCatch #27 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x008f, B:19:0x009f, B:20:0x00a1, B:23:0x00ba, B:25:0x00c0, B:28:0x00dc, B:30:0x00f3, B:32:0x0112, B:36:0x011a, B:37:0x0129, B:39:0x0131, B:40:0x013a, B:44:0x0155, B:42:0x0142, B:43:0x014c, B:47:0x015f, B:48:0x0169, B:52:0x0184, B:54:0x018b, B:50:0x0171, B:51:0x017b, B:61:0x0196, B:64:0x01ac, B:35:0x0117, B:67:0x01c2, B:69:0x01ca, B:70:0x01d8, B:71:0x0209, B:72:0x0212, B:74:0x022f, B:78:0x024c, B:79:0x0274, B:80:0x027d, B:85:0x0284, B:86:0x0295, B:90:0x02b0, B:88:0x029d, B:89:0x02a7, B:93:0x02bc, B:94:0x02cd, B:98:0x02e8, B:96:0x02d5, B:97:0x02df, B:101:0x02f4, B:103:0x0371, B:183:0x05a0, B:184:0x05bb, B:188:0x05d6, B:190:0x05da, B:192:0x05de, B:195:0x05f1, B:196:0x0617, B:200:0x061f, B:199:0x061c, B:203:0x0637, B:205:0x0652, B:207:0x0661, B:211:0x067e, B:213:0x0687, B:214:0x069b, B:218:0x06b5, B:217:0x06a0, B:219:0x06b7, B:223:0x06bf, B:222:0x06bc, B:209:0x066b, B:210:0x0675, B:206:0x0658, B:186:0x05c3, B:187:0x05cd, B:104:0x0389, B:106:0x0391, B:107:0x0393, B:109:0x039d, B:112:0x03b8, B:114:0x03d9, B:115:0x03e8, B:118:0x0419, B:120:0x042c, B:122:0x0431, B:123:0x0442, B:124:0x0447, B:128:0x0462, B:130:0x0466, B:132:0x0475, B:136:0x0492, B:138:0x0499, B:139:0x049e, B:143:0x04b8, B:142:0x04a3, B:144:0x04ba, B:148:0x04c2, B:147:0x04bf, B:134:0x047f, B:135:0x0489, B:131:0x046c, B:126:0x044f, B:127:0x0459, B:151:0x04d2, B:153:0x04e2, B:154:0x04ef, B:155:0x04fd, B:159:0x0518, B:161:0x051c, B:163:0x052b, B:167:0x0548, B:169:0x054f, B:170:0x0554, B:174:0x056e, B:173:0x0559, B:175:0x0570, B:179:0x0578, B:178:0x0575, B:165:0x0535, B:166:0x053f, B:162:0x0522, B:157:0x0505, B:158:0x050f, B:182:0x0588, B:76:0x0239, B:77:0x0243, B:234:0x06dc, B:237:0x06f4, B:242:0x070e, B:13:0x0045, B:15:0x0049, B:243:0x070f, B:21:0x00a2, B:22:0x00b9), top: B:263:0x0001, inners: #3, #6, #7, #10, #16, #21, #26, #32, #34, #35, #36, #37, #39, #38, #37, #35, #34, #33, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0389 A[Catch: all -> 0x0012, TryCatch #27 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x008f, B:19:0x009f, B:20:0x00a1, B:23:0x00ba, B:25:0x00c0, B:28:0x00dc, B:30:0x00f3, B:32:0x0112, B:36:0x011a, B:37:0x0129, B:39:0x0131, B:40:0x013a, B:44:0x0155, B:42:0x0142, B:43:0x014c, B:47:0x015f, B:48:0x0169, B:52:0x0184, B:54:0x018b, B:50:0x0171, B:51:0x017b, B:61:0x0196, B:64:0x01ac, B:35:0x0117, B:67:0x01c2, B:69:0x01ca, B:70:0x01d8, B:71:0x0209, B:72:0x0212, B:74:0x022f, B:78:0x024c, B:79:0x0274, B:80:0x027d, B:85:0x0284, B:86:0x0295, B:90:0x02b0, B:88:0x029d, B:89:0x02a7, B:93:0x02bc, B:94:0x02cd, B:98:0x02e8, B:96:0x02d5, B:97:0x02df, B:101:0x02f4, B:103:0x0371, B:183:0x05a0, B:184:0x05bb, B:188:0x05d6, B:190:0x05da, B:192:0x05de, B:195:0x05f1, B:196:0x0617, B:200:0x061f, B:199:0x061c, B:203:0x0637, B:205:0x0652, B:207:0x0661, B:211:0x067e, B:213:0x0687, B:214:0x069b, B:218:0x06b5, B:217:0x06a0, B:219:0x06b7, B:223:0x06bf, B:222:0x06bc, B:209:0x066b, B:210:0x0675, B:206:0x0658, B:186:0x05c3, B:187:0x05cd, B:104:0x0389, B:106:0x0391, B:107:0x0393, B:109:0x039d, B:112:0x03b8, B:114:0x03d9, B:115:0x03e8, B:118:0x0419, B:120:0x042c, B:122:0x0431, B:123:0x0442, B:124:0x0447, B:128:0x0462, B:130:0x0466, B:132:0x0475, B:136:0x0492, B:138:0x0499, B:139:0x049e, B:143:0x04b8, B:142:0x04a3, B:144:0x04ba, B:148:0x04c2, B:147:0x04bf, B:134:0x047f, B:135:0x0489, B:131:0x046c, B:126:0x044f, B:127:0x0459, B:151:0x04d2, B:153:0x04e2, B:154:0x04ef, B:155:0x04fd, B:159:0x0518, B:161:0x051c, B:163:0x052b, B:167:0x0548, B:169:0x054f, B:170:0x0554, B:174:0x056e, B:173:0x0559, B:175:0x0570, B:179:0x0578, B:178:0x0575, B:165:0x0535, B:166:0x053f, B:162:0x0522, B:157:0x0505, B:158:0x050f, B:182:0x0588, B:76:0x0239, B:77:0x0243, B:234:0x06dc, B:237:0x06f4, B:242:0x070e, B:13:0x0045, B:15:0x0049, B:243:0x070f, B:21:0x00a2, B:22:0x00b9), top: B:263:0x0001, inners: #3, #6, #7, #10, #16, #21, #26, #32, #34, #35, #36, #37, #39, #38, #37, #35, #34, #33, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x05da A[Catch: all -> 0x0012, TryCatch #27 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x008f, B:19:0x009f, B:20:0x00a1, B:23:0x00ba, B:25:0x00c0, B:28:0x00dc, B:30:0x00f3, B:32:0x0112, B:36:0x011a, B:37:0x0129, B:39:0x0131, B:40:0x013a, B:44:0x0155, B:42:0x0142, B:43:0x014c, B:47:0x015f, B:48:0x0169, B:52:0x0184, B:54:0x018b, B:50:0x0171, B:51:0x017b, B:61:0x0196, B:64:0x01ac, B:35:0x0117, B:67:0x01c2, B:69:0x01ca, B:70:0x01d8, B:71:0x0209, B:72:0x0212, B:74:0x022f, B:78:0x024c, B:79:0x0274, B:80:0x027d, B:85:0x0284, B:86:0x0295, B:90:0x02b0, B:88:0x029d, B:89:0x02a7, B:93:0x02bc, B:94:0x02cd, B:98:0x02e8, B:96:0x02d5, B:97:0x02df, B:101:0x02f4, B:103:0x0371, B:183:0x05a0, B:184:0x05bb, B:188:0x05d6, B:190:0x05da, B:192:0x05de, B:195:0x05f1, B:196:0x0617, B:200:0x061f, B:199:0x061c, B:203:0x0637, B:205:0x0652, B:207:0x0661, B:211:0x067e, B:213:0x0687, B:214:0x069b, B:218:0x06b5, B:217:0x06a0, B:219:0x06b7, B:223:0x06bf, B:222:0x06bc, B:209:0x066b, B:210:0x0675, B:206:0x0658, B:186:0x05c3, B:187:0x05cd, B:104:0x0389, B:106:0x0391, B:107:0x0393, B:109:0x039d, B:112:0x03b8, B:114:0x03d9, B:115:0x03e8, B:118:0x0419, B:120:0x042c, B:122:0x0431, B:123:0x0442, B:124:0x0447, B:128:0x0462, B:130:0x0466, B:132:0x0475, B:136:0x0492, B:138:0x0499, B:139:0x049e, B:143:0x04b8, B:142:0x04a3, B:144:0x04ba, B:148:0x04c2, B:147:0x04bf, B:134:0x047f, B:135:0x0489, B:131:0x046c, B:126:0x044f, B:127:0x0459, B:151:0x04d2, B:153:0x04e2, B:154:0x04ef, B:155:0x04fd, B:159:0x0518, B:161:0x051c, B:163:0x052b, B:167:0x0548, B:169:0x054f, B:170:0x0554, B:174:0x056e, B:173:0x0559, B:175:0x0570, B:179:0x0578, B:178:0x0575, B:165:0x0535, B:166:0x053f, B:162:0x0522, B:157:0x0505, B:158:0x050f, B:182:0x0588, B:76:0x0239, B:77:0x0243, B:234:0x06dc, B:237:0x06f4, B:242:0x070e, B:13:0x0045, B:15:0x0049, B:243:0x070f, B:21:0x00a2, B:22:0x00b9), top: B:263:0x0001, inners: #3, #6, #7, #10, #16, #21, #26, #32, #34, #35, #36, #37, #39, #38, #37, #35, #34, #33, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0637 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #27 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x008f, B:19:0x009f, B:20:0x00a1, B:23:0x00ba, B:25:0x00c0, B:28:0x00dc, B:30:0x00f3, B:32:0x0112, B:36:0x011a, B:37:0x0129, B:39:0x0131, B:40:0x013a, B:44:0x0155, B:42:0x0142, B:43:0x014c, B:47:0x015f, B:48:0x0169, B:52:0x0184, B:54:0x018b, B:50:0x0171, B:51:0x017b, B:61:0x0196, B:64:0x01ac, B:35:0x0117, B:67:0x01c2, B:69:0x01ca, B:70:0x01d8, B:71:0x0209, B:72:0x0212, B:74:0x022f, B:78:0x024c, B:79:0x0274, B:80:0x027d, B:85:0x0284, B:86:0x0295, B:90:0x02b0, B:88:0x029d, B:89:0x02a7, B:93:0x02bc, B:94:0x02cd, B:98:0x02e8, B:96:0x02d5, B:97:0x02df, B:101:0x02f4, B:103:0x0371, B:183:0x05a0, B:184:0x05bb, B:188:0x05d6, B:190:0x05da, B:192:0x05de, B:195:0x05f1, B:196:0x0617, B:200:0x061f, B:199:0x061c, B:203:0x0637, B:205:0x0652, B:207:0x0661, B:211:0x067e, B:213:0x0687, B:214:0x069b, B:218:0x06b5, B:217:0x06a0, B:219:0x06b7, B:223:0x06bf, B:222:0x06bc, B:209:0x066b, B:210:0x0675, B:206:0x0658, B:186:0x05c3, B:187:0x05cd, B:104:0x0389, B:106:0x0391, B:107:0x0393, B:109:0x039d, B:112:0x03b8, B:114:0x03d9, B:115:0x03e8, B:118:0x0419, B:120:0x042c, B:122:0x0431, B:123:0x0442, B:124:0x0447, B:128:0x0462, B:130:0x0466, B:132:0x0475, B:136:0x0492, B:138:0x0499, B:139:0x049e, B:143:0x04b8, B:142:0x04a3, B:144:0x04ba, B:148:0x04c2, B:147:0x04bf, B:134:0x047f, B:135:0x0489, B:131:0x046c, B:126:0x044f, B:127:0x0459, B:151:0x04d2, B:153:0x04e2, B:154:0x04ef, B:155:0x04fd, B:159:0x0518, B:161:0x051c, B:163:0x052b, B:167:0x0548, B:169:0x054f, B:170:0x0554, B:174:0x056e, B:173:0x0559, B:175:0x0570, B:179:0x0578, B:178:0x0575, B:165:0x0535, B:166:0x053f, B:162:0x0522, B:157:0x0505, B:158:0x050f, B:182:0x0588, B:76:0x0239, B:77:0x0243, B:234:0x06dc, B:237:0x06f4, B:242:0x070e, B:13:0x0045, B:15:0x0049, B:243:0x070f, B:21:0x00a2, B:22:0x00b9), top: B:263:0x0001, inners: #3, #6, #7, #10, #16, #21, #26, #32, #34, #35, #36, #37, #39, #38, #37, #35, #34, #33, #32, #31, #30, #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x06d4 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06d6 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ca A[Catch: all -> 0x0012, TryCatch #27 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x008f, B:19:0x009f, B:20:0x00a1, B:23:0x00ba, B:25:0x00c0, B:28:0x00dc, B:30:0x00f3, B:32:0x0112, B:36:0x011a, B:37:0x0129, B:39:0x0131, B:40:0x013a, B:44:0x0155, B:42:0x0142, B:43:0x014c, B:47:0x015f, B:48:0x0169, B:52:0x0184, B:54:0x018b, B:50:0x0171, B:51:0x017b, B:61:0x0196, B:64:0x01ac, B:35:0x0117, B:67:0x01c2, B:69:0x01ca, B:70:0x01d8, B:71:0x0209, B:72:0x0212, B:74:0x022f, B:78:0x024c, B:79:0x0274, B:80:0x027d, B:85:0x0284, B:86:0x0295, B:90:0x02b0, B:88:0x029d, B:89:0x02a7, B:93:0x02bc, B:94:0x02cd, B:98:0x02e8, B:96:0x02d5, B:97:0x02df, B:101:0x02f4, B:103:0x0371, B:183:0x05a0, B:184:0x05bb, B:188:0x05d6, B:190:0x05da, B:192:0x05de, B:195:0x05f1, B:196:0x0617, B:200:0x061f, B:199:0x061c, B:203:0x0637, B:205:0x0652, B:207:0x0661, B:211:0x067e, B:213:0x0687, B:214:0x069b, B:218:0x06b5, B:217:0x06a0, B:219:0x06b7, B:223:0x06bf, B:222:0x06bc, B:209:0x066b, B:210:0x0675, B:206:0x0658, B:186:0x05c3, B:187:0x05cd, B:104:0x0389, B:106:0x0391, B:107:0x0393, B:109:0x039d, B:112:0x03b8, B:114:0x03d9, B:115:0x03e8, B:118:0x0419, B:120:0x042c, B:122:0x0431, B:123:0x0442, B:124:0x0447, B:128:0x0462, B:130:0x0466, B:132:0x0475, B:136:0x0492, B:138:0x0499, B:139:0x049e, B:143:0x04b8, B:142:0x04a3, B:144:0x04ba, B:148:0x04c2, B:147:0x04bf, B:134:0x047f, B:135:0x0489, B:131:0x046c, B:126:0x044f, B:127:0x0459, B:151:0x04d2, B:153:0x04e2, B:154:0x04ef, B:155:0x04fd, B:159:0x0518, B:161:0x051c, B:163:0x052b, B:167:0x0548, B:169:0x054f, B:170:0x0554, B:174:0x056e, B:173:0x0559, B:175:0x0570, B:179:0x0578, B:178:0x0575, B:165:0x0535, B:166:0x053f, B:162:0x0522, B:157:0x0505, B:158:0x050f, B:182:0x0588, B:76:0x0239, B:77:0x0243, B:234:0x06dc, B:237:0x06f4, B:242:0x070e, B:13:0x0045, B:15:0x0049, B:243:0x070f, B:21:0x00a2, B:22:0x00b9), top: B:263:0x0001, inners: #3, #6, #7, #10, #16, #21, #26, #32, #34, #35, #36, #37, #39, #38, #37, #35, #34, #33, #32, #31, #30, #28 }] */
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
                        try {
                            mContext.unregisterReceiver(this.sBluezStateReceiver);
                        } catch (IllegalArgumentException unused) {
                            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--IllegalArgumentException");
                        }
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
                            mContext.unregisterReceiver(bluetoothConnectStateRequest);
                            ConnectStateReceiverRegistered = false;
                        } catch (IllegalArgumentException unused5) {
                            BluetoothLog.m114698w(DEBUG_TAG, "tryOpenDevice with callback--Receiver not registered--8--");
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
                                try {
                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                } catch (IllegalArgumentException unused15) {
                                    BluetoothLog.m114694e(DEBUG_TAG, "tryOpenDevice with callback--unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--15");
                                }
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
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.6
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() throws InterruptedException, IOException {
                                        BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                        BluetoothManager_noAck.this.mSetupThreadCancelCondition.open();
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
    /* JADX WARN: Removed duplicated region for block: B:184:0x057e A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0313, B:177:0x0542, B:178:0x055f, B:182:0x057a, B:184:0x057e, B:186:0x0582, B:189:0x0595, B:190:0x05bb, B:194:0x05c3, B:193:0x05c0, B:197:0x05db, B:199:0x05f6, B:201:0x0605, B:205:0x0622, B:207:0x062b, B:208:0x063f, B:212:0x0659, B:211:0x0644, B:213:0x065b, B:217:0x0663, B:216:0x0660, B:203:0x060f, B:204:0x0619, B:200:0x05fc, B:180:0x0567, B:181:0x0571, B:98:0x032b, B:100:0x0333, B:101:0x0335, B:103:0x033f, B:106:0x035a, B:108:0x037b, B:109:0x038a, B:112:0x03bb, B:114:0x03ce, B:116:0x03d3, B:117:0x03e4, B:118:0x03e9, B:122:0x0404, B:124:0x0408, B:126:0x0417, B:130:0x0434, B:132:0x043b, B:133:0x0440, B:137:0x045a, B:136:0x0445, B:138:0x045c, B:142:0x0464, B:141:0x0461, B:128:0x0421, B:129:0x042b, B:125:0x040e, B:120:0x03f1, B:121:0x03fb, B:145:0x0474, B:147:0x0484, B:148:0x0491, B:149:0x049f, B:153:0x04ba, B:155:0x04be, B:157:0x04cd, B:161:0x04ea, B:163:0x04f1, B:164:0x04f6, B:168:0x0510, B:167:0x04fb, B:169:0x0512, B:173:0x051a, B:172:0x0517, B:159:0x04d7, B:160:0x04e1, B:156:0x04c4, B:151:0x04a7, B:152:0x04b1, B:176:0x052a, B:70:0x0224, B:71:0x022e, B:229:0x0681, B:232:0x0699, B:237:0x06b3, B:15:0x008d, B:16:0x00a4), top: B:253:0x0001, inners: #3, #4, #7, #8, #22, #26, #34, #38, #39, #38, #37, #35, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05db A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0313, B:177:0x0542, B:178:0x055f, B:182:0x057a, B:184:0x057e, B:186:0x0582, B:189:0x0595, B:190:0x05bb, B:194:0x05c3, B:193:0x05c0, B:197:0x05db, B:199:0x05f6, B:201:0x0605, B:205:0x0622, B:207:0x062b, B:208:0x063f, B:212:0x0659, B:211:0x0644, B:213:0x065b, B:217:0x0663, B:216:0x0660, B:203:0x060f, B:204:0x0619, B:200:0x05fc, B:180:0x0567, B:181:0x0571, B:98:0x032b, B:100:0x0333, B:101:0x0335, B:103:0x033f, B:106:0x035a, B:108:0x037b, B:109:0x038a, B:112:0x03bb, B:114:0x03ce, B:116:0x03d3, B:117:0x03e4, B:118:0x03e9, B:122:0x0404, B:124:0x0408, B:126:0x0417, B:130:0x0434, B:132:0x043b, B:133:0x0440, B:137:0x045a, B:136:0x0445, B:138:0x045c, B:142:0x0464, B:141:0x0461, B:128:0x0421, B:129:0x042b, B:125:0x040e, B:120:0x03f1, B:121:0x03fb, B:145:0x0474, B:147:0x0484, B:148:0x0491, B:149:0x049f, B:153:0x04ba, B:155:0x04be, B:157:0x04cd, B:161:0x04ea, B:163:0x04f1, B:164:0x04f6, B:168:0x0510, B:167:0x04fb, B:169:0x0512, B:173:0x051a, B:172:0x0517, B:159:0x04d7, B:160:0x04e1, B:156:0x04c4, B:151:0x04a7, B:152:0x04b1, B:176:0x052a, B:70:0x0224, B:71:0x022e, B:229:0x0681, B:232:0x0699, B:237:0x06b3, B:15:0x008d, B:16:0x00a4), top: B:253:0x0001, inners: #3, #4, #7, #8, #22, #26, #34, #38, #39, #38, #37, #35, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0678 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x067b A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x021a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b5 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0313, B:177:0x0542, B:178:0x055f, B:182:0x057a, B:184:0x057e, B:186:0x0582, B:189:0x0595, B:190:0x05bb, B:194:0x05c3, B:193:0x05c0, B:197:0x05db, B:199:0x05f6, B:201:0x0605, B:205:0x0622, B:207:0x062b, B:208:0x063f, B:212:0x0659, B:211:0x0644, B:213:0x065b, B:217:0x0663, B:216:0x0660, B:203:0x060f, B:204:0x0619, B:200:0x05fc, B:180:0x0567, B:181:0x0571, B:98:0x032b, B:100:0x0333, B:101:0x0335, B:103:0x033f, B:106:0x035a, B:108:0x037b, B:109:0x038a, B:112:0x03bb, B:114:0x03ce, B:116:0x03d3, B:117:0x03e4, B:118:0x03e9, B:122:0x0404, B:124:0x0408, B:126:0x0417, B:130:0x0434, B:132:0x043b, B:133:0x0440, B:137:0x045a, B:136:0x0445, B:138:0x045c, B:142:0x0464, B:141:0x0461, B:128:0x0421, B:129:0x042b, B:125:0x040e, B:120:0x03f1, B:121:0x03fb, B:145:0x0474, B:147:0x0484, B:148:0x0491, B:149:0x049f, B:153:0x04ba, B:155:0x04be, B:157:0x04cd, B:161:0x04ea, B:163:0x04f1, B:164:0x04f6, B:168:0x0510, B:167:0x04fb, B:169:0x0512, B:173:0x051a, B:172:0x0517, B:159:0x04d7, B:160:0x04e1, B:156:0x04c4, B:151:0x04a7, B:152:0x04b1, B:176:0x052a, B:70:0x0224, B:71:0x022e, B:229:0x0681, B:232:0x0699, B:237:0x06b3, B:15:0x008d, B:16:0x00a4), top: B:253:0x0001, inners: #3, #4, #7, #8, #22, #26, #34, #38, #39, #38, #37, #35, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02df A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0313, B:177:0x0542, B:178:0x055f, B:182:0x057a, B:184:0x057e, B:186:0x0582, B:189:0x0595, B:190:0x05bb, B:194:0x05c3, B:193:0x05c0, B:197:0x05db, B:199:0x05f6, B:201:0x0605, B:205:0x0622, B:207:0x062b, B:208:0x063f, B:212:0x0659, B:211:0x0644, B:213:0x065b, B:217:0x0663, B:216:0x0660, B:203:0x060f, B:204:0x0619, B:200:0x05fc, B:180:0x0567, B:181:0x0571, B:98:0x032b, B:100:0x0333, B:101:0x0335, B:103:0x033f, B:106:0x035a, B:108:0x037b, B:109:0x038a, B:112:0x03bb, B:114:0x03ce, B:116:0x03d3, B:117:0x03e4, B:118:0x03e9, B:122:0x0404, B:124:0x0408, B:126:0x0417, B:130:0x0434, B:132:0x043b, B:133:0x0440, B:137:0x045a, B:136:0x0445, B:138:0x045c, B:142:0x0464, B:141:0x0461, B:128:0x0421, B:129:0x042b, B:125:0x040e, B:120:0x03f1, B:121:0x03fb, B:145:0x0474, B:147:0x0484, B:148:0x0491, B:149:0x049f, B:153:0x04ba, B:155:0x04be, B:157:0x04cd, B:161:0x04ea, B:163:0x04f1, B:164:0x04f6, B:168:0x0510, B:167:0x04fb, B:169:0x0512, B:173:0x051a, B:172:0x0517, B:159:0x04d7, B:160:0x04e1, B:156:0x04c4, B:151:0x04a7, B:152:0x04b1, B:176:0x052a, B:70:0x0224, B:71:0x022e, B:229:0x0681, B:232:0x0699, B:237:0x06b3, B:15:0x008d, B:16:0x00a4), top: B:253:0x0001, inners: #3, #4, #7, #8, #22, #26, #34, #38, #39, #38, #37, #35, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0313 A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0313, B:177:0x0542, B:178:0x055f, B:182:0x057a, B:184:0x057e, B:186:0x0582, B:189:0x0595, B:190:0x05bb, B:194:0x05c3, B:193:0x05c0, B:197:0x05db, B:199:0x05f6, B:201:0x0605, B:205:0x0622, B:207:0x062b, B:208:0x063f, B:212:0x0659, B:211:0x0644, B:213:0x065b, B:217:0x0663, B:216:0x0660, B:203:0x060f, B:204:0x0619, B:200:0x05fc, B:180:0x0567, B:181:0x0571, B:98:0x032b, B:100:0x0333, B:101:0x0335, B:103:0x033f, B:106:0x035a, B:108:0x037b, B:109:0x038a, B:112:0x03bb, B:114:0x03ce, B:116:0x03d3, B:117:0x03e4, B:118:0x03e9, B:122:0x0404, B:124:0x0408, B:126:0x0417, B:130:0x0434, B:132:0x043b, B:133:0x0440, B:137:0x045a, B:136:0x0445, B:138:0x045c, B:142:0x0464, B:141:0x0461, B:128:0x0421, B:129:0x042b, B:125:0x040e, B:120:0x03f1, B:121:0x03fb, B:145:0x0474, B:147:0x0484, B:148:0x0491, B:149:0x049f, B:153:0x04ba, B:155:0x04be, B:157:0x04cd, B:161:0x04ea, B:163:0x04f1, B:164:0x04f6, B:168:0x0510, B:167:0x04fb, B:169:0x0512, B:173:0x051a, B:172:0x0517, B:159:0x04d7, B:160:0x04e1, B:156:0x04c4, B:151:0x04a7, B:152:0x04b1, B:176:0x052a, B:70:0x0224, B:71:0x022e, B:229:0x0681, B:232:0x0699, B:237:0x06b3, B:15:0x008d, B:16:0x00a4), top: B:253:0x0001, inners: #3, #4, #7, #8, #22, #26, #34, #38, #39, #38, #37, #35, #34, #33, #32, #30, #29, #28, #27, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x032b A[Catch: all -> 0x0012, TryCatch #31 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x007a, B:13:0x008a, B:14:0x008c, B:17:0x00a5, B:19:0x00ab, B:22:0x00c7, B:24:0x00de, B:26:0x00fd, B:30:0x0105, B:31:0x0114, B:33:0x011c, B:34:0x0125, B:38:0x0140, B:36:0x012d, B:37:0x0137, B:41:0x014a, B:42:0x0154, B:46:0x016f, B:48:0x0176, B:44:0x015c, B:45:0x0166, B:55:0x0181, B:58:0x0197, B:29:0x0102, B:61:0x01ad, B:63:0x01b5, B:64:0x01c3, B:65:0x01f4, B:66:0x01fd, B:68:0x021a, B:72:0x0237, B:73:0x025f, B:74:0x0268, B:79:0x026f, B:80:0x0280, B:84:0x029b, B:82:0x0288, B:83:0x0292, B:87:0x02a7, B:88:0x02b8, B:92:0x02d3, B:90:0x02c0, B:91:0x02ca, B:95:0x02df, B:97:0x0313, B:177:0x0542, B:178:0x055f, B:182:0x057a, B:184:0x057e, B:186:0x0582, B:189:0x0595, B:190:0x05bb, B:194:0x05c3, B:193:0x05c0, B:197:0x05db, B:199:0x05f6, B:201:0x0605, B:205:0x0622, B:207:0x062b, B:208:0x063f, B:212:0x0659, B:211:0x0644, B:213:0x065b, B:217:0x0663, B:216:0x0660, B:203:0x060f, B:204:0x0619, B:200:0x05fc, B:180:0x0567, B:181:0x0571, B:98:0x032b, B:100:0x0333, B:101:0x0335, B:103:0x033f, B:106:0x035a, B:108:0x037b, B:109:0x038a, B:112:0x03bb, B:114:0x03ce, B:116:0x03d3, B:117:0x03e4, B:118:0x03e9, B:122:0x0404, B:124:0x0408, B:126:0x0417, B:130:0x0434, B:132:0x043b, B:133:0x0440, B:137:0x045a, B:136:0x0445, B:138:0x045c, B:142:0x0464, B:141:0x0461, B:128:0x0421, B:129:0x042b, B:125:0x040e, B:120:0x03f1, B:121:0x03fb, B:145:0x0474, B:147:0x0484, B:148:0x0491, B:149:0x049f, B:153:0x04ba, B:155:0x04be, B:157:0x04cd, B:161:0x04ea, B:163:0x04f1, B:164:0x04f6, B:168:0x0510, B:167:0x04fb, B:169:0x0512, B:173:0x051a, B:172:0x0517, B:159:0x04d7, B:160:0x04e1, B:156:0x04c4, B:151:0x04a7, B:152:0x04b1, B:176:0x052a, B:70:0x0224, B:71:0x022e, B:229:0x0681, B:232:0x0699, B:237:0x06b3, B:15:0x008d, B:16:0x00a4), top: B:253:0x0001, inners: #3, #4, #7, #8, #22, #26, #34, #38, #39, #38, #37, #35, #34, #33, #32, #30, #29, #28, #27, #26 }] */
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
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.8
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() throws InterruptedException, IOException {
                                        BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                        BluetoothManager_noAck.this.mSetupThreadCancelCondition.open();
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
                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                            } catch (IllegalArgumentException unused19) {
                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--3-2");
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
    /* JADX WARN: Removed duplicated region for block: B:101:0x02f8 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #26 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0093, B:19:0x00a3, B:20:0x00a5, B:23:0x00be, B:25:0x00c4, B:28:0x00e0, B:30:0x00f7, B:32:0x0116, B:36:0x011e, B:37:0x012d, B:39:0x0135, B:40:0x013e, B:44:0x0159, B:42:0x0146, B:43:0x0150, B:47:0x0163, B:48:0x016d, B:52:0x0188, B:54:0x018f, B:50:0x0175, B:51:0x017f, B:61:0x019a, B:64:0x01b0, B:35:0x011b, B:67:0x01c6, B:69:0x01ce, B:70:0x01dc, B:71:0x020d, B:72:0x0216, B:74:0x0233, B:78:0x0250, B:79:0x0278, B:80:0x0281, B:85:0x0288, B:86:0x0299, B:90:0x02b4, B:88:0x02a1, B:89:0x02ab, B:93:0x02c0, B:94:0x02d1, B:98:0x02ec, B:96:0x02d9, B:97:0x02e3, B:101:0x02f8, B:103:0x032c, B:183:0x055b, B:184:0x0578, B:188:0x0593, B:190:0x0597, B:192:0x059b, B:195:0x05ae, B:196:0x05d4, B:200:0x05dc, B:199:0x05d9, B:203:0x05f4, B:205:0x060f, B:207:0x061e, B:211:0x063b, B:213:0x0644, B:214:0x0658, B:218:0x0672, B:217:0x065d, B:219:0x0674, B:223:0x067c, B:222:0x0679, B:209:0x0628, B:210:0x0632, B:206:0x0615, B:186:0x0580, B:187:0x058a, B:104:0x0344, B:106:0x034c, B:107:0x034e, B:109:0x0358, B:112:0x0373, B:114:0x0394, B:115:0x03a3, B:118:0x03d4, B:120:0x03e7, B:122:0x03ec, B:123:0x03fd, B:124:0x0402, B:128:0x041d, B:130:0x0421, B:132:0x0430, B:136:0x044d, B:138:0x0454, B:139:0x0459, B:143:0x0473, B:142:0x045e, B:144:0x0475, B:148:0x047d, B:147:0x047a, B:134:0x043a, B:135:0x0444, B:131:0x0427, B:126:0x040a, B:127:0x0414, B:151:0x048d, B:153:0x049d, B:154:0x04aa, B:155:0x04b8, B:159:0x04d3, B:161:0x04d7, B:163:0x04e6, B:167:0x0503, B:169:0x050a, B:170:0x050f, B:174:0x0529, B:173:0x0514, B:175:0x052b, B:179:0x0533, B:178:0x0530, B:165:0x04f0, B:166:0x04fa, B:162:0x04dd, B:157:0x04c0, B:158:0x04ca, B:182:0x0543, B:76:0x023d, B:77:0x0247, B:234:0x0699, B:237:0x06b1, B:242:0x06cb, B:13:0x0045, B:15:0x0049, B:243:0x06cc, B:21:0x00a6, B:22:0x00bd), top: B:261:0x0001, inners: #1, #7, #11, #12, #18, #22, #27, #30, #33, #35, #37, #38, #39, #37, #36, #35, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x032c A[Catch: all -> 0x0012, TryCatch #26 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0093, B:19:0x00a3, B:20:0x00a5, B:23:0x00be, B:25:0x00c4, B:28:0x00e0, B:30:0x00f7, B:32:0x0116, B:36:0x011e, B:37:0x012d, B:39:0x0135, B:40:0x013e, B:44:0x0159, B:42:0x0146, B:43:0x0150, B:47:0x0163, B:48:0x016d, B:52:0x0188, B:54:0x018f, B:50:0x0175, B:51:0x017f, B:61:0x019a, B:64:0x01b0, B:35:0x011b, B:67:0x01c6, B:69:0x01ce, B:70:0x01dc, B:71:0x020d, B:72:0x0216, B:74:0x0233, B:78:0x0250, B:79:0x0278, B:80:0x0281, B:85:0x0288, B:86:0x0299, B:90:0x02b4, B:88:0x02a1, B:89:0x02ab, B:93:0x02c0, B:94:0x02d1, B:98:0x02ec, B:96:0x02d9, B:97:0x02e3, B:101:0x02f8, B:103:0x032c, B:183:0x055b, B:184:0x0578, B:188:0x0593, B:190:0x0597, B:192:0x059b, B:195:0x05ae, B:196:0x05d4, B:200:0x05dc, B:199:0x05d9, B:203:0x05f4, B:205:0x060f, B:207:0x061e, B:211:0x063b, B:213:0x0644, B:214:0x0658, B:218:0x0672, B:217:0x065d, B:219:0x0674, B:223:0x067c, B:222:0x0679, B:209:0x0628, B:210:0x0632, B:206:0x0615, B:186:0x0580, B:187:0x058a, B:104:0x0344, B:106:0x034c, B:107:0x034e, B:109:0x0358, B:112:0x0373, B:114:0x0394, B:115:0x03a3, B:118:0x03d4, B:120:0x03e7, B:122:0x03ec, B:123:0x03fd, B:124:0x0402, B:128:0x041d, B:130:0x0421, B:132:0x0430, B:136:0x044d, B:138:0x0454, B:139:0x0459, B:143:0x0473, B:142:0x045e, B:144:0x0475, B:148:0x047d, B:147:0x047a, B:134:0x043a, B:135:0x0444, B:131:0x0427, B:126:0x040a, B:127:0x0414, B:151:0x048d, B:153:0x049d, B:154:0x04aa, B:155:0x04b8, B:159:0x04d3, B:161:0x04d7, B:163:0x04e6, B:167:0x0503, B:169:0x050a, B:170:0x050f, B:174:0x0529, B:173:0x0514, B:175:0x052b, B:179:0x0533, B:178:0x0530, B:165:0x04f0, B:166:0x04fa, B:162:0x04dd, B:157:0x04c0, B:158:0x04ca, B:182:0x0543, B:76:0x023d, B:77:0x0247, B:234:0x0699, B:237:0x06b1, B:242:0x06cb, B:13:0x0045, B:15:0x0049, B:243:0x06cc, B:21:0x00a6, B:22:0x00bd), top: B:261:0x0001, inners: #1, #7, #11, #12, #18, #22, #27, #30, #33, #35, #37, #38, #39, #37, #36, #35, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0344 A[Catch: all -> 0x0012, TryCatch #26 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0093, B:19:0x00a3, B:20:0x00a5, B:23:0x00be, B:25:0x00c4, B:28:0x00e0, B:30:0x00f7, B:32:0x0116, B:36:0x011e, B:37:0x012d, B:39:0x0135, B:40:0x013e, B:44:0x0159, B:42:0x0146, B:43:0x0150, B:47:0x0163, B:48:0x016d, B:52:0x0188, B:54:0x018f, B:50:0x0175, B:51:0x017f, B:61:0x019a, B:64:0x01b0, B:35:0x011b, B:67:0x01c6, B:69:0x01ce, B:70:0x01dc, B:71:0x020d, B:72:0x0216, B:74:0x0233, B:78:0x0250, B:79:0x0278, B:80:0x0281, B:85:0x0288, B:86:0x0299, B:90:0x02b4, B:88:0x02a1, B:89:0x02ab, B:93:0x02c0, B:94:0x02d1, B:98:0x02ec, B:96:0x02d9, B:97:0x02e3, B:101:0x02f8, B:103:0x032c, B:183:0x055b, B:184:0x0578, B:188:0x0593, B:190:0x0597, B:192:0x059b, B:195:0x05ae, B:196:0x05d4, B:200:0x05dc, B:199:0x05d9, B:203:0x05f4, B:205:0x060f, B:207:0x061e, B:211:0x063b, B:213:0x0644, B:214:0x0658, B:218:0x0672, B:217:0x065d, B:219:0x0674, B:223:0x067c, B:222:0x0679, B:209:0x0628, B:210:0x0632, B:206:0x0615, B:186:0x0580, B:187:0x058a, B:104:0x0344, B:106:0x034c, B:107:0x034e, B:109:0x0358, B:112:0x0373, B:114:0x0394, B:115:0x03a3, B:118:0x03d4, B:120:0x03e7, B:122:0x03ec, B:123:0x03fd, B:124:0x0402, B:128:0x041d, B:130:0x0421, B:132:0x0430, B:136:0x044d, B:138:0x0454, B:139:0x0459, B:143:0x0473, B:142:0x045e, B:144:0x0475, B:148:0x047d, B:147:0x047a, B:134:0x043a, B:135:0x0444, B:131:0x0427, B:126:0x040a, B:127:0x0414, B:151:0x048d, B:153:0x049d, B:154:0x04aa, B:155:0x04b8, B:159:0x04d3, B:161:0x04d7, B:163:0x04e6, B:167:0x0503, B:169:0x050a, B:170:0x050f, B:174:0x0529, B:173:0x0514, B:175:0x052b, B:179:0x0533, B:178:0x0530, B:165:0x04f0, B:166:0x04fa, B:162:0x04dd, B:157:0x04c0, B:158:0x04ca, B:182:0x0543, B:76:0x023d, B:77:0x0247, B:234:0x0699, B:237:0x06b1, B:242:0x06cb, B:13:0x0045, B:15:0x0049, B:243:0x06cc, B:21:0x00a6, B:22:0x00bd), top: B:261:0x0001, inners: #1, #7, #11, #12, #18, #22, #27, #30, #33, #35, #37, #38, #39, #37, #36, #35, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0597 A[Catch: all -> 0x0012, TryCatch #26 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0093, B:19:0x00a3, B:20:0x00a5, B:23:0x00be, B:25:0x00c4, B:28:0x00e0, B:30:0x00f7, B:32:0x0116, B:36:0x011e, B:37:0x012d, B:39:0x0135, B:40:0x013e, B:44:0x0159, B:42:0x0146, B:43:0x0150, B:47:0x0163, B:48:0x016d, B:52:0x0188, B:54:0x018f, B:50:0x0175, B:51:0x017f, B:61:0x019a, B:64:0x01b0, B:35:0x011b, B:67:0x01c6, B:69:0x01ce, B:70:0x01dc, B:71:0x020d, B:72:0x0216, B:74:0x0233, B:78:0x0250, B:79:0x0278, B:80:0x0281, B:85:0x0288, B:86:0x0299, B:90:0x02b4, B:88:0x02a1, B:89:0x02ab, B:93:0x02c0, B:94:0x02d1, B:98:0x02ec, B:96:0x02d9, B:97:0x02e3, B:101:0x02f8, B:103:0x032c, B:183:0x055b, B:184:0x0578, B:188:0x0593, B:190:0x0597, B:192:0x059b, B:195:0x05ae, B:196:0x05d4, B:200:0x05dc, B:199:0x05d9, B:203:0x05f4, B:205:0x060f, B:207:0x061e, B:211:0x063b, B:213:0x0644, B:214:0x0658, B:218:0x0672, B:217:0x065d, B:219:0x0674, B:223:0x067c, B:222:0x0679, B:209:0x0628, B:210:0x0632, B:206:0x0615, B:186:0x0580, B:187:0x058a, B:104:0x0344, B:106:0x034c, B:107:0x034e, B:109:0x0358, B:112:0x0373, B:114:0x0394, B:115:0x03a3, B:118:0x03d4, B:120:0x03e7, B:122:0x03ec, B:123:0x03fd, B:124:0x0402, B:128:0x041d, B:130:0x0421, B:132:0x0430, B:136:0x044d, B:138:0x0454, B:139:0x0459, B:143:0x0473, B:142:0x045e, B:144:0x0475, B:148:0x047d, B:147:0x047a, B:134:0x043a, B:135:0x0444, B:131:0x0427, B:126:0x040a, B:127:0x0414, B:151:0x048d, B:153:0x049d, B:154:0x04aa, B:155:0x04b8, B:159:0x04d3, B:161:0x04d7, B:163:0x04e6, B:167:0x0503, B:169:0x050a, B:170:0x050f, B:174:0x0529, B:173:0x0514, B:175:0x052b, B:179:0x0533, B:178:0x0530, B:165:0x04f0, B:166:0x04fa, B:162:0x04dd, B:157:0x04c0, B:158:0x04ca, B:182:0x0543, B:76:0x023d, B:77:0x0247, B:234:0x0699, B:237:0x06b1, B:242:0x06cb, B:13:0x0045, B:15:0x0049, B:243:0x06cc, B:21:0x00a6, B:22:0x00bd), top: B:261:0x0001, inners: #1, #7, #11, #12, #18, #22, #27, #30, #33, #35, #37, #38, #39, #37, #36, #35, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05f4 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #26 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0093, B:19:0x00a3, B:20:0x00a5, B:23:0x00be, B:25:0x00c4, B:28:0x00e0, B:30:0x00f7, B:32:0x0116, B:36:0x011e, B:37:0x012d, B:39:0x0135, B:40:0x013e, B:44:0x0159, B:42:0x0146, B:43:0x0150, B:47:0x0163, B:48:0x016d, B:52:0x0188, B:54:0x018f, B:50:0x0175, B:51:0x017f, B:61:0x019a, B:64:0x01b0, B:35:0x011b, B:67:0x01c6, B:69:0x01ce, B:70:0x01dc, B:71:0x020d, B:72:0x0216, B:74:0x0233, B:78:0x0250, B:79:0x0278, B:80:0x0281, B:85:0x0288, B:86:0x0299, B:90:0x02b4, B:88:0x02a1, B:89:0x02ab, B:93:0x02c0, B:94:0x02d1, B:98:0x02ec, B:96:0x02d9, B:97:0x02e3, B:101:0x02f8, B:103:0x032c, B:183:0x055b, B:184:0x0578, B:188:0x0593, B:190:0x0597, B:192:0x059b, B:195:0x05ae, B:196:0x05d4, B:200:0x05dc, B:199:0x05d9, B:203:0x05f4, B:205:0x060f, B:207:0x061e, B:211:0x063b, B:213:0x0644, B:214:0x0658, B:218:0x0672, B:217:0x065d, B:219:0x0674, B:223:0x067c, B:222:0x0679, B:209:0x0628, B:210:0x0632, B:206:0x0615, B:186:0x0580, B:187:0x058a, B:104:0x0344, B:106:0x034c, B:107:0x034e, B:109:0x0358, B:112:0x0373, B:114:0x0394, B:115:0x03a3, B:118:0x03d4, B:120:0x03e7, B:122:0x03ec, B:123:0x03fd, B:124:0x0402, B:128:0x041d, B:130:0x0421, B:132:0x0430, B:136:0x044d, B:138:0x0454, B:139:0x0459, B:143:0x0473, B:142:0x045e, B:144:0x0475, B:148:0x047d, B:147:0x047a, B:134:0x043a, B:135:0x0444, B:131:0x0427, B:126:0x040a, B:127:0x0414, B:151:0x048d, B:153:0x049d, B:154:0x04aa, B:155:0x04b8, B:159:0x04d3, B:161:0x04d7, B:163:0x04e6, B:167:0x0503, B:169:0x050a, B:170:0x050f, B:174:0x0529, B:173:0x0514, B:175:0x052b, B:179:0x0533, B:178:0x0530, B:165:0x04f0, B:166:0x04fa, B:162:0x04dd, B:157:0x04c0, B:158:0x04ca, B:182:0x0543, B:76:0x023d, B:77:0x0247, B:234:0x0699, B:237:0x06b1, B:242:0x06cb, B:13:0x0045, B:15:0x0049, B:243:0x06cc, B:21:0x00a6, B:22:0x00bd), top: B:261:0x0001, inners: #1, #7, #11, #12, #18, #22, #27, #30, #33, #35, #37, #38, #39, #37, #36, #35, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0691 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0693 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0233 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ce A[Catch: all -> 0x0012, TryCatch #26 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x0093, B:19:0x00a3, B:20:0x00a5, B:23:0x00be, B:25:0x00c4, B:28:0x00e0, B:30:0x00f7, B:32:0x0116, B:36:0x011e, B:37:0x012d, B:39:0x0135, B:40:0x013e, B:44:0x0159, B:42:0x0146, B:43:0x0150, B:47:0x0163, B:48:0x016d, B:52:0x0188, B:54:0x018f, B:50:0x0175, B:51:0x017f, B:61:0x019a, B:64:0x01b0, B:35:0x011b, B:67:0x01c6, B:69:0x01ce, B:70:0x01dc, B:71:0x020d, B:72:0x0216, B:74:0x0233, B:78:0x0250, B:79:0x0278, B:80:0x0281, B:85:0x0288, B:86:0x0299, B:90:0x02b4, B:88:0x02a1, B:89:0x02ab, B:93:0x02c0, B:94:0x02d1, B:98:0x02ec, B:96:0x02d9, B:97:0x02e3, B:101:0x02f8, B:103:0x032c, B:183:0x055b, B:184:0x0578, B:188:0x0593, B:190:0x0597, B:192:0x059b, B:195:0x05ae, B:196:0x05d4, B:200:0x05dc, B:199:0x05d9, B:203:0x05f4, B:205:0x060f, B:207:0x061e, B:211:0x063b, B:213:0x0644, B:214:0x0658, B:218:0x0672, B:217:0x065d, B:219:0x0674, B:223:0x067c, B:222:0x0679, B:209:0x0628, B:210:0x0632, B:206:0x0615, B:186:0x0580, B:187:0x058a, B:104:0x0344, B:106:0x034c, B:107:0x034e, B:109:0x0358, B:112:0x0373, B:114:0x0394, B:115:0x03a3, B:118:0x03d4, B:120:0x03e7, B:122:0x03ec, B:123:0x03fd, B:124:0x0402, B:128:0x041d, B:130:0x0421, B:132:0x0430, B:136:0x044d, B:138:0x0454, B:139:0x0459, B:143:0x0473, B:142:0x045e, B:144:0x0475, B:148:0x047d, B:147:0x047a, B:134:0x043a, B:135:0x0444, B:131:0x0427, B:126:0x040a, B:127:0x0414, B:151:0x048d, B:153:0x049d, B:154:0x04aa, B:155:0x04b8, B:159:0x04d3, B:161:0x04d7, B:163:0x04e6, B:167:0x0503, B:169:0x050a, B:170:0x050f, B:174:0x0529, B:173:0x0514, B:175:0x052b, B:179:0x0533, B:178:0x0530, B:165:0x04f0, B:166:0x04fa, B:162:0x04dd, B:157:0x04c0, B:158:0x04ca, B:182:0x0543, B:76:0x023d, B:77:0x0247, B:234:0x0699, B:237:0x06b1, B:242:0x06cb, B:13:0x0045, B:15:0x0049, B:243:0x06cc, B:21:0x00a6, B:22:0x00bd), top: B:261:0x0001, inners: #1, #7, #11, #12, #18, #22, #27, #30, #33, #35, #37, #38, #39, #37, #36, #35, #34, #33, #32, #31, #30, #29 }] */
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
                            try {
                                mContext.unregisterReceiver(bluetoothConnectStateRequest);
                                ConnectStateReceiverRegistered = false;
                            } catch (Exception unused5) {
                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--35--");
                            }
                        } catch (IllegalArgumentException unused6) {
                            BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--9--");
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
                                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                            } catch (IllegalArgumentException unused11) {
                                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--10");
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
                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                } catch (IllegalArgumentException unused15) {
                                    BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--12");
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
                                    new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.10
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() throws InterruptedException, IOException {
                                            BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                            BluetoothManager_noAck.this.mSetupThreadCancelCondition.open();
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
    /* JADX WARN: Removed duplicated region for block: B:101:0x02f4 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x008f, B:19:0x009f, B:20:0x00a1, B:23:0x00ba, B:25:0x00c0, B:28:0x00dc, B:30:0x00f3, B:32:0x0112, B:36:0x011a, B:37:0x0129, B:39:0x0131, B:40:0x013a, B:44:0x0155, B:42:0x0142, B:43:0x014c, B:47:0x015f, B:48:0x0169, B:52:0x0184, B:54:0x018b, B:50:0x0171, B:51:0x017b, B:61:0x0196, B:64:0x01ac, B:35:0x0117, B:67:0x01c2, B:69:0x01ca, B:70:0x01d8, B:71:0x0209, B:72:0x0212, B:74:0x022f, B:78:0x024c, B:79:0x0274, B:80:0x027d, B:85:0x0284, B:86:0x0295, B:90:0x02b0, B:88:0x029d, B:89:0x02a7, B:93:0x02bc, B:94:0x02cd, B:98:0x02e8, B:96:0x02d5, B:97:0x02df, B:101:0x02f4, B:103:0x0328, B:183:0x0557, B:184:0x0574, B:188:0x058f, B:190:0x0593, B:192:0x0597, B:195:0x05aa, B:196:0x05d0, B:200:0x05d8, B:199:0x05d5, B:203:0x05f0, B:205:0x060b, B:207:0x061a, B:211:0x0637, B:213:0x0640, B:214:0x0654, B:218:0x066e, B:217:0x0659, B:219:0x0670, B:223:0x0678, B:222:0x0675, B:209:0x0624, B:210:0x062e, B:206:0x0611, B:186:0x057c, B:187:0x0586, B:104:0x0340, B:106:0x0348, B:107:0x034a, B:109:0x0354, B:112:0x036f, B:114:0x0390, B:115:0x039f, B:118:0x03d0, B:120:0x03e3, B:122:0x03e8, B:123:0x03f9, B:124:0x03fe, B:128:0x0419, B:130:0x041d, B:132:0x042c, B:136:0x0449, B:138:0x0450, B:139:0x0455, B:143:0x046f, B:142:0x045a, B:144:0x0471, B:148:0x0479, B:147:0x0476, B:134:0x0436, B:135:0x0440, B:131:0x0423, B:126:0x0406, B:127:0x0410, B:151:0x0489, B:153:0x0499, B:154:0x04a6, B:155:0x04b4, B:159:0x04cf, B:161:0x04d3, B:163:0x04e2, B:167:0x04ff, B:169:0x0506, B:170:0x050b, B:174:0x0525, B:173:0x0510, B:175:0x0527, B:179:0x052f, B:178:0x052c, B:165:0x04ec, B:166:0x04f6, B:162:0x04d9, B:157:0x04bc, B:158:0x04c6, B:182:0x053f, B:76:0x0239, B:77:0x0243, B:234:0x0695, B:237:0x06ad, B:242:0x06c7, B:13:0x0045, B:15:0x0049, B:243:0x06c8, B:21:0x00a2, B:22:0x00b9), top: B:267:0x0001, inners: #1, #5, #6, #12, #15, #17, #19, #27, #29, #30, #35, #36, #37, #38, #39, #36, #35, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0328 A[Catch: all -> 0x0012, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x008f, B:19:0x009f, B:20:0x00a1, B:23:0x00ba, B:25:0x00c0, B:28:0x00dc, B:30:0x00f3, B:32:0x0112, B:36:0x011a, B:37:0x0129, B:39:0x0131, B:40:0x013a, B:44:0x0155, B:42:0x0142, B:43:0x014c, B:47:0x015f, B:48:0x0169, B:52:0x0184, B:54:0x018b, B:50:0x0171, B:51:0x017b, B:61:0x0196, B:64:0x01ac, B:35:0x0117, B:67:0x01c2, B:69:0x01ca, B:70:0x01d8, B:71:0x0209, B:72:0x0212, B:74:0x022f, B:78:0x024c, B:79:0x0274, B:80:0x027d, B:85:0x0284, B:86:0x0295, B:90:0x02b0, B:88:0x029d, B:89:0x02a7, B:93:0x02bc, B:94:0x02cd, B:98:0x02e8, B:96:0x02d5, B:97:0x02df, B:101:0x02f4, B:103:0x0328, B:183:0x0557, B:184:0x0574, B:188:0x058f, B:190:0x0593, B:192:0x0597, B:195:0x05aa, B:196:0x05d0, B:200:0x05d8, B:199:0x05d5, B:203:0x05f0, B:205:0x060b, B:207:0x061a, B:211:0x0637, B:213:0x0640, B:214:0x0654, B:218:0x066e, B:217:0x0659, B:219:0x0670, B:223:0x0678, B:222:0x0675, B:209:0x0624, B:210:0x062e, B:206:0x0611, B:186:0x057c, B:187:0x0586, B:104:0x0340, B:106:0x0348, B:107:0x034a, B:109:0x0354, B:112:0x036f, B:114:0x0390, B:115:0x039f, B:118:0x03d0, B:120:0x03e3, B:122:0x03e8, B:123:0x03f9, B:124:0x03fe, B:128:0x0419, B:130:0x041d, B:132:0x042c, B:136:0x0449, B:138:0x0450, B:139:0x0455, B:143:0x046f, B:142:0x045a, B:144:0x0471, B:148:0x0479, B:147:0x0476, B:134:0x0436, B:135:0x0440, B:131:0x0423, B:126:0x0406, B:127:0x0410, B:151:0x0489, B:153:0x0499, B:154:0x04a6, B:155:0x04b4, B:159:0x04cf, B:161:0x04d3, B:163:0x04e2, B:167:0x04ff, B:169:0x0506, B:170:0x050b, B:174:0x0525, B:173:0x0510, B:175:0x0527, B:179:0x052f, B:178:0x052c, B:165:0x04ec, B:166:0x04f6, B:162:0x04d9, B:157:0x04bc, B:158:0x04c6, B:182:0x053f, B:76:0x0239, B:77:0x0243, B:234:0x0695, B:237:0x06ad, B:242:0x06c7, B:13:0x0045, B:15:0x0049, B:243:0x06c8, B:21:0x00a2, B:22:0x00b9), top: B:267:0x0001, inners: #1, #5, #6, #12, #15, #17, #19, #27, #29, #30, #35, #36, #37, #38, #39, #36, #35, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0340 A[Catch: all -> 0x0012, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x008f, B:19:0x009f, B:20:0x00a1, B:23:0x00ba, B:25:0x00c0, B:28:0x00dc, B:30:0x00f3, B:32:0x0112, B:36:0x011a, B:37:0x0129, B:39:0x0131, B:40:0x013a, B:44:0x0155, B:42:0x0142, B:43:0x014c, B:47:0x015f, B:48:0x0169, B:52:0x0184, B:54:0x018b, B:50:0x0171, B:51:0x017b, B:61:0x0196, B:64:0x01ac, B:35:0x0117, B:67:0x01c2, B:69:0x01ca, B:70:0x01d8, B:71:0x0209, B:72:0x0212, B:74:0x022f, B:78:0x024c, B:79:0x0274, B:80:0x027d, B:85:0x0284, B:86:0x0295, B:90:0x02b0, B:88:0x029d, B:89:0x02a7, B:93:0x02bc, B:94:0x02cd, B:98:0x02e8, B:96:0x02d5, B:97:0x02df, B:101:0x02f4, B:103:0x0328, B:183:0x0557, B:184:0x0574, B:188:0x058f, B:190:0x0593, B:192:0x0597, B:195:0x05aa, B:196:0x05d0, B:200:0x05d8, B:199:0x05d5, B:203:0x05f0, B:205:0x060b, B:207:0x061a, B:211:0x0637, B:213:0x0640, B:214:0x0654, B:218:0x066e, B:217:0x0659, B:219:0x0670, B:223:0x0678, B:222:0x0675, B:209:0x0624, B:210:0x062e, B:206:0x0611, B:186:0x057c, B:187:0x0586, B:104:0x0340, B:106:0x0348, B:107:0x034a, B:109:0x0354, B:112:0x036f, B:114:0x0390, B:115:0x039f, B:118:0x03d0, B:120:0x03e3, B:122:0x03e8, B:123:0x03f9, B:124:0x03fe, B:128:0x0419, B:130:0x041d, B:132:0x042c, B:136:0x0449, B:138:0x0450, B:139:0x0455, B:143:0x046f, B:142:0x045a, B:144:0x0471, B:148:0x0479, B:147:0x0476, B:134:0x0436, B:135:0x0440, B:131:0x0423, B:126:0x0406, B:127:0x0410, B:151:0x0489, B:153:0x0499, B:154:0x04a6, B:155:0x04b4, B:159:0x04cf, B:161:0x04d3, B:163:0x04e2, B:167:0x04ff, B:169:0x0506, B:170:0x050b, B:174:0x0525, B:173:0x0510, B:175:0x0527, B:179:0x052f, B:178:0x052c, B:165:0x04ec, B:166:0x04f6, B:162:0x04d9, B:157:0x04bc, B:158:0x04c6, B:182:0x053f, B:76:0x0239, B:77:0x0243, B:234:0x0695, B:237:0x06ad, B:242:0x06c7, B:13:0x0045, B:15:0x0049, B:243:0x06c8, B:21:0x00a2, B:22:0x00b9), top: B:267:0x0001, inners: #1, #5, #6, #12, #15, #17, #19, #27, #29, #30, #35, #36, #37, #38, #39, #36, #35, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0593 A[Catch: all -> 0x0012, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x008f, B:19:0x009f, B:20:0x00a1, B:23:0x00ba, B:25:0x00c0, B:28:0x00dc, B:30:0x00f3, B:32:0x0112, B:36:0x011a, B:37:0x0129, B:39:0x0131, B:40:0x013a, B:44:0x0155, B:42:0x0142, B:43:0x014c, B:47:0x015f, B:48:0x0169, B:52:0x0184, B:54:0x018b, B:50:0x0171, B:51:0x017b, B:61:0x0196, B:64:0x01ac, B:35:0x0117, B:67:0x01c2, B:69:0x01ca, B:70:0x01d8, B:71:0x0209, B:72:0x0212, B:74:0x022f, B:78:0x024c, B:79:0x0274, B:80:0x027d, B:85:0x0284, B:86:0x0295, B:90:0x02b0, B:88:0x029d, B:89:0x02a7, B:93:0x02bc, B:94:0x02cd, B:98:0x02e8, B:96:0x02d5, B:97:0x02df, B:101:0x02f4, B:103:0x0328, B:183:0x0557, B:184:0x0574, B:188:0x058f, B:190:0x0593, B:192:0x0597, B:195:0x05aa, B:196:0x05d0, B:200:0x05d8, B:199:0x05d5, B:203:0x05f0, B:205:0x060b, B:207:0x061a, B:211:0x0637, B:213:0x0640, B:214:0x0654, B:218:0x066e, B:217:0x0659, B:219:0x0670, B:223:0x0678, B:222:0x0675, B:209:0x0624, B:210:0x062e, B:206:0x0611, B:186:0x057c, B:187:0x0586, B:104:0x0340, B:106:0x0348, B:107:0x034a, B:109:0x0354, B:112:0x036f, B:114:0x0390, B:115:0x039f, B:118:0x03d0, B:120:0x03e3, B:122:0x03e8, B:123:0x03f9, B:124:0x03fe, B:128:0x0419, B:130:0x041d, B:132:0x042c, B:136:0x0449, B:138:0x0450, B:139:0x0455, B:143:0x046f, B:142:0x045a, B:144:0x0471, B:148:0x0479, B:147:0x0476, B:134:0x0436, B:135:0x0440, B:131:0x0423, B:126:0x0406, B:127:0x0410, B:151:0x0489, B:153:0x0499, B:154:0x04a6, B:155:0x04b4, B:159:0x04cf, B:161:0x04d3, B:163:0x04e2, B:167:0x04ff, B:169:0x0506, B:170:0x050b, B:174:0x0525, B:173:0x0510, B:175:0x0527, B:179:0x052f, B:178:0x052c, B:165:0x04ec, B:166:0x04f6, B:162:0x04d9, B:157:0x04bc, B:158:0x04c6, B:182:0x053f, B:76:0x0239, B:77:0x0243, B:234:0x0695, B:237:0x06ad, B:242:0x06c7, B:13:0x0045, B:15:0x0049, B:243:0x06c8, B:21:0x00a2, B:22:0x00b9), top: B:267:0x0001, inners: #1, #5, #6, #12, #15, #17, #19, #27, #29, #30, #35, #36, #37, #38, #39, #36, #35, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05f0 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x008f, B:19:0x009f, B:20:0x00a1, B:23:0x00ba, B:25:0x00c0, B:28:0x00dc, B:30:0x00f3, B:32:0x0112, B:36:0x011a, B:37:0x0129, B:39:0x0131, B:40:0x013a, B:44:0x0155, B:42:0x0142, B:43:0x014c, B:47:0x015f, B:48:0x0169, B:52:0x0184, B:54:0x018b, B:50:0x0171, B:51:0x017b, B:61:0x0196, B:64:0x01ac, B:35:0x0117, B:67:0x01c2, B:69:0x01ca, B:70:0x01d8, B:71:0x0209, B:72:0x0212, B:74:0x022f, B:78:0x024c, B:79:0x0274, B:80:0x027d, B:85:0x0284, B:86:0x0295, B:90:0x02b0, B:88:0x029d, B:89:0x02a7, B:93:0x02bc, B:94:0x02cd, B:98:0x02e8, B:96:0x02d5, B:97:0x02df, B:101:0x02f4, B:103:0x0328, B:183:0x0557, B:184:0x0574, B:188:0x058f, B:190:0x0593, B:192:0x0597, B:195:0x05aa, B:196:0x05d0, B:200:0x05d8, B:199:0x05d5, B:203:0x05f0, B:205:0x060b, B:207:0x061a, B:211:0x0637, B:213:0x0640, B:214:0x0654, B:218:0x066e, B:217:0x0659, B:219:0x0670, B:223:0x0678, B:222:0x0675, B:209:0x0624, B:210:0x062e, B:206:0x0611, B:186:0x057c, B:187:0x0586, B:104:0x0340, B:106:0x0348, B:107:0x034a, B:109:0x0354, B:112:0x036f, B:114:0x0390, B:115:0x039f, B:118:0x03d0, B:120:0x03e3, B:122:0x03e8, B:123:0x03f9, B:124:0x03fe, B:128:0x0419, B:130:0x041d, B:132:0x042c, B:136:0x0449, B:138:0x0450, B:139:0x0455, B:143:0x046f, B:142:0x045a, B:144:0x0471, B:148:0x0479, B:147:0x0476, B:134:0x0436, B:135:0x0440, B:131:0x0423, B:126:0x0406, B:127:0x0410, B:151:0x0489, B:153:0x0499, B:154:0x04a6, B:155:0x04b4, B:159:0x04cf, B:161:0x04d3, B:163:0x04e2, B:167:0x04ff, B:169:0x0506, B:170:0x050b, B:174:0x0525, B:173:0x0510, B:175:0x0527, B:179:0x052f, B:178:0x052c, B:165:0x04ec, B:166:0x04f6, B:162:0x04d9, B:157:0x04bc, B:158:0x04c6, B:182:0x053f, B:76:0x0239, B:77:0x0243, B:234:0x0695, B:237:0x06ad, B:242:0x06c7, B:13:0x0045, B:15:0x0049, B:243:0x06c8, B:21:0x00a2, B:22:0x00b9), top: B:267:0x0001, inners: #1, #5, #6, #12, #15, #17, #19, #27, #29, #30, #35, #36, #37, #38, #39, #36, #35, #34, #33, #32, #31, #30, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x068d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x068f A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ca A[Catch: all -> 0x0012, TryCatch #28 {, blocks: (B:3:0x0001, B:5:0x000b, B:10:0x0015, B:12:0x0039, B:16:0x0054, B:18:0x008f, B:19:0x009f, B:20:0x00a1, B:23:0x00ba, B:25:0x00c0, B:28:0x00dc, B:30:0x00f3, B:32:0x0112, B:36:0x011a, B:37:0x0129, B:39:0x0131, B:40:0x013a, B:44:0x0155, B:42:0x0142, B:43:0x014c, B:47:0x015f, B:48:0x0169, B:52:0x0184, B:54:0x018b, B:50:0x0171, B:51:0x017b, B:61:0x0196, B:64:0x01ac, B:35:0x0117, B:67:0x01c2, B:69:0x01ca, B:70:0x01d8, B:71:0x0209, B:72:0x0212, B:74:0x022f, B:78:0x024c, B:79:0x0274, B:80:0x027d, B:85:0x0284, B:86:0x0295, B:90:0x02b0, B:88:0x029d, B:89:0x02a7, B:93:0x02bc, B:94:0x02cd, B:98:0x02e8, B:96:0x02d5, B:97:0x02df, B:101:0x02f4, B:103:0x0328, B:183:0x0557, B:184:0x0574, B:188:0x058f, B:190:0x0593, B:192:0x0597, B:195:0x05aa, B:196:0x05d0, B:200:0x05d8, B:199:0x05d5, B:203:0x05f0, B:205:0x060b, B:207:0x061a, B:211:0x0637, B:213:0x0640, B:214:0x0654, B:218:0x066e, B:217:0x0659, B:219:0x0670, B:223:0x0678, B:222:0x0675, B:209:0x0624, B:210:0x062e, B:206:0x0611, B:186:0x057c, B:187:0x0586, B:104:0x0340, B:106:0x0348, B:107:0x034a, B:109:0x0354, B:112:0x036f, B:114:0x0390, B:115:0x039f, B:118:0x03d0, B:120:0x03e3, B:122:0x03e8, B:123:0x03f9, B:124:0x03fe, B:128:0x0419, B:130:0x041d, B:132:0x042c, B:136:0x0449, B:138:0x0450, B:139:0x0455, B:143:0x046f, B:142:0x045a, B:144:0x0471, B:148:0x0479, B:147:0x0476, B:134:0x0436, B:135:0x0440, B:131:0x0423, B:126:0x0406, B:127:0x0410, B:151:0x0489, B:153:0x0499, B:154:0x04a6, B:155:0x04b4, B:159:0x04cf, B:161:0x04d3, B:163:0x04e2, B:167:0x04ff, B:169:0x0506, B:170:0x050b, B:174:0x0525, B:173:0x0510, B:175:0x0527, B:179:0x052f, B:178:0x052c, B:165:0x04ec, B:166:0x04f6, B:162:0x04d9, B:157:0x04bc, B:158:0x04c6, B:182:0x053f, B:76:0x0239, B:77:0x0243, B:234:0x0695, B:237:0x06ad, B:242:0x06c7, B:13:0x0045, B:15:0x0049, B:243:0x06c8, B:21:0x00a2, B:22:0x00b9), top: B:267:0x0001, inners: #1, #5, #6, #12, #15, #17, #19, #27, #29, #30, #35, #36, #37, #38, #39, #36, #35, #34, #33, #32, #31, #30, #29 }] */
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
                        try {
                            mContext.unregisterReceiver(this.sBluezStateReceiver);
                        } catch (IllegalArgumentException unused) {
                            BluetoothLog.m114698w(DEBUG_TAG, "IllegalArgumentException");
                        }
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
                            mContext.unregisterReceiver(bluetoothConnectStateRequest);
                            ConnectStateReceiverRegistered = false;
                        } catch (IllegalArgumentException unused5) {
                            BluetoothLog.m114698w(DEBUG_TAG, "Receiver not registered--8--");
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
                                            try {
                                                mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                            } catch (Exception unused11) {
                                                BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--45--");
                                            }
                                        } catch (IllegalArgumentException unused12) {
                                            BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--13");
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
                                try {
                                    mContext.unregisterReceiver(this.bluetoothPairingRequest);
                                } catch (Exception unused15) {
                                    BluetoothLog.m114698w(DEBUG_TAG, "--unknown Exception catched--47--");
                                }
                            } catch (IllegalArgumentException unused16) {
                                BluetoothLog.m114694e(DEBUG_TAG, "unregisterReceiver(bluetoothPairingRequest)--IllegalArgumentException--15");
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
                                new Thread() { // from class: com.landicorp.liu.comm.api.BluetoothManager_noAck.11
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() throws InterruptedException, IOException {
                                        BluetoothManager_noAck.this.mSetupConnectionThread.cancel();
                                        BluetoothManager_noAck.this.mSetupThreadCancelCondition.open();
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
