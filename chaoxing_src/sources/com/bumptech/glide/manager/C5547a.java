package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5547a implements InterfaceC5558l {

    /* renamed from: a */
    public final Set<InterfaceC5559m> f16367a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public boolean f16368b;

    /* renamed from: c */
    public boolean f16369c;

    /* renamed from: c */
    public void m18152c() {
        this.f16369c = true;
        Iterator it = C3116n.m5094k(this.f16367a).iterator();
        while (it.hasNext()) {
            ((InterfaceC5559m) it.next()).onDestroy();
        }
    }

    /* renamed from: d */
    public void m18153d() {
        this.f16368b = true;
        Iterator it = C3116n.m5094k(this.f16367a).iterator();
        while (it.hasNext()) {
            ((InterfaceC5559m) it.next()).onStart();
        }
    }

    /* renamed from: e */
    public void m18154e() {
        this.f16368b = false;
        Iterator it = C3116n.m5094k(this.f16367a).iterator();
        while (it.hasNext()) {
            ((InterfaceC5559m) it.next()).onStop();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC5558l
    /* renamed from: a */
    public void mo18136a(@NonNull InterfaceC5559m interfaceC5559m) {
        this.f16367a.remove(interfaceC5559m);
    }

    @Override // com.bumptech.glide.manager.InterfaceC5558l
    /* renamed from: b */
    public void mo18137b(@NonNull InterfaceC5559m interfaceC5559m) {
        this.f16367a.add(interfaceC5559m);
        if (this.f16369c) {
            interfaceC5559m.onDestroy();
        } else if (this.f16368b) {
            interfaceC5559m.onStart();
        } else {
            interfaceC5559m.onStop();
        }
    }
}
