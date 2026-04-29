package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TalentData implements Parcelable {
    public static final Parcelable.Creator<TalentData> CREATOR = new C21064a();
    private String dept;
    private String dxfid;
    private String email;
    private int fid;
    private String fullpinying;
    private int industry;
    private String name;
    private String nick;
    private String norder;
    private String phone;
    private String pic;
    private String ppfid;
    private int praiseCnt;
    private int praised;
    private String puid;
    private String schoolname;
    private int sex;
    private String simplepinying;
    private int status;
    private int subCnt;
    private String tid;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.TalentData$a */
    public class C21064a implements Parcelable.Creator<TalentData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TalentData createFromParcel(Parcel source) {
            return new TalentData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TalentData[] newArray(int size) {
            return new TalentData[size];
        }
    }

    public TalentData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TalentData(Parcel in2) {
        this.dept = in2.readString();
        this.dxfid = in2.readString();
        this.email = in2.readString();
        this.fid = in2.readInt();
        this.fullpinying = in2.readString();
        this.industry = in2.readInt();
        this.name = in2.readString();
        this.nick = in2.readString();
        this.norder = in2.readString();
        this.phone = in2.readString();
        this.pic = in2.readString();
        this.ppfid = in2.readString();
        this.praiseCnt = in2.readInt();
        this.puid = in2.readString();
        this.schoolname = in2.readString();
        this.sex = in2.readInt();
        this.simplepinying = in2.readString();
        this.status = in2.readInt();
        this.subCnt = in2.readInt();
        this.tid = in2.readString();
        this.uname = in2.readString();
        this.praised = in2.readInt();
    }

    public String getDept() {
        return this.dept;
    }

    public String getDxfid() {
        return this.dxfid;
    }

    public String getEmail() {
        return this.email;
    }

    public int getFid() {
        return this.fid;
    }

    public String getFullpinying() {
        return this.fullpinying;
    }

    public int getIndustry() {
        return this.industry;
    }

    public String getName() {
        return this.name;
    }

    public String getNick() {
        return this.nick;
    }

    public String getNorder() {
        return this.norder;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getPic() {
        return this.pic;
    }

    public String getPpfid() {
        return this.ppfid;
    }

    public int getPraiseCnt() {
        return this.praiseCnt;
    }

    public int getPraised() {
        return this.praised;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public int getSex() {
        return this.sex;
    }

    public String getSimplepinying() {
        return this.simplepinying;
    }

    public int getStatus() {
        return this.status;
    }

    public int getSubCnt() {
        return this.subCnt;
    }

    public String getTid() {
        return this.tid;
    }

    public String getUname() {
        return this.uname;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public void setDxfid(String dxfid) {
        this.dxfid = dxfid;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setFullpinying(String fullpinying) {
        this.fullpinying = fullpinying;
    }

    public void setIndustry(int industry) {
        this.industry = industry;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public void setNorder(String norder) {
        this.norder = norder;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setPpfid(String ppfid) {
        this.ppfid = ppfid;
    }

    public void setPraiseCnt(int praiseCnt) {
        this.praiseCnt = praiseCnt;
    }

    public void setPraised(int praised) {
        this.praised = praised;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public void setSimplepinying(String simplepinying) {
        this.simplepinying = simplepinying;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setSubCnt(int subCnt) {
        this.subCnt = subCnt;
    }

    public void setTid(String tid) {
        this.tid = tid;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.dept);
        dest.writeString(this.dxfid);
        dest.writeString(this.email);
        dest.writeInt(this.fid);
        dest.writeString(this.fullpinying);
        dest.writeInt(this.industry);
        dest.writeString(this.name);
        dest.writeString(this.nick);
        dest.writeString(this.norder);
        dest.writeString(this.phone);
        dest.writeString(this.pic);
        dest.writeString(this.ppfid);
        dest.writeInt(this.praiseCnt);
        dest.writeString(this.puid);
        dest.writeString(this.schoolname);
        dest.writeInt(this.sex);
        dest.writeString(this.simplepinying);
        dest.writeInt(this.status);
        dest.writeInt(this.subCnt);
        dest.writeString(this.tid);
        dest.writeString(this.uname);
        dest.writeInt(this.praised);
    }
}
