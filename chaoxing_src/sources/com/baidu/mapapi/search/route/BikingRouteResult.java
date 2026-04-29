package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BikingRouteResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<BikingRouteResult> CREATOR = new C4930a();

    /* renamed from: a */
    private List<BikingRouteLine> f13584a;

    /* renamed from: b */
    private SuggestAddrInfo f13585b;

    /* renamed from: c */
    private String f13586c = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.route.BikingRouteResult$a */
    public static class C4930a implements Parcelable.Creator<BikingRouteResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BikingRouteResult createFromParcel(Parcel parcel) {
            return new BikingRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BikingRouteResult[] newArray(int i11) {
            return new BikingRouteResult[i11];
        }
    }

    public BikingRouteResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMessage() {
        return this.f13586c;
    }

    public List<BikingRouteLine> getRouteLines() {
        return this.f13584a;
    }

    public SuggestAddrInfo getSuggestAddrInfo() {
        return this.f13585b;
    }

    public void setMessage(String str) {
        this.f13586c = str;
    }

    public void setRouteLines(List<BikingRouteLine> list) {
        this.f13584a = list;
    }

    public void setSuggestAddrInfo(SuggestAddrInfo suggestAddrInfo) {
        this.f13585b = suggestAddrInfo;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeList(this.f13584a);
        parcel.writeParcelable(this.f13585b, 1);
    }

    public BikingRouteResult(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.f13584a = arrayList;
        parcel.readList(arrayList, BikingRouteLine.class.getClassLoader());
        this.f13585b = (SuggestAddrInfo) parcel.readParcelable(SuggestAddrInfo.class.getClassLoader());
    }
}
