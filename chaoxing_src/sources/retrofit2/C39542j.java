package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.Request;
import okio.C38204i1;
import retrofit2.C39542j;
import retrofit2.InterfaceC39532e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39542j extends InterfaceC39532e.a {

    /* renamed from: a */
    @Nullable
    public final Executor f143459a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.j$a */
    public class a implements InterfaceC39532e<Object, InterfaceC39530d<?>> {

        /* renamed from: a */
        public final /* synthetic */ Type f143460a;

        /* renamed from: b */
        public final /* synthetic */ Executor f143461b;

        public a(Type type, Executor executor) {
            this.f143460a = type;
            this.f143461b = executor;
        }

        @Override // retrofit2.InterfaceC39532e
        /* renamed from: a */
        public Type mo135157a() {
            return this.f143460a;
        }

        @Override // retrofit2.InterfaceC39532e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC39530d<Object> mo135158b(InterfaceC39530d<Object> interfaceC39530d) {
            Executor executor = this.f143461b;
            return executor == null ? interfaceC39530d : new b(executor, interfaceC39530d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.j$b */
    public static final class b<T> implements InterfaceC39530d<T> {

        /* renamed from: a */
        public final Executor f143463a;

        /* renamed from: b */
        public final InterfaceC39530d<T> f143464b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: retrofit2.j$b$a */
        public class a implements InterfaceC39534f<T> {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC39534f f143465a;

            public a(InterfaceC39534f interfaceC39534f) {
                this.f143465a = interfaceC39534f;
            }

            /* renamed from: d */
            public static /* synthetic */ void m160458d(a aVar, InterfaceC39534f interfaceC39534f, C39533e0 c39533e0) {
                if (b.this.f143464b.isCanceled()) {
                    interfaceC39534f.mo848a(b.this, new IOException("Canceled"));
                } else {
                    interfaceC39534f.mo849b(b.this, c39533e0);
                }
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: a */
            public void mo848a(InterfaceC39530d<T> interfaceC39530d, final Throwable th2) {
                Executor executor = b.this.f143463a;
                final InterfaceC39534f interfaceC39534f = this.f143465a;
                executor.execute(new Runnable() { // from class: retrofit2.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC39534f.mo848a(C39542j.b.this, th2);
                    }
                });
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: b */
            public void mo849b(InterfaceC39530d<T> interfaceC39530d, final C39533e0<T> c39533e0) {
                Executor executor = b.this.f143463a;
                final InterfaceC39534f interfaceC39534f = this.f143465a;
                executor.execute(new Runnable() { // from class: retrofit2.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        C39542j.b.a.m160458d(this.f143475a, interfaceC39534f, c39533e0);
                    }
                });
            }
        }

        @Override // retrofit2.InterfaceC39530d
        public void cancel() {
            this.f143464b.cancel();
        }

        @Override // retrofit2.InterfaceC39530d
        public InterfaceC39530d<T> clone() {
            return new b(this.f143463a, this.f143464b.clone());
        }

        @Override // retrofit2.InterfaceC39530d
        public C39533e0<T> execute() throws IOException {
            return this.f143464b.execute();
        }

        @Override // retrofit2.InterfaceC39530d
        /* renamed from: i */
        public void mo160392i(InterfaceC39534f<T> interfaceC39534f) {
            Objects.requireNonNull(interfaceC39534f, "callback == null");
            this.f143464b.mo160392i(new a(interfaceC39534f));
        }

        @Override // retrofit2.InterfaceC39530d
        public boolean isCanceled() {
            return this.f143464b.isCanceled();
        }

        @Override // retrofit2.InterfaceC39530d
        public boolean isExecuted() {
            return this.f143464b.isExecuted();
        }

        @Override // retrofit2.InterfaceC39530d
        public Request request() {
            return this.f143464b.request();
        }

        @Override // retrofit2.InterfaceC39530d
        public C38204i1 timeout() {
            return this.f143464b.timeout();
        }

        public b(Executor executor, InterfaceC39530d<T> interfaceC39530d) {
            this.f143463a = executor;
            this.f143464b = interfaceC39530d;
        }
    }

    public C39542j(@Nullable Executor executor) {
        this.f143459a = executor;
    }

    @Override // retrofit2.InterfaceC39532e.a
    @Nullable
    /* renamed from: a */
    public InterfaceC39532e<?, ?> mo135165a(Type type, Annotation[] annotationArr, C39535f0 c39535f0) {
        Executor executor = null;
        if (InterfaceC39532e.a.m160406c(type) != InterfaceC39530d.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type typeM160465g = C39543j0.m160465g(0, (ParameterizedType) type);
            if (!C39543j0.m160470l(annotationArr, InterfaceC39539h0.class)) {
                executor = this.f143459a;
            }
            return new a(typeM160465g, executor);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
