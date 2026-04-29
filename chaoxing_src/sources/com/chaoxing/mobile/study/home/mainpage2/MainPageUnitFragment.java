package com.chaoxing.mobile.study.home.mainpage2;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import p1128yn.C41679j;
import p923rj.C39577e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageUnitFragment extends MainPageBaseFragment {

    /* renamed from: i */
    public WebAppViewerFragment f82547i;

    /* renamed from: j */
    public FutureMainPageFragment f82548j;

    /* renamed from: k */
    public boolean f82549k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageUnitFragment$a */
    public class C22391a implements InterfaceC40499d<List<InviteCode>> {
        public C22391a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<InviteCode> codeList) {
            if (codeList == null || codeList.isEmpty()) {
                return;
            }
            InviteCode inviteCodeM89261w9 = MainPageUnitFragment.this.m89261w9(codeList);
            if (inviteCodeM89261w9 == null) {
                inviteCodeM89261w9 = codeList.get(0);
            }
            if (inviteCodeM89261w9 != null) {
                MainPageUnitFragment.this.f82549k = true;
                if (C41679j.m168838e(inviteCodeM89261w9.getDwcode())) {
                    MainPageUnitFragment.this.m89262x9(inviteCodeM89261w9);
                } else {
                    MainPageUnitFragment.this.m89263y9(inviteCodeM89261w9);
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* renamed from: z9 */
    public static MainPageUnitFragment m89260z9() {
        return new MainPageUnitFragment();
    }

    @Subscribe
    public void onReceiveMainTabChangeEvent(C39577e event) {
        WebAppViewerFragment webAppViewerFragment;
        if (event != null && isAdded() && m88606l9() && (webAppViewerFragment = this.f82547i) != null && webAppViewerFragment.isAdded()) {
            try {
                int i11 = event.f143625a;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("index", i11);
                this.f82547i.m93507Ha("CLIENT_MAIN_TAB_INDEX_CHANGED", jSONObject.toString());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: x9 */
    public final void m89262x9(InviteCode code) {
        FutureMainPageFragment futureMainPageFragment = this.f82548j;
        if (futureMainPageFragment != null && futureMainPageFragment.isAdded()) {
            getChildFragmentManager().beginTransaction().remove(this.f82548j).commitAllowingStateLoss();
            this.f82548j = null;
        }
        this.f82548j = FutureMainPageFragment.m90242M9(FutureMainPageFragment.Params.create(code.getDwcode()));
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_main_unit, this.f82548j).commitAllowingStateLoss();
    }

    /* renamed from: y9 */
    public final void m89263y9(InviteCode code) {
        WebAppViewerFragment webAppViewerFragment = this.f82547i;
        if (webAppViewerFragment != null && webAppViewerFragment.isAdded()) {
            getChildFragmentManager().beginTransaction().remove(this.f82547i).commitAllowingStateLoss();
            this.f82547i = null;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(code.getWeburl());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setCanPull(true);
        this.f82547i = WebAppViewerFragment.m93488qa(webViewerParams);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_main_unit, this.f82547i).commitAllowingStateLoss();
    }

    /* renamed from: s9 */
    public static /* synthetic */ List m89256s9(Context context) {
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

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        final Application applicationM30979m = C8104e.m30969l().m30979m();
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.study.home.mainpage2.o
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return MainPageUnitFragment.m89256s9(applicationM30979m);
            }
        }).mo31204a(this, new C22391a());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_unit, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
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

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    /* renamed from: w9 */
    public final InviteCode m89261w9(List<InviteCode> codeList) {
        for (InviteCode inviteCode : codeList) {
            if (inviteCode != null && inviteCode.getIsActive() == 1) {
                return inviteCode;
            }
        }
        return null;
    }
}
