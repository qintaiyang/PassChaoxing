package kotlin.reflect.jvm.internal;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.C35485h0;
import kotlin.C35487h2;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.InterfaceC35739j;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.full.IllegalPropertyDelegateAccessException;
import kotlin.reflect.jvm.C35741b;
import kotlin.reflect.jvm.internal.AbstractC36558k;
import kotlin.reflect.jvm.internal.C36564q;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.calls.C35782g;
import kotlin.reflect.jvm.internal.calls.InterfaceC35778c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35918n0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35922p0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35924q0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.load.java.C36000f;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.text.C36700v0;
import m60.AbstractC37673d;
import m60.C37678i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKPropertyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPropertyImpl.kt\nkotlin/reflect/jvm/internal/KPropertyImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class KPropertyImpl<V> extends KCallableImpl<V> implements InterfaceC36574n<V> {

    /* renamed from: l */
    @NotNull
    public static final C35766b f133875l = new C35766b(null);

    /* renamed from: m */
    @NotNull
    public static final Object f133876m = new Object();

    /* renamed from: f */
    @NotNull
    public final KDeclarationContainerImpl f133877f;

    /* renamed from: g */
    @NotNull
    public final String f133878g;

    /* renamed from: h */
    @NotNull
    public final String f133879h;

    /* renamed from: i */
    @Nullable
    public final Object f133880i;

    /* renamed from: j */
    @NotNull
    public final InterfaceC35477f0<Field> f133881j;

    /* renamed from: k */
    @NotNull
    public final C36564q.a<InterfaceC35920o0> f133882k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Getter<V> extends AbstractC35765a<V, V> implements InterfaceC36574n.c<V> {

        /* renamed from: h */
        public static final /* synthetic */ InterfaceC36574n<Object>[] f133883h = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Getter.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))};

        /* renamed from: f */
        @NotNull
        public final C36564q.a f133884f = C36564q.m149194d(new InterfaceC39199a<InterfaceC35922p0>(this) { // from class: kotlin.reflect.jvm.internal.KPropertyImpl$Getter$descriptor$2
            final /* synthetic */ KPropertyImpl.Getter<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            public final InterfaceC35922p0 invoke() {
                InterfaceC35922p0 getter = this.this$0.mo145015N().mo145049M().getGetter();
                return getter == null ? C36270c.m147989d(this.this$0.mo145015N().mo145049M(), InterfaceC35844e.f134204w0.m145396b()) : getter;
            }
        });

        /* renamed from: g */
        @NotNull
        public final InterfaceC35477f0 f133885g = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<InterfaceC35778c<?>>(this) { // from class: kotlin.reflect.jvm.internal.KPropertyImpl$Getter$caller$2
            final /* synthetic */ KPropertyImpl.Getter<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final InterfaceC35778c<?> invoke() {
                return C36561n.m149183b(this.this$0, true);
            }
        });

        @Override // kotlin.reflect.jvm.internal.KCallableImpl
        @NotNull
        /* renamed from: G */
        public InterfaceC35778c<?> mo144935G() {
            return (InterfaceC35778c) this.f133885g.getValue();
        }

        @Override // kotlin.reflect.jvm.internal.KPropertyImpl.AbstractC35765a
        @NotNull
        /* renamed from: O, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public InterfaceC35922p0 mo145049M() {
            T tM149198b = this.f133884f.m149198b(this, f133883h[0]);
            C35645f0.m144275o(tM149198b, "<get-descriptor>(...)");
            return (InterfaceC35922p0) tM149198b;
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof Getter) && C35645f0.m144267g(mo145015N(), ((Getter) obj).mo145015N());
        }

        @Override // kotlin.reflect.InterfaceC35724c
        @NotNull
        public String getName() {
            return "<get-" + mo145015N().getName() + C36700v0.f136562f;
        }

        @NotNull
        public String toString() {
            return "getter of " + mo145015N();
        }

        public int hashCode() {
            return mo145015N().hashCode();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Setter<V> extends AbstractC35765a<V, C35487h2> implements InterfaceC35739j.a<V> {

        /* renamed from: h */
        public static final /* synthetic */ InterfaceC36574n<Object>[] f133886h = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Setter.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"))};

        /* renamed from: f */
        @NotNull
        public final C36564q.a f133887f = C36564q.m149194d(new InterfaceC39199a<InterfaceC35924q0>(this) { // from class: kotlin.reflect.jvm.internal.KPropertyImpl$Setter$descriptor$2
            final /* synthetic */ KPropertyImpl.Setter<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            public final InterfaceC35924q0 invoke() {
                InterfaceC35924q0 setter = this.this$0.mo145015N().mo145049M().getSetter();
                if (setter != null) {
                    return setter;
                }
                InterfaceC35920o0 interfaceC35920o0Mo145049M = this.this$0.mo145015N().mo145049M();
                InterfaceC35844e.a aVar = InterfaceC35844e.f134204w0;
                return C36270c.m147990e(interfaceC35920o0Mo145049M, aVar.m145396b(), aVar.m145396b());
            }
        });

        /* renamed from: g */
        @NotNull
        public final InterfaceC35477f0 f133888g = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<InterfaceC35778c<?>>(this) { // from class: kotlin.reflect.jvm.internal.KPropertyImpl$Setter$caller$2
            final /* synthetic */ KPropertyImpl.Setter<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final InterfaceC35778c<?> invoke() {
                return C36561n.m149183b(this.this$0, false);
            }
        });

        @Override // kotlin.reflect.jvm.internal.KCallableImpl
        @NotNull
        /* renamed from: G */
        public InterfaceC35778c<?> mo144935G() {
            return (InterfaceC35778c) this.f133888g.getValue();
        }

        @Override // kotlin.reflect.jvm.internal.KPropertyImpl.AbstractC35765a
        @NotNull
        /* renamed from: O, reason: merged with bridge method [inline-methods] */
        public InterfaceC35924q0 mo145049M() {
            T tM149198b = this.f133887f.m149198b(this, f133886h[0]);
            C35645f0.m144275o(tM149198b, "<get-descriptor>(...)");
            return (InterfaceC35924q0) tM149198b;
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof Setter) && C35645f0.m144267g(mo145015N(), ((Setter) obj).mo145015N());
        }

        @Override // kotlin.reflect.InterfaceC35724c
        @NotNull
        public String getName() {
            return "<set-" + mo145015N().getName() + C36700v0.f136562f;
        }

        @NotNull
        public String toString() {
            return "setter of " + mo145015N();
        }

        public int hashCode() {
            return mo145015N().hashCode();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KPropertyImpl$b */
    public static final class C35766b {
        public /* synthetic */ C35766b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35766b() {
        }

        @NotNull
        /* renamed from: a */
        public final Object m145052a() {
            return KPropertyImpl.f133876m;
        }
    }

    public KPropertyImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, InterfaceC35920o0 interfaceC35920o0, Object obj) {
        this.f133877f = kDeclarationContainerImpl;
        this.f133878g = str;
        this.f133879h = str2;
        this.f133880i = obj;
        this.f133881j = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<Field>(this) { // from class: kotlin.reflect.jvm.internal.KPropertyImpl$_javaField$1
            final /* synthetic */ KPropertyImpl<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final Field invoke() {
                Class<?> enclosingClass;
                AbstractC36558k abstractC36558kM149207f = C36566s.f136292a.m149207f(this.this$0.mo145049M());
                if (!(abstractC36558kM149207f instanceof AbstractC36558k.c)) {
                    if (abstractC36558kM149207f instanceof AbstractC36558k.a) {
                        return ((AbstractC36558k.a) abstractC36558kM149207f).m149171b();
                    }
                    if ((abstractC36558kM149207f instanceof AbstractC36558k.b) || (abstractC36558kM149207f instanceof AbstractC36558k.d)) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC36558k.c cVar = (AbstractC36558k.c) abstractC36558kM149207f;
                InterfaceC35920o0 interfaceC35920o0M149174b = cVar.m149174b();
                AbstractC37673d.a aVarM154774d = C37678i.m154774d(C37678i.f138769a, cVar.m149177e(), cVar.m149176d(), cVar.m149179g(), false, 8, null);
                if (aVarM154774d == null) {
                    return null;
                }
                KCallableImpl kCallableImpl = this.this$0;
                if (C36000f.m146016e(interfaceC35920o0M149174b) || C37678i.m154775f(cVar.m149177e())) {
                    enclosingClass = kCallableImpl.mo144936H().mo144319c().getEnclosingClass();
                } else {
                    InterfaceC35911k interfaceC35911kMo468b = interfaceC35920o0M149174b.mo468b();
                    enclosingClass = interfaceC35911kMo468b instanceof InterfaceC35854d ? C36569v.m149229p((InterfaceC35854d) interfaceC35911kMo468b) : kCallableImpl.mo144936H().mo144319c();
                }
                if (enclosingClass == null) {
                    return null;
                }
                try {
                    return enclosingClass.getDeclaredField(aVarM154774d.mo154764c());
                } catch (NoSuchFieldException unused) {
                    return null;
                }
            }
        });
        C36564q.a<InterfaceC35920o0> aVarM149193c = C36564q.m149193c(interfaceC35920o0, new InterfaceC39199a<InterfaceC35920o0>(this) { // from class: kotlin.reflect.jvm.internal.KPropertyImpl$_descriptor$1
            final /* synthetic */ KPropertyImpl<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            public final InterfaceC35920o0 invoke() {
                return this.this$0.mo144936H().m144986H(this.this$0.getName(), this.this$0.m145048T());
            }
        });
        C35645f0.m144275o(aVarM149193c, "lazySoft(descriptorIniti…or(name, signature)\n    }");
        this.f133882k = aVarM149193c;
    }

    @NotNull
    /* renamed from: R */
    public abstract Getter<V> mo145035R();

    @Override // kotlin.reflect.InterfaceC35724c
    public boolean isSuspend() {
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KPropertyImpl$a */
    public static abstract class AbstractC35765a<PropertyType, ReturnType> extends KCallableImpl<ReturnType> implements InterfaceC35738i<ReturnType>, InterfaceC36574n.a<PropertyType> {
        @Override // kotlin.reflect.jvm.internal.KCallableImpl
        @Nullable
        /* renamed from: I */
        public InterfaceC35778c<?> mo144937I() {
            return null;
        }

        @NotNull
        /* renamed from: M */
        public abstract InterfaceC35918n0 mo145049M();

        @NotNull
        /* renamed from: N */
        public abstract KPropertyImpl<PropertyType> mo145015N();

        @Override // kotlin.reflect.jvm.internal.KCallableImpl
        @NotNull
        /* renamed from: H */
        public KDeclarationContainerImpl mo144936H() {
            return mo145015N().mo144936H();
        }

        @Override // kotlin.reflect.jvm.internal.KCallableImpl
        /* renamed from: L */
        public boolean mo144940L() {
            return mo145015N().mo144940L();
        }

        @Override // kotlin.reflect.InterfaceC35738i
        public boolean isExternal() {
            return mo145049M().isExternal();
        }

        @Override // kotlin.reflect.InterfaceC35738i
        public boolean isInfix() {
            return mo145049M().isInfix();
        }

        @Override // kotlin.reflect.InterfaceC35738i
        public boolean isInline() {
            return mo145049M().isInline();
        }

        @Override // kotlin.reflect.InterfaceC35738i
        public boolean isOperator() {
            return mo145049M().isOperator();
        }

        @Override // kotlin.reflect.InterfaceC35724c
        public boolean isSuspend() {
            return mo145049M().isSuspend();
        }
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @NotNull
    /* renamed from: H */
    public KDeclarationContainerImpl mo144936H() {
        return this.f133877f;
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* renamed from: L */
    public boolean mo144940L() {
        return !C35645f0.m144267g(this.f133880i, CallableReference.NO_RECEIVER);
    }

    @Nullable
    /* renamed from: O */
    public final Object m145044O() {
        return C35782g.m145098a(this.f133880i, mo145049M());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: P */
    public final Object m145045P(@Nullable Member member, @Nullable Object obj, @Nullable Object obj2) throws IllegalPropertyDelegateAccessException, SecurityException {
        try {
            Object obj3 = f133876m;
            if ((obj == obj3 || obj2 == obj3) && mo145049M().mo145383g0() == null) {
                throw new RuntimeException('\'' + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objM145044O = mo144940L() ? m145044O() : obj;
            if (objM145044O == obj3) {
                objM145044O = null;
            }
            if (!mo144940L()) {
                obj = obj2;
            }
            if (obj == obj3) {
                obj = null;
            }
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(C35741b.m144903a(this));
            }
            if (member == 0) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(objM145044O);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (objM145044O == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    C35645f0.m144275o(cls, "fieldOrMethod.parameterTypes[0]");
                    objM145044O = C36569v.m149220g(cls);
                }
                return method.invoke(null, objM145044O);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) member;
            if (obj == null) {
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                C35645f0.m144275o(cls2, "fieldOrMethod.parameterTypes[1]");
                obj = C36569v.m149220g(cls2);
            }
            return method2.invoke(null, objM145044O, obj);
        } catch (IllegalAccessException e11) {
            throw new IllegalPropertyDelegateAccessException(e11);
        }
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @NotNull
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public InterfaceC35920o0 mo145049M() {
        InterfaceC35920o0 interfaceC35920o0Invoke = this.f133882k.invoke();
        C35645f0.m144275o(interfaceC35920o0Invoke, "_descriptor()");
        return interfaceC35920o0Invoke;
    }

    @Nullable
    /* renamed from: S */
    public final Field m145047S() {
        return this.f133881j.getValue();
    }

    @NotNull
    /* renamed from: T */
    public final String m145048T() {
        return this.f133879h;
    }

    @Override // kotlin.reflect.InterfaceC35724c
    @NotNull
    public String getName() {
        return this.f133878g;
    }

    @NotNull
    public String toString() {
        return ReflectionObjectRenderer.f133901a.m145066g(mo145049M());
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @NotNull
    /* renamed from: G */
    public InterfaceC35778c<?> mo144935G() {
        return mo145035R().mo144935G();
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @Nullable
    /* renamed from: I */
    public InterfaceC35778c<?> mo144937I() {
        return mo145035R().mo144937I();
    }

    @Nullable
    /* renamed from: N */
    public final Member m145043N() {
        if (!mo145049M().mo145433Y()) {
            return null;
        }
        AbstractC36558k abstractC36558kM149207f = C36566s.f136292a.m149207f(mo145049M());
        if (abstractC36558kM149207f instanceof AbstractC36558k.c) {
            AbstractC36558k.c cVar = (AbstractC36558k.c) abstractC36558kM149207f;
            if (cVar.m149178f().hasDelegateMethod()) {
                JvmProtoBuf.JvmMethodSignature delegateMethod = cVar.m149178f().getDelegateMethod();
                if (!delegateMethod.hasName() || !delegateMethod.hasDesc()) {
                    return null;
                }
                return mo144936H().m144985G(cVar.m149176d().getString(delegateMethod.getName()), cVar.m149176d().getString(delegateMethod.getDesc()));
            }
        }
        return m145047S();
    }

    public boolean equals(@Nullable Object obj) {
        KPropertyImpl<?> kPropertyImplM149217d = C36569v.m149217d(obj);
        if (kPropertyImplM149217d == null || !C35645f0.m144267g(mo144936H(), kPropertyImplM149217d.mo144936H()) || !C35645f0.m144267g(getName(), kPropertyImplM149217d.getName()) || !C35645f0.m144267g(this.f133879h, kPropertyImplM149217d.f133879h) || !C35645f0.m144267g(this.f133880i, kPropertyImplM149217d.f133880i)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((mo144936H().hashCode() * 31) + getName().hashCode()) * 31) + this.f133879h.hashCode();
    }

    @Override // kotlin.reflect.InterfaceC36574n
    public boolean isConst() {
        return mo145049M().isConst();
    }

    @Override // kotlin.reflect.InterfaceC36574n
    public boolean isLateinit() {
        return mo145049M().mo145429C0();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KPropertyImpl(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        this(container, name, signature, null, obj);
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KPropertyImpl(@NotNull KDeclarationContainerImpl container, @NotNull InterfaceC35920o0 descriptor) {
        C35645f0.m144276p(container, "container");
        C35645f0.m144276p(descriptor, "descriptor");
        String strM147338b = descriptor.getName().m147338b();
        C35645f0.m144275o(strM147338b, "descriptor.name.asString()");
        this(container, strM147338b, C36566s.f136292a.m149207f(descriptor).mo149170a(), descriptor, CallableReference.NO_RECEIVER);
    }
}
