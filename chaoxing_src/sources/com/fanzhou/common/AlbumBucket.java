package com.fanzhou.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AlbumBucket implements Parcelable {
    public static final Parcelable.Creator<AlbumBucket> CREATOR = new C25806a();
    private String bucketId;
    private String bucketName;
    private int count;
    private List<AlbumItem> imageList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.common.AlbumBucket$a */
    public class C25806a implements Parcelable.Creator<AlbumBucket> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AlbumBucket createFromParcel(Parcel in2) {
            return new AlbumBucket(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AlbumBucket[] newArray(int size) {
            return new AlbumBucket[size];
        }
    }

    public AlbumBucket() {
        this.count = 0;
        this.imageList = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBucketId() {
        return this.bucketId;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public int getCount() {
        return this.count;
    }

    public List<AlbumItem> getImageList() {
        return this.imageList;
    }

    public void setBucketId(String bucketId) {
        this.bucketId = bucketId;
    }

    public void setBucketName(String bucketName) {
        this.bucketName = bucketName;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setImageList(List<AlbumItem> imageList) {
        if (imageList == null) {
            imageList = new ArrayList<>();
        }
        this.imageList = imageList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.bucketId);
        dest.writeInt(this.count);
        dest.writeString(this.bucketName);
        dest.writeTypedList(this.imageList);
    }

    public AlbumBucket(Parcel in2) {
        this.count = 0;
        this.imageList = new ArrayList();
        this.bucketId = in2.readString();
        this.count = in2.readInt();
        this.bucketName = in2.readString();
        this.imageList = in2.createTypedArrayList(AlbumItem.CREATOR);
    }
}
