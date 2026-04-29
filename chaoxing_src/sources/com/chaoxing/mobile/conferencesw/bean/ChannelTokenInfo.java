package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ChannelTokenInfo implements Parcelable {
    public static final Parcelable.Creator<ChannelTokenInfo> CREATOR = new C11247a();
    private int sdkType;
    private ChannelToken tokens;
    public int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ChannelToken implements Parcelable {
        public static final Parcelable.Creator<ChannelToken> CREATOR = new C11246a();
        private String rongke_token;
        private String rongke_wait_token;
        private String rtc_appid;
        private String rtc_screen_token;
        private String rtc_video_token;
        private String rtm_video_token;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.bean.ChannelTokenInfo$ChannelToken$a */
        public class C11246a implements Parcelable.Creator<ChannelToken> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ChannelToken createFromParcel(Parcel in2) {
                return new ChannelToken(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ChannelToken[] newArray(int size) {
                return new ChannelToken[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getRongkeToken() {
            return this.rongke_token;
        }

        public String getRongkeWaitToken() {
            return this.rongke_wait_token;
        }

        public String getRtcAppid() {
            return this.rtc_appid;
        }

        public String getRtcScreenToken() {
            return this.rtc_screen_token;
        }

        public String getRtcVideoToken() {
            return this.rtc_video_token;
        }

        public String getRtmVideoToken() {
            return this.rtm_video_token;
        }

        public void setRongkeToken(String rongke_token) {
            this.rongke_token = rongke_token;
        }

        public void setRongkeWaitToken(String rongke_wait_token) {
            this.rongke_wait_token = rongke_wait_token;
        }

        public void setRtcAppid(String rtc_appid) {
            this.rtc_appid = rtc_appid;
        }

        public void setRtcScreenToken(String rtc_screen_token) {
            this.rtc_screen_token = rtc_screen_token;
        }

        public void setRtcVideoToken(String rtc_video_token) {
            this.rtc_video_token = rtc_video_token;
        }

        public void setRtmVideoToken(String rtm_video_token) {
            this.rtm_video_token = rtm_video_token;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.rtc_video_token);
            dest.writeString(this.rongke_token);
            dest.writeString(this.rtc_screen_token);
            dest.writeString(this.rtc_appid);
            dest.writeString(this.rtm_video_token);
            dest.writeString(this.rongke_wait_token);
        }

        public ChannelToken(Parcel in2) {
            this.rtc_video_token = in2.readString();
            this.rongke_token = in2.readString();
            this.rtc_screen_token = in2.readString();
            this.rtc_appid = in2.readString();
            this.rtm_video_token = in2.readString();
            this.rongke_wait_token = in2.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.ChannelTokenInfo$a */
    public class C11247a implements Parcelable.Creator<ChannelTokenInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChannelTokenInfo createFromParcel(Parcel in2) {
            return new ChannelTokenInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChannelTokenInfo[] newArray(int size) {
            return new ChannelTokenInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getSdkType() {
        return this.sdkType;
    }

    public ChannelToken getTokens() {
        return this.tokens;
    }

    public void setSdkType(int sdkType) {
        this.sdkType = sdkType;
    }

    public void setTokens(ChannelToken tokens) {
        this.tokens = tokens;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(this.sdkType);
        dest.writeParcelable(this.tokens, flags);
    }

    public ChannelTokenInfo(Parcel in2) {
        this.sdkType = in2.readInt();
        this.tokens = (ChannelToken) in2.readParcelable(ChannelToken.class.getClassLoader());
    }
}
