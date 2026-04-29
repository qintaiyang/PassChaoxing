package com.chaoxing.aicommon.provider.columns;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FileColumns extends MediaColumns {
    public static final Parcelable.Creator<FileColumns> CREATOR;
    private static final int FILE_COLUMNS_COUNT = 2;
    public static final String[] PROJECTION;
    private int media_type;
    private int parent;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.provider.columns.FileColumns$a */
    public class C5652a implements Parcelable.Creator<FileColumns> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FileColumns createFromParcel(Parcel in2) {
            return new FileColumns(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FileColumns[] newArray(int size) {
            return new FileColumns[size];
        }
    }

    public FileColumns(Uri uri) {
        super(uri);
    }

    static {
        String[] strArr = MediaColumns.PROJECTION;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length + 2);
        PROJECTION = strArr2;
        strArr2[strArr.length] = "parent";
        strArr2[strArr.length + 1] = C39569b.a.f143591d;
        CREATOR = new C5652a();
    }

    public FileColumns(Parcel in2) {
        super(in2);
        this.parent = in2.readInt();
        this.media_type = in2.readInt();
    }

    public int getMedia_type() {
        return this.media_type;
    }

    public int getParent() {
        return this.parent;
    }

    public void setMedia_type(int media_type) {
        this.media_type = media_type;
    }

    public void setParent(int parent) {
        this.parent = parent;
    }

    @Override // com.chaoxing.aicommon.provider.columns.MediaColumns
    public String toString() {
        return super.toString() + " FileColumns{parent=" + this.parent + ", media_type=" + this.media_type + '}';
    }

    @Override // com.chaoxing.aicommon.provider.columns.MediaColumns, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.chaoxing.aicommon.provider.columns.MediaColumns, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeInt(this.parent);
        dest.writeInt(this.media_type);
    }
}
