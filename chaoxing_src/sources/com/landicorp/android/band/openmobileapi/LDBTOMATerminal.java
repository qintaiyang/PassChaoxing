package com.landicorp.android.band.openmobileapi;

import android.content.Context;
import android.util.Log;
import com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService;
import com.landicorp.android.band.openmobileapi.service.OpenLogicalChannelResponse;
import com.landicorp.android.band.openmobileapi.service.SmartcardError;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.android.band.services.LDDeviceOperatorServices;
import com.landicorp.android.band.services.LDSyncMessenger;
import com.landicorp.android.band.services.bean.LDExecApduOperator;
import com.landicorp.android.band.services.bean.LDGetDeviceConnectOperator;
import com.landicorp.android.band.services.bean.LDOpenDeviceSyncOperator;
import com.landicorp.android.band.services.bean.LDPowerOffSEOperator;
import com.landicorp.android.band.services.bean.LDPowerOnSEOperator;
import com.landicorp.android.band.services.bean.LDSetBTSpeedOperator;
import com.landicorp.util.ByteUtils;
import java.util.MissingResourceException;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDBTOMATerminal implements ILDTerminalService {
    private static final String LOG_TAG = "LDBTOMATerminal";
    private LDSyncMessenger.BindServiceListener mBindServiceListener = new LDSyncMessenger.BindServiceListener() { // from class: com.landicorp.android.band.openmobileapi.LDBTOMATerminal.1
        @Override // com.landicorp.android.band.services.LDSyncMessenger.BindServiceListener
        public void onBindServiceFailed() {
            if (LDBTOMATerminal.this.mCallBack != null) {
                LDBTOMATerminal.this.mCallBack.terminalConnectFailed();
            }
        }

        @Override // com.landicorp.android.band.services.LDSyncMessenger.BindServiceListener
        public void onBindServiceSuccess() {
            if (LDBTOMATerminal.this.mCallBack != null) {
                LDBTOMATerminal.this.mCallBack.terminalConnectSuccess(LDBTOMATerminal.this);
            }
        }
    };
    private CallBack mCallBack;
    private Context mContext;
    private LDSyncMessenger mLDSyncMessenger;
    byte[] selectResponse;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CallBack {
        void terminalConnectFailed();

        void terminalConnectSuccess(ILDTerminalService iLDTerminalService);
    }

    public static byte[] commandManageChannel_close(int i11) {
        return new byte[]{(byte) (i11 < 4 ? i11 : (i11 - 4) | 64), ISO7816.INS_MANAGE_CHANNEL, Byte.MIN_VALUE, (byte) i11, 0};
    }

    public static byte[] commandManageChannel_open() {
        return new byte[]{0, ISO7816.INS_MANAGE_CHANNEL, 0, 0, 1};
    }

    public static byte[] commandSelect(int i11, byte[] bArr) {
        if (i11 >= 4) {
            i11 = (i11 - 4) | 64;
        }
        byte[] bArr2 = new byte[bArr.length + 5];
        System.arraycopy(new byte[]{(byte) i11, -92, 4, 0, (byte) bArr.length}, 0, bArr2, 0, 5);
        System.arraycopy(bArr, 0, bArr2, 5, bArr.length);
        return bArr2;
    }

    public static byte[] commandSelectDefaultApplet(int i11) {
        if (i11 >= 4) {
            i11 = (i11 - 4) | 64;
        }
        byte[] bArr = new byte[5];
        System.arraycopy(new byte[]{(byte) i11, -92, 4, 0, 0}, 0, bArr, 0, 5);
        return bArr;
    }

    @Override // com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService
    public byte[] initSE() {
        setBTSpeed((byte) 4);
        return powerSE();
    }

    public void internalCloseLogicalChannel(int i11) {
        Log.v(LOG_TAG, "internalCloseLogicalChannel: " + i11);
        if (i11 < 0) {
            return;
        }
        LDExecApduOperator lDExecApduOperator = new LDExecApduOperator();
        lDExecApduOperator.setSendApdu(commandManageChannel_close(i11));
        this.mLDSyncMessenger.syncExecuteOperator(lDExecApduOperator);
        powerOffSE();
    }

    public OpenLogicalChannelResponse internalOpenLogicalChannel() {
        Log.v(LOG_TAG, "internalOpenLogicalChannel: default applet");
        powerSE();
        LDExecApduOperator lDExecApduOperator = new LDExecApduOperator();
        lDExecApduOperator.setSendApdu(commandManageChannel_open());
        this.mLDSyncMessenger.syncExecuteOperator(lDExecApduOperator);
        byte[] recvApdu = lDExecApduOperator.getRecvApdu();
        if (recvApdu != null && recvApdu.length == 3 && recvApdu[1] == -112 && recvApdu[2] == 0) {
            return new OpenLogicalChannelResponse(recvApdu[0], recvApdu);
        }
        throw new MissingResourceException("Failed to open channel", "", "");
    }

    public byte[] internalTransmit(byte[] bArr) {
        LDExecApduOperator lDExecApduOperator = new LDExecApduOperator();
        lDExecApduOperator.setSendApdu(bArr);
        this.mLDSyncMessenger.syncExecuteOperator(lDExecApduOperator);
        return lDExecApduOperator.getRecvApdu();
    }

    @Override // com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService
    public byte[] simIOExchange(int i11, String str, byte[] bArr, SmartcardError smartcardError) {
        return null;
    }

    private void powerOffSE() {
        Log.v(LOG_TAG, "PowerOff SE");
        this.mLDSyncMessenger.syncExecuteOperator(new LDPowerOffSEOperator());
    }

    private byte[] powerSE() {
        Log.v(LOG_TAG, "PowerOn SE");
        LDPowerOnSEOperator lDPowerOnSEOperator = new LDPowerOnSEOperator();
        this.mLDSyncMessenger.syncExecuteOperator(lDPowerOnSEOperator);
        return lDPowerOnSEOperator.getATR();
    }

    @Override // com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService
    public byte[] getAtr() {
        Log.v(LOG_TAG, "getAtr");
        return powerSE();
    }

    @Override // com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService
    public String getSeStateChangedAction() {
        return "org.simalliance.openmobileapi.LDBTOMATerminalEvent";
    }

    public byte[] getSelectResponse() {
        return this.selectResponse;
    }

    public void internalConnect() {
        Log.v(LOG_TAG, "internalConnect");
        this.mLDSyncMessenger.bindService(this.mBindServiceListener);
    }

    public void internalDisconnect() {
        Log.v(LOG_TAG, "internalDisconnect");
        this.mLDSyncMessenger.unbindService();
    }

    public OpenLogicalChannelResponse internalOpenLogicalChannelSelectDefaultApplet() {
        Log.v(LOG_TAG, "internalOpenLogicalChannelSelectDefaultApplet");
        int channel = internalOpenLogicalChannel().getChannel();
        LDExecApduOperator lDExecApduOperator = new LDExecApduOperator();
        lDExecApduOperator.setSendApdu(commandSelectDefaultApplet(channel));
        this.mLDSyncMessenger.syncExecuteOperator(lDExecApduOperator);
        byte[] recvApdu = lDExecApduOperator.getRecvApdu();
        this.selectResponse = recvApdu;
        if (recvApdu.length >= 2 && recvApdu[recvApdu.length - 2] == -112 && recvApdu[recvApdu.length - 1] == 0) {
            return new OpenLogicalChannelResponse(channel, this.selectResponse);
        }
        LDExecApduOperator lDExecApduOperator2 = new LDExecApduOperator();
        lDExecApduOperator2.setSendApdu(commandManageChannel_close(channel));
        this.mLDSyncMessenger.syncExecuteOperator(lDExecApduOperator2);
        throw new NoSuchElementException("Failed to select Default AID");
    }

    @Override // com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService
    public boolean isCardPresent() {
        LDGetDeviceConnectOperator lDGetDeviceConnectOperator = new LDGetDeviceConnectOperator();
        this.mLDSyncMessenger.syncExecuteOperator(lDGetDeviceConnectOperator);
        boolean zIsConnected = lDGetDeviceConnectOperator.isConnected();
        Log.v(LOG_TAG, "isConnected:" + zIsConnected);
        if (zIsConnected) {
            return zIsConnected;
        }
        LDOpenDeviceSyncOperator lDOpenDeviceSyncOperator = new LDOpenDeviceSyncOperator();
        this.mLDSyncMessenger.syncExecuteOperator(lDOpenDeviceSyncOperator);
        return lDOpenDeviceSyncOperator.isSuccessResult();
    }

    public void setBTSpeed(byte b11) {
        LDSetBTSpeedOperator lDSetBTSpeedOperator = new LDSetBTSpeedOperator();
        lDSetBTSpeedOperator.setAutoSpeed(b11, true);
        this.mLDSyncMessenger.syncExecuteOperator(lDSetBTSpeedOperator);
    }

    public LDBTOMATerminal(Context context, CallBack callBack) {
        this.mContext = context;
        this.mCallBack = callBack;
        this.mLDSyncMessenger = new LDSyncMessenger(context, LDDeviceOperatorServices.class);
    }

    @Override // com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService
    public void connect() {
        internalConnect();
    }

    @Override // com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService
    public void disconnect() {
        internalDisconnect();
    }

    @Override // com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService
    public void uninitSE() {
        powerOffSE();
        setBTSpeed((byte) 2);
    }

    @Override // com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService
    public byte[] internalTransmit(byte[] bArr, SmartcardError smartcardError) {
        return internalTransmit(bArr);
    }

    @Override // com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService
    public void internalCloseLogicalChannel(int i11, SmartcardError smartcardError) {
        internalCloseLogicalChannel(i11);
    }

    public OpenLogicalChannelResponse internalOpenLogicalChannel(byte[] bArr) {
        Log.v(LOG_TAG, "internalOpenLogicalChannel: AID = " + ByteUtils.byteArray2HexString(bArr));
        int channel = internalOpenLogicalChannel().getChannel();
        LDExecApduOperator lDExecApduOperator = new LDExecApduOperator();
        lDExecApduOperator.setSendApdu(commandSelect(channel, bArr));
        this.mLDSyncMessenger.syncExecuteOperator(lDExecApduOperator);
        byte[] recvApdu = lDExecApduOperator.getRecvApdu();
        this.selectResponse = recvApdu;
        if (recvApdu.length >= 2 && recvApdu[recvApdu.length - 2] == -112 && recvApdu[recvApdu.length - 1] == 0) {
            return new OpenLogicalChannelResponse(channel, this.selectResponse);
        }
        LDExecApduOperator lDExecApduOperator2 = new LDExecApduOperator();
        lDExecApduOperator2.setSendApdu(commandManageChannel_close(channel));
        this.mLDSyncMessenger.syncExecuteOperator(lDExecApduOperator2);
        throw new NoSuchElementException("Failed to select AID");
    }

    @Override // com.landicorp.android.band.openmobileapi.interfaces.ILDTerminalService
    public OpenLogicalChannelResponse internalOpenLogicalChannel(byte[] bArr, byte b11, SmartcardError smartcardError) throws IllegalArgumentException {
        try {
            if (bArr == null) {
                return internalOpenLogicalChannelSelectDefaultApplet();
            }
            return internalOpenLogicalChannel(bArr);
        } catch (Exception e11) {
            Log.e(LOG_TAG, "Exception at internalOpenLogicalChannel", e11);
            smartcardError.set(e11);
            return null;
        }
    }
}
