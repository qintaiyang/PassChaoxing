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
public class LEBluetoothManager_VendorRaw extends LEBluetoothManager_Raw {
    private static final String LOG_TAG = "LEBluetoothManager_VendorRaw";
    protected volatile BluetoothGattCharacteristic mBluetoothGattAirPatchCharacteristic;
    protected volatile BluetoothGattDescriptor mBluetoothGattAirPatchDescriptor;
    protected final BluetoothGattCallback mGattCallback;
    private boolean m_CanSendData;
    private int m_SendState;
    protected volatile int m_descriptorAmount;
    protected Set<UUID> m_descriptorWritedVector;
    protected ReliableBurstData m_reliableBurstData;
    protected static final UUID AIRPATCH_UUID = UUID.fromString("49535343-aca3-481c-91ec-d85e28a60318");
    private static LEBluetoothManager_VendorRaw mManagerInstance_ventorRaw = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class BluetoothGattCallback_Vendor extends LEBluetoothManager.BluetoothGattCallback_0 {
        public BluetoothGattCallback_Vendor() {
            super();
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0, android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i11) {
            Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "LEBluetoothManager_VendorRaw onCharacteristicWrite...");
            synchronized (LEBluetoothManager_VendorRaw.this.mBTWriteLock) {
                try {
                    if (bluetoothGattCharacteristic.getUuid().equals(LEBluetoothManager.WRITE_UUID)) {
                        Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "onCharacteristicWrite...write operator...");
                        if (i11 == 0 && bluetoothGattCharacteristic.getValue().equals(LEBluetoothManager_VendorRaw.this.mCurrentWriteBlock)) {
                            Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "onCharacteristicWrite success... 5");
                            LEBluetoothManager_VendorRaw.this.mBTWriteFlag = true;
                        } else {
                            Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "onCharacteristicWrite failure... 5");
                            LEBluetoothManager_VendorRaw.this.mBTWriteFlag = false;
                        }
                        LEBluetoothManager_VendorRaw.this.mBTWriteLock.notify();
                    } else if (bluetoothGattCharacteristic.getUuid().equals(LEBluetoothManager_VendorRaw.AIRPATCH_UUID)) {
                        Log.w(LEBluetoothManager_VendorRaw.LOG_TAG, "onCharacteristicWrite..." + bluetoothGattCharacteristic.getUuid() + ",status=" + i11);
                        if (i11 == 0) {
                            Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "onCharacteristicWrite success... 6");
                            if (LEBluetoothManager_VendorRaw.this.m_SendState == 0) {
                                LEBluetoothManager_VendorRaw.this.m_SendState = 1;
                            } else if (LEBluetoothManager_VendorRaw.this.m_SendState == 1) {
                                LEBluetoothManager_VendorRaw.this.m_reliableBurstData.BurstTransmit_0x24();
                                LEBluetoothManager_VendorRaw.this.m_SendState = 2;
                            } else if (LEBluetoothManager_VendorRaw.this.m_SendState == 2) {
                                LEBluetoothManager_VendorRaw.this.m_SendState = 3;
                            } else if (LEBluetoothManager_VendorRaw.this.m_SendState == 3) {
                                LEBluetoothManager_VendorRaw.this.m_SendState = 4;
                                LEBluetoothManager_VendorRaw.this.m_CanSendData = true;
                            }
                        } else {
                            Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "onCharacteristicWrite failure... 6");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0, android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i11) {
            synchronized (LEBluetoothManager_VendorRaw.this.mBTConnectLock) {
                try {
                    if (i11 == 0) {
                        Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "onDescriptorWrite success for one.");
                        if (bluetoothGattDescriptor.getCharacteristic().getUuid().equals(LEBluetoothManager.READ_UUID)) {
                            LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw = LEBluetoothManager_VendorRaw.this;
                            if (lEBluetoothManager_VendorRaw.m_reliableBurstData.initializeReliableBurstTransmit(bluetoothGatt, lEBluetoothManager_VendorRaw.mBluetoothGattAirPatchCharacteristic)) {
                                Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "setCharacteristicNotification success...1");
                            } else {
                                Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX] airPatch characteristic enable failure." + LEBluetoothManager.STANDARD_DESCRIPTION_UUID);
                                LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw2 = LEBluetoothManager_VendorRaw.this;
                                lEBluetoothManager_VendorRaw2.mBTConnectFlag = false;
                                lEBluetoothManager_VendorRaw2.mReconnectFlag = true;
                                lEBluetoothManager_VendorRaw2.mBTConnectLock.notify();
                            }
                        } else if (bluetoothGattDescriptor.getCharacteristic().getUuid().equals(LEBluetoothManager.HEALTH_UUID)) {
                            Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "set health CharacteristicNotification success");
                            if (LEBluetoothManager_VendorRaw.this.m_reliableBurstData.enableReliableBurstTransmit()) {
                                LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw3 = LEBluetoothManager_VendorRaw.this;
                                lEBluetoothManager_VendorRaw3.mBTConnectFlag = true;
                                lEBluetoothManager_VendorRaw3.mReconnectFlag = false;
                                lEBluetoothManager_VendorRaw3.mBTConnectLock.notify();
                                LEBluetoothManager_VendorRaw.this.m_SendState = 0;
                                LEBluetoothManager_VendorRaw.this.m_CanSendData = false;
                                Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "onDescriptorWrite success for all.");
                            } else {
                                Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX]enableReliableBurstTransmit failure." + bluetoothGattDescriptor.getCharacteristic().getUuid());
                                LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw4 = LEBluetoothManager_VendorRaw.this;
                                lEBluetoothManager_VendorRaw4.mBTConnectFlag = false;
                                lEBluetoothManager_VendorRaw4.mReconnectFlag = true;
                                lEBluetoothManager_VendorRaw4.mBTConnectLock.notify();
                            }
                        } else if (!bluetoothGattDescriptor.getCharacteristic().getUuid().equals(LEBluetoothManager_VendorRaw.AIRPATCH_UUID)) {
                            Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX]onDescriptorWrite wrong object." + bluetoothGattDescriptor.getCharacteristic().getUuid());
                            LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw5 = LEBluetoothManager_VendorRaw.this;
                            lEBluetoothManager_VendorRaw5.mBTConnectFlag = false;
                            lEBluetoothManager_VendorRaw5.mReconnectFlag = true;
                            lEBluetoothManager_VendorRaw5.mBTConnectLock.notify();
                        } else if (LEBluetoothManager_VendorRaw.this.initHealth(bluetoothGatt)) {
                            Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "initHealth success.");
                        } else {
                            Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX] healthPatch characteristic enable failure." + LEBluetoothManager.STANDARD_DESCRIPTION_UUID);
                            if (LEBluetoothManager_VendorRaw.this.m_reliableBurstData.enableReliableBurstTransmit()) {
                                LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw6 = LEBluetoothManager_VendorRaw.this;
                                lEBluetoothManager_VendorRaw6.mBTConnectFlag = true;
                                lEBluetoothManager_VendorRaw6.mReconnectFlag = false;
                                lEBluetoothManager_VendorRaw6.mBTConnectLock.notify();
                                LEBluetoothManager_VendorRaw.this.m_SendState = 0;
                                LEBluetoothManager_VendorRaw.this.m_CanSendData = false;
                                Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "onDescriptorWrite success for all.");
                            } else {
                                Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX]enableReliableBurstTransmit failure." + bluetoothGattDescriptor.getCharacteristic().getUuid());
                                LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw7 = LEBluetoothManager_VendorRaw.this;
                                lEBluetoothManager_VendorRaw7.mBTConnectFlag = false;
                                lEBluetoothManager_VendorRaw7.mReconnectFlag = true;
                                lEBluetoothManager_VendorRaw7.mBTConnectLock.notify();
                            }
                        }
                    } else {
                        Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX]onDescriptorWrite failure." + bluetoothGattDescriptor.getUuid());
                        LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw8 = LEBluetoothManager_VendorRaw.this;
                        lEBluetoothManager_VendorRaw8.mBTConnectFlag = false;
                        lEBluetoothManager_VendorRaw8.mReconnectFlag = true;
                        lEBluetoothManager_VendorRaw8.mBTConnectLock.notify();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0, android.bluetooth.BluetoothGattCallback
        public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i11) {
            Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "LEBluetoothManager_VendorRaw onReliableWriteCompleted...");
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0, android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i11) {
            synchronized (LEBluetoothManager_VendorRaw.this.mBTConnectLock) {
                try {
                    Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "onServicesDiscovered.");
                    if (i11 == 0) {
                        LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw = LEBluetoothManager_VendorRaw.this;
                        UUID uuid = LEBluetoothManager.SERVER_UUID;
                        lEBluetoothManager_VendorRaw.mBluetoothGattService = bluetoothGatt.getService(uuid);
                        if (LEBluetoothManager_VendorRaw.this.mBluetoothGattService == null) {
                            Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX] no this server UUID." + uuid);
                            LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw2 = LEBluetoothManager_VendorRaw.this;
                            lEBluetoothManager_VendorRaw2.mBTConnectFlag = false;
                            lEBluetoothManager_VendorRaw2.mReconnectFlag = true;
                            lEBluetoothManager_VendorRaw2.mBTConnectLock.notify();
                        } else {
                            Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "getService success.");
                            LEBluetoothManager_VendorRaw.this.m_descriptorAmount = 2;
                            LEBluetoothManager_VendorRaw.this.m_descriptorWritedVector.clear();
                            LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw3 = LEBluetoothManager_VendorRaw.this;
                            BluetoothGattService bluetoothGattService = lEBluetoothManager_VendorRaw3.mBluetoothGattService;
                            UUID uuid2 = LEBluetoothManager.READ_UUID;
                            lEBluetoothManager_VendorRaw3.mBluetoothGattReadCharacteristic = bluetoothGattService.getCharacteristic(uuid2);
                            if (LEBluetoothManager_VendorRaw.this.mBluetoothGattReadCharacteristic == null) {
                                Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX] no this characteristic UUID:" + uuid2);
                                LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw4 = LEBluetoothManager_VendorRaw.this;
                                lEBluetoothManager_VendorRaw4.mBTConnectFlag = false;
                                lEBluetoothManager_VendorRaw4.mReconnectFlag = true;
                                lEBluetoothManager_VendorRaw4.mBTConnectLock.notify();
                            } else {
                                LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw5 = LEBluetoothManager_VendorRaw.this;
                                BluetoothGattCharacteristic bluetoothGattCharacteristic = lEBluetoothManager_VendorRaw5.mBluetoothGattReadCharacteristic;
                                UUID uuid3 = LEBluetoothManager.STANDARD_DESCRIPTION_UUID;
                                lEBluetoothManager_VendorRaw5.mBluetoothGattReadDescriptor = bluetoothGattCharacteristic.getDescriptor(uuid3);
                                if (LEBluetoothManager_VendorRaw.this.mBluetoothGattReadDescriptor == null) {
                                    Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX] no this characteristic descriptor." + uuid3);
                                    LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw6 = LEBluetoothManager_VendorRaw.this;
                                    lEBluetoothManager_VendorRaw6.mBTConnectFlag = false;
                                    lEBluetoothManager_VendorRaw6.mReconnectFlag = true;
                                    lEBluetoothManager_VendorRaw6.mBTConnectLock.notify();
                                } else {
                                    Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "getCharacteristic success.");
                                    if (bluetoothGatt.setCharacteristicNotification(LEBluetoothManager_VendorRaw.this.mBluetoothGattReadCharacteristic, true) && LEBluetoothManager_VendorRaw.this.mBluetoothGattReadDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE) && bluetoothGatt.writeDescriptor(LEBluetoothManager_VendorRaw.this.mBluetoothGattReadDescriptor)) {
                                        Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "setCharacteristicNotification success...2");
                                    } else {
                                        Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX] read characteristic enable failure." + uuid2);
                                        LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw7 = LEBluetoothManager_VendorRaw.this;
                                        lEBluetoothManager_VendorRaw7.mBTConnectFlag = false;
                                        lEBluetoothManager_VendorRaw7.mReconnectFlag = true;
                                        lEBluetoothManager_VendorRaw7.mBTConnectLock.notify();
                                    }
                                }
                            }
                            LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw8 = LEBluetoothManager_VendorRaw.this;
                            BluetoothGattService bluetoothGattService2 = lEBluetoothManager_VendorRaw8.mBluetoothGattService;
                            UUID uuid4 = LEBluetoothManager_VendorRaw.AIRPATCH_UUID;
                            lEBluetoothManager_VendorRaw8.mBluetoothGattAirPatchCharacteristic = bluetoothGattService2.getCharacteristic(uuid4);
                            if (LEBluetoothManager_VendorRaw.this.mBluetoothGattAirPatchCharacteristic == null) {
                                Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX] no this airPatch characteristic UUID:" + uuid4);
                                LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw9 = LEBluetoothManager_VendorRaw.this;
                                lEBluetoothManager_VendorRaw9.mBTConnectFlag = false;
                                lEBluetoothManager_VendorRaw9.mReconnectFlag = true;
                                lEBluetoothManager_VendorRaw9.mBTConnectLock.notify();
                            }
                        }
                        LEBluetoothManager_VendorRaw.this.mHealthGattService = null;
                        LEBluetoothManager_VendorRaw.this.mHealthGattReadCharacteristic = null;
                        LEBluetoothManager_VendorRaw.this.mHealthGattReadDescriptor = null;
                        LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw10 = LEBluetoothManager_VendorRaw.this;
                        UUID uuid5 = LEBluetoothManager.HEALTH_SERVER_UUID;
                        lEBluetoothManager_VendorRaw10.mHealthGattService = bluetoothGatt.getService(uuid5);
                        if (LEBluetoothManager_VendorRaw.this.mHealthGattService == null) {
                            Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX] no this health server UUID." + uuid5);
                        } else {
                            Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "get health Service success.");
                            LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw11 = LEBluetoothManager_VendorRaw.this;
                            BluetoothGattService bluetoothGattService3 = lEBluetoothManager_VendorRaw11.mHealthGattService;
                            UUID uuid6 = LEBluetoothManager.HEALTH_UUID;
                            lEBluetoothManager_VendorRaw11.mHealthGattReadCharacteristic = bluetoothGattService3.getCharacteristic(uuid6);
                            if (LEBluetoothManager_VendorRaw.this.mHealthGattReadCharacteristic == null) {
                                Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "[XXX] no this health characteristic UUID:" + uuid6);
                            } else {
                                Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "get health Characteristic success.");
                            }
                        }
                    } else {
                        Log.e(LEBluetoothManager_VendorRaw.LOG_TAG, "onServicesDiscovered failure.");
                        LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw12 = LEBluetoothManager_VendorRaw.this;
                        lEBluetoothManager_VendorRaw12.mBTConnectFlag = false;
                        lEBluetoothManager_VendorRaw12.mReconnectFlag = true;
                        lEBluetoothManager_VendorRaw12.mBTConnectLock.notify();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.landicorp.liu.comm.api.LEBluetoothManager.BluetoothGattCallback_0, android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            if (bluetoothGattCharacteristic.getUuid().equals(LEBluetoothManager_VendorRaw.AIRPATCH_UUID)) {
                Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "onCharacteristicChanged len:" + bluetoothGattCharacteristic.getValue().length);
                Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "AirPatch Decoding...");
                int iDecodeReliableBurstTransmitEvent = LEBluetoothManager_VendorRaw.this.m_reliableBurstData.decodeReliableBurstTransmitEvent(bluetoothGattCharacteristic.getValue(), 0, bluetoothGattCharacteristic.getValue().length, LEBluetoothManager_VendorRaw.this.mBleParam);
                if (iDecodeReliableBurstTransmitEvent == 3) {
                    if (LEBluetoothManager_VendorRaw.this.m_SendState == 0) {
                        LEBluetoothManager_VendorRaw.this.m_SendState = 1;
                        return;
                    } else {
                        if (LEBluetoothManager_VendorRaw.this.m_SendState == 1) {
                            LEBluetoothManager_VendorRaw.this.m_reliableBurstData.BurstTransmit_0x24();
                            LEBluetoothManager_VendorRaw.this.m_SendState = 2;
                            return;
                        }
                        return;
                    }
                }
                if (iDecodeReliableBurstTransmitEvent == 4) {
                    if (LEBluetoothManager_VendorRaw.this.m_SendState == 2) {
                        LEBluetoothManager_VendorRaw.this.m_SendState = 3;
                        return;
                    } else {
                        if (LEBluetoothManager_VendorRaw.this.m_SendState == 3) {
                            LEBluetoothManager_VendorRaw.this.m_SendState = 4;
                            LEBluetoothManager_VendorRaw.this.m_CanSendData = true;
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (bluetoothGattCharacteristic.getUuid().equals(LEBluetoothManager.HEALTH_UUID)) {
                Log.i(LEBluetoothManager_VendorRaw.LOG_TAG, "health onCharacteristicChanged len:" + bluetoothGattCharacteristic.getValue().length);
                LEBluetoothManager.CallBackHandler callBackHandler = LEBluetoothManager_VendorRaw.this.mCallBackHandler;
                if (callBackHandler != null) {
                    callBackHandler.PostMessageForHealthData(bluetoothGattCharacteristic.getValue(), LEBluetoothManager_VendorRaw.this.mWeakRefCommCallback.get());
                    return;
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

    @Override // com.landicorp.liu.comm.api.LEBluetoothManager_Raw, com.landicorp.liu.comm.api.LEBluetoothManager, com.landicorp.robert.comm.api.CommunicationManagerBase
    public CommunicationManagerBase.DeviceCommunicationChannel getDeviceCommunicationChannel() {
        return CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_VENDOR_RAW;
    }

    public boolean initHealth(BluetoothGatt bluetoothGatt) {
        if (this.mHealthGattReadCharacteristic == null) {
            Log.e(LOG_TAG, "mHealthGattReadCharacteristic is null.");
            return false;
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.mHealthGattReadCharacteristic;
        UUID uuid = LEBluetoothManager.STANDARD_DESCRIPTION_UUID;
        this.mHealthGattReadDescriptor = bluetoothGattCharacteristic.getDescriptor(uuid);
        if (this.mHealthGattReadDescriptor == null) {
            Log.e(LOG_TAG, "[XXX] no this health characteristic descriptor." + uuid);
            return false;
        }
        Log.i(LOG_TAG, "get health Descriptor success.");
        if (!bluetoothGatt.setCharacteristicNotification(this.mHealthGattReadCharacteristic, true)) {
            Log.e(LOG_TAG, "set health CharacteristicNotification failure...");
            return false;
        }
        this.mHealthGattReadDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
        if (bluetoothGatt.writeDescriptor(this.mHealthGattReadDescriptor)) {
            return true;
        }
        Log.e(LOG_TAG, "set health CharacteristicNotification failure...");
        return false;
    }

    public LEBluetoothManager_VendorRaw(Context context) {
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
    public static synchronized LEBluetoothManager_VendorRaw m170495getInstance(Context context) {
        LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw = mManagerInstance_ventorRaw;
        if (lEBluetoothManager_VendorRaw != null) {
            return lEBluetoothManager_VendorRaw;
        }
        if (context == null) {
            return null;
        }
        LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw2 = new LEBluetoothManager_VendorRaw(context);
        mManagerInstance_ventorRaw = lEBluetoothManager_VendorRaw2;
        return lEBluetoothManager_VendorRaw2;
    }

    /* renamed from: getInstance, reason: collision with other method in class */
    public static synchronized LEBluetoothManager_VendorRaw m170494getInstance() {
        LEBluetoothManager_VendorRaw lEBluetoothManager_VendorRaw = mManagerInstance_ventorRaw;
        if (lEBluetoothManager_VendorRaw != null) {
            return lEBluetoothManager_VendorRaw;
        }
        return null;
    }
}
