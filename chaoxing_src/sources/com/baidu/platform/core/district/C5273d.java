package com.baidu.platform.core.district;

import com.baidu.mapapi.search.district.DistrictSearchOption;
import com.baidu.mapapi.search.district.OnGetDistricSearchResultListener;
import com.baidu.platform.base.AbstractC5137a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.district.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5273d extends AbstractC5137a implements IDistrictSearch {

    /* renamed from: g */
    private OnGetDistricSearchResultListener f15331g = null;

    @Override // com.baidu.platform.core.district.IDistrictSearch
    public void destroy() {
        this.f14570c.lock();
        this.f15331g = null;
        this.f14570c.unlock();
    }

    @Override // com.baidu.platform.core.district.IDistrictSearch
    public boolean searchDistrict(DistrictSearchOption districtSearchOption) {
        C5271b c5271b = new C5271b();
        c5271b.m16021a(SearchType.DISTRICT_SEARCH);
        return m16017a(new C5270a(districtSearchOption), this.f15331g, c5271b);
    }

    @Override // com.baidu.platform.core.district.IDistrictSearch
    public void setOnDistrictSearchListener(OnGetDistricSearchResultListener onGetDistricSearchResultListener) {
        this.f14570c.lock();
        this.f15331g = onGetDistricSearchResultListener;
        this.f14570c.unlock();
    }
}
