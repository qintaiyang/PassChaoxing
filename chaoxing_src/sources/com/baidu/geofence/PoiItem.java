package com.baidu.geofence;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PoiItem implements Parcelable {
    public static final Parcelable.Creator<PoiItem> CREATOR = new Parcelable.Creator<PoiItem>() { // from class: com.baidu.geofence.PoiItem.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiItem createFromParcel(Parcel parcel) {
            return new PoiItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiItem[] newArray(int i11) {
            return new PoiItem[0];
        }
    };

    /* renamed from: a */
    private double f10243a;

    /* renamed from: b */
    private double f10244b;

    /* renamed from: c */
    private String f10245c;

    /* renamed from: d */
    private String f10246d;

    /* renamed from: e */
    private String f10247e;

    /* renamed from: f */
    private String f10248f;

    /* renamed from: g */
    private String f10249g;

    /* renamed from: h */
    private String f10250h;

    /* renamed from: i */
    private String f10251i;

    /* renamed from: j */
    private String f10252j;

    /* renamed from: k */
    private String f10253k;

    public PoiItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private PoiItem(Parcel parcel) {
        this.f10245c = parcel.readString();
        this.f10253k = parcel.readString();
        this.f10246d = parcel.readString();
        this.f10247e = parcel.readString();
        this.f10251i = parcel.readString();
        this.f10248f = parcel.readString();
        this.f10252j = parcel.readString();
        this.f10249g = parcel.readString();
        this.f10250h = parcel.readString();
        this.f10243a = parcel.readDouble();
        this.f10244b = parcel.readDouble();
    }

    public String getAdName() {
        return this.f10252j;
    }

    public String getAddress() {
        return this.f10248f;
    }

    public String getCity() {
        return this.f10251i;
    }

    public double getLatitude() {
        return this.f10243a;
    }

    public double getLongitude() {
        return this.f10244b;
    }

    public String getPoiId() {
        return this.f10245c;
    }

    public String getPoiName() {
        return this.f10253k;
    }

    public String getPoiType() {
        return this.f10246d;
    }

    public String getPoiTypeCode() {
        return this.f10247e;
    }

    public String getProvince() {
        return this.f10250h;
    }

    public String getTel() {
        return this.f10249g;
    }

    public void setAdName(String str) {
        this.f10252j = str;
    }

    public void setAddress(String str) {
        this.f10248f = str;
    }

    public void setCity(String str) {
        this.f10251i = str;
    }

    public void setLatitude(double d11) {
        this.f10243a = d11;
    }

    public void setLongitude(double d11) {
        this.f10244b = d11;
    }

    public void setPoiId(String str) {
        this.f10245c = str;
    }

    public void setPoiName(String str) {
        this.f10253k = str;
    }

    public void setPoiType(String str) {
        this.f10246d = str;
    }

    public void setPoiTypeCode(String str) {
        this.f10247e = str;
    }

    public void setProvince(String str) {
        this.f10250h = str;
    }

    public void setTel(String str) {
        this.f10249g = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f10245c);
        parcel.writeString(this.f10253k);
        parcel.writeString(this.f10246d);
        parcel.writeString(this.f10247e);
        parcel.writeString(this.f10251i);
        parcel.writeString(this.f10248f);
        parcel.writeString(this.f10252j);
        parcel.writeString(this.f10249g);
        parcel.writeString(this.f10250h);
        parcel.writeDouble(this.f10243a);
        parcel.writeDouble(this.f10244b);
    }
}
