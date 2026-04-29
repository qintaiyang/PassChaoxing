package com.chaoxing.mobile.group.branch;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MainTopicBaseFragment extends BaseFragment {

    /* renamed from: e */
    public boolean f47472e;

    /* renamed from: f */
    public boolean f47473f;

    /* renamed from: l9 */
    public void m53340l9(boolean dataLoaded) {
        this.f47473f = dataLoaded;
    }

    /* renamed from: k9 */
    public void m53339k9() {
        if (getUserVisibleHint() && this.f47472e && !this.f47473f) {
            mo53338j9();
            this.f47473f = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f47472e = false;
        this.f47473f = false;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.f47472e = true;
        m53339k9();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        m53339k9();
    }

    /* renamed from: j9 */
    public void mo53338j9() {
    }
}
