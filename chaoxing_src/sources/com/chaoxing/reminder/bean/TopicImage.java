package com.chaoxing.reminder.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TopicImage implements Parcelable {
    public static final Parcelable.Creator<TopicImage> CREATOR = new C23972a();
    private int height;
    private String imgUrl;
    private int litHeight;
    private int litWidth;
    private String litimg;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.bean.TopicImage$a */
    public class C23972a implements Parcelable.Creator<TopicImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicImage createFromParcel(Parcel parcel) {
            return new TopicImage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicImage[] newArray(int i11) {
            return new TopicImage[i11];
        }
    }

    public TopicImage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicImage(Parcel parcel) {
        this.imgUrl = parcel.readString();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.litimg = parcel.readString();
        this.litWidth = parcel.readInt();
        this.litHeight = parcel.readInt();
    }

    public int getHeight() {
        return this.height;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public int getLitHeight() {
        return this.litHeight;
    }

    public int getLitWidth() {
        return this.litWidth;
    }

    public String getLitimg() {
        return this.litimg;
    }

    public int getWidth() {
        return this.width;
    }

    public void setHeight(int i11) {
        this.height = i11;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public void setLitHeight(int i11) {
        this.litHeight = i11;
    }

    public void setLitWidth(int i11) {
        this.litWidth = i11;
    }

    public void setLitimg(String str) {
        this.litimg = str;
    }

    public void setWidth(int i11) {
        this.width = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.imgUrl);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.litimg);
        parcel.writeInt(this.litWidth);
        parcel.writeInt(this.litHeight);
    }
}
