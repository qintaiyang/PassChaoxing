package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudCopyRightResponse extends CloudBaseResponse {
    public static final Parcelable.Creator<CloudCopyRightResponse> CREATOR = new C10308a();
    private CopyRight data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CopyRight implements Parcelable {
        public static final Parcelable.Creator<CopyRight> CREATOR = new C10307a();
        private String intro;
        private String objectid;
        private String puid;
        private UserInfo userInfo;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class UserInfo implements Parcelable {
            public static final Parcelable.Creator<UserInfo> CREATOR = new C10306a();
            private String nickname;
            private String photo;
            private String puid;
            private String realname;
            private int schoolid;
            private String schoolname;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudCopyRightResponse$CopyRight$UserInfo$a */
            public class C10306a implements Parcelable.Creator<UserInfo> {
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
                this.schoolid = in2.readInt();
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

            public int getSchoolid() {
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

            public void setSchoolid(int schoolid) {
                this.schoolid = schoolid;
            }

            public void setSchoolname(String schoolname) {
                this.schoolname = schoolname;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.puid);
                dest.writeInt(this.schoolid);
                dest.writeString(this.nickname);
                dest.writeString(this.photo);
                dest.writeString(this.schoolname);
                dest.writeString(this.realname);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudCopyRightResponse$CopyRight$a */
        public class C10307a implements Parcelable.Creator<CopyRight> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public CopyRight createFromParcel(Parcel source) {
                return new CopyRight(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public CopyRight[] newArray(int size) {
                return new CopyRight[size];
            }
        }

        public CopyRight() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public CopyRight(Parcel in2) {
            this.userInfo = (UserInfo) in2.readParcelable(UserInfo.class.getClassLoader());
            this.puid = in2.readString();
            this.intro = in2.readString();
            this.objectid = in2.readString();
        }

        public String getIntro() {
            return this.intro;
        }

        public String getObjectid() {
            return this.objectid;
        }

        public String getPuid() {
            return this.puid;
        }

        public UserInfo getUserInfo() {
            return this.userInfo;
        }

        public void setIntro(String intro) {
            this.intro = intro;
        }

        public void setObjectid(String objectid) {
            this.objectid = objectid;
        }

        public void setPuid(String puid) {
            this.puid = puid;
        }

        public void setUserInfo(UserInfo userInfo) {
            this.userInfo = userInfo;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.userInfo, flags);
            dest.writeString(this.puid);
            dest.writeString(this.intro);
            dest.writeString(this.objectid);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudCopyRightResponse$a */
    public class C10308a implements Parcelable.Creator<CloudCopyRightResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudCopyRightResponse createFromParcel(Parcel source) {
            return new CloudCopyRightResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudCopyRightResponse[] newArray(int size) {
            return new CloudCopyRightResponse[size];
        }
    }

    public CloudCopyRightResponse() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudCopyRightResponse(Parcel in2) {
        super(in2);
        this.data = (CopyRight) in2.readParcelable(CopyRight.class.getClassLoader());
    }

    public CopyRight getData() {
        return this.data;
    }

    public void setData(CopyRight data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeParcelable(this.data, flags);
    }
}
