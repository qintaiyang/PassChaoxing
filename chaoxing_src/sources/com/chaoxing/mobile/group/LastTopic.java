package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LastTopic implements Parcelable {
    public static final Parcelable.Creator<LastTopic> CREATOR = new C13545a();
    private int createrId;
    private String createrName;
    private String lastUpdateUid;
    private String topicContent;
    private int topicId;
    private String topicTitle;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.LastTopic$a */
    public class C13545a implements Parcelable.Creator<LastTopic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LastTopic createFromParcel(Parcel source) {
            return new LastTopic(source, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LastTopic[] newArray(int size) {
            return new LastTopic[size];
        }
    }

    public /* synthetic */ LastTopic(Parcel parcel, C13545a c13545a) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LastTopic() {
    }

    public int getCreaterId() {
        return this.createrId;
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

    public int getTopicId() {
        return this.topicId;
    }

    public String getTopicTitle() {
        return this.topicTitle;
    }

    public void setCreaterId(int createrId) {
        this.createrId = createrId;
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

    public void setTopicId(int topicId) {
        this.topicId = topicId;
    }

    public void setTopicTitle(String topicTitle) {
        this.topicTitle = topicTitle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.topicTitle);
        dest.writeString(this.topicContent);
        dest.writeString(this.createrName);
        dest.writeInt(this.createrId);
        dest.writeInt(this.topicId);
        dest.writeString(this.lastUpdateUid);
    }

    private LastTopic(Parcel in2) {
        this.topicTitle = in2.readString();
        this.topicContent = in2.readString();
        this.createrName = in2.readString();
        this.createrId = in2.readInt();
        this.topicId = in2.readInt();
        this.lastUpdateUid = in2.readString();
    }
}
