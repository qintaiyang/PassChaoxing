package com.chaoxing.mobile.group;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.mobile.group.branch.HomeGroupFragment;
import com.fanzhou.widget.FragmentTabHost;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HomeGroupHubFragment extends HubFragment implements FragmentTabHost.InterfaceC26127c {

    /* renamed from: f */
    public HomeGroupFragment f46534f;

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: L5 */
    public void mo36086L5() {
        HomeGroupFragment homeGroupFragment = this.f46534f;
        if (homeGroupFragment == null || !homeGroupFragment.isAdded()) {
            return;
        }
        this.f46534f.m53328ya(true);
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: h8 */
    public void mo36123h8() {
        HomeGroupFragment homeGroupFragment = this.f46534f;
        if (homeGroupFragment == null || !homeGroupFragment.isAdded()) {
            return;
        }
        this.f46534f.m53328ya(false);
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        HomeGroupFragment homeGroupFragmentM53306va = HomeGroupFragment.m53306va();
        this.f46534f = homeGroupFragmentM53306va;
        m22180k9(homeGroupFragmentM53306va, false, true);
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
