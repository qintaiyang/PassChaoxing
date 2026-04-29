package b60;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b60.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC2889e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b60.e$a */
    public static final class a implements InterfaceC2889e {

        /* renamed from: a */
        @NotNull
        public static final a f2887a = new a();

        @Override // b60.InterfaceC2889e
        @NotNull
        /* renamed from: a */
        public AbstractC36484j0 mo4006a(@NotNull C36202b classId, @NotNull AbstractC36484j0 computedType) {
            C35645f0.m144276p(classId, "classId");
            C35645f0.m144276p(computedType, "computedType");
            return computedType;
        }
    }

    @NotNull
    /* renamed from: a */
    AbstractC36484j0 mo4006a(@NotNull C36202b c36202b, @NotNull AbstractC36484j0 abstractC36484j0);
}
