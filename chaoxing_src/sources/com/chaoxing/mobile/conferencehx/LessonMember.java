package com.chaoxing.mobile.conferencehx;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.conferencesw.bean.MeetRole;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LessonMember implements Parcelable {
    public static final Parcelable.Creator<LessonMember> CREATOR = new C10900a();
    private int audioOff;
    private String name;
    private String pic;
    private String puid;
    private MeetRole role;
    private String uid;
    private String username;
    private int videoOff;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencehx.LessonMember$a */
    public class C10900a implements Parcelable.Creator<LessonMember> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LessonMember createFromParcel(Parcel in2) {
            return new LessonMember(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LessonMember[] newArray(int size) {
            return new LessonMember[size];
        }
    }

    public LessonMember() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LessonMember(Parcel in2) {
        this.username = in2.readString();
        this.uid = in2.readString();
        this.puid = in2.readString();
        this.name = in2.readString();
        this.pic = in2.readString();
        this.role = (MeetRole) in2.readParcelable(MeetRole.class.getClassLoader());
        this.videoOff = in2.readInt();
        this.audioOff = in2.readInt();
    }

    public int getAudioOff() {
        return this.audioOff;
    }

    public String getName() {
        if (TextUtils.isEmpty(this.name)) {
            this.name = this.username;
        }
        return this.name;
    }

    public String getPic() {
        return this.pic;
    }

    public String getPuid() {
        return this.puid;
    }

    public MeetRole getRole() {
        return this.role;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUsername() {
        return this.username;
    }

    public int getVideoOff() {
        return this.videoOff;
    }

    public void setAudioOff(int audioOff) {
        this.audioOff = audioOff;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRole(MeetRole role) {
        this.role = role;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setVideoOff(int videoOff) {
        this.videoOff = videoOff;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.username);
        dest.writeString(this.uid);
        dest.writeString(this.puid);
        dest.writeString(this.name);
        dest.writeString(this.pic);
        dest.writeParcelable(this.role, flags);
        dest.writeInt(this.videoOff);
        dest.writeInt(this.audioOff);
    }
}
