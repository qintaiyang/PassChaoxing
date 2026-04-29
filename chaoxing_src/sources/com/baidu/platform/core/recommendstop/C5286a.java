package com.baidu.platform.core.recommendstop;

import com.baidu.mapapi.search.recommendstop.OnGetRecommendStopResultListener;
import com.baidu.mapapi.search.recommendstop.RecommendStopSearchOption;
import com.baidu.platform.base.AbstractC5137a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.recommendstop.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5286a extends AbstractC5137a implements IRecommendStop {

    /* renamed from: g */
    private OnGetRecommendStopResultListener f15342g = null;

    @Override // com.baidu.platform.core.recommendstop.IRecommendStop
    public void destroy() {
        this.f14570c.lock();
        this.f15342g = null;
        this.f14570c.unlock();
    }

    @Override // com.baidu.platform.core.recommendstop.IRecommendStop
    public boolean requestRecommendStop(RecommendStopSearchOption recommendStopSearchOption) {
        C5287b c5287b = new C5287b();
        c5287b.m16021a(SearchType.RECOMMEND_STOP);
        return m16017a(new C5288c(recommendStopSearchOption), this.f15342g, c5287b);
    }

    @Override // com.baidu.platform.core.recommendstop.IRecommendStop
    public void setOnGetRecommendStopResultListener(OnGetRecommendStopResultListener onGetRecommendStopResultListener) {
        this.f14570c.lock();
        this.f15342g = onGetRecommendStopResultListener;
        this.f14570c.unlock();
    }
}
