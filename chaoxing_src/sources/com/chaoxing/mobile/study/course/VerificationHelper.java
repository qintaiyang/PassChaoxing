package com.chaoxing.mobile.study.course;

import androidx.annotation.MainThread;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VerificationHelper {

    /* renamed from: c */
    public static VerificationHelper f81569c;

    /* renamed from: a */
    public CopyOnWriteArraySet<InterfaceC22118e> f81570a = new CopyOnWriteArraySet<>();

    /* renamed from: b */
    public boolean f81571b;

    /* renamed from: c */
    public static VerificationHelper m88082c() {
        if (f81569c == null) {
            synchronized (VerificationHelper.class) {
                try {
                    if (f81569c == null) {
                        f81569c = new VerificationHelper();
                    }
                } finally {
                }
            }
        }
        return f81569c;
    }

    /* renamed from: b */
    public void m88083b(LifecycleOwner owner, final InterfaceC22118e callback) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.f81570a.add(callback);
        owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.study.course.VerificationHelper.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    VerificationHelper.this.f81570a.remove(callback);
                }
            }
        });
    }

    /* renamed from: d */
    public boolean m88084d() {
        return this.f81571b;
    }

    @MainThread
    /* renamed from: e */
    public void m88085e() {
        Iterator<InterfaceC22118e> it = this.f81570a.iterator();
        while (it.hasNext()) {
            it.next().mo25642a();
        }
        this.f81570a.clear();
    }

    /* renamed from: f */
    public void m88086f(boolean popActivity) {
        this.f81571b = popActivity;
    }

    /* renamed from: g */
    public void m88087g() {
        this.f81570a.clear();
    }

    /* renamed from: h */
    public void m88088h(InterfaceC22118e callback) {
        this.f81570a.remove(callback);
    }
}
