package kotlinx.coroutines;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCancellableContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CompletedContinuation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,662:1\n1#2:663\n*E\n"})
/* renamed from: kotlinx.coroutines.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36791b0 {

    /* renamed from: a */
    @InterfaceC38922g
    @Nullable
    public final Object f136700a;

    /* renamed from: b */
    @InterfaceC38922g
    @Nullable
    public final AbstractC37099m f136701b;

    /* renamed from: c */
    @InterfaceC38922g
    @Nullable
    public final InterfaceC39210l<Throwable, C35487h2> f136702c;

    /* renamed from: d */
    @InterfaceC38922g
    @Nullable
    public final Object f136703d;

    /* renamed from: e */
    @InterfaceC38922g
    @Nullable
    public final Throwable f136704e;

    /* JADX WARN: Multi-variable type inference failed */
    public C36791b0(@Nullable Object obj, @Nullable AbstractC37099m abstractC37099m, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l, @Nullable Object obj2, @Nullable Throwable th2) {
        this.f136700a = obj;
        this.f136701b = abstractC37099m;
        this.f136702c = interfaceC39210l;
        this.f136703d = obj2;
        this.f136704e = th2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36791b0)) {
            return false;
        }
        C36791b0 c36791b0 = (C36791b0) obj;
        return C35645f0.m144267g(this.f136700a, c36791b0.f136700a) && C35645f0.m144267g(this.f136701b, c36791b0.f136701b) && C35645f0.m144267g(this.f136702c, c36791b0.f136702c) && C35645f0.m144267g(this.f136703d, c36791b0.f136703d) && C35645f0.m144267g(this.f136704e, c36791b0.f136704e);
    }

    /* renamed from: g */
    public static /* synthetic */ C36791b0 m151126g(C36791b0 c36791b0, Object obj, AbstractC37099m abstractC37099m, InterfaceC39210l interfaceC39210l, Object obj2, Throwable th2, int i11, Object obj3) {
        if ((i11 & 1) != 0) {
            obj = c36791b0.f136700a;
        }
        if ((i11 & 2) != 0) {
            abstractC37099m = c36791b0.f136701b;
        }
        if ((i11 & 4) != 0) {
            interfaceC39210l = c36791b0.f136702c;
        }
        if ((i11 & 8) != 0) {
            obj2 = c36791b0.f136703d;
        }
        if ((i11 & 16) != 0) {
            th2 = c36791b0.f136704e;
        }
        Throwable th3 = th2;
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return c36791b0.m151132f(obj, abstractC37099m, interfaceC39210l2, obj2, th3);
    }

    @Nullable
    /* renamed from: a */
    public final Object m151127a() {
        return this.f136700a;
    }

    @Nullable
    /* renamed from: b */
    public final AbstractC37099m m151128b() {
        return this.f136701b;
    }

    @Nullable
    /* renamed from: c */
    public final InterfaceC39210l<Throwable, C35487h2> m151129c() {
        return this.f136702c;
    }

    @Nullable
    /* renamed from: d */
    public final Object m151130d() {
        return this.f136703d;
    }

    @Nullable
    /* renamed from: e */
    public final Throwable m151131e() {
        return this.f136704e;
    }

    @NotNull
    /* renamed from: f */
    public final C36791b0 m151132f(@Nullable Object obj, @Nullable AbstractC37099m abstractC37099m, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l, @Nullable Object obj2, @Nullable Throwable th2) {
        return new C36791b0(obj, abstractC37099m, interfaceC39210l, obj2, th2);
    }

    /* renamed from: h */
    public final boolean m151133h() {
        return this.f136704e != null;
    }

    public int hashCode() {
        Object obj = this.f136700a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        AbstractC37099m abstractC37099m = this.f136701b;
        int iHashCode2 = (iHashCode + (abstractC37099m == null ? 0 : abstractC37099m.hashCode())) * 31;
        InterfaceC39210l<Throwable, C35487h2> interfaceC39210l = this.f136702c;
        int iHashCode3 = (iHashCode2 + (interfaceC39210l == null ? 0 : interfaceC39210l.hashCode())) * 31;
        Object obj2 = this.f136703d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th2 = this.f136704e;
        return iHashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    /* renamed from: i */
    public final void m151134i(@NotNull C37114p<?> c37114p, @NotNull Throwable th2) {
        AbstractC37099m abstractC37099m = this.f136701b;
        if (abstractC37099m != null) {
            c37114p.callCancelHandler(abstractC37099m, th2);
        }
        InterfaceC39210l<Throwable, C35487h2> interfaceC39210l = this.f136702c;
        if (interfaceC39210l != null) {
            c37114p.callOnCancellation(interfaceC39210l, th2);
        }
    }

    @NotNull
    public String toString() {
        return "CompletedContinuation(result=" + this.f136700a + ", cancelHandler=" + this.f136701b + ", onCancellation=" + this.f136702c + ", idempotentResume=" + this.f136703d + ", cancelCause=" + this.f136704e + ')';
    }

    public /* synthetic */ C36791b0(Object obj, AbstractC37099m abstractC37099m, InterfaceC39210l interfaceC39210l, Object obj2, Throwable th2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i11 & 2) != 0 ? null : abstractC37099m, (i11 & 4) != 0 ? null : interfaceC39210l, (i11 & 8) != 0 ? null : obj2, (i11 & 16) != 0 ? null : th2);
    }
}
