package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiControlHeader implements Parcelable {
    public static final Parcelable.Creator<NoteHeJiControlHeader> CREATOR = new C17287a();
    private NoteInfo currentNote;
    private ArrayList<NoteInfo> hejiNotes;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.NoteHeJiControlHeader$a */
    public class C17287a implements Parcelable.Creator<NoteHeJiControlHeader> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteHeJiControlHeader createFromParcel(Parcel in2) {
            return new NoteHeJiControlHeader(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteHeJiControlHeader[] newArray(int size) {
            return new NoteHeJiControlHeader[size];
        }
    }

    public NoteHeJiControlHeader() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoteHeJiControlHeader(Parcel in2) {
        this.hejiNotes = in2.createTypedArrayList(NoteInfo.CREATOR);
        this.currentNote = (NoteInfo) in2.readParcelable(NoteInfo.class.getClassLoader());
    }

    public NoteInfo getCurrentNote() {
        return this.currentNote;
    }

    public ArrayList<NoteInfo> getHejiNotes() {
        return this.hejiNotes;
    }

    public void setCurrentNote(NoteInfo currentNote) {
        this.currentNote = currentNote;
    }

    public void setHejiNotes(ArrayList<NoteInfo> hejiNotes) {
        this.hejiNotes = hejiNotes;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.hejiNotes);
        dest.writeParcelable(this.currentNote, flags);
    }
}
