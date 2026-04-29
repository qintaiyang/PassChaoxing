package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35969z0;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36483j;
import kotlin.reflect.jvm.internal.impl.types.C36492m;
import kotlin.reflect.jvm.internal.impl.types.C36503r;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35899q extends AbstractC35900r {

    /* renamed from: h */
    public static final /* synthetic */ boolean f134400h = false;

    /* renamed from: b */
    public final AbstractC35900r f134401b;

    /* renamed from: c */
    public final TypeSubstitutor f134402c;

    /* renamed from: d */
    public TypeSubstitutor f134403d;

    /* renamed from: e */
    public List<InterfaceC35967y0> f134404e;

    /* renamed from: f */
    public List<InterfaceC35967y0> f134405f;

    /* renamed from: g */
    public InterfaceC36526z0 f134406g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.q$a */
    public class a implements InterfaceC39210l<InterfaceC35967y0, Boolean> {
        public a() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(InterfaceC35967y0 interfaceC35967y0) {
            return Boolean.valueOf(!interfaceC35967y0.mo145402G());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.q$b */
    public class b implements InterfaceC39210l<AbstractC36484j0, AbstractC36484j0> {
        public b() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC36484j0 invoke(AbstractC36484j0 abstractC36484j0) {
            return C35899q.this.m145688I0(abstractC36484j0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static /* synthetic */ void m145685q0(int i11) {
        String str = (i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6 || i11 == 8 || i11 == 10 || i11 == 13 || i11 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6 || i11 == 8 || i11 == 10 || i11 == 13 || i11 == 23) ? 3 : 2];
        if (i11 == 2) {
            objArr[0] = "typeArguments";
        } else if (i11 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i11 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i11 != 6) {
            if (i11 != 8) {
                if (i11 != 10) {
                    if (i11 != 13) {
                        if (i11 != 23) {
                            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                        } else {
                            objArr[0] = "substitutor";
                        }
                    }
                }
            }
        }
        switch (i11) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6 || i11 == 8 || i11 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i11 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i11 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 2 && i11 != 3 && i11 != 5 && i11 != 6 && i11 != 8 && i11 != 10 && i11 != 13 && i11 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @Nullable
    /* renamed from: B */
    public InterfaceC35851c mo458B() {
        return this.f134401b.mo458B();
    }

    /* renamed from: G0 */
    public final TypeSubstitutor m145686G0() {
        if (this.f134403d == null) {
            if (this.f134402c.m148707k()) {
                this.f134403d = this.f134402c;
            } else {
                List<InterfaceC35967y0> parameters = this.f134401b.mo477q().getParameters();
                this.f134404e = new ArrayList(parameters.size());
                this.f134403d = C36503r.m148974b(parameters, this.f134402c.m148706j(), this, this.f134404e);
                this.f134405f = C35411r0.m143369r2(this.f134404e, new a());
            }
        }
        return this.f134403d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    @NotNull
    /* renamed from: H0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35854d mo145415c(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m145685q0(23);
        }
        return typeSubstitutor.m148707k() ? this : new C35899q(this, TypeSubstitutor.m148702h(typeSubstitutor.m148706j(), m145686G0().m148706j()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: I */
    public MemberScope mo145416I() {
        MemberScope memberScopeMo145416I = this.f134401b.mo145416I();
        if (memberScopeMo145416I == null) {
            m145685q0(28);
        }
        return memberScopeMo145416I;
    }

    @Nullable
    /* renamed from: I0 */
    public final AbstractC36484j0 m145688I0(@Nullable AbstractC36484j0 abstractC36484j0) {
        return (abstractC36484j0 == null || this.f134402c.m148707k()) ? abstractC36484j0 : (AbstractC36484j0) m145686G0().m148710p(abstractC36484j0, Variance.INVARIANT);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: J */
    public MemberScope mo145417J() {
        MemberScope memberScopeMo476p0 = mo476p0(DescriptorUtilsKt.m148122o(C36302d.m148088g(this.f134401b)));
        if (memberScopeMo476p0 == null) {
            m145685q0(12);
        }
        return memberScopeMo476p0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: W */
    public InterfaceC35926r0 mo145418W() {
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35913l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: b */
    public InterfaceC35911k mo468b() {
        InterfaceC35911k interfaceC35911kMo468b = this.f134401b.mo468b();
        if (interfaceC35911kMo468b == null) {
            m145685q0(22);
        }
        return interfaceC35911kMo468b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: f */
    public Collection<InterfaceC35851c> mo469f() {
        Collection<InterfaceC35851c> collectionMo469f = this.f134401b.mo469f();
        ArrayList arrayList = new ArrayList(collectionMo469f.size());
        for (InterfaceC35851c interfaceC35851c : collectionMo469f) {
            arrayList.add(((InterfaceC35851c) interfaceC35851c.mo145536o().mo145671i(interfaceC35851c.mo145348a()).mo145679q(interfaceC35851c.mo472i()).mo145678p(interfaceC35851c.getVisibility()).mo145681s(interfaceC35851c.mo145351h()).mo145672j(false).build()).mo145415c(m145686G0()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
    @NotNull
    public InterfaceC35844e getAnnotations() {
        InterfaceC35844e annotations = this.f134401b.getAnnotations();
        if (annotations == null) {
            m145685q0(19);
        }
        return annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35861f0
    @NotNull
    public C36206f getName() {
        C36206f name = this.f134401b.getName();
        if (name == null) {
            m145685q0(20);
        }
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n
    @NotNull
    public InterfaceC35957t0 getSource() {
        InterfaceC35957t0 interfaceC35957t0 = InterfaceC35957t0.f134543a;
        if (interfaceC35957t0 == null) {
            m145685q0(29);
        }
        return interfaceC35957t0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    public AbstractC35954s getVisibility() {
        AbstractC35954s visibility = this.f134401b.getVisibility();
        if (visibility == null) {
            m145685q0(27);
        }
        return visibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: h */
    public ClassKind mo470h() {
        ClassKind classKindMo470h = this.f134401b.mo470h();
        if (classKindMo470h == null) {
            m145685q0(25);
        }
        return classKindMo470h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @Nullable
    /* renamed from: h0 */
    public AbstractC35969z0<AbstractC36484j0> mo471h0() {
        AbstractC35969z0<AbstractC36484j0> abstractC35969z0Mo471h0 = this.f134401b.mo471h0();
        if (abstractC35969z0Mo471h0 == null) {
            return null;
        }
        return abstractC35969z0Mo471h0.m145861b(new b());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    /* renamed from: i */
    public Modality mo472i() {
        Modality modalityMo472i = this.f134401b.mo472i();
        if (modalityMo472i == null) {
            m145685q0(26);
        }
        return modalityMo472i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    public boolean isExternal() {
        return this.f134401b.isExternal();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    public boolean isInline() {
        return this.f134401b.isInline();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: j0 */
    public boolean mo473j0() {
        return this.f134401b.mo473j0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    /* renamed from: k */
    public boolean mo474k() {
        return this.f134401b.mo474k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: k0 */
    public List<InterfaceC35926r0> mo145419k0() {
        List<InterfaceC35926r0> list = Collections.EMPTY_LIST;
        if (list == null) {
            m145685q0(17);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: m0 */
    public boolean mo475m0() {
        return this.f134401b.mo475m0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35900r
    @NotNull
    /* renamed from: p */
    public MemberScope mo145500p(@NotNull AbstractC36473f1 abstractC36473f1, @NotNull AbstractC36448f abstractC36448f) {
        if (abstractC36473f1 == null) {
            m145685q0(5);
        }
        if (abstractC36448f == null) {
            m145685q0(6);
        }
        MemberScope memberScopeMo145500p = this.f134401b.mo145500p(abstractC36473f1, abstractC36448f);
        if (!this.f134402c.m148707k()) {
            return new SubstitutingScope(memberScopeMo145500p, m145686G0());
        }
        if (memberScopeMo145500p == null) {
            m145685q0(7);
        }
        return memberScopeMo145500p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35900r
    @NotNull
    /* renamed from: p0 */
    public MemberScope mo476p0(@NotNull AbstractC36448f abstractC36448f) {
        if (abstractC36448f == null) {
            m145685q0(13);
        }
        MemberScope memberScopeMo476p0 = this.f134401b.mo476p0(abstractC36448f);
        if (!this.f134402c.m148707k()) {
            return new SubstitutingScope(memberScopeMo476p0, m145686G0());
        }
        if (memberScopeMo476p0 == null) {
            m145685q0(14);
        }
        return memberScopeMo476p0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: q */
    public InterfaceC36526z0 mo477q() {
        InterfaceC36526z0 interfaceC36526z0Mo477q = this.f134401b.mo477q();
        if (this.f134402c.m148707k()) {
            if (interfaceC36526z0Mo477q == null) {
                m145685q0(0);
            }
            return interfaceC36526z0Mo477q;
        }
        if (this.f134406g == null) {
            TypeSubstitutor typeSubstitutorM145686G0 = m145686G0();
            Collection<AbstractC36466d0> collectionMo145452i = interfaceC36526z0Mo477q.mo145452i();
            ArrayList arrayList = new ArrayList(collectionMo145452i.size());
            Iterator<AbstractC36466d0> it = collectionMo145452i.iterator();
            while (it.hasNext()) {
                arrayList.add(typeSubstitutorM145686G0.m148710p(it.next(), Variance.INVARIANT));
            }
            this.f134406g = new C36483j(this, this.f134404e, arrayList, LockBasedStorageManager.f135951e);
        }
        InterfaceC36526z0 interfaceC36526z0 = this.f134406g;
        if (interfaceC36526z0 == null) {
            m145685q0(1);
        }
        return interfaceC36526z0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: r */
    public Collection<InterfaceC35854d> mo478r() {
        Collection<InterfaceC35854d> collectionMo478r = this.f134401b.mo478r();
        if (collectionMo478r == null) {
            m145685q0(31);
        }
        return collectionMo478r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: r0 */
    public boolean mo479r0() {
        return this.f134401b.mo479r0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: s0 */
    public MemberScope mo480s0() {
        MemberScope memberScopeMo480s0 = this.f134401b.mo480s0();
        if (memberScopeMo480s0 == null) {
            m145685q0(15);
        }
        return memberScopeMo480s0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: t0 */
    public InterfaceC35854d mo481t0() {
        return this.f134401b.mo481t0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: w */
    public boolean mo483w() {
        return this.f134401b.mo483w();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: w0 */
    public MemberScope mo145420w0(@NotNull AbstractC36473f1 abstractC36473f1) {
        if (abstractC36473f1 == null) {
            m145685q0(10);
        }
        MemberScope memberScopeMo145500p = mo145500p(abstractC36473f1, DescriptorUtilsKt.m148122o(C36302d.m148088g(this)));
        if (memberScopeMo145500p == null) {
            m145685q0(11);
        }
        return memberScopeMo145500p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: x */
    public boolean mo484x() {
        return this.f134401b.mo484x();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: y */
    public boolean mo485y() {
        return this.f134401b.mo485y();
    }

    public C35899q(AbstractC35900r abstractC35900r, TypeSubstitutor typeSubstitutor) {
        this.f134401b = abstractC35900r;
        this.f134402c = typeSubstitutor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(InterfaceC35915m<R, D> interfaceC35915m, D d11) {
        return interfaceC35915m.mo145571a(this, d11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35900r, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: a */
    public InterfaceC35854d mo145348a() {
        InterfaceC35854d interfaceC35854dMo145348a = this.f134401b.mo145348a();
        if (interfaceC35854dMo145348a == null) {
            m145685q0(21);
        }
        return interfaceC35854dMo145348a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: u */
    public AbstractC36484j0 mo145407u() {
        AbstractC36484j0 abstractC36484j0M148651m = KotlinTypeFactory.m148651m(C36492m.f136112a.mo148950a(getAnnotations(), null, null), mo477q(), C36482i1.m148922g(mo477q().getParameters()), false, mo145417J());
        if (abstractC36484j0M148651m == null) {
            m145685q0(16);
        }
        return abstractC36484j0M148651m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    @NotNull
    /* renamed from: v */
    public List<InterfaceC35967y0> mo482v() {
        m145686G0();
        List<InterfaceC35967y0> list = this.f134405f;
        if (list == null) {
            m145685q0(30);
        }
        return list;
    }
}
