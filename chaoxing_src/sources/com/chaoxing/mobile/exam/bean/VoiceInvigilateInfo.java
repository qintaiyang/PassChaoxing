package com.chaoxing.mobile.exam.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class VoiceInvigilateInfo implements Parcelable {
    public static final Parcelable.Creator<VoiceInvigilateInfo> CREATOR = new C12160a();
    private String appid;
    private String channelId;
    private String token;
    private UserInfo userInfo;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.bean.VoiceInvigilateInfo$a */
    public class C12160a implements Parcelable.Creator<VoiceInvigilateInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VoiceInvigilateInfo createFromParcel(Parcel in2) {
            return new VoiceInvigilateInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VoiceInvigilateInfo[] newArray(int size) {
            return new VoiceInvigilateInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAppid() {
        return this.appid;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getToken() {
        return this.token;
    }

    public UserInfo getUserInfo() {
        return this.userInfo;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.appid);
        dest.writeString(this.token);
        dest.writeString(this.channelId);
        dest.writeParcelable(this.userInfo, flags);
    }

    public VoiceInvigilateInfo(Parcel in2) {
        this.appid = in2.readString();
        this.token = in2.readString();
        this.channelId = in2.readString();
        this.userInfo = (UserInfo) in2.readParcelable(UserInfo.class.getClassLoader());
    }
}
