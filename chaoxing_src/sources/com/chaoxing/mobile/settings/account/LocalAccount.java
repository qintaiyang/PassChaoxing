package com.chaoxing.mobile.settings.account;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LocalAccount implements Parcelable, Cloneable, Comparable<LocalAccount> {
    public static final Parcelable.Creator<LocalAccount> CREATOR = new C21975a();
    private String account;
    private String avatar;
    private String cookies;
    private String fid;
    private String name;
    private String puid;
    private String schoolName;
    private String switchInfo;
    private long timestamp;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.account.LocalAccount$a */
    public class C21975a implements Parcelable.Creator<LocalAccount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LocalAccount createFromParcel(Parcel in2) {
            return new LocalAccount(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalAccount[] newArray(int size) {
            return new LocalAccount[size];
        }
    }

    public LocalAccount() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LocalAccount(Parcel in2) {
        this.puid = in2.readString();
        this.fid = in2.readString();
        this.account = in2.readString();
        this.cookies = in2.readString();
        this.switchInfo = in2.readString();
        this.schoolName = in2.readString();
        this.name = in2.readString();
        this.avatar = in2.readString();
        this.timestamp = in2.readLong();
    }

    @Override // java.lang.Comparable
    public int compareTo(LocalAccount o11) {
        return Long.compare(this.timestamp, o11.timestamp);
    }

    public String getAccount() {
        return this.account;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getCookies() {
        return this.cookies;
    }

    public String getFid() {
        return this.fid;
    }

    public String getName() {
        return this.name;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public String getSwitchInfo() {
        return this.switchInfo;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public void setCookies(String cookies) {
        this.cookies = cookies;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public void setSwitchInfo(String switchInfo) {
        this.switchInfo = switchInfo;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.puid);
        dest.writeString(this.fid);
        dest.writeString(this.account);
        dest.writeString(this.cookies);
        dest.writeString(this.switchInfo);
        dest.writeString(this.schoolName);
        dest.writeString(this.name);
        dest.writeString(this.avatar);
        dest.writeLong(this.timestamp);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
