package kotlinx.coroutines.rx2;

import androidx.camera.view.C0959k;
import h50.InterfaceC33546d;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.C34341c;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.C36818l;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.channels.InterfaceC36825s;
import kotlinx.coroutines.channels.ProduceKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.rx2.RxConvertKt$asFlow$1", m135786f = "RxConvert.kt", m135787i = {}, m135788l = {95}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RxConvertKt$asFlow$1<T> extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super T>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC34344e0<T> $this_asFlow;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.rx2.RxConvertKt$asFlow$1$a */
    public static final class C37147a implements InterfaceC34352g0<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36823q<T> f137386a;

        /* renamed from: b */
        public final /* synthetic */ AtomicReference<InterfaceC34340b> f137387b;

        /* JADX WARN: Multi-variable type inference failed */
        public C37147a(InterfaceC36823q<? super T> interfaceC36823q, AtomicReference<InterfaceC34340b> atomicReference) {
            this.f137386a = interfaceC36823q;
            this.f137387b = atomicReference;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            InterfaceC36825s.a.m151612a(this.f137386a, null, 1, null);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(@NotNull Throwable th2) {
            this.f137386a.mo151191w(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(@NotNull T t11) {
            try {
                C36818l.m151584m0(this.f137386a, t11);
            } catch (InterruptedException unused) {
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(@NotNull InterfaceC34340b interfaceC34340b) {
            if (C0959k.m1530a(this.f137387b, null, interfaceC34340b)) {
                return;
            }
            interfaceC34340b.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RxConvertKt$asFlow$1(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC35446e<? super RxConvertKt$asFlow$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_asFlow = interfaceC34344e0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        RxConvertKt$asFlow$1 rxConvertKt$asFlow$1 = new RxConvertKt$asFlow$1(this.$this_asFlow, interfaceC35446e);
        rxConvertKt$asFlow$1.L$0 = obj;
        return rxConvertKt$asFlow$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<? super T> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((RxConvertKt$asFlow$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                C35328a1.m140697n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC36823q interfaceC36823q = (InterfaceC36823q) this.L$0;
            final AtomicReference atomicReference = new AtomicReference();
            this.$this_asFlow.subscribe(new C37147a(interfaceC36823q, atomicReference));
            InterfaceC39199a<C35487h2> interfaceC39199a = new InterfaceC39199a<C35487h2>() { // from class: kotlinx.coroutines.rx2.RxConvertKt$asFlow$1.1
                @Override // q50.InterfaceC39199a
                public /* bridge */ /* synthetic */ C35487h2 invoke() {
                    invoke2();
                    return C35487h2.f133515a;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    InterfaceC34340b andSet = atomicReference.getAndSet(C34341c.m137945a());
                    if (andSet != null) {
                        andSet.dispose();
                    }
                }
            };
            this.label = 1;
            if (ProduceKt.m151448a(interfaceC36823q, interfaceC39199a, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
