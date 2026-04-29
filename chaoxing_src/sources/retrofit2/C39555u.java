package retrofit2;

import java.io.IOException;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.AbstractC38244v;
import okio.BufferedSource;
import okio.C38204i1;
import okio.C38223l;
import okio.C38239s0;
import okio.InterfaceC38198g1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39555u<T> implements InterfaceC39530d<T> {

    /* renamed from: a */
    public final C39531d0 f143494a;

    /* renamed from: b */
    public final Object f143495b;

    /* renamed from: c */
    public final Object[] f143496c;

    /* renamed from: d */
    public final Call.Factory f143497d;

    /* renamed from: e */
    public final InterfaceC39540i<ResponseBody, T> f143498e;

    /* renamed from: f */
    public volatile boolean f143499f;

    /* renamed from: g */
    @GuardedBy("this")
    @Nullable
    public Call f143500g;

    /* renamed from: h */
    @GuardedBy("this")
    @Nullable
    public Throwable f143501h;

    /* renamed from: i */
    @GuardedBy("this")
    public boolean f143502i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.u$a */
    public class a implements Callback {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39534f f143503a;

        public a(InterfaceC39534f interfaceC39534f) {
            this.f143503a = interfaceC39534f;
        }

        /* renamed from: a */
        public final void m160500a(Throwable th2) {
            try {
                this.f143503a.mo848a(C39555u.this, th2);
            } catch (Throwable th3) {
                C39543j0.m160478t(th3);
                th3.printStackTrace();
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            try {
                try {
                    this.f143503a.mo849b(C39555u.this, C39555u.this.m160499d(response));
                } catch (Throwable th2) {
                    C39543j0.m160478t(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                C39543j0.m160478t(th3);
                m160500a(th3);
            }
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            m160500a(iOException);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.u$b */
    public static final class b extends ResponseBody {

        /* renamed from: f */
        public final ResponseBody f143505f;

        /* renamed from: g */
        public final BufferedSource f143506g;

        /* renamed from: h */
        @Nullable
        public IOException f143507h;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: retrofit2.u$b$a */
        public class a extends AbstractC38244v {
            public a(InterfaceC38198g1 interfaceC38198g1) {
                super(interfaceC38198g1);
            }

            @Override // okio.AbstractC38244v, okio.InterfaceC38198g1
            public long read(C38223l c38223l, long j11) throws IOException {
                try {
                    return super.read(c38223l, j11);
                } catch (IOException e11) {
                    b.this.f143507h = e11;
                    throw e11;
                }
            }
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f143505f.close();
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.f143505f.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.f143505f.contentType();
        }

        /* renamed from: g */
        public void m160501g() throws IOException {
            IOException iOException = this.f143507h;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // okhttp3.ResponseBody
        public BufferedSource source() {
            return this.f143506g;
        }

        public b(ResponseBody responseBody) {
            this.f143505f = responseBody;
            this.f143506g = C38239s0.m157770e(new a(responseBody.source()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.u$c */
    public static final class c extends ResponseBody {

        /* renamed from: f */
        @Nullable
        public final MediaType f143509f;

        /* renamed from: g */
        public final long f143510g;

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.f143510g;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.f143509f;
        }

        @Override // okhttp3.ResponseBody
        public BufferedSource source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }

        public c(@Nullable MediaType mediaType, long j11) {
            this.f143509f = mediaType;
            this.f143510g = j11;
        }
    }

    @Override // retrofit2.InterfaceC39530d
    public void cancel() {
        Call call;
        this.f143499f = true;
        synchronized (this) {
            call = this.f143500g;
        }
        if (call != null) {
            call.cancel();
        }
    }

    @Override // retrofit2.InterfaceC39530d
    public C39533e0<T> execute() throws IOException {
        Call callM160498c;
        synchronized (this) {
            if (this.f143502i) {
                throw new IllegalStateException("Already executed.");
            }
            this.f143502i = true;
            callM160498c = m160498c();
        }
        if (this.f143499f) {
            callM160498c.cancel();
        }
        return m160499d(callM160498c.execute());
    }

    @Override // retrofit2.InterfaceC39530d
    public synchronized boolean isExecuted() {
        return this.f143502i;
    }

    @Override // retrofit2.InterfaceC39530d
    public synchronized Request request() {
        try {
        } catch (IOException e11) {
            throw new RuntimeException("Unable to create request.", e11);
        }
        return m160498c().request();
    }

    @Override // retrofit2.InterfaceC39530d
    public synchronized C38204i1 timeout() {
        try {
        } catch (IOException e11) {
            throw new RuntimeException("Unable to create call.", e11);
        }
        return m160498c().timeout();
    }

    @Override // retrofit2.InterfaceC39530d
    /* renamed from: a, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C39555u<T> clone() {
        return new C39555u<>(this.f143494a, this.f143495b, this.f143496c, this.f143497d, this.f143498e);
    }

    /* renamed from: b */
    public final Call m160497b() throws IOException {
        Call callNewCall = this.f143497d.newCall(this.f143494a.m160394a(this.f143495b, this.f143496c));
        if (callNewCall != null) {
            return callNewCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    @GuardedBy("this")
    /* renamed from: c */
    public final Call m160498c() throws IOException {
        Call call = this.f143500g;
        if (call != null) {
            return call;
        }
        Throwable th2 = this.f143501h;
        if (th2 != null) {
            if (th2 instanceof IOException) {
                throw ((IOException) th2);
            }
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            throw ((Error) th2);
        }
        try {
            Call callM160497b = m160497b();
            this.f143500g = callM160497b;
            return callM160497b;
        } catch (IOException | Error | RuntimeException e11) {
            C39543j0.m160478t(e11);
            this.f143501h = e11;
            throw e11;
        }
    }

    @Override // retrofit2.InterfaceC39530d
    /* renamed from: i */
    public void mo160392i(InterfaceC39534f<T> interfaceC39534f) {
        Call call;
        Throwable th2;
        Objects.requireNonNull(interfaceC39534f, "callback == null");
        synchronized (this) {
            try {
                if (this.f143502i) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f143502i = true;
                call = this.f143500g;
                th2 = this.f143501h;
                if (call == null && th2 == null) {
                    try {
                        Call callM160497b = m160497b();
                        this.f143500g = callM160497b;
                        call = callM160497b;
                    } catch (Throwable th3) {
                        th2 = th3;
                        C39543j0.m160478t(th2);
                        this.f143501h = th2;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (th2 != null) {
            interfaceC39534f.mo848a(this, th2);
            return;
        }
        if (this.f143499f) {
            call.cancel();
        }
        call.enqueue(new a(interfaceC39534f));
    }

    @Override // retrofit2.InterfaceC39530d
    public boolean isCanceled() {
        boolean z11 = true;
        if (this.f143499f) {
            return true;
        }
        synchronized (this) {
            try {
                Call call = this.f143500g;
                if (call == null || !call.isCanceled()) {
                    z11 = false;
                }
            } finally {
            }
        }
        return z11;
    }

    public C39555u(C39531d0 c39531d0, Object obj, Object[] objArr, Call.Factory factory, InterfaceC39540i<ResponseBody, T> interfaceC39540i) {
        this.f143494a = c39531d0;
        this.f143495b = obj;
        this.f143496c = objArr;
        this.f143497d = factory;
        this.f143498e = interfaceC39540i;
    }

    /* renamed from: d */
    public C39533e0<T> m160499d(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        Response responseBuild = response.newBuilder().body(new c(responseBodyBody.contentType(), responseBodyBody.contentLength())).build();
        int iCode = responseBuild.code();
        if (iCode >= 200 && iCode < 300) {
            if (iCode != 204 && iCode != 205) {
                b bVar = new b(responseBodyBody);
                try {
                    return C39533e0.m160412m(this.f143498e.mo19124b(bVar), responseBuild);
                } catch (RuntimeException e11) {
                    bVar.m160501g();
                    throw e11;
                }
            }
            responseBodyBody.close();
            return C39533e0.m160412m(null, responseBuild);
        }
        try {
            return C39533e0.m160408d(C39543j0.m160459a(responseBodyBody), responseBuild);
        } finally {
            responseBodyBody.close();
        }
    }
}
