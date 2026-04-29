package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VehicleInfo implements Parcelable {
    public static final Parcelable.Creator<VehicleInfo> CREATOR = new C4913a();

    /* renamed from: a */
    private String f13502a;

    /* renamed from: b */
    private int f13503b;

    /* renamed from: c */
    private String f13504c;

    /* renamed from: d */
    private int f13505d;

    /* renamed from: e */
    private int f13506e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.VehicleInfo$a */
    public static class C4913a implements Parcelable.Creator<VehicleInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VehicleInfo createFromParcel(Parcel parcel) {
            return new VehicleInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VehicleInfo[] newArray(int i11) {
            return new VehicleInfo[i11];
        }
    }

    public VehicleInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VehicleInfo(Parcel parcel) {
        this.f13502a = parcel.readString();
        this.f13503b = parcel.readInt();
        this.f13504c = parcel.readString();
        this.f13505d = parcel.readInt();
        this.f13506e = parcel.readInt();
    }

    public int getPassStationNum() {
        return this.f13503b;
    }

    public String getTitle() {
        return this.f13504c;
    }

    public int getTotalPrice() {
        return this.f13506e;
    }

    public String getUid() {
        return this.f13502a;
    }

    public int getZonePrice() {
        return this.f13505d;
    }

    public void setPassStationNum(int i11) {
        this.f13503b = i11;
    }

    public void setTitle(String str) {
        this.f13504c = str;
    }

    public void setTotalPrice(int i11) {
        this.f13506e = i11;
    }

    public void setUid(String str) {
        this.f13502a = str;
    }

    public void setZonePrice(int i11) {
        this.f13505d = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13502a);
        parcel.writeInt(this.f13503b);
        parcel.writeString(this.f13504c);
        parcel.writeInt(this.f13505d);
        parcel.writeInt(this.f13506e);
    }
}
