package com.chaoxing.mobile.resource.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.HubFragment;
import com.fanzhou.widget.FragmentTabHost;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HomeHubFragment extends HubFragment implements FragmentTabHost.InterfaceC26127c {

    /* renamed from: f */
    public HomeFragment f77705f;

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: L5 */
    public void mo36086L5() {
        HomeFragment homeFragment = this.f77705f;
        if (homeFragment == null || !homeFragment.isAdded()) {
            return;
        }
        this.f77705f.m83568K9(true);
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: h8 */
    public void mo36123h8() {
        HomeFragment homeFragment = this.f77705f;
        if (homeFragment == null || !homeFragment.isAdded()) {
            return;
        }
        this.f77705f.m83568K9(false);
    }

    /* renamed from: n9 */
    public HomeFragment m83592n9() {
        return this.f77705f;
    }

    /* renamed from: o9 */
    public boolean m83593o9() {
        if (isAdded() && getChildFragmentManager().getBackStackEntryCount() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        HomeFragment homeFragmentM83542I9 = HomeFragment.m83542I9();
        this.f77705f = homeFragmentM83542I9;
        m22180k9(homeFragmentM83542I9, false, true);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
