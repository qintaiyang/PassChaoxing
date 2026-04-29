package com.landicorp.liu.comm.api;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import android.util.Log;
import com.landicorp.ble.flowcontrol.ReliableBurstData;
import com.landicorp.liu.comm.api.LEBluetoothManager;
import com.landicorp.robert.comm.api.CommunicationManagerBase;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LEBluetoothManager_Vendor extends LEBluetoothManager {
    private static final String LOG_TAG = "LEBluetoothManager_Vendor";
    protected volatile BluetoothGattCharacteristic mBluetoothGattAirPatchCharacteristic;
    protected volatile BluetoothGattDescriptor mBluetoothGattAirPatchDescriptor;
    protected final BluetoothGattCallback mGattCallback;
    private boolean m_CanSendData;
    private int m_SendState;
    protected volatile int m_descriptorAmount;
    protected Set<UUID> m_descriptorWritedVector;
    protected ReliableBurstData m_reliableBurstData;
    protected static final UUID AIRPATCH_UUID = UUID.fromString("49535343-aca3-481c-91ec-d85e28a60318");
    private static LEBluetoothManager_Vendor mManagerInstance_ventor = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class BluetoothGattCallback_Vendor extends LEBluetoothManager.BluetoothGattCallback_0 {
        public BluetoothGattCallback_Vendor() {
            super();
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0, android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i11) {
            Log.i(LEBluetoothManager_Vendor.LOG_TAG, "LEBluetoothManager_Vendor onCharacteristicWrite...");
            synchronized (LEBluetoothManager_Vendor.this.mBTWriteLock) {
                try {
                    if (bluetoothGattCharacteristic.getUuid().equals(LEBluetoothManager.WRITE_UUID)) {
                        Log.i(LEBluetoothManager_Vendor.LOG_TAG, "onCharacteristicWrite...write operator...");
                        if (i11 == 0 && bluetoothGattCharacteristic.getValue().equals(LEBluetoothManager_Vendor.this.mCurrentWriteBlock)) {
                            Log.i(LEBluetoothManager_Vendor.LOG_TAG, "onCharacteristicWrite success... 3");
                            LEBluetoothManager_Vendor.this.mBTWriteFlag = true;
                        } else {
                            Log.e(LEBluetoothManager_Vendor.LOG_TAG, "onCharacteristicWrite failure... 3");
                            LEBluetoothManager_Vendor.this.mBTWriteFlag = false;
                        }
                        LEBluetoothManager_Vendor.this.mBTWriteLock.notify();
                    } else if (bluetoothGattCharacteristic.getUuid().equals(LEBluetoothManager_Vendor.AIRPATCH_UUID)) {
                        Log.w(LEBluetoothManager_Vendor.LOG_TAG, "onCharacteristicWrite..." + bluetoothGattCharacteristic.getUuid() + ",status=" + i11);
                        if (i11 == 0) {
                            Log.i(LEBluetoothManager_Vendor.LOG_TAG, "onCharacteristicWrite success... 4");
                            if (LEBluetoothManager_Vendor.this.m_SendState == 0) {
                                LEBluetoothManager_Vendor.this.m_SendState = 1;
                            } else if (LEBluetoothManager_Vendor.this.m_SendState == 1) {
                                LEBluetoothManager_Vendor.this.m_reliableBurstData.BurstTransmit_0x24();
                                LEBluetoothManager_Vendor.this.m_SendState = 2;
                            } else if (LEBluetoothManager_Vendor.this.m_SendState == 2) {
                                LEBluetoothManager_Vendor.this.m_SendState = 3;
                            } else if (LEBluetoothManager_Vendor.this.m_SendState == 3) {
                                LEBluetoothManager_Vendor.this.m_SendState = 4;
                                LEBluetoothManager_Vendor.this.m_CanSendData = true;
                            }
                        } else {
                            Log.e(LEBluetoothManager_Vendor.LOG_TAG, "onCharacteristicWrite failure... 4");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0, android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i11) {
            synchronized (LEBluetoothManager_Vendor.this.mBTConnectLock) {
                try {
                    if (i11 == 0) {
                        Log.i(LEBluetoothManager_Vendor.LOG_TAG, "onDescriptorWrite success for one.");
                        if (bluetoothGattDescriptor.getCharacteristic().getUuid().equals(LEBluetoothManager.READ_UUID)) {
                            LEBluetoothManager_Vendor lEBluetoothManager_Vendor = LEBluetoothManager_Vendor.this;
                            if (lEBluetoothManager_Vendor.m_reliableBurstData.initializeReliableBurstTransmit(bluetoothGatt, lEBluetoothManager_Vendor.mBluetoothGattAirPatchCharacteristic)) {
                                Log.i(LEBluetoothManager_Vendor.LOG_TAG, "setCharacteristicNotification success...1");
                            } else {
                                Log.e(LEBluetoothManager_Vendor.LOG_TAG, "[XXX] airPatch characteristic enable failure." + LEBluetoothManager.STANDARD_DESCRIPTION_UUID);
                                LEBluetoothManager_Vendor lEBluetoothManager_Vendor2 = LEBluetoothManager_Vendor.this;
                                lEBluetoothManager_Vendor2.mBTConnectFlag = false;
                                lEBluetoothManager_Vendor2.mReconnectFlag = true;
                                lEBluetoothManager_Vendor2.mBTConnectLock.notify();
                            }
                        } else if (!bluetoothGattDescriptor.getCharacteristic().getUuid().equals(LEBluetoothManager_Vendor.AIRPATCH_UUID)) {
                            Log.e(LEBluetoothManager_Vendor.LOG_TAG, "[XXX]onDescriptorWrite wrong object." + bluetoothGattDescriptor.getCharacteristic().getUuid());
                            LEBluetoothManager_Vendor lEBluetoothManager_Vendor3 = LEBluetoothManager_Vendor.this;
                            lEBluetoothManager_Vendor3.mBTConnectFlag = false;
                            lEBluetoothManager_Vendor3.mReconnectFlag = true;
                            lEBluetoothManager_Vendor3.mBTConnectLock.notify();
                        } else if (LEBluetoothManager_Vendor.this.m_reliableBurstData.enableReliableBurstTransmit()) {
                            LEBluetoothManager_Vendor lEBluetoothManager_Vendor4 = LEBluetoothManager_Vendor.this;
                            lEBluetoothManager_Vendor4.mBTConnectFlag = true;
                            lEBluetoothManager_Vendor4.mReconnectFlag = false;
                            lEBluetoothManager_Vendor4.mBTConnectLock.notify();
                            LEBluetoothManager_Vendor.this.m_SendState = 0;
                            LEBluetoothManager_Vendor.this.m_CanSendData = false;
                            Log.i(LEBluetoothManager_Vendor.LOG_TAG, "onDescriptorWrite success for all.");
                        } else {
                            Log.e(LEBluetoothManager_Vendor.LOG_TAG, "[XXX]enableReliableBurstTransmit failure." + bluetoothGattDescriptor.getCharacteristic().getUuid());
                            LEBluetoothManager_Vendor lEBluetoothManager_Vendor5 = LEBluetoothManager_Vendor.this;
                            lEBluetoothManager_Vendor5.mBTConnectFlag = false;
                            lEBluetoothManager_Vendor5.mReconnectFlag = true;
                            lEBluetoothManager_Vendor5.mBTConnectLock.notify();
                        }
                    } else {
                        Log.e(LEBluetoothManager_Vendor.LOG_TAG, "[XXX]onDescriptorWrite failure." + bluetoothGattDescriptor.getUuid());
                        LEBluetoothManager_Vendor lEBluetoothManager_Vendor6 = LEBluetoothManager_Vendor.this;
                        lEBluetoothManager_Vendor6.mBTConnectFlag = false;
                        lEBluetoothManager_Vendor6.mReconnectFlag = true;
                        lEBluetoothManager_Vendor6.mBTConnectLock.notify();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0, android.bluetooth.BluetoothGattCallback
        public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i11) {
            Log.i(LEBluetoothManager_Vendor.LOG_TAG, "LEBluetoothManager_Vendor onReliableWriteCompleted...");
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0, android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i11) {
            synchronized (LEBluetoothManager_Vendor.this.mBTConnectLock) {
                try {
                    Log.i(LEBluetoothManager_Vendor.LOG_TAG, "onServicesDiscovered.");
                    if (i11 == 0) {
                        LEBluetoothManager_Vendor lEBluetoothManager_Vendor = LEBluetoothManager_Vendor.this;
                        UUID uuid = LEBluetoothManager.SERVER_UUID;
                        lEBluetoothManager_Vendor.mBluetoothGattService = bluetoothGatt.getService(uuid);
                        if (LEBluetoothManager_Vendor.this.mBluetoothGattService == null) {
                            Log.e(LEBluetoothManager_Vendor.LOG_TAG, "[XXX] no this server UUID." + uuid);
                            LEBluetoothManager_Vendor lEBluetoothManager_Vendor2 = LEBluetoothManager_Vendor.this;
                            lEBluetoothManager_Vendor2.mBTConnectFlag = false;
                            lEBluetoothManager_Vendor2.mReconnectFlag = true;
                            lEBluetoothManager_Vendor2.mBTConnectLock.notify();
                        } else {
                            Log.i(LEBluetoothManager_Vendor.LOG_TAG, "getService success.");
                            LEBluetoothManager_Vendor.this.m_descriptorAmount = 2;
                            LEBluetoothManager_Vendor.this.m_descriptorWritedVector.clear();
                            LEBluetoothManager_Vendor lEBluetoothManager_Vendor3 = LEBluetoothManager_Vendor.this;
                            BluetoothGattService bluetoothGattService = lEBluetoothManager_Vendor3.mBluetoothGattService;
                            UUID uuid2 = LEBluetoothManager.READ_UUID;
                            lEBluetoothManager_Vendor3.mBluetoothGattReadCharacteristic = bluetoothGattService.getCharacteristic(uuid2);
                            if (LEBluetoothManager_Vendor.this.mBluetoothGattReadCharacteristic == null) {
                                Log.e(LEBluetoothManager_Vendor.LOG_TAG, "[XXX] no this characteristic UUID:" + uuid2);
                                LEBluetoothManager_Vendor lEBluetoothManager_Vendor4 = LEBluetoothManager_Vendor.this;
                                lEBluetoothManager_Vendor4.mBTConnectFlag = false;
                                lEBluetoothManager_Vendor4.mReconnectFlag = true;
                                lEBluetoothManager_Vendor4.mBTConnectLock.notify();
                            } else {
                                LEBluetoothManager_Vendor lEBluetoothManager_Vendor5 = LEBluetoothManager_Vendor.this;
                                BluetoothGattCharacteristic bluetoothGattCharacteristic = lEBluetoothManager_Vendor5.mBluetoothGattReadCharacteristic;
                                UUID uuid3 = LEBluetoothManager.STANDARD_DESCRIPTION_UUID;
                                lEBluetoothManager_Vendor5.mBluetoothGattReadDescriptor = bluetoothGattCharacteristic.getDescriptor(uuid3);
                                if (LEBluetoothManager_Vendor.this.mBluetoothGattReadDescriptor == null) {
                                    Log.e(LEBluetoothManager_Vendor.LOG_TAG, "[XXX] no this characteristic descriptor." + uuid3);
                                    LEBluetoothManager_Vendor lEBluetoothManager_Vendor6 = LEBluetoothManager_Vendor.this;
                                    lEBluetoothManager_Vendor6.mBTConnectFlag = false;
                                    lEBluetoothManager_Vendor6.mReconnectFlag = true;
                                    lEBluetoothManager_Vendor6.mBTConnectLock.notify();
                                } else {
                                    Log.i(LEBluetoothManager_Vendor.LOG_TAG, "getCharacteristic success.");
                                    if (bluetoothGatt.setCharacteristicNotification(LEBluetoothManager_Vendor.this.mBluetoothGattReadCharacteristic, true) && LEBluetoothManager_Vendor.this.mBluetoothGattReadDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE) && bluetoothGatt.writeDescriptor(LEBluetoothManager_Vendor.this.mBluetoothGattReadDescriptor)) {
                                        Log.i(LEBluetoothManager_Vendor.LOG_TAG, "setCharacteristicNotification success...2");
                                    } else {
                                        Log.e(LEBluetoothManager_Vendor.LOG_TAG, "[XXX] read characteristic enable failure." + uuid2);
                                        LEBluetoothManager_Vendor lEBluetoothManager_Vendor7 = LEBluetoothManager_Vendor.this;
                                        lEBluetoothManager_Vendor7.mBTConnectFlag = false;
                                        lEBluetoothManager_Vendor7.mReconnectFlag = true;
                                        lEBluetoothManager_Vendor7.mBTConnectLock.notify();
                                    }
                                }
                            }
                            LEBluetoothManager_Vendor lEBluetoothManager_Vendor8 = LEBluetoothManager_Vendor.this;
                            BluetoothGattService bluetoothGattService2 = lEBluetoothManager_Vendor8.mBluetoothGattService;
                            UUID uuid4 = LEBluetoothManager_Vendor.AIRPATCH_UUID;
                            lEBluetoothManager_Vendor8.mBluetoothGattAirPatchCharacteristic = bluetoothGattService2.getCharacteristic(uuid4);
                            if (LEBluetoothManager_Vendor.this.mBluetoothGattAirPatchCharacteristic == null) {
                                Log.e(LEBluetoothManager_Vendor.LOG_TAG, "[XXX] no this airPatch characteristic UUID:" + uuid4);
                                LEBluetoothManager_Vendor lEBluetoothManager_Vendor9 = LEBluetoothManager_Vendor.this;
                                lEBluetoothManager_Vendor9.mBTConnectFlag = false;
                                lEBluetoothManager_Vendor9.mReconnectFlag = true;
                                lEBluetoothManager_Vendor9.mBTConnectLock.notify();
                            }
                        }
                    } else {
                        Log.e(LEBluetoothManager_Vendor.LOG_TAG, "onServicesDiscovered failure.");
                        LEBluetoothManager_Vendor lEBluetoothManager_Vendor10 = LEBluetoothManager_Vendor.this;
                        lEBluetoothManager_Vendor10.mBTConnectFlag = false;
                        lEBluetoothManager_Vendor10.mReconnectFlag = true;
                        lEBluetoothManager_Vendor10.mBTConnectLock.notify();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0, android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            if (bluetoothGattCharacteristic.getUuid().equals(LEBluetoothManager_Vendor.AIRPATCH_UUID)) {
                Log.i(LEBluetoothManager_Vendor.LOG_TAG, "onCharacteristicChanged len:" + bluetoothGattCharacteristic.getValue().length);
                Log.i(LEBluetoothManager_Vendor.LOG_TAG, "AirPatch Decoding...");
                int iDecodeReliableBurstTransmitEvent = LEBluetoothManager_Vendor.this.m_reliableBurstData.decodeReliableBurstTransmitEvent(bluetoothGattCharacteristic.getValue(), 0, bluetoothGattCharacteristic.getValue().length, LEBluetoothManager_Vendor.this.mBleParam);
                if (iDecodeReliableBurstTransmitEvent == 3) {
                    if (LEBluetoothManager_Vendor.this.m_SendState == 0) {
                        LEBluetoothManager_Vendor.this.m_SendState = 1;
                        return;
                    } else {
                        if (LEBluetoothManager_Vendor.this.m_SendState == 1) {
                            LEBluetoothManager_Vendor.this.m_reliableBurstData.BurstTransmit_0x24();
                            LEBluetoothManager_Vendor.this.m_SendState = 2;
                            return;
                        }
                        return;
                    }
                }
                if (iDecodeReliableBurstTransmitEvent == 4) {
                    if (LEBluetoothManager_Vendor.this.m_SendState == 2) {
                        LEBluetoothManager_Vendor.this.m_SendState = 3;
                        return;
                    } else {
                        if (LEBluetoothManager_Vendor.this.m_SendState == 3) {
                            LEBluetoothManager_Vendor.this.m_SendState = 4;
                            LEBluetoothManager_Vendor.this.m_CanSendData = true;
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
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
    public int WriteData(byte[] bArr) throws InterruptedException {
        int i11 = 1;
        if (this.mBluetoothGattWriteCharacteristic.getWriteType() != 1) {
            this.mBluetoothGattWriteCharacteristic.setWriteType(1);
        }
        int i12 = 0;
        while (true) {
            if (i12 >= 1000) {
                break;
            }
            if (this.m_CanSendData) {
                Log.w(LOG_TAG, " >>> now can send data...");
                break;
            }
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            i12++;
        }
        int iTransmitSize = this.m_reliableBurstData.transmitSize();
        Log.i(LOG_TAG, "MTU_SIZE = " + iTransmitSize);
        if (bArr == null) {
            return -1;
        }
        int length = ((bArr.length + iTransmitSize) - 1) / iTransmitSize;
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.mBluetoothGattWriteCharacteristic;
        if (bluetoothGatt == null || bluetoothGattCharacteristic == null) {
            Log.e(LOG_TAG, "[XXX]Write Data BluetoothGatt & BluetoothGattCharacteristic == null.");
            return -2;
        }
        synchronized (this.mBTWriteLock) {
            int i13 = 0;
            while (i13 < bArr.length) {
                try {
                    int length2 = i11 == length ? bArr.length - i13 : iTransmitSize;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= 600) {
                            break;
                        }
                        if (this.m_reliableBurstData.canSendReliableBurstTransmit()) {
                            Log.w(LOG_TAG, " >>> now can send it...");
                            break;
                        }
                        Log.w(LOG_TAG, " >>> can not send reliable data...");
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException e12) {
                            e12.printStackTrace();
                        }
                        i14++;
                    }
                    if (!this.m_reliableBurstData.canSendReliableBurstTransmit()) {
                        Log.e(LOG_TAG, " >>> send reliable data fail...");
                        return -8;
                    }
                    byte[] bArr2 = new byte[length2];
                    this.mCurrentWriteBlock = bArr2;
                    System.arraycopy(bArr, i13, bArr2, 0, length2);
                    this.mBTWriteFlag = false;
                    Log.i(LOG_TAG, ">>> Ready to writeCharacteristic...size = " + this.mCurrentWriteBlock.length);
                    if (!this.m_reliableBurstData.reliableBurstTransmit(this.mCurrentWriteBlock, bluetoothGattCharacteristic)) {
                        Log.e(LOG_TAG, "[XXX]WriteData writeCharacteristic failure.");
                        return -3;
                    }
                    try {
                        this.mBTWriteLock.wait(6000L);
                        if (!this.mBTWriteFlag) {
                            Log.e(LOG_TAG, "mBTWriteLock wait failure 3: ");
                            return -5;
                        }
                        i13 += iTransmitSize;
                        i11++;
                    } catch (Exception e13) {
                        Log.e(LOG_TAG, "mBTWriteLock wait interrupt 3: " + e13.toString());
                        e13.printStackTrace();
                        return -4;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return 0;
        }
    }

    @Override // com.landicorp.liu.comm.api.LEBluetoothManager, com.landicorp.robert.comm.api.CommunicationManagerBase
    public CommunicationManagerBase.DeviceCommunicationChannel getDeviceCommunicationChannel() {
        return CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_VENDOR;
    }

    public LEBluetoothManager_Vendor(Context context) {
        super(context);
        this.m_descriptorAmount = 2;
        this.m_descriptorWritedVector = new HashSet();
        this.mBluetoothGattAirPatchCharacteristic = null;
        this.mBluetoothGattAirPatchDescriptor = null;
        this.m_reliableBurstData = new ReliableBurstData();
        this.m_SendState = 0;
        this.m_CanSendData = false;
        this.mGattCallback = new BluetoothGattCallback_Vendor();
    }

    /* renamed from: getInstance, reason: collision with other method in class */
    public static synchronized LEBluetoothManager_Vendor m170493getInstance(Context context) {
        LEBluetoothManager_Vendor lEBluetoothManager_Vendor = mManagerInstance_ventor;
        if (lEBluetoothManager_Vendor != null) {
            return lEBluetoothManager_Vendor;
        }
        if (context == null) {
            return null;
        }
        LEBluetoothManager_Vendor lEBluetoothManager_Vendor2 = new LEBluetoothManager_Vendor(context);
        mManagerInstance_ventor = lEBluetoothManager_Vendor2;
        return lEBluetoothManager_Vendor2;
    }

    /* renamed from: getInstance, reason: collision with other method in class */
    public static synchronized LEBluetoothManager_Vendor m170492getInstance() {
        LEBluetoothManager_Vendor lEBluetoothManager_Vendor = mManagerInstance_ventor;
        if (lEBluetoothManager_Vendor != null) {
            return lEBluetoothManager_Vendor;
        }
        return null;
    }
}
