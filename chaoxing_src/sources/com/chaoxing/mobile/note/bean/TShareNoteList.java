package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.ShareNoteBook;
import com.fanzhou.p294to.TList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TShareNoteList extends TList<NoteInfo> implements Parcelable {
    public static final Parcelable.Creator<TShareNoteList> CREATOR = new C17319a();
    private String createrPuid;
    private List<ShareNoteBook> folderList;
    private int notebookDeleted;
    private int openedState;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.TShareNoteList$a */
    public class C17319a implements Parcelable.Creator<TShareNoteList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TShareNoteList createFromParcel(Parcel source) {
            return new TShareNoteList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TShareNoteList[] newArray(int size) {
            return new TShareNoteList[size];
        }
    }

    public TShareNoteList() {
        this.openedState = 3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public List<ShareNoteBook> getFolderList() {
        return this.folderList;
    }

    public int getNotebookDeleted() {
        return this.notebookDeleted;
    }

    public int getOpenedState() {
        return this.openedState;
    }

    public void setCreaterPuid(String createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setFolderList(List<ShareNoteBook> folderList) {
        this.folderList = folderList;
    }

    public void setNotebookDeleted(int notebookDeleted) {
        this.notebookDeleted = notebookDeleted;
    }

    public void setOpenedState(int openedState) {
        this.openedState = openedState;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.folderList);
        dest.writeInt(this.notebookDeleted);
        dest.writeInt(this.openedState);
        dest.writeString(this.createrPuid);
    }

    public TShareNoteList(Parcel in2) {
        this.openedState = 3;
        this.folderList = in2.createTypedArrayList(ShareNoteBook.CREATOR);
        this.notebookDeleted = in2.readInt();
        this.openedState = in2.readInt();
        this.createrPuid = in2.readString();
    }
}
