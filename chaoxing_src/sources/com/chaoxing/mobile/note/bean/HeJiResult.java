package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.note.HeJiData;
import com.chaoxing.mobile.note.NoteBook;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HeJiResult implements Parcelable {
    public static final Parcelable.Creator<HeJiResult> CREATOR = new C17309a();
    ArrayList<HeJiData> list;
    NoteBook notebook;
    List<PraiseUser> praiseUsers;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.HeJiResult$a */
    public class C17309a implements Parcelable.Creator<HeJiResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HeJiResult createFromParcel(Parcel in2) {
            return new HeJiResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HeJiResult[] newArray(int size) {
            return new HeJiResult[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ArrayList<HeJiData> getList() {
        return this.list;
    }

    public NoteBook getNoteBook() {
        return this.notebook;
    }

    public List<PraiseUser> getPraiseUsers() {
        return this.praiseUsers;
    }

    public void setList(ArrayList<HeJiData> list) {
        this.list = list;
    }

    public void setNoteBook(NoteBook noteBook) {
        this.notebook = noteBook;
    }

    public void setPraiseUsers(List<PraiseUser> praiseUsers) {
        this.praiseUsers = praiseUsers;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.list);
        dest.writeParcelable(this.notebook, flags);
        dest.writeTypedList(this.praiseUsers);
    }

    public HeJiResult(Parcel in2) {
        this.list = in2.createTypedArrayList(HeJiData.CREATOR);
        this.notebook = (NoteBook) in2.readParcelable(NoteBook.class.getClassLoader());
        this.praiseUsers = in2.createTypedArrayList(PraiseUser.CREATOR);
    }
}
