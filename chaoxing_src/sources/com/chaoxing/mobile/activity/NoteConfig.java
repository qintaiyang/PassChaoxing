package com.chaoxing.mobile.activity;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NoteConfig implements Parcelable {
    public static final Parcelable.Creator<NoteConfig> CREATOR = new C8221a();
    private String newNoteFids;
    private int useNewNote;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.NoteConfig$a */
    public class C8221a implements Parcelable.Creator<NoteConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteConfig createFromParcel(Parcel in2) {
            return new NoteConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteConfig[] newArray(int size) {
            return new NoteConfig[size];
        }
    }

    public NoteConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoteConfig(Parcel in2) {
        this.newNoteFids = in2.readString();
        this.useNewNote = in2.readInt();
    }

    public String getNewNoteFids() {
        return this.newNoteFids;
    }

    public int getUseNewNote() {
        return this.useNewNote;
    }

    public void setNewNoteFids(String newNoteFids) {
        this.newNoteFids = newNoteFids;
    }

    public void setUseNewNote(int useNewNote) {
        this.useNewNote = useNewNote;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.newNoteFids);
        dest.writeInt(this.useNewNote);
    }
}
