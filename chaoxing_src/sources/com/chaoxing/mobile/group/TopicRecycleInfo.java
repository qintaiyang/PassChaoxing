package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicRecycleInfo implements Parcelable {
    public static final Parcelable.Creator<TopicRecycleInfo> CREATOR = new C13639a();
    private String bbsid;
    private TopicFolderAndTopic content;
    private String createrPuid;
    private String dataType;
    private String folderId;

    /* renamed from: id */
    private Long f46777id;
    private long insert_time;
    private String operator;
    private String photo;
    private String reason;
    private String tags;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicRecycleInfo$a */
    public class C13639a implements Parcelable.Creator<TopicRecycleInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicRecycleInfo createFromParcel(Parcel source) {
            return new TopicRecycleInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicRecycleInfo[] newArray(int size) {
            return new TopicRecycleInfo[size];
        }
    }

    public TopicRecycleInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicRecycleInfo(Parcel in2) {
        this.bbsid = in2.readString();
        this.content = (TopicFolderAndTopic) in2.readParcelable(TopicFolderAndTopic.class.getClassLoader());
        this.createrPuid = in2.readString();
        this.dataType = in2.readString();
        this.folderId = in2.readString();
        this.f46777id = (Long) in2.readValue(Long.class.getClassLoader());
        this.insert_time = in2.readLong();
        this.operator = in2.readString();
        this.tags = in2.readString();
        this.photo = in2.readString();
        this.reason = in2.readString();
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public TopicFolderAndTopic getContent() {
        return this.content;
    }

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public String getDataType() {
        return this.dataType;
    }

    public String getFolderId() {
        return this.folderId;
    }

    public Long getId() {
        return this.f46777id;
    }

    public long getInsert_time() {
        return this.insert_time;
    }

    public String getOperator() {
        return this.operator;
    }

    public String getPhoto() {
        return this.photo;
    }

    public String getReason() {
        return this.reason;
    }

    public String getTags() {
        return this.tags;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setContent(TopicFolderAndTopic content) {
        this.content = content;
    }

    public void setCreaterPuid(String createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public void setFolderId(String folderId) {
        this.folderId = folderId;
    }

    public void setId(Long id2) {
        this.f46777id = id2;
    }

    public void setInsert_time(long insert_time) {
        this.insert_time = insert_time;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.bbsid);
        dest.writeParcelable(this.content, flags);
        dest.writeString(this.createrPuid);
        dest.writeString(this.dataType);
        dest.writeString(this.folderId);
        dest.writeValue(this.f46777id);
        dest.writeLong(this.insert_time);
        dest.writeString(this.operator);
        dest.writeString(this.tags);
        dest.writeString(this.photo);
        dest.writeString(this.reason);
    }
}
