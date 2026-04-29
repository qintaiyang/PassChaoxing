package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.Request;
import okio.i1;
import retrofit2.C6816j;
import retrofit2.InterfaceC6806e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6816j extends InterfaceC6806e.a {

    /* renamed from: a */
    @Nullable
    public final Executor f20473a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.j$a */
    public class a implements InterfaceC6806e<Object, InterfaceC6804d<?>> {

        /* renamed from: a */
        public final /* synthetic */ Type f20474a;

        /* renamed from: b */
        public final /* synthetic */ Executor f20475b;

        public a(Type type, Executor executor) {
            this.f20474a = type;
            this.f20475b = executor;
        }

        @Override // retrofit2.InterfaceC6806e
        /* renamed from: a */
        public Type mo22233a() {
            return this.f20474a;
        }

        @Override // retrofit2.InterfaceC6806e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC6804d<Object> mo22234b(InterfaceC6804d<Object> interfaceC6804d) {
            Executor executor = this.f20475b;
            return executor == null ? interfaceC6804d : new b(executor, interfaceC6804d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.j$b */
    public static final class b<T> implements InterfaceC6804d<T> {

        /* renamed from: a */
        public final Executor f20477a;

        /* renamed from: b */
        public final InterfaceC6804d<T> f20478b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: retrofit2.j$b$a */
        public class a implements InterfaceC6808f<T> {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC6808f f20479a;

            public a(InterfaceC6808f interfaceC6808f) {
                this.f20479a = interfaceC6808f;
            }

            /* renamed from: d */
            public static /* synthetic */ void m22328d(a aVar, InterfaceC6808f interfaceC6808f, C6807e0 c6807e0) {
                if (b.this.f20478b.isCanceled()) {
                    interfaceC6808f.mo1968a(b.this, new IOException("Canceled"));
                } else {
                    interfaceC6808f.mo1969b(b.this, c6807e0);
                }
            }

            @Override // retrofit2.InterfaceC6808f
            /* renamed from: a */
            public void mo1968a(InterfaceC6804d<T> interfaceC6804d, final Throwable th) {
                Executor executor = b.this.f20477a;
                final InterfaceC6808f interfaceC6808f = this.f20479a;
                executor.execute(new Runnable() { // from class: retrofit2.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC6808f.mo1968a(C6816j.b.this, th);
                    }
                });
            }

            @Override // retrofit2.InterfaceC6808f
            /* renamed from: b */
            public void mo1969b(InterfaceC6804d<T> interfaceC6804d, final C6807e0<T> c6807e0) {
                Executor executor = b.this.f20477a;
                final InterfaceC6808f interfaceC6808f = this.f20479a;
                executor.execute(new Runnable() { // from class: retrofit2.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6816j.b.a.m22328d(this.f20489a, interfaceC6808f, c6807e0);
                    }
                });
            }
        }

        @Override // retrofit2.InterfaceC6804d
        public void cancel() {
            this.f20478b.cancel();
        }

        @Override // retrofit2.InterfaceC6804d
        public InterfaceC6804d<T> clone() {
            return new b(this.f20477a, this.f20478b.clone());
        }

        @Override // retrofit2.InterfaceC6804d
        public C6807e0<T> execute() throws IOException {
            return this.f20478b.execute();
        }

        @Override // retrofit2.InterfaceC6804d
        /* renamed from: i */
        public void mo22261i(InterfaceC6808f<T> interfaceC6808f) {
            Objects.requireNonNull(interfaceC6808f, "callback == null");
            this.f20478b.mo22261i(new a(interfaceC6808f));
        }

        @Override // retrofit2.InterfaceC6804d
        public boolean isCanceled() {
            return this.f20478b.isCanceled();
        }

        @Override // retrofit2.InterfaceC6804d
        public boolean isExecuted() {
            return this.f20478b.isExecuted();
        }

        @Override // retrofit2.InterfaceC6804d
        public Request request() {
            return this.f20478b.request();
        }

        @Override // retrofit2.InterfaceC6804d
        public i1 timeout() {
            return this.f20478b.timeout();
        }

        public b(Executor executor, InterfaceC6804d<T> interfaceC6804d) {
            this.f20477a = executor;
            this.f20478b = interfaceC6804d;
        }
    }

    public C6816j(@Nullable Executor executor) {
        this.f20473a = executor;
    }

    @Override // retrofit2.InterfaceC6806e.a
    @Nullable
    /* renamed from: a */
    public InterfaceC6806e<?, ?> mo22238a(Type type, Annotation[] annotationArr, C6809f0 c6809f0) {
        Executor executor = null;
        if (InterfaceC6806e.a.m22275c(type) != InterfaceC6804d.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type typeM22335g = C6817j0.m22335g(0, (ParameterizedType) type);
            if (!C6817j0.m22340l(annotationArr, InterfaceC6813h0.class)) {
                executor = this.f20473a;
            }
            return new a(typeM22335g, executor);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
