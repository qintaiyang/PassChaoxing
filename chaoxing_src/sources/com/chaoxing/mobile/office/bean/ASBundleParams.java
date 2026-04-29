package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ASBundleParams implements Parcelable {
    public static final Parcelable.Creator<ASBundleParams> CREATOR = new C19927a();
    public static final String PARAMS = "params";
    private long date;
    private int departmentID;
    private int fid;
    private String name;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.ASBundleParams$a */
    public class C19927a implements Parcelable.Creator<ASBundleParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ASBundleParams createFromParcel(Parcel in2) {
            return new ASBundleParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ASBundleParams[] newArray(int size) {
            return new ASBundleParams[size];
        }
    }

    public ASBundleParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ASBundleParams(Parcel in2) {
        this.date = in2.readLong();
        this.fid = in2.readInt();
        this.departmentID = in2.readInt();
        this.uid = in2.readString();
        this.name = in2.readString();
    }

    public long getDate() {
        return this.date;
    }

    public int getDepartmentID() {
        return this.departmentID;
    }

    public int getFid() {
        return this.fid;
    }

    public String getName() {
        return this.name;
    }

    public String getUid() {
        return this.uid;
    }

    public ASBundleParams setDate(long date) {
        this.date = date;
        return this;
    }

    public ASBundleParams setDepartmentID(int departmentID) {
        this.departmentID = departmentID;
        return this;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.date);
        dest.writeInt(this.fid);
        dest.writeInt(this.departmentID);
        dest.writeString(this.uid);
        dest.writeString(this.name);
    }
}
