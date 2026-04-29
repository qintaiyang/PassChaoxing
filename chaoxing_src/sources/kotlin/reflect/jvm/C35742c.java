package kotlin.reflect.jvm;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.jvm.internal.KClassImpl;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "KClassesJvm")
/* renamed from: kotlin.reflect.jvm.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35742c {
    @NotNull
    /* renamed from: a */
    public static final String m144905a(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        String name = ((KClassImpl) interfaceC35725d).mo144319c().getName();
        C35645f0.m144275o(name, "this as KClassImpl).jClass.name");
        return name;
    }
}
