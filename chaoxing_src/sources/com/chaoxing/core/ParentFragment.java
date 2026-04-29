package com.chaoxing.core;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.chaoxing.core.ChildFragment;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class ParentFragment extends DefaultFragment implements ChildFragment.InterfaceC6755a {

    /* renamed from: g */
    public View f20932g;

    @Override // com.chaoxing.core.ChildFragment.InterfaceC6755a
    /* renamed from: i7 */
    public void mo24543i7(Fragment fragment) {
        mo24542Q4(fragment, true);
    }

    /* renamed from: y9 */
    public abstract void mo24562y9();

    /* renamed from: z9 */
    public void m24563z9(Fragment fragment) {
        mo24542Q4(fragment, false);
    }

    /* renamed from: A9 */
    public void mo24558A9(Fragment fragment, int containerViewId, boolean addToBackStack) {
        if (this.f20928d.isDestroyed() || this.f20928d.isFinishing()) {
            return;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (fragment instanceof ChildFragment) {
            ((ChildFragment) fragment).m24541z9(this);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(containerViewId, fragment, fragment.getClass().getName());
        if (addToBackStack) {
            fragmentTransactionBeginTransaction.addToBackStack(fragment.getClass().getName());
        }
        try {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.core.ChildFragment.InterfaceC6755a
    /* renamed from: Q4 */
    public void mo24542Q4(Fragment fragment, boolean addToBackStack) {
        mo24558A9(fragment, C25727R.id.parent_fragment, addToBackStack);
    }

    /* renamed from: w9 */
    public void m24560w9(Fragment fragment) {
        m24561x9(fragment, C25727R.id.parent_fragment);
    }

    @Override // com.chaoxing.core.DefaultFragment
    /* renamed from: i9 */
    public boolean mo24544i9() {
        if (getChildFragmentManager().getBackStackEntryCount() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (childFragmentManager.getBackStackEntryCount() > 1) {
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
            if ((fragmentFindFragmentByTag instanceof ChildFragment) && !((ChildFragment) fragmentFindFragmentByTag).m24538w9()) {
                return;
            }
        }
        try {
            childFragmentManager.popBackStack();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        List<Fragment> fragments = childFragmentManager.getFragments();
        if (fragments != null) {
            for (Fragment fragment : fragments) {
                if (fragment instanceof ChildFragment) {
                    ((ChildFragment) fragment).mo24540y9();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        if (fragments != null) {
            for (Fragment fragment : fragments) {
                if (fragment != null) {
                    fragment.onActivityResult(requestCode, resultCode, data);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View view = getView();
        if (view == null) {
            view = inflater.inflate(C25727R.layout.parent_fragment, (ViewGroup) null);
            View viewM24555u9 = m24555u9(view, C25727R.id.pbWait);
            this.f20932g = viewM24555u9;
            viewM24555u9.setVisibility(8);
            mo24562y9();
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: v9 */
    public void m24559v9(Fragment parent) {
        getChildFragmentManager().beginTransaction().replace(C25727R.id.parent_fragment, parent, parent.getClass().getName()).commitAllowingStateLoss();
    }

    /* renamed from: x9 */
    public final void m24561x9(Fragment fragment, int containerViewId) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(containerViewId, fragment, fragment.getClass().getName());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
