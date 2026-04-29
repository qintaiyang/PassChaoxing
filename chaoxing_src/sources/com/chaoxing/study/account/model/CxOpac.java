package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CxOpac implements Parcelable {
    public static final Parcelable.Creator<CxOpac> CREATOR = new C24085a();
    private String boundUrl;
    private String department;
    private String displayname;
    private String email;
    private String headpic;
    private int loginId;
    private String loginUrl;
    private String minheadpic;
    private String phone;
    private int result;
    private int schoolId;
    private String schoolName;
    private String showName;
    private String tippwd;
    private String tiptitle;
    private String tipuname;
    private String uid;
    private UnableEditInfo unableEditInfo;
    private String uname;
    private int userid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.CxOpac$a */
    public class C24085a implements Parcelable.Creator<CxOpac> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CxOpac createFromParcel(Parcel parcel) {
            return new CxOpac(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CxOpac[] newArray(int i11) {
            return new CxOpac[i11];
        }
    }

    public CxOpac() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CxOpac(Parcel parcel) {
        this.showName = parcel.readString();
        this.loginId = parcel.readInt();
        this.uname = parcel.readString();
        this.minheadpic = parcel.readString();
        this.tippwd = parcel.readString();
        this.headpic = parcel.readString();
        this.userid = parcel.readInt();
        this.result = parcel.readInt();
        this.uid = parcel.readString();
        this.tiptitle = parcel.readString();
        this.phone = parcel.readString();
        this.loginUrl = parcel.readString();
        this.displayname = parcel.readString();
        this.schoolId = parcel.readInt();
        this.boundUrl = parcel.readString();
        this.department = parcel.readString();
        this.schoolName = parcel.readString();
        this.tipuname = parcel.readString();
        this.email = parcel.readString();
        this.unableEditInfo = (UnableEditInfo) parcel.readParcelable(UnableEditInfo.class.getClassLoader());
    }

    public String getBoundUrl() {
        return this.boundUrl;
    }

    public String getDepartment() {
        return this.department;
    }

    public String getDisplayname() {
        return this.displayname;
    }

    public String getEmail() {
        return this.email;
    }

    public String getHeadpic() {
        return this.headpic;
    }

    public int getLoginId() {
        return this.loginId;
    }

    public String getLoginUrl() {
        return this.loginUrl;
    }

    public String getMinheadpic() {
        return this.minheadpic;
    }

    public String getPhone() {
        return this.phone;
    }

    public int getResult() {
        return this.result;
    }

    public int getSchoolId() {
        return this.schoolId;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public String getShowName() {
        return this.showName;
    }

    public String getTippwd() {
        return this.tippwd;
    }

    public String getTiptitle() {
        return this.tiptitle;
    }

    public String getTipuname() {
        return this.tipuname;
    }

    public String getUid() {
        return this.uid;
    }

    public UnableEditInfo getUnableEditInfo() {
        return this.unableEditInfo;
    }

    public String getUname() {
        return this.uname;
    }

    public int getUserid() {
        return this.userid;
    }

    public void setBoundUrl(String str) {
        this.boundUrl = str;
    }

    public void setDepartment(String str) {
        this.department = str;
    }

    public void setDisplayname(String str) {
        this.displayname = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setHeadpic(String str) {
        this.headpic = str;
    }

    public void setLoginId(int i11) {
        this.loginId = i11;
    }

    public void setLoginUrl(String str) {
        this.loginUrl = str;
    }

    public void setMinheadpic(String str) {
        this.minheadpic = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setResult(int i11) {
        this.result = i11;
    }

    public void setSchoolId(int i11) {
        this.schoolId = i11;
    }

    public void setSchoolName(String str) {
        this.schoolName = str;
    }

    public void setShowName(String str) {
        this.showName = str;
    }

    public void setTippwd(String str) {
        this.tippwd = str;
    }

    public void setTiptitle(String str) {
        this.tiptitle = str;
    }

    public void setTipuname(String str) {
        this.tipuname = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setUnableEditInfo(UnableEditInfo unableEditInfo) {
        this.unableEditInfo = unableEditInfo;
    }

    public void setUname(String str) {
        this.uname = str;
    }

    public void setUserid(int i11) {
        this.userid = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.showName);
        parcel.writeInt(this.loginId);
        parcel.writeString(this.uname);
        parcel.writeString(this.minheadpic);
        parcel.writeString(this.tippwd);
        parcel.writeString(this.headpic);
        parcel.writeInt(this.userid);
        parcel.writeInt(this.result);
        parcel.writeString(this.uid);
        parcel.writeString(this.tiptitle);
        parcel.writeString(this.phone);
        parcel.writeString(this.loginUrl);
        parcel.writeString(this.displayname);
        parcel.writeInt(this.schoolId);
        parcel.writeString(this.boundUrl);
        parcel.writeString(this.department);
        parcel.writeString(this.schoolName);
        parcel.writeString(this.tipuname);
        parcel.writeString(this.email);
        parcel.writeParcelable(this.unableEditInfo, i11);
    }
}
