package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35869i0 {
    /* renamed from: a */
    public static final void m145440a(@NotNull InterfaceC35867h0 interfaceC35867h0, @NotNull C36203c fqName, @NotNull Collection<InterfaceC35864g0> packageFragments) {
        C35645f0.m144276p(interfaceC35867h0, "<this>");
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(packageFragments, "packageFragments");
        if (interfaceC35867h0 instanceof InterfaceC35910j0) {
            ((InterfaceC35910j0) interfaceC35867h0).mo145367b(fqName, packageFragments);
        } else {
            packageFragments.addAll(interfaceC35867h0.mo145366a(fqName));
        }
    }

    /* renamed from: b */
    public static final boolean m145441b(@NotNull InterfaceC35867h0 interfaceC35867h0, @NotNull C36203c fqName) {
        C35645f0.m144276p(interfaceC35867h0, "<this>");
        C35645f0.m144276p(fqName, "fqName");
        return interfaceC35867h0 instanceof InterfaceC35910j0 ? ((InterfaceC35910j0) interfaceC35867h0).mo145368c(fqName) : m145442c(interfaceC35867h0, fqName).isEmpty();
    }

    @NotNull
    /* renamed from: c */
    public static final List<InterfaceC35864g0> m145442c(@NotNull InterfaceC35867h0 interfaceC35867h0, @NotNull C36203c fqName) {
        C35645f0.m144276p(interfaceC35867h0, "<this>");
        C35645f0.m144276p(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        m145440a(interfaceC35867h0, fqName, arrayList);
        return arrayList;
    }
}
