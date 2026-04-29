package com.chaoxing.mobile.clouddisk.recyclebin.search;

import android.graphics.Paint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.p219ui.CloudListAdapter;
import com.chaoxing.mobile.clouddisk.viewmodel.CloudRecycleBinViewModel;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainSwipeRecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudRecycleBinSearchFragment extends BaseFragment implements InterfaceC37621c, InterfaceC37623e {

    /* renamed from: e */
    public MainSwipeRecyclerView f35113e;

    /* renamed from: f */
    public CloudListAdapter f35114f;

    /* renamed from: g */
    public CloudRecycleBinViewModel f35115g;

    /* renamed from: h */
    public final InterfaceC37626h f35116h = new C10399a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.recyclebin.search.CloudRecycleBinSearchFragment$a */
    public class C10399a implements InterfaceC37626h {

        /* renamed from: a */
        public final Paint f35117a = new Paint();

        public C10399a() {
        }

        /* renamed from: b */
        private C37627i m39653b(@StringRes int menu, @ColorRes int color) {
            this.f35117a.setTextSize(C6514d.m23595d(CloudRecycleBinSearchFragment.this.getContext(), 16.0f));
            return new C37627i(CloudRecycleBinSearchFragment.this.getContext()).m154664m(CloudRecycleBinSearchFragment.this.getResources().getColor(color)).m154669r(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f35117a.measureText(CloudRecycleBinSearchFragment.this.getString(menu))) + C6514d.m23592a(CloudRecycleBinSearchFragment.this.getContext(), 24.0f))).m154666o(-1);
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            rightMenu.m154641a(m39653b(C8207R.string.common_reback, C8207R.color.public_swipe_menu_blue));
            rightMenu.m154641a(m39653b(C8207R.string.comment_delete, C8207R.color.public_swipe_menu_red));
        }
    }

    /* renamed from: l9 */
    public static CloudRecycleBinSearchFragment m39648l9() {
        return new CloudRecycleBinSearchFragment();
    }

    /* renamed from: p9 */
    private void m39651p9() {
        this.f35113e.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f35113e.setAutoLoadMore(false);
        this.f35113e.setSwipeMenuCreator(this.f35116h);
        this.f35113e.setOnItemClickListener(this);
        this.f35113e.setOnItemMenuClickListener(this);
        CloudListAdapter cloudListAdapter = new CloudListAdapter(getContext(), this.f35115g.m41316q());
        this.f35114f = cloudListAdapter;
        cloudListAdapter.m40674A(1);
        this.f35113e.setAdapter(this.f35114f);
    }

    @Override // m30.InterfaceC37623e
    /* renamed from: a7 */
    public void mo23861a7(C37625g menuBridge, int adapterPosition) {
        CloudDiskFile1 cloudDiskFile1M40732v = this.f35114f.m40732v(adapterPosition);
        if (menuBridge.m154651c() == 0) {
            m39650n9(cloudDiskFile1M40732v);
        } else if (menuBridge.m154651c() == 1) {
            m39646j9(cloudDiskFile1M40732v);
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f35113e = (MainSwipeRecyclerView) view.findViewById(C8207R.id.rv_cloud);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m39651p9();
        m39649m9();
        m39647k9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f35115g = (CloudRecycleBinViewModel) new ViewModelProvider(this).get(CloudRecycleBinViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_cloud_recycle_bin_search, container, false);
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

    /* renamed from: j9 */
    private void m39646j9(CloudDiskFile1 cloudDiskFile1) {
    }

    /* renamed from: n9 */
    private void m39650n9(CloudDiskFile1 cloudDiskFile1) {
    }

    /* renamed from: o9 */
    public void m39652o9(String keyword) {
    }

    /* renamed from: k9 */
    private void m39647k9() {
    }

    /* renamed from: m9 */
    private void m39649m9() {
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
    }
}
