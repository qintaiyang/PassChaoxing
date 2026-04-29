package com.baidu.platform.core.aoi;

import com.baidu.mapapi.search.aoi.AoiSearchOption;
import com.baidu.mapapi.search.aoi.OnGetAoiSearchResultListener;
import com.baidu.platform.base.AbstractC5137a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.aoi.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5262b extends AbstractC5137a implements IAoiSearch {

    /* renamed from: g */
    private OnGetAoiSearchResultListener f15325g;

    @Override // com.baidu.platform.core.aoi.IAoiSearch
    public void destroy() {
        this.f14570c.lock();
        this.f15325g = null;
        this.f14570c.unlock();
    }

    @Override // com.baidu.platform.core.aoi.IAoiSearch
    public boolean searchAoi(AoiSearchOption aoiSearchOption) {
        C5261a c5261a = new C5261a();
        c5261a.m16021a(SearchType.AOI_SEARCH);
        return m16017a(new C5263c(aoiSearchOption), this.f15325g, c5261a);
    }

    @Override // com.baidu.platform.core.aoi.IAoiSearch
    public void setOnAoiSearchListener(OnGetAoiSearchResultListener onGetAoiSearchResultListener) {
        this.f14570c.lock();
        this.f15325g = onGetAoiSearchResultListener;
        this.f14570c.unlock();
    }
}
