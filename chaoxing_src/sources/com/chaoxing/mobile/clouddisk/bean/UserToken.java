package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UserToken extends CloudBaseResponse implements Parcelable {
    public static final Parcelable.Creator<UserToken> CREATOR = new C10347a();
    private String _token;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.UserToken$a */
    public class C10347a implements Parcelable.Creator<UserToken> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserToken createFromParcel(Parcel source) {
            return new UserToken(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserToken[] newArray(int size) {
            return new UserToken[size];
        }
    }

    public UserToken() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserToken(Parcel in2) {
        this._token = in2.readString();
    }

    public String get_token() {
        return this._token;
    }

    public void set_token(String _token) {
        this._token = _token;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this._token);
    }
}
