package com.chaoxing.reader.epub.mark;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LabelVersions implements Parcelable {
    public static final Parcelable.Creator<LabelVersions> CREATOR = new C23660a();
    public static final String DATA = "data";
    public static final String DELETED = "deleted";

    /* renamed from: ID */
    public static final String f88065ID = "id";
    public static final String MODIFY_TIME = "modifyTime";
    public static final String RESULT = "result";
    public static final String UUID = "uuid";
    public static final String VERSION = "version";
    private int deleted;

    /* renamed from: id */
    private int f88066id;
    private long modifyTime;
    private String uuid;
    private int version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.mark.LabelVersions$a */
    public class C23660a implements Parcelable.Creator<LabelVersions> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LabelVersions createFromParcel(Parcel in2) {
            return new LabelVersions(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LabelVersions[] newArray(int size) {
            return new LabelVersions[size];
        }
    }

    public LabelVersions() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LabelVersions(Parcel in2) {
        this.f88066id = in2.readInt();
        this.uuid = in2.readString();
        this.modifyTime = in2.readLong();
        this.deleted = in2.readInt();
        this.version = in2.readInt();
    }

    public int getDeleted() {
        return this.deleted;
    }

    public int getId() {
        return this.f88066id;
    }

    public long getModifyTime() {
        return this.modifyTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public int getVersion() {
        return this.version;
    }

    public void setDeleted(int deleted) {
        this.deleted = deleted;
    }

    public void setId(int id2) {
        this.f88066id = id2;
    }

    public void setModifyTime(long modifyTime) {
        this.modifyTime = modifyTime;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i11) {
        dest.writeInt(this.f88066id);
        dest.writeString(this.uuid);
        dest.writeLong(this.modifyTime);
        dest.writeInt(this.deleted);
        dest.writeInt(this.version);
    }
}
