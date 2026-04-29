package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicClassItem extends BaseTopChooseClassItem implements Parcelable {
    public static final Parcelable.Creator<TopicClassItem> CREATOR = new C13724a();
    private long aid;
    private int cid;
    private String className;
    private long topicId;
    private String topicUUID;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.TopicClassItem$a */
    public class C13724a implements Parcelable.Creator<TopicClassItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicClassItem createFromParcel(Parcel in2) {
            return new TopicClassItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicClassItem[] newArray(int size) {
            return new TopicClassItem[size];
        }
    }

    @Override // com.chaoxing.mobile.group.bean.BaseTopChooseClassItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getAid() {
        return this.aid;
    }

    public long getCid() {
        return this.cid;
    }

    public String getClassName() {
        return this.className;
    }

    public long getTopicId() {
        return this.topicId;
    }

    public String getTopicUUID() {
        return this.topicUUID;
    }

    public void setAid(long aid) {
        this.aid = aid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public void setClassName(String name) {
        this.className = name;
        setbName(name);
    }

    public void setTopicId(long topicId) {
        this.topicId = topicId;
    }

    public void setTopicUUID(String topicUUID) {
        this.topicUUID = topicUUID;
    }

    public TopicClassItem(Parcel in2) {
        super(in2);
        this.className = in2.readString();
        this.topicUUID = in2.readString();
        this.topicId = in2.readLong();
        this.aid = in2.readLong();
        this.cid = in2.readInt();
    }

    @Override // com.chaoxing.mobile.group.bean.BaseTopChooseClassItem, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.className);
        dest.writeString(this.topicUUID);
        dest.writeLong(this.topicId);
        dest.writeLong(this.aid);
        dest.writeInt(this.cid);
    }
}
