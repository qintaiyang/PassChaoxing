package com.chaoxing.study.contacts.p267ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.SQLException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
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
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.PersonsDeptsInfo;
import com.chaoxing.study.contacts.blacklist.model.BlackedPersonEntity;
import com.chaoxing.study.contacts.manager.C24184c;
import com.chaoxing.study.contacts.manager.C24190i;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.contacts.p267ui.C24465c0;
import com.chaoxing.study.contacts.viewmodel.ContactAllViewModel;
import com.chaoxing.study.contacts.widget.FriendItemView;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.p294to.TMsgList2;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import de.C32535s;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ls.InterfaceC37554b;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p583fs.C33140i;
import p693js.C35187a;
import p693js.C35189c;
import p693js.C35192f;
import p723ks.C37257b;
import p790ns.C38006a;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import tj.C40307a;
import tj.C40308b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SearchPersonFragment extends BaseSearchFragment implements AdapterView.OnItemClickListener, View.OnClickListener, C24465c0.f {

    /* renamed from: C0 */
    public static final int f92524C0 = 20;

    /* renamed from: P0 */
    public static final int f92525P0 = 69;

    /* renamed from: V0 */
    public static final int f92526V0 = 3;

    /* renamed from: W0 */
    public static final int f92527W0 = 23;

    /* renamed from: X */
    public static final String f92528X = "SearchPersonFragment";

    /* renamed from: X0 */
    public static int f92529X0 = 66;

    /* renamed from: Y */
    public static int f92530Y = 11;

    /* renamed from: Y0 */
    public static ArrayList<ContactPersonInfo> f92531Y0 = new ArrayList<>();

    /* renamed from: Z */
    public static final int f92532Z = 65281;

    /* renamed from: a0 */
    public static int f92533a0 = 2046;

    /* renamed from: b0 */
    public static final int f92534b0 = 65280;

    /* renamed from: c0 */
    public static final int f92535c0 = 65282;

    /* renamed from: E */
    public C35187a f92540E;

    /* renamed from: G */
    public String f92542G;

    /* renamed from: H */
    public InterfaceC40497b f92543H;

    /* renamed from: I */
    public String f92544I;

    /* renamed from: J */
    public String f92545J;

    /* renamed from: L */
    public ContactAllViewModel f92547L;

    /* renamed from: M */
    public int f92548M;

    /* renamed from: N */
    public int f92549N;

    /* renamed from: O */
    public int f92550O;

    /* renamed from: P */
    public C24184c f92551P;

    /* renamed from: Q */
    public String f92552Q;

    /* renamed from: R */
    public String f92553R;

    /* renamed from: S */
    public boolean f92554S;

    /* renamed from: T */
    public boolean f92555T;

    /* renamed from: h */
    public ArrayList<ContactPersonInfo> f92559h;

    /* renamed from: i */
    public SwipeListView f92560i;

    /* renamed from: j */
    public View f92561j;

    /* renamed from: k */
    public View f92562k;

    /* renamed from: l */
    public LoaderManager f92563l;

    /* renamed from: m */
    public C24465c0 f92564m;

    /* renamed from: n */
    public int f92565n;

    /* renamed from: o */
    public TextView f92566o;

    /* renamed from: p */
    public String f92567p;

    /* renamed from: r */
    public C35189c f92569r;

    /* renamed from: s */
    public int f92570s;

    /* renamed from: t */
    public int f92571t;

    /* renamed from: v */
    public View f92573v;

    /* renamed from: w */
    public Activity f92574w;

    /* renamed from: q */
    public List<Parcelable> f92568q = Collections.synchronizedList(new ArrayList());

    /* renamed from: u */
    public boolean f92572u = false;

    /* renamed from: x */
    public boolean f92575x = false;

    /* renamed from: y */
    public ArrayList<ContactPersonInfo> f92576y = new ArrayList<>();

    /* renamed from: z */
    public ArrayList<ContactsDepartmentInfo> f92577z = new ArrayList<>();

    /* renamed from: A */
    public ArrayList<ContactPersonInfo> f92536A = new ArrayList<>();

    /* renamed from: B */
    public int f92537B = 0;

    /* renamed from: C */
    public int f92538C = 0;

    /* renamed from: D */
    public int f92539D = 0;

    /* renamed from: F */
    public ArrayList<ContactsDepartmentInfo> f92541F = new ArrayList<>();

    /* renamed from: K */
    public int f92546K = 0;

    /* renamed from: U */
    public boolean f92556U = true;

    /* renamed from: V */
    public int f92557V = 0;

    /* renamed from: W */
    public String f92558W = "https://photo.chaoxing.com/p/%s_80";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$a */
    public class C24424a implements Observer<TMsgList2<TList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ List f92578a;

        /* renamed from: b */
        public final /* synthetic */ String f92579b;

        /* renamed from: c */
        public final /* synthetic */ int f92580c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SearchPersonFragment.this.f92560i.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C24424a(final List val$personInfoList, final String val$keyword, final int val$page) {
            this.f92578a = val$personInfoList;
            this.f92579b = val$keyword;
            this.f92580c = val$page;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsgList2<TList<ContactPersonInfo>> msgList2) {
            if (msgList2 != null && msgList2.getResult() == 1) {
                if (msgList2.getData() != null && !msgList2.getData().getList().isEmpty()) {
                    List<ContactPersonInfo> list = msgList2.getData().getList();
                    SearchPersonFragment.this.m99868ea(list);
                    List list2 = this.f92578a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (ContactPersonInfo contactPersonInfo : list) {
                            Iterator it = this.f92578a.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (TextUtils.equals(((ContactPersonInfo) it.next()).getPuid(), contactPersonInfo.getPuid())) {
                                        break;
                                    }
                                } else {
                                    SearchPersonFragment.this.f92568q.add(contactPersonInfo);
                                    break;
                                }
                            }
                        }
                    } else {
                        C24197p.m98584k(SearchPersonFragment.this.getContext()).m98594u(list, this.f92579b);
                        SearchPersonFragment.this.f92568q.addAll(list);
                    }
                }
                SearchPersonFragment.this.m99867da();
                SearchPersonFragment searchPersonFragment = SearchPersonFragment.this;
                searchPersonFragment.m99866ca(searchPersonFragment.f92568q);
                if (this.f92578a != null) {
                    C6335d.m22919d().m23008u().mo22909i(SearchPersonFragment.f92528X, SearchPersonFragment.this.f92567p + "getSearchRosterUser=" + this.f92578a.size() + "," + SearchPersonFragment.this.f92550O + "," + SearchPersonFragment.this.f92568q.size());
                }
                if (SearchPersonFragment.this.f92564m != null) {
                    SearchPersonFragment.this.f92564m.m100048m(SearchPersonFragment.this.f92568q);
                    SearchPersonFragment.this.f92564m.notifyDataSetChanged();
                }
                if (this.f92580c >= msgList2.getData().getPageCount()) {
                    SearchPersonFragment.this.f92560i.setHasMoreData(false);
                    new Handler().postDelayed(new a(), 120L);
                } else {
                    SearchPersonFragment.this.f92560i.setHasMoreData(true);
                }
                if (SearchPersonFragment.this.f92568q.isEmpty()) {
                    SearchPersonFragment.this.f92566o.setVisibility(0);
                    SearchPersonFragment.this.f92566o.setText(C25727R.string.common_no_search_result);
                } else {
                    SearchPersonFragment.this.f92566o.setVisibility(8);
                }
            }
            SearchPersonFragment.this.f92561j.setVisibility(8);
            SearchPersonFragment.this.f92560i.m107074y();
            SearchPersonFragment.this.f92560i.m107125i();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$b */
    public class C24425b implements InterfaceC39534f<TMsgList2<TList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f92582a;

        public C24425b(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f92582a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsgList2<TList<ContactPersonInfo>>> call, Throwable t11) {
            this.f92582a.postValue(null);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsgList2<TList<ContactPersonInfo>>> call, C39533e0<TMsgList2<TList<ContactPersonInfo>>> response) {
            if (response.m160417g()) {
                this.f92582a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$c */
    public class C24426c implements InterfaceC40498c<List<Parcelable>> {
        public C24426c() {
        }

        /* renamed from: a */
        public List<Parcelable> m99897a() {
            List<Parcelable> listM99892X9;
            NBSRunnableInstrumentation.preRunMethod(this);
            SearchPersonFragment searchPersonFragment = SearchPersonFragment.this;
            if (searchPersonFragment.f92572u) {
                listM99892X9 = searchPersonFragment.f92549N == 3 ? searchPersonFragment.m99892X9() : searchPersonFragment.m99891W9();
            } else {
                listM99892X9 = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM99892X9;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Parcelable> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Parcelable> listM99897a = m99897a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM99897a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$d */
    public class C24427d implements InterfaceC40499d<List<Parcelable>> {
        public C24427d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Parcelable> pParcelables) {
            if (pParcelables != null && !pParcelables.isEmpty()) {
                SearchPersonFragment.this.f92568q.addAll(pParcelables);
            }
            C6335d.m22919d().m23008u().mo22909i(SearchPersonFragment.f92528X, SearchPersonFragment.this.f92567p + "updateData=" + SearchPersonFragment.this.f92549N + "," + SearchPersonFragment.this.f92568q.size());
            if (C33960f.m137136l(SearchPersonFragment.this.f92574w)) {
                SearchPersonFragment.this.m99862V9();
                return;
            }
            SearchPersonFragment.this.f92561j.setVisibility(8);
            if (SearchPersonFragment.this.f92568q.isEmpty()) {
                SearchPersonFragment.this.f92566o.setVisibility(0);
                SearchPersonFragment.this.f92566o.setText(C25727R.string.common_no_search_result);
            } else {
                SearchPersonFragment.this.f92566o.setVisibility(8);
                if (SearchPersonFragment.this.f92564m != null) {
                    SearchPersonFragment.this.f92564m.notifyDataSetChanged();
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$e */
    public class C24428e implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C24428e() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            SearchPersonFragment.this.m99862V9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$f */
    public class C24429f implements AbsListView.OnScrollListener {
        public C24429f() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState != 0) {
                C8162a.m31301a(SearchPersonFragment.this.getActivity().getCurrentFocus());
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$g */
    public class C24430g implements InterfaceC40499d<BlackedPersonEntity> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92588a;

        /* renamed from: b */
        public final /* synthetic */ FriendItemView f92589b;

        public C24430g(final ContactPersonInfo val$personInfo, final FriendItemView val$itemView) {
            this.f92588a = val$personInfo;
            this.f92589b = val$itemView;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(BlackedPersonEntity blackedPersonEntity) {
            if (blackedPersonEntity != null) {
                C6518a.m23606k(SearchPersonFragment.this.getContext(), SearchPersonFragment.this.getActivity().getString(C24133R.string.declined_your_invitation, this.f92588a.getName())).m23618n(17, 0, 0).m23623s();
            } else {
                SearchPersonFragment.this.m99856L9(this.f92588a, this.f92589b);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            SearchPersonFragment.this.m99856L9(this.f92588a, this.f92589b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$h */
    public class C24431h implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C24431h() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            SearchPersonFragment.this.m99862V9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$i */
    public class C24432i implements Comparator<ContactPersonInfo> {
        public C24432i() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo o12, ContactPersonInfo o22) {
            if (o12.getFullpinyin() != null && o22.getFullpinyin() != null && o12.getFullpinyin().compareTo(o22.getFullpinyin()) != 0) {
                if (o12.getFullpinyin().compareTo(o22.getFullpinyin()) >= 0) {
                    return 1;
                }
                return -1;
            }
            if (o12.getName() != null && o22.getName() != null && o12.getName().compareTo(o22.getName()) != 0) {
                if (o12.getName().compareTo(o22.getName()) >= 0) {
                    return 1;
                }
                return -1;
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$j */
    public class C24433j implements InterfaceC40498c<List<ContactPersonInfo>> {
        public C24433j() {
        }

        /* renamed from: a */
        public List<ContactPersonInfo> m99901a() {
            List<ContactPersonInfo> listM139896j0;
            NBSRunnableInstrumentation.preRunMethod(this);
            SearchPersonFragment searchPersonFragment = SearchPersonFragment.this;
            if (searchPersonFragment.f92538C == 1 && searchPersonFragment.f92548M != 1) {
                listM139896j0 = SearchPersonFragment.this.f92569r.m139896j0(SearchPersonFragment.this.f92567p);
            } else {
                listM139896j0 = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM139896j0;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactPersonInfo> listM99901a = m99901a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM99901a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$k */
    public class C24434k implements InterfaceC40499d<List<ContactPersonInfo>> {
        public C24434k() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ContactPersonInfo> personInfoList) {
            if (personInfoList != null && !personInfoList.isEmpty()) {
                SearchPersonFragment.this.f92568q.addAll(personInfoList);
            }
            SearchPersonFragment searchPersonFragment = SearchPersonFragment.this;
            searchPersonFragment.m99888P9(searchPersonFragment.f92567p, personInfoList);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$l */
    public final class C24435l implements LoaderManager.LoaderCallbacks<TDataList<ContactPersonInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SearchPersonFragment.this.f92560i.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.SearchPersonFragment$l$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                SearchPersonFragment.this.m99862V9();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C24435l() {
        }

        public /* synthetic */ C24435l(SearchPersonFragment searchPersonFragment, C24426c c24426c) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<ContactPersonInfo>> loader, TDataList<ContactPersonInfo> data) throws Throwable {
            SearchPersonFragment.this.f92563l.destroyLoader(69);
            if (data.getResult() == 1) {
                SearchPersonFragment.this.f92565n = data.getData().getAllCount();
                if (SearchPersonFragment.this.f92559h.isEmpty()) {
                    SearchPersonFragment.this.f92564m.m100048m(SearchPersonFragment.this.f92568q);
                }
                SearchPersonFragment.this.m99855J9(data.getData().getList());
                SearchPersonFragment.this.f92564m.notifyDataSetChanged();
                if (SearchPersonFragment.this.f92559h.size() >= SearchPersonFragment.this.f92565n) {
                    SearchPersonFragment.this.f92560i.setHasMoreData(false);
                    new Handler().postDelayed(new a(), 150L);
                } else {
                    SearchPersonFragment.this.f92560i.setHasMoreData(true);
                }
                if (SearchPersonFragment.this.f92568q.isEmpty()) {
                    SearchPersonFragment.this.f92566o.setVisibility(0);
                    SearchPersonFragment.this.f92566o.setText(C25727R.string.common_no_search_result);
                } else {
                    SearchPersonFragment.this.f92566o.setVisibility(8);
                }
            } else {
                if (SearchPersonFragment.this.f92568q.isEmpty()) {
                    SearchPersonFragment.this.f92562k.setVisibility(0);
                    SearchPersonFragment.this.f92562k.setOnClickListener(new b());
                }
                String errorMsg = data.getErrorMsg();
                if (TextUtils.isEmpty(errorMsg)) {
                    errorMsg = "加载失败";
                }
                C6518a.m23606k(SearchPersonFragment.this.getActivity(), errorMsg).m23623s();
            }
            SearchPersonFragment.this.f92561j.setVisibility(8);
            SearchPersonFragment.this.f92560i.m107074y();
            SearchPersonFragment.this.f92560i.m107125i();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<ContactPersonInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 69) {
                return new DataListLoader(SearchPersonFragment.this.f92574w, args, ContactPersonInfo.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<ContactPersonInfo>> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ea */
    public void m99868ea(List<ContactPersonInfo> infoList) {
        for (int i11 = 0; i11 < infoList.size(); i11++) {
            ContactPersonInfo contactPersonInfo = infoList.get(i11);
            if (contactPersonInfo != null) {
                contactPersonInfo.setType(201);
            }
            if (TextUtils.isEmpty(contactPersonInfo.getPic()) && !TextUtils.isEmpty(contactPersonInfo.getPuid())) {
                contactPersonInfo.setPic(String.format(this.f92558W, contactPersonInfo.getPuid()));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 3) {
            if (resultCode == -1) {
                this.f92564m.notifyDataSetChanged();
            }
        } else {
            if (requestCode == f92529X0) {
                this.f92564m.notifyDataSetChanged();
                return;
            }
            if (requestCode != 23) {
                if (requestCode == 65281 && resultCode == -1) {
                    C40307a.m163716j().mo63289a(requestCode, resultCode, data);
                    return;
                }
                return;
            }
            if (resultCode == -1) {
                getActivity().setResult(-1, new Intent());
                getActivity().finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m99855J9(List<ContactPersonInfo> list) throws Throwable {
        boolean z11;
        if (list != null) {
            C6335d.m22919d().m23008u().mo22911w(f92528X, "addSeachPersonList =" + list.size());
        }
        this.f92559h.addAll(list);
        for (ContactPersonInfo contactPersonInfo : list) {
            Iterator<Parcelable> it = this.f92568q.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                }
                Parcelable next = it.next();
                if (next instanceof ContactPersonInfo) {
                    ContactPersonInfo contactPersonInfo2 = (ContactPersonInfo) next;
                    z11 = true;
                    if (!TextUtils.isEmpty(contactPersonInfo.getPuid()) && !TextUtils.isEmpty(contactPersonInfo2.getPuid())) {
                        if (TextUtils.equals(contactPersonInfo.getPuid(), contactPersonInfo2.getPuid())) {
                            break;
                        }
                    } else {
                        if (!TextUtils.isEmpty(contactPersonInfo.getUid()) && !TextUtils.isEmpty(contactPersonInfo2.getUid()) && TextUtils.equals(contactPersonInfo.getUid(), contactPersonInfo2.getUid())) {
                            break;
                        }
                    }
                }
            }
            contactPersonInfo.setType(11);
            if (!z11) {
                this.f92568q.add(contactPersonInfo);
                C35189c c35189c = this.f92569r;
                if (c35189c != null) {
                    c35189c.m139919v0(contactPersonInfo, "addSeachPersonList");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m99856L9(ContactPersonInfo personInfo, FriendItemView itemView) {
        if (this.f92575x) {
            ArrayList<ContactPersonInfo> arrayList = f92531Y0;
            int i11 = 0;
            if (arrayList != null && arrayList.size() > 0) {
                for (int i12 = 0; i12 < f92531Y0.size(); i12++) {
                    if (TextUtils.equals(personInfo.getPuid(), f92531Y0.get(i12).getPuid())) {
                        return;
                    }
                }
            }
            ArrayList<ContactPersonInfo> arrayList2 = this.f92536A;
            if (arrayList2 != null && arrayList2.size() > 0) {
                for (int i13 = 0; i13 < this.f92536A.size(); i13++) {
                    if (TextUtils.equals(personInfo.getPuid(), this.f92536A.get(i13).getPuid())) {
                        return;
                    }
                }
            }
            if (itemView.f93229e.isChecked()) {
                itemView.f93229e.setChecked(false);
                itemView.f93229e.setButtonDrawable(C25727R.drawable.state_unchecked);
                while (true) {
                    if (i11 >= this.f92576y.size()) {
                        break;
                    }
                    ContactPersonInfo contactPersonInfo = this.f92576y.get(i11);
                    if (TextUtils.isEmpty(personInfo.getPuid()) || TextUtils.isEmpty(contactPersonInfo.getPuid())) {
                        if (!TextUtils.isEmpty(personInfo.getUid()) && !TextUtils.isEmpty(contactPersonInfo.getUid()) && personInfo.getUid().equals(contactPersonInfo.getUid())) {
                            this.f92576y.remove(i11);
                            break;
                        }
                        i11++;
                    } else {
                        if (TextUtils.equals(personInfo.getPuid(), contactPersonInfo.getPuid())) {
                            this.f92576y.remove(i11);
                            break;
                        }
                        i11++;
                    }
                }
            } else {
                itemView.f93229e.setChecked(true);
                this.f92576y.add(personInfo);
                itemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
            }
            m99870ga();
        }
    }

    /* renamed from: O9 */
    private String m99858O9(String contactFids) throws SQLException {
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

    /* renamed from: Q9 */
    private void m99859Q9() {
        boolean zFind;
        int i11 = this.f92550O;
        if (i11 == 1) {
            this.f92552Q = this.f92551P.m98471q();
            this.f92553R = this.f92551P.m98472r();
        } else if (i11 == 2) {
            this.f92552Q = this.f92551P.m98468n();
            this.f92553R = this.f92551P.m98469o();
        } else if (this.f92557V == 2) {
            this.f92552Q = this.f92551P.m98462f();
            this.f92553R = this.f92551P.m98463g();
        }
        C6335d.m22919d().m23008u().mo22909i(f92528X, "handlePickSearch --" + this.f92552Q + ";" + this.f92553R);
        if (TextUtils.isEmpty(this.f92553R)) {
            zFind = false;
        } else {
            Matcher matcher = Pattern.compile("(?<!\\d)1385,|,1385(?!\\d)|(?<!\\d)1385(?!\\d)").matcher(this.f92553R);
            zFind = matcher.find();
            String strReplaceAll = matcher.replaceAll("");
            this.f92553R = strReplaceAll;
            if (!TextUtils.isEmpty(strReplaceAll)) {
                this.f92554S = true;
            }
        }
        if (!TextUtils.isEmpty(this.f92552Q)) {
            if (!Pattern.compile("(?<!\\d)1385,|,1385(?!\\d)|(?<!\\d)1385(?!\\d)").matcher(this.f92552Q).find() && zFind) {
                this.f92552Q += ",1385";
            }
            this.f92555T = true;
        } else if (zFind) {
            this.f92552Q = C10882d.f36811a;
            this.f92555T = true;
        }
        boolean z11 = this.f92555T;
        if (z11 && this.f92554S) {
            m99887N9();
            return;
        }
        if (z11) {
            m99869fa();
            return;
        }
        if (this.f92554S) {
            m99887N9();
            return;
        }
        this.f92560i.removeFooterView(this.f92573v);
        this.f92561j.setVisibility(8);
        this.f92566o.setVisibility(0);
        this.f92566o.setText(C25727R.string.common_no_search_result);
    }

    /* renamed from: S9 */
    private void m99860S9(View view) {
        SwipeListView swipeListView = (SwipeListView) view.findViewById(C24133R.id.listView);
        this.f92560i = swipeListView;
        swipeListView.setOnItemClickListener(this);
        this.f92561j = view.findViewById(C24133R.id.pbWait);
        this.f92562k = view.findViewById(C24133R.id.viewReload);
        TextView textView = (TextView) view.findViewById(C24133R.id.tvNoDataTip);
        this.f92566o = textView;
        textView.setText(C25727R.string.common_no_search_result);
        this.f92562k.setOnClickListener(this);
        this.f92560i.setLoadNextPageListener(new C24428e());
        this.f92560i.setOnScrollListener(new C24429f());
    }

    /* renamed from: T9 */
    private boolean m99861T9() {
        return this.f92546K == ChooseContactsPersonnelActivity.f91771b;
    }

    /* renamed from: Y9 */
    public static SearchPersonFragment m99863Y9(String kw2) {
        SearchPersonFragment searchPersonFragment = new SearchPersonFragment();
        Bundle bundle = new Bundle();
        bundle.putString("kw", kw2);
        searchPersonFragment.setArguments(bundle);
        return searchPersonFragment;
    }

    /* renamed from: aa */
    private LiveData<TMsgList2<TList<ContactPersonInfo>>> m99865aa(int page) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        HashMap map = new HashMap();
        map.put("fid", "");
        map.put("fids", this.f92553R);
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("keyword", this.f92567p);
        map.put("deptId", "");
        map.put("includeSub", "");
        map.put("queryVisible", "");
        map.put("page", Integer.toString(page));
        map.put(Constants.KEY_SERVICE_ID, "");
        map.put("searchMode", "1");
        map.put("scrollId", "");
        ((InterfaceC37554b) C32535s.m132434f("https://structureyd.chaoxing.com/").m160426g(InterfaceC37554b.class)).m154424d(map).mo160392i(new C24425b(mediatorLiveData));
        return mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m99867da() {
        if (this.f92555T && this.f92554S) {
            List<ContactPersonInfo> listM98512l = C24190i.m98503i(this.f92574w).m98512l(this.f92569r.m139885b0(this.f92567p, this.f92552Q));
            List<ContactPersonInfo> arrayList = new ArrayList<>();
            int i11 = this.f92550O;
            if ((i11 == 1 || i11 == 2 || this.f92557V == 2) && listM98512l != null) {
                arrayList.addAll(listM98512l);
            } else {
                arrayList = C24190i.m98503i(this.f92574w).m98509h(listM98512l);
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(this.f92568q);
            ArrayList arrayList4 = new ArrayList();
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList4.addAll(arrayList);
                arrayList2.addAll(arrayList);
            }
            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) arrayList3.get(i12);
                int i13 = 0;
                while (true) {
                    if (i13 >= arrayList4.size()) {
                        arrayList2.add(contactPersonInfo);
                        break;
                    } else if (TextUtils.equals(((ContactPersonInfo) arrayList4.get(i13)).getPuid(), contactPersonInfo.getPuid())) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            this.f92568q.clear();
            C24197p.m98584k(getContext()).m98594u(arrayList2, this.f27011g);
            this.f92568q.addAll(arrayList2);
        }
    }

    /* renamed from: fa */
    private void m99869fa() {
        this.f92559h.clear();
        this.f92568q.clear();
        C24465c0 c24465c0 = this.f92564m;
        if (c24465c0 != null) {
            c24465c0.notifyDataSetChanged();
        }
        this.f92560i.removeFooterView(this.f92573v);
        this.f92560i.m107074y();
        if (this.f27009e && TextUtils.isEmpty(this.f92567p)) {
            return;
        }
        InterfaceC40497b interfaceC40497b = this.f92543H;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f92543H.cancel();
        }
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new C24426c());
        this.f92543H = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31205b(new C24427d());
    }

    /* renamed from: ga */
    private void m99870ga() {
        ArrayList<ContactsDepartmentInfo> arrayList;
        if (this.f92576y == null || (arrayList = this.f92577z) == null || !this.f92575x) {
            return;
        }
        if (arrayList == null || arrayList.size() <= 0) {
            mo31676j9(null, this.f92576y.size());
        } else {
            mo31676j9(null, (this.f92576y.size() + this.f92577z.size()) - this.f92541F.size());
        }
    }

    /* renamed from: K9 */
    public final void m99886K9(ContactsDepartmentInfo personInfo, FriendItemView itemView) {
        if (this.f92575x) {
            ArrayList<ContactsDepartmentInfo> arrayList = this.f92541F;
            int i11 = 0;
            if (arrayList != null && arrayList.size() > 0) {
                for (int i12 = 0; i12 < this.f92541F.size(); i12++) {
                    if (TextUtils.equals(personInfo.getId(), this.f92541F.get(i12).getId())) {
                        return;
                    }
                }
            }
            if (itemView.f93229e.isChecked()) {
                itemView.f93229e.setChecked(false);
                itemView.f93229e.setButtonDrawable(C25727R.drawable.state_unchecked);
                while (true) {
                    if (i11 >= this.f92577z.size()) {
                        break;
                    }
                    if (personInfo.getId().equals(this.f92577z.get(i11).getId())) {
                        this.f92577z.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                itemView.f93229e.setChecked(true);
                this.f92577z.add(personInfo);
                itemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
            }
            m99870ga();
        }
    }

    /* renamed from: N9 */
    public final void m99887N9() {
        List<Parcelable> list = this.f92568q;
        if (list != null) {
            list.clear();
        }
        C24465c0 c24465c0 = this.f92564m;
        if (c24465c0 != null) {
            c24465c0.notifyDataSetChanged();
        }
        this.f92560i.removeFooterView(this.f92573v);
        InterfaceC40497b interfaceC40497b = this.f92543H;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f92543H.cancel();
        }
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new C24433j());
        this.f92543H = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31205b(new C24434k());
    }

    /* renamed from: P9 */
    public final void m99888P9(String keyword, List<ContactPersonInfo> personInfoList) {
        String str;
        LiveData<TMsgList2<TList<ContactPersonInfo>>> liveDataM99865aa;
        if (this.f27009e && TextUtils.isEmpty(this.f92567p)) {
            return;
        }
        if (this.f92564m.getCount() == 0) {
            this.f92561j.setVisibility(0);
        }
        int size = (this.f92568q.size() / 20) + 1;
        int i11 = this.f92550O;
        if (i11 == 1 || i11 == 2 || this.f92557V == 2) {
            str = keyword;
            liveDataM99865aa = m99865aa(size);
        } else {
            str = keyword;
            liveDataM99865aa = this.f92547L.m100203o(this.f92544I, "", str, size, 20, "" + this.f92545J);
        }
        liveDataM99865aa.observe(getViewLifecycleOwner(), new C24424a(personInfoList, str, size));
    }

    /* renamed from: W9 */
    public final List<Parcelable> m99891W9() {
        List<ContactPersonInfo> listMo63248i;
        int i11;
        List<Parcelable> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        new ArrayList();
        int i12 = this.f92550O;
        List<ContactPersonInfo> listM98512l = (i12 == 1 || i12 == 2 || this.f92557V == 2) ? C24190i.m98503i(this.f92574w).m98512l(this.f92569r.m139885b0(this.f92567p, this.f92552Q)) : C24190i.m98503i(this.f92574w).m98509h(this.f92569r.m139892h0(this.f92567p));
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("loadSearchContact = ");
        sb2.append(this.f92567p);
        sb2.append(" ;size");
        sb2.append(listM98512l == null ? 0 : listM98512l.size());
        abstractC6346oM23008u.mo22909i(f92528X, sb2.toString());
        ArrayList arrayList = new ArrayList();
        if (listM98512l != null && !listM98512l.isEmpty()) {
            arrayList.addAll(listM98512l);
        }
        C24197p.m98584k(this.f92574w).m98594u(arrayList, this.f92567p);
        if (this.f92575x) {
            listMo63248i = C40307a.m163710d().mo63248i(this.f92574w, this.f92567p);
            AbstractC6346o abstractC6346oM23008u2 = C6335d.m22919d().m23008u();
            StringBuilder sb3 = new StringBuilder();
            sb3.append("loadSearchContact = ");
            sb3.append(this.f92567p);
            sb3.append(" ;chatInfoList size");
            sb3.append(listMo63248i == null ? 0 : listMo63248i.size());
            abstractC6346oM23008u2.mo22909i(f92528X, sb3.toString());
        } else {
            if (this.f92570s != C10883e.f36861j || !TextUtils.equals("0", AccountManager.m97946E().m97969F().getFid())) {
                List<ContactPersonInfo> listM98793N = C24207u.m98746M(getContext()).m98793N(1);
                if (listM98793N != null && !listM98793N.isEmpty()) {
                    m99893ba(listM98793N);
                }
                for (ContactPersonInfo contactPersonInfo : listM98793N) {
                    if (m99890U9(contactPersonInfo, this.f92567p) && !arrayList.contains(contactPersonInfo)) {
                        contactPersonInfo.setType(14);
                        arrayList.add(contactPersonInfo);
                    }
                }
            }
            listMo63248i = null;
        }
        listSynchronizedList.clear();
        if (listMo63248i == null || listMo63248i.isEmpty()) {
            listSynchronizedList.addAll(arrayList);
        } else {
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                ContactPersonInfo contactPersonInfo2 = (ContactPersonInfo) arrayList.get(i13);
                while (true) {
                    if (i11 >= listMo63248i.size()) {
                        listSynchronizedList2.add((ContactPersonInfo) arrayList.get(i13));
                        break;
                    }
                    i11 = ((listMo63248i.get(i11) instanceof ContactPersonInfo) && TextUtils.equals(listMo63248i.get(i11).getPuid(), contactPersonInfo2.getPuid())) ? 0 : i11 + 1;
                }
            }
            listSynchronizedList.addAll(listSynchronizedList2);
        }
        if (this.f92539D == 1) {
            listSynchronizedList.addAll(this.f92540E.m139825u(this.f92567p));
        }
        if (listMo63248i != null && this.f92575x) {
            listSynchronizedList.addAll(0, listMo63248i);
        }
        AbstractC6346o abstractC6346oM23008u3 = C6335d.m22919d().m23008u();
        StringBuilder sb4 = new StringBuilder();
        sb4.append("loadSearchContact = ");
        sb4.append(this.f92567p);
        sb4.append(" ;listResult size");
        sb4.append(listSynchronizedList != null ? listSynchronizedList.size() : 0);
        abstractC6346oM23008u3.mo22909i(f92528X, sb4.toString());
        return listSynchronizedList;
    }

    /* renamed from: X9 */
    public final List<Parcelable> m99892X9() {
        List<Parcelable> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        List<ContactPersonInfo> arrayList = new ArrayList<>();
        List<ContactPersonInfo> listM139887d0 = this.f92569r.m139887d0(this.f92567p, false);
        if (listM139887d0 != null && !listM139887d0.isEmpty()) {
            for (ContactPersonInfo contactPersonInfo : listM139887d0) {
                if (!arrayList.contains(contactPersonInfo)) {
                    contactPersonInfo.setType(8);
                    arrayList.add(contactPersonInfo);
                }
            }
        }
        List<ContactPersonInfo> listM98509h = C24190i.m98503i(this.f92574w).m98509h(arrayList);
        if (listM98509h != null && !listM98509h.isEmpty()) {
            arrayList.addAll(listM98509h);
        }
        listSynchronizedList.clear();
        C24197p.m98584k(this.f92574w).m98594u(arrayList, this.f92567p);
        listSynchronizedList.addAll(arrayList);
        listSynchronizedList.addAll(this.f92540E.m139824t(this.f92567p));
        return listSynchronizedList;
    }

    /* renamed from: ba */
    public final void m99893ba(List<ContactPersonInfo> list_all) {
        Collections.sort(list_all, new C24432i());
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24465c0.f
    /* renamed from: c */
    public void mo99894c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100021n5(this.f92574w, 3, personInfo.getUid(), personInfo.getPuid(), !add);
    }

    /* renamed from: l9 */
    public final void m99895l9(ContactPersonInfo personInfo, FriendItemView itemView) {
        if (this.f92550O != 0) {
            m99856L9(personInfo, itemView);
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null || !"addGroupMember".equals(arguments.getString("from"))) {
            m99856L9(personInfo, itemView);
        } else {
            C33140i.m134546m(getContext()).m134550k(personInfo.getPuid(), new C24430g(personInfo, itemView));
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        ArrayList<ContactPersonInfo> arrayList;
        if (this.f92539D != 1) {
            ArrayList<ContactPersonInfo> arrayList2 = this.f92576y;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                C6518a.m23606k(getActivity(), "至少选中一个要添加的人").m23623s();
                return;
            }
            if (this.f92538C == 1 && (arrayList = f92531Y0) != null && arrayList.size() > 0) {
                Iterator<ContactPersonInfo> it = f92531Y0.iterator();
                while (it.hasNext()) {
                    this.f92576y.add(it.next());
                }
            }
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("selectedItems", this.f92576y);
            getActivity().setResult(-1, intent);
            getActivity().finish();
            return;
        }
        if (this.f92538C == 1) {
            ArrayList<ContactPersonInfo> arrayList3 = f92531Y0;
            if (arrayList3 != null && arrayList3.size() > 0) {
                Iterator<ContactPersonInfo> it2 = f92531Y0.iterator();
                while (it2.hasNext()) {
                    this.f92576y.add(it2.next());
                }
            }
            ArrayList<ContactsDepartmentInfo> arrayList4 = this.f92541F;
            if (arrayList4 != null && arrayList4.size() > 0) {
                Iterator<ContactsDepartmentInfo> it3 = this.f92541F.iterator();
                while (it3.hasNext()) {
                    this.f92577z.add(it3.next());
                }
            }
        }
        Intent intent2 = new Intent();
        intent2.putParcelableArrayListExtra("selectedItems", this.f92576y);
        intent2.putParcelableArrayListExtra("selectedDeptItems", this.f92577z);
        getActivity().setResult(-1, intent2);
        getActivity().finish();
    }

    @Subscribe
    public void updateFollowState(C37257b followState) {
        C24465c0 c24465c0 = this.f92564m;
        if (c24465c0 != null) {
            c24465c0.notifyDataSetChanged();
        }
    }

    /* renamed from: M9 */
    private boolean m99857M9(String value, String kw2) {
        if (TextUtils.isEmpty(value) || !value.replaceAll(" ", "").contains(kw2)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m99862V9() {
        C24426c c24426c = null;
        if (m99861T9()) {
            m99888P9(this.f92567p, null);
            return;
        }
        if (!C40308b.m163733a().m163734b(this.f92567p)) {
            this.f92566o.setVisibility(0);
            this.f92566o.setText(C25727R.string.common_no_search_result);
            this.f92561j.setVisibility(8);
            this.f92560i.m107074y();
            this.f92560i.m107125i();
            return;
        }
        if (!this.f92556U) {
            C6335d.m22919d().m23008u().mo22909i(f92528X, " loadPersonList... " + this.f92556U);
            if (this.f92559h.isEmpty()) {
                this.f92564m.m100048m(this.f92568q);
            }
            this.f92564m.notifyDataSetChanged();
            if (this.f92568q.isEmpty()) {
                this.f92566o.setVisibility(0);
                this.f92566o.setText(C25727R.string.common_no_search_result);
            } else {
                this.f92566o.setVisibility(8);
            }
            this.f92561j.setVisibility(8);
            this.f92560i.m107074y();
            this.f92560i.m107125i();
            return;
        }
        this.f92563l.destroyLoader(69);
        if (this.f92564m.getCount() == 0) {
            this.f92561j.setVisibility(0);
        }
        this.f92562k.setVisibility(8);
        this.f92562k.setOnClickListener(null);
        String strM86727Ib = C21883s.m86727Ib(this.f92567p, (this.f92559h.size() / 20) + 1, 20);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86727Ib);
        this.f92563l.initLoader(69, bundle, new C24435l(this, c24426c));
    }

    /* renamed from: Z9 */
    private void m99864Z9(final ContactPersonInfo personInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        C40307a.m163716j().mo63303o(getActivity(), this, personInfo, arguments, 23);
    }

    /* renamed from: ha */
    private boolean m99871ha(List<ContactPersonInfo> list0, ContactPersonInfo personInfo) {
        int iIndexOf = list0.indexOf(personInfo);
        if (iIndexOf > -1) {
            ContactPersonInfo contactPersonInfo = list0.get(iIndexOf);
            if (!TextUtils.isEmpty(contactPersonInfo.getPuid())) {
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
        if (!TextUtils.isEmpty(keyword)) {
            this.f92561j.setVisibility(0);
            this.f92566o.setVisibility(8);
            this.f92562k.setVisibility(8);
            this.f92567p = keyword;
            this.f92564m.m100047l(keyword);
            int i11 = this.f92550O;
            if (i11 != 1 && i11 != 2 && this.f92557V != 2) {
                if (m99861T9()) {
                    m99887N9();
                    return;
                } else {
                    m99869fa();
                    return;
                }
            }
            m99859Q9();
        }
    }

    /* renamed from: R9 */
    public void m99889R9(Context context) {
        this.f92573v = LayoutInflater.from(context).inflate(C25727R.layout.item_footer_conversation_search, (ViewGroup) null);
    }

    /* renamed from: U9 */
    public boolean m99890U9(ContactPersonInfo personInfo, String kw2) {
        if (m99857M9(personInfo.getName(), kw2) || m99857M9(personInfo.getFullpinyin(), kw2) || m99857M9(personInfo.getSimplepinyin(), kw2)) {
            return true;
        }
        if (kw2.length() > 3) {
            if (m99857M9(personInfo.getPhone(), kw2) || m99857M9(personInfo.getEmail(), kw2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f92560i.setAdapter((BaseAdapter) this.f92564m);
        this.f92560i.setOnItemClickListener(this);
        if (!this.f92572u) {
            m99862V9();
        } else {
            m99889R9(this.f92574w);
            this.f92560i.m107074y();
            this.f92560i.addFooterView(this.f92573v);
            if (!m99861T9()) {
                this.f92560i.setLoadNextPageListener(null);
            }
            this.f92573v.setOnClickListener(this);
        }
        m99870ga();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        ArrayList<ContactPersonInfo> arrayList;
        super.onAttach(activity);
        this.f92574w = activity;
        this.f92547L = (ContactAllViewModel) new ViewModelProvider(this).get(ContactAllViewModel.class);
        this.f92563l = getLoaderManager();
        this.f92569r = C35189c.m139842N(activity);
        this.f92551P = C24184c.m98451m(activity);
        this.f92540E = C35187a.m139803v(activity);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f92575x = arguments.getBoolean("choiceModel", false);
            this.f92572u = arguments.getBoolean("showContacts", false);
            ArrayList<ContactPersonInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
            ArrayList<ContactsDepartmentInfo> parcelableArrayList2 = arguments.getParcelableArrayList("selectedDeptItems");
            this.f92537B = arguments.getInt("AddGroupNewMember2Activity", 0);
            this.f92542G = arguments.getString("contrastFrom", "");
            this.f92544I = arguments.getString("unitFid", "");
            this.f92545J = arguments.getString(Constants.KEY_SERVICE_ID, "");
            this.f92548M = arguments.getInt("fromNoticeReceiver", 0);
            this.f92556U = arguments.getBoolean("searchUserWithCnt", true);
            if (parcelableArrayList != null) {
                this.f92576y = parcelableArrayList;
            }
            if (parcelableArrayList2 != null) {
                this.f92577z = parcelableArrayList2;
                this.f92541F.addAll(parcelableArrayList2);
            }
            this.f92570s = arguments.getInt(C10883e.f36845b);
            this.f92571t = arguments.getInt(C10883e.f36847c);
            this.f92538C = arguments.getInt("fromNotice", 0);
            this.f92539D = arguments.getInt("functionalDept", 0);
            this.f92546K = arguments.getInt("from_customized", 0);
            this.f92549N = arguments.getInt("showJoinTeam", 0);
            this.f92550O = arguments.getInt("fromPick", 0);
            this.f92536A = arguments.getParcelableArrayList("groupPuidList");
            this.f92557V = arguments.getInt("chatSign", 0);
        }
        this.f92559h = new ArrayList<>();
        C24465c0 c24465c0 = new C24465c0(getActivity(), this.f92568q);
        this.f92564m = c24465c0;
        c24465c0.m100047l(this.f92567p);
        this.f92564m.m100043h(m99861T9());
        this.f92564m.m100053r(true);
        this.f92564m.m100054s(this.f92549N);
        if (this.f92575x) {
            if (this.f92542G.equals("contrast")) {
                this.f92564m.m100042g(false);
            } else {
                this.f92564m.m100042g(this.f92575x);
            }
            this.f92564m.m100052q(this.f92576y);
            this.f92564m.m100051p(this.f92577z);
            ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
            if (arrayListM156580b != null) {
                f92531Y0 = arrayListM156580b;
            }
            if (f92531Y0.size() == 0 && (arrayList = this.f92536A) != null && arrayList.size() > 0) {
                this.f92564m.m100050o(this.f92536A);
            } else {
                this.f92564m.m100050o(f92531Y0);
            }
            this.f92564m.m100049n(this.f92541F);
        }
        this.f92564m.m100046k(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        View view = this.f92573v;
        if (v11 == view) {
            this.f92560i.removeFooterView(view);
            this.f92560i.setLoadNextPageListener(new C24431h());
            this.f92560i.setHasMoreData(true);
            m99862V9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        super.onCreateView(inflater, container, savedInstanceState);
        View viewInflate = inflater.inflate(C24133R.layout.fragment_search_person, (ViewGroup) null);
        m99860S9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Parcelable parcelable = (Parcelable) parent.getItemAtPosition(position);
        if (parcelable instanceof ContactPersonInfo) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parcelable;
            if (this.f92570s == C10883e.f36861j) {
                m99864Z9(contactPersonInfo);
            } else if (this.f92575x) {
                m99895l9(contactPersonInfo, (FriendItemView) view);
            } else if (this.f92537B == f92530Y) {
                Intent intent = new Intent();
                this.f92576y.add(contactPersonInfo);
                intent.putParcelableArrayListExtra("selectedItems", this.f92576y);
                getActivity().setResult(-1, intent);
                getActivity().finish();
            } else {
                C40307a.m163727u().mo63344b(getActivity(), this, contactPersonInfo.getUid(), contactPersonInfo.getPuid(), f92529X0);
                m31678w8();
            }
            m31678w8();
        } else if (parcelable instanceof ContactsDepartmentInfo) {
            ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) parcelable;
            if (this.f92575x) {
                m99886K9(contactsDepartmentInfo, (FriendItemView) view);
            } else if (this.f92537B == f92530Y) {
                Intent intent2 = new Intent();
                this.f92577z.add(contactsDepartmentInfo);
                intent2.putParcelableArrayListExtra("selectedDeptItems", this.f92577z);
                getActivity().setResult(-1, intent2);
                getActivity().finish();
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ca */
    public void m99866ca(List<Parcelable> list) {
    }
}
