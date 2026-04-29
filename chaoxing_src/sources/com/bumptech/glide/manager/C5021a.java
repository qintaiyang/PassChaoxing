package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5021a implements InterfaceC5032l {

    /* renamed from: a */
    public final Set<InterfaceC5033m> f14640a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public boolean f14641b;

    /* renamed from: c */
    public boolean f14642c;

    /* renamed from: c */
    public void m14882c() {
        this.f14642c = true;
        Iterator it = C2671n.m2163k(this.f14640a).iterator();
        while (it.hasNext()) {
            ((InterfaceC5033m) it.next()).onDestroy();
        }
    }

    /* renamed from: d */
    public void m14883d() {
        this.f14641b = true;
        Iterator it = C2671n.m2163k(this.f14640a).iterator();
        while (it.hasNext()) {
            ((InterfaceC5033m) it.next()).onStart();
        }
    }

    /* renamed from: e */
    public void m14884e() {
        this.f14641b = false;
        Iterator it = C2671n.m2163k(this.f14640a).iterator();
        while (it.hasNext()) {
            ((InterfaceC5033m) it.next()).onStop();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC5032l
    /* renamed from: a */
    public void mo14866a(@NonNull InterfaceC5033m interfaceC5033m) {
        this.f14640a.remove(interfaceC5033m);
    }

    @Override // com.bumptech.glide.manager.InterfaceC5032l
    /* renamed from: b */
    public void mo14867b(@NonNull InterfaceC5033m interfaceC5033m) {
        this.f14640a.add(interfaceC5033m);
        if (this.f14642c) {
            interfaceC5033m.onDestroy();
        } else if (this.f14641b) {
            interfaceC5033m.onStart();
        } else {
            interfaceC5033m.onStop();
        }
    }
}
