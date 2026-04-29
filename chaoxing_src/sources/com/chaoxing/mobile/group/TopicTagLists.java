package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicTagLists implements Parcelable {
    public static final Parcelable.Creator<TopicTagLists> CREATOR = new C13644a();
    private List<TopicTagsInfo> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicTagLists$a */
    public class C13644a implements Parcelable.Creator<TopicTagLists> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicTagLists createFromParcel(Parcel source) {
            return new TopicTagLists(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicTagLists[] newArray(int size) {
            return new TopicTagLists[size];
        }
    }

    public TopicTagLists() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicTagLists(Parcel in2) {
        this.list = in2.createTypedArrayList(TopicTagsInfo.CREATOR);
    }

    public List<TopicTagsInfo> getList() {
        return this.list;
    }

    public void readFromParcel(Parcel source) {
        this.list = source.createTypedArrayList(TopicTagsInfo.CREATOR);
    }

    public void setList(List<TopicTagsInfo> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.list);
    }
}
