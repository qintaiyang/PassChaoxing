package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PageInfo implements Parcelable {
    public static final Parcelable.Creator<PageInfo> CREATOR = new C19049a();
    private int lastPage;
    private int lastValue;
    private int maxPageSize;
    private boolean needCount;
    private int pageSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.PageInfo$a */
    public class C19049a implements Parcelable.Creator<PageInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PageInfo createFromParcel(Parcel source) {
            return new PageInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PageInfo[] newArray(int size) {
            return new PageInfo[size];
        }
    }

    public PageInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PageInfo(Parcel in2) {
        this.lastPage = in2.readInt();
        this.lastValue = in2.readInt();
        this.maxPageSize = in2.readInt();
        this.needCount = in2.readByte() != 0;
        this.pageSize = in2.readInt();
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public int getLastValue() {
        return this.lastValue;
    }

    public int getMaxPageSize() {
        return this.maxPageSize;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public boolean isNeedCount() {
        return this.needCount;
    }

    public void setLastPage(int pLastPage) {
        this.lastPage = pLastPage;
    }

    public void setLastValue(int pLastValue) {
        this.lastValue = pLastValue;
    }

    public void setMaxPageSize(int pMaxPageSize) {
        this.maxPageSize = pMaxPageSize;
    }

    public void setNeedCount(boolean pNeedCount) {
        this.needCount = pNeedCount;
    }

    public void setPageSize(int pPageSize) {
        this.pageSize = pPageSize;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.lastPage);
        parcel.writeInt(this.lastValue);
        parcel.writeInt(this.maxPageSize);
        parcel.writeByte(this.needCount ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.pageSize);
    }
}
