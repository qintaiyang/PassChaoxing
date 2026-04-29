package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicLabelArray implements Parcelable {
    public static final Parcelable.Creator<TopicLabelArray> CREATOR = new C13635a();
    private int labelType;
    private String name;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicLabelArray$a */
    public class C13635a implements Parcelable.Creator<TopicLabelArray> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicLabelArray createFromParcel(Parcel in2) {
            return new TopicLabelArray(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicLabelArray[] newArray(int size) {
            return new TopicLabelArray[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getLabelType() {
        return this.labelType;
    }

    public String getName() {
        return this.name;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setLabelType(int labelType) {
        this.labelType = labelType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.labelType);
        dest.writeString(this.name);
        dest.writeString(this.uuid);
    }

    public TopicLabelArray(Parcel in2) {
        this.labelType = in2.readInt();
        this.name = in2.readString();
        this.uuid = in2.readString();
    }

    public void readFromParcel(Parcel source) {
        this.labelType = source.readInt();
        this.name = source.readString();
        this.uuid = source.readString();
    }
}
