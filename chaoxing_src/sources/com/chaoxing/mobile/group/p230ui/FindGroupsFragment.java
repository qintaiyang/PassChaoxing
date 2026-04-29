package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.C14185m;
import com.chaoxing.mobile.group.C14246r;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupCate;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.p230ui.C15862e0;
import com.chaoxing.mobile.group.widget.C16004b;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FindGroupsFragment extends Fragment implements View.OnClickListener, AbsListView.OnScrollListener, C15862e0.h {

    /* renamed from: K */
    public static final int f51463K = 65281;

    /* renamed from: L */
    public static final int f51464L = 0;

    /* renamed from: M */
    public static final int f51465M = 2;

    /* renamed from: N */
    public static final int f51466N = 1;

    /* renamed from: O */
    public static final int f51467O = 3;

    /* renamed from: P */
    public static final String f51468P = "createGropuSuccess";

    /* renamed from: E */
    public String f51473E;

    /* renamed from: F */
    public View f51474F;

    /* renamed from: G */
    public TextView f51475G;

    /* renamed from: H */
    public RelativeLayout f51476H;

    /* renamed from: d */
    public PullToRefreshAndLoadListView f51479d;

    /* renamed from: e */
    public View f51480e;

    /* renamed from: f */
    public TextView f51481f;

    /* renamed from: g */
    public TextView f51482g;

    /* renamed from: h */
    public List<Group> f51483h;

    /* renamed from: i */
    public C15862e0 f51484i;

    /* renamed from: j */
    public Button f51485j;

    /* renamed from: k */
    public ImageView f51486k;

    /* renamed from: l */
    public Button f51487l;

    /* renamed from: m */
    public View f51488m;

    /* renamed from: n */
    public View f51489n;

    /* renamed from: o */
    public View f51490o;

    /* renamed from: q */
    public int f51492q;

    /* renamed from: r */
    public boolean f51493r;

    /* renamed from: u */
    public Activity f51496u;

    /* renamed from: v */
    public InputMethodManager f51497v;

    /* renamed from: w */
    public C14246r f51498w;

    /* renamed from: y */
    public C16004b f51500y;

    /* renamed from: z */
    public PopupWindow f51501z;

    /* renamed from: p */
    public int f51491p = 1;

    /* renamed from: s */
    public String f51494s = "";

    /* renamed from: t */
    public int f51495t = -1;

    /* renamed from: x */
    public boolean f51499x = true;

    /* renamed from: A */
    public int f51469A = 0;

    /* renamed from: B */
    public int f51470B = 0;

    /* renamed from: C */
    public int f51471C = 4;

    /* renamed from: D */
    public int f51472D = 4;

    /* renamed from: I */
    public C14185m f51477I = new C14819b();

    /* renamed from: J */
    public boolean f51478J = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.FindGroupsFragment$a */
    public class C14818a implements AdapterView.OnItemClickListener {
        public C14818a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            Group group = (Group) parent.getItemAtPosition(position);
            if (group.getStatus_join() != 1 && group.getIsCheck() == 1) {
                FindGroupsFragment.this.m57272V9(group);
                NBSActionInstrumentation.onItemClickExit();
            } else {
                FindGroupsFragment.this.startActivityForResult(C14125v.m54292g(FindGroupsFragment.this.getActivity(), group), 65281);
                NBSActionInstrumentation.onItemClickExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.FindGroupsFragment$b */
    public class C14819b extends C14185m {
        public C14819b() {
        }

        @Override // com.chaoxing.mobile.group.C14185m
        /* renamed from: e */
        public void mo54799e(Group groupInfo) {
            FindGroupsFragment.this.m57245O9(groupInfo);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.FindGroupsFragment$c */
    public class C14820c implements InterfaceC40499d {
        public C14820c() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object obj) {
            if (FindGroupsFragment.this.getActivity() == null || FindGroupsFragment.this.getActivity().isFinishing() || !FindGroupsFragment.this.isAdded() || FindGroupsFragment.this.isDetached()) {
                return;
            }
            FindGroupsFragment.this.f51480e.setVisibility(8);
            if (obj != null) {
                TDataList tDataList = (TDataList) obj;
                if (tDataList.getResult() == 1) {
                    FindGroupsFragment.this.f51492q = tDataList.getData().getPageCount();
                    if (FindGroupsFragment.this.f51492q == 1) {
                        FindGroupsFragment.this.f51479d.setFooterDividersEnabled(false);
                        FindGroupsFragment.this.f51490o.setVisibility(0);
                        FindGroupsFragment.this.f51476H.setVisibility(8);
                        FindGroupsFragment.this.f51475G.setVisibility(0);
                    }
                    if (!FindGroupsFragment.this.f51493r) {
                        FindGroupsFragment.this.f51483h.clear();
                    }
                    FindGroupsFragment.this.f51483h.addAll(tDataList.getData().getList());
                    FindGroupsFragment.this.f51484i.notifyDataSetChanged();
                    if ((FindGroupsFragment.this.f51496u instanceof SearchGroupActivity) && FindGroupsFragment.this.f51491p == 1 && FindGroupsFragment.this.f51483h.size() == 0) {
                        FindGroupsFragment.this.m57250Y9(C8207R.string.search_none);
                    } else if (FindGroupsFragment.this.f51491p == 1 && FindGroupsFragment.this.f51483h.size() == 0) {
                        FindGroupsFragment.this.m57251Z9("数据为空");
                    }
                } else {
                    String errorMsg = tDataList.getErrorMsg();
                    if (C26117w.m106867s(errorMsg)) {
                        errorMsg = tDataList.getMsg();
                    }
                    FindGroupsFragment.this.m57251Z9(errorMsg);
                    if (FindGroupsFragment.this.f51491p == 1 && FindGroupsFragment.this.f51483h.size() == 0) {
                        FindGroupsFragment.this.f51486k.setVisibility(0);
                    }
                    if (FindGroupsFragment.this.f51478J) {
                        FindGroupsFragment findGroupsFragment = FindGroupsFragment.this;
                        findGroupsFragment.f51471C = findGroupsFragment.f51472D;
                        FindGroupsFragment findGroupsFragment2 = FindGroupsFragment.this;
                        findGroupsFragment2.f51469A = findGroupsFragment2.f51470B;
                    }
                }
                FindGroupsFragment.this.f51480e.setVisibility(8);
            }
            if (FindGroupsFragment.this.f51491p >= FindGroupsFragment.this.f51492q) {
                FindGroupsFragment.this.f51476H.setVisibility(8);
                FindGroupsFragment.this.f51475G.setVisibility(0);
            }
            FindGroupsFragment.this.f51493r = false;
            if (FindGroupsFragment.this.f51479d.m107122f()) {
                FindGroupsFragment.this.f51479d.m107125i();
            }
            if (FindGroupsFragment.this.f51478J) {
                FindGroupsFragment.this.m57273W9(true);
                FindGroupsFragment.this.f51478J = false;
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
            FindGroupsFragment.this.f51480e.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.FindGroupsFragment$d */
    public class C14821d implements C16004b.c {
        public C14821d() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16004b.c
        /* renamed from: a */
        public void mo57276a(int selectedPosition, int orderType) {
            FindGroupsFragment findGroupsFragment = FindGroupsFragment.this;
            findGroupsFragment.f51470B = findGroupsFragment.f51469A;
            FindGroupsFragment.this.f51469A = selectedPosition;
            FindGroupsFragment findGroupsFragment2 = FindGroupsFragment.this;
            findGroupsFragment2.f51472D = findGroupsFragment2.f51471C;
            FindGroupsFragment.this.f51471C = orderType;
            FindGroupsFragment.this.f51478J = true;
            FindGroupsFragment.this.m57273W9(false);
            FindGroupsFragment.this.f51479d.m107127k();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.FindGroupsFragment$e */
    public class C14822e implements JoinGroupWithDialogHelper.InterfaceC13542d {
        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: d */
        public void mo52174d(Group group, String msg) {
            group.setCheck(0);
            FindGroupsFragment.this.f51484i.notifyDataSetChanged();
            if (C26117w.m106865q(msg)) {
                msg = "您的申请已发送成功";
            }
            C6518a.m23606k(FindGroupsFragment.this.f51496u, msg).m23623s();
        }

        public C14822e() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: e */
        public void mo52175e(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "请求发送失败";
            }
            C6518a.m23606k(FindGroupsFragment.this.f51496u, failedMessage).m23623s();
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.FindGroupsFragment$f */
    public class C14823f implements PullToRefreshListView.InterfaceC26152c {
        public C14823f() {
        }

        public /* synthetic */ C14823f(FindGroupsFragment findGroupsFragment, C14818a c14818a) {
            this();
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            FindGroupsFragment.this.f51491p = 1;
            FindGroupsFragment.this.m57249U9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.FindGroupsFragment$g */
    public class C14824g implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public Group f51508a;

        public /* synthetic */ C14824g(FindGroupsFragment findGroupsFragment, Group group, C14818a c14818a) {
            this(group);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 3) {
                return new DepDataLoader(FindGroupsFragment.this.getActivity(), args, String.class);
            }
            return null;
        }

        public C14824g(Group group) {
            this.f51508a = group;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            FindGroupsFragment.this.getLoaderManager().destroyLoader(3);
            FindGroupsFragment.this.f51480e.setVisibility(8);
            if (data.getResult() != 1) {
                this.f51508a.setStatus_join(0);
                FindGroupsFragment.this.f51484i.notifyDataSetChanged();
                if (FindGroupsFragment.this.isAdded()) {
                    C6518a.m23606k(FindGroupsFragment.this.getActivity(), data.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            this.f51508a.setStatus_join(1);
            Group group = this.f51508a;
            group.setMem_count(group.getMem_count() + 1);
            this.f51508a.addS_memcount(1);
            if (FindGroupsFragment.this.isAdded()) {
                C6518a.m23606k(FindGroupsFragment.this.getActivity(), data.getMsg()).m23623s();
            }
            FindGroupsFragment.this.f51484i.notifyDataSetChanged();
            GroupManager.m53092I(FindGroupsFragment.this.f51496u).m53128Y((FragmentActivity) FindGroupsFragment.this.f51496u, GroupManager.LoadMode.REFRESH);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (totalItemCount <= 1 || this.f51491p >= this.f51492q || totalItemCount != firstVisibleItem + visibleItemCount || this.f51493r) {
            return;
        }
        C6335d.m22919d().mo22935D("totalPage：" + this.f51492q);
        this.f51493r = true;
        this.f51491p = this.f51491p + 1;
        this.f51490o.setVisibility(0);
        this.f51476H.setVisibility(0);
        this.f51475G.setVisibility(8);
        this.f51479d.setFooterDividersEnabled(true);
        m57249U9(true);
    }

    /* renamed from: N9 */
    private void m57244N9(Group resultInfo) {
        for (Group group : this.f51483h) {
            if (group.getBbsid().equals(resultInfo.getBbsid()) && !group.getName().equals(resultInfo.getName())) {
                group.setName(resultInfo.getName());
                this.f51484i.notifyDataSetChanged();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public void m57245O9(Group group) {
        for (Group group2 : this.f51483h) {
            if (group2.getBbsid().equals(group.getBbsid()) && group2.getStatus_join() != group.getStatus_join()) {
                group2.setStatus_join(group.getStatus_join());
                group2.setMem_count(group.getMem_count());
                group2.setS_memCount(group.getS_memCount());
                this.f51484i.notifyDataSetChanged();
                return;
            }
        }
    }

    /* renamed from: R9 */
    private void m57247R9() {
        this.f51483h = new ArrayList();
        C15862e0 c15862e0 = new C15862e0(this.f51483h, getActivity());
        this.f51484i = c15862e0;
        c15862e0.m61136r(this);
        this.f51479d.setAdapter((BaseAdapter) this.f51484i);
        this.f51479d.m107127k();
    }

    /* renamed from: S9 */
    private void m57248S9(View view) {
        this.f51474F = view.findViewById(C8207R.id.viewContainer);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f51482g = textView;
        textView.setVisibility(0);
        this.f51482g.setText("小组");
        PullToRefreshAndLoadListView pullToRefreshAndLoadListView = (PullToRefreshAndLoadListView) view.findViewById(C8207R.id.listView);
        this.f51479d = pullToRefreshAndLoadListView;
        pullToRefreshAndLoadListView.m107073x(false);
        this.f51479d.mo107119c();
        this.f51479d.setOnRefreshListener(new C14823f(this, null));
        this.f51479d.setOnScrollListener(this);
        this.f51479d.setOnItemClickListener(new C14818a());
        View viewInflate = LayoutInflater.from(getActivity()).inflate(C25727R.layout.listview_footer_more, (ViewGroup) this.f51479d, false);
        this.f51490o = viewInflate;
        this.f51475G = (TextView) viewInflate.findViewById(C8207R.id.tvShowNoting);
        this.f51476H = (RelativeLayout) this.f51490o.findViewById(C8207R.id.rlWaitMore);
        if (this.f51499x) {
            this.f51479d.addFooterView(this.f51490o, null, false);
            this.f51479d.setFooterDividersEnabled(false);
        } else {
            this.f51479d.setFooterDividersEnabled(true);
        }
        this.f51490o.setVisibility(8);
        View viewFindViewById = view.findViewById(C8207R.id.pbWait);
        this.f51480e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f51481f = (TextView) this.f51480e.findViewById(C8207R.id.tvLoading);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f51485j = button;
        button.setVisibility(0);
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f51487l = button2;
        button2.setTextColor(getActivity().getResources().getColor(C8207R.color.blue_009afe));
        this.f51487l.setTextSize(16.0f);
        this.f51487l.setText(C8207R.string.group_sort_btn);
        this.f51487l.setOnClickListener(this);
        this.f51487l.setVisibility(8);
        this.f51486k = (ImageView) view.findViewById(C8207R.id.ivLoad);
        this.f51485j.setOnClickListener(this);
        this.f51486k.setOnClickListener(this);
        View viewFindViewById2 = view.findViewById(C8207R.id.ll_search);
        this.f51488m = viewFindViewById2;
        viewFindViewById2.setVisibility(0);
        this.f51488m.setOnClickListener(this);
        View viewFindViewById3 = view.findViewById(C8207R.id.f152666top);
        this.f51489n = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m57249U9(boolean loadMore) {
        C14246r c14246r = this.f51498w;
        if (c14246r != null && !c14246r.f49144b.isCanceled()) {
            if (!this.f51493r || loadMore) {
                return;
            }
            this.f51493r = false;
            this.f51498w.f49144b.cancel();
        }
        if (this.f51491p == 1) {
            this.f51486k.setVisibility(8);
        }
        this.f51498w = new C14246r(getActivity());
        String strM57270Q9 = m57270Q9();
        C6335d.m22919d().mo22905d("zxr", strM57270Q9);
        this.f51498w.m55019b(this, strM57270Q9, new C14820c());
    }

    /* renamed from: Q9 */
    public final String m57270Q9() {
        return C26115u.m106829l(this.f51494s) ? C21883s.m86650D9(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid(), this.f51491p, 20, this.f51471C, this.f51473E) : C21883s.m86635C9(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid(), this.f51491p, 20, this.f51494s, this.f51471C, null);
    }

    /* renamed from: V9 */
    public final void m57272V9(Group group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        JoinGroupWithDialogHelper joinGroupWithDialogHelperM52169t9 = JoinGroupWithDialogHelper.m52169t9(bundle);
        joinGroupWithDialogHelperM52169t9.m52171v9(new C14822e());
        joinGroupWithDialogHelperM52169t9.show(getFragmentManager(), "tag");
    }

    /* renamed from: W9 */
    public final void m57273W9(boolean isCanClick) {
        if (isCanClick) {
            this.f51487l.setClickable(true);
            this.f51487l.setTextColor(this.f51496u.getResources().getColor(C8207R.color.blue_009afe));
        } else {
            this.f51487l.setClickable(false);
            this.f51487l.setTextColor(this.f51496u.getResources().getColor(C8207R.color.gray_999999));
        }
    }

    /* renamed from: X9 */
    public final void m57274X9(View v11) {
        if (this.f51500y == null) {
            C16004b c16004b = new C16004b(this.f51496u);
            this.f51500y = c16004b;
            c16004b.m61910h(new C14821d());
            this.f51501z = null;
        }
        if (this.f51501z == null) {
            this.f51501z = this.f51500y.m61909g(this.f51469A);
        }
        this.f51500y.m61911i(this.f51469A);
        this.f51501z.showAtLocation(v11, 53, (int) C6514d.m23592a(getActivity(), 10.0f), (int) C6514d.m23592a(getActivity(), 64.0f));
        C6778g.m24682d().m24684b(this.f51501z);
    }

    /* renamed from: P9 */
    private View m57246P9() {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(C8207R.layout.dialog_create_alert, (ViewGroup) null);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m57250Y9(int rId) {
        if (isAdded()) {
            C6518a.m23606k(getActivity(), getResources().getString(rId)).m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m57251Z9(String text) {
        if (isAdded()) {
            C6518a.m23606k(getActivity(), text).m23623s();
        }
    }

    /* renamed from: T9 */
    public final void m57271T9(Group group) {
        String bbsid;
        getLoaderManager().destroyLoader(3);
        if (group != null && !TextUtils.isEmpty(group.getBbsid())) {
            bbsid = group.getBbsid();
        } else {
            bbsid = "";
        }
        group.setStatus_join(-1);
        this.f51484i.notifyDataSetChanged();
        this.f51481f.setText(C8207R.string.joining_group);
        this.f51480e.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86896U9(AccountManager.m97946E().m97969F().getPuid(), group.getId(), bbsid));
        getLoaderManager().initLoader(3, bundle, new C14824g(this, group, null));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        C14183l.m54785a().registerObserver(this.f51477I);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65281 && data != null && (bundleExtra = data.getBundleExtra("args")) != null) {
            Group group = (Group) bundleExtra.getParcelable(CreateTopicActivityNew.f51311b1);
            if (group != null && group.getStatus_join() == 1) {
                m57245O9(group);
            }
            if (group != null && !C26117w.m106867s(group.getBbsid())) {
                m57244N9(group);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f51496u = activity;
        this.f51497v = (InputMethodManager) activity.getApplicationContext().getSystemService("input_method");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.f152666top) {
            PullToRefreshAndLoadListView pullToRefreshAndLoadListView = this.f51479d;
            if (pullToRefreshAndLoadListView != null) {
                pullToRefreshAndLoadListView.setSelection(0);
            }
        } else if (v11.equals(this.f51485j)) {
            getActivity().finish();
        } else if (v11.equals(this.f51486k)) {
            this.f51479d.m107127k();
        } else if (v11.equals(this.f51488m)) {
            Intent intent = new Intent(getActivity(), (Class<?>) SearchGroupActivity.class);
            intent.putExtra("isPublic", this.f51495t);
            startActivity(intent);
            getActivity().overridePendingTransition(R.anim.fade_in, C6447R.anim.cx_empty);
        } else if (v11.equals(this.f51487l)) {
            m57274X9(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.groups, (ViewGroup) null);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C14183l.m54785a().unregisterObserver(this.f51477I);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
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

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        m57248S9(view);
        if (this.f51496u instanceof SearchGroupActivity) {
            this.f51488m.setVisibility(8);
            this.f51489n.setVisibility(8);
        }
        if (getArguments() != null) {
            GroupCate groupCate = (GroupCate) getArguments().getSerializable("cate");
            if (groupCate != null) {
                int ispublic = groupCate.getIspublic();
                this.f51495t = ispublic;
                if (ispublic == 1) {
                    this.f51488m.setVisibility(8);
                }
                String cateName = groupCate.getCateName();
                if (!C26115u.m106829l(cateName)) {
                    this.f51482g.setText(cateName);
                }
                this.f51473E = getArguments().getString("categoryId");
                this.f51488m.setVisibility(8);
            } else {
                this.f51494s = getArguments().getString("kw");
                this.f51495t = getArguments().getInt("isPublic", 0);
                if (this.f51494s == null) {
                    this.f51494s = "";
                }
            }
        }
        m57247R9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15862e0.h
    /* renamed from: y */
    public void mo57275y(final Group group) {
        if (group.getIsCheck() == 1) {
            m57272V9(group);
        } else {
            m57271T9(group);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
