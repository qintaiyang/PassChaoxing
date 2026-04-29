package com.chaoxing.ocr.core.bean;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImageOcrItem implements Parcelable {
    public static final Parcelable.Creator<ImageOcrItem> CREATOR = new C23444a();
    private Rect location;
    private String polygon;
    private String text;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.core.bean.ImageOcrItem$a */
    public class C23444a implements Parcelable.Creator<ImageOcrItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageOcrItem createFromParcel(Parcel parcel) {
            return new ImageOcrItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImageOcrItem[] newArray(int i11) {
            return new ImageOcrItem[i11];
        }
    }

    public ImageOcrItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImageOcrItem(Parcel parcel) {
        this.polygon = parcel.readString();
        this.text = parcel.readString();
        this.location = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
    }

    public Rect getLocation() {
        return this.location;
    }

    public String getPolygon() {
        return this.polygon;
    }

    public String getText() {
        return this.text;
    }

    public void setLocation(Rect rect) {
        this.location = rect;
    }

    public void setPolygon(String str) {
        this.polygon = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.polygon);
        parcel.writeString(this.text);
        parcel.writeParcelable(this.location, i11);
    }
}
