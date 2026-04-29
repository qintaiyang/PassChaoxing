package com.chaoxing.document;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DeviceDocument {
    private String dev_dec;
    private String dev_lable;
    private String dev_point;
    private boolean laststate = false;

    public String getDev_dec() {
        return this.dev_dec;
    }

    public String getDev_lable() {
        return this.dev_lable;
    }

    public String getDev_point() {
        return this.dev_point;
    }

    public boolean isLaststate() {
        return this.laststate;
    }

    public void setDev_dec(String dev_dec) {
        this.dev_dec = dev_dec;
    }

    public void setDev_lable(String dev_lable) {
        this.dev_lable = dev_lable;
    }

    public void setDev_point(String dev_point) {
        this.dev_point = dev_point;
    }

    public void setLaststate(boolean laststate) {
        this.laststate = laststate;
    }
}
