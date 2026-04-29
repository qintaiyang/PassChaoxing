package com.huawei.hmf.tasks.p304a;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.huawei.hmf.tasks.ExecuteResult;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

@NBSInstrumented
/* renamed from: com.huawei.hmf.tasks.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class FragmentC27233g extends Fragment {

    /* renamed from: b */
    private static final WeakHashMap<Activity, WeakReference<FragmentC27233g>> f102490b = new WeakHashMap<>();

    /* renamed from: a */
    private final List<WeakReference<ExecuteResult<?>>> f102491a = new ArrayList();

    /* renamed from: a */
    private static FragmentC27233g m109386a(Activity activity) {
        WeakHashMap<Activity, WeakReference<FragmentC27233g>> weakHashMap = f102490b;
        WeakReference<FragmentC27233g> weakReference = weakHashMap.get(activity);
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get();
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        FragmentC27233g fragmentC27233gM109387a = null;
        try {
            FragmentC27233g fragmentC27233g = (FragmentC27233g) fragmentManager.findFragmentByTag("com.huawei.hmf.tasks.lifecycle_fragment_tag");
            if (fragmentC27233g == null) {
                try {
                    fragmentC27233gM109387a = m109387a(fragmentManager);
                } catch (ClassCastException e11) {
                    e = e11;
                    fragmentC27233gM109387a = fragmentC27233g;
                    Log.e("LifecycleCallbackFrg", "found LifecycleCallbackFragment but the type do not match. " + e.getMessage());
                    return fragmentC27233gM109387a;
                }
            } else {
                fragmentC27233gM109387a = fragmentC27233g;
            }
            weakHashMap.put(activity, new WeakReference<>(fragmentC27233gM109387a));
            return fragmentC27233gM109387a;
        } catch (ClassCastException e12) {
            e = e12;
        }
    }

    /* renamed from: a */
    private static FragmentC27233g m109387a(FragmentManager fragmentManager) {
        FragmentC27233g fragmentC27233g;
        FragmentC27233g fragmentC27233g2 = null;
        try {
            fragmentC27233g = new FragmentC27233g();
        } catch (Exception e11) {
            e = e11;
        }
        try {
            fragmentManager.beginTransaction().add(fragmentC27233g, "com.huawei.hmf.tasks.lifecycle_fragment_tag").commitAllowingStateLoss();
            return fragmentC27233g;
        } catch (Exception e12) {
            e = e12;
            fragmentC27233g2 = fragmentC27233g;
            Log.e("LifecycleCallbackFrg", "create fragment failed." + e.getMessage());
            return fragmentC27233g2;
        }
    }

    /* renamed from: a */
    public static void m109388a(Activity activity, ExecuteResult executeResult) {
        FragmentC27233g fragmentC27233gM109386a = m109386a(activity);
        if (fragmentC27233gM109386a != null) {
            synchronized (fragmentC27233gM109386a.f102491a) {
                fragmentC27233gM109386a.f102491a.add(new WeakReference<>(executeResult));
            }
        }
    }

    @Override // android.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // android.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        synchronized (this.f102491a) {
            try {
                Iterator<WeakReference<ExecuteResult<?>>> it = this.f102491a.iterator();
                while (it.hasNext()) {
                    ExecuteResult<?> executeResult = it.next().get();
                    if (executeResult != null) {
                        executeResult.cancel();
                    }
                }
                this.f102491a.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // android.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
