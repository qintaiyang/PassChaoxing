package kotlin.coroutines;

import kotlin.InterfaceC35332b1;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
/* renamed from: kotlin.coroutines.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35450i {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.coroutines.i$a */
    public static final class a {
        @NotNull
        /* renamed from: b */
        public static InterfaceC35450i m143527b(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC35450i context) {
            C35645f0.m144276p(context, "context");
            return context == EmptyCoroutineContext.INSTANCE ? interfaceC35450i : (InterfaceC35450i) context.fold(interfaceC35450i, new InterfaceC39214p() { // from class: kotlin.coroutines.h
                @Override // q50.InterfaceC39214p
                public final Object invoke(Object obj, Object obj2) {
                    return InterfaceC35450i.a.m143528c((InterfaceC35450i) obj, (InterfaceC35450i.b) obj2);
                }
            });
        }

        /* renamed from: c */
        public static InterfaceC35450i m143528c(InterfaceC35450i acc, b element) {
            C35645f0.m144276p(acc, "acc");
            C35645f0.m144276p(element, "element");
            InterfaceC35450i interfaceC35450iMinusKey = acc.minusKey(element.getKey());
            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
            if (interfaceC35450iMinusKey == emptyCoroutineContext) {
                return element;
            }
            InterfaceC35447f.b bVar = InterfaceC35447f.f133496v0;
            InterfaceC35447f interfaceC35447f = (InterfaceC35447f) interfaceC35450iMinusKey.get(bVar);
            if (interfaceC35447f == null) {
                return new CombinedContext(interfaceC35450iMinusKey, element);
            }
            InterfaceC35450i interfaceC35450iMinusKey2 = interfaceC35450iMinusKey.minusKey(bVar);
            return interfaceC35450iMinusKey2 == emptyCoroutineContext ? new CombinedContext(element, interfaceC35447f) : new CombinedContext(new CombinedContext(interfaceC35450iMinusKey2, element), interfaceC35447f);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.coroutines.i$b */
    public interface b extends InterfaceC35450i {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.coroutines.i$b$a */
        public static final class a {
            /* renamed from: a */
            public static <R> R m143529a(@NotNull b bVar, R r11, @NotNull InterfaceC39214p<? super R, ? super b, ? extends R> operation) {
                C35645f0.m144276p(operation, "operation");
                return operation.invoke(r11, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Nullable
            /* renamed from: b */
            public static <E extends b> E m143530b(@NotNull b bVar, @NotNull c<E> key) {
                C35645f0.m144276p(key, "key");
                if (!C35645f0.m144267g(bVar.getKey(), key)) {
                    return null;
                }
                C35645f0.m144274n(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            @NotNull
            /* renamed from: c */
            public static InterfaceC35450i m143531c(@NotNull b bVar, @NotNull c<?> key) {
                C35645f0.m144276p(key, "key");
                return C35645f0.m144267g(bVar.getKey(), key) ? EmptyCoroutineContext.INSTANCE : bVar;
            }

            @NotNull
            /* renamed from: d */
            public static InterfaceC35450i m143532d(@NotNull b bVar, @NotNull InterfaceC35450i context) {
                C35645f0.m144276p(context, "context");
                return a.m143527b(bVar, context);
            }
        }

        @Override // kotlin.coroutines.InterfaceC35450i
        <R> R fold(R r11, @NotNull InterfaceC39214p<? super R, ? super b, ? extends R> interfaceC39214p);

        @Override // kotlin.coroutines.InterfaceC35450i
        @Nullable
        <E extends b> E get(@NotNull c<E> cVar);

        @NotNull
        c<?> getKey();

        @Override // kotlin.coroutines.InterfaceC35450i
        @NotNull
        InterfaceC35450i minusKey(@NotNull c<?> cVar);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.coroutines.i$c */
    public interface c<E extends b> {
    }

    <R> R fold(R r11, @NotNull InterfaceC39214p<? super R, ? super b, ? extends R> interfaceC39214p);

    @Nullable
    <E extends b> E get(@NotNull c<E> cVar);

    @NotNull
    InterfaceC35450i minusKey(@NotNull c<?> cVar);

    @NotNull
    InterfaceC35450i plus(@NotNull InterfaceC35450i interfaceC35450i);
}
