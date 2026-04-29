package com.baidu.mapapi.search.poi;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.CityInfo;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PoiResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<PoiResult> CREATOR = new C4926a();

    /* renamed from: a */
    private int f13557a;

    /* renamed from: b */
    private int f13558b;

    /* renamed from: c */
    private int f13559c;

    /* renamed from: d */
    private int f13560d;

    /* renamed from: e */
    private List<PoiInfo> f13561e;

    /* renamed from: f */
    private boolean f13562f;

    /* renamed from: g */
    private List<PoiAddrInfo> f13563g;

    /* renamed from: h */
    private List<CityInfo> f13564h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.poi.PoiResult$a */
    public static class C4926a implements Parcelable.Creator<PoiResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiResult createFromParcel(Parcel parcel) {
            return new PoiResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiResult[] newArray(int i11) {
            return new PoiResult[i11];
        }
    }

    public PoiResult() {
        this.f13557a = 0;
        this.f13558b = 0;
        this.f13559c = 0;
        this.f13560d = 0;
        this.f13562f = false;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<PoiAddrInfo> getAllAddr() {
        return this.f13563g;
    }

    public List<PoiInfo> getAllPoi() {
        return this.f13561e;
    }

    public int getCurrentPageCapacity() {
        return this.f13559c;
    }

    public int getCurrentPageNum() {
        return this.f13557a;
    }

    public List<CityInfo> getSuggestCityList() {
        return this.f13564h;
    }

    public int getTotalPageNum() {
        return this.f13558b;
    }

    public int getTotalPoiNum() {
        return this.f13560d;
    }

    public boolean isHasAddrInfo() {
        return this.f13562f;
    }

    public void setAddrInfo(List<PoiAddrInfo> list) {
        this.f13563g = list;
    }

    public void setCurrentPageCapacity(int i11) {
        this.f13559c = i11;
    }

    public void setCurrentPageNum(int i11) {
        this.f13557a = i11;
    }

    public void setHasAddrInfo(boolean z11) {
        this.f13562f = z11;
    }

    public void setPoiInfo(List<PoiInfo> list) {
        this.f13561e = list;
    }

    public void setSuggestCityList(List<CityInfo> list) {
        this.f13564h = list;
    }

    public void setTotalPageNum(int i11) {
        this.f13558b = i11;
    }

    public void setTotalPoiNum(int i11) {
        this.f13560d = i11;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f13557a);
        parcel.writeInt(this.f13558b);
        parcel.writeInt(this.f13559c);
        parcel.writeInt(this.f13560d);
        parcel.writeTypedList(this.f13561e);
        parcel.writeByte(this.f13562f ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.f13564h);
    }

    public PoiResult(SearchResult.ERRORNO errorno) {
        super(errorno);
        this.f13557a = 0;
        this.f13558b = 0;
        this.f13559c = 0;
        this.f13560d = 0;
        this.f13562f = false;
    }

    public PoiResult(Parcel parcel) {
        super(parcel);
        this.f13557a = 0;
        this.f13558b = 0;
        this.f13559c = 0;
        this.f13560d = 0;
        this.f13562f = false;
        this.f13557a = parcel.readInt();
        this.f13558b = parcel.readInt();
        this.f13559c = parcel.readInt();
        this.f13560d = parcel.readInt();
        this.f13561e = parcel.createTypedArrayList(PoiInfo.CREATOR);
        this.f13562f = parcel.readByte() != 0;
        this.f13564h = parcel.createTypedArrayList(CityInfo.CREATOR);
    }
}
