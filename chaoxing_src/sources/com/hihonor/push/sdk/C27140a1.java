package com.hihonor.push.sdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX WARN: Incorrect class signature: super class is equals to this class */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27140a1<TResult> {

    /* renamed from: b */
    public boolean f102233b;

    /* renamed from: c */
    public TResult f102234c;

    /* renamed from: d */
    public Exception f102235d;

    /* renamed from: a */
    public final Object f102232a = new Object();

    /* renamed from: e */
    public List<InterfaceC27166j0<TResult>> f102236e = new ArrayList();

    /* renamed from: a */
    public final void m109260a() {
        synchronized (this.f102232a) {
            Iterator<InterfaceC27166j0<TResult>> it = this.f102236e.iterator();
            while (it.hasNext()) {
                try {
                    it.next().mo109296a(this);
                } catch (RuntimeException e11) {
                    throw e11;
                } catch (Exception e12) {
                    throw new RuntimeException(e12);
                }
            }
            this.f102236e = null;
        }
    }

    /* renamed from: b */
    public final Exception m109261b() {
        Exception exc;
        synchronized (this.f102232a) {
            exc = this.f102235d;
        }
        return exc;
    }

    /* renamed from: c */
    public final TResult m109262c() {
        TResult tresult;
        synchronized (this.f102232a) {
            try {
                if (this.f102235d != null) {
                    throw new RuntimeException(this.f102235d);
                }
                tresult = this.f102234c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    /* renamed from: d */
    public final boolean m109263d() {
        synchronized (this.f102232a) {
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m109264e() {
        boolean z11;
        synchronized (this.f102232a) {
            try {
                if (this.f102233b) {
                    m109263d();
                    z11 = this.f102235d == null;
                }
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: a */
    public final C27140a1<TResult> m109259a(InterfaceC27166j0<TResult> interfaceC27166j0) {
        synchronized (this.f102232a) {
            try {
                if (!this.f102233b) {
                    this.f102236e.add(interfaceC27166j0);
                } else {
                    interfaceC27166j0.mo109296a(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }
}
