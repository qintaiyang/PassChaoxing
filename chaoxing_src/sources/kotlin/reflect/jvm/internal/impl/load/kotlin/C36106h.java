package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36376n;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36106h implements InterfaceC36376n {

    /* renamed from: a */
    @NotNull
    public static final C36106h f134986a = new C36106h();

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36376n
    @NotNull
    /* renamed from: a */
    public AbstractC36466d0 mo146575a(@NotNull ProtoBuf.Type proto, @NotNull String flexibleId, @NotNull AbstractC36484j0 lowerBound, @NotNull AbstractC36484j0 upperBound) {
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(flexibleId, "flexibleId");
        C35645f0.m144276p(lowerBound, "lowerBound");
        C35645f0.m144276p(upperBound, "upperBound");
        return !C35645f0.m144267g(flexibleId, "kotlin.jvm.PlatformType") ? C40218h.m163386d(ErrorTypeKind.ERROR_FLEXIBLE_TYPE, flexibleId, lowerBound.toString(), upperBound.toString()) : proto.hasExtension(JvmProtoBuf.f135250g) ? new RawTypeImpl(lowerBound, upperBound) : KotlinTypeFactory.m148643d(lowerBound, upperBound);
    }
}
