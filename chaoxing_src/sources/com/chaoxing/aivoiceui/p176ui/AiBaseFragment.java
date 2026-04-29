package com.chaoxing.aivoiceui.p176ui;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C1520c;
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
    public final Handler f15994d = new LifecycleHandler(this);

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
                    C1520c.m1087a(this, lifecycleOwner2);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onDestroy(@NonNull LifecycleOwner lifecycleOwner2) {
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                    LifecycleHandler.this.removeCallbacksAndMessages(null);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner2) {
                    C1520c.m1089c(this, lifecycleOwner2);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner2) {
                    C1520c.m1090d(this, lifecycleOwner2);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner2) {
                    C1520c.m1091e(this, lifecycleOwner2);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner2) {
                    C1520c.m1092f(this, lifecycleOwner2);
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
        public boolean sendMessageAtTime(@NonNull Message message, long j9) {
            return this.lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED) && super.sendMessageAtTime(message, j9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i9 */
    public <T extends Fragment> T m17287i9(Fragment fragment, Class<T> cls) {
        if (fragment == 0) {
            return null;
        }
        return cls.isAssignableFrom(fragment.getClass()) ? fragment : (T) m17287i9(fragment.getParentFragment(), cls);
    }

    /* renamed from: j9 */
    public Handler m17288j9() {
        return this.f15994d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l9 */
    public AiBottomDialogFragment m17290l9(Fragment fragment) {
        if (fragment == 0) {
            return null;
        }
        return fragment instanceof AiBottomDialogFragment ? (AiBottomDialogFragment) fragment : m17290l9(fragment.getParentFragment());
    }

    /* renamed from: m9 */
    public boolean m17291m9(Configuration configuration) {
        return (configuration.uiMode & 48) == 32;
    }

    /* renamed from: n9 */
    public void m17292n9(BackMode backMode) {
        AiBottomDialogFragment aiBottomDialogFragmentM17290l9;
        if (backMode == BackMode.activity_back) {
            requireActivity().onBackPressed();
        } else {
            if (backMode != BackMode.root_fragment_back || (aiBottomDialogFragmentM17290l9 = m17290l9(getParentFragment())) == null) {
                return;
            }
            aiBottomDialogFragmentM17290l9.onBackPressed();
        }
    }

    /* renamed from: k9 */
    public View m17289k9() {
        AiBottomDialogFragment aiBottomDialogFragmentM17290l9 = m17290l9(getParentFragment());
        if (aiBottomDialogFragmentM17290l9 != null) {
            return aiBottomDialogFragmentM17290l9.m17304s9();
        }
        if (getParentFragment() != null && (getParentFragment().getContext() instanceof Activity)) {
            return ((Activity) getParentFragment().getContext()).getWindow().getDecorView();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z9) {
        super.onHiddenChanged(z9);
        FragmentTrackHelper.trackOnHiddenChanged(this, z9);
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
    public void m17294p9(boolean z9) {
        AiBottomDialogFragment aiBottomDialogFragmentM17290l9 = m17290l9(getParentFragment());
        if (aiBottomDialogFragmentM17290l9 != null) {
            aiBottomDialogFragmentM17290l9.m17308z9(z9);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z9) {
        super.setUserVisibleHint(z9);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z9);
    }

    /* renamed from: o9 */
    public void mo17293o9(boolean z9) {
    }
}
