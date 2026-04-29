package com.landicorp.liu.comm.api;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.alipay.sdk.widget.C4504d;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.iflytek.cloud.SpeechConstant;
import com.landicorp.robert.comm.api.CalibrateParamCallback;
import com.landicorp.robert.comm.api.CommunicationCallBack;
import com.landicorp.robert.comm.api.CommunicationManagerBase;
import com.landicorp.robert.comm.api.DeviceInfo;
import com.landicorp.robert.comm.link.CommPackage;
import com.landicorp.robert.comm.link.IToolPack;
import com.landicorp.robert.comm.link.IToolPackContext;
import com.landicorp.robert.comm.link.IToolUnPack;
import com.landicorp.robert.comm.link.PackageTool;
import com.landicorp.robert.comm.link.SyncQueue;
import com.landicorp.robert.comm.setting.BleCommParam;
import com.landicorp.robert.comm.util.StringUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LEBluetoothManager extends CommunicationManagerBase {
    public static final int ERROR_BTLE_BE_CANCELING = -3;
    public static final int ERROR_BTLE_BLE_DISABLED = -6;
    public static final int ERROR_BTLE_CANCEL_FAIL = 13;
    public static final int ERROR_BTLE_CANCEL_NOT_NEED = -1;
    public static final int ERROR_BTLE_CANCEL_SUCCESS = 12;
    public static final int ERROR_BTLE_CONNECT_FAILURE = -1;
    public static final int ERROR_BTLE_DECODE_WAVE_FAIL = 3;
    public static final int ERROR_BTLE_DEVICE_DISCONNECTED = -4;
    public static final int ERROR_BTLE_DEVICE_NOT_OPEN = -2;
    public static final int ERROR_BTLE_DISCONNECTED = 20;
    public static final int ERROR_BTLE_ENABLE_FALURE = -2;
    public static final int ERROR_BTLE_EXCHANGE_NOT_COMPLETE = -1;
    public static final int ERROR_BTLE_EXCHANGE_STATE_ERROR = 11;
    public static final int ERROR_BTLE_INVALID_ARGUMENTS = -5;
    public static final int ERROR_BTLE_IN_SEARCHING = -1;
    public static final int ERROR_BTLE_MEMORY_NOT_ENOUGH = 4;
    public static final int ERROR_BTLE_NOT_SUPPORT = -4;
    public static final int ERROR_BTLE_READ_DATA_ERROR = 10;
    public static final int ERROR_BTLE_RELIABLE_TRAN_FAILURE = -3;
    public static final int ERROR_BTLE_SEARCH_ERROR = -3;
    public static final int ERROR_BTLE_SERVICE_ABNORMAL = -2;
    public static final int ERROR_BTLE_TIMEOUT = 5;
    public static final int ERROR_BTLE_UNKNOW_ERROR = 8;
    public static final int ERROR_BTLE_WRITE_DATA_ERROR = 9;
    public static final int ERROR_NONE = 0;
    private static final String PATH_RESOURCE_STRING = "com/landicorp/robert/comm/setting/BleCommParams.xml";
    protected static final String POSTFIX = "-0000-1000-8000-00805f9b34fb";
    protected static final String PREFIX = "0000";
    private static final String TAG_BLE_STRING = "ble";
    private static final String libVersion = "1.1.11.0713";
    protected static BluetoothAdapter mBluetoothAdapter = null;
    protected static android.bluetooth.BluetoothManager mBluetoothManager = null;
    protected static Context mContext = null;
    private static LEBluetoothManager mManagerInstance = null;
    private static final String m_tag = "LEBluetoothManager";
    protected static final UUID READ_UUID = UUID.fromString("49535343-1E4D-4BD9-BA61-23C647249616");
    protected static final UUID WRITE_UUID = UUID.fromString("49535343-8841-43F4-A8D4-ECBE34729BB3");
    protected static final UUID STANDARD_DESCRIPTION_UUID = uuidFromStr("2902");
    protected static final UUID SERVER_UUID = UUID.fromString("49535343-fe7d-4ae5-8fa9-9fafd205e455");
    protected static final UUID HEALTH_SERVER_UUID = UUID.fromString("444E414C-4933-4543-AE2E-F30CB91BB70D");
    protected static final UUID HEALTH_UUID = UUID.fromString("444E414C-4971-4B7B-BEC9-59537EC3FB9C");
    protected BleCommParam mBleParam = null;
    protected final Object mBTSwitchLock = new Object();
    protected final Object mBTConnectLock = new Object();
    protected final Object mBTWriteLock = new Object();
    protected boolean mBTWriteFlag = false;
    protected boolean mBTConnectFlag = false;
    protected boolean mReconnectFlag = false;
    protected boolean mBeConnectedState = false;
    protected boolean mParamSetFlag = false;
    protected int mReconnectNum = 5;
    protected int mConnectOuttime = 6;
    protected volatile boolean mIsSearching = false;
    protected Handler mScanTimerHandler = null;
    protected Runnable mScanRunnable = null;
    protected CommunicationManagerBase.CommunicationMode mCommMode = CommunicationManagerBase.CommunicationMode.MODE_DUPLEX;
    protected volatile WeakReference<CommunicationCallBack> mWeakRefCommCallback = new WeakReference<>(null);
    protected volatile boolean mIsOpened = false;
    protected volatile BluetoothGatt mBluetoothGatt = null;
    protected volatile BluetoothDevice mBluetoothDevice = null;
    protected volatile BluetoothGattService mBluetoothGattService = null;
    protected volatile BluetoothGattService mHealthGattService = null;
    protected volatile BluetoothGattCharacteristic mBluetoothGattReadCharacteristic = null;
    protected volatile BluetoothGattCharacteristic mHealthGattReadCharacteristic = null;
    protected volatile BluetoothGattDescriptor mBluetoothGattReadDescriptor = null;
    protected volatile BluetoothGattDescriptor mHealthGattReadDescriptor = null;
    protected volatile BluetoothGattCharacteristic mBluetoothGattWriteCharacteristic = null;
    protected Map<String, String> mSearchDeviceMap = new HashMap();
    protected HandlerThread mCallBackThread = null;
    protected HandlerThread mSendThread = null;
    protected CallBackHandler mCallBackHandler = null;
    protected SendHandler mSendHandler = null;
    protected RecvThread mRecvThread = null;
    protected SyncQueue<HandoutNotify> mHandoutNotifyQueue = new SyncQueue<>();
    protected SyncQueue<byte[]> mReadQueue = new SyncQueue<>();
    protected SyncQueue<byte[]> mHealthReadQueue = new SyncQueue<>();
    protected List<byte[]> mMessageList = new ArrayList();
    protected List<byte[]> mDataList = new ArrayList();
    protected Timer mExchangeTimer = null;
    protected byte[] mCurrentWriteBlock = new byte[0];
    protected boolean mDisconnected = false;
    protected WeakReference<CommunicationManagerBase.DeviceSearchListener> mWeakRefDeviceSearchLsn = new WeakReference<>(null);
    private volatile CommunicationState mCommState = CommunicationState.STATE_CLOSED;
    private final BroadcastReceiver sReceiver = new BroadcastReceiver() { // from class: com.landicorp.liu.comm.api.LEBluetoothManager.1
        @Override // android.content.BroadcastReceiver
        @SuppressLint({"NewApi"})
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            CommunicationManagerBase.DeviceSearchListener deviceSearchListener = LEBluetoothManager.this.mWeakRefDeviceSearchLsn.get();
            if ("android.bluetooth.device.action.FOUND".equals(action)) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                Log.w(LEBluetoothManager.m_tag, "find Device:" + bluetoothDevice.getName() + ",address:" + bluetoothDevice.getAddress());
                int i11 = Build.VERSION.SDK_INT;
                StringBuilder sb2 = new StringBuilder(" api level>=18,level=:");
                sb2.append(i11);
                Log.w(LEBluetoothManager.m_tag, sb2.toString());
                int type = bluetoothDevice.getType();
                Log.w(LEBluetoothManager.m_tag, " device type:" + type);
                if (type == 2 && !LEBluetoothManager.this.mSearchDeviceMap.containsKey(bluetoothDevice.getAddress()) && deviceSearchListener != null) {
                    DeviceInfo deviceInfo = new DeviceInfo();
                    deviceInfo.setDevChannel(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_VENDOR_RAW);
                    deviceInfo.setName(bluetoothDevice.getName());
                    deviceInfo.setIdentifier(bluetoothDevice.getAddress());
                    deviceSearchListener.discoverOneDevice(deviceInfo);
                    LEBluetoothManager.this.mSearchDeviceMap.put(bluetoothDevice.getAddress(), bluetoothDevice.getName());
                    return;
                }
                return;
            }
            if ("android.bluetooth.adapter.action.DISCOVERY_STARTED".equals(action)) {
                Log.w(LEBluetoothManager.m_tag, "start search!");
                return;
            }
            if ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                Log.w(LEBluetoothManager.m_tag, "BluetoothAdapter.ACTION_DISCOVERY_FINISHED!");
                if (deviceSearchListener != null) {
                    Log.w(LEBluetoothManager.m_tag, "complete search!");
                    deviceSearchListener.discoverComplete();
                }
            }
        }
    };
    protected BluetoothAdapter.LeScanCallback mLeScanCallback = new BluetoothAdapter.LeScanCallback() { // from class: com.landicorp.liu.comm.api.LEBluetoothManager.2
        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public void onLeScan(BluetoothDevice bluetoothDevice, int i11, byte[] bArr) {
            Map<String, String> map = LEBluetoothManager.this.mSearchDeviceMap;
            if (map == null || map.containsKey(bluetoothDevice.getAddress())) {
                return;
            }
            LEBluetoothManager.this.mSearchDeviceMap.put(bluetoothDevice.getAddress(), bluetoothDevice.getName());
            DeviceInfo deviceInfo = new DeviceInfo();
            deviceInfo.setDevChannel(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_VENDOR_RAW);
            deviceInfo.setName(bluetoothDevice.getName());
            deviceInfo.setIdentifier(bluetoothDevice.getAddress());
            deviceInfo.setRSSI(i11);
            deviceInfo.setScanRecord(bArr);
            CommunicationManagerBase.DeviceSearchListener deviceSearchListener = LEBluetoothManager.this.mWeakRefDeviceSearchLsn.get();
            if (deviceSearchListener != null) {
                Log.i(LEBluetoothManager.m_tag, "Name = " + bluetoothDevice.getName() + " address = " + bluetoothDevice.getAddress() + " rssi = " + i11 + " scanRecord = " + StringUtil.byte2HexStr(bArr));
                deviceSearchListener.discoverOneDevice(deviceInfo);
            }
        }
    };
    protected final BluetoothGattCallback mGattCallback = new BluetoothGattCallback_0();
    protected final BroadcastReceiver mBluetoothStatusReceiver = new BroadcastReceiver() { // from class: com.landicorp.liu.comm.api.LEBluetoothManager.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", Integer.MIN_VALUE);
                synchronized (LEBluetoothManager.this.mBTSwitchLock) {
                    try {
                        switch (intExtra) {
                            case 10:
                                Log.i(LEBluetoothManager.m_tag, "BT STATE_OFF");
                                LEBluetoothManager.this.mBTSwitchLock.notify();
                                break;
                            case 11:
                            case 13:
                                break;
                            case 12:
                                Log.i(LEBluetoothManager.m_tag, "BT STATE_ON");
                                LEBluetoothManager.this.mBTSwitchLock.notify();
                                break;
                            default:
                                Log.e(LEBluetoothManager.m_tag, "[XXX]mBluetoothStatusReceiver: default error :" + intExtra);
                                LEBluetoothManager.this.mBTSwitchLock.notify();
                                break;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class BluetoothGattCallback_0 extends BluetoothGattCallback {
        public BluetoothGattCallback_0() {
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i11) {
            Log.i(LEBluetoothManager.m_tag, "onCharacteristicWrite...");
            synchronized (LEBluetoothManager.this.mBTWriteLock) {
                try {
                    if (bluetoothGattCharacteristic.getUuid().equals(LEBluetoothManager.WRITE_UUID)) {
                        Log.i(LEBluetoothManager.m_tag, "onCharacteristicWrite...write operator...");
                        if (i11 == 0 && bluetoothGattCharacteristic.getValue().equals(LEBluetoothManager.this.mCurrentWriteBlock)) {
                            Log.i(LEBluetoothManager.m_tag, "onCharacteristicWrite success... 1");
                            LEBluetoothManager.this.mBTWriteFlag = true;
                        } else {
                            Log.e(LEBluetoothManager.m_tag, "onCharacteristicWrite failure... 1");
                            LEBluetoothManager.this.mBTWriteFlag = false;
                        }
                        LEBluetoothManager.this.mBTWriteLock.notify();
                    } else {
                        Log.w(LEBluetoothManager.m_tag, "onCharacteristicWrite..." + bluetoothGattCharacteristic.getUuid() + ",status=" + i11);
                        if (i11 == 0) {
                            Log.i(LEBluetoothManager.m_tag, "onCharacteristicWrite success... 2");
                        } else {
                            Log.e(LEBluetoothManager.m_tag, "onCharacteristicWrite failure... 2");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i11, int i12) {
            synchronized (LEBluetoothManager.this.mBTConnectLock) {
                try {
                    Log.i(LEBluetoothManager.m_tag, "onConnectionStateChange newState=" + i12 + ", status=" + i11 + ", gatt=" + bluetoothGatt);
                    if (LEBluetoothManager.this.mIsOpened && i12 == 0) {
                        Log.i(LEBluetoothManager.m_tag, "connection loss...");
                        LEBluetoothManager lEBluetoothManager = LEBluetoothManager.this;
                        lEBluetoothManager.mBeConnectedState = false;
                        lEBluetoothManager.mDisconnected = true;
                        lEBluetoothManager.closeResource();
                        new Thread() { // from class: com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0.1
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (LEBluetoothManager.this.mWeakRefCommCallback == null || LEBluetoothManager.this.mWeakRefCommCallback.get() == null) {
                                    return;
                                }
                                LEBluetoothManager.this.mWeakRefCommCallback.get().onError(20, "Remote device connection loss.");
                            }
                        }.start();
                        return;
                    }
                    if (i11 != 0) {
                        Log.d(LEBluetoothManager.m_tag, "Reconnect...");
                        LEBluetoothManager lEBluetoothManager2 = LEBluetoothManager.this;
                        lEBluetoothManager2.mReconnectFlag = true;
                        if (i12 == 2) {
                            lEBluetoothManager2.mBeConnectedState = true;
                        } else if (i12 == 0) {
                            lEBluetoothManager2.mBeConnectedState = false;
                        }
                        lEBluetoothManager2.mBTConnectLock.notify();
                    } else if (i12 == 2) {
                        if (LEBluetoothManager.this.mBeConnectedState) {
                            return;
                        }
                        if (bluetoothGatt == null) {
                            Log.e(LEBluetoothManager.m_tag, "gatt is null!");
                            return;
                        }
                        Log.i(LEBluetoothManager.m_tag, "onConnectionState connected...");
                        LEBluetoothManager.this.mBeConnectedState = true;
                        if (!bluetoothGatt.discoverServices()) {
                            Log.e(LEBluetoothManager.m_tag, "[XXX]discoverServices failure.");
                            LEBluetoothManager lEBluetoothManager3 = LEBluetoothManager.this;
                            lEBluetoothManager3.mBTConnectFlag = false;
                            lEBluetoothManager3.mReconnectFlag = true;
                            lEBluetoothManager3.mBTConnectLock.notify();
                        }
                        Log.i(LEBluetoothManager.m_tag, "discoverServices...");
                    } else if (i12 == 0) {
                        Log.i(LEBluetoothManager.m_tag, "onConnectionState disconnected...");
                        LEBluetoothManager lEBluetoothManager4 = LEBluetoothManager.this;
                        lEBluetoothManager4.mBeConnectedState = false;
                        lEBluetoothManager4.mDisconnected = true;
                        lEBluetoothManager4.mIsOpened = false;
                        LEBluetoothManager lEBluetoothManager5 = LEBluetoothManager.this;
                        lEBluetoothManager5.mBTConnectFlag = false;
                        lEBluetoothManager5.mReconnectFlag = true;
                        lEBluetoothManager5.mBTConnectLock.notify();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i11) {
            Log.d(LEBluetoothManager.m_tag, "onDescriptorWrite status:" + i11);
            synchronized (LEBluetoothManager.this.mBTConnectLock) {
                try {
                    if (i11 == 0) {
                        Log.i(LEBluetoothManager.m_tag, "onDescriptorWrite success.");
                        LEBluetoothManager lEBluetoothManager = LEBluetoothManager.this;
                        lEBluetoothManager.mBTConnectFlag = true;
                        lEBluetoothManager.mReconnectFlag = false;
                    } else {
                        Log.e(LEBluetoothManager.m_tag, "[XXX]onDescriptorWrite failure.");
                        LEBluetoothManager lEBluetoothManager2 = LEBluetoothManager.this;
                        lEBluetoothManager2.mBTConnectFlag = false;
                        lEBluetoothManager2.mReconnectFlag = true;
                    }
                    LEBluetoothManager.this.mBTConnectLock.notify();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i11) {
            Log.i(LEBluetoothManager.m_tag, "onReliableWriteCompleted...");
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i11) {
            synchronized (LEBluetoothManager.this.mBTConnectLock) {
                try {
                    Log.i(LEBluetoothManager.m_tag, "onServicesDiscovered.");
                    if (i11 == 0) {
                        LEBluetoothManager lEBluetoothManager = LEBluetoothManager.this;
                        UUID uuid = LEBluetoothManager.SERVER_UUID;
                        lEBluetoothManager.mBluetoothGattService = bluetoothGatt.getService(uuid);
                        if (LEBluetoothManager.this.mBluetoothGattService == null) {
                            Log.e(LEBluetoothManager.m_tag, "[XXX] no this server UUID." + uuid);
                            LEBluetoothManager lEBluetoothManager2 = LEBluetoothManager.this;
                            lEBluetoothManager2.mBTConnectFlag = false;
                            lEBluetoothManager2.mReconnectFlag = true;
                            lEBluetoothManager2.mBTConnectLock.notify();
                        } else {
                            Log.i(LEBluetoothManager.m_tag, "getService success.");
                            LEBluetoothManager lEBluetoothManager3 = LEBluetoothManager.this;
                            BluetoothGattService bluetoothGattService = lEBluetoothManager3.mBluetoothGattService;
                            UUID uuid2 = LEBluetoothManager.READ_UUID;
                            lEBluetoothManager3.mBluetoothGattReadCharacteristic = bluetoothGattService.getCharacteristic(uuid2);
                            if (LEBluetoothManager.this.mBluetoothGattReadCharacteristic == null) {
                                Log.e(LEBluetoothManager.m_tag, "[XXX] no this characteristic UUID:" + uuid2);
                                LEBluetoothManager lEBluetoothManager4 = LEBluetoothManager.this;
                                lEBluetoothManager4.mBTConnectFlag = false;
                                lEBluetoothManager4.mReconnectFlag = true;
                                lEBluetoothManager4.mBTConnectLock.notify();
                            } else {
                                LEBluetoothManager lEBluetoothManager5 = LEBluetoothManager.this;
                                BluetoothGattCharacteristic bluetoothGattCharacteristic = lEBluetoothManager5.mBluetoothGattReadCharacteristic;
                                UUID uuid3 = LEBluetoothManager.STANDARD_DESCRIPTION_UUID;
                                lEBluetoothManager5.mBluetoothGattReadDescriptor = bluetoothGattCharacteristic.getDescriptor(uuid3);
                                if (LEBluetoothManager.this.mBluetoothGattReadDescriptor == null) {
                                    Log.e(LEBluetoothManager.m_tag, "[XXX] no this descriptor:" + uuid3);
                                    LEBluetoothManager lEBluetoothManager6 = LEBluetoothManager.this;
                                    lEBluetoothManager6.mBTConnectFlag = false;
                                    lEBluetoothManager6.mReconnectFlag = true;
                                    lEBluetoothManager6.mBTConnectLock.notify();
                                } else {
                                    Log.i(LEBluetoothManager.m_tag, "getCharacteristic success.");
                                    if (bluetoothGatt.setCharacteristicNotification(LEBluetoothManager.this.mBluetoothGattReadCharacteristic, true) && LEBluetoothManager.this.mBluetoothGattReadDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE) && bluetoothGatt.writeDescriptor(LEBluetoothManager.this.mBluetoothGattReadDescriptor)) {
                                        Log.i(LEBluetoothManager.m_tag, "setCharacteristicNotification success.");
                                    } else {
                                        Log.e(LEBluetoothManager.m_tag, "[XXX] read characteristic enable failure." + uuid2);
                                        LEBluetoothManager lEBluetoothManager7 = LEBluetoothManager.this;
                                        lEBluetoothManager7.mBTConnectFlag = false;
                                        lEBluetoothManager7.mReconnectFlag = true;
                                        lEBluetoothManager7.mBTConnectLock.notify();
                                    }
                                }
                            }
                        }
                    } else {
                        Log.e(LEBluetoothManager.m_tag, "onServicesDiscovered failure.");
                        LEBluetoothManager lEBluetoothManager8 = LEBluetoothManager.this;
                        lEBluetoothManager8.mBTConnectFlag = false;
                        lEBluetoothManager8.mReconnectFlag = true;
                        lEBluetoothManager8.mBTConnectLock.notify();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            if (bluetoothGattCharacteristic.getUuid().equals(LEBluetoothManager.READ_UUID)) {
                Log.i(LEBluetoothManager.m_tag, "onCharacteristicChanged len:" + bluetoothGattCharacteristic.getValue().length);
                LEBluetoothManager.this.mReadQueue.increase(bluetoothGattCharacteristic.getValue());
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i11) {
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i11) {
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i11, int i12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class CallBackHandler extends Handler {
        public static final int CALLBACK_ON_ERROR = 5;
        public static final int CALLBACK_ON_HEALTH = 6;
        public static final int CALLBACK_ON_PROGRESS = 2;
        public static final int CALLBACK_ON_RECEIVE = 3;
        public static final int CALLBACK_ON_SENDOK = 1;
        public static final int CALLBACK_ON_TIMEOUT = 4;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public class CallBackParams {

            /* renamed from: cb */
            public CommunicationCallBack f108352cb;
            public byte[] data = null;
            public int code = 0;
            public String details = null;

            public CallBackParams(CommunicationCallBack communicationCallBack) {
                this.f108352cb = communicationCallBack;
            }
        }

        public CallBackHandler(Looper looper) {
            super(looper);
        }

        public void PostMessageForError(int i11, String str, CommunicationCallBack communicationCallBack) {
            CallBackParams callBackParams = new CallBackParams(communicationCallBack);
            callBackParams.code = i11;
            callBackParams.details = str;
            obtainMessage(5, callBackParams).sendToTarget();
        }

        public void PostMessageForHealthData(byte[] bArr, CommunicationCallBack communicationCallBack) {
            CallBackParams callBackParams = new CallBackParams(communicationCallBack);
            callBackParams.data = bArr;
            obtainMessage(6, callBackParams).sendToTarget();
        }

        public void PostMessageForProgress(byte[] bArr, CommunicationCallBack communicationCallBack) {
            CallBackParams callBackParams = new CallBackParams(communicationCallBack);
            callBackParams.data = bArr;
            obtainMessage(2, callBackParams).sendToTarget();
        }

        public void PostMessageForReceive(byte[] bArr, CommunicationCallBack communicationCallBack) {
            CallBackParams callBackParams = new CallBackParams(communicationCallBack);
            callBackParams.data = bArr;
            obtainMessage(3, callBackParams).sendToTarget();
        }

        public void PostMessageForSendOK(CommunicationCallBack communicationCallBack) {
            obtainMessage(1, new CallBackParams(communicationCallBack)).sendToTarget();
        }

        public void PostMessageForTimeout(CommunicationCallBack communicationCallBack) {
            obtainMessage(4, new CallBackParams(communicationCallBack)).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            Log.i(LEBluetoothManager.m_tag, "handleMessage:" + message.what);
            CallBackParams callBackParams = (CallBackParams) message.obj;
            if (callBackParams == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            CommunicationCallBack communicationCallBack = callBackParams.f108352cb;
            if (communicationCallBack == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            switch (message.what) {
                case 1:
                    communicationCallBack.onSendOK();
                    break;
                case 2:
                    communicationCallBack.onProgress(callBackParams.data);
                    break;
                case 3:
                    communicationCallBack.onReceive(callBackParams.data);
                    break;
                case 4:
                    communicationCallBack.onTimeout();
                    break;
                case 5:
                    communicationCallBack.onError(callBackParams.code, callBackParams.details);
                    break;
                case 6:
                    communicationCallBack.onHealthDataChange(callBackParams.data);
                    break;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CommunicationState {
        STATE_CLOSED,
        STATE_OPENING,
        STATE_IDLE,
        STATE_SENDING,
        STATE_RECVING,
        STATE_CANCELING,
        STATE_CLOSING;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static CommunicationState[] valuesCustom() {
            CommunicationState[] communicationStateArrValuesCustom = values();
            int length = communicationStateArrValuesCustom.length;
            CommunicationState[] communicationStateArr = new CommunicationState[length];
            System.arraycopy(communicationStateArrValuesCustom, 0, communicationStateArr, 0, length);
            return communicationStateArr;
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
    public class RecvThread extends Thread {
        protected static final long PACK_WAIT_ALWAYSE = 0;
        private final int iEachPackInterval;
        protected PackageTool mPackageTool;
        protected IToolPack mToolPack;
        protected IToolPackContext mToolPackContext;
        protected IToolUnPack mToolUnPack;
        protected IToolPackContext mToolUnPackContext;
        private int parseBodySize;
        private byte[] parseBuffer;
        private int parseBufferSize;
        private int parseByteCount;
        private Date parseLastTime;
        protected boolean mExit = false;
        protected boolean mIsFirst = true;
        protected PackageTool mUnPackageTool = new PackageTool();

        public void Exit() {
            this.mExit = true;
            interrupt();
        }

        public void resetParseArgument() {
            this.parseBodySize = 0;
            this.parseByteCount = 0;
        }

        public RecvThread() {
            PackageTool packageTool = new PackageTool();
            this.mPackageTool = packageTool;
            PackageTool packageTool2 = this.mUnPackageTool;
            this.mToolUnPack = packageTool2;
            this.mToolUnPackContext = packageTool2;
            this.mToolPack = packageTool;
            this.mToolPackContext = packageTool;
            this.parseBufferSize = 8192;
            this.parseBuffer = new byte[8192];
            this.parseByteCount = 0;
            this.parseBodySize = 0;
            this.parseLastTime = new Date();
            this.iEachPackInterval = 2000;
        }

        public void SendDataWithoutACK(byte b11, short s11, byte[] bArr) {
            Log.i(LEBluetoothManager.m_tag, "RecvThread SendDataWithoutACK [" + ((int) b11) + "][" + ((int) s11) + "]");
            this.mToolPackContext.ResetContext();
            this.mToolPackContext.SetPackSize(32767);
            this.mToolPackContext.SetPackNum(s11);
            this.mToolPack.PackData(b11, bArr);
            if (LEBluetoothManager.this.WriteData(this.mToolPack.GetPackByIndex(0).getPackData()) != 0) {
                Log.e(LEBluetoothManager.m_tag, "[XXX]SendDataWithoutACK WriteData Failure.");
            }
        }

        public boolean parseDataTimeout() {
            long time = new Date().getTime() - this.parseLastTime.getTime();
            this.parseLastTime = new Date();
            return time > C23470c.f86893b;
        }

        public byte[] GetDataFromDecodeQueue(byte[] bArr) {
            if (parseDataTimeout()) {
                Log.d(LEBluetoothManager.m_tag, "parseDataTimeout...");
                resetParseArgument();
            }
            byte[] bArr2 = null;
            if (bArr == null || bArr.length == 0) {
                return null;
            }
            int length = bArr.length;
            int i11 = 0;
            while (i11 < length) {
                int i12 = this.parseByteCount;
                if (i12 == 0) {
                    int i13 = i11 + 1;
                    if (2 == bArr[i11]) {
                        Log.d(LEBluetoothManager.m_tag, "Parse pack begin...");
                        byte[] bArr3 = this.parseBuffer;
                        int i14 = this.parseByteCount;
                        this.parseByteCount = i14 + 1;
                        bArr3[i14] = 2;
                    }
                    i11 = i13;
                } else {
                    byte[] bArr4 = this.parseBuffer;
                    if (i12 >= bArr4.length) {
                        Log.e(LEBluetoothManager.m_tag, "data parse error??? data is too long.");
                        resetParseArgument();
                    } else {
                        int i15 = i11 + 1;
                        byte b11 = bArr[i11];
                        if (i12 == 5) {
                            this.parseByteCount = i12 + 1;
                            bArr4[i12] = b11;
                            this.parseBodySize = ((bArr4[4] << 8) & 65280) | (bArr4[5] & 255);
                            Log.d(LEBluetoothManager.m_tag, "Pack size:" + this.parseBodySize);
                        } else {
                            this.parseByteCount = i12 + 1;
                            bArr4[i12] = b11;
                        }
                        int i16 = this.parseBodySize + 8;
                        int i17 = this.parseByteCount;
                        if (i16 == i17) {
                            byte[] bArr5 = this.parseBuffer;
                            if (bArr5[i17 - 1] == 3) {
                                bArr2 = new byte[i17];
                                System.arraycopy(bArr5, 0, bArr2, 0, i17);
                                Log.d(LEBluetoothManager.m_tag, "Parse pack end...");
                            }
                            resetParseArgument();
                            return bArr2;
                        }
                        i11 = i15;
                    }
                }
            }
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            short s11 = 0;
            do {
                Log.d(LEBluetoothManager.m_tag, "begin decrease");
                byte[] bArrGetDataFromDecodeQueue = GetDataFromDecodeQueue(LEBluetoothManager.this.mReadQueue.decrease());
                if (bArrGetDataFromDecodeQueue != null) {
                    CommPackage commPackage = new CommPackage(bArrGetDataFromDecodeQueue);
                    Log.d(LEBluetoothManager.m_tag, "SetPackNum");
                    if (this.mIsFirst) {
                        this.mToolUnPackContext.SetPackNum((short) (s11 - 1));
                    }
                    Log.d(LEBluetoothManager.m_tag, "Begin Add Pack");
                    int iAddPack = this.mToolUnPack.AddPack(commPackage);
                    byte frameType = commPackage.getFrameType();
                    short frameNumber = commPackage.getFrameNumber();
                    commPackage.getFrameData();
                    commPackage.getFrameLength();
                    Log.d(LEBluetoothManager.m_tag, "Add Pack result:" + iAddPack);
                    if (iAddPack == 0) {
                        this.mIsFirst = false;
                        byte[] bArrUnPackData = this.mToolUnPack.UnPackData();
                        Log.i(LEBluetoothManager.m_tag, "RecvThread - FRAME_SUCCESS - " + ((int) frameType));
                        if (frameType == 65 || frameType == 78 || frameType == 67) {
                            LEBluetoothManager lEBluetoothManager = LEBluetoothManager.this;
                            lEBluetoothManager.mHandoutNotifyQueue.increase(lEBluetoothManager.new HandoutNotify(0, frameType, frameNumber, bArrUnPackData));
                        }
                        if (frameType == 77) {
                            LEBluetoothManager.this.onMessage(bArrUnPackData);
                        } else if (frameType == 68) {
                            SendDataWithoutACK((byte) 65, (short) (frameNumber + 1), null);
                            LEBluetoothManager.this.onData(bArrUnPackData);
                        } else {
                            Log.i(LEBluetoothManager.m_tag, "RecvThread - FRAME_SUCCESS - ??? " + ((int) frameType));
                        }
                    } else if (-10 != iAddPack && -11 != iAddPack) {
                        StringBuilder sb2 = new StringBuilder("RecvThread - FRAME_FAIL ");
                        sb2.append(iAddPack);
                        sb2.append(" and SEND NAK ");
                        int i11 = frameNumber + 1;
                        sb2.append(i11);
                        Log.i(LEBluetoothManager.m_tag, sb2.toString());
                        if (commPackage.getFrameType() == 68) {
                            SendDataWithoutACK((byte) 78, (short) i11, null);
                        }
                    } else {
                        Log.i(LEBluetoothManager.m_tag, "RecvThread - FRAME_NOT_OVER or REPEAT " + iAddPack);
                        if (commPackage.getFrameType() == 68) {
                            SendDataWithoutACK((byte) 65, (short) (frameNumber + 1), null);
                        }
                    }
                    s11 = frameNumber;
                }
            } while (!this.mExit);
            LEBluetoothManager lEBluetoothManager2 = LEBluetoothManager.this;
            lEBluetoothManager2.mHandoutNotifyQueue.increase(lEBluetoothManager2.new HandoutNotify(3, -1, -1, null));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class SendHandler extends Handler {
        protected static final int ACK_WAIT_TIME = 3000;
        protected static final short PACK_NUM_ADD = 8;
        protected boolean mExit;
        protected short mPackNum;
        protected PackageTool mPackTool;
        protected Random mRandom;
        protected IToolPackContext mToolContext;
        protected IToolPack mToolPack;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public void Exit() {
            this.mExit = true;
            getLooper().getThread().interrupt();
            LEBluetoothManager lEBluetoothManager = LEBluetoothManager.this;
            lEBluetoothManager.mHandoutNotifyQueue.increase(lEBluetoothManager.new HandoutNotify(3, -1, -1, null));
            Log.i(LEBluetoothManager.m_tag, "curThreadID = " + getLooper().getThread().getId() + " name:" + getLooper().getThread().getName());
        }

        public SendHandler(Looper looper) {
            super(looper);
            this.mExit = false;
            Random random = new Random(32767L);
            this.mRandom = random;
            this.mPackNum = (short) (random.nextInt() % 32767);
            PackageTool packageTool = new PackageTool();
            this.mPackTool = packageTool;
            this.mToolPack = packageTool;
            this.mToolContext = packageTool;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            if (this.mExit) {
                Log.i(LEBluetoothManager.m_tag, "SendHandler - mExit is true,return and loss all msgs");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            byte[] bArr = (byte[]) message.obj;
            int i11 = message.what;
            if (i11 != 67 && i11 != 68) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            byte b11 = (byte) i11;
            this.mToolContext.ResetContext();
            this.mToolContext.SetPackSize(32767);
            this.mToolContext.SetPackNum(this.mPackNum);
            this.mToolPack.PackData(b11, bArr);
            this.mPackNum = (short) (this.mToolContext.GetPackNum() + 8);
            for (int i12 = 0; i12 < 3; i12++) {
                LEBluetoothManager.this.mHandoutNotifyQueue.clear();
                Log.i(LEBluetoothManager.m_tag, "SendHandler - send frame data :" + StringUtil.byte2HexStr(this.mToolPack.GetPackByIndex(0).getPackData(), true));
                int iWriteData = LEBluetoothManager.this.WriteData(this.mToolPack.GetPackByIndex(0).getPackData());
                if (iWriteData != 0) {
                    if (iWriteData == -1) {
                        Log.e(LEBluetoothManager.m_tag, "WriteData to Characteristics failure. Param error!");
                        LEBluetoothManager.this.onError(9, "Write Data error. Param error!");
                    } else if (iWriteData == -2) {
                        Log.e(LEBluetoothManager.m_tag, "WriteData to Characteristics failure. BluetoothGattWriteCharacteristic error!");
                        LEBluetoothManager.this.onError(9, "Write Data error. BluetoothGattWriteCharacteristic error!");
                    } else if (iWriteData == -3) {
                        Log.e(LEBluetoothManager.m_tag, "WriteData to Characteristics failure. WriteCharacteristic method error!");
                        LEBluetoothManager.this.onError(9, "Write Data error. WriteCharacteristic method error!");
                    } else if (iWriteData == -4) {
                        Log.e(LEBluetoothManager.m_tag, "WriteData to Characteristics failure. WriteCharacteristic exception!");
                        LEBluetoothManager.this.onError(9, "Write Data error. WriteCharacteristic exception!");
                    } else if (iWriteData == -5) {
                        Log.e(LEBluetoothManager.m_tag, "WriteData to Characteristics failure.");
                        LEBluetoothManager.this.onError(9, "Write Data error.");
                    } else if (iWriteData == -6) {
                        Log.e(LEBluetoothManager.m_tag, "WriteData to Characteristics failure. BeginReliableWrite error!");
                        LEBluetoothManager.this.onError(9, "Write Data error. BeginReliableWrite error!");
                    } else if (iWriteData == -7) {
                        Log.e(LEBluetoothManager.m_tag, "WriteData to Characteristics failure. ExecuteReliableWrite error!");
                        LEBluetoothManager.this.onError(9, "Write Data error. ExecuteReliableWrite error!");
                    } else if (iWriteData == -8) {
                        Log.e(LEBluetoothManager.m_tag, "WriteData to Characteristics failure. Creadit zero timeout!");
                        LEBluetoothManager.this.onError(9, "Write Data error. Creadit zero timeout!");
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                Log.e(LEBluetoothManager.m_tag, "SendHandler - packtype: " + ((int) b11));
                Log.e(LEBluetoothManager.m_tag, "SendHandler - data frame.");
                HandoutNotify handoutNotifyDecrease = LEBluetoothManager.this.mHandoutNotifyQueue.decrease(3000L);
                if (this.mExit) {
                    Log.w(LEBluetoothManager.m_tag, "SendHandler - mExit is true,return");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (handoutNotifyDecrease != null) {
                    Log.w(LEBluetoothManager.m_tag, "SendHandler - hrd is not null");
                    if (handoutNotifyDecrease.GetRequest() == 3) {
                        Log.w(LEBluetoothManager.m_tag, "SendHandler - HanoutNotify.REQ_EXIT");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (handoutNotifyDecrease.GetRequest() == 0) {
                        Log.w(LEBluetoothManager.m_tag, "SendHandler - HanoutNotify.REQ_SUCC");
                        if (b11 == 68 && handoutNotifyDecrease.GetPackType() == 65 && handoutNotifyDecrease.GetPackNum() == ((short) (this.mToolPack.GetPackByIndex(0).getFrameNumber() + 1))) {
                            Log.i(LEBluetoothManager.m_tag, "SendHandler - HanoutNotify.REQ_SUCC recv ACK");
                            LEBluetoothManager.this.onSend();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        } else {
                            if (b11 == 67 && b11 == handoutNotifyDecrease.GetPackType()) {
                                Log.i(LEBluetoothManager.m_tag, "SendHandler - HanoutNotify.REQ_SUCC recv " + ((int) b11));
                                LEBluetoothManager.this.onError(12, "cancel successs.");
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            Log.i(LEBluetoothManager.m_tag, "SendHandler - HanoutNotify error ");
                        }
                    } else {
                        Log.e(LEBluetoothManager.m_tag, "SendHandler - HanoutNotify.FAIL");
                    }
                } else {
                    Log.w(LEBluetoothManager.m_tag, "SendHandler - hrd is null! No:" + ((int) this.mToolPack.GetPackByIndex(0).getFrameNumber()));
                    if (this.mExit) {
                        Log.i(LEBluetoothManager.m_tag, "SendHandler - mHandoutNotifyQueue.decrease null but mExit = true");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    Log.i(LEBluetoothManager.m_tag, "SendHandler - mHandoutNotifyQueue.decrease null but mExit = false");
                }
            }
            Log.e(LEBluetoothManager.m_tag, "[XXX]write data failure...");
            LEBluetoothManager.this.onError(9, "Write Data error. No ack returns.");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public static synchronized LEBluetoothManager getInstance(Context context) {
        Log.i(m_tag, "landi android SDK version=1.1.11.0713");
        LEBluetoothManager lEBluetoothManager = mManagerInstance;
        if (lEBluetoothManager != null) {
            return lEBluetoothManager;
        }
        if (context == null) {
            return null;
        }
        LEBluetoothManager lEBluetoothManager2 = new LEBluetoothManager(context);
        mManagerInstance = lEBluetoothManager2;
        return lEBluetoothManager2;
    }

    public boolean ConnectToRemoteDevice(String str) {
        try {
            Log.i(m_tag, "connectGatt() --- mac:" + str);
            this.mBluetoothDevice = mBluetoothAdapter.getRemoteDevice(str);
            this.mBluetoothGatt = this.mBluetoothDevice.connectGatt(mContext, false, this.mGattCallback);
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public synchronized void Send(byte b11, byte[] bArr) {
        try {
            if (this.mIsOpened) {
                for (byte b12 : CommPackage.COMMPACKTYPE) {
                    if (b12 == b11 && b12 != 65 && b12 != 78) {
                        this.mSendHandler.obtainMessage(b11, bArr != null ? (byte[]) bArr.clone() : null).sendToTarget();
                        return;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void SendNow(byte b11, byte[] bArr) {
        flushForSend();
        Send(b11, bArr);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public boolean calibrateCommParameter(String str, CalibrateParamCallback calibrateParamCallback) {
        return false;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int cancelExchange() {
        if (!this.mIsOpened) {
            return -2;
        }
        if (CommunicationManagerBase.CommunicationMode.MODE_DUPLEX != this.mCommMode && CommunicationState.STATE_CANCELING == this.mCommState) {
            return -3;
        }
        cancelExchangeTimer();
        this.mCommState = CommunicationState.STATE_CANCELING;
        SendNow((byte) 67, null);
        launchExchangeTimer(new TimerTask() { // from class: com.landicorp.liu.comm.api.LEBluetoothManager.5
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                synchronized (LEBluetoothManager.this) {
                    try {
                        CommunicationManagerBase.CommunicationMode communicationMode = CommunicationManagerBase.CommunicationMode.MODE_DUPLEX;
                        LEBluetoothManager lEBluetoothManager = LEBluetoothManager.this;
                        if (communicationMode != lEBluetoothManager.mCommMode && CommunicationState.STATE_CANCELING == lEBluetoothManager.mCommState) {
                            LEBluetoothManager.this.flushForSend();
                            LEBluetoothManager lEBluetoothManager2 = LEBluetoothManager.this;
                            if (lEBluetoothManager2.mCallBackHandler != null) {
                                lEBluetoothManager2.onError(13, "cancel failure.");
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }, 6000L);
        return 0;
    }

    public synchronized void cancelExchangeTimer() {
        Timer timer = this.mExchangeTimer;
        if (timer != null) {
            timer.cancel();
            this.mExchangeTimer = null;
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized void closeDevice() {
        closeResource();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #6 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x001f, B:10:0x0039, B:16:0x0046, B:15:0x0043, B:17:0x004a, B:19:0x004e, B:20:0x005c, B:24:0x0066, B:23:0x0063, B:25:0x0068, B:27:0x006c, B:30:0x008c, B:34:0x0096, B:33:0x0093, B:35:0x009a, B:36:0x009c, B:58:0x00dd, B:62:0x00f9, B:37:0x009d, B:39:0x00a1, B:41:0x00a8, B:47:0x00b6, B:49:0x00ba, B:51:0x00cd, B:53:0x00d4, B:56:0x00d9, B:50:0x00c4, B:46:0x00b3, B:57:0x00dc), top: B:77:0x0001, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068 A[Catch: all -> 0x003f, TryCatch #6 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x001f, B:10:0x0039, B:16:0x0046, B:15:0x0043, B:17:0x004a, B:19:0x004e, B:20:0x005c, B:24:0x0066, B:23:0x0063, B:25:0x0068, B:27:0x006c, B:30:0x008c, B:34:0x0096, B:33:0x0093, B:35:0x009a, B:36:0x009c, B:58:0x00dd, B:62:0x00f9, B:37:0x009d, B:39:0x00a1, B:41:0x00a8, B:47:0x00b6, B:49:0x00ba, B:51:0x00cd, B:53:0x00d4, B:56:0x00d9, B:50:0x00c4, B:46:0x00b3, B:57:0x00dc), top: B:77:0x0001, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #6 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x001f, B:10:0x0039, B:16:0x0046, B:15:0x0043, B:17:0x004a, B:19:0x004e, B:20:0x005c, B:24:0x0066, B:23:0x0063, B:25:0x0068, B:27:0x006c, B:30:0x008c, B:34:0x0096, B:33:0x0093, B:35:0x009a, B:36:0x009c, B:58:0x00dd, B:62:0x00f9, B:37:0x009d, B:39:0x00a1, B:41:0x00a8, B:47:0x00b6, B:49:0x00ba, B:51:0x00cd, B:53:0x00d4, B:56:0x00d9, B:50:0x00c4, B:46:0x00b3, B:57:0x00dc), top: B:77:0x0001, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a A[Catch: all -> 0x003f, TryCatch #6 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x001f, B:10:0x0039, B:16:0x0046, B:15:0x0043, B:17:0x004a, B:19:0x004e, B:20:0x005c, B:24:0x0066, B:23:0x0063, B:25:0x0068, B:27:0x006c, B:30:0x008c, B:34:0x0096, B:33:0x0093, B:35:0x009a, B:36:0x009c, B:58:0x00dd, B:62:0x00f9, B:37:0x009d, B:39:0x00a1, B:41:0x00a8, B:47:0x00b6, B:49:0x00ba, B:51:0x00cd, B:53:0x00d4, B:56:0x00d9, B:50:0x00c4, B:46:0x00b3, B:57:0x00dc), top: B:77:0x0001, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void closeResource() {
        Log.d(m_tag, "begin close");
        if (this.mIsOpened) {
            cancelExchangeTimer();
            this.mIsOpened = false;
            this.mBTConnectFlag = false;
            if (this.mSendThread != null) {
                Log.i(m_tag, "ready release sendThread");
                this.mSendHandler.getLooper().quit();
                this.mSendHandler.Exit();
                CancelWrite();
                try {
                    this.mSendThread.join(8000L);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
                this.mSendHandler = null;
                this.mSendThread = null;
                if (this.mRecvThread == null) {
                    Log.i(m_tag, "ready release recvThread");
                    this.mRecvThread.Exit();
                    try {
                        this.mRecvThread.join(8000L);
                    } catch (InterruptedException e12) {
                        e12.printStackTrace();
                    }
                    this.mRecvThread = null;
                    if (this.mCallBackThread == null) {
                        Log.i(m_tag, "ready release callBackThread");
                        this.mCallBackThread.quit();
                        if (this.mCallBackThread.getId() != Thread.currentThread().getId()) {
                            try {
                                this.mCallBackThread.join(8000L);
                            } catch (InterruptedException e13) {
                                e13.printStackTrace();
                            }
                        }
                        this.mCallBackThread = null;
                        this.mCallBackHandler = null;
                        synchronized (this.mBTConnectLock) {
                            BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
                            if (bluetoothGatt != null) {
                                bluetoothGatt.disconnect();
                                if (!this.mDisconnected) {
                                    try {
                                        this.mBTConnectLock.wait(10000L);
                                    } catch (Exception e14) {
                                        e14.printStackTrace();
                                    }
                                }
                                if (this.mDisconnected) {
                                    Log.d(m_tag, "close success");
                                } else {
                                    Log.d(m_tag, "close error");
                                }
                                bluetoothGatt.close();
                                this.mBluetoothGatt = null;
                                try {
                                    Thread.sleep(3000L);
                                } catch (InterruptedException e15) {
                                    e15.printStackTrace();
                                }
                            }
                        }
                        this.mBluetoothDevice = null;
                        this.mBluetoothGattService = null;
                        this.mHealthGattService = null;
                        this.mBluetoothGattWriteCharacteristic = null;
                        this.mBluetoothGattReadCharacteristic = null;
                        this.mHealthGattReadCharacteristic = null;
                        this.mBluetoothGattReadDescriptor = null;
                        this.mHealthGattReadDescriptor = null;
                        Log.d(m_tag, "closeDevice End!");
                        return;
                    }
                    synchronized (this.mBTConnectLock) {
                    }
                } else if (this.mCallBackThread == null) {
                }
            } else if (this.mRecvThread == null) {
            }
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void downLoad(String str, DownloadCallback downloadCallback) {
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int exchangeData(List<Byte> list, long j11, CommunicationCallBack communicationCallBack) {
        if (!this.mIsOpened) {
            return -2;
        }
        if (CommunicationState.STATE_IDLE != this.mCommState && CommunicationManagerBase.CommunicationMode.MODE_DUPLEX != this.mCommMode) {
            return -1;
        }
        this.mWeakRefCommCallback = new WeakReference<>(communicationCallBack);
        cancelExchangeTimer();
        this.mDataList.clear();
        this.mMessageList.clear();
        this.mCommState = CommunicationState.STATE_SENDING;
        SendNow((byte) 68, StringUtil.ByteList2byteArray(list));
        launchExchangeTimer(new TimerTask() { // from class: com.landicorp.liu.comm.api.LEBluetoothManager.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                synchronized (LEBluetoothManager.this) {
                    try {
                        if (CommunicationState.STATE_RECVING == LEBluetoothManager.this.mCommState || CommunicationState.STATE_SENDING == LEBluetoothManager.this.mCommState) {
                            CommunicationManagerBase.CommunicationMode communicationMode = CommunicationManagerBase.CommunicationMode.MODE_MASTERSLAVE;
                            LEBluetoothManager lEBluetoothManager = LEBluetoothManager.this;
                            if (communicationMode == lEBluetoothManager.mCommMode) {
                                lEBluetoothManager.flushForSend();
                                Log.e(LEBluetoothManager.m_tag, "[XXX] onTimeout...");
                                LEBluetoothManager.this.onTimeout();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }, j11);
        return 0;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public ArrayList<DeviceInfo> getBondedDevices() {
        return null;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int getCommunicationMode() {
        return 0;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized boolean isConnected() {
        if (this.mIsOpened) {
            try {
                if (mBluetoothManager != null && this.mBluetoothDevice != null) {
                    if (2 == mBluetoothManager.getConnectionState(this.mBluetoothDevice, 7)) {
                        return true;
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                Log.e(m_tag, "unSupport Gatt!");
            }
        }
        return false;
    }

    public synchronized void launchExchangeTimer(TimerTask timerTask, long j11) {
        if (timerTask != null && j11 > 0) {
            try {
                Timer timer = this.mExchangeTimer;
                if (timer != null) {
                    timer.cancel();
                    this.mExchangeTimer = null;
                }
                Timer timer2 = new Timer("Robert.BTLE.Exchange.Timer", true);
                this.mExchangeTimer = timer2;
                timer2.schedule(timerTask, j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized void onCancel() {
        try {
            if (this.mIsOpened) {
                if (CommunicationState.STATE_CANCELING == this.mCommState || (CommunicationManagerBase.CommunicationMode.MODE_DUPLEX == this.mCommMode && CommunicationState.STATE_CLOSING != this.mCommState && CommunicationState.STATE_CLOSED != this.mCommState)) {
                    cancelExchangeTimer();
                    this.mCommState = CommunicationState.STATE_IDLE;
                    Log.i(m_tag, "onCancel : onError cancel success.");
                    CallBackHandler callBackHandler = this.mCallBackHandler;
                    if (callBackHandler != null) {
                        callBackHandler.PostMessageForError(12, "cancel success.", this.mWeakRefCommCallback.get());
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void onData(byte[] bArr) {
        try {
            if (this.mIsOpened) {
                if (CommunicationState.STATE_RECVING == this.mCommState || !(CommunicationManagerBase.CommunicationMode.MODE_DUPLEX != this.mCommMode || CommunicationState.STATE_CLOSING == this.mCommState || CommunicationState.STATE_CLOSED == this.mCommState)) {
                    cancelExchangeTimer();
                    this.mCommState = CommunicationState.STATE_IDLE;
                    Log.i(m_tag, "onData : onReceive = " + bArr.length);
                    CallBackHandler callBackHandler = this.mCallBackHandler;
                    if (callBackHandler != null) {
                        callBackHandler.PostMessageForReceive(bArr, this.mWeakRefCommCallback.get());
                    } else {
                        Log.i(m_tag, "mCallBackHandler is null");
                    }
                } else if (CommunicationState.STATE_SENDING == this.mCommState) {
                    this.mDataList.clear();
                    this.mDataList.add(bArr);
                    Log.i(m_tag, "onData : sending but recv data,then add to dataList");
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0034 A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000d, B:11:0x0013, B:13:0x0019, B:18:0x0022, B:20:0x0028, B:22:0x002e, B:24:0x0034, B:26:0x005d), top: B:31:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void onError(int i11, String str) {
        try {
            if (this.mIsOpened) {
                if (CommunicationState.STATE_RECVING == this.mCommState || CommunicationState.STATE_SENDING == this.mCommState || (CommunicationState.STATE_CANCELING == this.mCommState && CommunicationManagerBase.CommunicationMode.MODE_MASTERSLAVE == this.mCommMode)) {
                    cancelExchangeTimer();
                    this.mCommState = CommunicationState.STATE_IDLE;
                    Log.w(m_tag, "onError : onError [" + i11 + "] " + str);
                    CallBackHandler callBackHandler = this.mCallBackHandler;
                    if (callBackHandler != null) {
                        callBackHandler.PostMessageForError(i11, str, this.mWeakRefCommCallback.get());
                    }
                } else if (CommunicationManagerBase.CommunicationMode.MODE_DUPLEX == this.mCommMode && CommunicationState.STATE_CLOSING != this.mCommState && CommunicationState.STATE_CLOSED != this.mCommState) {
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void onMessage(byte[] bArr) {
        try {
            if (this.mIsOpened) {
                if (CommunicationState.STATE_RECVING == this.mCommState || !(CommunicationManagerBase.CommunicationMode.MODE_DUPLEX != this.mCommMode || CommunicationState.STATE_CLOSING == this.mCommState || CommunicationState.STATE_CLOSED == this.mCommState)) {
                    CallBackHandler callBackHandler = this.mCallBackHandler;
                    if (callBackHandler != null) {
                        callBackHandler.PostMessageForProgress(bArr, this.mWeakRefCommCallback.get());
                    }
                } else if (CommunicationState.STATE_SENDING == this.mCommState) {
                    this.mMessageList.add(bArr);
                    Log.i(m_tag, "onData : sending but recv message,then add to messageList = " + this.mMessageList.size());
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void onSend() {
        try {
            if (this.mIsOpened) {
                if (CommunicationState.STATE_SENDING == this.mCommState || (CommunicationManagerBase.CommunicationMode.MODE_DUPLEX == this.mCommMode && CommunicationState.STATE_CLOSING != this.mCommState && CommunicationState.STATE_CLOSED != this.mCommState)) {
                    this.mCommState = CommunicationState.STATE_RECVING;
                    Log.i(m_tag, "onSend : onSendOK");
                    CallBackHandler callBackHandler = this.mCallBackHandler;
                    if (callBackHandler != null) {
                        callBackHandler.PostMessageForSendOK(this.mWeakRefCommCallback.get());
                    }
                    if (this.mMessageList.size() > 0) {
                        Log.i(m_tag, "onSend : onProgress = " + this.mMessageList.size());
                        if (this.mCallBackHandler != null) {
                            for (int i11 = 0; i11 < this.mMessageList.size(); i11++) {
                                this.mCallBackHandler.PostMessageForProgress(this.mMessageList.get(i11), this.mWeakRefCommCallback.get());
                            }
                        }
                        this.mMessageList.clear();
                    }
                    if (this.mDataList.size() > 0) {
                        cancelExchangeTimer();
                        this.mCommState = CommunicationState.STATE_IDLE;
                        Log.i(m_tag, "onSend : onReceive = " + this.mDataList.size());
                        CallBackHandler callBackHandler2 = this.mCallBackHandler;
                        if (callBackHandler2 != null) {
                            callBackHandler2.PostMessageForReceive(this.mDataList.get(r1.size() - 1), this.mWeakRefCommCallback.get());
                        }
                        this.mDataList.clear();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void onTimeout() {
        try {
            if (this.mIsOpened) {
                if (CommunicationState.STATE_RECVING == this.mCommState || CommunicationState.STATE_SENDING == this.mCommState || CommunicationState.STATE_CANCELING == this.mCommState) {
                    if (CommunicationManagerBase.CommunicationMode.MODE_MASTERSLAVE == this.mCommMode) {
                        cancelExchangeTimer();
                        this.mCommState = CommunicationState.STATE_IDLE;
                        Log.w(m_tag, "onTimeout");
                        CallBackHandler callBackHandler = this.mCallBackHandler;
                        if (callBackHandler != null) {
                            callBackHandler.PostMessageForTimeout(this.mWeakRefCommCallback.get());
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int openDevice(String str, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode, int i11, int i12) {
        try {
            Log.i(m_tag, "openDevice --- timeOut:" + i11 + ", reConnectNum:" + i12);
            if (i11 < 1) {
                Log.e(m_tag, "openDevice --- the timeout param is invalid");
            }
            if (i12 < 1) {
                Log.e(m_tag, "openDevice --- the connectNum param is invalid");
            }
            this.mConnectOuttime = i11;
            this.mReconnectNum = i12;
            this.mParamSetFlag = true;
        } catch (Throwable th2) {
            throw th2;
        }
        return openDevice(str, null, communicationCallBack, communicationMode);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int openDeviceWithSetpin(String str, String str2, CommunicationCallBack communicationCallBack) {
        return -1;
    }

    public synchronized int searchDevices(CommunicationManagerBase.DeviceSearchListener deviceSearchListener, long j11, Context context, final boolean z11) {
        Log.d(m_tag, "BLE searchDevices timeout:" + j11 + ", needCompleteNotify:" + z11);
        if (context != null && deviceSearchListener != null) {
            if (!context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
                Log.e(m_tag, "searchDevices--BTLE not support.");
                return -4;
            }
            BluetoothAdapter bluetoothAdapter = mBluetoothAdapter;
            if (bluetoothAdapter != null && bluetoothAdapter.isEnabled()) {
                mBluetoothAdapter.stopLeScan(this.mLeScanCallback);
            }
            Handler handler = this.mScanTimerHandler;
            if (handler != null) {
                handler.removeCallbacks(this.mScanRunnable);
                this.mScanTimerHandler = null;
                this.mScanRunnable = null;
            }
            this.mWeakRefDeviceSearchLsn = new WeakReference<>(deviceSearchListener);
            BluetoothAdapter bluetoothAdapter2 = mBluetoothAdapter;
            if (bluetoothAdapter2 == null || !bluetoothAdapter2.isEnabled()) {
                synchronized (this.mBTSwitchLock) {
                    Log.e(m_tag, "searchDevices--BluetoothAdapter is Unabled. Set enable!");
                    HandlerThread handlerThread = new HandlerThread("searchDevicesHandleThread");
                    handlerThread.start();
                    context.registerReceiver(this.mBluetoothStatusReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), null, new Handler(handlerThread.getLooper()));
                    if (!mBluetoothAdapter.enable()) {
                        Log.e(m_tag, "[XXX]searchDevices BluetoothAdapter enable failure.");
                        context.unregisterReceiver(this.mBluetoothStatusReceiver);
                        handlerThread.quit();
                        return -2;
                    }
                    try {
                        this.mBTSwitchLock.wait(12000L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    context.unregisterReceiver(this.mBluetoothStatusReceiver);
                    handlerThread.quit();
                    if (!mBluetoothAdapter.isEnabled()) {
                        Log.e(m_tag, "searchDevices--BluetoothAdapter is Unabled.");
                        return -2;
                    }
                }
            }
            Map<String, String> map = this.mSearchDeviceMap;
            if (map != null) {
                map.clear();
            }
            if (!mBluetoothAdapter.startLeScan(this.mLeScanCallback)) {
                Log.e(m_tag, "[XXX]startLeScan failure.");
                return -3;
            }
            this.mIsSearching = true;
            if (this.mScanTimerHandler == null) {
                this.mScanTimerHandler = new Handler(Looper.getMainLooper());
                Runnable runnable = new Runnable() { // from class: com.landicorp.liu.comm.api.LEBluetoothManager.6
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        CommunicationManagerBase.DeviceSearchListener deviceSearchListener2;
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (LEBluetoothManager.this.mIsSearching) {
                            BluetoothAdapter bluetoothAdapter3 = LEBluetoothManager.mBluetoothAdapter;
                            if (bluetoothAdapter3 != null) {
                                bluetoothAdapter3.stopLeScan(LEBluetoothManager.this.mLeScanCallback);
                            }
                            LEBluetoothManager.this.mIsSearching = false;
                            if (z11 && (deviceSearchListener2 = LEBluetoothManager.this.mWeakRefDeviceSearchLsn.get()) != null) {
                                Log.d(LEBluetoothManager.m_tag, "discoverComplete callback");
                                deviceSearchListener2.discoverComplete();
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                };
                this.mScanRunnable = runnable;
                this.mScanTimerHandler.postDelayed(runnable, j11);
            }
            return 0;
        }
        Log.e(m_tag, "searchDevices--ctx==null||dsl==null");
        return -5;
    }

    public synchronized void stopSearching() {
        try {
            if (this.mIsSearching) {
                BluetoothAdapter bluetoothAdapter = mBluetoothAdapter;
                if (bluetoothAdapter != null) {
                    bluetoothAdapter.stopLeScan(this.mLeScanCallback);
                }
                this.mIsSearching = false;
                CommunicationManagerBase.DeviceSearchListener deviceSearchListener = this.mWeakRefDeviceSearchLsn.get();
                if (deviceSearchListener != null) {
                    Log.d(m_tag, "stopSearch discoverComplete callback");
                    deviceSearchListener.discoverComplete();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static String getLibVersion() {
        return libVersion;
    }

    private boolean refreshDeviceCache() throws NoSuchMethodException, SecurityException {
        if (this.mBluetoothGatt == null) {
            return false;
        }
        try {
            BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
            Method method = bluetoothGatt.getClass().getMethod(C4504d.f9769w, null);
            if (method != null) {
                return ((Boolean) method.invoke(bluetoothGatt, null)).booleanValue();
            }
            return false;
        } catch (Exception unused) {
            Log.i(m_tag, "An exception occured while refreshing device");
            return false;
        }
    }

    public static UUID uuidFromStr(String str) {
        if (!str.matches(".{4}")) {
            return null;
        }
        return UUID.fromString(PREFIX + str + POSTFIX);
    }

    public void CancelWrite() {
        synchronized (this.mBTWriteLock) {
            this.mBTWriteFlag = false;
            this.mBTWriteLock.notify();
        }
    }

    public void CreateCallbackTask() {
        HandlerThread handlerThread = new HandlerThread("Robert.BTLE.CallBackThread");
        this.mCallBackThread = handlerThread;
        handlerThread.setDaemon(true);
        this.mCallBackThread.start();
        this.mCallBackHandler = new CallBackHandler(this.mCallBackThread.getLooper());
    }

    public void CreateRecvTask() {
        RecvThread recvThread = new RecvThread();
        this.mRecvThread = recvThread;
        recvThread.setDaemon(true);
        this.mRecvThread.setName("Robert.BTLE.RecvThread");
        this.mRecvThread.start();
    }

    public void CreateSendTask() {
        HandlerThread handlerThread = new HandlerThread("Robert.BTLE.SendThread");
        this.mSendThread = handlerThread;
        handlerThread.setDaemon(true);
        this.mSendThread.start();
        this.mSendHandler = new SendHandler(this.mSendThread.getLooper());
    }

    public int WriteData(byte[] bArr) {
        if (bArr == null) {
            return -1;
        }
        int length = (bArr.length + 19) / 20;
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.mBluetoothGattWriteCharacteristic;
        if (bluetoothGatt == null || bluetoothGattCharacteristic == null) {
            Log.e(m_tag, "[XXX]Write Data BluetoothGatt & BluetoothGattCharacteristic == null.");
            return -2;
        }
        synchronized (this.mBTWriteLock) {
            int i11 = 1;
            int i12 = 0;
            while (i12 < bArr.length) {
                try {
                    int length2 = i11 == length ? bArr.length - i12 : 20;
                    byte[] bArr2 = new byte[length2];
                    this.mCurrentWriteBlock = bArr2;
                    System.arraycopy(bArr, i12, bArr2, 0, length2);
                    bluetoothGattCharacteristic.setValue(this.mCurrentWriteBlock);
                    Log.i(m_tag, "Ready to writeCharacteristic...");
                    this.mBTWriteFlag = false;
                    if (!bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic)) {
                        Log.e(m_tag, "[XXX]WriteData writeCharacteristic failure.");
                        return -3;
                    }
                    try {
                        this.mBTWriteLock.wait(6000L);
                        if (!this.mBTWriteFlag) {
                            Log.e(m_tag, "mBTWriteLock wait failure : ");
                            return -5;
                        }
                        i12 += 20;
                        i11++;
                    } catch (Exception e11) {
                        Log.e(m_tag, "mBTWriteLock wait interrupt : " + e11.toString());
                        e11.printStackTrace();
                        return -4;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return 0;
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void downLoad(String str, DownloadCallback downloadCallback, String str2) {
    }

    public void flushForSend() {
        SendHandler sendHandler;
        if (this.mIsOpened) {
            for (byte b11 : CommPackage.COMMPACKTYPE) {
                if (b11 != 65 && b11 != 78 && (sendHandler = this.mSendHandler) != null) {
                    sendHandler.removeMessages(b11);
                }
            }
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public CommunicationManagerBase.DeviceCommunicationChannel getDeviceCommunicationChannel() {
        return CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public int openDeviceWithSetpin(String str, String str2, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode) {
        return -1;
    }

    public LEBluetoothManager(Context context) {
        android.bluetooth.BluetoothManager bluetoothManager = (android.bluetooth.BluetoothManager) context.getSystemService(SpeechConstant.BLUETOOTH);
        mBluetoothManager = bluetoothManager;
        mBluetoothAdapter = bluetoothManager.getAdapter();
        mContext = context;
    }

    public static synchronized LEBluetoothManager getInstance() {
        Log.i(m_tag, "landi android SDK version=1.1.11.0713");
        LEBluetoothManager lEBluetoothManager = mManagerInstance;
        if (lEBluetoothManager != null) {
            return lEBluetoothManager;
        }
        return null;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int openDevice(String str) {
        return openDevice(str, null, null, CommunicationManagerBase.CommunicationMode.MODE_DUPLEX);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int openDevice(String str, com.landicorp.robert.comm.adapter.CommParameter commParameter) {
        return openDevice(str, commParameter, null, CommunicationManagerBase.CommunicationMode.MODE_DUPLEX);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int openDevice(String str, CommunicationCallBack communicationCallBack) {
        return openDevice(str, null, communicationCallBack, CommunicationManagerBase.CommunicationMode.MODE_DUPLEX);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int openDevice(String str, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode) {
        return openDevice(str, null, communicationCallBack, communicationMode);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int openDevice(String str, com.landicorp.robert.comm.adapter.CommParameter commParameter, CommunicationCallBack communicationCallBack, CommunicationManagerBase.CommunicationMode communicationMode) {
        BleCommParam bleCommParam;
        try {
            Log.i(m_tag, "phone model=" + Build.MODEL + ", manufacturer=" + Build.MANUFACTURER);
            if (!this.mParamSetFlag) {
                this.mReconnectNum = 5;
                this.mConnectOuttime = 6;
            }
            Log.i(m_tag, "openDevice() --- mac:" + str + ", callback:" + communicationCallBack + ", mode:" + communicationMode + ", mReconnectNum:" + this.mReconnectNum + ", mConnectOuttime:" + this.mConnectOuttime);
            if (!mContext.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
                Log.e(m_tag, "openDevice is not support BLE.");
                this.mParamSetFlag = false;
                return -4;
            }
            if (str != null && BluetoothAdapter.checkBluetoothAddress(str)) {
                if (communicationCallBack != null) {
                    this.mWeakRefCommCallback = new WeakReference<>(communicationCallBack);
                }
                if (communicationMode != null) {
                    this.mCommMode = communicationMode;
                }
                if (commParameter != null) {
                    this.mBleParam = commParameter.getBleCommParam();
                } else if (this.mBleParam == null) {
                    this.mBleParam = (BleCommParam) new com.landicorp.robert.comm.setting.CommParamLoader(TAG_BLE_STRING).LoadFromResource(PATH_RESOURCE_STRING);
                }
                if (!this.mParamSetFlag && (bleCommParam = this.mBleParam) != null) {
                    this.mReconnectNum = bleCommParam.XCP_getConnectNum();
                    this.mConnectOuttime = this.mBleParam.XCP_getConnectOutTime();
                }
                if (this.mIsOpened) {
                    Log.d(m_tag, "Address:" + this.mBluetoothDevice.getAddress() + ", identifier:" + str);
                    if (!this.mBluetoothDevice.getAddress().equals(str)) {
                        Log.d(m_tag, "same identifier, close!");
                        closeResource();
                    } else {
                        Log.d(m_tag, "has opened, no open!");
                        this.mParamSetFlag = false;
                        return 0;
                    }
                } else {
                    Log.d(m_tag, "not open, open it!");
                }
                BluetoothAdapter bluetoothAdapter = mBluetoothAdapter;
                if (bluetoothAdapter != null) {
                    if (!bluetoothAdapter.isEnabled()) {
                        this.mParamSetFlag = false;
                        return -6;
                    }
                    mBluetoothAdapter.stopLeScan(this.mLeScanCallback);
                }
                this.mIsSearching = false;
                cancelExchangeTimer();
                this.mBeConnectedState = false;
                this.mIsOpened = false;
                this.mBTConnectFlag = false;
                this.mReconnectFlag = true;
                this.mDisconnected = false;
                Log.i(m_tag, "mReconnectNum:" + this.mReconnectNum + ", mConnectOuttime:" + this.mConnectOuttime);
                synchronized (this.mBTConnectLock) {
                    int i11 = 0;
                    while (this.mReconnectFlag && i11 < this.mReconnectNum) {
                        if (!ConnectToRemoteDevice(str)) {
                            Log.e(m_tag, "[XXX]ConnectToRemoteDevice failure.");
                            this.mParamSetFlag = false;
                            return -5;
                        }
                        try {
                            this.mBTConnectLock.wait(this.mConnectOuttime * 1000);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        if (this.mReconnectFlag) {
                            Log.d(m_tag, "reconnect go...");
                            if (this.mBluetoothGatt != null) {
                                Log.d(m_tag, "reconnect begin...");
                                if (this.mBeConnectedState) {
                                    Log.d(m_tag, "disconnect...");
                                    this.mBluetoothGatt.disconnect();
                                    try {
                                        this.mBTConnectLock.wait(10000L);
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                    }
                                    if (!this.mDisconnected) {
                                        Log.d(m_tag, "openDevice close error--0");
                                    } else {
                                        Log.d(m_tag, "openDevice close success--0");
                                    }
                                    this.mBluetoothGatt.close();
                                    refreshDeviceCache();
                                    this.mBluetoothGatt = null;
                                    this.mBeConnectedState = false;
                                    try {
                                        Thread.sleep(3000L);
                                    } catch (InterruptedException e13) {
                                        e13.printStackTrace();
                                    }
                                } else {
                                    this.mBluetoothGatt.close();
                                    refreshDeviceCache();
                                    this.mBluetoothGatt = null;
                                    this.mBeConnectedState = false;
                                    Thread.sleep(3000L);
                                }
                            }
                            i11++;
                        }
                    }
                    if (this.mBTConnectFlag && this.mBluetoothGattService != null) {
                        this.mBluetoothGattWriteCharacteristic = this.mBluetoothGattService.getCharacteristic(WRITE_UUID);
                        if (this.mBluetoothGattWriteCharacteristic == null) {
                            Log.e(m_tag, "mBluetoothGattWriteCharacteristic is null");
                            if (this.mBluetoothGatt != null) {
                                if (this.mBeConnectedState) {
                                    this.mBluetoothGatt.disconnect();
                                    try {
                                        this.mBTConnectLock.wait(10000L);
                                    } catch (Exception e14) {
                                        e14.printStackTrace();
                                    }
                                    if (!this.mDisconnected) {
                                        Log.d(m_tag, "openDevice close error--2");
                                    } else {
                                        Log.d(m_tag, "openDevice close success--2");
                                    }
                                }
                                this.mBluetoothGatt.close();
                                this.mBluetoothGatt = null;
                                try {
                                    Thread.sleep(3000L);
                                } catch (InterruptedException e15) {
                                    e15.printStackTrace();
                                }
                            }
                            Log.e(m_tag, "[XXX] no write UUID." + WRITE_UUID);
                            this.mParamSetFlag = false;
                            return -2;
                        }
                        this.mBluetoothGattWriteCharacteristic.setWriteType(2);
                        CreateSendTask();
                        CreateRecvTask();
                        CreateCallbackTask();
                        this.mCommState = CommunicationState.STATE_IDLE;
                        this.mIsOpened = true;
                        this.mParamSetFlag = false;
                        return 0;
                    }
                    Log.e(m_tag, "openDevice failure. mConnectFlag=" + this.mBTConnectFlag + ",mBluetoothGattService=" + this.mBluetoothGattService + ",mBluetoothGatt=" + this.mBluetoothGatt);
                    if (this.mBluetoothGatt != null) {
                        if (this.mBeConnectedState) {
                            this.mBluetoothGatt.disconnect();
                            try {
                                this.mBTConnectLock.wait(10000L);
                            } catch (Exception e16) {
                                e16.printStackTrace();
                            }
                            if (!this.mDisconnected) {
                                Log.d(m_tag, "openDevice close error--1");
                            } else {
                                Log.d(m_tag, "openDevice close success--1");
                            }
                        }
                        this.mBluetoothGatt.close();
                        refreshDeviceCache();
                        this.mBluetoothGatt = null;
                        try {
                            Thread.sleep(3000L);
                        } catch (InterruptedException e17) {
                            e17.printStackTrace();
                        }
                    }
                    this.mParamSetFlag = false;
                    return -1;
                }
            }
            Log.e(m_tag, "openDevice mac address invalid." + str);
            this.mParamSetFlag = false;
            return -5;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public synchronized int exchangeData(List<Byte> list, long j11) {
        return exchangeData(list, j11, this.mWeakRefCommCallback.get());
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void breakOpenProcess() {
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void cancelDownload() {
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void stopCalibrate() {
    }

    public synchronized int searchDevices(CommunicationManagerBase.DeviceSearchListener deviceSearchListener, long j11, Context context) {
        return searchDevices(deviceSearchListener, j11, context, true);
    }

    @Override // com.landicorp.robert.comm.api.CommunicationManagerBase
    public void newDownload(String str, DownloadCallback downloadCallback) {
    }
}
