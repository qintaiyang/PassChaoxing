package com.chaoxing.aivoiceui.p209ui;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C1715c;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiBaseFragment extends Fragment {

    /* renamed from: d */
    public final Handler f17721d = new LifecycleHandler(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum BackMode {
        activity_back,
        root_fragment_back
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class LifecycleHandler extends Handler {
        private final LifecycleOwner lifecycleOwner;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public LifecycleHandler(@NonNull LifecycleOwner lifecycleOwner) {
            this(lifecycleOwner, Looper.getMainLooper());
        }

        public LifecycleHandler(@NonNull LifecycleOwner lifecycleOwner, @NonNull Looper looper) {
            super(looper);
            this.lifecycleOwner = lifecycleOwner;
            lifecycleOwner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.aivoiceui.ui.AiBaseFragment.LifecycleHandler.1
                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner2) {
                    C1715c.m2023a(this, lifecycleOwner2);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onDestroy(@NonNull LifecycleOwner lifecycleOwner2) {
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                    LifecycleHandler.this.removeCallbacksAndMessages(null);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner2) {
                    C1715c.m2025c(this, lifecycleOwner2);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner2) {
                    C1715c.m2026d(this, lifecycleOwner2);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner2) {
                    C1715c.m2027e(this, lifecycleOwner2);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner2) {
                    C1715c.m2028f(this, lifecycleOwner2);
                }
            });
        }

        @Override // android.os.Handler
        public void dispatchMessage(@NonNull Message message) {
            if (this.lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                super.dispatchMessage(message);
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(@NonNull Message message, long j11) {
            return this.lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED) && super.sendMessageAtTime(message, j11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i9 */
    public <T extends Fragment> T m20546i9(Fragment fragment, Class<T> cls) {
        if (fragment == 0) {
            return null;
        }
        return cls.isAssignableFrom(fragment.getClass()) ? fragment : (T) m20546i9(fragment.getParentFragment(), cls);
    }

    /* renamed from: j9 */
    public Handler m20547j9() {
        return this.f17721d;
    }

    /* renamed from: l9 */
    public AiBottomDialogFragment m20549l9(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        return fragment instanceof AiBottomDialogFragment ? (AiBottomDialogFragment) fragment : m20549l9(fragment.getParentFragment());
    }

    /* renamed from: m9 */
    public boolean m20550m9(Configuration configuration) {
        return (configuration.uiMode & 48) == 32;
    }

    /* renamed from: n9 */
    public void m20551n9(BackMode backMode) {
        AiBottomDialogFragment aiBottomDialogFragmentM20549l9;
        if (backMode == BackMode.activity_back) {
            requireActivity().onBackPressed();
        } else {
            if (backMode != BackMode.root_fragment_back || (aiBottomDialogFragmentM20549l9 = m20549l9(getParentFragment())) == null) {
                return;
            }
            aiBottomDialogFragmentM20549l9.onBackPressed();
        }
    }

    /* renamed from: k9 */
    public View m20548k9() {
        AiBottomDialogFragment aiBottomDialogFragmentM20549l9 = m20549l9(getParentFragment());
        if (aiBottomDialogFragmentM20549l9 != null) {
            return aiBottomDialogFragmentM20549l9.m20563s9();
        }
        if (getParentFragment() != null && (getParentFragment().getContext() instanceof Activity)) {
            return ((Activity) getParentFragment().getContext()).getWindow().getDecorView();
        }
        return null;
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
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    /* renamed from: p9 */
    public void m20553p9(boolean z11) {
        AiBottomDialogFragment aiBottomDialogFragmentM20549l9 = m20549l9(getParentFragment());
        if (aiBottomDialogFragmentM20549l9 != null) {
            aiBottomDialogFragmentM20549l9.m20567z9(z11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    /* renamed from: o9 */
    public void mo20552o9(boolean z11) {
    }
}
