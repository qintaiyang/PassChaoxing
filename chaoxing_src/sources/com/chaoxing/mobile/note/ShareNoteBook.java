package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareNoteBook implements Parcelable {
    public static final Parcelable.Creator<ShareNoteBook> CREATOR = new C17298a();
    private String cid;
    private int ftop;

    /* renamed from: id */
    private int f61835id;
    private String name;
    private int openedState;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ShareNoteBook$a */
    public class C17298a implements Parcelable.Creator<ShareNoteBook> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareNoteBook createFromParcel(Parcel source) {
            return new ShareNoteBook(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareNoteBook[] newArray(int size) {
            return new ShareNoteBook[size];
        }
    }

    public ShareNoteBook() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ShareNoteBook(Parcel in2) {
        this.f61835id = in2.readInt();
        this.cid = in2.readString();
        this.name = in2.readString();
        this.openedState = in2.readInt();
        this.ftop = in2.readInt();
    }

    public String getCid() {
        return this.cid;
    }

    public int getFtop() {
        return this.ftop;
    }

    public int getId() {
        return this.f61835id;
    }

    public String getName() {
        return this.name;
    }

    public int getOpenedState() {
        return this.openedState;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setFtop(int ftop) {
        this.ftop = ftop;
    }

    public void setId(int id2) {
        this.f61835id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOpenedState(int openedState) {
        this.openedState = openedState;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f61835id);
        dest.writeString(this.cid);
        dest.writeString(this.name);
        dest.writeInt(this.openedState);
        dest.writeInt(this.ftop);
    }
}
