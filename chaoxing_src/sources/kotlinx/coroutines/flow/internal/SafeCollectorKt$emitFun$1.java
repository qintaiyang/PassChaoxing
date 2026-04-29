package kotlinx.coroutines.flow.internal;

import h50.InterfaceC33554l;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public /* synthetic */ class SafeCollectorKt$emitFun$1 extends FunctionReferenceImpl implements InterfaceC39215q<InterfaceC36952f<? super Object>, Object, InterfaceC35446e<? super C35487h2>, Object>, InterfaceC33554l {
    public static final SafeCollectorKt$emitFun$1 INSTANCE = new SafeCollectorKt$emitFun$1();

    @Override // q50.InterfaceC39215q
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC36952f<? super Object> interfaceC36952f, Object obj, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return invoke2((InterfaceC36952f<Object>) interfaceC36952f, obj, interfaceC35446e);
    }

    public SafeCollectorKt$emitFun$1() {
        super(3, InterfaceC36952f.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull InterfaceC36952f<Object> interfaceC36952f, @Nullable Object obj, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return interfaceC36952f.emit(obj, interfaceC35446e);
    }
}
