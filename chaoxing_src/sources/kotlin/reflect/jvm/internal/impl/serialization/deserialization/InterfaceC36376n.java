package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36376n {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.n$a */
    public static final class a implements InterfaceC36376n {

        /* renamed from: a */
        @NotNull
        public static final a f135914a = new a();

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36376n
        @NotNull
        /* renamed from: a */
        public AbstractC36466d0 mo146575a(@NotNull ProtoBuf.Type proto, @NotNull String flexibleId, @NotNull AbstractC36484j0 lowerBound, @NotNull AbstractC36484j0 upperBound) {
            C35645f0.m144276p(proto, "proto");
            C35645f0.m144276p(flexibleId, "flexibleId");
            C35645f0.m144276p(lowerBound, "lowerBound");
            C35645f0.m144276p(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    @NotNull
    /* renamed from: a */
    AbstractC36466d0 mo146575a(@NotNull ProtoBuf.Type type, @NotNull String str, @NotNull AbstractC36484j0 abstractC36484j0, @NotNull AbstractC36484j0 abstractC36484j02);
}
