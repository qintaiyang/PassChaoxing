package com.landicorp.liu.comm.api;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import android.util.Log;
import com.landicorp.liu.comm.api.LEBluetoothManager;
import com.landicorp.robert.comm.api.CommunicationManagerBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LEBluetoothManager_Reliable extends LEBluetoothManager {
    private static final String LOG_TAG = "LEBluetoothManager_Reliable";
    private static LEBluetoothManager_Reliable mManagerInstance_Reliable;
    protected final Object mBTReliableWriteLock;
    protected final BluetoothGattCallback mGattCallback;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class BluetoothGattCallback_1 extends LEBluetoothManager.BluetoothGattCallback_0 {
        public BluetoothGattCallback_1() {
            super();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002f A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:5:0x0010, B:7:0x001e, B:11:0x003d, B:12:0x0044, B:10:0x002f), top: B:16:0x0010 }] */
        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0, android.bluetooth.BluetoothGattCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i11) {
            Log.i(LEBluetoothManager_Reliable.LOG_TAG, "LEBluetoothManager_Reliable onCharacteristicWrite...");
            synchronized (LEBluetoothManager_Reliable.this.mBTWriteLock) {
                if (i11 == 0) {
                    try {
                        if (bluetoothGattCharacteristic.getValue().equals(LEBluetoothManager_Reliable.this.mCurrentWriteBlock)) {
                            Log.i(LEBluetoothManager_Reliable.LOG_TAG, "onCharacteristicWrite success...");
                            LEBluetoothManager_Reliable.this.mBTWriteFlag = true;
                        } else {
                            Log.e(LEBluetoothManager_Reliable.LOG_TAG, "onCharacteristicWrite failure...");
                            LEBluetoothManager_Reliable.this.mBTWriteFlag = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                LEBluetoothManager_Reliable.this.mBTWriteLock.notify();
            }
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0, android.bluetooth.BluetoothGattCallback
        public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i11) {
            Log.i(LEBluetoothManager_Reliable.LOG_TAG, "LEBluetoothManager_Reliable onReliableWriteCompleted...");
        }
    }

    @Override // com.landicorp.liu.comm.api.LEBluetoothManager
    public boolean ConnectToRemoteDevice(String str) {
        try {
            this.mBluetoothDevice = LEBluetoothManager.mBluetoothAdapter.getRemoteDevice(str);
            this.mBluetoothGatt = this.mBluetoothDevice.connectGatt(LEBluetoothManager.mContext, false, this.mGattCallback);
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @Override // com.landicorp.liu.comm.api.LEBluetoothManager
    public int WriteData(byte[] bArr) {
        if (bArr == null) {
            return -1;
        }
        int length = (bArr.length + 19) / 20;
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.mBluetoothGattWriteCharacteristic;
        if (bluetoothGatt == null || bluetoothGattCharacteristic == null) {
            Log.e(LOG_TAG, "[XXX]Write Data BluetoothGatt & BluetoothGattCharacteristic == null.");
            return -2;
        }
        synchronized (this.mBTReliableWriteLock) {
            try {
                if (!bluetoothGatt.beginReliableWrite()) {
                    Log.e(LOG_TAG, "[XXX] beginReliableWrite failure.");
                    return -6;
                }
                synchronized (this.mBTWriteLock) {
                    int i11 = 1;
                    int i12 = 0;
                    while (i12 < bArr.length) {
                        int length2 = i11 == length ? bArr.length - i12 : 20;
                        byte[] bArr2 = new byte[length2];
                        this.mCurrentWriteBlock = bArr2;
                        System.arraycopy(bArr, i12, bArr2, 0, length2);
                        bluetoothGattCharacteristic.setValue(this.mCurrentWriteBlock);
                        Log.i(LOG_TAG, "Ready to writeCharacteristic...");
                        if (!bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic)) {
                            Log.e(LOG_TAG, "[XXX]WriteData writeCharacteristic failure.");
                            return -3;
                        }
                        try {
                            this.mBTWriteLock.wait(3000L);
                            if (!this.mBTWriteFlag) {
                                Log.e(LOG_TAG, "mBTWriteLock wait failure...");
                                bluetoothGatt.abortReliableWrite(this.mBluetoothDevice);
                                return -5;
                            }
                            i12 += 20;
                            i11++;
                        } catch (Exception e11) {
                            Log.e(LOG_TAG, "mBTWriteLock wait interrupt : " + e11.toString());
                            e11.printStackTrace();
                            bluetoothGatt.abortReliableWrite(this.mBluetoothDevice);
                            return -4;
                        }
                    }
                    if (bluetoothGatt.executeReliableWrite()) {
                        return 0;
                    }
                    Log.e(LOG_TAG, "[XXX] executeReliableWrite failure.");
                    return -7;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.liu.comm.api.LEBluetoothManager, com.landicorp.robert.comm.api.CommunicationManagerBase
    public CommunicationManagerBase.DeviceCommunicationChannel getDeviceCommunicationChannel() {
        return CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_RELIABLE;
    }

    public LEBluetoothManager_Reliable(Context context) {
        super(context);
        this.mBTReliableWriteLock = new Object();
        this.mGattCallback = new BluetoothGattCallback_1();
    }

    /* renamed from: getInstance, reason: collision with other method in class */
    public static synchronized LEBluetoothManager_Reliable m170491getInstance(Context context) {
        LEBluetoothManager_Reliable lEBluetoothManager_Reliable = mManagerInstance_Reliable;
        if (lEBluetoothManager_Reliable != null) {
            return lEBluetoothManager_Reliable;
        }
        if (context == null) {
            return null;
        }
        LEBluetoothManager_Reliable lEBluetoothManager_Reliable2 = new LEBluetoothManager_Reliable(context);
        mManagerInstance_Reliable = lEBluetoothManager_Reliable2;
        return lEBluetoothManager_Reliable2;
    }

    /* renamed from: getInstance, reason: collision with other method in class */
    public static synchronized LEBluetoothManager_Reliable m170490getInstance() {
        LEBluetoothManager_Reliable lEBluetoothManager_Reliable = mManagerInstance_Reliable;
        if (lEBluetoothManager_Reliable != null) {
            return lEBluetoothManager_Reliable;
        }
        return null;
    }
}
