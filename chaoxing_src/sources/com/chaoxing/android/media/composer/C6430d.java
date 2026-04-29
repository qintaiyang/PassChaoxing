package com.chaoxing.android.media.composer;

import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.media.composer.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6430d {

    /* renamed from: a */
    public final CopyOnWriteArrayList<AbstractC6427a> f19829a = new CopyOnWriteArrayList<>();

    /* renamed from: b */
    public boolean f19830b;

    /* renamed from: a */
    public static /* synthetic */ void m23378a(C6430d c6430d, AbstractC6427a abstractC6427a) {
        c6430d.f19829a.remove(abstractC6427a);
        c6430d.f19830b = false;
        c6430d.m23381d();
    }

    /* renamed from: b */
    public void m23379b(AbstractC6427a composer) {
        if (this.f19829a.contains(composer)) {
            return;
        }
        this.f19829a.add(composer);
    }

    /* renamed from: c */
    public void m23380c(AbstractC6427a composer) {
        this.f19829a.remove(composer);
    }

    /* renamed from: d */
    public void m23381d() {
        synchronized (C6430d.class) {
            try {
                if (this.f19830b) {
                    return;
                }
                AbstractC6427a abstractC6427a = !this.f19829a.isEmpty() ? this.f19829a.get(0) : null;
                if (abstractC6427a != null) {
                    abstractC6427a.mo23374d(new InterfaceC6428b() { // from class: com.chaoxing.android.media.composer.c
                        @Override // com.chaoxing.android.media.composer.InterfaceC6428b
                        /* renamed from: a */
                        public final void mo23377a(AbstractC6427a abstractC6427a2) {
                            C6430d.m23378a(this.f19828a, abstractC6427a2);
                        }
                    });
                    this.f19830b = true;
                    abstractC6427a.mo23376f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
