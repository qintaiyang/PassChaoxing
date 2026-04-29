package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicFolder implements Parcelable {
    public static final Parcelable.Creator<TopicFolder> CREATOR = new C13624a();
    private int circleId;
    private int count;
    private long createTime;
    private long dId;
    private String folder_uuid;
    private List<TopicFolder> folders;

    /* renamed from: id */
    private int f46755id;
    private LastTopic lastTopic;
    private long lastUpdateTime;
    private String name;
    private TopicFolder parentFolder;
    private int pid;

    /* renamed from: top, reason: collision with root package name */
    private int f152677top;
    private int uid;
    private int unReadCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LastTopic implements Parcelable {
        public static final Parcelable.Creator<LastTopic> CREATOR = new C13623a();
        private String createrName;
        private String lastUpdateUid;
        private String topicContent;
        private String topicTitle;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.TopicFolder$LastTopic$a */
        public class C13623a implements Parcelable.Creator<LastTopic> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LastTopic createFromParcel(Parcel in2) {
                return new LastTopic(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LastTopic[] newArray(int size) {
                return new LastTopic[size];
            }
        }

        public LastTopic(Parcel in2) {
            this.createrName = in2.readString();
            this.lastUpdateUid = in2.readString();
            this.topicContent = in2.readString();
            this.topicTitle = in2.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getCreaterName() {
            return this.createrName;
        }

        public String getLastUpdateUid() {
            return this.lastUpdateUid;
        }

        public String getTopicContent() {
            return this.topicContent;
        }

        public String getTopicTitle() {
            return this.topicTitle;
        }

        public void setCreaterName(String createrName) {
            this.createrName = createrName;
        }

        public void setLastUpdateUid(String lastUpdateUid) {
            this.lastUpdateUid = lastUpdateUid;
        }

        public void setTopicContent(String topicContent) {
            this.topicContent = topicContent;
        }

        public void setTopicTitle(String topicTitle) {
            this.topicTitle = topicTitle;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.createrName);
            dest.writeString(this.lastUpdateUid);
            dest.writeString(this.topicContent);
            dest.writeString(this.topicTitle);
        }

        public LastTopic() {
        }

        public LastTopic(String pCreaterName, String pLastUpdateUid, String pTopicContent, String pTopicTitle) {
            this.createrName = pCreaterName;
            this.lastUpdateUid = pLastUpdateUid;
            this.topicContent = pTopicContent;
            this.topicTitle = pTopicTitle;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicFolder$a */
    public class C13624a implements Parcelable.Creator<TopicFolder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicFolder createFromParcel(Parcel source) {
            return new TopicFolder(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicFolder[] newArray(int size) {
            return new TopicFolder[size];
        }
    }

    public TopicFolder() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object pO) {
        if (this == pO) {
            return true;
        }
        return pO != null && getClass() == pO.getClass() && this.f46755id == ((TopicFolder) pO).f46755id;
    }

    public TopicFolder(Parcel in2) {
        this.circleId = in2.readInt();
        this.count = in2.readInt();
        this.createTime = in2.readLong();
        this.f46755id = in2.readInt();
        this.name = in2.readString();
        this.f152677top = in2.readInt();
        this.uid = in2.readInt();
        this.lastUpdateTime = in2.readLong();
        this.unReadCount = in2.readInt();
        this.lastTopic = (LastTopic) in2.readParcelable(LastTopic.class.getClassLoader());
        this.pid = in2.readInt();
        this.folders = in2.createTypedArrayList(CREATOR);
        this.parentFolder = (TopicFolder) in2.readParcelable(TopicFolder.class.getClassLoader());
        this.folder_uuid = in2.readString();
        this.dId = in2.readLong();
    }

    public int getCircleId() {
        return this.circleId;
    }

    public int getCount() {
        return this.count;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getFolder_uuid() {
        return this.folder_uuid;
    }

    public List<TopicFolder> getFolders() {
        return this.folders;
    }

    public int getId() {
        return this.f46755id;
    }

    public LastTopic getLastTopic() {
        return this.lastTopic;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public String getName() {
        return this.name;
    }

    public TopicFolder getParentFolder() {
        return this.parentFolder;
    }

    public int getPid() {
        return this.pid;
    }

    public int getTop() {
        return this.f152677top;
    }

    public int getUid() {
        return this.uid;
    }

    public int getUnReadCount() {
        return this.unReadCount;
    }

    public long getUpdateTime() {
        return this.lastUpdateTime;
    }

    public long getdId() {
        return this.dId;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f46755id));
    }

    public void setCircleId(int circleId) {
        this.circleId = circleId;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setFolder_uuid(String folder_uuid) {
        this.folder_uuid = folder_uuid;
    }

    public void setFolders(List<TopicFolder> folders) {
        this.folders = folders;
    }

    public void setId(int id2) {
        this.f46755id = id2;
    }

    public void setLastTopic(LastTopic lastTopic) {
        this.lastTopic = lastTopic;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setParentFolder(TopicFolder parentFolder) {
        this.parentFolder = parentFolder;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public void setTop(int top2) {
        this.f152677top = top2;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUnReadCount(int unReadCount) {
        this.unReadCount = unReadCount;
    }

    public void setUpdateTime(long updateTime) {
        this.lastUpdateTime = updateTime;
    }

    public void setdId(long dId) {
        this.dId = dId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.circleId);
        dest.writeInt(this.count);
        dest.writeLong(this.createTime);
        dest.writeInt(this.f46755id);
        dest.writeString(this.name);
        dest.writeInt(this.f152677top);
        dest.writeInt(this.uid);
        dest.writeLong(this.lastUpdateTime);
        dest.writeInt(this.unReadCount);
        dest.writeParcelable(this.lastTopic, flags);
        dest.writeInt(this.pid);
        dest.writeTypedList(this.folders);
        dest.writeParcelable(this.parentFolder, flags);
        dest.writeString(this.folder_uuid);
        dest.writeLong(this.dId);
    }
}
