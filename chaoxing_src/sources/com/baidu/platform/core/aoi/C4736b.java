package com.baidu.platform.core.aoi;

import com.baidu.mapapi.search.aoi.AoiSearchOption;
import com.baidu.mapapi.search.aoi.OnGetAoiSearchResultListener;
import com.baidu.platform.base.AbstractC4611a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.aoi.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4736b extends AbstractC4611a implements IAoiSearch {

    /* renamed from: g */
    private OnGetAoiSearchResultListener f13598g;

    @Override // com.baidu.platform.core.aoi.IAoiSearch
    public void destroy() {
        this.f12843c.lock();
        this.f13598g = null;
        this.f12843c.unlock();
    }

    @Override // com.baidu.platform.core.aoi.IAoiSearch
    public boolean searchAoi(AoiSearchOption aoiSearchOption) {
        C4735a c4735a = new C4735a();
        c4735a.m12740a(SearchType.AOI_SEARCH);
        return m12736a(new C4737c(aoiSearchOption), this.f13598g, c4735a);
    }

    @Override // com.baidu.platform.core.aoi.IAoiSearch
    public void setOnAoiSearchListener(OnGetAoiSearchResultListener onGetAoiSearchResultListener) {
        this.f12843c.lock();
        this.f13598g = onGetAoiSearchResultListener;
        this.f12843c.unlock();
    }
}
