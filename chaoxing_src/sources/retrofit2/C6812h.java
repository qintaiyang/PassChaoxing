package retrofit2;

import android.annotation.TargetApi;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.InterfaceC6806e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(24)
@IgnoreJRERequirement
/* renamed from: retrofit2.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6812h extends InterfaceC6806e.a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @IgnoreJRERequirement
    /* renamed from: retrofit2.h$a */
    public static final class a<R> implements InterfaceC6806e<R, CompletableFuture<R>> {

        /* renamed from: a */
        public final Type f20465a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @IgnoreJRERequirement
        /* renamed from: retrofit2.h$a$a, reason: collision with other inner class name */
        public class C7994a implements InterfaceC6808f<R> {

            /* renamed from: a */
            public final CompletableFuture<R> f20466a;

            public C7994a(CompletableFuture<R> completableFuture) {
                this.f20466a = completableFuture;
            }

            @Override // retrofit2.InterfaceC6808f
            /* renamed from: a */
            public void mo1968a(InterfaceC6804d<R> interfaceC6804d, Throwable th) {
                kotlinx.coroutines.future.b.a(this.f20466a, th);
            }

            @Override // retrofit2.InterfaceC6808f
            /* renamed from: b */
            public void mo1969b(InterfaceC6804d<R> interfaceC6804d, C6807e0<R> c6807e0) {
                if (c6807e0.m22286g()) {
                    kotlinx.coroutines.future.a.a(this.f20466a, c6807e0.m22282a());
                } else {
                    kotlinx.coroutines.future.b.a(this.f20466a, new HttpException(c6807e0));
                }
            }
        }

        @Override // retrofit2.InterfaceC6806e
        /* renamed from: a */
        public Type mo22233a() {
            return this.f20465a;
        }

        @Override // retrofit2.InterfaceC6806e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<R> mo22234b(InterfaceC6804d<R> interfaceC6804d) {
            b bVar = new b(interfaceC6804d);
            interfaceC6804d.mo22261i(new C7994a(bVar));
            return bVar;
        }

        public a(Type type) {
            this.f20465a = type;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @IgnoreJRERequirement
    /* renamed from: retrofit2.h$b */
    public static final class b<T> extends CompletableFuture<T> {

        /* renamed from: a */
        public final InterfaceC6804d<?> f20468a;

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z9) {
            if (z9) {
                this.f20468a.cancel();
            }
            return super.cancel(z9);
        }

        public b(InterfaceC6804d<?> interfaceC6804d) {
            this.f20468a = interfaceC6804d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @IgnoreJRERequirement
    /* renamed from: retrofit2.h$c */
    public static final class c<R> implements InterfaceC6806e<R, CompletableFuture<C6807e0<R>>> {

        /* renamed from: a */
        public final Type f20469a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @IgnoreJRERequirement
        /* renamed from: retrofit2.h$c$a */
        public class a implements InterfaceC6808f<R> {

            /* renamed from: a */
            public final CompletableFuture<C6807e0<R>> f20470a;

            public a(CompletableFuture<C6807e0<R>> completableFuture) {
                this.f20470a = completableFuture;
            }

            @Override // retrofit2.InterfaceC6808f
            /* renamed from: a */
            public void mo1968a(InterfaceC6804d<R> interfaceC6804d, Throwable th) {
                kotlinx.coroutines.future.b.a(this.f20470a, th);
            }

            @Override // retrofit2.InterfaceC6808f
            /* renamed from: b */
            public void mo1969b(InterfaceC6804d<R> interfaceC6804d, C6807e0<R> c6807e0) {
                kotlinx.coroutines.future.a.a(this.f20470a, c6807e0);
            }
        }

        @Override // retrofit2.InterfaceC6806e
        /* renamed from: a */
        public Type mo22233a() {
            return this.f20469a;
        }

        @Override // retrofit2.InterfaceC6806e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<C6807e0<R>> mo22234b(InterfaceC6804d<R> interfaceC6804d) {
            b bVar = new b(interfaceC6804d);
            interfaceC6804d.mo22261i(new a(bVar));
            return bVar;
        }

        public c(Type type) {
            this.f20469a = type;
        }
    }

    @Override // retrofit2.InterfaceC6806e.a
    @Nullable
    /* renamed from: a */
    public InterfaceC6806e<?, ?> mo22238a(Type type, Annotation[] annotationArr, C6809f0 c6809f0) {
        if (InterfaceC6806e.a.m22275c(type) != C6810g.m22317a()) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type typeM22274b = InterfaceC6806e.a.m22274b(0, (ParameterizedType) type);
            if (InterfaceC6806e.a.m22275c(typeM22274b) != C6807e0.class) {
                return new a(typeM22274b);
            }
            if (typeM22274b instanceof ParameterizedType) {
                return new c(InterfaceC6806e.a.m22274b(0, (ParameterizedType) typeM22274b));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
