package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TrainInfo extends TransitBaseInfo {
    public static final Parcelable.Creator<TrainInfo> CREATOR = new C4910a();

    /* renamed from: f */
    private double f13491f;

    /* renamed from: g */
    private String f13492g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.TrainInfo$a */
    public static class C4910a implements Parcelable.Creator<TrainInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TrainInfo createFromParcel(Parcel parcel) {
            return new TrainInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TrainInfo[] newArray(int i11) {
            return new TrainInfo[i11];
        }
    }

    public TrainInfo() {
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TrainInfo(Parcel parcel) {
        super(parcel);
        this.f13491f = parcel.readDouble();
        this.f13492g = parcel.readString();
    }

    public String getBooking() {
        return this.f13492g;
    }

    public double getPrice() {
        return this.f13491f;
    }

    public void setBooking(String str) {
        this.f13492g = str;
    }

    public void setPrice(double d11) {
        this.f13491f = d11;
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeDouble(this.f13491f);
        parcel.writeString(this.f13492g);
    }
}
