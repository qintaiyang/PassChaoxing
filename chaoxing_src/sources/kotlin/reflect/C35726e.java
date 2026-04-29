package kotlin.reflect;

import j50.InterfaceC35066i;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKClasses.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KClasses.kt\nkotlin/reflect/KClasses\n+ 2 KClassesImpl.kt\nkotlin/reflect/KClassesImplKt\n*L\n1#1,46:1\n9#2:47\n*S KotlinDebug\n*F\n+ 1 KClasses.kt\nkotlin/reflect/KClasses\n*L\n25#1:47\n*E\n"})
@InterfaceC38925j(name = "KClasses")
/* renamed from: kotlin.reflect.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35726e {
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35066i
    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: a */
    public static final <T> T m144813a(@NotNull InterfaceC35725d<T> interfaceC35725d, @Nullable Object obj) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        if (interfaceC35725d.mo144417D(obj)) {
            C35645f0.m144274n(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            return obj;
        }
        throw new ClassCastException("Value cannot be cast to " + interfaceC35725d.mo144428z());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35066i
    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: b */
    public static final <T> T m144814b(@NotNull InterfaceC35725d<T> interfaceC35725d, @Nullable Object obj) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        if (!interfaceC35725d.mo144417D(obj)) {
            return null;
        }
        C35645f0.m144274n(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.safeCast");
        return obj;
    }
}
