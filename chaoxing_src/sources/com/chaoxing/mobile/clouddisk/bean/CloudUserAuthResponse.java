package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudUserAuthResponse extends CloudBaseResponse {
    public static final Parcelable.Creator<CloudUserAuthResponse> CREATOR = new C10324a();
    private Data data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Data implements Parcelable {
        public static final Parcelable.Creator<Data> CREATOR = new C10323a();
        private boolean isSuperAdmin;
        private int role;
        private UserAuth userAuth;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class UserAuth implements Parcelable {
            public static final Parcelable.Creator<UserAuth> CREATOR = new C10322a();
            private int create;
            private int delete;
            private int download;
            private int forward;
            private int move;
            private int open;
            private int rename;
            private int save;
            private int upload;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudUserAuthResponse$Data$UserAuth$a */
            public class C10322a implements Parcelable.Creator<UserAuth> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public UserAuth createFromParcel(Parcel in2) {
                    return new UserAuth(in2);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public UserAuth[] newArray(int size) {
                    return new UserAuth[size];
                }
            }

            public UserAuth() {
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public UserAuth(Parcel in2) {
                this.download = in2.readInt();
                this.move = in2.readInt();
                this.upload = in2.readInt();
                this.rename = in2.readInt();
                this.forward = in2.readInt();
                this.save = in2.readInt();
                this.create = in2.readInt();
                this.delete = in2.readInt();
                this.open = in2.readInt();
            }

            public int getCreate() {
                return this.create;
            }

            public int getDelete() {
                return this.delete;
            }

            public int getDownload() {
                return this.download;
            }

            public int getForward() {
                return this.forward;
            }

            public int getMove() {
                return this.move;
            }

            public int getOpen() {
                return this.open;
            }

            public int getRename() {
                return this.rename;
            }

            public int getSave() {
                return this.save;
            }

            public int getUpload() {
                return this.upload;
            }

            public void setCreate(int create) {
                this.create = create;
            }

            public void setDelete(int delete) {
                this.delete = delete;
            }

            public void setDownload(int download) {
                this.download = download;
            }

            public void setForward(int forward) {
                this.forward = forward;
            }

            public void setMove(int move) {
                this.move = move;
            }

            public void setOpen(int open) {
                this.open = open;
            }

            public void setRename(int rename) {
                this.rename = rename;
            }

            public void setSave(int save) {
                this.save = save;
            }

            public void setUpload(int upload) {
                this.upload = upload;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(this.download);
                dest.writeInt(this.move);
                dest.writeInt(this.upload);
                dest.writeInt(this.rename);
                dest.writeInt(this.forward);
                dest.writeInt(this.save);
                dest.writeInt(this.create);
                dest.writeInt(this.delete);
                dest.writeInt(this.open);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudUserAuthResponse$Data$a */
        public class C10323a implements Parcelable.Creator<Data> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Data createFromParcel(Parcel in2) {
                return new Data(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Data[] newArray(int size) {
                return new Data[size];
            }
        }

        public Data() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Data(Parcel in2) {
            this.isSuperAdmin = in2.readByte() != 0;
            this.role = in2.readInt();
            this.userAuth = (UserAuth) in2.readParcelable(UserAuth.class.getClassLoader());
        }

        public int getRole() {
            return this.role;
        }

        public UserAuth getUserAuth() {
            return this.userAuth;
        }

        public boolean isIsSuperAdmin() {
            return this.isSuperAdmin;
        }

        public void setIsSuperAdmin(boolean isSuperAdmin) {
            this.isSuperAdmin = isSuperAdmin;
        }

        public void setRole(int role) {
            this.role = role;
        }

        public void setUserAuth(UserAuth userAuth) {
            this.userAuth = userAuth;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeByte(this.isSuperAdmin ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.role);
            parcel.writeParcelable(this.userAuth, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudUserAuthResponse$a */
    public class C10324a implements Parcelable.Creator<CloudUserAuthResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudUserAuthResponse createFromParcel(Parcel source) {
            return new CloudUserAuthResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudUserAuthResponse[] newArray(int size) {
            return new CloudUserAuthResponse[size];
        }
    }

    public CloudUserAuthResponse() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudUserAuthResponse(Parcel in2) {
        super(in2);
        this.data = (Data) in2.readParcelable(Data.class.getClassLoader());
    }

    public Data getData() {
        return this.data;
    }

    public void setData(Data data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeParcelable(this.data, flags);
    }
}
