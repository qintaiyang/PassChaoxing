package ge;

import ae.C0133a;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import de.AbstractC32521e;
import ee.C32807b;
import ee.InterfaceC32806a;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import p575fe.C33045d;
import r80.C39489a;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39532e;
import retrofit2.InterfaceC39540i;
import retrofit2.adapter.rxjava.C39524g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ge.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33346i {

    /* renamed from: a */
    public boolean f127892a;

    /* renamed from: b */
    public AbstractC32521e f127893b;

    /* renamed from: c */
    public List<Interceptor> f127894c;

    /* renamed from: e */
    public InterfaceC39532e.a f127896e;

    /* renamed from: f */
    public InterfaceC39540i.a f127897f;

    /* renamed from: g */
    public AbstractC33340c<?> f127898g;

    /* renamed from: h */
    public InterfaceC32806a f127899h;

    /* renamed from: d */
    public List<Interceptor> f127895d = new ArrayList();

    /* renamed from: i */
    public long f127900i = 15000;

    /* renamed from: j */
    public long f127901j = 30000;

    /* renamed from: k */
    public long f127902k = 30000;

    /* renamed from: l */
    public boolean f127903l = true;

    /* renamed from: c */
    public C39535f0 m135168c(@NonNull String baseUrl) {
        return m135169d(null, baseUrl);
    }

    /* renamed from: a */
    public C33346i m135166a(Interceptor... interceptors) {
        if (this.f127894c == null) {
            this.f127894c = new ArrayList();
        }
        if (interceptors != null && interceptors.length > 0) {
            for (Interceptor interceptor : interceptors) {
                if (interceptor != null) {
                    this.f127894c.add(interceptor);
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public C33346i m135167b(@NonNull C33045d interceptor) {
        this.f127895d.add(interceptor);
        return this;
    }

    /* renamed from: d */
    public C39535f0 m135169d(@Nullable OkHttpClient okHttpClient, @NonNull String baseUrl) {
        if (okHttpClient == null) {
            C32807b c32807b = new C32807b();
            c32807b.m133394j(this.f127892a);
            c32807b.m133388d(this.f127900i);
            c32807b.m133393i(this.f127901j);
            c32807b.m133395k(this.f127902k);
            c32807b.m133391g(this.f127893b);
            ArrayList arrayList = new ArrayList();
            List<Interceptor> list = this.f127895d;
            if (list != null) {
                arrayList.addAll(list);
            }
            List<Interceptor> list2 = this.f127894c;
            if (list2 != null) {
                arrayList.addAll(list2);
            }
            Interceptor[] interceptorArr = new Interceptor[arrayList.size()];
            arrayList.toArray(interceptorArr);
            c32807b.m133392h(interceptorArr);
            c32807b.m133389e(this.f127899h);
            okHttpClient = c32807b.m133386b();
        }
        C39535f0.b bVar = new C39535f0.b();
        bVar.m160445j(okHttpClient);
        bVar.m160438c(baseUrl);
        InterfaceC39532e.a aVar = this.f127896e;
        if (aVar != null) {
            bVar.m160436a(aVar);
        } else {
            bVar.m160436a(C33344g.m135164e(this.f127903l));
            bVar.m160436a(C39524g.m160367d());
        }
        InterfaceC39540i.a aVar2 = this.f127897f;
        if (aVar2 != null) {
            bVar.m160437b(aVar2);
        } else {
            AbstractC33340c<?> abstractC33340c = this.f127898g;
            if (abstractC33340c != null) {
                bVar.m160437b(C33341d.m135152f(abstractC33340c));
            } else {
                bVar.m160437b(C39489a.m160291g(C0133a.m636a()));
            }
        }
        return bVar.m160441f();
    }

    /* renamed from: e */
    public C33346i m135170e(InterfaceC39532e.a callAdapterFactory) {
        this.f127896e = callAdapterFactory;
        return this;
    }

    /* renamed from: f */
    public C33346i m135171f(long milliseconds) {
        this.f127900i = milliseconds;
        return this;
    }

    /* renamed from: g */
    public C33346i m135172g(InterfaceC39540i.a converterFactory) {
        this.f127897f = converterFactory;
        return this;
    }

    /* renamed from: h */
    public C33346i m135173h(InterfaceC32806a cookieHandler) {
        this.f127899h = cookieHandler;
        return this;
    }

    /* renamed from: i */
    public C33346i m135174i(AbstractC32521e headerInterceptorFactory) {
        this.f127893b = headerInterceptorFactory;
        return this;
    }

    /* renamed from: j */
    public C33346i m135175j(Interceptor... interceptors) {
        List<Interceptor> list = this.f127894c;
        if (list == null) {
            this.f127894c = new ArrayList();
        } else {
            list.clear();
        }
        if (interceptors != null && interceptors.length > 0) {
            for (Interceptor interceptor : interceptors) {
                if (interceptor != null) {
                    this.f127894c.add(interceptor);
                }
            }
        }
        return this;
    }

    /* renamed from: k */
    public C33346i m135176k(AbstractC33340c<?> jsonConverter) {
        this.f127898g = jsonConverter;
        return this;
    }

    /* renamed from: l */
    public C33346i m135177l(long milliseconds) {
        this.f127901j = milliseconds;
        return this;
    }

    /* renamed from: m */
    public C33346i m135178m(boolean throwApiDataEmptyException) {
        this.f127903l = throwApiDataEmptyException;
        return this;
    }

    /* renamed from: n */
    public C33346i m135179n(boolean trustServerCertificate) {
        this.f127892a = trustServerCertificate;
        return this;
    }

    /* renamed from: o */
    public C33346i m135180o(long milliseconds) {
        this.f127902k = milliseconds;
        return this;
    }
}
