package com.chaoxing.mobile.webapp.p260ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.download.C6857d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.webapp.C23296s;
import com.chaoxing.mobile.webapp.WebViewerParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebAppGroupSupermaketFragment extends WebAppViewerFragment {

    /* renamed from: h1 */
    public static final String f85992h1 = "com.chaoxing.mobile.webapp.ui.WebAppGroupSupermaketFragment";

    /* renamed from: f1 */
    public C23296s f85993f1;

    /* renamed from: g1 */
    public C23316a f85994g1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppGroupSupermaketFragment$a */
    public class C23316a extends BroadcastReceiver {
        public C23316a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            WebAppGroupSupermaketFragment.this.f86071r.m106556z();
        }
    }

    /* renamed from: qa */
    public static WebAppViewerFragment m93438qa(WebViewerParams webViewerParams) {
        WebAppGroupSupermaketFragment webAppGroupSupermaketFragment = new WebAppGroupSupermaketFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        webAppGroupSupermaketFragment.setArguments(bundle);
        return webAppGroupSupermaketFragment;
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: la */
    public boolean mo93435la() {
        return !this.f85993f1.m93332d();
    }

    /* renamed from: mb */
    public void m93439mb() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f85992h1);
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f85994g1, intentFilter);
    }

    /* renamed from: nb */
    public void m93440nb() {
        if (this.f85993f1.m93332d()) {
            m93441ob(C8207R.string.tab_home);
        } else {
            m93441ob(C8207R.string.back);
        }
    }

    /* renamed from: ob */
    public void m93441ob(int resId) {
        this.f86064k.getLeftWebAction().setActionText(resId);
        this.f86064k.getLeftWebAction().setVisibility(0);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f85993f1 = new C23296s(this.f86071r);
        this.f86064k.setVisibility(8);
        this.f85994g1 = new C23316a();
        m93439mb();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        ViewGroup viewGroup;
        if (getView() != null && (viewGroup = (ViewGroup) getView().findViewById(C8207R.id.web_view_fragment_options_panel)) != null) {
            viewGroup.setVisibility(8);
        }
        String str = WebAppViewerFragment.f86033e1;
        if (str != null) {
            C6857d.m25087g(str);
            WebAppViewerFragment.f86033e1 = null;
        }
        if (!this.f85993f1.m93329a()) {
            if (getActivity() instanceof MainTabActivity) {
                getActivity().onBackPressed();
            } else if (!this.f86038E) {
                getActivity().finish();
            }
        }
        if (isAdded()) {
            if (this.f86074u.m93332d()) {
                m93555fb(false);
            } else {
                m93555fb(true);
            }
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.f85994g1 != null) {
            LocalBroadcastManager.getInstance(this.f86062i).unregisterReceiver(this.f85994g1);
        }
    }
}
