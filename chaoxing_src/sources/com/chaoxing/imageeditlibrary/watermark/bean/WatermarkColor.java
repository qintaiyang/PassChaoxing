package com.chaoxing.imageeditlibrary.watermark.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkColor implements Parcelable {
    public static final Parcelable.Creator<WatermarkColor> CREATOR = new C7579a();
    private String color;
    private boolean isSelected;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.bean.WatermarkColor$a */
    public class C7579a implements Parcelable.Creator<WatermarkColor> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WatermarkColor createFromParcel(Parcel parcel) {
            return new WatermarkColor(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WatermarkColor[] newArray(int i11) {
            return new WatermarkColor[i11];
        }
    }

    public WatermarkColor(String str) {
        this.color = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getColor() {
        return this.color;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setColor(String str) {
        this.color = str;
    }

    public void setSelected(boolean z11) {
        this.isSelected = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.color);
        parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
    }

    public WatermarkColor(Parcel parcel) {
        this.color = parcel.readString();
        this.isSelected = parcel.readByte() != 0;
    }
}
