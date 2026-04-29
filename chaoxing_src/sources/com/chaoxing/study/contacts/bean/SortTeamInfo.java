package com.chaoxing.study.contacts.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SortTeamInfo implements Parcelable {
    public static final Parcelable.Creator<SortTeamInfo> CREATOR = new C24152a();

    /* renamed from: id */
    private String f90747id;
    private double sort;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.bean.SortTeamInfo$a */
    public class C24152a implements Parcelable.Creator<SortTeamInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SortTeamInfo createFromParcel(Parcel source) {
            return new SortTeamInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SortTeamInfo[] newArray(int size) {
            return new SortTeamInfo[size];
        }
    }

    public SortTeamInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SortTeamInfo(Parcel in2) {
        this.f90747id = in2.readString();
        this.sort = in2.readDouble();
    }

    public String getId() {
        return this.f90747id;
    }

    public double getSort() {
        return this.sort;
    }

    public void setId(String id2) {
        this.f90747id = id2;
    }

    public void setSort(double sort) {
        this.sort = sort;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f90747id);
        dest.writeDouble(this.sort);
    }

    public void readFromParcel(Parcel source) {
        this.f90747id = source.readString();
        this.sort = source.readDouble();
    }
}
