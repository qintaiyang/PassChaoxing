package com.chaoxing.reader.pdz.bean;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookNote implements Serializable {
    private int pageNo;
    private int pageType;
    private String ssid;
    private long time;

    public int getPageNo() {
        return this.pageNo;
    }

    public int getPageType() {
        return this.pageType;
    }

    public String getSsid() {
        return this.ssid;
    }

    public long getTime() {
        return this.time;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo;
    }

    public void setPageType(int pageType) {
        this.pageType = pageType;
    }

    public void setSsid(String ssid) {
        this.ssid = ssid;
    }

    public void setTime(long time) {
        this.time = time;
    }
}
