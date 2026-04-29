package com.baidu.platform.core.district;

import com.baidu.mapapi.search.district.DistrictSearchOption;
import com.baidu.mapapi.search.district.OnGetDistricSearchResultListener;
import com.baidu.platform.base.AbstractC4611a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.district.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4747d extends AbstractC4611a implements IDistrictSearch {

    /* renamed from: g */
    private OnGetDistricSearchResultListener f13604g = null;

    @Override // com.baidu.platform.core.district.IDistrictSearch
    public void destroy() {
        this.f12843c.lock();
        this.f13604g = null;
        this.f12843c.unlock();
    }

    @Override // com.baidu.platform.core.district.IDistrictSearch
    public boolean searchDistrict(DistrictSearchOption districtSearchOption) {
        C4745b c4745b = new C4745b();
        c4745b.m12740a(SearchType.DISTRICT_SEARCH);
        return m12736a(new C4744a(districtSearchOption), this.f13604g, c4745b);
    }

    @Override // com.baidu.platform.core.district.IDistrictSearch
    public void setOnDistrictSearchListener(OnGetDistricSearchResultListener onGetDistricSearchResultListener) {
        this.f12843c.lock();
        this.f13604g = onGetDistricSearchResultListener;
        this.f12843c.unlock();
    }
}
