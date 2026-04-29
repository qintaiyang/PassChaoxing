package p977u4;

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
/* renamed from: u4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40439e {

    /* renamed from: a */
    public final C39535f0 f147641a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u4.e$b */
    public static class b {

        /* renamed from: a */
        public C39535f0.b f147642a;

        /* renamed from: b */
        public InterfaceC39532e.a f147643b;

        /* renamed from: c */
        public InterfaceC40438d<?> f147644c;

        /* renamed from: d */
        public InterfaceC39540i.a f147645d;

        /* renamed from: e */
        public final List<InterfaceC39540i.a> f147646e = new ArrayList();

        public b(@NonNull OkHttpClient client) {
            this.f147642a = new C39535f0.b().m160445j(client);
        }

        /* renamed from: f */
        public b m164360f(@NonNull InterfaceC39532e.a factory) {
            this.f147642a.m160436a(factory);
            return this;
        }

        /* renamed from: g */
        public b m164361g(@NonNull InterfaceC39540i.a factory) {
            this.f147646e.add(factory);
            return this;
        }

        /* renamed from: h */
        public b m164362h(@NonNull String baseUrl) {
            this.f147642a.m160438c(baseUrl);
            return this;
        }

        /* renamed from: i */
        public b m164363i(@NonNull URL baseUrl) {
            this.f147642a.m160439d(baseUrl);
            return this;
        }

        /* renamed from: j */
        public b m164364j(@NonNull HttpUrl baseUrl) {
            this.f147642a.m160440e(baseUrl);
            return this;
        }

        @NonNull
        /* renamed from: k */
        public C40439e m164365k() {
            return new C40439e(this);
        }

        /* renamed from: l */
        public b m164366l(@NonNull Call.Factory factory) {
            this.f147642a.m160443h(factory);
            return this;
        }

        /* renamed from: m */
        public b m164367m(@NonNull Executor executor) {
            this.f147642a.m160444i(executor);
            return this;
        }

        /* renamed from: n */
        public b m164368n(@NonNull OkHttpClient client) {
            this.f147642a.m160445j(client);
            return this;
        }

        /* renamed from: p */
        public b m164370p(@NonNull InterfaceC40438d<?> converter) {
            this.f147644c = converter;
            return this;
        }

        /* renamed from: q */
        public b m164371q(boolean validateEagerly) {
            this.f147642a.m160447l(validateEagerly);
            return this;
        }

        @NonNull
        /* renamed from: o */
        public <T> T m164369o(Class<T> cls) {
            return (T) m164365k().f147641a.m160426g(cls);
        }

        public b(@NonNull OkHttpClient client, @Nullable InterfaceC39532e.a callAdapterFactory, @Nullable InterfaceC39540i.a converterFactory) {
            this.f147642a = new C39535f0.b().m160445j(client);
            this.f147643b = callAdapterFactory;
            this.f147645d = converterFactory;
        }
    }

    public C40439e(b builder) {
        if (builder.f147643b != null) {
            builder.f147642a.m160436a(builder.f147643b);
        }
        if (builder.f147644c != null) {
            builder.f147642a.m160437b(C40435a.m164348f(builder.f147644c, null, null));
        }
        Iterator it = builder.f147646e.iterator();
        while (it.hasNext()) {
            builder.f147642a.m160437b((InterfaceC39540i.a) it.next());
        }
        if (builder.f147645d != null) {
            builder.f147642a.m160437b(builder.f147645d);
        }
        this.f147641a = builder.f147642a.m160441f();
    }
}
