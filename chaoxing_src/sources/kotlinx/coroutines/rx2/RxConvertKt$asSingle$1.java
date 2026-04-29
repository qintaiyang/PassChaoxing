package kotlinx.coroutines.rx2;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37222u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.rx2.RxConvertKt$asSingle$1", m135786f = "RxConvert.kt", m135787i = {}, m135788l = {62}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RxConvertKt$asSingle$1<T> extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super T>, Object> {
    final /* synthetic */ InterfaceC37222u0<T> $this_asSingle;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RxConvertKt$asSingle$1(InterfaceC37222u0<? extends T> interfaceC37222u0, InterfaceC35446e<? super RxConvertKt$asSingle$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_asSingle = interfaceC37222u0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        return new RxConvertKt$asSingle$1(this.$this_asSingle, interfaceC35446e);
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super T> interfaceC35446e) {
        return ((RxConvertKt$asSingle$1) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                C35328a1.m140697n(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C35328a1.m140697n(obj);
        InterfaceC37222u0<T> interfaceC37222u0 = this.$this_asSingle;
        this.label = 1;
        Object objMo153160i = interfaceC37222u0.mo153160i(this);
        if (objMo153160i == objM143544l) {
            return objM143544l;
        }
        return objMo153160i;
    }
}
