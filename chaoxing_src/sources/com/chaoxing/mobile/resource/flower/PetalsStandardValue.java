package com.chaoxing.mobile.resource.flower;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PetalsStandardValue implements Parcelable {
    public static final Parcelable.Creator<PetalsStandardValue> CREATOR = new C21100a();
    private List<PetalStandardValueItem> flower;
    private int loadResult;
    private int version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.PetalsStandardValue$a */
    public class C21100a implements Parcelable.Creator<PetalsStandardValue> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PetalsStandardValue createFromParcel(Parcel in2) {
            return new PetalsStandardValue(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PetalsStandardValue[] newArray(int size) {
            return new PetalsStandardValue[size];
        }
    }

    public PetalsStandardValue() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PetalsStandardValue(Parcel in2) {
        this.flower = in2.createTypedArrayList(PetalStandardValueItem.CREATOR);
        this.loadResult = in2.readInt();
        this.version = in2.readInt();
    }

    public List<PetalStandardValueItem> getFlower() {
        return this.flower;
    }

    public int getLoadResult() {
        return this.loadResult;
    }

    public int getVersion() {
        return this.version;
    }

    public void setFlower(List<PetalStandardValueItem> flower) {
        this.flower = flower;
    }

    public void setLoadResult(int loadResult) {
        this.loadResult = loadResult;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.flower);
        dest.writeInt(this.loadResult);
        dest.writeInt(this.version);
    }
}
