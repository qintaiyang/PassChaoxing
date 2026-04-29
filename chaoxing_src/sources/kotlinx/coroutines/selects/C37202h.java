package kotlinx.coroutines.selects;

import kotlin.C35487h2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.selects.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37202h<P, Q> implements InterfaceC37201g<P, Q> {

    /* renamed from: a */
    @NotNull
    public final Object f137528a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39215q<Object, InterfaceC37204j<?>, Object, C35487h2> f137529b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC39215q<Object, Object, Object, Object> f137530c;

    /* renamed from: d */
    @Nullable
    public final InterfaceC39215q<InterfaceC37204j<?>, Object, Object, InterfaceC39210l<Throwable, C35487h2>> f137531d;

    /* JADX WARN: Multi-variable type inference failed */
    public C37202h(@NotNull Object obj, @NotNull InterfaceC39215q<Object, ? super InterfaceC37204j<?>, Object, C35487h2> interfaceC39215q, @NotNull InterfaceC39215q<Object, Object, Object, ? extends Object> interfaceC39215q2, @Nullable InterfaceC39215q<? super InterfaceC37204j<?>, Object, Object, ? extends InterfaceC39210l<? super Throwable, C35487h2>> interfaceC39215q3) {
        this.f137528a = obj;
        this.f137529b = interfaceC39215q;
        this.f137530c = interfaceC39215q2;
        this.f137531d = interfaceC39215q3;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37203i
    @Nullable
    /* renamed from: a */
    public InterfaceC39215q<InterfaceC37204j<?>, Object, Object, InterfaceC39210l<Throwable, C35487h2>> mo153080a() {
        return this.f137531d;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37203i
    @NotNull
    /* renamed from: b */
    public InterfaceC39215q<Object, Object, Object, Object> mo153081b() {
        return this.f137530c;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37203i
    @NotNull
    /* renamed from: c */
    public InterfaceC39215q<Object, InterfaceC37204j<?>, Object, C35487h2> mo153082c() {
        return this.f137529b;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37203i
    @NotNull
    /* renamed from: d */
    public Object mo153083d() {
        return this.f137528a;
    }

    public /* synthetic */ C37202h(Object obj, InterfaceC39215q interfaceC39215q, InterfaceC39215q interfaceC39215q2, InterfaceC39215q interfaceC39215q3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, interfaceC39215q, interfaceC39215q2, (i11 & 8) != 0 ? null : interfaceC39215q3);
    }
}
