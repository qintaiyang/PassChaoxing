package com.landicorp.liu.comm.api;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CommParameter {
    private static final String STR_COMM_BLUETOOTH_NAME = "bluetooth";
    private BluetoothCommParam mBluetoothCommParam;
    private CommParamLoader<BluetoothCommParam> mCommParamLoader = new CommParamLoader<>("bluetooth");

    public CommParameter() {
        this.mBluetoothCommParam = null;
        this.mBluetoothCommParam = new BluetoothCommParam();
    }

    public synchronized boolean load(String str) {
        BluetoothCommParam bluetoothCommParamLoadFromFileSystem = this.mCommParamLoader.LoadFromFileSystem(str);
        this.mBluetoothCommParam = bluetoothCommParamLoadFromFileSystem;
        return bluetoothCommParamLoadFromFileSystem != null;
    }

    public synchronized boolean save(String str) {
        BluetoothCommParam bluetoothCommParam = this.mBluetoothCommParam;
        if (bluetoothCommParam == null) {
            return false;
        }
        return this.mCommParamLoader.SaveToFileSystem(str, bluetoothCommParam);
    }

    public synchronized String toString() {
        String str;
        str = "";
        if (this.mBluetoothCommParam != null) {
            str = "" + this.mBluetoothCommParam.toString();
        }
        return str;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public synchronized CommParameter m170487clone() {
        CommParameter commParameter;
        try {
            try {
                commParameter = (CommParameter) super.clone();
                BluetoothCommParam bluetoothCommParam = this.mBluetoothCommParam;
                if (bluetoothCommParam != null) {
                    commParameter.mBluetoothCommParam = bluetoothCommParam.m170486clone();
                } else {
                    commParameter.mBluetoothCommParam = null;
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

    public BluetoothCommParam getBluetoothCommParam() {
        return this.mBluetoothCommParam;
    }

    public CommParameter(BluetoothCommParam bluetoothCommParam) {
        this.mBluetoothCommParam = null;
        if (bluetoothCommParam != null) {
            this.mBluetoothCommParam = bluetoothCommParam;
        } else {
            this.mBluetoothCommParam = null;
        }
    }

    public CommParameter(CommParameter commParameter) {
        this.mBluetoothCommParam = null;
        BluetoothCommParam bluetoothCommParam = commParameter.mBluetoothCommParam;
        if (bluetoothCommParam != null) {
            this.mBluetoothCommParam = bluetoothCommParam;
        } else {
            this.mBluetoothCommParam = null;
        }
    }
}
