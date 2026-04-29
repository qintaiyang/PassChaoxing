package r60;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r60.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C39471e implements InterfaceC39473g, InterfaceC39476j {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35854d f143214a;

    /* renamed from: b */
    @NotNull
    public final C39471e f143215b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC35854d f143216c;

    public C39471e(@NotNull InterfaceC35854d classDescriptor, @Nullable C39471e c39471e) {
        C35645f0.m144276p(classDescriptor, "classDescriptor");
        this.f143214a = classDescriptor;
        this.f143215b = c39471e == null ? this : c39471e;
        this.f143216c = classDescriptor;
    }

    @Override // r60.InterfaceC39474h
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC36484j0 getType() {
        AbstractC36484j0 abstractC36484j0Mo145407u = this.f143214a.mo145407u();
        C35645f0.m144275o(abstractC36484j0Mo145407u, "classDescriptor.defaultType");
        return abstractC36484j0Mo145407u;
    }

    public boolean equals(@Nullable Object obj) {
        InterfaceC35854d interfaceC35854d = this.f143214a;
        C39471e c39471e = obj instanceof C39471e ? (C39471e) obj : null;
        return C35645f0.m144267g(interfaceC35854d, c39471e != null ? c39471e.f143214a : null);
    }

    public int hashCode() {
        return this.f143214a.hashCode();
    }

    @Override // r60.InterfaceC39476j
    @NotNull
    /* renamed from: m */
    public final InterfaceC35854d mo160264m() {
        return this.f143214a;
    }

    @NotNull
    public String toString() {
        return "Class{" + getType() + '}';
    }
}
