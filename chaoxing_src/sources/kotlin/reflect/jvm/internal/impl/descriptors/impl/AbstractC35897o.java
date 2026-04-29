package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.C35411r0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.C35846g;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.C36503r;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.C36555e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import r60.C39470d;
import r60.InterfaceC39472f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC35897o extends AbstractC35892j implements InterfaceC35962w {

    /* renamed from: A */
    public final InterfaceC35962w f134345A;

    /* renamed from: B */
    public final CallableMemberDescriptor.Kind f134346B;

    /* renamed from: C */
    @Nullable
    public InterfaceC35962w f134347C;

    /* renamed from: D */
    public Map<InterfaceC35834a.a<?>, Object> f134348D;

    /* renamed from: e */
    public List<InterfaceC35967y0> f134349e;

    /* renamed from: f */
    public List<InterfaceC35850b1> f134350f;

    /* renamed from: g */
    public AbstractC36466d0 f134351g;

    /* renamed from: h */
    public List<InterfaceC35926r0> f134352h;

    /* renamed from: i */
    public InterfaceC35926r0 f134353i;

    /* renamed from: j */
    public InterfaceC35926r0 f134354j;

    /* renamed from: k */
    public Modality f134355k;

    /* renamed from: l */
    public AbstractC35954s f134356l;

    /* renamed from: m */
    public boolean f134357m;

    /* renamed from: n */
    public boolean f134358n;

    /* renamed from: o */
    public boolean f134359o;

    /* renamed from: p */
    public boolean f134360p;

    /* renamed from: q */
    public boolean f134361q;

    /* renamed from: r */
    public boolean f134362r;

    /* renamed from: s */
    public boolean f134363s;

    /* renamed from: t */
    public boolean f134364t;

    /* renamed from: u */
    public boolean f134365u;

    /* renamed from: v */
    public boolean f134366v;

    /* renamed from: w */
    public boolean f134367w;

    /* renamed from: x */
    public boolean f134368x;

    /* renamed from: y */
    public Collection<? extends InterfaceC35962w> f134369y;

    /* renamed from: z */
    public volatile InterfaceC39199a<Collection<InterfaceC35962w>> f134370z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.o$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public class a implements InterfaceC39199a<Collection<InterfaceC35962w>> {

        /* renamed from: a */
        public final /* synthetic */ TypeSubstitutor f134371a;

        public a(TypeSubstitutor typeSubstitutor) {
            this.f134371a = typeSubstitutor;
        }

        @Override // q50.InterfaceC39199a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<InterfaceC35962w> invoke() {
            C36555e c36555e = new C36555e();
            Iterator<? extends InterfaceC35962w> it = AbstractC35897o.this.mo145349e().iterator();
            while (it.hasNext()) {
                c36555e.add(it.next().mo145415c(this.f134371a));
            }
            return c36555e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.o$b */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public static class b implements InterfaceC39199a<List<InterfaceC35856d1>> {

        /* renamed from: a */
        public final /* synthetic */ List f134373a;

        public b(List list) {
            this.f134373a = list;
        }

        @Override // q50.InterfaceC39199a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<InterfaceC35856d1> invoke() {
            return this.f134373a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.o$c */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public class c implements InterfaceC35962w.a<InterfaceC35962w> {

        /* renamed from: a */
        @NotNull
        public AbstractC36473f1 f134374a;

        /* renamed from: b */
        @NotNull
        public InterfaceC35911k f134375b;

        /* renamed from: c */
        @NotNull
        public Modality f134376c;

        /* renamed from: d */
        @NotNull
        public AbstractC35954s f134377d;

        /* renamed from: e */
        @Nullable
        public InterfaceC35962w f134378e;

        /* renamed from: f */
        @NotNull
        public CallableMemberDescriptor.Kind f134379f;

        /* renamed from: g */
        @NotNull
        public List<InterfaceC35850b1> f134380g;

        /* renamed from: h */
        @NotNull
        public List<InterfaceC35926r0> f134381h;

        /* renamed from: i */
        @Nullable
        public InterfaceC35926r0 f134382i;

        /* renamed from: j */
        @Nullable
        public InterfaceC35926r0 f134383j;

        /* renamed from: k */
        @NotNull
        public AbstractC36466d0 f134384k;

        /* renamed from: l */
        @Nullable
        public C36206f f134385l;

        /* renamed from: m */
        public boolean f134386m;

        /* renamed from: n */
        public boolean f134387n;

        /* renamed from: o */
        public boolean f134388o;

        /* renamed from: p */
        public boolean f134389p;

        /* renamed from: q */
        public boolean f134390q;

        /* renamed from: r */
        public List<InterfaceC35967y0> f134391r;

        /* renamed from: s */
        public InterfaceC35844e f134392s;

        /* renamed from: t */
        public boolean f134393t;

        /* renamed from: u */
        public Map<InterfaceC35834a.a<?>, Object> f134394u;

        /* renamed from: v */
        public Boolean f134395v;

        /* renamed from: w */
        public boolean f134396w;

        /* renamed from: x */
        public final /* synthetic */ AbstractC35897o f134397x;

        public c(@NotNull AbstractC35897o abstractC35897o, @NotNull AbstractC36473f1 abstractC36473f1, @NotNull InterfaceC35911k interfaceC35911k, @NotNull Modality modality, @NotNull AbstractC35954s abstractC35954s, @NotNull CallableMemberDescriptor.Kind kind, @NotNull List<InterfaceC35850b1> list, @Nullable List<InterfaceC35926r0> list2, @NotNull InterfaceC35926r0 interfaceC35926r0, @Nullable AbstractC36466d0 abstractC36466d0, C36206f c36206f) {
            if (abstractC36473f1 == null) {
                m145636u(0);
            }
            if (interfaceC35911k == null) {
                m145636u(1);
            }
            if (modality == null) {
                m145636u(2);
            }
            if (abstractC35954s == null) {
                m145636u(3);
            }
            if (kind == null) {
                m145636u(4);
            }
            if (list == null) {
                m145636u(5);
            }
            if (list2 == null) {
                m145636u(6);
            }
            if (abstractC36466d0 == null) {
                m145636u(7);
            }
            this.f134397x = abstractC35897o;
            this.f134378e = null;
            this.f134383j = abstractC35897o.f134354j;
            this.f134386m = true;
            this.f134387n = false;
            this.f134388o = false;
            this.f134389p = false;
            this.f134390q = abstractC35897o.mo145611E0();
            this.f134391r = null;
            this.f134392s = null;
            this.f134393t = abstractC35897o.mo145620U();
            this.f134394u = new LinkedHashMap();
            this.f134395v = null;
            this.f134396w = false;
            this.f134374a = abstractC36473f1;
            this.f134375b = interfaceC35911k;
            this.f134376c = modality;
            this.f134377d = abstractC35954s;
            this.f134379f = kind;
            this.f134380g = list;
            this.f134381h = list2;
            this.f134382i = interfaceC35926r0;
            this.f134384k = abstractC36466d0;
            this.f134385l = c36206f;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: E, reason: merged with bridge method [inline-methods] */
        public c mo145675m() {
            this.f134389p = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public c mo145677o() {
            this.f134393t = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public c mo145667e() {
            this.f134390q = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: P, reason: merged with bridge method [inline-methods] */
        public c mo145669g() {
            this.f134388o = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: R, reason: merged with bridge method [inline-methods] */
        public c mo145682t() {
            this.f134387n = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public c mo145674l(@NotNull InterfaceC35844e interfaceC35844e) {
            if (interfaceC35844e == null) {
                m145636u(35);
            }
            this.f134392s = interfaceC35844e;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public c mo145672j(boolean z11) {
            this.f134386m = z11;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: D, reason: merged with bridge method [inline-methods] */
        public c mo145663a(@Nullable InterfaceC35926r0 interfaceC35926r0) {
            this.f134383j = interfaceC35926r0;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: F, reason: merged with bridge method [inline-methods] */
        public c mo145664b(@Nullable InterfaceC35926r0 interfaceC35926r0) {
            this.f134382i = interfaceC35926r0;
            return this;
        }

        @NotNull
        /* renamed from: J */
        public c m145650J(boolean z11) {
            this.f134396w = z11;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: K, reason: merged with bridge method [inline-methods] */
        public c mo145681s(@NotNull CallableMemberDescriptor.Kind kind) {
            if (kind == null) {
                m145636u(14);
            }
            this.f134379f = kind;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public c mo145679q(@NotNull Modality modality) {
            if (modality == null) {
                m145636u(10);
            }
            this.f134376c = modality;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: M, reason: merged with bridge method [inline-methods] */
        public c mo145668f(@NotNull C36206f c36206f) {
            if (c36206f == null) {
                m145636u(17);
            }
            this.f134385l = c36206f;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: N, reason: merged with bridge method [inline-methods] */
        public c mo145671i(@Nullable CallableMemberDescriptor callableMemberDescriptor) {
            this.f134378e = (InterfaceC35962w) callableMemberDescriptor;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: O, reason: merged with bridge method [inline-methods] */
        public c mo145680r(@NotNull InterfaceC35911k interfaceC35911k) {
            if (interfaceC35911k == null) {
                m145636u(8);
            }
            this.f134375b = interfaceC35911k;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: Q, reason: merged with bridge method [inline-methods] */
        public c mo145670h(@NotNull AbstractC36466d0 abstractC36466d0) {
            if (abstractC36466d0 == null) {
                m145636u(23);
            }
            this.f134384k = abstractC36466d0;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: S, reason: merged with bridge method [inline-methods] */
        public c mo145665c(@NotNull AbstractC36473f1 abstractC36473f1) {
            if (abstractC36473f1 == null) {
                m145636u(37);
            }
            this.f134374a = abstractC36473f1;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: T, reason: merged with bridge method [inline-methods] */
        public c mo145673k(@NotNull List<InterfaceC35967y0> list) {
            if (list == null) {
                m145636u(21);
            }
            this.f134391r = list;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: U, reason: merged with bridge method [inline-methods] */
        public c mo145676n(@NotNull List<InterfaceC35850b1> list) {
            if (list == null) {
                m145636u(19);
            }
            this.f134380g = list;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public c mo145678p(@NotNull AbstractC35954s abstractC35954s) {
            if (abstractC35954s == null) {
                m145636u(12);
            }
            this.f134377d = abstractC35954s;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @Nullable
        public InterfaceC35962w build() {
            return this.f134397x.mo495I0(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w.a
        @NotNull
        /* renamed from: d */
        public <V> InterfaceC35962w.a<InterfaceC35962w> mo145666d(@NotNull InterfaceC35834a.a<V> aVar, V v11) {
            if (aVar == null) {
                m145636u(39);
            }
            this.f134394u.put(aVar, v11);
            return this;
        }

        /* renamed from: u */
        public static /* synthetic */ void m145636u(int i11) {
            String str;
            int i12;
            switch (i11) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i11) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    i12 = 2;
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    i12 = 3;
                    break;
            }
            Object[] objArr = new Object[i12];
            switch (i11) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case 7:
                    objArr[0] = "newReturnType";
                    break;
                case 8:
                    objArr[0] = "owner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 10:
                    objArr[0] = "modality";
                    break;
                case 12:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = "name";
                    break;
                case 19:
                case 21:
                    objArr[0] = "parameters";
                    break;
                case 23:
                    objArr[0] = "type";
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case 35:
                    objArr[0] = "additionalAnnotations";
                    break;
                case 37:
                default:
                    objArr[0] = "substitution";
                    break;
                case 39:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i11) {
                case 9:
                    objArr[1] = "setOwner";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 11:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case 22:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case 26:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case 28:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case 29:
                    objArr[1] = "setOriginal";
                    break;
                case 30:
                    objArr[1] = "setSignatureChange";
                    break;
                case 31:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 32:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case 33:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case 34:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case 36:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 38:
                    objArr[1] = "setSubstitution";
                    break;
                case 40:
                    objArr[1] = "putUserData";
                    break;
                case 41:
                    objArr[1] = "getSubstitution";
                    break;
                case 42:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i11) {
                case 8:
                    objArr[2] = "setOwner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    break;
                case 10:
                    objArr[2] = "setModality";
                    break;
                case 12:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case 19:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case 23:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case 35:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case 37:
                    objArr[2] = "setSubstitution";
                    break;
                case 39:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            switch (i11) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    throw new IllegalStateException(str2);
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    throw new IllegalArgumentException(str2);
            }
        }

        /* renamed from: G */
        public c m145647G(boolean z11) {
            this.f134395v = Boolean.valueOf(z11);
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC35897o(@NotNull InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35962w interfaceC35962w, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f, @NotNull CallableMemberDescriptor.Kind kind, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        super(interfaceC35911k, interfaceC35844e, c36206f, interfaceC35957t0);
        if (interfaceC35911k == null) {
            m145610p(0);
        }
        if (interfaceC35844e == null) {
            m145610p(1);
        }
        if (c36206f == null) {
            m145610p(2);
        }
        if (kind == null) {
            m145610p(3);
        }
        if (interfaceC35957t0 == null) {
            m145610p(4);
        }
        this.f134356l = C35925r.f134483i;
        this.f134357m = false;
        this.f134358n = false;
        this.f134359o = false;
        this.f134360p = false;
        this.f134361q = false;
        this.f134362r = false;
        this.f134363s = false;
        this.f134364t = false;
        this.f134365u = false;
        this.f134366v = false;
        this.f134367w = true;
        this.f134368x = false;
        this.f134369y = null;
        this.f134370z = null;
        this.f134347C = null;
        this.f134348D = null;
        this.f134345A = interfaceC35962w == null ? this : interfaceC35962w;
        this.f134346B = kind;
    }

    @NotNull
    /* renamed from: H0 */
    public abstract AbstractC35897o mo494H0(@NotNull InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35962w interfaceC35962w, @NotNull CallableMemberDescriptor.Kind kind, @Nullable C36206f c36206f, @NotNull InterfaceC35844e interfaceC35844e, @NotNull InterfaceC35957t0 interfaceC35957t0);

    @Nullable
    /* renamed from: K0 */
    public static List<InterfaceC35850b1> m145607K0(InterfaceC35962w interfaceC35962w, @NotNull List<InterfaceC35850b1> list, @NotNull TypeSubstitutor typeSubstitutor) {
        if (list == null) {
            m145610p(28);
        }
        if (typeSubstitutor == null) {
            m145610p(29);
        }
        return m145608L0(interfaceC35962w, list, typeSubstitutor, false, false, null);
    }

    @Nullable
    /* renamed from: L0 */
    public static List<InterfaceC35850b1> m145608L0(InterfaceC35962w interfaceC35962w, @NotNull List<InterfaceC35850b1> list, @NotNull TypeSubstitutor typeSubstitutor, boolean z11, boolean z12, @Nullable boolean[] zArr) {
        if (list == null) {
            m145610p(30);
        }
        if (typeSubstitutor == null) {
            m145610p(31);
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (InterfaceC35850b1 interfaceC35850b1 : list) {
            AbstractC36466d0 type = interfaceC35850b1.getType();
            Variance variance = Variance.IN_VARIANCE;
            AbstractC36466d0 abstractC36466d0M148710p = typeSubstitutor.m148710p(type, variance);
            AbstractC36466d0 abstractC36466d0Mo145409A0 = interfaceC35850b1.mo145409A0();
            AbstractC36466d0 abstractC36466d0M148710p2 = abstractC36466d0Mo145409A0 == null ? null : typeSubstitutor.m148710p(abstractC36466d0Mo145409A0, variance);
            if (abstractC36466d0M148710p == null) {
                return null;
            }
            if ((abstractC36466d0M148710p != interfaceC35850b1.getType() || abstractC36466d0Mo145409A0 != abstractC36466d0M148710p2) && zArr != null) {
                zArr[0] = true;
            }
            arrayList.add(ValueParameterDescriptorImpl.m145492H0(interfaceC35962w, z11 ? null : interfaceC35850b1, interfaceC35850b1.getIndex(), interfaceC35850b1.getAnnotations(), interfaceC35850b1.getName(), abstractC36466d0M148710p, interfaceC35850b1.mo145411S(), interfaceC35850b1.mo145413x0(), interfaceC35850b1.mo145412v0(), abstractC36466d0M148710p2, z12 ? interfaceC35850b1.getSource() : InterfaceC35957t0.f134543a, interfaceC35850b1 instanceof ValueParameterDescriptorImpl.WithDestructuringDeclaration ? new b(((ValueParameterDescriptorImpl.WithDestructuringDeclaration) interfaceC35850b1).m145496K0()) : null));
        }
        return arrayList;
    }

    /* renamed from: Z0 */
    private void m145609Z0(@Nullable InterfaceC35962w interfaceC35962w) {
        this.f134347C = interfaceC35962w;
    }

    /* renamed from: A */
    public boolean mo493A() {
        return this.f134361q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: B0 */
    public List<InterfaceC35926r0> mo145379B0() {
        List<InterfaceC35926r0> list = this.f134352h;
        if (list == null) {
            m145610p(13);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    /* renamed from: E0 */
    public boolean mo145611E0() {
        return this.f134364t;
    }

    @Nullable
    /* renamed from: I0 */
    public InterfaceC35962w mo495I0(@NotNull c cVar) {
        C35879c0 c35879c0;
        InterfaceC35962w interfaceC35962w;
        AbstractC36466d0 abstractC36466d0M148710p;
        if (cVar == null) {
            m145610p(25);
        }
        boolean[] zArr = new boolean[1];
        InterfaceC35844e interfaceC35844eM145400a = cVar.f134392s != null ? C35846g.m145400a(getAnnotations(), cVar.f134392s) : getAnnotations();
        InterfaceC35911k interfaceC35911k = cVar.f134375b;
        InterfaceC35962w interfaceC35962w2 = cVar.f134378e;
        AbstractC35897o abstractC35897oMo494H0 = mo494H0(interfaceC35911k, interfaceC35962w2, cVar.f134379f, cVar.f134385l, interfaceC35844eM145400a, m145612J0(cVar.f134388o, interfaceC35962w2));
        List<InterfaceC35967y0> typeParameters = cVar.f134391r == null ? getTypeParameters() : cVar.f134391r;
        zArr[0] = zArr[0] | (!typeParameters.isEmpty());
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorM148975c = C36503r.m148975c(typeParameters, cVar.f134374a, abstractC35897oMo494H0, arrayList, zArr);
        InterfaceC35926r0 interfaceC35926r0 = null;
        if (typeSubstitutorM148975c == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!cVar.f134381h.isEmpty()) {
            int i11 = 0;
            for (InterfaceC35926r0 interfaceC35926r02 : cVar.f134381h) {
                AbstractC36466d0 abstractC36466d0M148710p2 = typeSubstitutorM148975c.m148710p(interfaceC35926r02.getType(), Variance.IN_VARIANCE);
                if (abstractC36466d0M148710p2 == null) {
                    return null;
                }
                int i12 = i11 + 1;
                arrayList2.add(C36270c.m147987b(abstractC35897oMo494H0, abstractC36466d0M148710p2, ((InterfaceC39472f) interfaceC35926r02.getValue()).mo160260a(), interfaceC35926r02.getAnnotations(), i11));
                zArr[0] = zArr[0] | (abstractC36466d0M148710p2 != interfaceC35926r02.getType());
                i11 = i12;
            }
        }
        InterfaceC35926r0 interfaceC35926r03 = cVar.f134382i;
        if (interfaceC35926r03 != null) {
            AbstractC36466d0 abstractC36466d0M148710p3 = typeSubstitutorM148975c.m148710p(interfaceC35926r03.getType(), Variance.IN_VARIANCE);
            if (abstractC36466d0M148710p3 == null) {
                return null;
            }
            C35879c0 c35879c02 = new C35879c0(abstractC35897oMo494H0, new C39470d(abstractC35897oMo494H0, abstractC36466d0M148710p3, cVar.f134382i.getValue()), cVar.f134382i.getAnnotations());
            zArr[0] = (abstractC36466d0M148710p3 != cVar.f134382i.getType()) | zArr[0];
            c35879c0 = c35879c02;
        } else {
            c35879c0 = null;
        }
        InterfaceC35926r0 interfaceC35926r04 = cVar.f134383j;
        if (interfaceC35926r04 != null) {
            InterfaceC35926r0 interfaceC35926r0Mo145415c = interfaceC35926r04.mo145415c(typeSubstitutorM148975c);
            if (interfaceC35926r0Mo145415c == null) {
                return null;
            }
            zArr[0] = zArr[0] | (interfaceC35926r0Mo145415c != cVar.f134383j);
            interfaceC35962w = null;
            interfaceC35926r0 = interfaceC35926r0Mo145415c;
        } else {
            interfaceC35962w = null;
        }
        List<InterfaceC35850b1> listM145608L0 = m145608L0(abstractC35897oMo494H0, cVar.f134380g, typeSubstitutorM148975c, cVar.f134389p, cVar.f134388o, zArr);
        if (listM145608L0 == null || (abstractC36466d0M148710p = typeSubstitutorM148975c.m148710p(cVar.f134384k, Variance.OUT_VARIANCE)) == null) {
            return interfaceC35962w;
        }
        boolean z11 = zArr[0] | (abstractC36466d0M148710p != cVar.f134384k);
        zArr[0] = z11;
        if (!z11 && cVar.f134396w) {
            return this;
        }
        abstractC35897oMo494H0.mo145531N0(c35879c0, interfaceC35926r0, arrayList2, arrayList, listM145608L0, abstractC36466d0M148710p, cVar.f134376c, cVar.f134377d);
        abstractC35897oMo494H0.m145627b1(this.f134357m);
        abstractC35897oMo494H0.m145625Y0(this.f134358n);
        abstractC35897oMo494H0.m145619T0(this.f134359o);
        abstractC35897oMo494H0.m145626a1(this.f134360p);
        abstractC35897oMo494H0.m145630e1(this.f134361q);
        abstractC35897oMo494H0.m145629d1(this.f134366v);
        abstractC35897oMo494H0.m145618S0(this.f134362r);
        abstractC35897oMo494H0.m145617R0(this.f134363s);
        abstractC35897oMo494H0.mo145621U0(this.f134367w);
        abstractC35897oMo494H0.m145624X0(cVar.f134390q);
        abstractC35897oMo494H0.m145623W0(cVar.f134393t);
        abstractC35897oMo494H0.mo145622V0(cVar.f134395v != null ? cVar.f134395v.booleanValue() : this.f134368x);
        if (!cVar.f134394u.isEmpty() || this.f134348D != null) {
            Map<InterfaceC35834a.a<?>, Object> map = cVar.f134394u;
            Map<InterfaceC35834a.a<?>, Object> map2 = this.f134348D;
            if (map2 != null) {
                for (Map.Entry<InterfaceC35834a.a<?>, Object> entry : map2.entrySet()) {
                    if (!map.containsKey(entry.getKey())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map.size() == 1) {
                abstractC35897oMo494H0.f134348D = Collections.singletonMap(map.keySet().iterator().next(), map.values().iterator().next());
            } else {
                abstractC35897oMo494H0.f134348D = map;
            }
        }
        if (cVar.f134387n || mo145632y0() != null) {
            abstractC35897oMo494H0.m145609Z0((mo145632y0() != null ? mo145632y0() : this).mo145415c(typeSubstitutorM148975c));
        }
        if (cVar.f134386m && !mo145348a().mo145349e().isEmpty()) {
            if (cVar.f134374a.mo146263f()) {
                InterfaceC39199a<Collection<InterfaceC35962w>> interfaceC39199a = this.f134370z;
                if (interfaceC39199a != null) {
                    abstractC35897oMo494H0.f134370z = interfaceC39199a;
                    return abstractC35897oMo494H0;
                }
                abstractC35897oMo494H0.mo145347T(mo145349e());
                return abstractC35897oMo494H0;
            }
            abstractC35897oMo494H0.f134370z = new a(typeSubstitutorM148975c);
        }
        return abstractC35897oMo494H0;
    }

    @NotNull
    /* renamed from: J0 */
    public final InterfaceC35957t0 m145612J0(boolean z11, @Nullable InterfaceC35962w interfaceC35962w) {
        InterfaceC35957t0 source;
        if (z11) {
            if (interfaceC35962w == null) {
                interfaceC35962w = mo145348a();
            }
            source = interfaceC35962w.getSource();
        } else {
            source = InterfaceC35957t0.f134543a;
        }
        if (source == null) {
            m145610p(27);
        }
        return source;
    }

    /* renamed from: M0 */
    public boolean mo145613M0() {
        return this.f134367w;
    }

    @NotNull
    /* renamed from: N0 */
    public AbstractC35897o mo145531N0(@Nullable InterfaceC35926r0 interfaceC35926r0, @Nullable InterfaceC35926r0 interfaceC35926r02, @NotNull List<InterfaceC35926r0> list, @NotNull List<? extends InterfaceC35967y0> list2, @NotNull List<InterfaceC35850b1> list3, @Nullable AbstractC36466d0 abstractC36466d0, @Nullable Modality modality, @NotNull AbstractC35954s abstractC35954s) {
        if (list == null) {
            m145610p(5);
        }
        if (list2 == null) {
            m145610p(6);
        }
        if (list3 == null) {
            m145610p(7);
        }
        if (abstractC35954s == null) {
            m145610p(8);
        }
        this.f134349e = C35411r0.m143288a6(list2);
        this.f134350f = C35411r0.m143288a6(list3);
        this.f134351g = abstractC36466d0;
        this.f134355k = modality;
        this.f134356l = abstractC35954s;
        this.f134353i = interfaceC35926r0;
        this.f134354j = interfaceC35926r02;
        this.f134352h = list;
        for (int i11 = 0; i11 < list2.size(); i11++) {
            InterfaceC35967y0 interfaceC35967y0 = list2.get(i11);
            if (interfaceC35967y0.getIndex() != i11) {
                throw new IllegalStateException(interfaceC35967y0 + " index is " + interfaceC35967y0.getIndex() + " but position is " + i11);
            }
        }
        for (int i12 = 0; i12 < list3.size(); i12++) {
            InterfaceC35850b1 interfaceC35850b1 = list3.get(i12);
            if (interfaceC35850b1.getIndex() != i12) {
                throw new IllegalStateException(interfaceC35850b1 + "index is " + interfaceC35850b1.getIndex() + " but position is " + i12);
            }
        }
        return this;
    }

    @NotNull
    /* renamed from: O0 */
    public c m145614O0(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m145610p(24);
        }
        return new c(this, typeSubstitutor.m148706j(), mo468b(), mo472i(), getVisibility(), mo145351h(), mo145382g(), mo145379B0(), mo145383g0(), getReturnType(), null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    /* renamed from: P */
    public <V> V mo145380P(InterfaceC35834a.a<V> aVar) {
        Map<InterfaceC35834a.a<?>, Object> map = this.f134348D;
        if (map == null) {
            return null;
        }
        return (V) map.get(aVar);
    }

    /* renamed from: P0 */
    public final void m145615P0() {
        InterfaceC39199a<Collection<InterfaceC35962w>> interfaceC39199a = this.f134370z;
        if (interfaceC39199a != null) {
            this.f134369y = interfaceC39199a.invoke();
            this.f134370z = null;
        }
    }

    /* renamed from: Q0 */
    public <V> void m145616Q0(InterfaceC35834a.a<V> aVar, Object obj) {
        if (this.f134348D == null) {
            this.f134348D = new LinkedHashMap();
        }
        this.f134348D.put(aVar, obj);
    }

    /* renamed from: R0 */
    public void m145617R0(boolean z11) {
        this.f134363s = z11;
    }

    /* renamed from: S0 */
    public void m145618S0(boolean z11) {
        this.f134362r = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T */
    public void mo145347T(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == 0) {
            m145610p(17);
        }
        this.f134369y = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((InterfaceC35962w) it.next()).mo145620U()) {
                this.f134365u = true;
                return;
            }
        }
    }

    /* renamed from: T0 */
    public void m145619T0(boolean z11) {
        this.f134359o = z11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    /* renamed from: U */
    public boolean mo145620U() {
        return this.f134365u;
    }

    /* renamed from: U0 */
    public void mo145621U0(boolean z11) {
        this.f134367w = z11;
    }

    /* renamed from: V0 */
    public void mo145622V0(boolean z11) {
        this.f134368x = z11;
    }

    /* renamed from: W0 */
    public final void m145623W0(boolean z11) {
        this.f134365u = z11;
    }

    /* renamed from: X0 */
    public final void m145624X0(boolean z11) {
        this.f134364t = z11;
    }

    /* renamed from: Y0 */
    public void m145625Y0(boolean z11) {
        this.f134358n = z11;
    }

    /* renamed from: a1 */
    public void m145626a1(boolean z11) {
        this.f134360p = z11;
    }

    /* renamed from: b1 */
    public void m145627b1(boolean z11) {
        this.f134357m = z11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    /* renamed from: c */
    public InterfaceC35962w mo145415c(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m145610p(22);
        }
        return typeSubstitutor.m148707k() ? this : m145614O0(typeSubstitutor).mo145671i(mo145348a()).mo145669g().m145650J(true).build();
    }

    /* renamed from: c1 */
    public void m145628c1(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145610p(11);
        }
        this.f134351g = abstractC36466d0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: d0 */
    public InterfaceC35926r0 mo145381d0() {
        return this.f134354j;
    }

    /* renamed from: d1 */
    public void m145629d1(boolean z11) {
        this.f134366v = z11;
    }

    /* renamed from: e1 */
    public void m145630e1(boolean z11) {
        this.f134361q = z11;
    }

    /* renamed from: f1 */
    public void m145631f1(@NotNull AbstractC35954s abstractC35954s) {
        if (abstractC35954s == null) {
            m145610p(10);
        }
        this.f134356l = abstractC35954s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: g */
    public List<InterfaceC35850b1> mo145382g() {
        List<InterfaceC35850b1> list = this.f134350f;
        if (list == null) {
            m145610p(19);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @Nullable
    /* renamed from: g0 */
    public InterfaceC35926r0 mo145383g0() {
        return this.f134353i;
    }

    public AbstractC36466d0 getReturnType() {
        return this.f134351g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    public List<InterfaceC35967y0> getTypeParameters() {
        List<InterfaceC35967y0> list = this.f134349e;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    public AbstractC35954s getVisibility() {
        AbstractC35954s abstractC35954s = this.f134356l;
        if (abstractC35954s == null) {
            m145610p(16);
        }
        return abstractC35954s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: h */
    public CallableMemberDescriptor.Kind mo145351h() {
        CallableMemberDescriptor.Kind kind = this.f134346B;
        if (kind == null) {
            m145610p(21);
        }
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    /* renamed from: i */
    public Modality mo472i() {
        Modality modality = this.f134355k;
        if (modality == null) {
            m145610p(15);
        }
        return modality;
    }

    public boolean isExternal() {
        return this.f134359o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    public boolean isInfix() {
        if (this.f134358n) {
            return true;
        }
        Iterator<? extends InterfaceC35962w> it = mo145348a().mo145349e().iterator();
        while (it.hasNext()) {
            if (it.next().isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f134360p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    public boolean isOperator() {
        if (this.f134357m) {
            return true;
        }
        Iterator<? extends InterfaceC35962w> it = mo145348a().mo145349e().iterator();
        while (it.hasNext()) {
            if (it.next().isOperator()) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    public boolean isSuspend() {
        return this.f134366v;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: j0 */
    public boolean mo473j0() {
        return this.f134363s;
    }

    @NotNull
    /* renamed from: o */
    public InterfaceC35962w.a<? extends InterfaceC35962w> mo145536o() {
        c cVarM145614O0 = m145614O0(TypeSubstitutor.f136032b);
        if (cVarM145614O0 == null) {
            m145610p(23);
        }
        return cVarM145614O0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    /* renamed from: o0 */
    public boolean mo145384o0() {
        return this.f134368x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: r0 */
    public boolean mo479r0() {
        return this.f134362r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    @Nullable
    /* renamed from: y0 */
    public InterfaceC35962w mo145632y0() {
        return this.f134347C;
    }

    /* renamed from: p */
    private static /* synthetic */ void m145610p(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i12 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i11) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i11) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: G0 */
    public InterfaceC35962w mo145350f0(InterfaceC35911k interfaceC35911k, Modality modality, AbstractC35954s abstractC35954s, CallableMemberDescriptor.Kind kind, boolean z11) {
        InterfaceC35962w interfaceC35962wBuild = mo145536o().mo145680r(interfaceC35911k).mo145679q(modality).mo145678p(abstractC35954s).mo145681s(kind).mo145672j(z11).build();
        if (interfaceC35962wBuild == null) {
            m145610p(26);
        }
        return interfaceC35962wBuild;
    }

    /* renamed from: X */
    public <R, D> R mo145403X(InterfaceC35915m<R, D> interfaceC35915m, D d11) {
        return interfaceC35915m.mo145115l(this, d11);
    }

    @NotNull
    /* renamed from: e */
    public Collection<? extends InterfaceC35962w> mo145349e() {
        m145615P0();
        Collection<? extends InterfaceC35962w> collection = this.f134369y;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection == null) {
            m145610p(14);
        }
        return collection;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j
    @NotNull
    /* renamed from: a */
    public InterfaceC35962w mo145348a() {
        InterfaceC35962w interfaceC35962w = this.f134345A;
        InterfaceC35962w interfaceC35962wMo145348a = interfaceC35962w == this ? this : interfaceC35962w.mo145348a();
        if (interfaceC35962wMo145348a == null) {
            m145610p(20);
        }
        return interfaceC35962wMo145348a;
    }
}
