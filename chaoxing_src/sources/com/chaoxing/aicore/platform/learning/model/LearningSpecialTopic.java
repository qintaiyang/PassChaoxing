package com.chaoxing.aicore.platform.learning.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSpecialTopic implements Parcelable {
    public static final Parcelable.Creator<LearningSpecialTopic> CREATOR = new C5844a();
    private List<LearningSpecialTopic> childrenList;
    private int existSubset;

    /* renamed from: id */
    private String f17129id;
    private transient boolean isEnd;
    private transient boolean isExpand;
    private transient int level;
    private String parentId;
    private String topic;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.model.LearningSpecialTopic$a */
    public class C5844a implements Parcelable.Creator<LearningSpecialTopic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LearningSpecialTopic createFromParcel(Parcel in2) {
            return new LearningSpecialTopic(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LearningSpecialTopic[] newArray(int size) {
            return new LearningSpecialTopic[size];
        }
    }

    public LearningSpecialTopic() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LearningSpecialTopic(Parcel in2) {
        this.f17129id = in2.readString();
        this.topic = in2.readString();
        this.existSubset = in2.readInt();
        this.parentId = in2.readString();
        this.childrenList = in2.createTypedArrayList(CREATOR);
    }

    public boolean equals(@Nullable Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return TextUtils.equals(this.f17129id, ((LearningSpecialTopic) o11).f17129id);
    }

    public List<LearningSpecialTopic> getChildrenList() {
        return this.childrenList;
    }

    public int getExistSubset() {
        return this.existSubset;
    }

    public String getId() {
        return this.f17129id;
    }

    public int getLevel() {
        return this.level;
    }

    public String getParentId() {
        return this.parentId;
    }

    public String getTopic() {
        return this.topic;
    }

    public boolean isEnd() {
        return this.isEnd;
    }

    public boolean isExpand() {
        return this.isExpand;
    }

    public boolean isHasChild() {
        List<LearningSpecialTopic> list = this.childrenList;
        return list == null || list.isEmpty();
    }

    public void setChildrenList(List<LearningSpecialTopic> childrenList) {
        this.childrenList = childrenList;
    }

    public void setEnd(boolean end) {
        this.isEnd = end;
    }

    public void setExistSubset(int existSubset) {
        this.existSubset = existSubset;
    }

    public void setExpand(boolean expand) {
        this.isExpand = expand;
    }

    public void setId(String id2) {
        this.f17129id = id2;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f17129id);
        dest.writeString(this.topic);
        dest.writeInt(this.existSubset);
        dest.writeString(this.parentId);
        dest.writeTypedList(this.childrenList);
    }
}
