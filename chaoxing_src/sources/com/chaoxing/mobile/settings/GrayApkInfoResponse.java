package com.chaoxing.mobile.settings;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GrayApkInfoResponse implements Parcelable {
    public static final Parcelable.Creator<GrayApkInfoResponse> CREATOR = new C21920a();
    private Data data;
    private String errorMsg;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Data implements Parcelable {
        public static final Parcelable.Creator<Data> CREATOR = new C21919a();
        private ApkInfoPart apkInfo_part;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class ApkInfoPart implements Parcelable {
            public static final Parcelable.Creator<ApkInfoPart> CREATOR = new C21918a();
            private int havePart;
            private int partLimitNum;
            private int partNum;
            private String partdownloadurl;
            private String partmessage;
            private String partversion;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.settings.GrayApkInfoResponse$Data$ApkInfoPart$a */
            public class C21918a implements Parcelable.Creator<ApkInfoPart> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public ApkInfoPart createFromParcel(Parcel in2) {
                    return new ApkInfoPart(in2);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public ApkInfoPart[] newArray(int size) {
                    return new ApkInfoPart[size];
                }
            }

            public ApkInfoPart() {
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public ApkInfoPart(Parcel in2) {
                this.partLimitNum = in2.readInt();
                this.partmessage = in2.readString();
                this.partdownloadurl = in2.readString();
                this.havePart = in2.readInt();
                this.partversion = in2.readString();
                this.partNum = in2.readInt();
            }

            public int getHavePart() {
                return this.havePart;
            }

            public int getPartLimitNum() {
                return this.partLimitNum;
            }

            public int getPartNum() {
                return this.partNum;
            }

            public String getPartdownloadurl() {
                return this.partdownloadurl;
            }

            public String getPartmessage() {
                return this.partmessage;
            }

            public String getPartversion() {
                return this.partversion;
            }

            public void setHavePart(int havePart) {
                this.havePart = havePart;
            }

            public void setPartLimitNum(int partLimitNum) {
                this.partLimitNum = partLimitNum;
            }

            public void setPartNum(int partNum) {
                this.partNum = partNum;
            }

            public void setPartdownloadurl(String partdownloadurl) {
                this.partdownloadurl = partdownloadurl;
            }

            public void setPartmessage(String partmessage) {
                this.partmessage = partmessage;
            }

            public void setPartversion(String partversion) {
                this.partversion = partversion;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(this.partLimitNum);
                dest.writeString(this.partmessage);
                dest.writeString(this.partdownloadurl);
                dest.writeInt(this.havePart);
                dest.writeString(this.partversion);
                dest.writeInt(this.partNum);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.settings.GrayApkInfoResponse$Data$a */
        public class C21919a implements Parcelable.Creator<Data> {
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
            this.apkInfo_part = (ApkInfoPart) in2.readParcelable(ApkInfoPart.class.getClassLoader());
        }

        public ApkInfoPart getApkInfo_part() {
            return this.apkInfo_part;
        }

        public void setApkInfo_part(ApkInfoPart apkInfo_part) {
            this.apkInfo_part = apkInfo_part;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.apkInfo_part, flags);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.GrayApkInfoResponse$a */
    public class C21920a implements Parcelable.Creator<GrayApkInfoResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GrayApkInfoResponse createFromParcel(Parcel in2) {
            return new GrayApkInfoResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GrayApkInfoResponse[] newArray(int size) {
            return new GrayApkInfoResponse[size];
        }
    }

    public GrayApkInfoResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GrayApkInfoResponse(Parcel in2) {
        this.msg = in2.readString();
        this.errorMsg = in2.readString();
        this.result = in2.readInt();
        this.data = (Data) in2.readParcelable(Data.class.getClassLoader());
    }

    public Data getData() {
        return this.data;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.msg);
        dest.writeString(this.errorMsg);
        dest.writeInt(this.result);
        dest.writeParcelable(this.data, flags);
    }
}
