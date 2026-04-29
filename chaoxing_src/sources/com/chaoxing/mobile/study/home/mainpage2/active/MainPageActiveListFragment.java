package com.chaoxing.mobile.study.home.mainpage2.active;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage2.active.CourseStateManager;
import com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveListFragment;
import com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageActiveListAdapter;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainActiveData;
import com.chaoxing.mobile.study.home.mainpage2.active.viewmodel.MainPageActiveViewModel;
import com.chaoxing.mobile.study.home.mainpage2.event.MainToTopClickEvent;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.mobile.study.home.mainpage2.widget.nested.NestedChildRecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p551en.C32856b;
import p926rm.C39588a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageActiveListFragment extends MainPageBaseFragment implements SwipeRecyclerView.InterfaceC32249g {

    /* renamed from: v */
    public static final String f82570v = "params";

    /* renamed from: i */
    public NestedChildRecyclerView f82571i;

    /* renamed from: j */
    public ProgressBar f82572j;

    /* renamed from: k */
    public LoadMoreFooter f82573k;

    /* renamed from: l */
    public MainPageActiveListAdapter f82574l;

    /* renamed from: m */
    public LinearLayoutManager f82575m;

    /* renamed from: n */
    public MainPageActiveViewModel f82576n;

    /* renamed from: o */
    public int f82577o;

    /* renamed from: p */
    public final Observer<DataModel<List<MainActiveData>>> f82578p = new C22398a();

    /* renamed from: q */
    public final Observer<Boolean> f82579q = new C22399b();

    /* renamed from: r */
    public final CourseStateManager.InterfaceC22396c f82580r = new C22400c();

    /* renamed from: s */
    public final InterfaceC37621c f82581s = new C22401d();

    /* renamed from: t */
    public final MainPageActiveListAdapter.InterfaceC22411a f82582t = new C22402e();

    /* renamed from: u */
    public final RecyclerView.OnScrollListener f82583u = new C22403f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C22397a();
        public String cataid;
        public String lableId;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveListFragment$Params$a */
        public class C22397a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        private Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.cataid = in2.readString();
        }

        public static Params create(String cataid, String lableId) {
            Params params = new Params();
            params.cataid = cataid;
            params.lableId = lableId;
            return params;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.cataid);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveListFragment$a */
    public class C22398a implements Observer<DataModel<List<MainActiveData>>> {
        public C22398a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DataModel<List<MainActiveData>> dataModel) {
            MainPageActiveListFragment.this.m89297z9();
            if (dataModel == null) {
                return;
            }
            if (dataModel.getResult() == 1) {
                MainPageActiveListFragment.this.f82574l.notifyDataSetChanged();
                MainPageActiveListFragment.this.f82571i.m90303L(false, true ^ MainPageActiveListFragment.this.f82576n.m89434z());
                MainPageActiveListFragment.this.f82571i.stopScroll();
            } else {
                MainPageActiveListFragment.this.f82571i.m90302K();
            }
            MainPageActiveListFragment.this.m89290G9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveListFragment$b */
    public class C22399b implements Observer<Boolean> {
        public C22399b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean refresh) {
            if (Boolean.TRUE == refresh) {
                MainPageActiveListFragment.this.f82574l.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveListFragment$c */
    public class C22400c implements CourseStateManager.InterfaceC22396c {
        public C22400c() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.active.CourseStateManager.InterfaceC22396c
        /* renamed from: a */
        public void mo89279a(List<String> courseList) {
            MainPageActiveListFragment.this.f82576n.m89430v(courseList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveListFragment$d */
    public class C22401d implements InterfaceC37621c {
        public C22401d() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            MainActiveData mainActiveDataM89422n = MainPageActiveListFragment.this.f82576n.m89422n(position);
            if (mainActiveDataM89422n == null || mainActiveDataM89422n.getResource() == null) {
                return;
            }
            C22300b.m88748d().m88759m(MainPageActiveListFragment.this.getActivity(), MainPageActiveListFragment.this, mainActiveDataM89422n.getResource());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveListFragment$e */
    public class C22402e implements MainPageActiveListAdapter.InterfaceC22411a {
        public C22402e() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageActiveListAdapter.InterfaceC22411a
        /* renamed from: a */
        public void mo89305a(final MainActiveData activeData) {
            MainPageActiveListFragment.this.f82576n.m89413e(activeData.getResource()).observe(MainPageActiveListFragment.this, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.active.a
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    MainPageActiveListFragment.C22402e.m89304b(this.f82616a, activeData, (Integer) obj);
                }
            });
            MainPageActiveListFragment.this.f82576n.m89415g(activeData.getResource()).observe(MainPageActiveListFragment.this, new EmptyObserver());
        }

        /* renamed from: b */
        public static /* synthetic */ void m89304b(C22402e c22402e, MainActiveData mainActiveData, Integer num) {
            c22402e.getClass();
            if (num != null && num.intValue() > 0) {
                MainPageActiveListFragment.this.f82576n.m89418j(mainActiveData);
                EventBus.getDefault().post(new C39588a(true));
                C6518a.m23605j(MainPageActiveListFragment.this.getActivity(), C8207R.string.string_home_setting_success).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveListFragment$f */
    public class C22403f extends RecyclerView.OnScrollListener {
        public C22403f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            MainPageActiveListFragment.this.m89290G9();
            MainPageActiveListFragment.this.m89288E9();
        }
    }

    /* renamed from: B9 */
    public static MainPageActiveListFragment m89286B9(Params params) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        MainPageActiveListFragment mainPageActiveListFragment = new MainPageActiveListFragment();
        mainPageActiveListFragment.setArguments(bundle);
        return mainPageActiveListFragment;
    }

    /* renamed from: C9 */
    private void m89287C9() {
        this.f82576n.m89427s().observe(getViewLifecycleOwner(), this.f82578p);
        this.f82576n.m89428t().observe(getViewLifecycleOwner(), this.f82579q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m89288E9() {
        int iFindFirstVisibleItemPosition = this.f82575m.findFirstVisibleItemPosition();
        View viewFindViewByPosition = this.f82575m.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            if (this.f82577o == 1) {
                this.f82577o = 0;
                EventBus.getDefault().post(new C32856b(false));
                return;
            }
            return;
        }
        int height = (iFindFirstVisibleItemPosition * viewFindViewByPosition.getHeight()) - viewFindViewByPosition.getTop();
        if (height >= this.f82576n.m89429u()) {
            if (this.f82577o == 0) {
                this.f82577o = 1;
                EventBus.getDefault().post(new C32856b(true));
                return;
            }
            return;
        }
        if (height == 0 && this.f82577o == 1) {
            this.f82577o = 0;
            EventBus.getDefault().post(new C32856b(false));
        }
    }

    /* renamed from: F9 */
    private void m89289F9() {
        this.f82572j.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G9 */
    public void m89290G9() {
        if (this.f82573k == null) {
            return;
        }
        if (this.f82574l.getItemCount() == 0) {
            this.f82573k.m31681c();
            return;
        }
        if (this.f82571i.getAdapter() != null) {
            int itemCount = this.f82571i.getAdapter().getItemCount() - 1;
            int iFindLastVisibleItemPosition = this.f82575m.findLastVisibleItemPosition();
            if (itemCount <= iFindLastVisibleItemPosition - this.f82575m.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                this.f82573k.m31681c();
            } else {
                this.f82573k.m31683e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z9 */
    public void m89297z9() {
        this.f82572j.setVisibility(8);
    }

    /* renamed from: D9 */
    public void m89298D9() {
        this.f82576n.m89423o(false);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        this.f82576n.m89423o(true);
    }

    @Subscribe
    public void onReceiveToTopClickEvent(MainToTopClickEvent event) {
        if (event != null) {
            MainToTopClickEvent.From from = event.f82724a;
            if (from == MainToTopClickEvent.From.Record || from == MainToTopClickEvent.From.Future) {
                this.f82571i.scrollToPosition(0);
                this.f82577o = 0;
            }
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f82572j = (ProgressBar) view.findViewById(C8207R.id.pb_loading);
        this.f82571i = (NestedChildRecyclerView) view.findViewById(C8207R.id.rv_active);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f82573k = loadMoreFooter;
        loadMoreFooter.setContentColor(Color.parseColor("#F5F6F8"));
        this.f82571i.addOnScrollListener(this.f82583u);
        this.f82571i.setOnItemClickListener(this.f82581s);
        this.f82571i.setLoadMoreListener(this);
        this.f82573k.mo31679a(this);
        m89285A9();
    }

    /* renamed from: y9 */
    public NestedChildRecyclerView m89299y9() {
        return this.f82571i;
    }

    /* renamed from: A9 */
    private void m89285A9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f82576n.m89410B((Params) arguments.getParcelable("params"));
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.f82575m = linearLayoutManager;
        this.f82571i.setLayoutManager(linearLayoutManager);
        this.f82571i.m131438b(this.f82573k);
        this.f82571i.setLoadMoreView(this.f82573k);
        this.f82571i.setAutoLoadMore(true);
        this.f82573k.m31681c();
        MainPageActiveListAdapter mainPageActiveListAdapter = new MainPageActiveListAdapter(this.f82576n.m89426r());
        this.f82574l = mainPageActiveListAdapter;
        this.f82571i.setAdapter(mainPageActiveListAdapter);
        this.f82574l.m89344q(this.f82582t);
        EventBus.getDefault().register(this);
        CourseStateManager.m89269d().m89270c(this, this.f82580r);
        m89287C9();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        m89289F9();
        this.f82576n.m89423o(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f82576n = (MainPageActiveViewModel) new ViewModelProvider(this).get(MainPageActiveViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_active_list, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
        C22300b.m88747c();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
