package com.chaoxing.android.app;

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
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayDeque;
import java.util.Iterator;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class HubFragment extends BaseFragment implements InterfaceC32467c {

    /* renamed from: e */
    public boolean f18916e;

    /* renamed from: j9 */
    public void m22179j9(@NonNull Fragment fragment) {
        m22180k9(fragment, true, true);
    }

    /* renamed from: l9 */
    public void m22181l9(Fragment previousFragment) {
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        arrayDeque2.add(previousFragment);
        while (arrayDeque2.size() > 0) {
            Fragment fragment = (Fragment) arrayDeque2.poll();
            if (fragment != null && fragment.isAdded() && !fragment.isRemoving()) {
                arrayDeque.add(fragment);
                for (Fragment fragment2 : fragment.getChildFragmentManager().getFragments()) {
                    if (fragment2 != null && fragment2.isAdded() && !fragment2.isRemoving()) {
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

    /* renamed from: m9 */
    public void m22182m9(Fragment previousFragment) {
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        arrayDeque2.add(previousFragment);
        while (arrayDeque2.size() > 0) {
            Fragment fragment = (Fragment) arrayDeque2.poll();
            if (fragment != null && fragment.isAdded() && !fragment.isRemoving()) {
                arrayDeque.add(fragment);
                for (Fragment fragment2 : fragment.getChildFragmentManager().getFragments()) {
                    if (fragment2 != null && fragment2.isAdded() && !fragment2.isRemoving()) {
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

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        boolean z11 = this.f18916e;
        this.f18916e = false;
        if (!hasPrevious()) {
            return false;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        ActivityResultCaller activityResultCallerFindFragmentByTag = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
        if ((activityResultCallerFindFragmentByTag instanceof InterfaceC32467c) && ((InterfaceC32467c) activityResultCallerFindFragmentByTag).onBackPressed()) {
            return true;
        }
        boolean zPopBackStackImmediate = childFragmentManager.popBackStackImmediate();
        if (zPopBackStackImmediate && !z11 && childFragmentManager.getBackStackEntryCount() > 0) {
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
            if (activityResultCallerFindFragmentByTag != null) {
                m22182m9(fragmentFindFragmentByTag);
            }
        }
        return zPopBackStackImmediate;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        if (isAdded() && getChildFragmentManager().getBackStackEntryCount() > 1) {
            return true;
        }
        return false;
    }

    /* renamed from: k9 */
    public void m22180k9(@NonNull Fragment fragment, boolean enterAnimate, boolean popExitAnimate) {
        int i11;
        int i12;
        if (!isAdded()) {
            return;
        }
        boolean z11 = this.f18916e;
        this.f18916e = false;
        if (!z11 && getChildFragmentManager().getBackStackEntryCount() > 0) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(childFragmentManager.getBackStackEntryCount() - 1).getName());
            if (fragmentFindFragmentByTag != null) {
                m22181l9(fragmentFindFragmentByTag);
            }
        }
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
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            this.f18916e = savedInstanceState.getBoolean("saveInstanceState");
        }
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
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("saveInstanceState", true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
