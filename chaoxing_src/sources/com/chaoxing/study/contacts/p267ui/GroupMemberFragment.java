package com.chaoxing.study.contacts.p267ui;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.ShareToChatActivity;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import com.chaoxing.mobile.util.C22777k0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.C24467d0;
import com.chaoxing.study.contacts.widget.FriendItemView;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p509d9.InterfaceC32467c;
import p723ks.C37262g;
import p790ns.C38006a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GroupMemberFragment extends BaseFragment implements InterfaceC32467c, C24467d0.f, View.OnClickListener, AdapterView.OnItemClickListener, InterfaceC0165e {

    /* renamed from: S */
    public static final int f92054S = 69;

    /* renamed from: T */
    public static final int f92055T = 5;

    /* renamed from: U */
    public static final int f92056U = 11;

    /* renamed from: V */
    public static final int f92057V = 65281;

    /* renamed from: X */
    public static final int f92059X = 65280;

    /* renamed from: Y */
    public static final int f92060Y = 65282;

    /* renamed from: a0 */
    public static final int f92062a0 = 21;

    /* renamed from: b0 */
    public static final int f92063b0 = 3;

    /* renamed from: c0 */
    public static final int f92064c0 = 40;

    /* renamed from: A */
    public String f92065A;

    /* renamed from: B */
    public String f92066B;

    /* renamed from: C */
    public int f92067C;

    /* renamed from: D */
    public int f92068D;

    /* renamed from: J */
    public FragmentActivity f92074J;

    /* renamed from: K */
    public C24183b f92075K;

    /* renamed from: M */
    public InterfaceC0162b f92077M;

    /* renamed from: O */
    public String f92079O;

    /* renamed from: P */
    public boolean f92080P;

    /* renamed from: f */
    public List<ContactPersonInfo> f92083f;

    /* renamed from: g */
    public List<GroupMember> f92084g;

    /* renamed from: h */
    public C24467d0 f92085h;

    /* renamed from: i */
    public SwipeListView f92086i;

    /* renamed from: j */
    public ViewGroup f92087j;

    /* renamed from: k */
    public TextView f92088k;

    /* renamed from: l */
    public View f92089l;

    /* renamed from: m */
    public TextView f92090m;

    /* renamed from: n */
    public Button f92091n;

    /* renamed from: o */
    public Button f92092o;

    /* renamed from: p */
    public TextView f92093p;

    /* renamed from: q */
    public View f92094q;

    /* renamed from: r */
    public View f92095r;

    /* renamed from: s */
    public View f92096s;

    /* renamed from: t */
    public CheckBox f92097t;

    /* renamed from: u */
    public LoaderManager f92098u;

    /* renamed from: v */
    public int f92099v;

    /* renamed from: w */
    public int f92100w;

    /* renamed from: x */
    public Group f92101x;

    /* renamed from: y */
    public String f92102y;

    /* renamed from: z */
    public String f92103z;

    /* renamed from: R */
    public static Executor f92053R = C10881c.m41487g();

    /* renamed from: W */
    public static int f92058W = ShareToChatActivity.f46109I;

    /* renamed from: Z */
    public static int f92061Z = 66;

    /* renamed from: e */
    public int f92082e = 1;

    /* renamed from: E */
    public boolean f92069E = false;

    /* renamed from: F */
    public ArrayList<ContactPersonInfo> f92070F = new ArrayList<>();

    /* renamed from: G */
    public ArrayList<Group> f92071G = new ArrayList<>();

    /* renamed from: H */
    public List<FriendFlowerData> f92072H = new ArrayList();

    /* renamed from: I */
    public boolean f92073I = false;

    /* renamed from: L */
    public boolean f92076L = false;

    /* renamed from: N */
    public ArrayList<ContactPersonInfo> f92078N = new ArrayList<>();

    /* renamed from: Q */
    public Handler f92081Q = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.GroupMemberFragment$a */
    public class C24345a implements PullToRefreshListView.InterfaceC26152c {
        public C24345a() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            GroupMemberFragment.this.f92076L = false;
            GroupMemberFragment.this.f92083f = new ArrayList();
            GroupMemberFragment.this.m99523N9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.GroupMemberFragment$b */
    public class C24346b implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C24346b() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            GroupMemberFragment.this.f92076L = true;
            GroupMemberFragment.this.m99523N9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.GroupMemberFragment$c */
    public class C24347c implements CompoundButton.OnCheckedChangeListener {
        public C24347c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                GroupMemberFragment.this.f92070F.clear();
                GroupMemberFragment.this.f92070F.addAll(GroupMemberFragment.this.f92083f);
                GroupMemberFragment.this.m99524R9(true);
            } else {
                GroupMemberFragment.this.f92070F.clear();
                GroupMemberFragment.this.m99524R9(false);
            }
            GroupMemberFragment.this.f92085h.notifyDataSetChanged();
            GroupMemberFragment.this.m99502W9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.GroupMemberFragment$d */
    public class C24348d extends C26058b {
        public C24348d() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            GroupMemberFragment.this.f92085h.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.GroupMemberFragment$e */
    public class C24349e implements LoaderManager.LoaderCallbacks<TDataList<GroupMember>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.GroupMemberFragment$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                GroupMemberFragment.this.f92086i.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.GroupMemberFragment$e$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                GroupMemberFragment.this.f92086i.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.GroupMemberFragment$e$c */
        public class c implements View.OnClickListener {
            public c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                GroupMemberFragment.this.f92089l.setVisibility(0);
                GroupMemberFragment.this.f92094q.setVisibility(8);
                GroupMemberFragment.this.m99523N9();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C24349e() {
        }

        public /* synthetic */ C24349e(GroupMemberFragment groupMemberFragment, C24345a c24345a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<GroupMember>> loader, TDataList<GroupMember> data) {
            GroupMemberFragment groupMemberFragment;
            int i11;
            GroupMemberFragment.this.f92098u.destroyLoader(21);
            GroupMemberFragment.this.f92086i.m107125i();
            GroupMemberFragment.this.f92089l.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (!GroupMemberFragment.this.f92083f.isEmpty() && GroupMemberFragment.this.f92076L) {
                    GroupMemberFragment.this.f92086i.m107075z(true, errorMsg);
                    return;
                }
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = GroupMemberFragment.this.getActivity().getString(C25727R.string.exception_data_get_error);
                }
                C6518a.m23606k(GroupMemberFragment.this.getActivity(), errorMsg).m23623s();
                GroupMemberFragment.this.f92094q.setVisibility(0);
                GroupMemberFragment.this.f92094q.setOnClickListener(new c());
                return;
            }
            GroupMemberFragment.this.f92067C = data.getData().getAllCount();
            GroupMemberFragment.this.f92068D = data.getData().getPageCount();
            if (GroupMemberFragment.this.f92083f.isEmpty()) {
                GroupMemberFragment.this.f92085h.m100066k(GroupMemberFragment.this.f92083f);
            }
            GroupMemberFragment.this.m99526T9(data.getData().getList());
            if (!GroupMemberFragment.this.f92084g.isEmpty()) {
                GroupMemberFragment.this.m99503X9();
            }
            if (GroupMemberFragment.this.f92084g.isEmpty()) {
                TextView textView = GroupMemberFragment.this.f92088k;
                if (C26117w.m106867s(GroupMemberFragment.this.f92066B)) {
                    groupMemberFragment = GroupMemberFragment.this;
                    i11 = C25727R.string.common_no_data;
                } else {
                    groupMemberFragment = GroupMemberFragment.this;
                    i11 = C25727R.string.common_no_search_result;
                }
                textView.setText(groupMemberFragment.getString(i11));
                GroupMemberFragment.this.f92087j.setVisibility(0);
            } else if (GroupMemberFragment.this.f92084g.size() < GroupMemberFragment.this.f92067C && GroupMemberFragment.this.f92068D > ((GroupMemberFragment.this.f92084g.size() - 39) / 40) + 1) {
                GroupMemberFragment.this.f92086i.setHasMoreData(true);
            } else {
                GroupMemberFragment.this.f92086i.setHasMoreData(false);
            }
            if (!GroupMemberFragment.this.f92083f.isEmpty()) {
                GroupMemberFragment groupMemberFragment2 = GroupMemberFragment.this;
                groupMemberFragment2.m99522M9(groupMemberFragment2.f92083f);
            }
            if (GroupMemberFragment.this.f92083f.size() >= GroupMemberFragment.this.f92067C) {
                GroupMemberFragment.this.f92086i.setHasMoreData(false);
                GroupMemberFragment.this.f92081Q.postDelayed(new a(), 50L);
            } else {
                GroupMemberFragment.this.f92086i.setHasMoreData(true);
                GroupMemberFragment.this.f92081Q.postDelayed(new b(), 50L);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<GroupMember>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 21) {
                return new DataListLoader(GroupMemberFragment.this.getActivity(), args, GroupMember.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<GroupMember>> loader) {
            GroupMemberFragment.this.f92089l.setVisibility(8);
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 3) {
            if (resultCode == -1) {
                this.f92085h.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == f92061Z) {
            this.f92085h.notifyDataSetChanged();
            return;
        }
        if (requestCode != 69) {
            if (requestCode != 5) {
                if (requestCode == 65281 && resultCode == -1) {
                    C40307a.m163716j().mo63289a(requestCode, resultCode, data);
                    return;
                }
                return;
            }
            if (resultCode == -1) {
                this.f92074J.setResult(-1, new Intent());
                this.f92074J.finish();
                return;
            }
            return;
        }
        if (resultCode != 11 || data == null) {
            if (resultCode == -1) {
                this.f92074J.setResult(-1, data);
                this.f92074J.finish();
                return;
            }
            return;
        }
        ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
        ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedGroupItems");
        if (parcelableArrayListExtra != null) {
            this.f92070F.clear();
            this.f92070F.addAll(parcelableArrayListExtra);
            parcelableArrayListExtra.clear();
        }
        if (parcelableArrayListExtra2 != null) {
            this.f92071G.clear();
            this.f92071G.addAll(parcelableArrayListExtra2);
            parcelableArrayListExtra2.clear();
        }
        this.f92085h.notifyDataSetChanged();
        m99502W9();
    }

    /* renamed from: I9 */
    private void m99494I9(ContactPersonInfo personInfo, FriendItemView itemView) {
        ArrayList<ContactPersonInfo> arrayList = this.f92078N;
        if (arrayList != null && arrayList.size() > 0) {
            for (int i11 = 0; i11 < this.f92078N.size(); i11++) {
                if (personInfo.getPuid().equals(this.f92078N.get(i11).getPuid())) {
                    return;
                }
            }
        }
        Iterator<ContactPersonInfo> it = this.f92070F.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if ((!C26117w.m106865q(next.getUid()) && next.getUid().equals(personInfo.getUid())) || (!C26117w.m106865q(next.getPuid()) && next.getPuid().equals(personInfo.getPuid()))) {
                this.f92070F.remove(next);
                break;
            }
        }
        this.f92070F.add(personInfo);
        if (itemView.f93229e.isChecked()) {
            itemView.f93229e.setChecked(false);
            itemView.f93229e.setButtonDrawable(C25727R.drawable.state_unchecked);
        } else {
            itemView.f93229e.setChecked(true);
            itemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
        }
        m99502W9();
    }

    /* renamed from: L9 */
    private void m99496L9() {
        this.f92091n.setVisibility(0);
        this.f92091n.setOnClickListener(this);
        if (TextUtils.isEmpty(this.f92103z)) {
            this.f92093p.setText(this.f92074J.getString(C24133R.string.pcenter_message_addfirend_MemberList));
        } else {
            Group group = this.f92101x;
            if (group != null) {
                String s_memCount2 = group.getS_memCount2();
                if (this.f92101x.getShowMemberCount() != 1 || C26117w.m106865q(s_memCount2) || "0".equals(s_memCount2)) {
                    this.f92093p.setText(this.f92103z);
                } else {
                    this.f92093p.setText(String.format("%s(%s)", this.f92103z, s_memCount2));
                }
            } else {
                this.f92093p.setText(this.f92103z);
            }
        }
        this.f92086i.mo107119c();
        this.f92086i.m107074y();
        this.f92086i.setHasMoreData(false);
        this.f92089l.setVisibility(0);
        this.f92086i.setOnRefreshListener(new C24345a());
        this.f92086i.setLoadNextPageListener(new C24346b());
        if (this.f92069E) {
            getActivity();
            if ("contrast".equals(this.f92079O)) {
                this.f92092o.setVisibility(8);
            } else {
                this.f92092o.setVisibility(0);
            }
            this.f92092o.setOnClickListener(this);
            m99502W9();
            return;
        }
        if (this.f92100w != C10883e.f36889x || TextUtils.isEmpty(this.f92103z)) {
            return;
        }
        this.f92092o.setVisibility(0);
        this.f92092o.setText(C24133R.string.message_enter_group_hint);
        this.f92092o.setOnClickListener(this);
    }

    /* renamed from: O9 */
    public static void m99497O9(Context context, Group group) {
        if (group == null) {
            return;
        }
        C40307a.m163717k().mo63313b(context, group.getId(), group.getBbsid(), group.getName());
    }

    /* renamed from: Q9 */
    private void m99499Q9() {
        this.f92097t.setOnCheckedChangeListener(new C24347c());
    }

    /* renamed from: U9 */
    private void m99500U9() {
        Intent intent = new Intent(getActivity(), (Class<?>) GroupMemberSearchActivity.class);
        Bundle arguments = getArguments();
        intent.putParcelableArrayListExtra("selectedGroupItems", this.f92071G);
        intent.putParcelableArrayListExtra("selectedItems", this.f92070F);
        intent.putExtra("isFromAtTo", this.f92073I);
        intent.putExtra("groupId", this.f92102y);
        intent.putExtra("choiceModel", this.f92069E);
        intent.putExtra("choosePersonisShow", this.f92080P);
        intent.putExtra("selCount", this.f92071G.size() + this.f92070F.size());
        intent.putExtras(arguments);
        startActivityForResult(intent, 69);
        getActivity().overridePendingTransition(R.anim.fade_in, 0);
    }

    /* renamed from: V9 */
    private void m99501V9() {
        if (this.f92069E) {
            if (this.f92073I && this.f92070F.size() > 0) {
                m99525S9();
                return;
            }
            if (this.f92099v == C10883e.f36857h) {
                Intent intent = new Intent();
                intent.putParcelableArrayListExtra("selectedItems", this.f92070F);
                intent.putParcelableArrayListExtra("selectedGroupItems", this.f92071G);
                getActivity().setResult(-1, intent);
                getActivity().finish();
                return;
            }
            Intent intent2 = new Intent();
            C38006a.m156581c(this.f92070F);
            intent2.putParcelableArrayListExtra("selectedGroupItems", this.f92071G);
            getActivity().setResult(-1, intent2);
            getActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m99502W9() {
        if (!this.f92069E || this.f92092o == null) {
            return;
        }
        m99493H9(this.f92071G, this.f92070F.size(), this.f92092o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m99503X9() {
        this.f92083f.clear();
        Iterator<GroupMember> it = this.f92084g.iterator();
        while (it.hasNext()) {
            ContactPersonInfo contactPersonInfoM99521J9 = m99521J9(it.next());
            if (contactPersonInfoM99521J9 != null) {
                this.f92083f.add(contactPersonInfoM99521J9);
            }
        }
        this.f92085h.notifyDataSetChanged();
        this.f92075K.m98435n(this.f92083f, new C24348d());
    }

    private void initView(View view) {
        this.f92091n = (Button) view.findViewById(C24133R.id.btnLeft);
        this.f92092o = (Button) view.findViewById(C24133R.id.btnRight);
        this.f92093p = (TextView) view.findViewById(C24133R.id.tvTitle);
        this.f92089l = view.findViewById(C24133R.id.viewLoading);
        this.f92090m = (TextView) view.findViewById(C25727R.id.tvLoading);
        this.f92087j = (ViewGroup) view.findViewById(C24133R.id.vg_no_list_tip);
        this.f92088k = (TextView) view.findViewById(C24133R.id.tv_no_data_tip);
        this.f92086i = (SwipeListView) view.findViewById(C24133R.id.listView);
        this.f92094q = view.findViewById(C24133R.id.viewReload);
        this.f92095r = view.findViewById(C24133R.id.f152696top);
    }

    /* renamed from: J9 */
    public final ContactPersonInfo m99521J9(GroupMember groupMember) {
        if (groupMember == null) {
            return null;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(groupMember.getUid());
        contactPersonInfo.setName(groupMember.getName());
        contactPersonInfo.setPic(groupMember.getPic());
        contactPersonInfo.setPuid(groupMember.getPuid());
        contactPersonInfo.setSchoolname(groupMember.getSchoolname());
        return contactPersonInfo;
    }

    /* renamed from: M9 */
    public void m99522M9(List<ContactPersonInfo> lists) {
        ArrayList arrayList = new ArrayList(lists);
        int i11 = 0;
        while (i11 < arrayList.size()) {
            if (((ContactPersonInfo) arrayList.get(i11)).getUserFlowerData() != null) {
                arrayList.remove(i11);
                i11--;
            }
            i11++;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f92072H.clear();
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f92066B = keyword;
        if (C26117w.m106867s(keyword)) {
            return;
        }
        List<GroupMember> list = this.f92084g;
        if (list != null && list.size() > 0) {
            this.f92084g.clear();
        }
        this.f92087j.setVisibility(8);
        this.f92095r.setVisibility(8);
        List<ContactPersonInfo> list2 = this.f92083f;
        if (list2 != null && list2.size() > 0) {
            this.f92083f.clear();
        }
        this.f92085h.notifyDataSetChanged();
        m99523N9();
    }

    /* renamed from: R9 */
    public final void m99524R9(boolean isChecked) {
        if (isChecked) {
            this.f92097t.setText(getString(C25727R.string.public_cancel_select_all));
        } else {
            this.f92097t.setText(getString(C25727R.string.public_select_all));
        }
    }

    /* renamed from: S9 */
    public final void m99525S9() {
        Intent intent = new Intent();
        ArrayList arrayList = new ArrayList();
        Iterator<ContactPersonInfo> it = this.f92070F.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            arrayList.add(new AtToInfo(next.getUid(), next.getName(), next.getPuid()));
        }
        intent.putExtra("atToList", arrayList);
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    /* renamed from: T9 */
    public final void m99526T9(List<GroupMember> data) {
        Iterator<GroupMember> it = this.f92084g.iterator();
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
        this.f92084g.addAll(data);
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        if (listener != null) {
            this.f92077M = listener;
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0.f
    /* renamed from: c */
    public void mo37239c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100022q5(this.f92074J, 3, personInfo.getUid(), !add);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (!this.f92069E) {
            getActivity().finish();
            return false;
        }
        getActivity().setResult(11, new Intent());
        getActivity().finish();
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f92075K.m98438q();
        super.onDestroy();
    }

    @Subscribe
    public void updateFriendInfo(C37262g updateMyFriendEvent) {
        C24467d0 c24467d0 = this.f92085h;
        if (c24467d0 != null) {
            c24467d0.notifyDataSetChanged();
        }
    }

    /* renamed from: H9 */
    private void m99493H9(ArrayList<Group> selectedDeptItems, int num, Button btnRight) {
        ArrayList<ContactPersonInfo> arrayList;
        if ((selectedDeptItems.size() > 0 || num > 0) && (arrayList = this.f92078N) != null && arrayList.size() > 0) {
            num -= this.f92078N.size();
        }
        InterfaceC0162b interfaceC0162b = this.f92077M;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo913k4(num);
        } else {
            C22777k0.m91377a(this.f92074J, btnRight, num);
        }
    }

    /* renamed from: K9 */
    public static int m99495K9(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return 0;
        }
        int measuredHeight = 0;
        for (int i11 = 0; i11 < adapter.getCount(); i11++) {
            View view = adapter.getView(i11, null, listView);
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            measuredHeight += view.getMeasuredHeight();
        }
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = (listView.getDividerHeight() * (adapter.getCount() - 1)) + measuredHeight;
        listView.setLayoutParams(layoutParams);
        listView.requestLayout();
        return measuredHeight;
    }

    /* renamed from: P9 */
    private void m99498P9(ContactPersonInfo personInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        C40307a.m163716j().mo63303o(getActivity(), this, personInfo, arguments, 5);
    }

    /* renamed from: N9 */
    public final void m99523N9() {
        String bbsid;
        String strM86667Eb;
        if (isAdded()) {
            this.f92098u.destroyLoader(21);
            if (this.f92077M != null && C26117w.m106867s(this.f92066B)) {
                return;
            }
            int size = (this.f92083f.size() / 40) + 1;
            Group group = this.f92101x;
            if (group != null && !TextUtils.isEmpty(group.getBbsid())) {
                bbsid = this.f92101x.getBbsid();
            } else {
                bbsid = "";
            }
            String str = bbsid;
            if (C26117w.m106867s(this.f92066B)) {
                strM86667Eb = C21883s.m86665E9(this.f92102y, str, this.f92065A, this.f92082e, size, 40);
            } else {
                strM86667Eb = C21883s.m86667Eb(this.f92102y, str, this.f92065A, this.f92066B, this.f92082e, size, 40);
            }
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86667Eb);
            this.f92098u.initLoader(21, bundle, new C24349e(this, null));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f92084g = new ArrayList();
        this.f92083f = new ArrayList();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f92099v = arguments.getInt(C10883e.f36843a, 0);
            this.f92100w = arguments.getInt(C10883e.f36847c, 0);
            this.f92101x = (Group) arguments.getParcelable("group");
            this.f92102y = arguments.getString("groupId", "");
            this.f92103z = arguments.getString("groupTitle", "");
            this.f92069E = arguments.getBoolean("choiceModel", false);
            this.f92073I = arguments.getBoolean("isFromAtTo", false);
            this.f92079O = arguments.getString("contrastFrom", "");
            this.f92080P = arguments.getBoolean("choosePersonisShow", false);
            int i11 = arguments.getInt(C21091c.f77346c);
            if (i11 == 0) {
                i11 = 1;
            }
            this.f92082e = i11;
            ArrayList<ContactPersonInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
            ArrayList<Group> parcelableArrayList2 = arguments.getParcelableArrayList("selectedGroupItems");
            if (parcelableArrayList != null) {
                this.f92070F = parcelableArrayList;
                this.f92078N.addAll(parcelableArrayList);
            }
            if (parcelableArrayList2 != null) {
                this.f92071G = parcelableArrayList2;
            }
        }
        if (this.f92077M != null) {
            this.f92095r.setVisibility(8);
        } else {
            this.f92086i.addHeaderView(this.f92096s);
        }
        this.f92096s.setOnClickListener(this);
        C24467d0 c24467d0 = new C24467d0(getActivity(), this.f92083f);
        this.f92085h = c24467d0;
        c24467d0.m100062g(this.f92075K);
        this.f92085h.m100064i(this);
        this.f92085h.m100060e(this.f92069E);
        this.f92085h.m100061f(this.f92079O);
        this.f92085h.m100068m(this.f92070F);
        this.f92085h.m100067l(this.f92078N);
        this.f92085h.m100063h(this.f92099v);
        this.f92086i.setAdapter((BaseAdapter) this.f92085h);
        this.f92089l.setVisibility(0);
        m99496L9();
        m99523N9();
        this.f92086i.setOnItemClickListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f92074J = getActivity();
        this.f92098u = getLoaderManager();
        this.f92065A = AccountManager.m97946E().m97969F().getUid();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f92091n) {
            onBackPressed();
        } else if (v11 == this.f92092o) {
            if (this.f92069E) {
                m99501V9();
            } else if (this.f92100w == C10883e.f36889x) {
                m99497O9(getActivity(), this.f92101x);
            }
        } else if (v11 == this.f92096s) {
            m99500U9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f92096s = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        View viewInflate = inflater.inflate(C24133R.layout.fragment_group_member_list, (ViewGroup) null);
        this.f92075K = new C24183b(this.f92074J);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
        if (contactPersonInfo != null) {
            if (this.f92069E) {
                if (view instanceof FriendItemView) {
                    m99494I9(contactPersonInfo, (FriendItemView) view);
                }
            } else {
                int i11 = this.f92099v;
                if (i11 != C10883e.f36859i && i11 != C10883e.f36861j) {
                    C40307a.m163727u().mo63344b(getActivity(), this, contactPersonInfo.getUid(), null, f92061Z);
                } else if (i11 == C10883e.f36861j) {
                    m99498P9(contactPersonInfo);
                }
            }
        }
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
        EventBus.getDefault().register(this);
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        EventBus.getDefault().unregister(this);
        super.onStop();
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        m99501V9();
    }
}
