package e60;

import f60.InterfaceC32980a;
import f60.InterfaceC32981b;
import f60.InterfaceC32982c;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.incremental.components.Position;
import kotlin.reflect.jvm.internal.impl.incremental.components.ScopeKind;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e60.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32734a {
    /* renamed from: a */
    public static final void m133119a(@NotNull InterfaceC32982c interfaceC32982c, @NotNull InterfaceC32981b from, @NotNull InterfaceC35854d scopeOwner, @NotNull C36206f name) {
        InterfaceC32980a location;
        C35645f0.m144276p(interfaceC32982c, "<this>");
        C35645f0.m144276p(from, "from");
        C35645f0.m144276p(scopeOwner, "scopeOwner");
        C35645f0.m144276p(name, "name");
        if (interfaceC32982c == InterfaceC32982c.a.f127085a || (location = from.getLocation()) == null) {
            return;
        }
        Position position = interfaceC32982c.mo134053a() ? location.getPosition() : Position.Companion.m145862a();
        String filePath = location.getFilePath();
        String strM147314b = C36302d.m148094m(scopeOwner).m147314b();
        C35645f0.m144275o(strM147314b, "getFqName(scopeOwner).asString()");
        ScopeKind scopeKind = ScopeKind.CLASSIFIER;
        String strM147338b = name.m147338b();
        C35645f0.m144275o(strM147338b, "name.asString()");
        interfaceC32982c.mo134054b(filePath, position, strM147314b, scopeKind, strM147338b);
    }

    /* renamed from: b */
    public static final void m133120b(@NotNull InterfaceC32982c interfaceC32982c, @NotNull InterfaceC32981b from, @NotNull InterfaceC35864g0 scopeOwner, @NotNull C36206f name) {
        C35645f0.m144276p(interfaceC32982c, "<this>");
        C35645f0.m144276p(from, "from");
        C35645f0.m144276p(scopeOwner, "scopeOwner");
        C35645f0.m144276p(name, "name");
        String strM147303b = scopeOwner.mo145436d().m147303b();
        C35645f0.m144275o(strM147303b, "scopeOwner.fqName.asString()");
        String strM147338b = name.m147338b();
        C35645f0.m144275o(strM147338b, "name.asString()");
        m133121c(interfaceC32982c, from, strM147303b, strM147338b);
    }

    /* renamed from: c */
    public static final void m133121c(@NotNull InterfaceC32982c interfaceC32982c, @NotNull InterfaceC32981b from, @NotNull String packageFqName, @NotNull String name) {
        InterfaceC32980a location;
        C35645f0.m144276p(interfaceC32982c, "<this>");
        C35645f0.m144276p(from, "from");
        C35645f0.m144276p(packageFqName, "packageFqName");
        C35645f0.m144276p(name, "name");
        if (interfaceC32982c == InterfaceC32982c.a.f127085a || (location = from.getLocation()) == null) {
            return;
        }
        interfaceC32982c.mo134054b(location.getFilePath(), interfaceC32982c.mo134053a() ? location.getPosition() : Position.Companion.m145862a(), packageFqName, ScopeKind.PACKAGE, name);
    }
}
