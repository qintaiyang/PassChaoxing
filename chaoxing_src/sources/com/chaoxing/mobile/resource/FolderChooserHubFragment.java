package com.chaoxing.mobile.resource;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.HubFragment;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FolderChooserHubFragment extends HubFragment {
    /* renamed from: n9 */
    public static FolderChooserHubFragment m82326n9(Bundle args) {
        FolderChooserHubFragment folderChooserHubFragment = new FolderChooserHubFragment();
        folderChooserHubFragment.setArguments(args);
        return folderChooserHubFragment;
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        m22180k9(FolderChooserFragment.m82317s9(getArguments()), false, true);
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
