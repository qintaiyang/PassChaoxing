package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Att_CourseInfo implements Parcelable {
    public static final Parcelable.Creator<Att_CourseInfo> CREATOR = new C8335a();

    /* renamed from: id */
    private int f27094id;
    private String imageurl;
    private String loginname;
    private String name;
    private String surl;
    private String uid;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.Att_CourseInfo$a */
    public class C8335a implements Parcelable.Creator<Att_CourseInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Att_CourseInfo createFromParcel(Parcel parcel) {
            return new Att_CourseInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Att_CourseInfo[] newArray(int i11) {
            return new Att_CourseInfo[i11];
        }
    }

    public Att_CourseInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Att_CourseInfo(Parcel parcel) {
        this.f27094id = parcel.readInt();
        this.imageurl = parcel.readString();
        this.name = parcel.readString();
        this.uid = parcel.readString();
        this.loginname = parcel.readString();
        this.uname = parcel.readString();
        this.surl = parcel.readString();
    }

    public int getId() {
        return this.f27094id;
    }

    public String getImageurl() {
        return this.imageurl;
    }

    public String getLoginname() {
        return this.loginname;
    }

    public String getName() {
        return this.name;
    }

    public String getSurl() {
        return this.surl;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public void setId(int i11) {
        this.f27094id = i11;
    }

    public void setImageurl(String str) {
        this.imageurl = str;
    }

    public void setLoginname(String str) {
        this.loginname = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSurl(String str) {
        this.surl = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setUname(String str) {
        this.uname = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f27094id);
        parcel.writeString(this.imageurl);
        parcel.writeString(this.name);
        parcel.writeString(this.uid);
        parcel.writeString(this.loginname);
        parcel.writeString(this.uname);
        parcel.writeString(this.surl);
    }
}
