package com.baidu.mapapi.search.geocode;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.SearchResult;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class GeoCodeResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<GeoCodeResult> CREATOR = new C4916a();

    /* renamed from: a */
    private LatLng f13509a;

    /* renamed from: b */
    private String f13510b;

    /* renamed from: c */
    private int f13511c;

    /* renamed from: d */
    private int f13512d;

    /* renamed from: e */
    private String f13513e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.geocode.GeoCodeResult$a */
    public static class C4916a implements Parcelable.Creator<GeoCodeResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeoCodeResult createFromParcel(Parcel parcel) {
            return new GeoCodeResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeoCodeResult[] newArray(int i11) {
            return new GeoCodeResult[i11];
        }
    }

    public GeoCodeResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GeoCodeResult(Parcel parcel) {
        this.f13509a = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f13510b = parcel.readString();
        this.f13511c = parcel.readInt();
        this.f13512d = parcel.readInt();
        this.f13513e = parcel.readString();
    }

    @Deprecated
    public String getAddress() {
        return this.f13510b;
    }

    public int getConfidence() {
        return this.f13512d;
    }

    public String getLevel() {
        return this.f13513e;
    }

    public LatLng getLocation() {
        return this.f13509a;
    }

    public int getPrecise() {
        return this.f13511c;
    }

    @Deprecated
    public void setAddress(String str) {
        this.f13510b = str;
    }

    public void setConfidence(int i11) {
        this.f13512d = i11;
    }

    public void setLevel(String str) {
        this.f13513e = str;
    }

    public void setLocation(LatLng latLng) {
        this.f13509a = latLng;
    }

    public void setPrecise(int i11) {
        this.f13511c = i11;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("GeoCodeResult: \n");
        stringBuffer.append("location = ");
        stringBuffer.append(this.f13509a);
        stringBuffer.append("; precise = ");
        stringBuffer.append(this.f13511c);
        stringBuffer.append("; confidence = ");
        stringBuffer.append(this.f13512d);
        stringBuffer.append("; level = ");
        stringBuffer.append(this.f13513e);
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeValue(this.f13509a);
        parcel.writeString(this.f13510b);
        parcel.writeInt(this.f13511c);
        parcel.writeInt(this.f13512d);
        parcel.writeString(this.f13513e);
    }
}
