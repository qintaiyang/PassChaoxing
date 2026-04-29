package t60;

import java.util.Collection;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t60.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C40212b extends C35881d0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t60.b$a */
    public static final class a implements InterfaceC35962w.a<InterfaceC35955s0> {
        public a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: c */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145665c(@NotNull AbstractC36473f1 substitution) {
            C35645f0.m144276p(substitution, "substitution");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: d */
        public <V> InterfaceC35962w.a<InterfaceC35955s0> mo145666d(@NotNull InterfaceC35834a.a<V> userDataKey, V v11) {
            C35645f0.m144276p(userDataKey, "userDataKey");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: f */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145668f(@NotNull C36206f name) {
            C35645f0.m144276p(name, "name");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: h */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145670h(@NotNull AbstractC36466d0 type) {
            C35645f0.m144276p(type, "type");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: k */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145673k(@NotNull List<? extends InterfaceC35967y0> parameters) {
            C35645f0.m144276p(parameters, "parameters");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: l */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145674l(@NotNull InterfaceC35844e additionalAnnotations) {
            C35645f0.m144276p(additionalAnnotations, "additionalAnnotations");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: n */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145676n(@NotNull List<? extends InterfaceC35850b1> parameters) {
            C35645f0.m144276p(parameters, "parameters");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: p */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145678p(@NotNull AbstractC35954s visibility) {
            C35645f0.m144276p(visibility, "visibility");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: q */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145679q(@NotNull Modality modality) {
            C35645f0.m144276p(modality, "modality");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: r */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145680r(@NotNull InterfaceC35911k owner) {
            C35645f0.m144276p(owner, "owner");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: s */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145681s(@NotNull CallableMemberDescriptor.Kind kind) {
            C35645f0.m144276p(kind, "kind");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public InterfaceC35955s0 build() {
            return C40212b.this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: e */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145667e() {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: g */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145669g() {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: m */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145675m() {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: o */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145677o() {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: t */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145682t() {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: a */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145663a(@Nullable InterfaceC35926r0 interfaceC35926r0) {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: b */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145664b(@Nullable InterfaceC35926r0 interfaceC35926r0) {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: i */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145671i(@Nullable CallableMemberDescriptor callableMemberDescriptor) {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: j */
        public InterfaceC35962w.a<InterfaceC35955s0> mo145672j(boolean z11) {
            return this;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    public boolean isSuspend() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C40212b(@NotNull InterfaceC35854d containingDeclaration) {
        super(containingDeclaration, null, InterfaceC35844e.f134204w0.m145396b(), C36206f.m147337k(ErrorEntity.ERROR_FUNCTION.getDebugText()), CallableMemberDescriptor.Kind.DECLARATION, InterfaceC35957t0.f134543a);
        C35645f0.m144276p(containingDeclaration, "containingDeclaration");
        mo145531N0(null, null, C35381h0.m142535J(), C35381h0.m142535J(), C35381h0.m142535J(), C40218h.m163386d(ErrorTypeKind.RETURN_TYPE_FOR_FUNCTION, new String[0]), Modality.OPEN, C35925r.f134479e);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    @NotNull
    /* renamed from: H0 */
    public AbstractC35897o mo494H0(@NotNull InterfaceC35911k newOwner, @Nullable InterfaceC35962w interfaceC35962w, @NotNull CallableMemberDescriptor.Kind kind, @Nullable C36206f c36206f, @NotNull InterfaceC35844e annotations, @NotNull InterfaceC35957t0 source) {
        C35645f0.m144276p(newOwner, "newOwner");
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(source, "source");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: P */
    public <V> V mo145380P(@NotNull InterfaceC35834a.a<V> key) {
        C35645f0.m144276p(key, "key");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* renamed from: T */
    public void mo145347T(@NotNull Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        C35645f0.m144276p(overriddenDescriptors, "overriddenDescriptors");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: g1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public InterfaceC35955s0 mo145350f0(@NotNull InterfaceC35911k newOwner, @NotNull Modality modality, @NotNull AbstractC35954s visibility, @NotNull CallableMemberDescriptor.Kind kind, boolean z11) {
        C35645f0.m144276p(newOwner, "newOwner");
        C35645f0.m144276p(modality, "modality");
        C35645f0.m144276p(visibility, "visibility");
        C35645f0.m144276p(kind, "kind");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0
    @NotNull
    /* renamed from: o */
    public InterfaceC35962w.a<InterfaceC35955s0> mo145536o() {
        return new a();
    }
}
