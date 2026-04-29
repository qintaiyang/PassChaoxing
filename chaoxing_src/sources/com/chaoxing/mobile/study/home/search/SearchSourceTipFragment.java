package com.chaoxing.mobile.study.home.search;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.search.SearchSourceTipAdapter;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SearchSourceTipFragment extends BaseFragment {

    /* renamed from: e */
    public SearchSourceTipViewModel f83688e;

    /* renamed from: h */
    public RecyclerView f83691h;

    /* renamed from: i */
    public SearchSourceTipAdapter f83692i;

    /* renamed from: j */
    public InterfaceC22649a f83693j;

    /* renamed from: f */
    public Handler f83689f = new Handler();

    /* renamed from: g */
    public String f83690g = "";

    /* renamed from: k */
    public Runnable f83694k = new RunnableC22647c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchSourceTipFragment$a */
    public class C22645a implements Observer<C32518b<List<String>>> {
        public C22645a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<List<String>> apiResponse) {
            if (apiResponse.m132376g()) {
                List<String> list = apiResponse.f125855c;
                SearchSourceTipFragment.this.f83692i.m90693q(SearchSourceTipFragment.this.f83690g);
                SearchSourceTipFragment.this.f83692i.m90691o(list);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchSourceTipFragment$b */
    public class C22646b implements SearchSourceTipAdapter.InterfaceC22643b {
        public C22646b() {
        }

        @Override // com.chaoxing.mobile.study.home.search.SearchSourceTipAdapter.InterfaceC22643b
        /* renamed from: a */
        public void mo90694a(String word) {
            if (SearchSourceTipFragment.this.f83693j != null) {
                SearchSourceTipFragment.this.f83693j.mo90688a(word);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchSourceTipFragment$c */
    public class RunnableC22647c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC22647c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SearchSourceTipViewModel searchSourceTipViewModel = SearchSourceTipFragment.this.f83688e;
            SearchSourceTipFragment searchSourceTipFragment = SearchSourceTipFragment.this;
            searchSourceTipViewModel.m90705c(searchSourceTipFragment, searchSourceTipFragment.f83690g);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private void initView(View rootView) {
        RecyclerView recyclerView = (RecyclerView) rootView.findViewById(C8207R.id.rvWord);
        this.f83691h = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        SearchSourceTipAdapter searchSourceTipAdapter = new SearchSourceTipAdapter(getContext());
        this.f83692i = searchSourceTipAdapter;
        searchSourceTipAdapter.m90692p(new C22646b());
        this.f83691h.setAdapter(this.f83692i);
    }

    /* renamed from: d */
    public void m90700d(String searchWord) {
        this.f83690g = searchWord;
        this.f83689f.postDelayed(this.f83694k, 300L);
    }

    /* renamed from: n9 */
    public void m90701n9(InterfaceC22649a callback) {
        this.f83693j = callback;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.layout_source_search_word_tip, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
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
        SearchSourceTipViewModel searchSourceTipViewModel = (SearchSourceTipViewModel) new ViewModelProvider(this).get(SearchSourceTipViewModel.class);
        this.f83688e = searchSourceTipViewModel;
        searchSourceTipViewModel.m90704b().observe(getViewLifecycleOwner(), new C22645a());
    }
}
