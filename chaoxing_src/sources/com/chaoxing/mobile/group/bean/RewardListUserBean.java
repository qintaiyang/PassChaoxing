package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RewardListUserBean implements Parcelable {
    public static final Parcelable.Creator<RewardListUserBean> CREATOR = new C13718a();
    private String dstime;
    private String fee;
    private String fid;
    private String name;
    private String photo;
    private String puid;
    private String schoolName;
    private int sex;
    private int uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.RewardListUserBean$a */
    public class C13718a implements Parcelable.Creator<RewardListUserBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RewardListUserBean createFromParcel(Parcel in2) {
            return new RewardListUserBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RewardListUserBean[] newArray(int size) {
            return new RewardListUserBean[size];
        }
    }

    public RewardListUserBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RewardListUserBean(Parcel in2) {
        this.fid = in2.readString();
        this.name = in2.readString();
        this.photo = in2.readString();
        this.puid = in2.readString();
        this.schoolName = in2.readString();
        this.sex = in2.readInt();
        this.uid = in2.readInt();
        this.fee = in2.readString();
        this.dstime = in2.readString();
    }

    public String getDstime() {
        return this.dstime;
    }

    public String getFee() {
        return this.fee;
    }

    public String getFid() {
        return this.fid;
    }

    public String getName() {
        return this.name;
    }

    public String getPhoto() {
        return this.photo;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public int getSex() {
        return this.sex;
    }

    public int getUid() {
        return this.uid;
    }

    public void setDstime(String dstime) {
        this.dstime = dstime;
    }

    public void setFee(String fee) {
        this.fee = fee;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fid);
        dest.writeString(this.name);
        dest.writeString(this.photo);
        dest.writeString(this.puid);
        dest.writeString(this.schoolName);
        dest.writeInt(this.sex);
        dest.writeInt(this.uid);
        dest.writeString(this.fee);
        dest.writeString(this.dstime);
    }
}
