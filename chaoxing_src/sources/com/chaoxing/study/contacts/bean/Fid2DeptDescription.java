package com.chaoxing.study.contacts.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Fid2DeptDescription implements Parcelable {
    public static final Parcelable.Creator<Fid2DeptDescription> CREATOR = new C24146a();
    private String deptDescription;
    private String fid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.bean.Fid2DeptDescription$a */
    public class C24146a implements Parcelable.Creator<Fid2DeptDescription> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Fid2DeptDescription createFromParcel(Parcel in2) {
            return new Fid2DeptDescription(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Fid2DeptDescription[] newArray(int size) {
            return new Fid2DeptDescription[size];
        }
    }

    public Fid2DeptDescription() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Fid2DeptDescription(Parcel in2) {
        this.fid = in2.readString();
        this.deptDescription = in2.readString();
    }

    public String getDeptDescription() {
        return this.deptDescription;
    }

    public String getFid() {
        return this.fid;
    }

    public void setDeptDescription(String deptDescription) {
        this.deptDescription = deptDescription;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fid);
        dest.writeString(this.deptDescription);
    }
}
