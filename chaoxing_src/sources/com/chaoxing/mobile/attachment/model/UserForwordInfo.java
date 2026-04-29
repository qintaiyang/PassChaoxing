package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UserForwordInfo implements Parcelable {
    public static final Parcelable.Creator<UserForwordInfo> CREATOR = new C8339a();
    private String dept;
    private String email;
    private long expireTime;
    private String fid;
    private int hiddenDept;
    private int hiddenEmail;
    private int hiddenName;
    private int hiddenPhone;
    private int hiddenSchoolName;
    private String inviteCode;
    private int isShield;
    private int myFriendCount;
    private int myReplyCount;
    private int mySpecialCount;
    private int mySpecialsSubCount;
    private float myStarCount;
    private String name;
    private String nick;
    private int openedNoteCount;
    private String phone;
    private String pic;
    private String puid;
    private int replyCount;
    private long rights;
    private String schoolname;
    private int sex;
    private int showQrcode;
    private int subScribeCount;
    private int topicCount;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.UserForwordInfo$a */
    public class C8339a implements Parcelable.Creator<UserForwordInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserForwordInfo createFromParcel(Parcel parcel) {
            return new UserForwordInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserForwordInfo[] newArray(int i11) {
            return new UserForwordInfo[i11];
        }
    }

    public UserForwordInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserForwordInfo(Parcel parcel) {
        this.uid = parcel.readString();
        this.dept = parcel.readString();
        this.email = parcel.readString();
        this.name = parcel.readString();
        this.nick = parcel.readString();
        this.phone = parcel.readString();
        this.pic = parcel.readString();
        this.schoolname = parcel.readString();
        this.sex = parcel.readInt();
        this.topicCount = parcel.readInt();
        this.replyCount = parcel.readInt();
        this.hiddenDept = parcel.readInt();
        this.hiddenEmail = parcel.readInt();
        this.hiddenName = parcel.readInt();
        this.hiddenPhone = parcel.readInt();
        this.hiddenSchoolName = parcel.readInt();
        this.fid = parcel.readString();
        this.openedNoteCount = parcel.readInt();
        this.subScribeCount = parcel.readInt();
        this.rights = parcel.readLong();
        this.myFriendCount = parcel.readInt();
        this.myReplyCount = parcel.readInt();
        this.mySpecialsSubCount = parcel.readInt();
        this.myStarCount = parcel.readFloat();
        this.puid = parcel.readString();
        this.mySpecialCount = parcel.readInt();
        this.isShield = parcel.readInt();
        this.inviteCode = parcel.readString();
        this.expireTime = parcel.readLong();
        this.showQrcode = parcel.readInt();
    }

    public String getDept() {
        return this.dept;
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

    public int getIsShield() {
        return this.isShield;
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

    public String getPhone() {
        return this.phone;
    }

    public String getPic() {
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

    public int getSubScribeCount() {
        return this.subScribeCount;
    }

    public int getTopicCount() {
        return this.topicCount;
    }

    public String getUid() {
        return this.uid;
    }

    public void setDept(String str) {
        this.dept = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setExpireTime(long j11) {
        this.expireTime = j11;
    }

    public void setFid(String str) {
        this.fid = str;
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

    public void setIsShield(int i11) {
        this.isShield = i11;
    }

    public void setMyFriendCount(int i11) {
        this.myFriendCount = i11;
    }

    public void setMyReplyCount(int i11) {
        this.myReplyCount = i11;
    }

    public void setMySpecialCount(int i11) {
        this.mySpecialCount = i11;
    }

    public void setMySpecialsSubCount(int i11) {
        this.mySpecialsSubCount = i11;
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

    public void setOpenedNoteCount(int i11) {
        this.openedNoteCount = i11;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setPic(String str) {
        this.pic = str;
    }

    public void setPuid(String str) {
        this.puid = str;
    }

    public void setReplyCount(int i11) {
        this.replyCount = i11;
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

    public void setSubScribeCount(int i11) {
        this.subScribeCount = i11;
    }

    public void setTopicCount(int i11) {
        this.topicCount = i11;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.uid);
        parcel.writeString(this.dept);
        parcel.writeString(this.email);
        parcel.writeString(this.name);
        parcel.writeString(this.nick);
        parcel.writeString(this.phone);
        parcel.writeString(this.pic);
        parcel.writeString(this.schoolname);
        parcel.writeInt(this.sex);
        parcel.writeInt(this.topicCount);
        parcel.writeInt(this.replyCount);
        parcel.writeInt(this.hiddenDept);
        parcel.writeInt(this.hiddenEmail);
        parcel.writeInt(this.hiddenName);
        parcel.writeInt(this.hiddenPhone);
        parcel.writeInt(this.hiddenSchoolName);
        parcel.writeString(this.fid);
        parcel.writeInt(this.openedNoteCount);
        parcel.writeInt(this.subScribeCount);
        parcel.writeLong(this.rights);
        parcel.writeInt(this.myFriendCount);
        parcel.writeInt(this.myReplyCount);
        parcel.writeInt(this.mySpecialsSubCount);
        parcel.writeFloat(this.myStarCount);
        parcel.writeString(this.puid);
        parcel.writeInt(this.mySpecialCount);
        parcel.writeInt(this.isShield);
        parcel.writeString(this.inviteCode);
        parcel.writeLong(this.expireTime);
        parcel.writeInt(this.showQrcode);
    }
}
