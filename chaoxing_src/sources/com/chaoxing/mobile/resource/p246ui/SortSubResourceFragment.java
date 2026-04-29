package com.chaoxing.mobile.resource.p246ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.C26062f;
import com.fanzhou.util.C26117w;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import ml.C37773j;
import p1161zl.C41950c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SortSubResourceFragment extends DefaultFragment implements View.OnClickListener {

    /* renamed from: g */
    public View f79223g;

    /* renamed from: h */
    public View f79224h;

    /* renamed from: i */
    public DragSortListView f79225i;

    /* renamed from: j */
    public Button f79226j;

    /* renamed from: k */
    public Button f79227k;

    /* renamed from: l */
    public TextView f79228l;

    /* renamed from: m */
    public List<Resource> f79229m;

    /* renamed from: n */
    public List<Resource> f79230n;

    /* renamed from: o */
    public C21584x f79231o;

    /* renamed from: p */
    public boolean f79232p;

    /* renamed from: q */
    public long f79233q = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SortSubResourceFragment$a */
    public class C21551a implements DragSortListView.InterfaceC29071j {
        public C21551a() {
        }

        @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
        /* renamed from: U */
        public void mo27104U(int from, int to2) {
            if (from == to2) {
                return;
            }
            SortSubResourceFragment.this.f79232p = true;
            SortSubResourceFragment.this.f79229m.add(to2, (Resource) SortSubResourceFragment.this.f79229m.remove(from));
            SortSubResourceFragment.this.f79231o.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SortSubResourceFragment$b */
    public class C21552b implements C21586v.x {
        public C21552b() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.x
        /* renamed from: a */
        public void mo84372a() {
            SortSubResourceFragment.this.f79224h.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.resource.C21586v.x
        /* renamed from: b */
        public void mo84373b(long folderId, List<Resource> resourceList, Account user) {
            SortSubResourceFragment.this.f79224h.setVisibility(8);
            SortSubResourceFragment.this.f79229m.addAll(resourceList);
            SortSubResourceFragment.this.f79230n.addAll(resourceList);
            SortSubResourceFragment.this.f79231o.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SortSubResourceFragment$c */
    public class C21553c implements C26062f.a {
        @Override // com.fanzhou.task.C26062f.a
        public void run() {
            for (int i11 = 0; i11 < SortSubResourceFragment.this.f79229m.size(); i11++) {
                Resource resource = (Resource) SortSubResourceFragment.this.f79229m.get(i11);
                Resource resource2 = (Resource) SortSubResourceFragment.this.f79230n.get(i11);
                if (!C26117w.m106852d(resource.getKey(), resource2.getKey())) {
                    if (C37773j.m155402w(SortSubResourceFragment.this.getActivity()).m155405C(resource, resource2.getOrder())) {
                        C41950c.m169864r(SortSubResourceFragment.this.getActivity(), System.currentTimeMillis());
                    }
                }
            }
        }

        public C21553c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SortSubResourceFragment$d */
    public class C21554d extends C26058b {
        public C21554d() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            SortSubResourceFragment.this.f79224h.setVisibility(8);
            SortSubResourceFragment.this.getActivity().setResult(-1);
            SortSubResourceFragment.this.getActivity().finish();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            SortSubResourceFragment.this.f79224h.setVisibility(0);
        }
    }

    /* renamed from: B9 */
    private void m85020B9(View rootView) {
        this.f79225i = (DragSortListView) rootView.findViewById(C8207R.id.listView);
        this.f79228l = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f79226j = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f79227k = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f79224h = rootView.findViewById(C8207R.id.vsWait);
        this.f79228l.setText("收藏排序");
        this.f79226j.setVisibility(0);
        this.f79226j.setOnClickListener(this);
        this.f79227k.setVisibility(0);
        this.f79227k.setText("完成");
        this.f79227k.setOnClickListener(this);
    }

    /* renamed from: A9 */
    public final void m85027A9() {
        C26062f c26062f = new C26062f();
        c26062f.m106476x(new C21553c());
        c26062f.mo890t(new C21554d());
        c26062f.m106456f(new Void[0]);
    }

    /* renamed from: C9 */
    private void m85021C9() {
        C21586v.m85230F().m85260O(getActivity(), this.f79233q, new C21552b());
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f79229m = new ArrayList();
        this.f79230n = new ArrayList();
        C21584x c21584x = new C21584x(getActivity(), this.f79229m);
        this.f79231o = c21584x;
        c21584x.m85183K(true);
        this.f79225i.setAdapter((ListAdapter) this.f79231o);
        this.f79225i.setDropListener(new C21551a());
        Bundle extras = getActivity().getIntent().getExtras();
        if (extras != null) {
            this.f79233q = extras.getLong("folderId", -1L);
        }
        m85021C9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f79226j)) {
            getActivity().finish();
        } else if (v11.equals(this.f79227k)) {
            if (this.f79232p) {
                m85027A9();
            } else {
                getActivity().finish();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View view = getView();
        this.f79223g = view;
        if (view == null) {
            View viewInflate = inflater.inflate(C8207R.layout.folder_sort_layout, (ViewGroup) null);
            this.f79223g = viewInflate;
            m85020B9(viewInflate);
        }
        ViewGroup viewGroup = (ViewGroup) this.f79223g.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f79223g);
        }
        View view2 = this.f79223g;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view2;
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
