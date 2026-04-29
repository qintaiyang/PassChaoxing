package com.landicorp.tms_for_noack;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothSocket;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import anet.channel.entity.EventType;
import com.alibaba.android.arouter.utils.C3734b;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.liu.comm.api.BluetoothLog;
import com.landicorp.liu.comm.api.DownloadCallback;
import com.landicorp.utils.Util;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.noties.markwon.html.jsoup.parser.C34293a;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35467d2;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class L_landiDownload {

    /* renamed from: $SWITCH_TABLE$com$landicorp$tms_for_noack$L_landiDownload$DownLoadState */
    private static /* synthetic */ int[] f108356xc11c5825 = null;

    /* renamed from: $SWITCH_TABLE$com$landicorp$tms_for_noack$L_landiDownload$FrameState */
    private static /* synthetic */ int[] f108357xd0a48d48 = null;
    public static final int BTFW = 8;
    public static final int CTRL = 0;
    public static final int DBCFG = 6;
    private static final String DEBUG_TAG = "landiDownload";
    public static final int DOWNLOAD_ERROR_BLUETOOTH_DISCONNECTED = -11;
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
    public static final int DOWNLOAD_ERROR_UNKNOWN_ERROR = -100;
    public static final int DOWNLOAD_ERROR_UNS_FILE_CRC_ERROR = -13;
    public static final int DOWNLOAD_ERROR_WRONG_FRAM = -9;
    private static final byte ETB = 23;
    private static final byte ETX = 3;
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
    public static final int f108358GM = 9;
    public static final int MESSAGE_READ = 2;
    public static final int NEWLAND = 50;
    public static final int NO_SUPPORT = 51;
    public static final int PARA = 2;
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
    public static final int UNS = 3;
    public static final int USCFG = 5;
    public static final int USER = 1;
    private static final String VERSION = "1.1.5.0812";
    private static Handler mCtrlHandler;
    private static boolean readBlockFlag;
    private int AllFileTotalFrame;
    private final int BULK_SIZE;
    private final int DOWNLOAD_VENDOR_LANDI;
    private final int DOWNLOAD_VENDOR_NEWLAND;
    private final int MODE_DUPLEX;
    private final int MODE_MASTERSLAVE;
    private final int SECTOR_SIZE;
    private byte calcLRC;
    private L_CommFrame commFrame;
    private int commMode;
    private L_CommData commdata;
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
    private boolean isUnsFileDownload;
    private boolean lastStateIsConnected;
    private boolean lrcError;
    private long mAckTimeout;
    private CtrlThread mCtrlThread;
    private long mDataTimeout;
    private int mDeviceState;
    private int mDeviceState_temp;
    private ConditionVariable mDownLoadCondition;
    private DownLoadState mDownloadState;
    private ExchangeThread mExchangeThread;
    private boolean mOpenState;
    private int mRcvDataFrameNumLast;
    private int mRcvDataFrameNumNow;
    private ConditionVariable mSendFrameBlockConditione;
    private Lock mSendingLock;
    private boolean mSendingState;
    public Handler mUnpackDataHandler;
    private UnpackDataThread mUnpackDataThread;
    private Timer mWaitAckTimeoutTimer;
    private Timer mWaitDataTimeoutTimer;
    private Lock msocketLock;
    private boolean needWaitDataTimeout;
    private ArrayList<Byte> rawDataList;
    private int repeatCount;
    private int repeatCount_wrongACK;
    private Object socketObjectLock;
    private int tempValue1;
    private int tempValue2;
    private Object unpackObjectLock;
    private Object unpackObjectLock_data;
    private SetupConnectionThread mSetupConnectionThread = null;
    private boolean mSetupConnectionSuccess = false;
    private ConditionVariable mSetupConnectionCondition = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CtrlThread extends Thread {
        private CtrlThread() {
        }

        public /* synthetic */ CtrlThread(L_landiDownload l_landiDownload, CtrlThread ctrlThread) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            L_landiDownload.mCtrlHandler = new Handler() { // from class: com.landicorp.tms_for_noack.L_landiDownload.CtrlThread.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Removed duplicated region for block: B:111:0x0575  */
                /* JADX WARN: Removed duplicated region for block: B:119:0x0615  */
                @Override // android.os.Handler
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void handleMessage(Message message) throws InterruptedException, IOException {
                    int frameNumber;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "CtrlThread handleMessage result:" + message.arg1);
                    L_landiDownload.this.mSendingLock.lock();
                    L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "CtrlThread  lock 1");
                    int i11 = message.arg1;
                    int i12 = 0;
                    WaitAckTimeoutTask waitAckTimeoutTask = null;
                    if (i11 == 0) {
                        L_CommData l_CommData = (L_CommData) message.obj;
                        if (l_CommData == null) {
                            L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "recvCommData==null");
                        }
                        L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "Device state:" + L_landiDownload.this.getDeviceState());
                        int deviceState = L_landiDownload.this.getDeviceState();
                        if (deviceState == 0 || deviceState == 1 || deviceState == 2) {
                            L_landiDownload.this.mSendingLock.unlock();
                        } else if (deviceState != 3) {
                            if (deviceState == 4) {
                                if (l_CommData == null) {
                                    L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "recvCommData==null in ctrl thread");
                                }
                                if (l_CommData.getData() == null) {
                                    L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "recvCommData.getData()==null in ctrl thread");
                                }
                                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "SUCCESS STATE_RECVING");
                                L_landiDownload.this.mRcvDataFrameNumNow = l_CommData.getFrameNum();
                                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "SUCCESS STATE_RECVING,FrameNum= " + L_landiDownload.this.mRcvDataFrameNumNow);
                                if (l_CommData.getType() == 65 || l_CommData.getType() == 78 || l_CommData.getType() == 80) {
                                    L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "COMMAND/NAK/PARAMATER ABANDON");
                                    if (L_landiDownload.this.lastStateIsConnected) {
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "lastStateIsConnected=true,set it false--1");
                                        L_landiDownload.this.lastStateIsConnected = false;
                                        L_landiDownload.this.setDeviceState(2);
                                    }
                                    L_landiDownload.this.mSendingLock.unlock();
                                } else if (l_CommData.getType() == 68) {
                                    if (L_landiDownload.this.lastStateIsConnected) {
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "lastStateIsConnected=true,set it false--2");
                                        L_landiDownload.this.lastStateIsConnected = false;
                                    }
                                    int size = l_CommData.getData().size();
                                    byte[] bArr = new byte[size];
                                    while (i12 < l_CommData.getData().size()) {
                                        bArr[i12] = l_CommData.getData().get(i12).byteValue();
                                        if (L_landiDownload.this.downloadFlag) {
                                            L_landiDownload.this.downloadRcvData[i12] = l_CommData.getData().get(i12).byteValue();
                                        }
                                        i12++;
                                    }
                                    L_CommData l_CommData2 = new L_CommData((byte) 65, null);
                                    int sendFrameNumber = L_FrameUtil.getSendFrameNumber();
                                    L_FrameUtil.setSendFrameNumber((short) (L_landiDownload.this.mRcvDataFrameNumNow + 1));
                                    L_landiDownload.this.exchangeData(l_CommData2);
                                    L_FrameUtil.setSendFrameNumber((short) sendFrameNumber);
                                    if (L_landiDownload.this.mRcvDataFrameNumNow == L_landiDownload.this.mRcvDataFrameNumLast) {
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "received same fram,but we have received it last time,abandon it now");
                                        L_landiDownload.this.resetSendVar();
                                        L_landiDownload.this.mSendingLock.unlock();
                                    } else {
                                        L_landiDownload.this.mRcvDataFrameNumLast = L_landiDownload.this.mRcvDataFrameNumNow;
                                        L_landiDownload.this.resetSendVar();
                                        if (L_landiDownload.this.mWaitDataTimeoutTimer != null) {
                                            L_landiDownload.this.mWaitDataTimeoutTimer.cancel();
                                            L_landiDownload.this.mWaitDataTimeoutTimer = null;
                                        }
                                        L_landiDownload.this.mSendingLock.unlock();
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "downloadFlag=" + L_landiDownload.this.downloadFlag + ",commMode=" + L_landiDownload.this.commMode);
                                        if (L_landiDownload.this.downloadFlag) {
                                            L_landiDownload.this.downloadRcvLen = size;
                                            L_landiDownload.this.mDownloadState = DownLoadState.DOWNLOAD_RECEIVE;
                                            L_landiDownload.this.mDownLoadCondition.open();
                                            L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "mDownLoadCondition open--3");
                                        }
                                    }
                                } else if (l_CommData.getType() == 77) {
                                    if (L_landiDownload.this.lastStateIsConnected) {
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "lastStateIsConnected=true,set it false--3");
                                        L_landiDownload.this.lastStateIsConnected = false;
                                    }
                                    byte[] bArr2 = new byte[l_CommData.getData().size()];
                                    while (i12 < l_CommData.getData().size()) {
                                        bArr2[i12] = l_CommData.getData().get(i12).byteValue();
                                        i12++;
                                    }
                                    if (L_landiDownload.this.downloadFlag) {
                                        if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                            L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                            L_landiDownload.this.mWaitAckTimeoutTimer = null;
                                        }
                                        if (L_landiDownload.this.mWaitDataTimeoutTimer != null) {
                                            L_landiDownload.this.mWaitDataTimeoutTimer.cancel();
                                            L_landiDownload.this.mWaitDataTimeoutTimer = null;
                                        }
                                        L_landiDownload.this.resetSendVar();
                                        L_landiDownload.this.mSendingLock.unlock();
                                        L_landiDownload.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                        L_landiDownload.this.mDownLoadCondition.open();
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "mDownLoadCondition open--333");
                                        new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.CtrlThread.1.3
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (L_landiDownload.this.dlCallback != null) {
                                                    L_landiDownload.this.dlCallback.onDownloadError(-9);
                                                }
                                            }
                                        }.start();
                                    }
                                } else {
                                    if (L_landiDownload.this.lastStateIsConnected) {
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "lastStateIsConnected=true,set it false--4");
                                        L_landiDownload.this.lastStateIsConnected = false;
                                    }
                                    if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitAckTimeoutTimer = null;
                                    }
                                    if (L_landiDownload.this.mWaitDataTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitDataTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitDataTimeoutTimer = null;
                                    }
                                    L_landiDownload.this.resetSendVar();
                                    L_landiDownload.this.mSendingLock.unlock();
                                    if (L_landiDownload.this.downloadFlag) {
                                        L_landiDownload.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                        L_landiDownload.this.mDownLoadCondition.open();
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "mDownLoadCondition open--4");
                                        new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.CtrlThread.1.4
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (L_landiDownload.this.dlCallback != null) {
                                                    L_landiDownload.this.dlCallback.onDownloadError(-9);
                                                }
                                            }
                                        }.start();
                                    }
                                }
                            }
                        } else if (L_landiDownload.this.commMode == 1 && l_CommData.getType() == 68) {
                            L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "in state_sending--MODE_DUPLEX--receive data");
                            L_landiDownload.this.mRcvDataFrameNumNow = l_CommData.getFrameNum();
                            L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "recvData framNum=" + L_landiDownload.this.mRcvDataFrameNumNow);
                            byte[] bArr3 = new byte[l_CommData.getData().size()];
                            while (i12 < l_CommData.getData().size()) {
                                bArr3[i12] = l_CommData.getData().get(i12).byteValue();
                                i12++;
                            }
                            L_CommData l_CommData3 = new L_CommData((byte) 65, null);
                            int sendFrameNumber2 = L_FrameUtil.getSendFrameNumber();
                            L_FrameUtil.setSendFrameNumber((short) (L_landiDownload.this.mRcvDataFrameNumNow + 1));
                            L_landiDownload.this.exchangeData(l_CommData3);
                            L_FrameUtil.setSendFrameNumber((short) sendFrameNumber2);
                            if (L_landiDownload.this.mRcvDataFrameNumNow == L_landiDownload.this.mRcvDataFrameNumLast) {
                                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "in state_sending--MODE_DUPLEX-received same fram,but we have received it last time,abandon it now");
                            } else {
                                L_landiDownload.this.mRcvDataFrameNumLast = L_landiDownload.this.mRcvDataFrameNumNow;
                            }
                            L_landiDownload.this.mSendingLock.unlock();
                        } else {
                            if (l_CommData.getType() == 65) {
                                L_BluetoothLog.m114708w(L_landiDownload.DEBUG_TAG, "received ACK:FrameNum=" + l_CommData.getFrameNum() + ",last send data framNUM=" + (L_FrameUtil.getSendFrameNumber() - 8));
                                if (L_FrameUtil.getSendFrameNumber() >= 0 && L_FrameUtil.getSendFrameNumber() <= 7) {
                                    int sendFrameNumber3 = L_FrameUtil.getSendFrameNumber();
                                    int i13 = 65528 + sendFrameNumber3;
                                    if ((l_CommData.getFrameNum() != 0 || i13 != 65535) && l_CommData.getFrameNum() != sendFrameNumber3 + 65529) {
                                    }
                                } else if (l_CommData.getFrameNum() == L_FrameUtil.getSendFrameNumber() - 7) {
                                    L_landiDownload.this.repeatCount = 0;
                                    L_landiDownload.this.repeatCount_wrongACK = 0;
                                    L_landiDownload.this.mSendingState = false;
                                    L_landiDownload.this.setDeviceState(4);
                                    if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitAckTimeoutTimer = null;
                                    }
                                    L_BluetoothLog.m114708w(L_landiDownload.DEBUG_TAG, "send open 2");
                                    L_landiDownload.this.mSendFrameBlockConditione.open();
                                    L_landiDownload.this.repeatCount = 0;
                                    if (L_landiDownload.this.downloadFlag) {
                                        L_landiDownload.this.mDownloadState = DownLoadState.DOWNLOAD_SEND_OK;
                                        if (L_landiDownload.this.downloadSendFramFlag) {
                                            L_landiDownload.this.mDownLoadCondition.open();
                                            L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "mDownLoadCondition open--0");
                                        }
                                    }
                                } else if (L_landiDownload.this.repeatCount_wrongACK >= 3) {
                                    L_landiDownload.this.repeatCount_wrongACK = 0;
                                    L_landiDownload.this.resetSendVar();
                                    L_BluetoothLog.m114708w(L_landiDownload.DEBUG_TAG, "STATE_SEND - Recv wrong ACK SendData Times too many!- stopResolve");
                                    L_BluetoothLog.m114708w(L_landiDownload.DEBUG_TAG, "send open 9");
                                    L_landiDownload.this.mSendFrameBlockConditione.open();
                                    if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitAckTimeoutTimer = null;
                                    }
                                    if (L_landiDownload.this.downloadFlag) {
                                        L_landiDownload.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                        L_landiDownload.this.mDownLoadCondition.open();
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "mDownLoadCondition open--1");
                                        new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.CtrlThread.1.1
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (L_landiDownload.this.dlCallback != null) {
                                                    L_landiDownload.this.dlCallback.onDownloadError(-8);
                                                }
                                            }
                                        }.start();
                                    }
                                } else {
                                    L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "received wrong ACK, resend data");
                                    int sendFrameNumber4 = L_FrameUtil.getSendFrameNumber();
                                    L_FrameUtil.setSendFrameNumber((short) (sendFrameNumber4 - 8));
                                    L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "resend data framNumber=" + L_FrameUtil.getSendFrameNumber());
                                    if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitAckTimeoutTimer = null;
                                    }
                                    L_landiDownload.this.mWaitAckTimeoutTimer = new Timer();
                                    L_landiDownload.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(L_landiDownload.this, waitAckTimeoutTask), L_landiDownload.this.mAckTimeout);
                                    L_landiDownload.this.exchangeData(L_landiDownload.this.commdata);
                                    L_FrameUtil.setSendFrameNumber((short) sendFrameNumber4);
                                    L_landiDownload.this.repeatCount_wrongACK++;
                                }
                            } else if (l_CommData.getType() == 78) {
                                if (L_landiDownload.this.repeatCount >= 3) {
                                    L_landiDownload.this.repeatCount = 0;
                                    L_landiDownload.this.resetSendVar();
                                    L_BluetoothLog.m114708w(L_landiDownload.DEBUG_TAG, "STATE_SEND - Recv NAK SendData Times too many!- stopResolve");
                                    L_BluetoothLog.m114708w(L_landiDownload.DEBUG_TAG, "send open 3");
                                    L_landiDownload.this.mSendFrameBlockConditione.open();
                                    if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitAckTimeoutTimer = null;
                                    }
                                    if (L_landiDownload.this.mWaitDataTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitDataTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitDataTimeoutTimer = null;
                                    }
                                    if (L_landiDownload.this.downloadFlag) {
                                        L_landiDownload.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                        L_landiDownload.this.mDownLoadCondition.open();
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "mDownLoadCondition open--2");
                                        new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.CtrlThread.1.2
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (L_landiDownload.this.dlCallback != null) {
                                                    L_landiDownload.this.dlCallback.onDownloadError(-8);
                                                }
                                            }
                                        }.start();
                                    }
                                } else {
                                    L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "received NAK, resend data");
                                    int sendFrameNumber5 = L_FrameUtil.getSendFrameNumber();
                                    L_FrameUtil.setSendFrameNumber((short) (sendFrameNumber5 - 8));
                                    L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "resend data framNumber=" + L_FrameUtil.getSendFrameNumber());
                                    if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitAckTimeoutTimer = null;
                                    }
                                    L_landiDownload.this.mWaitAckTimeoutTimer = new Timer();
                                    L_landiDownload.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(L_landiDownload.this, waitAckTimeoutTask), L_landiDownload.this.mAckTimeout);
                                    L_landiDownload.this.exchangeData(L_landiDownload.this.commdata);
                                    L_FrameUtil.setSendFrameNumber((short) sendFrameNumber5);
                                    L_landiDownload.this.repeatCount++;
                                }
                            } else if (l_CommData.getType() == 68 || l_CommData.getType() == 77) {
                                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "received data or message in sending state");
                                if (l_CommData.getType() == 68 && L_landiDownload.this.mRcvDataFrameNumLast == l_CommData.getFrameNum()) {
                                    L_CommData l_CommData4 = new L_CommData((byte) 65, null);
                                    int sendFrameNumber6 = L_FrameUtil.getSendFrameNumber();
                                    L_FrameUtil.setSendFrameNumber((short) (L_landiDownload.this.mRcvDataFrameNumNow + 1));
                                    L_landiDownload.this.exchangeData(l_CommData4);
                                    L_FrameUtil.setSendFrameNumber((short) sendFrameNumber6);
                                }
                            } else if (l_CommData.getType() == 80) {
                                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "receive paramater fram in sending state,abandon");
                            } else {
                                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "unknoe commond,abandon...");
                            }
                            L_landiDownload.this.mSendingLock.unlock();
                        }
                    } else if (i11 == 20) {
                        L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "ctrl thread--disconnect,deviceState=" + L_landiDownload.this.getDeviceState());
                        int deviceState2 = L_landiDownload.this.getDeviceState();
                        if (deviceState2 == 0) {
                            L_landiDownload.this.mDeviceState_temp = 0;
                            L_landiDownload.this.mSendingLock.unlock();
                        } else if (deviceState2 == 1) {
                            L_landiDownload.this.mSetupConnectionSuccess = false;
                            L_landiDownload.this.mSendingLock.unlock();
                            L_landiDownload.this.mSetupConnectionCondition.open();
                            L_landiDownload.this.mDeviceState_temp = 1;
                        } else if (deviceState2 != 2) {
                            if (deviceState2 != 3) {
                                if (deviceState2 == 4) {
                                    if (L_landiDownload.this.mOpenState) {
                                        if (L_landiDownload.this.mSetupConnectionThread != null) {
                                            L_landiDownload.this.mSetupConnectionThread.cancel();
                                            L_landiDownload.this.mSetupConnectionThread = null;
                                        }
                                        if (L_landiDownload.this.mExchangeThread != null) {
                                            L_landiDownload.this.mExchangeThread.cancel();
                                            L_landiDownload.this.mExchangeThread = null;
                                        }
                                        L_landiDownload.mCtrlHandler = null;
                                        L_landiDownload.this.mCtrlThread = null;
                                        if (L_landiDownload.this.mUnpackDataHandler != null) {
                                            L_landiDownload.this.mUnpackDataHandler.removeMessages(0);
                                            L_landiDownload.this.mUnpackDataHandler.getLooper().quit();
                                            L_landiDownload.this.mUnpackDataHandler = null;
                                            L_landiDownload.this.mUnpackDataThread = null;
                                        }
                                        if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                            L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                            L_landiDownload.this.mWaitAckTimeoutTimer = null;
                                        }
                                        getLooper().quit();
                                        L_landiDownload.this.mSendingLock.unlock();
                                        L_landiDownload.this.mDeviceState_temp = 4;
                                    } else {
                                        L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "already closed device");
                                        L_landiDownload.this.mSendingLock.unlock();
                                    }
                                }
                            } else if (L_landiDownload.this.mOpenState) {
                                if (L_landiDownload.this.mSetupConnectionThread != null) {
                                    L_landiDownload.this.mSetupConnectionThread.cancel();
                                    L_landiDownload.this.mSetupConnectionThread = null;
                                }
                                if (L_landiDownload.this.mExchangeThread != null) {
                                    L_landiDownload.this.mExchangeThread.cancel();
                                    L_landiDownload.this.mExchangeThread = null;
                                }
                                L_landiDownload.mCtrlHandler = null;
                                L_landiDownload.this.mCtrlThread = null;
                                if (L_landiDownload.this.mUnpackDataHandler != null) {
                                    L_landiDownload.this.mUnpackDataHandler.removeMessages(0);
                                    L_landiDownload.this.mUnpackDataHandler.getLooper().quit();
                                    L_landiDownload.this.mUnpackDataHandler = null;
                                    L_landiDownload.this.mUnpackDataThread = null;
                                }
                                if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                    L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                    L_landiDownload.this.mWaitAckTimeoutTimer = null;
                                }
                                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "send open 7");
                                L_landiDownload.this.mSendFrameBlockConditione.open();
                                getLooper().quit();
                                L_landiDownload.this.mSendingLock.unlock();
                                L_landiDownload.this.mDeviceState_temp = 3;
                            } else {
                                L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "already closed device");
                                L_landiDownload.this.mSendingLock.unlock();
                            }
                        } else if (L_landiDownload.this.mOpenState) {
                            if (L_landiDownload.this.mSetupConnectionThread != null) {
                                L_landiDownload.this.mSetupConnectionThread.cancel();
                                L_landiDownload.this.mSetupConnectionThread = null;
                            }
                            if (L_landiDownload.this.mExchangeThread != null) {
                                L_landiDownload.this.mExchangeThread.cancel();
                                L_landiDownload.this.mExchangeThread = null;
                            }
                            L_landiDownload.mCtrlHandler = null;
                            L_landiDownload.this.mCtrlThread = null;
                            if (L_landiDownload.this.mUnpackDataHandler != null) {
                                L_landiDownload.this.mUnpackDataHandler.removeMessages(0);
                                L_landiDownload.this.mUnpackDataHandler.getLooper().quit();
                                L_landiDownload.this.mUnpackDataHandler = null;
                                L_landiDownload.this.mUnpackDataThread = null;
                            }
                            if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                L_landiDownload.this.mWaitAckTimeoutTimer = null;
                            }
                            getLooper().quit();
                            L_landiDownload.this.mDeviceState_temp = 2;
                            L_landiDownload.this.mSendingLock.unlock();
                        } else {
                            L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "already closed device");
                            L_landiDownload.this.mSendingLock.unlock();
                        }
                    } else {
                        L_ResultCode l_ResultCode = new L_ResultCode(8, "Unknown Error, call closeResource and open device again.");
                        l_ResultCode.setCode(message.arg1);
                        l_ResultCode.autoDespriction(message.arg1);
                        if (message.arg1 == 7) {
                            L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "ctrlThead--FRAMEFORMAT ERROR,code=" + message.arg1);
                            L_landiDownload.this.mSendingLock.unlock();
                            synchronized (L_landiDownload.this.unpackObjectLock_data) {
                                try {
                                    L_landiDownload.this.curUnpackState = FrameState.STX;
                                    L_landiDownload.this.rawDataList.clear();
                                    L_landiDownload.this.dataList.clear();
                                    frameNumber = L_landiDownload.this.commFrame.getFrameNumber();
                                    L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "ctrlThead--FRAMEFORMAT ERROR,frameNum =" + frameNumber);
                                    L_landiDownload.this.commFrame = new L_CommFrame();
                                    L_landiDownload.this.calcLRC = (byte) 0;
                                } finally {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                            L_landiDownload.this.mSendingLock.lock();
                        } else {
                            frameNumber = 0;
                        }
                        L_BluetoothLog.m114708w(L_landiDownload.DEBUG_TAG, "DeviceState=" + L_landiDownload.this.getDeviceState());
                        int deviceState3 = L_landiDownload.this.getDeviceState();
                        if (deviceState3 == 0 || deviceState3 == 1) {
                            L_landiDownload.this.mSendingLock.unlock();
                        } else if (deviceState3 != 2) {
                            if (deviceState3 == 3) {
                                if (message.arg1 == 14) {
                                    L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "wait data timeout--state=STATE_SENDING");
                                }
                                if (L_landiDownload.this.repeatCount >= 3) {
                                    L_landiDownload.this.resetSendVar();
                                    L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "STATE_SEND-reconnect--send reach max 2");
                                    L_landiDownload.this.mSendFrameBlockConditione.open();
                                    if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitAckTimeoutTimer = null;
                                    }
                                    if (L_landiDownload.this.mWaitDataTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitDataTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitDataTimeoutTimer = null;
                                    }
                                    L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "reconnect--send reach max 2, set STATE_DISCONNECT");
                                    if (L_landiDownload.this.downloadFlag) {
                                        L_landiDownload.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                        L_landiDownload.this.mDownLoadCondition.open();
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "mDownLoadCondition open--11");
                                        new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.CtrlThread.1.5
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (L_landiDownload.this.dlCallback != null) {
                                                    L_landiDownload.this.dlCallback.onDownloadError(-11);
                                                }
                                            }
                                        }.start();
                                    }
                                } else {
                                    L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "timeout, resend data");
                                    int sendFrameNumber7 = L_FrameUtil.getSendFrameNumber();
                                    L_FrameUtil.setSendFrameNumber((short) (sendFrameNumber7 - 8));
                                    L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "resend data framNumber=" + L_FrameUtil.getSendFrameNumber());
                                    if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitAckTimeoutTimer = null;
                                    }
                                    L_landiDownload.this.mWaitAckTimeoutTimer = new Timer();
                                    L_landiDownload.this.mWaitAckTimeoutTimer.schedule(new WaitAckTimeoutTask(L_landiDownload.this, waitAckTimeoutTask), L_landiDownload.this.mAckTimeout);
                                    L_landiDownload.this.exchangeData(L_landiDownload.this.commdata);
                                    L_FrameUtil.setSendFrameNumber((short) sendFrameNumber7);
                                    L_landiDownload.this.repeatCount++;
                                }
                                L_landiDownload.this.mSendingLock.unlock();
                            } else if (deviceState3 == 4) {
                                if (message.arg1 == 7) {
                                    L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "STATE_RECVING--lrcError=" + L_landiDownload.this.lrcError);
                                    if (L_landiDownload.this.lrcError) {
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "STATE_RECVING--LRC ERROR,send NAK");
                                        L_CommData l_CommData5 = new L_CommData((byte) 78, null);
                                        int sendFrameNumber8 = L_FrameUtil.getSendFrameNumber();
                                        L_FrameUtil.setSendFrameNumber((short) (frameNumber + 1));
                                        L_landiDownload.this.exchangeData(l_CommData5);
                                        L_FrameUtil.setSendFrameNumber((short) sendFrameNumber8);
                                        L_landiDownload.this.lrcError = false;
                                    }
                                    L_landiDownload.this.mSendingLock.unlock();
                                } else {
                                    L_landiDownload.this.resetSendVar();
                                    if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitAckTimeoutTimer = null;
                                    }
                                    if (L_landiDownload.this.mWaitDataTimeoutTimer != null) {
                                        L_landiDownload.this.mWaitDataTimeoutTimer.cancel();
                                        L_landiDownload.this.mWaitDataTimeoutTimer = null;
                                    }
                                    L_landiDownload.this.mSendingLock.unlock();
                                    if (message.arg1 == 14) {
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "wait data timeout--state=STATE_RECVING");
                                        if (L_landiDownload.this.downloadFlag) {
                                            L_landiDownload.this.mDownloadState = DownLoadState.DOWNLOAD_TIMEOUT;
                                            L_landiDownload.this.mDownLoadCondition.open();
                                            L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "mDownLoadCondition open--12");
                                            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.CtrlThread.1.6
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (L_landiDownload.this.dlCallback == null) {
                                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "dlCallback==null");
                                                    } else {
                                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "call download callback--DOWNLOAD_ERROR_HANDSHARK_TIMEOUT");
                                                        L_landiDownload.this.dlCallback.onDownloadError(-12);
                                                    }
                                                }
                                            }.start();
                                        }
                                    } else if (L_landiDownload.this.downloadFlag) {
                                        L_landiDownload.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                        L_landiDownload.this.mDownLoadCondition.open();
                                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "mDownLoadCondition open--13");
                                        new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.CtrlThread.1.7
                                            @Override // java.lang.Thread, java.lang.Runnable
                                            public void run() {
                                                if (L_landiDownload.this.dlCallback != null) {
                                                    L_landiDownload.this.dlCallback.onDownloadError(-100);
                                                }
                                            }
                                        }.start();
                                    }
                                }
                            }
                        } else if (message.arg1 == 7) {
                            L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "STATE_CONNECTED--lrcError=" + L_landiDownload.this.lrcError);
                            if (L_landiDownload.this.lrcError) {
                                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "STATE_CONNECTED--LRC ERROR,send NAK");
                                L_CommData l_CommData6 = new L_CommData((byte) 78, null);
                                int sendFrameNumber9 = L_FrameUtil.getSendFrameNumber();
                                L_FrameUtil.setSendFrameNumber((short) (frameNumber + 1));
                                L_landiDownload.this.exchangeData(l_CommData6);
                                L_FrameUtil.setSendFrameNumber((short) sendFrameNumber9);
                                L_landiDownload.this.lrcError = false;
                            }
                            L_landiDownload.this.mSendingLock.unlock();
                        } else {
                            if (L_landiDownload.this.mWaitAckTimeoutTimer != null) {
                                L_landiDownload.this.mWaitAckTimeoutTimer.cancel();
                                L_landiDownload.this.mWaitAckTimeoutTimer = null;
                            }
                            L_landiDownload.this.mSendingLock.unlock();
                            if (L_landiDownload.this.downloadFlag) {
                                L_landiDownload.this.mDownloadState = DownLoadState.DOWNLOAD_ERROR;
                                L_landiDownload.this.mDownLoadCondition.open();
                                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "mDownLoadCondition open--9");
                            }
                        }
                    }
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
            L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "create ExchangeThread");
            this.mmSocket = bluetoothSocket;
            OutputStream outputStream = null;
            try {
                inputStream = bluetoothSocket.getInputStream();
                try {
                    outputStream = bluetoothSocket.getOutputStream();
                } catch (IOException e11) {
                    e = e11;
                    L_BluetoothLog.m114705e(L_landiDownload.DEBUG_TAG, "temp sockets not created", e);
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

        public void write(byte[] bArr) throws IOException {
            try {
                this.mmOutStream.write(bArr);
            } catch (IOException e11) {
                L_BluetoothLog.m114705e(L_landiDownload.DEBUG_TAG, "Exception during write", e11);
                if (L_landiDownload.mCtrlHandler != null) {
                    Message messageObtainMessage = L_landiDownload.mCtrlHandler.obtainMessage();
                    messageObtainMessage.arg1 = 20;
                    messageObtainMessage.obj = null;
                    messageObtainMessage.sendToTarget();
                }
            }
        }

        public void cancel() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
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
    public class SetupConnectionThread extends Thread {
        private BluetoothSocket mmSocket;

        @SuppressLint({"NewApi"})
        public SetupConnectionThread(BluetoothSocket bluetoothSocket) {
            this.mmSocket = bluetoothSocket;
        }

        public void cancel() throws InterruptedException, IOException {
            boolean zTryLock;
            try {
                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "SetupConnectionThread--cancel()");
                try {
                    zTryLock = L_landiDownload.this.msocketLock.tryLock(1L, TimeUnit.SECONDS);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                    zTryLock = false;
                }
                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "SetupConnectionThread--cancel()--get socketObjectLock");
                BluetoothSocket bluetoothSocket = this.mmSocket;
                if (bluetoothSocket != null) {
                    bluetoothSocket.close();
                    this.mmSocket = null;
                }
                if (zTryLock) {
                    L_landiDownload.this.msocketLock.unlock();
                }
            } catch (IOException e12) {
                L_BluetoothLog.m114705e(L_landiDownload.DEBUG_TAG, "unable to close socket,socket during connection failure", e12);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        @SuppressLint({"NewApi"})
        public void run() throws InterruptedException, IOException {
            L_BluetoothLog.m114706i(L_landiDownload.DEBUG_TAG, "BEGIN ConnectThread ");
            try {
            } catch (IOException e11) {
                L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "connect failed--1--IOException--message=" + e11.getMessage());
            } catch (IllegalArgumentException e12) {
                e12.printStackTrace();
            } catch (InterruptedException e13) {
                e13.printStackTrace();
                L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "connect failed--1--InterruptedException");
            } catch (NullPointerException e14) {
                e14.printStackTrace();
                L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "connect failed--2--NullPointerException");
            }
            if (this.mmSocket != null) {
                Thread.sleep(3000L);
                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "BEGIN mmSocket.connect()");
                this.mmSocket.connect();
                L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "connect ok");
                L_landiDownload.this.mSetupConnectionSuccess = true;
                L_landiDownload.this.mSetupConnectionCondition.open();
                return;
            }
            L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "mmSocket == null--1--");
            L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, "connect failed");
            if (L_landiDownload.this.mSetupConnectionThread != null) {
                L_landiDownload.this.mSetupConnectionThread.cancel();
            }
            L_landiDownload.this.mSetupConnectionThread = null;
            L_landiDownload.this.mSetupConnectionSuccess = false;
            L_landiDownload.this.mSetupConnectionCondition.open();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class UnpackDataThread extends Thread {
        private UnpackDataThread() {
        }

        public /* synthetic */ UnpackDataThread(L_landiDownload l_landiDownload, UnpackDataThread unpackDataThread) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            L_landiDownload.this.mUnpackDataHandler = new Handler() { // from class: com.landicorp.tms_for_noack.L_landiDownload.UnpackDataThread.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "UnpackDataThread handleMessage data len=:" + message.arg1);
                    if (message.what == 2) {
                        byte[] bArr = (byte[]) message.obj;
                        L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "data len=" + bArr.length);
                        try {
                            L_landiDownload.this.UnPackBluetoothFrame(bArr, bArr.length);
                        } catch (L_FrameParseException e11) {
                            L_BluetoothLog.m114704e(L_landiDownload.DEBUG_TAG, e11.toString());
                            if (L_landiDownload.mCtrlHandler != null) {
                                Message messageObtainMessage = L_landiDownload.mCtrlHandler.obtainMessage();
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

        public /* synthetic */ WaitAckTimeoutTask(L_landiDownload l_landiDownload, WaitAckTimeoutTask waitAckTimeoutTask) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            L_landiDownload.this.mSendingLock.lock();
            if (L_landiDownload.mCtrlHandler != null) {
                L_BluetoothLog.m114703d(L_landiDownload.DEBUG_TAG, "WaitAckTimeoutTask-send ack timeout error handle event");
                Message messageObtainMessage = L_landiDownload.mCtrlHandler.obtainMessage();
                messageObtainMessage.arg1 = 5;
                messageObtainMessage.obj = null;
                messageObtainMessage.sendToTarget();
            }
            L_landiDownload.this.mSendingLock.unlock();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class WaitDataTimeoutTask extends TimerTask {
        private WaitDataTimeoutTask() {
        }

        public /* synthetic */ WaitDataTimeoutTask(L_landiDownload l_landiDownload, WaitDataTimeoutTask waitDataTimeoutTask) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            L_landiDownload.this.mSendingLock.lock();
            if (L_landiDownload.mCtrlHandler != null) {
                Message messageObtainMessage = L_landiDownload.mCtrlHandler.obtainMessage();
                messageObtainMessage.arg1 = 14;
                messageObtainMessage.obj = null;
                messageObtainMessage.sendToTarget();
            }
            L_landiDownload.this.mSendingLock.unlock();
        }
    }

    private int connectDevice(BluetoothSocket bluetoothSocket) throws InterruptedException, IOException {
        this.mSetupConnectionSuccess = false;
        this.mSetupConnectionCondition = new ConditionVariable();
        SetupConnectionThread setupConnectionThread = new SetupConnectionThread(bluetoothSocket);
        this.mSetupConnectionThread = setupConnectionThread;
        setupConnectionThread.start();
        this.mSetupConnectionCondition.block(60000L);
        this.mSetupConnectionCondition.close();
        this.mSetupConnectionCondition = null;
        if (this.mSetupConnectionSuccess) {
            L_BluetoothLog.m114704e(DEBUG_TAG, "connecting bluetooth success");
            return 0;
        }
        setDeviceState(0);
        SetupConnectionThread setupConnectionThread2 = this.mSetupConnectionThread;
        if (setupConnectionThread2 != null) {
            setupConnectionThread2.cancel();
            this.mSetupConnectionThread = null;
        }
        try {
            Thread.sleep(100L);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        L_BluetoothLog.m114704e(DEBUG_TAG, "connecting bluetooth failed");
        return -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x075a A[LOOP:5: B:124:0x0610->B:142:0x075a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0625 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0616 A[EDGE_INSN: B:164:0x0616->B:126:0x0616 BREAK  A[LOOP:5: B:124:0x0610->B:142:0x075a], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int downLoadSingleFile(byte[] bArr, int i11, int i12) throws InterruptedException {
        byte b11;
        byte b12;
        byte b13;
        int i13;
        boolean z11;
        int i14;
        boolean z12;
        byte[] bArr2 = bArr;
        int i15 = i12;
        L_BluetoothLog.m114708w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "begin,type=" + i11);
        this.mDownloadState = DownLoadState.DOWNLOAD_START;
        ?? r72 = 0;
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
            r72 = 0;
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
                L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "no surport type--2");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.17
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (L_landiDownload.this.dlCallback != null) {
                            L_landiDownload.this.dlCallback.onDownloadError(-1);
                        }
                    }
                }.start();
                return -1;
            }
            this.dataArray.add((byte) 78);
        }
        this.needWaitDataTimeout = true;
        if (downloadSendData(this.dataArray, 5000L) < 0) {
            L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed--1");
            this.dataArray.clear();
            this.downloadFlag = r72;
            this.downloadSendFramFlag = r72;
            this.downloadRcvLen = r72;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.18
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback != null) {
                        L_landiDownload.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return -2;
        }
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block--1");
        this.mDownLoadCondition.block(10000L);
        this.mDownLoadCondition.close();
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close--1");
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
        if (this.mDownloadState != DownLoadState.DOWNLOAD_RECEIVE) {
            int i17 = m114709xc11c5825()[this.mDownloadState.ordinal()];
            if (i17 == 5) {
                L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT--1");
                this.dataArray.clear();
                this.downloadFlag = r72;
                this.downloadSendFramFlag = r72;
                this.downloadRcvLen = r72;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.19
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (L_landiDownload.this.dlCallback != null) {
                            L_landiDownload.this.dlCallback.onDownloadError(-3);
                        }
                    }
                }.start();
                return -2;
            }
            if (i17 != 6) {
                L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR--1");
                this.dataArray.clear();
                this.downloadFlag = r72;
                this.downloadSendFramFlag = r72;
                this.downloadRcvLen = r72;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.21
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (L_landiDownload.this.dlCallback != null) {
                            L_landiDownload.this.dlCallback.onDownloadError(-3);
                        }
                    }
                }.start();
                return -2;
            }
            L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR--1");
            this.dataArray.clear();
            this.downloadFlag = r72;
            this.downloadSendFramFlag = r72;
            this.downloadRcvLen = r72;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.20
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback != null) {
                        L_landiDownload.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return -2;
        }
        byte[] bArr4 = this.downloadRcvData;
        if (bArr4[r72] != 80) {
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "hand shake failed,tmprcv!=0x50");
            this.dataArray.clear();
            this.downloadFlag = r72;
            this.downloadSendFramFlag = r72;
            this.downloadRcvLen = r72;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.22
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback != null) {
                        L_landiDownload.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return -2;
        }
        byte b14 = bArr4[1];
        byte b15 = bArr4[2];
        int i18 = ((bArr4[3] * 256) & 65280) + (bArr4[4] & 255);
        if (i18 == 65535) {
            i18 = 0;
        }
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "rcv_CRC16_hi = " + ((int) b14) + ",rcv_CRC16_low=" + ((int) b15) + ",rcvFrameno=" + i18);
        this.dataArray.clear();
        byte[] bArr5 = new byte[20];
        bArr5[r72] = 6;
        short crc = new L_CRC16().getCrc(bArr2);
        byte b16 = (byte) (crc & 255);
        byte b17 = (byte) ((crc >> 8) & 255);
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "data_CRC16 = " + (65535 & crc) + ",data_CRC16_hi=" + (b17 & 255) + ",data_CRC16_low=" + (b16 & 255));
        boolean z13 = (b17 == b14 && b16 == b15) ? false : true;
        bArr5[1] = b17;
        bArr5[2] = b16;
        int i19 = (i15 + EventType.ALL) / 4096;
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "size = " + i15 + ",totalframe=" + i19 + ",rcvFrameno=" + i18);
        bArr5[3] = (byte) ((i15 >> 24) & 255);
        bArr5[4] = (byte) ((i15 >> 16) & 255);
        bArr5[5] = (byte) ((i15 >> 8) & 255);
        bArr5[6] = (byte) (i15 & 255);
        int i21 = 0;
        while (i21 < 7) {
            this.dataArray.add(Byte.valueOf(bArr5[i21]));
            i21++;
            i15 = i12;
            z13 = z13;
        }
        this.needWaitDataTimeout = true;
        if (downloadSendData(this.dataArray, 5000L) < 0) {
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.23
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback != null) {
                        L_landiDownload.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return -2;
        }
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block--2");
        this.mDownLoadCondition.block(10000L);
        this.mDownLoadCondition.close();
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close--2");
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
        if (this.mDownloadState != DownLoadState.DOWNLOAD_RECEIVE) {
            int i22 = m114709xc11c5825()[this.mDownloadState.ordinal()];
            if (i22 == 5) {
                L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT--1");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.24
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (L_landiDownload.this.dlCallback != null) {
                            L_landiDownload.this.dlCallback.onDownloadError(-3);
                        }
                    }
                }.start();
                return -2;
            }
            if (i22 != 6) {
                L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR--1");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.26
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (L_landiDownload.this.dlCallback != null) {
                            L_landiDownload.this.dlCallback.onDownloadError(-3);
                        }
                    }
                }.start();
                return -2;
            }
            L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR--1");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.25
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback != null) {
                        L_landiDownload.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return -2;
        }
        if (this.downloadRcvData[0] != 6) {
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "hand shake failed,tmprcv!=0x06");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.27
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback != null) {
                        L_landiDownload.this.dlCallback.onDownloadError(-3);
                    }
                }
            }.start();
            return -2;
        }
        try {
            Thread.sleep(100L);
            byte[] bArr6 = new byte[2048];
            byte[] bArr7 = new byte[2052];
            int i23 = i15;
            int i24 = 0;
            int i25 = 0;
            while (i24 < i19) {
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "totalFrame=" + i19 + ",rcvFrameno=" + i18 + ",i=" + i24);
                int i26 = 0;
                while (i26 < 4096) {
                    this.downloadSendFramFlag = true;
                    int i27 = i23 > 2048 ? 2048 : i23;
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + " h=0,sendLen=" + i25 + ",sendLeft=" + i23);
                    int i28 = 0;
                    while (i28 < i27) {
                        int i29 = i28;
                        bArr6[i29] = bArr[i29 + i25];
                        i28 = i29 + 1;
                        z13 = z13;
                    }
                    i25 += i28;
                    i23 = i12 - i25;
                    if ((z13 || i24 >= i18) && i28 > 0) {
                        bArr7[0] = (byte) (i24 / 256);
                        bArr7[1] = (byte) (i24 % 256);
                        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "sendData[0]=" + ((int) bArr7[0]) + ",sendData[1]=" + ((int) bArr7[1]) + ",realsize=" + i28);
                        if (i26 == 2048 || i28 < 2048) {
                            b11 = 0;
                            b12 = 1;
                        } else {
                            b12 = 1;
                            if (i23 < 1) {
                                b11 = 0;
                            } else {
                                b13 = 0;
                                bArr7[2] = 0;
                                bArr7[3] = b13;
                                System.arraycopy(bArr6, b13, bArr7, 4, i28);
                                this.dataArray.clear();
                                i13 = 0;
                                z11 = b13;
                                while (true) {
                                    i14 = i28;
                                    if (i13 < i14 + 4) {
                                        break;
                                    }
                                    this.dataArray.add(Byte.valueOf(bArr7[i13]));
                                    i13++;
                                    i28 = i14;
                                    z13 = z13;
                                    z11 = 0;
                                }
                                this.needWaitDataTimeout = z11;
                                z12 = z13;
                                if (downloadSendData(this.dataArray, 1000L) >= 0) {
                                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed--2");
                                    this.dataArray.clear();
                                    this.downloadFlag = false;
                                    this.downloadSendFramFlag = false;
                                    this.downloadRcvLen = 0;
                                    this.needWaitDataTimeout = true;
                                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                    new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.29
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() {
                                            if (L_landiDownload.this.dlCallback != null) {
                                                L_landiDownload.this.dlCallback.onDownloadError(-100);
                                            }
                                        }
                                    }.start();
                                    return -5;
                                }
                                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block--3");
                                this.mDownLoadCondition.block(10000L);
                                this.mDownLoadCondition.close();
                                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close--3");
                                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
                                if (this.mDownloadState != DownLoadState.DOWNLOAD_SEND_OK) {
                                    int i31 = m114709xc11c5825()[this.mDownloadState.ordinal()];
                                    if (i31 == 5) {
                                        L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT--3");
                                        this.dataArray.clear();
                                        this.downloadFlag = false;
                                        this.downloadSendFramFlag = false;
                                        this.downloadRcvLen = 0;
                                        this.needWaitDataTimeout = true;
                                        this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                        return -5;
                                    }
                                    if (i31 != 6) {
                                        L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR--3");
                                        this.dataArray.clear();
                                        this.downloadFlag = false;
                                        this.downloadSendFramFlag = false;
                                        this.downloadRcvLen = 0;
                                        this.needWaitDataTimeout = true;
                                        this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                        return -5;
                                    }
                                    L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR--3");
                                    this.dataArray.clear();
                                    this.downloadFlag = false;
                                    this.downloadSendFramFlag = false;
                                    this.downloadRcvLen = 0;
                                    this.needWaitDataTimeout = true;
                                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                    return -5;
                                }
                            }
                        }
                        bArr7[2] = b12;
                        b13 = b11;
                        bArr7[3] = b13;
                        System.arraycopy(bArr6, b13, bArr7, 4, i28);
                        this.dataArray.clear();
                        i13 = 0;
                        z11 = b13;
                        while (true) {
                            i14 = i28;
                            if (i13 < i14 + 4) {
                            }
                            this.dataArray.add(Byte.valueOf(bArr7[i13]));
                            i13++;
                            i28 = i14;
                            z13 = z13;
                            z11 = 0;
                        }
                        this.needWaitDataTimeout = z11;
                        z12 = z13;
                        if (downloadSendData(this.dataArray, 1000L) >= 0) {
                        }
                    } else {
                        z12 = z13;
                    }
                    i26 += 2048;
                    z13 = z12;
                }
                if (z13 || i24 >= i18) {
                    if (this.isUnsFileDownload) {
                        this.tempValue1 = i24;
                        this.tempValue2 = this.currentDownloadFrame;
                        new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.30
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (L_landiDownload.this.dlCallback != null) {
                                    int i32 = L_landiDownload.this.tempValue1;
                                    int i33 = L_landiDownload.this.tempValue2;
                                    L_landiDownload.this.dlCallback.onDownloadProgress(i32 + 1 + i33, L_landiDownload.this.AllFileTotalFrame);
                                }
                            }
                        }.start();
                    } else {
                        this.tempValue1 = i24;
                        this.tempValue2 = i19;
                        new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.31
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (L_landiDownload.this.dlCallback != null) {
                                    int i32 = L_landiDownload.this.tempValue1;
                                    L_landiDownload.this.dlCallback.onDownloadProgress(i32 + 1, L_landiDownload.this.tempValue2);
                                }
                            }
                        }.start();
                    }
                }
                i24++;
            }
            return i24 == i19 ? 0 : -8;
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad IOException--2");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.28
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback != null) {
                        L_landiDownload.this.dlCallback.onDownloadError(-100);
                    }
                }
            }.start();
            return -8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int exchangeData(L_CommData l_CommData) throws IOException {
        try {
            this.mExchangeThread.write(L_FrameUtil.PackBluetoothFrame(l_CommData).toByteArray());
            return 0;
        } catch (NullPointerException unused) {
            L_BluetoothLog.m114704e(DEBUG_TAG, "exchangeData(CommData commdata)--NullPointerException");
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.32
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws InterruptedException {
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    L_landiDownload.this.mSendFrameBlockConditione.open();
                    if (L_landiDownload.this.dlCallback != null) {
                        L_landiDownload.this.dlCallback.onDownloadError(-100);
                    }
                }
            }.start();
            return 0;
        }
    }

    public int downLoad(String str, DownloadCallback downloadCallback, String str2) throws IOException {
        L_BluetoothLog.m114708w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad(path, dlCB, hardcfg) begin");
        L_BluetoothLog.m114708w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "filePath=" + str + ",hardcfg=" + str2);
        this.downloadVendor = 0;
        this.dlCallback_temp = downloadCallback;
        if (str.endsWith("NLP") || str.endsWith("nlp")) {
            L_BluetoothLog.m114708w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "newLand download--0");
            this.downloadVendor = 1;
        }
        byte[] bArrFile2Bytes = file2Bytes(str);
        int length = bArrFile2Bytes.length;
        if (length == 1) {
            L_BluetoothLog.m114708w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad FileNotFoundException");
            byte b11 = bArrFile2Bytes[0];
            if (b11 == 1) {
                new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (L_landiDownload.this.dlCallback_temp != null) {
                            L_landiDownload.this.dlCallback_temp.onDownloadError(-4);
                        }
                    }
                }.start();
                return -3;
            }
            if (b11 != 2) {
                return -4;
            }
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback_temp != null) {
                        L_landiDownload.this.dlCallback_temp.onDownloadError(-5);
                    }
                }
            }.start();
            return -4;
        }
        if (length < 16) {
            L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "fileLen<16, no surport this file");
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.3
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback_temp != null) {
                        L_landiDownload.this.dlCallback_temp.onDownloadError(-1);
                    }
                }
            }.start();
            return -1;
        }
        byte[] bArrUnsFileFilter = unsFileFilter(bArrFile2Bytes, str2);
        if (bArrUnsFileFilter.length != 1 || bArrUnsFileFilter[0] != 1) {
            return downLoad(bArrUnsFileFilter, downloadCallback);
        }
        L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "NOT_FIND_MATCH_FILE");
        new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (L_landiDownload.this.dlCallback_temp != null) {
                    L_landiDownload.this.dlCallback_temp.onDownloadError(-18);
                }
            }
        }.start();
        return -1;
    }

    /* renamed from: $SWITCH_TABLE$com$landicorp$tms_for_noack$L_landiDownload$DownLoadState */
    public static /* synthetic */ int[] m114709xc11c5825() {
        int[] iArr = f108356xc11c5825;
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
        f108356xc11c5825 = iArr2;
        return iArr2;
    }

    /* renamed from: $SWITCH_TABLE$com$landicorp$tms_for_noack$L_landiDownload$FrameState */
    public static /* synthetic */ int[] m114710xd0a48d48() {
        int[] iArr = f108357xd0a48d48;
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
        f108357xd0a48d48 = iArr2;
        return iArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int downloadSendData(List<Byte> list, long j11) throws IOException {
        this.mSendingLock.lock();
        L_BluetoothLog.m114704e(DEBUG_TAG, "exchange timeout:" + j11);
        if (!this.mOpenState) {
            L_BluetoothLog.m114704e(DEBUG_TAG, "exhangeData Device is not open");
            this.mSendingLock.unlock();
            return -2;
        }
        if (this.mSendingState) {
            L_BluetoothLog.m114704e(DEBUG_TAG, "exchanging data,can't enter exchanging data");
            this.mSendingLock.unlock();
            return -1;
        }
        L_BluetoothLog.m114703d(DEBUG_TAG, "Enter Sending!");
        this.mSendingState = true;
        setDeviceState(3);
        byte[] bArr = new byte[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            bArr[i11] = list.get(i11).byteValue();
        }
        this.mAckTimeout = ((list.size() / C34293a.f129747l) * 1000) + 1500;
        L_BluetoothLog.m114703d(DEBUG_TAG, "mAckTimeout = " + this.mAckTimeout);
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
        L_CommData l_CommData = new L_CommData((byte) 68, list);
        this.commdata = l_CommData;
        exchangeData(l_CommData);
        this.mSendFrameBlockConditione.close();
        this.mSendingLock.unlock();
        L_BluetoothLog.m114708w(DEBUG_TAG, "mSendFrameBlockConditione block");
        this.mSendFrameBlockConditione.block();
        L_BluetoothLog.m114704e(DEBUG_TAG, "mSendFrameBlockConditione block and close...");
        return 0;
    }

    private byte[] file2Bytes(String str) throws IOException {
        L_BluetoothLog.m114708w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "filePath=" + str);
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
                            L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + " is.close() failed--IOException--");
                            return new byte[]{2};
                        }
                    }
                    L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file size!=readLen,size=" + iAvailable + ",readLen=" + i11);
                    try {
                        fileInputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                    return new byte[]{2};
                } catch (IOException e13) {
                    e13.printStackTrace();
                    L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "is.read failed--IOException--");
                    try {
                        fileInputStream.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                    return new byte[]{2};
                }
            } catch (IOException e15) {
                e15.printStackTrace();
                L_BluetoothLog.m114708w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad IOException--1");
                try {
                    fileInputStream.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
                return new byte[]{2};
            }
        } catch (FileNotFoundException e17) {
            e17.printStackTrace();
            L_BluetoothLog.m114708w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad FileNotFoundException--1");
            return new byte[]{1};
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDeviceState() {
        return this.mDeviceState;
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
    public void setDeviceState(int i11) {
        this.mDeviceState = i11;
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
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "config=" + str);
        int length = bArr.length;
        int i14 = (bArr[18] & 255) | ((bArr[19] & 255) << 8);
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "readLen=" + length + ",fileNum2=" + i14);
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
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "the parameter config is illegal");
                    return new byte[]{1};
                }
                if (str.length() < 7) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "the parameter config is illegal--config.length()<7");
                    return new byte[]{1};
                }
                String strSubstring = str.substring(5);
                c11 = 19;
                if (strSubstring.length() < 3) {
                    strSubstring = strSubstring + " ";
                }
                str2 = strSubstring;
                i11 = 3;
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "strcfg=" + str2);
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
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "subFileHead=" + i24);
                    int i27 = ((((((bArr[i22 + 131] & 255) << 8) | (bArr[i22 + 130] & 255)) << 8) | (bArr[i22 + InterfaceC32369r.f125233q0] & 255)) << 8) | (bArr[i24] & 255);
                    byte[] bArr6 = bArr4;
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "addr=" + i27);
                    int i28 = ((((((bArr[i22 + 135] & 255) << 8) | (bArr[i22 + 134] & 255)) << 8) | (bArr[i22 + 133] & 255)) << 8) | (bArr[i22 + InterfaceC32369r.f125242t0] & 255);
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "singleFileLen=" + i28);
                    if (str.compareTo("H1S1") == 0 || str.compareTo("H2S2") == 0) {
                        System.arraycopy(bArr, i27 + 5, bArr5, 0, i11);
                    } else {
                        System.arraycopy(bArr, i27 + 48, bArr5, 0, i11);
                    }
                    try {
                        String str3 = new String(bArr5, new String("UTF-8"));
                        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "strFileName=" + str3 + C3734b.f7400h);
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
                                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "get hardconfig UnsupportedEncodingException");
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
                                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "get hardconfig UnsupportedEncodingException");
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
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "not find bin files");
                    byte[] bArr7 = new byte[i16];
                    bArr7[i15] = i16;
                    return bArr7;
                }
                bArr3[18] = (byte) (i12 & 255);
                bArr3[c11] = (byte) ((i12 >> 8) & 255);
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "subFileNum=" + i12 + ",newFileData[18]=" + ((int) bArr3[18]) + ",newFileData[19]=" + ((int) bArr3[c11]));
                int i32 = i17;
                int i33 = i18;
                System.arraycopy(bArr4, i15, bArr3, i32, i33);
                int i34 = i32 + i33;
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "subFilesLen=" + i33);
                for (int i35 = 0; i35 < i12; i35++) {
                    int i36 = i35 * 32;
                    int i37 = i36 + 128;
                    int i38 = i36 + 131;
                    int i39 = i36 + 130;
                    int i41 = (((bArr3[i38] & 255) << 8) | (bArr3[i39] & 255)) << 8;
                    int i42 = i36 + InterfaceC32369r.f125233q0;
                    int i43 = ((i41 | (bArr3[i42] & 255)) << 8) | (bArr3[i37] & 255);
                    int i44 = i43 + (i12 * 32) + 128;
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "addr=" + i44 + ",subfileLen=" + ((bArr3[i36 + InterfaceC32369r.f125242t0] & 255) | ((((((bArr3[i36 + 135] & 255) << 8) | (bArr3[i36 + 134] & 255)) << 8) | (bArr3[i36 + 133] & 255)) << 8)));
                    bArr3[i38] = (byte) ((i44 >> 24) & 255);
                    bArr3[i39] = (byte) ((i44 >> 16) & 255);
                    bArr3[i42] = (byte) ((i44 >> 8) & 255);
                    bArr3[i37] = (byte) (i44 & 255);
                }
                int i45 = i34 - 18;
                byte[] bArr8 = new byte[i45];
                System.arraycopy(bArr3, 18, bArr8, i15, i45);
                short crc = new L_CRC16().getCrc(bArr8);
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
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "strcfg=" + str2);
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

    public void UnPackBluetoothFrame(byte[] bArr, int i11) throws L_FrameParseException {
        synchronized (this.unpackObjectLock_data) {
            for (int i12 = 0; i12 < i11; i12++) {
                try {
                    this.rawDataList.add(Byte.valueOf(bArr[i12]));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            L_BluetoothLog.m114703d(DEBUG_TAG, "UnPackBluetoothFrame, rawDataList.size=" + this.rawDataList.size() + ",curUnpackState=" + this.curUnpackState);
            while (this.rawDataList.size() != 0) {
                switch (m114710xd0a48d48()[this.curUnpackState.ordinal()]) {
                    case 1:
                        L_BluetoothLog.m114703d(DEBUG_TAG, "STX");
                        if (this.rawDataList.get(0).byteValue() != 2) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, "STX is wrong!");
                            L_FrameParseException l_FrameParseException = new L_FrameParseException("STX is wrong!");
                            l_FrameParseException.setErrorType(-1);
                            throw l_FrameParseException;
                        }
                        this.commFrame.setSTX(this.rawDataList.get(0).byteValue());
                        this.rawDataList.remove(0);
                        this.curUnpackState = FrameState.FRAMETYPE;
                        break;
                    case 2:
                        L_BluetoothLog.m114703d(DEBUG_TAG, "FRAMETYPE");
                        L_BluetoothLog.m114703d(DEBUG_TAG, "FRAMETYPE=" + this.rawDataList.get(0));
                        if (this.rawDataList.get(0).byteValue() != 80 && this.rawDataList.get(0).byteValue() != 83 && this.rawDataList.get(0).byteValue() != 65 && this.rawDataList.get(0).byteValue() != 78 && this.rawDataList.get(0).byteValue() != 77 && this.rawDataList.get(0).byteValue() != 68 && this.rawDataList.get(0).byteValue() != 67) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, "FrameType is wrong!");
                            L_FrameParseException l_FrameParseException2 = new L_FrameParseException("FrameType is wrong!");
                            l_FrameParseException2.setErrorType(-3);
                            throw l_FrameParseException2;
                        }
                        this.calcLRC = (byte) (this.calcLRC ^ this.rawDataList.get(0).byteValue());
                        this.commFrame.setFrameType(this.rawDataList.get(0).byteValue());
                        this.rawDataList.remove(0);
                        this.curUnpackState = FrameState.FRAMENUMBER_HI;
                        break;
                    case 3:
                        L_BluetoothLog.m114703d(DEBUG_TAG, "FRAMENUMBER_HI,FRAMENUMBER_HI=" + (this.rawDataList.get(0).byteValue() & 255));
                        this.calcLRC = (byte) (this.calcLRC ^ this.rawDataList.get(0).byteValue());
                        this.frameNumber = 0;
                        this.frameNumber = (this.rawDataList.get(0).byteValue() << 8) & 65280;
                        this.rawDataList.remove(0);
                        this.curUnpackState = FrameState.FRAMENUMBER_LO;
                        break;
                    case 4:
                        L_BluetoothLog.m114703d(DEBUG_TAG, "FRAMENUMBER_LO,FRAMENUMBER_LO=" + (this.rawDataList.get(0).byteValue() & 255));
                        this.frameNumber = this.frameNumber | (this.rawDataList.get(0).byteValue() & 255);
                        L_BluetoothLog.m114703d(DEBUG_TAG, "RcvFrameNumber=" + this.frameNumber);
                        this.calcLRC = (byte) (this.calcLRC ^ this.rawDataList.get(0).byteValue());
                        this.rawDataList.remove(0);
                        this.commFrame.setFrameNumber(this.frameNumber);
                        this.curUnpackState = FrameState.FRAMELENGTH_HI;
                        break;
                    case 5:
                        L_BluetoothLog.m114703d(DEBUG_TAG, "FRAMELENGTH_HI");
                        this.calcLRC = (byte) (this.calcLRC ^ this.rawDataList.get(0).byteValue());
                        this.frameLength = (short) 0;
                        this.frameLength = (short) (this.rawDataList.get(0).byteValue() << 8);
                        this.rawDataList.remove(0);
                        this.curUnpackState = FrameState.FRAMELENGTH_LO;
                        break;
                    case 6:
                        L_BluetoothLog.m114703d(DEBUG_TAG, "FRAMELENGTH_LO");
                        this.frameLength = (short) (this.frameLength | (this.rawDataList.get(0).byteValue() & 255));
                        L_BluetoothLog.m114703d(DEBUG_TAG, "frameLength=" + ((int) this.frameLength));
                        short s11 = this.frameLength;
                        if (s11 < 0 || s11 > 65534) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, "FrameLength is wrong!");
                            L_FrameParseException l_FrameParseException3 = new L_FrameParseException("FrameLength is wrong!");
                            l_FrameParseException3.setErrorType(-2);
                            throw l_FrameParseException3;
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
                            L_BluetoothLog.m114703d(DEBUG_TAG, "FRAMEDATA--read all data=" + this.dataList.size());
                            this.commFrame.setFrameData(this.dataList);
                            this.curUnpackState = FrameState.FRAMELRC;
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        L_BluetoothLog.m114703d(DEBUG_TAG, "FRAMELRC");
                        byte bByteValue = this.rawDataList.get(0).byteValue();
                        this.rawDataList.remove(0);
                        StringBuilder sb2 = new StringBuilder(" calcLRC:");
                        sb2.append(this.calcLRC & 255);
                        sb2.append(" compareLRC:");
                        int i13 = bByteValue & 255;
                        sb2.append(i13);
                        L_BluetoothLog.m114703d(DEBUG_TAG, sb2.toString());
                        if (this.calcLRC != bByteValue) {
                            L_FrameParseException l_FrameParseException4 = new L_FrameParseException("FrameLRC is wrong! calcLRC:" + (this.calcLRC & 255) + " compareLRC:" + i13);
                            this.mSendingLock.lock();
                            this.lrcError = true;
                            this.mSendingLock.unlock();
                            l_FrameParseException4.setErrorType(-4);
                            throw l_FrameParseException4;
                        }
                        this.commFrame.setFrameLRC(bByteValue);
                        this.calcLRC = (byte) 0;
                        this.curUnpackState = FrameState.FRAMEETX;
                        break;
                    case 9:
                        L_BluetoothLog.m114703d(DEBUG_TAG, "FRAMEETX");
                        if (this.rawDataList.get(0).byteValue() != 3) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, "ETX is wrong!");
                            L_FrameParseException l_FrameParseException5 = new L_FrameParseException("ETX is wrong!");
                            l_FrameParseException5.setErrorType(-5);
                            throw l_FrameParseException5;
                        }
                        this.commFrame.setETX(this.rawDataList.get(0).byteValue());
                        this.rawDataList.remove(0);
                        L_BluetoothLog.m114703d(DEBUG_TAG, "rawDataList size=" + this.rawDataList.size());
                        ArrayList arrayList = new ArrayList();
                        for (int i14 = 0; i14 < this.dataList.size(); i14++) {
                            arrayList.add(this.dataList.get(i14));
                        }
                        L_CommData l_CommData = new L_CommData(this.commFrame.getFrameType(), arrayList);
                        l_CommData.setFrameNum(this.commFrame.getFrameNumber());
                        this.dataList.clear();
                        this.curUnpackState = FrameState.STX;
                        this.commFrame = new L_CommFrame();
                        this.mSendingLock.lock();
                        if (mCtrlHandler != null) {
                            if (getDeviceState() == 2) {
                                setDeviceState(4);
                                this.lastStateIsConnected = true;
                            }
                            L_BluetoothLog.m114703d(DEBUG_TAG, "UnPackBluetoothFrame-send data handle event");
                            Message messageObtainMessage = mCtrlHandler.obtainMessage();
                            messageObtainMessage.arg1 = 0;
                            messageObtainMessage.obj = l_CommData;
                            messageObtainMessage.sendToTarget();
                        }
                        this.mSendingLock.unlock();
                        break;
                }
            }
        }
    }

    public void downloadEnd() {
        L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadEnd begin");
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
        ExchangeThread exchangeThread = this.mExchangeThread;
        if (exchangeThread != null) {
            exchangeThread.cancel();
            this.mExchangeThread = null;
        }
        this.dataArray.clear();
        this.downloadFlag = false;
        this.downloadSendFramFlag = false;
        this.downloadRcvLen = 0;
        this.needWaitDataTimeout = true;
        this.mDownloadState = DownLoadState.DOWNLOAD_END;
        L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadEnd end");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public L_landiDownload(BluetoothSocket bluetoothSocket, String str) throws InterruptedException {
        CtrlThread ctrlThread = null;
        Object[] objArr = 0;
        this.msocketLock = null;
        this.mCtrlThread = null;
        this.mUnpackDataThread = null;
        FrameState frameState = FrameState.STX;
        this.curUnpackState = frameState;
        this.rawDataList = new ArrayList<>();
        this.dataList = new ArrayList<>();
        this.commFrame = null;
        this.calcLRC = (byte) 0;
        this.unpackObjectLock = new Object();
        this.unpackObjectLock_data = new Object();
        this.socketObjectLock = new Object();
        this.mOpenState = false;
        this.mSendingState = false;
        this.mSendingLock = null;
        this.mAckTimeout = 1000L;
        this.mDataTimeout = 5000L;
        this.lrcError = false;
        this.lastStateIsConnected = false;
        this.mUnpackDataHandler = null;
        this.MODE_MASTERSLAVE = 0;
        this.MODE_DUPLEX = 1;
        this.commMode = 0;
        this.mRcvDataFrameNumNow = 75536;
        this.mRcvDataFrameNumLast = 75536;
        this.repeatCount = 0;
        this.mWaitAckTimeoutTimer = null;
        this.mWaitDataTimeoutTimer = null;
        this.commdata = null;
        this.needWaitDataTimeout = true;
        this.mSendFrameBlockConditione = null;
        this.repeatCount_wrongACK = 0;
        this.downloadFlag = false;
        this.downloadSendFramFlag = false;
        this.mDownLoadCondition = null;
        this.downloadRcvData = new byte[512];
        this.downloadFinishData = new byte[]{96, 85, 85, 85, 85};
        this.mDownloadState = DownLoadState.DOWNLOAD_START;
        this.mDeviceState_temp = -1;
        this.SECTOR_SIZE = 4096;
        this.BULK_SIZE = 2048;
        this.DOWNLOAD_VENDOR_LANDI = 0;
        this.DOWNLOAD_VENDOR_NEWLAND = 1;
        this.downloadVendor = 0;
        this.dataArray = new ArrayList();
        this.downloadRcvLen = 0;
        this.dlCallback = null;
        this.dlCallback_temp = null;
        this.AllFileTotalFrame = 0;
        this.currentDownloadFrame = 0;
        this.isUnsFileDownload = false;
        this.tempValue1 = 0;
        this.tempValue2 = 0;
        this.frameLength = (short) 0;
        this.frameNumber = 0;
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "landiDownload version=" + VERSION);
        this.mCtrlThread = null;
        this.mUnpackDataThread = null;
        this.commFrame = null;
        this.calcLRC = (byte) 0;
        this.mOpenState = false;
        this.mSendingState = false;
        this.lrcError = false;
        mCtrlHandler = null;
        this.lastStateIsConnected = false;
        this.mUnpackDataHandler = null;
        this.repeatCount = 0;
        this.mWaitAckTimeoutTimer = null;
        this.mWaitDataTimeoutTimer = null;
        this.commdata = null;
        this.needWaitDataTimeout = true;
        this.mSendFrameBlockConditione = new ConditionVariable();
        readBlockFlag = false;
        this.repeatCount_wrongACK = 0;
        this.downloadFlag = false;
        this.downloadSendFramFlag = false;
        this.curUnpackState = frameState;
        this.mSendingLock = new ReentrantLock();
        this.msocketLock = new ReentrantLock();
        this.rawDataList.clear();
        this.dataList.clear();
        this.commFrame = new L_CommFrame();
        try {
            byte bNextInt = (byte) (new Random(256L).nextInt() % 256);
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "creator fun--framNum =" + ((int) bNextInt));
            L_FrameUtil.init(2048, (short) bNextInt, (short) 0, (byte) 1);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        synchronized (this.unpackObjectLock_data) {
            this.curUnpackState = FrameState.STX;
            this.rawDataList.clear();
            this.dataList.clear();
            this.commFrame = new L_CommFrame();
            this.calcLRC = (byte) 0;
        }
        ExchangeThread exchangeThread = new ExchangeThread(bluetoothSocket);
        this.mExchangeThread = exchangeThread;
        exchangeThread.start();
        try {
            Thread.sleep(100L);
        } catch (InterruptedException e12) {
            e12.printStackTrace();
        }
        L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "creat CtrlThread");
        CtrlThread ctrlThread2 = new CtrlThread(this, ctrlThread);
        this.mCtrlThread = ctrlThread2;
        ctrlThread2.start();
        L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "creat UnpackDataThread");
        UnpackDataThread unpackDataThread = new UnpackDataThread(this, objArr == true ? 1 : 0);
        this.mUnpackDataThread = unpackDataThread;
        unpackDataThread.start();
        try {
            Thread.sleep(100L);
        } catch (InterruptedException e13) {
            e13.printStackTrace();
        }
        this.mOpenState = true;
        this.mSendingState = false;
        setDeviceState(2);
    }

    public int downLoad(String str, DownloadCallback downloadCallback) throws IOException {
        L_BluetoothLog.m114708w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad(path, dlCB");
        this.downloadVendor = 0;
        this.dlCallback_temp = downloadCallback;
        if (str.endsWith("NLP") || str.endsWith("nlp")) {
            L_BluetoothLog.m114708w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "newLand download--0");
            this.downloadVendor = 1;
        }
        byte[] bArrFile2Bytes = file2Bytes(str);
        int length = bArrFile2Bytes.length;
        if (length != 1) {
            if (length < 16) {
                L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "fileLen<16, no surport this file");
                new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.7
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (L_landiDownload.this.dlCallback_temp != null) {
                            L_landiDownload.this.dlCallback_temp.onDownloadError(-1);
                        }
                    }
                }.start();
                return -1;
            }
            return downLoad(bArrFile2Bytes, downloadCallback);
        }
        L_BluetoothLog.m114708w(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downLoad FileNotFoundException");
        byte b11 = bArrFile2Bytes[0];
        if (b11 == 1) {
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.5
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback_temp != null) {
                        L_landiDownload.this.dlCallback_temp.onDownloadError(-4);
                    }
                }
            }.start();
            return -3;
        }
        if (b11 != 2) {
            return -4;
        }
        new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.6
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (L_landiDownload.this.dlCallback_temp != null) {
                    L_landiDownload.this.dlCallback_temp.onDownloadError(-5);
                }
            }
        }.start();
        return -4;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0e14 A[PHI: r0
  0x0e14: PHI (r0v11 int) = (r0v8 int), (r0v12 int) binds: [B:219:0x0e49, B:213:0x0e12] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0e17 A[PHI: r0
  0x0e17: PHI (r0v9 int) = (r0v8 int), (r0v12 int) binds: [B:219:0x0e49, B:213:0x0e12] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int downLoad(byte[] bArr, DownloadCallback downloadCallback) throws InterruptedException {
        int i11;
        int iDownLoadSingleFile;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int length = bArr.length;
        this.dlCallback_temp = downloadCallback;
        boolean z11 = true;
        if (!this.mOpenState) {
            L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "Device is not open");
            this.dataArray.clear();
            this.downloadFlag = false;
            this.downloadSendFramFlag = false;
            this.downloadRcvLen = 0;
            this.needWaitDataTimeout = true;
            this.mDownloadState = DownLoadState.DOWNLOAD_END;
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.8
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback_temp != null) {
                        L_landiDownload.this.dlCallback_temp.onDownloadError(-6);
                    }
                }
            }.start();
            return -6;
        }
        if (this.downloadFlag) {
            L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "is downloading state,you cann't download again");
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.9
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback_temp != null) {
                        L_landiDownload.this.dlCallback_temp.onDownloadError(-7);
                    }
                }
            }.start();
            return -7;
        }
        this.mDownLoadCondition = new ConditionVariable();
        this.dlCallback = downloadCallback;
        this.downloadFlag = true;
        this.mDownloadState = DownLoadState.DOWNLOAD_START;
        this.needWaitDataTimeout = false;
        this.downloadSendFramFlag = false;
        this.downloadRcvLen = 0;
        int i17 = 0;
        while (true) {
            byte[] bArr2 = this.downloadRcvData;
            if (i17 >= bArr2.length) {
                break;
            }
            bArr2[i17] = 0;
            i17++;
        }
        byte[] bArr3 = new byte[16];
        int i18 = this.downloadVendor;
        if (i18 == 0) {
            for (int i19 = 0; i19 < 16; i19++) {
                bArr3[i19] = bArr[i19];
            }
            try {
                String str = new String(bArr3, new String("UTF-8"));
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "fileTypeString=" + str);
                if (str.contains("CTRL")) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is CTRL file");
                    i11 = 0;
                } else if (str.contains("USER")) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is USER file");
                    i11 = 1;
                } else if (str.contains("PAR")) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is PARA file");
                    i11 = 2;
                } else if (str.contains("LANDI-UNS")) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is UNS file");
                    i11 = 3;
                } else if (str.contains("FONT")) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is FONT file");
                    i11 = 4;
                } else if (str.contains("USCFG")) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is USCFG file");
                    i11 = 5;
                } else if (str.contains("DBCFG")) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is DBCFG file");
                    i11 = 6;
                } else if (str.contains("PMPT")) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is PROMPT file");
                    i11 = 7;
                } else if (str.contains("BTFW")) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is BTFW file");
                    i11 = 8;
                } else if (str.contains("GM")) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "file is GM file");
                    i11 = 9;
                } else {
                    BluetoothLog.m114694e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "no surport type, set type=NO_SUPPORT, then download it to mPOS directly");
                    i11 = 51;
                }
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
                L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "UnsupportedEncodingException");
            }
        } else {
            i11 = i18 == 1 ? 50 : -1;
        }
        if (i11 == 3) {
            this.isUnsFileDownload = true;
            byte b11 = bArr[16];
            byte b12 = bArr[17];
            i13 = (bArr[18] & 255) + ((bArr[19] * 256) & 65280);
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "rawFileData[16]=" + ((int) bArr[16]) + ",rawFileData[17]=" + ((int) bArr[17]) + ",rawFileData[18]=" + ((int) bArr[18]) + ",rawFileData[19]=" + ((int) bArr[19]));
            StringBuilder sb2 = new StringBuilder(String.valueOf(Util.getMethodLine()));
            sb2.append("((int)rawFileData[18])&0xff=");
            sb2.append(bArr[18] & 255);
            L_BluetoothLog.m114703d(DEBUG_TAG, sb2.toString());
            StringBuilder sb3 = new StringBuilder(String.valueOf(Util.getMethodLine()));
            sb3.append("fileNum=");
            sb3.append(i13);
            L_BluetoothLog.m114703d(DEBUG_TAG, sb3.toString());
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "uns_CRC16_hi=" + ((int) b12) + ",uns_CRC16_low=" + ((int) b11));
            byte[] bArr4 = new byte[length + (-18)];
            int i21 = 18;
            while (i21 < length) {
                bArr4[i21 - 18] = bArr[i21];
                i21++;
                z11 = true;
            }
            short crc = new L_CRC16().getCrc(bArr4);
            byte b13 = (byte) (crc & 255);
            byte b14 = (byte) ((crc >> 8) & 255);
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "cac_uns_CRC16_hi=" + (b14 & 255) + ",cac_uns_CRC16_low=" + (b13 & 255) + ",cac_uns_CRC16=" + (crc & C35467d2.f133506d));
            if (b13 == b11 && b14 == b12) {
                this.AllFileTotalFrame = 0;
                this.currentDownloadFrame = 0;
                int i22 = 0;
                while (i22 < i13) {
                    int i23 = i22 * 32;
                    int i24 = ((bArr[i23 + 131] * 16777216) & (-16777216)) + ((bArr[i23 + 130] * 65536) & 16711680) + ((bArr[i23 + InterfaceC32369r.f125233q0] * 256) & 65280) + (bArr[i23 + 128] & 255);
                    int i25 = ((bArr[i23 + 135] * 16777216) & (-16777216)) + ((bArr[i23 + 134] * 65536) & 16711680) + ((bArr[i23 + 133] * 256) & 65280) + (bArr[i23 + InterfaceC32369r.f125242t0] & 255);
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",fileOffSet=" + i24 + ",fileLen=" + i25);
                    for (int i26 = 0; i26 < 16; i26++) {
                        bArr3[i26] = bArr[i26 + i24];
                    }
                    try {
                        String str2 = new String(bArr3, new String("UTF-8"));
                        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",fileTypeString=" + str2);
                        if (str2.contains("CTRL")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",file is CTRL file");
                        } else if (str2.contains("USER")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",file is USER file");
                        } else if (str2.contains("PAR")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",file is PARA file");
                            if (i25 > 8192) {
                                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",PARA file--fileLen=" + i25 + ",set it to 8192");
                                i25 = 8192;
                            } else {
                                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",PARA file--fileLen=" + i25);
                            }
                        } else if (str2.contains("FONT")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",file is FONT file");
                        } else if (str2.contains("USCFG")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",file is USCFG file");
                        } else if (str2.contains("DBCFG")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",file is DBCFG file");
                        } else if (str2.contains("PMPT")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",file is PROMPT file");
                        } else if (str2.contains("BTFW")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",file is BTFW file");
                        } else {
                            if (!str2.contains("GM")) {
                                L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",no surport type--0");
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = true;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.11
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (L_landiDownload.this.dlCallback != null) {
                                            L_landiDownload.this.dlCallback.onDownloadError(-2);
                                        }
                                    }
                                }.start();
                                return -1;
                            }
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",file is GM file");
                        }
                    } catch (UnsupportedEncodingException e12) {
                        e12.printStackTrace();
                        L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=0,UnsupportedEncodingException--11");
                    }
                    int i27 = (i25 + EventType.ALL) / 4096;
                    this.AllFileTotalFrame += i27;
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "k=" + i22 + ",fileLen=" + i25 + ",singleFileTotalFrame=" + i27);
                    i22++;
                    z11 = true;
                }
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "AllFileTotalFrame=" + this.AllFileTotalFrame);
                this.dataArray.clear();
                this.dataArray.add(Byte.valueOf(ISO7816.INS_MANAGE_CHANNEL));
                this.dataArray.add(Byte.valueOf(b12));
                this.dataArray.add(Byte.valueOf(b11));
                this.downloadSendFramFlag = z11;
                this.needWaitDataTimeout = false;
                if (downloadSendData(this.dataArray, 1000L) < 0) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed--222222");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = z11;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.12
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            if (L_landiDownload.this.dlCallback != null) {
                                L_landiDownload.this.dlCallback.onDownloadError(-3);
                            }
                        }
                    }.start();
                    return -2;
                }
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block--3333333");
                this.mDownLoadCondition.block(10000L);
                this.mDownLoadCondition.close();
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close--333333333");
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
                if (this.mDownloadState != DownLoadState.DOWNLOAD_SEND_OK) {
                    int i28 = m114709xc11c5825()[this.mDownloadState.ordinal()];
                    if (i28 == 5) {
                        L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT--3");
                        this.dataArray.clear();
                        this.downloadFlag = false;
                        this.downloadSendFramFlag = false;
                        this.downloadRcvLen = 0;
                        this.needWaitDataTimeout = z11;
                        this.mDownloadState = DownLoadState.DOWNLOAD_END;
                        return -2;
                    }
                    if (i28 != 6) {
                        L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR--3");
                        this.dataArray.clear();
                        this.downloadFlag = false;
                        this.downloadSendFramFlag = false;
                        this.downloadRcvLen = 0;
                        this.needWaitDataTimeout = z11;
                        this.mDownloadState = DownLoadState.DOWNLOAD_END;
                        return -2;
                    }
                    L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR--3");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = z11;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    return -2;
                }
                i12 = 0;
                while (true) {
                    if (i12 >= i13) {
                        iDownLoadSingleFile = 0;
                        break;
                    }
                    int i29 = i12 * 32;
                    int i31 = ((bArr[i29 + 131] * 16777216) & (-16777216)) + ((bArr[i29 + 130] * 65536) & 16711680) + ((bArr[i29 + InterfaceC32369r.f125233q0] * 256) & 65280) + (bArr[i29 + 128] & 255);
                    int i32 = ((bArr[i29 + 135] * 16777216) & (-16777216)) + ((bArr[i29 + 134] * 65536) & 16711680) + ((bArr[i29 + 133] * 256) & 65280) + (bArr[i29 + InterfaceC32369r.f125242t0] & 255);
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",fileOffSet=" + i31 + ",fileLen=" + i32);
                    byte[] bArr5 = new byte[i32];
                    for (int i33 = i31; i33 < i31 + i32; i33++) {
                        bArr5[i33 - i31] = bArr[i33];
                    }
                    for (int i34 = 0; i34 < 16; i34++) {
                        bArr3[i34] = bArr5[i34];
                    }
                    try {
                        String str3 = new String(bArr3, new String("UTF-8"));
                        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",fileTypeString=" + str3);
                        if (str3.contains("CTRL")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is CTRL file");
                            i16 = 0;
                        } else if (str3.contains("USER")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is USER file");
                            i16 = 1;
                        } else if (str3.contains("PAR")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is PARA file");
                            if (i32 > 8192) {
                                try {
                                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",PARA file--fileLen=" + i32 + ",set it to 8192");
                                    i16 = 2;
                                    i32 = 8192;
                                } catch (UnsupportedEncodingException e13) {
                                    e = e13;
                                    i15 = 2;
                                    e.printStackTrace();
                                    L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",UnsupportedEncodingException--11");
                                    i16 = i15;
                                    if (i16 != 2) {
                                    }
                                }
                            } else {
                                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",PARA file--fileLen=" + i32);
                                i16 = 2;
                            }
                        } else if (str3.contains("FONT")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is FONT file");
                            i16 = 4;
                        } else if (str3.contains("USCFG")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is USCFG file");
                            i16 = 5;
                        } else if (str3.contains("DBCFG")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is DBCFG file");
                            i16 = 6;
                        } else if (str3.contains("PMPT")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is PROMPT file");
                            i16 = 7;
                        } else if (str3.contains("BTFW")) {
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is BTFW file");
                            i16 = 8;
                        } else {
                            if (!str3.contains("GM")) {
                                L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",no surport type--0");
                                this.dataArray.clear();
                                this.downloadFlag = false;
                                this.downloadSendFramFlag = false;
                                this.downloadRcvLen = 0;
                                this.needWaitDataTimeout = z11;
                                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                                new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.13
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (L_landiDownload.this.dlCallback != null) {
                                            L_landiDownload.this.dlCallback.onDownloadError(-2);
                                        }
                                    }
                                }.start();
                                return -1;
                            }
                            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is GM file");
                            i16 = 9;
                        }
                    } catch (UnsupportedEncodingException e14) {
                        e = e14;
                        i15 = -1;
                    }
                    if (i16 != 2) {
                        byte[] bArr6 = new byte[i32];
                        for (int i35 = 0; i35 < i32; i35++) {
                            bArr6[i35] = bArr5[i35];
                        }
                        iDownLoadSingleFile = downLoadSingleFile(bArr6, i16, i32);
                        if (iDownLoadSingleFile != 0) {
                            break;
                        }
                        this.currentDownloadFrame += (i32 + EventType.ALL) / 4096;
                        i12++;
                    } else {
                        iDownLoadSingleFile = downLoadSingleFile(bArr5, i16, i32);
                        if (iDownLoadSingleFile != 0) {
                            break;
                        }
                        this.currentDownloadFrame += (i32 + EventType.ALL) / 4096;
                        i12++;
                    }
                }
            } else {
                L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "uns CRC wrong");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.10
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (L_landiDownload.this.dlCallback != null) {
                            L_landiDownload.this.dlCallback.onDownloadError(-13);
                        }
                    }
                }.start();
                return -1;
            }
        } else {
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "not uns file");
            short crc2 = new L_CRC16().getCrc(bArr);
            byte b15 = (byte) (crc2 & 255);
            byte b16 = (byte) ((crc2 >> 8) & 255);
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "0x70+crc-- data_CRC16 = " + (crc2 & C35467d2.f133506d) + ",data_CRC16_hi=" + (b16 & 255) + ",data_CRC16_low=" + (b15 & 255));
            this.dataArray.clear();
            this.dataArray.add(Byte.valueOf(ISO7816.INS_MANAGE_CHANNEL));
            this.dataArray.add(Byte.valueOf(b16));
            this.dataArray.add(Byte.valueOf(b15));
            this.downloadSendFramFlag = true;
            this.needWaitDataTimeout = false;
            if (downloadSendData(this.dataArray, 1000L) < 0) {
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed--3333333");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.14
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (L_landiDownload.this.dlCallback != null) {
                            L_landiDownload.this.dlCallback.onDownloadError(-3);
                        }
                    }
                }.start();
                return -2;
            }
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block--44444444");
            this.mDownLoadCondition.block(10000L);
            this.mDownLoadCondition.close();
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close--44444444444");
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
            if (this.mDownloadState != DownLoadState.DOWNLOAD_SEND_OK) {
                int i36 = m114709xc11c5825()[this.mDownloadState.ordinal()];
                if (i36 == 5) {
                    L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT--3");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = true;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    return -2;
                }
                if (i36 != 6) {
                    L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR--3");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = true;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    return -2;
                }
                L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR--3");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                return -2;
            }
            this.currentDownloadFrame = 0;
            this.isUnsFileDownload = false;
            if (i11 == 2) {
                if (length > 8192) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "PARA file--size=" + length + ",set it to 8192");
                    i14 = 8192;
                } else {
                    L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "PARA file--fileLen=" + length);
                    i14 = length;
                }
                this.AllFileTotalFrame = (i14 + EventType.ALL) / 4096;
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "AllFileTotalFrame=" + this.AllFileTotalFrame);
                byte[] bArr7 = new byte[i14];
                for (int i37 = 0; i37 < i14; i37++) {
                    bArr7[i37] = bArr[i37];
                }
                iDownLoadSingleFile = downLoadSingleFile(bArr7, i11, i14);
                i12 = iDownLoadSingleFile == 0 ? 1 : 0;
            } else {
                this.AllFileTotalFrame = (length + EventType.ALL) / 4096;
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "AllFileTotalFrame=" + this.AllFileTotalFrame);
                iDownLoadSingleFile = downLoadSingleFile(bArr, i11, length);
                if (iDownLoadSingleFile == 0) {
                }
            }
            i13 = 1;
        }
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "fileNum=" + i13 + ",i=" + i12);
        if (i12 == i13) {
            this.dataArray.clear();
            int i38 = 0;
            while (true) {
                byte[] bArr8 = this.downloadFinishData;
                if (i38 >= bArr8.length) {
                    break;
                }
                this.dataArray.add(Byte.valueOf(bArr8[i38]));
                i38++;
            }
            this.downloadSendFramFlag = true;
            this.needWaitDataTimeout = false;
            if (downloadSendData(this.dataArray, 1000L) < 0) {
                L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "downloadSendData failed--5");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.15
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (L_landiDownload.this.dlCallback != null) {
                            L_landiDownload.this.dlCallback.onDownloadError(-100);
                        }
                    }
                }.start();
                return -8;
            }
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block--5");
            this.mDownLoadCondition.block(10000L);
            this.mDownLoadCondition.close();
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close--5");
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "mDownloadState=" + this.mDownloadState);
            if (this.mDownloadState != DownLoadState.DOWNLOAD_SEND_OK) {
                int i39 = m114709xc11c5825()[this.mDownloadState.ordinal()];
                if (i39 == 5) {
                    L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT--5");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = true;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    return -8;
                }
                if (i39 != 6) {
                    L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "default--DOWNLOAD_ERROR--5");
                    this.dataArray.clear();
                    this.downloadFlag = false;
                    this.downloadSendFramFlag = false;
                    this.downloadRcvLen = 0;
                    this.needWaitDataTimeout = true;
                    this.mDownloadState = DownLoadState.DOWNLOAD_END;
                    return -8;
                }
                L_BluetoothLog.m114704e(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "DOWNLOAD_ERROR--5");
                this.dataArray.clear();
                this.downloadFlag = false;
                this.downloadSendFramFlag = false;
                this.downloadRcvLen = 0;
                this.needWaitDataTimeout = true;
                this.mDownloadState = DownLoadState.DOWNLOAD_END;
                return -8;
            }
            L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "Download successful");
            new Thread() { // from class: com.landicorp.tms_for_noack.L_landiDownload.16
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (L_landiDownload.this.dlCallback != null) {
                        L_landiDownload.this.dlCallback.onDownloadComplete();
                    }
                }
            }.start();
            return 0;
        }
        L_BluetoothLog.m114703d(DEBUG_TAG, String.valueOf(Util.getMethodLine()) + "Download failed--" + i12 + " files downloaded");
        return iDownLoadSingleFile;
    }
}
