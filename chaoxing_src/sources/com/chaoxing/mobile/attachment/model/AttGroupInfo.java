package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttGroupInfo implements Parcelable {
    public static final Parcelable.Creator<AttGroupInfo> CREATOR = new C8311a();
    private String bbsId;
    private long createTime;
    private String creatorId;
    private String creatorLogo;
    private String creatorName;
    private int ctype;
    private String groupId;
    private List<String> groupLogo;
    private String groupName;
    private String introduce;
    private String inviteCode;
    private String shareUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttGroupInfo$a */
    public class C8311a implements Parcelable.Creator<AttGroupInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttGroupInfo createFromParcel(Parcel parcel) {
            return new AttGroupInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttGroupInfo[] newArray(int i11) {
            return new AttGroupInfo[i11];
        }
    }

    public AttGroupInfo() {
        this.ctype = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBbsId() {
        return this.bbsId;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public String getCreatorLogo() {
        return this.creatorLogo;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public int getCtype() {
        return this.ctype;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public List<String> getGroupLogo() {
        return this.groupLogo;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public String getIntroduce() {
        return this.introduce;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public void setBbsId(String str) {
        this.bbsId = str;
    }

    public void setCreateTime(long j11) {
        this.createTime = j11;
    }

    public void setCreatorId(String str) {
        this.creatorId = str;
    }

    public void setCreatorLogo(String str) {
        this.creatorLogo = str;
    }

    public void setCreatorName(String str) {
        this.creatorName = str;
    }

    public void setCtype(int i11) {
        this.ctype = i11;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setGroupLogo(List<String> list) {
        this.groupLogo = list;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public void setIntroduce(String str) {
        this.introduce = str;
    }

    public void setInviteCode(String str) {
        this.inviteCode = str;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.groupId);
        parcel.writeString(this.bbsId);
        parcel.writeString(this.groupName);
        parcel.writeStringList(this.groupLogo);
        parcel.writeString(this.shareUrl);
        parcel.writeString(this.creatorId);
        parcel.writeString(this.creatorLogo);
        parcel.writeString(this.creatorName);
        parcel.writeLong(this.createTime);
        parcel.writeString(this.inviteCode);
        parcel.writeInt(this.ctype);
        parcel.writeString(this.introduce);
    }

    public AttGroupInfo(Parcel parcel) {
        this.ctype = 1;
        this.groupId = parcel.readString();
        this.bbsId = parcel.readString();
        this.groupName = parcel.readString();
        this.groupLogo = parcel.createStringArrayList();
        this.shareUrl = parcel.readString();
        this.creatorId = parcel.readString();
        this.creatorLogo = parcel.readString();
        this.creatorName = parcel.readString();
        this.createTime = parcel.readLong();
        this.inviteCode = parcel.readString();
        this.ctype = parcel.readInt();
        this.introduce = parcel.readString();
    }
}
