package com.chaoxing.mobile.personalinfo.dynamic;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.recyclerview.widget.LoadMoreFooterView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.chaoxing.mobile.personalinfo.dynamic.C20332a;
import com.chaoxing.mobile.personalinfo.dynamic.NoteListAdapter;
import com.chaoxing.mobile.personalinfo.dynamic.NoteListFragment;
import com.fanzhou.p294to.TDynamicList;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import p915ra.AbstractC39494a;
import p915ra.C39495b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteListFragment extends BaseFragment {

    /* renamed from: t */
    public static final String f74920t = "params";

    /* renamed from: e */
    public RecyclerView f74921e;

    /* renamed from: f */
    public C20322h f74922f;

    /* renamed from: g */
    public NoteListAdapter f74923g;

    /* renamed from: h */
    public LoadMoreFooterView f74924h;

    /* renamed from: i */
    public View f74925i;

    /* renamed from: j */
    public TextView f74926j;

    /* renamed from: k */
    public View f74927k;

    /* renamed from: l */
    public int f74928l;

    /* renamed from: m */
    public NoteListViewModel f74929m;

    /* renamed from: n */
    public NoteListAdapter.InterfaceC20308c f74930n = new C20316b();

    /* renamed from: o */
    public View.OnClickListener f74931o = new ViewOnClickListenerC20317c();

    /* renamed from: p */
    public RecyclerView.OnScrollListener f74932p = new C20318d();

    /* renamed from: q */
    public LoadMoreFooterView.InterfaceC6446c f74933q = new C20319e();

    /* renamed from: r */
    public C20332a.t f74934r = new C20320f();

    /* renamed from: s */
    public boolean f74935s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C20314a();
        public String puid;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListFragment$Params$a */
        public class C20314a implements Parcelable.Creator<Params> {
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
            this.puid = in2.readString();
        }

        public static Params create(String puid) {
            Params params = new Params();
            params.puid = puid;
            return params;
        }

        public String getPuid() {
            return this.puid;
        }

        public void setPuid(String puid) {
            this.puid = puid;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.puid);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListFragment$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC20315a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC20315a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NoteListFragment.this.f74921e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            NoteListFragment.this.m80446C9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListFragment$b */
    public class C20316b implements NoteListAdapter.InterfaceC20308c {
        public C20316b() {
        }

        @Override // com.chaoxing.mobile.personalinfo.dynamic.NoteListAdapter.InterfaceC20308c
        public void removeItem(int position) {
            if (position < 0 || position >= NoteListFragment.this.f74929m.m80463d().size()) {
                return;
            }
            NoteListFragment.this.f74929m.m80463d().remove(position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListFragment$c */
    public class ViewOnClickListenerC20317c implements View.OnClickListener {
        public ViewOnClickListenerC20317c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (v11.getId() == C8207R.id.back_to_top_view) {
                NoteListFragment.this.m80448v9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListFragment$d */
    public class C20318d extends RecyclerView.OnScrollListener {
        public C20318d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            if (((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition() >= 10) {
                NoteListFragment.this.f74927k.setVisibility(0);
            } else {
                NoteListFragment.this.f74927k.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListFragment$e */
    public class C20319e implements LoadMoreFooterView.InterfaceC6446c {
        public C20319e() {
        }

        @Override // com.chaoxing.android.recyclerview.widget.LoadMoreFooterView.InterfaceC6446c
        /* renamed from: b */
        public void mo23437b() {
            NoteListFragment.this.m80450x9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListFragment$f */
    public class C20320f implements C20332a.t {
        public C20320f() {
        }

        @Override // com.chaoxing.mobile.personalinfo.dynamic.C20332a.t
        /* renamed from: a */
        public void mo80453a() {
            NoteListFragment.this.f74929m.m80467h(0);
            NoteListFragment.this.f74929m.m80468i(-1L);
            int size = NoteListFragment.this.f74929m.m80463d().size();
            NoteListFragment.this.f74929m.m80463d().clear();
            NoteListFragment.this.f74923g.notifyItemRangeRemoved(NoteListFragment.this.f74922f.mo80458c(-2), size);
            NoteListFragment.this.m80450x9();
        }

        @Override // com.chaoxing.mobile.personalinfo.dynamic.C20332a.t
        /* renamed from: b */
        public void mo80454b(int visibility) {
            NoteListFragment.this.f74925i.setVisibility(visibility);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListFragment$g */
    public class C20321g implements Observer<C32518b<TDataDynamicList<DynamicDataInfo>>> {
        public C20321g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataDynamicList<DynamicDataInfo>> apiResponse) {
            if (apiResponse.m132375f()) {
                if ((NoteListFragment.this.f74922f.mo80457b() - NoteListFragment.this.f74922f.mo80458c(-2)) - NoteListFragment.this.f74922f.mo80458c(-3) == 0) {
                    NoteListFragment.this.f74925i.setVisibility(0);
                    NoteListFragment.this.f74926j.setVisibility(8);
                    return;
                }
                return;
            }
            if (apiResponse.m132376g()) {
                NoteListFragment.this.f74935s = false;
                NoteListFragment.this.f74925i.setVisibility(8);
                TDataDynamicList<DynamicDataInfo> tDataDynamicList = apiResponse.f125855c;
                if (tDataDynamicList != null && tDataDynamicList.getResult() == 1) {
                    TDynamicList<DynamicDataInfo> data = tDataDynamicList.getData();
                    long index_updateTime = data.getIndex_updateTime();
                    int index_Id = data.getIndex_Id();
                    NoteListFragment.this.f74929m.m80468i(index_updateTime);
                    NoteListFragment.this.f74929m.m80467h(index_Id);
                    int iMo80457b = NoteListFragment.this.f74922f.mo80457b() - NoteListFragment.this.f74922f.mo80458c(-3);
                    int iM80461b = NoteListFragment.this.f74929m.m80461b(data.getList());
                    if (iMo80457b == NoteListFragment.this.f74922f.mo80458c(-2)) {
                        NoteListFragment.this.f74923g.notifyDataSetChanged();
                    } else {
                        NoteListFragment.this.f74923g.notifyItemRangeInserted(iMo80457b, iM80461b);
                    }
                    NoteListFragment.this.m80444A9(tDataDynamicList.getMsg());
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                NoteListFragment.this.f74935s = false;
                NoteListFragment.this.f74925i.setVisibility(8);
                NoteListFragment.this.f74923g.m80421p().m23434h(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListFragment$h */
    public class C20322h extends AbstractC39494a {

        /* renamed from: d */
        public static final int f74943d = 0;

        /* renamed from: e */
        public static final int f74944e = 1;

        /* renamed from: f */
        public static final int f74945f = 2;

        /* renamed from: g */
        public static final int f74946g = 3;

        /* renamed from: a */
        public C39495b f74947a = new C39495b(-2, null);

        /* renamed from: b */
        public C39495b f74948b = new C39495b(-3, null);

        @Override // p915ra.AbstractC39494a
        @NonNull
        /* renamed from: a */
        public <T> T mo80456a(int i11) {
            return i11 < mo80458c(-2) ? (T) this.f74947a : i11 < NoteListFragment.this.f74929m.m80463d().size() + mo80458c(-2) ? (T) NoteListFragment.this.f74929m.m80463d().get(i11 - mo80458c(-2)) : (T) this.f74948b;
        }

        @Override // p915ra.AbstractC39494a
        /* renamed from: b */
        public int mo80457b() {
            return mo80458c(-2) + mo80458c(-3) + NoteListFragment.this.f74929m.m80463d().size();
        }

        @Override // p915ra.AbstractC39494a
        /* renamed from: c */
        public int mo80458c(int itemType) {
            return (itemType == -2 || itemType == -3) ? 1 : 0;
        }

        @Override // p915ra.AbstractC39494a
        /* renamed from: d */
        public int mo80459d(int position) {
            if (position < mo80458c(-2)) {
                return this.f74947a.m160295b();
            }
            if (position < mo80458c(-2) + NoteListFragment.this.f74929m.m80463d().size()) {
                int type = NoteListFragment.this.f74929m.m80463d().get(position - mo80458c(-2)).getType();
                if (type == 1) {
                    return 1;
                }
                if (type == 2) {
                    return 0;
                }
                if (type == 3) {
                    return 2;
                }
                if (type == 4) {
                    return 3;
                }
            }
            return this.f74948b.m160295b();
        }

        public C20322h() {
        }
    }

    /* renamed from: y9 */
    private void m80442y9(boolean exits) {
        if (exits) {
            C6335d.m22919d().m23008u().mo22909i("TAG", "loadNote isShieldingUser exits,return");
            this.f74926j.setText("TA还没有发表过共享笔记哦");
            this.f74926j.setVisibility(0);
        } else {
            if (this.f74935s) {
                return;
            }
            this.f74935s = true;
            this.f74929m.m80466g().observe(getViewLifecycleOwner(), new C20321g());
        }
    }

    /* renamed from: z9 */
    public static NoteListFragment m80443z9(Params params) {
        NoteListFragment noteListFragment = new NoteListFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        noteListFragment.setArguments(bundle);
        return noteListFragment;
    }

    /* renamed from: A9 */
    public final void m80444A9(String emptyMessage) {
        boolean z11 = this.f74929m.m80464e() != -1;
        this.f74923g.m80421p().m23434h(false).m23433g(z11);
        if (!z11 && (this.f74922f.mo80457b() - this.f74922f.mo80458c(-2)) - this.f74922f.mo80458c(-3) == 0) {
            this.f74926j.setText(emptyMessage);
            this.f74926j.setVisibility(0);
        }
        if ((this.f74922f.mo80457b() - this.f74922f.mo80458c(-2)) - this.f74922f.mo80458c(-3) > 0) {
            this.f74926j.setVisibility(8);
        }
    }

    /* renamed from: B9 */
    public void m80445B9(int height) {
        this.f74928l = height;
        LoadMoreFooterView loadMoreFooterView = this.f74924h;
        if (loadMoreFooterView != null) {
            loadMoreFooterView.setRecyclerViewHeight(height);
        }
    }

    /* renamed from: C9 */
    public final void m80446C9() {
        this.f74921e.getDrawingRect(new Rect());
        int iHeight = (int) ((r0.height() / 2) - (r0.height() * 0.3f));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f74925i.getLayoutParams();
        marginLayoutParams.topMargin = iHeight;
        this.f74925i.setLayoutParams(marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f74925i.getLayoutParams();
        marginLayoutParams2.topMargin = iHeight;
        this.f74926j.setLayoutParams(marginLayoutParams2);
    }

    /* renamed from: v9 */
    public final void m80448v9() {
        this.f74921e.scrollToPosition(0);
        this.f74927k.setVisibility(8);
    }

    /* renamed from: w9 */
    public final void m80449w9() {
        this.f74929m.m80465f().observe(getViewLifecycleOwner(), new Observer() { // from class: zk.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NoteListFragment.m80430j9(this.f152318a, (Boolean) obj);
            }
        });
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m80430j9(NoteListFragment noteListFragment, Boolean bool) {
        noteListFragment.getClass();
        noteListFragment.m80442y9(bool.booleanValue());
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Params params;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            params = (Params) arguments.getParcelable("params");
        } else {
            params = null;
        }
        NoteListViewModel noteListViewModel = (NoteListViewModel) new ViewModelProvider(this).get(NoteListViewModel.class);
        this.f74929m = noteListViewModel;
        noteListViewModel.m80469j(params);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_personal_dynamic, container, false);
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
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C8207R.id.rv_dynamic);
        this.f74921e = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f74921e.addOnScrollListener(this.f74932p);
        this.f74921e.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC20315a());
        LoadMoreFooterView loadMoreFooterView = new LoadMoreFooterView(this.f74921e);
        this.f74924h = loadMoreFooterView;
        loadMoreFooterView.setRecyclerViewHeight(this.f74928l);
        this.f74924h.setOnLoadMoreListener(this.f74933q);
        C20322h c20322h = new C20322h();
        this.f74922f = c20322h;
        NoteListAdapter noteListAdapter = new NoteListAdapter(c20322h);
        this.f74923g = noteListAdapter;
        noteListAdapter.m80425t(this.f74930n);
        this.f74923g.m80427v(this.f74924h);
        this.f74923g.m80426u(new C20332a(this, this.f74934r, this.f74923g));
        this.f74921e.setAdapter(this.f74923g);
        View viewFindViewById = view.findViewById(C8207R.id.loading_view);
        this.f74925i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_empty_tip);
        this.f74926j = textView;
        textView.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.back_to_top_view);
        this.f74927k = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f74931o);
        this.f74927k.setVisibility(8);
        m80450x9();
    }

    /* renamed from: x9 */
    public void m80450x9() {
        m80449w9();
    }

    /* renamed from: D9 */
    public void m80447D9() {
    }
}
