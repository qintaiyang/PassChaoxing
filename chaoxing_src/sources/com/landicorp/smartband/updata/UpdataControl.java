package com.landicorp.smartband.updata;

import android.content.Context;
import android.util.Log;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.landicorp.mpos.updata.IUpdataCallback;
import com.landicorp.mpos.updata.TLV;
import com.landicorp.robert.comm.api.CommunicationCallBack;
import com.landicorp.robert.comm.api.CommunicationManagerBase;
import com.landicorp.robert.comm.api.DeviceInfo;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UpdataControl extends com.landicorp.mpos.updata.UpdataControl {
    private static final String LOG_TAG = "UpdataControl_1";
    private static final UpdataControl m_singleton = new UpdataControl();
    private boolean m_isAlreadyLoadData = false;
    private boolean m_isNeedReboot = false;
    private boolean m_isSupportBreakPointTransmission = false;
    private CommunicationCallBack mCommCallback = null;
    private CommunicationManagerBase.CommunicationMode mCommMode = CommunicationManagerBase.CommunicationMode.MODE_DUPLEX;
    protected int m_currentRecvBufPos = 0;
    protected int m_recvDataSize = 0;
    protected byte[] m_recvBuffer = new byte[BmLocated.HALF_RIGHT_BOTTOM];
    protected long m_lastTimeStamp = System.currentTimeMillis();

    public boolean LaunchUpdataFirmware(Context context, String str, DeviceInfo deviceInfo, IUpdataCallback iUpdataCallback, boolean z11, boolean z12, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode) {
        synchronized (this.m_launchLock) {
            try {
                if (this.m_isRunning) {
                    return false;
                }
                this.m_isAlreadyLoadData = false;
                this.m_isNeedReboot = z11;
                this.m_isSupportBreakPointTransmission = z12;
                this.mCommCallback = communicationCallBack;
                this.mCommMode = communicationMode;
                return super.LaunchUpdataFirmware(context, str, deviceInfo, iUpdataCallback);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.mpos.updata.UpdataControl
    public void initUpdataParams() {
        this.m_progress = 0.0f;
        this.m_lastError = 0;
    }

    public void resetRecvBufParams() {
        this.m_currentRecvBufPos = 0;
        this.m_lastTimeStamp = System.currentTimeMillis();
        this.m_recvDataSize = 0;
    }

    /* renamed from: getInstance, reason: collision with other method in class */
    public static UpdataControl m170500getInstance() {
        return m_singleton;
    }

    @Override // com.landicorp.mpos.updata.UpdataControl
    public void CloseDevice() {
        CommunicationManagerBase communicationManagerBase = this.m_manager;
        if (communicationManagerBase == null) {
            Log.e(LOG_TAG, "!!! CloseDevice mananger is null, so do nothing...");
        } else if (this.mCommCallback == null) {
            Log.e(LOG_TAG, "!!! CloseDevice callback is null, so do nothing...");
        } else if (communicationManagerBase.openDevice(this.m_devInfo.getIdentifier(), this.mCommCallback, this.mCommMode) != 0) {
            Log.e(LOG_TAG, "!!! CloseDevice reset openDevice failure...");
        }
    }

    @Override // com.landicorp.mpos.updata.UpdataControl
    public boolean LoadFirmware(String str) {
        if (this.m_isAlreadyLoadData) {
            return true;
        }
        return super.LoadFirmware(str);
    }

    @Override // com.landicorp.mpos.updata.UpdataControl
    public boolean OpenDevice(DeviceInfo deviceInfo) {
        CommunicationManagerBase communicationManagerBase = CommunicationManagerBase.getInstance(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_VENDOR_RAW, this.m_ctx.get());
        this.m_manager = communicationManagerBase;
        if (communicationManagerBase.openDevice(deviceInfo.getIdentifier(), this, CommunicationManagerBase.CommunicationMode.MODE_DUPLEX) == 0) {
            Log.i(LOG_TAG, ">>> openDevice true...");
            return true;
        }
        Log.e(LOG_TAG, "XXX openDevice failure...");
        this.m_lastError = MAKE_ERROR_LIB(-1);
        return false;
    }

    @Override // com.landicorp.mpos.updata.UpdataControl
    public boolean UpdataFirmware() throws NoSuchAlgorithmException {
        Log.i(LOG_TAG, ">>> UpdataFirmware ready.");
        resetRecvBufParams();
        this.m_lastError = 0;
        UpdataCommand updataCommand = new UpdataCommand(this.m_firmwareBuffer);
        Log.i(LOG_TAG, ">>> ready CMD_LaunchUpdata");
        byte[] bArrCMD_LaunchUpdata = updataCommand.CMD_LaunchUpdata(this.m_isNeedReboot, this.m_isSupportBreakPointTransmission);
        if (!writeTo(updataCommand.CMD_CreatePack(bArrCMD_LaunchUpdata, 0, bArrCMD_LaunchUpdata.length))) {
            Log.e(LOG_TAG, "XXX CMD_LaunchUpdata failure.");
            this.m_lastError = MAKE_ERROR_LIB(-2);
            return false;
        }
        byte[] bArrRecvFrom = recvFrom();
        if (bArrRecvFrom == null || bArrRecvFrom.length <= 6) {
            Log.e(LOG_TAG, "XXX CMD_LaunchUpdata recv timeout or error..");
            this.m_lastError = MAKE_ERROR_LIB(-3);
            return false;
        }
        if (!updataCommand.RES_ParseResult(bArrRecvFrom, 0, bArrRecvFrom.length)) {
            Log.e(LOG_TAG, "XXX CMD_LaunchUpdata parse result error.");
            this.m_lastError = MAKE_ERROR_LIB(-4);
            return false;
        }
        if (!updataCommand.RES_IsSuccess()) {
            Log.e(LOG_TAG, "XXX CMD_LaunchUpdata response error.");
            this.m_lastError = MAKE_ERROR_RES(updataCommand.RES_ErrorCode());
            return false;
        }
        TLV tlvRES_GetTLV = updataCommand.RES_GetTLV((short) -8378);
        if (tlvRES_GetTLV == null) {
            this.m_lastError = MAKE_ERROR_LIB(-5);
            return false;
        }
        if (tlvRES_GetTLV.len != 4) {
            this.m_lastError = MAKE_ERROR_LIB(-6);
            return false;
        }
        TLV tlvRES_GetTLV2 = updataCommand.RES_GetTLV((short) -8382);
        if (tlvRES_GetTLV2 == null) {
            this.m_lastError = MAKE_ERROR_LIB(-5);
            return false;
        }
        if (tlvRES_GetTLV2.len != 4) {
            this.m_lastError = MAKE_ERROR_LIB(-6);
            return false;
        }
        byte[] bArr = tlvRES_GetTLV2.value;
        short sMAKEWORD = TLV.MAKEWORD(bArr[3], bArr[2]);
        byte[] bArr2 = tlvRES_GetTLV2.value;
        short sMAKELONG = (short) TLV.MAKELONG(sMAKEWORD, TLV.MAKEWORD(bArr2[1], bArr2[0]));
        if (sMAKELONG <= 0) {
            this.m_lastError = MAKE_ERROR_LIB(-8);
            return false;
        }
        short s11 = 8192;
        if (8192 > sMAKELONG) {
            if (4096 <= sMAKELONG) {
                sMAKELONG = 4096;
            }
            s11 = sMAKELONG;
        }
        byte[] bArr3 = tlvRES_GetTLV.value;
        short sMAKEWORD2 = TLV.MAKEWORD(bArr3[3], bArr3[2]);
        byte[] bArr4 = tlvRES_GetTLV.value;
        short sMAKELONG2 = (short) TLV.MAKELONG(sMAKEWORD2, TLV.MAKEWORD(bArr4[1], bArr4[0]));
        int i11 = sMAKELONG2 * s11;
        float length = s11 / (r12.length - i11);
        int length2 = (((this.m_firmwareBuffer.length - i11) + s11) - 1) / s11;
        Log.i(LOG_TAG, ">>> CMD_LaunchUpdata handle result FramePOS = " + ((int) sMAKELONG2) + "| firmwarePos = " + i11);
        updataCommand.CMD_Reset(i11, sMAKELONG2);
        for (int i12 = 0; i12 < length2; i12++) {
            Log.i(LOG_TAG, ">>> CMD_TransferData ready No." + i12);
            byte[] bArrCMD_TransferData = updataCommand.CMD_TransferData(s11);
            if (!writeTo(updataCommand.CMD_CreatePack(bArrCMD_TransferData, 0, bArrCMD_TransferData.length))) {
                Log.e(LOG_TAG, "XXX CMD_TransferData writeot error.");
                this.m_lastError = MAKE_ERROR_LIB(-2);
                return false;
            }
            byte[] bArrRecvFrom2 = recvFrom();
            if (bArrRecvFrom2 == null || bArrRecvFrom2.length <= 6) {
                Log.e(LOG_TAG, "XXX CMD_TransferData recv timeout." + i12);
                this.m_lastError = MAKE_ERROR_LIB(-3);
                return false;
            }
            if (!updataCommand.RES_ParseResult(bArrRecvFrom2, 0, bArrRecvFrom2.length)) {
                Log.e(LOG_TAG, "XXX CMD_TransferData parse result error.");
                this.m_lastError = MAKE_ERROR_LIB(-4);
                return false;
            }
            if (!updataCommand.RES_IsSuccess()) {
                Log.e(LOG_TAG, "XXX CMD_TransferData response failure.");
                this.m_lastError = MAKE_ERROR_RES(updataCommand.RES_ErrorCode());
                return false;
            }
            Log.i(LOG_TAG, ">>> CMD_TransferData one package success.");
            this.m_progress += length;
            if (this.m_progress > 1.0f) {
                this.m_progress = 1.0f;
            }
            callProgress();
        }
        Log.i(LOG_TAG, ">>> CMD_CompleteUpdate ready.");
        byte[] bArrCMD_CompleteUpdate = updataCommand.CMD_CompleteUpdate();
        if (!writeTo(updataCommand.CMD_CreatePack(bArrCMD_CompleteUpdate, 0, bArrCMD_CompleteUpdate.length))) {
            Log.e(LOG_TAG, "XXX CMD_CompleteUpdate response failure.");
            this.m_lastError = MAKE_ERROR_LIB(-2);
            return false;
        }
        byte[] bArrRecvFrom3 = recvFrom();
        if (bArrRecvFrom3 == null || bArrRecvFrom3.length <= 6) {
            Log.e(LOG_TAG, "XXX CMD_CompleteUpdate recv timeout or error.");
            this.m_lastError = MAKE_ERROR_LIB(-3);
            return false;
        }
        if (!updataCommand.RES_ParseResult(bArrRecvFrom3, 0, bArrRecvFrom3.length)) {
            Log.e(LOG_TAG, "XXX CMD_CompleteUpdate parse result error.");
            this.m_lastError = MAKE_ERROR_LIB(-4);
            return false;
        }
        if (!updataCommand.RES_IsSuccess()) {
            Log.e(LOG_TAG, "XXX CMD_CompleteUpdate response failure.");
            this.m_lastError = MAKE_ERROR_RES(updataCommand.RES_ErrorCode());
            return false;
        }
        this.m_progress = 1.0f;
        callProgress();
        Log.i(LOG_TAG, ">>> UpdataFirmware complete.");
        return true;
    }

    @Override // com.landicorp.mpos.updata.UpdataControl, com.landicorp.robert.comm.api.CommunicationCallBack
    public void onReceive(byte[] bArr) {
        Log.i(LOG_TAG, "onReceive = " + bArr.length);
        if (!checkIsContinuousPack()) {
            Log.w(LOG_TAG, "onReceive resetRecvBufParams...");
            resetRecvBufParams();
        }
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = this.m_currentRecvBufPos;
            if (i12 == 0) {
                byte b11 = bArr[i11];
                if (b11 == 76) {
                    this.m_recvBuffer[i12] = b11;
                    this.m_currentRecvBufPos = i12 + 1;
                }
            } else if (i12 == 1) {
                byte b12 = bArr[i11];
                if (b12 == 66) {
                    this.m_recvBuffer[i12] = b12;
                    this.m_currentRecvBufPos = i12 + 1;
                } else {
                    resetRecvBufParams();
                }
            } else if (i12 == 2) {
                this.m_recvBuffer[i12] = bArr[i11];
                this.m_currentRecvBufPos = i12 + 1;
            } else if (i12 == 3) {
                byte[] bArr2 = this.m_recvBuffer;
                bArr2[i12] = bArr[i11];
                short sByte2len = UpdataCommand.byte2len(bArr2, 2, 2);
                this.m_recvDataSize = sByte2len;
                if (sByte2len < 8192) {
                    this.m_currentRecvBufPos++;
                } else {
                    resetRecvBufParams();
                    Log.e(LOG_TAG, "onReceive resetRecvBufParams...");
                }
            } else {
                this.m_recvBuffer[i12] = bArr[i11];
                int i13 = i12 + 1;
                this.m_currentRecvBufPos = i13;
                if (i13 >= this.m_recvDataSize + 6) {
                    Log.e(LOG_TAG, "increase data..." + bArr.length);
                    int i14 = this.m_currentRecvBufPos;
                    byte[] bArr3 = new byte[i14];
                    System.arraycopy(this.m_recvBuffer, 0, bArr3, 0, i14);
                    this.m_recvDataQueue.increase(bArr3);
                    resetRecvBufParams();
                }
            }
        }
    }

    public boolean checkIsContinuousPack() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.m_lastTimeStamp;
        this.m_lastTimeStamp = System.currentTimeMillis();
        if (jCurrentTimeMillis > 1000) {
            Log.w(LOG_TAG, "time out:" + jCurrentTimeMillis);
            return false;
        }
        return true;
    }

    public boolean LaunchUpdataFirmware(Context context, byte[] bArr, int i11, int i12, DeviceInfo deviceInfo, IUpdataCallback iUpdataCallback, boolean z11, boolean z12, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode) {
        synchronized (this.m_launchLock) {
            try {
                if (this.m_isRunning) {
                    return false;
                }
                this.m_isNeedReboot = z11;
                this.m_isSupportBreakPointTransmission = z12;
                this.mCommCallback = communicationCallBack;
                this.mCommMode = communicationMode;
                byte[] bArr2 = new byte[i12];
                this.m_firmwareBuffer = bArr2;
                System.arraycopy(bArr, i11, bArr2, 0, bArr2.length);
                this.m_isAlreadyLoadData = true;
                return super.LaunchUpdataFirmware(context, null, deviceInfo, iUpdataCallback);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
