package com.chaoxing.mobile.study.home.mainpage2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageFindFragment extends MainPageBaseFragment {

    /* renamed from: j */
    public static final String f82464j = "https://home-yd.chaoxing.com/home/getcxHomePage?incode=cx&v=1";

    /* renamed from: i */
    public WebAppViewerFragment f82465i;

    /* renamed from: s9 */
    public static MainPageFindFragment m89130s9() {
        return new MainPageFindFragment();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(f82464j);
        webViewerParams.setUseClientTool(0);
        webViewerParams.setCanPull(false);
        this.f82465i = WebAppViewerFragment.m93488qa(webViewerParams);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_container, this.f82465i).commitAllowingStateLoss();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: q9 */
    public void mo88610q9() {
        WebAppViewerFragment webAppViewerFragment = this.f82465i;
        if (webAppViewerFragment == null || !webAppViewerFragment.isAdded()) {
            return;
        }
        this.f82465i.m93577wa(1);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_find_web, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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
}
