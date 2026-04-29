package com.chaoxing.mobile.activity;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class Rights implements Parcelable {
    public static final Parcelable.Creator<Rights> CREATOR = new C8243a();
    private int personRight;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.Rights$a */
    public class C8243a implements Parcelable.Creator<Rights> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rights createFromParcel(Parcel in2) {
            return new Rights(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Rights[] newArray(int size) {
            return new Rights[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getPersonRight() {
        return this.personRight;
    }

    public void setPersonRight(int personRight) {
        this.personRight = personRight;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.personRight);
    }

    public Rights(Parcel in2) {
        this.personRight = in2.readInt();
    }
}
