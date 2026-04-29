package com.chaoxing.mobile.course.p225ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.android.app.HubFragment;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MyCourseHubFragment extends HubFragment {

    /* renamed from: f */
    public MyCourseFragment f40345f;

    /* renamed from: o9 */
    public static MyCourseHubFragment m45395o9(Bundle args) {
        MyCourseHubFragment myCourseHubFragment = new MyCourseHubFragment();
        myCourseHubFragment.setArguments(args);
        return myCourseHubFragment;
    }

    /* renamed from: n9 */
    public MyCourseFragment m45396n9() {
        return this.f40345f;
    }

    /* renamed from: p9 */
    public void m45397p9(String keyword) {
        this.f40345f.m45339Nb(keyword);
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        MyCourseFragment myCourseFragmentM45266Sa = MyCourseFragment.m45266Sa();
        this.f40345f = myCourseFragmentM45266Sa;
        myCourseFragmentM45266Sa.setArguments(getArguments());
        m22180k9(this.f40345f, false, true);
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
