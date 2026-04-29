package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.group.C14179j;
import com.chaoxing.mobile.group.GroupCate;
import com.chaoxing.mobile.group.GroupCategory;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupCategoryFragment extends BaseFragment2 implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: i */
    public ListView f51588i;

    /* renamed from: j */
    public TextView f51589j;

    /* renamed from: k */
    public Button f51590k;

    /* renamed from: l */
    public View f51591l;

    /* renamed from: m */
    public View f51592m;

    /* renamed from: n */
    public List<GroupCategory> f51593n;

    /* renamed from: o */
    public C15944x f51594o;

    /* renamed from: p */
    public int f51595p = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupCategoryFragment$a */
    public class C14840a implements InterfaceC40499d<TData<TList<GroupCategory>>> {
        public C14840a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<TList<GroupCategory>> pTListTData) {
            if (pTListTData != null) {
                if (pTListTData.getResult() != 1) {
                    String errorMsg = pTListTData.getErrorMsg();
                    if (!C26117w.m106865q(errorMsg)) {
                        C6518a.m23606k(GroupCategoryFragment.this.getActivity(), errorMsg).m23623s();
                    }
                } else if (pTListTData.getData() != null) {
                    List<GroupCategory> list = pTListTData.getData().getList();
                    GroupCategoryFragment.this.f51593n.clear();
                    GroupCategoryFragment.this.f51593n.addAll(list);
                    GroupCategoryFragment.this.f51594o.notifyDataSetChanged();
                } else {
                    C6518a.m23606k(GroupCategoryFragment.this.getActivity(), "目前还没有数据噢").m23623s();
                }
            }
            GroupCategoryFragment.this.f51591l.setVisibility(8);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* renamed from: s9 */
    public static GroupCategoryFragment m57363s9(Bundle bundle) {
        GroupCategoryFragment groupCategoryFragment = new GroupCategoryFragment();
        groupCategoryFragment.setArguments(bundle);
        return groupCategoryFragment;
    }

    /* renamed from: n9 */
    public final void m57364n9() {
        this.f51591l.setVisibility(0);
        new C14179j(getActivity()).m54738c(this.f26984e, C21883s.m87340y9(AccountManager.m97946E().m97969F().getUid(), null, null), new C14840a());
    }

    /* renamed from: r9 */
    private void m57362r9(View rootView) {
        boolean z11;
        if (getArguments() != null) {
            z11 = getArguments().getBoolean("isShowTopBar");
        } else {
            z11 = true;
        }
        View viewFindViewById = rootView.findViewById(C8207R.id.topBar);
        if (z11) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
        this.f51589j = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f51590k = (Button) rootView.findViewById(C8207R.id.btnBack);
        this.f51588i = (ListView) rootView.findViewById(C8207R.id.lvContent);
        this.f51591l = rootView.findViewById(C8207R.id.pbContentWait);
        rootView.findViewById(C8207R.id.btnDone).setVisibility(8);
        this.f51593n = new ArrayList();
        C15944x c15944x = new C15944x(getActivity(), this.f51593n);
        this.f51594o = c15944x;
        this.f51588i.setAdapter((ListAdapter) c15944x);
        this.f51588i.setOnItemClickListener(this);
        this.f51589j.setText("小组");
        this.f51589j.setVisibility(0);
        this.f51590k.setVisibility(0);
        this.f51590k.setOnClickListener(this);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.ll_search);
        this.f51592m = viewFindViewById2;
        viewFindViewById2.setVisibility(0);
        this.f51592m.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f51590k) {
            getActivity().onBackPressed();
        } else if (v11.equals(this.f51592m)) {
            Intent intent = new Intent(getActivity(), (Class<?>) SearchGroupActivity.class);
            intent.putExtra("isPublic", this.f51595p);
            startActivity(intent);
            getActivity().overridePendingTransition(R.anim.fade_in, C6447R.anim.cx_empty);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_group_category, (ViewGroup) null);
        m57362r9(viewInflate);
        m57364n9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        GroupCategory groupCategory = this.f51593n.get(position);
        GroupCate groupCate = new GroupCate();
        groupCate.setCateName(groupCategory.getName());
        groupCate.setIspublic(0);
        Intent intent = new Intent(getActivity(), (Class<?>) ContainerFragmentActivity.class);
        intent.putExtra("class", FindGroupsFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putSerializable("cate", groupCate);
        bundle.putString("categoryId", groupCategory.getId() + "");
        intent.putExtra("data", bundle);
        startActivity(intent);
        NBSActionInstrumentation.onItemClickExit();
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
