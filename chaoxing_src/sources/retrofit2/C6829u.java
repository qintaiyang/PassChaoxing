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
import okio.BufferedSource;
import okio.g1;
import okio.i1;
import okio.s0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6829u<T> implements InterfaceC6804d<T> {

    /* renamed from: a */
    public final C6805d0 f20508a;

    /* renamed from: b */
    public final Object f20509b;

    /* renamed from: c */
    public final Object[] f20510c;

    /* renamed from: d */
    public final Call.Factory f20511d;

    /* renamed from: e */
    public final InterfaceC6814i<ResponseBody, T> f20512e;

    /* renamed from: f */
    public volatile boolean f20513f;

    /* renamed from: g */
    @GuardedBy("this")
    @Nullable
    public Call f20514g;

    /* renamed from: h */
    @GuardedBy("this")
    @Nullable
    public Throwable f20515h;

    /* renamed from: i */
    @GuardedBy("this")
    public boolean f20516i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.u$a */
    public class a implements Callback {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6808f f20517a;

        public a(InterfaceC6808f interfaceC6808f) {
            this.f20517a = interfaceC6808f;
        }

        /* renamed from: a */
        public final void m22370a(Throwable th) {
            try {
                this.f20517a.mo1968a(C6829u.this, th);
            } catch (Throwable th2) {
                C6817j0.m22348t(th2);
                th2.printStackTrace();
            }
        }

        public void onResponse(Call call, Response response) {
            try {
                try {
                    this.f20517a.mo1969b(C6829u.this, C6829u.this.m22369d(response));
                } catch (Throwable th) {
                    C6817j0.m22348t(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                C6817j0.m22348t(th2);
                m22370a(th2);
            }
        }

        public void onFailure(Call call, IOException iOException) {
            m22370a(iOException);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.u$b */
    public static final class b extends ResponseBody {

        /* renamed from: f */
        public final ResponseBody f20519f;

        /* renamed from: g */
        public final BufferedSource f20520g;

        /* renamed from: h */
        @Nullable
        public IOException f20521h;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: retrofit2.u$b$a */
        public class a extends okio.v {
            public a(g1 g1Var) {
                super(g1Var);
            }

            public long read(okio.l lVar, long j9) throws IOException {
                try {
                    return super.read(lVar, j9);
                } catch (IOException e10) {
                    b.this.f20521h = e10;
                    throw e10;
                }
            }
        }

        public void close() {
            this.f20519f.close();
        }

        public long contentLength() {
            return this.f20519f.contentLength();
        }

        public MediaType contentType() {
            return this.f20519f.contentType();
        }

        /* renamed from: g */
        public void m22371g() throws IOException {
            IOException iOException = this.f20521h;
            if (iOException != null) {
                throw iOException;
            }
        }

        public BufferedSource source() {
            return this.f20520g;
        }

        public b(ResponseBody responseBody) {
            this.f20519f = responseBody;
            this.f20520g = s0.e(new a(responseBody.source()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.u$c */
    public static final class c extends ResponseBody {

        /* renamed from: f */
        @Nullable
        public final MediaType f20523f;

        /* renamed from: g */
        public final long f20524g;

        public long contentLength() {
            return this.f20524g;
        }

        public MediaType contentType() {
            return this.f20523f;
        }

        public BufferedSource source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }

        public c(@Nullable MediaType mediaType, long j9) {
            this.f20523f = mediaType;
            this.f20524g = j9;
        }
    }

    @Override // retrofit2.InterfaceC6804d
    public void cancel() {
        Call call;
        this.f20513f = true;
        synchronized (this) {
            call = this.f20514g;
        }
        if (call != null) {
            call.cancel();
        }
    }

    @Override // retrofit2.InterfaceC6804d
    public C6807e0<T> execute() throws IOException {
        Call callM22368c;
        synchronized (this) {
            if (this.f20516i) {
                throw new IllegalStateException("Already executed.");
            }
            this.f20516i = true;
            callM22368c = m22368c();
        }
        if (this.f20513f) {
            callM22368c.cancel();
        }
        return m22369d(callM22368c.execute());
    }

    @Override // retrofit2.InterfaceC6804d
    public synchronized boolean isExecuted() {
        return this.f20516i;
    }

    @Override // retrofit2.InterfaceC6804d
    public synchronized Request request() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create request.", e10);
        }
        return m22368c().request();
    }

    @Override // retrofit2.InterfaceC6804d
    public synchronized i1 timeout() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create call.", e10);
        }
        return m22368c().timeout();
    }

    @Override // retrofit2.InterfaceC6804d
    /* renamed from: a, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C6829u<T> clone() {
        return new C6829u<>(this.f20508a, this.f20509b, this.f20510c, this.f20511d, this.f20512e);
    }

    /* renamed from: b */
    public final Call m22367b() throws IOException {
        Call callNewCall = this.f20511d.newCall(this.f20508a.m22263a(this.f20509b, this.f20510c));
        if (callNewCall != null) {
            return callNewCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    @GuardedBy("this")
    /* renamed from: c */
    public final Call m22368c() throws IOException {
        Call call = this.f20514g;
        if (call != null) {
            return call;
        }
        Throwable th = this.f20515h;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            Call callM22367b = m22367b();
            this.f20514g = callM22367b;
            return callM22367b;
        } catch (IOException | Error | RuntimeException e10) {
            C6817j0.m22348t(e10);
            this.f20515h = e10;
            throw e10;
        }
    }

    @Override // retrofit2.InterfaceC6804d
    /* renamed from: i */
    public void mo22261i(InterfaceC6808f<T> interfaceC6808f) {
        Call call;
        Throwable th;
        Objects.requireNonNull(interfaceC6808f, "callback == null");
        synchronized (this) {
            try {
                if (this.f20516i) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f20516i = true;
                call = this.f20514g;
                th = this.f20515h;
                if (call == null && th == null) {
                    try {
                        Call callM22367b = m22367b();
                        this.f20514g = callM22367b;
                        call = callM22367b;
                    } catch (Throwable th2) {
                        th = th2;
                        C6817j0.m22348t(th);
                        this.f20515h = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            interfaceC6808f.mo1968a(this, th);
            return;
        }
        if (this.f20513f) {
            call.cancel();
        }
        call.enqueue(new a(interfaceC6808f));
    }

    @Override // retrofit2.InterfaceC6804d
    public boolean isCanceled() {
        boolean z9 = true;
        if (this.f20513f) {
            return true;
        }
        synchronized (this) {
            try {
                Call call = this.f20514g;
                if (call == null || !call.isCanceled()) {
                    z9 = false;
                }
            } finally {
            }
        }
        return z9;
    }

    public C6829u(C6805d0 c6805d0, Object obj, Object[] objArr, Call.Factory factory, InterfaceC6814i<ResponseBody, T> interfaceC6814i) {
        this.f20508a = c6805d0;
        this.f20509b = obj;
        this.f20510c = objArr;
        this.f20511d = factory;
        this.f20512e = interfaceC6814i;
    }

    /* renamed from: d */
    public C6807e0<T> m22369d(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        Response responseBuild = response.newBuilder().body(new c(responseBodyBody.contentType(), responseBodyBody.contentLength())).build();
        int iCode = responseBuild.code();
        if (iCode >= 200 && iCode < 300) {
            if (iCode != 204 && iCode != 205) {
                b bVar = new b(responseBodyBody);
                try {
                    return C6807e0.m22281m(this.f20512e.mo15864b(bVar), responseBuild);
                } catch (RuntimeException e10) {
                    bVar.m22371g();
                    throw e10;
                }
            }
            responseBodyBody.close();
            return C6807e0.m22281m(null, responseBuild);
        }
        try {
            return C6807e0.m22277d(C6817j0.m22329a(responseBodyBody), responseBuild);
        } finally {
            responseBodyBody.close();
        }
    }
}
