package com.chaoxing.mobile.course.bean;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DiscussImage implements Parcelable {
    public static final Parcelable.Creator<DiscussImage> CREATOR = new C11543a();
    private int height;
    private String imageUrl;
    private String objectid;
    private String resid;
    private int selectType;
    private int size;
    private Uri uri;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.DiscussImage$a */
    public class C11543a implements Parcelable.Creator<DiscussImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DiscussImage createFromParcel(Parcel in2) {
            return new DiscussImage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DiscussImage[] newArray(int size) {
            return new DiscussImage[size];
        }
    }

    public DiscussImage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DiscussImage(Parcel in2) {
        this.objectid = in2.readString();
        this.imageUrl = in2.readString();
        this.size = in2.readInt();
        this.width = in2.readInt();
        this.height = in2.readInt();
        this.resid = in2.readString();
        this.uri = (Uri) in2.readParcelable(Uri.class.getClassLoader());
        this.selectType = in2.readInt();
    }

    public int getHeight() {
        return this.height;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getObjectid() {
        return this.objectid;
    }

    public String getResid() {
        return this.resid;
    }

    public int getSelectType() {
        return this.selectType;
    }

    public int getSize() {
        return this.size;
    }

    public Uri getUri() {
        return this.uri;
    }

    public int getWidth() {
        return this.width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setObjectid(String objectid) {
        this.objectid = objectid;
    }

    public void setResid(String resid) {
        this.resid = resid;
    }

    public void setSelectType(int selectType) {
        this.selectType = selectType;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public void setUri(Uri uri) {
        this.uri = uri;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.objectid);
        dest.writeString(this.imageUrl);
        dest.writeInt(this.size);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeString(this.resid);
        dest.writeParcelable(this.uri, flags);
        dest.writeInt(this.selectType);
    }
}
