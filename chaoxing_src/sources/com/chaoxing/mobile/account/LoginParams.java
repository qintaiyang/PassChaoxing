package com.chaoxing.mobile.account;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LoginParams implements Parcelable {
    public static final Parcelable.Creator<LoginParams> CREATOR = new C8211a();
    public static final int FROM_MULTI_DEVICE_LOGIN = 2;
    public static final int FROM_SWITCH_ACCOUNT = 1;
    public int from;
    public Params2 params2;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params2 implements Parcelable {
        public static final Parcelable.Creator<Params2> CREATOR = new C8210a();
        public String message;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.account.LoginParams$Params2$a */
        public class C8210a implements Parcelable.Creator<Params2> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params2 createFromParcel(Parcel in2) {
                return new Params2(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params2[] newArray(int size) {
                return new Params2[size];
            }
        }

        private Params2() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params2(Parcel in2) {
            this.message = in2.readString();
        }

        public static Params2 create(String message) {
            Params2 params2 = new Params2();
            params2.message = message;
            return params2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.message);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.account.LoginParams$a */
    public class C8211a implements Parcelable.Creator<LoginParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LoginParams createFromParcel(Parcel in2) {
            return new LoginParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LoginParams[] newArray(int size) {
            return new LoginParams[size];
        }
    }

    private LoginParams() {
    }

    public static LoginParams create(int from) {
        LoginParams loginParams = new LoginParams();
        loginParams.from = from;
        return loginParams;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LoginParams(Parcel in2) {
        this.from = in2.readInt();
        this.params2 = (Params2) in2.readParcelable(Params2.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.from);
        dest.writeParcelable(this.params2, flags);
    }

    public static LoginParams create(Params2 params2) {
        LoginParams loginParams = new LoginParams();
        loginParams.from = 2;
        loginParams.params2 = params2;
        return loginParams;
    }
}
