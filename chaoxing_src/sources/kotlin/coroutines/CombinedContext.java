package kotlin.coroutines;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
@InterfaceC35673t0({"SMAP\nCoroutineContextImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n1#2:201\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CombinedContext implements InterfaceC35450i, Serializable {

    @NotNull
    private final InterfaceC35450i.b element;

    @NotNull
    private final InterfaceC35450i left;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCoroutineContextImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext$Serialized\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,200:1\n12883#2,3:201\n*S KotlinDebug\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext$Serialized\n*L\n197#1:201,3\n*E\n"})
    public static final class Serialized implements Serializable {

        @NotNull
        public static final C35441a Companion = new C35441a(null);
        private static final long serialVersionUID = 0;

        @NotNull
        private final InterfaceC35450i[] elements;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.coroutines.CombinedContext$Serialized$a */
        public static final class C35441a {
            public /* synthetic */ C35441a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C35441a() {
            }
        }

        public Serialized(@NotNull InterfaceC35450i[] elements) {
            C35645f0.m144276p(elements, "elements");
            this.elements = elements;
        }

        private final Object readResolve() {
            InterfaceC35450i[] interfaceC35450iArr = this.elements;
            InterfaceC35450i interfaceC35450iPlus = EmptyCoroutineContext.INSTANCE;
            for (InterfaceC35450i interfaceC35450i : interfaceC35450iArr) {
                interfaceC35450iPlus = interfaceC35450iPlus.plus(interfaceC35450i);
            }
            return interfaceC35450iPlus;
        }

        @NotNull
        public final InterfaceC35450i[] getElements() {
            return this.elements;
        }
    }

    private final int size() {
        int i11 = 2;
        CombinedContext combinedContext = this;
        while (true) {
            InterfaceC35450i interfaceC35450i = combinedContext.left;
            combinedContext = interfaceC35450i instanceof CombinedContext ? (CombinedContext) interfaceC35450i : null;
            if (combinedContext == null) {
                return i11;
            }
            i11++;
        }
    }

    public CombinedContext(@NotNull InterfaceC35450i left, @NotNull InterfaceC35450i.b element) {
        C35645f0.m144276p(left, "left");
        C35645f0.m144276p(element, "element");
        this.left = left;
        this.element = element;
    }

    private final boolean containsAll(CombinedContext combinedContext) {
        while (contains(combinedContext.element)) {
            InterfaceC35450i interfaceC35450i = combinedContext.left;
            if (!(interfaceC35450i instanceof CombinedContext)) {
                C35645f0.m144274n(interfaceC35450i, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return contains((InterfaceC35450i.b) interfaceC35450i);
            }
            combinedContext = (CombinedContext) interfaceC35450i;
        }
        return false;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toString$lambda$2(String acc, InterfaceC35450i.b element) {
        C35645f0.m144276p(acc, "acc");
        C35645f0.m144276p(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C35487h2 writeReplace$lambda$3(InterfaceC35450i[] interfaceC35450iArr, Ref.IntRef intRef, C35487h2 c35487h2, InterfaceC35450i.b element) {
        C35645f0.m144276p(c35487h2, "<unused var>");
        C35645f0.m144276p(element, "element");
        int i11 = intRef.element;
        intRef.element = i11 + 1;
        interfaceC35450iArr[i11] = element;
        return C35487h2.f133515a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombinedContext)) {
            return false;
        }
        CombinedContext combinedContext = (CombinedContext) obj;
        return combinedContext.size() == size() && combinedContext.containsAll(this);
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    public <R> R fold(R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35450i.b, ? extends R> operation) {
        C35645f0.m144276p(operation, "operation");
        return operation.invoke((Object) this.left.fold(r11, operation), this.element);
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @Nullable
    public <E extends InterfaceC35450i.b> E get(@NotNull InterfaceC35450i.c<E> key) {
        C35645f0.m144276p(key, "key");
        CombinedContext combinedContext = this;
        while (true) {
            E e11 = (E) combinedContext.element.get(key);
            if (e11 != null) {
                return e11;
            }
            InterfaceC35450i interfaceC35450i = combinedContext.left;
            if (!(interfaceC35450i instanceof CombinedContext)) {
                return (E) interfaceC35450i.get(key);
            }
            combinedContext = (CombinedContext) interfaceC35450i;
        }
    }

    public int hashCode() {
        return this.left.hashCode() + this.element.hashCode();
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i minusKey(@NotNull InterfaceC35450i.c<?> key) {
        C35645f0.m144276p(key, "key");
        if (this.element.get(key) != null) {
            return this.left;
        }
        InterfaceC35450i interfaceC35450iMinusKey = this.left.minusKey(key);
        return interfaceC35450iMinusKey == this.left ? this : interfaceC35450iMinusKey == EmptyCoroutineContext.INSTANCE ? this.element : new CombinedContext(interfaceC35450iMinusKey, this.element);
    }

    @NotNull
    public String toString() {
        return '[' + ((String) fold("", new InterfaceC39214p() { // from class: kotlin.coroutines.d
            @Override // q50.InterfaceC39214p
            public final Object invoke(Object obj, Object obj2) {
                return CombinedContext.toString$lambda$2((String) obj, (InterfaceC35450i.b) obj2);
            }
        })) + ']';
    }

    private final boolean contains(InterfaceC35450i.b bVar) {
        return C35645f0.m144267g(get(bVar.getKey()), bVar);
    }

    private final Object writeReplace() {
        int size = size();
        final InterfaceC35450i[] interfaceC35450iArr = new InterfaceC35450i[size];
        final Ref.IntRef intRef = new Ref.IntRef();
        fold(C35487h2.f133515a, new InterfaceC39214p() { // from class: kotlin.coroutines.c
            @Override // q50.InterfaceC39214p
            public final Object invoke(Object obj, Object obj2) {
                return CombinedContext.writeReplace$lambda$3(interfaceC35450iArr, intRef, (C35487h2) obj, (InterfaceC35450i.b) obj2);
            }
        });
        if (intRef.element == size) {
            return new Serialized(interfaceC35450iArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i plus(@NotNull InterfaceC35450i interfaceC35450i) {
        return InterfaceC35450i.a.m143527b(this, interfaceC35450i);
    }
}
