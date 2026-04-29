package com.chaoxing.mobile.group;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ImageSrc implements Parcelable {
    public static final Parcelable.Creator<ImageSrc> CREATOR = new C13537a();
    private Bitmap image;
    private int resouceId;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ImageSrc$a */
    public class C13537a implements Parcelable.Creator<ImageSrc> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageSrc createFromParcel(Parcel source) {
            return new ImageSrc(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImageSrc[] newArray(int size) {
            return new ImageSrc[size];
        }
    }

    public ImageSrc() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImageSrc(Parcel in2) {
        this.url = in2.readString();
        this.resouceId = in2.readInt();
        this.image = (Bitmap) in2.readParcelable(Bitmap.class.getClassLoader());
    }

    public Bitmap getImage() {
        return this.image;
    }

    public int getResouceId() {
        return this.resouceId;
    }

    public String getUrl() {
        return this.url;
    }

    public void setImage(Bitmap image) {
        this.image = image;
    }

    public void setResouceId(int resouceId) {
        this.resouceId = resouceId;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.url);
        dest.writeInt(this.resouceId);
        dest.writeParcelable(this.image, flags);
    }
}
