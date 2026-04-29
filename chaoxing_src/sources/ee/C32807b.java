package ee;

import com.chaoxing.android.http1.log.C6320b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import de.AbstractC32521e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionPool;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import p010a9.C0112b;
import p1078x9.AbstractC41343c;
import p1115y9.C41617a;
import p624he.C33628d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* renamed from: ee.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32807b {

    /* renamed from: i */
    public static final long f126445i = TimeUnit.MILLISECONDS.toSeconds(2147483647L);

    /* renamed from: j */
    public static final long f126446j = 15000;

    /* renamed from: k */
    public static final long f126447k = 30000;

    /* renamed from: l */
    public static final long f126448l = 30000;

    /* renamed from: a */
    public boolean f126449a;

    /* renamed from: b */
    public AbstractC32521e f126450b;

    /* renamed from: c */
    public ArrayList<Interceptor> f126451c;

    /* renamed from: d */
    public AbstractC41343c f126452d;

    /* renamed from: e */
    public InterfaceC32806a f126453e;

    /* renamed from: f */
    public long f126454f = 15000;

    /* renamed from: g */
    public long f126455g = 30000;

    /* renamed from: h */
    public long f126456h = 30000;

    /* renamed from: a */
    public C32807b m133385a(Interceptor... interceptors) {
        if (this.f126451c == null) {
            this.f126451c = new ArrayList<>();
        }
        if (interceptors != null && interceptors.length > 0) {
            for (Interceptor interceptor : interceptors) {
                if (interceptor != null) {
                    this.f126451c.add(interceptor);
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public OkHttpClient m133386b() {
        Interceptor interceptorMo134337a;
        OkHttpClient.Builder builderNewBuilder = NBSOkHttp3Instrumentation.init().newBuilder();
        builderNewBuilder.connectionPool(new ConnectionPool(5, 20L, TimeUnit.SECONDS));
        long j11 = this.f126454f;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builderNewBuilder.connectTimeout(j11, timeUnit);
        builderNewBuilder.readTimeout(this.f126455g, timeUnit);
        builderNewBuilder.writeTimeout(this.f126456h, timeUnit);
        AbstractC32521e abstractC32521e = this.f126450b;
        if (abstractC32521e != null) {
            builderNewBuilder.addInterceptor(abstractC32521e.mo31480a());
        }
        ArrayList<Interceptor> arrayList = this.f126451c;
        if (arrayList != null) {
            Iterator<Interceptor> it = arrayList.iterator();
            while (it.hasNext()) {
                builderNewBuilder.addInterceptor(it.next());
            }
        }
        AbstractC41343c abstractC41343c = this.f126452d;
        if (abstractC41343c != null && (interceptorMo134337a = abstractC41343c.mo134337a()) != null) {
            builderNewBuilder.addInterceptor(interceptorMo134337a);
        }
        builderNewBuilder.addInterceptor(new C6320b());
        builderNewBuilder.eventListenerFactory(new C41617a());
        InterfaceC32806a interfaceC32806a = this.f126453e;
        if (interfaceC32806a != null) {
            builderNewBuilder.cookieJar(new C32808c(interfaceC32806a));
        }
        if ((this.f126449a && C0112b.m563d()) || C0112b.m561b()) {
            C33628d.m135967a(builderNewBuilder);
        }
        return NBSOkHttp3Instrumentation.builderInit(builderNewBuilder);
    }

    /* renamed from: c */
    public boolean m133387c() {
        return this.f126449a;
    }

    /* renamed from: d */
    public C32807b m133388d(long milliseconds) {
        if (milliseconds <= 0) {
            this.f126454f = 15000L;
            return this;
        }
        long j11 = f126445i;
        if (milliseconds > j11) {
            milliseconds = j11;
        }
        this.f126454f = milliseconds;
        return this;
    }

    /* renamed from: e */
    public C32807b m133389e(InterfaceC32806a cookieHandler) {
        this.f126453e = cookieHandler;
        return this;
    }

    /* renamed from: f */
    public void m133390f(AbstractC41343c factory) {
        this.f126452d = factory;
    }

    /* renamed from: g */
    public void m133391g(AbstractC32521e headerInterceptorFactory) {
        this.f126450b = headerInterceptorFactory;
    }

    /* renamed from: h */
    public C32807b m133392h(Interceptor... interceptors) {
        ArrayList<Interceptor> arrayList = this.f126451c;
        if (arrayList == null) {
            this.f126451c = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        if (interceptors != null && interceptors.length > 0) {
            for (Interceptor interceptor : interceptors) {
                if (interceptor != null) {
                    this.f126451c.add(interceptor);
                }
            }
        }
        return this;
    }

    /* renamed from: i */
    public C32807b m133393i(long milliseconds) {
        if (milliseconds <= 0) {
            this.f126455g = 30000L;
            return this;
        }
        long j11 = f126445i;
        if (milliseconds > j11) {
            milliseconds = j11;
        }
        this.f126455g = milliseconds;
        return this;
    }

    /* renamed from: j */
    public void m133394j(boolean trustServerCertificate) {
        this.f126449a = trustServerCertificate;
    }

    /* renamed from: k */
    public C32807b m133395k(long milliseconds) {
        if (milliseconds <= 0) {
            this.f126456h = 30000L;
            return this;
        }
        long j11 = f126445i;
        if (milliseconds > j11) {
            milliseconds = j11;
        }
        this.f126456h = milliseconds;
        return this;
    }
}
