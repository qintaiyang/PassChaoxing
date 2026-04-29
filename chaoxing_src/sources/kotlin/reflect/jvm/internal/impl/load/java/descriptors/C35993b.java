package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35882e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.descriptors.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35993b extends C35882e implements InterfaceC35992a {

    /* renamed from: I */
    public static final /* synthetic */ boolean f134637I = false;

    /* renamed from: G */
    public Boolean f134638G;

    /* renamed from: H */
    public Boolean f134639H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35993b(@NotNull InterfaceC35854d interfaceC35854d, @Nullable C35993b c35993b, @NotNull InterfaceC35844e interfaceC35844e, boolean z11, @NotNull CallableMemberDescriptor.Kind kind, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        super(interfaceC35854d, c35993b, interfaceC35844e, z11, kind, interfaceC35957t0);
        if (interfaceC35854d == null) {
            m146002p(0);
        }
        if (interfaceC35844e == null) {
            m146002p(1);
        }
        if (kind == null) {
            m146002p(2);
        }
        if (interfaceC35957t0 == null) {
            m146002p(3);
        }
        this.f134638G = null;
        this.f134639H = null;
    }

    /* renamed from: p */
    private static /* synthetic */ void m146002p(int i11) {
        String str = (i11 == 11 || i11 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 11 || i11 == 18) ? 2 : 3];
        switch (i11) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i11 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i11 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 11 && i11 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    /* renamed from: p1 */
    public static C35993b m146003p1(@NotNull InterfaceC35854d interfaceC35854d, @NotNull InterfaceC35844e interfaceC35844e, boolean z11, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35854d == null) {
            m146002p(4);
        }
        if (interfaceC35844e == null) {
            m146002p(5);
        }
        if (interfaceC35957t0 == null) {
            m146002p(6);
        }
        return new C35993b(interfaceC35854d, null, interfaceC35844e, z11, CallableMemberDescriptor.Kind.DECLARATION, interfaceC35957t0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    /* renamed from: M0 */
    public boolean mo145613M0() {
        return this.f134638G.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    /* renamed from: o0 */
    public boolean mo145384o0() {
        return this.f134639H.booleanValue();
    }

    @NotNull
    /* renamed from: o1 */
    public C35993b m146004o1(@NotNull InterfaceC35854d interfaceC35854d, @Nullable C35993b c35993b, @NotNull CallableMemberDescriptor.Kind kind, @NotNull InterfaceC35957t0 interfaceC35957t0, @NotNull InterfaceC35844e interfaceC35844e) {
        if (interfaceC35854d == null) {
            m146002p(12);
        }
        if (kind == null) {
            m146002p(13);
        }
        if (interfaceC35957t0 == null) {
            m146002p(14);
        }
        if (interfaceC35844e == null) {
            m146002p(15);
        }
        return new C35993b(interfaceC35854d, c35993b, interfaceC35844e, this.f134299E, kind, interfaceC35957t0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35882e
    @NotNull
    /* renamed from: q1, reason: merged with bridge method [inline-methods] */
    public C35993b mo494H0(@NotNull InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35962w interfaceC35962w, @NotNull CallableMemberDescriptor.Kind kind, @Nullable C36206f c36206f, @NotNull InterfaceC35844e interfaceC35844e, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35911k == null) {
            m146002p(7);
        }
        if (kind == null) {
            m146002p(8);
        }
        if (interfaceC35844e == null) {
            m146002p(9);
        }
        if (interfaceC35957t0 == null) {
            m146002p(10);
        }
        if (kind == CallableMemberDescriptor.Kind.DECLARATION || kind == CallableMemberDescriptor.Kind.SYNTHESIZED) {
            C35993b c35993bM146004o1 = m146004o1((InterfaceC35854d) interfaceC35911k, (C35993b) interfaceC35962w, kind, interfaceC35957t0, interfaceC35844e);
            c35993bM146004o1.mo145621U0(mo145613M0());
            c35993bM146004o1.mo145622V0(mo145384o0());
            return c35993bM146004o1;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC35911k + "\nkind: " + kind);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35992a
    @NotNull
    /* renamed from: r1, reason: merged with bridge method [inline-methods] */
    public C35993b mo145998l0(@Nullable AbstractC36466d0 abstractC36466d0, @NotNull List<AbstractC36466d0> list, @NotNull AbstractC36466d0 abstractC36466d02, @Nullable Pair<InterfaceC35834a.a<?>, ?> pair) {
        if (list == null) {
            m146002p(16);
        }
        if (abstractC36466d02 == null) {
            m146002p(17);
        }
        C35993b c35993bMo494H0 = mo494H0(mo468b(), null, mo145351h(), null, getAnnotations(), getSource());
        c35993bMo494H0.mo145531N0(abstractC36466d0 == null ? null : C36270c.m147994i(c35993bMo494H0, abstractC36466d0, InterfaceC35844e.f134204w0.m145396b()), mo145381d0(), C35381h0.m142535J(), getTypeParameters(), C35998g.m146009a(list, mo145382g(), c35993bMo494H0), abstractC36466d02, mo472i(), getVisibility());
        if (pair != null) {
            c35993bMo494H0.m145616Q0(pair.getFirst(), pair.getSecond());
        }
        return c35993bMo494H0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    /* renamed from: U0 */
    public void mo145621U0(boolean z11) {
        this.f134638G = Boolean.valueOf(z11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    /* renamed from: V0 */
    public void mo145622V0(boolean z11) {
        this.f134639H = Boolean.valueOf(z11);
    }
}
