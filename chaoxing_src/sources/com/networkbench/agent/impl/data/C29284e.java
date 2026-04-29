package com.networkbench.agent.impl.data;

import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSUnit;
import com.networkbench.agent.impl.instrumentation.TraceStack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29284e {

    /* renamed from: a */
    private ThreadLocal<NBSUnit> f110561a = new ThreadLocal<>();

    /* renamed from: b */
    private ThreadLocal<TraceStack<NBSUnit>> f110562b = new ThreadLocal<>();

    /* renamed from: c */
    private NBSUnit f110563c;

    /* renamed from: a */
    public NBSUnit m117787a() {
        return this.f110563c;
    }

    /* renamed from: g */
    private TraceStack m117786g() {
        TraceStack<NBSUnit> traceStack = this.f110562b.get();
        return traceStack == null ? new TraceStack() : traceStack;
    }

    /* renamed from: a */
    public void m117788a(NBSUnit nBSUnit, Boolean bool) {
        if (nBSUnit == null || m117786g() == null) {
            return;
        }
        this.f110562b.set(m117786g());
        if (m117786g().isEmpty() || m117786g().peek() != nBSUnit) {
            m117786g().push(nBSUnit);
        }
        this.f110561a.set(nBSUnit);
        if (bool.booleanValue()) {
            this.f110563c = nBSUnit;
        }
    }

    /* renamed from: b */
    public void m117789b() {
        this.f110561a.remove();
        if (this.f110562b.get() != null) {
            this.f110562b.get().pop();
        }
        m117790c();
    }

    /* renamed from: c */
    public void m117790c() {
        if (this.f110562b.get() == null || this.f110562b.get().isEmpty()) {
            this.f110561a.set(null);
            return;
        }
        NBSUnit nBSUnitPeek = this.f110562b.get().peek();
        this.f110561a.set(nBSUnitPeek);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f110563c = nBSUnitPeek;
        }
    }

    /* renamed from: d */
    public NBSUnit m117791d() {
        return this.f110561a.get();
    }

    /* renamed from: e */
    public int m117792e() {
        return this.f110562b.get().size();
    }

    /* renamed from: f */
    public void m117793f() {
        this.f110561a.remove();
        if (this.f110562b.get() != null) {
            this.f110562b.get().clear();
        }
    }
}
