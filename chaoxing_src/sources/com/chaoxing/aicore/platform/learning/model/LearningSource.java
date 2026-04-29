package com.chaoxing.aicore.platform.learning.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSource implements Parcelable {
    public static final Parcelable.Creator<LearningSource> CREATOR = new C5841a();
    private String answer;
    private String dataSourceName;
    private String dataSourceType;
    private int dataVersion;
    private String description;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.model.LearningSource$a */
    public class C5841a implements Parcelable.Creator<LearningSource> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LearningSource createFromParcel(Parcel in2) {
            return new LearningSource(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LearningSource[] newArray(int size) {
            return new LearningSource[size];
        }
    }

    public LearningSource() {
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
            LearningSource learningSource = (LearningSource) o11;
            if (((this.dataVersion == learningSource.dataVersion) & TextUtils.equals(this.dataSourceType, learningSource.dataSourceType)) && TextUtils.equals(this.dataSourceName, learningSource.dataSourceName)) {
                return true;
            }
        }
        return false;
    }

    public LearningSource(Parcel in2) {
        this.dataSourceType = in2.readString();
        this.dataSourceName = in2.readString();
        this.answer = in2.readString();
        this.dataVersion = in2.readInt();
        this.description = in2.readString();
    }

    public String getAnswer() {
        return this.answer;
    }

    public String getDataSourceName() {
        return this.dataSourceName;
    }

    public String getDataSourceType() {
        return this.dataSourceType;
    }

    public int getDataVersion() {
        return this.dataVersion;
    }

    public String getDescription() {
        return this.description;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public void setDataSourceName(String dataSourceName) {
        this.dataSourceName = dataSourceName;
    }

    public void setDataSourceType(String dataSourceType) {
        this.dataSourceType = dataSourceType;
    }

    public void setDataVersion(int dataVersion) {
        this.dataVersion = dataVersion;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.dataSourceType);
        dest.writeString(this.dataSourceName);
        dest.writeString(this.answer);
        dest.writeInt(this.dataVersion);
        dest.writeString(this.description);
    }
}
