package com.chaoxing.mobile.webapp.p260ui;

import android.os.Bundle;
import android.view.ViewGroup;
import com.chaoxing.download.C6857d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.webapp.C23296s;
import com.chaoxing.mobile.webapp.WebViewerParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebAppCommonViewerFragment extends WebAppViewerFragment {

    /* renamed from: f1 */
    public String f85991f1 = WebAppCommonViewerFragment.class.getSimpleName();

    /* renamed from: qa */
    public static WebAppViewerFragment m93434qa(WebViewerParams webViewerParams) {
        WebAppCommonViewerFragment webAppCommonViewerFragment = new WebAppCommonViewerFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        webAppCommonViewerFragment.setArguments(bundle);
        return webAppCommonViewerFragment;
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: la */
    public boolean mo93435la() {
        return !this.f86074u.m93332d();
    }

    /* renamed from: mb */
    public void m93436mb() {
        if (this.f86074u.m93332d()) {
            m93437nb(C8207R.string.tab_home);
        } else {
            m93437nb(C8207R.string.back);
        }
    }

    /* renamed from: nb */
    public void m93437nb(int resId) {
        this.f86064k.getLeftWebAction().setActionText(resId);
        this.f86064k.getLeftWebAction().setVisibility(0);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        ViewGroup viewGroup;
        if (this.f86038E) {
            return true;
        }
        if (getView() != null && (viewGroup = (ViewGroup) getView().findViewById(C8207R.id.web_view_fragment_options_panel)) != null) {
            viewGroup.setVisibility(8);
        }
        String str = WebAppViewerFragment.f86033e1;
        if (str != null) {
            C6857d.m25087g(str);
            WebAppViewerFragment.f86033e1 = null;
        }
        if (this.f86074u.m93330b()) {
            WebViewerParams webViewerParams = this.f86070q;
            if (webViewerParams == null || webViewerParams.getPostFields() == null) {
                this.f86074u.m93329a();
            } else {
                m93513La();
            }
        } else if (getActivity() instanceof MainTabActivity) {
            getActivity().onBackPressed();
        } else if (!this.f86038E) {
            getActivity().finish();
            return true;
        }
        if (isAdded()) {
            if (this.f86074u.m93332d()) {
                m93555fb(false);
            } else {
                m93555fb(true);
            }
        }
        m93572sa();
        return true;
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f86074u = new C23296s(this.f86071r);
        this.f86064k.setVisibility(0);
    }
}
