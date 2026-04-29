package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteVersion implements Parcelable {
    public static final Parcelable.Creator<NoteVersion> CREATOR = new C17296a();
    private int deleted;
    private String noteCid;
    private long updateTime;
    private int version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.NoteVersion$a */
    public class C17296a implements Parcelable.Creator<NoteVersion> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteVersion createFromParcel(Parcel source) {
            return new NoteVersion(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteVersion[] newArray(int size) {
            return new NoteVersion[size];
        }
    }

    public NoteVersion() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoteVersion(Parcel source) {
        this.noteCid = source.readString();
        this.version = source.readInt();
        this.deleted = source.readInt();
        this.updateTime = source.readLong();
    }

    public int getDeleted() {
        return this.deleted;
    }

    public String getNoteCid() {
        return this.noteCid;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public int getVersion() {
        return this.version;
    }

    public void setDeleted(int deleted) {
        this.deleted = deleted;
    }

    public void setNoteCid(String noteCid) {
        this.noteCid = noteCid;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.noteCid);
        dest.writeInt(this.version);
        dest.writeInt(this.deleted);
        dest.writeLong(this.updateTime);
    }
}
