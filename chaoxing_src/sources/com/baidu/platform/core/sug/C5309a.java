package com.baidu.platform.core.sug;

import com.baidu.mapapi.search.sug.OnGetSuggestionResultListener;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.platform.base.AbstractC5137a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.sug.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5309a extends AbstractC5137a implements ISuggestionSearch {

    /* renamed from: g */
    private OnGetSuggestionResultListener f15350g = null;

    @Override // com.baidu.platform.core.sug.ISuggestionSearch
    public void destroy() {
        this.f14570c.lock();
        this.f15350g = null;
        this.f14570c.unlock();
    }

    @Override // com.baidu.platform.core.sug.ISuggestionSearch
    public boolean requestSuggestion(SuggestionSearchOption suggestionSearchOption) {
        C5310b c5310b = new C5310b();
        c5310b.m16021a(SearchType.SUGGESTION_SEARCH_TYPE);
        return m16017a(new C5311c(suggestionSearchOption), this.f15350g, c5310b);
    }

    @Override // com.baidu.platform.core.sug.ISuggestionSearch
    public void setOnGetSuggestionResultListener(OnGetSuggestionResultListener onGetSuggestionResultListener) {
        this.f14570c.lock();
        this.f15350g = onGetSuggestionResultListener;
        this.f14570c.unlock();
    }
}
