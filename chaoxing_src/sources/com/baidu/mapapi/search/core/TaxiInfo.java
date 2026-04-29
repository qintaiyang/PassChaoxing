package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TaxiInfo implements Parcelable {
    public static final Parcelable.Creator<TaxiInfo> CREATOR = new C4909a();

    /* renamed from: a */
    private float f13485a;

    /* renamed from: b */
    private String f13486b;

    /* renamed from: c */
    private int f13487c;

    /* renamed from: d */
    private int f13488d;

    /* renamed from: e */
    private float f13489e;

    /* renamed from: f */
    private float f13490f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.TaxiInfo$a */
    public static class C4909a implements Parcelable.Creator<TaxiInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TaxiInfo[] newArray(int i11) {
            return new TaxiInfo[i11];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TaxiInfo createFromParcel(Parcel parcel) {
            return new TaxiInfo(parcel);
        }
    }

    public TaxiInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TaxiInfo(Parcel parcel) {
        this.f13485a = parcel.readFloat();
        this.f13486b = parcel.readString();
        this.f13487c = parcel.readInt();
        this.f13488d = parcel.readInt();
        this.f13489e = parcel.readFloat();
        this.f13490f = parcel.readFloat();
    }

    public String getDesc() {
        return this.f13486b;
    }

    public int getDistance() {
        return this.f13487c;
    }

    public int getDuration() {
        return this.f13488d;
    }

    public float getPerKMPrice() {
        return this.f13489e;
    }

    public float getStartPrice() {
        return this.f13490f;
    }

    public float getTotalPrice() {
        return this.f13485a;
    }

    public void setDesc(String str) {
        this.f13486b = str;
    }

    public void setDistance(int i11) {
        this.f13487c = i11;
    }

    public void setDuration(int i11) {
        this.f13488d = i11;
    }

    public void setPerKMPrice(float f11) {
        this.f13489e = f11;
    }

    public void setStartPrice(float f11) {
        this.f13490f = f11;
    }

    public void setTotalPrice(float f11) {
        this.f13485a = f11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeFloat(this.f13485a);
        parcel.writeString(this.f13486b);
        parcel.writeInt(this.f13487c);
        parcel.writeInt(this.f13488d);
        parcel.writeFloat(this.f13489e);
        parcel.writeFloat(this.f13490f);
    }
}
