package com.landicorp.mpos.updata;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import com.landicorp.robert.comm.api.CommunicationCallBack;
import com.landicorp.robert.comm.api.CommunicationManagerBase;
import com.landicorp.robert.comm.api.DeviceInfo;
import com.landicorp.robert.comm.link.SyncQueue;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UpdataControl implements CommunicationCallBack {
    protected static final int BUFFER_SIZE_MAX = 8192;
    public static final int ERROR_UPDATA_FILE_LOAD_FAILURE = -7;
    public static final int ERROR_UPDATA_FRAME_SIZE_INVALID = -8;
    public static final int ERROR_UPDATA_NONE = 0;
    public static final int ERROR_UPDATA_OPEN_FAILURE = -1;
    public static final int ERROR_UPDATA_READ_FAILURE = -3;
    public static final int ERROR_UPDATA_RES_FORMAT_WRONG = -4;
    public static final int ERROR_UPDATA_RES_TLV_CONTENT_ERROR = -6;
    public static final int ERROR_UPDATA_RES_TLV_MISS = -5;
    public static final int ERROR_UPDATA_UNKNOWN = -100;
    public static final int ERROR_UPDATA_WRITE_FAILURE = -2;
    protected static final int FRAME_SIZE_MAX = 4096;
    private static final String LOG_TAG = "UpdataControl_0";
    private static final UpdataControl m_singleton = new UpdataControl();
    protected WeakReference<IUpdataCallback> m_callback;
    protected DeviceInfo m_devInfo;
    protected String m_filePath;
    protected byte[] m_firmwareBuffer;
    protected volatile int m_lastError;
    protected volatile float m_progress;
    protected SyncQueue<byte[]> m_recvDataQueue = new SyncQueue<>();
    protected Object m_waitCondition = new Object();
    protected Object m_launchLock = new Object();
    protected boolean m_waitFlag = false;
    protected CommunicationManagerBase m_manager = null;
    protected WeakReference<Context> m_ctx = null;
    protected boolean m_isRunning = false;
    protected Thread m_downloadThread = null;

    public boolean UpdataFirmware() {
        this.m_lastError = 0;
        UpdataCommand updataCommand = new UpdataCommand(this.m_firmwareBuffer);
        updataCommand.CMD_Reset();
        if (!writeTo(updataCommand.CMD_LaunchUpdata())) {
            this.m_lastError = MAKE_ERROR_LIB(-2);
            return false;
        }
        byte[] bArrRecvFrom = recvFrom();
        if (bArrRecvFrom == null || bArrRecvFrom.length <= 2) {
            this.m_lastError = MAKE_ERROR_LIB(-3);
            return false;
        }
        if (!updataCommand.RES_Parse(bArrRecvFrom, 0, bArrRecvFrom.length)) {
            this.m_lastError = MAKE_ERROR_LIB(-4);
            return false;
        }
        if (!updataCommand.RES_IsSuccess()) {
            this.m_lastError = MAKE_ERROR_RES(updataCommand.RES_ErrorCode());
            return false;
        }
        TLV tlvRES_GetTLV = updataCommand.RES_GetTLV((short) -8382);
        if (tlvRES_GetTLV == null) {
            this.m_lastError = MAKE_ERROR_LIB(-5);
            return false;
        }
        if (tlvRES_GetTLV.len != 4) {
            this.m_lastError = MAKE_ERROR_LIB(-6);
            return false;
        }
        byte[] bArr = tlvRES_GetTLV.value;
        short sMAKEWORD = TLV.MAKEWORD(bArr[3], bArr[2]);
        byte[] bArr2 = tlvRES_GetTLV.value;
        short sMAKELONG = (short) TLV.MAKELONG(sMAKEWORD, TLV.MAKEWORD(bArr2[1], bArr2[0]));
        if (sMAKELONG <= 0) {
            this.m_lastError = MAKE_ERROR_LIB(-8);
            return false;
        }
        short s11 = 4096;
        if (4096 > sMAKELONG) {
            if (4096 <= sMAKELONG) {
                sMAKELONG = 4096;
            }
            s11 = sMAKELONG;
        }
        float length = s11 / r8.length;
        int length2 = ((this.m_firmwareBuffer.length + s11) - 1) / s11;
        for (int i11 = 0; i11 < length2; i11++) {
            if (!writeTo(updataCommand.CMD_TransferData(s11))) {
                this.m_lastError = MAKE_ERROR_LIB(-2);
                return false;
            }
            byte[] bArrRecvFrom2 = recvFrom();
            if (bArrRecvFrom2 == null || bArrRecvFrom2.length <= 0) {
                this.m_lastError = MAKE_ERROR_LIB(-3);
                return false;
            }
            if (!updataCommand.RES_Parse(bArrRecvFrom2, 0, bArrRecvFrom2.length)) {
                this.m_lastError = MAKE_ERROR_LIB(-4);
                return false;
            }
            if (!updataCommand.RES_IsSuccess()) {
                this.m_lastError = MAKE_ERROR_RES(updataCommand.RES_ErrorCode());
                return false;
            }
            this.m_progress += length;
            if (this.m_progress > 1.0f) {
                this.m_progress = 1.0f;
            }
            callProgress();
        }
        this.m_progress = 1.0f;
        callProgress();
        return true;
    }

    public void initUpdataParams() {
        this.m_firmwareBuffer = null;
        this.m_progress = 0.0f;
        this.m_lastError = 0;
    }

    public byte[] recvFrom(int i11) {
        return this.m_recvDataQueue.decrease(i11);
    }

    public static String LibVersion() {
        return "1.0.9.0417";
    }

    public static UpdataControl getInstance() {
        return m_singleton;
    }

    public void CloseDevice() {
        CommunicationManagerBase communicationManagerBase = this.m_manager;
        if (communicationManagerBase != null) {
            communicationManagerBase.closeDevice();
        }
    }

    public boolean LaunchUpdataFirmware(Context context, String str, DeviceInfo deviceInfo, IUpdataCallback iUpdataCallback) {
        synchronized (this.m_launchLock) {
            try {
                if (this.m_isRunning) {
                    return false;
                }
                initUpdataParams();
                this.m_isRunning = true;
                this.m_devInfo = deviceInfo;
                this.m_callback = new WeakReference<>(iUpdataCallback);
                this.m_ctx = new WeakReference<>(context);
                if (str != null) {
                    this.m_filePath = new String(str);
                }
                Thread thread = new Thread(new Runnable() { // from class: com.landicorp.mpos.updata.UpdataControl.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        UpdataControl.this.launchDownloadProgress();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                this.m_downloadThread = thread;
                thread.start();
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean LoadFirmware(String str) throws IOException {
        File file = new File(str);
        if (file.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[(int) file.length()];
                this.m_firmwareBuffer = bArr;
                fileInputStream.read(bArr);
                fileInputStream.close();
                return true;
            } catch (FileNotFoundException e11) {
                e11.printStackTrace();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
        this.m_lastError = MAKE_ERROR_LIB(-7);
        return false;
    }

    public int MAKE_ERROR_LIB(int i11) {
        return i11 | SupportMenu.CATEGORY_MASK;
    }

    public void callComplete() {
        IUpdataCallback iUpdataCallback = this.m_callback.get();
        if (iUpdataCallback != null) {
            iUpdataCallback.updataComplete();
        }
    }

    public void callError() {
        IUpdataCallback iUpdataCallback = this.m_callback.get();
        if (iUpdataCallback != null) {
            iUpdataCallback.updataError(this.m_lastError);
        }
    }

    public void callProgress() {
        IUpdataCallback iUpdataCallback = this.m_callback.get();
        if (iUpdataCallback != null) {
            iUpdataCallback.updateProgress(this.m_progress);
        }
    }

    public int getWaitTimeoutMax() {
        this.m_devInfo.getDevChannel();
        CommunicationManagerBase.DeviceCommunicationChannel deviceCommunicationChannel = CommunicationManagerBase.DeviceCommunicationChannel.AUDIOJACK;
        return 20000;
    }

    public void launchDownloadProgress() {
        this.m_lastError = -100;
        try {
            if (LoadFirmware(this.m_filePath) && OpenDevice(this.m_devInfo)) {
                if (UpdataFirmware()) {
                    CloseDevice();
                    this.m_isRunning = false;
                    callComplete();
                    return;
                }
                CloseDevice();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.m_isRunning = false;
        callError();
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onError(int i11, String str) {
        Log.e(LOG_TAG, "onError :" + i11 + " | " + str);
        if (i11 == 20 || i11 == 21) {
            Intent intent = new Intent();
            intent.setAction("com.landicorp.bleBroadcast");
            intent.putExtra("deviceState", "close");
            this.m_ctx.get().sendBroadcast(intent);
            Log.e(LOG_TAG, "sendBroadcast");
        }
        synchronized (this.m_waitCondition) {
            this.m_waitFlag = false;
            this.m_waitCondition.notify();
        }
        try {
            Thread thread = this.m_downloadThread;
            if (thread != null) {
                thread.interrupt();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onReceive(byte[] bArr) {
        this.m_recvDataQueue.increase(bArr);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onSendOK() {
        synchronized (this.m_waitCondition) {
            Log.i(LOG_TAG, "UpdataControl onSendOK...");
            this.m_waitFlag = true;
            this.m_waitCondition.notify();
        }
    }

    public byte[] recvFrom() {
        return recvFrom(getWaitTimeoutMax());
    }

    public boolean writeTo(byte[] bArr) {
        this.m_recvDataQueue.clear();
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b11 : bArr) {
            arrayList.add(Byte.valueOf(b11));
        }
        synchronized (this.m_waitCondition) {
            if (this.m_manager.exchangeData(arrayList, 0L) != 0) {
                return false;
            }
            try {
                this.m_waitFlag = false;
                this.m_waitCondition.wait(getWaitTimeoutMax());
                Log.i(LOG_TAG, "write to wait timeout.");
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            if (this.m_waitFlag) {
                return true;
            }
            Log.e(LOG_TAG, "UpdataControl writeTo failure...");
            return false;
        }
    }

    public UpdataControl() {
        Log.i(LOG_TAG, "This is UpdataControl Constructor");
        initUpdataParams();
    }

    public int MAKE_ERROR_RES(int i11) {
        return i11 & 65535;
    }

    public boolean OpenDevice(DeviceInfo deviceInfo) {
        CommunicationManagerBase communicationManagerBase = CommunicationManagerBase.getInstance(deviceInfo.getDevChannel(), this.m_ctx.get());
        this.m_manager = communicationManagerBase;
        if (communicationManagerBase.openDevice(deviceInfo.getIdentifier(), this, CommunicationManagerBase.CommunicationMode.MODE_DUPLEX) == 0) {
            Log.i(LOG_TAG, ">>> openDevice true...");
            return true;
        }
        Log.e(LOG_TAG, "XXX openDevice failure...");
        this.m_lastError = MAKE_ERROR_LIB(-1);
        return false;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onTimeout() {
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onHealthDataChange(byte[] bArr) {
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onProgress(byte[] bArr) {
    }
}
