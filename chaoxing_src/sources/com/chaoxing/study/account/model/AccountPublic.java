package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AccountPublic implements Parcelable {
    public static final Parcelable.Creator<AccountPublic> CREATOR = new C24080a();
    private String dept;
    private String dxfid;
    private String fid;
    private String invitecode;
    private String name;
    private String nick;
    private String openid4;
    private String openid4dxfid;
    private String openid4fid;
    private String pic;
    private String puid;
    private String roleid;
    private String schoolname;
    private int sex;
    private String uid;
    private String uname;
    private List<UnitConfigInfoPublic> unitConfigInfos;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.AccountPublic$a */
    public class C24080a implements Parcelable.Creator<AccountPublic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AccountPublic createFromParcel(Parcel parcel) {
            return new AccountPublic(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AccountPublic[] newArray(int i11) {
            return new AccountPublic[i11];
        }
    }

    public AccountPublic() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AccountPublic(Parcel parcel) {
        this.name = parcel.readString();
        this.nick = parcel.readString();
        this.dept = parcel.readString();
        this.pic = parcel.readString();
        this.sex = parcel.readInt();
        this.schoolname = parcel.readString();
        this.roleid = parcel.readString();
        this.dxfid = parcel.readString();
        this.fid = parcel.readString();
        this.invitecode = parcel.readString();
        this.puid = parcel.readString();
        this.uid = parcel.readString();
        this.uname = parcel.readString();
        this.unitConfigInfos = parcel.createTypedArrayList(UnitConfigInfoPublic.CREATOR);
        this.openid4fid = parcel.readString();
        this.openid4dxfid = parcel.readString();
        this.openid4 = parcel.readString();
    }

    public String getDept() {
        return this.dept;
    }

    public String getDxfid() {
        return this.dxfid;
    }

    public String getFid() {
        return this.fid;
    }

    public String getInvitecode() {
        return this.invitecode;
    }

    public String getName() {
        return this.name;
    }

    public String getNick() {
        return this.nick;
    }

    public String getOpenid4() {
        return this.openid4;
    }

    public String getOpenid4dxfid() {
        return this.openid4dxfid;
    }

    public String getOpenid4fid() {
        return this.openid4fid;
    }

    public String getPic() {
        return this.pic;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getRoleid() {
        return this.roleid;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public int getSex() {
        return this.sex;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public List<UnitConfigInfoPublic> getUnitConfigInfos() {
        return this.unitConfigInfos;
    }

    public void setDept(String str) {
        this.dept = str;
    }

    public void setDxfid(String str) {
        this.dxfid = str;
    }

    public void setFid(String str) {
        this.fid = str;
    }

    public void setInvitecode(String str) {
        this.invitecode = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNick(String str) {
        this.nick = str;
    }

    public void setOpenid4(String str) {
        this.openid4 = str;
    }

    public void setOpenid4dxfid(String str) {
        this.openid4dxfid = str;
    }

    public void setOpenid4fid(String str) {
        this.openid4fid = str;
    }

    public void setPic(String str) {
        this.pic = str;
    }

    public void setPuid(String str) {
        this.puid = str;
    }

    public void setRoleid(String str) {
        this.roleid = str;
    }

    public void setSchoolname(String str) {
        this.schoolname = str;
    }

    public void setSex(int i11) {
        this.sex = i11;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setUname(String str) {
        this.uname = str;
    }

    public void setUnitConfigInfos(List<UnitConfigInfoPublic> list) {
        this.unitConfigInfos = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.name);
        parcel.writeString(this.nick);
        parcel.writeString(this.dept);
        parcel.writeString(this.pic);
        parcel.writeInt(this.sex);
        parcel.writeString(this.schoolname);
        parcel.writeString(this.roleid);
        parcel.writeString(this.dxfid);
        parcel.writeString(this.fid);
        parcel.writeString(this.invitecode);
        parcel.writeString(this.puid);
        parcel.writeString(this.uid);
        parcel.writeString(this.uname);
        parcel.writeTypedList(this.unitConfigInfos);
        parcel.writeString(this.openid4fid);
        parcel.writeString(this.openid4dxfid);
        parcel.writeString(this.openid4);
    }
}
