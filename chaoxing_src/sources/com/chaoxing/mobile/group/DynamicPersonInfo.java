package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DynamicPersonInfo implements Parcelable {
    public static final Parcelable.Creator<DynamicPersonInfo> CREATOR = new C13504a();
    private String dept;
    private String email;
    private int fid;

    /* renamed from: id */
    private int f46441id;
    private String name;
    private String phone;
    private String pic;
    private int puid;
    private String schoolname;
    private int sex;
    private int showQrcode;
    private int uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.DynamicPersonInfo$a */
    public class C13504a implements Parcelable.Creator<DynamicPersonInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DynamicPersonInfo createFromParcel(Parcel in2) {
            return new DynamicPersonInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DynamicPersonInfo[] newArray(int size) {
            return new DynamicPersonInfo[size];
        }
    }

    public DynamicPersonInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DynamicPersonInfo(Parcel in2) {
        this.fid = in2.readInt();
        this.uid = in2.readInt();
        this.puid = in2.readInt();
        this.phone = in2.readString();
        this.sex = in2.readInt();
        this.name = in2.readString();
        this.dept = in2.readString();
        this.f46441id = in2.readInt();
        this.pic = in2.readString();
        this.showQrcode = in2.readInt();
        this.email = in2.readString();
        this.schoolname = in2.readString();
    }

    public String getDept() {
        return this.dept;
    }

    public String getEmail() {
        return this.email;
    }

    public int getFid() {
        return this.fid;
    }

    public int getId() {
        return this.f46441id;
    }

    public String getName() {
        return this.name;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getPic() {
        return this.pic;
    }

    public int getPuid() {
        return this.puid;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public int getSex() {
        return this.sex;
    }

    public int getShowQrcode() {
        return this.showQrcode;
    }

    public int getUid() {
        return this.uid;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setId(int id2) {
        this.f46441id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setPuid(int puid) {
        this.puid = puid;
    }

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public void setShowQrcode(int showQrcode) {
        this.showQrcode = showQrcode;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.fid);
        parcel.writeInt(this.uid);
        parcel.writeInt(this.puid);
        parcel.writeString(this.phone);
        parcel.writeInt(this.sex);
        parcel.writeString(this.name);
        parcel.writeString(this.dept);
        parcel.writeInt(this.f46441id);
        parcel.writeString(this.pic);
        parcel.writeInt(this.showQrcode);
        parcel.writeString(this.email);
        parcel.writeString(this.schoolname);
    }
}
