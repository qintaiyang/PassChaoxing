package com.chaoxing.mobile.rklive;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
class Rk46LiveStatus implements Parcelable {
    public static final Parcelable.Creator<Rk46LiveStatus> CREATOR = new C21617a();
    static final String DEFAULT_STATUS = "-1";
    static final String HAS_NOT_STARTED = "0";
    static final String IN_PROGRESS = "1";
    static final String IS_OVER = "3";
    private String state;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LiveStatus$a */
    public class C21617a implements Parcelable.Creator<Rk46LiveStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rk46LiveStatus createFromParcel(Parcel source) {
            return new Rk46LiveStatus(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Rk46LiveStatus[] newArray(int size) {
            return new Rk46LiveStatus[size];
        }
    }

    public Rk46LiveStatus() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Rk46LiveStatus(Parcel in2) {
        this.state = in2.readString();
    }

    public String getState() {
        return this.state;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.state);
    }
}
