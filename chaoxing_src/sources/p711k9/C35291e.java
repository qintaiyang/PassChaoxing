package p711k9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39532e;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k9.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35291e {

    /* renamed from: a */
    public final C39535f0 f133282a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k9.e$b */
    public static class b {

        /* renamed from: a */
        public C39535f0.b f133283a;

        /* renamed from: b */
        public InterfaceC39532e.a f133284b;

        /* renamed from: c */
        public InterfaceC35290d<?> f133285c;

        /* renamed from: d */
        public InterfaceC39540i.a f133286d;

        /* renamed from: e */
        public final List<InterfaceC39540i.a> f133287e = new ArrayList();

        public b(@NonNull OkHttpClient okHttpClient) {
            this.f133283a = new C39535f0.b().m160445j(okHttpClient);
        }

        /* renamed from: f */
        public b m140453f(@NonNull InterfaceC39532e.a aVar) {
            this.f133283a.m160436a(aVar);
            return this;
        }

        /* renamed from: g */
        public b m140454g(@NonNull InterfaceC39540i.a aVar) {
            this.f133287e.add(aVar);
            return this;
        }

        /* renamed from: h */
        public b m140455h(@NonNull String str) {
            this.f133283a.m160438c(str);
            return this;
        }

        /* renamed from: i */
        public b m140456i(@NonNull URL url) {
            this.f133283a.m160439d(url);
            return this;
        }

        /* renamed from: j */
        public b m140457j(@NonNull HttpUrl httpUrl) {
            this.f133283a.m160440e(httpUrl);
            return this;
        }

        @NonNull
        /* renamed from: k */
        public C35291e m140458k() {
            return new C35291e(this);
        }

        /* renamed from: l */
        public b m140459l(@NonNull Call.Factory factory) {
            this.f133283a.m160443h(factory);
            return this;
        }

        /* renamed from: m */
        public b m140460m(@NonNull Executor executor) {
            this.f133283a.m160444i(executor);
            return this;
        }

        /* renamed from: n */
        public b m140461n(@NonNull OkHttpClient okHttpClient) {
            this.f133283a.m160445j(okHttpClient);
            return this;
        }

        /* renamed from: p */
        public b m140463p(@NonNull InterfaceC35290d<?> interfaceC35290d) {
            this.f133285c = interfaceC35290d;
            return this;
        }

        /* renamed from: q */
        public b m140464q(boolean z11) {
            this.f133283a.m160447l(z11);
            return this;
        }

        @NonNull
        /* renamed from: o */
        public <T> T m140462o(Class<T> cls) {
            return (T) m140458k().f133282a.m160426g(cls);
        }

        public b(@NonNull OkHttpClient okHttpClient, @Nullable InterfaceC39532e.a aVar, @Nullable InterfaceC39540i.a aVar2) {
            this.f133283a = new C39535f0.b().m160445j(okHttpClient);
            this.f133284b = aVar;
            this.f133286d = aVar2;
        }
    }

    public C35291e(b bVar) {
        if (bVar.f133284b != null) {
            bVar.f133283a.m160436a(bVar.f133284b);
        }
        if (bVar.f133285c != null) {
            bVar.f133283a.m160437b(C35287a.m140440f(bVar.f133285c, null, null));
        }
        Iterator it = bVar.f133287e.iterator();
        while (it.hasNext()) {
            bVar.f133283a.m160437b((InterfaceC39540i.a) it.next());
        }
        if (bVar.f133286d != null) {
            bVar.f133283a.m160437b(bVar.f133286d);
        }
        this.f133282a = bVar.f133283a.m160441f();
    }
}
