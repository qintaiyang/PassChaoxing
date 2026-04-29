package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RecycleBean implements Parcelable {
    public static final Parcelable.Creator<RecycleBean> CREATOR = new C17317a();
    private long deletedTime;
    private Note note;
    private NoteBook notebook;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.RecycleBean$a */
    public class C17317a implements Parcelable.Creator<RecycleBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecycleBean createFromParcel(Parcel in2) {
            return new RecycleBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecycleBean[] newArray(int size) {
            return new RecycleBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getDeletedTime() {
        return this.deletedTime;
    }

    public Note getNote() {
        return this.note;
    }

    public NoteBook getNotebook() {
        return this.notebook;
    }

    public int getType() {
        return this.type;
    }

    public void setDeletedTime(long deletedTime) {
        this.deletedTime = deletedTime;
    }

    public void setNote(Note note) {
        this.note = note;
    }

    public void setNotebook(NoteBook notebook) {
        this.notebook = notebook;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.type);
        dest.writeParcelable(this.note, flags);
        dest.writeParcelable(this.notebook, flags);
        dest.writeLong(this.deletedTime);
    }

    public RecycleBean(Parcel in2) {
        this.type = in2.readInt();
        this.note = (Note) in2.readParcelable(Note.class.getClassLoader());
        this.notebook = (NoteBook) in2.readParcelable(NoteBook.class.getClassLoader());
        this.deletedTime = in2.readLong();
    }
}
