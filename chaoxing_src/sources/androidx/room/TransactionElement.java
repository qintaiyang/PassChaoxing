package androidx.room;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TransactionElement implements InterfaceC35450i.b {

    @NotNull
    public static final Key Key = new Key(null);

    @NotNull
    private final AtomicInteger referenceCount;

    @NotNull
    private final InterfaceC35447f transactionDispatcher;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Key implements InterfaceC35450i.c<TransactionElement> {
        public /* synthetic */ Key(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Key() {
        }
    }

    public TransactionElement(@NotNull InterfaceC35447f transactionDispatcher) {
        C35645f0.m144276p(transactionDispatcher, "transactionDispatcher");
        this.transactionDispatcher = transactionDispatcher;
        this.referenceCount = new AtomicInteger(0);
    }

    public final void acquire() {
        this.referenceCount.incrementAndGet();
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b
    @NotNull
    public InterfaceC35450i.c<TransactionElement> getKey() {
        return Key;
    }

    @NotNull
    public final InterfaceC35447f getTransactionDispatcher$room_runtime_release() {
        return this.transactionDispatcher;
    }

    public final void release() {
        if (this.referenceCount.decrementAndGet() < 0) {
            throw new IllegalStateException("Transaction was never started or was already released.");
        }
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    public <R> R fold(R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35450i.b, ? extends R> interfaceC39214p) {
        return (R) InterfaceC35450i.b.a.m143529a(this, r11, interfaceC39214p);
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    @Nullable
    public <E extends InterfaceC35450i.b> E get(@NotNull InterfaceC35450i.c<E> cVar) {
        return (E) InterfaceC35450i.b.a.m143530b(this, cVar);
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i minusKey(@NotNull InterfaceC35450i.c<?> cVar) {
        return InterfaceC35450i.b.a.m143531c(this, cVar);
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i plus(@NotNull InterfaceC35450i interfaceC35450i) {
        return InterfaceC35450i.b.a.m143532d(this, interfaceC35450i);
    }
}
