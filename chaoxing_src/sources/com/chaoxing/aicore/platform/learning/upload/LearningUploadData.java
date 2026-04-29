package com.chaoxing.aicore.platform.learning.upload;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningUploadData implements Parcelable {
    public static final Parcelable.Creator<LearningUploadData> CREATOR = new C5851a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.upload.LearningUploadData$a */
    public class C5851a implements Parcelable.Creator<LearningUploadData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LearningUploadData createFromParcel(Parcel in2) {
            return new LearningUploadData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LearningUploadData[] newArray(int size) {
            return new LearningUploadData[size];
        }
    }

    public LearningUploadData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LearningUploadData(Parcel in2) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
    }
}
