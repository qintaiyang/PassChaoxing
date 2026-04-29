package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import c60.C3143a;
import h60.InterfaceC33558a;
import h60.InterfaceC33568g;
import h60.InterfaceC33571j;
import h60.InterfaceC33584w;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35675u0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1;
import kotlin.reflect.jvm.internal.impl.descriptors.C35862f1;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJavaClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaClass.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaClass\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,201:1\n179#2,2:202\n1#3:204\n1549#4:205\n1620#4,3:206\n11335#5:209\n11670#5,3:210\n11335#5:214\n11670#5,3:215\n11335#5:218\n11670#5,3:219\n26#6:213\n*S KotlinDebug\n*F\n+ 1 ReflectJavaClass.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaClass\n*L\n51#1:202,2\n64#1:205\n64#1:206,3\n111#1:209\n111#1:210,3\n124#1:214\n124#1:215,3\n131#1:218\n131#1:219,3\n124#1:213\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ReflectJavaClass extends AbstractC35941n implements InterfaceC35934g, InterfaceC35947t, InterfaceC33568g {

    /* renamed from: a */
    @NotNull
    public final Class<?> f134496a;

    @Override // h60.InterfaceC33568g
    @Nullable
    /* renamed from: A */
    public LightClassOriginKind mo135849A() {
        return null;
    }

    @Override // h60.InterfaceC33568g
    /* renamed from: F */
    public boolean mo135852F() {
        return false;
    }

    @Override // h60.InterfaceC33564d
    /* renamed from: b */
    public /* bridge */ /* synthetic */ InterfaceC33558a mo135846b(C36203c c36203c) {
        return mo135846b(c36203c);
    }

    @Override // h60.InterfaceC33564d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // h60.InterfaceC33564d
    /* renamed from: v */
    public boolean mo135847v() {
        return false;
    }

    public ReflectJavaClass(@NotNull Class<?> klass) {
        C35645f0.m144276p(klass, "klass");
        this.f134496a = klass;
    }

    @Override // h60.InterfaceC33568g
    @NotNull
    /* renamed from: D */
    public Collection<InterfaceC33584w> mo135850D() {
        Object[] objArrM145821d = C35929b.f134504a.m145821d(this.f134496a);
        if (objArrM145821d == null) {
            objArrM145821d = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArrM145821d.length);
        for (Object obj : objArrM145821d) {
            arrayList.add(new C35950w(obj));
        }
        return arrayList;
    }

    @Override // h60.InterfaceC33568g
    /* renamed from: E */
    public boolean mo135851E() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Boolean boolM145822e = C35929b.f134504a.m145822e(this.f134496a);
        if (boolM145822e != null) {
            return boolM145822e.booleanValue();
        }
        return false;
    }

    @Override // h60.InterfaceC33568g
    /* renamed from: I */
    public boolean mo135853I() {
        return this.f134496a.isEnum();
    }

    @Override // h60.InterfaceC33568g
    /* renamed from: L */
    public boolean mo135855L() {
        return this.f134496a.isInterface();
    }

    @Override // h60.InterfaceC33568g
    @NotNull
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public List<C35940m> mo135857f() throws SecurityException {
        Constructor<?>[] declaredConstructors = this.f134496a.getDeclaredConstructors();
        C35645f0.m144275o(declaredConstructors, "klass.declaredConstructors");
        return SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149353N1(SequencesKt___SequencesKt.m149388W0(C35340a0.m141351T5(declaredConstructors), ReflectJavaClass$constructors$1.INSTANCE), ReflectJavaClass$constructors$2.INSTANCE));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.InterfaceC35934g
    @NotNull
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public Class<?> mo145808k() {
        return this.f134496a;
    }

    @Override // h60.InterfaceC33568g
    @NotNull
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public List<C35943p> mo135854J() {
        Field[] declaredFields = this.f134496a.getDeclaredFields();
        C35645f0.m144275o(declaredFields, "klass.declaredFields");
        return SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149353N1(SequencesKt___SequencesKt.m149388W0(C35340a0.m141351T5(declaredFields), ReflectJavaClass$fields$1.INSTANCE), ReflectJavaClass$fields$2.INSTANCE));
    }

    @Override // h60.InterfaceC33568g
    @NotNull
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public List<C36206f> mo135862s() {
        Class<?>[] declaredClasses = this.f134496a.getDeclaredClasses();
        C35645f0.m144275o(declaredClasses, "klass.declaredClasses");
        return SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149373S1(SequencesKt___SequencesKt.m149388W0(C35340a0.m141351T5(declaredClasses), new InterfaceC39210l<Class<?>, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass$innerClassNames$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(Class<?> cls) {
                String simpleName = cls.getSimpleName();
                C35645f0.m144275o(simpleName, "it.simpleName");
                return Boolean.valueOf(simpleName.length() == 0);
            }
        }), new InterfaceC39210l<Class<?>, C36206f>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass$innerClassNames$2
            @Override // q50.InterfaceC39210l
            @Nullable
            public final C36206f invoke(Class<?> cls) {
                String simpleName = cls.getSimpleName();
                if (!C36206f.m147336j(simpleName)) {
                    simpleName = null;
                }
                if (simpleName != null) {
                    return C36206f.m147335h(simpleName);
                }
                return null;
            }
        }));
    }

    @Override // h60.InterfaceC33568g
    @NotNull
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public List<C35946s> mo135863t() throws SecurityException {
        Method[] declaredMethods = this.f134496a.getDeclaredMethods();
        C35645f0.m144275o(declaredMethods, "klass.declaredMethods");
        return SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149353N1(SequencesKt___SequencesKt.m149360P0(C35340a0.m141351T5(declaredMethods), new InterfaceC39210l<Method, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass$methods$1
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
            @Override // q50.InterfaceC39210l
            @NotNull
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Boolean invoke(Method method) {
                boolean z11 = false;
                if (!method.isSynthetic()) {
                    if (this.this$0.mo135853I()) {
                        ReflectJavaClass reflectJavaClass = this.this$0;
                        C35645f0.m144275o(method, "method");
                        if (!reflectJavaClass.m145807V(method)) {
                            z11 = true;
                        }
                    }
                }
                return Boolean.valueOf(z11);
            }
        }), ReflectJavaClass$methods$2.INSTANCE));
    }

    @Override // h60.InterfaceC33568g
    @Nullable
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass mo135860o() {
        Class<?> declaringClass = this.f134496a.getDeclaringClass();
        if (declaringClass != null) {
            return new ReflectJavaClass(declaringClass);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.InterfaceC35934g, h60.InterfaceC33564d
    @Nullable
    /* renamed from: b */
    public C35931d mo135846b(C36203c fqName) {
        Annotation[] declaredAnnotations;
        C35645f0.m144276p(fqName, "fqName");
        AnnotatedElement annotatedElementMo145808k = mo145808k();
        if (annotatedElementMo145808k == null || (declaredAnnotations = annotatedElementMo145808k.getDeclaredAnnotations()) == null) {
            return null;
        }
        return C35935h.m145835a(declaredAnnotations, fqName);
    }

    @Override // h60.InterfaceC33568g
    @NotNull
    /* renamed from: d */
    public C36203c mo135856d() {
        C36203c c36203cM147292b = ReflectClassUtilKt.m145792a(this.f134496a).m147292b();
        C35645f0.m144275o(c36203cM147292b, "klass.classId.asSingleFqName()");
        return c36203cM147292b;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof ReflectJavaClass) && C35645f0.m144267g(this.f134496a, ((ReflectJavaClass) obj).f134496a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.InterfaceC35934g, h60.InterfaceC33564d
    @NotNull
    public List<C35931d> getAnnotations() {
        Annotation[] declaredAnnotations;
        List<C35931d> listM145836b;
        AnnotatedElement annotatedElementMo145808k = mo145808k();
        return (annotatedElementMo145808k == null || (declaredAnnotations = annotatedElementMo145808k.getDeclaredAnnotations()) == null || (listM145836b = C35935h.m145836b(declaredAnnotations)) == null) ? C35381h0.m142535J() : listM145836b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.InterfaceC35947t
    public int getModifiers() {
        return this.f134496a.getModifiers();
    }

    @Override // h60.InterfaceC33581t
    @NotNull
    public C36206f getName() {
        C36206f c36206fM147335h = C36206f.m147335h(this.f134496a.getSimpleName());
        C35645f0.m144275o(c36206fM147335h, "identifier(klass.simpleName)");
        return c36206fM147335h;
    }

    @Override // h60.InterfaceC33587z
    @NotNull
    public List<C35952y> getTypeParameters() {
        TypeVariable<Class<?>>[] typeParameters = this.f134496a.getTypeParameters();
        C35645f0.m144275o(typeParameters, "klass.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Class<?>> typeVariable : typeParameters) {
            arrayList.add(new C35952y(typeVariable));
        }
        return arrayList;
    }

    public int hashCode() {
        return this.f134496a.hashCode();
    }

    @Override // h60.InterfaceC33568g
    @NotNull
    /* renamed from: i */
    public Collection<InterfaceC33571j> mo135858i() {
        Class cls;
        cls = Object.class;
        if (C35645f0.m144267g(this.f134496a, cls)) {
            return C35381h0.m142535J();
        }
        C35675u0 c35675u0 = new C35675u0(2);
        Object genericSuperclass = this.f134496a.getGenericSuperclass();
        c35675u0.m144437a(genericSuperclass != null ? genericSuperclass : Object.class);
        Type[] genericInterfaces = this.f134496a.getGenericInterfaces();
        C35645f0.m144275o(genericInterfaces, "klass.genericInterfaces");
        c35675u0.m144438b(genericInterfaces);
        List listM142542Q = C35381h0.m142542Q(c35675u0.m144440d(new Type[c35675u0.m144439c()]));
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM142542Q, 10));
        Iterator it = listM142542Q.iterator();
        while (it.hasNext()) {
            arrayList.add(new C35939l((Type) it.next()));
        }
        return arrayList;
    }

    @Override // h60.InterfaceC33568g
    /* renamed from: m */
    public boolean mo135859m() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Boolean boolM145823f = C35929b.f134504a.m145823f(this.f134496a);
        if (boolM145823f != null) {
            return boolM145823f.booleanValue();
        }
        return false;
    }

    @Override // h60.InterfaceC33568g
    /* renamed from: p */
    public boolean mo135861p() {
        return this.f134496a.isAnnotation();
    }

    @NotNull
    public String toString() {
        return ReflectJavaClass.class.getName() + ": " + this.f134496a;
    }

    @Override // h60.InterfaceC33568g
    @NotNull
    /* renamed from: u */
    public Collection<InterfaceC33571j> mo135864u() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class<?>[] clsArrM145820c = C35929b.f134504a.m145820c(this.f134496a);
        if (clsArrM145820c == null) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(clsArrM145820c.length);
        for (Class<?> cls : clsArrM145820c) {
            arrayList.add(new C35939l(cls));
        }
        return arrayList;
    }

    /* renamed from: V */
    public final boolean m145807V(Method method) {
        String name = method.getName();
        if (C35645f0.m144267g(name, "values")) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            C35645f0.m144275o(parameterTypes, "method.parameterTypes");
            if (parameterTypes.length == 0) {
                return true;
            }
            return false;
        }
        if (!C35645f0.m144267g(name, "valueOf")) {
            return false;
        }
        return Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
    }

    @Override // h60.InterfaceC33580s
    @NotNull
    public AbstractC35865g1 getVisibility() {
        int modifiers = getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return C35862f1.h.f134227c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return C35862f1.e.f134224c;
        }
        if (Modifier.isProtected(modifiers)) {
            if (Modifier.isStatic(modifiers)) {
                return C3143a.c.f3775c;
            }
            return C3143a.b.f3774c;
        }
        return C3143a.a.f3773c;
    }

    @Override // h60.InterfaceC33580s
    public boolean isAbstract() {
        return Modifier.isAbstract(getModifiers());
    }

    @Override // h60.InterfaceC33580s
    public boolean isFinal() {
        return Modifier.isFinal(getModifiers());
    }

    @Override // h60.InterfaceC33580s
    public boolean isStatic() {
        return Modifier.isStatic(getModifiers());
    }
}
