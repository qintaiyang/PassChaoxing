package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteGroup implements Parcelable {
    public static final Parcelable.Creator<NoteGroup> CREATOR = new C17286a();
    public static final int TYPE_ALL = 1;
    public static final int TYPE_ALL_NOTE = 10;
    public static final int TYPE_ATTENTION = 8;
    public static final int TYPE_ATTENTION_FRIEND = 3;
    public static final int TYPE_FRIEND = 2;
    public static final int TYPE_GROUP = 4;
    public static final int TYPE_GROUP_ATTENTION = 6;
    public static final int TYPE_ME = 21;
    public static final int TYPE_NOTE_ALL = 5;
    public static final int TYPE_NOTE_ATTENTION = 7;
    public static final int TYPE_RECENT = 22;
    public static final int TYPE_RECOMMEND = 12;
    public static final int TYPE_SAME_UNIT = 13;
    private String groupId;

    /* renamed from: id */
    private int f61824id;
    private String name;
    private String puid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.NoteGroup$a */
    public class C17286a implements Parcelable.Creator<NoteGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteGroup createFromParcel(Parcel source) {
            return new NoteGroup(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteGroup[] newArray(int size) {
            return new NoteGroup[size];
        }
    }

    public NoteGroup() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            NoteGroup noteGroup = (NoteGroup) o11;
            if (this.f61824id != noteGroup.f61824id || this.puid != noteGroup.puid) {
                return false;
            }
            String str = this.groupId;
            String str2 = noteGroup.groupId;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public NoteGroup(int id2, String name) {
        this.f61824id = id2;
        this.name = name;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public int getId() {
        return this.f61824id;
    }

    public String getName() {
        return this.name;
    }

    public String getPuid() {
        return this.puid;
    }

    public int hashCode() {
        int i11 = this.f61824id * 31;
        String str = this.groupId;
        return i11 + (str != null ? str.hashCode() : 0);
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setId(int id2) {
        this.f61824id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public String toString() {
        return "NoteGroup{id=" + this.f61824id + ", name='" + this.name + "', groupId='" + this.groupId + "', puid='" + this.puid + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f61824id);
        dest.writeString(this.name);
        dest.writeString(this.groupId);
        dest.writeString(this.puid);
    }

    public NoteGroup(Parcel in2) {
        this.f61824id = in2.readInt();
        this.name = in2.readString();
        this.groupId = in2.readString();
        this.puid = in2.readString();
    }
}
