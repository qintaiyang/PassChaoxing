package com.chaoxing.aivoiceui.p176ui;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.chaoxing.aivoiceui.C5421R;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayDeque;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class HubBottomSheetDialogFragment extends BottomSheetDialogFragment {

    /* renamed from: d */
    public boolean f16004d;

    /* renamed from: i9 */
    public void m17312i9(@NonNull Fragment fragment) {
        m17313j9(fragment, true, true);
    }

    /* renamed from: o9 */
    public abstract int mo17302o9();

    /* renamed from: l9 */
    public void m17315l9(Fragment fragment) {
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        arrayDeque2.add(fragment);
        while (arrayDeque2.size() > 0) {
            Fragment fragment2 = (Fragment) arrayDeque2.poll();
            if (fragment2 != null && fragment2.isAdded() && !fragment2.isRemoving()) {
                arrayDeque.add(fragment2);
                for (Fragment fragment3 : fragment2.getChildFragmentManager().getFragments()) {
                    if (fragment3 != null && fragment3.isAdded() && !fragment3.isRemoving()) {
                        arrayDeque2.add(fragment3);
                    }
                }
            }
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((Fragment) it.next()).onPause();
        }
    }

    /* renamed from: m9 */
    public void m17316m9(Fragment fragment) {
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        arrayDeque2.add(fragment);
        while (arrayDeque2.size() > 0) {
            Fragment fragment2 = (Fragment) arrayDeque2.poll();
            if (fragment2 != null && fragment2.isAdded() && !fragment2.isRemoving()) {
                arrayDeque.add(fragment2);
                for (Fragment fragment3 : fragment2.getChildFragmentManager().getFragments()) {
                    if (fragment3 != null && fragment3.isAdded() && !fragment3.isRemoving()) {
                        arrayDeque2.add(fragment3);
                    }
                }
            }
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((Fragment) it.next()).onResume();
        }
    }

    /* renamed from: n9 */
    public final <T extends Fragment> int m17317n9(FragmentManager fragmentManager, int i9, Class<T> cls) {
        for (int i10 = i9 - 1; i10 >= 0; i10--) {
            if (cls.isInstance(fragmentManager.findFragmentByTag(fragmentManager.getBackStackEntryAt(i10).getName()))) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressed() {
        boolean z9 = this.f16004d;
        this.f16004d = false;
        if (!hasPrevious()) {
            return false;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Object objFindFragmentByTag = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
        if ((objFindFragmentByTag instanceof HubBottomSheetDialogFragment) && ((HubBottomSheetDialogFragment) objFindFragmentByTag).onBackPressed()) {
            return true;
        }
        boolean zPopBackStackImmediate = childFragmentManager.popBackStackImmediate();
        if (zPopBackStackImmediate && !z9) {
            if (childFragmentManager.getBackStackEntryCount() > 0) {
                Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
                if (objFindFragmentByTag != null) {
                    m17316m9(fragmentFindFragmentByTag);
                    return zPopBackStackImmediate;
                }
            } else {
                mo17303p9(true);
            }
        }
        return zPopBackStackImmediate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean hasPrevious() {
        if (isAdded() && getChildFragmentManager().getBackStackEntryCount() >= 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j9 */
    public void m17313j9(@NonNull Fragment fragment, boolean z9, boolean z10) {
        int i9;
        int i10;
        if (!isAdded()) {
            return;
        }
        boolean z11 = this.f16004d;
        this.f16004d = false;
        if (!z11 && getChildFragmentManager().getBackStackEntryCount() > 0) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
            if (fragmentFindFragmentByTag != null) {
                m17315l9(fragmentFindFragmentByTag);
            }
        }
        mo17303p9(false);
        String name = fragment.getClass().getName();
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        if (z9) {
            i9 = C5421R.anim.cxai_fragment_open_enter;
        } else {
            i9 = C5421R.anim.cxai_empty;
        }
        int i11 = C5421R.anim.cxai_empty;
        if (z10) {
            i10 = C5421R.anim.cxai_fragment_close_exit;
        } else {
            i10 = i11;
        }
        fragmentTransactionBeginTransaction.setCustomAnimations(i9, i11, i11, i10).add(mo17302o9(), fragment, name).addToBackStack(name).commitAllowingStateLoss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k9 */
    public <T extends Fragment> boolean m17314k9(Class<T> cls) {
        if (!isAdded()) {
            return false;
        }
        boolean z9 = this.f16004d;
        this.f16004d = false;
        FragmentManager childFragmentManager = getChildFragmentManager();
        int backStackEntryCount = childFragmentManager.getBackStackEntryCount();
        int iM17317n9 = m17317n9(childFragmentManager, backStackEntryCount, cls);
        boolean zPopBackStackImmediate = true;
        for (int i9 = backStackEntryCount - 1; i9 > iM17317n9; i9--) {
            zPopBackStackImmediate &= childFragmentManager.popBackStackImmediate();
        }
        if (!zPopBackStackImmediate || z9) {
            return false;
        }
        int backStackEntryCount2 = childFragmentManager.getBackStackEntryCount();
        if (backStackEntryCount2 > 0) {
            m17316m9(childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(backStackEntryCount2 - 1).getName()));
            return zPopBackStackImmediate;
        }
        mo17303p9(true);
        return zPopBackStackImmediate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        if (bundle != null) {
            this.f16004d = bundle.getBoolean("saveInstanceState");
        }
    }

    @NBSInstrumented
    public void onHiddenChanged(boolean z9) {
        super.onHiddenChanged(z9);
        FragmentTrackHelper.trackOnHiddenChanged(this, z9);
    }

    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onSaveInstanceState(bundle);
        bundle.putBoolean("saveInstanceState", true);
    }

    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @NBSInstrumented
    public void setUserVisibleHint(boolean z9) {
        super.setUserVisibleHint(z9);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z9);
    }

    /* renamed from: p9 */
    public void mo17303p9(boolean z9) {
    }
}
