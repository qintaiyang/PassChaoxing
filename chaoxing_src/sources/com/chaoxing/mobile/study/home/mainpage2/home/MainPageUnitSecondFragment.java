package com.chaoxing.mobile.study.home.mainpage2.home;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.study.home.mainpage2.home.InviteCodeHelperNew;
import com.chaoxing.mobile.study.home.mainpage2.home.MainPageUnitSecondFragment;
import com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33961g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import p1128yn.C41679j;
import p816oj.C38151a;
import p923rj.C39577e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageUnitSecondFragment extends BaseFragment {

    /* renamed from: e */
    public CToolbar f82744e;

    /* renamed from: f */
    public InviteCodeHelperNew f82745f;

    /* renamed from: g */
    public WebAppViewerFragment f82746g;

    /* renamed from: h */
    public FutureMainPageFragment f82747h;

    /* renamed from: i */
    public boolean f82748i;

    /* renamed from: j */
    public InviteCode f82749j;

    /* renamed from: k */
    public final View.OnClickListener f82750k = new ViewOnClickListenerC22441b();

    /* renamed from: l */
    public final CToolbar.InterfaceC8173c f82751l = new C22442c();

    /* renamed from: m */
    public final InviteCodeHelperNew.InterfaceC22439d f82752m = new C22443d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.home.MainPageUnitSecondFragment$a */
    public class C22440a implements InterfaceC40499d<List<InviteCode>> {
        public C22440a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<InviteCode> codeList) {
            if (codeList == null || codeList.isEmpty()) {
                return;
            }
            InviteCode inviteCodeM89537q9 = MainPageUnitSecondFragment.this.m89537q9(codeList);
            if (inviteCodeM89537q9 == null) {
                inviteCodeM89537q9 = codeList.get(0);
            }
            if (inviteCodeM89537q9 != null) {
                MainPageUnitSecondFragment.this.f82748i = true;
                if (C41679j.m168838e(inviteCodeM89537q9.getDwcode())) {
                    MainPageUnitSecondFragment.this.m89539t9(inviteCodeM89537q9);
                } else {
                    MainPageUnitSecondFragment.this.m89540u9(inviteCodeM89537q9);
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.home.MainPageUnitSecondFragment$b */
    public class ViewOnClickListenerC22441b implements View.OnClickListener {
        public ViewOnClickListenerC22441b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MainPageUnitSecondFragment.this.f82745f != null) {
                MainPageUnitSecondFragment.this.m89544z9(!r2.f82745f.m89522n());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.home.MainPageUnitSecondFragment$c */
    public class C22442c implements CToolbar.InterfaceC8173c {
        public C22442c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                MainPageUnitSecondFragment.this.getActivity().onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.home.MainPageUnitSecondFragment$d */
    public class C22443d implements InviteCodeHelperNew.InterfaceC22439d {
        public C22443d() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.home.InviteCodeHelperNew.InterfaceC22439d
        /* renamed from: a */
        public void mo89527a() {
            MainPageUnitSecondFragment.this.m89544z9(false);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.home.InviteCodeHelperNew.InterfaceC22439d
        /* renamed from: b */
        public void mo89528b(InviteCode activeCode) {
            MainPageUnitSecondFragment.this.m89542w9(activeCode);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.home.InviteCodeHelperNew.InterfaceC22439d
        /* renamed from: c */
        public void mo89529c(InviteCode code) {
            MainPageUnitSecondFragment.this.m89542w9(code);
        }
    }

    /* renamed from: r9 */
    private void m89538r9() {
        m89543x9(false);
        m89545s9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z9 */
    public void m89544z9(boolean show) {
        if (!show) {
            this.f82744e.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
            m89543x9(false);
            return;
        }
        InviteCodeHelperNew inviteCodeHelperNew = this.f82745f;
        if (inviteCodeHelperNew != null) {
            inviteCodeHelperNew.m89525s(this.f82744e);
        }
        this.f82744e.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
        m89543x9(true);
    }

    /* renamed from: v9 */
    public static MainPageUnitSecondFragment m89541v9() {
        return new MainPageUnitSecondFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w9 */
    public void m89542w9(InviteCode inviteCode) {
        if (inviteCode == null) {
            return;
        }
        InviteCode inviteCode2 = this.f82749j;
        if (inviteCode2 == null || !Objects.equals(inviteCode2.getDwcode(), inviteCode.getDwcode())) {
            this.f82749j = inviteCode;
            this.f82744e.setTitle(inviteCode.getDisplayname());
            if ("000000".equals(inviteCode.getDwcode())) {
                getActivity().onBackPressed();
            } else if (C41679j.m168838e(inviteCode.getDwcode())) {
                m89539t9(inviteCode);
            } else {
                m89540u9(inviteCode);
            }
        }
    }

    /* renamed from: x9 */
    private void m89543x9(boolean isInviteCodeShow) {
        if (!isInviteCodeShow) {
            this.f82744e.getRightAction2().setVisibility(8);
            return;
        }
        this.f82744e.getRightAction2().setActionText(getString(C8207R.string.string_home_toolbar_hide));
        this.f82744e.getRightAction2().setTextSize(1, 15.0f);
        this.f82744e.getRightAction2().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f82744e.getRightAction2().setCompoundDrawablePadding(C33961g.m137143a(getContext(), 0.0f));
    }

    @Subscribe
    public void onReceiveInviteChangeEvent(C38151a event) {
        if (event == null || event.f140942b == null || event.f140941a != 2) {
            return;
        }
        this.f82745f.m89521m();
        m89542w9(event.f140942b);
    }

    @Subscribe
    public void onReceiveMainTabChangeEvent(C39577e event) {
        WebAppViewerFragment webAppViewerFragment;
        if (event != null && isAdded() && (webAppViewerFragment = this.f82746g) != null && webAppViewerFragment.isAdded()) {
            try {
                int i11 = event.f143625a;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("index", i11);
                this.f82746g.m93507Ha("CLIENT_MAIN_TAB_INDEX_CHANGED", jSONObject.toString());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f82744e = cToolbar;
        cToolbar.setOnActionClickListener(this.f82751l);
        InviteCodeHelperNew inviteCodeHelperNew = new InviteCodeHelperNew(getActivity());
        this.f82745f = inviteCodeHelperNew;
        inviteCodeHelperNew.m89524r(this.f82752m);
        EventBus.getDefault().register(this);
        m89538r9();
    }

    /* renamed from: y9 */
    public final void m89546y9(InviteCode inviteCode) {
        this.f82744e.setTitle(inviteCode != null ? inviteCode.getDisplayname() : "");
        this.f82744e.getTitleView().setVisibility(0);
        this.f82744e.getTitleView().setOnClickListener(this.f82750k);
        this.f82744e.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
    }

    /* renamed from: j9 */
    public static /* synthetic */ List m89530j9(Context context) {
        InviteCodeData inviteCodeDataM88235p = InviteCodeManager.m88225n().m88235p(context);
        ArrayList arrayList = new ArrayList();
        if (inviteCodeDataM88235p != null && inviteCodeDataM88235p.getList() != null) {
            arrayList.addAll(inviteCodeDataM88235p.getList());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InviteCode inviteCode = (InviteCode) it.next();
            if (Objects.equals(inviteCode.getDwcode(), "000000")) {
                it.remove();
            } else if (inviteCode.getIsActive() == 1) {
                arrayList2.add(inviteCode);
                it.remove();
            }
        }
        arrayList2.addAll(arrayList);
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q9 */
    public InviteCode m89537q9(List<InviteCode> codeList) {
        for (InviteCode inviteCode : codeList) {
            if (inviteCode != null && inviteCode.getIsActive() == 1) {
                return inviteCode;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t9 */
    public void m89539t9(InviteCode code) {
        m89546y9(code);
        FutureMainPageFragment futureMainPageFragment = this.f82747h;
        if (futureMainPageFragment != null && futureMainPageFragment.isAdded()) {
            getChildFragmentManager().beginTransaction().remove(this.f82747h).commitAllowingStateLoss();
            this.f82747h = null;
        }
        this.f82747h = FutureMainPageFragment.m90242M9(FutureMainPageFragment.Params.create(code.getDwcode()));
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_main_unit, this.f82747h).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m89540u9(InviteCode code) {
        m89546y9(code);
        WebAppViewerFragment webAppViewerFragment = this.f82746g;
        if (webAppViewerFragment != null && webAppViewerFragment.isAdded()) {
            getChildFragmentManager().beginTransaction().remove(this.f82746g).commitAllowingStateLoss();
            this.f82746g = null;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(code.getWeburl());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setCanPull(true);
        this.f82746g = WebAppViewerFragment.m93488qa(webViewerParams);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_main_unit, this.f82746g).commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_unit_new, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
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

    /* renamed from: s9 */
    public void m89545s9() {
        final Application applicationM30979m = C8104e.m30969l().m30979m();
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: fn.e
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return MainPageUnitSecondFragment.m89530j9(applicationM30979m);
            }
        }).mo31204a(this, new C22440a());
    }
}
