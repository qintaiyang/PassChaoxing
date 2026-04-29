package kotlinx.coroutines.flow;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__CollectionKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__CollectionKt$a */
    public static final class C36877a<T> implements InterfaceC36952f {

        /* renamed from: a */
        /* JADX INFO: Incorrect field signature: TC; */
        public final /* synthetic */ Collection f136919a;

        /* JADX WARN: Incorrect types in method signature: (TC;)V */
        public C36877a(Collection collection) {
            this.f136919a = collection;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            this.f136919a.add(t11);
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T, C extends Collection<? super T>> Object m151824a(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull C c11, @NotNull InterfaceC35446e<? super C> interfaceC35446e) throws Throwable {
        FlowKt__CollectionKt$toCollection$1 flowKt__CollectionKt$toCollection$1;
        if (interfaceC35446e instanceof FlowKt__CollectionKt$toCollection$1) {
            flowKt__CollectionKt$toCollection$1 = (FlowKt__CollectionKt$toCollection$1) interfaceC35446e;
            int i11 = flowKt__CollectionKt$toCollection$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__CollectionKt$toCollection$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__CollectionKt$toCollection$1 = new FlowKt__CollectionKt$toCollection$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__CollectionKt$toCollection$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__CollectionKt$toCollection$1.label;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Collection collection = (Collection) flowKt__CollectionKt$toCollection$1.L$0;
            C35328a1.m140697n(obj);
            return collection;
        }
        C35328a1.m140697n(obj);
        InterfaceC36952f<? super Object> c36877a = new C36877a<>(c11);
        flowKt__CollectionKt$toCollection$1.L$0 = c11;
        flowKt__CollectionKt$toCollection$1.label = 1;
        return interfaceC36951e.collect(c36877a, flowKt__CollectionKt$toCollection$1) == objM143544l ? objM143544l : c11;
    }

    @Nullable
    /* renamed from: b */
    public static final <T> Object m151825b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull List<T> list, @NotNull InterfaceC35446e<? super List<? extends T>> interfaceC35446e) {
        return C36953g.m152142X1(interfaceC36951e, list, interfaceC35446e);
    }

    /* renamed from: c */
    public static /* synthetic */ Object m151826c(InterfaceC36951e interfaceC36951e, List list, InterfaceC35446e interfaceC35446e, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = new ArrayList();
        }
        return C36953g.m152145Y1(interfaceC36951e, list, interfaceC35446e);
    }

    /* renamed from: e */
    public static /* synthetic */ Object m151828e(InterfaceC36951e interfaceC36951e, Set set, InterfaceC35446e interfaceC35446e, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            set = new LinkedHashSet();
        }
        return C36953g.m152152a2(interfaceC36951e, set, interfaceC35446e);
    }

    @Nullable
    /* renamed from: d */
    public static final <T> Object m151827d(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull Set<T> set, @NotNull InterfaceC35446e<? super Set<? extends T>> interfaceC35446e) {
        return C36953g.m152142X1(interfaceC36951e, set, interfaceC35446e);
    }
}
