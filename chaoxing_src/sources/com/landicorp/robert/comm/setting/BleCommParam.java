package com.landicorp.robert.comm.setting;

import com.landicorp.robert.comm.control.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BleCommParam implements Cloneable {
    private static final String LOG_FILENAME = "I-BleCommParam.txt";
    private int connectNum;
    private int connectOutTime;
    private int mtu;

    public BleCommParam(int i11, int i12, int i13) {
        this.mtu = i11;
        this.connectOutTime = i12;
        this.connectNum = i13;
    }

    public int XCP_getConnectNum() {
        return this.connectNum;
    }

    public int XCP_getConnectOutTime() {
        return this.connectOutTime;
    }

    public int XCP_getMtu() {
        return this.mtu;
    }

    public void XCP_setConnectNum(int i11) {
        this.connectNum = i11;
    }

    public void XCP_setConnectOutTime(int i11) {
        this.connectOutTime = i11;
    }

    public void XCP_setMtu(int i11) {
        this.mtu = i11;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BleCommParam m170499clone() {
        try {
            return (BleCommParam) super.clone();
        } catch (CloneNotSupportedException e11) {
            Logger.shareInstance().writeLog(LOG_FILENAME, "BleCommParam : clone throw CloneNotSupportedException = " + e11.getMessage());
            return null;
        }
    }

    public String toString() {
        return String.valueOf(super.toString()) + " { mtu = " + this.mtu + " connectOutTime = " + this.connectOutTime + " connectNum = " + this.connectNum + " } ";
    }

    public BleCommParam() {
        this.mtu = 0;
        this.connectOutTime = 6;
        this.connectNum = 5;
    }
}
