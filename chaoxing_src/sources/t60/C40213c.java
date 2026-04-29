package t60;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35381h0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35797d;
import kotlin.reflect.jvm.internal.impl.descriptors.C35852c0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t60.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C40213c implements InterfaceC35855d0 {

    /* renamed from: a */
    @NotNull
    public static final C40213c f146485a = new C40213c();

    /* renamed from: b */
    @NotNull
    public static final C36206f f146486b;

    /* renamed from: c */
    @NotNull
    public static final List<InterfaceC35855d0> f146487c;

    /* renamed from: d */
    @NotNull
    public static final List<InterfaceC35855d0> f146488d;

    /* renamed from: e */
    @NotNull
    public static final Set<InterfaceC35855d0> f146489e;

    /* renamed from: f */
    @NotNull
    public static final AbstractC35802g f146490f;

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @Nullable
    /* renamed from: b */
    public InterfaceC35911k mo468b() {
        return null;
    }

    static {
        C36206f c36206fM147337k = C36206f.m147337k(ErrorEntity.ERROR_MODULE.getDebugText());
        C35645f0.m144275o(c36206fM147337k, "special(ErrorEntity.ERROR_MODULE.debugText)");
        f146486b = c36206fM147337k;
        f146487c = C35381h0.m142535J();
        f146488d = C35381h0.m142535J();
        f146489e = C35424v1.m143436k();
        f146490f = C35797d.f133965i.m145131a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0
    /* renamed from: D */
    public boolean mo145421D(@NotNull InterfaceC35855d0 targetModule) {
        C35645f0.m144276p(targetModule, "targetModule");
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0
    @NotNull
    /* renamed from: O */
    public InterfaceC35912k0 mo145422O(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0
    @NotNull
    /* renamed from: R */
    public List<InterfaceC35855d0> mo145423R() {
        return f146488d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0
    @Nullable
    /* renamed from: V */
    public <T> T mo145424V(@NotNull C35852c0<T> capability) {
        C35645f0.m144276p(capability, "capability");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @Nullable
    /* renamed from: X */
    public <R, D> R mo145403X(@NotNull InterfaceC35915m<R, D> visitor, D d11) {
        C35645f0.m144276p(visitor, "visitor");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
    @NotNull
    public InterfaceC35844e getAnnotations() {
        return InterfaceC35844e.f134204w0.m145396b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0
    @NotNull
    /* renamed from: n */
    public Collection<C36203c> mo145425n(@NotNull C36203c fqName, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(nameFilter, "nameFilter");
        return C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: p */
    public C36206f m163374p() {
        return f146486b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0
    @NotNull
    /* renamed from: s */
    public AbstractC35802g mo145426s() {
        return f146490f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35861f0
    @NotNull
    public C36206f getName() {
        return m163374p();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: a */
    public InterfaceC35911k mo145348a() {
        return this;
    }
}
