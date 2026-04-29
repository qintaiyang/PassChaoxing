package com.chaoxing.booktransfer;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ProgressInfo implements Serializable {
    private static final long serialVersionUID = -813275091684617276L;
    private int bookSize;
    private String bookTitle;
    private int curProgress;
    private String ssid;
    private int transfer_direction;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.ssid.equals(((ProgressInfo) obj).ssid);
    }

    public int getBookSize() {
        return this.bookSize;
    }

    public String getBookTitle() {
        return this.bookTitle;
    }

    public int getCurProgress() {
        return this.curProgress;
    }

    public String getSsid() {
        return this.ssid;
    }

    public int getTransfer_direction() {
        return this.transfer_direction;
    }

    public int hashCode() {
        return 31 + this.ssid.hashCode();
    }

    public void setBookSize(int bookSize) {
        this.bookSize = bookSize;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public void setCurProgress(int curProgress) {
        this.curProgress = curProgress;
    }

    public void setSsid(String ssid) {
        this.ssid = ssid;
    }

    public void setTransfer_direction(int transfer_direction) {
        this.transfer_direction = transfer_direction;
    }
}
