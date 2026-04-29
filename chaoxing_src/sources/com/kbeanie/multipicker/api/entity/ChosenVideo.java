package com.kbeanie.multipicker.api.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ChosenVideo extends ChosenFile {
    public static final Parcelable.Creator<ChosenVideo> CREATOR = new C28195a();
    private long duration;
    private int height;
    private int orientation;
    private String previewImage;
    private String previewThumbnail;
    private String previewThumbnailSmall;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.kbeanie.multipicker.api.entity.ChosenVideo$a */
    public static class C28195a implements Parcelable.Creator<ChosenVideo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChosenVideo createFromParcel(Parcel parcel) {
            return new ChosenVideo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChosenVideo[] newArray(int i11) {
            return new ChosenVideo[i11];
        }
    }

    public ChosenVideo() {
    }

    public ChosenVideo(Parcel parcel) {
        super(parcel);
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.duration = parcel.readLong();
        this.previewImage = parcel.readString();
        this.previewThumbnail = parcel.readString();
        this.previewThumbnailSmall = parcel.readString();
        this.orientation = parcel.readInt();
    }

    public long getDuration() {
        return this.duration;
    }

    public int getHeight() {
        return this.height;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public String getOrientationName() {
        return this.orientation + " Deg";
    }

    public String getPreviewImage() {
        return this.previewImage;
    }

    public String getPreviewThumbnail() {
        return this.previewThumbnail;
    }

    public String getPreviewThumbnailSmall() {
        return this.previewThumbnailSmall;
    }

    public int getWidth() {
        return this.width;
    }

    public void setDuration(long j11) {
        this.duration = j11;
    }

    public void setHeight(int i11) {
        this.height = i11;
    }

    public void setOrientation(int i11) {
        this.orientation = i11;
    }

    public void setPreviewImage(String str) {
        this.previewImage = str;
    }

    public void setPreviewThumbnail(String str) {
        this.previewThumbnail = str;
    }

    public void setPreviewThumbnailSmall(String str) {
        this.previewThumbnailSmall = str;
    }

    public void setWidth(int i11) {
        this.width = i11;
    }

    @Override // com.kbeanie.multipicker.api.entity.ChosenFile, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeLong(this.duration);
        parcel.writeString(this.previewImage);
        parcel.writeString(this.previewThumbnail);
        parcel.writeString(this.previewThumbnailSmall);
        parcel.writeInt(this.orientation);
    }
}
