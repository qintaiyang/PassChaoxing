package com.landicorp.robert.comm.api;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.media.AudioManager;
import android.util.Log;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.landicorp.liu.comm.api.BluetoothManager;
import com.landicorp.liu.comm.api.BluetoothManager_noAck;
import com.landicorp.liu.comm.api.BluetoothManager_raw;
import com.landicorp.liu.comm.api.DownloadCallback;
import com.landicorp.liu.comm.api.LEBluetoothManager;
import com.landicorp.liu.comm.api.LEBluetoothManager_Raw;
import com.landicorp.liu.comm.api.LEBluetoothManager_Reliable;
import com.landicorp.liu.comm.api.LEBluetoothManager_Vendor;
import com.landicorp.liu.comm.api.LEBluetoothManager_VendorRaw;
import com.landicorp.robert.comm.adapter.CommParameter;
import com.landicorp.robert.comm.control.ICommDebug;
import com.landicorp.robert.comm.control.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class CommunicationManagerBase {
    private static final String DEBUG_TAG = "CommunicationManagerBase";
    private static final String libVersion = "V2.4.20.0829";
    private static DeviceSearchListener sDeviceSearchListener;
    private static Context sSearchDeviceContext;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CommunicationMode {
        MODE_MASTERSLAVE,
        MODE_DUPLEX;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static CommunicationMode[] valuesCustom() {
            CommunicationMode[] communicationModeArrValuesCustom = values();
            int length = communicationModeArrValuesCustom.length;
            CommunicationMode[] communicationModeArr = new CommunicationMode[length];
            System.arraycopy(communicationModeArrValuesCustom, 0, communicationModeArr, 0, length);
            return communicationModeArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DeviceCommunicationChannel {
        AUDIOJACK,
        BLUETOOTH,
        BLUETOOTH_WITH_PROTOCOL_NO_ACK,
        BLUETOOTH_RAW,
        BLUETOOTH_LOW_ENERGY,
        BLUETOOTH_LOW_ENERGY_RAW,
        BLUETOOTH_LOW_ENERGY_RELIABLE,
        BLUETOOTH_LOW_ENERGY_VENDOR_RAW,
        BLUETOOTH_LOW_ENERGY_VENDOR;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static DeviceCommunicationChannel[] valuesCustom() {
            DeviceCommunicationChannel[] deviceCommunicationChannelArrValuesCustom = values();
            int length = deviceCommunicationChannelArrValuesCustom.length;
            DeviceCommunicationChannel[] deviceCommunicationChannelArr = new DeviceCommunicationChannel[length];
            System.arraycopy(deviceCommunicationChannelArrValuesCustom, 0, deviceCommunicationChannelArr, 0, length);
            return deviceCommunicationChannelArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface DeviceSearchListener {
        void discoverComplete();

        void discoverOneDevice(DeviceInfo deviceInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SearchMode {
        AUDIOJACK,
        BLUETOOTH,
        LEBLUETOOTH,
        AUDIOJACK_BLUETOOTH,
        AUDIOJACK_LEBLUETOOTH;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static SearchMode[] valuesCustom() {
            SearchMode[] searchModeArrValuesCustom = values();
            int length = searchModeArrValuesCustom.length;
            SearchMode[] searchModeArr = new SearchMode[length];
            System.arraycopy(searchModeArrValuesCustom, 0, searchModeArr, 0, length);
            return searchModeArr;
        }
    }

    public static CommunicationManagerBase getInstance(DeviceCommunicationChannel deviceCommunicationChannel, Context context) {
        Log.i(DEBUG_TAG, "landi android SDK version=V2.4.20.0829");
        if (deviceCommunicationChannel == DeviceCommunicationChannel.AUDIOJACK) {
            return AudioJackManager.getInstance(context);
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH) {
            return BluetoothManager.getInstance(context);
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_WITH_PROTOCOL_NO_ACK) {
            return BluetoothManager_noAck.getInstance(context);
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_RAW) {
            return BluetoothManager_raw.getInstance(context);
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY) {
            return LEBluetoothManager.getInstance(context);
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_RAW) {
            return LEBluetoothManager_Raw.m170489getInstance(context);
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_RELIABLE) {
            return LEBluetoothManager_Reliable.m170491getInstance(context);
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_VENDOR) {
            return LEBluetoothManager_Vendor.m170493getInstance(context);
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_VENDOR_RAW) {
            return LEBluetoothManager_VendorRaw.m170495getInstance(context);
        }
        return null;
    }

    public static synchronized int searchDevices(DeviceSearchListener deviceSearchListener, SearchMode searchMode, Context context, long j11) {
        Log.d(DEBUG_TAG, "search Devices... mode:" + searchMode);
        if (context != null && deviceSearchListener != null) {
            sSearchDeviceContext = context;
            sDeviceSearchListener = deviceSearchListener;
            if (searchMode == SearchMode.LEBLUETOOTH) {
                LEBluetoothManager lEBluetoothManager = LEBluetoothManager.getInstance(context);
                Log.e(DEBUG_TAG, "search LEBLUETOOTH...");
                int iSearchDevices = lEBluetoothManager.searchDevices(deviceSearchListener, j11, context);
                if (iSearchDevices != 0) {
                    return iSearchDevices;
                }
            } else if (searchMode == SearchMode.AUDIOJACK) {
                searchDevices(deviceSearchListener, true, false, j11, context);
            } else if (searchMode == SearchMode.BLUETOOTH) {
                searchDevices(deviceSearchListener, false, true, j11, context);
            } else if (searchMode == SearchMode.AUDIOJACK_BLUETOOTH) {
                searchDevices(deviceSearchListener, true, true, j11, context);
            } else if (searchMode == SearchMode.AUDIOJACK_LEBLUETOOTH) {
                LEBluetoothManager lEBluetoothManager2 = LEBluetoothManager.getInstance(context);
                Log.e(DEBUG_TAG, "search AUDIOJACK_LEBLUETOOTH...");
                int iSearchDevices2 = lEBluetoothManager2.searchDevices(deviceSearchListener, j11, context);
                if (iSearchDevices2 != 0) {
                    return iSearchDevices2;
                }
                searchDevices(deviceSearchListener, true, false, j11, context);
            }
            return 0;
        }
        Log.e(DEBUG_TAG, "search Devices--ctx==null||dsl==null");
        return -4;
    }

    public abstract void breakOpenProcess();

    public abstract boolean calibrateCommParameter(String str, CalibrateParamCallback calibrateParamCallback);

    public abstract void cancelDownload();

    public abstract int cancelExchange();

    public abstract void closeDevice();

    public abstract void closeResource();

    public abstract void downLoad(String str, DownloadCallback downloadCallback);

    public abstract void downLoad(String str, DownloadCallback downloadCallback, String str2);

    public abstract int exchangeData(List<Byte> list, long j11);

    public abstract int exchangeData(List<Byte> list, long j11, CommunicationCallBack communicationCallBack);

    public abstract ArrayList<DeviceInfo> getBondedDevices();

    public abstract int getCommunicationMode();

    public abstract DeviceCommunicationChannel getDeviceCommunicationChannel();

    public abstract boolean isConnected();

    public abstract void newDownload(String str, DownloadCallback downloadCallback);

    public abstract int openDevice(String str);

    public abstract int openDevice(String str, CommParameter commParameter);

    public abstract int openDevice(String str, CommParameter commParameter, CommunicationCallBack communicationCallBack, CommunicationMode communicationMode);

    public abstract int openDevice(String str, CommunicationCallBack communicationCallBack);

    public abstract int openDevice(String str, CommunicationCallBack communicationCallBack, CommunicationMode communicationMode);

    public abstract int openDevice(String str, CommunicationCallBack communicationCallBack, CommunicationMode communicationMode, int i11, int i12);

    public abstract int openDeviceWithSetpin(String str, String str2, CommunicationCallBack communicationCallBack);

    public abstract int openDeviceWithSetpin(String str, String str2, CommunicationCallBack communicationCallBack, CommunicationMode communicationMode);

    public abstract void stopCalibrate();

    public static String getLibVersion() {
        return libVersion;
    }

    public static synchronized void stopSearchDevices() {
        try {
            BluetoothManager bluetoothManager = BluetoothManager.getInstance();
            LEBluetoothManager lEBluetoothManager = LEBluetoothManager.getInstance();
            if (bluetoothManager != null) {
                bluetoothManager.stopDiscovery();
            } else if (lEBluetoothManager != null) {
                lEBluetoothManager.stopSearching();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static ICommDebug getLogCtrl() {
        return Logger.shareInstance();
    }

    public int printer(String str, byte[] bArr) throws InterruptedException, IOException {
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            Log.e(DEBUG_TAG, "bluetooth device is not legal," + str);
            return -1;
        }
        if (!BluetoothAdapter.getDefaultAdapter().isEnabled() && !BluetoothAdapter.getDefaultAdapter().enable()) {
            return -2;
        }
        BluetoothDevice remoteDevice = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(str);
        int i11 = 0;
        do {
            try {
                BluetoothAdapter.getDefaultAdapter().cancelDiscovery();
                BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = remoteDevice.createRfcommSocketToServiceRecord(UUID.fromString("00001101-0000-1000-8000-00805F9B34FB"));
                bluetoothSocketCreateRfcommSocketToServiceRecord.connect();
                byte[] bArr2 = new byte[bArr.length + 1];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                bArr2[bArr.length] = 10;
                bluetoothSocketCreateRfcommSocketToServiceRecord.getOutputStream().write(bArr2);
                bluetoothSocketCreateRfcommSocketToServiceRecord.getOutputStream().flush();
                try {
                    Thread.sleep(C23470c.f86893b);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
                bluetoothSocketCreateRfcommSocketToServiceRecord.close();
                return 0;
            } catch (IOException e12) {
                Log.e(DEBUG_TAG, "Error" + e12.toString() + "\nREPEAT");
                try {
                    Thread.sleep(C23470c.f86893b);
                } catch (InterruptedException e13) {
                    e13.printStackTrace();
                }
                i11++;
            }
        } while (i11 < 3);
        return -1;
    }

    public static CommunicationManagerBase getInstance(DeviceCommunicationChannel deviceCommunicationChannel) {
        Log.i(DEBUG_TAG, "landi android SDK version=V2.4.20.0829");
        if (deviceCommunicationChannel == DeviceCommunicationChannel.AUDIOJACK) {
            return AudioJackManager.getInstance();
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH) {
            return BluetoothManager.getInstance();
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_WITH_PROTOCOL_NO_ACK) {
            return BluetoothManager_noAck.getInstance();
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_RAW) {
            return BluetoothManager_raw.getInstance();
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY) {
            return LEBluetoothManager.getInstance();
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_RAW) {
            return LEBluetoothManager_Raw.m170488getInstance();
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_RELIABLE) {
            return LEBluetoothManager_Reliable.m170490getInstance();
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_VENDOR) {
            return LEBluetoothManager_Vendor.m170492getInstance();
        }
        if (deviceCommunicationChannel == DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_VENDOR_RAW) {
            return LEBluetoothManager_VendorRaw.m170494getInstance();
        }
        return null;
    }

    public static synchronized int searchDevices(DeviceSearchListener deviceSearchListener, boolean z11, boolean z12, long j11, Context context) {
        try {
            Log.w(DEBUG_TAG, "searchDevices...");
            if (context != null && deviceSearchListener != null) {
                sSearchDeviceContext = context;
                sDeviceSearchListener = deviceSearchListener;
                if (z11) {
                    Log.e(DEBUG_TAG, "search audioDevices...");
                    AudioManager audioManager = (AudioManager) sSearchDeviceContext.getSystemService("audio");
                    Log.e(DEBUG_TAG, "isWiredHeadsetOn:" + audioManager.isWiredHeadsetOn());
                    if (audioManager.isWiredHeadsetOn()) {
                        DeviceInfo deviceInfo = new DeviceInfo();
                        deviceInfo.setDevChannel(DeviceCommunicationChannel.AUDIOJACK);
                        deviceInfo.setName(null);
                        deviceInfo.setIdentifier(null);
                        sDeviceSearchListener.discoverOneDevice(deviceInfo);
                    }
                }
                if (z12) {
                    Log.e(DEBUG_TAG, "search bluetoothDevices...");
                    int iStartDiscovery = BluetoothManager.getInstance(context).startDiscovery(deviceSearchListener, j11, context);
                    if (iStartDiscovery != 0) {
                        return iStartDiscovery;
                    }
                } else {
                    sDeviceSearchListener.discoverComplete();
                }
                return 0;
            }
            Log.e(DEBUG_TAG, "searchDevices--ctx==null||dsl==null");
            return -4;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
