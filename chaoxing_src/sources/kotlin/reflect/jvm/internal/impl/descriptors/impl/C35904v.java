package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35969z0;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36483j;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35904v extends AbstractC35884f {

    /* renamed from: r */
    public static final /* synthetic */ boolean f134414r = false;

    /* renamed from: j */
    public final ClassKind f134415j;

    /* renamed from: k */
    public final boolean f134416k;

    /* renamed from: l */
    public Modality f134417l;

    /* renamed from: m */
    public AbstractC35954s f134418m;

    /* renamed from: n */
    public InterfaceC36526z0 f134419n;

    /* renamed from: o */
    public List<InterfaceC35967y0> f134420o;

    /* renamed from: p */
    public final Collection<AbstractC36466d0> f134421p;

    /* renamed from: q */
    public final InterfaceC36414m f134422q;

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @Nullable
    /* renamed from: B */
    public InterfaceC35851c mo458B() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @Nullable
    /* renamed from: h0 */
    public AbstractC35969z0<AbstractC36484j0> mo471h0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    public boolean isInline() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: j0 */
    public boolean mo473j0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: m0 */
    public boolean mo475m0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: r0 */
    public boolean mo479r0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @Nullable
    /* renamed from: t0 */
    public InterfaceC35854d mo481t0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: w */
    public boolean mo483w() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: x */
    public boolean mo484x() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: y */
    public boolean mo485y() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35904v(@NotNull InterfaceC35911k interfaceC35911k, @NotNull ClassKind classKind, boolean z11, boolean z12, @NotNull C36206f c36206f, @NotNull InterfaceC35957t0 interfaceC35957t0, @NotNull InterfaceC36414m interfaceC36414m) {
        super(interfaceC36414m, interfaceC35911k, c36206f, interfaceC35957t0, z12);
        if (interfaceC35911k == null) {
            m145698q0(0);
        }
        if (classKind == null) {
            m145698q0(1);
        }
        if (c36206f == null) {
            m145698q0(2);
        }
        if (interfaceC35957t0 == null) {
            m145698q0(3);
        }
        if (interfaceC36414m == null) {
            m145698q0(4);
        }
        this.f134421p = new ArrayList();
        this.f134422q = interfaceC36414m;
        this.f134415j = classKind;
        this.f134416k = z11;
    }

    /* renamed from: G0 */
    public void m145699G0() {
        this.f134419n = new C36483j(this, this.f134420o, this.f134421p, this.f134422q);
        Iterator<InterfaceC35851c> it = mo469f().iterator();
        while (it.hasNext()) {
            ((C35882e) it.next()).m145628c1(mo145407u());
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: H0, reason: merged with bridge method [inline-methods] */
    public Set<InterfaceC35851c> mo469f() {
        Set<InterfaceC35851c> set = Collections.EMPTY_SET;
        if (set == null) {
            m145698q0(13);
        }
        return set;
    }

    /* renamed from: I0 */
    public void m145701I0(@NotNull Modality modality) {
        if (modality == null) {
            m145698q0(6);
        }
        this.f134417l = modality;
    }

    /* renamed from: J0 */
    public void m145702J0(@NotNull List<InterfaceC35967y0> list) {
        if (list == null) {
            m145698q0(14);
        }
        if (this.f134420o == null) {
            this.f134420o = new ArrayList(list);
            return;
        }
        throw new IllegalStateException("Type parameters are already set for " + getName());
    }

    /* renamed from: K0 */
    public void m145703K0(@NotNull AbstractC35954s abstractC35954s) {
        if (abstractC35954s == null) {
            m145698q0(9);
        }
        this.f134418m = abstractC35954s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
    @NotNull
    public InterfaceC35844e getAnnotations() {
        InterfaceC35844e interfaceC35844eM145396b = InterfaceC35844e.f134204w0.m145396b();
        if (interfaceC35844eM145396b == null) {
            m145698q0(5);
        }
        return interfaceC35844eM145396b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    public AbstractC35954s getVisibility() {
        AbstractC35954s abstractC35954s = this.f134418m;
        if (abstractC35954s == null) {
            m145698q0(10);
        }
        return abstractC35954s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: h */
    public ClassKind mo470h() {
        ClassKind classKind = this.f134415j;
        if (classKind == null) {
            m145698q0(8);
        }
        return classKind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    /* renamed from: i */
    public Modality mo472i() {
        Modality modality = this.f134417l;
        if (modality == null) {
            m145698q0(7);
        }
        return modality;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    /* renamed from: k */
    public boolean mo474k() {
        return this.f134416k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35900r
    @NotNull
    /* renamed from: p0 */
    public MemberScope mo476p0(@NotNull AbstractC36448f abstractC36448f) {
        if (abstractC36448f == null) {
            m145698q0(16);
        }
        MemberScope.C36317b c36317b = MemberScope.C36317b.f135693b;
        if (c36317b == null) {
            m145698q0(17);
        }
        return c36317b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: q */
    public InterfaceC36526z0 mo477q() {
        InterfaceC36526z0 interfaceC36526z0 = this.f134419n;
        if (interfaceC36526z0 == null) {
            m145698q0(11);
        }
        return interfaceC36526z0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: r */
    public Collection<InterfaceC35854d> mo478r() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m145698q0(19);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: s0 */
    public MemberScope mo480s0() {
        MemberScope.C36317b c36317b = MemberScope.C36317b.f135693b;
        if (c36317b == null) {
            m145698q0(18);
        }
        return c36317b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    @NotNull
    /* renamed from: v */
    public List<InterfaceC35967y0> mo482v() {
        List<InterfaceC35967y0> list = this.f134420o;
        if (list == null) {
            m145698q0(15);
        }
        return list;
    }

    /* renamed from: q0 */
    private static /* synthetic */ void m145698q0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i12 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i11) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i11) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public String toString() {
        return AbstractC35890i.m145566p0(this);
    }
}
