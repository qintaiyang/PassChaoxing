package com.chaoxing.mobile.group.p230ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.core.ParentFragment;
import com.chaoxing.mobile.group.branch.GroupListFragment;
import com.fanzhou.widget.FragmentTabHost;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupParentFragment extends ParentFragment implements FragmentTabHost.InterfaceC26127c {

    /* renamed from: h */
    public Fragment f52141h;

    @Override // com.chaoxing.core.ParentFragment
    /* renamed from: A9 */
    public void mo24558A9(Fragment fragment, int containerViewId, boolean addToBackStack) {
        this.f52141h = fragment;
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (fragment instanceof ChildFragment) {
            ((ChildFragment) fragment).m24541z9(this);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(containerViewId, fragment, fragment.getClass().getName());
        if (addToBackStack) {
            fragmentTransactionBeginTransaction.addToBackStack(fragment.getClass().getName());
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // com.chaoxing.core.ParentFragment, com.chaoxing.core.DefaultFragment
    /* renamed from: i9 */
    public boolean mo24544i9() {
        Fragment fragment = this.f52141h;
        return (fragment != null && fragment.isAdded() && DefaultFragment.class.isInstance(this.f52141h)) ? ((DefaultFragment) this.f52141h).mo24544i9() : super.mo24544i9();
    }

    @Override // com.chaoxing.core.ParentFragment, com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        Fragment fragment = this.f52141h;
        if (fragment != null && fragment.isAdded() && DefaultFragment.class.isInstance(this.f52141h)) {
            DefaultFragment defaultFragment = (DefaultFragment) this.f52141h;
            if (defaultFragment.mo24544i9()) {
                defaultFragment.mo24536n9();
                return;
            }
        }
        super.mo24536n9();
    }

    @Override // com.chaoxing.core.ParentFragment
    /* renamed from: y9 */
    public void mo24562y9() {
        Bundle bundle = new Bundle();
        bundle.putInt(GroupListFragment.f47190V0, GroupListFragment.ToolbarStyle.NORMAL.ordinal());
        GroupListFragment groupListFragmentM53005vb = GroupListFragment.m53005vb(bundle);
        this.f52141h = groupListFragmentM53005vb;
        mo24542Q4(groupListFragmentM53005vb, false);
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: L5 */
    public void mo36086L5() {
        for (Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment instanceof ChildFragment) {
                ((ChildFragment) fragment).mo24540y9();
            }
        }
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: h8 */
    public void mo36123h8() {
    }
}
