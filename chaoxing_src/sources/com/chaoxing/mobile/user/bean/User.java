package com.chaoxing.mobile.user.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class User implements Parcelable {
    public static final Parcelable.Creator<User> CREATOR = new C22731a();
    private List<Certificate> certificates;
    private String certification;
    private String dept;
    private List<DeptDesc> deptDesc;
    private String email;
    private long expireTime;
    private long fid;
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
    private long myFriendCount;
    private long myReplyCount;
    private long mySpecialCount;
    private long mySpecialsSubCount;
    private float myStarCount;
    private String name;
    private String nick;
    private long openedNoteCount;
    private OperationAuth operationAuth;
    private String phone;
    private String pic;
    private String pic120;
    private String puid;
    private long replyCount;
    private long rights;
    private String schoolname;
    private int sex;
    private int showQrcode;
    private int sign_ban;
    private int sign_rname;
    private int status;
    private long subScribeCount;
    private long topicCount;
    private String uid;
    private UserPositionAndWorkplace userPositionAndWorkplace;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.bean.User$a */
    public class C22731a implements Parcelable.Creator<User> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public User createFromParcel(Parcel parcel) {
            return new User(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public User[] newArray(int i11) {
            return new User[i11];
        }
    }

    public User() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public User(Parcel parcel) {
        this.uid = parcel.readString();
        this.dept = parcel.readString();
        this.email = parcel.readString();
        this.name = parcel.readString();
        this.nick = parcel.readString();
        this.phone = parcel.readString();
        this.pic = parcel.readString();
        this.pic120 = parcel.readString();
        this.schoolname = parcel.readString();
        this.sex = parcel.readInt();
        this.topicCount = parcel.readLong();
        this.replyCount = parcel.readLong();
        this.hiddenDept = parcel.readInt();
        this.hiddenEmail = parcel.readInt();
        this.hiddenName = parcel.readInt();
        this.hiddenPhone = parcel.readInt();
        this.hiddenSchoolName = parcel.readInt();
        this.fid = parcel.readLong();
        this.openedNoteCount = parcel.readLong();
        this.subScribeCount = parcel.readLong();
        this.rights = parcel.readLong();
        this.myFriendCount = parcel.readLong();
        this.myReplyCount = parcel.readLong();
        this.mySpecialsSubCount = parcel.readLong();
        this.myStarCount = parcel.readFloat();
        this.puid = parcel.readString();
        this.mySpecialCount = parcel.readLong();
        this.isShield = parcel.readInt();
        this.inviteCode = parcel.readString();
        this.expireTime = parcel.readLong();
        this.showQrcode = parcel.readInt();
        this.sign_ban = parcel.readInt();
        this.sign_rname = parcel.readInt();
        this.inviteCodeUrl = parcel.readString();
        this.status = parcel.readInt();
        this.certification = parcel.readString();
        this.fullpinyin = parcel.readString();
        this.userPositionAndWorkplace = (UserPositionAndWorkplace) parcel.readParcelable(UserPositionAndWorkplace.class.getClassLoader());
        this.label = parcel.readString();
        this.operationAuth = (OperationAuth) parcel.readParcelable(OperationAuth.class.getClassLoader());
        this.deptDesc = parcel.createTypedArrayList(DeptDesc.CREATOR);
        this.certificates = parcel.createTypedArrayList(Certificate.CREATOR);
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

    public long getFid() {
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

    public long getMyFriendCount() {
        return this.myFriendCount;
    }

    public long getMyReplyCount() {
        return this.myReplyCount;
    }

    public long getMySpecialCount() {
        return this.mySpecialCount;
    }

    public long getMySpecialsSubCount() {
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

    public long getOpenedNoteCount() {
        return this.openedNoteCount;
    }

    public OperationAuth getOperationAuth() {
        return this.operationAuth;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getPic() {
        return this.pic;
    }

    public String getPic120() {
        return this.pic120;
    }

    public String getPuid() {
        return this.puid;
    }

    public long getReplyCount() {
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

    public long getSubScribeCount() {
        return this.subScribeCount;
    }

    public long getTopicCount() {
        return this.topicCount;
    }

    public String getUid() {
        return this.uid;
    }

    public UserPositionAndWorkplace getUserPositionAndWorkplace() {
        return this.userPositionAndWorkplace;
    }

    public void setCertificates(List<Certificate> list) {
        this.certificates = list;
    }

    public void setCertification(String str) {
        this.certification = str;
    }

    public void setDept(String str) {
        this.dept = str;
    }

    public void setDeptDesc(List<DeptDesc> list) {
        this.deptDesc = list;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setExpireTime(long j11) {
        this.expireTime = j11;
    }

    public void setFid(long j11) {
        this.fid = j11;
    }

    public void setFullpinyin(String str) {
        this.fullpinyin = str;
    }

    public void setHiddenDept(int i11) {
        this.hiddenDept = i11;
    }

    public void setHiddenEmail(int i11) {
        this.hiddenEmail = i11;
    }

    public void setHiddenName(int i11) {
        this.hiddenName = i11;
    }

    public void setHiddenPhone(int i11) {
        this.hiddenPhone = i11;
    }

    public void setHiddenSchoolName(int i11) {
        this.hiddenSchoolName = i11;
    }

    public void setInviteCode(String str) {
        this.inviteCode = str;
    }

    public void setInviteCodeUrl(String str) {
        this.inviteCodeUrl = str;
    }

    public void setIsShield(int i11) {
        this.isShield = i11;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setMyFriendCount(long j11) {
        this.myFriendCount = j11;
    }

    public void setMyReplyCount(long j11) {
        this.myReplyCount = j11;
    }

    public void setMySpecialCount(long j11) {
        this.mySpecialCount = j11;
    }

    public void setMySpecialsSubCount(long j11) {
        this.mySpecialsSubCount = j11;
    }

    public void setMyStarCount(float f11) {
        this.myStarCount = f11;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNick(String str) {
        this.nick = str;
    }

    public void setOpenedNoteCount(long j11) {
        this.openedNoteCount = j11;
    }

    public void setOperationAuth(OperationAuth operationAuth) {
        this.operationAuth = operationAuth;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setPic(String str) {
        this.pic = str;
    }

    public void setPic120(String str) {
        this.pic120 = str;
    }

    public void setPuid(String str) {
        this.puid = str;
    }

    public void setReplyCount(long j11) {
        this.replyCount = j11;
    }

    public void setRights(long j11) {
        this.rights = j11;
    }

    public void setSchoolname(String str) {
        this.schoolname = str;
    }

    public void setSex(int i11) {
        this.sex = i11;
    }

    public void setShowQrcode(int i11) {
        this.showQrcode = i11;
    }

    public void setSign_ban(int i11) {
        this.sign_ban = i11;
    }

    public void setSign_rname(int i11) {
        this.sign_rname = i11;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }

    public void setSubScribeCount(long j11) {
        this.subScribeCount = j11;
    }

    public void setTopicCount(long j11) {
        this.topicCount = j11;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setUserPositionAndWorkplace(UserPositionAndWorkplace userPositionAndWorkplace) {
        this.userPositionAndWorkplace = userPositionAndWorkplace;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.uid);
        parcel.writeString(this.dept);
        parcel.writeString(this.email);
        parcel.writeString(this.name);
        parcel.writeString(this.nick);
        parcel.writeString(this.phone);
        parcel.writeString(this.pic);
        parcel.writeString(this.pic120);
        parcel.writeString(this.schoolname);
        parcel.writeInt(this.sex);
        parcel.writeLong(this.topicCount);
        parcel.writeLong(this.replyCount);
        parcel.writeInt(this.hiddenDept);
        parcel.writeInt(this.hiddenEmail);
        parcel.writeInt(this.hiddenName);
        parcel.writeInt(this.hiddenPhone);
        parcel.writeInt(this.hiddenSchoolName);
        parcel.writeLong(this.fid);
        parcel.writeLong(this.openedNoteCount);
        parcel.writeLong(this.subScribeCount);
        parcel.writeLong(this.rights);
        parcel.writeLong(this.myFriendCount);
        parcel.writeLong(this.myReplyCount);
        parcel.writeLong(this.mySpecialsSubCount);
        parcel.writeFloat(this.myStarCount);
        parcel.writeString(this.puid);
        parcel.writeLong(this.mySpecialCount);
        parcel.writeInt(this.isShield);
        parcel.writeString(this.inviteCode);
        parcel.writeLong(this.expireTime);
        parcel.writeInt(this.showQrcode);
        parcel.writeInt(this.sign_ban);
        parcel.writeInt(this.sign_rname);
        parcel.writeString(this.inviteCodeUrl);
        parcel.writeInt(this.status);
        parcel.writeString(this.certification);
        parcel.writeString(this.fullpinyin);
        parcel.writeParcelable(this.userPositionAndWorkplace, i11);
        parcel.writeString(this.label);
        parcel.writeParcelable(this.operationAuth, i11);
        parcel.writeTypedList(this.deptDesc);
        parcel.writeTypedList(this.certificates);
    }
}
