package com.chaoxing.mobile.notify.p239ui;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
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
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.chaoxing.mobile.notify.bean.ReaderList;
import com.chaoxing.mobile.notify.bean.TDataReaderList;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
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
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import p723ks.C37257b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeUnReadersFragment extends BaseFragment implements AdapterView.OnItemClickListener, C24467d0.f, InterfaceC0165e {

    /* renamed from: B */
    public static final int f71114B = 65091;

    /* renamed from: C */
    public static final int f71115C = 1;

    /* renamed from: D */
    public static final int f71116D = 20;

    /* renamed from: A */
    public NoticeSendAuthInfo f71117A;

    /* renamed from: e */
    public LoaderManager f71118e;

    /* renamed from: f */
    public List<ContactPersonInfo> f71119f;

    /* renamed from: g */
    public TextView f71120g;

    /* renamed from: h */
    public View f71121h;

    /* renamed from: i */
    public NoticeInfo f71122i;

    /* renamed from: j */
    public boolean f71123j;

    /* renamed from: k */
    public C19620k0 f71124k;

    /* renamed from: l */
    public int f71125l;

    /* renamed from: m */
    public int f71126m;

    /* renamed from: n */
    public SearchListView f71127n;

    /* renamed from: o */
    public View f71128o;

    /* renamed from: p */
    public String f71129p;

    /* renamed from: q */
    public C24183b f71130q;

    /* renamed from: r */
    public InterfaceC0162b f71131r;

    /* renamed from: s */
    public LinearLayout f71132s;

    /* renamed from: t */
    public Button f71133t;

    /* renamed from: w */
    public NoticeViewModel f71136w;

    /* renamed from: x */
    public String f71137x;

    /* renamed from: z */
    public boolean f71139z;

    /* renamed from: u */
    public boolean f71134u = false;

    /* renamed from: v */
    public Handler f71135v = new Handler();

    /* renamed from: y */
    public int f71138y = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnReadersFragment$a */
    public class ViewOnClickListenerC19431a implements View.OnClickListener {
        public ViewOnClickListenerC19431a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(NoticeUnReadersFragment.this.getActivity(), (Class<?>) NoticeReadersSearchActivity.class);
            C12265d.m47318b().m47322e("notice", NoticeUnReadersFragment.this.f71122i);
            Bundle arguments = NoticeUnReadersFragment.this.getArguments();
            if (arguments != null) {
                intent.putExtras(arguments);
            }
            NoticeUnReadersFragment.this.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnReadersFragment$b */
    public class C19432b implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C19432b() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            NoticeUnReadersFragment.this.m76547G9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnReadersFragment$c */
    public class C19433c implements PullToRefreshListView.InterfaceC26152c {
        public C19433c() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            NoticeUnReadersFragment.this.m76547G9(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnReadersFragment$d */
    public class ViewOnClickListenerC19434d implements View.OnClickListener {
        public ViewOnClickListenerC19434d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intent = new Intent(NoticeUnReadersFragment.this.getActivity(), (Class<?>) NoticeUnreadActivity.class);
            Bundle bundle = new Bundle();
            C12265d.m47318b().m47322e("notice", NoticeUnReadersFragment.this.f71122i);
            bundle.putBoolean("read", false);
            intent.putExtras(bundle);
            NoticeUnReadersFragment.this.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnReadersFragment$e */
    public class C19435e implements Observer<C32518b<TDataReaderList>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f71144a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnReadersFragment$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoticeUnReadersFragment.this.f71127n.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnReadersFragment$e$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoticeUnReadersFragment.this.f71127n.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19435e(final boolean val$isRefresh) {
            this.f71144a = val$isRefresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataReaderList> response) {
            if (response.m132376g()) {
                if (!C26119y.m106919e0(NoticeUnReadersFragment.this.getActivity())) {
                    NoticeUnReadersFragment.this.f71121h.setVisibility(8);
                    TDataReaderList tDataReaderList = response.f125855c;
                    if (tDataReaderList == null) {
                        if (NoticeUnReadersFragment.this.f71119f != null) {
                            NoticeUnReadersFragment.this.f71119f.isEmpty();
                        }
                        C6518a.m23606k(NoticeUnReadersFragment.this.getActivity(), "数据加载失败了").m23623s();
                        return;
                    }
                    if (tDataReaderList.getResult() == 1) {
                        ReaderList data = tDataReaderList.getData();
                        if (data != null) {
                            if (data.getCount_read() > 0) {
                                NoticeUnReadersFragment.this.f71125l = data.getCount_read();
                            }
                            if (data.getCount_noread() > 0) {
                                NoticeUnReadersFragment.this.f71126m = data.getCount_noread();
                            }
                            if (NoticeUnReadersFragment.this.getActivity() instanceof NoticeReadersActivity) {
                                NoticeReadersActivity noticeReadersActivity = (NoticeReadersActivity) NoticeUnReadersFragment.this.getActivity();
                                noticeReadersActivity.m76247f5(NoticeUnReadersFragment.this.f71125l);
                                noticeReadersActivity.m76248g5(NoticeUnReadersFragment.this.f71126m);
                            }
                            if (NoticeUnReadersFragment.this.f71119f == null || this.f71144a) {
                                NoticeUnReadersFragment.this.f71119f = new ArrayList();
                                if (NoticeUnReadersFragment.this.f71124k == null) {
                                    NoticeUnReadersFragment.this.f71124k = new C19620k0(NoticeUnReadersFragment.this.getActivity(), NoticeUnReadersFragment.this.f71119f);
                                    NoticeUnReadersFragment.this.f71127n.setAdapter((BaseAdapter) NoticeUnReadersFragment.this.f71124k);
                                    NoticeUnReadersFragment.this.f71124k.m100062g(NoticeUnReadersFragment.this.f71130q);
                                    NoticeUnReadersFragment.this.f71124k.m100064i(NoticeUnReadersFragment.this);
                                } else {
                                    NoticeUnReadersFragment.this.f71127n.setSelection(0);
                                    NoticeUnReadersFragment.this.f71124k.m100066k(NoticeUnReadersFragment.this.f71119f);
                                    NoticeUnReadersFragment.this.f71124k.notifyDataSetChanged();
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
                                NoticeUnReadersFragment.this.f71119f.addAll(list);
                                NoticeUnReadersFragment.this.m76549K9();
                                NoticeUnReadersFragment.this.m76568F9();
                                NoticeUnReadersFragment.this.f71124k.notifyDataSetChanged();
                            }
                            if (NoticeUnReadersFragment.this.f71119f.size() > 0) {
                                NoticeUnReadersFragment.this.f71120g.setVisibility(8);
                            } else {
                                NoticeUnReadersFragment.this.f71120g.setVisibility(0);
                            }
                            if (data.getLastPage() == 1) {
                                NoticeUnReadersFragment.this.f71127n.setHasMoreData(false);
                            } else {
                                NoticeUnReadersFragment.this.f71127n.setHasMoreData(true);
                            }
                            NoticeUnReadersFragment.this.f71124k.notifyDataSetChanged();
                            if (NoticeUnReadersFragment.this.f71119f.isEmpty()) {
                                NoticeUnReadersFragment.this.f71127n.m107125i();
                                NoticeUnReadersFragment.this.f71128o.setVisibility(8);
                                NoticeUnReadersFragment.this.f71120g.setText(NoticeUnReadersFragment.this.getString(C8207R.string.has_no_data));
                            } else {
                                NoticeUnReadersFragment.this.f71135v.postDelayed(new a(), 100L);
                            }
                            if (NoticeUnReadersFragment.this.f71127n.m107122f()) {
                                NoticeUnReadersFragment.this.f71127n.m107125i();
                            }
                            NoticeUnReadersFragment.this.f71137x = data.getLastValue();
                            NoticeUnReadersFragment.this.f71138y++;
                            NoticeUnReadersFragment.this.m76569H9();
                            return;
                        }
                        return;
                    }
                    if (NoticeUnReadersFragment.this.f71119f != null && !NoticeUnReadersFragment.this.f71119f.isEmpty()) {
                        if (!TextUtils.isEmpty(tDataReaderList.getErrorMsg())) {
                            C6518a.m23606k(NoticeUnReadersFragment.this.getActivity(), tDataReaderList.getErrorMsg()).m23623s();
                        } else {
                            C6518a.m23606k(NoticeUnReadersFragment.this.getActivity(), "数据加载失败了").m23623s();
                        }
                        if (tDataReaderList.getResult() == 0 && tDataReaderList.getErrorCode() == -1) {
                            NoticeUnReadersFragment.this.f71127n.setHasMoreData(false);
                            NoticeUnReadersFragment.this.f71135v.postDelayed(new b(), 100L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                NoticeUnReadersFragment.this.f71121h.setVisibility(8);
            }
        }
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m76549K9() {
        if (this.f71119f == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f71119f.size(); i11++) {
            ContactPersonInfo contactPersonInfo = this.f71119f.get(i11);
            String pic = contactPersonInfo.getPic();
            if (pic != null && pic.contains("psize=100_100c")) {
                contactPersonInfo.setPic(pic.replace("psize=100_100c", "psize=" + ((int) C6514d.m23592a(C6759c.m24570a(), 60.0f)) + "_" + ((int) C6514d.m23592a(C6759c.m24570a(), 60.0f)) + "c"));
            }
        }
    }

    /* renamed from: E9 */
    public String m76567E9(List<ContactPersonInfo> mListData) {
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

    /* renamed from: H9 */
    public final void m76569H9() {
        if (this.f71117A == null || this.f71122i.isGrayReadTag()) {
            this.f71132s.setVisibility(8);
            return;
        }
        if (this.f71117A.getShowEmailRemindSet() == 0 && this.f71117A.getShowSmsRemindSet() == 0 && this.f71117A.getShowVoiceRemindSet() == 0 && this.f71117A.getShowAppRemindSet() == 0 && this.f71117A.getShowWxRemindSet() == 0) {
            this.f71132s.setVisibility(8);
            return;
        }
        if (this.f71122i.getSourceType() <= 4002) {
            if (this.f71122i.getSend_sign() != 1 || this.f71122i.getStatus() == 1) {
                this.f71132s.setVisibility(8);
            } else if (this.f71122i.getCount_read() == this.f71122i.getCount_all()) {
                this.f71132s.setVisibility(8);
            } else {
                this.f71132s.setVisibility(0);
            }
        }
    }

    /* renamed from: J9 */
    public void m76570J9(List<ContactPersonInfo> mListData, List<UserFlower> listFlowerData) {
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
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        List<ContactPersonInfo> list = this.f71119f;
        if (list != null) {
            list.clear();
            this.f71124k.notifyDataSetChanged();
        }
        this.f71129p = keyword;
        this.f71127n.setSelection(0);
        m76547G9(true);
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f71131r = listener;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C24183b c24183b = this.f71130q;
        if (c24183b != null) {
            c24183b.m98438q();
        }
        C12265d.m47318b().m47320c("notice");
        super.onDestroy();
    }

    @Subscribe
    public void onFollowStatusUpdate(C37257b event) {
        C19620k0 c19620k0 = this.f71124k;
        if (c19620k0 != null) {
            c19620k0.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G9 */
    public void m76547G9(final boolean isRefresh) {
        String str;
        String str2;
        if (C26119y.m106919e0(getContext())) {
            return;
        }
        this.f71120g.setVisibility(8);
        if (isRefresh) {
            this.f71138y = 1;
        }
        NoticeViewModel noticeViewModel = this.f71136w;
        String str3 = this.f71122i.getId() + "";
        String uuid = this.f71122i.getUuid();
        String idCode = this.f71122i.getIdCode();
        if (this.f71123j) {
            str = "1";
        } else {
            str = "0";
        }
        String str4 = this.f71129p;
        if (isRefresh) {
            str2 = null;
        } else {
            str2 = this.f71137x;
        }
        noticeViewModel.m77490y(str3, uuid, idCode, str, str4, str2, "20", this.f71138y + "").observe(getViewLifecycleOwner(), new C19435e(isRefresh));
    }

    /* renamed from: I9 */
    private void m76548I9(ContactPersonInfo personInfo) {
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
        this.f71118e = getLoaderManager();
        this.f71136w = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        this.f71130q = new C24183b(getActivity());
        Bundle arguments = getArguments();
        Object objM47321d = C12265d.m47318b().m47321d("notice");
        if (objM47321d != null) {
            this.f71122i = (NoticeInfo) objM47321d;
        }
        Object objM47321d2 = C12265d.m47318b().m47321d("noticeSendAuthInfo");
        if (objM47321d2 != null) {
            this.f71117A = (NoticeSendAuthInfo) objM47321d2;
        }
        this.f71123j = arguments.getBoolean("read");
        this.f71139z = arguments.getBoolean("isShow");
        this.f71129p = arguments.getString("kw");
        this.f71127n.mo107119c();
        if (this.f71131r == null) {
            this.f71127n.m107148O(this.f71128o);
        }
        this.f71128o.setOnClickListener(new ViewOnClickListenerC19431a());
        this.f71127n.setLoadNextPageListener(new C19432b());
        this.f71127n.setOnItemClickListener(this);
        this.f71127n.setOnRefreshListener(new C19433c());
        this.f71121h.setVisibility(0);
        NoticeInfo noticeInfo = this.f71122i;
        if (noticeInfo != null && !noticeInfo.isGrayReadTag()) {
            this.f71133t.setBackground(getResources().getDrawable(C8207R.drawable.btn_unread_remind));
            this.f71133t.setOnClickListener(new ViewOnClickListenerC19434d());
        } else {
            this.f71133t.setBackground(getResources().getDrawable(C8207R.drawable.btn_unread_remind_no_click));
        }
        if (!this.f71139z) {
            m76547G9(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65091 && resultCode == -1) {
            this.f71124k.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f71134u = true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notify_unreaders, (ViewGroup) null);
        this.f71127n = (SearchListView) viewInflate.findViewById(C8207R.id.lvUser);
        this.f71120g = (TextView) viewInflate.findViewById(C8207R.id.tvNoDataTip);
        this.f71121h = viewInflate.findViewById(C8207R.id.viewLoading);
        this.f71132s = (LinearLayout) viewInflate.findViewById(C8207R.id.ll_read);
        this.f71133t = (Button) viewInflate.findViewById(C8207R.id.bt_read);
        this.f71128o = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
        if (contactPersonInfo != null) {
            m76548I9(contactPersonInfo);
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
        if (this.f71134u && isVisibleToUser) {
            m76547G9(true);
            C19620k0 c19620k0 = this.f71124k;
            if (c19620k0 != null) {
                c19620k0.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: F9 */
    public void m76568F9() {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
