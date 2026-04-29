package kotlin.reflect.full;

import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "KTypes")
/* renamed from: kotlin.reflect.full.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35735g {
    @InterfaceC35332b1(version = "1.1")
    /* renamed from: a */
    public static final boolean m144894a(@NotNull InterfaceC36578r interfaceC36578r, @NotNull InterfaceC36578r other) {
        C35645f0.m144276p(interfaceC36578r, "<this>");
        C35645f0.m144276p(other, "other");
        return TypeUtilsKt.m149023r(((KTypeImpl) interfaceC36578r).m145055g(), ((KTypeImpl) other).m145055g());
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: b */
    public static final boolean m144895b(@NotNull InterfaceC36578r interfaceC36578r, @NotNull InterfaceC36578r other) {
        C35645f0.m144276p(interfaceC36578r, "<this>");
        C35645f0.m144276p(other, "other");
        return m144894a(other, interfaceC36578r);
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: c */
    public static final InterfaceC36578r m144896c(@NotNull InterfaceC36578r interfaceC36578r, boolean z11) {
        C35645f0.m144276p(interfaceC36578r, "<this>");
        return ((KTypeImpl) interfaceC36578r).m145056j(z11);
    }
}
