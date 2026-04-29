package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PullFolderData implements Parcelable {
    public static final Parcelable.Creator<PullFolderData> CREATOR = new C19051a();
    private int lastPage;
    private long lastValue;
    private List<Folders> list;
    private int mySendNoticeCount;
    private long offsetValue;
    private int pageSize;
    private long sTagTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.PullFolderData$a */
    public class C19051a implements Parcelable.Creator<PullFolderData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PullFolderData createFromParcel(Parcel source) {
            return new PullFolderData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PullFolderData[] newArray(int size) {
            return new PullFolderData[size];
        }
    }

    public PullFolderData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PullFolderData(Parcel in2) {
        this.lastValue = in2.readLong();
        this.lastPage = in2.readInt();
        this.mySendNoticeCount = in2.readInt();
        this.offsetValue = in2.readLong();
        this.pageSize = in2.readInt();
        this.list = in2.createTypedArrayList(Folders.CREATOR);
        this.sTagTime = in2.readLong();
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public long getLastValue() {
        return this.lastValue;
    }

    public List<Folders> getList() {
        return this.list;
    }

    public int getMySendNoticeCount() {
        return this.mySendNoticeCount;
    }

    public long getOffsetValue() {
        return this.offsetValue;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public long getsTagTime() {
        return this.sTagTime;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(long lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<Folders> list) {
        this.list = list;
    }

    public void setMySendNoticeCount(int mySendNoticeCount) {
        this.mySendNoticeCount = mySendNoticeCount;
    }

    public void setOffsetValue(long offsetValue) {
        this.offsetValue = offsetValue;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setsTagTime(long sTagTime) {
        this.sTagTime = sTagTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.lastValue);
        dest.writeInt(this.lastPage);
        dest.writeInt(this.mySendNoticeCount);
        dest.writeLong(this.offsetValue);
        dest.writeInt(this.pageSize);
        dest.writeTypedList(this.list);
        dest.writeLong(this.sTagTime);
    }
}
