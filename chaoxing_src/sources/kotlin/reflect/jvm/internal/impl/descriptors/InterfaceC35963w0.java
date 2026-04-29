package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35963w0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.w0$a */
    public static final class a implements InterfaceC35963w0 {

        /* renamed from: a */
        @NotNull
        public static final a f134545a = new a();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35963w0
        @NotNull
        /* renamed from: a */
        public Collection<AbstractC36466d0> mo145853a(@NotNull InterfaceC36526z0 currentTypeConstructor, @NotNull Collection<? extends AbstractC36466d0> superTypes, @NotNull InterfaceC39210l<? super InterfaceC36526z0, ? extends Iterable<? extends AbstractC36466d0>> neighbors, @NotNull InterfaceC39210l<? super AbstractC36466d0, C35487h2> reportLoop) {
            C35645f0.m144276p(currentTypeConstructor, "currentTypeConstructor");
            C35645f0.m144276p(superTypes, "superTypes");
            C35645f0.m144276p(neighbors, "neighbors");
            C35645f0.m144276p(reportLoop, "reportLoop");
            return superTypes;
        }
    }

    @NotNull
    /* renamed from: a */
    Collection<AbstractC36466d0> mo145853a(@NotNull InterfaceC36526z0 interfaceC36526z0, @NotNull Collection<? extends AbstractC36466d0> collection, @NotNull InterfaceC39210l<? super InterfaceC36526z0, ? extends Iterable<? extends AbstractC36466d0>> interfaceC39210l, @NotNull InterfaceC39210l<? super AbstractC36466d0, C35487h2> interfaceC39210l2);
}
