package com.chaoxing.mobile.webapp.preload.persistence.p259db.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(indices = {@Index({C41381a.f150575i})}, tableName = "PreloadNote")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PreloadNote implements Parcelable {
    public static final Parcelable.Creator<PreloadNote> CREATOR = new C23292a();
    private long createTime;
    private String data;

    @NonNull
    @PrimaryKey
    private String noteId;
    private int version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.preload.persistence.db.model.PreloadNote$a */
    public class C23292a implements Parcelable.Creator<PreloadNote> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PreloadNote createFromParcel(Parcel in2) {
            return new PreloadNote(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PreloadNote[] newArray(int size) {
            return new PreloadNote[size];
        }
    }

    public PreloadNote() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PreloadNote(Parcel in2) {
        this.noteId = in2.readString();
        this.data = in2.readString();
        this.version = in2.readInt();
        this.createTime = in2.readLong();
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getData() {
        return this.data;
    }

    public String getNoteId() {
        return this.noteId;
    }

    public int getVersion() {
        return this.version;
    }

    public void setCreateTime(long time) {
        this.createTime = time;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setNoteId(String noteId) {
        this.noteId = noteId;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.noteId);
        dest.writeString(this.data);
        dest.writeInt(this.version);
        dest.writeLong(this.createTime);
    }
}
