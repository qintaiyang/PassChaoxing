package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupInTopicCache implements Parcelable {
    public static final Parcelable.Creator<GroupInTopicCache> CREATOR = new C13691a();
    private String cacheContent;
    private String folder_uuid;
    private String groupId;
    private String groupType;
    private String page;
    private String puids;
    private String topicId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.GroupInTopicCache$a */
    public class C13691a implements Parcelable.Creator<GroupInTopicCache> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupInTopicCache createFromParcel(Parcel source) {
            return new GroupInTopicCache(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupInTopicCache[] newArray(int size) {
            return new GroupInTopicCache[size];
        }
    }

    public GroupInTopicCache() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupInTopicCache(String pGroupType, String pGroupId, String pPage, String pPuids, String pCacheContent) {
        this.groupType = pGroupType;
        this.groupId = pGroupId;
        this.page = pPage;
        this.puids = pPuids;
        this.cacheContent = pCacheContent;
    }

    public String getCacheContent() {
        return this.cacheContent;
    }

    public String getFolder_uuid() {
        return this.folder_uuid;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getGroupType() {
        return this.groupType;
    }

    public String getPage() {
        return this.page;
    }

    public String getPuids() {
        return this.puids;
    }

    public String getTopicId() {
        return this.topicId;
    }

    public void setCacheContent(String pCacheContent) {
        this.cacheContent = pCacheContent;
    }

    public void setFolder_uuid(String pFolder_uuid) {
        this.folder_uuid = pFolder_uuid;
    }

    public void setGroupId(String pGroupId) {
        this.groupId = pGroupId;
    }

    public void setGroupType(String pGroupType) {
        this.groupType = pGroupType;
    }

    public void setPage(String pPage) {
        this.page = pPage;
    }

    public void setPuids(String pPuids) {
        this.puids = pPuids;
    }

    public void setTopicId(String pTopicId) {
        this.topicId = pTopicId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.groupType);
        dest.writeString(this.groupId);
        dest.writeString(this.page);
        dest.writeString(this.puids);
        dest.writeString(this.cacheContent);
        dest.writeString(this.topicId);
        dest.writeString(this.folder_uuid);
    }

    public GroupInTopicCache(Parcel in2) {
        this.groupType = in2.readString();
        this.groupId = in2.readString();
        this.page = in2.readString();
        this.puids = in2.readString();
        this.cacheContent = in2.readString();
        this.topicId = in2.readString();
        this.folder_uuid = in2.readString();
    }
}
