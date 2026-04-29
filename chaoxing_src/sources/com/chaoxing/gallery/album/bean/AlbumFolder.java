package com.chaoxing.gallery.album.bean;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumFolder implements Parcelable {
    public static final Parcelable.Creator<AlbumFolder> CREATOR = new C7465a();
    private int albumCount;
    private List<Album> albumList;
    private String bucketId;
    private String bucketName;
    private transient boolean isSelected;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.bean.AlbumFolder$a */
    public class C7465a implements Parcelable.Creator<AlbumFolder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AlbumFolder createFromParcel(Parcel parcel) {
            return new AlbumFolder(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AlbumFolder[] newArray(int i11) {
            return new AlbumFolder[i11];
        }
    }

    public AlbumFolder(String str) {
        this.bucketId = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAlbumCount() {
        return this.albumCount;
    }

    public List<Album> getAlbumList() {
        return this.albumList;
    }

    public String getBucketId() {
        return this.bucketId;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public Uri getCoverUri() {
        List<Album> list = this.albumList;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.albumList.get(0).getUri();
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setAlbumCount(int i11) {
        this.albumCount = i11;
    }

    public void setAlbumList(List<Album> list) {
        this.albumList = list;
    }

    public void setBucketName(String str) {
        this.bucketName = str;
    }

    public void setSelected(boolean z11) {
        this.isSelected = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.bucketId);
        parcel.writeString(this.bucketName);
        parcel.writeInt(this.albumCount);
        parcel.writeTypedList(this.albumList);
    }

    public AlbumFolder(Parcel parcel) {
        this.bucketId = parcel.readString();
        this.bucketName = parcel.readString();
        this.albumCount = parcel.readInt();
        this.albumList = parcel.createTypedArrayList(Album.CREATOR);
    }
}
