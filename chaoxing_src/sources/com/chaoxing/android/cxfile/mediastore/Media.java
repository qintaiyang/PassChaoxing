package com.chaoxing.android.cxfile.mediastore;

import android.content.ContentUris;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Media implements Parcelable {
    public static final Parcelable.Creator<Media> CREATOR = new C6294a();
    private String album;
    private String artist;
    private String author;
    private int bitrate;
    private String composer;
    private String data;
    private long dateAdded;
    private long dateExpires;
    private long dateModified;
    private long dateTaken;
    private String displayName;
    private long duration;
    private String genre;
    private int height;

    /* renamed from: id */
    private long f19359id;
    private int isDownload;
    private int isDrm;
    private int isPending;
    private int isTrashed;
    private String mimeType;
    private int orientation;
    private String ownerPackageName;
    private String relativePath;
    private String resolution;
    private long size;
    private String title;
    private String volumeName;
    private int width;
    private int year;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.mediastore.Media$a */
    public class C6294a implements Parcelable.Creator<Media> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Media createFromParcel(Parcel parcel) {
            return new Media(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Media[] newArray(int i11) {
            return new Media[i11];
        }
    }

    public Media() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Media(Parcel parcel) {
        this.f19359id = parcel.readLong();
        this.data = parcel.readString();
        this.size = parcel.readLong();
        this.displayName = parcel.readString();
        this.dateAdded = parcel.readLong();
        this.dateModified = parcel.readLong();
        this.dateTaken = parcel.readLong();
        this.mimeType = parcel.readString();
        this.isDrm = parcel.readInt();
        this.isPending = parcel.readInt();
        this.isTrashed = parcel.readInt();
        this.dateExpires = parcel.readLong();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.resolution = parcel.readString();
        this.ownerPackageName = parcel.readString();
        this.volumeName = parcel.readString();
        this.relativePath = parcel.readString();
        this.orientation = parcel.readInt();
        this.isDownload = parcel.readInt();
        this.album = parcel.readString();
        this.artist = parcel.readString();
        this.author = parcel.readString();
        this.composer = parcel.readString();
        this.genre = parcel.readString();
        this.title = parcel.readString();
        this.year = parcel.readInt();
        this.duration = parcel.readLong();
        this.bitrate = parcel.readInt();
    }

    public String getAlbum() {
        return this.album;
    }

    public String getArtist() {
        return this.artist;
    }

    public String getAuthor() {
        return this.author;
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public String getComposer() {
        return this.composer;
    }

    public String getData() {
        return this.data;
    }

    public long getDateAdded() {
        return this.dateAdded;
    }

    public long getDateExpires() {
        return this.dateExpires;
    }

    public long getDateModified() {
        return this.dateModified;
    }

    public long getDateTaken() {
        return this.dateTaken;
    }

    public String getDisplayName() {
        int iLastIndexOf;
        String strSubstring = this.displayName;
        if (strSubstring != null) {
            return strSubstring;
        }
        String str = this.data;
        if (str != null && (iLastIndexOf = str.lastIndexOf(File.separator)) != -1) {
            strSubstring = this.data.substring(iLastIndexOf + 1);
        }
        return strSubstring != null ? strSubstring : "";
    }

    public long getDuration() {
        return this.duration;
    }

    public String getGenre() {
        return this.genre;
    }

    public int getHeight() {
        return this.height;
    }

    public long getId() {
        return this.f19359id;
    }

    public int getIsDownload() {
        return this.isDownload;
    }

    public int getIsDrm() {
        return this.isDrm;
    }

    public int getIsPending() {
        return this.isPending;
    }

    public int getIsTrashed() {
        return this.isTrashed;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public String getOwnerPackageName() {
        return this.ownerPackageName;
    }

    public String getRelativePath() {
        return this.relativePath;
    }

    public String getResolution() {
        return this.resolution;
    }

    public long getSize() {
        return this.size;
    }

    public String getTitle() {
        return this.title;
    }

    public String getVolumeName() {
        return this.volumeName;
    }

    public int getWidth() {
        return this.width;
    }

    public int getYear() {
        return this.year;
    }

    public void setAlbum(String str) {
        this.album = str;
    }

    public void setArtist(String str) {
        this.artist = str;
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public void setBitrate(int i11) {
        this.bitrate = i11;
    }

    public void setComposer(String str) {
        this.composer = str;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setDateAdded(long j11) {
        this.dateAdded = j11;
    }

    public void setDateExpires(long j11) {
        this.dateExpires = j11;
    }

    public void setDateModified(long j11) {
        this.dateModified = j11;
    }

    public void setDateTaken(long j11) {
        this.dateTaken = j11;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setDuration(long j11) {
        this.duration = j11;
    }

    public void setGenre(String str) {
        this.genre = str;
    }

    public void setHeight(int i11) {
        this.height = i11;
    }

    public void setId(long j11) {
        this.f19359id = j11;
    }

    public void setIsDownload(int i11) {
        this.isDownload = i11;
    }

    public void setIsDrm(int i11) {
        this.isDrm = i11;
    }

    public void setIsPending(int i11) {
        this.isPending = i11;
    }

    public void setIsTrashed(int i11) {
        this.isTrashed = i11;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public void setOrientation(int i11) {
        this.orientation = i11;
    }

    public void setOwnerPackageName(String str) {
        this.ownerPackageName = str;
    }

    public void setRelativePath(String str) {
        this.relativePath = str;
    }

    public void setResolution(String str) {
        this.resolution = str;
    }

    public void setSize(long j11) {
        this.size = j11;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVolumeName(String str) {
        this.volumeName = str;
    }

    public void setWidth(int i11) {
        this.width = i11;
    }

    public void setYear(int i11) {
        this.year = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.f19359id);
        parcel.writeString(this.data);
        parcel.writeLong(this.size);
        parcel.writeString(this.displayName);
        parcel.writeLong(this.dateAdded);
        parcel.writeLong(this.dateModified);
        parcel.writeLong(this.dateTaken);
        parcel.writeString(this.mimeType);
        parcel.writeInt(this.isDrm);
        parcel.writeInt(this.isPending);
        parcel.writeInt(this.isTrashed);
        parcel.writeLong(this.dateExpires);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.resolution);
        parcel.writeString(this.ownerPackageName);
        parcel.writeString(this.volumeName);
        parcel.writeString(this.relativePath);
        parcel.writeInt(this.orientation);
        parcel.writeInt(this.isDownload);
        parcel.writeString(this.album);
        parcel.writeString(this.artist);
        parcel.writeString(this.author);
        parcel.writeString(this.composer);
        parcel.writeString(this.genre);
        parcel.writeString(this.title);
        parcel.writeInt(this.year);
        parcel.writeLong(this.duration);
        parcel.writeInt(this.bitrate);
    }

    @NonNull
    public Uri toUri() {
        String volumeName = getVolumeName();
        if (volumeName == null) {
            volumeName = "external";
        }
        if (this instanceof Image) {
            if (Build.VERSION.SDK_INT >= 30) {
                return MediaStore.Images.Media.getContentUri(volumeName, getId());
            }
            return ContentUris.withAppendedId(MediaStore.Images.Media.getContentUri(volumeName), getId());
        }
        if (this instanceof Video) {
            if (Build.VERSION.SDK_INT >= 30) {
                return MediaStore.Video.Media.getContentUri(volumeName, getId());
            }
            return ContentUris.withAppendedId(MediaStore.Video.Media.getContentUri(volumeName), getId());
        }
        if (this instanceof Audio) {
            if (Build.VERSION.SDK_INT >= 30) {
                return MediaStore.Audio.Media.getContentUri(volumeName, getId());
            }
            return ContentUris.withAppendedId(MediaStore.Audio.Media.getContentUri(volumeName), getId());
        }
        if (this instanceof MFile) {
            return MediaStore.Files.getContentUri(volumeName, getId());
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29 && (this instanceof Download)) {
            if (i11 >= 30) {
                return MediaStore.Downloads.getContentUri(volumeName, getId());
            }
            return ContentUris.withAppendedId(MediaStore.Downloads.getContentUri(volumeName), getId());
        }
        throw new IllegalArgumentException();
    }
}
