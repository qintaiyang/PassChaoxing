package com.fanzhou.p294to;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DeptUnit implements Parcelable {
    public static final Parcelable.Creator<DeptUnit> CREATOR = new Parcelable.Creator<DeptUnit>() { // from class: com.fanzhou.to.DeptUnit.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeptUnit createFromParcel(Parcel source) {
            return new DeptUnit(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeptUnit[] newArray(int size) {
            return new DeptUnit[size];
        }
    };
    private String fid;
    private String name;

    public DeptUnit() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DeptUnit(Parcel in2) {
        this.fid = in2.readString();
        this.name = in2.readString();
    }

    public String getFid() {
        return this.fid;
    }

    public String getName() {
        return this.name;
    }

    public void setFid(String pFid) {
        this.fid = pFid;
    }

    public void setName(String pName) {
        this.name = pName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fid);
        dest.writeString(this.name);
    }
}
