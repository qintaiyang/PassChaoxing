package com.cmic.gen.sdk.view;

import com.cmic.gen.sdk.p279e.C25244c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.view.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25285b {

    /* renamed from: b */
    private static C25285b f96218b;

    /* renamed from: a */
    public int f96219a = 1;

    /* renamed from: c */
    private a f96220c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.cmic.gen.sdk.view.b$a */
    public interface a {
        /* renamed from: a */
        void mo103413a();
    }

    /* renamed from: a */
    public static C25285b m103432a() {
        if (f96218b == null) {
            synchronized (C25285b.class) {
                try {
                    if (f96218b == null) {
                        f96218b = new C25285b();
                    }
                } finally {
                }
            }
        }
        return f96218b;
    }

    /* renamed from: b */
    public a m103434b() {
        return this.f96220c;
    }

    /* renamed from: c */
    public void m103435c() {
        if (this.f96220c == null || this.f96219a == 1) {
            return;
        }
        this.f96220c = null;
        C25244c.m103188b("LoginProxy", "mLoginAuthProxy == null");
    }

    /* renamed from: a */
    public void m103433a(a aVar) {
        this.f96219a = 1;
        this.f96220c = aVar;
    }
}
