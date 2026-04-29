package kotlinx.coroutines.flow.internal;

import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.InterfaceC36762y0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import kotlinx.coroutines.internal.C37055l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SafeCollector_commonKt {
    @InterfaceC38925j(name = "checkContext")
    /* renamed from: a */
    public static final void m152260a(@NotNull final SafeCollector<?> safeCollector, @NotNull InterfaceC35450i interfaceC35450i) {
        if (((Number) interfaceC35450i.fold(0, new InterfaceC39214p<Integer, InterfaceC35450i.b, Integer>() { // from class: kotlinx.coroutines.flow.internal.SafeCollector_commonKt$checkContext$result$1
            @Override // q50.InterfaceC39214p
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, InterfaceC35450i.b bVar) {
                return invoke(num.intValue(), bVar);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @NotNull
            public final Integer invoke(int i11, @NotNull InterfaceC35450i.b bVar) {
                InterfaceC35450i.c<?> key = bVar.getKey();
                InterfaceC35450i.b bVar2 = safeCollector.collectContext.get(key);
                if (key != InterfaceC36798c2.f136715y0) {
                    return Integer.valueOf(bVar != bVar2 ? Integer.MIN_VALUE : i11 + 1);
                }
                InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) bVar2;
                C35645f0.m144274n(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
                InterfaceC36798c2 interfaceC36798c2M152261b = SafeCollector_commonKt.m152261b((InterfaceC36798c2) bVar, interfaceC36798c2);
                if (interfaceC36798c2M152261b == interfaceC36798c2) {
                    if (interfaceC36798c2 != null) {
                        i11++;
                    }
                    return Integer.valueOf(i11);
                }
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC36798c2M152261b + ", expected child of " + interfaceC36798c2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
            }
        })).intValue() == safeCollector.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + safeCollector.collectContext + ",\n\t\tbut emission happened in " + interfaceC35450i + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    @Nullable
    /* renamed from: b */
    public static final InterfaceC36798c2 m152261b(@Nullable InterfaceC36798c2 interfaceC36798c2, @Nullable InterfaceC36798c2 interfaceC36798c22) {
        while (interfaceC36798c2 != null) {
            if (interfaceC36798c2 == interfaceC36798c22 || !(interfaceC36798c2 instanceof C37055l0)) {
                return interfaceC36798c2;
            }
            interfaceC36798c2 = interfaceC36798c2.getParent();
        }
        return null;
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC36951e<T> m152262c(@InterfaceC35330b @NotNull InterfaceC39214p<? super InterfaceC36952f<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        return new SafeCollector_commonKt$unsafeFlow$1(interfaceC39214p);
    }
}
