package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class WeightItem implements Parcelable {
    public static final Parcelable.Creator<WeightItem> CREATOR = new C12304a();
    private List<Config> config;
    private Proportion proportion;
    private int showTipIcon;
    private String subtitle;
    private String tips;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.WeightItem$a */
    public class C12304a implements Parcelable.Creator<WeightItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeightItem createFromParcel(Parcel in2) {
            return new WeightItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WeightItem[] newArray(int size) {
            return new WeightItem[size];
        }
    }

    public WeightItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WeightItem(Parcel in2) {
        this.proportion = (Proportion) in2.readParcelable(Proportion.class.getClassLoader());
        this.subtitle = in2.readString();
        this.title = in2.readString();
        this.config = in2.createTypedArrayList(Config.CREATOR);
        this.showTipIcon = in2.readInt();
        this.tips = in2.readString();
    }

    public List<Config> getConfig() {
        return this.config;
    }

    public Proportion getProportion() {
        return this.proportion;
    }

    public int getShowTipIcon() {
        return this.showTipIcon;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTips() {
        return this.tips;
    }

    public String getTitle() {
        return this.title;
    }

    public void setConfig(List<Config> config) {
        this.config = config;
    }

    public void setProportion(Proportion proportion) {
        this.proportion = proportion;
    }

    public void setShowTipIcon(int showTipIcon) {
        this.showTipIcon = showTipIcon;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public void setTips(String tips) {
        this.tips = tips;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.proportion, flags);
        dest.writeString(this.subtitle);
        dest.writeString(this.title);
        dest.writeTypedList(this.config);
        dest.writeInt(this.showTipIcon);
        dest.writeString(this.tips);
    }
}
