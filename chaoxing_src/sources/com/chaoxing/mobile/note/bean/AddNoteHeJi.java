package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AddNoteHeJi implements Parcelable {
    public static final Parcelable.Creator<AddNoteHeJi> CREATOR = new C17301a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.AddNoteHeJi$a */
    public class C17301a implements Parcelable.Creator<AddNoteHeJi> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AddNoteHeJi createFromParcel(Parcel in2) {
            return new AddNoteHeJi(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AddNoteHeJi[] newArray(int size) {
            return new AddNoteHeJi[size];
        }
    }

    public AddNoteHeJi() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AddNoteHeJi(Parcel in2) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
    }
}
