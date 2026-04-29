package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class LifecycleLifecycle implements InterfaceC5558l, LifecycleObserver {

    /* renamed from: a */
    @NonNull
    public final Set<InterfaceC5559m> f16357a = new HashSet();

    /* renamed from: b */
    @NonNull
    public final Lifecycle f16358b;

    @Override // com.bumptech.glide.manager.InterfaceC5558l
    /* renamed from: a */
    public void mo18136a(@NonNull InterfaceC5559m interfaceC5559m) {
        this.f16357a.remove(interfaceC5559m);
    }

    @Override // com.bumptech.glide.manager.InterfaceC5558l
    /* renamed from: b */
    public void mo18137b(@NonNull InterfaceC5559m interfaceC5559m) {
        this.f16357a.add(interfaceC5559m);
        if (this.f16358b.getCurrentState() == Lifecycle.State.DESTROYED) {
            interfaceC5559m.onDestroy();
        } else if (this.f16358b.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            interfaceC5559m.onStart();
        } else {
            interfaceC5559m.onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = C3116n.m5094k(this.f16357a).iterator();
        while (it.hasNext()) {
            ((InterfaceC5559m) it.next()).onDestroy();
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = C3116n.m5094k(this.f16357a).iterator();
        while (it.hasNext()) {
            ((InterfaceC5559m) it.next()).onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = C3116n.m5094k(this.f16357a).iterator();
        while (it.hasNext()) {
            ((InterfaceC5559m) it.next()).onStop();
        }
    }

    public LifecycleLifecycle(Lifecycle lifecycle) {
        this.f16358b = lifecycle;
        lifecycle.addObserver(this);
    }
}
