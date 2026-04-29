package com.chaoxing.aicommon.provider.columns;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ImageColumns extends MediaColumns {
    public static final Parcelable.Creator<ImageColumns> CREATOR;
    private static final int IMAGE_COLUMNS_COUNT = 4;
    public static final String[] PROJECTION;
    private String description;
    private int height;
    private int isprivate;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.provider.columns.ImageColumns$a */
    public class C5653a implements Parcelable.Creator<ImageColumns> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageColumns createFromParcel(Parcel in2) {
            return new ImageColumns(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImageColumns[] newArray(int size) {
            return new ImageColumns[size];
        }
    }

    public ImageColumns(Uri uri) {
        super(uri);
    }

    static {
        String[] strArr = MediaColumns.PROJECTION;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length + 4);
        PROJECTION = strArr2;
        strArr2[strArr.length] = "width";
        strArr2[strArr.length + 1] = "height";
        strArr2[strArr.length + 2] = "description";
        strArr2[strArr.length + 3] = "isprivate";
        CREATOR = new C5653a();
    }

    public ImageColumns(Parcel in2) {
        super(in2);
        this.width = in2.readInt();
        this.height = in2.readInt();
        this.description = in2.readString();
        this.isprivate = in2.readInt();
    }

    public String getDescription() {
        return this.description;
    }

    public int getHeight() {
        return this.height;
    }

    public int getIsprivate() {
        return this.isprivate;
    }

    public int getWidth() {
        return this.width;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setIsprivate(int isprivate) {
        this.isprivate = isprivate;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // com.chaoxing.aicommon.provider.columns.MediaColumns
    public String toString() {
        return super.toString() + " ImageColumns{width=" + this.width + ", height=" + this.height + ", description='" + this.description + "', isprivate=" + this.isprivate + '}';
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
        dest.writeString(this.description);
        dest.writeInt(this.isprivate);
    }
}
