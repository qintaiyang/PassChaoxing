package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.bean.AttGroup;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttTopic implements Parcelable {
    public static final Parcelable.Creator<AttTopic> CREATOR = new C8329a();
    private AttGroup att_group;
    private String content;
    private long createTime;
    private String creatorAvatar;
    private String creatorId;
    private String creatorName;
    private String creatorOrganization;
    private String creatorPId;
    private String extraInfo;

    /* renamed from: id */
    private long f27093id;
    private List<String> images;
    private String pcUrl;
    private int replySign;
    private String shareUrl;
    private String title;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttTopic$a */
    public class C8329a implements Parcelable.Creator<AttTopic> {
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
        this.f27093id = parcel.readLong();
        this.uuid = parcel.readString();
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.images = parcel.createStringArrayList();
        this.shareUrl = parcel.readString();
        this.creatorPId = parcel.readString();
        this.replySign = parcel.readInt();
        this.pcUrl = parcel.readString();
        this.extraInfo = parcel.readString();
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

    public String getCreatorPId() {
        return this.creatorPId;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public long getId() {
        return this.f27093id;
    }

    public List<String> getImages() {
        return this.images;
    }

    public String getPcUrl() {
        return this.pcUrl;
    }

    public int getReplySign() {
        return this.replySign;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUuid() {
        return this.uuid;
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

    public void setCreatorPId(String str) {
        this.creatorPId = str;
    }

    public void setExtraInfo(String str) {
        this.extraInfo = str;
    }

    public void setId(long j11) {
        this.f27093id = j11;
    }

    public void setImages(List<String> list) {
        this.images = list;
    }

    public void setPcUrl(String str) {
        this.pcUrl = str;
    }

    public void setReplySign(int i11) {
        this.replySign = i11;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.att_group, i11);
        parcel.writeString(this.creatorId);
        parcel.writeString(this.creatorName);
        parcel.writeString(this.creatorAvatar);
        parcel.writeString(this.creatorOrganization);
        parcel.writeLong(this.createTime);
        parcel.writeLong(this.f27093id);
        parcel.writeString(this.uuid);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeStringList(this.images);
        parcel.writeString(this.shareUrl);
        parcel.writeString(this.creatorPId);
        parcel.writeInt(this.replySign);
        parcel.writeString(this.pcUrl);
        parcel.writeString(this.extraInfo);
    }
}
