package com.efs.sdk.net.p287a;

import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.net.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25695a {

    /* renamed from: c */
    private static C25695a f98293c;

    /* renamed from: a */
    private HashMap<String, C25706c> f98294a;

    /* renamed from: b */
    private HashMap<String, C25707d> f98295b;

    /* renamed from: a */
    public static C25695a m105091a() {
        if (f98293c == null) {
            f98293c = new C25695a();
        }
        return f98293c;
    }

    /* renamed from: b */
    private void m105092b() {
        if (this.f98294a == null) {
            this.f98294a = new HashMap<>();
        }
        this.f98294a.clear();
    }

    /* renamed from: c */
    public final C25707d m105095c(String str) {
        if (this.f98295b == null) {
            this.f98295b = new HashMap<>();
        }
        if (this.f98295b.containsKey(str)) {
            return this.f98295b.get(str);
        }
        C25707d c25707d = new C25707d();
        c25707d.f98356A = str;
        c25707d.f98359D = System.currentTimeMillis();
        this.f98295b.put(str, c25707d);
        return c25707d;
    }

    /* renamed from: d */
    public final void m105096d(String str) {
        HashMap<String, C25707d> map = this.f98295b;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        this.f98295b.remove(str);
    }

    private C25695a() {
        m105092b();
    }

    /* renamed from: a */
    public final C25706c m105093a(String str) {
        if (this.f98294a == null) {
            m105092b();
        }
        C25706c c25706c = this.f98294a.get(str);
        if (c25706c != null) {
            return c25706c;
        }
        C25706c c25706c2 = new C25706c();
        c25706c2.f98317a = str;
        c25706c2.f98318b = System.currentTimeMillis();
        this.f98294a.put(str, c25706c2);
        return c25706c2;
    }

    /* renamed from: b */
    public final void m105094b(String str) {
        HashMap<String, C25706c> map = this.f98294a;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        this.f98294a.remove(str);
    }
}
