package com.landicorp.bandBase;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.landicorp.liu.comm.api.BluetoothLog;
import com.landicorp.liu.comm.api.DownloadCallback;
import com.landicorp.robert.comm.api.CommunicationCallBack;
import com.landicorp.robert.comm.api.CommunicationManagerBase;
import com.landicorp.robert.comm.api.DeviceInfo;
import com.landicorp.robert.comm.util.StringUtil;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CommandMachine implements CommunicationCallBack {
    private static CommandMachine mCommandMachine;
    private ArrayList<BaseCommandCell> commandPack;
    private CommunicationManagerBase mCommunicationManagerBase = null;
    private Context mContext;
    private Dictionary<String, String> mapDictionary;
    private ExecutorService pool;
    private ByteArrayOutputStream respData;
    private CountDownLatch startSignal;
    private Timer timer;

    public boolean openDeviceSync(DeviceInfo deviceInfo) {
        if (this.mCommunicationManagerBase == null) {
            this.mCommunicationManagerBase = CommunicationManagerBase.getInstance(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_VENDOR_RAW, this.mContext);
        }
        Log.e("CommandMachine", "lib Ver = " + CommunicationManagerBase.getLibVersion());
        return this.mCommunicationManagerBase.openDevice(deviceInfo.getIdentifier(), new CommunicationCallBack() { // from class: com.landicorp.bandBase.CommandMachine.1
            @Override // com.landicorp.robert.comm.api.CommunicationCallBack
            public void onError(int i11, String str) {
                Intent intent = new Intent();
                intent.setAction("com.landicorp.bleBroadcast");
                intent.putExtra("deviceState", "close");
                CommandMachine.this.mContext.sendBroadcast(intent);
                Log.d("CommandMachine", "clear command list");
            }

            @Override // com.landicorp.robert.comm.api.CommunicationCallBack
            public void onHealthDataChange(byte[] bArr) {
                Log.e("CommandMachine", "onHealthDataChange1  " + StringUtil.byte2HexStr(bArr));
                Intent intent = new Intent();
                intent.setAction("com.landicorp.healthDataBroadcast");
                intent.putExtra("heathData", bArr);
                CommandMachine.this.mContext.sendBroadcast(intent);
            }

            @Override // com.landicorp.robert.comm.api.CommunicationCallBack
            public void onSendOK() {
            }

            @Override // com.landicorp.robert.comm.api.CommunicationCallBack
            public void onTimeout() {
            }

            @Override // com.landicorp.robert.comm.api.CommunicationCallBack
            public void onProgress(byte[] bArr) {
            }

            @Override // com.landicorp.robert.comm.api.CommunicationCallBack
            public void onReceive(byte[] bArr) {
            }
        }, CommunicationManagerBase.CommunicationMode.MODE_DUPLEX) == 0;
    }

    public synchronized void setLogLevel(int i11) {
        try {
            if (i11 != 0) {
                CommunicationManagerBase.getLogCtrl().setDebugLevel(-1);
                BluetoothLog.setBluetoothLog(true);
            } else {
                CommunicationManagerBase.getLogCtrl().setDebugLevel(0);
                BluetoothLog.setBluetoothLog(false);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void startSearchDev(CommunicationManagerBase.DeviceSearchListener deviceSearchListener, boolean z11, boolean z12, long j11) {
        CommunicationManagerBase.searchDevices(deviceSearchListener, CommunicationManagerBase.SearchMode.LEBLUETOOTH, this.mContext, j11 * 1000);
    }

    public synchronized void stopSearchDev() {
        CommunicationManagerBase.stopSearchDevices();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exchangceDataWithMpos() throws InterruptedException {
        Log.d("CommandMachine", "exchangceDataWithBand size = " + this.commandPack.size());
        this.respData = new ByteArrayOutputStream();
        BaseCommandCell baseCommandCell = this.commandPack.get(0);
        Log.d("CommandMachine", "Run Command = " + baseCommandCell.getClass().getName());
        byte[] bytes = baseCommandCell.toBytes();
        int i11 = baseCommandCell.communicationTimeOut;
        Log.d("CommandMachine", "Send data = " + StringUtil.byte2HexStr(bytes));
        ArrayList arrayList = new ArrayList();
        for (byte b11 : bytes) {
            arrayList.add(Byte.valueOf(b11));
        }
        CommunicationManagerBase communicationManagerBase = this.mCommunicationManagerBase;
        if (communicationManagerBase == null || !communicationManagerBase.isConnected()) {
            Log.d("CommandMachine", "Band no connect !!");
            baseCommandCell.onErrorListener.onError(-3, "通讯未连接!");
            synchronized (this.commandPack) {
                this.commandPack.clear();
            }
            return;
        }
        this.startSignal = new CountDownLatch(1);
        long j11 = i11;
        if (this.mCommunicationManagerBase.exchangeData(arrayList, j11, this) != 0) {
            Log.d("CommandMachine", "send Data Err!!");
            baseCommandCell.onErrorListener.onError(-2, "发送数据失败");
            return;
        }
        Timer timer = new Timer();
        this.timer = timer;
        timer.schedule(new TimerTask() { // from class: com.landicorp.bandBase.CommandMachine.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Log.e("CommandMachine", "Communication Time Out!!!");
                CommandMachine.this.pool.shutdownNow();
            }
        }, j11);
        try {
            this.startSignal.await();
        } catch (InterruptedException e11) {
            Log.d("CommandMachine", "InterruptedException");
            e11.printStackTrace();
            if (this.mCommunicationManagerBase != null) {
                this.commandPack.clear();
                baseCommandCell.onErrorListener.onError(-1, "用户取消");
            }
        }
        this.timer.cancel();
        Log.d("CommandMachine", "Out Exchange Data with POS");
    }

    private void processOnError(int i11, String str) {
        Log.d("CommandMachine", "processOnError");
        BaseCommandCell baseCommandCell = this.commandPack.get(0);
        this.commandPack.remove(0);
        OnErrorListener onErrorListener = baseCommandCell.onErrorListener;
        if (onErrorListener != null) {
            onErrorListener.onError(i11, str);
        }
    }

    private void processOnRecceive(byte[] bArr) {
        Log.d("CommandMachine", "processOnRecceive");
        BaseCommandCell baseCommandCell = this.commandPack.get(0);
        this.commandPack.remove(0);
        baseCommandCell.parseRespFrame(bArr);
    }

    private void processOnTimeOut() {
        Log.d("CommandMachine", "processOnTimeOut");
        BaseCommandCell baseCommandCell = this.commandPack.get(0);
        this.commandPack.clear();
        OnErrorListener onErrorListener = baseCommandCell.onErrorListener;
        if (onErrorListener != null) {
            onErrorListener.onError(-1, "终端应答数据超时");
        }
    }

    public static synchronized CommandMachine shareInstance(Context context) {
        CommandMachine commandMachine = mCommandMachine;
        if (commandMachine != null) {
            return commandMachine;
        }
        try {
            mCommandMachine = new CommandMachine(context);
        } catch (Exception unused) {
            mCommandMachine = null;
        }
        return mCommandMachine;
    }

    public void breakOpenProcess() {
        CommunicationManagerBase communicationManagerBase = this.mCommunicationManagerBase;
        if (communicationManagerBase != null) {
            communicationManagerBase.breakOpenProcess();
        }
    }

    public void cancelCommand() {
        Log.e("CommandMachine", "cancelCommand!!!");
        CommunicationManagerBase communicationManagerBase = this.mCommunicationManagerBase;
        if (communicationManagerBase == null || !communicationManagerBase.isConnected()) {
            return;
        }
        this.pool.shutdownNow();
        CommunicationManagerBase communicationManagerBase2 = this.mCommunicationManagerBase;
        if (communicationManagerBase2 == null || !communicationManagerBase2.isConnected()) {
            Log.d("CommandMachine", "Band disconnect !!");
            return;
        }
        byte[] bArrHexStr2Bytes = StringUtil.hexStr2Bytes("4C4200062F00FF08000003D3");
        ArrayList arrayList = new ArrayList();
        for (byte b11 : bArrHexStr2Bytes) {
            arrayList.add(Byte.valueOf(b11));
        }
        this.mCommunicationManagerBase.exchangeData(arrayList, 10000L, null);
    }

    public void closeDevice() {
        Log.e("CommandMachine", "closeDevice");
        mCommandMachine = null;
        CommunicationManagerBase communicationManagerBase = this.mCommunicationManagerBase;
        if (communicationManagerBase == null) {
            return;
        }
        communicationManagerBase.closeDevice();
        this.mCommunicationManagerBase.closeResource();
        this.mCommunicationManagerBase = null;
        this.mapDictionary = null;
        this.commandPack = null;
        this.pool.shutdownNow();
    }

    public void disconnectLink() {
        Log.e("CommandMachine", "disconnectLink!!!");
        CommunicationManagerBase communicationManagerBase = this.mCommunicationManagerBase;
        if (communicationManagerBase != null) {
            communicationManagerBase.closeDevice();
        }
        this.pool.shutdownNow();
    }

    public void execCommand(BaseCommandCell baseCommandCell) {
        CommunicationManagerBase communicationManagerBase = this.mCommunicationManagerBase;
        if (communicationManagerBase == null || !communicationManagerBase.isConnected()) {
            Log.d("CommandMachine", "Band disconnect !!");
            baseCommandCell.onErrorListener.onError(-3, "通讯未连接!");
            return;
        }
        if (this.commandPack == null) {
            Log.d("CommandMachine", "commandPack == null");
        }
        synchronized (this.commandPack) {
            this.commandPack.add(baseCommandCell);
        }
        Log.d("CommandMachine", "ADD new Command to list= " + baseCommandCell.getClass().getName() + " size = " + this.commandPack.size());
        if (this.pool.isShutdown()) {
            this.pool = Executors.newSingleThreadExecutor();
        }
        this.pool.execute(new Runnable() { // from class: com.landicorp.bandBase.CommandMachine.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommandMachine.this.exchangceDataWithMpos();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public boolean isConnected() {
        CommunicationManagerBase communicationManagerBase = this.mCommunicationManagerBase;
        if (communicationManagerBase == null) {
            return false;
        }
        return communicationManagerBase.isConnected();
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onError(int i11, String str) {
        Log.d("CommandMachine", "onError" + i11);
        if (i11 != 20 && i11 != 21) {
            if (this.commandPack.isEmpty()) {
                Log.d("CommandMachine", "commandPack is empty");
                return;
            } else {
                if (i11 == 12 || i11 == 13) {
                    return;
                }
                processOnError(i11, str);
                this.startSignal.countDown();
                return;
            }
        }
        Intent intent = new Intent();
        intent.setAction("com.landicorp.bleBroadcast");
        intent.putExtra("deviceState", "close");
        this.mContext.sendBroadcast(intent);
        Log.d("CommandMachine", "clear command list");
        if (this.commandPack.size() > 0) {
            BaseCommandCell baseCommandCell = this.commandPack.get(0);
            this.commandPack.clear();
            baseCommandCell.onErrorListener.onError(-3, String.valueOf(str) + i11);
            this.startSignal.countDown();
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onHealthDataChange(byte[] bArr) {
        Log.e("CommandMachine", "onHealthDataChange2  " + StringUtil.byte2HexStr(bArr));
        Intent intent = new Intent();
        intent.setAction("com.landicorp.healthDataBroadcast");
        intent.putExtra("heathData", bArr);
        this.mContext.sendBroadcast(intent);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onSendOK() {
        Log.d("CommandMachine", "onSendOK");
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onTimeout() {
        Log.d("CommandMachine", "onTimeout");
        if (this.commandPack.isEmpty()) {
            Log.d("CommandMachine", "commandPack is empty");
        } else {
            processOnTimeOut();
        }
        this.startSignal.countDown();
    }

    @SuppressLint({"DefaultLocale"})
    public void processOnProgress(byte[] bArr) {
        Log.d("CommandMachine", "processOnProgress");
        this.commandPack.get(0).processProgressMessage(this.mapDictionary.get(StringUtil.byte2HexStr(bArr).toUpperCase(Locale.getDefault())));
    }

    public void updateFirmware(String str, DownloadCallback downloadCallback) {
        CommunicationManagerBase communicationManagerBase = this.mCommunicationManagerBase;
        if (communicationManagerBase == null || !communicationManagerBase.isConnected()) {
            downloadCallback.onDownloadError(-1);
        } else {
            this.mCommunicationManagerBase.downLoad(str, downloadCallback);
        }
    }

    public CommandMachine(Context context) {
        this.commandPack = null;
        this.mapDictionary = null;
        CommunicationManagerBase.getLogCtrl().setDebugLevel(0);
        this.mContext = context;
        this.commandPack = new ArrayList<>();
        Hashtable hashtable = new Hashtable();
        this.mapDictionary = hashtable;
        hashtable.put("FFFF", "终端应答数据过短");
        this.mapDictionary.put("CE01", "请刷卡");
        this.mapDictionary.put("CE02", "请确认卡号");
        this.mapDictionary.put("CE03", "请输入密码");
        this.mapDictionary.put("CE04", "不支持的指令");
        this.mapDictionary.put("CE05", "非法参数");
        this.mapDictionary.put("CE06", "Data域内容有误");
        this.mapDictionary.put("CE07", "Le不为0");
        this.mapDictionary.put("CE08", "用户操作超时");
        this.mapDictionary.put("CE09", "用户取消操作");
        this.mapDictionary.put("CE0A", "请重刷");
        this.mapDictionary.put("CE10", "请插卡");
        this.mapDictionary.put("CE11", "请刷卡或插入IC卡");
        this.mapDictionary.put("CE12", "请插入IC卡");
        this.mapDictionary.put("CE13", "请刷卡或插入IC卡,设备电量低,请及时充电!");
        this.pool = Executors.newSingleThreadExecutor();
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onProgress(byte[] bArr) {
        Log.d("CommandMachine", "on progress data = " + StringUtil.byte2HexStr(bArr));
        if (this.commandPack.isEmpty()) {
            Log.d("CommandMachine", "commandPack is empty");
        } else {
            processOnProgress(bArr);
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onReceive(byte[] bArr) throws IOException {
        Log.d("CommandMachine", "Rev data = " + StringUtil.byte2HexStr(bArr));
        try {
            this.respData.write(bArr);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        byte[] byteArray = this.respData.toByteArray();
        if (byteArray[0] == 76 && byteArray[1] == 66) {
            if (byteArray.length > 4) {
                String str = String.format("%02x%02x", Byte.valueOf(byteArray[2]), Byte.valueOf(byteArray[3]));
                Log.e("CommandMachine", "Rev Length = " + str);
                try {
                    if (Integer.parseInt(str, 10) + 6 == this.respData.toByteArray().length) {
                        if (this.commandPack.isEmpty()) {
                            Log.d("CommandMachine", "commandPack is empty");
                            this.startSignal.countDown();
                        } else {
                            processOnRecceive(this.respData.toByteArray());
                            this.startSignal.countDown();
                        }
                    }
                    return;
                } catch (NumberFormatException unused) {
                    if (this.commandPack.size() > 0) {
                        BaseCommandCell baseCommandCell = this.commandPack.get(0);
                        this.commandPack.remove(0);
                        baseCommandCell.onErrorListener.onError(-4, "帧格式错!");
                        this.startSignal.countDown();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (this.commandPack.size() > 0) {
            Log.d("CommandMachine", "Heard Err 4C42");
            BaseCommandCell baseCommandCell2 = this.commandPack.get(0);
            this.commandPack.remove(0);
            baseCommandCell2.onErrorListener.onError(-4, "帧格式错!");
            this.startSignal.countDown();
        }
    }

    public boolean openDeviceSync(DeviceInfo deviceInfo, int i11, int i12) {
        if (this.mCommunicationManagerBase == null) {
            this.mCommunicationManagerBase = CommunicationManagerBase.getInstance(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_VENDOR_RAW, this.mContext);
        }
        Log.e("CommandMachine", "lib Ver = " + CommunicationManagerBase.getLibVersion());
        return this.mCommunicationManagerBase.openDevice(deviceInfo.getIdentifier(), new CommunicationCallBack() { // from class: com.landicorp.bandBase.CommandMachine.2
            @Override // com.landicorp.robert.comm.api.CommunicationCallBack
            public void onError(int i13, String str) {
                Intent intent = new Intent();
                intent.setAction("com.landicorp.bleBroadcast");
                intent.putExtra("deviceState", "close");
                CommandMachine.this.mContext.sendBroadcast(intent);
                Log.d("CommandMachine", "clear command list");
            }

            @Override // com.landicorp.robert.comm.api.CommunicationCallBack
            public void onHealthDataChange(byte[] bArr) {
                Log.e("CommandMachine", "onHealthDataChange  " + StringUtil.byte2HexStr(bArr));
                Intent intent = new Intent();
                intent.setAction("com.landicorp.healthDataBroadcast");
                intent.putExtra("heathData", bArr);
                CommandMachine.this.mContext.sendBroadcast(intent);
            }

            @Override // com.landicorp.robert.comm.api.CommunicationCallBack
            public void onSendOK() {
            }

            @Override // com.landicorp.robert.comm.api.CommunicationCallBack
            public void onTimeout() {
            }

            @Override // com.landicorp.robert.comm.api.CommunicationCallBack
            public void onProgress(byte[] bArr) {
            }

            @Override // com.landicorp.robert.comm.api.CommunicationCallBack
            public void onReceive(byte[] bArr) {
            }
        }, CommunicationManagerBase.CommunicationMode.MODE_DUPLEX, i11, i12) == 0;
    }
}
