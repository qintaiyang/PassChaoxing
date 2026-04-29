package com.chaoxing.aicommon.provider.columns;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VideoColumns extends MediaColumns {
    public static final Parcelable.Creator<VideoColumns> CREATOR;
    public static final String[] PROJECTION;
    public static final String[] SIMPLE_PROJECTION;
    private static final int SIMPLE_VIDEO_COLUMNS_COUNT = 8;
    private static final int VIDEO_COLUMNS_COUNT = 11;
    private String album;
    private String artist;
    private long bookmark;
    private String category;
    private String description;
    private int height;
    private int is_private;
    private String language;
    private String resolution;
    private String tags;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.provider.columns.VideoColumns$a */
    public class C5655a implements Parcelable.Creator<VideoColumns> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoColumns createFromParcel(Parcel in2) {
            return new VideoColumns(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoColumns[] newArray(int size) {
            return new VideoColumns[size];
        }
    }

    public VideoColumns(Uri uri) {
        super(uri);
    }

    static {
        String[] strArr = MediaColumns.PROJECTION;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length + 11);
        PROJECTION = strArr2;
        strArr2[strArr.length] = "width";
        strArr2[strArr.length + 1] = "height";
        strArr2[strArr.length + 2] = "artist";
        strArr2[strArr.length + 3] = "album";
        strArr2[strArr.length + 4] = "resolution";
        strArr2[strArr.length + 5] = "description";
        strArr2[strArr.length + 6] = "isprivate";
        strArr2[strArr.length + 7] = "tags";
        strArr2[strArr.length + 8] = "category";
        strArr2[strArr.length + 9] = "language";
        strArr2[strArr.length + 10] = C41381a.f150568b;
        String[] strArr3 = MediaColumns.SIMPLE_PROJECTION;
        String[] strArr4 = (String[]) Arrays.copyOf(strArr3, strArr3.length + 8);
        SIMPLE_PROJECTION = strArr4;
        strArr4[strArr3.length] = "width";
        strArr4[strArr3.length + 1] = "height";
        strArr4[strArr3.length + 2] = "artist";
        strArr4[strArr3.length + 3] = "album";
        strArr4[strArr3.length + 4] = "description";
        strArr4[strArr3.length + 5] = "category";
        strArr4[strArr3.length + 6] = "language";
        strArr4[strArr3.length + 7] = C41381a.f150568b;
        CREATOR = new C5655a();
    }

    public VideoColumns(Parcel in2) {
        super(in2);
        this.width = in2.readInt();
        this.height = in2.readInt();
        this.artist = in2.readString();
        this.album = in2.readString();
        this.resolution = in2.readString();
        this.description = in2.readString();
        this.is_private = in2.readInt();
        this.tags = in2.readString();
        this.category = in2.readString();
        this.language = in2.readString();
        this.bookmark = in2.readLong();
    }

    public String getAlbum() {
        return this.album;
    }

    public String getArtist() {
        return this.artist;
    }

    public long getBookmark() {
        return this.bookmark;
    }

    public String getCategory() {
        return this.category;
    }

    public String getDescription() {
        return this.description;
    }

    public int getHeight() {
        return this.height;
    }

    public int getIs_private() {
        return this.is_private;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getResolution() {
        return this.resolution;
    }

    public String getTags() {
        return this.tags;
    }

    public int getWidth() {
        return this.width;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void setBookmark(long bookmark) {
        this.bookmark = bookmark;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setIs_private(int is_private) {
        this.is_private = is_private;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // com.chaoxing.aicommon.provider.columns.MediaColumns
    public String toString() {
        return super.toString() + " VideoColumns{width=" + this.width + ", height=" + this.height + ", artist='" + this.artist + "', album='" + this.album + "', resolution='" + this.resolution + "', description='" + this.description + "', is_private=" + this.is_private + ", tags='" + this.tags + "', category='" + this.category + "', language='" + this.language + "', bookmark=" + this.bookmark + '}';
    }

    @Override // com.chaoxing.aicommon.provider.columns.MediaColumns, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.chaoxing.aicommon.provider.columns.MediaColumns, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeString(this.artist);
        dest.writeString(this.album);
        dest.writeString(this.resolution);
        dest.writeString(this.description);
        dest.writeInt(this.is_private);
        dest.writeString(this.tags);
        dest.writeString(this.category);
        dest.writeString(this.language);
        dest.writeLong(this.bookmark);
    }
}
