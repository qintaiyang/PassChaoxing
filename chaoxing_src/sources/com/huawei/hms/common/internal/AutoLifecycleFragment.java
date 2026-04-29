package com.huawei.hms.common.internal;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import com.huawei.hms.api.HuaweiApiClient;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AutoLifecycleFragment extends Fragment {

    /* renamed from: a */
    private final SparseArray<C27292a> f102788a = new SparseArray<>();

    /* renamed from: b */
    private boolean f102789b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.common.internal.AutoLifecycleFragment$a */
    public static class C27292a {

        /* renamed from: a */
        public final HuaweiApiClient f102790a;

        /* renamed from: b */
        protected final int f102791b;

        /* renamed from: a */
        public void m109684a() {
            this.f102790a.disconnect();
        }

        public C27292a(int i11, HuaweiApiClient huaweiApiClient) {
            this.f102790a = huaweiApiClient;
            this.f102791b = i11;
        }
    }

    public static AutoLifecycleFragment getInstance(Activity activity) {
        Preconditions.checkMainThread("Must be called on the main thread");
        try {
            AutoLifecycleFragment autoLifecycleFragment = (AutoLifecycleFragment) activity.getFragmentManager().findFragmentByTag("HmsAutoLifecycleFrag");
            FragmentManager fragmentManager = activity.getFragmentManager();
            if (autoLifecycleFragment != null) {
                return autoLifecycleFragment;
            }
            AutoLifecycleFragment autoLifecycleFragment2 = new AutoLifecycleFragment();
            fragmentManager.beginTransaction().add(autoLifecycleFragment2, "HmsAutoLifecycleFrag").commitAllowingStateLoss();
            fragmentManager.executePendingTransactions();
            return autoLifecycleFragment2;
        } catch (ClassCastException e11) {
            throw new IllegalStateException("Fragment with tag HmsAutoLifecycleFrag is not a AutoLifecycleFragment", e11);
        }
    }

    public void startAutoMange(int i11, HuaweiApiClient huaweiApiClient) {
        Preconditions.checkNotNull(huaweiApiClient, "HuaweiApiClient instance cannot be null");
        Preconditions.checkState(this.f102788a.indexOfKey(i11) < 0, "Already managing a HuaweiApiClient with this clientId: " + i11);
        this.f102788a.put(i11, new C27292a(i11, huaweiApiClient));
        if (this.f102789b) {
            huaweiApiClient.connect((Activity) null);
        }
    }

    public void stopAutoManage(int i11) {
        C27292a c27292a = this.f102788a.get(i11);
        this.f102788a.remove(i11);
        if (c27292a != null) {
            c27292a.m109684a();
        }
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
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
    public void onStart() {
        super.onStart();
        this.f102789b = true;
        for (int i11 = 0; i11 < this.f102788a.size(); i11++) {
            this.f102788a.valueAt(i11).f102790a.connect((Activity) null);
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f102789b = false;
        for (int i11 = 0; i11 < this.f102788a.size(); i11++) {
            this.f102788a.valueAt(i11).f102790a.disconnect();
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
