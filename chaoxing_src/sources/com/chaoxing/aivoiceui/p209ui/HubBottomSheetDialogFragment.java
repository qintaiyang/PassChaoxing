package com.chaoxing.aivoiceui.p209ui;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.chaoxing.aivoiceui.C5947R;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayDeque;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class HubBottomSheetDialogFragment extends BottomSheetDialogFragment {

    /* renamed from: d */
    public boolean f17731d;

    /* renamed from: i9 */
    public void m20571i9(@NonNull Fragment fragment) {
        m20572j9(fragment, true, true);
    }

    /* renamed from: o9 */
    public abstract int mo20561o9();

    /* renamed from: l9 */
    public void m20574l9(Fragment fragment) {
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
    public void m20575m9(Fragment fragment) {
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
    public final <T extends Fragment> int m20576n9(FragmentManager fragmentManager, int i11, Class<T> cls) {
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            if (cls.isInstance(fragmentManager.findFragmentByTag(fragmentManager.getBackStackEntryAt(i12).getName()))) {
                return i12;
            }
        }
        return -1;
    }

    public boolean onBackPressed() {
        boolean z11 = this.f17731d;
        this.f17731d = false;
        if (!hasPrevious()) {
            return false;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
        if ((fragmentFindFragmentByTag instanceof HubBottomSheetDialogFragment) && ((HubBottomSheetDialogFragment) fragmentFindFragmentByTag).onBackPressed()) {
            return true;
        }
        boolean zPopBackStackImmediate = childFragmentManager.popBackStackImmediate();
        if (zPopBackStackImmediate && !z11) {
            if (childFragmentManager.getBackStackEntryCount() > 0) {
                Fragment fragmentFindFragmentByTag2 = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
                if (fragmentFindFragmentByTag != null) {
                    m20575m9(fragmentFindFragmentByTag2);
                    return zPopBackStackImmediate;
                }
            } else {
                mo20562p9(true);
            }
        }
        return zPopBackStackImmediate;
    }

    public boolean hasPrevious() {
        if (isAdded() && getChildFragmentManager().getBackStackEntryCount() >= 1) {
            return true;
        }
        return false;
    }

    /* renamed from: j9 */
    public void m20572j9(@NonNull Fragment fragment, boolean z11, boolean z12) {
        int i11;
        int i12;
        if (!isAdded()) {
            return;
        }
        boolean z13 = this.f17731d;
        this.f17731d = false;
        if (!z13 && getChildFragmentManager().getBackStackEntryCount() > 0) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
            if (fragmentFindFragmentByTag != null) {
                m20574l9(fragmentFindFragmentByTag);
            }
        }
        mo20562p9(false);
        String name = fragment.getClass().getName();
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        if (z11) {
            i11 = C5947R.anim.cxai_fragment_open_enter;
        } else {
            i11 = C5947R.anim.cxai_empty;
        }
        int i13 = C5947R.anim.cxai_empty;
        if (z12) {
            i12 = C5947R.anim.cxai_fragment_close_exit;
        } else {
            i12 = i13;
        }
        fragmentTransactionBeginTransaction.setCustomAnimations(i11, i13, i13, i12).add(mo20561o9(), fragment, name).addToBackStack(name).commitAllowingStateLoss();
    }

    /* renamed from: k9 */
    public <T extends Fragment> boolean m20573k9(Class<T> cls) {
        if (!isAdded()) {
            return false;
        }
        boolean z11 = this.f17731d;
        this.f17731d = false;
        FragmentManager childFragmentManager = getChildFragmentManager();
        int backStackEntryCount = childFragmentManager.getBackStackEntryCount();
        int iM20576n9 = m20576n9(childFragmentManager, backStackEntryCount, cls);
        boolean zPopBackStackImmediate = true;
        for (int i11 = backStackEntryCount - 1; i11 > iM20576n9; i11--) {
            zPopBackStackImmediate &= childFragmentManager.popBackStackImmediate();
        }
        if (!zPopBackStackImmediate || z11) {
            return false;
        }
        int backStackEntryCount2 = childFragmentManager.getBackStackEntryCount();
        if (backStackEntryCount2 > 0) {
            m20575m9(childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(backStackEntryCount2 - 1).getName()));
            return zPopBackStackImmediate;
        }
        mo20562p9(true);
        return zPopBackStackImmediate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f17731d = bundle.getBoolean("saveInstanceState");
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("saveInstanceState", true);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    /* renamed from: p9 */
    public void mo20562p9(boolean z11) {
    }
}
