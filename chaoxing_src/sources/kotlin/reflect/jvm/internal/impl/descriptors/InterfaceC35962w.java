package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public interface InterfaceC35962w extends CallableMemberDescriptor {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.w$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public interface a<D extends InterfaceC35962w> {
        @NotNull
        /* renamed from: a */
        a<D> mo145663a(@Nullable InterfaceC35926r0 interfaceC35926r0);

        @NotNull
        /* renamed from: b */
        a<D> mo145664b(@Nullable InterfaceC35926r0 interfaceC35926r0);

        @Nullable
        D build();

        @NotNull
        /* renamed from: c */
        a<D> mo145665c(@NotNull AbstractC36473f1 abstractC36473f1);

        @NotNull
        /* renamed from: d */
        <V> a<D> mo145666d(@NotNull InterfaceC35834a.a<V> aVar, V v11);

        @NotNull
        /* renamed from: e */
        a<D> mo145667e();

        @NotNull
        /* renamed from: f */
        a<D> mo145668f(@NotNull C36206f c36206f);

        @NotNull
        /* renamed from: g */
        a<D> mo145669g();

        @NotNull
        /* renamed from: h */
        a<D> mo145670h(@NotNull AbstractC36466d0 abstractC36466d0);

        @NotNull
        /* renamed from: i */
        a<D> mo145671i(@Nullable CallableMemberDescriptor callableMemberDescriptor);

        @NotNull
        /* renamed from: j */
        a<D> mo145672j(boolean z11);

        @NotNull
        /* renamed from: k */
        a<D> mo145673k(@NotNull List<InterfaceC35967y0> list);

        @NotNull
        /* renamed from: l */
        a<D> mo145674l(@NotNull InterfaceC35844e interfaceC35844e);

        @NotNull
        /* renamed from: m */
        a<D> mo145675m();

        @NotNull
        /* renamed from: n */
        a<D> mo145676n(@NotNull List<InterfaceC35850b1> list);

        @NotNull
        /* renamed from: o */
        a<D> mo145677o();

        @NotNull
        /* renamed from: p */
        a<D> mo145678p(@NotNull AbstractC35954s abstractC35954s);

        @NotNull
        /* renamed from: q */
        a<D> mo145679q(@NotNull Modality modality);

        @NotNull
        /* renamed from: r */
        a<D> mo145680r(@NotNull InterfaceC35911k interfaceC35911k);

        @NotNull
        /* renamed from: s */
        a<D> mo145681s(@NotNull CallableMemberDescriptor.Kind kind);

        @NotNull
        /* renamed from: t */
        a<D> mo145682t();
    }

    /* renamed from: A */
    boolean mo493A();

    /* renamed from: E0 */
    boolean mo145611E0();

    /* renamed from: U */
    boolean mo145620U();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: a */
    InterfaceC35962w mo145348a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35913l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: b */
    InterfaceC35911k mo468b();

    @Nullable
    /* renamed from: c */
    InterfaceC35962w mo145415c(@NotNull TypeSubstitutor typeSubstitutor);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: e */
    Collection<? extends InterfaceC35962w> mo145349e();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    boolean isSuspend();

    @NotNull
    /* renamed from: o */
    a<? extends InterfaceC35962w> mo145536o();

    @Nullable
    /* renamed from: y0 */
    InterfaceC35962w mo145632y0();
}
