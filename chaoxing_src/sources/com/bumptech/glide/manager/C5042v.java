package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p028c4.C2671n;
import p411z3.InterfaceC7902p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5042v implements InterfaceC5033m {

    /* renamed from: a */
    public final Set<InterfaceC7902p<?>> f14704a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: a */
    public void m14951a() {
        this.f14704a.clear();
    }

    @NonNull
    /* renamed from: c */
    public List<InterfaceC7902p<?>> m14952c() {
        return C2671n.m2163k(this.f14704a);
    }

    /* renamed from: d */
    public void m14953d(@NonNull InterfaceC7902p<?> interfaceC7902p) {
        this.f14704a.add(interfaceC7902p);
    }

    /* renamed from: j */
    public void m14954j(@NonNull InterfaceC7902p<?> interfaceC7902p) {
        this.f14704a.remove(interfaceC7902p);
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onDestroy() {
        Iterator it = C2671n.m2163k(this.f14704a).iterator();
        while (it.hasNext()) {
            ((InterfaceC7902p) it.next()).onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onStart() {
        Iterator it = C2671n.m2163k(this.f14704a).iterator();
        while (it.hasNext()) {
            ((InterfaceC7902p) it.next()).onStart();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onStop() {
        Iterator it = C2671n.m2163k(this.f14704a).iterator();
        while (it.hasNext()) {
            ((InterfaceC7902p) it.next()).onStop();
        }
    }
}
