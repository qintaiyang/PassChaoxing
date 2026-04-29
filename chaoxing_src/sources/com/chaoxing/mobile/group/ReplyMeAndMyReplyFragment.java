package com.chaoxing.mobile.group;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.C15879h2;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReplyMeAndMyReplyFragment extends BaseFragment {

    /* renamed from: n */
    public static final String f46682n = "replyme";

    /* renamed from: o */
    public static final String f46683o = "myreply";

    /* renamed from: e */
    public NewReplyMeListFragment f46684e;

    /* renamed from: f */
    public NewMyReplyListFragment f46685f;

    /* renamed from: g */
    public TextView f46686g;

    /* renamed from: h */
    public Button f46687h;

    /* renamed from: i */
    public C15879h2 f46688i;

    /* renamed from: k */
    public CToolbar f46690k;

    /* renamed from: l */
    public Activity f46691l;

    /* renamed from: j */
    public boolean f46689j = true;

    /* renamed from: m */
    public C15879h2.e f46692m = new C13599b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ReplyMeAndMyReplyFragment$a */
    public class C13598a implements CToolbar.InterfaceC8173c {
        public C13598a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == ReplyMeAndMyReplyFragment.this.f46690k.getLeftAction()) {
                ReplyMeAndMyReplyFragment.this.f46691l.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ReplyMeAndMyReplyFragment$b */
    public class C13599b implements C15879h2.e {
        public C13599b() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15879h2.e
        /* renamed from: a */
        public void mo52331a() {
            ReplyMeAndMyReplyFragment.this.f46686g.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15879h2.e
        /* renamed from: b */
        public void mo52332b() {
            ReplyMeAndMyReplyFragment.this.m52328o9();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15879h2.e
        /* renamed from: c */
        public void mo52333c() {
            ReplyMeAndMyReplyFragment.this.m52329p9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ReplyMeAndMyReplyFragment$c */
    public class ViewOnClickListenerC13600c implements View.OnClickListener {
        public ViewOnClickListenerC13600c() {
        }

        public /* synthetic */ ViewOnClickListenerC13600c(ReplyMeAndMyReplyFragment replyMeAndMyReplyFragment, C13598a c13598a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.titleBar) {
                if (ReplyMeAndMyReplyFragment.this.f46688i.m61286d()) {
                    ReplyMeAndMyReplyFragment.this.f46688i.m61285c();
                    ReplyMeAndMyReplyFragment.this.f46686g.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
                }
            } else if (v11 == ReplyMeAndMyReplyFragment.this.f46690k.getTitleView()) {
                ReplyMeAndMyReplyFragment.this.m52326u9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: o9 */
    public void m52328o9() {
        this.f46689j = false;
        this.f46686g.setText(getString(C8207R.string.pcenter_myreply_title));
        this.f46686g.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f46686g.setCompoundDrawablePadding((int) C6514d.m23592a(this.f46691l, 4.0f));
        getChildFragmentManager().beginTransaction().replace(C8207R.id.rlContainer, this.f46685f, "myreply").commit();
    }

    /* renamed from: r9 */
    private void m52323r9() {
        C13598a c13598a = null;
        this.f46690k.setOnClickListener(new ViewOnClickListenerC13600c(this, c13598a));
        this.f46690k.getTitleView().setOnClickListener(new ViewOnClickListenerC13600c(this, c13598a));
    }

    /* renamed from: s9 */
    private void m52324s9(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.titleBar);
        this.f46690k = cToolbar;
        cToolbar.setOnActionClickListener(new C13598a());
        AppCompatTextView titleView = this.f46690k.getTitleView();
        this.f46686g = titleView;
        titleView.setVisibility(0);
        this.f46688i = new C15879h2(this.f46691l, this.f46690k);
    }

    /* renamed from: t9 */
    public static ReplyMeAndMyReplyFragment m52325t9(Bundle args) {
        ReplyMeAndMyReplyFragment replyMeAndMyReplyFragment = new ReplyMeAndMyReplyFragment();
        replyMeAndMyReplyFragment.setArguments(args);
        return replyMeAndMyReplyFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m52326u9() {
        if (this.f46689j) {
            m52327v9(0);
        } else {
            m52327v9(1);
        }
    }

    /* renamed from: v9 */
    private void m52327v9(int type) {
        int i11;
        this.f46688i.m61287e(this.f46692m);
        if (this.f46688i.m61286d()) {
            i11 = C8207R.drawable.blue_ic_down;
            this.f46688i.m61285c();
        } else {
            int i12 = C8207R.drawable.blue_ic_up;
            this.f46688i.m61289g(type);
            i11 = i12;
        }
        this.f46686g.setCompoundDrawablesWithIntrinsicBounds(0, 0, i11, 0);
    }

    /* renamed from: p9 */
    public void m52329p9() {
        this.f46686g.setText(getString(C8207R.string.pcenter_replyme_title));
        this.f46689j = true;
        this.f46686g.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f46686g.setCompoundDrawablePadding((int) C6514d.m23592a(this.f46691l, 4.0f));
        getChildFragmentManager().beginTransaction().replace(C8207R.id.rlContainer, this.f46684e, "replyme").commit();
    }

    /* renamed from: q9 */
    public void m52330q9() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShowTopBar", false);
        this.f46684e = NewReplyMeListFragment.m52252N9(bundle);
        this.f46685f = NewMyReplyListFragment.m52205I9(bundle);
        m52329p9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        NewReplyMeListFragment newReplyMeListFragment = this.f46684e;
        if (newReplyMeListFragment != null && newReplyMeListFragment.isAdded()) {
            this.f46684e.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f46691l = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_replyme_myreply, (ViewGroup) null);
        m52324s9(viewInflate);
        m52323r9();
        m52330q9();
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
