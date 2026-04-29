package com.baidu.platform.core.sug;

import com.baidu.mapapi.search.sug.OnGetSuggestionResultListener;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.platform.base.AbstractC4611a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.sug.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4783a extends AbstractC4611a implements ISuggestionSearch {

    /* renamed from: g */
    private OnGetSuggestionResultListener f13623g = null;

    @Override // com.baidu.platform.core.sug.ISuggestionSearch
    public void destroy() {
        this.f12843c.lock();
        this.f13623g = null;
        this.f12843c.unlock();
    }

    @Override // com.baidu.platform.core.sug.ISuggestionSearch
    public boolean requestSuggestion(SuggestionSearchOption suggestionSearchOption) {
        C4784b c4784b = new C4784b();
        c4784b.m12740a(SearchType.SUGGESTION_SEARCH_TYPE);
        return m12736a(new C4785c(suggestionSearchOption), this.f13623g, c4784b);
    }

    @Override // com.baidu.platform.core.sug.ISuggestionSearch
    public void setOnGetSuggestionResultListener(OnGetSuggestionResultListener onGetSuggestionResultListener) {
        this.f12843c.lock();
        this.f13623g = onGetSuggestionResultListener;
        this.f12843c.unlock();
    }
}
