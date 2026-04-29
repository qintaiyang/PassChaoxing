package com.chaoxing.aicore.platform.learning.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningDislike implements Parcelable {
    public static final Parcelable.Creator<LearningDislike> CREATOR = new C5840a();
    private String dislikeReason;

    /* renamed from: id */
    private String f17128id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.model.LearningDislike$a */
    public class C5840a implements Parcelable.Creator<LearningDislike> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LearningDislike createFromParcel(Parcel in2) {
            return new LearningDislike(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LearningDislike[] newArray(int size) {
            return new LearningDislike[size];
        }
    }

    public LearningDislike() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LearningDislike(Parcel in2) {
        this.f17128id = in2.readString();
        this.dislikeReason = in2.readString();
    }

    public String getDislikeReason() {
        return this.dislikeReason;
    }

    public String getId() {
        return this.f17128id;
    }

    public void setDislikeReason(String dislikeReason) {
        this.dislikeReason = dislikeReason;
    }

    public void setId(String id2) {
        this.f17128id = id2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f17128id);
        dest.writeString(this.dislikeReason);
    }
}
