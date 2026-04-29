package com.chaoxing.mobile.resource.flower;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubFlowerData implements Parcelable {
    public static final Parcelable.Creator<SubFlowerData> CREATOR = new C21104a();
    private String key;
    private int praiseCount;
    private int readCount;
    private int subCount;
    private int topicCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.SubFlowerData$a */
    public class C21104a implements Parcelable.Creator<SubFlowerData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubFlowerData createFromParcel(Parcel source) {
            return new SubFlowerData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubFlowerData[] newArray(int size) {
            return new SubFlowerData[size];
        }
    }

    public SubFlowerData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubFlowerData(Parcel in2) {
        this.key = in2.readString();
        this.praiseCount = in2.readInt();
        this.readCount = in2.readInt();
        this.subCount = in2.readInt();
        this.topicCount = in2.readInt();
    }

    public String getKey() {
        return this.key;
    }

    public int getPraiseCount() {
        return this.praiseCount;
    }

    public int getReadCount() {
        return this.readCount;
    }

    public int getSubCount() {
        return this.subCount;
    }

    public int getTopicCount() {
        return this.topicCount;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setPraiseCount(int praiseCount) {
        this.praiseCount = praiseCount;
    }

    public void setReadCount(int readCount) {
        this.readCount = readCount;
    }

    public void setSubCount(int subCount) {
        this.subCount = subCount;
    }

    public void setTopicCount(int topicCount) {
        this.topicCount = topicCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.key);
        dest.writeInt(this.praiseCount);
        dest.writeInt(this.readCount);
        dest.writeInt(this.subCount);
        dest.writeInt(this.topicCount);
    }
}
