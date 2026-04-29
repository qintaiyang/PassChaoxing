package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RecommendSubscripData implements Parcelable {
    public static final Parcelable.Creator<RecommendSubscripData> CREATOR = new C20832a();
    private String mooc_courseId;
    private int subCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.RecommendSubscripData$a */
    public class C20832a implements Parcelable.Creator<RecommendSubscripData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendSubscripData createFromParcel(Parcel in2) {
            return new RecommendSubscripData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendSubscripData[] newArray(int size) {
            return new RecommendSubscripData[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMooc_courseId() {
        return this.mooc_courseId;
    }

    public int getSubCount() {
        return this.subCount;
    }

    public void setMooc_courseId(String mooc_courseId) {
        this.mooc_courseId = mooc_courseId;
    }

    public void setSubCount(int subCount) {
        this.subCount = subCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mooc_courseId);
        dest.writeInt(this.subCount);
    }

    public RecommendSubscripData(Parcel in2) {
        this.mooc_courseId = in2.readString();
        this.subCount = in2.readInt();
    }
}
