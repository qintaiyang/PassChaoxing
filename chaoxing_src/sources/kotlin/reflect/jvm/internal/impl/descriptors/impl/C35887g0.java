package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35963w0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35887g0 extends AbstractC35880d {

    /* renamed from: k */
    @Nullable
    public final InterfaceC39210l<AbstractC36466d0, Void> f134312k;

    /* renamed from: l */
    public final List<AbstractC36466d0> f134313l;

    /* renamed from: m */
    public boolean f134314m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35887g0(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, boolean z11, @NotNull Variance variance, @NotNull C36206f c36206f, int i11, @NotNull InterfaceC35957t0 interfaceC35957t0, @Nullable InterfaceC39210l<AbstractC36466d0, Void> interfaceC39210l, @NotNull InterfaceC35963w0 interfaceC35963w0, @NotNull InterfaceC36414m interfaceC36414m) {
        super(interfaceC36414m, interfaceC35911k, interfaceC35844e, c36206f, variance, z11, i11, interfaceC35957t0, interfaceC35963w0);
        if (interfaceC35911k == null) {
            m145555p(19);
        }
        if (interfaceC35844e == null) {
            m145555p(20);
        }
        if (variance == null) {
            m145555p(21);
        }
        if (c36206f == null) {
            m145555p(22);
        }
        if (interfaceC35957t0 == null) {
            m145555p(23);
        }
        if (interfaceC35963w0 == null) {
            m145555p(24);
        }
        if (interfaceC36414m == null) {
            m145555p(25);
        }
        this.f134313l = new ArrayList(1);
        this.f134314m = false;
        this.f134312k = interfaceC39210l;
    }

    /* renamed from: L0 */
    public static C35887g0 m145552L0(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, boolean z11, @NotNull Variance variance, @NotNull C36206f c36206f, int i11, @NotNull InterfaceC35957t0 interfaceC35957t0, @NotNull InterfaceC36414m interfaceC36414m) {
        if (interfaceC35911k == null) {
            m145555p(6);
        }
        if (interfaceC35844e == null) {
            m145555p(7);
        }
        if (variance == null) {
            m145555p(8);
        }
        if (c36206f == null) {
            m145555p(9);
        }
        if (interfaceC35957t0 == null) {
            m145555p(10);
        }
        if (interfaceC36414m == null) {
            m145555p(11);
        }
        return m145553M0(interfaceC35911k, interfaceC35844e, z11, variance, c36206f, i11, interfaceC35957t0, null, InterfaceC35963w0.a.f134545a, interfaceC36414m);
    }

    /* renamed from: M0 */
    public static C35887g0 m145553M0(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, boolean z11, @NotNull Variance variance, @NotNull C36206f c36206f, int i11, @NotNull InterfaceC35957t0 interfaceC35957t0, @Nullable InterfaceC39210l<AbstractC36466d0, Void> interfaceC39210l, @NotNull InterfaceC35963w0 interfaceC35963w0, @NotNull InterfaceC36414m interfaceC36414m) {
        if (interfaceC35911k == null) {
            m145555p(12);
        }
        if (interfaceC35844e == null) {
            m145555p(13);
        }
        if (variance == null) {
            m145555p(14);
        }
        if (c36206f == null) {
            m145555p(15);
        }
        if (interfaceC35957t0 == null) {
            m145555p(16);
        }
        if (interfaceC35963w0 == null) {
            m145555p(17);
        }
        if (interfaceC36414m == null) {
            m145555p(18);
        }
        return new C35887g0(interfaceC35911k, interfaceC35844e, z11, variance, c36206f, i11, interfaceC35957t0, interfaceC39210l, interfaceC35963w0, interfaceC36414m);
    }

    @NotNull
    /* renamed from: N0 */
    public static InterfaceC35967y0 m145554N0(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, boolean z11, @NotNull Variance variance, @NotNull C36206f c36206f, int i11, @NotNull InterfaceC36414m interfaceC36414m) {
        if (interfaceC35911k == null) {
            m145555p(0);
        }
        if (interfaceC35844e == null) {
            m145555p(1);
        }
        if (variance == null) {
            m145555p(2);
        }
        if (c36206f == null) {
            m145555p(3);
        }
        if (interfaceC36414m == null) {
            m145555p(4);
        }
        C35887g0 c35887g0M145552L0 = m145552L0(interfaceC35911k, interfaceC35844e, z11, variance, c36206f, i11, InterfaceC35957t0.f134543a, interfaceC36414m);
        c35887g0M145552L0.m145556I0(DescriptorUtilsKt.m148117j(interfaceC35911k).m145240y());
        c35887g0M145552L0.m145562R0();
        return c35887g0M145552L0;
    }

    /* renamed from: p */
    private static /* synthetic */ void m145555p(int i11) {
        String str = (i11 == 5 || i11 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 5 || i11 == 28) ? 2 : 3];
        switch (i11) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i11 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i11 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i11) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 5 && i11 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35880d
    /* renamed from: G0 */
    public void mo145519G0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145555p(27);
        }
        InterfaceC39210l<AbstractC36466d0, Void> interfaceC39210l = this.f134312k;
        if (interfaceC39210l == null) {
            return;
        }
        interfaceC39210l.invoke(abstractC36466d0);
    }

    /* renamed from: I0 */
    public void m145556I0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145555p(26);
        }
        m145558K0();
        m145559O0(abstractC36466d0);
    }

    /* renamed from: J0 */
    public final void m145557J0() {
        if (this.f134314m) {
            return;
        }
        throw new IllegalStateException("Type parameter descriptor is not initialized: " + m145561Q0());
    }

    /* renamed from: K0 */
    public final void m145558K0() {
        if (this.f134314m) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + m145561Q0());
        }
    }

    /* renamed from: P0 */
    public boolean m145560P0() {
        return this.f134314m;
    }

    /* renamed from: Q0 */
    public final String m145561Q0() {
        return getName() + " declared in " + C36302d.m148094m(mo468b());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35880d
    @NotNull
    /* renamed from: H0 */
    public List<AbstractC36466d0> mo145520H0() {
        m145557J0();
        List<AbstractC36466d0> list = this.f134313l;
        if (list == null) {
            m145555p(28);
        }
        return list;
    }

    /* renamed from: O0 */
    public final void m145559O0(AbstractC36466d0 abstractC36466d0) {
        if (C36469e0.m148892a(abstractC36466d0)) {
            return;
        }
        this.f134313l.add(abstractC36466d0);
    }

    /* renamed from: R0 */
    public void m145562R0() {
        m145558K0();
        this.f134314m = true;
    }
}
