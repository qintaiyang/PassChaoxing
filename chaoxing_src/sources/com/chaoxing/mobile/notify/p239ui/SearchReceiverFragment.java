package com.chaoxing.mobile.notify.p239ui;

import android.app.Activity;
import android.content.Intent;
import android.database.SQLException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.C14185m;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.notify.p239ui.C19637q0;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.PersonsDeptsInfo;
import com.chaoxing.study.contacts.bean.AllowConfig;
import com.chaoxing.study.contacts.bean.C24157d;
import com.chaoxing.study.contacts.bean.C24158e;
import com.chaoxing.study.contacts.manager.C24184c;
import com.chaoxing.study.contacts.manager.C24190i;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.contacts.p267ui.GroupMemberFragment;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.contacts.viewmodel.ContactAllViewModel;
import com.chaoxing.study.contacts.widget.FriendItemView;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.p294to.TMsgList2;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ls.InterfaceC37554b;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p693js.C35187a;
import p693js.C35189c;
import p693js.C35192f;
import p723ks.C37257b;
import p790ns.C38006a;
import p790ns.C38007b;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import tj.C40308b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SearchReceiverFragment extends BaseSearchFragment implements AdapterView.OnItemClickListener, C19637q0.k, C19637q0.l {

    /* renamed from: C0 */
    public static final int f71245C0 = 20;

    /* renamed from: P0 */
    public static final int f71246P0 = 69;

    /* renamed from: V0 */
    public static final int f71247V0 = 3;

    /* renamed from: W0 */
    public static final int f71248W0 = 5;

    /* renamed from: X0 */
    public static final int f71249X0 = 11;

    /* renamed from: c0 */
    public static final String f71250c0 = "SearchReceiverFragment";

    /* renamed from: A */
    public boolean f71251A;

    /* renamed from: K */
    public int f71261K;

    /* renamed from: L */
    public int f71262L;

    /* renamed from: M */
    public NoticeViewModel f71263M;

    /* renamed from: N */
    public boolean f71264N;

    /* renamed from: O */
    public boolean f71265O;

    /* renamed from: P */
    public int f71266P;

    /* renamed from: Q */
    public int f71267Q;

    /* renamed from: R */
    public ContactAllViewModel f71268R;

    /* renamed from: U */
    public String f71271U;

    /* renamed from: V */
    public String f71272V;

    /* renamed from: W */
    public boolean f71273W;

    /* renamed from: X */
    public boolean f71274X;

    /* renamed from: Y */
    public InterfaceC40497b f71275Y;

    /* renamed from: h */
    public SwipeListView f71279h;

    /* renamed from: i */
    public View f71280i;

    /* renamed from: j */
    public View f71281j;

    /* renamed from: k */
    public TextView f71282k;

    /* renamed from: l */
    public String f71283l;

    /* renamed from: m */
    public Activity f71284m;

    /* renamed from: n */
    public LoaderManager f71285n;

    /* renamed from: o */
    public C19637q0 f71286o;

    /* renamed from: p */
    public C35189c f71287p;

    /* renamed from: q */
    public C35187a f71288q;

    /* renamed from: r */
    public C8768q1 f71289r;

    /* renamed from: s */
    public C24184c f71290s;

    /* renamed from: t */
    public ArrayList f71291t = new ArrayList();

    /* renamed from: u */
    public ArrayList<ContactPersonInfo> f71292u = new ArrayList<>();

    /* renamed from: v */
    public ArrayList<ContactPersonInfo> f71293v = new ArrayList<>();

    /* renamed from: w */
    public ArrayList<ContactPersonInfo> f71294w = new ArrayList<>();

    /* renamed from: x */
    public ArrayList<ContactPersonInfo> f71295x = new ArrayList<>();

    /* renamed from: y */
    public boolean f71296y = false;

    /* renamed from: z */
    public boolean f71297z = false;

    /* renamed from: B */
    public ArrayList<Group> f71252B = new ArrayList<>();

    /* renamed from: C */
    public ArrayList<Group> f71253C = new ArrayList<>();

    /* renamed from: D */
    public ArrayList<Group> f71254D = new ArrayList<>();

    /* renamed from: E */
    public List<ContactsDepartmentInfo> f71255E = new ArrayList();

    /* renamed from: F */
    public ArrayList<ContactsDepartmentInfo> f71256F = new ArrayList<>();

    /* renamed from: G */
    public ArrayList<ContactsDepartmentInfo> f71257G = new ArrayList<>();

    /* renamed from: H */
    public List<MultipleUnitsInfo> f71258H = new ArrayList();

    /* renamed from: I */
    public ArrayList<CommonReceiver> f71259I = new ArrayList<>();

    /* renamed from: J */
    public ArrayList<CommonReceiver> f71260J = new ArrayList<>();

    /* renamed from: S */
    public String f71269S = "";

    /* renamed from: T */
    public String f71270T = "";

    /* renamed from: Z */
    public C14185m f71276Z = new C19471k();

    /* renamed from: a0 */
    public C19637q0.m f71277a0 = new C19463c();

    /* renamed from: b0 */
    public String f71278b0 = "https://photo.chaoxing.com/p/%s_80";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$a */
    public class C19461a implements GroupManager.InterfaceC13811j {
        public C19461a() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        /* renamed from: a */
        public void mo53164a(boolean result, String message) {
            if (result) {
                SearchReceiverFragment.this.m76767za(GroupManager.m53092I(SearchReceiverFragment.this.getActivity()).m53108B());
            }
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$b */
    public class RunnableC19462b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19462b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SearchReceiverFragment.this.f71279h.m107075z(true, SearchReceiverFragment.this.f71284m.getResources().getString(C8207R.string.list_end));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$c */
    public class C19463c implements C19637q0.m {
        @Override // com.chaoxing.mobile.notify.p239ui.C19637q0.m
        /* renamed from: c */
        public boolean mo76772c(Group item) {
            return false;
        }

        public C19463c() {
        }

        @Override // com.chaoxing.mobile.notify.p239ui.C19637q0.m
        /* renamed from: E */
        public void mo76769E(Group item, boolean checked) {
            SearchReceiverFragment.this.m76737G7(item);
        }

        @Override // com.chaoxing.mobile.notify.p239ui.C19637q0.m
        /* renamed from: a */
        public boolean mo76770a(Group item) {
            if (SearchReceiverFragment.this.f71254D != null && item != null) {
                for (int i11 = 0; i11 < SearchReceiverFragment.this.f71254D.size(); i11++) {
                    Group group = (Group) SearchReceiverFragment.this.f71254D.get(i11);
                    if (group != null && C26117w.m106855g(group.getId(), item.getId())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // com.chaoxing.mobile.notify.p239ui.C19637q0.m
        /* renamed from: b */
        public int mo76771b() {
            return !SearchReceiverFragment.this.f71297z ? 1 : 0;
        }

        @Override // com.chaoxing.mobile.notify.p239ui.C19637q0.m
        /* renamed from: z */
        public boolean mo76773z(Group item) {
            if (SearchReceiverFragment.this.f71253C == null || item == null) {
                return false;
            }
            for (int i11 = 0; i11 < SearchReceiverFragment.this.f71253C.size(); i11++) {
                Group group = (Group) SearchReceiverFragment.this.f71253C.get(i11);
                if (group != null && C26117w.m106855g(group.getId(), item.getId())) {
                    return true;
                }
            }
            return SearchReceiverFragment.this.f71253C.contains(item);
        }

        @Override // com.chaoxing.mobile.notify.p239ui.C19637q0.m
        /* renamed from: D */
        public void mo76768D(Group item) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$d */
    public class ViewOnClickListenerC19464d implements View.OnClickListener {
        public ViewOnClickListenerC19464d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$e */
    public class C19465e implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C19465e() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            if (SearchReceiverFragment.this.m76763sa()) {
                SearchReceiverFragment.this.m76760oa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$f */
    public class C19466f implements GroupManager.InterfaceC13811j {
        public C19466f() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        /* renamed from: a */
        public void mo53164a(boolean result, String message) {
            SearchReceiverFragment.this.f71280i.setVisibility(8);
            if (result) {
                SearchReceiverFragment.this.m76731Aa(GroupManager.m53092I(SearchReceiverFragment.this.getActivity()).m53108B());
                SearchReceiverFragment searchReceiverFragment = SearchReceiverFragment.this;
                searchReceiverFragment.m76759na(searchReceiverFragment.f71283l);
            }
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$g */
    public class C19467g implements Observer<TMsgList2<TList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ String f71303a;

        /* renamed from: b */
        public final /* synthetic */ int f71304b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SearchReceiverFragment.this.f71279h.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19467g(final String val$keyword, final int val$page) {
            this.f71303a = val$keyword;
            this.f71304b = val$page;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsgList2<TList<ContactPersonInfo>> msgList2) {
            if (msgList2 != null && msgList2.getResult() == 1) {
                if (msgList2.getData() != null && !msgList2.getData().getList().isEmpty()) {
                    List<ContactPersonInfo> list = msgList2.getData().getList();
                    SearchReceiverFragment.this.m76739Ha(list);
                    SearchReceiverFragment.this.f71293v.addAll(list);
                    SearchReceiverFragment.this.f71293v = new ArrayList(new HashSet(SearchReceiverFragment.this.f71293v));
                }
                SearchReceiverFragment.this.m76738Ga();
                C24197p.m98584k(SearchReceiverFragment.this.getContext()).m98594u(SearchReceiverFragment.this.f71293v, this.f71303a);
                SearchReceiverFragment searchReceiverFragment = SearchReceiverFragment.this;
                searchReceiverFragment.m76736Fa(searchReceiverFragment.f71293v);
                SearchReceiverFragment.this.f71291t.clear();
                SearchReceiverFragment.this.f71291t.addAll(SearchReceiverFragment.this.f71293v);
                if (this.f71304b >= msgList2.getData().getPageCount()) {
                    SearchReceiverFragment.this.m76761pa();
                    SearchReceiverFragment.this.m76757ma();
                    SearchReceiverFragment.this.f71291t.addAll(SearchReceiverFragment.this.f71255E);
                    SearchReceiverFragment.this.f71291t.addAll(SearchReceiverFragment.this.f71252B);
                    SearchReceiverFragment.this.f71279h.setHasMoreData(false);
                    new Handler().postDelayed(new a(), 120L);
                } else {
                    SearchReceiverFragment.this.f71279h.setHasMoreData(true);
                }
                if (SearchReceiverFragment.this.f71286o != null) {
                    SearchReceiverFragment.this.f71286o.notifyDataSetChanged();
                }
                if (SearchReceiverFragment.this.f71291t.isEmpty()) {
                    SearchReceiverFragment.this.f71282k.setVisibility(0);
                    SearchReceiverFragment.this.f71282k.setText(C25727R.string.common_no_search_result);
                } else {
                    SearchReceiverFragment.this.f71282k.setVisibility(8);
                }
            }
            SearchReceiverFragment.this.f71280i.setVisibility(8);
            SearchReceiverFragment.this.f71279h.m107074y();
            SearchReceiverFragment.this.f71279h.m107125i();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$h */
    public class C19468h implements InterfaceC39534f<TMsgList2<TList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f71306a;

        public C19468h(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f71306a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsgList2<TList<ContactPersonInfo>>> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22907e(SearchReceiverFragment.f71250c0, "searchRosterUser4Client t=" + t11);
            this.f71306a.postValue(null);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsgList2<TList<ContactPersonInfo>>> call, C39533e0<TMsgList2<TList<ContactPersonInfo>>> response) {
            if (response.m160417g()) {
                this.f71306a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$i */
    public class C19469i implements InterfaceC40498c<List<ContactPersonInfo>> {
        public C19469i() {
        }

        /* renamed from: a */
        public List<ContactPersonInfo> m76775a() {
            List<ContactPersonInfo> listM76734Da;
            NBSRunnableInstrumentation.preRunMethod(this);
            new ArrayList();
            if (SearchReceiverFragment.this.f71262L != 1 && SearchReceiverFragment.this.f71262L != 2) {
                SearchReceiverFragment searchReceiverFragment = SearchReceiverFragment.this;
                listM76734Da = searchReceiverFragment.m76733Ca(searchReceiverFragment.f71283l);
            } else {
                SearchReceiverFragment searchReceiverFragment2 = SearchReceiverFragment.this;
                listM76734Da = searchReceiverFragment2.m76734Da(searchReceiverFragment2.f71283l, SearchReceiverFragment.this.f71271U);
            }
            SearchReceiverFragment.this.m76757ma();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM76734Da;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactPersonInfo> listM76775a = m76775a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM76775a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$j */
    public class C19470j implements InterfaceC40499d<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f71309a;

        /* renamed from: b */
        public final /* synthetic */ List f71310b;

        public C19470j(final List val$list, final List val$listPerson) {
            this.f71309a = val$list;
            this.f71310b = val$listPerson;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ContactPersonInfo> listSearchContactAll) {
            List<Group> listM53108B;
            List<ContactPersonInfo> arrayList = new ArrayList<>();
            if ((SearchReceiverFragment.this.f71262L == 1 || SearchReceiverFragment.this.f71262L == 2) && listSearchContactAll != null) {
                arrayList.addAll(listSearchContactAll);
            } else {
                arrayList = C24190i.m98503i(SearchReceiverFragment.this.f71284m).m98509h(listSearchContactAll);
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f71309a.addAll(arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
            }
            C24197p.m98584k(SearchReceiverFragment.this.f71284m).m98594u(this.f71309a, SearchReceiverFragment.this.f71283l);
            if (!SearchReceiverFragment.this.f71265O) {
                List<ContactPersonInfo> listM33888j2 = SearchReceiverFragment.this.f71289r.m33888j2(SearchReceiverFragment.this.f71283l);
                if (listM33888j2 != null && !listM33888j2.isEmpty()) {
                    this.f71310b.addAll(listM33888j2);
                }
                SearchReceiverFragment.this.f71293v.clear();
                List list = this.f71310b;
                if (list == null || list.isEmpty()) {
                    SearchReceiverFragment.this.f71293v.addAll(this.f71309a);
                } else {
                    for (int i11 = 0; i11 < this.f71309a.size(); i11++) {
                        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) this.f71309a.get(i11);
                        int i12 = 0;
                        while (true) {
                            if (i12 >= this.f71310b.size()) {
                                this.f71310b.add((ContactPersonInfo) this.f71309a.get(i11));
                                break;
                            }
                            if (this.f71310b.get(i12) instanceof ContactPersonInfo) {
                                if (SearchReceiverFragment.this.m76754ja((ContactPersonInfo) this.f71310b.get(i12), contactPersonInfo)) {
                                    break;
                                }
                            }
                            i12++;
                        }
                    }
                    SearchReceiverFragment.this.f71293v.addAll(this.f71310b);
                }
            }
            if (!SearchReceiverFragment.this.f71264N && (listM53108B = GroupManager.m53092I(SearchReceiverFragment.this.getActivity()).m53108B()) != null && listM53108B.size() > 0 && !SearchReceiverFragment.this.f71251A) {
                SearchReceiverFragment.this.m76767za(listM53108B);
            }
            if (SearchReceiverFragment.this.f71286o != null) {
                SearchReceiverFragment.this.f71286o.notifyDataSetChanged();
            }
            SearchReceiverFragment.this.f71280i.setVisibility(8);
            SearchReceiverFragment.this.m76723ua();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$k */
    public class C19471k extends C14185m {
        public C19471k() {
        }

        @Override // com.chaoxing.mobile.group.C14185m
        /* renamed from: e */
        public void mo54799e(Group groupInfo) {
            SearchReceiverFragment.this.m76753ia(groupInfo);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$l */
    public class C19472l implements Observer<C32518b<TDataList<Group>>> {
        public C19472l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<Group>> tDataListApiResponse) {
            TDataList<Group> tDataList;
            if (tDataListApiResponse.m132376g() && (tDataList = tDataListApiResponse.f125855c) != null && tDataList.getResult() == 1) {
                List<Group> list = tDataList.getData().getList();
                SearchReceiverFragment.this.f71252B.clear();
                if (list != null) {
                    SearchReceiverFragment.this.f71252B.addAll(list);
                }
                SearchReceiverFragment.this.m76741Ka();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SearchReceiverFragment$m */
    public final class C19473m implements LoaderManager.LoaderCallbacks<TDataList<ContactPersonInfo>> {
        public C19473m() {
        }

        public /* synthetic */ C19473m(SearchReceiverFragment searchReceiverFragment, ViewOnClickListenerC19464d viewOnClickListenerC19464d) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<ContactPersonInfo>> loader, TDataList<ContactPersonInfo> data) {
            SearchReceiverFragment.this.f71285n.destroyLoader(69);
            SearchReceiverFragment.this.f71280i.setVisibility(8);
            SearchReceiverFragment.this.f71279h.m107074y();
            SearchReceiverFragment.this.f71279h.m107125i();
            if (data.getResult() == 1) {
                SearchReceiverFragment.this.m76743Z9(data.getData().getList());
                SearchReceiverFragment.this.m76757ma();
                if (SearchReceiverFragment.this.f71251A) {
                    SearchReceiverFragment.this.m76755ka();
                } else {
                    SearchReceiverFragment.this.m76726wa();
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<ContactPersonInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 69) {
                return new DataListLoader(SearchReceiverFragment.this.f71284m, args, ContactPersonInfo.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<ContactPersonInfo>> loader) {
        }
    }

    /* renamed from: Ha */
    public final void m76739Ha(List<ContactPersonInfo> infoList) {
        for (int i11 = 0; i11 < infoList.size(); i11++) {
            ContactPersonInfo contactPersonInfo = infoList.get(i11);
            if (contactPersonInfo != null) {
                contactPersonInfo.setType(201);
            }
            if (C26117w.m106867s(contactPersonInfo.getPic()) && !C26117w.m106867s(contactPersonInfo.getPuid())) {
                contactPersonInfo.setPic(String.format(this.f71278b0, contactPersonInfo.getPuid()));
            }
        }
    }

    /* renamed from: ga */
    public final boolean m76751ga(Group group) {
        if (group == null) {
            return false;
        }
        Iterator<Group> it = this.f71253C.iterator();
        while (it.hasNext()) {
            Group next = it.next();
            if (next != null && C26117w.m106855g(next.getId(), group.getId())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 3) {
            if (resultCode == -1) {
                this.f71286o.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 5) {
            if (resultCode == -1) {
                ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
                ArrayList<Group> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedGroupItems");
                if (arrayListM156580b != null) {
                    this.f71294w = arrayListM156580b;
                }
                if (parcelableArrayListExtra != null) {
                    this.f71253C = parcelableArrayListExtra;
                }
                mo927t0();
                return;
            }
            return;
        }
        if (requestCode == 11 && resultCode == -1) {
            ArrayList<ContactPersonInfo> arrayListM156580b2 = C38006a.m156580b(true);
            ArrayList<ContactsDepartmentInfo> parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
            if (arrayListM156580b2 != null) {
                this.f71294w = arrayListM156580b2;
            }
            if (parcelableArrayListExtra2 != null) {
                this.f71257G = parcelableArrayListExtra2;
            }
            mo927t0();
        }
    }

    /* renamed from: Ja */
    private void m76695Ja() {
        this.f71292u.clear();
        this.f71293v.clear();
        this.f71279h.m107074y();
        if (this.f27009e && C26117w.m106867s(this.f71283l)) {
            return;
        }
        int i11 = this.f71262L;
        if (i11 == 1 || i11 == 2) {
            m76762qa();
            return;
        }
        if (!m76763sa()) {
            if (this.f71296y) {
                m76765va();
                return;
            } else {
                m76723ua();
                return;
            }
        }
        TextView textView = this.f71282k;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.f71291t.clear();
        C19637q0 c19637q0 = this.f71286o;
        if (c19637q0 != null) {
            c19637q0.notifyDataSetChanged();
        }
        m76760oa();
    }

    /* renamed from: La */
    private void m76698La() {
        mo31676j9(null, ((((((this.f71294w.size() - this.f71295x.size()) + this.f71253C.size()) - this.f71254D.size()) + this.f71257G.size()) - this.f71256F.size()) + this.f71260J.size()) - this.f71259I.size());
    }

    /* renamed from: ra */
    private void m76719ra(View view) {
        this.f71279h = (SwipeListView) view.findViewById(C8207R.id.listView);
        this.f71280i = view.findViewById(C8207R.id.pbWait);
        this.f71281j = view.findViewById(C8207R.id.viewReload);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f71282k = textView;
        textView.setText(C25727R.string.common_no_search_result);
        this.f71281j.setOnClickListener(new ViewOnClickListenerC19464d());
        this.f71279h.setLoadNextPageListener(new C19465e());
        this.f71279h.setAdapter((BaseAdapter) this.f71286o);
        this.f71279h.setOnItemClickListener(this);
        m76698La();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ua */
    public void m76723ua() {
        if (this.f71265O) {
            this.f71279h.m107125i();
            m76757ma();
            if (this.f71251A) {
                m76755ka();
                return;
            } else {
                m76726wa();
                return;
            }
        }
        if (!C40308b.m163733a().m163734b(this.f71283l)) {
            this.f71280i.setVisibility(8);
            this.f71279h.m107074y();
            this.f71279h.m107125i();
            return;
        }
        this.f71285n.destroyLoader(69);
        if (this.f71286o.getCount() == 0) {
            this.f71280i.setVisibility(0);
        }
        this.f71281j.setVisibility(8);
        this.f71281j.setOnClickListener(null);
        String strM86727Ib = C21883s.m86727Ib(this.f71283l, (this.f71292u.size() / 20) + 1, 20);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86727Ib);
        this.f71285n.initLoader(69, bundle, new C19473m(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wa */
    public void m76726wa() {
        if (this.f71264N) {
            m76741Ka();
            return;
        }
        List<Group> listM53108B = GroupManager.m53092I(getActivity()).m53108B();
        if (listM53108B == null || listM53108B.size() <= 0) {
            GroupManager.m53092I(getActivity()).m53127X(getActivity(), new C19461a());
        } else {
            m76767za(listM53108B);
        }
    }

    /* renamed from: xa */
    public static SearchReceiverFragment m76728xa(String kw2) {
        SearchReceiverFragment searchReceiverFragment = new SearchReceiverFragment();
        Bundle bundle = new Bundle();
        bundle.putString("kw", kw2);
        searchReceiverFragment.setArguments(bundle);
        return searchReceiverFragment;
    }

    /* renamed from: Aa */
    public final void m76731Aa(List<Group> groups) {
        if (C26117w.m106867s(this.f71283l)) {
            return;
        }
        ArrayList arrayList = new ArrayList(groups);
        ArrayList<Group> arrayList2 = this.f71252B;
        if (arrayList2 != null && arrayList2.size() > 0) {
            this.f71252B.clear();
        }
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Group group = (Group) ((Parcelable) it.next());
                if (group.getName().contains(this.f71283l)) {
                    this.f71252B.add(group);
                }
            }
        }
    }

    /* renamed from: Ba */
    public final List<MultipleUnitsInfo> m76732Ba(List<MultipleUnitsInfo> list, int fromPick) {
        AllowConfig allowConfigM98474t;
        ArrayList arrayList = new ArrayList();
        if (!C33960f.m137131g(list)) {
            for (MultipleUnitsInfo multipleUnitsInfo : list) {
                if (multipleUnitsInfo.getName().contains(this.f71283l) && (allowConfigM98474t = C24184c.m98451m(getContext()).m98474t(multipleUnitsInfo.getFid(), fromPick)) != null) {
                    C6335d.m22919d().m23008u().mo22909i(f71250c0, " searchKeywordUnits Contacts= " + allowConfigM98474t.getContacts() + " Structure= " + allowConfigM98474t.getStructure() + " type= " + multipleUnitsInfo.getType());
                    if (allowConfigM98474t.getContacts() == 1 && allowConfigM98474t.getStructure() == 1) {
                        if (TextUtils.equals(multipleUnitsInfo.getType(), "3")) {
                            arrayList.add(multipleUnitsInfo);
                        }
                    } else if (allowConfigM98474t.getContacts() == 1) {
                        if (TextUtils.equals(multipleUnitsInfo.getType(), "3") || TextUtils.equals(multipleUnitsInfo.getType(), "1")) {
                            arrayList.add(multipleUnitsInfo);
                        }
                    } else if (allowConfigM98474t.getStructure() == 1 && (TextUtils.equals(multipleUnitsInfo.getType(), "3") || TextUtils.equals(multipleUnitsInfo.getType(), "2"))) {
                        arrayList.add(multipleUnitsInfo);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: Ca */
    public final List<ContactPersonInfo> m76733Ca(String kw2) {
        if (this.f71265O) {
            return null;
        }
        return this.f71287p.m139892h0(kw2);
    }

    /* renamed from: Da */
    public final List<ContactPersonInfo> m76734Da(String kw2, String fids) {
        if (this.f71265O) {
            return new ArrayList();
        }
        List<ContactPersonInfo> listM98512l = C24190i.m98503i(this.f71284m).m98512l(this.f71287p.m139885b0(kw2, fids));
        C6335d.m22919d().m23008u().mo22909i(f71250c0, "searchPersonFromPick sz=" + listM98512l.size() + ",kw=" + kw2);
        return listM98512l;
    }

    /* renamed from: Ea */
    public final LiveData<TMsgList2<TList<ContactPersonInfo>>> m76735Ea(int page) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (!C33960f.m137136l(this.f71284m)) {
            C6335d.m22919d().m23008u().mo22911w(f71250c0, "searchRosterUser4Client NetworkNotConnected,return");
            return mediatorLiveData;
        }
        HashMap map = new HashMap();
        map.put("fid", "");
        map.put("fids", this.f71272V);
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("keyword", this.f71283l);
        map.put("deptId", "");
        map.put("includeSub", "");
        map.put("queryVisible", "");
        map.put("page", Integer.toString(page));
        map.put(Constants.KEY_SERVICE_ID, "");
        map.put("searchMode", "1");
        map.put("scrollId", "");
        ((InterfaceC37554b) C32535s.m132434f("https://structureyd.chaoxing.com/").m160426g(InterfaceC37554b.class)).m154424d(map).mo160392i(new C19468h(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: Fa */
    public final void m76736Fa(List<ContactPersonInfo> list) {
        List<ContactPersonInfo> listM33888j2 = this.f71289r.m33888j2(this.f71283l);
        ArrayList arrayList = new ArrayList();
        if (listM33888j2 == null || listM33888j2.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            ContactPersonInfo contactPersonInfo = list.get(i11);
            int i12 = 0;
            while (true) {
                if (i12 >= listM33888j2.size()) {
                    arrayList.add(contactPersonInfo);
                    break;
                } else if (TextUtils.equals(listM33888j2.get(i12).getPuid(), contactPersonInfo.getPuid())) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        list.clear();
        list.addAll(listM33888j2);
        list.addAll(arrayList);
    }

    /* renamed from: Ga */
    public final void m76738Ga() {
        if (this.f71274X && this.f71273W) {
            List<ContactPersonInfo> listM76734Da = m76734Da(this.f71283l, this.f71271U);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listM76734Da);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(this.f71293v);
            ArrayList arrayList4 = new ArrayList();
            if (!arrayList.isEmpty()) {
                arrayList4.addAll(arrayList);
                arrayList2.addAll(arrayList);
            }
            for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) arrayList3.get(i11);
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList4.size()) {
                        arrayList2.add(contactPersonInfo);
                        break;
                    } else if (TextUtils.equals(((ContactPersonInfo) arrayList4.get(i12)).getPuid(), contactPersonInfo.getPuid())) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            this.f71293v.clear();
            this.f71293v.addAll(arrayList2);
        }
    }

    /* renamed from: Ia */
    public final CommonReceiver m76740Ia(MultipleUnitsInfo unitInfo) {
        CommonReceiver commonReceiver = new CommonReceiver();
        commonReceiver.setId(unitInfo.getFid());
        commonReceiver.setName(unitInfo.getName());
        if (C26117w.m106867s(unitInfo.getFid()) || !C26117w.m106867s(unitInfo.getServiceId())) {
            commonReceiver.setType(15);
        } else {
            commonReceiver.setType(14);
        }
        AllowConfig allowConfigM98474t = C24184c.m98451m(getContext()).m98474t(unitInfo.getFid(), this.f71262L);
        if (allowConfigM98474t != null) {
            if (allowConfigM98474t.getContacts() == 1 && allowConfigM98474t.getStructure() == 1) {
                commonReceiver.setType(18);
            } else if (allowConfigM98474t.getContacts() == 1) {
                commonReceiver.setType(17);
            } else if (allowConfigM98474t.getStructure() == 1) {
                commonReceiver.setType(14);
            }
        }
        commonReceiver.setExt(unitInfo.getServiceId());
        return commonReceiver;
    }

    /* renamed from: Ka */
    public final void m76741Ka() {
        this.f71291t.clear();
        this.f71291t.addAll(this.f71293v);
        this.f71291t.addAll(this.f71255E);
        this.f71291t.addAll(this.f71252B);
        this.f71291t.addAll(this.f71258H);
        this.f71286o.notifyDataSetChanged();
        this.f71279h.postDelayed(new RunnableC19462b(), 100L);
        if (!this.f71291t.isEmpty()) {
            this.f71282k.setVisibility(8);
        } else {
            this.f71282k.setText(getString(C25727R.string.common_no_search_result));
            this.f71282k.setVisibility(0);
        }
    }

    /* renamed from: Z9 */
    public final void m76743Z9(List<ContactPersonInfo> list) {
        boolean z11;
        this.f71292u.addAll(list);
        for (ContactPersonInfo contactPersonInfo : list) {
            if (contactPersonInfo != null) {
                Iterator<ContactPersonInfo> it = this.f71293v.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (m76754ja(contactPersonInfo, it.next())) {
                            z11 = true;
                            break;
                        }
                    } else {
                        z11 = false;
                        break;
                    }
                }
                contactPersonInfo.setType(11);
                if (!z11) {
                    this.f71293v.add(contactPersonInfo);
                }
            }
        }
    }

    /* renamed from: aa */
    public final void m76744aa(List<ContactPersonInfo> list) {
        this.f71292u.addAll(list);
        for (ContactPersonInfo contactPersonInfo : list) {
            if (contactPersonInfo != null) {
                Iterator<ContactPersonInfo> it = this.f71293v.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (m76754ja(contactPersonInfo, it.next())) {
                            break;
                        }
                    } else {
                        this.f71293v.add(contactPersonInfo);
                        break;
                    }
                }
            }
        }
    }

    /* renamed from: ba */
    public final void m76745ba(ContactsDepartmentInfo departmentInfo) {
        if (departmentInfo == null) {
            return;
        }
        Iterator<ContactsDepartmentInfo> it = this.f71256F.iterator();
        while (it.hasNext()) {
            ContactsDepartmentInfo next = it.next();
            if (next != null && C26117w.m106855g(next.getId(), departmentInfo.getId())) {
                return;
            }
        }
        Iterator<ContactsDepartmentInfo> it2 = this.f71257G.iterator();
        while (it2.hasNext()) {
            ContactsDepartmentInfo next2 = it2.next();
            if (next2 != null && C26117w.m106855g(next2.getId(), departmentInfo.getId())) {
                this.f71257G.remove(departmentInfo);
                return;
            }
        }
        this.f71257G.add(departmentInfo);
    }

    @Override // com.chaoxing.mobile.notify.p239ui.C19637q0.k
    /* renamed from: c */
    public void mo76746c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100022q5(this.f71284m, 3, personInfo.getUid(), !add);
    }

    /* renamed from: ca */
    public final void m76747ca(Group group) {
        if (group == null) {
            return;
        }
        Iterator<Group> it = this.f71254D.iterator();
        while (it.hasNext()) {
            Group next = it.next();
            if (next != null && C26117w.m106855g(next.getId(), group.getId())) {
                return;
            }
        }
        Iterator<Group> it2 = this.f71253C.iterator();
        while (it2.hasNext()) {
            Group next2 = it2.next();
            if (next2 != null && C26117w.m106855g(next2.getId(), group.getId())) {
                this.f71253C.remove(next2);
                return;
            }
        }
        this.f71253C.add(group);
    }

    /* renamed from: ea */
    public final void m76749ea(ContactPersonInfo personInfo, FriendItemView itemView) {
        if (personInfo != null && this.f71297z) {
            ArrayList<ContactPersonInfo> arrayList = this.f71295x;
            int i11 = 0;
            if (arrayList != null && arrayList.size() > 0) {
                for (int i12 = 0; i12 < this.f71295x.size(); i12++) {
                    if (m76754ja(personInfo, this.f71295x.get(i12))) {
                        return;
                    }
                }
            }
            if (itemView.f93229e.isChecked()) {
                itemView.f93229e.setChecked(false);
                itemView.f93229e.setButtonDrawable(C25727R.drawable.state_unchecked);
                while (true) {
                    if (i11 >= this.f71294w.size()) {
                        break;
                    }
                    if (m76754ja(personInfo, this.f71294w.get(i11))) {
                        this.f71294w.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                itemView.f93229e.setChecked(true);
                itemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
                this.f71294w.add(personInfo);
            }
            m76698La();
        }
    }

    /* renamed from: fa */
    public final void m76750fa(MultipleUnitsInfo unitsInfo) {
        if (unitsInfo == null) {
            return;
        }
        CommonReceiver commonReceiverM76740Ia = m76740Ia(unitsInfo);
        Iterator<CommonReceiver> it = this.f71259I.iterator();
        while (it.hasNext()) {
            CommonReceiver next = it.next();
            if (next != null && C26117w.m106855g(next.getId(), commonReceiverM76740Ia.getId())) {
                return;
            }
        }
        Iterator<CommonReceiver> it2 = this.f71260J.iterator();
        while (it2.hasNext()) {
            CommonReceiver next2 = it2.next();
            if (next2 != null && C26117w.m106855g(next2.getId(), commonReceiverM76740Ia.getId())) {
                this.f71260J.remove(commonReceiverM76740Ia);
                return;
            }
        }
        this.f71260J.add(commonReceiverM76740Ia);
    }

    /* renamed from: ia */
    public final void m76753ia(Group group) {
        if (group == null) {
            return;
        }
        Iterator<Group> it = this.f71252B.iterator();
        while (it.hasNext()) {
            Group next = it.next();
            if (next instanceof Group) {
                Group group2 = next;
                if (C26117w.m106855g(group2.getBbsid(), group.getBbsid()) && group2.getStatus_join() != group.getStatus_join()) {
                    group2.setStatus_join(group.getStatus_join());
                    group2.setMem_count(group.getMem_count());
                    group2.setS_memCount(group.getS_memCount());
                    this.f71286o.notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    /* renamed from: ja */
    public final boolean m76754ja(ContactPersonInfo info1, ContactPersonInfo info2) {
        if (info1 == null || info2 == null) {
            return false;
        }
        return info1.equals(info2);
    }

    /* renamed from: ka */
    public final void m76755ka() {
        if (this.f71264N) {
            return;
        }
        this.f71263M.m77478m(100, 0, this.f71283l, 1, 20).observe(this, new C19472l());
    }

    /* renamed from: la */
    public final String m76756la(String contactFids) throws SQLException {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(contactFids)) {
            List<PersonsDeptsInfo> listM139979r = C35192f.m139960t(getContext()).m139979r("", contactFids);
            if (listM139979r != null && listM139979r.size() > 0) {
                for (int i11 = 0; i11 < listM139979r.size(); i11++) {
                    sb2.append(listM139979r.get(i11).getUid() + ",");
                }
            }
            if (!TextUtils.isEmpty(sb2.toString()) && sb2.substring(sb2.length() - 1, sb2.length()).equals(",")) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
        }
        return sb2.toString();
    }

    /* renamed from: ma */
    public final void m76757ma() {
        if (this.f71261K == C10883e.f36870n0 || this.f71264N) {
            return;
        }
        this.f71255E.clear();
        List<ContactsDepartmentInfo> listM139825u = this.f71266P == C10883e.f36851e ? null : this.f71288q.m139825u(this.f71283l);
        if (listM139825u == null) {
            listM139825u = new ArrayList<>();
        }
        listM139825u.addAll(this.f71288q.m139804A(this.f71283l, false));
        if (listM139825u.size() > 0) {
            this.f71255E.addAll(listM139825u);
        }
    }

    /* renamed from: na */
    public final void m76759na(String keyword) {
        String str;
        LiveData<TMsgList2<TList<ContactPersonInfo>>> liveDataM76735Ea;
        if (this.f27009e && C26117w.m106867s(this.f71283l)) {
            return;
        }
        if (this.f71286o.getCount() == 0) {
            this.f71280i.setVisibility(0);
        }
        int size = (this.f71293v.size() / 20) + 1;
        int i11 = this.f71262L;
        if (i11 == 1 || i11 == 2) {
            str = keyword;
            liveDataM76735Ea = m76735Ea(size);
        } else {
            str = keyword;
            liveDataM76735Ea = this.f71268R.m100203o(this.f71269S, "", str, size, 20, "" + this.f71270T);
        }
        liveDataM76735Ea.observe(this, new C19467g(str, size));
    }

    /* renamed from: oa */
    public final void m76760oa() {
        if (this.f71264N) {
            m76759na(this.f71283l);
            return;
        }
        this.f71280i.setVisibility(0);
        List<Group> listM53108B = GroupManager.m53092I(getActivity()).m53108B();
        if (listM53108B == null || listM53108B.size() <= 0 || this.f71251A) {
            GroupManager.m53092I(getActivity()).m53127X(getActivity(), new C19466f());
            return;
        }
        this.f71280i.setVisibility(8);
        m76731Aa(listM53108B);
        m76759na(this.f71283l);
    }

    /* renamed from: pa */
    public final void m76761pa() {
        this.f71258H.clear();
        List<MultipleUnitsInfo> list = (List) C38007b.m156584b().m156587d(C38007b.f140419c);
        int i11 = this.f71262L;
        if (i11 == 1) {
            if (C24158e.f90879c && C24158e.f90886j) {
                C6335d.m22919d().m23008u().mo22935D(" getSearchUnits fromPick=1 ");
                this.f71258H = m76732Ba(list, 1);
            }
        } else if (i11 == 2 && C24157d.f90842c && C24157d.f90849j) {
            C6335d.m22919d().m23008u().mo22935D(" getSearchUnits fromPick=1 ");
            this.f71258H = m76732Ba(list, 2);
        }
        if (C33960f.m137131g(this.f71258H)) {
            return;
        }
        this.f71291t.addAll(this.f71258H);
    }

    /* renamed from: qa */
    public final void m76762qa() {
        boolean zFind;
        int i11 = this.f71262L;
        if (i11 == 1) {
            this.f71271U = this.f71290s.m98471q();
            this.f71272V = this.f71290s.m98472r();
        } else if (i11 == 2) {
            this.f71271U = this.f71290s.m98468n();
            this.f71272V = this.f71290s.m98469o();
        }
        C6335d.m22919d().m23008u().mo22909i(f71250c0, "handlePickSearch --" + this.f71271U + ";" + this.f71272V);
        if (C26117w.m106867s(this.f71272V)) {
            zFind = false;
        } else {
            Matcher matcher = Pattern.compile("(?<!\\d)1385,|,1385(?!\\d)|(?<!\\d)1385(?!\\d)").matcher(this.f71272V);
            zFind = matcher.find();
            String strReplaceAll = matcher.replaceAll("");
            this.f71272V = strReplaceAll;
            if (!C26117w.m106867s(strReplaceAll)) {
                this.f71273W = true;
            }
        }
        if (!C26117w.m106867s(this.f71271U)) {
            if (!Pattern.compile("(?<!\\d)1385,|,1385(?!\\d)|(?<!\\d)1385(?!\\d)").matcher(this.f71271U).find() && zFind) {
                this.f71271U += ",1385";
            }
            this.f71274X = true;
        } else if (zFind) {
            this.f71271U = C10882d.f36811a;
            this.f71274X = true;
        }
        C6335d.m22919d().m23008u().mo22909i(f71250c0, "handlePickSearch c=" + this.f71274X + ",s=" + this.f71273W + ",fp=" + this.f71262L);
        boolean z11 = this.f71274X;
        if (z11 && this.f71273W) {
            m76760oa();
        } else if (z11) {
            m76765va();
        } else if (this.f71273W) {
            m76760oa();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        Intent intent = new Intent();
        Iterator<Group> it = this.f71253C.iterator();
        while (it.hasNext()) {
            Group next = it.next();
            if (next != null) {
                Iterator<Group> it2 = this.f71252B.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Group next2 = it2.next();
                        if (next2 instanceof Group) {
                            Group group = next2;
                            if (C26117w.m106855g(next.getId(), group.getId())) {
                                next.setName(group.getName());
                                break;
                            }
                        }
                    }
                }
            }
        }
        intent.putParcelableArrayListExtra("selectedItems", this.f71294w);
        intent.putParcelableArrayListExtra("selectedDeptItems", this.f71257G);
        intent.putParcelableArrayListExtra("selectedGroupItems", this.f71253C);
        intent.putParcelableArrayListExtra("selectedCommonItems", this.f71260J);
        this.f71284m.setResult(-1, intent);
        this.f71284m.finish();
    }

    @Subscribe
    public void updateFollowState(C37257b followState) {
        C19637q0 c19637q0 = this.f71286o;
        if (c19637q0 != null) {
            c19637q0.notifyDataSetChanged();
        }
    }

    /* renamed from: va */
    public final void m76765va() {
        this.f71280i.setVisibility(0);
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        InterfaceC40497b interfaceC40497b = this.f71275Y;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f71275Y.cancel();
        }
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new C19469i());
        this.f71275Y = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31205b(new C19470j(listSynchronizedList, listSynchronizedList2));
    }

    /* renamed from: za */
    public final void m76767za(List<Group> groups) {
        if (C26117w.m106867s(this.f71283l)) {
            return;
        }
        ArrayList arrayList = new ArrayList(groups);
        ArrayList<Group> arrayList2 = this.f71252B;
        if (arrayList2 != null && arrayList2.size() > 0) {
            this.f71252B.clear();
        }
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Group group = (Group) ((Parcelable) it.next());
                if (group.getName().contains(this.f71283l)) {
                    this.f71252B.add(group);
                }
            }
        }
        m76741Ka();
    }

    /* renamed from: G7 */
    public void m76737G7(Group group) {
        m76747ca(group);
        this.f71286o.notifyDataSetChanged();
        m76698La();
    }

    /* renamed from: Ma */
    public final boolean m76742Ma(List<ContactPersonInfo> list0, ContactPersonInfo personInfo) {
        int iIndexOf = list0.indexOf(personInfo);
        if (iIndexOf > -1) {
            ContactPersonInfo contactPersonInfo = list0.get(iIndexOf);
            if (!C26117w.m106867s(contactPersonInfo.getPuid())) {
                return true;
            }
            list0.remove(iIndexOf);
            personInfo.setLastReadTime(contactPersonInfo.getLastReadTime());
            personInfo.setType(contactPersonInfo.getType());
            list0.add(iIndexOf, personInfo);
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        if (!C26117w.m106867s(keyword)) {
            this.f71283l = keyword;
            this.f71286o.m77431o(keyword);
            m76695Ja();
        }
    }

    /* renamed from: da */
    public final void m76748da(Group group) {
        Bundle arguments = getArguments();
        arguments.putString("groupId", group.getId());
        arguments.putBoolean("choiceModel", this.f71297z);
        arguments.putParcelableArrayList("selectedItems", this.f71294w);
        arguments.putParcelableArrayList("selectedGroupItems", this.f71253C);
        arguments.remove("kw");
        C8107h.m31050e(this, GroupMemberFragment.class, arguments, 5);
    }

    /* renamed from: ha */
    public final boolean m76752ha(String value, String kw2) {
        if (C26117w.m106867s(value) || !value.replaceAll(" ", "").contains(kw2)) {
            return false;
        }
        return true;
    }

    @Override // com.chaoxing.mobile.notify.p239ui.C19637q0.l
    /* renamed from: n5 */
    public void mo76758n5(ContactsDepartmentInfo departmentInfo) {
        m76745ba(departmentInfo);
        this.f71286o.notifyDataSetChanged();
        m76698La();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f71284m = activity;
        this.f71268R = (ContactAllViewModel) new ViewModelProvider(this).get(ContactAllViewModel.class);
        this.f71285n = getLoaderManager();
        this.f71263M = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        this.f71288q = C35187a.m139803v(activity);
        this.f71287p = C35189c.m139842N(activity);
        this.f71289r = C8768q1.m33733O0(activity);
        this.f71290s = C24184c.m98451m(activity);
        C14183l.m54785a().registerObserver(this.f71276Z);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f71266P = arguments.getInt(C10883e.f36843a, 0);
            this.f71296y = arguments.getBoolean("showContacts", false);
            this.f71297z = arguments.getBoolean("choiceModel", false);
            this.f71251A = arguments.getBoolean("isManagerGroup", false);
            this.f71264N = arguments.getBoolean("onlyChoicePerson", false);
            this.f71265O = arguments.getBoolean("onlyChoiceGroup", false);
            C6335d.m22919d().m23008u().mo22909i(f71250c0, "onAttach cp=" + this.f71264N + ",cg=" + this.f71265O + ",mg=" + this.f71251A + ",sc=" + this.f71296y);
            ArrayList<Group> parcelableArrayList = arguments.getParcelableArrayList("selectedGroupItems");
            if (parcelableArrayList != null) {
                this.f71253C = parcelableArrayList;
                this.f71254D = new ArrayList<>(parcelableArrayList);
            }
            ArrayList<ContactsDepartmentInfo> parcelableArrayList2 = arguments.getParcelableArrayList("selectedDeptItems");
            if (parcelableArrayList2 != null) {
                this.f71257G = parcelableArrayList2;
                this.f71256F = new ArrayList<>(parcelableArrayList2);
            }
            ArrayList<CommonReceiver> parcelableArrayList3 = arguments.getParcelableArrayList("selectedCommonItems");
            if (parcelableArrayList3 != null) {
                this.f71260J = parcelableArrayList3;
                this.f71259I = new ArrayList<>(parcelableArrayList3);
            }
            this.f71261K = arguments.getInt("mFrom", 0);
            this.f71262L = arguments.getInt("fromPick", 0);
            this.f71267Q = arguments.getInt("fromNotice", 0);
        }
        C19637q0 c19637q0 = new C19637q0(getActivity(), this.f71291t);
        this.f71286o = c19637q0;
        c19637q0.m77431o(this.f71283l);
        this.f71286o.m77440x(this.f71296y);
        this.f71286o.m77426j(this.f71297z);
        this.f71286o.m77428l(this.f71261K);
        if (this.f71297z) {
            ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
            if (arrayListM156580b != null) {
                this.f71294w = arrayListM156580b;
                this.f71295x = new ArrayList<>(arrayListM156580b);
            }
            this.f71286o.m77438v(this.f71294w);
            this.f71286o.m77437u(this.f71295x);
        }
        this.f71286o.m77436t(this.f71256F);
        this.f71286o.m77435s(this.f71257G);
        this.f71286o.m77432p(this);
        this.f71286o.m77430n(this);
        this.f71286o.m77439w(this.f71277a0);
        if (this.f71297z) {
            this.f71286o.m77434r(this.f71259I);
            this.f71286o.m77433q(this.f71260J);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        super.onCreateView(inflater, container, savedInstanceState);
        View viewInflate = inflater.inflate(C24133R.layout.fragment_search_person, (ViewGroup) null);
        m76719ra(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C14183l.m54785a().unregisterObserver(this.f71276Z);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Object itemAtPosition = parent.getItemAtPosition(position);
        if (itemAtPosition instanceof ContactPersonInfo) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) itemAtPosition;
            if (this.f71297z && (view instanceof FriendItemView)) {
                m76749ea(contactPersonInfo, (FriendItemView) view);
            }
            m31678w8();
        } else if (!(itemAtPosition instanceof ContactsDepartmentInfo)) {
            if (itemAtPosition instanceof Group) {
                Group group = (Group) itemAtPosition;
                if (group.getIsFolder() != 1) {
                    boolean z11 = this.f71297z;
                    if (z11 && this.f71265O) {
                        m76737G7(group);
                        NBSActionInstrumentation.onItemClickExit();
                        return;
                    } else if (z11 && m76751ga(group)) {
                        m76737G7(group);
                    } else {
                        m76748da(group);
                    }
                }
            } else if (itemAtPosition instanceof MultipleUnitsInfo) {
                MultipleUnitsInfo multipleUnitsInfo = (MultipleUnitsInfo) itemAtPosition;
                if (this.f71297z) {
                    m76766ya(multipleUnitsInfo);
                }
            }
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        C19637q0 c19637q0 = this.f71286o;
        if (c19637q0 != null) {
            c19637q0.notifyDataSetChanged();
        }
        m76698La();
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

    /* renamed from: sa */
    public final boolean m76763sa() {
        C26117w.m106855g(AccountManager.m97946E().m97969F().getFid(), C10882d.f36811a);
        return false;
    }

    /* renamed from: ta */
    public boolean m76764ta(ContactPersonInfo personInfo, String kw2) {
        if (m76752ha(personInfo.getName(), kw2) || m76752ha(personInfo.getFullpinyin(), kw2) || m76752ha(personInfo.getSimplepinyin(), kw2)) {
            return true;
        }
        if (kw2.length() > 3) {
            if (m76752ha(personInfo.getPhone(), kw2) || m76752ha(personInfo.getEmail(), kw2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: ya */
    public final void m76766ya(MultipleUnitsInfo unitsInfo) {
        m76750fa(unitsInfo);
        this.f71286o.notifyDataSetChanged();
        m76698La();
    }
}
