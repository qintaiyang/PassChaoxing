package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.note.NoteInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CooperateNoteDetail implements Parcelable {
    public static final Parcelable.Creator<CooperateNoteDetail> CREATOR = new C17303a();
    private UserProfile currentUser;
    private NoteInfo note;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.CooperateNoteDetail$a */
    public class C17303a implements Parcelable.Creator<CooperateNoteDetail> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CooperateNoteDetail createFromParcel(Parcel in2) {
            return new CooperateNoteDetail(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CooperateNoteDetail[] newArray(int size) {
            return new CooperateNoteDetail[size];
        }
    }

    public CooperateNoteDetail() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CooperateNoteDetail(Parcel in2) {
        this.note = (NoteInfo) in2.readParcelable(NoteInfo.class.getClassLoader());
        this.currentUser = (UserProfile) in2.readParcelable(UserProfile.class.getClassLoader());
    }

    public UserProfile getCurrentUser() {
        return this.currentUser;
    }

    public NoteInfo getNote() {
        return this.note;
    }

    public void setCurrentUser(UserProfile currentUser) {
        this.currentUser = currentUser;
    }

    public void setNote(NoteInfo note) {
        this.note = note;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.note, flags);
        dest.writeParcelable(this.currentUser, flags);
    }
}
