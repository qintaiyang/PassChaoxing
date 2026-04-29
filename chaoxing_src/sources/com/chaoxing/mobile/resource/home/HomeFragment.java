package com.chaoxing.mobile.resource.home;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.android.common.utils.CommonUtils;
import com.chaoxing.aicore.persistent.notice.p208db.model.AiNoticeCache;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.view.C6145b;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.p231ui.InvitationCodeActivity;
import com.chaoxing.mobile.login.p231ui.InvitationCodeFragment;
import com.chaoxing.mobile.main.C16969g;
import com.chaoxing.mobile.main.p235ui.C17118f;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeListener;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.study.home.mainpage2.MainGuestFragment;
import com.chaoxing.mobile.study.home.mainpage2.MainPageConfigManager;
import com.chaoxing.mobile.study.home.mainpage2.MainPageFragment;
import com.chaoxing.mobile.study.record.p255ui.RecentRecordActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24068f0;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.MsAccount;
import com.chaoxing.study.scan.JumpToScanActivity;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeBackLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.MobclickAgent;
import ie.C33960f;
import ie.C33961g;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import jm.C35165e;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import p043b7.C2897h;
import p065ce.C3185a;
import p1000uv.C40582j;
import p1147z6.C41879b;
import p1161zl.C41950c;
import p740le.C37446k;
import p816oj.C38152b;
import p899qv.C39327a;
import p923rj.C39577e;
import p948sp.InterfaceC40081c;
import p981u8.C40484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HomeFragment extends BaseFragment {

    /* renamed from: x */
    public static final int f77664x = 0;

    /* renamed from: y */
    public static final int f77665y = 1;

    /* renamed from: z */
    public static final int f77666z = 2;

    /* renamed from: e */
    public CToolbar f77667e;

    /* renamed from: g */
    public WebAppViewerFragment f77669g;

    /* renamed from: h */
    public ViewFlipper f77670h;

    /* renamed from: i */
    public MainPageFragment f77671i;

    /* renamed from: j */
    public MainGuestFragment f77672j;

    /* renamed from: k */
    public InviteCodeHelper f77673k;

    /* renamed from: l */
    public MainTabTitle f77674l;

    /* renamed from: m */
    public C6145b f77675m;

    /* renamed from: p */
    public boolean f77678p;

    /* renamed from: f */
    public int f77668f = -1;

    /* renamed from: n */
    public final InviteCodeHelper.InterfaceC22150k f77676n = new C21153q();

    /* renamed from: o */
    @SuppressLint({"RestrictedApi"})
    public GenericLifecycleObserver f77677o = new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.resource.home.HomeFragment.9
        @Override // androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_RESUME) {
                source.getLifecycle().removeObserver(this);
                HomeFragment.this.m83575T9(0);
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                source.getLifecycle().removeObserver(this);
            }
        }
    };

    /* renamed from: q */
    public HomeStateHelper f77679q = new HomeStateHelper();

    /* renamed from: r */
    public InterfaceC24057a f77680r = new C21137a();

    /* renamed from: s */
    public InviteCodeListener f77681s = new C21138b();

    /* renamed from: t */
    public CToolbar.InterfaceC8173c f77682t = new C21139c();

    /* renamed from: u */
    public View.OnClickListener f77683u = new ViewOnClickListenerC21141e();

    /* renamed from: v */
    public MainPageConfigManager.InterfaceC22364a f77684v = new C21144h();

    /* renamed from: w */
    public InterfaceC40081c f77685w = new C21145i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$a */
    public class C21137a extends C24062c0 {
        public C21137a() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            if (HomeFragment.this.f77679q.m83666c()) {
                HomeFragment.this.m83575T9(0);
            } else {
                HomeFragment.this.f77679q.getLifecycle().removeObserver(HomeFragment.this.f77677o);
                HomeFragment.this.f77679q.getLifecycle().addObserver(HomeFragment.this.f77677o);
            }
            InviteCodeManager inviteCodeManagerM88225n = InviteCodeManager.m88225n();
            HomeFragment homeFragment = HomeFragment.this;
            inviteCodeManagerM88225n.m88228h(homeFragment, homeFragment.f77681s);
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            if (HomeFragment.this.f77669g != null && HomeFragment.this.f77669g.isAdded()) {
                HomeFragment.this.getChildFragmentManager().beginTransaction().remove(HomeFragment.this.f77669g).commitAllowingStateLoss();
            }
            HomeFragment.this.f77669g = null;
            if (HomeFragment.this.f77671i != null && HomeFragment.this.f77671i.isAdded()) {
                HomeFragment.this.getChildFragmentManager().beginTransaction().remove(HomeFragment.this.f77671i).commitAllowingStateLoss();
            }
            HomeFragment.this.f77671i = null;
            HomeFragment.this.m83577V9();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
            InviteCodeManager.m88225n().m88241v(HomeFragment.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$b */
    public class C21138b implements InviteCodeListener {
        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeListener
        /* renamed from: a */
        public boolean mo83583a(String message) {
            return false;
        }

        public C21138b() {
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeListener
        /* renamed from: b */
        public void mo83584b(InviteCodeListener.Reason reason) {
            if (reason == InviteCodeListener.Reason.INVITE_LOADED) {
                HomeFragment.this.m83575T9(2);
            }
            InviteCodeManager.m88225n().m88241v(HomeFragment.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$c */
    public class C21139c implements CToolbar.InterfaceC8173c {
        public C21139c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == HomeFragment.this.f77667e.getLeftAction()) {
                if (HomeFragment.this.m83566H9()) {
                    HomeFragment.this.getActivity().onBackPressed();
                    return;
                } else {
                    RecentRecordActivity.m90747G5(HomeFragment.this.getContext(), 1);
                    return;
                }
            }
            if (actionView == HomeFragment.this.f77667e.getRightAction2()) {
                HomeFragment.this.m83543L9();
            } else if (actionView == HomeFragment.this.f77667e.getRightAction()) {
                C2897h.m4022a().m4023b();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$d */
    public class C21140d implements C3185a.c {
        public C21140d() {
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String item) {
            if (Objects.equals(item, HomeFragment.this.getString(C8207R.string.to_scan))) {
                C35165e.m139678o();
                HomeFragment.this.m83571O9();
            } else if (C26117w.m106852d(item, HomeFragment.this.getString(C8207R.string.inviteCode_title))) {
                if (AccountManager.m97946E().m98012c0()) {
                    AccountManager.m97946E().m97988O0();
                    return;
                }
                C35165e.m139672i();
                Intent intent = new Intent(HomeFragment.this.getContext(), (Class<?>) InvitationCodeActivity.class);
                intent.putExtra("fromWhere", InvitationCodeFragment.f59880r);
                intent.putExtra("mustBindHome", 0);
                HomeFragment.this.getActivity().startActivityForResult(intent, C17118f.f61098j);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$e */
    public class ViewOnClickListenerC21141e implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$e$a */
        public class a implements InterfaceC24110v {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                if (HomeFragment.this.f77673k != null) {
                    HomeFragment.this.f77673k.m88209O(HomeFragment.this.f77667e);
                }
                HomeFragment.this.m83574S9();
                MobclickAgent.onEvent(C8104e.m30969l().m30979m(), "home_iclist");
            }
        }

        public ViewOnClickListenerC21141e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (v11 == HomeFragment.this.f77674l) {
                AccountManager.m97946E().m98008Y0(HomeFragment.this, new a());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$f */
    public class C21142f implements InterfaceC24068f0 {

        /* renamed from: a */
        public final /* synthetic */ long f77693a;

        public C21142f(final long val$wfwFid) {
            this.f77693a = val$wfwFid;
        }

        @Override // com.chaoxing.study.account.InterfaceC24068f0
        /* renamed from: a */
        public boolean mo83585a(MsAccount msAccount) {
            msAccount.setWfwfid(this.f77693a);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$g */
    public class RunnableC21143g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21143g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HomeFragment.this.m83570N9();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$h */
    public class C21144h implements MainPageConfigManager.InterfaceC22364a {
        public C21144h() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.MainPageConfigManager.InterfaceC22364a
        /* renamed from: a */
        public void mo83586a(int mode) {
            if (HomeFragment.this.f77674l != null) {
                HomeFragment.this.f77674l.setTitle(mode == 2 ? HomeFragment.this.getResources().getString(C8207R.string.string_home_page) : HomeFragment.this.f77674l.getInviteTitle());
            }
            if (HomeFragment.this.f77673k != null) {
                HomeFragment.this.f77673k.m88207H(mode);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$i */
    public class C21145i implements InterfaceC40081c {
        public C21145i() {
        }

        @Override // p948sp.InterfaceC40081c
        /* renamed from: a */
        public void mo83587a(WebView view) {
            if (view.getScrollY() > HomeFragment.this.getResources().getDisplayMetrics().heightPixels * 3 && C16969g.m65746l().m65750D(HomeFragment.this.getContext())) {
                C16969g.m65746l().m65747A(0);
                C16969g.m65746l().m65766m();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$j */
    public class C21146j implements SwipeBackLayout.InterfaceC26159c {
        public C21146j() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            HomeFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$k */
    public class ViewOnClickListenerC21147k implements View.OnClickListener {
        public ViewOnClickListenerC21147k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (HomeFragment.this.f77669g != null && HomeFragment.this.f77669g.isAdded()) {
                HomeFragment.this.f77669g.m93524Qa();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$l */
    public class RunnableC21148l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$l$a */
        public class a implements InterfaceC33958d {
            public a() {
            }

            @Override // ie.InterfaceC33958d
            public void run() throws Throwable {
                HomeFragment.this.m83569M9();
            }
        }

        public RunnableC21148l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C33968n.m137221b(new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$m */
    public class RunnableC21149m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21149m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!AccountManager.m97946E().m98012c0()) {
                HomeFragment.this.m83572Q9();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$n */
    public class C21150n implements Observer<List<AiNoticeCache>> {
        public C21150n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<AiNoticeCache> aiNoticeCaches) {
            if (aiNoticeCaches == null || aiNoticeCaches.isEmpty() || !HomeFragment.this.isVisible() || HomeFragment.this.f77667e.getRightAction().getVisibility() != 0) {
                return;
            }
            HomeFragment.this.m83581Z9(aiNoticeCaches);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$o */
    public class C21151o implements C6145b.b {
        public C21151o() {
        }

        @Override // com.chaoxing.aivoiceui.p209ui.view.C6145b.b
        /* renamed from: a */
        public void mo22147a() {
            C2897h.m4022a().m4023b();
            HomeFragment.this.f77675m.m22142b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$p */
    public class C21152p implements C6145b.b {

        /* renamed from: a */
        public final /* synthetic */ AiNoticeCache f77702a;

        public C21152p(final AiNoticeCache val$cache) {
            this.f77702a = val$cache;
        }

        @Override // com.chaoxing.aivoiceui.p209ui.view.C6145b.b
        /* renamed from: a */
        public void mo22147a() {
            C41879b.m169325b().mo91629a(HomeFragment.this.getContext(), this.f77702a);
            HomeFragment.this.f77675m.m22142b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeFragment$q */
    public class C21153q implements InviteCodeHelper.InterfaceC22150k {
        public C21153q() {
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22150k
        /* renamed from: a */
        public void mo83589a() {
            if (HomeFragment.this.isAdded()) {
                HomeFragment.this.m83574S9();
            }
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22150k
        /* renamed from: b */
        public void mo83590b(InviteCode code) {
            if (HomeFragment.this.isAdded()) {
                HomeFragment.this.m83575T9(1);
            }
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22150k
        /* renamed from: c */
        public void mo83591c(InviteCode code) {
            if (HomeFragment.this.isAdded()) {
                HomeFragment.this.m83575T9(1);
            }
        }
    }

    /* renamed from: B9 */
    public final boolean m83562B9(String url) {
        try {
            for (Map.Entry<String, String> entry : m83564D9(url).entrySet()) {
                if (C26117w.m106852d(entry.getKey(), "config")) {
                    JSONObject jSONObject = new JSONObject(entry.getValue());
                    String strOptString = jSONObject.optString(Constants.KEY_MODEL);
                    String strOptString2 = jSONObject.optString("enc");
                    int iLastIndexOf = url.lastIndexOf("#");
                    if (iLastIndexOf != -1) {
                        if (C26117w.m106852d(C26104j.m106658d("gy?}1biq" + url.substring(0, iLastIndexOf)), strOptString2.toLowerCase()) && C26117w.m106852d(strOptString, "cx_rn")) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return false;
    }

    /* renamed from: C9 */
    public final InviteCode m83563C9() {
        InviteCode inviteCode = null;
        try {
            List<InviteCode> list = InviteCodeManager.m88225n().m88235p(getContext()).getList();
            if (MainPageConfigManager.m89117n() != 2) {
                InviteCodeHelper.m88202y(list, false);
            }
            Iterator<InviteCode> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InviteCode next = it.next();
                if (next.getIsActive() == 1) {
                    inviteCode = next;
                    break;
                }
            }
            return (inviteCode != null || list.isEmpty()) ? inviteCode : list.get(0);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return inviteCode;
        }
    }

    /* renamed from: I9 */
    public static HomeFragment m83542I9() {
        return new HomeFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m83543L9() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(getResources().getStringArray(C8207R.array.home_popupwindow_unit)));
        CToolbar cToolbar = this.f77667e;
        cToolbar.m31338d(cToolbar.getRightAction2(), arrayList, new C21140d());
    }

    private void initView(View contentView) {
        CToolbar cToolbar = (CToolbar) contentView.findViewById(C8207R.id.toolbar);
        this.f77667e = cToolbar;
        LinearLayout leftActionLayout = cToolbar.getLeftActionLayout();
        leftActionLayout.setPadding(leftActionLayout.getPaddingLeft(), leftActionLayout.getPaddingTop(), leftActionLayout.getPaddingRight() + C33961g.m137143a(getContext(), 10.0f), leftActionLayout.getPaddingBottom());
        this.f77667e.getBottomLine().setVisibility(8);
        this.f77667e.setOnClickListener(new ViewOnClickListenerC21147k());
        this.f77667e.setOnActionClickListener(this.f77682t);
        if (m83566H9()) {
            this.f77667e.getLeftAction().setVisibility(0);
        } else {
            this.f77667e.getLeftAction().setVisibility(8);
        }
        this.f77674l = new MainTabTitle(getContext());
        this.f77667e.getTitleLayout().addView(this.f77674l, new LinearLayout.LayoutParams(-2, -2));
        this.f77674l.setOnClickListener(this.f77683u);
        m83544P9(false);
        m83573R9(false);
        this.f77670h = (ViewFlipper) contentView.findViewById(C8207R.id.vf_fragment);
    }

    /* renamed from: D9 */
    public final Map<String, String> m83564D9(String url) throws UnsupportedEncodingException {
        int i11;
        String[] strArrSplit = url.substring(url.indexOf("#") + 1).split("&");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (strArrSplit != null) {
            for (String str : strArrSplit) {
                int iIndexOf = str.indexOf("=");
                linkedHashMap.put(iIndexOf > 0 ? URLDecoder.decode(str.substring(0, iIndexOf), "UTF-8") : str, (iIndexOf <= 0 || str.length() <= (i11 = iIndexOf + 1)) ? null : URLDecoder.decode(str.substring(i11), "UTF-8"));
            }
        }
        return linkedHashMap;
    }

    /* renamed from: K9 */
    public void m83568K9(boolean hasFocus) {
        this.f77678p = hasFocus;
        if (hasFocus) {
            m83567J9();
        }
        if (this.f77678p) {
            this.f77679q.m83668e();
        } else {
            this.f77679q.m83667d();
        }
    }

    /* renamed from: Q9 */
    public final void m83572Q9() {
        InviteCodeHelper inviteCodeHelper = this.f77673k;
        m83573R9(inviteCodeHelper != null ? inviteCodeHelper.m88205D() : false);
    }

    /* renamed from: S9 */
    public final void m83574S9() {
        InviteCodeHelper inviteCodeHelper = this.f77673k;
        boolean z11 = inviteCodeHelper != null && inviteCodeHelper.m88205D();
        if (this.f77668f == getResources().getColor(C8207R.color.home_toolbar)) {
            this.f77674l.setArrow(C8207R.drawable.gray_ic_down);
        } else {
            this.f77674l.setArrow(C8207R.drawable.white_ic_down);
        }
        if (z11) {
            this.f77674l.m83673e(true);
            m83544P9(true);
            m83573R9(true);
        } else {
            this.f77674l.m83673e(false);
            m83544P9(false);
            m83573R9(false);
        }
    }

    /* renamed from: W9 */
    public final void m83578W9(String homepage, int state) {
        boolean z11;
        try {
            if (!C39327a.f143037o || C26117w.m106867s(C39327a.f143036n)) {
                z11 = true;
            } else {
                homepage = C39327a.f143036n;
                z11 = false;
            }
            this.f77668f = -1;
            if (C33960f.m137137m(homepage) && !homepage.contains("customizecolor")) {
                if (homepage.contains("?")) {
                    homepage = homepage + "&customizecolor=" + String.format("0x%06X", Integer.valueOf(this.f77668f & 16777215));
                } else {
                    homepage = homepage + "?customizecolor=" + String.format("0x%06X", Integer.valueOf(this.f77668f & 16777215));
                }
            }
            if (!z11 && !C33960f.m137127c(homepage) && !m83562B9(homepage)) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(homepage);
                webViewerParams.setUseClientTool(0);
                webViewerParams.setCanPull(true);
                m83580Y9(webViewerParams);
                return;
            }
            m83579X9(state);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: X9 */
    public final void m83579X9(int state) {
        MainPageFragment mainPageFragment = this.f77671i;
        if (mainPageFragment == null || !mainPageFragment.isAdded()) {
            this.f77671i = new MainPageFragment();
        }
        if (this.f77671i.isAdded()) {
            this.f77671i.m89151F9(state);
        } else {
            getChildFragmentManager().beginTransaction().replace(C8207R.id.fragment_container4, this.f77671i).commitAllowingStateLoss();
        }
        this.f77670h.setDisplayedChild(4);
    }

    /* renamed from: Y9 */
    public final void m83580Y9(WebViewerParams webParams) {
        WebAppViewerFragment webAppViewerFragment = this.f77669g;
        if (webAppViewerFragment != null && webAppViewerFragment.isAdded()) {
            getChildFragmentManager().beginTransaction().remove(this.f77669g).commitAllowingStateLoss();
            this.f77669g = null;
        }
        WebAppViewerFragment webAppViewerFragmentM93488qa = WebAppViewerFragment.m93488qa(webParams);
        this.f77669g = webAppViewerFragmentM93488qa;
        webAppViewerFragmentM93488qa.m93526Ra(this.f77668f);
        this.f77669g.m93542Za(this.f77685w);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fragment_container, this.f77669g).commitAllowingStateLoss();
        this.f77670h.setDisplayedChild(0);
    }

    /* renamed from: Z9 */
    public final void m83581Z9(List<AiNoticeCache> aiNoticeCaches) {
        SpannableString spannableStringM164585a;
        String str;
        if (this.f77675m == null) {
            this.f77675m = new C6145b(getContext());
        }
        int i11 = 0;
        if (aiNoticeCaches.size() > 1) {
            int i12 = 0;
            for (AiNoticeCache aiNoticeCache : aiNoticeCaches) {
                if (aiNoticeCache.getSourceType() == 2) {
                    i12++;
                } else if (aiNoticeCache.getSourceType() == 3) {
                    i11++;
                }
            }
            if (i11 > 0 && i12 > 0) {
                str = "您有" + i11 + "份作业和" + i12 + "场考试未提交,请尽快提交。\n查看详情>";
            } else if (i11 > 0) {
                str = "您有" + i11 + "份作业即将结束,请尽快提交。\n查看详情>";
            } else if (i12 > 0) {
                str = "您有" + i12 + "场考试即将开始,请尽快提交。\n查看详情>";
            } else {
                str = "";
            }
            int iIndexOf = str.indexOf("查看详情>");
            C40484a c40484a = new C40484a(str);
            if (iIndexOf > 0) {
                c40484a.m164589e(iIndexOf, str.length(), ContextCompat.getColor(getContext(), C5947R.color.cxai_white));
            }
            spannableStringM164585a = c40484a.m164585a();
            this.f77675m.m22145e(new C21151o());
        } else {
            AiNoticeCache aiNoticeCache2 = aiNoticeCaches.get(0);
            SpannableString spannableStringM83540E9 = m83540E9(aiNoticeCache2);
            this.f77675m.m22145e(new C21152p(aiNoticeCache2));
            spannableStringM164585a = spannableStringM83540E9;
        }
        if (C26117w.m106865q(spannableStringM164585a.toString())) {
            return;
        }
        this.f77675m.m22146f(spannableStringM164585a, this.f77667e.getRightAction());
        C41879b.m169325b().mo91613E(AccountManager.m97946E().m97999U().getPuid(), aiNoticeCaches);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f77679q.m83664a();
        EventBus.getDefault().unregister(this);
        AccountManager.m97946E().m97972G0(this.f77680r);
        C40582j.m165150b(getActivity(), "", "");
        super.onDestroyView();
    }

    @Subscribe
    public void onReceiveMainTabChangeEvent(C39577e event) {
        WebAppViewerFragment webAppViewerFragment;
        if (event != null && isAdded() && (webAppViewerFragment = this.f77669g) != null && webAppViewerFragment.isAdded()) {
            try {
                int i11 = event.f143625a;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("index", i11);
                this.f77669g.m93507Ha("CLIENT_MAIN_TAB_INDEX_CHANGED", jSONObject.toString());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    @NonNull
    /* renamed from: E9 */
    public static SpannableString m83540E9(AiNoticeCache cache) {
        long endTime;
        String str;
        if (cache.getSourceType() == 2) {
            endTime = cache.getStartTime();
        } else {
            endTime = cache.getEndTime();
        }
        long jCurrentTimeMillis = endTime - System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = 0;
        }
        StringBuilder sbM83541F9 = m83541F9(jCurrentTimeMillis, jCurrentTimeMillis / 86400000);
        if (cache.getSourceType() == 2) {
            if (C26117w.m106867s(sbM83541F9.toString())) {
                str = "您的《" + cache.getCourseName() + "》课程的考试即将开始,请尽快提交。\n查看详情>";
            } else {
                str = "您的《" + cache.getCourseName() + "》课程的考试还有" + sbM83541F9.toString() + "即将开始,请尽快提交。\n查看详情>";
            }
        } else if (C26117w.m106867s(sbM83541F9.toString())) {
            str = "您的《" + cache.getCourseName() + "》课程的作业即将结束。\n查看详情>";
        } else {
            str = "您的《" + cache.getCourseName() + "》课程的作业还有" + sbM83541F9.toString() + "即将结束,请尽快提交。\n查看详情>";
        }
        C40484a c40484a = new C40484a(str);
        int iIndexOf = str.indexOf("查看详情>");
        if (iIndexOf > 0) {
            c40484a.m164589e(iIndexOf, str.length(), ContextCompat.getColor(C8104e.m30969l().m30979m(), C5947R.color.cxai_white));
        }
        int iIndexOf2 = str.indexOf(sbM83541F9.toString());
        if (iIndexOf2 > 0) {
            c40484a.m164587c(iIndexOf2, sbM83541F9.toString().length() + iIndexOf2);
        }
        return c40484a.m164585a();
    }

    @NonNull
    /* renamed from: F9 */
    public static StringBuilder m83541F9(long diff, long days) {
        long j11 = (diff % 86400000) / 3600000;
        StringBuilder sb2 = new StringBuilder();
        if (days > 0) {
            sb2.append(days);
            sb2.append("天");
        }
        if (j11 > 0) {
            sb2.append(j11);
            sb2.append("小时");
        }
        if (sb2.length() == 0) {
            sb2.append("");
        }
        return sb2;
    }

    /* renamed from: P9 */
    private void m83544P9(boolean isCodeListShowing) {
        if (!AccountManager.m97946E().m98012c0() && !C41879b.m169325b().mo91643o()) {
            if (isCodeListShowing) {
                this.f77667e.getRightAction().setVisibility(8);
                return;
            }
            this.f77667e.getRightAction().setActionIcon(C5947R.drawable.cxai_ic_avatar_star_on_home);
            try {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f77667e.getRightAction().getLayoutParams();
                layoutParams.rightMargin = (int) C6514d.m23592a(getContext(), 12.0f);
                layoutParams.bottomMargin = (int) C6514d.m23592a(getContext(), 4.0f);
                this.f77667e.getRightAction().setLayoutParams(layoutParams);
            } catch (Exception unused) {
            }
            this.f77667e.getRightAction().setVisibility(0);
            return;
        }
        this.f77667e.getRightAction().setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        r1 = r0.get(0);
     */
    /* renamed from: G9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m83565G9(String homepage) {
        List<String> value;
        String str = null;
        if (C33960f.m137137m(homepage)) {
            try {
                Iterator<Map.Entry<String, List<String>>> it = C26107m.m106680m(new URL(homepage)).entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, List<String>> next = it.next();
                    if (Objects.equals(next.getKey(), "customizecolor") && (value = next.getValue()) != null && !value.isEmpty()) {
                        break;
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        if (str != null) {
            try {
                return Integer.parseInt(str.replace("0x", "").trim().toUpperCase(), 16) | (-16777216);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return getResources().getColor(C8207R.color.home_toolbar);
    }

    /* renamed from: H9 */
    public final boolean m83566H9() {
        return getActivity() instanceof HomeActivity;
    }

    /* renamed from: J9 */
    public final void m83567J9() {
        Fragment fragmentFindFragmentById;
        Fragment fragmentFindFragmentById2;
        if (C41950c.m169851e(getActivity()) > 0 && (fragmentFindFragmentById2 = getChildFragmentManager().findFragmentById(C8207R.id.flContainer)) != null && (fragmentFindFragmentById2 instanceof WebAppViewerFragment)) {
            ((WebAppViewerFragment) fragmentFindFragmentById2).m93577wa(1);
            C41950c.m169863q(getActivity(), 0L);
        } else if (AccountManager.m97946E().m98012c0() && (fragmentFindFragmentById = getChildFragmentManager().findFragmentById(C8207R.id.flContainer)) != null && (fragmentFindFragmentById instanceof WebAppViewerFragment)) {
            ((WebAppViewerFragment) fragmentFindFragmentById).m93577wa(1);
        }
    }

    /* renamed from: M9 */
    public final void m83569M9() {
        try {
            if (!EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().register(this);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        m83575T9(0);
    }

    /* renamed from: N9 */
    public void m83570N9() {
        if (getActivity() instanceof MainTabActivity) {
            ((MainTabActivity) getActivity()).m66090w6(this.f77668f);
        }
    }

    /* renamed from: O9 */
    public void m83571O9() {
        MobclickAgent.onEvent(getActivity(), "scanner");
        startActivity(JumpToScanActivity.m101082W4(requireContext(), new ScanOptions.C6453b().m23463c(true).m23462b(true).m23461a()));
    }

    /* renamed from: R9 */
    public final void m83573R9(boolean isCodeListShowing) {
        if (C33960f.m137137m(C37446k.m153820g(getContext()).toString())) {
            C37446k.m153814a(getContext());
        }
        ActionView rightAction2 = this.f77667e.getRightAction2();
        if (isCodeListShowing) {
            rightAction2.setActionText(getString(C8207R.string.string_home_toolbar_hide));
            rightAction2.setTextSize(1, 15.0f);
            if (this.f77668f == getResources().getColor(C8207R.color.home_toolbar)) {
                rightAction2.setTextColor(-16737793);
            } else {
                rightAction2.setTextColor(-1);
            }
            rightAction2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            rightAction2.setCompoundDrawablePadding(C33961g.m137143a(getContext(), 0.0f));
            return;
        }
        if (m83566H9()) {
            rightAction2.m31329e();
            return;
        }
        String string = getString(C8207R.string.inviteCode_title);
        C6335d.m22919d().mo22952m("in :" + string);
        rightAction2.setActionText(string);
        rightAction2.setTextSize(1, 8.0f);
        if (this.f77668f == getResources().getColor(C8207R.color.home_toolbar)) {
            rightAction2.setTextColor(-16777216);
            rightAction2.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.icon_invite_scan_black, 0, 0);
        } else {
            rightAction2.setTextColor(-1);
            rightAction2.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.icon_invite_scan, 0, 0);
        }
        rightAction2.setCompoundDrawablePadding(C33961g.m137143a(getContext(), 2.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0063 -> B:29:0x0066). Please report as a decompilation issue!!! */
    /* renamed from: T9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m83575T9(int state) {
        String weburl;
        String inviteTitle;
        if (isAdded() && !m83577V9()) {
            InviteCode inviteCodeM83563C9 = m83563C9();
            String string = null;
            if (inviteCodeM83563C9 != null) {
                try {
                    AccountManager.m97946E().m98004W0(new C21142f(inviteCodeM83563C9.getFid()));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (!C33960f.m137127c(C39327a.f143036n) && C39327a.f143037o) {
                    if (!C26117w.m106867s(C39327a.f143036n) && "000000".equals(inviteCodeM83563C9.getDwcode())) {
                        weburl = C39327a.f143036n;
                    }
                } else {
                    weburl = inviteCodeM83563C9.getWeburl();
                    if (C33960f.m137127c(weburl)) {
                        if (!C26117w.m106867s(C39327a.f143036n)) {
                            weburl = C39327a.f143036n;
                        } else {
                            weburl = null;
                        }
                    }
                }
            }
            if (inviteCodeM83563C9 != null) {
                string = inviteCodeM83563C9.getDisplayname();
            }
            if (string == null) {
                string = getResources().getString(C8207R.string.string_home_page);
            }
            this.f77674l.setInviteTitle(string);
            MainTabTitle mainTabTitle = this.f77674l;
            if (MainPageConfigManager.m89117n() == 2) {
                inviteTitle = getResources().getString(C8207R.string.string_home_page);
            } else {
                inviteTitle = this.f77674l.getInviteTitle();
            }
            mainTabTitle.setTitle(inviteTitle);
            m83578W9(weburl, state);
            m22178i9().post(new RunnableC21143g());
            this.f77667e.setBackgroundColor(this.f77668f);
            this.f77667e.getBackgroundView().setImageResource(R.color.transparent);
            if (this.f77668f == getResources().getColor(C8207R.color.home_toolbar)) {
                this.f77667e.getLeftAction().setActionIcon(this.f77667e.getIconArrowLeft());
                this.f77674l.setTitleColor(-16777216);
                this.f77667e.getBottomLine().setVisibility(8);
            } else {
                this.f77667e.getLeftAction().setActionIcon(this.f77667e.getIconDarkArrowLeft());
                this.f77674l.setTitleColor(-1);
                this.f77667e.getBottomLine().setVisibility(8);
            }
            m83544P9(false);
            m83572Q9();
            if (!m83566H9()) {
                this.f77667e.getLeftAction().setVisibility(8);
            }
            if (!C39327a.f143037o && !AccountManager.m97946E().m98012c0()) {
                m83574S9();
            }
            if (!m83566H9()) {
                if (inviteCodeM83563C9 != null) {
                    if (Objects.equals(inviteCodeM83563C9.getDwcode(), "000000")) {
                        this.f77667e.getLeftAction().setVisibility(8);
                        this.f77667e.getRightAction2().setVisibility(0);
                        return;
                    } else {
                        if (m83566H9()) {
                            if (this.f77668f == getResources().getColor(C8207R.color.home_toolbar)) {
                                this.f77667e.getLeftAction().setActionIcon(this.f77667e.getIconArrowLeft());
                                return;
                            } else {
                                this.f77667e.getLeftAction().setActionIcon(this.f77667e.getIconDarkArrowLeft());
                                return;
                            }
                        }
                        if (this.f77668f == getResources().getColor(C8207R.color.home_toolbar)) {
                            this.f77667e.getLeftAction().setActionIcon(C8207R.drawable.ic_home_toolbar_record_24dp);
                        } else {
                            this.f77667e.getLeftAction().setActionIcon(C8207R.drawable.ic_home_toolbar_record_white_24dp);
                        }
                        this.f77667e.getLeftAction().setVisibility(8);
                        return;
                    }
                }
                this.f77667e.getLeftAction().setVisibility(8);
            }
        }
    }

    /* renamed from: U9 */
    public void m83576U9(int state) {
        if (!isAdded()) {
            return;
        }
        InviteCodeHelper inviteCodeHelper = this.f77673k;
        if (inviteCodeHelper != null) {
            inviteCodeHelper.m88204B();
        }
        m83575T9(state);
    }

    /* renamed from: V9 */
    public final boolean m83577V9() {
        if (AccountManager.m97946E().m98012c0()) {
            this.f77667e.getRightActionLayout().setVisibility(8);
            MainGuestFragment mainGuestFragment = this.f77672j;
            if (mainGuestFragment == null || !mainGuestFragment.isAdded()) {
                this.f77672j = MainGuestFragment.m89085j9();
            }
            if (!this.f77672j.isAdded()) {
                getChildFragmentManager().beginTransaction().replace(C8207R.id.fragment_container4, this.f77672j).commitAllowingStateLoss();
            }
            this.f77674l.setTitle(getResources().getString(C8207R.string.string_home_page));
            this.f77674l.m83670b();
            this.f77670h.setDisplayedChild(4);
            return true;
        }
        this.f77667e.getRightActionLayout().setVisibility(0);
        return false;
    }

    /* renamed from: aa */
    public void m83582aa() {
        C41879b.m169325b().mo91648t(requireContext(), AccountManager.m97946E().m97969F().getPuid());
        C41879b.m169325b().mo91645q().observe(requireActivity(), new C21150n());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        AccountManager.m97946E().m98021l(this, this.f77680r);
        this.f77673k = new InviteCodeHelper(this);
        InviteCodeManager.m88225n().m88228h(this, this.f77681s);
        this.f77673k.m88208N(this.f77676n);
        MainPageConfigManager.m89103C(this, this.f77684v);
        new Handler().post(new RunnableC21148l());
        m22178i9().postDelayed(new RunnableC21149m(), 400L);
        m83582aa();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Subscribe
    public void onBackTop(C38152b event) {
        WebAppViewerFragment webAppViewerFragment;
        if (event.m157074a() == 0 && (webAppViewerFragment = this.f77669g) != null && webAppViewerFragment.isAdded()) {
            this.f77669g.m93522Pa(0, 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_home, container, false);
        initView(viewInflate);
        if (m83566H9()) {
            AccountManager.m97946E().m97999U();
            SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
            swipeBackLayout.m107196u();
            if (getActivity() instanceof HomeActivity) {
                swipeBackLayout.setEnableGesture(false);
            }
            swipeBackLayout.setOnSwipeBackListener(new C21146j());
            View viewM107188m = swipeBackLayout.m107188m(viewInflate);
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewM107188m;
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f77679q.m83667d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.f77678p || this.f77679q.m83665b()) {
            this.f77678p = true;
            this.f77679q.m83668e();
        }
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
    }
}
