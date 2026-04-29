package com.chaoxing.mobile.user.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DeptDesc implements Parcelable {
    public static final Parcelable.Creator<DeptDesc> CREATOR = new C22725a();
    private String deptDesc;
    private long fid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.bean.DeptDesc$a */
    public class C22725a implements Parcelable.Creator<DeptDesc> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeptDesc createFromParcel(Parcel parcel) {
            return new DeptDesc(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DeptDesc[] newArray(int i11) {
            return new DeptDesc[i11];
        }
    }

    public DeptDesc() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DeptDesc(Parcel parcel) {
        this.fid = parcel.readLong();
        this.deptDesc = parcel.readString();
    }

    public String getDeptDesc() {
        return this.deptDesc;
    }

    public long getFid() {
        return this.fid;
    }

    public void setDeptDesc(String str) {
        this.deptDesc = str;
    }

    public void setFid(long j11) {
        this.fid = j11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeLong(this.fid);
        parcel.writeString(this.deptDesc);
    }
}
