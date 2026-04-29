package kotlinx.coroutines;

import h50.C33548f;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,127:1\n314#2,9:128\n323#2,2:141\n13#3:137\n19#3:140\n13579#4,2:138\n*S KotlinDebug\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll\n*L\n71#1:128,9\n71#1:141,2\n78#1:137\n90#1:140\n83#1:138,2\n*E\n"})
/* renamed from: kotlinx.coroutines.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36851e<T> {

    /* renamed from: b */
    @NotNull
    public static final AtomicIntegerFieldUpdater f136879b = AtomicIntegerFieldUpdater.newUpdater(C36851e.class, "notCompletedCount");

    /* renamed from: a */
    @NotNull
    public final InterfaceC37222u0<T>[] f136880a;

    @InterfaceC38939x
    private volatile int notCompletedCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll$AwaitAllNode\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,127:1\n11335#2:128\n11670#2,3:129\n*S KotlinDebug\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll$AwaitAllNode\n*L\n121#1:128\n121#1:129,3\n*E\n"})
    /* renamed from: kotlinx.coroutines.e$a */
    public final class a extends AbstractC37025i2 {

        /* renamed from: h */
        @NotNull
        public static final AtomicReferenceFieldUpdater f136881h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer");

        @InterfaceC38939x
        @Nullable
        private volatile Object _disposer;

        /* renamed from: e */
        @NotNull
        public final InterfaceC37109o<List<? extends T>> f136882e;

        /* renamed from: f */
        public InterfaceC37014g1 f136883f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull InterfaceC37109o<? super List<? extends T>> interfaceC37109o) {
            this.f136882e = interfaceC37109o;
        }

        @Override // kotlinx.coroutines.AbstractC36852e0
        /* renamed from: A */
        public void mo151063A(@Nullable Throwable th2) {
            if (th2 != null) {
                Object objTryResumeWithException = this.f136882e.tryResumeWithException(th2);
                if (objTryResumeWithException != null) {
                    this.f136882e.completeResume(objTryResumeWithException);
                    C36851e<T>.b bVarM151740D = m151740D();
                    if (bVarM151740D != null) {
                        bVarM151740D.m151745m();
                        return;
                    }
                    return;
                }
                return;
            }
            if (C36851e.f136879b.decrementAndGet(C36851e.this) == 0) {
                InterfaceC37109o<List<? extends T>> interfaceC37109o = this.f136882e;
                InterfaceC37222u0[] interfaceC37222u0Arr = C36851e.this.f136880a;
                ArrayList arrayList = new ArrayList(interfaceC37222u0Arr.length);
                for (InterfaceC37222u0 interfaceC37222u0 : interfaceC37222u0Arr) {
                    arrayList.add(interfaceC37222u0.mo153159h());
                }
                Result.C35324a c35324a = Result.Companion;
                interfaceC37109o.resumeWith(Result.m170506constructorimpl(arrayList));
            }
        }

        @Nullable
        /* renamed from: D */
        public final C36851e<T>.b m151740D() {
            return (b) f136881h.get(this);
        }

        @NotNull
        /* renamed from: E */
        public final InterfaceC37014g1 m151741E() {
            InterfaceC37014g1 interfaceC37014g1 = this.f136883f;
            if (interfaceC37014g1 != null) {
                return interfaceC37014g1;
            }
            C35645f0.m144260S("handle");
            return null;
        }

        /* renamed from: F */
        public final void m151742F(@Nullable C36851e<T>.b bVar) {
            f136881h.set(this, bVar);
        }

        /* renamed from: G */
        public final void m151743G(@NotNull InterfaceC37014g1 interfaceC37014g1) {
            this.f136883f = interfaceC37014g1;
        }

        @Override // q50.InterfaceC39210l
        public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
            mo151063A(th2);
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,127:1\n13579#2,2:128\n*S KotlinDebug\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel\n*L\n96#1:128,2\n*E\n"})
    /* renamed from: kotlinx.coroutines.e$b */
    public final class b extends AbstractC37099m {

        /* renamed from: a */
        @NotNull
        public final C36851e<T>.a[] f136885a;

        public b(@NotNull C36851e<T>.a[] aVarArr) {
            this.f136885a = aVarArr;
        }

        @Override // q50.InterfaceC39210l
        public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
            mo151744l(th2);
            return C35487h2.f133515a;
        }

        /* renamed from: m */
        public final void m151745m() {
            for (C36851e<T>.a aVar : this.f136885a) {
                aVar.m151741E().dispose();
            }
        }

        @NotNull
        public String toString() {
            return "DisposeHandlersOnCancel[" + this.f136885a + ']';
        }

        @Override // kotlinx.coroutines.AbstractC37104n
        /* renamed from: l */
        public void mo151744l(@Nullable Throwable th2) {
            m151745m();
        }
    }

    @Nullable
    /* renamed from: c */
    public final Object m151739c(@NotNull InterfaceC35446e<? super List<? extends T>> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        int length = this.f136880a.length;
        a[] aVarArr = new a[length];
        for (int i11 = 0; i11 < length; i11++) {
            InterfaceC37222u0 interfaceC37222u0 = this.f136880a[i11];
            interfaceC37222u0.start();
            a aVar = new a(c37114p);
            aVar.m151743G(interfaceC37222u0.invokeOnCompletion(aVar));
            C35487h2 c35487h2 = C35487h2.f133515a;
            aVarArr[i11] = aVar;
        }
        C36851e<T>.b bVar = new b(aVarArr);
        for (int i12 = 0; i12 < length; i12++) {
            aVarArr[i12].m151742F(bVar);
        }
        if (c37114p.isCompleted()) {
            bVar.m151745m();
        } else {
            c37114p.invokeOnCancellation(bVar);
        }
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36851e(@NotNull InterfaceC37222u0<? extends T>[] interfaceC37222u0Arr) {
        this.f136880a = interfaceC37222u0Arr;
        this.notCompletedCount = interfaceC37222u0Arr.length;
    }
}
