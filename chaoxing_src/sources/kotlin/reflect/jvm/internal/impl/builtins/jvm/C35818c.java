package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35795b;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36205e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.name.C36208h;
import kotlin.reflect.jvm.internal.impl.name.C36209i;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.C36668f0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJavaToKotlinClassMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaToKotlinClassMap.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n49#1,2:221\n49#1,2:223\n49#1,2:225\n49#1,2:227\n49#1,2:229\n49#1,2:231\n49#1,2:233\n49#1,2:235\n1#2:220\n*S KotlinDebug\n*F\n+ 1 JavaToKotlinClassMap.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMap\n*L\n54#1:221,2\n55#1:223,2\n56#1:225,2\n57#1:227,2\n58#1:229,2\n59#1:231,2\n60#1:233,2\n61#1:235,2\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35818c {

    /* renamed from: a */
    @NotNull
    public static final C35818c f134143a;

    /* renamed from: b */
    @NotNull
    public static final String f134144b;

    /* renamed from: c */
    @NotNull
    public static final String f134145c;

    /* renamed from: d */
    @NotNull
    public static final String f134146d;

    /* renamed from: e */
    @NotNull
    public static final String f134147e;

    /* renamed from: f */
    @NotNull
    public static final C36202b f134148f;

    /* renamed from: g */
    @NotNull
    public static final C36203c f134149g;

    /* renamed from: h */
    @NotNull
    public static final C36202b f134150h;

    /* renamed from: i */
    @NotNull
    public static final C36202b f134151i;

    /* renamed from: j */
    @NotNull
    public static final C36202b f134152j;

    /* renamed from: k */
    @NotNull
    public static final HashMap<C36204d, C36202b> f134153k;

    /* renamed from: l */
    @NotNull
    public static final HashMap<C36204d, C36202b> f134154l;

    /* renamed from: m */
    @NotNull
    public static final HashMap<C36204d, C36203c> f134155m;

    /* renamed from: n */
    @NotNull
    public static final HashMap<C36204d, C36203c> f134156n;

    /* renamed from: o */
    @NotNull
    public static final HashMap<C36202b, C36202b> f134157o;

    /* renamed from: p */
    @NotNull
    public static final HashMap<C36202b, C36202b> f134158p;

    /* renamed from: q */
    @NotNull
    public static final List<a> f134159q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.c$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public final C36202b f134160a;

        /* renamed from: b */
        @NotNull
        public final C36202b f134161b;

        /* renamed from: c */
        @NotNull
        public final C36202b f134162c;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C35645f0.m144267g(this.f134160a, aVar.f134160a) && C35645f0.m144267g(this.f134161b, aVar.f134161b) && C35645f0.m144267g(this.f134162c, aVar.f134162c);
        }

        public a(@NotNull C36202b javaClass, @NotNull C36202b kotlinReadOnly, @NotNull C36202b kotlinMutable) {
            C35645f0.m144276p(javaClass, "javaClass");
            C35645f0.m144276p(kotlinReadOnly, "kotlinReadOnly");
            C35645f0.m144276p(kotlinMutable, "kotlinMutable");
            this.f134160a = javaClass;
            this.f134161b = kotlinReadOnly;
            this.f134162c = kotlinMutable;
        }

        @NotNull
        /* renamed from: a */
        public final C36202b m145324a() {
            return this.f134160a;
        }

        @NotNull
        /* renamed from: b */
        public final C36202b m145325b() {
            return this.f134161b;
        }

        @NotNull
        /* renamed from: c */
        public final C36202b m145326c() {
            return this.f134162c;
        }

        @NotNull
        /* renamed from: d */
        public final C36202b m145327d() {
            return this.f134160a;
        }

        public int hashCode() {
            return (((this.f134160a.hashCode() * 31) + this.f134161b.hashCode()) * 31) + this.f134162c.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f134160a + ", kotlinReadOnly=" + this.f134161b + ", kotlinMutable=" + this.f134162c + ')';
        }
    }

    static {
        C35818c c35818c = new C35818c();
        f134143a = c35818c;
        StringBuilder sb2 = new StringBuilder();
        FunctionClassKind functionClassKind = FunctionClassKind.Function;
        sb2.append(functionClassKind.getPackageFqName().toString());
        sb2.append('.');
        sb2.append(functionClassKind.getClassNamePrefix());
        f134144b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        FunctionClassKind functionClassKind2 = FunctionClassKind.KFunction;
        sb3.append(functionClassKind2.getPackageFqName().toString());
        sb3.append('.');
        sb3.append(functionClassKind2.getClassNamePrefix());
        f134145c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        FunctionClassKind functionClassKind3 = FunctionClassKind.SuspendFunction;
        sb4.append(functionClassKind3.getPackageFqName().toString());
        sb4.append('.');
        sb4.append(functionClassKind3.getClassNamePrefix());
        f134146d = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        FunctionClassKind functionClassKind4 = FunctionClassKind.KSuspendFunction;
        sb5.append(functionClassKind4.getPackageFqName().toString());
        sb5.append('.');
        sb5.append(functionClassKind4.getClassNamePrefix());
        f134147e = sb5.toString();
        C36202b c36202bM147291m = C36202b.m147291m(new C36203c("kotlin.jvm.functions.FunctionN"));
        C35645f0.m144275o(c36202bM147291m, "topLevel(FqName(\"kotlin.jvm.functions.FunctionN\"))");
        f134148f = c36202bM147291m;
        C36203c c36203cM147292b = c36202bM147291m.m147292b();
        C35645f0.m144275o(c36203cM147292b, "FUNCTION_N_CLASS_ID.asSingleFqName()");
        f134149g = c36203cM147292b;
        C36209i c36209i = C36209i.f135353a;
        f134150h = c36209i.m147356k();
        f134151i = c36209i.m147355j();
        f134152j = c35818c.m145314g(Class.class);
        f134153k = new HashMap<>();
        f134154l = new HashMap<>();
        f134155m = new HashMap<>();
        f134156n = new HashMap<>();
        f134157o = new HashMap<>();
        f134158p = new HashMap<>();
        C36202b c36202bM147291m2 = C36202b.m147291m(C35803h.a.f134047U);
        C35645f0.m144275o(c36202bM147291m2, "topLevel(FqNames.iterable)");
        C36203c c36203c = C35803h.a.f134058c0;
        C36203c c36203cM147296h = c36202bM147291m2.m147296h();
        C36203c c36203cM147296h2 = c36202bM147291m2.m147296h();
        C35645f0.m144275o(c36203cM147296h2, "kotlinReadOnly.packageFqName");
        C36203c c36203cM147332g = C36205e.m147332g(c36203c, c36203cM147296h2);
        a aVar = new a(c35818c.m145314g(Iterable.class), c36202bM147291m2, new C36202b(c36203cM147296h, c36203cM147332g, false));
        C36202b c36202bM147291m3 = C36202b.m147291m(C35803h.a.f134046T);
        C35645f0.m144275o(c36202bM147291m3, "topLevel(FqNames.iterator)");
        C36203c c36203c2 = C35803h.a.f134056b0;
        C36203c c36203cM147296h3 = c36202bM147291m3.m147296h();
        C36203c c36203cM147296h4 = c36202bM147291m3.m147296h();
        C35645f0.m144275o(c36203cM147296h4, "kotlinReadOnly.packageFqName");
        a aVar2 = new a(c35818c.m145314g(Iterator.class), c36202bM147291m3, new C36202b(c36203cM147296h3, C36205e.m147332g(c36203c2, c36203cM147296h4), false));
        C36202b c36202bM147291m4 = C36202b.m147291m(C35803h.a.f134048V);
        C35645f0.m144275o(c36202bM147291m4, "topLevel(FqNames.collection)");
        C36203c c36203c3 = C35803h.a.f134060d0;
        C36203c c36203cM147296h5 = c36202bM147291m4.m147296h();
        C36203c c36203cM147296h6 = c36202bM147291m4.m147296h();
        C35645f0.m144275o(c36203cM147296h6, "kotlinReadOnly.packageFqName");
        a aVar3 = new a(c35818c.m145314g(Collection.class), c36202bM147291m4, new C36202b(c36203cM147296h5, C36205e.m147332g(c36203c3, c36203cM147296h6), false));
        C36202b c36202bM147291m5 = C36202b.m147291m(C35803h.a.f134049W);
        C35645f0.m144275o(c36202bM147291m5, "topLevel(FqNames.list)");
        C36203c c36203c4 = C35803h.a.f134062e0;
        C36203c c36203cM147296h7 = c36202bM147291m5.m147296h();
        C36203c c36203cM147296h8 = c36202bM147291m5.m147296h();
        C35645f0.m144275o(c36203cM147296h8, "kotlinReadOnly.packageFqName");
        a aVar4 = new a(c35818c.m145314g(List.class), c36202bM147291m5, new C36202b(c36203cM147296h7, C36205e.m147332g(c36203c4, c36203cM147296h8), false));
        C36202b c36202bM147291m6 = C36202b.m147291m(C35803h.a.f134051Y);
        C35645f0.m144275o(c36202bM147291m6, "topLevel(FqNames.set)");
        C36203c c36203c5 = C35803h.a.f134066g0;
        C36203c c36203cM147296h9 = c36202bM147291m6.m147296h();
        C36203c c36203cM147296h10 = c36202bM147291m6.m147296h();
        C35645f0.m144275o(c36203cM147296h10, "kotlinReadOnly.packageFqName");
        a aVar5 = new a(c35818c.m145314g(Set.class), c36202bM147291m6, new C36202b(c36203cM147296h9, C36205e.m147332g(c36203c5, c36203cM147296h10), false));
        C36202b c36202bM147291m7 = C36202b.m147291m(C35803h.a.f134050X);
        C35645f0.m144275o(c36202bM147291m7, "topLevel(FqNames.listIterator)");
        C36203c c36203c6 = C35803h.a.f134064f0;
        C36203c c36203cM147296h11 = c36202bM147291m7.m147296h();
        C36203c c36203cM147296h12 = c36202bM147291m7.m147296h();
        C35645f0.m144275o(c36203cM147296h12, "kotlinReadOnly.packageFqName");
        a aVar6 = new a(c35818c.m145314g(ListIterator.class), c36202bM147291m7, new C36202b(c36203cM147296h11, C36205e.m147332g(c36203c6, c36203cM147296h12), false));
        C36203c c36203c7 = C35803h.a.f134052Z;
        C36202b c36202bM147291m8 = C36202b.m147291m(c36203c7);
        C35645f0.m144275o(c36202bM147291m8, "topLevel(FqNames.map)");
        C36203c c36203c8 = C35803h.a.f134068h0;
        C36203c c36203cM147296h13 = c36202bM147291m8.m147296h();
        C36203c c36203cM147296h14 = c36202bM147291m8.m147296h();
        C35645f0.m144275o(c36203cM147296h14, "kotlinReadOnly.packageFqName");
        a aVar7 = new a(c35818c.m145314g(Map.class), c36202bM147291m8, new C36202b(c36203cM147296h13, C36205e.m147332g(c36203c8, c36203cM147296h14), false));
        C36202b c36202bM147294d = C36202b.m147291m(c36203c7).m147294d(C35803h.a.f134054a0.m147308g());
        C35645f0.m144275o(c36202bM147294d, "topLevel(FqNames.map).cr…mes.mapEntry.shortName())");
        C36203c c36203c9 = C35803h.a.f134070i0;
        C36203c c36203cM147296h15 = c36202bM147294d.m147296h();
        C36203c c36203cM147296h16 = c36202bM147294d.m147296h();
        C35645f0.m144275o(c36203cM147296h16, "kotlinReadOnly.packageFqName");
        List<a> listM142542Q = C35381h0.m142542Q(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, new a(c35818c.m145314g(Map.Entry.class), c36202bM147294d, new C36202b(c36203cM147296h15, C36205e.m147332g(c36203c9, c36203cM147296h16), false)));
        f134159q = listM142542Q;
        c35818c.m145313f(Object.class, C35803h.a.f134055b);
        c35818c.m145313f(String.class, C35803h.a.f134067h);
        c35818c.m145313f(CharSequence.class, C35803h.a.f134065g);
        c35818c.m145312e(Throwable.class, C35803h.a.f134093u);
        c35818c.m145313f(Cloneable.class, C35803h.a.f134059d);
        c35818c.m145313f(Number.class, C35803h.a.f134087r);
        c35818c.m145312e(Comparable.class, C35803h.a.f134095v);
        c35818c.m145313f(Enum.class, C35803h.a.f134089s);
        c35818c.m145312e(Annotation.class, C35803h.a.f134028G);
        Iterator<a> it = listM142542Q.iterator();
        while (it.hasNext()) {
            f134143a.m145311d(it.next());
        }
        for (JvmPrimitiveType jvmPrimitiveType : JvmPrimitiveType.values()) {
            C35818c c35818c2 = f134143a;
            C36202b c36202bM147291m9 = C36202b.m147291m(jvmPrimitiveType.getWrapperFqName());
            C35645f0.m144275o(c36202bM147291m9, "topLevel(jvmType.wrapperFqName)");
            PrimitiveType primitiveType = jvmPrimitiveType.getPrimitiveType();
            C35645f0.m144275o(primitiveType, "jvmType.primitiveType");
            C36202b c36202bM147291m10 = C36202b.m147291m(C35803h.m145249c(primitiveType));
            C35645f0.m144275o(c36202bM147291m10, "topLevel(StandardNames.g…e(jvmType.primitiveType))");
            c35818c2.m145308a(c36202bM147291m9, c36202bM147291m10);
        }
        for (C36202b c36202b : C35795b.f133963a.m145127a()) {
            C35818c c35818c3 = f134143a;
            C36202b c36202bM147291m11 = C36202b.m147291m(new C36203c("kotlin.jvm.internal." + c36202b.m147298j().m147338b() + "CompanionObject"));
            C35645f0.m144275o(c36202bM147291m11, "topLevel(FqName(\"kotlin.…g() + \"CompanionObject\"))");
            C36202b c36202bM147294d2 = c36202b.m147294d(C36208h.f135309d);
            C35645f0.m144275o(c36202bM147294d2, "classId.createNestedClas…AME_FOR_COMPANION_OBJECT)");
            c35818c3.m145308a(c36202bM147291m11, c36202bM147294d2);
        }
        for (int i11 = 0; i11 < 23; i11++) {
            C35818c c35818c4 = f134143a;
            C36202b c36202bM147291m12 = C36202b.m147291m(new C36203c("kotlin.jvm.functions.Function" + i11));
            C35645f0.m144275o(c36202bM147291m12, "topLevel(FqName(\"kotlin.…m.functions.Function$i\"))");
            c35818c4.m145308a(c36202bM147291m12, C35803h.m145247a(i11));
            c35818c4.m145310c(new C36203c(f134145c + i11), f134150h);
        }
        for (int i12 = 0; i12 < 22; i12++) {
            FunctionClassKind functionClassKind5 = FunctionClassKind.KSuspendFunction;
            f134143a.m145310c(new C36203c((functionClassKind5.getPackageFqName().toString() + '.' + functionClassKind5.getClassNamePrefix()) + i12), f134150h);
        }
        C35818c c35818c5 = f134143a;
        C36203c c36203cM147324l = C35803h.a.f134057c.m147324l();
        C35645f0.m144275o(c36203cM147324l, "nothing.toSafe()");
        c35818c5.m145310c(c36203cM147324l, c35818c5.m145314g(Void.class));
    }

    /* renamed from: b */
    public final void m145309b(C36202b c36202b, C36202b c36202b2) {
        HashMap<C36204d, C36202b> map = f134153k;
        C36204d c36204dM147311j = c36202b.m147292b().m147311j();
        C35645f0.m144275o(c36204dM147311j, "javaClassId.asSingleFqName().toUnsafe()");
        map.put(c36204dM147311j, c36202b2);
    }

    /* renamed from: c */
    public final void m145310c(C36203c c36203c, C36202b c36202b) {
        HashMap<C36204d, C36202b> map = f134154l;
        C36204d c36204dM147311j = c36203c.m147311j();
        C35645f0.m144275o(c36204dM147311j, "kotlinFqNameUnsafe.toUnsafe()");
        map.put(c36204dM147311j, c36202b);
    }

    @NotNull
    /* renamed from: h */
    public final C36203c m145315h() {
        return f134149g;
    }

    @NotNull
    /* renamed from: i */
    public final List<a> m145316i() {
        return f134159q;
    }

    /* renamed from: k */
    public final boolean m145318k(@Nullable C36204d c36204d) {
        return f134155m.containsKey(c36204d);
    }

    /* renamed from: l */
    public final boolean m145319l(@Nullable C36204d c36204d) {
        return f134156n.containsKey(c36204d);
    }

    @Nullable
    /* renamed from: m */
    public final C36202b m145320m(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        return f134153k.get(fqName.m147311j());
    }

    @Nullable
    /* renamed from: n */
    public final C36202b m145321n(@NotNull C36204d kotlinFqName) {
        C35645f0.m144276p(kotlinFqName, "kotlinFqName");
        return m145317j(kotlinFqName, f134144b) ? f134148f : m145317j(kotlinFqName, f134146d) ? f134148f : m145317j(kotlinFqName, f134145c) ? f134150h : m145317j(kotlinFqName, f134147e) ? f134150h : f134154l.get(kotlinFqName);
    }

    @Nullable
    /* renamed from: o */
    public final C36203c m145322o(@Nullable C36204d c36204d) {
        return f134155m.get(c36204d);
    }

    @Nullable
    /* renamed from: p */
    public final C36203c m145323p(@Nullable C36204d c36204d) {
        return f134156n.get(c36204d);
    }

    /* renamed from: a */
    public final void m145308a(C36202b c36202b, C36202b c36202b2) {
        m145309b(c36202b, c36202b2);
        C36203c c36203cM147292b = c36202b2.m147292b();
        C35645f0.m144275o(c36203cM147292b, "kotlinClassId.asSingleFqName()");
        m145310c(c36203cM147292b, c36202b);
    }

    /* renamed from: d */
    public final void m145311d(a aVar) {
        C36202b c36202bM145324a = aVar.m145324a();
        C36202b c36202bM145325b = aVar.m145325b();
        C36202b c36202bM145326c = aVar.m145326c();
        m145308a(c36202bM145324a, c36202bM145325b);
        C36203c c36203cM147292b = c36202bM145326c.m147292b();
        C35645f0.m144275o(c36203cM147292b, "mutableClassId.asSingleFqName()");
        m145310c(c36203cM147292b, c36202bM145324a);
        f134157o.put(c36202bM145326c, c36202bM145325b);
        f134158p.put(c36202bM145325b, c36202bM145326c);
        C36203c c36203cM147292b2 = c36202bM145325b.m147292b();
        C35645f0.m144275o(c36203cM147292b2, "readOnlyClassId.asSingleFqName()");
        C36203c c36203cM147292b3 = c36202bM145326c.m147292b();
        C35645f0.m144275o(c36203cM147292b3, "mutableClassId.asSingleFqName()");
        HashMap<C36204d, C36203c> map = f134155m;
        C36204d c36204dM147311j = c36202bM145326c.m147292b().m147311j();
        C35645f0.m144275o(c36204dM147311j, "mutableClassId.asSingleFqName().toUnsafe()");
        map.put(c36204dM147311j, c36203cM147292b2);
        HashMap<C36204d, C36203c> map2 = f134156n;
        C36204d c36204dM147311j2 = c36203cM147292b2.m147311j();
        C35645f0.m144275o(c36204dM147311j2, "readOnlyFqName.toUnsafe()");
        map2.put(c36204dM147311j2, c36203cM147292b3);
    }

    /* renamed from: e */
    public final void m145312e(Class<?> cls, C36203c c36203c) {
        C36202b c36202bM145314g = m145314g(cls);
        C36202b c36202bM147291m = C36202b.m147291m(c36203c);
        C35645f0.m144275o(c36202bM147291m, "topLevel(kotlinFqName)");
        m145308a(c36202bM145314g, c36202bM147291m);
    }

    /* renamed from: f */
    public final void m145313f(Class<?> cls, C36204d c36204d) {
        C36203c c36203cM147324l = c36204d.m147324l();
        C35645f0.m144275o(c36203cM147324l, "kotlinFqName.toSafe()");
        m145312e(cls, c36203cM147324l);
    }

    /* renamed from: g */
    public final C36202b m145314g(Class<?> cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            C36202b c36202bM147291m = C36202b.m147291m(new C36203c(cls.getCanonicalName()));
            C35645f0.m144275o(c36202bM147291m, "topLevel(FqName(clazz.canonicalName))");
            return c36202bM147291m;
        }
        C36202b c36202bM147294d = m145314g(declaringClass).m147294d(C36206f.m147335h(cls.getSimpleName()));
        C35645f0.m144275o(c36202bM147294d, "classId(outer).createNes…tifier(clazz.simpleName))");
        return c36202bM147294d;
    }

    /* renamed from: j */
    public final boolean m145317j(C36204d c36204d, String str) {
        Integer numM149843p1;
        String strM147314b = c36204d.m147314b();
        C35645f0.m144275o(strM147314b, "kotlinFqName.asString()");
        String strM150112K5 = C36680l0.m150112K5(strM147314b, str, "");
        if (strM150112K5.length() <= 0 || C36680l0.m150082A5(strM150112K5, '0', false, 2, null) || (numM149843p1 = C36668f0.m149843p1(strM150112K5)) == null || numM149843p1.intValue() < 23) {
            return false;
        }
        return true;
    }
}
