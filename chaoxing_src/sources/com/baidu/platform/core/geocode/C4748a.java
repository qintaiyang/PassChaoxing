package com.baidu.platform.core.geocode;

import com.baidu.mapapi.search.geocode.GeoCodeOption;
import com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.platform.base.AbstractC4611a;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.geocode.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4748a extends AbstractC4611a implements IGeoCoder {

    /* renamed from: g */
    OnGetGeoCoderResultListener f13605g = null;

    @Override // com.baidu.platform.core.geocode.IGeoCoder
    public void destroy() {
        this.f12843c.lock();
        this.f13605g = null;
        this.f12843c.unlock();
    }

    @Override // com.baidu.platform.core.geocode.IGeoCoder
    public boolean geocode(GeoCodeOption geoCodeOption) {
        C4749b c4749b = new C4749b();
        AbstractC4613c c4750c = new C4750c(geoCodeOption);
        c4749b.m12740a(SearchType.GEO_CODER);
        if (geoCodeOption != null) {
            c4749b.m13364b(geoCodeOption.getAddress());
        }
        return m12736a(c4750c, this.f13605g, c4749b);
    }

    @Override // com.baidu.platform.core.geocode.IGeoCoder
    public boolean reverseGeoCode(ReverseGeoCodeOption reverseGeoCodeOption) {
        C4751d c4751d = new C4751d();
        C4752e c4752e = new C4752e(reverseGeoCodeOption);
        c4751d.m12740a(SearchType.REVERSE_GEO_CODER);
        return m12736a(c4752e, this.f13605g, c4751d);
    }

    @Override // com.baidu.platform.core.geocode.IGeoCoder
    public void setOnGetGeoCodeResultListener(OnGetGeoCoderResultListener onGetGeoCoderResultListener) {
        this.f12843c.lock();
        this.f13605g = onGetGeoCoderResultListener;
        this.f12843c.unlock();
    }
}
