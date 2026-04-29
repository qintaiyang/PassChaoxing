package kotlin.coroutines;

import androidx.activity.C0264s;
import kotlin.InterfaceC35332b1;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
/* renamed from: kotlin.coroutines.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35447f extends InterfaceC35450i.b {

    /* renamed from: v0 */
    @NotNull
    public static final b f133496v0 = b.f133497a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.coroutines.f$a */
    public static final class a {
        /* renamed from: a */
        public static <R> R m143511a(@NotNull InterfaceC35447f interfaceC35447f, R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35450i.b, ? extends R> operation) {
            C35645f0.m144276p(operation, "operation");
            return (R) InterfaceC35450i.b.a.m143529a(interfaceC35447f, r11, operation);
        }

        @Nullable
        /* renamed from: b */
        public static <E extends InterfaceC35450i.b> E m143512b(@NotNull InterfaceC35447f interfaceC35447f, @NotNull InterfaceC35450i.c<E> key) {
            C35645f0.m144276p(key, "key");
            if (!(key instanceof AbstractC35443b)) {
                if (InterfaceC35447f.f133496v0 != key) {
                    return null;
                }
                C35645f0.m144274n(interfaceC35447f, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return interfaceC35447f;
            }
            AbstractC35443b abstractC35443b = (AbstractC35443b) key;
            if (abstractC35443b.m143509a(interfaceC35447f.getKey())) {
                E e11 = (E) abstractC35443b.m143510b(interfaceC35447f);
                if (C0264s.m968a(e11)) {
                    return e11;
                }
            }
            return null;
        }

        @NotNull
        /* renamed from: c */
        public static InterfaceC35450i m143513c(@NotNull InterfaceC35447f interfaceC35447f, @NotNull InterfaceC35450i.c<?> key) {
            C35645f0.m144276p(key, "key");
            if (!(key instanceof AbstractC35443b)) {
                return InterfaceC35447f.f133496v0 == key ? EmptyCoroutineContext.INSTANCE : interfaceC35447f;
            }
            AbstractC35443b abstractC35443b = (AbstractC35443b) key;
            return (!abstractC35443b.m143509a(interfaceC35447f.getKey()) || abstractC35443b.m143510b(interfaceC35447f) == null) ? interfaceC35447f : EmptyCoroutineContext.INSTANCE;
        }

        @NotNull
        /* renamed from: d */
        public static InterfaceC35450i m143514d(@NotNull InterfaceC35447f interfaceC35447f, @NotNull InterfaceC35450i context) {
            C35645f0.m144276p(context, "context");
            return InterfaceC35450i.b.a.m143532d(interfaceC35447f, context);
        }

        /* renamed from: e */
        public static void m143515e(@NotNull InterfaceC35447f interfaceC35447f, @NotNull InterfaceC35446e<?> continuation) {
            C35645f0.m144276p(continuation, "continuation");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.coroutines.f$b */
    public static final class b implements InterfaceC35450i.c<InterfaceC35447f> {

        /* renamed from: a */
        public static final /* synthetic */ b f133497a = new b();
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    @Nullable
    <E extends InterfaceC35450i.b> E get(@NotNull InterfaceC35450i.c<E> cVar);

    @NotNull
    <T> InterfaceC35446e<T> interceptContinuation(@NotNull InterfaceC35446e<? super T> interfaceC35446e);

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    @NotNull
    InterfaceC35450i minusKey(@NotNull InterfaceC35450i.c<?> cVar);

    void releaseInterceptedContinuation(@NotNull InterfaceC35446e<?> interfaceC35446e);
}
