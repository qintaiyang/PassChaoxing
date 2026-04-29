package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.PraiseUser;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiPraiseItem implements Parcelable {
    public static final Parcelable.Creator<NoteHeJiPraiseItem> CREATOR = new C17288a();
    private NoteBook notebook;
    private int number;
    private List<PraiseUser> praiseUsers;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.NoteHeJiPraiseItem$a */
    public class C17288a implements Parcelable.Creator<NoteHeJiPraiseItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteHeJiPraiseItem createFromParcel(Parcel source) {
            return new NoteHeJiPraiseItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteHeJiPraiseItem[] newArray(int size) {
            return new NoteHeJiPraiseItem[size];
        }
    }

    public NoteHeJiPraiseItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoteHeJiPraiseItem(int number) {
        this.number = number;
    }

    public NoteBook getNotebook() {
        return this.notebook;
    }

    public int getNumber() {
        return this.number;
    }

    public List<PraiseUser> getPraiseUsers() {
        return this.praiseUsers;
    }

    public void setNotebook(NoteBook notebook) {
        this.notebook = notebook;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setPraiseUsers(List<PraiseUser> praiseUsers) {
        this.praiseUsers = praiseUsers;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.number);
        dest.writeParcelable(this.notebook, flags);
        dest.writeTypedList(this.praiseUsers);
    }

    public NoteHeJiPraiseItem(Parcel source) {
        this.number = source.readInt();
        this.notebook = (NoteBook) source.readParcelable(NoteBook.class.getClassLoader());
        this.praiseUsers = source.createTypedArrayList(PraiseUser.CREATOR);
    }
}
