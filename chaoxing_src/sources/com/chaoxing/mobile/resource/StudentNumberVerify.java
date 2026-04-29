package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class StudentNumberVerify implements Parcelable {
    public static final Parcelable.Creator<StudentNumberVerify> CREATOR = new C21028a();
    private int fid;
    private String mes;
    private String schoolname;
    private int type;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.StudentNumberVerify$a */
    public class C21028a implements Parcelable.Creator<StudentNumberVerify> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StudentNumberVerify createFromParcel(Parcel source) {
            return new StudentNumberVerify(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StudentNumberVerify[] newArray(int size) {
            return new StudentNumberVerify[size];
        }
    }

    public StudentNumberVerify() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StudentNumberVerify(Parcel in2) {
        this.fid = in2.readInt();
        this.uname = in2.readString();
        this.mes = in2.readString();
        this.type = in2.readInt();
        this.schoolname = in2.readString();
    }

    public int getFid() {
        return this.fid;
    }

    public String getMes() {
        return this.mes;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public int getType() {
        return this.type;
    }

    public String getUname() {
        return this.uname;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.fid);
        dest.writeString(this.uname);
        dest.writeString(this.mes);
        dest.writeInt(this.type);
        dest.writeString(this.schoolname);
    }
}
