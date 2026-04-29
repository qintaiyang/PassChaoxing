package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Controlinfo implements Parcelable {
    public static final Parcelable.Creator<Controlinfo> CREATOR = new C24083a();
    private int initializedRole;
    private int selected;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.Controlinfo$a */
    public class C24083a implements Parcelable.Creator<Controlinfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Controlinfo createFromParcel(Parcel parcel) {
            return new Controlinfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Controlinfo[] newArray(int i11) {
            return new Controlinfo[i11];
        }
    }

    public Controlinfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Controlinfo(Parcel parcel) {
        this.selected = parcel.readInt();
        this.initializedRole = parcel.readInt();
    }

    public int getInitializedRole() {
        return this.initializedRole;
    }

    public int getSelected() {
        return this.selected;
    }

    public void setInitializedRole(int i11) {
        this.initializedRole = i11;
    }

    public void setSelected(int i11) {
        this.selected = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.selected);
        parcel.writeInt(this.initializedRole);
    }
}
