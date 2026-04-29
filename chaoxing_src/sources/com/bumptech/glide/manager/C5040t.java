package com.bumptech.glide.manager;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.request.InterfaceC5047e;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p028c4.C2671n;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5040t {

    /* renamed from: d */
    public static final String f14679d = "RequestTracker";

    /* renamed from: a */
    public final Set<InterfaceC5047e> f14680a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public final Set<InterfaceC5047e> f14681b = new HashSet();

    /* renamed from: c */
    public boolean f14682c;

    /* renamed from: b */
    public boolean m14931b(@Nullable InterfaceC5047e interfaceC5047e) {
        boolean z9 = true;
        if (interfaceC5047e == null) {
            return true;
        }
        boolean zRemove = this.f14680a.remove(interfaceC5047e);
        if (!this.f14681b.remove(interfaceC5047e) && !zRemove) {
            z9 = false;
        }
        if (z9) {
            interfaceC5047e.clear();
        }
        return z9;
    }

    /* renamed from: e */
    public void m14934e() {
        this.f14682c = true;
        for (InterfaceC5047e interfaceC5047e : C2671n.m2163k(this.f14680a)) {
            if (interfaceC5047e.isRunning() || interfaceC5047e.isComplete()) {
                interfaceC5047e.clear();
                this.f14681b.add(interfaceC5047e);
            }
        }
    }

    /* renamed from: f */
    public void m14935f() {
        this.f14682c = true;
        for (InterfaceC5047e interfaceC5047e : C2671n.m2163k(this.f14680a)) {
            if (interfaceC5047e.isRunning()) {
                interfaceC5047e.pause();
                this.f14681b.add(interfaceC5047e);
            }
        }
    }

    /* renamed from: h */
    public void m14937h() {
        this.f14682c = false;
        for (InterfaceC5047e interfaceC5047e : C2671n.m2163k(this.f14680a)) {
            if (!interfaceC5047e.isComplete() && !interfaceC5047e.isRunning()) {
                interfaceC5047e.mo14969h();
            }
        }
        this.f14681b.clear();
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m14930a(InterfaceC5047e interfaceC5047e) {
        this.f14680a.add(interfaceC5047e);
    }

    /* renamed from: c */
    public void m14932c() {
        Iterator it = C2671n.m2163k(this.f14680a).iterator();
        while (it.hasNext()) {
            m14931b((InterfaceC5047e) it.next());
        }
        this.f14681b.clear();
    }

    /* renamed from: d */
    public boolean m14933d() {
        return this.f14682c;
    }

    /* renamed from: g */
    public void m14936g() {
        for (InterfaceC5047e interfaceC5047e : C2671n.m2163k(this.f14680a)) {
            if (!interfaceC5047e.isComplete() && !interfaceC5047e.mo14966e()) {
                interfaceC5047e.clear();
                if (this.f14682c) {
                    this.f14681b.add(interfaceC5047e);
                } else {
                    interfaceC5047e.mo14969h();
                }
            }
        }
    }

    /* renamed from: i */
    public void m14938i(@NonNull InterfaceC5047e interfaceC5047e) {
        this.f14680a.add(interfaceC5047e);
        if (!this.f14682c) {
            interfaceC5047e.mo14969h();
            return;
        }
        interfaceC5047e.clear();
        if (Log.isLoggable(f14679d, 2)) {
            Log.v(f14679d, "Paused, delaying request");
        }
        this.f14681b.add(interfaceC5047e);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f14680a.size() + ", isPaused=" + this.f14682c + C6273f.f19310d;
    }
}
