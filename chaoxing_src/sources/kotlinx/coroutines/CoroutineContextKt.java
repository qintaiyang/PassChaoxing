package kotlinx.coroutines;

import h50.InterfaceC33545c;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CoroutineContextKt {

    /* renamed from: a */
    @NotNull
    public static final String f136668a = " @";

    @Nullable
    /* renamed from: b */
    public static final String m151009b(@NotNull InterfaceC35450i interfaceC35450i) {
        return null;
    }

    /* renamed from: c */
    public static final boolean m151010c(InterfaceC35450i interfaceC35450i) {
        return ((Boolean) interfaceC35450i.fold(Boolean.FALSE, new InterfaceC39214p<Boolean, InterfaceC35450i.b, Boolean>() { // from class: kotlinx.coroutines.CoroutineContextKt$hasCopyableElements$1
            @NotNull
            public final Boolean invoke(boolean z11, @NotNull InterfaceC35450i.b bVar) {
                return Boolean.valueOf(z11 || (bVar instanceof InterfaceC37023i0));
            }

            @Override // q50.InterfaceC39214p
            public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool, InterfaceC35450i.b bVar) {
                return invoke(bool.booleanValue(), bVar);
            }
        })).booleanValue();
    }

    @Nullable
    /* renamed from: f */
    public static final C37103m3<?> m151013f(@NotNull InterfaceC33545c interfaceC33545c) {
        while (!(interfaceC33545c instanceof C37242z0) && (interfaceC33545c = interfaceC33545c.getCallerFrame()) != null) {
            if (interfaceC33545c instanceof C37103m3) {
                return (C37103m3) interfaceC33545c;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: g */
    public static final C37103m3<?> m151014g(@NotNull InterfaceC35446e<?> interfaceC35446e, @NotNull InterfaceC35450i interfaceC35450i, @Nullable Object obj) {
        if (!(interfaceC35446e instanceof InterfaceC33545c) || interfaceC35450i.get(C37108n3.f137297a) == null) {
            return null;
        }
        C37103m3<?> c37103m3M151013f = m151013f((InterfaceC33545c) interfaceC35446e);
        if (c37103m3M151013f != null) {
            c37103m3M151013f.m152691l0(interfaceC35450i, obj);
        }
        return c37103m3M151013f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* renamed from: a */
    public static final InterfaceC35450i m151008a(InterfaceC35450i interfaceC35450i, InterfaceC35450i interfaceC35450i2, final boolean z11) {
        boolean zM151010c = m151010c(interfaceC35450i);
        boolean zM151010c2 = m151010c(interfaceC35450i2);
        if (!zM151010c && !zM151010c2) {
            return interfaceC35450i.plus(interfaceC35450i2);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = interfaceC35450i2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        InterfaceC35450i interfaceC35450i3 = (InterfaceC35450i) interfaceC35450i.fold(emptyCoroutineContext, new InterfaceC39214p<InterfaceC35450i, InterfaceC35450i.b, InterfaceC35450i>() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$folded$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [T, kotlin.coroutines.i] */
            @Override // q50.InterfaceC39214p
            @NotNull
            public final InterfaceC35450i invoke(@NotNull InterfaceC35450i interfaceC35450i4, @NotNull InterfaceC35450i.b bVar) {
                if (!(bVar instanceof InterfaceC37023i0)) {
                    return interfaceC35450i4.plus(bVar);
                }
                InterfaceC35450i.b bVar2 = objectRef.element.get(bVar.getKey());
                if (bVar2 != null) {
                    Ref.ObjectRef<InterfaceC35450i> objectRef2 = objectRef;
                    objectRef2.element = objectRef2.element.minusKey(bVar.getKey());
                    return interfaceC35450i4.plus(((InterfaceC37023i0) bVar).m152385b(bVar2));
                }
                InterfaceC37023i0 interfaceC37023i0M152386j = (InterfaceC37023i0) bVar;
                if (z11) {
                    interfaceC37023i0M152386j = interfaceC37023i0M152386j.m152386j();
                }
                return interfaceC35450i4.plus(interfaceC37023i0M152386j);
            }
        });
        if (zM151010c2) {
            objectRef.element = ((InterfaceC35450i) objectRef.element).fold(emptyCoroutineContext, new InterfaceC39214p<InterfaceC35450i, InterfaceC35450i.b, InterfaceC35450i>() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$1
                @Override // q50.InterfaceC39214p
                @NotNull
                public final InterfaceC35450i invoke(@NotNull InterfaceC35450i interfaceC35450i4, @NotNull InterfaceC35450i.b bVar) {
                    return bVar instanceof InterfaceC37023i0 ? interfaceC35450i4.plus(((InterfaceC37023i0) bVar).m152386j()) : interfaceC35450i4.plus(bVar);
                }
            });
        }
        return interfaceC35450i3.plus((InterfaceC35450i) objectRef.element);
    }

    @InterfaceC37239y1
    @NotNull
    /* renamed from: d */
    public static final InterfaceC35450i m151011d(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC35450i interfaceC35450i2) {
        if (!m151010c(interfaceC35450i2)) {
            return interfaceC35450i.plus(interfaceC35450i2);
        }
        return m151008a(interfaceC35450i, interfaceC35450i2, false);
    }

    @InterfaceC37170s1
    @NotNull
    /* renamed from: e */
    public static final InterfaceC35450i m151012e(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC35450i interfaceC35450i) {
        InterfaceC35450i interfaceC35450iM151008a = m151008a(interfaceC37110o0.getCoroutineContext(), interfaceC35450i, true);
        if (interfaceC35450iM151008a != C36829d1.m151619a() && interfaceC35450iM151008a.get(InterfaceC35447f.f133496v0) == null) {
            return interfaceC35450iM151008a.plus(C36829d1.m151619a());
        }
        return interfaceC35450iM151008a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[DONT_GENERATE] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> T m151015h(@NotNull InterfaceC35446e<?> interfaceC35446e, @Nullable Object obj, @NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
        C37103m3<?> c37103m3M151014g;
        InterfaceC35450i context = interfaceC35446e.getContext();
        Object objM152433c = ThreadContextKt.m152433c(context, obj);
        if (objM152433c != ThreadContextKt.f137172a) {
            c37103m3M151014g = m151014g(interfaceC35446e, context, objM152433c);
        } else {
            c37103m3M151014g = null;
        }
        try {
            return interfaceC39199a.invoke();
        } finally {
            C35639c0.m144233d(1);
            if (c37103m3M151014g == null || c37103m3M151014g.m152690k0()) {
                ThreadContextKt.m152431a(context, objM152433c);
            }
            C35639c0.m144232c(1);
        }
    }

    /* renamed from: i */
    public static final <T> T m151016i(@NotNull InterfaceC35450i interfaceC35450i, @Nullable Object obj, @NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
        Object objM152433c = ThreadContextKt.m152433c(interfaceC35450i, obj);
        try {
            return interfaceC39199a.invoke();
        } finally {
            C35639c0.m144233d(1);
            ThreadContextKt.m152431a(interfaceC35450i, objM152433c);
            C35639c0.m144232c(1);
        }
    }
}
