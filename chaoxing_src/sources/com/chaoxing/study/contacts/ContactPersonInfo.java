package com.chaoxing.study.contacts;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26119y;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactPersonInfo implements Parcelable, Comparable {
    public static final int CATA_ATTENTION = 32;
    public static final int CATA_IM_USERS = 8;
    public static final int CATA_INNER_USERS = 1;
    public static final int CATA_MY_FRIEND = 16;
    public static final int CATA_OTHER_USERS = 4;
    public static final int CATA_OWNER_USERS = 2;
    public static final Parcelable.Creator<ContactPersonInfo> CREATOR = new C24120a();
    public static final String ROLE_TYPE_SMART_SERVICE = "3";
    public static final int ROLE_TYPE_SMART_SERVICE_INT = 3;
    public static final int TYPE_ALL_SEARCH = 11;
    public static final int TYPE_ATTENTION_MY = 15;
    public static final int TYPE_CHAT_GOURP = 17;
    public static final int TYPE_CHAT_SINGLE = 19;
    public static final int TYPE_CLAZZ_PERSON = 7;
    public static final int TYPE_DEPTMENT = 1;
    public static final int TYPE_EMAIL = 3;
    public static final int TYPE_GROUP = 5;
    public static final int TYPE_GROUP_PERSON = 6;
    public static final int TYPE_INNER_CONTACT = 0;
    public static final int TYPE_MY_ATTENTION = 14;
    public static final int TYPE_MY_FRIEND = 12;
    public static final int TYPE_PERSON_GROUP = 13;
    public static final int TYPE_PHONE = 2;
    public static final int TYPE_SELF_DEPTMENT = 8;
    public static final int TYPE_SELF_PERSON = 9;
    public static final int TYPE_STRUCTURE = 201;
    public static final int TYPE_SUBJECT = 10;
    public static final int TYPE_SYS_CONTACT = 4;
    private AccountInfo accountInfo;
    private String alias;
    private long attentionTime;
    private boolean canDel;
    private int cata;
    private String category;
    private String classId;
    private String dept;
    private String deptDesc;
    private String deptID;
    private Map<String, String> deptMap;
    private String description;
    private String dxfid;
    private int eachother;
    private String email;
    private String fid;
    private String fullpinyin;
    private int gid;

    /* renamed from: id */
    private int f90730id;
    private long insertTime;
    private transient long lPuid;
    private transient long lUid;
    private long lastReadTime;
    private int manager;
    private int memberType;
    private int messageCount;
    private int mute;
    private String name;
    private String nick;
    private int open;
    private int opt;
    private String phone;
    private String pic;
    private String pic120;
    private String ppath;
    private String ppfid;
    private String puid;
    private long readerTime;
    private int resCount;
    private String rights;
    private String role;
    private String schoolname;
    private int sex;
    private String showDesc;
    private int showType;
    private String simplepinyin;
    private int status;
    private int topsign;
    private int type;
    private String uid;
    private String uname;
    private String unitFid;
    private UserFlowerData userFlowerData;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ContactPersonInfo$a */
    public class C24120a implements Parcelable.Creator<ContactPersonInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactPersonInfo createFromParcel(Parcel source) {
            return new ContactPersonInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ContactPersonInfo[] newArray(int size) {
            return new ContactPersonInfo[size];
        }
    }

    public ContactPersonInfo() {
        this.sex = -1;
        this.cata = 1;
        this.type = 0;
        this.showType = 0;
        this.resCount = -1;
        this.lPuid = -1L;
        this.lUid = -1L;
        this.deptMap = new HashMap();
    }

    private boolean equalsString(String a11, String b11) {
        int length;
        if (a11 == b11) {
            return true;
        }
        if (a11 == null || b11 == null || (length = a11.length()) != b11.length()) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (a11.charAt(i11) != b11.charAt(i11)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) o11;
        return (getlPuid() == 0 || contactPersonInfo.getlPuid() == 0) ? (getlUid() == 0 || getlUid() == 0) ? super.equals(o11) : getlUid() == contactPersonInfo.getlUid() : getlPuid() == contactPersonInfo.getlPuid();
    }

    public String getShowName() {
        return !TextUtils.isEmpty(this.name) ? this.name : (this.status == 2 || TextUtils.isEmpty(this.nick)) ? !TextUtils.isEmpty(this.phone) ? this.phone : !TextUtils.isEmpty(this.email) ? this.email : !TextUtils.isEmpty(this.uid) ? this.uid : "" : this.nick;
    }

    public static ContactPersonInfo fromPraiseUser(PraiseUser praiseUser) {
        if (praiseUser == null) {
            return null;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setName(praiseUser.getUname());
        contactPersonInfo.setUid(praiseUser.getUid() + "");
        contactPersonInfo.setPic(praiseUser.getUphoto());
        contactPersonInfo.setFid(praiseUser.getFid() + "");
        contactPersonInfo.setInsertTime(praiseUser.getInsertTime());
        return contactPersonInfo;
    }

    private String getCompareString() {
        if (TextUtils.isEmpty(this.fullpinyin)) {
            return "";
        }
        String str = this.name;
        if (TextUtils.isEmpty(str)) {
            str = this.nick;
        }
        if (TextUtils.isEmpty(str)) {
            return this.fullpinyin;
        }
        StringBuilder sb2 = new StringBuilder();
        String[] strArrSplit = this.fullpinyin.toLowerCase().split(" ");
        if (strArrSplit == null || strArrSplit.length == 0) {
            return this.fullpinyin;
        }
        int i11 = 0;
        for (String str2 : strArrSplit) {
            if (!TextUtils.isEmpty(str2)) {
                sb2.append(str2);
                if (i11 < str.length()) {
                    sb2.append(str.charAt(i11));
                    i11++;
                }
            }
        }
        return sb2.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object another) {
        return getCompareString().compareTo(((ContactPersonInfo) another).getCompareString());
    }

    public AccountInfo getAccountInfo() {
        return this.accountInfo;
    }

    public String getAlias() {
        return this.alias;
    }

    public long getAttentionTime() {
        return this.attentionTime;
    }

    public int getCata() {
        return this.cata;
    }

    public String getCategory() {
        return this.category;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getDept() {
        return this.dept;
    }

    public String getDeptDesc() {
        return this.deptDesc;
    }

    public String getDeptID() {
        return this.deptID;
    }

    public Map<String, String> getDeptMap() {
        if (this.deptMap == null) {
            this.deptMap = new HashMap();
        }
        return this.deptMap;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDxfid() {
        return this.dxfid;
    }

    public int getEachother() {
        return this.eachother;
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

    public int getGid() {
        return this.gid;
    }

    public String getHeadPinyin() {
        if (TextUtils.isEmpty(this.name) || TextUtils.isEmpty(this.fullpinyin)) {
            return "#";
        }
        String strTrim = this.fullpinyin.trim();
        if (!TextUtils.isEmpty(strTrim)) {
            String upperCase = strTrim.substring(0, 1).toUpperCase();
            if (upperCase.charAt(0) >= 'A' && upperCase.charAt(0) <= 'Z') {
                return upperCase;
            }
        }
        return "#";
    }

    public int getId() {
        return this.f90730id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public long getLastReadTime() {
        return this.lastReadTime;
    }

    public int getManager() {
        return this.manager;
    }

    public int getMemberType() {
        return this.memberType;
    }

    public int getMessageCount() {
        return this.messageCount;
    }

    public int getMute() {
        return this.mute;
    }

    public String getName() {
        return this.name;
    }

    public String getNick() {
        return this.nick;
    }

    public int getOpen() {
        return this.open;
    }

    public int getOpt() {
        return this.opt;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getPic120() {
        if (TextUtils.isEmpty(this.pic120)) {
            this.pic120 = C26119y.m106926i(this.pic);
        }
        return this.pic120;
    }

    public String getPicRaw() {
        return this.pic;
    }

    public String getPpath() {
        return this.ppath;
    }

    public String getPpfid() {
        return this.ppfid;
    }

    public String getPuid() {
        return this.puid;
    }

    public long getReaderTime() {
        return this.readerTime;
    }

    public int getResCount() {
        return this.resCount;
    }

    public String getRights() {
        return this.rights;
    }

    public String getRole() {
        return this.role;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public int getSex() {
        return this.sex;
    }

    public String getShowDesc() {
        return this.showDesc;
    }

    public int getShowType() {
        return this.showType;
    }

    public String getSimplepinyin() {
        return this.simplepinyin;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTopsign() {
        return this.topsign;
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

    public String getUnitFid() {
        return this.unitFid;
    }

    public UserFlowerData getUserFlowerData() {
        return this.userFlowerData;
    }

    public long getlPuid() {
        if (this.lPuid == -1) {
            if (TextUtils.isEmpty(this.puid)) {
                this.lPuid = 0L;
            }
            try {
                this.lPuid = Long.parseLong(this.puid);
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
                this.lPuid = 0L;
            }
        }
        return this.lPuid;
    }

    public long getlUid() {
        if (this.lUid == -1) {
            if (TextUtils.isEmpty(this.uid)) {
                this.lUid = 0L;
            }
            try {
                this.lUid = Long.parseLong(this.uid);
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
                this.lUid = 0L;
            }
        }
        return this.lUid;
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.puid;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public boolean isCanDel() {
        return this.canDel;
    }

    public boolean isSmartService() {
        return TextUtils.equals(this.role, "3");
    }

    public void setAccountInfo(AccountInfo pAccountInfo) {
        this.accountInfo = pAccountInfo;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public void setAttentionTime(long attentionTime) {
        this.attentionTime = attentionTime;
    }

    public void setCanDel(boolean canDel) {
        this.canDel = canDel;
    }

    public void setCata(int cata) {
        this.cata = cata;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public void setDeptDesc(String deptDesc) {
        this.deptDesc = deptDesc;
    }

    public void setDeptID(String pDeptID) {
        this.deptID = pDeptID;
    }

    public void setDeptMap(Map<String, String> deptMap) {
        this.deptMap = deptMap;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDxfid(String dxfid) {
        this.dxfid = dxfid;
    }

    public void setEachother(int eachother) {
        this.eachother = eachother;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setFullpinyin(String fullpinyin) {
        this.fullpinyin = fullpinyin;
    }

    public void setGid(int gid) {
        this.gid = gid;
    }

    public void setId(int id2) {
        this.f90730id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setLastReadTime(long lastReadTime) {
        this.lastReadTime = lastReadTime;
    }

    public void setManager(int manager) {
        this.manager = manager;
    }

    public void setMemberType(int memberType) {
        this.memberType = memberType;
    }

    public void setMessageCount(int messageCount) {
        this.messageCount = messageCount;
    }

    public void setMute(int mute) {
        this.mute = mute;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public void setOpen(int open) {
        this.open = open;
    }

    public void setOpt(int pOpt) {
        this.opt = pOpt;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPic(String pic) {
        this.pic = pic;
        this.pic120 = null;
    }

    public void setPpath(String pPpath) {
        this.ppath = pPpath;
    }

    public void setPpfid(String ppfid) {
        this.ppfid = ppfid;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setReaderTime(long readerTime) {
        this.readerTime = readerTime;
    }

    public void setResCount(int resCount) {
        this.resCount = resCount;
    }

    public void setRights(String rights) {
        this.rights = rights;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public void setShowDesc(String showDesc) {
        this.showDesc = showDesc;
    }

    public void setShowType(int showType) {
        this.showType = showType;
    }

    public void setSimplepinyin(String simplepinyin) {
        this.simplepinyin = simplepinyin;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTopsign(int topsign) {
        this.topsign = topsign;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public void setUnitFid(String pUnitFid) {
        this.unitFid = pUnitFid;
    }

    public void setUserFlowerData(UserFlowerData userFlowerData) {
        this.userFlowerData = userFlowerData;
    }

    public Account toUserInfo() {
        Account account = new Account();
        account.setUid(getUid());
        account.setPuid(getPuid());
        account.setName(getName());
        account.setNick(getNick());
        account.setSex(getSex());
        account.setPhone(getPhone());
        account.setEmail(getEmail());
        account.setDept(getDept());
        account.setPic(getPic());
        if (!TextUtils.isEmpty(getRights())) {
            account.setRights(Integer.parseInt(getRights()));
        }
        return account;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f90730id);
        parcel.writeString(this.uid);
        parcel.writeString(this.puid);
        parcel.writeString(this.fid);
        parcel.writeString(this.dxfid);
        parcel.writeString(this.ppfid);
        parcel.writeString(this.name);
        parcel.writeString(this.uname);
        parcel.writeString(this.nick);
        parcel.writeString(this.phone);
        parcel.writeString(this.email);
        parcel.writeString(this.fullpinyin);
        parcel.writeString(this.simplepinyin);
        parcel.writeString(this.dept);
        parcel.writeString(this.deptID);
        parcel.writeString(this.rights);
        parcel.writeString(this.pic);
        parcel.writeString(this.pic120);
        parcel.writeInt(this.sex);
        parcel.writeString(this.schoolname);
        parcel.writeInt(this.status);
        parcel.writeInt(this.cata);
        parcel.writeInt(this.type);
        parcel.writeInt(this.showType);
        parcel.writeByte(this.canDel ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.resCount);
        parcel.writeLong(this.readerTime);
        parcel.writeParcelable(this.userFlowerData, i11);
        parcel.writeLong(this.insertTime);
        parcel.writeLong(this.attentionTime);
        parcel.writeLong(this.lastReadTime);
        parcel.writeInt(this.topsign);
        parcel.writeString(this.alias);
        parcel.writeInt(this.gid);
        parcel.writeInt(this.eachother);
        parcel.writeInt(this.memberType);
        parcel.writeInt(this.mute);
        parcel.writeInt(this.manager);
        parcel.writeString(this.showDesc);
        parcel.writeString(this.classId);
        parcel.writeString(this.ppath);
        parcel.writeString(this.unitFid);
        parcel.writeInt(this.opt);
        parcel.writeString(this.description);
        parcel.writeString(this.role);
        parcel.writeMap(this.deptMap);
        parcel.writeParcelable(this.accountInfo, i11);
        parcel.writeString(this.deptDesc);
        parcel.writeString(this.category);
        parcel.writeInt(this.open);
    }

    private boolean containKey(String value, String kw2) {
        if (TextUtils.isEmpty(value) || !value.replaceAll(" ", "").contains(kw2)) {
            return false;
        }
        return true;
    }

    public String getPic() {
        return getPic120();
    }

    public boolean isSearchResult(String kw2) {
        if (TextUtils.isEmpty(kw2)) {
            return false;
        }
        if (containKey(getName(), kw2) || containKey(getFullpinyin(), kw2) || containKey(getSimplepinyin(), kw2)) {
            return true;
        }
        if (kw2.length() > 3 && containKey(getPhone(), kw2)) {
            return true;
        }
        if ((kw2.length() <= 3 || !containKey(getEmail(), kw2)) && !containKey(getAlias(), kw2)) {
            return false;
        }
        return true;
    }

    public void readFromParcel(Parcel source) {
        boolean z11;
        this.f90730id = source.readInt();
        this.uid = source.readString();
        this.puid = source.readString();
        this.fid = source.readString();
        this.dxfid = source.readString();
        this.ppfid = source.readString();
        this.name = source.readString();
        this.uname = source.readString();
        this.nick = source.readString();
        this.phone = source.readString();
        this.email = source.readString();
        this.fullpinyin = source.readString();
        this.simplepinyin = source.readString();
        this.dept = source.readString();
        this.deptID = source.readString();
        this.rights = source.readString();
        this.pic = source.readString();
        this.pic120 = source.readString();
        this.sex = source.readInt();
        this.schoolname = source.readString();
        this.status = source.readInt();
        this.cata = source.readInt();
        this.type = source.readInt();
        this.showType = source.readInt();
        if (source.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.canDel = z11;
        this.resCount = source.readInt();
        this.readerTime = source.readLong();
        this.userFlowerData = (UserFlowerData) source.readParcelable(UserFlowerData.class.getClassLoader());
        this.insertTime = source.readLong();
        this.attentionTime = source.readLong();
        this.lastReadTime = source.readLong();
        this.topsign = source.readInt();
        this.alias = source.readString();
        this.gid = source.readInt();
        this.eachother = source.readInt();
        this.memberType = source.readInt();
        this.mute = source.readInt();
        this.manager = source.readInt();
        this.showDesc = source.readString();
        this.classId = source.readString();
        this.ppath = source.readString();
        this.unitFid = source.readString();
        this.opt = source.readInt();
        this.description = source.readString();
        this.role = source.readString();
        this.deptMap = source.readHashMap(HashMap.class.getClassLoader());
        this.accountInfo = (AccountInfo) source.readParcelable(AccountInfo.class.getClassLoader());
        this.deptDesc = source.readString();
        this.category = source.readString();
        this.open = source.readInt();
    }

    public ContactPersonInfo(Parcel in2) {
        this.sex = -1;
        this.cata = 1;
        this.type = 0;
        this.showType = 0;
        this.resCount = -1;
        this.lPuid = -1L;
        this.lUid = -1L;
        this.deptMap = new HashMap();
        this.f90730id = in2.readInt();
        this.uid = in2.readString();
        this.puid = in2.readString();
        this.fid = in2.readString();
        this.dxfid = in2.readString();
        this.ppfid = in2.readString();
        this.name = in2.readString();
        this.uname = in2.readString();
        this.nick = in2.readString();
        this.phone = in2.readString();
        this.email = in2.readString();
        this.fullpinyin = in2.readString();
        this.simplepinyin = in2.readString();
        this.dept = in2.readString();
        this.deptID = in2.readString();
        this.rights = in2.readString();
        this.pic = in2.readString();
        this.pic120 = in2.readString();
        this.sex = in2.readInt();
        this.schoolname = in2.readString();
        this.status = in2.readInt();
        this.cata = in2.readInt();
        this.type = in2.readInt();
        this.showType = in2.readInt();
        this.canDel = in2.readByte() != 0;
        this.resCount = in2.readInt();
        this.readerTime = in2.readLong();
        this.userFlowerData = (UserFlowerData) in2.readParcelable(UserFlowerData.class.getClassLoader());
        this.insertTime = in2.readLong();
        this.attentionTime = in2.readLong();
        this.lastReadTime = in2.readLong();
        this.topsign = in2.readInt();
        this.alias = in2.readString();
        this.gid = in2.readInt();
        this.eachother = in2.readInt();
        this.memberType = in2.readInt();
        this.mute = in2.readInt();
        this.manager = in2.readInt();
        this.showDesc = in2.readString();
        this.classId = in2.readString();
        this.ppath = in2.readString();
        this.unitFid = in2.readString();
        this.opt = in2.readInt();
        this.description = in2.readString();
        this.role = in2.readString();
        this.deptMap = in2.readHashMap(HashMap.class.getClassLoader());
        this.accountInfo = (AccountInfo) in2.readParcelable(AccountInfo.class.getClassLoader());
        this.deptDesc = in2.readString();
        this.category = in2.readString();
        this.open = in2.readInt();
    }

    public String getShowName(Context context) {
        return getShowName();
    }
}
