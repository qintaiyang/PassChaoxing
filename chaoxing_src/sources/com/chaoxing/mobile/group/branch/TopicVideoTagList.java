package com.chaoxing.mobile.group.branch;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.TopicVideoTagInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicVideoTagList implements Parcelable {
    public static final Parcelable.Creator<TopicVideoTagList> CREATOR = new C14096a();
    private List<TopicVideoTagInfo> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicVideoTagList$a */
    public class C14096a implements Parcelable.Creator<TopicVideoTagList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicVideoTagList createFromParcel(Parcel source) {
            return new TopicVideoTagList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicVideoTagList[] newArray(int size) {
            return new TopicVideoTagList[size];
        }
    }

    public TopicVideoTagList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicVideoTagList(Parcel in2) {
        this.list = in2.createTypedArrayList(TopicVideoTagInfo.CREATOR);
    }

    public List<TopicVideoTagInfo> getList() {
        return this.list;
    }

    public void setList(List<TopicVideoTagInfo> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.list);
    }
}
