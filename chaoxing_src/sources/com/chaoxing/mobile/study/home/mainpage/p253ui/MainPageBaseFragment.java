package com.chaoxing.mobile.study.home.mainpage.p253ui;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageBaseFragment extends BaseFragment {

    /* renamed from: e */
    public boolean f82043e;

    /* renamed from: f */
    public boolean f82044f;

    /* renamed from: g */
    public boolean f82045g;

    /* renamed from: h */
    public boolean f82046h;

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        this.f82045g = true;
        super.onStart();
        m88604j9(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        this.f82045g = false;
        super.onStop();
        m88604j9(false);
    }

    /* renamed from: j9 */
    private void m88604j9(boolean isVisible) {
        boolean z11 = isVisible && this.f82043e && this.f82045g && getUserVisibleHint();
        if (this.f82046h != z11) {
            this.f82046h = z11;
            mo88608o9(z11);
        }
    }

    /* renamed from: k9 */
    public boolean m88605k9() {
        return this.f82044f;
    }

    /* renamed from: l9 */
    public boolean m88606l9() {
        return this.f82046h;
    }

    /* renamed from: r9 */
    public void m88611r9(boolean dataLoaded) {
        this.f82044f = dataLoaded;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f82043e = true;
        m88609p9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f82043e = false;
        this.f82044f = false;
    }

    /* renamed from: p9 */
    public void m88609p9() {
        if (getUserVisibleHint() && this.f82043e && !this.f82044f) {
            mo67968m9();
            this.f82044f = true;
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        m88604j9(isVisibleToUser);
        m88609p9();
    }

    /* renamed from: o9 */
    public void mo88608o9(boolean isVisible) {
    }

    /* renamed from: m9 */
    public void mo67968m9() {
    }

    /* renamed from: n9 */
    public void mo88607n9() {
    }

    /* renamed from: q9 */
    public void mo88610q9() {
    }
}
