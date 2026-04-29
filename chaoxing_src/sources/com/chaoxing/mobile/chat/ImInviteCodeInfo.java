package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ImInviteCodeInfo implements Parcelable {
    public static final Parcelable.Creator<ImInviteCodeInfo> CREATOR = new C8549a();
    private String chatgroupId;
    private String code2Url;
    private int expire;
    private long expireTime;
    private String expireTimeText;
    private String inviteCode;
    private String shortLink;
    private String sysid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ImInviteCodeInfo$a */
    public class C8549a implements Parcelable.Creator<ImInviteCodeInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImInviteCodeInfo createFromParcel(Parcel source) {
            return new ImInviteCodeInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImInviteCodeInfo[] newArray(int size) {
            return new ImInviteCodeInfo[size];
        }
    }

    public ImInviteCodeInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImInviteCodeInfo(Parcel in2) {
        this.sysid = in2.readString();
        this.chatgroupId = in2.readString();
        this.shortLink = in2.readString();
        this.inviteCode = in2.readString();
        this.code2Url = in2.readString();
        this.expireTimeText = in2.readString();
        this.expireTime = in2.readLong();
        this.expire = in2.readInt();
    }

    public String getChatgroupId() {
        return this.chatgroupId;
    }

    public String getCode2Url() {
        return this.code2Url;
    }

    public int getExpire() {
        return this.expire;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public String getExpireTimeText() {
        return this.expireTimeText;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public String getShortLink() {
        return this.shortLink;
    }

    public String getSysid() {
        return this.sysid;
    }

    public void setChatgroupId(String chatgroupId) {
        this.chatgroupId = chatgroupId;
    }

    public void setCode2Url(String code2Url) {
        this.code2Url = code2Url;
    }

    public void setExpire(int expire) {
        this.expire = expire;
    }

    public void setExpireTime(long expireTime) {
        this.expireTime = expireTime;
    }

    public void setExpireTimeText(String expireTimeText) {
        this.expireTimeText = expireTimeText;
    }

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }

    public void setShortLink(String shortLink) {
        this.shortLink = shortLink;
    }

    public void setSysid(String sysid) {
        this.sysid = sysid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.sysid);
        dest.writeString(this.chatgroupId);
        dest.writeString(this.shortLink);
        dest.writeString(this.inviteCode);
        dest.writeString(this.code2Url);
        dest.writeString(this.expireTimeText);
        dest.writeLong(this.expireTime);
        dest.writeInt(this.expire);
    }
}
