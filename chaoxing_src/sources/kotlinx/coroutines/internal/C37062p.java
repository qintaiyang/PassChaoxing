package kotlinx.coroutines.internal;

import java.util.ArrayList;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38923h;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nInlineList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineList.kt\nkotlinx/coroutines/internal/InlineList\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
@InterfaceC38923h
/* renamed from: kotlinx.coroutines.internal.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37062p<E> {

    /* renamed from: a */
    @Nullable
    public final Object f137221a;

    /* renamed from: a */
    public static final /* synthetic */ C37062p m152544a(Object obj) {
        return new C37062p(obj);
    }

    /* renamed from: c */
    public static /* synthetic */ Object m152546c(Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 1) != 0) {
            obj = null;
        }
        return m152545b(obj);
    }

    /* renamed from: d */
    public static boolean m152547d(Object obj, Object obj2) {
        return (obj2 instanceof C37062p) && C35645f0.m144267g(obj, ((C37062p) obj2).m152553j());
    }

    /* renamed from: f */
    public static final void m152549f(Object obj, @NotNull InterfaceC39210l<? super E, C35487h2> interfaceC39210l) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof ArrayList)) {
            interfaceC39210l.invoke(obj);
            return;
        }
        C35645f0.m144274n(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
        ArrayList arrayList = (ArrayList) obj;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                interfaceC39210l.invoke((Object) arrayList.get(size));
            }
        }
    }

    /* renamed from: g */
    public static int m152550g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @NotNull
    /* renamed from: h */
    public static final Object m152551h(Object obj, E e11) {
        if (obj == null) {
            return m152545b(e11);
        }
        if (obj instanceof ArrayList) {
            C35645f0.m144274n(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ((ArrayList) obj).add(e11);
            return m152545b(obj);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(e11);
        return m152545b(arrayList);
    }

    /* renamed from: i */
    public static String m152552i(Object obj) {
        return "InlineList(holder=" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m152547d(this.f137221a, obj);
    }

    public int hashCode() {
        return m152550g(this.f137221a);
    }

    /* renamed from: j */
    public final /* synthetic */ Object m152553j() {
        return this.f137221a;
    }

    public String toString() {
        return m152552i(this.f137221a);
    }

    public /* synthetic */ C37062p(Object obj) {
        this.f137221a = obj;
    }

    /* renamed from: e */
    public static final boolean m152548e(Object obj, Object obj2) {
        return C35645f0.m144267g(obj, obj2);
    }

    @NotNull
    /* renamed from: b */
    public static <E> Object m152545b(@Nullable Object obj) {
        return obj;
    }
}
