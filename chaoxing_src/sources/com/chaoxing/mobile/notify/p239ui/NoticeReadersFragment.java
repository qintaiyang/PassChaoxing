package com.chaoxing.mobile.notify.p239ui;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.DataInfo;
import com.chaoxing.mobile.notify.bean.ExternalReadListInfo;
import com.chaoxing.mobile.notify.bean.ReaderList;
import com.chaoxing.mobile.notify.bean.TDataReaderList;
import com.chaoxing.mobile.notify.bean.TListNewData;
import com.chaoxing.mobile.notify.viewmodel.ExternalReadViewModel;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.notify.widget.NoticeOutsidersReadHeader;
import com.chaoxing.mobile.resource.flower.C21119b;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.contacts.C24509w;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.C24467d0;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SearchListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import hk.C33668q;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import p723ks.C37257b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeReadersFragment extends BaseFragment implements AdapterView.OnItemClickListener, C24467d0.f, InterfaceC0165e {

    /* renamed from: C */
    public static final int f70823C = 65091;

    /* renamed from: D */
    public static final int f70824D = 1;

    /* renamed from: E */
    public static final int f70825E = 20;

    /* renamed from: A */
    public int f70826A;

    /* renamed from: e */
    public LoaderManager f70828e;

    /* renamed from: f */
    public List<ContactPersonInfo> f70829f;

    /* renamed from: g */
    public Activity f70830g;

    /* renamed from: h */
    public TextView f70831h;

    /* renamed from: i */
    public View f70832i;

    /* renamed from: j */
    public NoticeInfo f70833j;

    /* renamed from: k */
    public boolean f70834k;

    /* renamed from: l */
    public C19620k0 f70835l;

    /* renamed from: m */
    public int f70836m;

    /* renamed from: n */
    public int f70837n;

    /* renamed from: o */
    public SearchListView f70838o;

    /* renamed from: p */
    public View f70839p;

    /* renamed from: q */
    public String f70840q;

    /* renamed from: r */
    public C24183b f70841r;

    /* renamed from: s */
    public InterfaceC0162b f70842s;

    /* renamed from: t */
    public NoticeOutsidersReadHeader f70843t;

    /* renamed from: u */
    public ExternalReadViewModel f70844u;

    /* renamed from: v */
    public LiveData<TListNewData<ExternalReadListInfo>> f70845v;

    /* renamed from: y */
    public NoticeViewModel f70848y;

    /* renamed from: z */
    public String f70849z;

    /* renamed from: w */
    public boolean f70846w = false;

    /* renamed from: x */
    public Handler f70847x = new Handler();

    /* renamed from: B */
    public int f70827B = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersFragment$a */
    public class ViewOnClickListenerC19367a implements View.OnClickListener {
        public ViewOnClickListenerC19367a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(NoticeReadersFragment.this.getActivity(), (Class<?>) NoticeReadersSearchActivity.class);
            C12265d.m47318b().m47322e("notice", NoticeReadersFragment.this.f70833j);
            Bundle arguments = NoticeReadersFragment.this.getArguments();
            if (arguments != null) {
                intent.putExtras(arguments);
            }
            NoticeReadersFragment.this.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersFragment$b */
    public class ViewOnClickListenerC19368b implements View.OnClickListener {
        public ViewOnClickListenerC19368b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoticeReadersFragment.this.f70833j == null) {
                C6335d.m22919d().m23008u().mo22911w("NoticeReadersFragment", "notice == null return");
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("sid", NoticeReadersFragment.this.f70833j.getIdCode());
            bundle.putInt(C33668q.f128738h, NoticeReadersFragment.this.f70833j.getId());
            bundle.putString("noticeUUID", NoticeReadersFragment.this.f70833j.getUuid());
            C8107h.m31046a(NoticeReadersFragment.this.f70830g, NoticeOtherReadersFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersFragment$c */
    public class C19369c implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C19369c() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            NoticeReadersFragment.this.m76258M9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersFragment$d */
    public class C19370d implements PullToRefreshListView.InterfaceC26152c {
        public C19370d() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            NoticeReadersFragment.this.m76258M9(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersFragment$e */
    public class C19371e implements Observer<C32518b<TDataReaderList>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f70854a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersFragment$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoticeReadersFragment.this.f70838o.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersFragment$e$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoticeReadersFragment.this.f70838o.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19371e(final boolean val$isRefresh) {
            this.f70854a = val$isRefresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataReaderList> response) {
            if (response.m132376g()) {
                if (!C26119y.m106919e0(NoticeReadersFragment.this.getActivity())) {
                    NoticeReadersFragment.this.f70832i.setVisibility(8);
                    TDataReaderList tDataReaderList = response.f125855c;
                    if (tDataReaderList == null) {
                        if (NoticeReadersFragment.this.f70829f != null) {
                            NoticeReadersFragment.this.f70829f.isEmpty();
                        }
                        C6518a.m23606k(NoticeReadersFragment.this.getActivity(), "数据加载失败了").m23623s();
                        return;
                    }
                    if (tDataReaderList.getResult() == 1) {
                        ReaderList data = tDataReaderList.getData();
                        if (data != null) {
                            if (data.getCount_read() > 0) {
                                NoticeReadersFragment.this.f70836m = data.getCount_read();
                            }
                            if (data.getCount_noread() > 0) {
                                NoticeReadersFragment.this.f70837n = data.getCount_noread();
                            }
                            if (data.getOtherReadersCount() > 0) {
                                NoticeReadersFragment.this.f70826A = data.getOtherReadersCount();
                            }
                            if (NoticeReadersFragment.this.f70833j != null) {
                                NoticeReadersFragment noticeReadersFragment = NoticeReadersFragment.this;
                                noticeReadersFragment.m76278J9(3, noticeReadersFragment.f70833j.getIdCode(), "1", NoticeReadersFragment.this.f70826A);
                            }
                            if (NoticeReadersFragment.this.getActivity() instanceof NoticeReadersActivity) {
                                NoticeReadersActivity noticeReadersActivity = (NoticeReadersActivity) NoticeReadersFragment.this.getActivity();
                                noticeReadersActivity.m76247f5(NoticeReadersFragment.this.f70836m);
                                noticeReadersActivity.m76248g5(NoticeReadersFragment.this.f70837n);
                            }
                            if (NoticeReadersFragment.this.f70829f == null || this.f70854a) {
                                NoticeReadersFragment.this.f70829f = new ArrayList();
                                if (NoticeReadersFragment.this.f70835l == null) {
                                    NoticeReadersFragment.this.f70835l = new C19620k0(NoticeReadersFragment.this.getActivity(), NoticeReadersFragment.this.f70829f);
                                    NoticeReadersFragment.this.f70838o.setAdapter((BaseAdapter) NoticeReadersFragment.this.f70835l);
                                    NoticeReadersFragment.this.f70835l.m100062g(NoticeReadersFragment.this.f70841r);
                                    NoticeReadersFragment.this.f70835l.m100064i(NoticeReadersFragment.this);
                                } else {
                                    NoticeReadersFragment.this.f70838o.setSelection(0);
                                    NoticeReadersFragment.this.f70835l.m100066k(NoticeReadersFragment.this.f70829f);
                                    NoticeReadersFragment.this.f70835l.notifyDataSetChanged();
                                }
                            }
                            List<ContactPersonInfo> list = data.getList();
                            if (list != null) {
                                for (int size = list.size() - 1; size >= 0; size--) {
                                    ContactPersonInfo contactPersonInfo = list.get(size);
                                    if (contactPersonInfo == null || TextUtils.isEmpty(contactPersonInfo.getUid())) {
                                        list.remove(size);
                                    }
                                }
                                NoticeReadersFragment.this.f70829f.addAll(list);
                                NoticeReadersFragment.this.m76260P9();
                                NoticeReadersFragment.this.m76280L9();
                                NoticeReadersFragment.this.f70835l.notifyDataSetChanged();
                            }
                            if (NoticeReadersFragment.this.f70829f.size() > 0) {
                                NoticeReadersFragment.this.f70831h.setVisibility(8);
                            } else {
                                NoticeReadersFragment.this.f70831h.setVisibility(0);
                            }
                            if (data.getLastPage() == 1) {
                                NoticeReadersFragment.this.f70838o.setHasMoreData(false);
                            } else {
                                NoticeReadersFragment.this.f70838o.setHasMoreData(true);
                            }
                            NoticeReadersFragment.this.f70835l.notifyDataSetChanged();
                            if (NoticeReadersFragment.this.f70829f.isEmpty()) {
                                NoticeReadersFragment.this.f70838o.m107125i();
                                NoticeReadersFragment.this.f70838o.m107074y();
                                NoticeReadersFragment.this.f70839p.setVisibility(8);
                                NoticeReadersFragment.this.f70831h.setText(NoticeReadersFragment.this.getString(C8207R.string.has_no_data));
                            } else {
                                NoticeReadersFragment.this.f70847x.postDelayed(new a(), 100L);
                            }
                            if (NoticeReadersFragment.this.f70838o.m107122f()) {
                                NoticeReadersFragment.this.f70838o.m107125i();
                            }
                            NoticeReadersFragment.this.f70849z = data.getLastValue();
                            NoticeReadersFragment.this.f70827B++;
                            return;
                        }
                        return;
                    }
                    if (NoticeReadersFragment.this.f70829f != null && !NoticeReadersFragment.this.f70829f.isEmpty()) {
                        if (!TextUtils.isEmpty(tDataReaderList.getErrorMsg())) {
                            C6518a.m23606k(NoticeReadersFragment.this.getActivity(), tDataReaderList.getErrorMsg()).m23623s();
                        } else {
                            C6518a.m23606k(NoticeReadersFragment.this.getActivity(), "数据加载失败了").m23623s();
                        }
                        if (tDataReaderList.getResult() == 0 && tDataReaderList.getErrorCode() == -1) {
                            NoticeReadersFragment.this.f70838o.setHasMoreData(false);
                            NoticeReadersFragment.this.f70847x.postDelayed(new b(), 100L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                NoticeReadersFragment.this.f70832i.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeReadersFragment$f */
    public class C19372f implements Observer<TListNewData<ExternalReadListInfo>> {

        /* renamed from: a */
        public final /* synthetic */ int f70856a;

        public C19372f(final int val$pTotalCount) {
            this.f70856a = val$pTotalCount;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TListNewData<ExternalReadListInfo> pExternalReadListInfoTData) {
            DataInfo data;
            if (pExternalReadListInfoTData.getResult() == 1 && (data = pExternalReadListInfoTData.getData()) != null) {
                int allCount = this.f70856a + data.getAllCount();
                if (allCount > 0 && NoticeReadersFragment.this.f70834k) {
                    NoticeReadersFragment.this.f70843t.m77552c();
                    NoticeReadersFragment.this.f70843t.setReaderCount(allCount + "");
                    return;
                }
                NoticeReadersFragment.this.f70843t.m77550a();
            }
        }
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m76260P9() {
        if (this.f70829f == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f70829f.size(); i11++) {
            ContactPersonInfo contactPersonInfo = this.f70829f.get(i11);
            String pic = contactPersonInfo.getPic();
            if (pic != null && pic.contains("psize=100_100c")) {
                contactPersonInfo.setPic(pic.replace("psize=100_100c", "psize=" + ((int) C6514d.m23592a(C6759c.m24570a(), 60.0f)) + "_" + ((int) C6514d.m23592a(C6759c.m24570a(), 60.0f)) + "c"));
            }
        }
    }

    /* renamed from: J9 */
    public final void m76278J9(int type, String pSid, String needCount, int pTotalCount) {
        LiveData<TListNewData<ExternalReadListInfo>> liveDataM77444b = this.f70844u.m77444b(this.f70830g, type + "", pSid, needCount);
        this.f70845v = liveDataM77444b;
        liveDataM77444b.observe(this, new C19372f(pTotalCount));
    }

    /* renamed from: K9 */
    public String m76279K9(List<ContactPersonInfo> mListData) {
        StringBuilder sb2 = new StringBuilder();
        for (ContactPersonInfo contactPersonInfo : new ArrayList(mListData)) {
            if (contactPersonInfo.getUserFlowerData() == null) {
                UserFlower userFlowerM153793e = C21119b.m83425g().m153793e(new C24509w(contactPersonInfo.getUid(), contactPersonInfo.getPuid()));
                if (userFlowerM153793e != null) {
                    contactPersonInfo.setUserFlowerData(userFlowerM153793e.getCount());
                } else {
                    sb2.append(contactPersonInfo.getPuid());
                    sb2.append(",");
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        List<ContactPersonInfo> list = this.f70829f;
        if (list != null) {
            list.clear();
            C19620k0 c19620k0 = this.f70835l;
            if (c19620k0 != null) {
                c19620k0.notifyDataSetChanged();
            }
        }
        this.f70840q = keyword;
        this.f70838o.setSelection(0);
        m76258M9(true);
    }

    /* renamed from: O9 */
    public void m76281O9(List<ContactPersonInfo> mListData, List<UserFlower> listFlowerData) {
        ArrayList<ContactPersonInfo> arrayList = new ArrayList(mListData);
        for (UserFlower userFlower : listFlowerData) {
            for (ContactPersonInfo contactPersonInfo : arrayList) {
                if (C26117w.m106852d(contactPersonInfo.getUid(), userFlower.getUid()) || C26117w.m106852d(contactPersonInfo.getPuid(), userFlower.getPuid())) {
                    if (C26117w.m106865q(contactPersonInfo.getPuid())) {
                        contactPersonInfo.setPuid(userFlower.getPuid());
                    }
                    if (C26117w.m106865q(contactPersonInfo.getUid())) {
                        contactPersonInfo.setUid(userFlower.getUid());
                    }
                    contactPersonInfo.setUserFlowerData(userFlower.getCount());
                }
            }
        }
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f70842s = listener;
    }

    @Subscribe
    public void onFollowStatusUpdate(C37257b event) {
        C19620k0 c19620k0 = this.f70835l;
        if (c19620k0 != null) {
            c19620k0.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m76258M9(final boolean isRefresh) {
        String str;
        String str2;
        if (C26119y.m106919e0(getContext()) || this.f70833j == null) {
            return;
        }
        this.f70831h.setVisibility(8);
        if (isRefresh) {
            this.f70827B = 1;
        }
        NoticeViewModel noticeViewModel = this.f70848y;
        String str3 = this.f70833j.getId() + "";
        String uuid = this.f70833j.getUuid();
        String idCode = this.f70833j.getIdCode();
        if (this.f70834k) {
            str = "1";
        } else {
            str = "0";
        }
        String str4 = this.f70840q;
        if (isRefresh) {
            str2 = null;
        } else {
            str2 = this.f70849z;
        }
        noticeViewModel.m77490y(str3, uuid, idCode, str, str4, str2, "20", this.f70827B + "").observe(getViewLifecycleOwner(), new C19371e(isRefresh));
    }

    /* renamed from: N9 */
    private void m76259N9(ContactPersonInfo personInfo) {
        startActivity(C24702w.m101055b(getContext(), personInfo.getPuid(), personInfo.getUid()));
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0.f
    /* renamed from: c */
    public void mo37239c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100023s5(getActivity(), 65091, personInfo.getPuid(), !add);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f70828e = getLoaderManager();
        this.f70848y = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        this.f70841r = new C24183b(getActivity());
        Bundle arguments = getArguments();
        Object objM47321d = C12265d.m47318b().m47321d("notice");
        if (objM47321d != null) {
            this.f70833j = (NoticeInfo) objM47321d;
        }
        this.f70834k = arguments.getBoolean("read");
        this.f70840q = arguments.getString("kw");
        this.f70838o.mo107119c();
        if (this.f70842s == null) {
            this.f70838o.m107148O(this.f70839p);
        }
        this.f70839p.setOnClickListener(new ViewOnClickListenerC19367a());
        NoticeOutsidersReadHeader noticeOutsidersReadHeader = new NoticeOutsidersReadHeader(getActivity());
        this.f70843t = noticeOutsidersReadHeader;
        noticeOutsidersReadHeader.setOnClickListener(new ViewOnClickListenerC19368b());
        this.f70838o.addHeaderView(this.f70843t);
        this.f70843t.m77550a();
        this.f70838o.setLoadNextPageListener(new C19369c());
        this.f70838o.setOnItemClickListener(this);
        this.f70838o.setOnRefreshListener(new C19370d());
        this.f70832i.setVisibility(0);
        m76258M9(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        C19620k0 c19620k0;
        if (requestCode == 65091 && resultCode == -1 && (c19620k0 = this.f70835l) != null) {
            c19620k0.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f70830g = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f70846w = true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notify_readers, (ViewGroup) null);
        this.f70844u = (ExternalReadViewModel) new ViewModelProvider(this).get(ExternalReadViewModel.class);
        this.f70838o = (SearchListView) viewInflate.findViewById(C8207R.id.lvUser);
        this.f70831h = (TextView) viewInflate.findViewById(C8207R.id.tvNoDataTip);
        this.f70832i = viewInflate.findViewById(C8207R.id.viewLoading);
        this.f70839p = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C12265d.m47318b().m47320c("notice");
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
        if (contactPersonInfo != null) {
            m76259N9(contactPersonInfo);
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
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (this.f70846w && isVisibleToUser) {
            m76258M9(true);
            C19620k0 c19620k0 = this.f70835l;
            if (c19620k0 != null) {
                c19620k0.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: L9 */
    public void m76280L9() {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
