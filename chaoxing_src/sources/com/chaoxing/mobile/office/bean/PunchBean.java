package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchBean implements Parcelable {
    public static final Parcelable.Creator<PunchBean> CREATOR = new C19964a();
    private int code;
    private PunchRecord punch;
    private String uid;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.PunchBean$a */
    public class C19964a implements Parcelable.Creator<PunchBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PunchBean createFromParcel(Parcel in2) {
            return new PunchBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PunchBean[] newArray(int size) {
            return new PunchBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCode() {
        return this.code;
    }

    public PunchRecord getPunch() {
        return this.punch;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setPunch(PunchRecord punch) {
        this.punch = punch;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.punch, flags);
        dest.writeString(this.uid);
        dest.writeInt(this.code);
        dest.writeString(this.uname);
    }

    public PunchBean(Parcel in2) {
        this.punch = (PunchRecord) in2.readParcelable(PunchRecord.class.getClassLoader());
        this.uid = in2.readString();
        this.code = in2.readInt();
        this.uname = in2.readString();
    }
}
