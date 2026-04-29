package kotlinx.coroutines.flow.internal;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.channels.InterfaceC36825s;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1", m135786f = "Combine.kt", m135787i = {}, m135788l = {89}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CombineKt$zipImpl$1$1$second$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super Object>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36951e<T2> $flow2;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1$1 */
    public static final class C369631<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36823q<Object> f137111a;

        public C369631(InterfaceC36823q<Object> interfaceC36823q) {
            this.f137111a = interfaceC36823q;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T2 t22, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
            CombineKt$zipImpl$1$1$second$1$1$emit$1 combineKt$zipImpl$1$1$second$1$1$emit$1;
            if (interfaceC35446e instanceof CombineKt$zipImpl$1$1$second$1$1$emit$1) {
                combineKt$zipImpl$1$1$second$1$1$emit$1 = (CombineKt$zipImpl$1$1$second$1$1$emit$1) interfaceC35446e;
                int i11 = combineKt$zipImpl$1$1$second$1$1$emit$1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    combineKt$zipImpl$1$1$second$1$1$emit$1.label = i11 - Integer.MIN_VALUE;
                } else {
                    combineKt$zipImpl$1$1$second$1$1$emit$1 = new CombineKt$zipImpl$1$1$second$1$1$emit$1(this, interfaceC35446e);
                }
            }
            Object obj = combineKt$zipImpl$1$1$second$1$1$emit$1.result;
            Object objM143544l = C35460b.m143544l();
            int i12 = combineKt$zipImpl$1$1$second$1$1$emit$1.label;
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                InterfaceC36825s<Object> interfaceC36825sMo151483g = this.f137111a.mo151483g();
                C37063p0 c37063p0 = t22;
                if (t22 == 0) {
                    c37063p0 = C36976l.f137128a;
                }
                combineKt$zipImpl$1$1$second$1$1$emit$1.label = 1;
                if (interfaceC36825sMo151483g.mo151192x(c37063p0, combineKt$zipImpl$1$1$second$1$1$emit$1) == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj);
            }
            return C35487h2.f133515a;
        }
    }

    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC36823q<? super Object> interfaceC36823q, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return invoke2((InterfaceC36823q<Object>) interfaceC36823q, interfaceC35446e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CombineKt$zipImpl$1$1$second$1(InterfaceC36951e<? extends T2> interfaceC36951e, InterfaceC35446e<? super CombineKt$zipImpl$1$1$second$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$flow2 = interfaceC36951e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        CombineKt$zipImpl$1$1$second$1 combineKt$zipImpl$1$1$second$1 = new CombineKt$zipImpl$1$1$second$1(this.$flow2, interfaceC35446e);
        combineKt$zipImpl$1$1$second$1.L$0 = obj;
        return combineKt$zipImpl$1$1$second$1;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull InterfaceC36823q<Object> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((CombineKt$zipImpl$1$1$second$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
            InterfaceC36951e<T2> interfaceC36951e = this.$flow2;
            C369631 c369631 = new C369631(interfaceC36823q);
            this.label = 1;
            if (interfaceC36951e.collect(c369631, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
