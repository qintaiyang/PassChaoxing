package com.chaoxing.mobile.settings.blacklist.view;

import am.InterfaceC0162b;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.settings.blacklist.view.BlacklistManagerFragment;
import com.chaoxing.mobile.settings.blacklist.view.C21986a;
import com.chaoxing.study.contacts.C24173f;
import com.chaoxing.study.contacts.ContactPersonGroup;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.blacklist.model.BlackPersonEntity;
import com.chaoxing.study.contacts.widget.LetterBar;
import com.chaoxing.study.contacts.widget.LetterRadio;
import com.chaoxing.study.contacts.widget.PersonItemView;
import com.chaoxing.study.mine.C24702w;
import com.chaoxing.study.mine.PersonalInfoViewModel;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshExpandableListView;
import com.fanzhou.widget.SwipeExpandableListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p1119yd.C41628a;
import p583fs.C33132a;
import p583fs.C33140i;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class BlacklistManagerFragment extends BaseSearchFragment implements View.OnClickListener {

    /* renamed from: u */
    public static final String f81196u = "BlacklistManagerFragment";

    /* renamed from: h */
    public View f81197h;

    /* renamed from: i */
    public SwipeExpandableListView f81198i;

    /* renamed from: j */
    public C21986a f81199j;

    /* renamed from: k */
    public CToolbar f81200k;

    /* renamed from: l */
    public AppCompatTextView f81201l;

    /* renamed from: m */
    public TextView f81202m;

    /* renamed from: o */
    public SearchBar f81204o;

    /* renamed from: p */
    public LetterBar f81205p;

    /* renamed from: q */
    public PersonalInfoViewModel f81206q;

    /* renamed from: r */
    public C33140i f81207r;

    /* renamed from: s */
    public InterfaceC0162b f81208s;

    /* renamed from: n */
    public List<ContactPersonGroup> f81203n = Collections.synchronizedList(new ArrayList());

    /* renamed from: t */
    public CToolbar.InterfaceC8173c f81209t = new C21984f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.blacklist.view.BlacklistManagerFragment$a */
    public class C21979a implements InterfaceC40499d<List<BlackPersonEntity>> {
        public C21979a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<BlackPersonEntity> list) {
            C6335d.m22919d().m23008u().mo22909i(BlacklistManagerFragment.f81196u, "loadBlackList onComplete......");
            BlacklistManagerFragment.this.m87765I9(BlacklistManagerFragment.this.m87767y9(list));
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22907e(BlacklistManagerFragment.f81196u, "getMineShieldingUserList onError --" + tr2);
            BlacklistManagerFragment.this.f81198i.m107113g();
            BlacklistManagerFragment.this.f81198i.m107061t();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.blacklist.view.BlacklistManagerFragment$b */
    public class C21980b implements C21986a.a {
        public C21980b() {
        }

        @Override // com.chaoxing.mobile.settings.blacklist.view.C21986a.a
        /* renamed from: a */
        public void mo87771a(final ContactPersonInfo contactPersonInfo) {
            new CustomerDialog(BlacklistManagerFragment.this.getActivity()).m24858C(BlacklistManagerFragment.this.getString(C8207R.string.remove_black_list)).m24864I(BlacklistManagerFragment.this.getString(C8207R.string.comment_cancle), null).m24869N(BlacklistManagerFragment.this.getString(C8207R.string.move_out), new DialogInterface.OnClickListener() { // from class: gm.f
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    BlacklistManagerFragment.this.m87763G9(contactPersonInfo);
                }
            }).show();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.blacklist.view.BlacklistManagerFragment$c */
    public class C21981c implements Observer<C32518b<TMsg<String>>> {

        /* renamed from: a */
        public final /* synthetic */ String f81212a;

        public C21981c(final String val$finalPuid) {
            this.f81212a = val$finalPuid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<String>> apiResponse) {
            if (apiResponse == null) {
                m87772b("apiResponse is null");
                return;
            }
            if (!apiResponse.m132376g()) {
                if (apiResponse.m132373d()) {
                    m87772b(C41628a.m168537a(apiResponse.f125856d));
                }
            } else {
                TMsg<String> tMsg = apiResponse.f125855c;
                if (tMsg == null || tMsg.getResult() != 1) {
                    m87772b(tMsg != null ? tMsg.getErrorMsg() : C41628a.m168537a(new ApiDataEmptyException()));
                } else {
                    BlacklistManagerFragment.this.m87759A9(this.f81212a);
                }
            }
        }

        /* renamed from: b */
        private void m87772b(String message) {
            C6335d.m22919d().m23008u().mo22911w(BlacklistManagerFragment.f81196u, "removeBlackList onFailed=" + message);
            C6518a.m23606k(BlacklistManagerFragment.this.getContext(), message).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.blacklist.view.BlacklistManagerFragment$d */
    public class C21982d implements InterfaceC40499d<Integer> {
        public C21982d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer result) {
            C6335d.m22919d().m23008u().mo22909i(BlacklistManagerFragment.f81196u, "handleRemoveSuccessUser onComplete--" + result);
            BlacklistManagerFragment.this.m87760C9(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22907e(BlacklistManagerFragment.f81196u, "handleRemoveSuccessUser onError--" + tr2);
            BlacklistManagerFragment.this.m87760C9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.blacklist.view.BlacklistManagerFragment$e */
    public class C21983e implements InterfaceC40498c<Integer> {

        /* renamed from: a */
        public final /* synthetic */ String f81215a;

        public C21983e(final String val$puid) {
            this.f81215a = val$puid;
        }

        /* renamed from: a */
        public Integer m87775a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numValueOf = Integer.valueOf(BlacklistManagerFragment.this.f81207r.m134547h(this.f81215a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM87775a = m87775a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM87775a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.blacklist.view.BlacklistManagerFragment$f */
    public class C21984f implements CToolbar.InterfaceC8173c {
        public C21984f() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == BlacklistManagerFragment.this.f81200k.getLeftAction()) {
                BlacklistManagerFragment.this.getActivity().finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.blacklist.view.BlacklistManagerFragment$g */
    public class C21985g implements InterfaceC40499d<List<BlackPersonEntity>> {
        public C21985g() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<BlackPersonEntity> list) {
            BlacklistManagerFragment.this.m87765I9(BlacklistManagerFragment.this.m87767y9(list));
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22907e(BlacklistManagerFragment.f81196u, "getMineShieldingUserList onError --" + tr2);
            BlacklistManagerFragment.this.f81198i.m107113g();
            BlacklistManagerFragment.this.f81198i.m107061t();
        }
    }

    /* renamed from: n9 */
    public static /* synthetic */ boolean m87749n9(ExpandableListView expandableListView, View view, int i11, long j11) {
        return true;
    }

    /* renamed from: B9 */
    private void m87745B9() {
        C21986a c21986a = new C21986a(getActivity(), this.f81203n);
        this.f81199j = c21986a;
        c21986a.m87780d(new C21980b());
        this.f81198i.setAdapter(this.f81199j);
        this.f81198i.setOnChildClickListener(new ExpandableListView.OnChildClickListener() { // from class: gm.c
            @Override // android.widget.ExpandableListView.OnChildClickListener
            public final boolean onChildClick(ExpandableListView expandableListView, View view, int i11, int i12, long j11) {
                return BlacklistManagerFragment.m87748m9(this.f127958a, expandableListView, view, i11, i12, j11);
            }
        });
        this.f81198i.setOnGroupClickListener(new ExpandableListView.OnGroupClickListener() { // from class: gm.d
            @Override // android.widget.ExpandableListView.OnGroupClickListener
            public final boolean onGroupClick(ExpandableListView expandableListView, View view, int i11, long j11) {
                return BlacklistManagerFragment.m87749n9(expandableListView, view, i11, j11);
            }
        });
    }

    /* renamed from: E9 */
    public static BlacklistManagerFragment m87746E9(Bundle args) {
        BlacklistManagerFragment blacklistManagerFragment = new BlacklistManagerFragment();
        blacklistManagerFragment.setArguments(args);
        return blacklistManagerFragment;
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f81200k = cToolbar;
        AppCompatTextView titleView = cToolbar.getTitleView();
        this.f81201l = titleView;
        titleView.setText(C8207R.string.setting_black_list_manager);
        this.f81197h = view.findViewById(C8207R.id.viewLoading);
        SwipeExpandableListView swipeExpandableListView = (SwipeExpandableListView) view.findViewById(C8207R.id.listview);
        this.f81198i = swipeExpandableListView;
        swipeExpandableListView.m107204w(SwipeExpandableListView.f100625c0);
        this.f81205p = (LetterBar) view.findViewById(C8207R.id.vg_letter_bar);
        this.f81202m = (TextView) view.findViewById(C8207R.id.tv_no_data_tip1);
        this.f81205p.setClickListener(new View.OnClickListener() { // from class: gm.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BlacklistManagerFragment.m87747l9(this.f127959a, view2);
            }
        });
        m87745B9();
    }

    /* renamed from: C9 */
    public final void m87760C9(boolean reqNet) {
        this.f81207r.m134552n(reqNet, new C21979a());
    }

    /* renamed from: D9 */
    public final void m87761D9(String keyword) {
        this.f81207r.m134555q(keyword, new C21985g());
    }

    /* renamed from: G9 */
    public final void m87763G9(ContactPersonInfo contactPersonInfo) {
        String puid = contactPersonInfo != null ? contactPersonInfo.getPuid() : "";
        this.f81206q.m100941x0(puid).observe(this, new C21981c(puid));
    }

    /* renamed from: I9 */
    public final void m87765I9(List<ContactPersonInfo> infos) {
        if (this.f81199j == null) {
            C6335d.m22919d().m23008u().mo22907e(f81196u, "updateView adapter empty ,return");
            return;
        }
        this.f81198i.m107113g();
        this.f81198i.m107061t();
        this.f81203n.clear();
        if (infos == null || infos.isEmpty()) {
            C6335d.m22919d().m23008u().mo22909i(f81196u, "updateView infos is empty,return");
            this.f81199j.notifyDataSetChanged();
            this.f81202m.setVisibility(0);
            this.f81205p.setListLetter(new ArrayList());
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f81196u, "updateView..." + infos.size());
        this.f81202m.setVisibility(8);
        ArrayList<ContactPersonInfo> arrayList = new ArrayList<>(infos);
        if (this.f81208s == null) {
            this.f81199j.m87781e(false);
            this.f81203n.addAll(C24173f.m98389c(arrayList));
        } else {
            this.f81199j.m87781e(true);
            ContactPersonGroup contactPersonGroup = new ContactPersonGroup("");
            contactPersonGroup.setPersonList(arrayList);
            contactPersonGroup.sortPersonInfo();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(contactPersonGroup);
            this.f81203n.addAll(arrayList2);
        }
        this.f81198i.m107203C();
        this.f81199j.notifyDataSetChanged();
        for (int i11 = 0; i11 < this.f81199j.getGroupCount(); i11++) {
            this.f81198i.expandGroup(i11);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<ContactPersonGroup> it = this.f81203n.iterator();
        while (it.hasNext()) {
            arrayList3.add(it.next().getHeadPinyin());
        }
        this.f81205p.setListLetter(arrayList3);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f81208s = listener;
    }

    /* renamed from: y9 */
    public final List<ContactPersonInfo> m87767y9(List<BlackPersonEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (BlackPersonEntity blackPersonEntity : list) {
                ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                contactPersonInfo.setDescription(blackPersonEntity.getDesc());
                contactPersonInfo.setFullpinyin(blackPersonEntity.getFullPinyin());
                contactPersonInfo.setName(blackPersonEntity.getName());
                contactPersonInfo.setPic(blackPersonEntity.getPic());
                contactPersonInfo.setSimplepinyin(blackPersonEntity.getSimplepinyin());
                contactPersonInfo.setPuid(blackPersonEntity.getThePuid());
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: z9 */
    public final int m87768z9(String letter) {
        if (!this.f81199j.isEmpty() && !C26117w.m106867s(letter)) {
            char cCharAt = letter.charAt(0);
            if (cCharAt < 'A') {
                cCharAt = (char) (cCharAt + 'd');
            }
            for (int i11 = 0; i11 < this.f81203n.size(); i11++) {
                String headPinyin = this.f81203n.get(i11).getHeadPinyin();
                if (!letter.equals(headPinyin)) {
                    if (!C26117w.m106867s(headPinyin)) {
                        char cCharAt2 = headPinyin.charAt(0);
                        if (cCharAt2 < 'A') {
                            cCharAt2 = (char) (cCharAt2 + 'd');
                        }
                        if (cCharAt2 >= cCharAt) {
                        }
                    }
                }
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m87747l9(BlacklistManagerFragment blacklistManagerFragment, View view) {
        blacklistManagerFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        blacklistManagerFragment.m87766x9(((LetterRadio) view).getLetter());
        view.clearFocus();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: m9 */
    public static /* synthetic */ boolean m87748m9(BlacklistManagerFragment blacklistManagerFragment, ExpandableListView expandableListView, View view, int i11, int i12, long j11) {
        blacklistManagerFragment.getClass();
        if (CommonUtils.isFastClick()) {
            return false;
        }
        ContactPersonInfo child = blacklistManagerFragment.f81199j.getChild(i11, i12);
        if (child != null) {
            C6335d.m22919d().m23008u().mo22909i(f81196u, "onChildClick...tu=" + child.getUid() + ",pu=" + child.getPuid());
            blacklistManagerFragment.startActivity(C24702w.m101055b(blacklistManagerFragment.getContext(), child.getPuid(), child.getUid()));
            return true;
        }
        return true;
    }

    /* renamed from: A9 */
    public final void m87759A9(String puid) {
        C40496a.m164886b().mo31222a(new C21983e(puid)).mo31205b(new C21982d());
    }

    /* renamed from: F9 */
    public final void m87762F9() {
        C6335d.m22919d().m23008u().mo22909i(f81196u, "onListViewRefresh......");
        this.f81202m.setVisibility(8);
        C33132a.m134530b(getContext());
        m87760C9(true);
    }

    /* renamed from: H9 */
    public final void m87764H9() {
        if (CommonUtils.isFastClick()) {
            return;
        }
        C6335d.m22919d().m23008u().mo22905d(f81196u, "onClick startSearchActivity ...");
        startActivity(new Intent(getActivity(), (Class<?>) BlacklistSearchActivity.class));
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        if (C26117w.m106865q(keyword)) {
            return;
        }
        m87761D9(keyword);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (this.f81208s == null) {
            this.f81200k.setOnActionClickListener(this.f81209t);
            this.f81204o.setOnClickListener(this);
            this.f81198i.addHeaderView(this.f81204o);
            this.f81198i.m107107a();
            m87760C9(true);
            this.f81198i.setOnRefreshListener(new PullToRefreshExpandableListView.InterfaceC26148a() { // from class: gm.b
                @Override // com.fanzhou.widget.PullToRefreshExpandableListView.InterfaceC26148a
                public final void onRefresh() {
                    this.f127957a.m87762F9();
                }
            });
            return;
        }
        this.f81200k.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.searchBar) {
            m87764H9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f81206q = (PersonalInfoViewModel) new ViewModelProvider(requireActivity()).get(PersonalInfoViewModel.class);
        this.f81207r = C33140i.m134546m(getContext());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_blacklist_manager, container, false);
        SearchBar searchBar = (SearchBar) inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f81204o = searchBar;
        searchBar.setMode(C16970h.m65784f());
        this.f81204o.setSearchText(getString(C8207R.string.pcenter_message_search));
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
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
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
    }

    /* renamed from: x9 */
    public final void m87766x9(String letter) {
        ContactPersonInfo personInfo;
        int iM87768z9 = m87768z9(letter);
        if (iM87768z9 < 0) {
            iM87768z9 = 0;
        }
        this.f81198i.setSelectedGroup(iM87768z9);
        for (int i11 = 0; i11 < this.f81198i.getChildCount(); i11++) {
            View childAt = this.f81198i.getChildAt(i11);
            if ((childAt instanceof PersonItemView) && (personInfo = ((PersonItemView) childAt).getPersonInfo()) != null && !C26117w.m106867s(personInfo.getHeadPinyin()) && C26117w.m106852d(personInfo.getHeadPinyin().trim().toUpperCase(), letter)) {
                childAt.setFocusable(true);
                childAt.setFocusableInTouchMode(true);
                childAt.requestFocus();
                return;
            }
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
