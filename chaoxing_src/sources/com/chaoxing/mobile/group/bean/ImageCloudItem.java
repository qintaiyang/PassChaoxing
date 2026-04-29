package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ImageCloudItem implements Parcelable {
    public static final Parcelable.Creator<ImageCloudItem> CREATOR = new C13694a();
    private String imageUrl;
    private boolean isSelected;
    private int position;
    private String thumbnails;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.ImageCloudItem$a */
    public class C13694a implements Parcelable.Creator<ImageCloudItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageCloudItem createFromParcel(Parcel source) {
            return new ImageCloudItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImageCloudItem[] newArray(int size) {
            return new ImageCloudItem[size];
        }
    }

    public ImageCloudItem() {
        this.isSelected = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public int getPosition() {
        return this.position;
    }

    public String getThumbnails() {
        return this.thumbnails;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public void setThumbnails(String pThumbnails) {
        this.thumbnails = pThumbnails;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.imageUrl);
        parcel.writeString(this.thumbnails);
        parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.position);
    }

    public ImageCloudItem(Parcel in2) {
        this.isSelected = false;
        this.imageUrl = in2.readString();
        this.thumbnails = in2.readString();
        this.isSelected = in2.readByte() != 0;
        this.position = in2.readInt();
    }

    public void readFromParcel(Parcel source) {
        boolean z11;
        this.imageUrl = source.readString();
        this.thumbnails = source.readString();
        if (source.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.isSelected = z11;
        this.position = source.readInt();
    }
}
