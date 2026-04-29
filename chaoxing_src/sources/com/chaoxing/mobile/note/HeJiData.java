package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HeJiData implements Parcelable {
    public static final Parcelable.Creator<HeJiData> CREATOR = new C17278a();
    private NoteInfo note;
    private NoteBook notebook;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.HeJiData$a */
    public class C17278a implements Parcelable.Creator<HeJiData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HeJiData createFromParcel(Parcel in2) {
            return new HeJiData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HeJiData[] newArray(int size) {
            return new HeJiData[size];
        }
    }

    public HeJiData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HeJiData(Parcel in2) {
        this.note = (NoteInfo) in2.readParcelable(NoteInfo.class.getClassLoader());
        this.notebook = (NoteBook) in2.readParcelable(NoteBook.class.getClassLoader());
        this.type = in2.readInt();
    }

    public NoteInfo getNote() {
        return this.note;
    }

    public NoteBook getNotebook() {
        return this.notebook;
    }

    public int getType() {
        return this.type;
    }

    public void setNote(NoteInfo note) {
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
        dest.writeParcelable(this.note, flags);
        dest.writeParcelable(this.notebook, flags);
        dest.writeInt(this.type);
    }
}
