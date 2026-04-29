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
public class MainPageVideoWebFragment extends MainPageBaseFragment {

    /* renamed from: j */
    public static final String f82551j = "https://lcyd.chaoxing.com/res/know/app/video/index.html";

    /* renamed from: i */
    public WebAppViewerFragment f82552i;

    /* renamed from: s9 */
    public static MainPageVideoWebFragment m89265s9() {
        return new MainPageVideoWebFragment();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(f82551j);
        webViewerParams.setUseClientTool(0);
        this.f82552i = WebAppViewerFragment.m93488qa(webViewerParams);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_container, this.f82552i).commitAllowingStateLoss();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: q9 */
    public void mo88610q9() {
        WebAppViewerFragment webAppViewerFragment = this.f82552i;
        if (webAppViewerFragment == null || !webAppViewerFragment.isAdded()) {
            return;
        }
        this.f82552i.m93577wa(1);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_video_web, container, false);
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
