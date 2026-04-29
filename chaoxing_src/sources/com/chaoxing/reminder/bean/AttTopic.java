package com.chaoxing.reminder.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttTopic implements Parcelable {
    public static final Parcelable.Creator<AttTopic> CREATOR = new C23966a();
    private AttGroup att_group;
    private String content;
    private long createTime;
    private String creatorAvatar;
    private String creatorId;
    private String creatorName;
    private String creatorOrganization;

    /* renamed from: id */
    private int f90290id;
    private List<String> images;
    private String shareUrl;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.bean.AttTopic$a */
    public class C23966a implements Parcelable.Creator<AttTopic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttTopic createFromParcel(Parcel parcel) {
            return new AttTopic(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttTopic[] newArray(int i11) {
            return new AttTopic[i11];
        }
    }

    public AttTopic() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttTopic(Parcel parcel) {
        this.att_group = (AttGroup) parcel.readParcelable(AttGroup.class.getClassLoader());
        this.creatorId = parcel.readString();
        this.creatorName = parcel.readString();
        this.creatorAvatar = parcel.readString();
        this.creatorOrganization = parcel.readString();
        this.createTime = parcel.readLong();
        this.f90290id = parcel.readInt();
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.images = parcel.createStringArrayList();
        this.shareUrl = parcel.readString();
    }

    public AttGroup getAtt_group() {
        return this.att_group;
    }

    public String getContent() {
        return this.content;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreatorAvatar() {
        return this.creatorAvatar;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public String getCreatorOrganization() {
        return this.creatorOrganization;
    }

    public int getId() {
        return this.f90290id;
    }

    public List<String> getImages() {
        return this.images;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAtt_group(AttGroup attGroup) {
        this.att_group = attGroup;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreateTime(long j11) {
        this.createTime = j11;
    }

    public void setCreatorAvatar(String str) {
        this.creatorAvatar = str;
    }

    public void setCreatorId(String str) {
        this.creatorId = str;
    }

    public void setCreatorName(String str) {
        this.creatorName = str;
    }

    public void setCreatorOrganization(String str) {
        this.creatorOrganization = str;
    }

    public void setId(int i11) {
        this.f90290id = i11;
    }

    public void setImages(List<String> list) {
        this.images = list;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.att_group, i11);
        parcel.writeString(this.creatorId);
        parcel.writeString(this.creatorName);
        parcel.writeString(this.creatorAvatar);
        parcel.writeString(this.creatorOrganization);
        parcel.writeLong(this.createTime);
        parcel.writeInt(this.f90290id);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeStringList(this.images);
        parcel.writeString(this.shareUrl);
    }
}
