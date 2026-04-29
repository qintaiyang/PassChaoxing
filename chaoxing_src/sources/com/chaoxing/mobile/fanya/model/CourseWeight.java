package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseWeight implements Parcelable {
    public static final Parcelable.Creator<CourseWeight> CREATOR = new C12286a();
    private FlagConfig flagConfig;
    private List<WeightItem> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.CourseWeight$a */
    public class C12286a implements Parcelable.Creator<CourseWeight> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseWeight createFromParcel(Parcel source) {
            return new CourseWeight(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseWeight[] newArray(int size) {
            return new CourseWeight[size];
        }
    }

    public CourseWeight() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseWeight(Parcel in2) {
        this.flagConfig = (FlagConfig) in2.readParcelable(FlagConfig.class.getClassLoader());
        this.list = in2.createTypedArrayList(WeightItem.CREATOR);
    }

    public FlagConfig getFlagConfig() {
        return this.flagConfig;
    }

    public List<WeightItem> getList() {
        return this.list;
    }

    public void setFlagConfig(FlagConfig flagConfig) {
        this.flagConfig = flagConfig;
    }

    public void setList(List<WeightItem> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.flagConfig, flags);
        dest.writeTypedList(this.list);
    }
}
