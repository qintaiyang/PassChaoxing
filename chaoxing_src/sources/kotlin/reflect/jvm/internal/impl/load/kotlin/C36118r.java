package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35959u0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36377o;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36360e;
import m60.C37674e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36118r implements InterfaceC36360e {

    /* renamed from: b */
    @NotNull
    public final InterfaceC36116p f135045b;

    /* renamed from: c */
    @Nullable
    public final C36377o<C37674e> f135046c;

    /* renamed from: d */
    public final boolean f135047d;

    /* renamed from: e */
    @NotNull
    public final DeserializedContainerAbiStability f135048e;

    public C36118r(@NotNull InterfaceC36116p binaryClass, @Nullable C36377o<C37674e> c36377o, boolean z11, @NotNull DeserializedContainerAbiStability abiStability) {
        C35645f0.m144276p(binaryClass, "binaryClass");
        C35645f0.m144276p(abiStability, "abiStability");
        this.f135045b = binaryClass;
        this.f135046c = c36377o;
        this.f135047d = z11;
        this.f135048e = abiStability;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36360e
    @NotNull
    /* renamed from: a */
    public String mo146620a() {
        return "Class '" + this.f135045b.mo132034c().m147292b().m147303b() + '\'';
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0
    @NotNull
    /* renamed from: b */
    public InterfaceC35959u0 mo132017b() {
        InterfaceC35959u0 NO_SOURCE_FILE = InterfaceC35959u0.f134544a;
        C35645f0.m144275o(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC36116p m146662d() {
        return this.f135045b;
    }

    @NotNull
    public String toString() {
        return C36118r.class.getSimpleName() + ": " + this.f135045b;
    }
}
