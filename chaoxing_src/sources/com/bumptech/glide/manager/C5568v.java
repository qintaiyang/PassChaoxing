package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p058c4.C3116n;
import p1144z3.InterfaceC41863p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5568v implements InterfaceC5559m {

    /* renamed from: a */
    public final Set<InterfaceC41863p<?>> f16431a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: a */
    public void m18221a() {
        this.f16431a.clear();
    }

    @NonNull
    /* renamed from: c */
    public List<InterfaceC41863p<?>> m18222c() {
        return C3116n.m5094k(this.f16431a);
    }

    /* renamed from: d */
    public void m18223d(@NonNull InterfaceC41863p<?> interfaceC41863p) {
        this.f16431a.add(interfaceC41863p);
    }

    /* renamed from: j */
    public void m18224j(@NonNull InterfaceC41863p<?> interfaceC41863p) {
        this.f16431a.remove(interfaceC41863p);
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onDestroy() {
        Iterator it = C3116n.m5094k(this.f16431a).iterator();
        while (it.hasNext()) {
            ((InterfaceC41863p) it.next()).onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onStart() {
        Iterator it = C3116n.m5094k(this.f16431a).iterator();
        while (it.hasNext()) {
            ((InterfaceC41863p) it.next()).onStart();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onStop() {
        Iterator it = C3116n.m5094k(this.f16431a).iterator();
        while (it.hasNext()) {
            ((InterfaceC41863p) it.next()).onStop();
        }
    }
}
