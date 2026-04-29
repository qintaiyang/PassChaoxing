package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImAccount implements Parcelable {
    public static final Parcelable.Creator<ImAccount> CREATOR = new C24128a();
    private String username;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ImAccount$a */
    public class C24128a implements Parcelable.Creator<ImAccount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImAccount createFromParcel(Parcel source) {
            return new ImAccount(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImAccount[] newArray(int size) {
            return new ImAccount[size];
        }
    }

    public ImAccount() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImAccount(Parcel in2) {
        this.username = in2.readString();
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String pUsername) {
        this.username = pUsername;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.username);
    }
}
