package com.chaoxing.mobile.main.branch.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Unit implements Parcelable {
    public static final Parcelable.Creator<Unit> CREATOR = new C16953a();
    private int dxfid;
    private int fid;
    private String schoolname;
    private String status;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.model.Unit$a */
    public class C16953a implements Parcelable.Creator<Unit> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit createFromParcel(Parcel in2) {
            return new Unit(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Unit[] newArray(int size) {
            return new Unit[size];
        }
    }

    public Unit() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Unit(Parcel in2) {
        this.fid = in2.readInt();
        this.dxfid = in2.readInt();
        this.type = in2.readInt();
        this.schoolname = in2.readString();
        this.status = in2.readString();
    }

    public int getDxfid() {
        return this.dxfid;
    }

    public int getFid() {
        return this.fid;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public String getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public void setDxfid(int dxfid) {
        this.dxfid = dxfid;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.fid);
        dest.writeInt(this.dxfid);
        dest.writeInt(this.type);
        dest.writeString(this.schoolname);
        dest.writeString(this.status);
    }
}
