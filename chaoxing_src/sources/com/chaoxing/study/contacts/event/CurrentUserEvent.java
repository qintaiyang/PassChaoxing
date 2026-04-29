package com.chaoxing.study.contacts.event;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CurrentUserEvent implements Parcelable {
    public static final Parcelable.Creator<CurrentUserEvent> CREATOR = new C24171a();
    private int sex;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.event.CurrentUserEvent$a */
    public class C24171a implements Parcelable.Creator<CurrentUserEvent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CurrentUserEvent createFromParcel(Parcel source) {
            return new CurrentUserEvent(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CurrentUserEvent[] newArray(int size) {
            return new CurrentUserEvent[size];
        }
    }

    public CurrentUserEvent(int pSex) {
        this.sex = pSex;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getSex() {
        return this.sex;
    }

    public void setSex(int pSex) {
        this.sex = pSex;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.sex);
    }

    public CurrentUserEvent(Parcel in2) {
        this.sex = in2.readInt();
    }
}
