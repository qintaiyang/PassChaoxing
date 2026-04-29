package com.chaoxing.mobile.sign;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p1101xw.InterfaceC41491c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LocationPoi implements Parcelable {
    public static final Parcelable.Creator<LocationPoi> CREATOR = new C22014a();

    @InterfaceC41491c("mAddr")
    private String addr;

    @InterfaceC41491c("mName")
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.sign.LocationPoi$a */
    public class C22014a implements Parcelable.Creator<LocationPoi> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LocationPoi createFromParcel(Parcel in2) {
            return new LocationPoi(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocationPoi[] newArray(int size) {
            return new LocationPoi[size];
        }
    }

    public LocationPoi() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LocationPoi(Parcel in2) {
        this.name = in2.readString();
        this.addr = in2.readString();
    }

    public String getAddr() {
        return this.addr;
    }

    public String getName() {
        return this.name;
    }

    public void setAddr(String addr) {
        this.addr = addr;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.addr);
    }
}
