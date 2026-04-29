package com.chaoxing.mobile.resource.home;

import androidx.fragment.app.Fragment;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.core.ParentFragment;
import com.chaoxing.mobile.group.branch.HomeGroupFragment;
import com.fanzhou.widget.FragmentTabHost;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ActiveParentFragment extends ParentFragment implements FragmentTabHost.InterfaceC26127c {
    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: L5 */
    public void mo36086L5() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(HomeGroupFragment.class.getName());
        if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof ChildFragment)) {
            ((ChildFragment) fragmentFindFragmentByTag).mo24540y9();
        }
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: h8 */
    public void mo36123h8() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(HomeGroupFragment.class.getName());
        if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof ChildFragment)) {
            ((ChildFragment) fragmentFindFragmentByTag).m24535C9();
        }
    }

    @Override // com.chaoxing.core.ParentFragment, com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        super.mo24536n9();
    }

    @Override // com.chaoxing.core.ParentFragment
    /* renamed from: y9 */
    public void mo24562y9() {
        mo24542Q4(HomeGroupFragment.m53306va(), false);
    }
}
