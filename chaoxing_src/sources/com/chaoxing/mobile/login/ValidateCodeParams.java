package com.chaoxing.mobile.login;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ValidateCodeParams implements Parcelable {
    public static final Parcelable.Creator<ValidateCodeParams> CREATOR = new C16752a();
    private int puid;
    private int uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ValidateCodeParams$a */
    public class C16752a implements Parcelable.Creator<ValidateCodeParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ValidateCodeParams createFromParcel(Parcel in2) {
            return new ValidateCodeParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ValidateCodeParams[] newArray(int size) {
            return new ValidateCodeParams[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getPuid() {
        return this.puid;
    }

    public int getUid() {
        return this.uid;
    }

    public void setPuid(int puid) {
        this.puid = puid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.uid);
        dest.writeInt(this.puid);
    }

    public ValidateCodeParams(Parcel in2) {
        this.uid = in2.readInt();
        this.puid = in2.readInt();
    }
}
