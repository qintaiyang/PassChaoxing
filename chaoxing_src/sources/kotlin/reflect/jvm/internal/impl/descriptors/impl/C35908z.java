package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35918n0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35922p0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35924q0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35960v;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36410i;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.C36503r;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.C36556f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import r60.C39469c;
import r60.C39470d;
import r60.InterfaceC39472f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35908z extends AbstractC35891i0 implements InterfaceC35920o0 {

    /* renamed from: A */
    public InterfaceC35924q0 f134438A;

    /* renamed from: B */
    public boolean f134439B;

    /* renamed from: C */
    public InterfaceC35960v f134440C;

    /* renamed from: D */
    public InterfaceC35960v f134441D;

    /* renamed from: k */
    public final Modality f134442k;

    /* renamed from: l */
    public AbstractC35954s f134443l;

    /* renamed from: m */
    public Collection<? extends InterfaceC35920o0> f134444m;

    /* renamed from: n */
    public final InterfaceC35920o0 f134445n;

    /* renamed from: o */
    public final CallableMemberDescriptor.Kind f134446o;

    /* renamed from: p */
    public final boolean f134447p;

    /* renamed from: q */
    public final boolean f134448q;

    /* renamed from: r */
    public final boolean f134449r;

    /* renamed from: s */
    public final boolean f134450s;

    /* renamed from: t */
    public final boolean f134451t;

    /* renamed from: u */
    public final boolean f134452u;

    /* renamed from: v */
    public List<InterfaceC35926r0> f134453v;

    /* renamed from: w */
    public InterfaceC35926r0 f134454w;

    /* renamed from: x */
    public InterfaceC35926r0 f134455x;

    /* renamed from: y */
    public List<InterfaceC35967y0> f134456y;

    /* renamed from: z */
    public C35875a0 f134457z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.z$a */
    public class a {

        /* renamed from: a */
        public InterfaceC35911k f134458a;

        /* renamed from: b */
        public Modality f134459b;

        /* renamed from: c */
        public AbstractC35954s f134460c;

        /* renamed from: f */
        public CallableMemberDescriptor.Kind f134463f;

        /* renamed from: i */
        public InterfaceC35926r0 f134466i;

        /* renamed from: k */
        public C36206f f134468k;

        /* renamed from: l */
        public AbstractC36466d0 f134469l;

        /* renamed from: d */
        public InterfaceC35920o0 f134461d = null;

        /* renamed from: e */
        public boolean f134462e = false;

        /* renamed from: g */
        public AbstractC36473f1 f134464g = AbstractC36473f1.f136091b;

        /* renamed from: h */
        public boolean f134465h = true;

        /* renamed from: j */
        public List<InterfaceC35967y0> f134467j = null;

        public a() {
            this.f134458a = C35908z.this.mo468b();
            this.f134459b = C35908z.this.mo472i();
            this.f134460c = C35908z.this.getVisibility();
            this.f134463f = C35908z.this.mo145351h();
            this.f134466i = C35908z.this.f134454w;
            this.f134468k = C35908z.this.getName();
            this.f134469l = C35908z.this.getType();
        }

        /* renamed from: a */
        public static /* synthetic */ void m145737a(int i11) {
            String str = (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 5 || i11 == 7 || i11 == 9 || i11 == 11 || i11 == 19 || i11 == 13 || i11 == 14 || i11 == 16 || i11 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i11 == 1 || i11 == 2 || i11 == 3 || i11 == 5 || i11 == 7 || i11 == 9 || i11 == 11 || i11 == 19 || i11 == 13 || i11 == 14 || i11 == 16 || i11 == 17) ? 2 : 3];
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "type";
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = "name";
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i11 == 1) {
                objArr[1] = "setOwner";
            } else if (i11 == 2) {
                objArr[1] = "setOriginal";
            } else if (i11 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i11 == 5) {
                objArr[1] = "setReturnType";
            } else if (i11 == 7) {
                objArr[1] = "setModality";
            } else if (i11 == 9) {
                objArr[1] = "setVisibility";
            } else if (i11 == 11) {
                objArr[1] = "setKind";
            } else if (i11 == 19) {
                objArr[1] = "setName";
            } else if (i11 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i11 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i11 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i11 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 5 && i11 != 7 && i11 != 9 && i11 != 11 && i11 != 19 && i11 != 13 && i11 != 14 && i11 != 16 && i11 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Nullable
        /* renamed from: n */
        public InterfaceC35920o0 m145750n() {
            return C35908z.this.m145724N0(this);
        }

        /* renamed from: o */
        public InterfaceC35922p0 m145751o() {
            InterfaceC35920o0 interfaceC35920o0 = this.f134461d;
            if (interfaceC35920o0 == null) {
                return null;
            }
            return interfaceC35920o0.getGetter();
        }

        /* renamed from: p */
        public InterfaceC35924q0 m145752p() {
            InterfaceC35920o0 interfaceC35920o0 = this.f134461d;
            if (interfaceC35920o0 == null) {
                return null;
            }
            return interfaceC35920o0.getSetter();
        }

        @NotNull
        /* renamed from: q */
        public a m145753q(boolean z11) {
            this.f134465h = z11;
            return this;
        }

        @NotNull
        /* renamed from: r */
        public a m145754r(@NotNull CallableMemberDescriptor.Kind kind) {
            if (kind == null) {
                m145737a(10);
            }
            this.f134463f = kind;
            return this;
        }

        @NotNull
        /* renamed from: s */
        public a m145755s(@NotNull Modality modality) {
            if (modality == null) {
                m145737a(6);
            }
            this.f134459b = modality;
            return this;
        }

        @NotNull
        /* renamed from: t */
        public a m145756t(@Nullable CallableMemberDescriptor callableMemberDescriptor) {
            this.f134461d = (InterfaceC35920o0) callableMemberDescriptor;
            return this;
        }

        @NotNull
        /* renamed from: u */
        public a m145757u(@NotNull InterfaceC35911k interfaceC35911k) {
            if (interfaceC35911k == null) {
                m145737a(0);
            }
            this.f134458a = interfaceC35911k;
            return this;
        }

        @NotNull
        /* renamed from: v */
        public a m145758v(@NotNull AbstractC36473f1 abstractC36473f1) {
            if (abstractC36473f1 == null) {
                m145737a(15);
            }
            this.f134464g = abstractC36473f1;
            return this;
        }

        @NotNull
        /* renamed from: w */
        public a m145759w(@NotNull AbstractC35954s abstractC35954s) {
            if (abstractC35954s == null) {
                m145737a(8);
            }
            this.f134460c = abstractC35954s;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35908z(@NotNull InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35920o0 interfaceC35920o0, @NotNull InterfaceC35844e interfaceC35844e, @NotNull Modality modality, @NotNull AbstractC35954s abstractC35954s, boolean z11, @NotNull C36206f c36206f, @NotNull CallableMemberDescriptor.Kind kind, @NotNull InterfaceC35957t0 interfaceC35957t0, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        super(interfaceC35911k, interfaceC35844e, c36206f, null, z11, interfaceC35957t0);
        if (interfaceC35911k == null) {
            m145720p(0);
        }
        if (interfaceC35844e == null) {
            m145720p(1);
        }
        if (modality == null) {
            m145720p(2);
        }
        if (abstractC35954s == null) {
            m145720p(3);
        }
        if (c36206f == null) {
            m145720p(4);
        }
        if (kind == null) {
            m145720p(5);
        }
        if (interfaceC35957t0 == null) {
            m145720p(6);
        }
        this.f134444m = null;
        this.f134453v = Collections.EMPTY_LIST;
        this.f134442k = modality;
        this.f134443l = abstractC35954s;
        this.f134445n = interfaceC35920o0 == null ? this : interfaceC35920o0;
        this.f134446o = kind;
        this.f134447p = z12;
        this.f134448q = z13;
        this.f134449r = z14;
        this.f134450s = z15;
        this.f134451t = z16;
        this.f134452u = z17;
    }

    @NotNull
    /* renamed from: L0 */
    public static C35908z m145715L0(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, @NotNull Modality modality, @NotNull AbstractC35954s abstractC35954s, boolean z11, @NotNull C36206f c36206f, @NotNull CallableMemberDescriptor.Kind kind, @NotNull InterfaceC35957t0 interfaceC35957t0, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        if (interfaceC35911k == null) {
            m145720p(7);
        }
        if (interfaceC35844e == null) {
            m145720p(8);
        }
        if (modality == null) {
            m145720p(9);
        }
        if (abstractC35954s == null) {
            m145720p(10);
        }
        if (c36206f == null) {
            m145720p(11);
        }
        if (kind == null) {
            m145720p(12);
        }
        if (interfaceC35957t0 == null) {
            m145720p(13);
        }
        return new C35908z(interfaceC35911k, null, interfaceC35844e, modality, abstractC35954s, z11, c36206f, kind, interfaceC35957t0, z12, z13, z14, z15, z16, z17);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: P */
    public <V> V mo145380P(InterfaceC35834a.a<V> aVar) {
        return null;
    }

    /* renamed from: R0 */
    public void m145728R0(@Nullable C35875a0 c35875a0, @Nullable InterfaceC35924q0 interfaceC35924q0) {
        m145729S0(c35875a0, interfaceC35924q0, null, null);
    }

    /* renamed from: Q0 */
    public static InterfaceC35962w m145716Q0(@NotNull TypeSubstitutor typeSubstitutor, @NotNull InterfaceC35918n0 interfaceC35918n0) {
        if (typeSubstitutor == null) {
            m145720p(30);
        }
        if (interfaceC35918n0 == null) {
            m145720p(31);
        }
        if (interfaceC35918n0.mo145632y0() != null) {
            return interfaceC35918n0.mo145632y0().mo145415c(typeSubstitutor);
        }
        return null;
    }

    /* renamed from: V0 */
    public static AbstractC35954s m145717V0(AbstractC35954s abstractC35954s, CallableMemberDescriptor.Kind kind) {
        return (kind == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && C35925r.m145776g(abstractC35954s.mo145765f())) ? C35925r.f134482h : abstractC35954s;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static /* synthetic */ void m145720p(int i11) {
        String str;
        int i12;
        if (i11 != 28 && i11 != 38 && i11 != 39 && i11 != 41 && i11 != 42) {
            switch (i11) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 28 && i11 != 38 && i11 != 39 && i11 != 41 && i11 != 42) {
            switch (i11) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    i12 = 3;
                    break;
            }
        } else {
            i12 = 2;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i11 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i11 == 38) {
            objArr[1] = "getOriginal";
        } else if (i11 == 39) {
            objArr[1] = "getKind";
        } else if (i11 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i11 != 42) {
            switch (i11) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 28 && i11 != 38 && i11 != 39 && i11 != 41 && i11 != 42) {
            switch (i11) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: B0 */
    public List<InterfaceC35926r0> mo145379B0() {
        List<InterfaceC35926r0> list = this.f134453v;
        if (list == null) {
            m145720p(22);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1
    /* renamed from: C0 */
    public boolean mo145429C0() {
        return this.f134447p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0
    @Nullable
    /* renamed from: F */
    public InterfaceC35960v mo145721F() {
        return this.f134441D;
    }

    @NotNull
    /* renamed from: M0 */
    public C35908z mo145723M0(@NotNull InterfaceC35911k interfaceC35911k, @NotNull Modality modality, @NotNull AbstractC35954s abstractC35954s, @Nullable InterfaceC35920o0 interfaceC35920o0, @NotNull CallableMemberDescriptor.Kind kind, @NotNull C36206f c36206f, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35911k == null) {
            m145720p(32);
        }
        if (modality == null) {
            m145720p(33);
        }
        if (abstractC35954s == null) {
            m145720p(34);
        }
        if (kind == null) {
            m145720p(35);
        }
        if (c36206f == null) {
            m145720p(36);
        }
        if (interfaceC35957t0 == null) {
            m145720p(37);
        }
        return new C35908z(interfaceC35911k, interfaceC35920o0, getAnnotations(), modality, abstractC35954s, mo145430E(), c36206f, kind, interfaceC35957t0, mo145429C0(), isConst(), mo479r0(), mo473j0(), isExternal(), mo145433Y());
    }

    @Nullable
    /* renamed from: N0 */
    public InterfaceC35920o0 m145724N0(@NotNull a aVar) {
        InterfaceC35926r0 interfaceC35926r0;
        InterfaceC39199a<InterfaceC36410i<AbstractC36283g<?>>> interfaceC39199a;
        if (aVar == null) {
            m145720p(29);
        }
        C35908z c35908zMo145723M0 = mo145723M0(aVar.f134458a, aVar.f134459b, aVar.f134460c, aVar.f134461d, aVar.f134463f, aVar.f134468k, m145726P0(aVar.f134462e, aVar.f134461d));
        List<InterfaceC35967y0> typeParameters = aVar.f134467j == null ? getTypeParameters() : aVar.f134467j;
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorM148974b = C36503r.m148974b(typeParameters, aVar.f134464g, c35908zMo145723M0, arrayList);
        AbstractC36466d0 abstractC36466d0 = aVar.f134469l;
        AbstractC36466d0 abstractC36466d0M148710p = typeSubstitutorM148974b.m148710p(abstractC36466d0, Variance.OUT_VARIANCE);
        if (abstractC36466d0M148710p == null) {
            return null;
        }
        AbstractC36466d0 abstractC36466d0M148710p2 = typeSubstitutorM148974b.m148710p(abstractC36466d0, Variance.IN_VARIANCE);
        if (abstractC36466d0M148710p2 != null) {
            c35908zMo145723M0.mo145732W0(abstractC36466d0M148710p2);
        }
        InterfaceC35926r0 interfaceC35926r02 = aVar.f134466i;
        if (interfaceC35926r02 != null) {
            InterfaceC35926r0 interfaceC35926r0Mo145415c = interfaceC35926r02.mo145415c(typeSubstitutorM148974b);
            if (interfaceC35926r0Mo145415c == null) {
                return null;
            }
            interfaceC35926r0 = interfaceC35926r0Mo145415c;
        } else {
            interfaceC35926r0 = null;
        }
        InterfaceC35926r0 interfaceC35926r03 = this.f134455x;
        InterfaceC35926r0 interfaceC35926r0M145719b1 = interfaceC35926r03 != null ? m145719b1(typeSubstitutorM148974b, c35908zMo145723M0, interfaceC35926r03) : null;
        ArrayList arrayList2 = new ArrayList();
        Iterator<InterfaceC35926r0> it = this.f134453v.iterator();
        while (it.hasNext()) {
            InterfaceC35926r0 interfaceC35926r0M145718a1 = m145718a1(typeSubstitutorM148974b, c35908zMo145723M0, it.next());
            if (interfaceC35926r0M145718a1 != null) {
                arrayList2.add(interfaceC35926r0M145718a1);
            }
        }
        c35908zMo145723M0.m145734Y0(abstractC36466d0M148710p, arrayList, interfaceC35926r0, interfaceC35926r0M145719b1, arrayList2);
        C35875a0 c35875a0 = this.f134457z == null ? null : new C35875a0(c35908zMo145723M0, this.f134457z.getAnnotations(), aVar.f134459b, m145717V0(this.f134457z.getVisibility(), aVar.f134463f), this.f134457z.mo145712Z(), this.f134457z.isExternal(), this.f134457z.isInline(), aVar.f134463f, aVar.m145751o(), InterfaceC35957t0.f134543a);
        if (c35875a0 != null) {
            AbstractC36466d0 returnType = this.f134457z.getReturnType();
            c35875a0.m145710J0(m145716Q0(typeSubstitutorM148974b, this.f134457z));
            c35875a0.m145508M0(returnType != null ? typeSubstitutorM148974b.m148710p(returnType, Variance.OUT_VARIANCE) : null);
        }
        C35877b0 c35877b0 = this.f134438A == null ? null : new C35877b0(c35908zMo145723M0, this.f134438A.getAnnotations(), aVar.f134459b, m145717V0(this.f134438A.getVisibility(), aVar.f134463f), this.f134438A.mo145712Z(), this.f134438A.isExternal(), this.f134438A.isInline(), aVar.f134463f, aVar.m145752p(), InterfaceC35957t0.f134543a);
        if (c35877b0 != null) {
            List<InterfaceC35850b1> listM145608L0 = AbstractC35897o.m145608L0(c35877b0, this.f134438A.mo145382g(), typeSubstitutorM148974b, false, false, null);
            if (listM145608L0 == null) {
                c35908zMo145723M0.m145733X0(true);
                listM145608L0 = Collections.singletonList(C35877b0.m145510L0(c35877b0, DescriptorUtilsKt.m148117j(aVar.f134458a).m145205H(), this.f134438A.mo145382g().get(0).getAnnotations()));
            }
            if (listM145608L0.size() != 1) {
                throw new IllegalStateException();
            }
            c35877b0.m145710J0(m145716Q0(typeSubstitutorM148974b, this.f134438A));
            c35877b0.m145513N0(listM145608L0.get(0));
        }
        InterfaceC35960v interfaceC35960v = this.f134440C;
        C35896n c35896n = interfaceC35960v == null ? null : new C35896n(interfaceC35960v.getAnnotations(), c35908zMo145723M0);
        InterfaceC35960v interfaceC35960v2 = this.f134441D;
        c35908zMo145723M0.m145729S0(c35875a0, c35877b0, c35896n, interfaceC35960v2 == null ? null : new C35896n(interfaceC35960v2.getAnnotations(), c35908zMo145723M0));
        if (aVar.f134465h) {
            C36556f c36556fM149140a = C36556f.m149140a();
            Iterator<? extends InterfaceC35920o0> it2 = mo145349e().iterator();
            while (it2.hasNext()) {
                c36556fM149140a.add(it2.next().mo145415c(typeSubstitutorM148974b));
            }
            c35908zMo145723M0.mo145347T(c36556fM149140a);
        }
        if (isConst() && (interfaceC39199a = this.f134323i) != null) {
            c35908zMo145723M0.m145568H0(this.f134322h, interfaceC39199a);
        }
        return c35908zMo145723M0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0
    @Nullable
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public C35875a0 getGetter() {
        return this.f134457z;
    }

    @NotNull
    /* renamed from: P0 */
    public final InterfaceC35957t0 m145726P0(boolean z11, @Nullable InterfaceC35920o0 interfaceC35920o0) {
        InterfaceC35957t0 source;
        if (z11) {
            if (interfaceC35920o0 == null) {
                interfaceC35920o0 = mo145348a();
            }
            source = interfaceC35920o0.getSource();
        } else {
            source = InterfaceC35957t0.f134543a;
        }
        if (source == null) {
            m145720p(28);
        }
        return source;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0
    @Nullable
    /* renamed from: Q */
    public InterfaceC35960v mo145727Q() {
        return this.f134440C;
    }

    /* renamed from: S0 */
    public void m145729S0(@Nullable C35875a0 c35875a0, @Nullable InterfaceC35924q0 interfaceC35924q0, @Nullable InterfaceC35960v interfaceC35960v, @Nullable InterfaceC35960v interfaceC35960v2) {
        this.f134457z = c35875a0;
        this.f134438A = interfaceC35924q0;
        this.f134440C = interfaceC35960v;
        this.f134441D = interfaceC35960v2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* renamed from: T */
    public void mo145347T(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == 0) {
            m145720p(40);
        }
        this.f134444m = collection;
    }

    /* renamed from: T0 */
    public boolean m145730T0() {
        return this.f134439B;
    }

    @NotNull
    /* renamed from: U0 */
    public a m145731U0() {
        return new a();
    }

    /* renamed from: W0 */
    public void mo145732W0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145720p(14);
        }
    }

    /* renamed from: X0 */
    public void m145733X0(boolean z11) {
        this.f134439B = z11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35859e1
    /* renamed from: Y */
    public boolean mo145433Y() {
        return this.f134452u;
    }

    /* renamed from: Y0 */
    public void m145734Y0(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull List<? extends InterfaceC35967y0> list, @Nullable InterfaceC35926r0 interfaceC35926r0, @Nullable InterfaceC35926r0 interfaceC35926r02, @NotNull List<InterfaceC35926r0> list2) {
        if (abstractC36466d0 == null) {
            m145720p(17);
        }
        if (list == null) {
            m145720p(18);
        }
        if (list2 == null) {
            m145720p(19);
        }
        m145564G0(abstractC36466d0);
        this.f134456y = new ArrayList(list);
        this.f134455x = interfaceC35926r02;
        this.f134454w = interfaceC35926r0;
        this.f134453v = list2;
    }

    /* renamed from: Z0 */
    public void m145735Z0(@NotNull AbstractC35954s abstractC35954s) {
        if (abstractC35954s == null) {
            m145720p(20);
        }
        this.f134443l = abstractC35954s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: d0 */
    public InterfaceC35926r0 mo145381d0() {
        return this.f134454w;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: e */
    public Collection<? extends InterfaceC35920o0> mo145349e() {
        Collection<? extends InterfaceC35920o0> collection = this.f134444m;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection == null) {
            m145720p(41);
        }
        return collection;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: g0 */
    public InterfaceC35926r0 mo145383g0() {
        return this.f134455x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0
    @Nullable
    public InterfaceC35924q0 getSetter() {
        return this.f134438A;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    public List<InterfaceC35967y0> getTypeParameters() {
        List<InterfaceC35967y0> list = this.f134456y;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    public AbstractC35954s getVisibility() {
        AbstractC35954s abstractC35954s = this.f134443l;
        if (abstractC35954s == null) {
            m145720p(25);
        }
        return abstractC35954s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: h */
    public CallableMemberDescriptor.Kind mo145351h() {
        CallableMemberDescriptor.Kind kind = this.f134446o;
        if (kind == null) {
            m145720p(39);
        }
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    /* renamed from: i */
    public Modality mo472i() {
        Modality modality = this.f134442k;
        if (modality == null) {
            m145720p(24);
        }
        return modality;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1
    public boolean isConst() {
        return this.f134448q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    public boolean isExternal() {
        return this.f134451t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: j0 */
    public boolean mo473j0() {
        return this.f134450s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: r0 */
    public boolean mo479r0() {
        return this.f134449r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0
    @NotNull
    /* renamed from: z */
    public List<InterfaceC35918n0> mo145736z() {
        ArrayList arrayList = new ArrayList(2);
        C35875a0 c35875a0 = this.f134457z;
        if (c35875a0 != null) {
            arrayList.add(c35875a0);
        }
        InterfaceC35924q0 interfaceC35924q0 = this.f134438A;
        if (interfaceC35924q0 != null) {
            arrayList.add(interfaceC35924q0);
        }
        return arrayList;
    }

    /* renamed from: a1 */
    public static InterfaceC35926r0 m145718a1(TypeSubstitutor typeSubstitutor, InterfaceC35920o0 interfaceC35920o0, InterfaceC35926r0 interfaceC35926r0) {
        AbstractC36466d0 abstractC36466d0M148710p = typeSubstitutor.m148710p(interfaceC35926r0.getType(), Variance.IN_VARIANCE);
        if (abstractC36466d0M148710p == null) {
            return null;
        }
        return new C35879c0(interfaceC35920o0, new C39469c(interfaceC35920o0, abstractC36466d0M148710p, ((InterfaceC39472f) interfaceC35926r0.getValue()).mo160260a(), interfaceC35926r0.getValue()), interfaceC35926r0.getAnnotations());
    }

    /* renamed from: b1 */
    public static InterfaceC35926r0 m145719b1(TypeSubstitutor typeSubstitutor, InterfaceC35920o0 interfaceC35920o0, InterfaceC35926r0 interfaceC35926r0) {
        AbstractC36466d0 abstractC36466d0M148710p = typeSubstitutor.m148710p(interfaceC35926r0.getType(), Variance.IN_VARIANCE);
        if (abstractC36466d0M148710p == null) {
            return null;
        }
        return new C35879c0(interfaceC35920o0, new C39470d(interfaceC35920o0, abstractC36466d0M148710p, interfaceC35926r0.getValue()), interfaceC35926r0.getAnnotations());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35920o0 mo145350f0(InterfaceC35911k interfaceC35911k, Modality modality, AbstractC35954s abstractC35954s, CallableMemberDescriptor.Kind kind, boolean z11) {
        InterfaceC35920o0 interfaceC35920o0M145750n = m145731U0().m145757u(interfaceC35911k).m145756t(null).m145755s(modality).m145759w(abstractC35954s).m145754r(kind).m145753q(z11).m145750n();
        if (interfaceC35920o0M145750n == null) {
            m145720p(42);
        }
        return interfaceC35920o0M145750n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(InterfaceC35915m<R, D> interfaceC35915m, D d11) {
        return interfaceC35915m.mo145114c(this, d11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    /* renamed from: c */
    public InterfaceC35920o0 mo145415c(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m145720p(27);
        }
        return typeSubstitutor.m148707k() ? this : m145731U0().m145758v(typeSubstitutor.m148706j()).m145756t(mo145348a()).m145750n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j
    @NotNull
    public AbstractC36466d0 getReturnType() {
        AbstractC36466d0 type = getType();
        if (type == null) {
            m145720p(23);
        }
        return type;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35889h0, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j
    @NotNull
    /* renamed from: a */
    public InterfaceC35920o0 mo145348a() {
        InterfaceC35920o0 interfaceC35920o0 = this.f134445n;
        InterfaceC35920o0 interfaceC35920o0Mo145348a = interfaceC35920o0 == this ? this : interfaceC35920o0.mo145348a();
        if (interfaceC35920o0Mo145348a == null) {
            m145720p(38);
        }
        return interfaceC35920o0Mo145348a;
    }
}
