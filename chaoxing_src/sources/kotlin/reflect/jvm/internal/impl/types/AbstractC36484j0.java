package kotlin.reflect.jvm.internal.impl.types;

import java.util.Iterator;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.text.C36664d0;
import org.jetbrains.annotations.NotNull;
import v60.InterfaceC40671i;
import v60.InterfaceC40673k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36484j0 extends AbstractC36491l1 implements InterfaceC40671i, InterfaceC40673k {
    public AbstractC36484j0() {
        super(null);
    }

    @NotNull
    /* renamed from: Q0 */
    public abstract AbstractC36484j0 mo146400Q0(boolean z11);

    @NotNull
    /* renamed from: R0 */
    public abstract AbstractC36484j0 mo146401R0(@NotNull C36520w0 c36520w0);

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<InterfaceC35842c> it = getAnnotations().iterator();
        while (it.hasNext()) {
            C36664d0.m149796u0(sb2, "[", DescriptorRenderer.m147681u(DescriptorRenderer.f135542j, it.next(), null, 2, null), "] ");
        }
        sb2.append(mo148013J0());
        if (!mo148011H0().isEmpty()) {
            C35411r0.m143360p3(mo148011H0(), sb2, ", ", "<", ">", 0, null, null, 112, null);
        }
        if (mo146399K0()) {
            sb2.append("?");
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
