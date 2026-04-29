package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicVideoTagInfo implements Parcelable {
    public static final Parcelable.Creator<TopicVideoTagInfo> CREATOR = new C13647a();
    private String bbsid;
    private List<TopicVideoTagInfo> childList;

    /* renamed from: id */
    private int f46798id;
    private long insertTime;
    private String rootUuid;
    private int sort;
    private int tagFlag;
    private String title;
    private long updateTime;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicVideoTagInfo$a */
    public class C13647a implements Parcelable.Creator<TopicVideoTagInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicVideoTagInfo createFromParcel(Parcel source) {
            return new TopicVideoTagInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicVideoTagInfo[] newArray(int size) {
            return new TopicVideoTagInfo[size];
        }
    }

    public TopicVideoTagInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicVideoTagInfo(Parcel in2) {
        this.bbsid = in2.readString();
        this.f46798id = in2.readInt();
        this.insertTime = in2.readLong();
        this.sort = in2.readInt();
        this.title = in2.readString();
        this.updateTime = in2.readLong();
        this.uuid = in2.readString();
        this.tagFlag = in2.readInt();
        this.childList = in2.createTypedArrayList(CREATOR);
        this.rootUuid = in2.readString();
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public List<TopicVideoTagInfo> getChildList() {
        return this.childList;
    }

    public int getId() {
        return this.f46798id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getRootUuid() {
        return this.rootUuid;
    }

    public int getSort() {
        return this.sort;
    }

    public int getTagFlag() {
        return this.tagFlag;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setBbsid(String pBbsid) {
        this.bbsid = pBbsid;
    }

    public void setChildList(List<TopicVideoTagInfo> childList) {
        this.childList = childList;
    }

    public void setId(int pId) {
        this.f46798id = pId;
    }

    public void setInsertTime(long pInsertTime) {
        this.insertTime = pInsertTime;
    }

    public void setRootUuid(String rootUuid) {
        this.rootUuid = rootUuid;
    }

    public void setSort(int pSort) {
        this.sort = pSort;
    }

    public void setTagFlag(int pTagFlag) {
        this.tagFlag = pTagFlag;
    }

    public void setTitle(String pTitle) {
        this.title = pTitle;
    }

    public void setUpdateTime(long pUpdateTime) {
        this.updateTime = pUpdateTime;
    }

    public void setUuid(String pUuid) {
        this.uuid = pUuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.bbsid);
        dest.writeInt(this.f46798id);
        dest.writeLong(this.insertTime);
        dest.writeInt(this.sort);
        dest.writeString(this.title);
        dest.writeLong(this.updateTime);
        dest.writeString(this.uuid);
        dest.writeInt(this.tagFlag);
        dest.writeTypedList(this.childList);
        dest.writeString(this.rootUuid);
    }

    public void readFromParcel(Parcel source) {
        this.bbsid = source.readString();
        this.f46798id = source.readInt();
        this.insertTime = source.readLong();
        this.sort = source.readInt();
        this.title = source.readString();
        this.updateTime = source.readLong();
        this.uuid = source.readString();
        this.tagFlag = source.readInt();
        this.childList = source.createTypedArrayList(CREATOR);
        this.rootUuid = source.readString();
    }
}
