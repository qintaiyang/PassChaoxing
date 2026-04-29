package com.chaoxing.mobile.conferencesw.gles;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.gles.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class AbstractC11301h<T> {

    /* renamed from: a */
    public volatile boolean f38263a = false;

    /* renamed from: b */
    public void m43285b() {
        this.f38263a = true;
    }

    /* renamed from: c */
    public synchronized void m43286c() {
        this.f38263a = false;
    }

    /* renamed from: d */
    public abstract void m43287d(Object format);

    /* renamed from: e */
    public abstract void m43288e(T frame);

    /* renamed from: a */
    public boolean m43284a() {
        return this.f38263a;
    }
}
