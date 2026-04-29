package com.chaoxing.mobile.study.home.search;

import am.C0163c;
import am.C0164d;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bm.C2994b;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SearchHistoryFragment;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SearchSourceFragment2 extends BaseFragment {

    /* renamed from: o */
    public static final String f83666o = "keyword";

    /* renamed from: e */
    public Activity f83667e;

    /* renamed from: f */
    public SearchSourceTipFragment f83668f;

    /* renamed from: g */
    public SearchHistoryFragment f83669g;

    /* renamed from: h */
    public InterfaceC22650b f83670h;

    /* renamed from: i */
    public String f83671i;

    /* renamed from: l */
    public C2994b f83674l;

    /* renamed from: j */
    public int f83672j = 42;

    /* renamed from: k */
    public List<C0163c> f83673k = new ArrayList();

    /* renamed from: m */
    public InterfaceC22649a f83675m = new C22639a();

    /* renamed from: n */
    public SearchHistoryFragment.InterfaceC8270d f83676n = new C22640b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchSourceFragment2$a */
    public class C22639a implements InterfaceC22649a {
        public C22639a() {
        }

        @Override // com.chaoxing.mobile.study.home.search.InterfaceC22649a
        /* renamed from: a */
        public void mo90688a(String kw2) {
            SearchSourceFragment2.this.m90683w9(kw2);
            SearchSourceFragment2.this.m90685t9(false, kw2);
            if (SearchSourceFragment2.this.f83670h != null) {
                SearchSourceFragment2.this.f83670h.mo90707a(kw2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchSourceFragment2$b */
    public class C22640b implements SearchHistoryFragment.InterfaceC8270d {
        public C22640b() {
        }

        @Override // com.chaoxing.mobile.app.SearchHistoryFragment.InterfaceC8270d
        /* renamed from: d */
        public void mo31670d(String kw2) {
            SearchSourceFragment2.this.m90683w9(kw2);
            if (SearchSourceFragment2.this.f83670h != null) {
                SearchSourceFragment2.this.f83670h.mo90707a(kw2);
            }
            SearchSourceFragment2.this.m90685t9(false, kw2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchSourceFragment2$c */
    public class C22641c implements InterfaceC40499d<List<C0163c>> {
        public C22641c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<C0163c> searchHistories) {
            SearchSourceFragment2.this.f83673k.clear();
            SearchSourceFragment2.this.f83673k.addAll(searchHistories);
            if (C33960f.m137137m(SearchSourceFragment2.this.f83671i)) {
                SearchSourceFragment2 searchSourceFragment2 = SearchSourceFragment2.this;
                searchSourceFragment2.m90683w9(searchSourceFragment2.f83671i);
                SearchSourceFragment2.this.f83671i = null;
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* renamed from: j9 */
    public static /* synthetic */ List m90674j9(SearchSourceFragment2 searchSourceFragment2) {
        List<C0163c> listM4534k = searchSourceFragment2.f83674l.m4534k(searchSourceFragment2.f83672j);
        return listM4534k == null ? new ArrayList() : listM4534k;
    }

    /* renamed from: s9 */
    public static SearchSourceFragment2 m90682s9() {
        return new SearchSourceFragment2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w9 */
    public void m90683w9(String keyword) {
        int iM90680q9 = m90680q9(keyword, this.f83673k);
        if (iM90680q9 < 0 || iM90680q9 >= this.f83673k.size()) {
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(keyword);
            c0163c.m924j(this.f83672j);
            this.f83673k.add(0, c0163c);
            this.f83674l.m4536n(c0163c);
        } else {
            C0163c c0163c2 = this.f83673k.get(iM90680q9);
            if (c0163c2 != null) {
                c0163c2.m920f(c0163c2.m915a() + 1);
                c0163c2.m923i(System.currentTimeMillis());
                this.f83674l.m4538p(c0163c2);
            }
        }
        this.f83669g.m31724x9();
    }

    /* renamed from: p9 */
    public final void m90684p9() {
        SearchSourceTipFragment searchSourceTipFragment = new SearchSourceTipFragment();
        this.f83668f = searchSourceTipFragment;
        searchSourceTipFragment.m90701n9(this.f83675m);
        getChildFragmentManager().beginTransaction().add(C8207R.id.flContainer, this.f83668f).commitAllowingStateLoss();
        this.f83669g = new SearchHistoryFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(C0164d.f693a, 42);
        this.f83669g.setArguments(bundle);
        this.f83669g.m31721t9(this.f83676n);
        getChildFragmentManager().beginTransaction().add(C8207R.id.flContainer, this.f83669g).commitAllowingStateLoss();
    }

    /* renamed from: t9 */
    public void m90685t9(boolean isAutoSearch, String searchWord) {
        if (isAutoSearch) {
            this.f83668f.m90700d(searchWord);
            getChildFragmentManager().beginTransaction().hide(this.f83669g).show(this.f83668f).commitAllowingStateLoss();
        } else if (C33960f.m137127c(searchWord)) {
            getChildFragmentManager().beginTransaction().show(this.f83669g).hide(this.f83668f).commitAllowingStateLoss();
        } else {
            m90683w9(searchWord);
            getChildFragmentManager().beginTransaction().hide(this.f83669g).hide(this.f83668f).commitAllowingStateLoss();
        }
    }

    /* renamed from: u9 */
    public void m90686u9(InterfaceC22650b callback) {
        this.f83670h = callback;
    }

    /* renamed from: q9 */
    private static int m90680q9(String keyword, List<C0163c> historyKeyword) {
        Iterator<C0163c> it = historyKeyword.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().m916b().equals(keyword)) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: r9 */
    private void m90681r9() {
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.study.home.search.c
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return SearchSourceFragment2.m90674j9(this.f83699a);
            }
        }).mo31204a(this, new C22641c());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f83667e = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f83671i = arguments.getString("keyword");
        }
        if (C26117w.m106865q(this.f83671i)) {
            this.f83667e.getWindow().setSoftInputMode(4);
        } else {
            this.f83667e.getWindow().setSoftInputMode(2);
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_search_source2, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.f83674l = C2994b.m4529l(this.f83667e);
        m90684p9();
        m90681r9();
    }

    /* renamed from: v9 */
    public void m90687v9() {
        getChildFragmentManager().beginTransaction().show(this.f83669g).hide(this.f83668f).commitAllowingStateLoss();
    }
}
