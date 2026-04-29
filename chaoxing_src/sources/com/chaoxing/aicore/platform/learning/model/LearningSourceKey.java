package com.chaoxing.aicore.platform.learning.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSourceKey implements Parcelable {
    public static final Parcelable.Creator<LearningSourceKey> CREATOR = new C5842a();
    private String dataSourcekey;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.model.LearningSourceKey$a */
    public class C5842a implements Parcelable.Creator<LearningSourceKey> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LearningSourceKey createFromParcel(Parcel in2) {
            return new LearningSourceKey(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LearningSourceKey[] newArray(int size) {
            return new LearningSourceKey[size];
        }
    }

    public LearningSourceKey() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LearningSourceKey(Parcel in2) {
        this.dataSourcekey = in2.readString();
    }

    public String getDataSourcekey() {
        return this.dataSourcekey;
    }

    public void setDataSourcekey(String dataSourcekey) {
        this.dataSourcekey = dataSourcekey;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.dataSourcekey);
    }
}
