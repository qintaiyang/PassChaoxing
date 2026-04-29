package com.landicorp.android.band.services;

import android.annotation.SuppressLint;
import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.mobile.note.p238ui.CreateNoteFragment;
import com.landicorp.android.band.LDBLEStateReceiver;
import com.landicorp.android.band.LDBandDataReceiver;
import com.landicorp.android.band.bean.LDAlarmClockRecord;
import com.landicorp.android.band.bean.LDCardScriptFile;
import com.landicorp.android.band.bean.LDDeviceInfo;
import com.landicorp.android.band.bean.LDDisplayOptionSwitch;
import com.landicorp.android.band.bean.LDHeartRateRecord;
import com.landicorp.android.band.bean.LDLongSitReminder;
import com.landicorp.android.band.bean.LDPersonalInfo;
import com.landicorp.android.band.bean.LDReminderSwitch;
import com.landicorp.android.band.bean.LDRunningRecord;
import com.landicorp.android.band.bean.LDSimpleSportData;
import com.landicorp.android.band.bean.LDSleepDayEnum;
import com.landicorp.android.band.bean.LDSleepRecord;
import com.landicorp.android.band.bean.LDSportDayEnum;
import com.landicorp.android.band.bean.LDSportRecord;
import com.landicorp.android.band.bean.LDStepSize;
import com.landicorp.android.band.interfaces.BandBtStateListener;
import com.landicorp.android.band.interfaces.LDUpdateFirmwareListener;
import com.landicorp.android.band.openmobileapi.service.SmartcardService;
import com.landicorp.android.band.services.LDBlueToothStateReceiver;
import com.landicorp.android.band.services.LDNotificationMessageReceiver;
import com.landicorp.android.band.services.LDSMSReceiver;
import com.landicorp.android.band.services.PhoneStateReceiver;
import com.landicorp.android.band.services.bean.LDDeviceBLEResultState;
import com.landicorp.android.band.services.bean.LDDeviceOperatorContentKey;
import com.landicorp.android.band.services.bean.LDDeviceOperatorMessage;
import com.landicorp.android.band.services.bean.NotificationMessage;
import com.landicorp.lklB3.HeathDataChangeListener;
import com.landicorp.lklB3.HeathDataType;
import com.landicorp.lklB3.ICCardSlot;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDDeviceOperatorServices extends Service {
    private static final String ACTION_NOTIFICATION_LISTENER_SETTINGS = "android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS";
    private static final String ENABLED_NOTIFICATION_LISTENERS = "enabled_notification_listeners";
    private static final String TAG = "LDDeviceOperatorService";
    public static boolean isAutoEnable = true;
    private LDBlueToothStateReceiver blueToothStateReceiver;
    private String mBluetoothAddress;
    private LDBLEStateReceiver.LDBLEStateListener mLDBLEStateListener;
    private LDBLEStateReceiver mLDBLEStateReceiver;
    private LDDeviceBLEResultState mLDDevcieBLEResultSatate;
    private LDDeviceOperatorHandler mLDDeviceOperatorHandler;
    private Messenger mLDDeviceOperatorMessenger;
    private LDNotificationMessageReceiver mLDNotificationCenterReceiver;
    private LDNotificationMessageReceiver.LDNotificationMessageListener mLDNotificationMessageListener;
    private LDReconnectConfig mLDReconnectConfig;
    private Intent mLDSmartCarServiceIntent;
    private LDBandControllerRemote mLKLBandControllerRemote;
    LDPhoneReminder reminder;
    private boolean reConnectFlag = true;
    private boolean isBleStateOn = false;
    private long lastMsgTime = 0;
    private boolean isDownloading = false;
    private boolean btEventCBflag = true;
    private boolean isConnecting = false;
    private boolean isApduExecing = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class LDDeviceOperatorHandler extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        WeakReference<LDDeviceOperatorServices> reference;

        public LDDeviceOperatorHandler(WeakReference<LDDeviceOperatorServices> weakReference) {
            this.reference = weakReference;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Log.e(LDDeviceOperatorServices.TAG, "handleMessage = " + message.what);
            int i11 = message.what;
            if (i11 == 1) {
                this.reference.get().doConnectDevice(message);
            } else if (i11 == 2) {
                this.reference.get().doDisconnectDevice(message);
            } else if (i11 == 3) {
                this.reference.get().doGetBattery(message);
            } else if (i11 == 4) {
                this.reference.get().doGetDeviceInfo(message);
            } else if (i11 == 72) {
                this.reference.get().doGetSimpleSportData(message);
            } else if (i11 == 73) {
                this.reference.get().startRealtimeHeartrate(message);
            } else if (i11 == 120) {
                this.reference.get().doClearRunningRecords(message);
            } else if (i11 != 121) {
                switch (i11) {
                    case 6:
                        this.reference.get().doFindDevice(message);
                        break;
                    case 7:
                        this.reference.get().doSetSysTime(message);
                        break;
                    case 8:
                        this.reference.get().doBindDevice(message);
                        break;
                    case 9:
                        this.reference.get().doSetSportGoals(message);
                        break;
                    case 10:
                        this.reference.get().doGetSportGoals(message);
                        break;
                    case 11:
                        this.reference.get().doSetSittingRemind(message);
                        break;
                    case 12:
                        this.reference.get().doGetSittingRemind(message);
                        break;
                    case 13:
                        this.reference.get().deGetSportTags(message);
                        break;
                    default:
                        switch (i11) {
                            case 15:
                                this.reference.get().doGetStepSize(message);
                                break;
                            case 16:
                                this.reference.get().doGetHistorySportRecord(message);
                                break;
                            case 17:
                                this.reference.get().doClearSportRecord(message);
                                break;
                            case 18:
                                this.reference.get().deGetSleepTags(message);
                                break;
                            default:
                                switch (i11) {
                                    case 20:
                                        this.reference.get().doGetHistorySleepRecord(message);
                                        break;
                                    case 21:
                                        this.reference.get().doClearSleepRecord(message);
                                        break;
                                    case 22:
                                        this.reference.get().doSetRemind(message);
                                        break;
                                    case 23:
                                        this.reference.get().doGetRemind(message);
                                        break;
                                    case 24:
                                        this.reference.get().doSetBalanceRemind(message);
                                        break;
                                    case 25:
                                        this.reference.get().doGetBalanceRemind(message);
                                        break;
                                    case 26:
                                        this.reference.get().doSetAlarmClock(message);
                                        break;
                                    case 27:
                                        this.reference.get().doGetAlarmClock(message);
                                        break;
                                    case 28:
                                        this.reference.get().doSetPersonalInfo(message);
                                        break;
                                    case 29:
                                        this.reference.get().doGetPersonalInfo(message);
                                        break;
                                    case 30:
                                        this.reference.get().doSetCallRemind(message);
                                        break;
                                    case 31:
                                        this.reference.get().doSetSMSRemind(message);
                                        break;
                                    case 32:
                                        this.reference.get().doGetLocalConsumeRecord(message);
                                        break;
                                    case 33:
                                        this.reference.get().doDeleteLocalConsumeRecord(message);
                                        break;
                                    case 34:
                                        this.reference.get().doWriteBootLogoFile(message);
                                        break;
                                    case 35:
                                        this.reference.get().doWriteCardScriptFile(message);
                                        break;
                                    case 36:
                                        this.reference.get().doWriteBootLogoData(message);
                                        break;
                                    case 37:
                                        this.reference.get().doWriteCardScriptData(message);
                                        break;
                                    case 38:
                                        this.reference.get().doReadCardScriptFile(message);
                                        break;
                                    case 39:
                                        this.reference.get().doFlushBalance(message);
                                        break;
                                    case 40:
                                        this.reference.get().doFlushAssignAIDBalance(message);
                                        break;
                                    case 41:
                                        this.reference.get().doExecApdu(message);
                                        break;
                                    case 42:
                                        this.reference.get().doPowerOnSE(message);
                                        break;
                                    case 43:
                                        this.reference.get().doPowerOffSE(message);
                                        break;
                                    case 70:
                                        this.reference.get().doCancelCommand(message);
                                        break;
                                    case 128:
                                        this.reference.get().doRestoreFactory(message);
                                        break;
                                    case 539:
                                        this.reference.get().doGetAllAlarmClocks(message);
                                        break;
                                    case CreateNoteFragment.f63272i2 /* 888 */:
                                        this.reference.get().setBtEventCBFlag(message);
                                        break;
                                    case 999:
                                        this.reference.get().setReconnectFlag(message);
                                        break;
                                    default:
                                        switch (i11) {
                                            case 59:
                                                this.reference.get().doUpdateFirmware(message);
                                                break;
                                            case 60:
                                                this.reference.get().doIsConnect(message);
                                                break;
                                            case 61:
                                                this.reference.get().doConnectDeviceSync(message);
                                                break;
                                            case 62:
                                                this.reference.get().doSetBTSpeed(message);
                                                break;
                                            case 63:
                                                this.reference.get().doWrite7816(message);
                                                break;
                                            case 64:
                                                this.reference.get().doRead7816(message);
                                                break;
                                            case 65:
                                                this.reference.get().doSetMerchantName(message);
                                                break;
                                            case 66:
                                                this.reference.get().doSetBatchNO(message);
                                                break;
                                            case 67:
                                                this.reference.get().doGetBatchNO(message);
                                                break;
                                            case 68:
                                                this.reference.get().doGetHeartRate(message);
                                                break;
                                            default:
                                                switch (i11) {
                                                    case 80:
                                                        this.reference.get().stopRealtimeHeartrate(message);
                                                        break;
                                                    case 81:
                                                        this.reference.get().getHeartRateRecord(message);
                                                        break;
                                                    case 82:
                                                        this.reference.get().clearHeartRateRecord(message);
                                                        break;
                                                    case 83:
                                                        this.reference.get().getNoonBreak(message);
                                                        break;
                                                    case 84:
                                                        this.reference.get().setNoonBreak(message);
                                                        break;
                                                    case 85:
                                                        this.reference.get().getHandCtrl(message);
                                                        break;
                                                    case 86:
                                                        this.reference.get().setHandCtrl(message);
                                                        break;
                                                    case 87:
                                                        this.reference.get().setSysDormantTime(message);
                                                        break;
                                                    case 88:
                                                        this.reference.get().getDisplayFlag(message);
                                                        break;
                                                    case 89:
                                                        this.reference.get().setDisplayFlag(message);
                                                        break;
                                                    case 90:
                                                        this.reference.get().setHandCtrlLightTime(message);
                                                        break;
                                                    case 91:
                                                        this.reference.get().getHandCtrlLightTime(message);
                                                        break;
                                                    case 92:
                                                        this.reference.get().setTouchbackLightTime(message);
                                                        break;
                                                    case 93:
                                                        this.reference.get().getTouchbackLightTime(message);
                                                        break;
                                                    default:
                                                        switch (i11) {
                                                            case 112:
                                                                this.reference.get().doReconnect(message);
                                                                break;
                                                            case 113:
                                                                this.reference.get().doInnerCallRemind(message);
                                                                break;
                                                            case 114:
                                                                this.reference.get().doInnerSMSRemind(message);
                                                                break;
                                                            case 115:
                                                                this.reference.get().doInnerSocialRemind(message);
                                                                break;
                                                            case 116:
                                                                this.reference.get().doSetHeartRateWarningValue(message);
                                                                break;
                                                            case 117:
                                                                this.reference.get().doGetHeartRateWarningValue(message);
                                                                break;
                                                            default:
                                                                switch (i11) {
                                                                    case 144:
                                                                        this.reference.get().doGetAppdata(message);
                                                                        break;
                                                                    case 145:
                                                                        this.reference.get().doSetAppData(message);
                                                                        break;
                                                                    case 146:
                                                                        this.reference.get().dosetHeathDataChangeListener(message);
                                                                        break;
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
            } else {
                this.reference.get().doGetRunningRecords(message);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class MyBlueToothStateChanagedListener implements LDBlueToothStateReceiver.OnBlueToothStateChangeListener {
        private MyBlueToothStateChanagedListener() {
        }

        public /* synthetic */ MyBlueToothStateChanagedListener(LDDeviceOperatorServices lDDeviceOperatorServices, MyBlueToothStateChanagedListener myBlueToothStateChanagedListener) {
            this();
        }

        @Override // com.landicorp.android.band.services.LDBlueToothStateReceiver.OnBlueToothStateChangeListener
        public void onStateOff() {
            LDDeviceOperatorServices.this.isBleStateOn = false;
        }

        @Override // com.landicorp.android.band.services.LDBlueToothStateReceiver.OnBlueToothStateChangeListener
        public void onStateOn() {
            LDDeviceOperatorServices.this.isBleStateOn = true;
        }

        @Override // com.landicorp.android.band.services.LDBlueToothStateReceiver.OnBlueToothStateChangeListener
        public void onTurnOff() {
            LDDeviceOperatorServices.this.isBleStateOn = false;
        }

        @Override // com.landicorp.android.band.services.LDBlueToothStateReceiver.OnBlueToothStateChangeListener
        public void onTurnOn() {
            LDDeviceOperatorServices.this.isBleStateOn = true;
            if (LDDeviceOperatorServices.this.mLDDevcieBLEResultSatate == LDDeviceBLEResultState.BLE_RESULT_STATE_CONNECT_FAILED || LDDeviceOperatorServices.this.mLDDevcieBLEResultSatate == LDDeviceBLEResultState.BLE_RESULT_STATE_DISCONNECT || LDDeviceOperatorServices.this.mLDDevcieBLEResultSatate == LDDeviceBLEResultState.BLE_RESULT_STATE_CONNECT_TIME_OUT || LDDeviceOperatorServices.this.mLDDevcieBLEResultSatate == LDDeviceBLEResultState.BLE_RESULT_STATE_RECONNECT_DISCONNECT || LDDeviceOperatorServices.this.mLDDevcieBLEResultSatate == LDDeviceBLEResultState.BLE_RESULT_STATE_RECONNECT_CONNECT_FAILED || LDDeviceOperatorServices.this.mLDDevcieBLEResultSatate == LDDeviceBLEResultState.BLE_RESULT_STATE_RECONNECT_CONNECT_TIME_OUT) {
                LDDeviceOperatorServices.this.requestReconnect(500);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doUpdateFirmware(Message message) throws RemoteException {
        try {
            this.isDownloading = true;
            Bundle data = message.getData();
            String string = data.getString(LDDeviceOperatorContentKey.KEY_UPDATE_FIRMWARE_PARAM_FILE_PATH);
            this.mLKLBandControllerRemote.updateFirmware(data.getString(LDDeviceOperatorContentKey.KEY_UPDATE_FIRMWARE_PARAM_ADDRESS), string, new LDUpdateFirmwareListener() { // from class: com.landicorp.android.band.services.LDDeviceOperatorServices.9
                @Override // com.landicorp.android.band.interfaces.LDUpdateFirmwareListener
                public void updateComplete() {
                    LDDeviceOperatorServices.this.isDownloading = false;
                    LDDeviceOperatorServices.this.sendBroadcast(new Intent(LDDeviceOperatorMessage.BROAD_CAST_REMOTE_DEVICE_UPDATE_FIRMWARE_SUCCESS));
                }

                @Override // com.landicorp.android.band.interfaces.LDUpdateFirmwareListener
                public void updateError(int i11) {
                    LDDeviceOperatorServices.this.isDownloading = false;
                    Intent intent = new Intent(LDDeviceOperatorMessage.BROAD_CAST_REMOTE_DEVICE_UPDATE_FIRMWARE_FAILED);
                    intent.putExtra(LDDeviceOperatorMessage.UPDATE_FIRMWARE_ERROR_RESULT_KEY, i11);
                    LDDeviceOperatorServices.this.sendBroadcast(intent);
                }

                @Override // com.landicorp.android.band.interfaces.LDUpdateFirmwareListener
                public void updateProgress(int i11) {
                    LDDeviceOperatorServices.this.isDownloading = true;
                    Intent intent = new Intent(LDDeviceOperatorMessage.BROAD_CAST_REMOTE_DEVICE_UPDATE_FIRMWARE_PROGRESS);
                    intent.putExtra(LDDeviceOperatorMessage.UPDATE_FIRMWARE_PROGRESS_KEY, i11);
                    LDDeviceOperatorServices.this.sendBroadcast(intent);
                }
            });
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_UPDATE_FIRMWARE;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    private void replyEmptyMsg(Message message, int i11) throws RemoteException {
        replyMsg(message, i11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestReconnect(int i11) {
        Message messageObtain = Message.obtain((Handler) null, 112);
        Bundle bundle = new Bundle();
        bundle.putString(LDDeviceOperatorContentKey.KEY_OPEN_ADDRESS, this.mBluetoothAddress);
        messageObtain.setData(bundle);
        if (this.mBluetoothAddress != null) {
            Log.e(TAG, "requestReconnect time delay" + i11);
            this.mLDDeviceOperatorHandler.removeMessages(112);
            this.mLDDeviceOperatorHandler.sendMessageDelayed(messageObtain, (long) i11);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHeartRateRecord(Message message) throws RemoteException {
        Messenger messenger = message.replyTo;
        Message messageObtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putBoolean(LDDeviceOperatorContentKey.KEY_CLEAR_HEART_RATE_RECORDS, this.mLKLBandControllerRemote.clearHeartRateRecord());
        messageObtain.setData(bundle);
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_CLEAR_HEART_RATE_RECORD;
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deGetSleepTags(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            List<LDSleepDayEnum> effectiveSleepTagIndexs = this.mLKLBandControllerRemote.getEffectiveSleepTagIndexs();
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            int[] iArr = new int[effectiveSleepTagIndexs.size()];
            Iterator<LDSleepDayEnum> it = effectiveSleepTagIndexs.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                int i12 = i11 + 1;
                iArr[i11] = it.next().value();
                i11 = i12;
            }
            data.putIntArray(LDDeviceOperatorContentKey.KEY_GET_SLEEP_TAGS_RESULT, iArr);
            messageObtain.what = 4114;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deGetSportTags(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            List<LDSportDayEnum> effectiveSportTagIndexs = this.mLKLBandControllerRemote.getEffectiveSportTagIndexs();
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            int[] iArr = new int[effectiveSportTagIndexs.size()];
            Iterator<LDSportDayEnum> it = effectiveSportTagIndexs.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                int i12 = i11 + 1;
                iArr[i11] = it.next().value();
                i11 = i12;
            }
            data.putIntArray(LDDeviceOperatorContentKey.KEY_GET_SPORT_TAGS_RESULT, iArr);
            messageObtain.what = 4109;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doBindDevice(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            boolean zBindBand = this.mLKLBandControllerRemote.bindBand();
            Message messageObtain = Message.obtain();
            messageObtain.what = 4104;
            Bundle data = messageObtain.getData();
            data.putBoolean(LDDeviceOperatorContentKey.KEY_BIND_DEVICE_RESULT, zBindBand);
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doCancelCommand(Message message) throws RemoteException {
        this.mLKLBandControllerRemote.cancelCommand();
        replyEmptyMsg(message, 70);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doClearSleepRecord(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            int[] intArray = message.getData().getIntArray(LDDeviceOperatorContentKey.KEY_CLEAR_SLEEP_RECORD_PARAM);
            ArrayList arrayList = new ArrayList();
            for (int i11 : intArray) {
                arrayList.add(LDSleepDayEnum.fromValue(i11));
            }
            this.mLKLBandControllerRemote.delSleepRecord(arrayList);
            Message messageObtain = Message.obtain();
            messageObtain.what = 4117;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doClearSportRecord(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            int[] intArray = message.getData().getIntArray(LDDeviceOperatorContentKey.KEY_CLEAR_SPORT_RECORD_PARAM);
            ArrayList arrayList = new ArrayList();
            for (int i11 : intArray) {
                arrayList.add(LDSportDayEnum.fromValue(i11));
            }
            this.mLKLBandControllerRemote.delSportRecord(arrayList);
            Message messageObtain = Message.obtain();
            messageObtain.what = 4113;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doConnectDeviceSync(Message message) throws RemoteException {
        try {
            String str = this.mBluetoothAddress;
            boolean zConnectBandSync = str != null ? this.mLKLBandControllerRemote.connectBandSync(str) : false;
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_CONNECT_DEVICE_SYNC;
            messageObtain.getData().putBoolean(LDDeviceOperatorContentKey.KEY_CONNECT_DEVICE_SYNC_RESULT, zConnectBandSync);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doDeleteLocalConsumeRecord(Message message) throws InterruptedException, RemoteException {
        try {
            this.mLKLBandControllerRemote.deleteLocalConsumeRecords();
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_DELETE_CONSUME_RECORD;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doDisconnectDevice(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            this.mLKLBandControllerRemote.disconnectBand();
            this.mLDReconnectConfig.removeBLEDeviceAddress();
            this.mBluetoothAddress = null;
            Message messageObtain = Message.obtain();
            messageObtain.what = 4098;
            messenger.send(messageObtain);
            this.mLDDevcieBLEResultSatate = LDDeviceBLEResultState.BLE_RESULT_STATE_DISCONNECT;
            doNoticeBLEState();
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doExecApdu(Message message) throws RemoteException {
        try {
            this.isApduExecing = true;
            byte[] byteArray = message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_EXEC_APDU_PARAM);
            LDBandControllerRemote lDBandControllerRemote = this.mLKLBandControllerRemote;
            ICCardSlot iCCardSlot = ICCardSlot.IC_SLOT_SLE;
            byte[] bArrExecApdu = lDBandControllerRemote.execApdu(iCCardSlot, byteArray);
            if (bArrExecApdu == null || bArrExecApdu.length < 1) {
                if (!this.btEventCBflag) {
                    Log.d(TAG, "DURING APDU AUTORECONNECT");
                    if (!this.mLKLBandControllerRemote.connectDeviceSync(this.mBluetoothAddress, 6, 1)) {
                        Log.d(TAG, "reconnect error do not resend");
                        this.isApduExecing = false;
                        this.mLDDevcieBLEResultSatate = LDDeviceBLEResultState.BLE_RESULT_STATE_DISCONNECT;
                        this.isConnecting = false;
                        doNoticeBLEState();
                        Messenger messenger = message.replyTo;
                        Message messageObtain = Message.obtain();
                        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_EXEC_APDU;
                        Bundle data = messageObtain.getData();
                        data.putByteArray(LDDeviceOperatorContentKey.KEY_EXEC_APDU_RESULT, bArrExecApdu);
                        messageObtain.setData(data);
                        try {
                            messenger.send(messageObtain);
                        } catch (RemoteException e11) {
                            e11.printStackTrace();
                        }
                        requestReconnect(2000);
                        return;
                    }
                    Log.d(TAG, "resendApdu");
                    bArrExecApdu = this.mLKLBandControllerRemote.execApdu(iCCardSlot, byteArray);
                }
            }
            Messenger messenger2 = message.replyTo;
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = LDDeviceOperatorMessage.MSG_RESPONSE_EXEC_APDU;
            Bundle data2 = messageObtain2.getData();
            data2.putByteArray(LDDeviceOperatorContentKey.KEY_EXEC_APDU_RESULT, bArrExecApdu);
            messageObtain2.setData(data2);
            messenger2.send(messageObtain2);
            this.isApduExecing = false;
        } catch (RemoteException e12) {
            this.isApduExecing = false;
            e12.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doFindDevice(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            this.mLKLBandControllerRemote.findBand();
            Message messageObtain = Message.obtain();
            messageObtain.what = 4102;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doFlushBalance(Message message) throws RemoteException {
        try {
            this.mLKLBandControllerRemote.flushBalance();
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_FLUSH_BALANCE;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetAllAlarmClocks(Message message) throws RemoteException {
        try {
            HashSet hashSet = new HashSet();
            LDAlarmClockRecord.LDAlarmIdEnum lDAlarmIdEnum = LDAlarmClockRecord.LDAlarmIdEnum.ALARM1;
            hashSet.add(Integer.valueOf(lDAlarmIdEnum.value()));
            LDAlarmClockRecord.LDAlarmIdEnum lDAlarmIdEnum2 = LDAlarmClockRecord.LDAlarmIdEnum.ALARM2;
            hashSet.add(Integer.valueOf(lDAlarmIdEnum2.value()));
            LDAlarmClockRecord.LDAlarmIdEnum lDAlarmIdEnum3 = LDAlarmClockRecord.LDAlarmIdEnum.ALARM3;
            hashSet.add(Integer.valueOf(lDAlarmIdEnum3.value()));
            LDAlarmClockRecord.LDAlarmIdEnum lDAlarmIdEnum4 = LDAlarmClockRecord.LDAlarmIdEnum.ALARM4;
            hashSet.add(Integer.valueOf(lDAlarmIdEnum4.value()));
            LDAlarmClockRecord.LDAlarmIdEnum lDAlarmIdEnum5 = LDAlarmClockRecord.LDAlarmIdEnum.ALARM5;
            hashSet.add(Integer.valueOf(lDAlarmIdEnum5.value()));
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            Map<Integer, byte[]> tLVtagsData = this.mLKLBandControllerRemote.getTLVtagsData(hashSet);
            if (tLVtagsData != null) {
                byte[] bArr = tLVtagsData.get(Integer.valueOf(lDAlarmIdEnum.value()));
                byte[] bArr2 = tLVtagsData.get(Integer.valueOf(lDAlarmIdEnum2.value()));
                byte[] bArr3 = tLVtagsData.get(Integer.valueOf(lDAlarmIdEnum3.value()));
                byte[] bArr4 = tLVtagsData.get(Integer.valueOf(lDAlarmIdEnum4.value()));
                byte[] bArr5 = tLVtagsData.get(Integer.valueOf(lDAlarmIdEnum5.value()));
                if (bArr != null && bArr.length > 0) {
                    LDAlarmClockRecord lDAlarmClockRecord = new LDAlarmClockRecord();
                    lDAlarmClockRecord.setIndex(lDAlarmIdEnum);
                    try {
                        lDAlarmClockRecord.generateFromLandiBytes(bArr);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_ALARM1_RECORD, lDAlarmClockRecord);
                }
                if (bArr2 != null && bArr2.length > 0) {
                    LDAlarmClockRecord lDAlarmClockRecord2 = new LDAlarmClockRecord();
                    lDAlarmClockRecord2.setIndex(LDAlarmClockRecord.LDAlarmIdEnum.ALARM2);
                    try {
                        lDAlarmClockRecord2.generateFromLandiBytes(bArr2);
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                    data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_ALARM2_RECORD, lDAlarmClockRecord2);
                }
                if (bArr3 != null && bArr3.length > 0) {
                    LDAlarmClockRecord lDAlarmClockRecord3 = new LDAlarmClockRecord();
                    lDAlarmClockRecord3.setIndex(LDAlarmClockRecord.LDAlarmIdEnum.ALARM3);
                    try {
                        lDAlarmClockRecord3.generateFromLandiBytes(bArr3);
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                    data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_ALARM3_RECORD, lDAlarmClockRecord3);
                }
                if (bArr4 != null && bArr4.length > 0) {
                    LDAlarmClockRecord lDAlarmClockRecord4 = new LDAlarmClockRecord();
                    lDAlarmClockRecord4.setIndex(LDAlarmClockRecord.LDAlarmIdEnum.ALARM4);
                    try {
                        lDAlarmClockRecord4.generateFromLandiBytes(bArr4);
                    } catch (Exception e14) {
                        e14.printStackTrace();
                    }
                    data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_ALARM4_RECORD, lDAlarmClockRecord4);
                }
                if (bArr5 != null && bArr5.length > 0) {
                    LDAlarmClockRecord lDAlarmClockRecord5 = new LDAlarmClockRecord();
                    lDAlarmClockRecord5.setIndex(LDAlarmClockRecord.LDAlarmIdEnum.ALARM5);
                    try {
                        lDAlarmClockRecord5.generateFromLandiBytes(bArr5);
                    } catch (Exception e15) {
                        e15.printStackTrace();
                    }
                    data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_ALARM5_RECORD, lDAlarmClockRecord5);
                }
            }
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_ALL_ALARM_CLOCK;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e16) {
            e16.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetAppdata(Message message) throws RemoteException {
        Log.d(TAG, "do getAppdata");
        String appData = this.mLKLBandControllerRemote.getAppData();
        Message messageObtain = Message.obtain();
        messageObtain.what = 4240;
        Bundle bundle = new Bundle();
        bundle.putString(LDDeviceOperatorContentKey.KEY_GET_APPDATA, appData);
        messageObtain.setData(bundle);
        try {
            message.replyTo.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetBalanceRemind(Message message) throws RemoteException {
        try {
            byte[] balanceRemind = this.mLKLBandControllerRemote.getBalanceRemind();
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            data.putByteArray(LDDeviceOperatorContentKey.KEY_GET_BALANCE_REMIND_RESULT, balanceRemind);
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_BALANCE_REMIND;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetBatchNO(Message message) throws RemoteException {
        try {
            String batchNum = this.mLKLBandControllerRemote.getBatchNum();
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_BATCH_NO;
            Bundle data = messageObtain.getData();
            data.putString(LDDeviceOperatorContentKey.KEY_GET_BATCH_NO_RESULT, batchNum);
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetBattery(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            int battery = this.mLKLBandControllerRemote.getBattery();
            Message messageObtain = Message.obtain();
            messageObtain.what = 4099;
            Bundle data = messageObtain.getData();
            data.putInt(LDDeviceOperatorContentKey.KEY_BATTERY, battery);
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetDeviceInfo(Message message) throws InterruptedException, RemoteException {
        try {
            Messenger messenger = message.replyTo;
            LDDeviceInfo deviceInfo = this.mLKLBandControllerRemote.getDeviceInfo();
            Message messageObtain = Message.obtain();
            messageObtain.what = 4100;
            Bundle data = messageObtain.getData();
            data.putParcelable(LDDeviceOperatorContentKey.KEY_DEVICE_INFO, deviceInfo);
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetHeartRate(Message message) throws RemoteException {
        try {
            int heartRate = this.mLKLBandControllerRemote.getHeartRate();
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_HEART_RATE;
            Bundle data = messageObtain.getData();
            data.putInt(LDDeviceOperatorContentKey.KEY_GET_HEART_RATE_RESULT, heartRate);
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetHeartRateWarningValue(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = 4213;
            Bundle bundle = new Bundle();
            bundle.putInt(LDDeviceOperatorContentKey.KEY_HEART_RATE_WARN_VALUE, this.mLKLBandControllerRemote.getHeartRateWarningValue());
            messageObtain.setData(bundle);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetHistorySleepRecord(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            LDSleepRecord sleepRecord = this.mLKLBandControllerRemote.getSleepRecord(LDSleepDayEnum.fromValue(message.getData().getInt(LDDeviceOperatorContentKey.KEY_GET_HISTORY_SLEEP_RECORD_PARAM)));
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_HISTORY_SLEEP_RECORD_RESULT, sleepRecord);
            messageObtain.what = 4116;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetHistorySportRecord(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            LDSportRecord sportRecord = this.mLKLBandControllerRemote.getSportRecord(LDSportDayEnum.fromValue(message.getData().getInt(LDDeviceOperatorContentKey.KEY_GET_HISTORY_SPORT_RECORD_PARAM)));
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_HISTORY_SPORT_RECORD_RESULT, sportRecord);
            messageObtain.what = 4112;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetLocalConsumeRecord(Message message) throws RemoteException {
        try {
            ArrayList<? extends Parcelable> arrayList = (ArrayList) this.mLKLBandControllerRemote.getLocalConsumeRecords();
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            data.putParcelableArrayList(LDDeviceOperatorContentKey.KEY_GET_LOCAL_CONSUME_RESULT, arrayList);
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_CONSUME_RECORD;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetPersonalInfo(Message message) throws RemoteException {
        try {
            LDPersonalInfo personalInfo = this.mLKLBandControllerRemote.getPersonalInfo();
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_PERSONAL_INFO_RESULT, personalInfo);
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_PERSONAL_INFO;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetRemind(Message message) throws RemoteException {
        try {
            LDReminderSwitch remind = this.mLKLBandControllerRemote.getRemind();
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_REMIND_RESULT, remind);
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_REMIND;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetSimpleSportData(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            LDSimpleSportData simpleSportData = this.mLKLBandControllerRemote.getSimpleSportData();
            Message messageObtain = Message.obtain();
            messageObtain.what = 4168;
            Bundle data = messageObtain.getData();
            data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_CURRENT_SPORT_DATA_RESULT, simpleSportData);
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetSittingRemind(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            LDLongSitReminder sittingRemind = this.mLKLBandControllerRemote.getSittingRemind();
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_SITTING_REMIND_RESULT, sittingRemind);
            messageObtain.what = 4108;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetSportGoals(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            int sportGoals = this.mLKLBandControllerRemote.getSportGoals();
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            data.putInt(LDDeviceOperatorContentKey.KEY_GET_SPORT_GOALS_RESULT, sportGoals);
            messageObtain.what = 4106;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetStepSize(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            LDStepSize stepLength = this.mLKLBandControllerRemote.getStepLength();
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_STEP_SIZE_RESULT, stepLength);
            messageObtain.what = 4111;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doIsConnect(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            boolean zIsDeviceConnect = this.mLKLBandControllerRemote.isDeviceConnect();
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_IS_CONNECT;
            messageObtain.getData().putBoolean(LDDeviceOperatorContentKey.KEY_IS_CONNNECT, zIsDeviceConnect);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doNoticeBLEState() {
        Intent intent = new Intent(LDDeviceOperatorMessage.BROAD_CAST_REMOTE_DEVICE_BLE_STATE);
        intent.putExtra(LDDeviceOperatorMessage.REMOTE_DEVICE_BLE_STATE_KEY, this.mLDDevcieBLEResultSatate);
        sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doPowerOffSE(Message message) throws RemoteException {
        try {
            this.mLKLBandControllerRemote.powerOff(ICCardSlot.IC_SLOT_SLE);
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_POWER_OFF_SE;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doPowerOnSE(Message message) throws RemoteException {
        try {
            byte[] bArrPowerOn = this.mLKLBandControllerRemote.powerOn(ICCardSlot.IC_SLOT_SLE);
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_POWER_ON_SE;
            Bundle data = messageObtain.getData();
            data.putByteArray(LDDeviceOperatorContentKey.KEY_POWER_SE_ATR, bArrPowerOn);
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doReadCardScriptFile(Message message) throws RemoteException {
        try {
            LDCardScriptFile cardScriptConfigFile = this.mLKLBandControllerRemote.readCardScriptConfigFile();
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.getData().putParcelable(LDDeviceOperatorContentKey.KEY_READ_CARD_SCRIPT_RESULT, cardScriptConfigFile);
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_READ_CARD_SCRIPT_FILE;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRestoreFactory(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            this.mLKLBandControllerRemote.restoreFactorySettings();
            messenger.send(Message.obtain());
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetAlarmClock(Message message) throws RemoteException, UnsupportedEncodingException {
        try {
            Bundle data = message.getData();
            data.setClassLoader(LDAlarmClockRecord.class.getClassLoader());
            this.mLKLBandControllerRemote.setAlarmClock(LDAlarmClockRecord.LDAlarmIdEnum.fromValue(data.getInt(LDDeviceOperatorContentKey.KEY_SET_ALARM_PARAM_INDEX)), data.containsKey(LDDeviceOperatorContentKey.KEY_SET_ALARM_PARAM_RECORD) ? (LDAlarmClockRecord) data.getParcelable(LDDeviceOperatorContentKey.KEY_SET_ALARM_PARAM_RECORD) : null);
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_ALARM_CLOCK;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetHeartRateWarningValue(Message message) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = 4212;
            Bundle bundle = new Bundle();
            bundle.putBoolean(LDDeviceOperatorContentKey.KEY_SET_HEARTRATE_WARNVALUE_RESULT, this.mLKLBandControllerRemote.setHeartRateWarningValue(message.getData().getByte(LDDeviceOperatorContentKey.KEY_HEART_RATE_WARN_VALUE)));
            messageObtain.setData(bundle);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dosetHeathDataChangeListener(Message message) throws RemoteException {
        this.mLKLBandControllerRemote.setHeathDataChangeListener(new HeathDataChangeListener() { // from class: com.landicorp.android.band.services.LDDeviceOperatorServices.7
            @Override // com.landicorp.lklB3.HeathDataChangeListener
            public void onHeathDataChange(List<HeathDataType> list) {
                if (list == null) {
                    return;
                }
                Intent intent = new Intent(LDBandDataReceiver.ACTION_BANDDATA);
                Bundle bundle = new Bundle();
                ArrayList<Integer> arrayList = new ArrayList<>();
                Iterator<HeathDataType> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(it.next().ordinal()));
                }
                bundle.putIntegerArrayList(LDBandDataReceiver.KEY_HEALTHDATA, arrayList);
                intent.putExtras(bundle);
                LDDeviceOperatorServices.this.sendBroadcast(intent);
            }

            @Override // com.landicorp.lklB3.HeathDataChangeListener
            public void onStepChange(int i11) {
                Intent intent = new Intent(LDBandDataReceiver.ACTION_BANDDATA);
                Bundle bundle = new Bundle();
                bundle.putInt(LDBandDataReceiver.KEY_STEP, i11);
                intent.putExtras(bundle);
                LDDeviceOperatorServices.this.sendBroadcast(intent);
            }
        });
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4242;
            message.replyTo.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getDisplayFlag(Message message) throws RemoteException {
        LDDisplayOptionSwitch displayOptionSwitch = this.mLKLBandControllerRemote.getDisplayOptionSwitch();
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_DISPLAYFLAG;
        Bundle bundle = new Bundle();
        bundle.putParcelable(LDDeviceOperatorContentKey.KEY_GET_DISPLAYFLAG, displayOptionSwitch);
        messageObtain.setData(bundle);
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getHandCtrl(Message message) throws RemoteException {
        byte[] handUpCtrl = this.mLKLBandControllerRemote.getHandUpCtrl();
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_HANDUPCTRL;
        Bundle bundle = new Bundle();
        bundle.putByteArray(LDDeviceOperatorContentKey.KEY_GET_HANDUPCTRL, handUpCtrl);
        messageObtain.setData(bundle);
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getHeartRateRecord(Message message) throws RemoteException {
        ArrayList<LDHeartRateRecord> localHeartRateRecord = this.mLKLBandControllerRemote.getLocalHeartRateRecord();
        Messenger messenger = message.replyTo;
        Message messageObtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(LDDeviceOperatorContentKey.KEY_GET_HEART_RATE_RECORDS, localHeartRateRecord);
        messageObtain.setData(bundle);
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_HEART_RATE_HISTORY;
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getNoonBreak(Message message) throws RemoteException {
        byte[] noonBreak = this.mLKLBandControllerRemote.getNoonBreak();
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_NOONBREAK;
        Bundle bundle = new Bundle();
        bundle.putByteArray(LDDeviceOperatorContentKey.KEY_GET_NOONBREAK, noonBreak);
        messageObtain.setData(bundle);
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    private void init() {
        this.mLDDeviceOperatorHandler = new LDDeviceOperatorHandler(new WeakReference(this));
        this.mLDDeviceOperatorMessenger = new Messenger(this.mLDDeviceOperatorHandler);
        initBlueTooth();
        initController();
        initRemind();
        initSmartCard();
    }

    private void initController() {
        this.mLKLBandControllerRemote = new LDBandControllerRemote(getApplicationContext());
    }

    private void initRemind() {
        this.reminder = new LDPhoneReminder(this);
        ((TelephonyManager) getSystemService("phone")).listen(this.reminder, 32);
        PhoneStateReceiver phoneStateReceiver = new PhoneStateReceiver();
        phoneStateReceiver.setOnPhoneStateListener(new PhoneStateReceiver.PhoneListener() { // from class: com.landicorp.android.band.services.LDDeviceOperatorServices.2
            @Override // com.landicorp.android.band.services.PhoneStateReceiver.PhoneListener
            public void onPhoneReceiver() {
                ((TelephonyManager) LDDeviceOperatorServices.this.getSystemService("phone")).listen(LDDeviceOperatorServices.this.reminder, 32);
            }
        });
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PHONE_STATE");
        intentFilter.addAction("android.intent.action.NEW_OUTGOING_CALL");
        getApplicationContext().registerReceiver(phoneStateReceiver, intentFilter);
        LDSMSReceiver lDSMSReceiver = new LDSMSReceiver();
        lDSMSReceiver.setOnSmsReceiveListener(new LDSMSReceiver.OnSmsReceiveListener() { // from class: com.landicorp.android.band.services.LDDeviceOperatorServices.3
            @Override // com.landicorp.android.band.services.LDSMSReceiver.OnSmsReceiveListener
            public void onReceive(String str, String str2) throws UnsupportedEncodingException {
                LDDeviceOperatorServices.this.sendSmsReceived(str, str2);
            }
        });
        getApplicationContext().registerReceiver(lDSMSReceiver, new IntentFilter("android.provider.Telephony.SMS_RECEIVED"));
        this.mLDNotificationMessageListener = new LDNotificationMessageReceiver.LDNotificationMessageListener() { // from class: com.landicorp.android.band.services.LDDeviceOperatorServices.4
            private static final String CALL = "com.android.incallui";
            private static final String LSPHONE = "com.android.dialer";
            private static final String MMS = "com.android.mms";
            private static final String PHONE = "com.android.phone";

            /* renamed from: QQ */
            private static final String f108338QQ = "com.tencent.mobileqq";
            private static final String QQEIM = "com.tencent.eim";
            private static final String QQHD = "com.tencent.minihd.qq";
            private static final String QQINT = "com.tencent.mobileqqi";
            private static final String QQLITE = "com.tencent.qqlite";
            private static final String TIM = "com.tencent.tim";

            /* renamed from: WB */
            private static final String f108339WB = "com.sina.weibo";
            private static final String WB4G = "com.sina.weibog3";
            private static final String WBI = "com.weico.international";
            private static final String WBLITE = "com.sina.weibolite";

            /* renamed from: WX */
            private static final String f108340WX = "com.tencent.mm";

            @Override // com.landicorp.android.band.services.LDNotificationMessageReceiver.LDNotificationMessageListener
            public void notificationMessageIncoming(Context context, Intent intent) throws UnsupportedEncodingException {
                NotificationMessage notificationMessage = (NotificationMessage) intent.getSerializableExtra(LDNotificationCenterMonitorService.LD_NOTIFICATION_BROADCAST_STATUS_BAR_NOTIFICATION);
                if (notificationMessage == null) {
                    return;
                }
                String pkgName = notificationMessage.getPkgName();
                String title = notificationMessage.getTitle();
                String content = notificationMessage.getContent();
                if (System.currentTimeMillis() - LDDeviceOperatorServices.this.lastMsgTime < 1000) {
                    return;
                }
                LDDeviceOperatorServices.this.lastMsgTime = System.currentTimeMillis();
                if (pkgName.equalsIgnoreCase("com.tencent.mobileqq") || pkgName.equalsIgnoreCase("com.tencent.minihd.qq") || pkgName.equalsIgnoreCase("com.tencent.qqlite") || pkgName.equalsIgnoreCase(QQINT) || pkgName.equalsIgnoreCase("com.tencent.tim") || pkgName.equalsIgnoreCase(QQEIM)) {
                    LDDeviceOperatorServices.this.sendSocialRemind(0, title, content);
                    return;
                }
                if (pkgName.equalsIgnoreCase("com.tencent.mm")) {
                    LDDeviceOperatorServices.this.sendSocialRemind(1, title, content);
                    return;
                }
                if (pkgName.equalsIgnoreCase(f108339WB) || pkgName.equalsIgnoreCase(WBI) || pkgName.equalsIgnoreCase(WB4G) || pkgName.equalsIgnoreCase(WBLITE)) {
                    LDDeviceOperatorServices.this.sendSocialRemind(2, title, content);
                } else {
                    if (pkgName.equalsIgnoreCase(MMS) || pkgName.equalsIgnoreCase(PHONE) || pkgName.equalsIgnoreCase(LSPHONE)) {
                        return;
                    }
                    pkgName.equalsIgnoreCase(CALL);
                }
            }

            @Override // com.landicorp.android.band.services.LDNotificationMessageReceiver.LDNotificationMessageListener
            public void notificationMessageRemove(Context context, Intent intent) {
            }
        };
        toggleNotificationListenerService();
        getApplicationContext().registerReceiver(new BroadcastReceiver() { // from class: com.landicorp.android.band.services.LDDeviceOperatorServices.5
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                LDDeviceOperatorServices.this.toggleNotificationListenerService();
            }
        }, new IntentFilter("android.intent.action.PACKAGE_CHANGED"));
        this.mLDNotificationCenterReceiver = new LDNotificationMessageReceiver(this.mLDNotificationMessageListener);
        getApplicationContext().registerReceiver(this.mLDNotificationCenterReceiver, new IntentFilter(LDNotificationCenterMonitorService.LD_NOTIFICATION_BROADCAST));
        getApplicationContext().registerReceiver(this.mLDNotificationCenterReceiver, new IntentFilter(LDNotificationCenterMonitorService.LD_NOTIFICATION_REMOVE_BROADCAST));
    }

    private void initSmartCard() {
        Intent intent = new Intent(this, (Class<?>) SmartcardService.class);
        this.mLDSmartCarServiceIntent = intent;
        startService(intent);
    }

    private void openNotificationAccess() {
        Intent intent = new Intent(ACTION_NOTIFICATION_LISTENER_SETTINGS);
        intent.setFlags(268435456);
        startActivity(intent);
    }

    private void registBleListeners() {
        this.mLDBLEStateListener = new LDBLEStateReceiver.LDBLEStateListener() { // from class: com.landicorp.android.band.services.LDDeviceOperatorServices.1
            @Override // com.landicorp.android.band.LDBLEStateReceiver.LDBLEStateListener
            public void onDisconnect() {
                if (!LDDeviceOperatorServices.this.btEventCBflag && LDDeviceOperatorServices.this.isApduExecing) {
                    Log.e(LDDeviceOperatorServices.TAG, "disconnect not autoReconnect when isApduExecing:" + LDDeviceOperatorServices.this.isApduExecing);
                } else {
                    LDDeviceOperatorServices.this.mLDDevcieBLEResultSatate = LDDeviceBLEResultState.BLE_RESULT_STATE_RECONNECT_DISCONNECT;
                    LDDeviceOperatorServices.this.isConnecting = false;
                    LDDeviceOperatorServices.this.doNoticeBLEState();
                    LDDeviceOperatorServices.this.requestReconnect(2000);
                }
            }
        };
        LDBLEStateReceiver lDBLEStateReceiver = new LDBLEStateReceiver();
        this.mLDBLEStateReceiver = lDBLEStateReceiver;
        lDBLEStateReceiver.setLDBLEStateListener(this.mLDBLEStateListener);
        getApplicationContext().registerReceiver(this.mLDBLEStateReceiver, new IntentFilter("com.landicorp.bleBroadcast"));
        LDBlueToothStateReceiver lDBlueToothStateReceiver = new LDBlueToothStateReceiver();
        this.blueToothStateReceiver = lDBlueToothStateReceiver;
        lDBlueToothStateReceiver.setOnBlueToothStateChangeListener(new MyBlueToothStateChanagedListener(this, null));
        getApplicationContext().registerReceiver(this.blueToothStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
    }

    private void replyMsg(Message message, int i11, Bundle bundle) throws RemoteException {
        try {
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = i11;
            if (bundle != null) {
                messageObtain.setData(bundle);
            }
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    private void requestMessage(Message message, int i11) {
        this.mLDDeviceOperatorHandler.sendMessageDelayed(message, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRealtimeHeartrate(Message message) throws RemoteException {
        Messenger messenger = message.replyTo;
        boolean zStartRealTimeHeartRate = this.mLKLBandControllerRemote.startRealTimeHeartRate();
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_START_REALTIME_HEARTRATE;
            Bundle bundle = new Bundle();
            bundle.putBoolean(LDDeviceOperatorContentKey.KEY_START_REALTIME_HEARTRATE, zStartRealTimeHeartRate);
            messageObtain.setData(bundle);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRealtimeHeartrate(Message message) throws RemoteException {
        Messenger messenger = message.replyTo;
        boolean zStopRealTimeHeartRate = this.mLKLBandControllerRemote.stopRealTimeHeartRate();
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_STOP_REALTIME_HEARTRATE;
            Bundle bundle = new Bundle();
            bundle.putBoolean(LDDeviceOperatorContentKey.KEY_STOP_REALTIME_HEARTRATE, zStopRealTimeHeartRate);
            messageObtain.setData(bundle);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Messenger messenger = this.mLDDeviceOperatorMessenger;
        if (messenger == null) {
            return null;
        }
        return messenger.getBinder();
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.e(TAG, "onDestroy");
        super.onDestroy();
        stopService(this.mLDSmartCarServiceIntent);
        if (this.mLDBLEStateReceiver != null) {
            getApplicationContext().unregisterReceiver(this.mLDBLEStateReceiver);
            this.mLDBLEStateReceiver = null;
        }
        if (this.mLDNotificationCenterReceiver != null) {
            getApplicationContext().unregisterReceiver(this.mLDNotificationCenterReceiver);
            this.mLDNotificationCenterReceiver = null;
        }
        if (this.blueToothStateReceiver != null) {
            getApplicationContext().unregisterReceiver(this.blueToothStateReceiver);
            this.blueToothStateReceiver = null;
        }
    }

    public void sendCallRemind(String str) {
        if (this.isDownloading) {
            return;
        }
        byte[] bytes = new byte[0];
        try {
            bytes = str.getBytes("GBK");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        int length = bytes.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 2);
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.put((byte) (length & 255));
        byteBufferAllocate.put(bytes);
        byte[] bArrArray = byteBufferAllocate.array();
        Message messageObtain = Message.obtain((Handler) null, 113);
        Bundle data = messageObtain.getData();
        data.putByteArray(LDDeviceOperatorContentKey.KEY_SET_CALL_REMIND_PARAM, bArrArray);
        messageObtain.setData(data);
        requestMessage(messageObtain, 0);
    }

    public void sendCallRemoved(byte b11) {
        if (this.isDownloading) {
            return;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.put(b11);
        byteBufferAllocate.put((byte) 0);
        byte[] bArrArray = byteBufferAllocate.array();
        Message messageObtain = Message.obtain((Handler) null, 113);
        Bundle data = messageObtain.getData();
        data.putByteArray(LDDeviceOperatorContentKey.KEY_SET_CALL_REMIND_PARAM, bArrArray);
        messageObtain.setData(data);
        requestMessage(messageObtain, 0);
    }

    @SuppressLint({"NewApi"})
    public void sendSmsReceived(String str, String str2) throws UnsupportedEncodingException {
        if (this.isDownloading) {
            return;
        }
        try {
            StringBuilder sb2 = new StringBuilder("");
            if (str != null) {
                sb2.append(str);
                sb2.append(" ");
            }
            if (str2 != null) {
                sb2.append(str2);
            }
            byte[] bytes = sb2.toString().getBytes("GBK");
            if (bytes.length > 12) {
                bytes = Arrays.copyOf(bytes, 12);
            }
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 1);
            byteBufferAllocate.put((byte) (length & 255));
            byteBufferAllocate.put(bytes);
            byte[] bArrArray = byteBufferAllocate.array();
            Message messageObtain = Message.obtain((Handler) null, 114);
            Bundle data = messageObtain.getData();
            data.putByteArray(LDDeviceOperatorContentKey.KEY_SET_SMS_REMIND_PARAM, bArrArray);
            messageObtain.setData(data);
            requestMessage(messageObtain, 0);
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    @SuppressLint({"NewApi"})
    public void sendSocialRemind(int i11, String str, String str2) throws UnsupportedEncodingException {
        if (this.isDownloading) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("");
        if (str != null) {
            sb2.append(str);
            sb2.append(" ");
        }
        byte[] bytes = new byte[0];
        try {
            bytes = sb2.toString().getBytes("GBK");
            if (bytes.length > 12) {
                bytes = Arrays.copyOf(bytes, 12);
            }
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        int length = bytes.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 2);
        byteBufferAllocate.put((byte) (i11 & 255));
        byteBufferAllocate.put((byte) (length & 255));
        byteBufferAllocate.put(bytes);
        byte[] bArrArray = byteBufferAllocate.array();
        Message messageObtain = Message.obtain((Handler) null, 115);
        Bundle data = messageObtain.getData();
        data.putByteArray(LDDeviceOperatorContentKey.KEY_SET_SOCIAL_REMIND_PARAM, bArrArray);
        messageObtain.setData(data);
        requestMessage(messageObtain, 0);
    }

    private void checkNotificationPermission() {
        if (!isNotificationEnabled()) {
            openNotificationAccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doClearRunningRecords(Message message) throws RemoteException {
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        boolean zClearRunningRecord = this.mLKLBandControllerRemote.clearRunningRecord();
        Bundle bundle = new Bundle();
        bundle.putBoolean(LDDeviceOperatorContentKey.KEY_CLEAR_RUNNING_RECORDS, zClearRunningRecord);
        messageObtain.setData(bundle);
        messageObtain.what = 4216;
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doConnectDevice(Message message) throws RemoteException {
        this.mBluetoothAddress = message.getData().getString(LDDeviceOperatorContentKey.KEY_OPEN_ADDRESS);
        Messenger messenger = message.replyTo;
        String bLEDeviceAddress = this.mLDReconnectConfig.readBLEDeviceAddress();
        if (bLEDeviceAddress != null && !this.mBluetoothAddress.equalsIgnoreCase(bLEDeviceAddress)) {
            Log.d(TAG, "connect another device address：" + this.mBluetoothAddress);
            LDDeviceBLEResultState lDDeviceBLEResultState = this.mLDDevcieBLEResultSatate;
            if (lDDeviceBLEResultState == LDDeviceBLEResultState.BLE_RESULT_STATE_CONNECT_SUCCESS || lDDeviceBLEResultState == LDDeviceBLEResultState.BLE_RESULT_STATE_RECONNECT_CONNECT_SUCCESS) {
                this.mLKLBandControllerRemote.disconnectBand();
            }
        }
        if (!this.isConnecting) {
            if (isBleStateOn()) {
                this.isConnecting = true;
                Log.d(TAG, "doConnectDevice" + this.mBluetoothAddress);
                this.mLKLBandControllerRemote.connectBand(this.mBluetoothAddress, new BandBtStateListener() { // from class: com.landicorp.android.band.services.LDDeviceOperatorServices.6
                    @Override // com.landicorp.android.band.interfaces.BandBtStateListener
                    public void onConnectBandFail() {
                        Log.d(LDDeviceOperatorServices.TAG, "onConnectBandFail");
                        LDDeviceOperatorServices.this.isConnecting = false;
                        LDDeviceOperatorServices.this.reConnectFlag = true;
                        LDDeviceOperatorServices.this.mLDDevcieBLEResultSatate = LDDeviceBLEResultState.BLE_RESULT_STATE_CONNECT_FAILED;
                        LDDeviceOperatorServices.this.doNoticeBLEState();
                    }

                    @Override // com.landicorp.android.band.interfaces.BandBtStateListener
                    public void onConnectBandSucc() {
                        Log.d(LDDeviceOperatorServices.TAG, "onConnectBandSucc");
                        LDDeviceOperatorServices.this.isConnecting = false;
                        LDDeviceOperatorServices.this.reConnectFlag = true;
                        LDDeviceOperatorServices.this.mLDDevcieBLEResultSatate = LDDeviceBLEResultState.BLE_RESULT_STATE_CONNECT_SUCCESS;
                        LDDeviceOperatorServices.this.mLDReconnectConfig.writeBLEDeviceAddress(LDDeviceOperatorServices.this.mBluetoothAddress);
                        LDDeviceOperatorServices.this.doNoticeBLEState();
                    }

                    @Override // com.landicorp.android.band.interfaces.BandBtStateListener
                    public void onBTSwitchOff() {
                    }

                    @Override // com.landicorp.android.band.interfaces.BandBtStateListener
                    public void onBandDisconnect() {
                    }

                    @Override // com.landicorp.android.band.interfaces.BandBtStateListener
                    public void onBandReconnectFail() {
                    }

                    @Override // com.landicorp.android.band.interfaces.BandBtStateListener
                    public void onBandReconnectSucc() {
                    }
                });
            } else {
                this.mLDDevcieBLEResultSatate = LDDeviceBLEResultState.BLE_RESULT_STATE_CONNECT_FAILED;
                doNoticeBLEState();
            }
        }
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4097;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doFlushAssignAIDBalance(Message message) throws RemoteException {
        try {
            this.mLKLBandControllerRemote.flushBalance(message.getData().getParcelableArrayList(LDDeviceOperatorContentKey.KEY_FLUSH_BALANCE_PARAM));
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_FLUSH_ASSIGN_AID_BALANCE;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetAlarmClock(Message message) throws RemoteException {
        try {
            LDAlarmClockRecord.LDAlarmIdEnum lDAlarmIdEnumFromValue = LDAlarmClockRecord.LDAlarmIdEnum.fromValue(message.getData().getInt(LDDeviceOperatorContentKey.KEY_GET_ALARM_PARAM_INDEX));
            LDAlarmClockRecord alarmClock = this.mLKLBandControllerRemote.getAlarmClock(lDAlarmIdEnumFromValue);
            if (alarmClock != null) {
                alarmClock.setIndex(lDAlarmIdEnumFromValue);
            }
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            Bundle data = messageObtain.getData();
            data.putParcelable(LDDeviceOperatorContentKey.KEY_GET_ALARM_RESULT, alarmClock);
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_ALARM_CLOCK;
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetRunningRecords(Message message) throws RemoteException {
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        ArrayList<LDRunningRecord> localRunningRecord = this.mLKLBandControllerRemote.getLocalRunningRecord();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(LDDeviceOperatorContentKey.KEY_GET_RUNNING_RECORDS, localRunningRecord);
        messageObtain.setData(bundle);
        messageObtain.what = 4217;
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doInnerCallRemind(Message message) {
        this.mLKLBandControllerRemote.setCallRemind(message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_SET_CALL_REMIND_PARAM));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doInnerSMSRemind(Message message) {
        this.mLKLBandControllerRemote.setSMSRemind(message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_SET_SMS_REMIND_PARAM));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doInnerSocialRemind(Message message) {
        this.mLKLBandControllerRemote.setSocialRemind(message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_SET_SOCIAL_REMIND_PARAM));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRead7816(Message message) throws RemoteException {
        try {
            byte[] sel7816 = this.mLKLBandControllerRemote.readSEL7816(message.getData().getByte(LDDeviceOperatorContentKey.KEY_REQUEST_READ_7816_PARAM_PAGE));
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_READ_7816;
            Bundle data = messageObtain.getData();
            data.putByteArray(LDDeviceOperatorContentKey.KEY_RESPONSE_READ_7816_RESULT, sel7816);
            messageObtain.setData(data);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doReconnect(Message message) throws Throwable {
        String string = message.getData().getString(LDDeviceOperatorContentKey.KEY_OPEN_ADDRESS);
        this.mBluetoothAddress = string;
        if (string == null) {
            Log.d(TAG, "Reconnect injected,ble address is null");
            return;
        }
        if (!this.reConnectFlag) {
            Log.d(TAG, "Reconnect injected,reConnectFlag is false");
            return;
        }
        if (!this.isConnecting) {
            if (this.isBleStateOn) {
                this.isConnecting = true;
                Log.d(TAG, "do reconnect " + this.mBluetoothAddress);
                this.mLKLBandControllerRemote.connectBand(this.mBluetoothAddress, 32, 1, new BandBtStateListener() { // from class: com.landicorp.android.band.services.LDDeviceOperatorServices.8
                    @Override // com.landicorp.android.band.interfaces.BandBtStateListener
                    public void onBTSwitchOff() {
                        LDDeviceOperatorServices.this.isConnecting = false;
                    }

                    @Override // com.landicorp.android.band.interfaces.BandBtStateListener
                    public void onBandDisconnect() {
                        LDDeviceOperatorServices.this.isConnecting = false;
                    }

                    @Override // com.landicorp.android.band.interfaces.BandBtStateListener
                    public void onBandReconnectFail() {
                        LDDeviceOperatorServices.this.isConnecting = false;
                    }

                    @Override // com.landicorp.android.band.interfaces.BandBtStateListener
                    public void onBandReconnectSucc() {
                        LDDeviceOperatorServices.this.isConnecting = false;
                    }

                    @Override // com.landicorp.android.band.interfaces.BandBtStateListener
                    public void onConnectBandFail() {
                        Log.e(LDDeviceOperatorServices.TAG, "onReConnectBandFail");
                        LDDeviceOperatorServices.this.isConnecting = false;
                        LDDeviceOperatorServices.this.mLDDevcieBLEResultSatate = LDDeviceBLEResultState.BLE_RESULT_STATE_RECONNECT_CONNECT_FAILED;
                        LDDeviceOperatorServices.this.doNoticeBLEState();
                        LDDeviceOperatorServices.this.requestReconnect(5000);
                    }

                    @Override // com.landicorp.android.band.interfaces.BandBtStateListener
                    public void onConnectBandSucc() {
                        Log.e(LDDeviceOperatorServices.TAG, "onReConnectBandSucc");
                        LDDeviceOperatorServices.this.isConnecting = false;
                        LDDeviceOperatorServices.this.reConnectFlag = true;
                        LDDeviceOperatorServices.this.mLDDevcieBLEResultSatate = LDDeviceBLEResultState.BLE_RESULT_STATE_RECONNECT_CONNECT_SUCCESS;
                        LDDeviceOperatorServices.this.mLDReconnectConfig.writeBLEDeviceAddress(LDDeviceOperatorServices.this.mBluetoothAddress);
                        LDDeviceOperatorServices.this.doNoticeBLEState();
                    }
                });
                return;
            }
            this.mLDDevcieBLEResultSatate = LDDeviceBLEResultState.BLE_RESULT_STATE_RECONNECT_CONNECT_FAILED;
            doNoticeBLEState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetAppData(Message message) throws RemoteException {
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        this.mLKLBandControllerRemote.setAppData(message.getData().getString(LDDeviceOperatorContentKey.KEY_GET_APPDATA));
        try {
            message.replyTo.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetBTSpeed(Message message) throws RemoteException {
        try {
            Bundle data = message.getData();
            byte b11 = data.getByte(LDDeviceOperatorContentKey.KEY_SET_BT_SPEED_PARAM);
            if (!data.getBoolean(LDDeviceOperatorContentKey.KEY_SET_BT_SPEED_AUTO_FLAG) || isAutoEnable) {
                this.mLKLBandControllerRemote.setBTSpeed(b11);
            }
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_BT_SPEED;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetBalanceRemind(Message message) throws RemoteException {
        try {
            byte[] byteArray = message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_SET_BALANCE_REMIND_PARAM);
            Messenger messenger = message.replyTo;
            this.mLKLBandControllerRemote.setBalanceRemind(byteArray);
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_BALANCE_REMIND;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetBatchNO(Message message) throws RemoteException {
        try {
            this.mLKLBandControllerRemote.setBatchNum(message.getData().getString(LDDeviceOperatorContentKey.KEY_SET_BATCH_NO_PARAM));
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_BATCH_NO;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetCallRemind(Message message) throws RemoteException {
        try {
            byte[] byteArray = message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_SET_CALL_REMIND_PARAM);
            Messenger messenger = message.replyTo;
            this.mLKLBandControllerRemote.setCallRemind(byteArray);
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_CALL_REMIND;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetMerchantName(Message message) throws RemoteException {
        try {
            this.mLKLBandControllerRemote.setMerchantName(message.getData().getString(LDDeviceOperatorContentKey.KEY_SET_MERCHANT_NAME_PARAM));
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_MERCHANT_NAME;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetPersonalInfo(Message message) throws RemoteException {
        try {
            Bundle data = message.getData();
            data.setClassLoader(LDPersonalInfo.class.getClassLoader());
            this.mLKLBandControllerRemote.setPersonalInfo((LDPersonalInfo) data.getParcelable(LDDeviceOperatorContentKey.KEY_SET_PERSONAL_INFO_PARAM));
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_PERSONAL_INFO;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetRemind(Message message) throws RemoteException {
        try {
            Bundle data = message.getData();
            data.setClassLoader(LDReminderSwitch.class.getClassLoader());
            LDReminderSwitch lDReminderSwitch = (LDReminderSwitch) data.getParcelable(LDDeviceOperatorContentKey.KEY_SET_REMIND_PARAM);
            Messenger messenger = message.replyTo;
            this.mLKLBandControllerRemote.setRemind(lDReminderSwitch);
            Message messageObtain = Message.obtain();
            messageObtain.what = 4118;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetSMSRemind(Message message) throws RemoteException {
        try {
            byte[] byteArray = message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_SET_SMS_REMIND_PARAM);
            Messenger messenger = message.replyTo;
            this.mLKLBandControllerRemote.setSMSRemind(byteArray);
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_SMS_REMIND;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetSittingRemind(Message message) throws RemoteException {
        try {
            LDLongSitReminder lDLongSitReminder = (LDLongSitReminder) message.getData().getParcelable(LDDeviceOperatorContentKey.KEY_SET_SITTING_REMIND_PARAM);
            Messenger messenger = message.replyTo;
            this.mLKLBandControllerRemote.setSittingRemind(lDLongSitReminder);
            Message messageObtain = Message.obtain();
            messageObtain.what = 4107;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetSportGoals(Message message) throws RemoteException {
        try {
            int i11 = message.getData().getInt(LDDeviceOperatorContentKey.KEY_SET_SPORT_GOALS_PARAM);
            Messenger messenger = message.replyTo;
            this.mLKLBandControllerRemote.setSportGoals(i11);
            Message messageObtain = Message.obtain();
            messageObtain.what = 4105;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetSysTime(Message message) throws RemoteException {
        try {
            Date date = (Date) message.getData().getSerializable(LDDeviceOperatorContentKey.KEY_SET_DATE_PARAM);
            Messenger messenger = message.replyTo;
            this.mLKLBandControllerRemote.setSysTime(date);
            Message messageObtain = Message.obtain();
            messageObtain.what = 4103;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doWrite7816(Message message) throws RemoteException {
        try {
            Bundle data = message.getData();
            boolean zWriteSEL7816 = this.mLKLBandControllerRemote.writeSEL7816(data.getByte(LDDeviceOperatorContentKey.KEY_REQUEST_WRITE_7816_PARAM_PAGE), data.getByteArray(LDDeviceOperatorContentKey.KEY_REQUEST_WRITE_7816_PARAM_DATA));
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_WRITE_7816;
            Bundle data2 = messageObtain.getData();
            data2.putBoolean(LDDeviceOperatorContentKey.KEY_RESPONSE_WRITE_7816_RESULT, zWriteSEL7816);
            messageObtain.setData(data2);
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doWriteBootLogoData(Message message) throws InterruptedException, IOException, RemoteException {
        try {
            this.mLKLBandControllerRemote.writeBootLogoData(message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_WRITE_BOOT_LOGO_DATA_PARAM));
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_WRITE_BOOT_LOGO_DATA;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doWriteBootLogoFile(Message message) throws Throwable {
        try {
            this.mLKLBandControllerRemote.writeBootLogoFile(message.getData().getString(LDDeviceOperatorContentKey.KEY_WRITE_BOOT_LOGO_FILE_PARAM));
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_WRITE_BOOT_LOGO_FILE;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doWriteCardScriptData(Message message) throws InterruptedException, IOException, RemoteException {
        try {
            this.mLKLBandControllerRemote.writeCardScriptData(message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_WRITE_CARD_SCRIPT_DATA_PARAM));
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_WRITE_CARD_SCRIPT_DATA;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doWriteCardScriptFile(Message message) throws Throwable {
        try {
            this.mLKLBandControllerRemote.writeCardScriptFile(message.getData().getString(LDDeviceOperatorContentKey.KEY_WRITE_CARD_SCRIPT_FILE_PARAM));
            Messenger messenger = message.replyTo;
            Message messageObtain = Message.obtain();
            messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_WRITE_CARD_SCRIPT_FILE;
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getHandCtrlLightTime(Message message) throws RemoteException {
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        int handUpCtrlLightTime = this.mLKLBandControllerRemote.getHandUpCtrlLightTime();
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_HANDUPCTRLLIGHTTIME;
        Bundle bundle = new Bundle();
        bundle.putInt(LDDeviceOperatorContentKey.KEY_GET_HANDUPCTRL_LIGHTTIME, handUpCtrlLightTime);
        messageObtain.setData(bundle);
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getTouchbackLightTime(Message message) throws RemoteException {
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        int touchBackLightTime = this.mLKLBandControllerRemote.getTouchBackLightTime();
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_GET_TOUCHBACK_LIGHTTIME;
        Bundle bundle = new Bundle();
        bundle.putInt(LDDeviceOperatorContentKey.KEY_TOUCHBACK_LIGHTTIME, touchBackLightTime);
        messageObtain.setData(bundle);
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    private void initBlueTooth() {
        boolean z11;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null && defaultAdapter.getState() == 12) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.isBleStateOn = z11;
        this.mLDDevcieBLEResultSatate = LDDeviceBLEResultState.BLE_RESULT_STATE_DISCONNECT;
        registBleListeners();
    }

    private boolean isNotificationEnabled() {
        String packageName = getPackageName();
        String string = Settings.Secure.getString(getContentResolver(), ENABLED_NOTIFICATION_LISTENERS);
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(Constants.COLON_SEPARATOR)) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                if (componentNameUnflattenFromString != null && TextUtils.equals(packageName, componentNameUnflattenFromString.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBtEventCBFlag(Message message) throws RemoteException {
        this.btEventCBflag = message.getData().getBoolean("bteventcbflag");
        try {
            message.replyTo.send(Message.obtain());
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayFlag(Message message) throws RemoteException {
        Bundle data = message.getData();
        data.setClassLoader(LDDisplayOptionSwitch.class.getClassLoader());
        this.mLKLBandControllerRemote.setDisplayOptionSwitch((LDDisplayOptionSwitch) data.getParcelable(LDDeviceOperatorContentKey.KEY_SET_DISPLAYFLAG));
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_DISPLAYFLAG;
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHandCtrl(Message message) throws RemoteException {
        this.mLKLBandControllerRemote.setHandUpCtrl(message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_SET_HANDUPCTRL));
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_HANDUPCTRL;
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHandCtrlLightTime(Message message) throws RemoteException {
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        this.mLKLBandControllerRemote.setHandUpCtrlLightTime(message.getData().getInt(LDDeviceOperatorContentKey.KEY_SET_HANDUPCTRL_LIGHTTIME));
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_HANDUPCTRLLIGHTTIME;
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNoonBreak(Message message) throws RemoteException {
        this.mLKLBandControllerRemote.setNoonBreak(message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_SET_NOONBREAK));
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_NOONBREAK;
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReconnectFlag(Message message) throws RemoteException {
        this.reConnectFlag = message.getData().getBoolean("reconnectFlag");
        try {
            message.replyTo.send(Message.obtain());
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSysDormantTime(Message message) throws RemoteException {
        int[] intArray = message.getData().getIntArray(LDDeviceOperatorContentKey.KEY_SET_SYSDORMANTTIME);
        if (intArray != null && intArray.length == 3) {
            this.mLKLBandControllerRemote.setSysDormantTime(intArray[0], intArray[1], intArray[2]);
        }
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_SYSDORMANTTIME;
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTouchbackLightTime(Message message) throws RemoteException {
        Message messageObtain = Message.obtain();
        Messenger messenger = message.replyTo;
        this.mLKLBandControllerRemote.setTouchBackLightTime(message.getData().getInt(LDDeviceOperatorContentKey.KEY_TOUCHBACK_LIGHTTIME));
        messageObtain.what = LDDeviceOperatorMessage.MSG_RESPONSE_SET_TOUCHBACK_LIGHTTIME;
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleNotificationListenerService() {
        PackageManager packageManager = getPackageManager();
        packageManager.setComponentEnabledSetting(new ComponentName(this, (Class<?>) LDNotificationCenterMonitorService.class), 2, 1);
        packageManager.setComponentEnabledSetting(new ComponentName(this, (Class<?>) LDNotificationCenterMonitorService.class), 1, 1);
    }

    public boolean isBleStateOn() {
        boolean z11;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null && defaultAdapter.getState() == 12) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.isBleStateOn = z11;
        return z11;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.e(TAG, "onCreate dev ver is 1.0.1");
        init();
        LDReconnectConfig lDReconnectConfigCreateInstance = LDReconnectConfig.createInstance(getApplicationContext());
        this.mLDReconnectConfig = lDReconnectConfigCreateInstance;
        String bLEDeviceAddress = lDReconnectConfigCreateInstance.readBLEDeviceAddress();
        if (bLEDeviceAddress != null) {
            this.mBluetoothAddress = bLEDeviceAddress;
            requestReconnect(1000);
        }
    }
}
