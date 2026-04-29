package com.chaoxing.mobile.group;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.common.ImageObject;
import com.fanzhou.common.PreviewConfig;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicImage implements Parcelable {
    public static final Parcelable.Creator<TopicImage> CREATOR = new C13633a();
    public String code;
    private PreviewConfig config;
    private Uri fileUri;
    private int height;
    private ImageObject imageObject;
    private String imgUrl;
    private boolean isUploadOriginal;
    private int litHeight;
    private int litWidth;
    private String litimg;
    private String localPath;
    private int position;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicImage$a */
    public class C13633a implements Parcelable.Creator<TopicImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicImage createFromParcel(Parcel source) {
            return new TopicImage(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicImage[] newArray(int size) {
            return new TopicImage[size];
        }
    }

    public TopicImage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicImage(Parcel in2) {
        this.imgUrl = in2.readString();
        this.width = in2.readInt();
        this.height = in2.readInt();
        this.litimg = in2.readString();
        this.litHeight = in2.readInt();
        this.litWidth = in2.readInt();
        this.config = (PreviewConfig) in2.readParcelable(PreviewConfig.class.getClassLoader());
        this.position = in2.readInt();
        this.code = in2.readString();
        this.localPath = in2.readString();
        this.isUploadOriginal = in2.readByte() != 0;
        this.imageObject = (ImageObject) in2.readParcelable(ImageObject.class.getClassLoader());
        this.fileUri = (Uri) in2.readParcelable(Uri.class.getClassLoader());
    }

    public String getCode() {
        return this.code;
    }

    public PreviewConfig getConfig() {
        return this.config;
    }

    public Uri getFileUri() {
        return this.fileUri;
    }

    public int getHeight() {
        return this.height;
    }

    public ImageObject getImageObject() {
        return this.imageObject;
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

    public String getLocalPath() {
        return this.localPath;
    }

    public int getPosition() {
        return this.position;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isUploadOriginal() {
        return this.isUploadOriginal;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setConfig(PreviewConfig config) {
        this.config = config;
    }

    public void setFileUri(Uri fileUri) {
        this.fileUri = fileUri;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setImageObject(ImageObject imageObject) {
        this.imageObject = imageObject;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setLitHeight(int litHeight) {
        this.litHeight = litHeight;
    }

    public void setLitWidth(int litWidth) {
        this.litWidth = litWidth;
    }

    public void setLitimg(String litimg) {
        this.litimg = litimg;
    }

    public void setLocalPath(String localPath) {
        this.localPath = localPath;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setUploadOriginal(boolean uploadOriginal) {
        this.isUploadOriginal = uploadOriginal;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.imgUrl);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.litimg);
        parcel.writeInt(this.litHeight);
        parcel.writeInt(this.litWidth);
        parcel.writeParcelable(this.config, i11);
        parcel.writeInt(this.position);
        parcel.writeString(this.code);
        parcel.writeString(this.localPath);
        parcel.writeByte(this.isUploadOriginal ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.imageObject, i11);
        parcel.writeParcelable(this.fileUri, i11);
    }
}
