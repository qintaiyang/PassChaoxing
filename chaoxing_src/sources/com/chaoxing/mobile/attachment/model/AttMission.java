package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttMission implements Parcelable {
    public static final Parcelable.Creator<AttMission> CREATOR = new C8316a();
    private String aid;
    private String alogo;
    private int atype;
    private String content;
    private long createTime;
    private int creatorId;
    private int noticeId;
    private String shareUrl;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttMission$a */
    public class C8316a implements Parcelable.Creator<AttMission> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttMission createFromParcel(Parcel parcel) {
            return new AttMission(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttMission[] newArray(int i11) {
            return new AttMission[i11];
        }
    }

    public AttMission() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttMission(Parcel parcel) {
        this.alogo = parcel.readString();
        this.createTime = parcel.readLong();
        this.atype = parcel.readInt();
        this.creatorId = parcel.readInt();
        this.shareUrl = parcel.readString();
        this.title = parcel.readString();
        this.aid = parcel.readString();
        this.noticeId = parcel.readInt();
        this.content = parcel.readString();
    }

    public String getAid() {
        return this.aid;
    }

    public String getAlogo() {
        return this.alogo;
    }

    public int getAtype() {
        return this.atype;
    }

    public String getContent() {
        return this.content;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getCreatorId() {
        return this.creatorId;
    }

    public int getNoticeId() {
        return this.noticeId;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAid(String str) {
        this.aid = str;
    }

    public void setAlogo(String str) {
        this.alogo = str;
    }

    public void setAtype(int i11) {
        this.atype = i11;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreateTime(long j11) {
        this.createTime = j11;
    }

    public void setCreatorId(int i11) {
        this.creatorId = i11;
    }

    public void setNoticeId(int i11) {
        this.noticeId = i11;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.alogo);
        parcel.writeLong(this.createTime);
        parcel.writeInt(this.atype);
        parcel.writeInt(this.creatorId);
        parcel.writeString(this.shareUrl);
        parcel.writeString(this.title);
        parcel.writeString(this.aid);
        parcel.writeInt(this.noticeId);
        parcel.writeString(this.content);
    }
}
