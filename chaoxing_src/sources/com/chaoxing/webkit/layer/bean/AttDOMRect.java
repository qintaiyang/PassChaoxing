package com.chaoxing.webkit.layer.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttDOMRect implements Parcelable {
    public static final Parcelable.Creator<AttDOMRect> CREATOR = new C25057a();
    private int height;
    private int width;

    /* renamed from: x */
    private float f95532x;

    /* renamed from: y */
    private float f95533y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.bean.AttDOMRect$a */
    public class C25057a implements Parcelable.Creator<AttDOMRect> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttDOMRect createFromParcel(Parcel in2) {
            return new AttDOMRect(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttDOMRect[] newArray(int size) {
            return new AttDOMRect[size];
        }
    }

    public AttDOMRect(float x11, float y11, int width, int height) {
        this.f95532x = x11;
        this.f95533y = y11;
        this.width = width;
        this.height = height;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public float getX() {
        return this.f95532x;
    }

    public float getY() {
        return this.f95533y;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeFloat(this.f95532x);
        dest.writeFloat(this.f95533y);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
    }

    public AttDOMRect(Parcel in2) {
        this.f95532x = in2.readFloat();
        this.f95533y = in2.readFloat();
        this.width = in2.readInt();
        this.height = in2.readInt();
    }
}
