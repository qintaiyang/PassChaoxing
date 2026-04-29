package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FriendNoteInfo implements Parcelable {
    public static final Parcelable.Creator<FriendNoteInfo> CREATOR = new C24126a();
    private int noteCount;
    private String uid;
    private String uname;
    private String upic;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.FriendNoteInfo$a */
    public class C24126a implements Parcelable.Creator<FriendNoteInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FriendNoteInfo createFromParcel(Parcel source) {
            return new FriendNoteInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FriendNoteInfo[] newArray(int size) {
            return new FriendNoteInfo[size];
        }
    }

    public FriendNoteInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FriendNoteInfo(Parcel in2) {
        this.uid = in2.readString();
        this.noteCount = in2.readInt();
        this.uname = in2.readString();
        this.upic = in2.readString();
    }

    public int getNoteCount() {
        return this.noteCount;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public String getUpic() {
        return this.upic;
    }

    public void setNoteCount(int noteCount) {
        this.noteCount = noteCount;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public void setUpic(String upic) {
        this.upic = upic;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeInt(this.noteCount);
        dest.writeString(this.uname);
        dest.writeString(this.upic);
    }
}
