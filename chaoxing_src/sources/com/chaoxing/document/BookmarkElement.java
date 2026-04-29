package com.chaoxing.document;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookmarkElement {
    public String bookmarkTitle;
    public long insertTime;
    public int pageNo;
    public int pageType;
    public String record;
    public String remark;
    public String ssid;
    public long updateTime;

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getPageNo() {
        return this.pageNo;
    }

    public int getPageType() {
        return this.pageType;
    }

    public String getRecord() {
        return this.record;
    }

    public String getRemark() {
        return this.remark;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getbookmarkTitle() {
        return this.bookmarkTitle;
    }

    public String getssId() {
        return this.ssid;
    }

    public void setId(String ssid) {
        this.ssid = ssid;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo;
    }

    public void setRecord(String record) {
        this.record = record;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setbookmarkTitle(String bookmarkTitle) {
        this.bookmarkTitle = bookmarkTitle;
    }

    public void setpageType(int pageType) {
        this.pageType = pageType;
    }

    public BookmarkElement(String ssid, String bookmarkTitle, int pageType, int pageNo, String record, String remark, long insertTime, long updateTime) {
        this.ssid = ssid;
        this.bookmarkTitle = bookmarkTitle;
        this.pageType = pageType;
        this.pageNo = pageNo;
        this.record = record;
        this.remark = remark;
        this.insertTime = insertTime;
        this.updateTime = updateTime;
    }
}
