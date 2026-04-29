package com.chaoxing.reader.epub;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "bookFont")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookFont implements Parcelable {
    public static final Parcelable.Creator<BookFont> CREATOR = new C23535a();
    private int breakPoint;
    private int downLoadState;
    private String downloadLink;
    private int fileSize;
    private String fontPath;

    /* renamed from: id */
    @PrimaryKey
    private int f87560id;
    private String image_2x;
    private String image_3x;
    private String name;
    private String objectId;
    private String suffix;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DownLoadState {
        Normal,
        DownLoading,
        Complete,
        CANCEL,
        PAUSE,
        Failed
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BookFont$a */
    public class C23535a implements Parcelable.Creator<BookFont> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BookFont createFromParcel(Parcel in2) {
            return new BookFont(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BookFont[] newArray(int size) {
            return new BookFont[size];
        }
    }

    public BookFont() {
        this.downLoadState = DownLoadState.Normal.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getBreakPoint() {
        return this.breakPoint;
    }

    public int getDownLoadState() {
        return this.downLoadState;
    }

    public String getDownloadLink() {
        return this.downloadLink;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    public String getFontPath() {
        return this.fontPath;
    }

    public int getId() {
        return this.f87560id;
    }

    public String getImage_2x() {
        return this.image_2x;
    }

    public String getImage_3x() {
        return this.image_3x;
    }

    public String getName() {
        return this.name;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public long getSize() {
        return this.fileSize;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public void setBreakPoint(int breakPoint) {
        this.breakPoint = breakPoint;
    }

    public void setDownLoadState(int downLoadState) {
        this.downLoadState = downLoadState;
    }

    public void setDownloadLink(String downloadLink) {
        this.downloadLink = downloadLink;
    }

    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    public void setFontPath(String fontPath) {
        this.fontPath = fontPath;
    }

    public void setId(int id2) {
        this.f87560id = id2;
    }

    public void setImage_2x(String image_2x) {
        this.image_2x = image_2x;
    }

    public void setImage_3x(String image_3x) {
        this.image_3x = image_3x;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setSize(int size) {
        this.fileSize = size;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.name);
        parcel.writeString(this.downloadLink);
        parcel.writeInt(this.fileSize);
        parcel.writeInt(this.f87560id);
        parcel.writeString(this.objectId);
        parcel.writeString(this.suffix);
        parcel.writeString(this.image_2x);
        parcel.writeString(this.image_3x);
        parcel.writeInt(this.downLoadState);
        parcel.writeInt(this.breakPoint);
        parcel.writeString(this.fontPath);
    }

    public BookFont(Parcel in2) {
        this.downLoadState = DownLoadState.Normal.ordinal();
        this.name = in2.readString();
        this.downloadLink = in2.readString();
        this.fileSize = in2.readInt();
        this.f87560id = in2.readInt();
        this.objectId = in2.readString();
        this.suffix = in2.readString();
        this.image_2x = in2.readString();
        this.image_3x = in2.readString();
        this.downLoadState = in2.readInt();
        this.breakPoint = in2.readInt();
        this.fontPath = in2.readString();
    }
}
