package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public interface InterfaceC35854d extends InterfaceC35857e, InterfaceC35863g {
    @Nullable
    /* renamed from: B */
    InterfaceC35851c mo458B();

    @NotNull
    /* renamed from: I */
    MemberScope mo145416I();

    @NotNull
    /* renamed from: J */
    MemberScope mo145417J();

    @NotNull
    /* renamed from: W */
    InterfaceC35926r0 mo145418W();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: a */
    InterfaceC35854d mo145348a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35913l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: b */
    InterfaceC35911k mo468b();

    @NotNull
    /* renamed from: f */
    Collection<InterfaceC35851c> mo469f();

    @NotNull
    AbstractC35954s getVisibility();

    @NotNull
    /* renamed from: h */
    ClassKind mo470h();

    @Nullable
    /* renamed from: h0 */
    AbstractC35969z0<AbstractC36484j0> mo471h0();

    @NotNull
    /* renamed from: i */
    Modality mo472i();

    boolean isInline();

    @NotNull
    /* renamed from: k0 */
    List<InterfaceC35926r0> mo145419k0();

    /* renamed from: m0 */
    boolean mo475m0();

    @NotNull
    /* renamed from: r */
    Collection<InterfaceC35854d> mo478r();

    @NotNull
    /* renamed from: s0 */
    MemberScope mo480s0();

    @Nullable
    /* renamed from: t0 */
    InterfaceC35854d mo481t0();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: u */
    AbstractC36484j0 mo145407u();

    @NotNull
    /* renamed from: v */
    List<InterfaceC35967y0> mo482v();

    /* renamed from: w */
    boolean mo483w();

    @NotNull
    /* renamed from: w0 */
    MemberScope mo145420w0(@NotNull AbstractC36473f1 abstractC36473f1);

    /* renamed from: x */
    boolean mo484x();

    /* renamed from: y */
    boolean mo485y();
}
