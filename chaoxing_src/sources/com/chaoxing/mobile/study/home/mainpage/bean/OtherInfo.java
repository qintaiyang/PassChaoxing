package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OtherInfo implements Parcelable {
    public static final Parcelable.Creator<OtherInfo> CREATOR = new C22241a();
    private String avatar;
    private String avatarUrl;
    private String duration;
    private String isFocus;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.OtherInfo$a */
    public class C22241a implements Parcelable.Creator<OtherInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OtherInfo createFromParcel(Parcel in2) {
            return new OtherInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OtherInfo[] newArray(int size) {
            return new OtherInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getDuration() {
        return this.duration;
    }

    public String getIsFocus() {
        return this.isFocus;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setIsFocus(String isFocus) {
        this.isFocus = isFocus;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.isFocus);
        dest.writeString(this.avatar);
        dest.writeString(this.duration);
        dest.writeString(this.avatarUrl);
    }

    public OtherInfo(Parcel in2) {
        this.isFocus = in2.readString();
        this.avatar = in2.readString();
        this.duration = in2.readString();
        this.avatarUrl = in2.readString();
    }
}
