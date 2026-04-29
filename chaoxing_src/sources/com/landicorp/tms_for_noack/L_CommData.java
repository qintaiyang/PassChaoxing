package com.landicorp.tms_for_noack;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class L_CommData {
    private List<Byte> Data;
    private byte Type;
    private int mFrameNum;
    private boolean mFrameOver;

    public L_CommData(byte b11, List<Byte> list) {
        this.Type = b11;
        if (b11 == 65 || b11 == 78) {
            this.Data = null;
        } else {
            this.Data = list;
        }
    }

    public List<Byte> getData() {
        return this.Data;
    }

    public int getFrameNum() {
        return this.mFrameNum;
    }

    public byte getType() {
        return this.Type;
    }

    public boolean isFrameOver() {
        return this.mFrameOver;
    }

    public void setData(List<Byte> list) {
        this.Data = list;
    }

    public void setFrameNum(int i11) {
        this.mFrameNum = i11;
    }

    public void setFrameOver(boolean z11) {
        this.mFrameOver = z11;
    }

    public void setType(byte b11) {
        this.Type = b11;
    }

    public L_CommData() {
        this.Type = (byte) 65;
        this.Data = null;
    }
}
