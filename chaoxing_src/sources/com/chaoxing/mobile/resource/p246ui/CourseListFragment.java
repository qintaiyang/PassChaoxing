package com.chaoxing.mobile.resource.p246ui;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.forward.ForwardCourseActivity;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseListFragment extends BaseFragment {

    /* renamed from: e */
    public Context f78364e;

    /* renamed from: f */
    public SwipeRecyclerView f78365f;

    /* renamed from: g */
    public View f78366g;

    /* renamed from: h */
    public View f78367h;

    /* renamed from: i */
    public LoadMoreFooter f78368i;

    /* renamed from: k */
    public CourseListAdapter f78370k;

    /* renamed from: l */
    public TextView f78371l;

    /* renamed from: m */
    public CToolbar f78372m;

    /* renamed from: n */
    public Resource f78373n;

    /* renamed from: j */
    public List<Resource> f78369j = new ArrayList();

    /* renamed from: o */
    public C21097f.g0 f78374o = new C21318a();

    /* renamed from: p */
    public CToolbar.InterfaceC8173c f78375p = new C21321d();

    /* renamed from: q */
    public InterfaceC37621c f78376q = new C21322e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CourseListFragment$a */
    public class C21318a implements C21097f.g0 {
        public C21318a() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        /* renamed from: a */
        public void mo26204a(List<Resource> courseList) {
            if (CourseListFragment.this.isAdded()) {
                CourseListFragment.this.f78366g.setVisibility(8);
                CourseListFragment.this.m84141v9(courseList);
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        public void onStart() {
            if (CourseListFragment.this.isAdded()) {
                CourseListFragment.this.f78366g.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.CourseListFragment$b */
    public class ViewOnClickListenerC21319b implements View.OnClickListener {
        public ViewOnClickListenerC21319b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CourseListFragment$c */
    public class C21320c extends RecyclerView.OnScrollListener {
        public C21320c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            CourseListFragment.this.m84140u9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CourseListFragment$d */
    public class C21321d implements CToolbar.InterfaceC8173c {
        public C21321d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view != CourseListFragment.this.f78372m.getRightAction() && view == CourseListFragment.this.f78372m.getLeftAction()) {
                CourseListFragment.this.getActivity().onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CourseListFragment$e */
    public class C21322e implements InterfaceC37621c {
        public C21322e() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            Resource resourceM84128n = CourseListFragment.this.f78370k.m84128n(position);
            if (resourceM84128n.getContents() instanceof FolderInfo) {
                CourseListFragment.this.m84142w9(resourceM84128n);
            } else {
                CourseListFragment.this.m84143j9(resourceM84128n);
            }
        }
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolBar);
        this.f78372m = cToolbar;
        cToolbar.setTitle(getResources().getString(C8207R.string.choose_course));
        this.f78372m.setOnActionClickListener(this.f78375p);
        View viewFindViewById = view.findViewById(C8207R.id.viewLoading);
        this.f78366g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.viewReload);
        this.f78367h = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC21319b());
        this.f78371l = (TextView) view.findViewById(C8207R.id.showEmpty);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_ppt);
        this.f78365f = swipeRecyclerView;
        swipeRecyclerView.addOnScrollListener(new C21320c());
        m84138r9();
        this.f78365f.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f78370k = new CourseListAdapter(this.f78364e, this.f78369j);
        this.f78365f.setOnItemClickListener(this.f78376q);
        this.f78365f.setAdapter(this.f78370k);
    }

    /* renamed from: r9 */
    private void m84138r9() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f78368i = loadMoreFooter;
        this.f78365f.m131409b(loadMoreFooter);
        this.f78365f.m131417o(false, false);
        this.f78368i.mo31685g(false, false);
        this.f78368i.m31681c();
    }

    /* renamed from: s9 */
    public static CourseListFragment m84139s9(Bundle bundle) {
        CourseListFragment courseListFragment = new CourseListFragment();
        courseListFragment.setArguments(bundle);
        return courseListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m84140u9() {
        if (this.f78368i.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f78365f.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int footerCount = this.f78365f.getFooterCount();
        if (((this.f78365f.getAdapter().getItemCount() - footerCount) - this.f78365f.getHeaderCount()) - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
            this.f78368i.m31681c();
        } else {
            this.f78368i.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w9 */
    public void m84142w9(Resource item) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", item);
        CourseListFragment courseListFragment = new CourseListFragment();
        courseListFragment.setArguments(bundle);
        ((HubFragment) getParentFragment()).m22180k9(courseListFragment, false, true);
    }

    /* renamed from: t9 */
    public final void m84144t9() {
        Resource resource = this.f78373n;
        if (resource == null) {
            C21097f.m83252H().m83269I(getContext());
            C21097f.m83252H().m83283W(this.f78374o);
        } else {
            if (resource.getSubResource() != null) {
                this.f78369j.addAll(this.f78373n.getSubResource());
            }
            this.f78370k.notifyDataSetChanged();
            m84145x9();
        }
    }

    /* renamed from: x9 */
    public void m84145x9() {
        if (this.f78369j.isEmpty()) {
            this.f78371l.setVisibility(0);
        } else {
            this.f78371l.setVisibility(8);
        }
        m84140u9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v9 */
    public void m84141v9(List<Resource> courseList) {
        Resource resourceM83267F = C21097f.m83252H().m83267F();
        this.f78369j.clear();
        if (this.f78373n == null) {
            this.f78369j.addAll(resourceM83267F.getSubResource());
        }
        this.f78370k.notifyDataSetChanged();
        m84145x9();
    }

    /* renamed from: j9 */
    public final void m84143j9(Resource resource) {
        if (getActivity() instanceof ForwardCourseActivity) {
            ((ForwardCourseActivity) getActivity()).m51454s5(resource);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f78364e = activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        this.f78373n = (Resource) getArguments().getParcelable("folder");
        View viewInflate = inflater.inflate(C8207R.layout.fragment_course_list, (ViewGroup) null);
        initView(viewInflate);
        m84144t9();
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
}
