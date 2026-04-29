package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.CityInfo;
import com.baidu.mapapi.search.core.PoiInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SuggestAddrInfo implements Parcelable {
    public static final Parcelable.Creator<SuggestAddrInfo> CREATOR = new C4941a();

    /* renamed from: a */
    private List<PoiInfo> f13663a;

    /* renamed from: b */
    private List<PoiInfo> f13664b;

    /* renamed from: c */
    private List<List<PoiInfo>> f13665c;

    /* renamed from: d */
    private List<CityInfo> f13666d;

    /* renamed from: e */
    private List<CityInfo> f13667e;

    /* renamed from: f */
    private List<List<CityInfo>> f13668f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.route.SuggestAddrInfo$a */
    public static class C4941a implements Parcelable.Creator<SuggestAddrInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SuggestAddrInfo[] newArray(int i11) {
            return new SuggestAddrInfo[i11];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SuggestAddrInfo createFromParcel(Parcel parcel) {
            return new SuggestAddrInfo(parcel);
        }
    }

    public SuggestAddrInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SuggestAddrInfo(Parcel parcel) {
        this.f13663a = parcel.readArrayList(PoiInfo.class.getClassLoader());
        this.f13664b = parcel.readArrayList(PoiInfo.class.getClassLoader());
        this.f13665c = parcel.readArrayList(PoiInfo.class.getClassLoader());
        this.f13666d = parcel.readArrayList(CityInfo.class.getClassLoader());
        this.f13667e = parcel.readArrayList(CityInfo.class.getClassLoader());
        this.f13668f = parcel.readArrayList(CityInfo.class.getClassLoader());
    }

    public List<CityInfo> getSuggestEndCity() {
        return this.f13667e;
    }

    public List<PoiInfo> getSuggestEndNode() {
        return this.f13664b;
    }

    public List<CityInfo> getSuggestStartCity() {
        return this.f13666d;
    }

    public List<PoiInfo> getSuggestStartNode() {
        return this.f13663a;
    }

    public List<List<CityInfo>> getSuggestWpCity() {
        return this.f13668f;
    }

    public List<List<PoiInfo>> getSuggestWpNode() {
        return this.f13665c;
    }

    public void setSuggestEndCity(List<CityInfo> list) {
        this.f13667e = list;
    }

    public void setSuggestEndNode(List<PoiInfo> list) {
        this.f13664b = list;
    }

    public void setSuggestStartCity(List<CityInfo> list) {
        this.f13666d = list;
    }

    public void setSuggestStartNode(List<PoiInfo> list) {
        this.f13663a = list;
    }

    public void setSuggestWpCity(List<List<CityInfo>> list) {
        this.f13668f = list;
    }

    public void setSuggestWpNode(List<List<PoiInfo>> list) {
        this.f13665c = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeList(this.f13663a);
        parcel.writeList(this.f13664b);
        parcel.writeList(this.f13665c);
        parcel.writeList(this.f13666d);
        parcel.writeList(this.f13667e);
        parcel.writeList(this.f13668f);
    }
}
