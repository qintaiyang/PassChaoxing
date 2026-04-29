package kotlinx.coroutines.selects;

import kotlin.C35487h2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.selects.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37198d implements InterfaceC37197c {

    /* renamed from: a */
    @NotNull
    public final Object f137520a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39215q<Object, InterfaceC37204j<?>, Object, C35487h2> f137521b;

    /* renamed from: c */
    @Nullable
    public final InterfaceC39215q<InterfaceC37204j<?>, Object, Object, InterfaceC39210l<Throwable, C35487h2>> f137522c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC39215q<Object, Object, Object, Object> f137523d;

    /* JADX WARN: Multi-variable type inference failed */
    public C37198d(@NotNull Object obj, @NotNull InterfaceC39215q<Object, ? super InterfaceC37204j<?>, Object, C35487h2> interfaceC39215q, @Nullable InterfaceC39215q<? super InterfaceC37204j<?>, Object, Object, ? extends InterfaceC39210l<? super Throwable, C35487h2>> interfaceC39215q2) {
        this.f137520a = obj;
        this.f137521b = interfaceC39215q;
        this.f137522c = interfaceC39215q2;
        this.f137523d = SelectKt.f137509a;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37203i
    @Nullable
    /* renamed from: a */
    public InterfaceC39215q<InterfaceC37204j<?>, Object, Object, InterfaceC39210l<Throwable, C35487h2>> mo153080a() {
        return this.f137522c;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37203i
    @NotNull
    /* renamed from: b */
    public InterfaceC39215q<Object, Object, Object, Object> mo153081b() {
        return this.f137523d;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37203i
    @NotNull
    /* renamed from: c */
    public InterfaceC39215q<Object, InterfaceC37204j<?>, Object, C35487h2> mo153082c() {
        return this.f137521b;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37203i
    @NotNull
    /* renamed from: d */
    public Object mo153083d() {
        return this.f137520a;
    }

    public /* synthetic */ C37198d(Object obj, InterfaceC39215q interfaceC39215q, InterfaceC39215q interfaceC39215q2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, interfaceC39215q, (i11 & 4) != 0 ? null : interfaceC39215q2);
    }
}
