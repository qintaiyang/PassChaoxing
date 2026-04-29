package com.landicorp.liu.comm.api;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.landicorp.liu.comm.api.LEBluetoothManager;
import com.landicorp.robert.comm.api.CommunicationManagerBase;
import com.landicorp.robert.comm.util.StringUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LEBluetoothManager_Raw extends LEBluetoothManager {
    private static final String LOG_TAG = "LEBluetoothManager_Raw";
    private static LEBluetoothManager_Raw mManagerInstance_Raw;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class RawRecvThread extends LEBluetoothManager.RecvThread {
        public RawRecvThread() {
            super();
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.RecvThread, java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                byte[] bArrDecrease = LEBluetoothManager_Raw.this.mReadQueue.decrease();
                if (this.mExit) {
                    LEBluetoothManager_Raw lEBluetoothManager_Raw = LEBluetoothManager_Raw.this;
                    lEBluetoothManager_Raw.mHandoutNotifyQueue.increase(new LEBluetoothManager.HandoutNotify(3, -1, -1, null));
                    return;
                } else if (bArrDecrease != null) {
                    Log.i(LEBluetoothManager_Raw.LOG_TAG, "RawRecvThread: read " + StringUtil.byte2HexStr(bArrDecrease));
                    LEBluetoothManager_Raw.this.onData(bArrDecrease);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class RawSendHandler extends LEBluetoothManager.SendHandler {
        public RawSendHandler(Looper looper) {
            super(looper);
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.SendHandler, android.os.Handler
        public void handleMessage(Message message) {
            if (this.mExit) {
                Log.i(LEBluetoothManager_Raw.LOG_TAG, "SendHandler - mExit is true,return and loss all msgs");
                return;
            }
            byte[] bArr = (byte[]) message.obj;
            if (message.what != 68) {
                return;
            }
            LEBluetoothManager_Raw.this.mHandoutNotifyQueue.clear();
            Log.i(LEBluetoothManager_Raw.LOG_TAG, "SendHandler - send frame data :" + StringUtil.byte2HexStr(bArr, true));
            int iWriteData = LEBluetoothManager_Raw.this.WriteData(bArr);
            if (iWriteData == 0) {
                LEBluetoothManager_Raw.this.onSend();
                return;
            }
            if (iWriteData == -1) {
                Log.e(LEBluetoothManager_Raw.LOG_TAG, "WriteData to Characteristics failure. Param error!");
                LEBluetoothManager_Raw.this.onError(9, "Write Data error. Param error!");
                return;
            }
            if (iWriteData == -2) {
                Log.e(LEBluetoothManager_Raw.LOG_TAG, "WriteData to Characteristics failure. BluetoothGattWriteCharacteristic error!");
                LEBluetoothManager_Raw.this.onError(9, "Write Data error. BluetoothGattWriteCharacteristic error!");
                return;
            }
            if (iWriteData == -3) {
                Log.e(LEBluetoothManager_Raw.LOG_TAG, "WriteData to Characteristics failure. WriteCharacteristic method error!");
                LEBluetoothManager_Raw.this.onError(9, "Write Data error. WriteCharacteristic method error!");
                return;
            }
            if (iWriteData == -4) {
                Log.e(LEBluetoothManager_Raw.LOG_TAG, "WriteData to Characteristics failure. WriteCharacteristic exception!");
                LEBluetoothManager_Raw.this.onError(9, "Write Data error. WriteCharacteristic exception!");
                return;
            }
            if (iWriteData == -5) {
                Log.e(LEBluetoothManager_Raw.LOG_TAG, "WriteData to Characteristics failure.");
                LEBluetoothManager_Raw.this.onError(9, "Write Data error.");
                return;
            }
            if (iWriteData == -6) {
                Log.e(LEBluetoothManager_Raw.LOG_TAG, "WriteData to Characteristics failure. BeginReliableWrite error!");
                LEBluetoothManager_Raw.this.onError(9, "Write Data error. BeginReliableWrite error!");
            } else if (iWriteData == -7) {
                Log.e(LEBluetoothManager_Raw.LOG_TAG, "WriteData to Characteristics failure. ExecuteReliableWrite error!");
                LEBluetoothManager_Raw.this.onError(9, "Write Data error. ExecuteReliableWrite error!");
            } else if (iWriteData == -8) {
                Log.e(LEBluetoothManager_Raw.LOG_TAG, "WriteData to Characteristics failure. Creadit zero timeout!");
                LEBluetoothManager_Raw.this.onError(9, "Write Data error. Creadit zero timeout!");
            }
        }
    }

    @Override // com.landicorp.liu.comm.api.LEBluetoothManager
    public void CreateRecvTask() {
        RawRecvThread rawRecvThread = new RawRecvThread();
        this.mRecvThread = rawRecvThread;
        rawRecvThread.setDaemon(true);
        this.mRecvThread.setName("Robert.BTLE.RecvThread_Raw");
        this.mRecvThread.start();
    }

    @Override // com.landicorp.liu.comm.api.LEBluetoothManager
    public void CreateSendTask() {
        HandlerThread handlerThread = new HandlerThread("Robert.BTLE.SendThread_Raw");
        this.mSendThread = handlerThread;
        handlerThread.setDaemon(true);
        this.mSendThread.start();
        this.mSendHandler = new RawSendHandler(this.mSendThread.getLooper());
    }

    @Override // com.landicorp.liu.comm.api.LEBluetoothManager, com.landicorp.robert.comm.api.CommunicationManagerBase
    public CommunicationManagerBase.DeviceCommunicationChannel getDeviceCommunicationChannel() {
        return CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_RAW;
    }

    public LEBluetoothManager_Raw(Context context) {
        super(context);
    }

    /* renamed from: getInstance, reason: collision with other method in class */
    public static synchronized LEBluetoothManager_Raw m170489getInstance(Context context) {
        Log.d(LOG_TAG, "LEBluetoothManager_Raw getInstance(context)");
        LEBluetoothManager_Raw lEBluetoothManager_Raw = mManagerInstance_Raw;
        if (lEBluetoothManager_Raw != null) {
            return lEBluetoothManager_Raw;
        }
        if (context == null) {
            return null;
        }
        LEBluetoothManager_Raw lEBluetoothManager_Raw2 = new LEBluetoothManager_Raw(context);
        mManagerInstance_Raw = lEBluetoothManager_Raw2;
        return lEBluetoothManager_Raw2;
    }

    /* renamed from: getInstance, reason: collision with other method in class */
    public static synchronized LEBluetoothManager_Raw m170488getInstance() {
        Log.d(LOG_TAG, "LEBluetoothManager_Raw getInstance() " + mManagerInstance_Raw);
        LEBluetoothManager_Raw lEBluetoothManager_Raw = mManagerInstance_Raw;
        if (lEBluetoothManager_Raw != null) {
            return lEBluetoothManager_Raw;
        }
        return null;
    }
}
