package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteRecyclebinResouceCount implements Parcelable {
    public static final Parcelable.Creator<NoteRecyclebinResouceCount> CREATOR = new C17315a();
    private int count;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.NoteRecyclebinResouceCount$a */
    public class C17315a implements Parcelable.Creator<NoteRecyclebinResouceCount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteRecyclebinResouceCount createFromParcel(Parcel source) {
            return new NoteRecyclebinResouceCount(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteRecyclebinResouceCount[] newArray(int size) {
            return new NoteRecyclebinResouceCount[size];
        }
    }

    public NoteRecyclebinResouceCount() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoteRecyclebinResouceCount(Parcel in2) {
        this.count = in2.readInt();
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.count);
    }
}
