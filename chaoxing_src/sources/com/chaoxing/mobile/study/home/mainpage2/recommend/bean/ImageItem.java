package com.chaoxing.mobile.study.home.mainpage2.recommend.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImageItem implements Parcelable {
    public static final Parcelable.Creator<ImageItem> CREATOR = new C22469a();
    private Attachment attachment;
    private boolean isVideo;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.bean.ImageItem$a */
    public class C22469a implements Parcelable.Creator<ImageItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageItem createFromParcel(Parcel in2) {
            return new ImageItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImageItem[] newArray(int size) {
            return new ImageItem[size];
        }
    }

    private ImageItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImageItem(Parcel in2) {
        this.url = in2.readString();
        this.attachment = (Attachment) in2.readParcelable(Attachment.class.getClassLoader());
        this.isVideo = in2.readByte() != 0;
    }

    public static ImageItem newImage(String url) {
        ImageItem imageItem = new ImageItem();
        imageItem.url = url;
        return imageItem;
    }

    public static ImageItem newVideo(String url, Attachment attachment) {
        ImageItem imageItem = new ImageItem();
        imageItem.url = url;
        imageItem.attachment = attachment;
        imageItem.isVideo = true;
        return imageItem;
    }

    public Attachment getAttachment() {
        return this.attachment;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isVideo() {
        return this.isVideo;
    }

    public void setAttachment(Attachment attachment) {
        this.attachment = attachment;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setVideo(boolean video) {
        this.isVideo = video;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.url);
        parcel.writeParcelable(this.attachment, i11);
        parcel.writeByte(this.isVideo ? (byte) 1 : (byte) 0);
    }
}
