package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MeetingNote implements Parcelable {
    public static final Parcelable.Creator<MeetingNote> CREATOR = new C8336a();
    private String createtime;
    private String noteid;
    private int notetype;
    private String shareurl;
    private String title;
    private String userid;
    private String username;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.MeetingNote$a */
    public class C8336a implements Parcelable.Creator<MeetingNote> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MeetingNote createFromParcel(Parcel parcel) {
            return new MeetingNote(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeetingNote[] newArray(int i11) {
            return new MeetingNote[i11];
        }
    }

    public MeetingNote() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MeetingNote(Parcel parcel) {
        this.createtime = parcel.readString();
        this.noteid = parcel.readString();
        this.notetype = parcel.readInt();
        this.title = parcel.readString();
        this.userid = parcel.readString();
        this.username = parcel.readString();
        this.shareurl = parcel.readString();
    }

    public String getCreatetime() {
        return this.createtime;
    }

    public String getNoteid() {
        return this.noteid;
    }

    public int getNotetype() {
        return this.notetype;
    }

    public String getShareurl() {
        return this.shareurl;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUserid() {
        return this.userid;
    }

    public String getUsername() {
        return this.username;
    }

    public void setCreatetime(String str) {
        this.createtime = str;
    }

    public void setNoteid(String str) {
        this.noteid = str;
    }

    public void setNotetype(int i11) {
        this.notetype = i11;
    }

    public void setShareurl(String str) {
        this.shareurl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUserid(String str) {
        this.userid = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.createtime);
        parcel.writeString(this.noteid);
        parcel.writeInt(this.notetype);
        parcel.writeString(this.title);
        parcel.writeString(this.userid);
        parcel.writeString(this.username);
        parcel.writeString(this.shareurl);
    }
}
