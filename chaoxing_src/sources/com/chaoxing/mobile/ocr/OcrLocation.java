package com.chaoxing.mobile.ocr;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OcrLocation implements Parcelable {
    public static final Parcelable.Creator<OcrLocation> CREATOR = new C19753a();
    private int height;
    private int left;

    /* renamed from: top, reason: collision with root package name */
    private int f152692top;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocr.OcrLocation$a */
    public class C19753a implements Parcelable.Creator<OcrLocation> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OcrLocation createFromParcel(Parcel in2) {
            return new OcrLocation(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OcrLocation[] newArray(int size) {
            return new OcrLocation[size];
        }
    }

    public OcrLocation() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OcrLocation(Parcel in2) {
        this.width = in2.readInt();
        this.f152692top = in2.readInt();
        this.left = in2.readInt();
        this.height = in2.readInt();
    }

    public int getHeight() {
        return this.height;
    }

    public int getLeft() {
        return this.left;
    }

    public int getTop() {
        return this.f152692top;
    }

    public int getWidth() {
        return this.width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setLeft(int left) {
        this.left = left;
    }

    public void setTop(int top2) {
        this.f152692top = top2;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.width);
        dest.writeInt(this.f152692top);
        dest.writeInt(this.left);
        dest.writeInt(this.height);
    }
}
