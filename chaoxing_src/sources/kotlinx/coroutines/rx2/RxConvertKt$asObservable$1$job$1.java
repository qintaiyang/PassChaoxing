package kotlinx.coroutines.rx2;

import h50.InterfaceC33546d;
import io.reactivex.InterfaceC34334b0;
import java.util.concurrent.CancellationException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.rx2.RxConvertKt$asObservable$1$job$1", m135786f = "RxConvert.kt", m135787i = {0}, m135788l = {114}, m135789m = "invokeSuspend", m135790n = {"$this$launch"}, m135791s = {"L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RxConvertKt$asObservable$1$job$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC34334b0<T> $emitter;
    final /* synthetic */ InterfaceC36951e<T> $this_asObservable;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.rx2.RxConvertKt$asObservable$1$job$1$a */
    public static final class C37148a<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC34334b0<T> f137388a;

        public C37148a(InterfaceC34334b0<T> interfaceC34334b0) {
            this.f137388a = interfaceC34334b0;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        public final Object emit(@NotNull T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            this.f137388a.onNext(t11);
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RxConvertKt$asObservable$1$job$1(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC34334b0<T> interfaceC34334b0, InterfaceC35446e<? super RxConvertKt$asObservable$1$job$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_asObservable = interfaceC36951e;
        this.$emitter = interfaceC34334b0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        RxConvertKt$asObservable$1$job$1 rxConvertKt$asObservable$1$job$1 = new RxConvertKt$asObservable$1$job$1(this.$this_asObservable, this.$emitter, interfaceC35446e);
        rxConvertKt$asObservable$1$job$1.L$0 = obj;
        return rxConvertKt$asObservable$1$job$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((RxConvertKt$asObservable$1$job$1) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        InterfaceC37110o0 interfaceC37110o0;
        Throwable th2;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                interfaceC37110o0 = (InterfaceC37110o0) this.L$0;
                try {
                    C35328a1.m140697n(obj);
                } catch (Throwable th3) {
                    th2 = th3;
                    if (th2 instanceof CancellationException) {
                    }
                    return C35487h2.f133515a;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC37110o0 interfaceC37110o02 = (InterfaceC37110o0) this.L$0;
            try {
                InterfaceC36951e<T> interfaceC36951e = this.$this_asObservable;
                C37148a c37148a = new C37148a(this.$emitter);
                this.L$0 = interfaceC37110o02;
                this.label = 1;
                if (interfaceC36951e.collect(c37148a, this) == objM143544l) {
                    return objM143544l;
                }
                interfaceC37110o0 = interfaceC37110o02;
            } catch (Throwable th4) {
                interfaceC37110o0 = interfaceC37110o02;
                th2 = th4;
                if (th2 instanceof CancellationException) {
                    if (!this.$emitter.tryOnError(th2)) {
                        C37150b.m152899a(th2, interfaceC37110o0.getCoroutineContext());
                    }
                } else {
                    this.$emitter.onComplete();
                }
                return C35487h2.f133515a;
            }
        }
        this.$emitter.onComplete();
        return C35487h2.f133515a;
    }
}
