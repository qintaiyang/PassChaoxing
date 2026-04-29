package kotlinx.coroutines.internal;

import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.InterfaceC36799c3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ThreadContextKt {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public static final C37063p0 f137172a = new C37063p0("NO_THREAD_ELEMENTS");

    /* renamed from: b */
    @NotNull
    public static final InterfaceC39214p<Object, InterfaceC35450i.b, Object> f137173b = new InterfaceC39214p<Object, InterfaceC35450i.b, Object>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$countAll$1
        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@Nullable Object obj, @NotNull InterfaceC35450i.b bVar) {
            if (!(bVar instanceof InterfaceC36799c3)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
        }
    };

    /* renamed from: c */
    @NotNull
    public static final InterfaceC39214p<InterfaceC36799c3<?>, InterfaceC35450i.b, InterfaceC36799c3<?>> f137174c = new InterfaceC39214p<InterfaceC36799c3<?>, InterfaceC35450i.b, InterfaceC36799c3<?>>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$findOne$1
        @Override // q50.InterfaceC39214p
        @Nullable
        public final InterfaceC36799c3<?> invoke(@Nullable InterfaceC36799c3<?> interfaceC36799c3, @NotNull InterfaceC35450i.b bVar) {
            if (interfaceC36799c3 != null) {
                return interfaceC36799c3;
            }
            if (bVar instanceof InterfaceC36799c3) {
                return (InterfaceC36799c3) bVar;
            }
            return null;
        }
    };

    /* renamed from: d */
    @NotNull
    public static final InterfaceC39214p<C37032a1, InterfaceC35450i.b, C37032a1> f137175d = new InterfaceC39214p<C37032a1, InterfaceC35450i.b, C37032a1>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$updateState$1
        @Override // q50.InterfaceC39214p
        @NotNull
        public final C37032a1 invoke(@NotNull C37032a1 c37032a1, @NotNull InterfaceC35450i.b bVar) {
            if (bVar instanceof InterfaceC36799c3) {
                InterfaceC36799c3<?> interfaceC36799c3 = (InterfaceC36799c3) bVar;
                c37032a1.m152435a(interfaceC36799c3, interfaceC36799c3.mo151171i0(c37032a1.f137177a));
            }
            return c37032a1;
        }
    };

    @NotNull
    /* renamed from: b */
    public static final Object m152432b(@NotNull InterfaceC35450i interfaceC35450i) {
        Object objFold = interfaceC35450i.fold(0, f137173b);
        C35645f0.m144273m(objFold);
        return objFold;
    }

    /* renamed from: a */
    public static final void m152431a(@NotNull InterfaceC35450i interfaceC35450i, @Nullable Object obj) {
        if (obj == f137172a) {
            return;
        }
        if (obj instanceof C37032a1) {
            ((C37032a1) obj).m152436b(interfaceC35450i);
            return;
        }
        Object objFold = interfaceC35450i.fold(null, f137174c);
        C35645f0.m144274n(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((InterfaceC36799c3) objFold).mo151172p(interfaceC35450i, obj);
    }

    @Nullable
    /* renamed from: c */
    public static final Object m152433c(@NotNull InterfaceC35450i interfaceC35450i, @Nullable Object obj) {
        if (obj == null) {
            obj = m152432b(interfaceC35450i);
        }
        if (obj == 0) {
            return f137172a;
        }
        if (obj instanceof Integer) {
            return interfaceC35450i.fold(new C37032a1(interfaceC35450i, ((Number) obj).intValue()), f137175d);
        }
        C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((InterfaceC36799c3) obj).mo151171i0(interfaceC35450i);
    }
}
