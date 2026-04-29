package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import v60.InterfaceC40676n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35967y0 extends InterfaceC35860f, InterfaceC40676n {
    /* renamed from: G */
    boolean mo145402G();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: a */
    InterfaceC35967y0 mo145348a();

    @NotNull
    /* renamed from: e0 */
    InterfaceC36414m mo145404e0();

    int getIndex();

    @NotNull
    List<AbstractC36466d0> getUpperBounds();

    /* renamed from: j */
    boolean mo145405j();

    @NotNull
    /* renamed from: l */
    Variance mo145406l();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: q */
    InterfaceC36526z0 mo477q();
}
