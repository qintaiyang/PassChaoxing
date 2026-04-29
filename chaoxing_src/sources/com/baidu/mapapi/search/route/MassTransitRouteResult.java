package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import com.baidu.mapapi.search.core.TransitResultNode;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MassTransitRouteResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<MassTransitRouteResult> CREATOR = new C4939a();

    /* renamed from: a */
    private TransitResultNode f13649a;

    /* renamed from: b */
    private TransitResultNode f13650b;

    /* renamed from: c */
    private TaxiInfo f13651c;

    /* renamed from: d */
    private int f13652d;

    /* renamed from: e */
    private List<MassTransitRouteLine> f13653e;

    /* renamed from: f */
    private SuggestAddrInfo f13654f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.route.MassTransitRouteResult$a */
    public static class C4939a implements Parcelable.Creator<MassTransitRouteResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MassTransitRouteResult createFromParcel(Parcel parcel) {
            return new MassTransitRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MassTransitRouteResult[] newArray(int i11) {
            return new MassTransitRouteResult[i11];
        }
    }

    public MassTransitRouteResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MassTransitRouteResult(Parcel parcel) {
        this.f13649a = (TransitResultNode) parcel.readParcelable(TransitResultNode.class.getClassLoader());
        this.f13650b = (TransitResultNode) parcel.readParcelable(TransitResultNode.class.getClassLoader());
        this.f13651c = (TaxiInfo) parcel.readParcelable(TaxiInfo.class.getClassLoader());
        this.f13652d = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        this.f13653e = arrayList;
        parcel.readList(arrayList, MassTransitRouteLine.class.getClassLoader());
        this.f13654f = (SuggestAddrInfo) parcel.readParcelable(SuggestAddrInfo.class.getClassLoader());
    }

    public TransitResultNode getDestination() {
        return this.f13650b;
    }

    public TransitResultNode getOrigin() {
        return this.f13649a;
    }

    public List<MassTransitRouteLine> getRouteLines() {
        return this.f13653e;
    }

    public SuggestAddrInfo getSuggestAddrInfo() {
        return this.f13654f;
    }

    public TaxiInfo getTaxiInfo() {
        return this.f13651c;
    }

    public int getTotal() {
        return this.f13652d;
    }

    public void setDestination(TransitResultNode transitResultNode) {
        this.f13650b = transitResultNode;
    }

    public void setOrigin(TransitResultNode transitResultNode) {
        this.f13649a = transitResultNode;
    }

    public void setRoutelines(List<MassTransitRouteLine> list) {
        this.f13653e = list;
    }

    public void setSuggestAddrInfo(SuggestAddrInfo suggestAddrInfo) {
        this.f13654f = suggestAddrInfo;
    }

    public void setTaxiInfo(TaxiInfo taxiInfo) {
        this.f13651c = taxiInfo;
    }

    public void setTotal(int i11) {
        this.f13652d = i11;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f13649a, 1);
        parcel.writeParcelable(this.f13650b, 1);
        parcel.writeParcelable(this.f13651c, 1);
        parcel.writeInt(this.f13652d);
        parcel.writeList(this.f13653e);
        parcel.writeParcelable(this.f13654f, 1);
    }
}
