package anet.channel.strategy;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2491c {

    /* renamed from: a */
    private final ConcurrentHashMap<String, String> f1611a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private boolean f1612b = true;

    /* renamed from: a */
    public void m1670a(boolean z9) {
        this.f1612b = z9;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.c$a */
    public static class a {

        /* renamed from: a */
        public static C2491c f1613a = new C2491c();

        private a() {
        }
    }

    /* renamed from: a */
    public String m1669a(String str) {
        if (!this.f1612b) {
            return null;
        }
        String str2 = this.f1611a.get(str);
        if (str2 != null) {
            return str2;
        }
        this.f1611a.put(str, "https");
        return "https";
    }

    /* renamed from: b */
    public void m1671b(String str) {
        this.f1611a.put(str, "http");
    }
}
