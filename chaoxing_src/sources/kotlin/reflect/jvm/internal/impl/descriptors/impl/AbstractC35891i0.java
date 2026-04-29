package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36410i;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35891i0 extends AbstractC35889h0 {

    /* renamed from: j */
    public static final /* synthetic */ boolean f134320j = false;

    /* renamed from: g */
    public final boolean f134321g;

    /* renamed from: h */
    public InterfaceC36410i<AbstractC36283g<?>> f134322h;

    /* renamed from: i */
    public InterfaceC39199a<InterfaceC36410i<AbstractC36283g<?>>> f134323i;

    /* renamed from: p */
    private static /* synthetic */ void m145567p(int i11) {
        Object[] objArr = new Object[3];
        if (i11 == 1) {
            objArr[0] = "annotations";
        } else if (i11 == 2) {
            objArr[0] = "name";
        } else if (i11 == 3) {
            objArr[0] = "source";
        } else if (i11 == 4 || i11 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i11 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i11 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC35891i0(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f, @Nullable AbstractC36466d0 abstractC36466d0, boolean z11, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        super(interfaceC35911k, interfaceC35844e, c36206f, abstractC36466d0, interfaceC35957t0);
        if (interfaceC35911k == null) {
            m145567p(0);
        }
        if (interfaceC35844e == null) {
            m145567p(1);
        }
        if (c36206f == null) {
            m145567p(2);
        }
        if (interfaceC35957t0 == null) {
            m145567p(3);
        }
        this.f134321g = z11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1
    /* renamed from: E */
    public boolean mo145430E() {
        return this.f134321g;
    }

    /* renamed from: H0 */
    public void m145568H0(@Nullable InterfaceC36410i<AbstractC36283g<?>> interfaceC36410i, @NotNull InterfaceC39199a<InterfaceC36410i<AbstractC36283g<?>>> interfaceC39199a) {
        if (interfaceC39199a == null) {
            m145567p(5);
        }
        this.f134323i = interfaceC39199a;
        if (interfaceC36410i == null) {
            interfaceC36410i = interfaceC39199a.invoke();
        }
        this.f134322h = interfaceC36410i;
    }

    /* renamed from: I0 */
    public void m145569I0(@NotNull InterfaceC39199a<InterfaceC36410i<AbstractC36283g<?>>> interfaceC39199a) {
        if (interfaceC39199a == null) {
            m145567p(4);
        }
        m145568H0(null, interfaceC39199a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1
    @Nullable
    /* renamed from: u0 */
    public AbstractC36283g<?> mo145431u0() {
        InterfaceC36410i<AbstractC36283g<?>> interfaceC36410i = this.f134322h;
        if (interfaceC36410i != null) {
            return interfaceC36410i.invoke();
        }
        return null;
    }
}
