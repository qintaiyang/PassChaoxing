package com.chaoxing.mobile.login;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RefreshDataEvent implements Parcelable {
    public static final Parcelable.Creator<RefreshDataEvent> CREATOR = new C16751a();
    private String message;
    private int statusType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.RefreshDataEvent$a */
    public class C16751a implements Parcelable.Creator<RefreshDataEvent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RefreshDataEvent createFromParcel(Parcel in2) {
            return new RefreshDataEvent(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RefreshDataEvent[] newArray(int size) {
            return new RefreshDataEvent[size];
        }
    }

    public RefreshDataEvent() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RefreshDataEvent(int statusType, String message) {
        this.statusType = statusType;
        this.message = message;
    }

    public String getMessage() {
        return this.message;
    }

    public int getStatusType() {
        return this.statusType;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setStatusType(int statusType) {
        this.statusType = statusType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.statusType);
        dest.writeString(this.message);
    }

    public RefreshDataEvent(Parcel in2) {
        this.statusType = in2.readInt();
        this.message = in2.readString();
    }
}
