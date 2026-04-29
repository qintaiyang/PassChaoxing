package kotlin;

import j50.InterfaceC35063f;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC36574n;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35489i0 extends C35485h0 {
    @InterfaceC35063f
    /* renamed from: d */
    public static final <T> T m143685d(InterfaceC35477f0<? extends T> interfaceC35477f0, Object obj, InterfaceC36574n<?> property) {
        C35645f0.m144276p(interfaceC35477f0, "<this>");
        C35645f0.m144276p(property, "property");
        return interfaceC35477f0.getValue();
    }

    @NotNull
    /* renamed from: e */
    public static <T> InterfaceC35477f0<T> m143686e(T t11) {
        return new InitializedLazyImpl(t11);
    }
}
