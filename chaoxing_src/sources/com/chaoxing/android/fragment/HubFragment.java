package com.chaoxing.android.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.library.C8096R;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayDeque;
import java.util.Iterator;
import p914r9.InterfaceC39493a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class HubFragment extends Fragment implements InterfaceC39493a {
    /* renamed from: i9 */
    public void m22846i9(@NonNull Fragment fragment) {
        m22847j9(fragment, true, true);
    }

    /* renamed from: k9 */
    public void m22848k9(Fragment previousFragment) {
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        arrayDeque2.add(previousFragment);
        while (arrayDeque2.size() > 0) {
            Fragment fragment = (Fragment) arrayDeque2.poll();
            if (fragment != null && fragment.isAdded()) {
                arrayDeque.add(fragment);
                for (Fragment fragment2 : fragment.getChildFragmentManager().getFragments()) {
                    if (fragment2 != null && fragment2.isAdded()) {
                        arrayDeque2.add(fragment2);
                    }
                }
            }
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((Fragment) it.next()).onPause();
        }
    }

    /* renamed from: l9 */
    public void m22849l9(Fragment previousFragment) {
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        arrayDeque2.add(previousFragment);
        while (arrayDeque2.size() > 0) {
            Fragment fragment = (Fragment) arrayDeque2.poll();
            if (fragment != null && fragment.isAdded()) {
                arrayDeque.add(fragment);
                for (Fragment fragment2 : fragment.getChildFragmentManager().getFragments()) {
                    if (fragment2 != null && fragment2.isAdded()) {
                        arrayDeque2.add(fragment2);
                    }
                }
            }
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((Fragment) it.next()).onResume();
        }
    }

    @Override // p914r9.InterfaceC39493a
    public boolean hasPrevious() {
        if (isAdded() && getChildFragmentManager().getBackStackEntryCount() > 1) {
            return true;
        }
        return false;
    }

    /* renamed from: j9 */
    public void m22847j9(@NonNull Fragment fragment, boolean enterAnimate, boolean popExitAnimate) {
        int i11;
        int i12;
        if (isAdded()) {
            String name = fragment.getClass().getName();
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            if (enterAnimate) {
                i11 = C6447R.anim.cx_fragment_open_enter;
            } else {
                i11 = C6447R.anim.cx_empty;
            }
            int i13 = C6447R.anim.cx_empty;
            if (popExitAnimate) {
                i12 = C6447R.anim.cx_fragment_close_exit;
            } else {
                i12 = i13;
            }
            fragmentTransactionBeginTransaction.setCustomAnimations(i11, i13, i13, i12).add(C8096R.id.fragment_host, fragment, name).addToBackStack(name).commitAllowingStateLoss();
            if (getChildFragmentManager().getBackStackEntryCount() > 0) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
                if (fragmentFindFragmentByTag != null) {
                    m22848k9(fragmentFindFragmentByTag);
                }
            }
        }
    }

    @Override // p914r9.InterfaceC39493a
    public boolean onBackPressed() {
        if (hasPrevious()) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            ActivityResultCaller activityResultCallerFindFragmentByTag = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
            if ((activityResultCallerFindFragmentByTag instanceof InterfaceC39493a) && ((InterfaceC39493a) activityResultCallerFindFragmentByTag).onBackPressed()) {
                return true;
            }
            boolean zPopBackStackImmediate = childFragmentManager.popBackStackImmediate();
            if (zPopBackStackImmediate && childFragmentManager.getBackStackEntryCount() > 0) {
                Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
                if (activityResultCallerFindFragmentByTag != null) {
                    m22849l9(fragmentFindFragmentByTag);
                }
            }
            return zPopBackStackImmediate;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8096R.layout.cx_android_fragment_hub, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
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

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
