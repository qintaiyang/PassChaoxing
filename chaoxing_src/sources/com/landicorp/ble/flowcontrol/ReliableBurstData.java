package com.landicorp.ble.flowcontrol;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.util.Log;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.setting.BleCommParam;
import java.lang.ref.WeakReference;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ReliableBurstData {
    private static final String LOG_TAG = "ReliableBurstData";
    protected static final String POSTFIX = "-0000-1000-8000-00805f9b34fb";
    protected static final String PREFIX = "0000";
    protected static final UUID STANDARD_DESCRIPTION_UUID = uuidFromStr("2902");
    private static final String m_version = "0.9";
    private BluetoothGattCharacteristic m_airPatchCharacteristic;
    private BluetoothGattDescriptor m_airPatchDescriptor;
    private BluetoothGatt m_bluetoothGatt;
    private volatile int m_credits;
    private volatile int m_creditsAdd;
    private WeakReference<ReliableBurstDataDelegate> m_delegate;
    private Object m_lockObject;
    private volatile int m_transmitSize;

    public ReliableBurstData(ReliableBurstDataDelegate reliableBurstDataDelegate) {
        this.m_transmitSize = 20;
        this.m_credits = 0;
        this.m_creditsAdd = 0;
        this.m_bluetoothGatt = null;
        this.m_airPatchCharacteristic = null;
        this.m_airPatchDescriptor = null;
        this.m_delegate = new WeakReference<>(null);
        this.m_lockObject = new Object();
        this.m_delegate = new WeakReference<>(reliableBurstDataDelegate);
    }

    public boolean canDisconnect() {
        return true;
    }

    public static UUID uuidFromStr(String str) {
        if (!str.matches(".{4}")) {
            return null;
        }
        return UUID.fromString(PREFIX + str + POSTFIX);
    }

    public static String version() {
        return m_version;
    }

    public boolean BurstTransmit_0x24() {
        synchronized (this.m_lockObject) {
            try {
                this.m_airPatchCharacteristic.setValue(new byte[]{ISO7816.INS_CHANGE_REF_DATA});
                Log.d(LOG_TAG, " ready to writeCharacteristic for airpatch 0x24");
                if (this.m_bluetoothGatt.writeCharacteristic(this.m_airPatchCharacteristic)) {
                    Log.e(LOG_TAG, " writeCharacteristic for airpatch 0x24");
                    return true;
                }
                Log.e(LOG_TAG, " writeCharacteristic for airpatch 0x24 failure.");
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean canSendReliableBurstTransmit() {
        synchronized (this.m_lockObject) {
            try {
                return this.m_credits > 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int decodeReliableBurstTransmitEvent(byte[] bArr, int i11, int i12, BleCommParam bleCommParam) {
        synchronized (this.m_lockObject) {
            try {
                if (bArr == null) {
                    return -1;
                }
                if (i11 + i12 > bArr.length) {
                    return -2;
                }
                if (i12 < 2) {
                    return -3;
                }
                if (bArr[i11] == 0) {
                    byte b11 = bArr[i11 + 1];
                    if (b11 == 3) {
                        Log.d(LOG_TAG, "Recv 0x03");
                        this.m_credits = 0;
                        this.m_transmitSize = 20;
                        return 3;
                    }
                    if (b11 == 36) {
                        Log.d(LOG_TAG, "Recv 0x24");
                        int i13 = ((((bArr[i11 + 2] << 8) & 65280) | (bArr[i11 + 3] & 255)) & 65535) - 3;
                        if (i13 < 20) {
                            this.m_transmitSize = 20;
                        } else if (bleCommParam != null) {
                            this.m_transmitSize = bleCommParam.XCP_getMtu();
                            if (this.m_transmitSize == 0) {
                                this.m_transmitSize = i13;
                            }
                        } else {
                            this.m_transmitSize = i13;
                        }
                        int i14 = bArr[i11 + 4] & 255;
                        this.m_creditsAdd = i14;
                        this.m_credits += i14;
                        Log.e(LOG_TAG, " credit = " + this.m_credits + "| add = " + i14 + " | mtu = " + this.m_transmitSize);
                        return 4;
                    }
                }
                return 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean enableReliableBurstTransmit() {
        synchronized (this.m_lockObject) {
            try {
                this.m_airPatchCharacteristic.setValue(new byte[]{3});
                Log.d(LOG_TAG, " ready to writeCharacteristic for airpatch 0x03");
                if (this.m_bluetoothGatt.writeCharacteristic(this.m_airPatchCharacteristic)) {
                    Log.e(LOG_TAG, " writeCharacteristic airpatch 0x03.");
                    return true;
                }
                Log.e(LOG_TAG, " writeCharacteristic airpatch 0x03 failure.");
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean initializeReliableBurstTransmit(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        synchronized (this.m_lockObject) {
            try {
                this.m_bluetoothGatt = bluetoothGatt;
                this.m_airPatchCharacteristic = bluetoothGattCharacteristic;
                bluetoothGattCharacteristic.setWriteType(2);
                BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(STANDARD_DESCRIPTION_UUID);
                this.m_airPatchDescriptor = descriptor;
                if (descriptor == null) {
                    Log.e(LOG_TAG, "getDescriptor failure...");
                    return false;
                }
                if (!bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true)) {
                    Log.e(LOG_TAG, "setCharacteristicNotification failure...");
                    return false;
                }
                this.m_airPatchDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                if (bluetoothGatt.writeDescriptor(this.m_airPatchDescriptor)) {
                    return true;
                }
                Log.e(LOG_TAG, "setCharacteristicNotification failure...");
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean reliableBurstTransmit(byte[] bArr, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        synchronized (this.m_lockObject) {
            try {
                if (this.m_bluetoothGatt == null) {
                    return false;
                }
                this.m_credits--;
                Log.w(LOG_TAG, "after write credit = " + this.m_credits);
                bluetoothGattCharacteristic.setValue(bArr);
                return this.m_bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int transmitSize() {
        int i11;
        synchronized (this.m_lockObject) {
            i11 = this.m_transmitSize;
        }
        return i11;
    }

    public ReliableBurstData() {
        this.m_transmitSize = 20;
        this.m_credits = 0;
        this.m_creditsAdd = 0;
        this.m_bluetoothGatt = null;
        this.m_airPatchCharacteristic = null;
        this.m_airPatchDescriptor = null;
        this.m_delegate = new WeakReference<>(null);
        this.m_lockObject = new Object();
    }
}
