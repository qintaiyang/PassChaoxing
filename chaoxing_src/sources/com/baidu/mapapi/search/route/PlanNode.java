package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PlanNode implements Parcelable {
    public static final Parcelable.Creator<PlanNode> CREATOR = new C4940a();

    /* renamed from: a */
    private LatLng f13655a;

    /* renamed from: b */
    private String f13656b;

    /* renamed from: c */
    private String f13657c;

    /* renamed from: d */
    private String f13658d;

    /* renamed from: e */
    private String f13659e;

    /* renamed from: f */
    private String f13660f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.route.PlanNode$a */
    public static class C4940a implements Parcelable.Creator<PlanNode> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlanNode createFromParcel(Parcel parcel) {
            return new PlanNode(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlanNode[] newArray(int i11) {
            return new PlanNode[i11];
        }
    }

    public PlanNode(LatLng latLng, String str, String str2, String str3) {
        this.f13656b = null;
        this.f13659e = null;
        this.f13660f = null;
        this.f13655a = latLng;
        this.f13658d = str;
        this.f13657c = str2;
        if (str2 != null) {
            this.f13656b = str2;
        }
        if (str != null) {
            this.f13656b = str;
        }
        this.f13659e = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static PlanNode withCityCodeAndPlaceName(int i11, String str) {
        return new PlanNode(null, null, String.valueOf(i11), str);
    }

    public static PlanNode withCityCodeAndPlaceNameAndPoiId(int i11, String str, String str2) {
        return new PlanNode(null, null, String.valueOf(i11), str, str2);
    }

    public static PlanNode withCityNameAndPlaceName(String str, String str2) {
        return new PlanNode(null, str, null, str2);
    }

    public static PlanNode withCityNameAndPlaceNameAndPoiId(String str, String str2, String str3) {
        return new PlanNode(null, str, null, str2, str3);
    }

    public static PlanNode withLocation(LatLng latLng) {
        return new PlanNode(latLng, null, null, null);
    }

    public static PlanNode withLocationAndPoiId(LatLng latLng, String str) {
        return new PlanNode(latLng, null, null, null, str);
    }

    public String getCity() {
        return this.f13656b;
    }

    public String getCityCode() {
        return this.f13657c;
    }

    public String getCityName() {
        return this.f13658d;
    }

    public LatLng getLocation() {
        return this.f13655a;
    }

    public String getName() {
        return this.f13659e;
    }

    public String getPoiId() {
        return this.f13660f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeValue(this.f13655a);
        parcel.writeString(this.f13656b);
        parcel.writeString(this.f13659e);
    }

    public PlanNode(LatLng latLng, String str, String str2, String str3, String str4) {
        this.f13656b = null;
        this.f13659e = null;
        this.f13660f = null;
        this.f13655a = latLng;
        this.f13658d = str;
        this.f13657c = str2;
        if (str2 != null) {
            this.f13656b = str2;
        }
        if (str != null) {
            this.f13656b = str;
        }
        this.f13659e = str3;
        this.f13660f = str4;
    }

    public PlanNode(Parcel parcel) {
        this.f13655a = null;
        this.f13656b = null;
        this.f13657c = null;
        this.f13658d = null;
        this.f13659e = null;
        this.f13660f = null;
        this.f13655a = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f13656b = parcel.readString();
        this.f13659e = parcel.readString();
    }
}
