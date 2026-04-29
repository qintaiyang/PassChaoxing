package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import k60.AbstractC35270a;
import k60.InterfaceC35272c;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36367e {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35272c f135873a;

    /* renamed from: b */
    @NotNull
    public final ProtoBuf.Class f135874b;

    /* renamed from: c */
    @NotNull
    public final AbstractC35270a f135875c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC35957t0 f135876d;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36367e)) {
            return false;
        }
        C36367e c36367e = (C36367e) obj;
        return C35645f0.m144267g(this.f135873a, c36367e.f135873a) && C35645f0.m144267g(this.f135874b, c36367e.f135874b) && C35645f0.m144267g(this.f135875c, c36367e.f135875c) && C35645f0.m144267g(this.f135876d, c36367e.f135876d);
    }

    public C36367e(@NotNull InterfaceC35272c nameResolver, @NotNull ProtoBuf.Class classProto, @NotNull AbstractC35270a metadataVersion, @NotNull InterfaceC35957t0 sourceElement) {
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(classProto, "classProto");
        C35645f0.m144276p(metadataVersion, "metadataVersion");
        C35645f0.m144276p(sourceElement, "sourceElement");
        this.f135873a = nameResolver;
        this.f135874b = classProto;
        this.f135875c = metadataVersion;
        this.f135876d = sourceElement;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC35272c m148478a() {
        return this.f135873a;
    }

    @NotNull
    /* renamed from: b */
    public final ProtoBuf.Class m148479b() {
        return this.f135874b;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC35270a m148480c() {
        return this.f135875c;
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC35957t0 m148481d() {
        return this.f135876d;
    }

    public int hashCode() {
        return (((((this.f135873a.hashCode() * 31) + this.f135874b.hashCode()) * 31) + this.f135875c.hashCode()) * 31) + this.f135876d.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClassData(nameResolver=" + this.f135873a + ", classProto=" + this.f135874b + ", metadataVersion=" + this.f135875c + ", sourceElement=" + this.f135876d + ')';
    }
}
