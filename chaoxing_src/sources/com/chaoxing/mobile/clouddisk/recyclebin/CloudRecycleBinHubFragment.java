package com.chaoxing.mobile.clouddisk.recyclebin;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.HubFragment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudRecycleBinHubFragment extends HubFragment {
    /* renamed from: n9 */
    public static CloudRecycleBinHubFragment m39595n9(Bundle args) {
        CloudRecycleBinHubFragment cloudRecycleBinHubFragment = new CloudRecycleBinHubFragment();
        cloudRecycleBinHubFragment.setArguments(args);
        return cloudRecycleBinHubFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        m22180k9(CloudRecyclerBinFragment.m39612v9(getArguments()), false, false);
    }
}
