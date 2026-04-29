package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Account implements Parcelable {
    public static final String ACCOUNT_KEY_FANYA = "cx_fanya";
    public static final String ACCOUNT_KEY_OPAC = "cx_opac";
    public static final int ACCOUNT_TYPE_FANYA = 2;
    public static final int ACCOUNT_TYPE_OPAC = 1;
    public static final Parcelable.Creator<Account> CREATOR = new C24077a();
    public static final int HIDDEN_INFO = 1;
    public static final int LOGIN_BY_EMAIL = 1;
    public static final int LOGIN_BY_PHONE = 2;
    public static final int SEX_FEMALE = 0;
    public static final int SEX_MALE = 1;
    public static final int SEX_SECRET = -1;
    public static final int SHOW_INFO = 0;
    public static final int TYPE_CLOSE = 1;
    public static final int TYPE_OPEN = 2;
    private AccountInfo accountInfo;
    private boolean bindFanya;
    private boolean bindOpac;
    private int boundaccount;
    private String category;
    private String clientId;
    private CodeInfo codeInfo;
    private CodeInfos codeInfos;
    private Controlinfo controlinfo;
    private int copyRight;
    private String dept;
    private String dxfid;
    private String email;
    private String fid;
    private String fullpinyin;
    private int industry;
    private int inputfid;
    private String invitecode;
    private int isCertify;
    private int isNewUser;
    private int loginId;
    private int maintype;
    private String name;
    private int needInputCode;
    private int needIntruction;
    private String nick;
    private String openid4;
    private String openid4dxfid;
    private String openid4fid;
    private String phone;
    private String pic;
    private String ppfid;
    private String privacyPolicyVersion;
    private String puid;
    private int rights;
    private String roleid;
    private int rosterrights;
    private String schoolname;
    private int sex;
    private String simplepinyin;
    private List<SpecialDomain> specialDomains;
    private int status;
    private String studentcode;
    private String switchInfo;
    private int toolbarType;
    private int type;
    private String uid;
    private String uname;
    private UnitConfigInfo unitConfigInfo;
    private List<UnitConfigInfo> unitConfigInfos;
    private String updateWay;
    private String url;
    private UserConfig userConfig;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.Account$a */
    public class C24077a implements Parcelable.Creator<Account> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Account createFromParcel(Parcel parcel) {
            return new Account(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Account[] newArray(int i11) {
            return new Account[i11];
        }
    }

    public Account() {
        this.isCertify = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AccountInfo getAccountInfo() {
        return this.accountInfo;
    }

    public int getBoundaccount() {
        return this.boundaccount;
    }

    public String getCategory() {
        return this.category;
    }

    public String getClientId() {
        return this.clientId;
    }

    public CodeInfo getCodeInfo() {
        return this.codeInfo;
    }

    public CodeInfos getCodeInfos() {
        return this.codeInfos;
    }

    public Controlinfo getControlinfo() {
        return this.controlinfo;
    }

    public int getCopyRight() {
        return this.copyRight;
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

    public String getFid() {
        return this.fid;
    }

    public String getFullpinyin() {
        return this.fullpinyin;
    }

    public int getIndustry() {
        return this.industry;
    }

    public int getInputfid() {
        return this.inputfid;
    }

    public String getInvitecode() {
        return this.invitecode;
    }

    public int getIsCertify() {
        return this.isCertify;
    }

    public int getIsNewUser() {
        return this.isNewUser;
    }

    public int getLoginId() {
        return this.loginId;
    }

    public int getMaintype() {
        return this.maintype;
    }

    public String getName() {
        return this.name;
    }

    public int getNeedInputCode() {
        return this.needInputCode;
    }

    public int getNeedIntruction() {
        return this.needIntruction;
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

    public String getPhone() {
        return this.phone;
    }

    public String getPic() {
        return this.pic;
    }

    public String getPpfid() {
        return this.ppfid;
    }

    public String getPrivacyPolicyVersion() {
        return this.privacyPolicyVersion;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getRights() {
        return this.rights;
    }

    public String getRoleid() {
        return this.roleid;
    }

    public int getRosterrights() {
        return this.rosterrights;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public int getSex() {
        return this.sex;
    }

    public String getSimplepinyin() {
        return this.simplepinyin;
    }

    public List<SpecialDomain> getSpecialDomains() {
        return this.specialDomains;
    }

    public int getStatus() {
        return this.status;
    }

    public String getStudentcode() {
        return this.studentcode;
    }

    public String getSwitchInfo() {
        return this.switchInfo;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public UnitConfigInfo getUnitConfigInfo() {
        return this.unitConfigInfo;
    }

    public List<UnitConfigInfo> getUnitConfigInfos() {
        return this.unitConfigInfos;
    }

    public String getUpdateWay() {
        return this.updateWay;
    }

    public String getUrl() {
        return this.url;
    }

    public UserConfig getUserConfig() {
        return this.userConfig;
    }

    public boolean isBindFanya() {
        return this.bindFanya;
    }

    public boolean isBindOpac() {
        return this.bindOpac;
    }

    public void setAccountInfo(AccountInfo accountInfo) {
        this.accountInfo = accountInfo;
    }

    public void setBindFanya(boolean z11) {
        this.bindFanya = z11;
    }

    public void setBindOpac(boolean z11) {
        this.bindOpac = z11;
    }

    public void setBoundaccount(int i11) {
        this.boundaccount = i11;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setCodeInfo(CodeInfo codeInfo) {
        this.codeInfo = codeInfo;
    }

    public void setCodeInfos(CodeInfos codeInfos) {
        this.codeInfos = codeInfos;
    }

    public void setControlinfo(Controlinfo controlinfo) {
        this.controlinfo = controlinfo;
    }

    public void setCopyRight(int i11) {
        this.copyRight = i11;
    }

    public void setDept(String str) {
        this.dept = str;
    }

    public void setDxfid(String str) {
        this.dxfid = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setFid(String str) {
        this.fid = str;
    }

    public void setFullpinyin(String str) {
        this.fullpinyin = str;
    }

    public void setIndustry(int i11) {
        this.industry = i11;
    }

    public void setInputfid(int i11) {
        this.inputfid = i11;
    }

    public void setInvitecode(String str) {
        this.invitecode = str;
    }

    public void setIsCertify(int i11) {
        this.isCertify = i11;
    }

    public void setIsNewUser(int i11) {
        this.isNewUser = i11;
    }

    public void setLoginId(int i11) {
        this.loginId = i11;
    }

    public void setMaintype(int i11) {
        this.maintype = i11;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNeedInputCode(int i11) {
        this.needInputCode = i11;
    }

    public void setNeedIntruction(int i11) {
        this.needIntruction = i11;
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

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setPic(String str) {
        this.pic = str;
    }

    public void setPpfid(String str) {
        this.ppfid = str;
    }

    public void setPrivacyPolicyVersion(String str) {
        this.privacyPolicyVersion = str;
    }

    public void setPuid(String str) {
        this.puid = str;
    }

    public void setRights(int i11) {
        this.rights = i11;
    }

    public void setRoleid(String str) {
        this.roleid = str;
    }

    public void setRosterrights(int i11) {
        this.rosterrights = i11;
    }

    public void setSchoolname(String str) {
        this.schoolname = str;
    }

    public void setSex(int i11) {
        this.sex = i11;
    }

    public void setSimplepinyin(String str) {
        this.simplepinyin = str;
    }

    public void setSpecialDomains(List<SpecialDomain> list) {
        this.specialDomains = list;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }

    public void setStudentcode(String str) {
        this.studentcode = str;
    }

    public void setSwitchInfo(String str) {
        this.switchInfo = str;
    }

    public void setToolbarType(int i11) {
        this.toolbarType = i11;
    }

    public void setType(int i11) {
        this.type = i11;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setUname(String str) {
        this.uname = str;
    }

    public void setUnitConfigInfo(UnitConfigInfo unitConfigInfo) {
        this.unitConfigInfo = unitConfigInfo;
    }

    public void setUnitConfigInfos(List<UnitConfigInfo> list) {
        this.unitConfigInfos = list;
    }

    public void setUpdateWay(String str) {
        this.updateWay = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUserConfig(UserConfig userConfig) {
        this.userConfig = userConfig;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.fid);
        parcel.writeString(this.uid);
        parcel.writeString(this.puid);
        parcel.writeString(this.name);
        parcel.writeInt(this.rosterrights);
        parcel.writeParcelable(this.codeInfos, i11);
        parcel.writeInt(this.boundaccount);
        parcel.writeInt(this.loginId);
        parcel.writeParcelable(this.codeInfo, i11);
        parcel.writeString(this.invitecode);
        parcel.writeString(this.pic);
        parcel.writeInt(this.type);
        parcel.writeInt(this.isCertify);
        parcel.writeString(this.uname);
        parcel.writeInt(this.copyRight);
        parcel.writeString(this.schoolname);
        parcel.writeParcelable(this.unitConfigInfo, i11);
        parcel.writeTypedList(this.unitConfigInfos);
        parcel.writeString(this.phone);
        parcel.writeByte(this.bindFanya ? (byte) 1 : (byte) 0);
        parcel.writeString(this.updateWay);
        parcel.writeString(this.fullpinyin);
        parcel.writeInt(this.status);
        parcel.writeString(this.roleid);
        parcel.writeString(this.nick);
        parcel.writeString(this.dxfid);
        parcel.writeInt(this.rights);
        parcel.writeInt(this.needInputCode);
        parcel.writeInt(this.needIntruction);
        parcel.writeByte(this.bindOpac ? (byte) 1 : (byte) 0);
        parcel.writeString(this.email);
        parcel.writeString(this.ppfid);
        parcel.writeParcelable(this.accountInfo, i11);
        parcel.writeString(this.simplepinyin);
        parcel.writeInt(this.sex);
        parcel.writeString(this.dept);
        parcel.writeInt(this.isNewUser);
        parcel.writeString(this.category);
        parcel.writeInt(this.maintype);
        parcel.writeString(this.url);
        parcel.writeInt(this.toolbarType);
        parcel.writeParcelable(this.controlinfo, i11);
        parcel.writeInt(this.industry);
        parcel.writeString(this.studentcode);
        parcel.writeInt(this.inputfid);
        parcel.writeString(this.openid4fid);
        parcel.writeString(this.openid4dxfid);
        parcel.writeString(this.openid4);
        parcel.writeString(this.switchInfo);
        parcel.writeParcelable(this.userConfig, i11);
        parcel.writeString(this.privacyPolicyVersion);
        parcel.writeString(this.clientId);
        parcel.writeTypedList(this.specialDomains);
    }

    public Account(Parcel parcel) {
        this.isCertify = -1;
        this.fid = parcel.readString();
        this.uid = parcel.readString();
        this.puid = parcel.readString();
        this.name = parcel.readString();
        this.rosterrights = parcel.readInt();
        this.codeInfos = (CodeInfos) parcel.readParcelable(CodeInfos.class.getClassLoader());
        this.boundaccount = parcel.readInt();
        this.loginId = parcel.readInt();
        this.codeInfo = (CodeInfo) parcel.readParcelable(CodeInfo.class.getClassLoader());
        this.invitecode = parcel.readString();
        this.pic = parcel.readString();
        this.type = parcel.readInt();
        this.isCertify = parcel.readInt();
        this.uname = parcel.readString();
        this.copyRight = parcel.readInt();
        this.schoolname = parcel.readString();
        this.unitConfigInfo = (UnitConfigInfo) parcel.readParcelable(UnitConfigInfo.class.getClassLoader());
        this.unitConfigInfos = parcel.createTypedArrayList(UnitConfigInfo.CREATOR);
        this.phone = parcel.readString();
        this.bindFanya = parcel.readByte() != 0;
        this.updateWay = parcel.readString();
        this.fullpinyin = parcel.readString();
        this.status = parcel.readInt();
        this.roleid = parcel.readString();
        this.nick = parcel.readString();
        this.dxfid = parcel.readString();
        this.rights = parcel.readInt();
        this.needInputCode = parcel.readInt();
        this.needIntruction = parcel.readInt();
        this.bindOpac = parcel.readByte() != 0;
        this.email = parcel.readString();
        this.ppfid = parcel.readString();
        this.accountInfo = (AccountInfo) parcel.readParcelable(AccountInfo.class.getClassLoader());
        this.simplepinyin = parcel.readString();
        this.sex = parcel.readInt();
        this.dept = parcel.readString();
        this.isNewUser = parcel.readInt();
        this.category = parcel.readString();
        this.maintype = parcel.readInt();
        this.url = parcel.readString();
        this.toolbarType = parcel.readInt();
        this.controlinfo = (Controlinfo) parcel.readParcelable(Controlinfo.class.getClassLoader());
        this.industry = parcel.readInt();
        this.studentcode = parcel.readString();
        this.inputfid = parcel.readInt();
        this.openid4fid = parcel.readString();
        this.openid4dxfid = parcel.readString();
        this.openid4 = parcel.readString();
        this.switchInfo = parcel.readString();
        this.userConfig = (UserConfig) parcel.readParcelable(UserConfig.class.getClassLoader());
        this.privacyPolicyVersion = parcel.readString();
        this.clientId = parcel.readString();
        this.specialDomains = parcel.createTypedArrayList(SpecialDomain.CREATOR);
    }
}
