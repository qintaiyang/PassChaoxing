package com.chaoxing.aicore.platform.learning.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSpecial implements Parcelable {
    public static final Parcelable.Creator<LearningSpecial> CREATOR = new C5843a();
    private String dataSourceType;
    private LearningSpecialData specialData;
    private LearningSpecialTopic specialTopic;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.model.LearningSpecial$a */
    public class C5843a implements Parcelable.Creator<LearningSpecial> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LearningSpecial createFromParcel(Parcel in2) {
            return new LearningSpecial(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LearningSpecial[] newArray(int size) {
            return new LearningSpecial[size];
        }
    }

    public LearningSpecial(LearningSpecialData specialData) {
        this.specialData = specialData;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            LearningSpecial learningSpecial = (LearningSpecial) o11;
            LearningSpecialTopic learningSpecialTopic = this.specialTopic;
            if (learningSpecialTopic != null) {
                return learningSpecialTopic.equals(learningSpecial.getSpecialTopic());
            }
            LearningSpecialData learningSpecialData = this.specialData;
            if (learningSpecialData != null) {
                return learningSpecialData.equals(learningSpecial.getSpecialData());
            }
        }
        return false;
    }

    public String getDataSourceType() {
        return this.dataSourceType;
    }

    public LearningSpecialData getSpecialData() {
        return this.specialData;
    }

    public LearningSpecialTopic getSpecialTopic() {
        return this.specialTopic;
    }

    public void setDataSourceType(String dataSourceType) {
        this.dataSourceType = dataSourceType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.dataSourceType);
        dest.writeParcelable(this.specialTopic, flags);
    }

    public LearningSpecial(LearningSpecialTopic specialTopic) {
        this.specialTopic = specialTopic;
    }

    public LearningSpecial(Parcel in2) {
        this.dataSourceType = in2.readString();
        this.specialTopic = (LearningSpecialTopic) in2.readParcelable(LearningSpecialTopic.class.getClassLoader());
    }
}
