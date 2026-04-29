package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class TransitRouteResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<TransitRouteResult> CREATOR = new C4944a();

    /* renamed from: a */
    private TaxiInfo f13678a;

    /* renamed from: b */
    private List<TransitRouteLine> f13679b;

    /* renamed from: c */
    private SuggestAddrInfo f13680c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.route.TransitRouteResult$a */
    public static class C4944a implements Parcelable.Creator<TransitRouteResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitRouteResult createFromParcel(Parcel parcel) {
            return new TransitRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitRouteResult[] newArray(int i11) {
            return new TransitRouteResult[i11];
        }
    }

    public TransitRouteResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TransitRouteResult(Parcel parcel) {
        this.f13678a = (TaxiInfo) parcel.readParcelable(TaxiInfo.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.f13679b = arrayList;
        parcel.readList(arrayList, TransitRouteLine.class.getClassLoader());
        this.f13680c = (SuggestAddrInfo) parcel.readParcelable(SuggestAddrInfo.class.getClassLoader());
    }

    public List<TransitRouteLine> getRouteLines() {
        return this.f13679b;
    }

    public SuggestAddrInfo getSuggestAddrInfo() {
        return this.f13680c;
    }

    public TaxiInfo getTaxiInfo() {
        return this.f13678a;
    }

    public void setRoutelines(List<TransitRouteLine> list) {
        this.f13679b = list;
    }

    public void setSuggestAddrInfo(SuggestAddrInfo suggestAddrInfo) {
        this.f13680c = suggestAddrInfo;
    }

    public void setTaxiInfo(TaxiInfo taxiInfo) {
        this.f13678a = taxiInfo;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f13678a, 1);
        parcel.writeList(this.f13679b);
        parcel.writeParcelable(this.f13680c, 1);
    }
}
