package com.chaoxing.library.lifecycle;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ResumedLifecycleOwner implements LifecycleOwner {

    /* renamed from: a */
    public LifecycleRegistry f26556a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.lifecycle.ResumedLifecycleOwner$a */
    public class C8165a extends LifecycleRegistry {
        public C8165a(LifecycleOwner provider) {
            super(provider);
        }

        @Override // androidx.lifecycle.LifecycleRegistry
        public void markState(@NonNull Lifecycle.State state) {
            if (state == Lifecycle.State.RESUMED) {
                super.markState(state);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.lifecycle.ResumedLifecycleOwner$b */
    public static class C8166b {

        /* renamed from: a */
        public static final ResumedLifecycleOwner f26558a = new ResumedLifecycleOwner(null);
    }

    public /* synthetic */ ResumedLifecycleOwner(C8165a c8165a) {
        this();
    }

    private ResumedLifecycleOwner() {
        C8165a c8165a = new C8165a(this);
        this.f26556a = c8165a;
        c8165a.markState(Lifecycle.State.RESUMED);
    }

    /* renamed from: a */
    public static ResumedLifecycleOwner m31319a() {
        return C8166b.f26558a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f26556a;
    }
}
