package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import f60.InterfaceC32981b;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35969z0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.AbstractC36308g;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36407f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36483j;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35895m extends AbstractC35884f {

    /* renamed from: n */
    public static final /* synthetic */ boolean f134326n = false;

    /* renamed from: j */
    public final InterfaceC36526z0 f134327j;

    /* renamed from: k */
    public final MemberScope f134328k;

    /* renamed from: l */
    public final InterfaceC36409h<Set<C36206f>> f134329l;

    /* renamed from: m */
    public final InterfaceC35844e f134330m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.m$a */
    public class a extends AbstractC36324f {

        /* renamed from: f */
        public static final /* synthetic */ boolean f134331f = false;

        /* renamed from: b */
        public final InterfaceC36407f<C36206f, Collection<? extends InterfaceC35955s0>> f134332b;

        /* renamed from: c */
        public final InterfaceC36407f<C36206f, Collection<? extends InterfaceC35920o0>> f134333c;

        /* renamed from: d */
        public final InterfaceC36409h<Collection<InterfaceC35911k>> f134334d;

        /* renamed from: e */
        public final /* synthetic */ C35895m f134335e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.m$a$a, reason: collision with other inner class name */
        public class C42255a implements InterfaceC39210l<C36206f, Collection<? extends InterfaceC35955s0>> {

            /* renamed from: a */
            public final /* synthetic */ C35895m f134336a;

            public C42255a(C35895m c35895m) {
                this.f134336a = c35895m;
            }

            @Override // q50.InterfaceC39210l
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<? extends InterfaceC35955s0> invoke(C36206f c36206f) {
                return a.this.m145596n(c36206f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.m$a$b */
        public class b implements InterfaceC39210l<C36206f, Collection<? extends InterfaceC35920o0>> {

            /* renamed from: a */
            public final /* synthetic */ C35895m f134338a;

            public b(C35895m c35895m) {
                this.f134338a = c35895m;
            }

            @Override // q50.InterfaceC39210l
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<? extends InterfaceC35920o0> invoke(C36206f c36206f) {
                return a.this.m145597o(c36206f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.m$a$c */
        public class c implements InterfaceC39199a<Collection<InterfaceC35911k>> {

            /* renamed from: a */
            public final /* synthetic */ C35895m f134340a;

            public c(C35895m c35895m) {
                this.f134340a = c35895m;
            }

            @Override // q50.InterfaceC39199a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<InterfaceC35911k> invoke() {
                return a.this.m145595m();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.m$a$d */
        public class d extends AbstractC36308g {

            /* renamed from: a */
            public final /* synthetic */ Set f134342a;

            /* renamed from: f */
            public static /* synthetic */ void m145603f(int i11) {
                Object[] objArr = new Object[3];
                if (i11 == 1) {
                    objArr[0] = "fromSuper";
                } else if (i11 != 2) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "fromCurrent";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                if (i11 == 1 || i11 == 2) {
                    objArr[2] = "conflict";
                } else {
                    objArr[2] = "addFakeOverride";
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            public d(Set set) {
                this.f134342a = set;
            }

            @Override // kotlin.reflect.jvm.internal.impl.resolve.AbstractC36309h
            /* renamed from: a */
            public void mo145604a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
                if (callableMemberDescriptor == null) {
                    m145603f(0);
                }
                OverridingUtil.m147939K(callableMemberDescriptor, null);
                this.f134342a.add(callableMemberDescriptor);
            }

            @Override // kotlin.reflect.jvm.internal.impl.resolve.AbstractC36308g
            /* renamed from: e */
            public void mo145605e(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull CallableMemberDescriptor callableMemberDescriptor2) {
                if (callableMemberDescriptor == null) {
                    m145603f(1);
                }
                if (callableMemberDescriptor2 == null) {
                    m145603f(2);
                }
            }
        }

        public a(@NotNull C35895m c35895m, InterfaceC36414m interfaceC36414m) {
            if (interfaceC36414m == null) {
                m145587i(0);
            }
            this.f134335e = c35895m;
            this.f134332b = interfaceC36414m.mo148552a(new C42255a(c35895m));
            this.f134333c = interfaceC36414m.mo148552a(new b(c35895m));
            this.f134334d = interfaceC36414m.mo148555d(new c(c35895m));
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static /* synthetic */ void m145587i(int i11) {
            String str;
            int i12;
            if (i11 != 3 && i11 != 7 && i11 != 9 && i11 != 12) {
                switch (i11) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                        break;
                }
            } else {
                str = "@NotNull method %s.%s must not return null";
            }
            if (i11 != 3 && i11 != 7 && i11 != 9 && i11 != 12) {
                switch (i11) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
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
                case 4:
                case 5:
                case 8:
                case 10:
                    objArr[0] = "name";
                    break;
                case 2:
                case 6:
                    objArr[0] = "location";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
                case 11:
                    objArr[0] = "fromSupertypes";
                    break;
                case 13:
                    objArr[0] = "kindFilter";
                    break;
                case 14:
                    objArr[0] = "nameFilter";
                    break;
                case 20:
                    objArr[0] = "p";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i11 == 3) {
                objArr[1] = "getContributedVariables";
            } else if (i11 == 7) {
                objArr[1] = "getContributedFunctions";
            } else if (i11 == 9) {
                objArr[1] = "getSupertypeScope";
            } else if (i11 != 12) {
                switch (i11) {
                    case 15:
                        objArr[1] = "getContributedDescriptors";
                        break;
                    case 16:
                        objArr[1] = "computeAllDeclarations";
                        break;
                    case 17:
                        objArr[1] = "getFunctionNames";
                        break;
                    case 18:
                        objArr[1] = "getClassifierNames";
                        break;
                    case 19:
                        objArr[1] = "getVariableNames";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                        break;
                }
            } else {
                objArr[1] = "resolveFakeOverrides";
            }
            switch (i11) {
                case 1:
                case 2:
                    objArr[2] = "getContributedVariables";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                case 4:
                    objArr[2] = "computeProperties";
                    break;
                case 5:
                case 6:
                    objArr[2] = "getContributedFunctions";
                    break;
                case 8:
                    objArr[2] = "computeFunctions";
                    break;
                case 10:
                case 11:
                    objArr[2] = "resolveFakeOverrides";
                    break;
                case 13:
                case 14:
                    objArr[2] = "getContributedDescriptors";
                    break;
                case 20:
                    objArr[2] = "printScopeStructure";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i11 != 3 && i11 != 7 && i11 != 9 && i11 != 12) {
                switch (i11) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        throw new IllegalArgumentException(str2);
                }
            }
            throw new IllegalStateException(str2);
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
        @NotNull
        /* renamed from: a */
        public Collection<? extends InterfaceC35955s0> mo145591a(@NotNull C36206f c36206f, @NotNull InterfaceC32981b interfaceC32981b) {
            if (c36206f == null) {
                m145587i(5);
            }
            if (interfaceC32981b == null) {
                m145587i(6);
            }
            Collection<? extends InterfaceC35955s0> collectionInvoke = this.f134332b.invoke(c36206f);
            if (collectionInvoke == null) {
                m145587i(7);
            }
            return collectionInvoke;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: b */
        public Set<C36206f> mo145592b() {
            Set<C36206f> set = (Set) this.f134335e.f134329l.invoke();
            if (set == null) {
                m145587i(17);
            }
            return set;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: c */
        public Collection<? extends InterfaceC35920o0> mo145593c(@NotNull C36206f c36206f, @NotNull InterfaceC32981b interfaceC32981b) {
            if (c36206f == null) {
                m145587i(1);
            }
            if (interfaceC32981b == null) {
                m145587i(2);
            }
            Collection<? extends InterfaceC35920o0> collectionInvoke = this.f134333c.invoke(c36206f);
            if (collectionInvoke == null) {
                m145587i(3);
            }
            return collectionInvoke;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: d */
        public Set<C36206f> mo145594d() {
            Set<C36206f> set = (Set) this.f134335e.f134329l.invoke();
            if (set == null) {
                m145587i(19);
            }
            return set;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: f */
        public Set<C36206f> mo145546f() {
            Set<C36206f> set = Collections.EMPTY_SET;
            if (set == null) {
                m145587i(18);
            }
            return set;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
        @NotNull
        /* renamed from: g */
        public Collection<InterfaceC35911k> mo145547g(@NotNull C36322d c36322d, @NotNull InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l) {
            if (c36322d == null) {
                m145587i(13);
            }
            if (interfaceC39210l == null) {
                m145587i(14);
            }
            Collection<InterfaceC35911k> collectionInvoke = this.f134334d.invoke();
            if (collectionInvoke == null) {
                m145587i(15);
            }
            return collectionInvoke;
        }

        @NotNull
        /* renamed from: m */
        public final Collection<InterfaceC35911k> m145595m() {
            HashSet hashSet = new HashSet();
            for (C36206f c36206f : (Set) this.f134335e.f134329l.invoke()) {
                NoLookupLocation noLookupLocation = NoLookupLocation.FOR_NON_TRACKED_SCOPE;
                hashSet.addAll(mo145591a(c36206f, noLookupLocation));
                hashSet.addAll(mo145593c(c36206f, noLookupLocation));
            }
            return hashSet;
        }

        @NotNull
        /* renamed from: n */
        public final Collection<? extends InterfaceC35955s0> m145596n(@NotNull C36206f c36206f) {
            if (c36206f == null) {
                m145587i(8);
            }
            return m145599q(c36206f, m145598p().mo145591a(c36206f, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
        }

        @NotNull
        /* renamed from: o */
        public final Collection<? extends InterfaceC35920o0> m145597o(@NotNull C36206f c36206f) {
            if (c36206f == null) {
                m145587i(4);
            }
            return m145599q(c36206f, m145598p().mo145593c(c36206f, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
        }

        @NotNull
        /* renamed from: p */
        public final MemberScope m145598p() {
            MemberScope memberScopeMo146279t = this.f134335e.mo477q().mo145452i().iterator().next().mo146279t();
            if (memberScopeMo146279t == null) {
                m145587i(9);
            }
            return memberScopeMo146279t;
        }

        @NotNull
        /* renamed from: q */
        public final <D extends CallableMemberDescriptor> Collection<? extends D> m145599q(@NotNull C36206f c36206f, @NotNull Collection<? extends D> collection) {
            if (c36206f == null) {
                m145587i(10);
            }
            if (collection == null) {
                m145587i(11);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            OverridingUtil.f135613f.m147969v(c36206f, collection, Collections.EMPTY_SET, this.f134335e, new d(linkedHashSet));
            return linkedHashSet;
        }
    }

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

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    /* renamed from: k */
    public boolean mo474k() {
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
    public C35895m(@NotNull InterfaceC36414m interfaceC36414m, @NotNull InterfaceC35854d interfaceC35854d, @NotNull AbstractC36466d0 abstractC36466d0, @NotNull C36206f c36206f, @NotNull InterfaceC36409h<Set<C36206f>> interfaceC36409h, @NotNull InterfaceC35844e interfaceC35844e, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        super(interfaceC36414m, interfaceC35854d, c36206f, interfaceC35957t0, false);
        if (interfaceC36414m == null) {
            m145586q0(6);
        }
        if (interfaceC35854d == null) {
            m145586q0(7);
        }
        if (abstractC36466d0 == null) {
            m145586q0(8);
        }
        if (c36206f == null) {
            m145586q0(9);
        }
        if (interfaceC36409h == null) {
            m145586q0(10);
        }
        if (interfaceC35844e == null) {
            m145586q0(11);
        }
        if (interfaceC35957t0 == null) {
            m145586q0(12);
        }
        this.f134330m = interfaceC35844e;
        this.f134327j = new C36483j(this, Collections.EMPTY_LIST, Collections.singleton(abstractC36466d0), interfaceC36414m);
        this.f134328k = new a(this, interfaceC36414m);
        this.f134329l = interfaceC36409h;
    }

    @NotNull
    /* renamed from: H0 */
    public static C35895m m145585H0(@NotNull InterfaceC36414m interfaceC36414m, @NotNull InterfaceC35854d interfaceC35854d, @NotNull C36206f c36206f, @NotNull InterfaceC36409h<Set<C36206f>> interfaceC36409h, @NotNull InterfaceC35844e interfaceC35844e, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC36414m == null) {
            m145586q0(0);
        }
        if (interfaceC35854d == null) {
            m145586q0(1);
        }
        if (c36206f == null) {
            m145586q0(2);
        }
        if (interfaceC36409h == null) {
            m145586q0(3);
        }
        if (interfaceC35844e == null) {
            m145586q0(4);
        }
        if (interfaceC35957t0 == null) {
            m145586q0(5);
        }
        return new C35895m(interfaceC36414m, interfaceC35854d, interfaceC35854d.mo145407u(), c36206f, interfaceC36409h, interfaceC35844e, interfaceC35957t0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: f */
    public Collection<InterfaceC35851c> mo469f() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m145586q0(16);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
    @NotNull
    public InterfaceC35844e getAnnotations() {
        InterfaceC35844e interfaceC35844e = this.f134330m;
        if (interfaceC35844e == null) {
            m145586q0(21);
        }
        return interfaceC35844e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    public AbstractC35954s getVisibility() {
        AbstractC35954s abstractC35954s = C35925r.f134479e;
        if (abstractC35954s == null) {
            m145586q0(20);
        }
        return abstractC35954s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: h */
    public ClassKind mo470h() {
        ClassKind classKind = ClassKind.ENUM_ENTRY;
        if (classKind == null) {
            m145586q0(18);
        }
        return classKind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    /* renamed from: i */
    public Modality mo472i() {
        Modality modality = Modality.FINAL;
        if (modality == null) {
            m145586q0(19);
        }
        return modality;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35900r
    @NotNull
    /* renamed from: p0 */
    public MemberScope mo476p0(@NotNull AbstractC36448f abstractC36448f) {
        if (abstractC36448f == null) {
            m145586q0(13);
        }
        MemberScope memberScope = this.f134328k;
        if (memberScope == null) {
            m145586q0(14);
        }
        return memberScope;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: q */
    public InterfaceC36526z0 mo477q() {
        InterfaceC36526z0 interfaceC36526z0 = this.f134327j;
        if (interfaceC36526z0 == null) {
            m145586q0(17);
        }
        return interfaceC36526z0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: r */
    public Collection<InterfaceC35854d> mo478r() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m145586q0(23);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: s0 */
    public MemberScope mo480s0() {
        MemberScope.C36317b c36317b = MemberScope.C36317b.f135693b;
        if (c36317b == null) {
            m145586q0(15);
        }
        return c36317b;
    }

    public String toString() {
        return "enum entry " + getName();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    @NotNull
    /* renamed from: v */
    public List<InterfaceC35967y0> mo482v() {
        List<InterfaceC35967y0> list = Collections.EMPTY_LIST;
        if (list == null) {
            m145586q0(22);
        }
        return list;
    }

    /* renamed from: q0 */
    private static /* synthetic */ void m145586q0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i11) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i11) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }
}
