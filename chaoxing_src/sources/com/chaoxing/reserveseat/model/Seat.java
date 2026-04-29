package com.chaoxing.reserveseat.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Seat implements Parcelable {
    public static final Parcelable.Creator<Seat> CREATOR = new C23992a();
    private int canSelect;
    private int enable;
    private int sid;
    private int snumber;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.model.Seat$a */
    public class C23992a implements Parcelable.Creator<Seat> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Seat createFromParcel(Parcel parcel) {
            return new Seat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Seat[] newArray(int i11) {
            return new Seat[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCanSelect() {
        return this.canSelect;
    }

    public int getEnable() {
        return this.enable;
    }

    public int getSid() {
        return this.sid;
    }

    public int getSnumber() {
        return this.snumber;
    }

    public void setCanSelect(int i11) {
        this.canSelect = i11;
    }

    public void setEnable(int i11) {
        this.enable = i11;
    }

    public void setSid(int i11) {
        this.sid = i11;
    }

    public void setSnumber(int i11) {
        this.snumber = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.sid);
        parcel.writeInt(this.enable);
        parcel.writeInt(this.snumber);
        parcel.writeInt(this.canSelect);
    }

    public Seat(Parcel parcel) {
        this.sid = parcel.readInt();
        this.enable = parcel.readInt();
        this.snumber = parcel.readInt();
        this.canSelect = parcel.readInt();
    }
}
