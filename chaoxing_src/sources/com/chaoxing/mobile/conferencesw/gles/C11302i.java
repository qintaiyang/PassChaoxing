package com.chaoxing.mobile.conferencesw.gles;

import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.gles.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11302i<T> {

    /* renamed from: a */
    public LinkedList<AbstractC11301h<T>> f38264a = new LinkedList<>();

    /* renamed from: b */
    public Object f38265b;

    /* renamed from: a */
    public synchronized void m43289a(AbstractC11301h<T> sink) {
        if (!this.f38264a.contains(sink)) {
            this.f38264a.add(sink);
            sink.m43285b();
            Object obj = this.f38265b;
            if (obj != null) {
                sink.m43287d(obj);
            }
        }
    }

    /* renamed from: b */
    public synchronized void m43290b() {
        m43291c(null);
    }

    /* renamed from: c */
    public synchronized void m43291c(AbstractC11301h<T> sink) {
        try {
            if (sink != null) {
                sink.m43286c();
                this.f38264a.remove(sink);
            } else {
                Iterator<AbstractC11301h<T>> it = this.f38264a.iterator();
                while (it.hasNext()) {
                    it.next().m43286c();
                }
                this.f38264a.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    public synchronized boolean m43292d() {
        return !this.f38264a.isEmpty();
    }

    /* renamed from: e */
    public synchronized void m43293e(Object format) {
        this.f38265b = format;
        Iterator<AbstractC11301h<T>> it = this.f38264a.iterator();
        while (it.hasNext()) {
            it.next().m43287d(format);
        }
    }

    /* renamed from: f */
    public synchronized void m43294f(T frame) {
        Iterator<AbstractC11301h<T>> it = this.f38264a.iterator();
        while (it.hasNext()) {
            it.next().m43288e(frame);
        }
    }
}
