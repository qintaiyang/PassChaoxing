package kotlinx.coroutines.internal;

import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.internal.AbstractC37057m0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38923h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38923h
/* renamed from: kotlinx.coroutines.internal.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37059n0<S extends AbstractC37057m0<S>> {

    /* renamed from: a */
    @Nullable
    public final Object f137214a;

    /* renamed from: a */
    public static final /* synthetic */ C37059n0 m152514a(Object obj) {
        return new C37059n0(obj);
    }

    /* renamed from: c */
    public static boolean m152516c(Object obj, Object obj2) {
        return (obj2 instanceof C37059n0) && C35645f0.m144267g(obj, ((C37059n0) obj2).m152523j());
    }

    /* renamed from: g */
    public static int m152520g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* renamed from: i */
    public static String m152522i(Object obj) {
        return "SegmentOrClosed(value=" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m152516c(this.f137214a, obj);
    }

    public int hashCode() {
        return m152520g(this.f137214a);
    }

    /* renamed from: j */
    public final /* synthetic */ Object m152523j() {
        return this.f137214a;
    }

    public String toString() {
        return m152522i(this.f137214a);
    }

    public /* synthetic */ C37059n0(Object obj) {
        this.f137214a = obj;
    }

    /* renamed from: d */
    public static final boolean m152517d(Object obj, Object obj2) {
        return C35645f0.m144267g(obj, obj2);
    }

    @NotNull
    /* renamed from: f */
    public static final S m152519f(Object obj) {
        if (obj != C37042f.f137197b) {
            C35645f0.m144274n(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
            return (S) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    /* renamed from: h */
    public static final boolean m152521h(Object obj) {
        if (obj == C37042f.f137197b) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static /* synthetic */ void m152518e() {
    }

    @NotNull
    /* renamed from: b */
    public static <S extends AbstractC37057m0<S>> Object m152515b(@Nullable Object obj) {
        return obj;
    }
}
