package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36323e;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC35874a extends AbstractC35900r {

    /* renamed from: f */
    public static final /* synthetic */ boolean f134267f = false;

    /* renamed from: b */
    public final C36206f f134268b;

    /* renamed from: c */
    public final InterfaceC36409h<AbstractC36484j0> f134269c;

    /* renamed from: d */
    public final InterfaceC36409h<MemberScope> f134270d;

    /* renamed from: e */
    public final InterfaceC36409h<InterfaceC35926r0> f134271e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.a$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public class a implements InterfaceC39199a<AbstractC36484j0> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.a$a$a, reason: collision with other inner class name */
        public class C42254a implements InterfaceC39210l<AbstractC36448f, AbstractC36484j0> {
            public C42254a() {
            }

            @Override // q50.InterfaceC39210l
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AbstractC36484j0 invoke(AbstractC36448f abstractC36448f) {
                InterfaceC35860f interfaceC35860fMo148844f = abstractC36448f.mo148844f(AbstractC35874a.this);
                return interfaceC35860fMo148844f == null ? AbstractC35874a.this.f134269c.invoke() : interfaceC35860fMo148844f instanceof InterfaceC35965x0 ? KotlinTypeFactory.m148642b((InterfaceC35965x0) interfaceC35860fMo148844f, C36482i1.m148922g(interfaceC35860fMo148844f.mo477q().getParameters())) : interfaceC35860fMo148844f instanceof AbstractC35900r ? C36482i1.m148937v(interfaceC35860fMo148844f.mo477q().mo145450a(abstractC36448f), ((AbstractC35900r) interfaceC35860fMo148844f).mo476p0(abstractC36448f), this) : interfaceC35860fMo148844f.mo145407u();
            }
        }

        public a() {
        }

        @Override // q50.InterfaceC39199a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC36484j0 invoke() {
            AbstractC35874a abstractC35874a = AbstractC35874a.this;
            return C36482i1.m148936u(abstractC35874a, abstractC35874a.mo145417J(), new C42254a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.a$b */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public class b implements InterfaceC39199a<MemberScope> {
        public b() {
        }

        @Override // q50.InterfaceC39199a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MemberScope invoke() {
            return new C36323e(AbstractC35874a.this.mo145417J());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.a$c */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public class c implements InterfaceC39199a<InterfaceC35926r0> {
        public c() {
        }

        @Override // q50.InterfaceC39199a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC35926r0 invoke() {
            return new C35898p(AbstractC35874a.this);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35900r, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: a */
    public InterfaceC35854d mo145348a() {
        return this;
    }

    public AbstractC35874a(@NotNull InterfaceC36414m interfaceC36414m, @NotNull C36206f c36206f) {
        if (interfaceC36414m == null) {
            m145498q0(0);
        }
        if (c36206f == null) {
            m145498q0(1);
        }
        this.f134268b = c36206f;
        this.f134269c = interfaceC36414m.mo148555d(new a());
        this.f134270d = interfaceC36414m.mo148555d(new b());
        this.f134271e = interfaceC36414m.mo148555d(new c());
    }

    /* renamed from: q0 */
    private static /* synthetic */ void m145498q0(int i11) {
        String str = (i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16 || i11 == 17 || i11 == 19 || i11 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16 || i11 == 17 || i11 == 19 || i11 == 20) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i11 == 2) {
            objArr[1] = "getName";
        } else if (i11 == 3) {
            objArr[1] = "getOriginal";
        } else if (i11 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i11 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i11 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i11 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i11 == 19) {
            objArr[1] = "substitute";
        } else if (i11 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i11) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 2 && i11 != 3 && i11 != 4 && i11 != 5 && i11 != 6 && i11 != 9 && i11 != 12 && i11 != 14 && i11 != 16 && i11 != 17 && i11 != 19 && i11 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    @NotNull
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35854d mo145415c(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m145498q0(18);
        }
        return typeSubstitutor.m148707k() ? this : new C35899q(this, typeSubstitutor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: I */
    public MemberScope mo145416I() {
        MemberScope memberScopeInvoke = this.f134270d.invoke();
        if (memberScopeInvoke == null) {
            m145498q0(4);
        }
        return memberScopeInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: W */
    public InterfaceC35926r0 mo145418W() {
        InterfaceC35926r0 interfaceC35926r0Invoke = this.f134271e.invoke();
        if (interfaceC35926r0Invoke == null) {
            m145498q0(5);
        }
        return interfaceC35926r0Invoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35861f0
    @NotNull
    public C36206f getName() {
        C36206f c36206f = this.f134268b;
        if (c36206f == null) {
            m145498q0(2);
        }
        return c36206f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: k0 */
    public List<InterfaceC35926r0> mo145419k0() {
        List<InterfaceC35926r0> list = Collections.EMPTY_LIST;
        if (list == null) {
            m145498q0(6);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35900r
    @NotNull
    /* renamed from: p */
    public MemberScope mo145500p(@NotNull AbstractC36473f1 abstractC36473f1, @NotNull AbstractC36448f abstractC36448f) {
        if (abstractC36473f1 == null) {
            m145498q0(10);
        }
        if (abstractC36448f == null) {
            m145498q0(11);
        }
        if (!abstractC36473f1.mo146263f()) {
            return new SubstitutingScope(mo476p0(abstractC36448f), TypeSubstitutor.m148701g(abstractC36473f1));
        }
        MemberScope memberScopeMo476p0 = mo476p0(abstractC36448f);
        if (memberScopeMo476p0 == null) {
            m145498q0(12);
        }
        return memberScopeMo476p0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: u */
    public AbstractC36484j0 mo145407u() {
        AbstractC36484j0 abstractC36484j0Invoke = this.f134269c.invoke();
        if (abstractC36484j0Invoke == null) {
            m145498q0(20);
        }
        return abstractC36484j0Invoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: w0 */
    public MemberScope mo145420w0(@NotNull AbstractC36473f1 abstractC36473f1) {
        if (abstractC36473f1 == null) {
            m145498q0(15);
        }
        MemberScope memberScopeMo145500p = mo145500p(abstractC36473f1, DescriptorUtilsKt.m148122o(C36302d.m148088g(this)));
        if (memberScopeMo145500p == null) {
            m145498q0(16);
        }
        return memberScopeMo145500p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: J */
    public MemberScope mo145417J() {
        MemberScope memberScopeMo476p0 = mo476p0(DescriptorUtilsKt.m148122o(C36302d.m148088g(this)));
        if (memberScopeMo476p0 == null) {
            m145498q0(17);
        }
        return memberScopeMo476p0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(InterfaceC35915m<R, D> interfaceC35915m, D d11) {
        return interfaceC35915m.mo145571a(this, d11);
    }
}
