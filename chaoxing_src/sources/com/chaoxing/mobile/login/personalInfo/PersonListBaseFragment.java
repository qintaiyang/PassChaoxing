package com.chaoxing.mobile.login.personalInfo;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.login.viewmodel.UserAboutViewModel;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.p294to.TData;
import com.fanzhou.p295ui.RecycleViewDivider;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PersonListBaseFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: e */
    public Button f59787e;

    /* renamed from: f */
    public TextView f59788f;

    /* renamed from: g */
    public RecyclerView f59789g;

    /* renamed from: h */
    public View f59790h;

    /* renamed from: i */
    public ListFooter f59791i;

    /* renamed from: j */
    public View f59792j;

    /* renamed from: k */
    public TextView f59793k;

    /* renamed from: l */
    public Activity f59794l;

    /* renamed from: m */
    public HeaderAndFooterViewRecyclerAdapter f59795m;

    /* renamed from: n */
    public UserAboutViewModel f59796n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonListBaseFragment$a */
    public class C16810a extends RecyclerView.OnScrollListener {
        public C16810a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 0) {
                if (((LinearLayoutManager) recyclerView.getLayoutManager()).findLastVisibleItemPosition() == r1.getItemCount() - 1) {
                    PersonListBaseFragment.this.f59791i.m107024j();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            PersonListBaseFragment.this.m65122v9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonListBaseFragment$b */
    public class C16811b implements ListFooter.InterfaceC26135b {
        public C16811b() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            PersonListBaseFragment.this.mo65048s9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonListBaseFragment$c */
    public class C16812c implements Observer<C32518b<SimpleData>> {

        /* renamed from: a */
        public final /* synthetic */ Group f59799a;

        public C16812c(final Group val$group) {
            this.f59799a = val$group;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SimpleData> response) {
            if (response.m132375f()) {
                PersonListBaseFragment.this.f59790h.setBackgroundColor(0);
                PersonListBaseFragment.this.f59790h.setVisibility(0);
            } else if (response.m132376g()) {
                PersonListBaseFragment.this.f59790h.setVisibility(8);
                PersonListBaseFragment.this.m65125o9(response.f125855c, this.f59799a);
            } else if (response.m132373d()) {
                PersonListBaseFragment.this.f59790h.setVisibility(8);
                C6518a.m23606k(PersonListBaseFragment.this.getContext(), C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonListBaseFragment$d */
    public class C16813d implements Observer<C32518b<SimpleData>> {

        /* renamed from: a */
        public final /* synthetic */ Group f59801a;

        public C16813d(final Group val$group) {
            this.f59801a = val$group;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SimpleData> response) {
            if (response.m132375f()) {
                PersonListBaseFragment.this.f59790h.setBackgroundColor(0);
                PersonListBaseFragment.this.f59790h.setVisibility(0);
            } else if (response.m132376g()) {
                PersonListBaseFragment.this.f59790h.setVisibility(8);
                PersonListBaseFragment.this.m65124n9(response.f125855c, this.f59801a);
            } else if (response.m132373d()) {
                PersonListBaseFragment.this.f59790h.setVisibility(8);
                C6518a.m23606k(PersonListBaseFragment.this.getContext(), C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PersonListBaseFragment$e */
    public class C16814e implements JoinGroupWithDialogHelper.InterfaceC13542d {
        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: d */
        public void mo52174d(Group group, String msg) {
            group.setCheck(0);
            PersonListBaseFragment.this.f59795m.notifyDataSetChanged();
            if (C33960f.m137127c(msg)) {
                msg = "您的申请已发送成功";
            }
            C6518a.m23606k(PersonListBaseFragment.this.getActivity(), msg).m23623s();
        }

        public C16814e() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: e */
        public void mo52175e(String failedMessage) {
            if (C33960f.m137127c(failedMessage)) {
                failedMessage = "请求发送失败";
            }
            C6518a.m23606k(PersonListBaseFragment.this.getActivity(), failedMessage).m23623s();
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: a */
        public void mo52172a(TData<String> data) {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: c */
        public void mo52173c() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        public void onRequestStart() {
        }
    }

    private void initView(View rootView) {
        Button button = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f59787e = button;
        button.setVisibility(0);
        this.f59788f = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f59790h = rootView.findViewById(C8207R.id.viewLoading);
        this.f59789g = (RecyclerView) rootView.findViewById(C8207R.id.rvList);
        this.f59793k = (TextView) rootView.findViewById(C8207R.id.tvNoDataTip);
        this.f59789g.setHasFixedSize(true);
        this.f59789g.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f59789g.addOnScrollListener(new C16810a());
        RecyclerView recyclerView = this.f59789g;
        Activity activity = this.f59794l;
        recyclerView.addItemDecoration(new RecycleViewDivider(activity, 0, 1, ContextCompat.getDrawable(activity, C8207R.drawable.list_divider_line_style_70dp)));
        this.f59787e.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v9 */
    public void m65122v9() {
        if (this.f59791i.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f59789g.getLayoutManager();
            if (this.f59789g.getAdapter().getItemCount() - this.f59795m.m65059q() <= linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                this.f59791i.setLoadEnable(false);
            } else {
                this.f59791i.setLoadEnable(true);
                this.f59791i.m107019e();
            }
        }
    }

    /* renamed from: m9 */
    public void m65123m9() {
        this.f59791i.setLoadEnable(true);
        this.f59791i.m107024j();
    }

    /* renamed from: t9 */
    public void m65126t9(Group group) {
        this.f59796n.m65300g(group).observe(this, new C16812c(group));
    }

    /* renamed from: w9 */
    public void m65127w9(Group group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        JoinGroupWithDialogHelper joinGroupWithDialogHelperM52169t9 = JoinGroupWithDialogHelper.m52169t9(bundle);
        joinGroupWithDialogHelperM52169t9.m52171v9(new C16814e());
        joinGroupWithDialogHelperM52169t9.show(getFragmentManager(), "tag");
    }

    /* renamed from: q9 */
    private void m65121q9() {
        mo65046p9();
        ListFooter listFooter = new ListFooter(getActivity());
        this.f59791i = listFooter;
        listFooter.setOnLoadMoreListener(new C16811b());
        this.f59791i.setLoadEnable(false);
        this.f59795m.m65056n(this.f59791i);
        this.f59789g.setAdapter(this.f59795m);
    }

    /* renamed from: n9 */
    public final void m65124n9(SimpleData result, Group group) {
        String errorMsg;
        if (result.getResult() == 1) {
            GroupManager.m53092I(getContext()).m53128Y(getContext(), GroupManager.LoadMode.REFRESH);
            mo65047r9(group);
            errorMsg = result.getMsg();
        } else {
            errorMsg = result.getErrorMsg();
        }
        C6518a.m23606k(getContext(), errorMsg).m23623s();
    }

    /* renamed from: o9 */
    public final void m65125o9(SimpleData result, Group group) {
        String errorMsg;
        if (result.getResult() == 1) {
            GroupManager.m53092I(getContext()).m53155t(getContext(), group);
            mo65049u9(group);
            errorMsg = result.getMsg();
        } else {
            errorMsg = result.getErrorMsg();
        }
        C6518a.m23606k(getContext(), errorMsg).m23623s();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f59794l = getActivity();
        this.f59796n = (UserAboutViewModel) new ViewModelProvider(this).get(UserAboutViewModel.class);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f59787e) {
            this.f59794l.finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_personinfo_list, (ViewGroup) null);
        this.f59792j = viewInflate;
        initView(viewInflate);
        m65121q9();
        View view = this.f59792j;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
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
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        m65123m9();
    }

    /* renamed from: y */
    public void m65128y(Group group) {
        if (group.getIsCheck() == 1) {
            m65127w9(group);
        } else {
            this.f59796n.m65298e(group).observe(this, new C16813d(group));
        }
    }

    /* renamed from: r9 */
    public void mo65047r9(Group group) {
    }

    /* renamed from: u9 */
    public void mo65049u9(Group group) {
    }

    /* renamed from: p9 */
    public void mo65046p9() {
    }

    /* renamed from: s9 */
    public void mo65048s9() {
    }
}
