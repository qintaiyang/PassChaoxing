package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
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
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.C15957v;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAddMemberActivity;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.group.p230ui.C15913p0;
import com.chaoxing.mobile.resource.flower.C21120c;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMemberFragment extends DefaultFragment implements View.OnClickListener {

    /* renamed from: H */
    public static final int f51898H = 45053;

    /* renamed from: I */
    public static final int f51899I = 45052;

    /* renamed from: J */
    public static final int f51900J = 40;

    /* renamed from: K */
    public static final int f51901K = 44030;

    /* renamed from: L */
    public static final int f51902L = 44028;

    /* renamed from: M */
    public static final int f51903M = 44027;

    /* renamed from: N */
    public static final int f51904N = 44026;

    /* renamed from: O */
    public static final int f51905O = 43777;

    /* renamed from: P */
    public static final int f51906P = 43778;

    /* renamed from: Q */
    public static final int f51907Q = 65287;

    /* renamed from: R */
    public static final int f51908R = 45054;

    /* renamed from: S */
    public static final int f51909S = 1;

    /* renamed from: T */
    public static final int f51910T = 0;

    /* renamed from: U */
    public static final String f51911U = "addMember";

    /* renamed from: V */
    public static final String f51912V = "hideMember";

    /* renamed from: D */
    public C21120c f51916D;

    /* renamed from: E */
    public GroupMember f51917E;

    /* renamed from: g */
    public TextView f51920g;

    /* renamed from: h */
    public Button f51921h;

    /* renamed from: i */
    public SwipeListView f51922i;

    /* renamed from: j */
    public C15913p0 f51923j;

    /* renamed from: k */
    public View f51924k;

    /* renamed from: l */
    public View f51925l;

    /* renamed from: m */
    public TextView f51926m;

    /* renamed from: n */
    public View f51927n;

    /* renamed from: o */
    public Button f51928o;

    /* renamed from: p */
    public LoaderManager f51929p;

    /* renamed from: q */
    public Group f51930q;

    /* renamed from: r */
    public Activity f51931r;

    /* renamed from: s */
    public List<GroupMember> f51932s;

    /* renamed from: t */
    public List<GroupMember> f51933t;

    /* renamed from: u */
    public int f51934u;

    /* renamed from: v */
    public int f51935v;

    /* renamed from: z */
    public String f51939z;

    /* renamed from: w */
    public int f51936w = 0;

    /* renamed from: x */
    public int f51937x = 0;

    /* renamed from: y */
    public int f51938y = 0;

    /* renamed from: A */
    public ArrayList<GroupMember> f51913A = null;

    /* renamed from: B */
    public ArrayList<GroupMember> f51914B = null;

    /* renamed from: C */
    public List<UserFlower> f51915C = null;

    /* renamed from: F */
    public boolean f51918F = false;

    /* renamed from: G */
    public int f51919G = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberFragment$a */
    public class C14891a implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C14891a() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            GroupMemberFragment.this.m57714ea(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberFragment$b */
    public class ViewOnClickListenerC14892b implements View.OnClickListener {
        public ViewOnClickListenerC14892b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupMemberFragment.this.m57714ea(false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberFragment$c */
    public class C14893c implements AdapterView.OnItemClickListener {
        public C14893c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            GroupMember groupMember = (GroupMember) parent.getItemAtPosition(position);
            if (groupMember == null) {
                NBSActionInstrumentation.onItemClickExit();
            } else if (groupMember.getMemberType() != 0) {
                NBSActionInstrumentation.onItemClickExit();
            } else {
                GroupMemberFragment.this.m57717j8(groupMember.getUid());
                NBSActionInstrumentation.onItemClickExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberFragment$d */
    public class C14894d implements C15913p0.g {
        public C14894d() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15913p0.g
        /* renamed from: a */
        public void mo57720a() {
            GroupMemberFragment.this.m57719ka();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15913p0.g
        /* renamed from: b */
        public void mo57721b(GroupMember member) {
            GroupMemberFragment.this.f51922i.m107220N();
            GroupMemberFragment.this.f51917E = member;
            GroupMemberFragment.this.m57718ja(member, 0);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15913p0.g
        /* renamed from: c */
        public void mo57722c(GroupMember member) {
            GroupMemberFragment.this.m57699W9(member.getUid(), false);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15913p0.g
        /* renamed from: d */
        public void mo57723d(GroupMember delMember) {
            GroupMemberFragment.this.f51922i.m107220N();
            if (delMember == null) {
                return;
            }
            GroupMemberFragment.this.m57716ia(delMember);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15913p0.g
        /* renamed from: e */
        public void mo57724e(GroupMember member) {
            GroupMemberFragment.this.m57699W9(member.getUid(), true);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15913p0.g
        /* renamed from: f */
        public void mo57725f(GroupMember member) {
            GroupMemberFragment.this.f51922i.m107220N();
            GroupMemberFragment.this.f51917E = member;
            GroupMemberFragment.this.m57718ja(member, 1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberFragment$e */
    public class DialogInterfaceOnClickListenerC14895e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f51944a;

        public DialogInterfaceOnClickListenerC14895e(final CustomerDialog val$cd) {
            this.f51944a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f51944a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberFragment$f */
    public class DialogInterfaceOnClickListenerC14896f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f51946a;

        public DialogInterfaceOnClickListenerC14896f(final GroupMember val$member) {
            this.f51946a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupMemberFragment.this.m57701Y9(this.f51946a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberFragment$g */
    public class DialogInterfaceOnClickListenerC14897g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f51948a;

        public DialogInterfaceOnClickListenerC14897g(final CustomerDialog val$cd) {
            this.f51948a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f51948a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberFragment$h */
    public class DialogInterfaceOnClickListenerC14898h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f51950a;

        /* renamed from: b */
        public final /* synthetic */ int f51951b;

        public DialogInterfaceOnClickListenerC14898h(final GroupMember val$member, final int val$operaType) {
            this.f51950a = val$member;
            this.f51951b = val$operaType;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupMemberFragment.this.m57715ga(this.f51950a.getUid(), this.f51951b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberFragment$i */
    public class C14899i implements LoaderManager.LoaderCallbacks<TData<C15957v>> {

        /* renamed from: a */
        public GroupMember f51953a;

        public /* synthetic */ C14899i(GroupMemberFragment groupMemberFragment, GroupMember groupMember, C14891a c14891a) {
            this(groupMember);
        }

        public C14899i(GroupMember member) {
            this.f51953a = member;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<C15957v>> loader, TData<C15957v> data) {
            GroupMemberFragment.this.f51929p.destroyLoader(45052);
            GroupMemberFragment.this.f51924k.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "删除失败了";
                }
                C6518a.m23606k(GroupMemberFragment.this.f51931r, errorMsg).m23623s();
                return;
            }
            if (GroupMemberFragment.this.f51933t != null && !GroupMemberFragment.this.f51933t.isEmpty()) {
                Iterator it = GroupMemberFragment.this.f51933t.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    GroupMember groupMember = (GroupMember) it.next();
                    if (C26117w.m106852d(this.f51953a.getUid(), groupMember.getUid())) {
                        GroupMemberFragment.this.f51933t.remove(groupMember);
                        break;
                    }
                }
                int mem_count = GroupMemberFragment.this.f51930q.getMem_count() - 1;
                GroupMemberFragment.this.f51930q.addS_memcount(-1);
                GroupMemberFragment.this.f51930q.setMem_count(mem_count);
                GroupMemberFragment.this.m57706fa();
                C6518a.m23606k(GroupMemberFragment.this.f51931r, data.getMsg()).m23623s();
            }
            GroupMemberFragment.this.f51913A.add(this.f51953a);
            if (GroupMemberFragment.this.f51914B.contains(this.f51953a)) {
                GroupMemberFragment.this.f51914B.remove(this.f51953a);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<C15957v>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 45052) {
                return new DepDataLoader(GroupMemberFragment.this.f51931r, args, C15957v.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<C15957v>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberFragment$j */
    public class C14900j implements LoaderManager.LoaderCallbacks<TDataList<GroupMember>> {
        public C14900j() {
        }

        public /* synthetic */ C14900j(GroupMemberFragment groupMemberFragment, C14891a c14891a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<GroupMember>> loader, TDataList<GroupMember> data) {
            GroupMemberFragment.this.f51929p.destroyLoader(GroupMemberFragment.f51898H);
            GroupMemberFragment.this.f51922i.m107074y();
            if (data.getResult() == 1) {
                GroupMemberFragment.this.f51936w = data.getData().getPage();
                GroupMemberFragment.this.f51935v = data.getData().getPageCount();
                GroupMemberFragment.this.f51937x = data.getData().getAllCount();
                if (GroupMemberFragment.this.f51938y == 44027) {
                    GroupMemberFragment.this.f51920g.setText(GroupMemberFragment.this.f51931r.getString(C8207R.string.pcenter_contents_member) + "(" + data.getData().getAllCount() + "人)");
                }
                List<GroupMember> list = data.getData().getList();
                GroupMemberFragment.this.m57707ha(list);
                GroupMemberFragment.this.m57706fa();
                GroupMemberFragment.this.m57705da(list);
                if (GroupMemberFragment.this.f51932s.isEmpty()) {
                    GroupMemberFragment.this.f51926m.setVisibility(0);
                    if (GroupMemberFragment.this.f51938y == 44030) {
                        GroupMemberFragment.this.f51926m.setText("没有搜索到成员");
                    }
                }
                if (!list.isEmpty() && GroupMemberFragment.this.f51935v > GroupMemberFragment.this.f51936w) {
                    GroupMemberFragment.this.f51922i.setHasMoreData(true);
                } else {
                    GroupMemberFragment.this.f51922i.setHasMoreData(false);
                    GroupMemberFragment.this.f51922i.m107073x(false);
                }
            } else {
                if (GroupMemberFragment.this.f51932s.isEmpty()) {
                    GroupMemberFragment.this.f51925l.setVisibility(0);
                }
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = GroupMemberFragment.this.f51931r.getString(C25727R.string.exception_data_get_error);
                }
                C6518a.m23606k(GroupMemberFragment.this.f51931r, errorMsg).m23623s();
            }
            GroupMemberFragment.this.f51924k.setVisibility(8);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<GroupMember>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 45053) {
                return new DataListLoader(GroupMemberFragment.this.f51931r, args, GroupMember.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<GroupMember>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberFragment$k */
    public class C14901k implements LoaderManager.LoaderCallbacks<TData<GroupMember>> {

        /* renamed from: a */
        public int f51956a;

        public C14901k(int type) {
            this.f51956a = type;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<GroupMember>> loader, TData<GroupMember> data) {
            GroupMemberFragment.this.f51929p.destroyLoader(45054);
            GroupMemberFragment.this.f51924k.setVisibility(8);
            GroupMemberFragment.this.f51922i.m107220N();
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "小组信息获取失败";
                }
                C6518a.m23606k(GroupMemberFragment.this.f51931r, errorMsg).m23623s();
                return;
            }
            for (GroupMember groupMember : GroupMemberFragment.this.f51933t) {
                if (C26117w.m106852d(GroupMemberFragment.this.f51917E.getUid(), groupMember.getUid())) {
                    if (this.f51956a == 1) {
                        groupMember.setManager(1);
                    } else {
                        groupMember.setManager(0);
                    }
                }
            }
            GroupMemberFragment.this.m57706fa();
            GroupMemberFragment groupMemberFragment = GroupMemberFragment.this;
            if (!groupMemberFragment.f51914B.contains(groupMemberFragment.f51917E)) {
                GroupMemberFragment groupMemberFragment2 = GroupMemberFragment.this;
                groupMemberFragment2.f51914B.add(groupMemberFragment2.f51917E);
            }
            C6518a.m23606k(GroupMemberFragment.this.f51931r, data.getMsg()).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<GroupMember>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 45054) {
                return new DepDataLoader(GroupMemberFragment.this.f51931r, args, GroupMember.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<GroupMember>> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m57699W9(String uid, boolean remove) {
        ValidateFriendActivity.m100022q5(this.f51931r, 65287, uid, remove);
    }

    /* renamed from: X9 */
    private String m57700X9(List<GroupMember> groupMembers) {
        String str = "";
        if (groupMembers != null && !groupMembers.isEmpty()) {
            int size = groupMembers.size();
            for (int i11 = 0; i11 < size; i11++) {
                str = i11 == size - 1 ? str + groupMembers.get(i11).getPuid() : str + groupMembers.get(i11).getPuid() + ",";
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m57701Y9(GroupMember member) {
        this.f51929p.destroyLoader(45052);
        ((TextView) this.f51924k.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.group_member_del);
        this.f51924k.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86775M0(this.f51930q.getId(), AccountManager.m97946E().m97969F().getUid(), member.getUid()));
        this.f51929p.initLoader(45052, bundle, new C14899i(this, member, null));
    }

    /* renamed from: Z9 */
    public static GroupMemberFragment m57702Z9(Bundle args) {
        GroupMemberFragment groupMemberFragment = new GroupMemberFragment();
        groupMemberFragment.setArguments(args);
        return groupMemberFragment;
    }

    /* renamed from: aa */
    private void m57703aa() {
        Intent intent = new Intent(this.f51931r, (Class<?>) SearchGroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f51930q);
        int i11 = this.f51938y;
        if (i11 == 44028 || i11 == 44027 || i11 == 44026) {
            bundle.putInt("intent_from", f51901K);
        }
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 43777);
    }

    /* renamed from: ba */
    private void m57704ba() {
        int i11 = this.f51938y;
        if (i11 == 44027) {
            this.f51920g.setText(this.f51931r.getString(C8207R.string.pcenter_contents_member));
        } else if (i11 == 44026) {
            this.f51920g.setText(getString(C8207R.string.grouplist_list_member));
        } else if (this.f51930q.isShowMemberCount()) {
            this.f51920g.setText("小组成员(" + this.f51930q.getS_memCount2() + "人)");
        } else {
            this.f51920g.setText("小组成员");
        }
        this.f51921h.setVisibility(0);
        this.f51932s = new ArrayList();
        this.f51933t = new ArrayList();
        this.f51913A = new ArrayList<>();
        this.f51914B = new ArrayList<>();
        this.f51915C = new ArrayList();
        this.f51923j = new C15913p0(this.f51931r, this.f51932s, this.f51930q.getGroupAuth(), this.f51915C);
        if (this.f51930q.getGroupAuth() != null) {
            if (this.f51930q.getGroupAuth().getAddMem() == 1 && this.f51938y == 44028) {
                this.f51928o.setVisibility(0);
            } else {
                this.f51928o.setVisibility(8);
            }
        }
        this.f51922i.setOnItemClickListener(new C14893c());
        this.f51923j.m61428i(new C14894d());
        this.f51922i.setAdapter((BaseAdapter) this.f51923j);
        this.f51922i.m107074y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public void m57706fa() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f51933t);
        m57713ca(arrayList);
        this.f51932s.clear();
        this.f51932s.addAll(arrayList);
        arrayList.clear();
        this.f51923j.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m57707ha(List<GroupMember> data) {
        Iterator<GroupMember> it = this.f51933t.iterator();
        while (it.hasNext()) {
            String uid = it.next().getUid();
            for (int i11 = 0; i11 < data.size(); i11++) {
                if (C26117w.m106852d(uid, data.get(i11).getUid())) {
                    data.remove(i11);
                }
            }
        }
        if (data.isEmpty()) {
            return;
        }
        this.f51933t.addAll(data);
    }

    private void initView(View rootView) {
        this.f51927n = rootView.findViewById(C8207R.id.viewTitleBar);
        this.f51920g = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f51921h = (Button) rootView.findViewById(C8207R.id.btnLeft);
        Button button = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f51928o = button;
        button.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C25727R.drawable.icon_group_add), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f51928o.setVisibility(8);
        SwipeListView swipeListView = (SwipeListView) rootView.findViewById(C8207R.id.lvGroupMember);
        this.f51922i = swipeListView;
        swipeListView.setFooterDividersEnabled(false);
        this.f51922i.m107217F(SwipeListView.f100641V0);
        SearchBar searchBar = (SearchBar) LayoutInflater.from(this.f51931r).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        searchBar.setSearchText(C8207R.string.chaoxing_finding);
        this.f51924k = rootView.findViewById(C8207R.id.viewLoading);
        this.f51925l = rootView.findViewById(C8207R.id.viewReload);
        this.f51926m = (TextView) rootView.findViewById(C8207R.id.noDataTip);
        this.f51922i.setLoadNextPageListener(new C14891a());
        this.f51925l.setOnClickListener(new ViewOnClickListenerC14892b());
        if (this.f51938y == 44030) {
            this.f51927n.setVisibility(8);
        } else {
            this.f51922i.addHeaderView(searchBar);
        }
        this.f51928o.setOnClickListener(this);
        this.f51921h.setOnClickListener(this);
        searchBar.setOnClickListener(this);
    }

    /* renamed from: ca */
    public final void m57713ca(List<GroupMember> members) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (GroupMember groupMember : members) {
            if (groupMember.getManager() == 1 || groupMember.getManager() == 5) {
                arrayList.add(groupMember);
            } else {
                arrayList2.add(groupMember);
            }
        }
        int i11 = 0;
        while (true) {
            if (i11 >= arrayList.size()) {
                break;
            }
            if (((GroupMember) arrayList.get(i11)).getManager() != 5) {
                i11++;
            } else if (i11 != 0) {
                Collections.swap(arrayList, 0, i11);
            }
        }
        members.clear();
        if (!arrayList.isEmpty()) {
            members.addAll(arrayList);
        }
        if (!arrayList2.isEmpty()) {
            members.addAll(arrayList2);
        }
        this.f51919G = arrayList.size();
        if (this.f51938y != 44030) {
            GroupMember groupMember2 = new GroupMember();
            groupMember2.setMemberType(2);
            groupMember2.setName(this.f51931r.getString(C8207R.string.pcenter_contents_member) + "（" + (this.f51937x + arrayList.size()) + "" + getString(C8207R.string.topiclist_code_people) + "）");
            if (this.f51938y == 44026) {
                if (this.f51930q.getGroupAuth() == null) {
                    groupMember2.setTopicCount("");
                } else if (this.f51930q.getGroupAuth().getAddMem() == 1) {
                    groupMember2.setTopicCount(f51911U);
                } else {
                    groupMember2.setTopicCount(f51912V);
                }
            } else if (this.f51930q.getTopic_Count() < 0) {
                groupMember2.setTopicCount("");
            } else {
                groupMember2.setTopicCount(getString(C8207R.string.topiclist_code_Topics) + "（" + this.f51930q.getTopic_Count() + "）");
            }
            members.add(0, groupMember2);
        }
    }

    /* renamed from: ea */
    public final void m57714ea(boolean isRefresh) {
        String strM86665E9;
        int i11;
        this.f51929p.destroyLoader(f51898H);
        ((TextView) this.f51924k.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.loading_data_please_wait);
        if (isRefresh) {
            this.f51933t.clear();
        }
        int size = this.f51933t.size() - this.f51919G;
        if (size < 0) {
            size = 0;
        }
        int i12 = (size / 40) + 1;
        if (this.f51938y == 44030) {
            i11 = i12;
            strM86665E9 = C21883s.m86667Eb(this.f51930q.getId(), this.f51930q.getBbsid(), AccountManager.m97946E().m97969F().getUid(), this.f51939z, 1, i11, 40);
        } else {
            strM86665E9 = C21883s.m86665E9(this.f51930q.getId(), this.f51930q.getBbsid(), AccountManager.m97946E().m97969F().getUid(), 1, i12, 40);
            i11 = i12;
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86665E9);
        if (i11 == 1) {
            this.f51924k.setVisibility(0);
            this.f51925l.setVisibility(8);
        }
        this.f51929p.initLoader(f51898H, bundle, new C14900j(this, null));
    }

    /* renamed from: ga */
    public void m57715ga(String adminUid, int setType) {
        this.f51929p.destroyLoader(45054);
        if (setType == 1) {
            ((TextView) this.f51924k.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.set_admin_add);
        } else {
            ((TextView) this.f51924k.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.set_admin_del);
        }
        this.f51924k.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86870Sb(this.f51930q.getId(), AccountManager.m97946E().m97969F().getUid(), adminUid, setType));
        this.f51929p.initLoader(45054, bundle, new C14901k(setType));
    }

    /* renamed from: ia */
    public final void m57716ia(final GroupMember member) {
        CustomerDialog customerDialog = new CustomerDialog(this.f51931r);
        String name = member.getName();
        if (C26117w.m106865q(name)) {
            name = member.getNick();
        }
        customerDialog.m24858C("确认要将" + name + "从小组中删除吗(>﹏<)");
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14895e(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Sure), new DialogInterfaceOnClickListenerC14896f(member));
        customerDialog.show();
    }

    /* renamed from: ja */
    public final void m57718ja(final GroupMember member, final int operaType) {
        CustomerDialog customerDialog = new CustomerDialog(this.f51931r);
        String name = member.getName();
        if (C26117w.m106865q(name)) {
            name = member.getNick();
        }
        if (operaType == 1) {
            customerDialog.m24858C(getString(C8207R.string.topiclist_code_isSet) + " " + name + " " + getString(C8207R.string.topiclist_code_asadmin));
        } else if (operaType == 0) {
            customerDialog.m24858C(getString(C8207R.string.topiclist_code_isdisSet) + " " + name + " " + getString(C8207R.string.topiclist_code_notasadmin));
        }
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14897g(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Sure), new DialogInterfaceOnClickListenerC14898h(member, operaType));
        customerDialog.show();
    }

    /* renamed from: ka */
    public final void m57719ka() {
        Intent intent = new Intent(this.f51931r, (Class<?>) GroupAddMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 2);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f51930q);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 43778);
    }

    @Override // com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        int i11 = this.f51938y;
        if (i11 == 44028 || i11 == 44026) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putInt("member_count", this.f51930q.getMem_count());
            bundle.putString("s_member_count", this.f51930q.getS_memCount());
            bundle.putSerializable("delMembers", this.f51913A);
            bundle.putSerializable("setAdminMembers", this.f51914B);
            intent.putExtra("args", bundle);
            this.f51931r.setResult(-1, intent);
        }
    }

    /* renamed from: j8 */
    public void m57717j8(String uId) {
        getContext().startActivity(C24702w.m101055b(getContext(), null, uId + ""));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Group group;
        boolean z11;
        boolean z12 = true;
        if (requestCode == 43777) {
            if (resultCode == -1) {
                if (data.getIntExtra("request_result_code", 0) == 44030) {
                    Bundle bundleExtra = data.getBundleExtra("args");
                    ArrayList arrayList = (ArrayList) bundleExtra.getSerializable("delMembers");
                    ArrayList arrayList2 = (ArrayList) bundleExtra.getSerializable("setAdminMembers");
                    if (arrayList != null && !arrayList.isEmpty()) {
                        this.f51913A.addAll(arrayList);
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            GroupMember groupMember = (GroupMember) it.next();
                            Iterator<GroupMember> it2 = this.f51933t.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    GroupMember next = it2.next();
                                    if (C26117w.m106852d(groupMember.getUid(), next.getUid())) {
                                        this.f51933t.remove(next);
                                        Group group2 = this.f51930q;
                                        group2.setMem_count(group2.getMem_count() - 1);
                                        this.f51930q.addS_memcount(-1);
                                        break;
                                    }
                                }
                            }
                        }
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            GroupMember groupMember2 = (GroupMember) it3.next();
                            for (GroupMember groupMember3 : this.f51933t) {
                                if (C26117w.m106852d(groupMember2.getUid(), groupMember3.getUid())) {
                                    groupMember3.setManager(groupMember2.getManager());
                                }
                            }
                            int i11 = 0;
                            while (true) {
                                if (i11 < this.f51914B.size()) {
                                    if (C26117w.m106852d(groupMember2.getUid(), this.f51914B.get(i11).getUid())) {
                                        this.f51914B.get(i11).setManager(groupMember2.getManager());
                                        break;
                                    }
                                    i11++;
                                } else {
                                    this.f51914B.add(groupMember2);
                                    break;
                                }
                            }
                        }
                    } else {
                        z12 = z11;
                    }
                    if (z12) {
                        m57706fa();
                        return;
                    }
                    return;
                }
                this.f51931r.setResult(-1, data);
                this.f51931r.finish();
                return;
            }
            return;
        }
        if (requestCode == 43778) {
            if (data != null) {
                Bundle bundleExtra2 = data.getBundleExtra("args");
                if (bundleExtra2 != null) {
                    group = (Group) bundleExtra2.getParcelable(CreateTopicActivityNew.f51311b1);
                } else {
                    group = null;
                }
                if (group == null) {
                    C6518a.m23606k(this.f51931r, "邀请失败了").m23623s();
                    return;
                } else {
                    this.f51930q = group;
                    m57714ea(true);
                    return;
                }
            }
            return;
        }
        if (requestCode == 65287 && resultCode == -1) {
            this.f51923j.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f51931r = activity;
        this.f51929p = getLoaderManager();
        this.f51916D = C21120c.m83426a();
        if (getArguments() != null) {
            this.f51930q = (Group) getArguments().getParcelable(CreateTopicActivityNew.f51311b1);
            int i11 = getArguments().getInt("intent_from");
            this.f51938y = i11;
            if (i11 == 44030) {
                this.f51939z = getArguments().getString("searchContent");
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f51921h) {
            mo24536n9();
            this.f51931r.finish();
        } else if (v11.getId() == C8207R.id.searchBar) {
            m57703aa();
        } else if (v11 == this.f51928o) {
            m57719ka();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_group_member, container, false);
        initView(viewInflate);
        m57704ba();
        m57714ea(false);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m57705da(List<GroupMember> groupMembers) {
    }
}
