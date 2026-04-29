package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Folders implements Parcelable {
    public static final Parcelable.Creator<Folders> CREATOR = new C19029a();
    private int createrPuid;
    private String folderName;

    /* renamed from: id */
    private int f69646id;
    private long insertTime;
    private int noReadCount;
    private int noticeCount;
    private String noticeFilters;
    private int order;
    private int pid;
    private int sendFolder;
    private int status;

    /* renamed from: top, reason: collision with root package name */
    private int f152688top;
    private long updateTime;
    private String uuid;
    private String xpath;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.Folders$a */
    public class C19029a implements Parcelable.Creator<Folders> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Folders createFromParcel(Parcel source) {
            return new Folders(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Folders[] newArray(int size) {
            return new Folders[size];
        }
    }

    public Folders() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        return o11 != null && getClass() == o11.getClass() && this.f69646id == ((Folders) o11).f69646id;
    }

    public Folders(Parcel in2) {
        this.createrPuid = in2.readInt();
        this.folderName = in2.readString();
        this.f69646id = in2.readInt();
        this.insertTime = in2.readLong();
        this.noReadCount = in2.readInt();
        this.noticeCount = in2.readInt();
        this.order = in2.readInt();
        this.pid = in2.readInt();
        this.f152688top = in2.readInt();
        this.updateTime = in2.readLong();
        this.uuid = in2.readString();
        this.xpath = in2.readString();
        this.status = in2.readInt();
        this.sendFolder = in2.readInt();
        this.noticeFilters = in2.readString();
    }

    public int getCreaterPuid() {
        return this.createrPuid;
    }

    public String getFolderName() {
        return this.folderName;
    }

    public int getId() {
        return this.f69646id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getNoReadCount() {
        return this.noReadCount;
    }

    public int getNoticeCount() {
        return this.noticeCount;
    }

    public String getNoticeFilters() {
        return this.noticeFilters;
    }

    public int getOrder() {
        return this.order;
    }

    public int getPid() {
        return this.pid;
    }

    public int getSendFolder() {
        return this.sendFolder;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTop() {
        return this.f152688top;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getXpath() {
        return this.xpath;
    }

    public int hashCode() {
        return this.f69646id;
    }

    public void setCreaterPuid(int createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    public void setId(int id2) {
        this.f69646id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setNoReadCount(int noReadCount) {
        this.noReadCount = noReadCount;
    }

    public void setNoticeCount(int noticeCount) {
        this.noticeCount = noticeCount;
    }

    public void setNoticeFilters(String noticeFilters) {
        this.noticeFilters = noticeFilters;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public void setSendFolder(int sendFolder) {
        this.sendFolder = sendFolder;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTop(int top2) {
        this.f152688top = top2;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setXpath(String xpath) {
        this.xpath = xpath;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.createrPuid);
        dest.writeString(this.folderName);
        dest.writeInt(this.f69646id);
        dest.writeLong(this.insertTime);
        dest.writeInt(this.noReadCount);
        dest.writeInt(this.noticeCount);
        dest.writeInt(this.order);
        dest.writeInt(this.pid);
        dest.writeInt(this.f152688top);
        dest.writeLong(this.updateTime);
        dest.writeString(this.uuid);
        dest.writeString(this.xpath);
        dest.writeInt(this.status);
        dest.writeInt(this.sendFolder);
        dest.writeString(this.noticeFilters);
    }
}
