package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicReplyCache implements Parcelable {
    public static final Parcelable.Creator<TopicReplyCache> CREATOR = new C13641a();
    private String atTo;
    private String content;
    private String groupId;
    private String images;
    private long parentId;
    private String parentName;
    private long topicId;
    private String uid;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicReplyCache$a */
    public class C13641a implements Parcelable.Creator<TopicReplyCache> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicReplyCache createFromParcel(Parcel source) {
            return new TopicReplyCache(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicReplyCache[] newArray(int size) {
            return new TopicReplyCache[size];
        }
    }

    public TopicReplyCache() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicReplyCache(Parcel in2) {
        this.uid = in2.readString();
        this.groupId = in2.readString();
        this.topicId = in2.readLong();
        this.parentId = in2.readInt();
        this.parentName = in2.readString();
        this.content = in2.readString();
        this.atTo = in2.readString();
        this.images = in2.readString();
        this.updateTime = in2.readLong();
        in2.readInt();
    }

    public String getAtTo() {
        return this.atTo;
    }

    public String getContent() {
        return this.content;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getImages() {
        return this.images;
    }

    public long getParentId() {
        return this.parentId;
    }

    public String getParentName() {
        return this.parentName;
    }

    public long getTopicId() {
        return this.topicId;
    }

    public String getUid() {
        return this.uid;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setAtTo(String atTo) {
        this.atTo = atTo;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public void setParentId(long parentId) {
        this.parentId = parentId;
    }

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }

    public void setTopicId(long topicId) {
        this.topicId = topicId;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeString(this.groupId);
        dest.writeLong(this.topicId);
        dest.writeLong(this.parentId);
        dest.writeString(this.parentName);
        dest.writeString(this.content);
        dest.writeString(this.atTo);
        dest.writeString(this.images);
        dest.writeLong(this.updateTime);
    }
}
