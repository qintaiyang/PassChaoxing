package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PoiChildrenInfo implements Parcelable {
    public static final Parcelable.Creator<PoiChildrenInfo> CREATOR = new C4901a();

    /* renamed from: a */
    private String f13441a;

    /* renamed from: b */
    private String f13442b;

    /* renamed from: c */
    private String f13443c;

    /* renamed from: d */
    private String f13444d;

    /* renamed from: e */
    private LatLng f13445e;

    /* renamed from: f */
    private String f13446f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.PoiChildrenInfo$a */
    public static class C4901a implements Parcelable.Creator<PoiChildrenInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiChildrenInfo createFromParcel(Parcel parcel) {
            return new PoiChildrenInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiChildrenInfo[] newArray(int i11) {
            return new PoiChildrenInfo[i11];
        }
    }

    public PoiChildrenInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PoiChildrenInfo(Parcel parcel) {
        this.f13441a = parcel.readString();
        this.f13442b = parcel.readString();
        this.f13443c = parcel.readString();
        this.f13444d = parcel.readString();
        this.f13445e = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.f13446f = parcel.readString();
    }

    public String getAddress() {
        return this.f13446f;
    }

    public LatLng getLocation() {
        return this.f13445e;
    }

    public String getName() {
        return this.f13442b;
    }

    public String getShowName() {
        return this.f13443c;
    }

    public String getTag() {
        return this.f13444d;
    }

    public String getUid() {
        return this.f13441a;
    }

    public void setAddress(String str) {
        this.f13446f = str;
    }

    public void setLocation(LatLng latLng) {
        this.f13445e = latLng;
    }

    public void setName(String str) {
        this.f13442b = str;
    }

    public void setShowName(String str) {
        this.f13443c = str;
    }

    public void setTag(String str) {
        this.f13444d = str;
    }

    public void setUid(String str) {
        this.f13441a = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("PoiChildrenInfo: ");
        stringBuffer.append("uid = ");
        stringBuffer.append(this.f13441a);
        stringBuffer.append("; name = ");
        stringBuffer.append(this.f13442b);
        stringBuffer.append("; showName = ");
        stringBuffer.append(this.f13443c);
        stringBuffer.append("; tag = ");
        stringBuffer.append(this.f13444d);
        stringBuffer.append("; location = ");
        LatLng latLng = this.f13445e;
        if (latLng != null) {
            stringBuffer.append(latLng.toString());
        } else {
            stringBuffer.append("null");
        }
        stringBuffer.append("; address = ");
        stringBuffer.append(this.f13446f);
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13441a);
        parcel.writeString(this.f13442b);
        parcel.writeString(this.f13443c);
        parcel.writeString(this.f13444d);
        parcel.writeParcelable(this.f13445e, i11);
        parcel.writeString(this.f13446f);
    }
}
