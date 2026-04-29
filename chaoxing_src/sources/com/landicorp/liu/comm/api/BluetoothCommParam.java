package com.landicorp.liu.comm.api;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BluetoothCommParam implements Cloneable {
    public static final short PARAMETER_NUMBER_1 = 1;
    public static final short PARAMETER_NUMBER_10 = 10;
    public static final short PARAMETER_NUMBER_11 = 11;
    public static final short PARAMETER_NUMBER_12 = 12;
    public static final short PARAMETER_NUMBER_2 = 2;
    public static final short PARAMETER_NUMBER_3 = 3;
    public static final short PARAMETER_NUMBER_4 = 4;
    public static final short PARAMETER_NUMBER_5 = 5;
    public static final short PARAMETER_NUMBER_6 = 6;
    public static final short PARAMETER_NUMBER_7 = 7;
    public static final short PARAMETER_NUMBER_8 = 8;
    public static final short PARAMETER_NUMBER_9 = 9;
    public static final short PARAMETER_NUMBER_DEFAULT = 0;
    public static final short PARAMETER_NUMBER_NO_DELAY = 13;
    public static final short PARAMETER_NUMBER_SIZE = 12;
    public short bluetoothParamNumber;
    private short needPair;
    private short rfCommMethod;
    private short sleepTime;

    public BluetoothCommParam(short s11, short s12, short s13) {
        this.bluetoothParamNumber = (short) 0;
        this.rfCommMethod = s11;
        this.sleepTime = s12;
        this.needPair = s13;
        if (s13 == 0 && s11 == 3 && s12 == 3000) {
            this.bluetoothParamNumber = (short) 1;
            return;
        }
        if (s13 == 0 && s11 == 3 && s12 == 1000) {
            this.bluetoothParamNumber = (short) 2;
            return;
        }
        if (s13 == 1 && s11 == 3 && s12 == 3000) {
            this.bluetoothParamNumber = (short) 3;
            return;
        }
        if (s13 == 1 && s11 == 3 && s12 == 1000) {
            this.bluetoothParamNumber = (short) 4;
            return;
        }
        if (s13 == 0 && s11 == 1 && s12 == 3000) {
            this.bluetoothParamNumber = (short) 5;
            return;
        }
        if (s13 == 0 && s11 == 1 && s12 == 1000) {
            this.bluetoothParamNumber = (short) 6;
            return;
        }
        if (s13 == 1 && s11 == 1 && s12 == 3000) {
            this.bluetoothParamNumber = (short) 7;
            return;
        }
        if (s13 == 1 && s11 == 1 && s12 == 1000) {
            this.bluetoothParamNumber = (short) 8;
            return;
        }
        if (s13 == 0 && s11 == 2 && s12 == 3000) {
            this.bluetoothParamNumber = (short) 9;
            return;
        }
        if (s13 == 0 && s11 == 2 && s12 == 1000) {
            this.bluetoothParamNumber = (short) 10;
            return;
        }
        if (s13 == 1 && s11 == 2 && s12 == 3000) {
            this.bluetoothParamNumber = (short) 11;
        } else if (s13 == 1 && s11 == 2 && s12 == 1000) {
            this.bluetoothParamNumber = (short) 12;
        } else {
            this.bluetoothParamNumber = (short) 0;
        }
    }

    public short XCP_getNeedPair() {
        return this.needPair;
    }

    public short XCP_getRfCommMethod() {
        return this.rfCommMethod;
    }

    public short XCP_getSleepTime() {
        return this.sleepTime;
    }

    public void XCP_setNeedPair(short s11) {
        this.needPair = s11;
    }

    public void XCP_setRfCommMethod(short s11) {
        this.rfCommMethod = s11;
    }

    public void XCP_setSleepTime(short s11) {
        this.sleepTime = s11;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BluetoothCommParam m170486clone() {
        try {
            return (BluetoothCommParam) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public short getBluetoothParamNumber() {
        short s11 = this.needPair;
        if (s11 == 0 && this.rfCommMethod == 3 && this.sleepTime == 3000) {
            return (short) 1;
        }
        if (s11 == 0 && this.rfCommMethod == 3 && this.sleepTime == 1000) {
            return (short) 2;
        }
        if (s11 == 1 && this.rfCommMethod == 3 && this.sleepTime == 3000) {
            return (short) 3;
        }
        if (s11 == 1 && this.rfCommMethod == 3 && this.sleepTime == 1000) {
            return (short) 4;
        }
        if (s11 == 0 && this.rfCommMethod == 1 && this.sleepTime == 3000) {
            return (short) 5;
        }
        if (s11 == 0 && this.rfCommMethod == 1 && this.sleepTime == 1000) {
            return (short) 6;
        }
        if (s11 == 1 && this.rfCommMethod == 1 && this.sleepTime == 3000) {
            return (short) 7;
        }
        if (s11 == 1 && this.rfCommMethod == 1 && this.sleepTime == 1000) {
            return (short) 8;
        }
        if (s11 == 0 && this.rfCommMethod == 2 && this.sleepTime == 3000) {
            return (short) 9;
        }
        if (s11 == 0 && this.rfCommMethod == 2 && this.sleepTime == 1000) {
            return (short) 10;
        }
        if (s11 == 1 && this.rfCommMethod == 2 && this.sleepTime == 3000) {
            return (short) 11;
        }
        return (s11 == 1 && this.rfCommMethod == 2 && this.sleepTime == 1000) ? (short) 12 : (short) 0;
    }

    public String toString() {
        return String.valueOf(super.toString()) + " { rfCommMethod = " + ((int) this.rfCommMethod) + ",sleepTime = " + ((int) this.sleepTime) + ",needPair = " + ((int) this.needPair) + " } ";
    }

    public BluetoothCommParam(short s11) {
        this.bluetoothParamNumber = (short) 0;
        switch (s11) {
            case 0:
                this.rfCommMethod = (short) 0;
                this.sleepTime = (short) 1000;
                this.needPair = (short) 1;
                this.bluetoothParamNumber = (short) 0;
                break;
            case 1:
                this.rfCommMethod = (short) 3;
                this.sleepTime = (short) 3000;
                this.needPair = (short) 0;
                this.bluetoothParamNumber = (short) 1;
                break;
            case 2:
                this.rfCommMethod = (short) 3;
                this.sleepTime = (short) 1000;
                this.needPair = (short) 0;
                this.bluetoothParamNumber = (short) 2;
                break;
            case 3:
                this.rfCommMethod = (short) 3;
                this.sleepTime = (short) 3000;
                this.needPair = (short) 1;
                this.bluetoothParamNumber = (short) 3;
                break;
            case 4:
                this.rfCommMethod = (short) 3;
                this.sleepTime = (short) 1000;
                this.needPair = (short) 1;
                this.bluetoothParamNumber = (short) 4;
                break;
            case 5:
                this.rfCommMethod = (short) 1;
                this.sleepTime = (short) 3000;
                this.needPair = (short) 0;
                this.bluetoothParamNumber = (short) 5;
                break;
            case 6:
                this.rfCommMethod = (short) 1;
                this.sleepTime = (short) 1000;
                this.needPair = (short) 0;
                this.bluetoothParamNumber = (short) 6;
                break;
            case 7:
                this.rfCommMethod = (short) 1;
                this.sleepTime = (short) 3000;
                this.needPair = (short) 1;
                this.bluetoothParamNumber = (short) 7;
                break;
            case 8:
                this.rfCommMethod = (short) 1;
                this.sleepTime = (short) 1000;
                this.needPair = (short) 1;
                this.bluetoothParamNumber = (short) 8;
                break;
            case 9:
                this.rfCommMethod = (short) 2;
                this.sleepTime = (short) 3000;
                this.needPair = (short) 0;
                this.bluetoothParamNumber = (short) 9;
                break;
            case 10:
                this.rfCommMethod = (short) 2;
                this.sleepTime = (short) 1000;
                this.needPair = (short) 0;
                this.bluetoothParamNumber = (short) 10;
                break;
            case 11:
                this.rfCommMethod = (short) 2;
                this.sleepTime = (short) 3000;
                this.needPair = (short) 1;
                this.bluetoothParamNumber = (short) 11;
                break;
            case 12:
                this.rfCommMethod = (short) 2;
                this.sleepTime = (short) 1000;
                this.needPair = (short) 1;
                this.bluetoothParamNumber = (short) 12;
                break;
            default:
                this.rfCommMethod = (short) 0;
                this.sleepTime = (short) 1000;
                this.needPair = (short) 1;
                this.bluetoothParamNumber = (short) 0;
                break;
        }
    }

    public BluetoothCommParam() {
        this.bluetoothParamNumber = (short) 0;
        this.rfCommMethod = (short) 0;
        this.sleepTime = (short) 1000;
        this.needPair = (short) 1;
    }
}
