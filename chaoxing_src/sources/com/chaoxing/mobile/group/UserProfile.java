package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.fanzhou.util.C26119y;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UserProfile implements Parcelable {
    public static final Parcelable.Creator<UserProfile> CREATOR = new C13652a();
    private List<Certificate> certificates;
    private String certification;
    private String dept;
    private List<DeptDesc> deptDesc;
    private String email;
    private long expireTime;
    private String fid;
    private String fullpinyin;
    private int hiddenDept;
    private int hiddenEmail;
    private int hiddenName;
    private int hiddenPhone;
    private int hiddenSchoolName;
    private String inviteCode;
    private String inviteCodeUrl;
    private int isShield;
    private String label;
    private int myFriendCount;
    private int myReplyCount;
    private int mySpecialCount;
    private int mySpecialsSubCount;
    private float myStarCount;
    private String name;
    private String nick;
    private int openedNoteCount;
    private String operationAuth;
    private String phone;
    private String pic;
    private String pic120;
    private String puid;
    private int replyCount;
    private long rights;
    private String schoolname;
    private int sex;
    private int showQrcode;
    private int sign_ban;
    private int sign_rname;
    private int status;
    private int subScribeCount;
    private int topicCount;
    private String uid;
    private UserPositionAndWorkplace userPositionAndWorkplace;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.UserProfile$a */
    public class C13652a implements Parcelable.Creator<UserProfile> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserProfile createFromParcel(Parcel in2) {
            return new UserProfile(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserProfile[] newArray(int size) {
            return new UserProfile[size];
        }
    }

    public UserProfile() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserProfile(Parcel in2) {
        this.uid = in2.readString();
        this.dept = in2.readString();
        this.email = in2.readString();
        this.name = in2.readString();
        this.nick = in2.readString();
        this.phone = in2.readString();
        this.pic = in2.readString();
        this.pic120 = in2.readString();
        this.schoolname = in2.readString();
        this.sex = in2.readInt();
        this.topicCount = in2.readInt();
        this.replyCount = in2.readInt();
        this.hiddenDept = in2.readInt();
        this.hiddenEmail = in2.readInt();
        this.hiddenName = in2.readInt();
        this.hiddenPhone = in2.readInt();
        this.hiddenSchoolName = in2.readInt();
        this.fid = in2.readString();
        this.openedNoteCount = in2.readInt();
        this.subScribeCount = in2.readInt();
        this.rights = in2.readLong();
        this.myFriendCount = in2.readInt();
        this.myReplyCount = in2.readInt();
        this.mySpecialsSubCount = in2.readInt();
        this.myStarCount = in2.readFloat();
        this.puid = in2.readString();
        this.mySpecialCount = in2.readInt();
        this.isShield = in2.readInt();
        this.inviteCode = in2.readString();
        this.expireTime = in2.readLong();
        this.showQrcode = in2.readInt();
        this.sign_ban = in2.readInt();
        this.sign_rname = in2.readInt();
        this.inviteCodeUrl = in2.readString();
        this.status = in2.readInt();
        this.certification = in2.readString();
        this.fullpinyin = in2.readString();
        this.userPositionAndWorkplace = (UserPositionAndWorkplace) in2.readParcelable(UserPositionAndWorkplace.class.getClassLoader());
        this.label = in2.readString();
        this.operationAuth = in2.readString();
        this.deptDesc = in2.createTypedArrayList(DeptDesc.CREATOR);
        this.certificates = in2.createTypedArrayList(Certificate.CREATOR);
    }

    public List<Certificate> getCertificates() {
        return this.certificates;
    }

    public String getCertification() {
        return this.certification;
    }

    public String getDept() {
        return this.dept;
    }

    public List<DeptDesc> getDeptDesc() {
        return this.deptDesc;
    }

    public String getEmail() {
        return this.email;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public String getFid() {
        return this.fid;
    }

    public String getFullpinyin() {
        return this.fullpinyin;
    }

    public int getHiddenDept() {
        return this.hiddenDept;
    }

    public int getHiddenEmail() {
        return this.hiddenEmail;
    }

    public int getHiddenName() {
        return this.hiddenName;
    }

    public int getHiddenPhone() {
        return this.hiddenPhone;
    }

    public int getHiddenSchoolName() {
        return this.hiddenSchoolName;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public String getInviteCodeUrl() {
        return this.inviteCodeUrl;
    }

    public int getIsShield() {
        return this.isShield;
    }

    public String getLabel() {
        return this.label;
    }

    public int getMyFriendCount() {
        return this.myFriendCount;
    }

    public int getMyReplyCount() {
        return this.myReplyCount;
    }

    public int getMySpecialCount() {
        return this.mySpecialCount;
    }

    public int getMySpecialsSubCount() {
        return this.mySpecialsSubCount;
    }

    public float getMyStarCount() {
        return this.myStarCount;
    }

    public String getName() {
        return this.name;
    }

    public String getNick() {
        return this.nick;
    }

    public int getOpenedNoteCount() {
        return this.openedNoteCount;
    }

    public String getOperationAuth() {
        return this.operationAuth;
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

    public String getPuid() {
        return this.puid;
    }

    public int getReplyCount() {
        return this.replyCount;
    }

    public long getRights() {
        return this.rights;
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

    public int getSign_ban() {
        return this.sign_ban;
    }

    public int getSign_rname() {
        return this.sign_rname;
    }

    public int getStatus() {
        return this.status;
    }

    public int getSubScribeCount() {
        return this.subScribeCount;
    }

    public int getTopicCount() {
        return this.topicCount;
    }

    public String getUid() {
        return this.uid;
    }

    public UserPositionAndWorkplace getUserPositionAndWorkplace() {
        return this.userPositionAndWorkplace;
    }

    public void setCertificates(List<Certificate> certificates) {
        this.certificates = certificates;
    }

    public void setCertification(String certification) {
        this.certification = certification;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public void setDeptDesc(List<DeptDesc> deptDesc) {
        this.deptDesc = deptDesc;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setExpireTime(long expireTime) {
        this.expireTime = expireTime;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setFullpinyin(String fullpinyin) {
        this.fullpinyin = fullpinyin;
    }

    public void setHiddenDept(int hiddenDept) {
        this.hiddenDept = hiddenDept;
    }

    public void setHiddenEmail(int hiddenEmail) {
        this.hiddenEmail = hiddenEmail;
    }

    public void setHiddenName(int hiddenName) {
        this.hiddenName = hiddenName;
    }

    public void setHiddenPhone(int hiddenPhone) {
        this.hiddenPhone = hiddenPhone;
    }

    public void setHiddenSchoolName(int hiddenSchoolName) {
        this.hiddenSchoolName = hiddenSchoolName;
    }

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }

    public void setInviteCodeUrl(String inviteCodeUrl) {
        this.inviteCodeUrl = inviteCodeUrl;
    }

    public void setIsShield(int isShield) {
        this.isShield = isShield;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setMyFriendCount(int myFriendCount) {
        this.myFriendCount = myFriendCount;
    }

    public void setMyReplyCount(int myReplyCount) {
        this.myReplyCount = myReplyCount;
    }

    public void setMySpecialCount(int mySpecialCount) {
        this.mySpecialCount = mySpecialCount;
    }

    public void setMySpecialsSubCount(int mySpecialsSubCount) {
        this.mySpecialsSubCount = mySpecialsSubCount;
    }

    public void setMyStarCount(float myStarCount) {
        this.myStarCount = myStarCount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public void setOpenedNoteCount(int openedNoteCount) {
        this.openedNoteCount = openedNoteCount;
    }

    public void setOperationAuth(String operationAuth) {
        this.operationAuth = operationAuth;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPic(String pic) {
        this.pic = pic;
        this.pic120 = null;
    }

    public void setPic120(String pic120) {
        this.pic120 = pic120;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setReplyCount(int replyCount) {
        this.replyCount = replyCount;
    }

    public void setRights(long rights) {
        this.rights = rights;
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

    public void setSign_ban(int sign_ban) {
        this.sign_ban = sign_ban;
    }

    public void setSign_rname(int sign_rname) {
        this.sign_rname = sign_rname;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setSubScribeCount(int subScribeCount) {
        this.subScribeCount = subScribeCount;
    }

    public void setTopicCount(int topicCount) {
        this.topicCount = topicCount;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUserPositionAndWorkplace(UserPositionAndWorkplace userPositionAndWorkplace) {
        this.userPositionAndWorkplace = userPositionAndWorkplace;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeString(this.dept);
        dest.writeString(this.email);
        dest.writeString(this.name);
        dest.writeString(this.nick);
        dest.writeString(this.phone);
        dest.writeString(this.pic);
        dest.writeString(this.pic120);
        dest.writeString(this.schoolname);
        dest.writeInt(this.sex);
        dest.writeInt(this.topicCount);
        dest.writeInt(this.replyCount);
        dest.writeInt(this.hiddenDept);
        dest.writeInt(this.hiddenEmail);
        dest.writeInt(this.hiddenName);
        dest.writeInt(this.hiddenPhone);
        dest.writeInt(this.hiddenSchoolName);
        dest.writeString(this.fid);
        dest.writeInt(this.openedNoteCount);
        dest.writeInt(this.subScribeCount);
        dest.writeLong(this.rights);
        dest.writeInt(this.myFriendCount);
        dest.writeInt(this.myReplyCount);
        dest.writeInt(this.mySpecialsSubCount);
        dest.writeFloat(this.myStarCount);
        dest.writeString(this.puid);
        dest.writeInt(this.mySpecialCount);
        dest.writeInt(this.isShield);
        dest.writeString(this.inviteCode);
        dest.writeLong(this.expireTime);
        dest.writeInt(this.showQrcode);
        dest.writeInt(this.sign_ban);
        dest.writeInt(this.sign_rname);
        dest.writeString(this.inviteCodeUrl);
        dest.writeInt(this.status);
        dest.writeString(this.certification);
        dest.writeString(this.fullpinyin);
        dest.writeParcelable(this.userPositionAndWorkplace, flags);
        dest.writeString(this.label);
        dest.writeString(this.operationAuth);
        dest.writeTypedList(this.deptDesc);
        dest.writeTypedList(this.certificates);
    }

    public String getPic() {
        return getPic120();
    }

    public String getRole() {
        try {
            return new JSONObject(getOperationAuth()).optString("role");
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean isSmartService() {
        return TextUtils.equals(getRole(), "3");
    }
}
