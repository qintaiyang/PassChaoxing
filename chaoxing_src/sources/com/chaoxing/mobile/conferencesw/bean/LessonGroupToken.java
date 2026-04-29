package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LessonGroupToken implements Parcelable {
    public static final Parcelable.Creator<LessonGroupToken> CREATOR = new C11254a();
    private String rongke_token;
    private String rtc_appid;
    private String rtc_screen_token;
    private String rtc_video_token;
    private String rtm_video_token;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.LessonGroupToken$a */
    public class C11254a implements Parcelable.Creator<LessonGroupToken> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LessonGroupToken createFromParcel(Parcel in2) {
            return new LessonGroupToken(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LessonGroupToken[] newArray(int size) {
            return new LessonGroupToken[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getRongke_token() {
        return this.rongke_token;
    }

    public String getRtc_appid() {
        return this.rtc_appid;
    }

    public String getRtc_screen_token() {
        return this.rtc_screen_token;
    }

    public String getRtc_video_token() {
        return this.rtc_video_token;
    }

    public String getRtm_video_token() {
        return this.rtm_video_token;
    }

    public void setRongke_token(String rongke_token) {
        this.rongke_token = rongke_token;
    }

    public void setRtc_appid(String rtc_appid) {
        this.rtc_appid = rtc_appid;
    }

    public void setRtc_screen_token(String rtc_screen_token) {
        this.rtc_screen_token = rtc_screen_token;
    }

    public void setRtc_video_token(String rtc_video_token) {
        this.rtc_video_token = rtc_video_token;
    }

    public void setRtm_video_token(String rtm_video_token) {
        this.rtm_video_token = rtm_video_token;
    }

    public String toString() {
        return "LessonGroupToken{rtc_video_token='" + this.rtc_video_token + "', rtc_screen_token='" + this.rtc_screen_token + "', rtc_appid='" + this.rtc_appid + "', rtm_video_token='" + this.rtm_video_token + "', rongke_token='" + this.rongke_token + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.rtc_video_token);
        dest.writeString(this.rtc_screen_token);
        dest.writeString(this.rtc_appid);
        dest.writeString(this.rtm_video_token);
        dest.writeString(this.rongke_token);
    }

    public LessonGroupToken(Parcel in2) {
        this.rtc_video_token = in2.readString();
        this.rtc_screen_token = in2.readString();
        this.rtc_appid = in2.readString();
        this.rtm_video_token = in2.readString();
        this.rongke_token = in2.readString();
    }
}
