package com.chaoxing.mobile.resource.flower;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PetalStandardValueItem implements Parcelable {
    public static final Parcelable.Creator<PetalStandardValueItem> CREATOR = new C21099a();
    private int evalue;
    private int flowerType;
    private int percentage;
    private int petals;
    private int stage;
    private int svalue;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.PetalStandardValueItem$a */
    public class C21099a implements Parcelable.Creator<PetalStandardValueItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PetalStandardValueItem createFromParcel(Parcel in2) {
            return new PetalStandardValueItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PetalStandardValueItem[] newArray(int size) {
            return new PetalStandardValueItem[size];
        }
    }

    public PetalStandardValueItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PetalStandardValueItem(Parcel in2) {
        this.flowerType = in2.readInt();
        this.svalue = in2.readInt();
        this.evalue = in2.readInt();
        this.percentage = in2.readInt();
        this.petals = in2.readInt();
        this.stage = in2.readInt();
    }

    public int getEvalue() {
        return this.evalue;
    }

    public int getFlowerType() {
        return this.flowerType;
    }

    public int getPercentage() {
        return this.percentage;
    }

    public int getPetals() {
        return this.petals;
    }

    public int getStage() {
        return this.stage;
    }

    public int getSvalue() {
        return this.svalue;
    }

    public void setEvalue(int evalue) {
        this.evalue = evalue;
    }

    public void setFlowerType(int flowerType) {
        this.flowerType = flowerType;
    }

    public void setPercentage(int percentage) {
        this.percentage = percentage;
    }

    public void setPetals(int petals) {
        this.petals = petals;
    }

    public void setStage(int stage) {
        this.stage = stage;
    }

    public void setSvalue(int svalue) {
        this.svalue = svalue;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.flowerType);
        dest.writeInt(this.svalue);
        dest.writeInt(this.evalue);
        dest.writeInt(this.percentage);
        dest.writeInt(this.petals);
        dest.writeInt(this.stage);
    }
}
