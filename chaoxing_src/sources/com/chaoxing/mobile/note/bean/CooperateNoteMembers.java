package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CooperateNoteMembers implements Parcelable {
    public static final Parcelable.Creator<CooperateNoteMembers> CREATOR = new C17305a();
    private List<CooperateNoteMember> cooperators;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.CooperateNoteMembers$a */
    public class C17305a implements Parcelable.Creator<CooperateNoteMembers> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CooperateNoteMembers createFromParcel(Parcel in2) {
            return new CooperateNoteMembers(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CooperateNoteMembers[] newArray(int size) {
            return new CooperateNoteMembers[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<CooperateNoteMember> getCooperators() {
        return this.cooperators;
    }

    public void setCooperators(List<CooperateNoteMember> cooperators) {
        this.cooperators = cooperators;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.cooperators);
    }

    public CooperateNoteMembers(Parcel in2) {
        this.cooperators = in2.createTypedArrayList(CooperateNoteMember.CREATOR);
    }
}
