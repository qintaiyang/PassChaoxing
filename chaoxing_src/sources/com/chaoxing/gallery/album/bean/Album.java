package com.chaoxing.gallery.album.bean;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.gallery.data.MediaMineType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Album implements Parcelable {
    public static final Parcelable.Creator<Album> CREATOR = new C7464a();
    private long compressSize;
    private long dateTaken;
    private long duration;
    private int height;

    /* renamed from: id */
    private String f23677id;
    private transient boolean isSelected;
    private MediaMineType mediaMineType;
    private String parentId;
    private String parentName;
    private transient int selectedNum;
    private long size;
    private Uri uri;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.bean.Album$a */
    public class C7464a implements Parcelable.Creator<Album> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Album createFromParcel(Parcel parcel) {
            return new Album(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Album[] newArray(int i11) {
            return new Album[i11];
        }
    }

    public Album(String str) {
        this.f23677id = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCompressSize() {
        return this.compressSize;
    }

    public long getDateTaken() {
        return this.dateTaken;
    }

    public long getDuration() {
        return this.duration;
    }

    public int getHeight() {
        return this.height;
    }

    public String getId() {
        return this.f23677id;
    }

    public MediaMineType getMediaMineType() {
        return this.mediaMineType;
    }

    public String getParentId() {
        return this.parentId;
    }

    public String getParentName() {
        return this.parentName;
    }

    public int getSelectedNum() {
        return this.selectedNum;
    }

    public long getSize() {
        return this.size;
    }

    public Uri getUri() {
        return this.uri;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setCompressSize(long j11) {
        this.compressSize = j11;
    }

    public void setDateTaken(long j11) {
        this.dateTaken = j11;
    }

    public void setDuration(long j11) {
        this.duration = j11;
    }

    public void setHeight(int i11) {
        this.height = i11;
    }

    public void setMediaMineType(MediaMineType mediaMineType) {
        this.mediaMineType = mediaMineType;
    }

    public void setParentId(String str) {
        this.parentId = str;
    }

    public void setParentName(String str) {
        this.parentName = str;
    }

    public void setSelected(boolean z11) {
        this.isSelected = z11;
    }

    public void setSelectedNum(int i11) {
        this.selectedNum = i11;
    }

    public void setSize(long j11) {
        this.size = j11;
    }

    public void setUri(Uri uri) {
        this.uri = uri;
    }

    public void setWidth(int i11) {
        this.width = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f23677id);
        parcel.writeParcelable(this.mediaMineType, i11);
        parcel.writeParcelable(this.uri, i11);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeLong(this.size);
        parcel.writeLong(this.dateTaken);
        parcel.writeLong(this.duration);
        parcel.writeLong(this.compressSize);
        parcel.writeString(this.parentId);
        parcel.writeString(this.parentName);
    }

    public Album(Parcel parcel) {
        this.f23677id = parcel.readString();
        this.mediaMineType = (MediaMineType) parcel.readParcelable(MediaMineType.class.getClassLoader());
        this.uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.size = parcel.readLong();
        this.dateTaken = parcel.readLong();
        this.duration = parcel.readLong();
        this.compressSize = parcel.readLong();
        this.parentId = parcel.readString();
        this.parentName = parcel.readString();
    }
}
