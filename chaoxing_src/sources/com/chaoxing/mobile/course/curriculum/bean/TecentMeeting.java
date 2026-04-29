package com.chaoxing.mobile.course.curriculum.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TecentMeeting implements Parcelable {
    public static final Parcelable.Creator<TecentMeeting> CREATOR = new C11556a();
    private String join_url;
    private String meeting_code;
    private String meeting_id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.curriculum.bean.TecentMeeting$a */
    public class C11556a implements Parcelable.Creator<TecentMeeting> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TecentMeeting createFromParcel(Parcel in2) {
            return new TecentMeeting(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TecentMeeting[] newArray(int size) {
            return new TecentMeeting[size];
        }
    }

    public TecentMeeting() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TecentMeeting(Parcel in2) {
        this.join_url = in2.readString();
        this.meeting_id = in2.readString();
        this.meeting_code = in2.readString();
    }

    public String getJoin_url() {
        return this.join_url;
    }

    public String getMeeting_code() {
        return this.meeting_code;
    }

    public String getMeeting_id() {
        return this.meeting_id;
    }

    public void setJoin_url(String join_url) {
        this.join_url = join_url;
    }

    public void setMeeting_code(String meeting_code) {
        this.meeting_code = meeting_code;
    }

    public void setMeeting_id(String meeting_id) {
        this.meeting_id = meeting_id;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.join_url);
        dest.writeString(this.meeting_id);
        dest.writeString(this.meeting_code);
    }
}
