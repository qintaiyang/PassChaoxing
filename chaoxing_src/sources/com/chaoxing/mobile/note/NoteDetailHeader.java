package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteDetailHeader implements Parcelable {
    public static final Parcelable.Creator<NoteDetailHeader> CREATOR = new C17284a();
    private NoteInfo mNote;
    private int number;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.NoteDetailHeader$a */
    public class C17284a implements Parcelable.Creator<NoteDetailHeader> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteDetailHeader createFromParcel(Parcel source) {
            return new NoteDetailHeader(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteDetailHeader[] newArray(int size) {
            return new NoteDetailHeader[size];
        }
    }

    public NoteDetailHeader() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoteDetailHeader(int number) {
        this.number = number;
    }

    public int getNumber() {
        return this.number;
    }

    public NoteInfo getmNote() {
        return this.mNote;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setmNote(NoteInfo mNote) {
        this.mNote = mNote;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.number);
        dest.writeParcelable(this.mNote, flags);
    }

    public NoteDetailHeader(Parcel source) {
        this.number = source.readInt();
        this.mNote = (NoteInfo) source.readParcelable(NoteInfo.class.getClassLoader());
    }
}
