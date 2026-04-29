package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DeptDesc implements Parcelable, Serializable {
    public static final Parcelable.Creator<DeptDesc> CREATOR = new C13499a();
    private String deptDesc;
    private String fid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.DeptDesc$a */
    public class C13499a implements Parcelable.Creator<DeptDesc> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeptDesc createFromParcel(Parcel in2) {
            return new DeptDesc(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DeptDesc[] newArray(int size) {
            return new DeptDesc[size];
        }
    }

    public DeptDesc() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DeptDesc(Parcel in2) {
        this.fid = in2.readString();
        this.deptDesc = in2.readString();
    }

    public String getDeptDesc() {
        return this.deptDesc;
    }

    public String getFid() {
        return this.fid;
    }

    public void setDeptDesc(String deptDesc) {
        this.deptDesc = deptDesc;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fid);
        dest.writeString(this.deptDesc);
    }
}
