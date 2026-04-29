package kotlinx.coroutines.channels;

import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.InterfaceC37239y1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38923h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38923h
/* renamed from: kotlinx.coroutines.channels.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36816j<T> {

    /* renamed from: b */
    @NotNull
    public static final b f136798b = new b(null);

    /* renamed from: c */
    @NotNull
    public static final c f136799c = new c();

    /* renamed from: a */
    @Nullable
    public final Object f136800a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.channels.j$a */
    public static final class a extends c {

        /* renamed from: a */
        @InterfaceC38922g
        @Nullable
        public final Throwable f136801a;

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof a) && C35645f0.m144267g(this.f136801a, ((a) obj).f136801a);
        }

        public int hashCode() {
            Throwable th2 = this.f136801a;
            if (th2 != null) {
                return th2.hashCode();
            }
            return 0;
        }

        @Override // kotlinx.coroutines.channels.C36816j.c
        @NotNull
        public String toString() {
            return "Closed(" + this.f136801a + ')';
        }

        public a(@Nullable Throwable th2) {
            this.f136801a = th2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC37239y1
    /* renamed from: kotlinx.coroutines.channels.j$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }

        @InterfaceC37239y1
        @NotNull
        /* renamed from: a */
        public final <E> Object m151517a(@Nullable Throwable th2) {
            return C36816j.m151504c(new a(th2));
        }

        @InterfaceC37239y1
        @NotNull
        /* renamed from: b */
        public final <E> Object m151518b() {
            return C36816j.m151504c(C36816j.f136799c);
        }

        @InterfaceC37239y1
        @NotNull
        /* renamed from: c */
        public final <E> Object m151519c(E e11) {
            return C36816j.m151504c(e11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.channels.j$c */
    public static class c {
        @NotNull
        public String toString() {
            return "Failed";
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ C36816j m151503b(Object obj) {
        return new C36816j(obj);
    }

    /* renamed from: d */
    public static boolean m151505d(Object obj, Object obj2) {
        return (obj2 instanceof C36816j) && C35645f0.m144267g(obj, ((C36816j) obj2).m151516o());
    }

    @Nullable
    /* renamed from: f */
    public static final Throwable m151507f(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.f136801a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: h */
    public static final T m151509h(Object obj) {
        if (obj instanceof c) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static final T m151510i(Object obj) throws Throwable {
        Throwable th2;
        if (!(obj instanceof c)) {
            return obj;
        }
        if ((obj instanceof a) && (th2 = ((a) obj).f136801a) != null) {
            throw th2;
        }
        throw new IllegalStateException(("Trying to call 'getOrThrow' on a failed channel result: " + obj).toString());
    }

    /* renamed from: j */
    public static int m151511j(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* renamed from: k */
    public static final boolean m151512k(Object obj) {
        return obj instanceof a;
    }

    /* renamed from: l */
    public static final boolean m151513l(Object obj) {
        return obj instanceof c;
    }

    /* renamed from: m */
    public static final boolean m151514m(Object obj) {
        return !(obj instanceof c);
    }

    @NotNull
    /* renamed from: n */
    public static String m151515n(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m151505d(this.f136800a, obj);
    }

    public int hashCode() {
        return m151511j(this.f136800a);
    }

    /* renamed from: o */
    public final /* synthetic */ Object m151516o() {
        return this.f136800a;
    }

    @NotNull
    public String toString() {
        return m151515n(this.f136800a);
    }

    @InterfaceC36762y0
    public /* synthetic */ C36816j(Object obj) {
        this.f136800a = obj;
    }

    /* renamed from: e */
    public static final boolean m151506e(Object obj, Object obj2) {
        return C35645f0.m144267g(obj, obj2);
    }

    @InterfaceC36762y0
    /* renamed from: g */
    public static /* synthetic */ void m151508g() {
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: c */
    public static <T> Object m151504c(@Nullable Object obj) {
        return obj;
    }
}
