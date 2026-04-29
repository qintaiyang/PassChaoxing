package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupImage implements Parcelable {
    public static final Parcelable.Creator<GroupImage> CREATOR = new C13521a();
    private int height;
    private String imgUrl;
    private int litHeight;
    private int litWidth;
    private String litimg;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupImage$a */
    public class C13521a implements Parcelable.Creator<GroupImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupImage createFromParcel(Parcel source) {
            return new GroupImage(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupImage[] newArray(int size) {
            return new GroupImage[size];
        }
    }

    public GroupImage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupImage(Parcel source) {
        this.imgUrl = source.readString();
        this.width = source.readInt();
        this.height = source.readInt();
        this.litimg = source.readString();
        this.litWidth = source.readInt();
        this.litHeight = source.readInt();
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

    public void setHeight(int height) {
        this.height = height;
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

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.imgUrl);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeString(this.litimg);
        dest.writeInt(this.litWidth);
        dest.writeInt(this.litHeight);
    }
}
