package a60;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35435z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35799f;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.util.C36547o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFunctionInvokeDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionInvokeDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionInvokeDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n2624#2,3:162\n1549#2:165\n1620#2,3:166\n1726#2,3:169\n1549#2:172\n1620#2,3:173\n1747#2,3:176\n*S KotlinDebug\n*F\n+ 1 FunctionInvokeDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionInvokeDescriptor\n*L\n63#1:162,3\n64#1:165\n64#1:166,3\n88#1:169,3\n92#1:172\n92#1:173,3\n106#1:176,3\n*E\n"})
/* renamed from: a60.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C0103c extends C35881d0 {

    /* renamed from: E */
    @NotNull
    public static final a f337E = new a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFunctionInvokeDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionInvokeDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionInvokeDescriptor$Factory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n959#2,7:162\n1549#2:169\n1620#2,3:170\n*S KotlinDebug\n*F\n+ 1 FunctionInvokeDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionInvokeDescriptor$Factory\n*L\n122#1:162,7\n124#1:169\n124#1:170,3\n*E\n"})
    /* renamed from: a60.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C0103c m497a(@NotNull C0101a functionClass, boolean z11) {
            C35645f0.m144276p(functionClass, "functionClass");
            List<InterfaceC35967y0> listMo482v = functionClass.mo482v();
            C0103c c0103c = new C0103c(functionClass, null, CallableMemberDescriptor.Kind.DECLARATION, z11, null);
            InterfaceC35926r0 interfaceC35926r0Mo145418W = functionClass.mo145418W();
            List<InterfaceC35926r0> listM142535J = C35381h0.m142535J();
            List<? extends InterfaceC35967y0> listM142535J2 = C35381h0.m142535J();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo482v) {
                if (((InterfaceC35967y0) obj).mo145406l() != Variance.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            Iterable<C35435z0> iterableM143348m6 = C35411r0.m143348m6(arrayList);
            ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(iterableM143348m6, 10));
            for (C35435z0 c35435z0 : iterableM143348m6) {
                arrayList2.add(C0103c.f337E.m498b(c0103c, c35435z0.m143476e(), (InterfaceC35967y0) c35435z0.m143477f()));
            }
            c0103c.mo145531N0(null, interfaceC35926r0Mo145418W, listM142535J, listM142535J2, arrayList2, ((InterfaceC35967y0) C35411r0.m143385u3(listMo482v)).mo145407u(), Modality.ABSTRACT, C35925r.f134479e);
            c0103c.mo145622V0(true);
            return c0103c;
        }

        /* renamed from: b */
        public final InterfaceC35850b1 m498b(C0103c c0103c, int i11, InterfaceC35967y0 interfaceC35967y0) {
            String lowerCase;
            String strM147338b = interfaceC35967y0.getName().m147338b();
            C35645f0.m144275o(strM147338b, "typeParameter.name.asString()");
            if (C35645f0.m144267g(strM147338b, ExifInterface.GPS_DIRECTION_TRUE)) {
                lowerCase = "instance";
            } else if (C35645f0.m144267g(strM147338b, ExifInterface.LONGITUDE_EAST)) {
                lowerCase = "receiver";
            } else {
                lowerCase = strM147338b.toLowerCase(Locale.ROOT);
                C35645f0.m144275o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            InterfaceC35844e interfaceC35844eM145396b = InterfaceC35844e.f134204w0.m145396b();
            C36206f c36206fM147335h = C36206f.m147335h(lowerCase);
            C35645f0.m144275o(c36206fM147335h, "identifier(name)");
            AbstractC36484j0 abstractC36484j0Mo145407u = interfaceC35967y0.mo145407u();
            C35645f0.m144275o(abstractC36484j0Mo145407u, "typeParameter.defaultType");
            InterfaceC35957t0 NO_SOURCE = InterfaceC35957t0.f134543a;
            C35645f0.m144275o(NO_SOURCE, "NO_SOURCE");
            return new ValueParameterDescriptorImpl(c0103c, null, i11, interfaceC35844eM145396b, c36206fM147335h, abstractC36484j0Mo145407u, false, false, false, null, NO_SOURCE);
        }
    }

    public /* synthetic */ C0103c(InterfaceC35911k interfaceC35911k, C0103c c0103c, CallableMemberDescriptor.Kind kind, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC35911k, c0103c, kind, z11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    /* renamed from: A */
    public boolean mo493A() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    public boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    public boolean isInline() {
        return false;
    }

    public C0103c(InterfaceC35911k interfaceC35911k, C0103c c0103c, CallableMemberDescriptor.Kind kind, boolean z11) {
        super(interfaceC35911k, c0103c, InterfaceC35844e.f134204w0.m145396b(), C36547o.f136226i, kind, InterfaceC35957t0.f134543a);
        m145627b1(true);
        m145629d1(z11);
        mo145621U0(false);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    @NotNull
    /* renamed from: H0 */
    public AbstractC35897o mo494H0(@NotNull InterfaceC35911k newOwner, @Nullable InterfaceC35962w interfaceC35962w, @NotNull CallableMemberDescriptor.Kind kind, @Nullable C36206f c36206f, @NotNull InterfaceC35844e annotations, @NotNull InterfaceC35957t0 source) {
        C35645f0.m144276p(newOwner, "newOwner");
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(source, "source");
        return new C0103c(newOwner, (C0103c) interfaceC35962w, kind, isSuspend());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    @Nullable
    /* renamed from: I0 */
    public InterfaceC35962w mo495I0(@NotNull AbstractC35897o.c configuration) {
        C35645f0.m144276p(configuration, "configuration");
        C0103c c0103c = (C0103c) super.mo495I0(configuration);
        if (c0103c == null) {
            return null;
        }
        List<InterfaceC35850b1> listMo145382g = c0103c.mo145382g();
        C35645f0.m144275o(listMo145382g, "substituted.valueParameters");
        List<InterfaceC35850b1> list = listMo145382g;
        if ((list instanceof Collection) && list.isEmpty()) {
            return c0103c;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC36466d0 type = ((InterfaceC35850b1) it.next()).getType();
            C35645f0.m144275o(type, "it.type");
            if (C35799f.m145135d(type) != null) {
                List<InterfaceC35850b1> listMo145382g2 = c0103c.mo145382g();
                C35645f0.m144275o(listMo145382g2, "substituted.valueParameters");
                List<InterfaceC35850b1> list2 = listMo145382g2;
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    AbstractC36466d0 type2 = ((InterfaceC35850b1) it2.next()).getType();
                    C35645f0.m144275o(type2, "it.type");
                    arrayList.add(C35799f.m145135d(type2));
                }
                return c0103c.m496l1(arrayList);
            }
        }
        return c0103c;
    }

    /* renamed from: l1 */
    public final InterfaceC35962w m496l1(List<C36206f> list) {
        C36206f c36206f;
        int size = mo145382g().size() - list.size();
        boolean z11 = true;
        if (size == 0) {
            List<InterfaceC35850b1> valueParameters = mo145382g();
            C35645f0.m144275o(valueParameters, "valueParameters");
            List<Pair> listM143358o6 = C35411r0.m143358o6(list, valueParameters);
            if ((listM143358o6 instanceof Collection) && listM143358o6.isEmpty()) {
                return this;
            }
            for (Pair pair : listM143358o6) {
                if (!C35645f0.m144267g((C36206f) pair.component1(), ((InterfaceC35850b1) pair.component2()).getName())) {
                }
            }
            return this;
        }
        List<InterfaceC35850b1> valueParameters2 = mo145382g();
        C35645f0.m144275o(valueParameters2, "valueParameters");
        List<InterfaceC35850b1> list2 = valueParameters2;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
        for (InterfaceC35850b1 interfaceC35850b1 : list2) {
            C36206f name = interfaceC35850b1.getName();
            C35645f0.m144275o(name, "it.name");
            int index = interfaceC35850b1.getIndex();
            int i11 = index - size;
            if (i11 >= 0 && (c36206f = list.get(i11)) != null) {
                name = c36206f;
            }
            arrayList.add(interfaceC35850b1.mo145410K(this, name, index));
        }
        AbstractC35897o.c cVarM145614O0 = m145614O0(TypeSubstitutor.f136032b);
        List<C36206f> list3 = list;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            z11 = false;
        } else {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (((C36206f) it.next()) == null) {
                    break;
                }
            }
            z11 = false;
        }
        AbstractC35897o.c cVarMo145671i = cVarM145614O0.m145647G(z11).mo145676n(arrayList).mo145671i(mo145348a());
        C35645f0.m144275o(cVarMo145671i, "newCopyBuilder(TypeSubst…   .setOriginal(original)");
        InterfaceC35962w interfaceC35962wMo495I0 = super.mo495I0(cVarMo145671i);
        C35645f0.m144273m(interfaceC35962wMo495I0);
        return interfaceC35962wMo495I0;
    }
}
