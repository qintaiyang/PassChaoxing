package com.fanzhou.bookstore.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OpdsLoginInfo implements Parcelable {
    public static final Parcelable.Creator<OpdsLoginInfo> CREATOR = new C25730a();
    private String mainUrl;
    private String password;
    private String username;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.document.OpdsLoginInfo$a */
    public class C25730a implements Parcelable.Creator<OpdsLoginInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OpdsLoginInfo createFromParcel(Parcel source) {
            return new OpdsLoginInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OpdsLoginInfo[] newArray(int size) {
            return new OpdsLoginInfo[size];
        }
    }

    public OpdsLoginInfo(Parcel source) {
        this.uuid = source.readString();
        this.username = source.readString();
        this.password = source.readString();
        this.mainUrl = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMainUrl() {
        return this.mainUrl;
    }

    public String getPassword() {
        return this.password;
    }

    public String getUsername() {
        return this.username;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setMainUrl(String mainUrl) {
        this.mainUrl = mainUrl;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uuid);
        dest.writeString(this.username);
        dest.writeString(this.password);
        dest.writeString(this.mainUrl);
    }

    public OpdsLoginInfo() {
    }

    public OpdsLoginInfo(String username, String password, String mainUrl, String uuid) {
        setUsername(username);
        setPassword(password);
        this.mainUrl = mainUrl;
        this.uuid = uuid;
    }
}
