package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicTagsBodyInfo implements Parcelable {
    public static final Parcelable.Creator<TopicTagsBodyInfo> CREATOR = new C13645a();
    private String name;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicTagsBodyInfo$a */
    public class C13645a implements Parcelable.Creator<TopicTagsBodyInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicTagsBodyInfo createFromParcel(Parcel source) {
            return new TopicTagsBodyInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicTagsBodyInfo[] newArray(int size) {
            return new TopicTagsBodyInfo[size];
        }
    }

    public TopicTagsBodyInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicTagsBodyInfo(Parcel in2) {
        this.name = in2.readString();
        this.uuid = in2.readString();
    }

    public String getName() {
        return this.name;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setName(String pName) {
        this.name = pName;
    }

    public void setUuid(String pUuid) {
        this.uuid = pUuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.uuid);
    }

    public void readFromParcel(Parcel source) {
        this.name = source.readString();
        this.uuid = source.readString();
    }
}
