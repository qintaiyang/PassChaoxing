package kotlinx.coroutines.internal;

import androidx.concurrent.futures.C0995a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37239y1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAtomic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Atomic.kt\nkotlinx/coroutines/internal/AtomicOp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
@InterfaceC37239y1
/* renamed from: kotlinx.coroutines.internal.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37033b<T> extends AbstractC37047h0 {

    /* renamed from: a */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137181a = AtomicReferenceFieldUpdater.newUpdater(AbstractC37033b.class, Object.class, "_consensus");

    @InterfaceC38939x
    @Nullable
    private volatile Object _consensus = C37030a.f137176a;

    /* renamed from: c */
    public abstract void mo152424c(T t11, @Nullable Object obj);

    @Nullable
    /* renamed from: e */
    public abstract Object mo151076e(T t11);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.AbstractC37047h0
    @Nullable
    /* renamed from: b */
    public final Object mo152438b(@Nullable Object obj) {
        Object objM152439d = f137181a.get(this);
        if (objM152439d == C37030a.f137176a) {
            objM152439d = m152439d(mo151076e(obj));
        }
        mo152424c(obj, objM152439d);
        return objM152439d;
    }

    /* renamed from: d */
    public final Object m152439d(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137181a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        Object obj3 = C37030a.f137176a;
        return obj2 != obj3 ? obj2 : C0995a.m1537a(atomicReferenceFieldUpdater, this, obj3, obj) ? obj : atomicReferenceFieldUpdater.get(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.AbstractC37047h0
    @NotNull
    /* renamed from: a */
    public AbstractC37033b<?> mo152437a() {
        return this;
    }
}
