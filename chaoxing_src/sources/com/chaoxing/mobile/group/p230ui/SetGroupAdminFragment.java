package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.group.p230ui.C15940w;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SetGroupAdminFragment extends DefaultFragment implements View.OnClickListener {

    /* renamed from: u */
    public static final int f53648u = 45055;

    /* renamed from: v */
    public static final int f53649v = 45054;

    /* renamed from: w */
    public static final int f53650w = 49151;

    /* renamed from: x */
    public static final int f53651x = 1;

    /* renamed from: y */
    public static final int f53652y = 0;

    /* renamed from: g */
    public TextView f53653g;

    /* renamed from: h */
    public Button f53654h;

    /* renamed from: i */
    public Button f53655i;

    /* renamed from: j */
    public SwipeListView f53656j;

    /* renamed from: k */
    public View f53657k;

    /* renamed from: l */
    public Activity f53658l;

    /* renamed from: m */
    public LoaderManager f53659m;

    /* renamed from: n */
    public Group f53660n;

    /* renamed from: o */
    public C15940w f53661o;

    /* renamed from: p */
    public GroupMember f53662p;

    /* renamed from: q */
    public List<GroupMember> f53663q;

    /* renamed from: r */
    public List<GroupMember> f53664r;

    /* renamed from: s */
    public List<GroupMember> f53665s;

    /* renamed from: t */
    public boolean f53666t = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.SetGroupAdminFragment$a */
    public class C15329a implements C15940w.d {
        public C15329a() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15940w.d
        /* renamed from: a */
        public void mo59200a(int position) {
            SetGroupAdminFragment setGroupAdminFragment = SetGroupAdminFragment.this;
            setGroupAdminFragment.f53662p = (GroupMember) setGroupAdminFragment.f53663q.get(position);
            SetGroupAdminFragment setGroupAdminFragment2 = SetGroupAdminFragment.this;
            setGroupAdminFragment2.m59198J9(setGroupAdminFragment2.f53662p.getUid(), 0);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15940w.d
        /* renamed from: b */
        public void mo59201b() {
            Intent intent = new Intent(SetGroupAdminFragment.this.f53658l, (Class<?>) GroupMemberActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, SetGroupAdminFragment.this.f53660n);
            intent.putExtra("args", bundle);
            SetGroupAdminFragment.this.startActivityForResult(intent, SetGroupAdminFragment.f53650w);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.SetGroupAdminFragment$b */
    public class C15330b implements AdapterView.OnItemClickListener {
        public C15330b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (id2 == -1) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            SetGroupAdminFragment setGroupAdminFragment = SetGroupAdminFragment.this;
            setGroupAdminFragment.m59199j8(((GroupMember) setGroupAdminFragment.f53663q.get((int) id2)).getUid());
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.SetGroupAdminFragment$c */
    public class C15331c implements LoaderManager.LoaderCallbacks<TDataList<GroupMember>> {
        public C15331c() {
        }

        public /* synthetic */ C15331c(SetGroupAdminFragment setGroupAdminFragment, C15329a c15329a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<GroupMember>> loader, TDataList<GroupMember> data) {
            SetGroupAdminFragment.this.f53659m.destroyLoader(45055);
            SetGroupAdminFragment.this.f53657k.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "小组信息获取失败";
                }
                C6518a.m23606k(SetGroupAdminFragment.this.f53658l, errorMsg).m23623s();
                return;
            }
            if (data.getData() == null || data.getData().getList() == null || data.getData().getList().isEmpty()) {
                return;
            }
            SetGroupAdminFragment.this.f53663q.clear();
            SetGroupAdminFragment.this.f53663q.addAll(data.getData().getList());
            SetGroupAdminFragment.this.f53661o.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<GroupMember>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 45055) {
                return new DataListLoader(SetGroupAdminFragment.this.f53658l, args, GroupMember.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<GroupMember>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.SetGroupAdminFragment$d */
    public class C15332d implements LoaderManager.LoaderCallbacks<TData<GroupMember>> {

        /* renamed from: a */
        public int f53670a;

        public C15332d(int type) {
            this.f53670a = type;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<GroupMember>> loader, TData<GroupMember> data) {
            SetGroupAdminFragment.this.f53659m.destroyLoader(45054);
            SetGroupAdminFragment.this.f53657k.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "小组信息获取失败";
                }
                C6518a.m23606k(SetGroupAdminFragment.this.f53658l, errorMsg).m23623s();
                return;
            }
            if (this.f53670a == 1) {
                GroupMember groupMember = new GroupMember();
                groupMember.setUid(SetGroupAdminFragment.this.f53662p.getUid());
                groupMember.setName(SetGroupAdminFragment.this.f53662p.getName());
                groupMember.setPic(SetGroupAdminFragment.this.f53662p.getPic());
                groupMember.setManager(1);
                SetGroupAdminFragment.this.f53663q.add(0, groupMember);
            } else {
                SetGroupAdminFragment.this.f53663q.remove(SetGroupAdminFragment.this.f53662p);
                SetGroupAdminFragment.this.f53656j.m107220N();
            }
            SetGroupAdminFragment.this.f53661o.notifyDataSetChanged();
            SetGroupAdminFragment.this.f53662p = null;
            C6518a.m23606k(SetGroupAdminFragment.this.f53658l, data.getMsg()).m23623s();
            SetGroupAdminFragment.this.f53666t = true;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<GroupMember>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 45054) {
                return new DepDataLoader(SetGroupAdminFragment.this.f53658l, args, GroupMember.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<GroupMember>> loader) {
        }
    }

    /* renamed from: F9 */
    public final void m59196F9(int dealType, GroupMember dealMember) {
        boolean z11;
        boolean z12;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            z11 = true;
            if (i12 >= this.f53664r.size()) {
                z12 = false;
                break;
            } else {
                if (this.f53664r.get(i12).getUid() == dealMember.getUid()) {
                    z12 = true;
                    break;
                }
                i12++;
            }
        }
        if (dealType == 1 && !z12) {
            this.f53664r.add(dealMember);
        }
        while (true) {
            if (i11 >= this.f53665s.size()) {
                z11 = z12;
                break;
            } else if (this.f53665s.get(i11).getUid() == dealMember.getUid()) {
                break;
            } else {
                i11++;
            }
        }
        if (dealType != 0 || z11) {
            return;
        }
        this.f53665s.add(dealMember);
    }

    /* renamed from: G9 */
    public static SetGroupAdminFragment m59189G9(Bundle args) {
        SetGroupAdminFragment setGroupAdminFragment = new SetGroupAdminFragment();
        setGroupAdminFragment.setArguments(args);
        return setGroupAdminFragment;
    }

    /* renamed from: H9 */
    private void m59190H9() {
        this.f53664r = new ArrayList();
        this.f53665s = new ArrayList();
        this.f53663q = new ArrayList();
        C15940w c15940w = new C15940w(this.f53658l, this.f53663q);
        this.f53661o = c15940w;
        c15940w.m61575d(new C15329a());
        this.f53661o.m61574c(this.f53660n.getCreaterId().equals(AccountManager.m97946E().m97969F().getUid()));
        this.f53656j.setAdapter((BaseAdapter) this.f53661o);
        this.f53656j.setOnItemClickListener(new C15330b());
    }

    private void initView(View rootView) {
        this.f53653g = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f53654h = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f53655i = (Button) rootView.findViewById(C8207R.id.btnRight);
        SwipeListView swipeListView = (SwipeListView) rootView.findViewById(C8207R.id.lvAdmin);
        this.f53656j = swipeListView;
        swipeListView.m107217F(SwipeListView.f100641V0);
        this.f53657k = rootView.findViewById(C8207R.id.vLoading);
        this.f53653g.setText("管理员");
        this.f53654h.setVisibility(0);
        this.f53655i.setVisibility(0);
        this.f53656j.m107073x(false);
        this.f53654h.setOnClickListener(this);
    }

    /* renamed from: I9 */
    public void m59197I9() {
        this.f53659m.destroyLoader(45055);
        ((TextView) this.f53657k.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.loading_data_please_wait);
        this.f53657k.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87335y4(this.f53660n.getId(), AccountManager.m97946E().m97969F().getUid(), 1, 40));
        this.f53659m.initLoader(45055, bundle, new C15331c(this, null));
    }

    /* renamed from: J9 */
    public void m59198J9(String adminUids, int setType) {
        this.f53659m.destroyLoader(45054);
        if (setType == 1) {
            ((TextView) this.f53657k.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.set_admin_add);
        } else {
            ((TextView) this.f53657k.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.set_admin_del);
        }
        this.f53657k.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86870Sb(this.f53660n.getId(), AccountManager.m97946E().m97969F().getUid(), adminUids, setType));
        this.f53659m.initLoader(45054, bundle, new C15332d(setType));
    }

    /* renamed from: j8 */
    public void m59199j8(String uId) {
        startActivity(C24702w.m101055b(getContext(), null, uId));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 49151 && resultCode == -1 && data != null) {
            GroupMember groupMember = (GroupMember) data.getParcelableExtra(GroupMemberFragment.f51911U);
            this.f53662p = groupMember;
            m59198J9(groupMember.getUid(), 1);
            this.f53664r.add(this.f53662p);
        }
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f53658l = activity;
        if (getArguments() != null) {
            Group group = (Group) getArguments().getParcelable(CreateTopicActivityNew.f51311b1);
            this.f53660n = group;
            if (group == null) {
                return;
            }
            this.f53659m = getLoaderManager();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f53654h) {
            if (this.f53666t) {
                this.f53658l.setResult(-1);
            } else {
                this.f53658l.setResult(0);
            }
            this.f53658l.finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_set_group_admin, (ViewGroup) null);
        initView(viewInflate);
        m59190H9();
        m59197I9();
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
