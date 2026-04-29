package com.chaoxing.mobile.study.home.mainpage.p253ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment;
import com.chaoxing.mobile.study.home.micro.MicroInviteCodeHelper;
import com.chaoxing.mobile.study.home.record.RecordManagerActivity;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import java.util.Objects;
import p1063wv.C41243d;
import p1128yn.C41679j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HomeMicroAppFragment extends BaseFragment {

    /* renamed from: n */
    public static final String f82028n = "https://v1.chaoxing.com/";

    /* renamed from: o */
    public static final String f82029o = "https://v1.chaoxing.com/mobile/appMarket";

    /* renamed from: p */
    public static final String f82030p = "https://v1.chaoxing.com/mobile/searchAppPage";

    /* renamed from: e */
    public CToolbar f82031e;

    /* renamed from: f */
    public Fragment f82032f;

    /* renamed from: g */
    public MicroInviteCodeHelper f82033g;

    /* renamed from: h */
    public InviteCode f82034h;

    /* renamed from: i */
    public boolean f82035i;

    /* renamed from: j */
    public boolean f82036j;

    /* renamed from: k */
    public final View.OnClickListener f82037k = new ViewOnClickListenerC22261a();

    /* renamed from: l */
    public final CToolbar.InterfaceC8173c f82038l = new C22262b();

    /* renamed from: m */
    public final MicroInviteCodeHelper.InterfaceC22593c f82039m = new C22263c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.HomeMicroAppFragment$a */
    public class ViewOnClickListenerC22261a implements View.OnClickListener {
        public ViewOnClickListenerC22261a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (HomeMicroAppFragment.this.f82033g != null) {
                HomeMicroAppFragment.this.m88601z9(!r2.f82033g.m90365j());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.HomeMicroAppFragment$b */
    public class C22262b implements CToolbar.InterfaceC8173c {
        public C22262b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                HomeMicroAppFragment.this.getActivity().onBackPressed();
                return;
            }
            if (view == cToolbar.getRightAction()) {
                C22674c.m90873d(HomeMicroAppFragment.this, "", HomeMicroAppFragment.f82030p);
                return;
            }
            if (view == cToolbar.getRightAction2()) {
                if (HomeMicroAppFragment.this.f82033g == null || !HomeMicroAppFragment.this.f82033g.m90365j()) {
                    HomeMicroAppFragment.this.m88600y9();
                } else {
                    HomeMicroAppFragment.this.f82033g.m90364h();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.HomeMicroAppFragment$c */
    public class C22263c implements MicroInviteCodeHelper.InterfaceC22593c {
        public C22263c() {
        }

        @Override // com.chaoxing.mobile.study.home.micro.MicroInviteCodeHelper.InterfaceC22593c
        /* renamed from: a */
        public void mo88602a() {
            HomeMicroAppFragment.this.m88601z9(false);
        }

        @Override // com.chaoxing.mobile.study.home.micro.MicroInviteCodeHelper.InterfaceC22593c
        /* renamed from: b */
        public void mo88603b(InviteCode activeCode) {
            if (activeCode == null) {
                return;
            }
            if (HomeMicroAppFragment.this.f82034h == null || !Objects.equals(HomeMicroAppFragment.this.f82034h.getDwcode(), activeCode.getDwcode())) {
                HomeMicroAppFragment.this.f82034h = activeCode;
                HomeMicroAppFragment.this.f82031e.setTitle(activeCode.getDisplayname());
                if ((HomeMicroAppFragment.this.f82032f instanceof WebAppViewerFragment) && HomeMicroAppFragment.this.f82032f.isAdded()) {
                    HomeMicroAppFragment.this.f82036j = false;
                    ((WebAppViewerFragment) HomeMicroAppFragment.this.f82032f).m93570oa(HomeMicroAppFragment.this.m88597s9(activeCode));
                }
            }
        }
    }

    /* renamed from: z9 */
    public final void m88601z9(boolean show) {
        if (!show) {
            this.f82031e.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
            m88596w9(false);
            return;
        }
        MicroInviteCodeHelper microInviteCodeHelper = this.f82033g;
        if (microInviteCodeHelper != null) {
            microInviteCodeHelper.m90367m(this.f82031e);
        }
        this.f82031e.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
        m88596w9(true);
    }

    /* renamed from: u9 */
    public static HomeMicroAppFragment m88595u9(InviteCode inviteCode, boolean supportChangeInvite) {
        HomeMicroAppFragment homeMicroAppFragment = new HomeMicroAppFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("invite_code", inviteCode);
        bundle.putBoolean("support_change_invite", supportChangeInvite);
        homeMicroAppFragment.setArguments(bundle);
        return homeMicroAppFragment;
    }

    /* renamed from: w9 */
    private void m88596w9(boolean isMicroInviteCodeShow) {
        if (isMicroInviteCodeShow) {
            this.f82031e.getRightAction().setVisibility(8);
            this.f82031e.getRightAction2().setActionText(getString(C8207R.string.string_home_toolbar_hide));
            this.f82031e.getRightAction2().setTextSize(1, 15.0f);
            this.f82031e.getRightAction2().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f82031e.getRightAction2().setCompoundDrawablePadding((int) C6514d.m23592a(getContext(), 0.0f));
            return;
        }
        this.f82031e.getRightAction().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_main_micro_search, 0);
        this.f82031e.getRightAction().setVisibility(8);
        this.f82031e.getRightAction2().setActionText("");
        this.f82031e.getRightAction2().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.home_menu_left, 0);
        this.f82031e.getRightAction2().setVisibility(8);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f82031e = cToolbar;
        cToolbar.setOnActionClickListener(this.f82038l);
        m88594t9();
    }

    /* renamed from: s9 */
    public final WebViewerParams m88597s9(InviteCode inviteCode) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(f82029o);
        webViewerParams.setUseClientTool(0);
        webViewerParams.setCanPull(true);
        if (inviteCode != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put(InviteCodeManager.f81663c, C41243d.m166798a().m107913D(inviteCode));
            webViewerParams.setPostFields(map);
        }
        return webViewerParams;
    }

    /* renamed from: v9 */
    public void m88598v9(boolean isGridApp) {
        this.f82036j = isGridApp;
    }

    /* renamed from: x9 */
    public final void m88599x9() {
        InviteCode inviteCode = this.f82034h;
        this.f82031e.setTitle(inviteCode != null ? inviteCode.getDisplayname() : "");
        this.f82031e.getTitleView().setVisibility(0);
        if (this.f82035i) {
            this.f82031e.getTitleView().setOnClickListener(this.f82037k);
            this.f82031e.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        } else {
            this.f82031e.getTitleView().setOnClickListener(null);
            this.f82031e.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
    }

    /* renamed from: y9 */
    public final void m88600y9() {
        if (!this.f82036j) {
            RecordManagerActivity.m90495i5(getActivity());
            return;
        }
        if (this.f82034h != null) {
            RecordManagerActivity.m90493g5(getActivity(), this.f82034h.getFid() + "", this.f82034h.getDwcode());
        }
    }

    /* renamed from: t9 */
    private void m88594t9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f82034h = (InviteCode) arguments.getParcelable("invite_code");
            this.f82035i = arguments.getBoolean("support_change_invite", false);
        }
        m88596w9(false);
        m88599x9();
        InviteCode inviteCode = this.f82034h;
        if (inviteCode != null && C41679j.m168838e(inviteCode.getDwcode())) {
            this.f82032f = FutureMainPageFragment.m90242M9(FutureMainPageFragment.Params.create(this.f82034h.getDwcode()));
        } else {
            this.f82032f = WebAppViewerFragment.m93488qa(m88597s9(this.f82034h));
        }
        getChildFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f82032f).commitAllowingStateLoss();
        if (this.f82035i) {
            MicroInviteCodeHelper microInviteCodeHelper = new MicroInviteCodeHelper(getActivity());
            this.f82033g = microInviteCodeHelper;
            microInviteCodeHelper.m90366l(this.f82039m);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.layout_home_micro_app, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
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
}
