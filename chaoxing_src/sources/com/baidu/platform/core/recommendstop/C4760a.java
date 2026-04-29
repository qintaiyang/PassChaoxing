package com.baidu.platform.core.recommendstop;

import com.baidu.mapapi.search.recommendstop.OnGetRecommendStopResultListener;
import com.baidu.mapapi.search.recommendstop.RecommendStopSearchOption;
import com.baidu.platform.base.AbstractC4611a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.recommendstop.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4760a extends AbstractC4611a implements IRecommendStop {

    /* renamed from: g */
    private OnGetRecommendStopResultListener f13615g = null;

    @Override // com.baidu.platform.core.recommendstop.IRecommendStop
    public void destroy() {
        this.f12843c.lock();
        this.f13615g = null;
        this.f12843c.unlock();
    }

    @Override // com.baidu.platform.core.recommendstop.IRecommendStop
    public boolean requestRecommendStop(RecommendStopSearchOption recommendStopSearchOption) {
        C4761b c4761b = new C4761b();
        c4761b.m12740a(SearchType.RECOMMEND_STOP);
        return m12736a(new C4762c(recommendStopSearchOption), this.f13615g, c4761b);
    }

    @Override // com.baidu.platform.core.recommendstop.IRecommendStop
    public void setOnGetRecommendStopResultListener(OnGetRecommendStopResultListener onGetRecommendStopResultListener) {
        this.f12843c.lock();
        this.f13615g = onGetRecommendStopResultListener;
        this.f12843c.unlock();
    }
}
