package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseWeightItem implements Parcelable {
    public static final Parcelable.Creator<CourseWeightItem> CREATOR = new C12287a();
    private FlagConfig flagConfig;
    private int itemType;
    private WeightItem weightItem;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.CourseWeightItem$a */
    public class C12287a implements Parcelable.Creator<CourseWeightItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseWeightItem createFromParcel(Parcel source) {
            return new CourseWeightItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseWeightItem[] newArray(int size) {
            return new CourseWeightItem[size];
        }
    }

    public CourseWeightItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseWeightItem(Parcel in2) {
        this.itemType = in2.readInt();
        this.flagConfig = (FlagConfig) in2.readParcelable(FlagConfig.class.getClassLoader());
        this.weightItem = (WeightItem) in2.readParcelable(WeightItem.class.getClassLoader());
    }

    public FlagConfig getFlagConfig() {
        return this.flagConfig;
    }

    public int getItemType() {
        return this.itemType;
    }

    public WeightItem getWeightItem() {
        return this.weightItem;
    }

    public void setFlagConfig(FlagConfig flagConfig) {
        this.flagConfig = flagConfig;
    }

    public void setItemType(int itemType) {
        this.itemType = itemType;
    }

    public void setWeightItem(WeightItem weightItem) {
        this.weightItem = weightItem;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.itemType);
        dest.writeParcelable(this.flagConfig, flags);
        dest.writeParcelable(this.weightItem, flags);
    }
}
