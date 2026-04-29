package kotlinx.coroutines;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36828d0 {

    /* renamed from: a */
    @InterfaceC38922g
    @Nullable
    public final Object f136812a;

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC39210l<Throwable, C35487h2> f136813b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36828d0)) {
            return false;
        }
        C36828d0 c36828d0 = (C36828d0) obj;
        return C35645f0.m144267g(this.f136812a, c36828d0.f136812a) && C35645f0.m144267g(this.f136813b, c36828d0.f136813b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ C36828d0 m151615d(C36828d0 c36828d0, Object obj, InterfaceC39210l interfaceC39210l, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = c36828d0.f136812a;
        }
        if ((i11 & 2) != 0) {
            interfaceC39210l = c36828d0.f136813b;
        }
        return c36828d0.m151618c(obj, interfaceC39210l);
    }

    @Nullable
    /* renamed from: a */
    public final Object m151616a() {
        return this.f136812a;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC39210l<Throwable, C35487h2> m151617b() {
        return this.f136813b;
    }

    @NotNull
    /* renamed from: c */
    public final C36828d0 m151618c(@Nullable Object obj, @NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        return new C36828d0(obj, interfaceC39210l);
    }

    public int hashCode() {
        Object obj = this.f136812a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f136813b.hashCode();
    }

    @NotNull
    public String toString() {
        return "CompletedWithCancellation(result=" + this.f136812a + ", onCancellation=" + this.f136813b + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36828d0(@Nullable Object obj, @NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        this.f136812a = obj;
        this.f136813b = interfaceC39210l;
    }
}
