package com.chaoxing.study.account;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
class PassportParams implements Parcelable {
    public static final Parcelable.Creator<PassportParams> CREATOR = new C24050a();
    public static final int LOGIN_BY_LOGIN = 0;
    public static final int LOGIN_BY_SWITCH_ACCOUNT = 1;
    public static final int LOGIN_BY_SWITCH_ACCOUNT2 = 2;
    String account;
    String countryCode;
    String fid;
    int loginBy;
    int loginType;
    Params2 params2;
    Params3 params3;
    String password;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params2 implements Parcelable {
        public static final Parcelable.Creator<Params2> CREATOR = new C24048a();
        String cookies;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.account.PassportParams$Params2$a */
        public class C24048a implements Parcelable.Creator<Params2> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params2 createFromParcel(Parcel parcel) {
                return new Params2(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params2[] newArray(int i11) {
                return new Params2[i11];
            }
        }

        public Params2() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params2(Parcel parcel) {
            this.cookies = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.cookies);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params3 implements Parcelable {
        public static final Parcelable.Creator<Params3> CREATOR = new C24049a();
        String switchInfo;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.account.PassportParams$Params3$a */
        public class C24049a implements Parcelable.Creator<Params3> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params3 createFromParcel(Parcel parcel) {
                return new Params3(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params3[] newArray(int i11) {
                return new Params3[i11];
            }
        }

        public Params3() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params3(Parcel parcel) {
            this.switchInfo = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.switchInfo);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.PassportParams$a */
    public class C24050a implements Parcelable.Creator<PassportParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PassportParams createFromParcel(Parcel parcel) {
            return new PassportParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PassportParams[] newArray(int i11) {
            return new PassportParams[i11];
        }
    }

    public PassportParams() {
        this.loginBy = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.fid);
        parcel.writeInt(this.loginBy);
        parcel.writeString(this.account);
        parcel.writeString(this.countryCode);
        parcel.writeString(this.password);
        parcel.writeInt(this.loginType);
        parcel.writeParcelable(this.params2, i11);
    }

    public PassportParams(Parcel parcel) {
        this.loginBy = 0;
        this.fid = parcel.readString();
        this.loginBy = parcel.readInt();
        this.account = parcel.readString();
        this.countryCode = parcel.readString();
        this.password = parcel.readString();
        this.loginType = parcel.readInt();
        this.params2 = (Params2) parcel.readParcelable(Params2.class.getClassLoader());
    }
}
