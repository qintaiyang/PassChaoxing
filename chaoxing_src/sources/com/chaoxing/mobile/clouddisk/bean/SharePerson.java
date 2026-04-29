package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SharePerson implements Parcelable {
    public static final Parcelable.Creator<SharePerson> CREATOR = new C10341a();
    private String isCreator;
    private long joinDate;
    private String puid;
    private int role;
    private String shareid;
    private String tag;
    private UserInfo userInfo;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class UserInfo implements Parcelable {
        public static final Parcelable.Creator<UserInfo> CREATOR = new C10340a();
        private String nickname;
        private String photo;
        private String puid;
        private String realname;
        private String schoolid;
        private String schoolname;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.bean.SharePerson$UserInfo$a */
        public class C10340a implements Parcelable.Creator<UserInfo> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public UserInfo createFromParcel(Parcel source) {
                return new UserInfo(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public UserInfo[] newArray(int size) {
                return new UserInfo[size];
            }
        }

        public UserInfo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public UserInfo(Parcel in2) {
            this.puid = in2.readString();
            this.schoolid = in2.readString();
            this.nickname = in2.readString();
            this.photo = in2.readString();
            this.schoolname = in2.readString();
            this.realname = in2.readString();
        }

        public String getNickname() {
            return this.nickname;
        }

        public String getPhoto() {
            return this.photo;
        }

        public String getPuid() {
            return this.puid;
        }

        public String getRealname() {
            return this.realname;
        }

        public String getSchoolid() {
            return this.schoolid;
        }

        public String getSchoolname() {
            return this.schoolname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public void setPhoto(String photo) {
            this.photo = photo;
        }

        public void setPuid(String puid) {
            this.puid = puid;
        }

        public void setRealname(String realname) {
            this.realname = realname;
        }

        public void setSchoolid(String schoolid) {
            this.schoolid = schoolid;
        }

        public void setSchoolname(String schoolname) {
            this.schoolname = schoolname;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.puid);
            dest.writeString(this.schoolid);
            dest.writeString(this.nickname);
            dest.writeString(this.photo);
            dest.writeString(this.schoolname);
            dest.writeString(this.realname);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.SharePerson$a */
    public class C10341a implements Parcelable.Creator<SharePerson> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SharePerson createFromParcel(Parcel source) {
            return new SharePerson(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SharePerson[] newArray(int size) {
            return new SharePerson[size];
        }
    }

    public SharePerson() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SharePerson(Parcel in2) {
        this.userInfo = (UserInfo) in2.readParcelable(UserInfo.class.getClassLoader());
        this.joinDate = in2.readLong();
        this.puid = in2.readString();
        this.shareid = in2.readString();
        this.tag = in2.readString();
        this.isCreator = in2.readString();
        this.role = in2.readInt();
    }

    public String getIsCreator() {
        return this.isCreator;
    }

    public long getJoinDate() {
        return this.joinDate;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getRole() {
        return this.role;
    }

    public String getShareid() {
        return this.shareid;
    }

    public String getTag() {
        return this.tag;
    }

    public UserInfo getUserInfo() {
        return this.userInfo;
    }

    public void setIsCreator(String isCreator) {
        this.isCreator = isCreator;
    }

    public void setJoinDate(long joinDate) {
        this.joinDate = joinDate;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public void setShareid(String shareid) {
        this.shareid = shareid;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.userInfo, flags);
        dest.writeLong(this.joinDate);
        dest.writeString(this.puid);
        dest.writeString(this.shareid);
        dest.writeString(this.tag);
        dest.writeString(this.isCreator);
        dest.writeInt(this.role);
    }
}
