package com.fanzhou.p294to;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DeptPh implements Parcelable {
    public static final Parcelable.Creator<DeptPh> CREATOR = new Parcelable.Creator<DeptPh>() { // from class: com.fanzhou.to.DeptPh.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeptPh createFromParcel(Parcel source) {
            return new DeptPh(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeptPh[] newArray(int size) {
            return new DeptPh[size];
        }
    };
    private int count;
    private int cpage;
    private int pageNum;
    private int pageSize;

    public DeptPh() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DeptPh(Parcel in2) {
        this.count = in2.readInt();
        this.cpage = in2.readInt();
        this.pageNum = in2.readInt();
        this.pageSize = in2.readInt();
    }

    public int getCount() {
        return this.count;
    }

    public int getCpage() {
        return this.cpage;
    }

    public int getPageNum() {
        return this.pageNum;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setCount(int pCount) {
        this.count = pCount;
    }

    public void setCpage(int pCpage) {
        this.cpage = pCpage;
    }

    public void setPageNum(int pPageNum) {
        this.pageNum = pPageNum;
    }

    public void setPageSize(int pPageSize) {
        this.pageSize = pPageSize;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.count);
        dest.writeInt(this.cpage);
        dest.writeInt(this.pageNum);
        dest.writeInt(this.pageSize);
    }

    public void readFromParcel(Parcel source) {
        this.count = source.readInt();
        this.cpage = source.readInt();
        this.pageNum = source.readInt();
        this.pageSize = source.readInt();
    }
}
