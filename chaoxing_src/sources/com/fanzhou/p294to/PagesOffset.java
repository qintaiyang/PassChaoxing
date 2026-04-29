package com.fanzhou.p294to;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PagesOffset implements Parcelable {
    public static final Parcelable.Creator<PagesOffset> CREATOR = new Parcelable.Creator<PagesOffset>() { // from class: com.fanzhou.to.PagesOffset.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PagesOffset createFromParcel(Parcel source) {
            return new PagesOffset(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PagesOffset[] newArray(int size) {
            return new PagesOffset[size];
        }
    };
    private String lastAuxValue;
    private int lastPage;
    private long lastValue;
    private int maxPageSize;
    private String needCount;
    private String offsetField;
    private long offsetValue;
    private int pageSize;
    private int sortType;

    public PagesOffset() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PagesOffset(Parcel in2) {
        this.lastPage = in2.readInt();
        this.lastValue = in2.readLong();
        this.maxPageSize = in2.readInt();
        this.needCount = in2.readString();
        this.offsetField = in2.readString();
        this.offsetValue = in2.readLong();
        this.pageSize = in2.readInt();
        this.sortType = in2.readInt();
        this.lastAuxValue = in2.readString();
    }

    public String getLastAuxValue() {
        return this.lastAuxValue;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public long getLastValue() {
        return this.lastValue;
    }

    public int getMaxPageSize() {
        return this.maxPageSize;
    }

    public String getNeedCount() {
        return this.needCount;
    }

    public String getOffsetField() {
        return this.offsetField;
    }

    public long getOffsetValue() {
        return this.offsetValue;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public int getSortType() {
        return this.sortType;
    }

    public String isNeedCount() {
        return this.needCount;
    }

    public void setLastAuxValue(String pLastAuxValue) {
        this.lastAuxValue = pLastAuxValue;
    }

    public void setLastPage(int pLastPage) {
        this.lastPage = pLastPage;
    }

    public void setLastValue(long pLastValue) {
        this.lastValue = pLastValue;
    }

    public void setMaxPageSize(int pMaxPageSize) {
        this.maxPageSize = pMaxPageSize;
    }

    public void setNeedCount(String pNeedCount) {
        this.needCount = pNeedCount;
    }

    public void setOffsetField(String pOffsetField) {
        this.offsetField = pOffsetField;
    }

    public void setOffsetValue(long pOffsetValue) {
        this.offsetValue = pOffsetValue;
    }

    public void setPageSize(int pPageSize) {
        this.pageSize = pPageSize;
    }

    public void setSortType(int pSortType) {
        this.sortType = pSortType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.lastPage);
        dest.writeLong(this.lastValue);
        dest.writeInt(this.maxPageSize);
        dest.writeString(this.needCount);
        dest.writeString(this.offsetField);
        dest.writeLong(this.offsetValue);
        dest.writeInt(this.pageSize);
        dest.writeInt(this.sortType);
        dest.writeString(this.lastAuxValue);
    }

    public void readFromParcel(Parcel source) {
        this.lastPage = source.readInt();
        this.lastValue = source.readLong();
        this.maxPageSize = source.readInt();
        this.needCount = source.readString();
        this.offsetField = source.readString();
        this.offsetValue = source.readLong();
        this.pageSize = source.readInt();
        this.sortType = source.readInt();
        this.lastAuxValue = source.readString();
    }
}
