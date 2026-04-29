package de;

import ge.C33346i;
import okhttp3.OkHttpClient;
import retrofit2.C39535f0;
import sd.C40045b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: de.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32535s {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: de.s$a */
    public static final class a {

        /* renamed from: a */
        public static final OkHttpClient f125886a = C32534r.m132426a().m133386b();

        /* renamed from: b */
        public static final OkHttpClient f125887b = C32534r.m132428c(true, false).m133386b();

        /* renamed from: c */
        public static final OkHttpClient f125888c = C32534r.m132428c(false, true).m133386b();
    }

    /* renamed from: a */
    public static C33346i m132429a() {
        return new C33346i().m135179n(C32522f.m132402i()).m135174i(C32522f.m132400g()).m135173h(C32522f.m132396c());
    }

    /* renamed from: c */
    public static C39535f0 m132431c(String baseUrl) {
        return new C33346i().m135169d(a.f125886a, baseUrl);
    }

    @Deprecated
    /* renamed from: d */
    public static C39535f0 m132432d(String baseUrl, boolean addToken) {
        return addToken ? new C33346i().m135169d(a.f125887b, baseUrl) : new C33346i().m135169d(a.f125886a, baseUrl);
    }

    /* renamed from: e */
    public static C39535f0 m132433e(String baseUrl) {
        return new C33346i().m135169d(a.f125888c, baseUrl);
    }

    /* renamed from: f */
    public static C39535f0 m132434f(String baseUrl) {
        return new C33346i().m135169d(a.f125887b, baseUrl);
    }

    /* renamed from: b */
    public static C33346i m132430b() {
        return m132429a().m135166a(new C40045b().mo132436a());
    }
}
