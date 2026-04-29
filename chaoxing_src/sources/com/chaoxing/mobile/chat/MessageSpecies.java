package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MessageSpecies implements Parcelable {
    public static final Parcelable.Creator<MessageSpecies> CREATOR = new C8552a();
    private int allCount;
    private String extend_param;

    /* renamed from: id */
    private int f28055id;
    private String logo;
    private String messageListUrl;
    private String name;
    private int noRead;
    private int showNum;
    private String subtitle;
    private int toolbarType;
    private int type;
    private String uniqueId;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.MessageSpecies$a */
    public class C8552a implements Parcelable.Creator<MessageSpecies> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MessageSpecies createFromParcel(Parcel source) {
            return new MessageSpecies(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageSpecies[] newArray(int size) {
            return new MessageSpecies[size];
        }
    }

    public MessageSpecies() {
        this.allCount = -1;
        this.toolbarType = 1;
        this.showNum = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAllCount() {
        return this.allCount;
    }

    public String getExtend_param() {
        return this.extend_param;
    }

    public int getId() {
        return this.f28055id;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getMessageListUrl() {
        return this.messageListUrl;
    }

    public String getName() {
        return this.name;
    }

    public int getNoRead() {
        return this.noRead;
    }

    public int getShowNum() {
        return this.showNum;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public int getType() {
        return this.type;
    }

    public String getUniqueId() {
        if (TextUtils.isEmpty(this.uniqueId)) {
            this.uniqueId = this.f28055id + "_uniqueId_" + this.extend_param;
        }
        return this.uniqueId;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setExtend_param(String extend_param) {
        this.extend_param = extend_param;
    }

    public void setId(int id2) {
        this.f28055id = id2;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setMessageListUrl(String messageListUrl) {
        this.messageListUrl = messageListUrl;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNoRead(int noRead) {
        this.noRead = noRead;
    }

    public void setShowNum(int showNum) {
        this.showNum = showNum;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public void setToolbarType(int toolbarType) {
        this.toolbarType = toolbarType;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f28055id);
        dest.writeInt(this.type);
        dest.writeString(this.name);
        dest.writeString(this.subtitle);
        dest.writeString(this.logo);
        dest.writeInt(this.noRead);
        dest.writeInt(this.allCount);
        dest.writeLong(this.updateTime);
        dest.writeString(this.extend_param);
        dest.writeString(this.uniqueId);
        dest.writeString(this.messageListUrl);
        dest.writeInt(this.toolbarType);
        dest.writeInt(this.showNum);
    }

    public MessageSpecies(Parcel in2) {
        this.allCount = -1;
        this.toolbarType = 1;
        this.showNum = 1;
        this.f28055id = in2.readInt();
        this.type = in2.readInt();
        this.name = in2.readString();
        this.subtitle = in2.readString();
        this.logo = in2.readString();
        this.noRead = in2.readInt();
        this.allCount = in2.readInt();
        this.updateTime = in2.readLong();
        this.extend_param = in2.readString();
        this.uniqueId = in2.readString();
        this.messageListUrl = in2.readString();
        this.toolbarType = in2.readInt();
        this.showNum = in2.readInt();
    }
}
