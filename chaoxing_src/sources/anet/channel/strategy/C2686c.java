package anet.channel.strategy;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2686c {

    /* renamed from: a */
    private final ConcurrentHashMap<String, String> f2341a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private boolean f2342b = true;

    /* renamed from: a */
    public void m2606a(boolean z11) {
        this.f2342b = z11;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.c$a */
    public static class a {

        /* renamed from: a */
        public static C2686c f2343a = new C2686c();

        private a() {
        }
    }

    /* renamed from: a */
    public String m2605a(String str) {
        if (!this.f2342b) {
            return null;
        }
        String str2 = this.f2341a.get(str);
        if (str2 != null) {
            return str2;
        }
        this.f2341a.put(str, "https");
        return "https";
    }

    /* renamed from: b */
    public void m2607b(String str) {
        this.f2341a.put(str, "http");
    }
}
