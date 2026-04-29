package com.bumptech.glide.manager;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.request.InterfaceC5573e;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p058c4.C3116n;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5566t {

    /* renamed from: d */
    public static final String f16406d = "RequestTracker";

    /* renamed from: a */
    public final Set<InterfaceC5573e> f16407a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public final Set<InterfaceC5573e> f16408b = new HashSet();

    /* renamed from: c */
    public boolean f16409c;

    /* renamed from: b */
    public boolean m18201b(@Nullable InterfaceC5573e interfaceC5573e) {
        boolean z11 = true;
        if (interfaceC5573e == null) {
            return true;
        }
        boolean zRemove = this.f16407a.remove(interfaceC5573e);
        if (!this.f16408b.remove(interfaceC5573e) && !zRemove) {
            z11 = false;
        }
        if (z11) {
            interfaceC5573e.clear();
        }
        return z11;
    }

    /* renamed from: e */
    public void m18204e() {
        this.f16409c = true;
        for (InterfaceC5573e interfaceC5573e : C3116n.m5094k(this.f16407a)) {
            if (interfaceC5573e.isRunning() || interfaceC5573e.isComplete()) {
                interfaceC5573e.clear();
                this.f16408b.add(interfaceC5573e);
            }
        }
    }

    /* renamed from: f */
    public void m18205f() {
        this.f16409c = true;
        for (InterfaceC5573e interfaceC5573e : C3116n.m5094k(this.f16407a)) {
            if (interfaceC5573e.isRunning()) {
                interfaceC5573e.pause();
                this.f16408b.add(interfaceC5573e);
            }
        }
    }

    /* renamed from: h */
    public void m18207h() {
        this.f16409c = false;
        for (InterfaceC5573e interfaceC5573e : C3116n.m5094k(this.f16407a)) {
            if (!interfaceC5573e.isComplete() && !interfaceC5573e.isRunning()) {
                interfaceC5573e.mo18239h();
            }
        }
        this.f16408b.clear();
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m18200a(InterfaceC5573e interfaceC5573e) {
        this.f16407a.add(interfaceC5573e);
    }

    /* renamed from: c */
    public void m18202c() {
        Iterator it = C3116n.m5094k(this.f16407a).iterator();
        while (it.hasNext()) {
            m18201b((InterfaceC5573e) it.next());
        }
        this.f16408b.clear();
    }

    /* renamed from: d */
    public boolean m18203d() {
        return this.f16409c;
    }

    /* renamed from: g */
    public void m18206g() {
        for (InterfaceC5573e interfaceC5573e : C3116n.m5094k(this.f16407a)) {
            if (!interfaceC5573e.isComplete() && !interfaceC5573e.mo18236e()) {
                interfaceC5573e.clear();
                if (this.f16409c) {
                    this.f16408b.add(interfaceC5573e);
                } else {
                    interfaceC5573e.mo18239h();
                }
            }
        }
    }

    /* renamed from: i */
    public void m18208i(@NonNull InterfaceC5573e interfaceC5573e) {
        this.f16407a.add(interfaceC5573e);
        if (!this.f16409c) {
            interfaceC5573e.mo18239h();
            return;
        }
        interfaceC5573e.clear();
        if (Log.isLoggable(f16406d, 2)) {
            Log.v(f16406d, "Paused, delaying request");
        }
        this.f16408b.add(interfaceC5573e);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f16407a.size() + ", isPaused=" + this.f16409c + C37850f.f139769d;
    }
}
