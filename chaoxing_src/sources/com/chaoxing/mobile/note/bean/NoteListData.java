package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteListData implements Parcelable {
    public static final Parcelable.Creator<NoteListData> CREATOR = new C17313a();
    List<NoteInfo> list_Draft;
    List<NoteBook> list_notebook;
    List<NoteInfo> noteList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.NoteListData$a */
    public class C17313a implements Parcelable.Creator<NoteListData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteListData createFromParcel(Parcel in2) {
            return new NoteListData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteListData[] newArray(int size) {
            return new NoteListData[size];
        }
    }

    public NoteListData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoteListData(Parcel in2) {
        Parcelable.Creator<NoteInfo> creator = NoteInfo.CREATOR;
        this.noteList = in2.createTypedArrayList(creator);
        this.list_Draft = in2.createTypedArrayList(creator);
        this.list_notebook = in2.createTypedArrayList(NoteBook.CREATOR);
    }

    public List<NoteInfo> getList_Draft() {
        return this.list_Draft;
    }

    public List<NoteBook> getList_notebook() {
        return this.list_notebook;
    }

    public List<NoteInfo> getNoteList() {
        return this.noteList;
    }

    public void setList_Draft(List<NoteInfo> list_Draft) {
        this.list_Draft = list_Draft;
    }

    public void setList_notebook(List<NoteBook> list_notebook) {
        this.list_notebook = list_notebook;
    }

    public void setNoteList(List<NoteInfo> noteList) {
        this.noteList = noteList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.noteList);
        dest.writeTypedList(this.list_Draft);
        dest.writeTypedList(this.list_notebook);
    }
}
