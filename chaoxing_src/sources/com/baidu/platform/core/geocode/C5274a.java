package com.baidu.platform.core.geocode;

import com.baidu.mapapi.search.geocode.GeoCodeOption;
import com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.platform.base.AbstractC5137a;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.geocode.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5274a extends AbstractC5137a implements IGeoCoder {

    /* renamed from: g */
    OnGetGeoCoderResultListener f15332g = null;

    @Override // com.baidu.platform.core.geocode.IGeoCoder
    public void destroy() {
        this.f14570c.lock();
        this.f15332g = null;
        this.f14570c.unlock();
    }

    @Override // com.baidu.platform.core.geocode.IGeoCoder
    public boolean geocode(GeoCodeOption geoCodeOption) {
        C5275b c5275b = new C5275b();
        AbstractC5139c c5276c = new C5276c(geoCodeOption);
        c5275b.m16021a(SearchType.GEO_CODER);
        if (geoCodeOption != null) {
            c5275b.m16645b(geoCodeOption.getAddress());
        }
        return m16017a(c5276c, this.f15332g, c5275b);
    }

    @Override // com.baidu.platform.core.geocode.IGeoCoder
    public boolean reverseGeoCode(ReverseGeoCodeOption reverseGeoCodeOption) {
        C5277d c5277d = new C5277d();
        C5278e c5278e = new C5278e(reverseGeoCodeOption);
        c5277d.m16021a(SearchType.REVERSE_GEO_CODER);
        return m16017a(c5278e, this.f15332g, c5277d);
    }

    @Override // com.baidu.platform.core.geocode.IGeoCoder
    public void setOnGetGeoCodeResultListener(OnGetGeoCoderResultListener onGetGeoCoderResultListener) {
        this.f14570c.lock();
        this.f15332g = onGetGeoCoderResultListener;
        this.f14570c.unlock();
    }
}
