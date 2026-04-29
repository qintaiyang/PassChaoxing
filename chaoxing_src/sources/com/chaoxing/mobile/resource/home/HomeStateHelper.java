package com.chaoxing.mobile.resource.home;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HomeStateHelper implements LifecycleOwner {

    /* renamed from: a */
    public LifecycleRegistry f77855a;

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f77855a;
    }

    public HomeStateHelper() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f77855a = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.INITIALIZED);
    }

    /* renamed from: a */
    public void m83664a() {
        try {
            Lifecycle.State currentState = getLifecycle().getCurrentState();
            Lifecycle.State state = Lifecycle.State.DESTROYED;
            if (currentState != state) {
                this.f77855a.markState(state);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public boolean m83665b() {
        if (getLifecycle().getCurrentState() == Lifecycle.State.INITIALIZED) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public boolean m83666c() {
        if (getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public void m83667d() {
        Lifecycle.State currentState = getLifecycle().getCurrentState();
        Lifecycle.State state = Lifecycle.State.CREATED;
        if (currentState != state) {
            this.f77855a.markState(state);
        }
    }

    /* renamed from: e */
    public void m83668e() {
        Lifecycle.State currentState = getLifecycle().getCurrentState();
        Lifecycle.State state = Lifecycle.State.RESUMED;
        if (currentState != state) {
            this.f77855a.markState(state);
        }
    }
}
