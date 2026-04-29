package kotlin.reflect.jvm.internal;

import d60.C32405e;
import d60.C32411k;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.C35487h2;
import kotlin.collections.C35388j1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35670s;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.C36564q;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.InterfaceC36687p;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKDeclarationContainerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KDeclarationContainerImpl.kt\nkotlin/reflect/jvm/internal/KDeclarationContainerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,296:1\n1603#2,9:297\n1855#2:306\n1856#2:308\n1612#2:309\n766#2:310\n857#2,2:311\n1477#2:313\n1502#2,3:314\n1505#2,3:324\n766#2:327\n857#2,2:328\n1#3:307\n1#3:330\n361#4,7:317\n1282#5,2:331\n37#6,2:333\n37#6,2:335\n37#6,2:337\n*S KotlinDebug\n*F\n+ 1 KDeclarationContainerImpl.kt\nkotlin/reflect/jvm/internal/KDeclarationContainerImpl\n*L\n56#1:297,9\n56#1:306\n56#1:308\n56#1:309\n81#1:310\n81#1:311,2\n101#1:313\n101#1:314,3\n101#1:324,3\n123#1:327\n123#1:328,2\n56#1:307\n101#1:317,7\n179#1:331,2\n189#1:333,2\n197#1:335,2\n221#1:337,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class KDeclarationContainerImpl implements InterfaceC35670s {

    /* renamed from: a */
    @NotNull
    public static final C35756a f133832a = new C35756a(null);

    /* renamed from: b */
    public static final Class<?> f133833b = DefaultConstructorMarker.class;

    /* renamed from: c */
    @NotNull
    public static final Regex f133834c = new Regex("<v#(\\d+)>");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public abstract class Data {

        /* renamed from: c */
        public static final /* synthetic */ InterfaceC36574n<Object>[] f133835c = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"))};

        /* renamed from: a */
        @NotNull
        public final C36564q.a f133836a;

        public Data() {
            this.f133836a = C36564q.m149194d(new InterfaceC39199a<C32411k>() { // from class: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$Data$moduleData$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                public final C32411k invoke() {
                    return C36563p.m149190b(kDeclarationContainerImpl.mo144319c());
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: a */
        public final C32411k m144999a() {
            T tM149198b = this.f133836a.m149198b(this, f133835c[0]);
            C35645f0.m144275o(tM149198b, "<get-moduleData>(...)");
            return (C32411k) tM149198b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MemberBelonginess {
        DECLARED,
        INHERITED;

        public final boolean accept(@NotNull CallableMemberDescriptor member) {
            C35645f0.m144276p(member, "member");
            return member.mo145351h().isReal() == (this == DECLARED);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$a */
    public static final class C35756a {
        public /* synthetic */ C35756a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35756a() {
        }

        @NotNull
        /* renamed from: a */
        public final Regex m145000a() {
            return KDeclarationContainerImpl.f133834c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$b */
    public static final class C35757b extends C35789h {
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35893k, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m
        @NotNull
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public KCallableImpl<?> mo145001f(@NotNull InterfaceC35909j descriptor, @NotNull C35487h2 data) {
            C35645f0.m144276p(descriptor, "descriptor");
            C35645f0.m144276p(data, "data");
            throw new IllegalStateException("No constructors should appear here: " + descriptor);
        }

        public C35757b(KDeclarationContainerImpl kDeclarationContainerImpl) {
            super(kDeclarationContainerImpl);
        }
    }

    @NotNull
    /* renamed from: J */
    public abstract Collection<InterfaceC35909j> mo144947J();

    @NotNull
    /* renamed from: K */
    public abstract Collection<InterfaceC35962w> mo144948K(@NotNull C36206f c36206f);

    @Nullable
    /* renamed from: L */
    public abstract InterfaceC35920o0 mo144949L(int i11);

    @NotNull
    /* renamed from: O */
    public abstract Collection<InterfaceC35920o0> mo144950O(@NotNull C36206f c36206f);

    /* renamed from: Q */
    public final Class<?> m144990Q(String str) {
        return m144992S(str, C36680l0.m150104I3(str, ')', 0, false, 6, null) + 1, str.length());
    }

    /* renamed from: R */
    public final Method m144991R(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2, boolean z11) throws NoSuchMethodException, SecurityException {
        String str2;
        Class<?>[] clsArr2;
        Class<?> cls3;
        boolean z12;
        if (z11) {
            clsArr[0] = cls;
        }
        Method methodM144994U = m144994U(cls, str, clsArr, cls2);
        if (methodM144994U != null) {
            return methodM144994U;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null) {
            Method methodM144991R = m144991R(superclass, str, clsArr, cls2, z11);
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z12 = z11;
            if (methodM144991R != null) {
                return methodM144991R;
            }
        } else {
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z12 = z11;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        C35645f0.m144275o(interfaces, "interfaces");
        for (Class<?> superInterface : interfaces) {
            C35645f0.m144275o(superInterface, "superInterface");
            Method methodM144991R2 = m144991R(superInterface, str2, clsArr2, cls3, z12);
            if (methodM144991R2 != null) {
                return methodM144991R2;
            }
            if (z12) {
                Class<?> clsM132031a = C32405e.m132031a(ReflectClassUtilKt.m145797f(superInterface), superInterface.getName() + "$DefaultImpls");
                if (clsM132031a != null) {
                    clsArr2[0] = superInterface;
                    Method methodM144994U2 = m144994U(clsM132031a, str2, clsArr2, cls3);
                    if (methodM144994U2 != null) {
                        return methodM144994U2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    /* renamed from: U */
    public final Method m144994U(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        try {
            declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
        }
        if (C35645f0.m144267g(declaredMethod.getReturnType(), cls2)) {
            return declaredMethod;
        }
        Method[] declaredMethods = cls.getDeclaredMethods();
        C35645f0.m144275o(declaredMethods, "declaredMethods");
        for (Method method : declaredMethods) {
            if (C35645f0.m144267g(method.getName(), str) && C35645f0.m144267g(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                return method;
            }
        }
        return null;
    }

    /* renamed from: I */
    public static final int m144981I(InterfaceC39214p tmp0, Object obj, Object obj2) {
        C35645f0.m144276p(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    @NotNull
    /* renamed from: F */
    public final InterfaceC35962w m144984F(@NotNull String name, @NotNull String signature) {
        List listMo144948K;
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(signature, "signature");
        if (C35645f0.m144267g(name, "<init>")) {
            listMo144948K = C35411r0.m143288a6(mo144947J());
        } else {
            C36206f c36206fM147335h = C36206f.m147335h(name);
            C35645f0.m144275o(c36206fM147335h, "identifier(name)");
            listMo144948K = mo144948K(c36206fM147335h);
        }
        Collection<InterfaceC35962w> collection = listMo144948K;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (C35645f0.m144267g(C36566s.f136292a.m149208g((InterfaceC35962w) obj).mo144925a(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == 1) {
            return (InterfaceC35962w) C35411r0.m143347m5(arrayList);
        }
        String strM143370r3 = C35411r0.m143370r3(collection, "\n", null, null, 0, null, new InterfaceC39210l<InterfaceC35962w, CharSequence>() { // from class: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$findFunctionDescriptor$allMembers$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final CharSequence invoke(@NotNull InterfaceC35962w descriptor) {
                C35645f0.m144276p(descriptor, "descriptor");
                return DescriptorRenderer.f135542j.mo147683s(descriptor) + " | " + C36566s.f136292a.m149208g(descriptor).mo144925a();
            }
        }, 30, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Function '");
        sb2.append(name);
        sb2.append("' (JVM signature: ");
        sb2.append(signature);
        sb2.append(") not resolved in ");
        sb2.append(this);
        sb2.append(':');
        sb2.append(strM143370r3.length() == 0 ? " no members found" : '\n' + strM143370r3);
        throw new KotlinReflectionInternalError(sb2.toString());
    }

    @Nullable
    /* renamed from: G */
    public final Method m144985G(@NotNull String name, @NotNull String desc) throws NoSuchMethodException, SecurityException {
        Method methodM144991R;
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(desc, "desc");
        if (C35645f0.m144267g(name, "<init>")) {
            return null;
        }
        Class<?>[] clsArr = (Class[]) m144989P(desc).toArray(new Class[0]);
        Class<?> clsM144990Q = m144990Q(desc);
        Method methodM144991R2 = m144991R(mo144988N(), name, clsArr, clsM144990Q, false);
        if (methodM144991R2 != null) {
            return methodM144991R2;
        }
        if (!mo144988N().isInterface() || (methodM144991R = m144991R(Object.class, name, clsArr, clsM144990Q, false)) == null) {
            return null;
        }
        return methodM144991R;
    }

    @NotNull
    /* renamed from: H */
    public final InterfaceC35920o0 m144986H(@NotNull String name, @NotNull String signature) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(signature, "signature");
        InterfaceC36687p interfaceC36687pMatchEntire = f133834c.matchEntire(signature);
        if (interfaceC36687pMatchEntire != null) {
            String str = interfaceC36687pMatchEntire.mo150270a().m150284k().mo150272c().get(1);
            InterfaceC35920o0 interfaceC35920o0Mo144949L = mo144949L(Integer.parseInt(str));
            if (interfaceC35920o0Mo144949L != null) {
                return interfaceC35920o0Mo144949L;
            }
            throw new KotlinReflectionInternalError("Local property #" + str + " not found in " + mo144319c());
        }
        C36206f c36206fM147335h = C36206f.m147335h(name);
        C35645f0.m144275o(c36206fM147335h, "identifier(name)");
        Collection<InterfaceC35920o0> collectionMo144950O = mo144950O(c36206fM147335h);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo144950O) {
            if (C35645f0.m144267g(C36566s.f136292a.m149207f((InterfaceC35920o0) obj).mo149170a(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new KotlinReflectionInternalError("Property '" + name + "' (JVM signature: " + signature + ") not resolved in " + this);
        }
        if (arrayList.size() == 1) {
            return (InterfaceC35920o0) C35411r0.m143347m5(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            AbstractC35954s visibility = ((InterfaceC35920o0) obj2).getVisibility();
            Object arrayList2 = linkedHashMap.get(visibility);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(visibility, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        Collection collectionValues = C35388j1.m142592r(linkedHashMap, new C36560m(new InterfaceC39214p<AbstractC35954s, AbstractC35954s, Integer>() { // from class: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$findPropertyDescriptor$mostVisibleProperties$2
            @Override // q50.InterfaceC39214p
            @NotNull
            public final Integer invoke(AbstractC35954s abstractC35954s, AbstractC35954s abstractC35954s2) {
                Integer numM145773d = C35925r.m145773d(abstractC35954s, abstractC35954s2);
                return Integer.valueOf(numM145773d == null ? 0 : numM145773d.intValue());
            }
        })).values();
        C35645f0.m144275o(collectionValues, "properties\n             …\n                }.values");
        List mostVisibleProperties = (List) C35411r0.m143375s3(collectionValues);
        if (mostVisibleProperties.size() == 1) {
            C35645f0.m144275o(mostVisibleProperties, "mostVisibleProperties");
            return (InterfaceC35920o0) C35411r0.m143185G2(mostVisibleProperties);
        }
        C36206f c36206fM147335h2 = C36206f.m147335h(name);
        C35645f0.m144275o(c36206fM147335h2, "identifier(name)");
        String strM143370r3 = C35411r0.m143370r3(mo144950O(c36206fM147335h2), "\n", null, null, 0, null, new InterfaceC39210l<InterfaceC35920o0, CharSequence>() { // from class: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$findPropertyDescriptor$allMembers$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final CharSequence invoke(@NotNull InterfaceC35920o0 descriptor) {
                C35645f0.m144276p(descriptor, "descriptor");
                return DescriptorRenderer.f135542j.mo147683s(descriptor) + " | " + C36566s.f136292a.m149207f(descriptor).mo149170a();
            }
        }, 30, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Property '");
        sb2.append(name);
        sb2.append("' (JVM signature: ");
        sb2.append(signature);
        sb2.append(") not resolved in ");
        sb2.append(this);
        sb2.append(':');
        sb2.append(strM143370r3.length() == 0 ? " no members found" : '\n' + strM143370r3);
        throw new KotlinReflectionInternalError(sb2.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    @NotNull
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Collection<KCallableImpl<?>> m144987M(@NotNull MemberScope scope, @NotNull MemberBelonginess belonginess) {
        KCallableImpl kCallableImpl;
        C35645f0.m144276p(scope, "scope");
        C35645f0.m144276p(belonginess, "belonginess");
        C35757b c35757b = new C35757b(this);
        Collection<InterfaceC35911k> collectionM148293a = InterfaceC36326h.a.m148293a(scope, null, null, 3, null);
        ArrayList arrayList = new ArrayList();
        for (InterfaceC35911k interfaceC35911k : collectionM148293a) {
            if (interfaceC35911k instanceof CallableMemberDescriptor) {
                CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) interfaceC35911k;
                kCallableImpl = (C35645f0.m144267g(callableMemberDescriptor.getVisibility(), C35925r.f134482h) || !belonginess.accept(callableMemberDescriptor)) ? null : (KCallableImpl) interfaceC35911k.mo145403X(c35757b, C35487h2.f133515a);
            }
            if (kCallableImpl != null) {
                arrayList.add(kCallableImpl);
            }
        }
        return C35411r0.m143288a6(arrayList);
    }

    /* renamed from: P */
    public final List<Class<?>> m144989P(String str) {
        String str2;
        int iM150104I3;
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        while (str.charAt(i11) != ')') {
            int i12 = i11;
            while (str.charAt(i12) == '[') {
                i12++;
            }
            char cCharAt = str.charAt(i12);
            if (C36680l0.m150205m3("VZCBSIFJD", cCharAt, false, 2, null)) {
                int i13 = i12 + 1;
                str2 = str;
                iM150104I3 = i13;
            } else {
                if (cCharAt != 'L') {
                    throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + str);
                }
                str2 = str;
                iM150104I3 = C36680l0.m150104I3(str2, ';', i11, false, 4, null) + 1;
            }
            arrayList.add(m144992S(str2, i11, iM150104I3));
            i11 = iM150104I3;
            str = str2;
        }
        return arrayList;
    }

    /* renamed from: T */
    public final Constructor<?> m144993T(Class<?> cls, List<? extends Class<?>> list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: t */
    public final Constructor<?> m144996t(@NotNull String desc) {
        C35645f0.m144276p(desc, "desc");
        return m144993T(mo144319c(), m144989P(desc));
    }

    @Nullable
    /* renamed from: u */
    public final Constructor<?> m144997u(@NotNull String desc) {
        C35645f0.m144276p(desc, "desc");
        Class<?> clsMo144319c = mo144319c();
        ArrayList arrayList = new ArrayList();
        m144995q(arrayList, desc, true);
        C35487h2 c35487h2 = C35487h2.f133515a;
        return m144993T(clsMo144319c, arrayList);
    }

    @Nullable
    /* renamed from: v */
    public final Method m144998v(@NotNull String name, @NotNull String desc, boolean z11) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(desc, "desc");
        if (C35645f0.m144267g(name, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z11) {
            arrayList.add(mo144319c());
        }
        m144995q(arrayList, desc, false);
        return m144991R(mo144988N(), name + "$default", (Class[]) arrayList.toArray(new Class[0]), m144990Q(desc), z11);
    }

    @NotNull
    /* renamed from: N */
    public Class<?> mo144988N() {
        Class<?> clsM145798g = ReflectClassUtilKt.m145798g(mo144319c());
        if (clsM145798g == null) {
            return mo144319c();
        }
        return clsM145798g;
    }

    /* renamed from: S */
    public final Class<?> m144992S(String str, int i11, int i12) throws ClassNotFoundException {
        char cCharAt = str.charAt(i11);
        if (cCharAt == 'L') {
            ClassLoader classLoaderM145797f = ReflectClassUtilKt.m145797f(mo144319c());
            String strSubstring = str.substring(i11 + 1, i12 - 1);
            C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Class<?> clsLoadClass = classLoaderM145797f.loadClass(C36670g0.m149946y2(strSubstring, '/', '.', false, 4, null));
            C35645f0.m144275o(clsLoadClass, "jClass.safeClassLoader.l…d - 1).replace('/', '.'))");
            return clsLoadClass;
        }
        if (cCharAt == '[') {
            return C36569v.m149219f(m144992S(str, i11 + 1, i12));
        }
        if (cCharAt == 'V') {
            Class<?> TYPE = Void.TYPE;
            C35645f0.m144275o(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == 'C') {
            return Character.TYPE;
        }
        if (cCharAt == 'B') {
            return Byte.TYPE;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'D') {
            return Double.TYPE;
        }
        throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + str);
    }

    /* renamed from: q */
    public final void m144995q(List<Class<?>> list, String str, boolean z11) {
        List<Class<?>> listM144989P = m144989P(str);
        list.addAll(listM144989P);
        int size = (listM144989P.size() + 31) / 32;
        for (int i11 = 0; i11 < size; i11++) {
            Class<?> TYPE = Integer.TYPE;
            C35645f0.m144275o(TYPE, "TYPE");
            list.add(TYPE);
        }
        if (z11) {
            Class<?> DEFAULT_CONSTRUCTOR_MARKER = f133833b;
            list.remove(DEFAULT_CONSTRUCTOR_MARKER);
            C35645f0.m144275o(DEFAULT_CONSTRUCTOR_MARKER, "DEFAULT_CONSTRUCTOR_MARKER");
            list.add(DEFAULT_CONSTRUCTOR_MARKER);
            return;
        }
        list.add(Object.class);
    }
}
