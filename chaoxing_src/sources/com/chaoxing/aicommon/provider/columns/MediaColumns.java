package com.chaoxing.aicommon.provider.columns;

import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MediaColumns implements Parcelable {
    public static final Parcelable.Creator<MediaColumns> CREATOR;
    public static final String[] PROJECTION;
    public static final String[] SIMPLE_PROJECTION;
    private long _id;
    private String bucket_display_name;
    private int bucket_id;

    @Deprecated
    private String data;
    private long date_added;
    private long date_expires;
    private long date_modified;
    private long datetaken;
    private String display_name;
    private String document_id;
    private long duration;
    private String instance_id;
    private int is_pending;
    private String mime_type;
    private int orientation;
    private String original_document_id;
    private String owner_package_name;
    private String relative_path;
    private long size;
    private String title;
    private Uri uri;
    private String volume_name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.provider.columns.MediaColumns$a */
    public class C5654a implements Parcelable.Creator<MediaColumns> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaColumns createFromParcel(Parcel in2) {
            return new MediaColumns(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaColumns[] newArray(int size) {
            return new MediaColumns[size];
        }
    }

    public MediaColumns(Uri uri) {
        this.uri = uri;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        String[] strArr = new String[i11 < 29 ? 8 : 21];
        PROJECTION = strArr;
        strArr[0] = "_id";
        strArr[1] = "_data";
        strArr[2] = "_size";
        strArr[3] = "_display_name";
        strArr[4] = "title";
        strArr[5] = "date_added";
        strArr[6] = "date_modified";
        strArr[7] = "mime_type";
        if (i11 >= 29) {
            strArr[8] = "datetaken";
            strArr[9] = "is_pending";
            strArr[10] = "date_expires";
            strArr[11] = "owner_package_name";
            strArr[12] = "volume_name";
            strArr[13] = "relative_path";
            strArr[14] = "bucket_id";
            strArr[15] = "bucket_display_name";
            strArr[16] = "document_id";
            strArr[17] = "instance_id";
            strArr[18] = "original_document_id";
            strArr[19] = "duration";
            strArr[20] = "orientation";
        }
        String[] strArr2 = new String[i11 < 29 ? 8 : 15];
        SIMPLE_PROJECTION = strArr2;
        strArr2[0] = "_id";
        strArr2[1] = "_data";
        strArr2[2] = "_size";
        strArr2[3] = "_display_name";
        strArr2[4] = "title";
        strArr2[5] = "date_added";
        strArr2[6] = "date_modified";
        strArr2[7] = "mime_type";
        if (i11 >= 29) {
            strArr2[8] = "datetaken";
            strArr2[9] = "owner_package_name";
            strArr2[10] = "relative_path";
            strArr2[11] = "document_id";
            strArr2[12] = "original_document_id";
            strArr2[13] = "duration";
            strArr2[14] = "orientation";
        }
        CREATOR = new C5654a();
    }

    public String getBucket_display_name() {
        return this.bucket_display_name;
    }

    public int getBucket_id() {
        return this.bucket_id;
    }

    public String getData() {
        return this.data;
    }

    public long getDate_added() {
        return this.date_added;
    }

    public long getDate_expires() {
        return this.date_expires;
    }

    public long getDate_modified() {
        return this.date_modified;
    }

    public long getDatetaken() {
        return this.datetaken;
    }

    public String getDisplay_name() {
        return this.display_name;
    }

    public String getDocument_id() {
        return this.document_id;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getInstance_id() {
        return this.instance_id;
    }

    public int getIs_pending() {
        return this.is_pending;
    }

    public String getMime_type() {
        return this.mime_type;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public String getOriginal_document_id() {
        return this.original_document_id;
    }

    public String getOwner_package_name() {
        return this.owner_package_name;
    }

    public String getRelative_path() {
        return this.relative_path;
    }

    public long getSize() {
        return this.size;
    }

    public String getTitle() {
        return this.title;
    }

    public Uri getUri() {
        return this.uri;
    }

    public String getVolume_name() {
        return this.volume_name;
    }

    public long get_id() {
        return this._id;
    }

    public void setBucket_display_name(String bucket_display_name) {
        this.bucket_display_name = bucket_display_name;
    }

    public void setBucket_id(int bucket_id) {
        this.bucket_id = bucket_id;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setDate_added(long date_added) {
        this.date_added = date_added;
    }

    public void setDate_expires(long date_expires) {
        this.date_expires = date_expires;
    }

    public void setDate_modified(long date_modified) {
        this.date_modified = date_modified;
    }

    public void setDatetaken(long datetaken) {
        this.datetaken = datetaken;
    }

    public void setDisplay_name(String display_name) {
        this.display_name = display_name;
    }

    public void setDocument_id(String document_id) {
        this.document_id = document_id;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setInstance_id(String instance_id) {
        this.instance_id = instance_id;
    }

    public void setIs_pending(int is_pending) {
        this.is_pending = is_pending;
    }

    public void setMime_type(String mime_type) {
        this.mime_type = mime_type;
    }

    public void setOrientation(int orientation) {
        this.orientation = orientation;
    }

    public void setOriginal_document_id(String original_document_id) {
        this.original_document_id = original_document_id;
    }

    public void setOwner_package_name(String owner_package_name) {
        this.owner_package_name = owner_package_name;
    }

    public void setRelative_path(String relative_path) {
        this.relative_path = relative_path;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setVolume_name(String volume_name) {
        this.volume_name = volume_name;
    }

    public void set_id(long _id) {
        this._id = _id;
    }

    public String toString() {
        return "MediaColumns{uri=" + this.uri + ", _id=" + this._id + ", data='" + this.data + "', size=" + this.size + ", display_name='" + this.display_name + "', title='" + this.title + "', date_added=" + this.date_added + ", date_modified=" + this.date_modified + ", datetaken=" + this.datetaken + ", mime_type='" + this.mime_type + "', is_pending=" + this.is_pending + ", date_expires=" + this.date_expires + ", owner_package_name='" + this.owner_package_name + "', volume_name='" + this.volume_name + "', relative_path='" + this.relative_path + "', bucket_id=" + this.bucket_id + ", bucket_display_name='" + this.bucket_display_name + "', document_id='" + this.document_id + "', instance_id='" + this.instance_id + "', original_document_id='" + this.original_document_id + "', duration=" + this.duration + ", orientation=" + this.orientation + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.uri, flags);
        dest.writeLong(this._id);
        dest.writeString(this.data);
        dest.writeLong(this.size);
        dest.writeString(this.display_name);
        dest.writeString(this.title);
        dest.writeLong(this.date_added);
        dest.writeLong(this.date_modified);
        dest.writeLong(this.datetaken);
        dest.writeString(this.mime_type);
        dest.writeInt(this.is_pending);
        dest.writeLong(this.date_expires);
        dest.writeString(this.owner_package_name);
        dest.writeString(this.volume_name);
        dest.writeString(this.relative_path);
        dest.writeInt(this.bucket_id);
        dest.writeString(this.bucket_display_name);
        dest.writeString(this.document_id);
        dest.writeString(this.instance_id);
        dest.writeString(this.original_document_id);
        dest.writeLong(this.duration);
        dest.writeInt(this.orientation);
    }

    public MediaColumns(Parcel in2) {
        this.uri = (Uri) in2.readParcelable(Uri.class.getClassLoader());
        this._id = in2.readLong();
        this.data = in2.readString();
        this.size = in2.readLong();
        this.display_name = in2.readString();
        this.title = in2.readString();
        this.date_added = in2.readLong();
        this.date_modified = in2.readLong();
        this.datetaken = in2.readLong();
        this.mime_type = in2.readString();
        this.is_pending = in2.readInt();
        this.date_expires = in2.readLong();
        this.owner_package_name = in2.readString();
        this.volume_name = in2.readString();
        this.relative_path = in2.readString();
        this.bucket_id = in2.readInt();
        this.bucket_display_name = in2.readString();
        this.document_id = in2.readString();
        this.instance_id = in2.readString();
        this.original_document_id = in2.readString();
        this.duration = in2.readLong();
        this.orientation = in2.readInt();
    }
}
