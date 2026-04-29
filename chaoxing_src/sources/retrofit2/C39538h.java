package retrofit2;

import android.annotation.TargetApi;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.InterfaceC39532e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(24)
@IgnoreJRERequirement
/* renamed from: retrofit2.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39538h extends InterfaceC39532e.a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @IgnoreJRERequirement
    /* renamed from: retrofit2.h$a */
    public static final class a<R> implements InterfaceC39532e<R, CompletableFuture<R>> {

        /* renamed from: a */
        public final Type f143451a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @IgnoreJRERequirement
        /* renamed from: retrofit2.h$a$a, reason: collision with other inner class name */
        public class C42282a implements InterfaceC39534f<R> {

            /* renamed from: a */
            public final CompletableFuture<R> f143452a;

            public C42282a(CompletableFuture<R> completableFuture) {
                this.f143452a = completableFuture;
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: a */
            public void mo848a(InterfaceC39530d<R> interfaceC39530d, Throwable th2) {
                this.f143452a.completeExceptionally(th2);
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: b */
            public void mo849b(InterfaceC39530d<R> interfaceC39530d, C39533e0<R> c39533e0) {
                if (c39533e0.m160417g()) {
                    this.f143452a.complete(c39533e0.m160413a());
                } else {
                    this.f143452a.completeExceptionally(new HttpException(c39533e0));
                }
            }
        }

        @Override // retrofit2.InterfaceC39532e
        /* renamed from: a */
        public Type mo135157a() {
            return this.f143451a;
        }

        @Override // retrofit2.InterfaceC39532e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<R> mo135158b(InterfaceC39530d<R> interfaceC39530d) {
            b bVar = new b(interfaceC39530d);
            interfaceC39530d.mo160392i(new C42282a(bVar));
            return bVar;
        }

        public a(Type type) {
            this.f143451a = type;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @IgnoreJRERequirement
    /* renamed from: retrofit2.h$b */
    public static final class b<T> extends CompletableFuture<T> {

        /* renamed from: a */
        public final InterfaceC39530d<?> f143454a;

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z11) {
            if (z11) {
                this.f143454a.cancel();
            }
            return super.cancel(z11);
        }

        public b(InterfaceC39530d<?> interfaceC39530d) {
            this.f143454a = interfaceC39530d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @IgnoreJRERequirement
    /* renamed from: retrofit2.h$c */
    public static final class c<R> implements InterfaceC39532e<R, CompletableFuture<C39533e0<R>>> {

        /* renamed from: a */
        public final Type f143455a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @IgnoreJRERequirement
        /* renamed from: retrofit2.h$c$a */
        public class a implements InterfaceC39534f<R> {

            /* renamed from: a */
            public final CompletableFuture<C39533e0<R>> f143456a;

            public a(CompletableFuture<C39533e0<R>> completableFuture) {
                this.f143456a = completableFuture;
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: a */
            public void mo848a(InterfaceC39530d<R> interfaceC39530d, Throwable th2) {
                this.f143456a.completeExceptionally(th2);
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: b */
            public void mo849b(InterfaceC39530d<R> interfaceC39530d, C39533e0<R> c39533e0) {
                this.f143456a.complete(c39533e0);
            }
        }

        @Override // retrofit2.InterfaceC39532e
        /* renamed from: a */
        public Type mo135157a() {
            return this.f143455a;
        }

        @Override // retrofit2.InterfaceC39532e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<C39533e0<R>> mo135158b(InterfaceC39530d<R> interfaceC39530d) {
            b bVar = new b(interfaceC39530d);
            interfaceC39530d.mo160392i(new a(bVar));
            return bVar;
        }

        public c(Type type) {
            this.f143455a = type;
        }
    }

    @Override // retrofit2.InterfaceC39532e.a
    @Nullable
    /* renamed from: a */
    public InterfaceC39532e<?, ?> mo135165a(Type type, Annotation[] annotationArr, C39535f0 c39535f0) {
        if (InterfaceC39532e.a.m160406c(type) != C39536g.m160448a()) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type typeM160405b = InterfaceC39532e.a.m160405b(0, (ParameterizedType) type);
            if (InterfaceC39532e.a.m160406c(typeM160405b) != C39533e0.class) {
                return new a(typeM160405b);
            }
            if (typeM160405b instanceof ParameterizedType) {
                return new c(InterfaceC39532e.a.m160405b(0, (ParameterizedType) typeM160405b));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
