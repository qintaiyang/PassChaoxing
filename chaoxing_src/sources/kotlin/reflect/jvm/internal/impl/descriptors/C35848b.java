package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35848b implements InterfaceC35967y0 {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35967y0 f134211a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35911k f134212b;

    /* renamed from: c */
    public final int f134213c;

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0
    /* renamed from: G */
    public boolean mo145402G() {
        return true;
    }

    public C35848b(@NotNull InterfaceC35967y0 originalDescriptor, @NotNull InterfaceC35911k declarationDescriptor, int i11) {
        C35645f0.m144276p(originalDescriptor, "originalDescriptor");
        C35645f0.m144276p(declarationDescriptor, "declarationDescriptor");
        this.f134211a = originalDescriptor;
        this.f134212b = declarationDescriptor;
        this.f134213c = i11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(InterfaceC35915m<R, D> interfaceC35915m, D d11) {
        return (R) this.f134211a.mo145403X(interfaceC35915m, d11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35913l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: b */
    public InterfaceC35911k mo468b() {
        return this.f134212b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0
    @NotNull
    /* renamed from: e0 */
    public InterfaceC36414m mo145404e0() {
        return this.f134211a.mo145404e0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
    @NotNull
    public InterfaceC35844e getAnnotations() {
        return this.f134211a.getAnnotations();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0
    public int getIndex() {
        return this.f134213c + this.f134211a.getIndex();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35861f0
    @NotNull
    public C36206f getName() {
        return this.f134211a.getName();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n
    @NotNull
    public InterfaceC35957t0 getSource() {
        return this.f134211a.getSource();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0
    @NotNull
    public List<AbstractC36466d0> getUpperBounds() {
        return this.f134211a.getUpperBounds();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0
    /* renamed from: j */
    public boolean mo145405j() {
        return this.f134211a.mo145405j();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0
    @NotNull
    /* renamed from: l */
    public Variance mo145406l() {
        return this.f134211a.mo145406l();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: q */
    public InterfaceC36526z0 mo477q() {
        return this.f134211a.mo477q();
    }

    @NotNull
    public String toString() {
        return this.f134211a + "[inner-copy]";
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: u */
    public AbstractC36484j0 mo145407u() {
        return this.f134211a.mo145407u();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: a */
    public InterfaceC35967y0 mo145348a() {
        InterfaceC35967y0 interfaceC35967y0Mo145348a = this.f134211a.mo145348a();
        C35645f0.m144275o(interfaceC35967y0Mo145348a, "originalDescriptor.original");
        return interfaceC35967y0Mo145348a;
    }
}
