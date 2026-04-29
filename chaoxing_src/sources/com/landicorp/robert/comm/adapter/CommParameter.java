package com.landicorp.robert.comm.adapter;

import com.landicorp.liu.comm.api.BluetoothCommParam;
import com.landicorp.robert.comm.setting.AudioCommParam;
import com.landicorp.robert.comm.setting.BleCommParam;
import com.landicorp.robert.comm.setting.CommParamLoader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CommParameter {

    /* renamed from: $SWITCH_TABLE$com$landicorp$robert$comm$adapter$CommParameter$CommParamType */
    private static /* synthetic */ int[] f108354x1e7c642d = null;
    private static final String STR_COMM_AUDIOJACK_NAME = "audio";
    private static final String STR_COMM_BLE_NAME = "ble";
    private AudioCommParam mAudioCommParam;
    private BleCommParam mBleCommParam;
    private CommParamLoader<BleCommParam> mBleCommParamLoader;
    private BluetoothCommParam mBluetoothCommParam;
    private CommParamLoader<AudioCommParam> mCommParamLoader;
    private CommParamType mCommParamType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CommParamType {
        TYPE_AUDIOJACK,
        TYPE_BLUETOOTH,
        TYPE_BLE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static CommParamType[] valuesCustom() {
            CommParamType[] commParamTypeArrValuesCustom = values();
            int length = commParamTypeArrValuesCustom.length;
            CommParamType[] commParamTypeArr = new CommParamType[length];
            System.arraycopy(commParamTypeArrValuesCustom, 0, commParamTypeArr, 0, length);
            return commParamTypeArr;
        }
    }

    public CommParameter() {
        this.mAudioCommParam = new AudioCommParam();
        this.mBluetoothCommParam = new BluetoothCommParam();
        this.mBleCommParamLoader = new CommParamLoader<>(STR_COMM_BLE_NAME);
        this.mCommParamLoader = new CommParamLoader<>("audio");
    }

    public synchronized boolean load(String str) {
        AudioCommParam audioCommParamLoadFromFileSystem = this.mCommParamLoader.LoadFromFileSystem(str);
        this.mAudioCommParam = audioCommParamLoadFromFileSystem;
        if (audioCommParamLoadFromFileSystem == null) {
            return false;
        }
        this.mCommParamType = CommParamType.TYPE_AUDIOJACK;
        return true;
    }

    public synchronized boolean loadBle(String str) {
        BleCommParam bleCommParamLoadFromFileSystem = this.mBleCommParamLoader.LoadFromFileSystem(str);
        this.mBleCommParam = bleCommParamLoadFromFileSystem;
        if (bleCommParamLoadFromFileSystem == null) {
            return false;
        }
        this.mCommParamType = CommParamType.TYPE_BLE;
        return true;
    }

    public synchronized boolean save(String str) {
        AudioCommParam audioCommParam = this.mAudioCommParam;
        if (audioCommParam == null) {
            return false;
        }
        return this.mCommParamLoader.SaveToFileSystem(str, audioCommParam);
    }

    public synchronized boolean saveBle(String str) {
        BleCommParam bleCommParam = this.mBleCommParam;
        if (bleCommParam == null) {
            return false;
        }
        return this.mBleCommParamLoader.SaveToFileSystem(str, bleCommParam);
    }

    public synchronized String toString() {
        String str;
        str = "";
        if (this.mAudioCommParam != null) {
            str = "" + this.mAudioCommParam.toString();
        }
        return str;
    }

    public synchronized String toStringBle() {
        String str;
        str = "";
        if (this.mBleCommParam != null) {
            str = "" + this.mBleCommParam.toString();
        }
        return str;
    }

    /* renamed from: $SWITCH_TABLE$com$landicorp$robert$comm$adapter$CommParameter$CommParamType */
    public static /* synthetic */ int[] m114702x1e7c642d() {
        int[] iArr = f108354x1e7c642d;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[CommParamType.valuesCustom().length];
        try {
            iArr2[CommParamType.TYPE_AUDIOJACK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[CommParamType.TYPE_BLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[CommParamType.TYPE_BLUETOOTH.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        f108354x1e7c642d = iArr2;
        return iArr2;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public synchronized CommParameter m170497clone() {
        CommParameter commParameter;
        try {
            try {
                commParameter = (CommParameter) super.clone();
                AudioCommParam audioCommParam = this.mAudioCommParam;
                if (audioCommParam != null) {
                    commParameter.mAudioCommParam = audioCommParam.m170498clone();
                } else {
                    commParameter.mAudioCommParam = null;
                }
                BluetoothCommParam bluetoothCommParam = this.mBluetoothCommParam;
                if (bluetoothCommParam != null) {
                    commParameter.mBluetoothCommParam = bluetoothCommParam.m170486clone();
                } else {
                    commParameter.mBluetoothCommParam = null;
                }
                BleCommParam bleCommParam = this.mBleCommParam;
                if (bleCommParam != null) {
                    commParameter.mBleCommParam = bleCommParam.m170499clone();
                } else {
                    commParameter.mBleCommParam = null;
                }
            } catch (CloneNotSupportedException e11) {
                e11.printStackTrace();
                return null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return commParameter;
    }

    public AudioCommParam getAudioCommParam() {
        return this.mAudioCommParam;
    }

    public BleCommParam getBleCommParam() {
        return this.mBleCommParam;
    }

    public BluetoothCommParam getBluetoothCommParam() {
        return this.mBluetoothCommParam;
    }

    public Object getCommParam(CommParamType commParamType) {
        int i11 = m114702x1e7c642d()[commParamType.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    return null;
                }
                return this.mBleCommParam;
            }
            return this.mBluetoothCommParam;
        }
        return this.mAudioCommParam;
    }

    public CommParameter(CommParameter commParameter) {
        this.mAudioCommParam = new AudioCommParam();
        this.mBluetoothCommParam = new BluetoothCommParam();
        this.mBleCommParamLoader = new CommParamLoader<>(STR_COMM_BLE_NAME);
        this.mCommParamLoader = new CommParamLoader<>("audio");
        this.mAudioCommParam = commParameter.mAudioCommParam;
        this.mBluetoothCommParam = commParameter.mBluetoothCommParam;
        this.mBleCommParam = commParameter.mBleCommParam;
        this.mCommParamType = commParameter.mCommParamType;
    }

    public CommParameter(Object obj, CommParamType commParamType) {
        this.mAudioCommParam = new AudioCommParam();
        this.mBluetoothCommParam = new BluetoothCommParam();
        this.mBleCommParamLoader = new CommParamLoader<>(STR_COMM_BLE_NAME);
        this.mCommParamLoader = new CommParamLoader<>("audio");
        this.mCommParamType = commParamType;
        int i11 = m114702x1e7c642d()[this.mCommParamType.ordinal()];
        if (i11 == 1) {
            this.mAudioCommParam = ((AudioCommParam) obj).m170498clone();
        } else if (i11 == 2) {
            this.mBluetoothCommParam = ((BluetoothCommParam) obj).m170486clone();
        } else {
            if (i11 != 3) {
                return;
            }
            this.mBleCommParam = ((BleCommParam) obj).m170499clone();
        }
    }
}
