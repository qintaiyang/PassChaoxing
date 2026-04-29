package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TransitResultNode implements Parcelable {
    public static final Parcelable.Creator<TransitResultNode> CREATOR = new C4912a();

    /* renamed from: a */
    private int f13498a;

    /* renamed from: b */
    private String f13499b;

    /* renamed from: c */
    private LatLng f13500c;

    /* renamed from: d */
    private String f13501d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.TransitResultNode$a */
    public static class C4912a implements Parcelable.Creator<TransitResultNode> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitResultNode createFromParcel(Parcel parcel) {
            return new TransitResultNode(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitResultNode[] newArray(int i11) {
            return new TransitResultNode[i11];
        }
    }

    public TransitResultNode(int i11, String str, LatLng latLng, String str2) {
        this.f13498a = i11;
        this.f13499b = str;
        this.f13500c = latLng;
        this.f13501d = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCityId() {
        return this.f13498a;
    }

    public String getCityName() {
        return this.f13499b;
    }

    public LatLng getLocation() {
        return this.f13500c;
    }

    public String getSearchWord() {
        return this.f13501d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f13498a);
        parcel.writeString(this.f13499b);
        parcel.writeValue(this.f13500c);
        parcel.writeString(this.f13501d);
    }

    public TransitResultNode(Parcel parcel) {
        this.f13499b = null;
        this.f13500c = null;
        this.f13501d = null;
        this.f13498a = parcel.readInt();
        this.f13499b = parcel.readString();
        this.f13500c = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f13501d = parcel.readString();
    }
}
