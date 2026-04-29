package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CxFanya implements Parcelable {
    public static final Parcelable.Creator<CxFanya> CREATOR = new C24084a();
    private String boundUrl;
    private int cxid;
    private String dxfid;
    private String email;
    private int loginId;
    private String loginUrl;
    private String nickname;
    private String openid1;
    private String openid2;
    private String openid3;
    private String openid4;
    private String openid5;
    private String phone;
    private String realname;
    private boolean result;
    private String roleid;
    private String schoolid;
    private String schoolname;
    private int sex;
    private int status;
    private String tippwd;
    private String tiptitle;
    private String tipuname;
    private String uid;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.CxFanya$a */
    public class C24084a implements Parcelable.Creator<CxFanya> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CxFanya createFromParcel(Parcel parcel) {
            return new CxFanya(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CxFanya[] newArray(int i11) {
            return new CxFanya[i11];
        }
    }

    public CxFanya() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CxFanya(Parcel parcel) {
        this.loginId = parcel.readInt();
        this.openid5 = parcel.readString();
        this.roleid = parcel.readString();
        this.result = parcel.readByte() != 0;
        this.uid = parcel.readString();
        this.dxfid = parcel.readString();
        this.loginUrl = parcel.readString();
        this.nickname = parcel.readString();
        this.openid2 = parcel.readString();
        this.openid1 = parcel.readString();
        this.openid4 = parcel.readString();
        this.openid3 = parcel.readString();
        this.email = parcel.readString();
        this.uname = parcel.readString();
        this.sex = parcel.readInt();
        this.tippwd = parcel.readString();
        this.schoolname = parcel.readString();
        this.realname = parcel.readString();
        this.tiptitle = parcel.readString();
        this.phone = parcel.readString();
        this.schoolid = parcel.readString();
        this.boundUrl = parcel.readString();
        this.tipuname = parcel.readString();
        this.cxid = parcel.readInt();
        this.status = parcel.readInt();
    }

    public String getBoundUrl() {
        return this.boundUrl;
    }

    public int getCxid() {
        return this.cxid;
    }

    public String getDxfid() {
        return this.dxfid;
    }

    public String getEmail() {
        return this.email;
    }

    public int getLoginId() {
        return this.loginId;
    }

    public String getLoginUrl() {
        return this.loginUrl;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getOpenid1() {
        return this.openid1;
    }

    public String getOpenid2() {
        return this.openid2;
    }

    public String getOpenid3() {
        return this.openid3;
    }

    public String getOpenid4() {
        return this.openid4;
    }

    public String getOpenid5() {
        return this.openid5;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getRealname() {
        return this.realname;
    }

    public String getRoleid() {
        return this.roleid;
    }

    public String getSchoolid() {
        return this.schoolid;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public int getSex() {
        return this.sex;
    }

    public int getStatus() {
        return this.status;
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

    public String getUname() {
        return this.uname;
    }

    public boolean isResult() {
        return this.result;
    }

    public void setBoundUrl(String str) {
        this.boundUrl = str;
    }

    public void setCxid(int i11) {
        this.cxid = i11;
    }

    public void setDxfid(String str) {
        this.dxfid = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setLoginId(int i11) {
        this.loginId = i11;
    }

    public void setLoginUrl(String str) {
        this.loginUrl = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setOpenid1(String str) {
        this.openid1 = str;
    }

    public void setOpenid2(String str) {
        this.openid2 = str;
    }

    public void setOpenid3(String str) {
        this.openid3 = str;
    }

    public void setOpenid4(String str) {
        this.openid4 = str;
    }

    public void setOpenid5(String str) {
        this.openid5 = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setRealname(String str) {
        this.realname = str;
    }

    public void setResult(boolean z11) {
        this.result = z11;
    }

    public void setRoleid(String str) {
        this.roleid = str;
    }

    public void setSchoolid(String str) {
        this.schoolid = str;
    }

    public void setSchoolname(String str) {
        this.schoolname = str;
    }

    public void setSex(int i11) {
        this.sex = i11;
    }

    public void setStatus(int i11) {
        this.status = i11;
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

    public void setUname(String str) {
        this.uname = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.loginId);
        parcel.writeString(this.openid5);
        parcel.writeString(this.roleid);
        parcel.writeByte(this.result ? (byte) 1 : (byte) 0);
        parcel.writeString(this.uid);
        parcel.writeString(this.dxfid);
        parcel.writeString(this.loginUrl);
        parcel.writeString(this.nickname);
        parcel.writeString(this.openid2);
        parcel.writeString(this.openid1);
        parcel.writeString(this.openid4);
        parcel.writeString(this.openid3);
        parcel.writeString(this.email);
        parcel.writeString(this.uname);
        parcel.writeInt(this.sex);
        parcel.writeString(this.tippwd);
        parcel.writeString(this.schoolname);
        parcel.writeString(this.realname);
        parcel.writeString(this.tiptitle);
        parcel.writeString(this.phone);
        parcel.writeString(this.schoolid);
        parcel.writeString(this.boundUrl);
        parcel.writeString(this.tipuname);
        parcel.writeInt(this.cxid);
        parcel.writeInt(this.status);
    }
}
