package kotlin.jvm.internal;

import java.util.Collection;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.InterfaceC35724c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.1")
/* renamed from: kotlin.jvm.internal.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35657l0 implements InterfaceC35670s {

    /* renamed from: a */
    @NotNull
    public final Class<?> f133672a;

    /* renamed from: b */
    @NotNull
    public final String f133673b;

    public C35657l0(@NotNull Class<?> jClass, @NotNull String moduleName) {
        C35645f0.m144276p(jClass, "jClass");
        C35645f0.m144276p(moduleName, "moduleName");
        this.f133672a = jClass;
        this.f133673b = moduleName;
    }

    @Override // kotlin.jvm.internal.InterfaceC35670s
    @NotNull
    /* renamed from: c */
    public Class<?> mo144319c() {
        return this.f133672a;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C35657l0) && C35645f0.m144267g(mo144319c(), ((C35657l0) obj).mo144319c());
    }

    @Override // kotlin.reflect.InterfaceC35737h
    @NotNull
    /* renamed from: s */
    public Collection<InterfaceC35724c<?>> mo144320s() {
        throw new KotlinReflectionNotSupportedError();
    }

    @NotNull
    public String toString() {
        return mo144319c() + C35661n0.f133679b;
    }

    public int hashCode() {
        return mo144319c().hashCode();
    }
}
