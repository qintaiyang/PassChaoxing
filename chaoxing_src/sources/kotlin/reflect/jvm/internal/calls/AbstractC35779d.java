package kotlin.reflect.jvm.internal.calls;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.C35487h2;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35675u0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.calls.InterfaceC35778c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n1#2:251\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.calls.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35779d<M extends Member> implements InterfaceC35778c<M> {

    /* renamed from: e */
    @NotNull
    public static final d f133917e = new d(null);

    /* renamed from: a */
    @NotNull
    public final M f133918a;

    /* renamed from: b */
    @NotNull
    public final Type f133919b;

    /* renamed from: c */
    @Nullable
    public final Class<?> f133920c;

    /* renamed from: d */
    @NotNull
    public final List<Type> f133921d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,250:1\n247#2:251\n26#3:252\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor\n*L\n76#1:251\n76#1:252\n*E\n"})
    @NBSInstrumented
    /* renamed from: kotlin.reflect.jvm.internal.calls.d$a */
    public static final class a extends AbstractC35779d<Constructor<?>> implements InterfaceC35777b {

        /* renamed from: f */
        @Nullable
        public final Object f133922f;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@NotNull Constructor<?> constructor, @Nullable Object obj) {
            C35645f0.m144276p(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            C35645f0.m144275o(declaringClass, "constructor.declaringClass");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            C35645f0.m144275o(genericParameterTypes, "constructor.genericParameterTypes");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 2 ? new Type[0] : C35407q.m143033l1(genericParameterTypes, 1, genericParameterTypes.length - 1)), null);
            this.f133922f = obj;
        }

        @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
        @Nullable
        public Object call(@NotNull Object[] args) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C35645f0.m144276p(args, "args");
            mo145090c(args);
            Constructor<?> constructorMo145075b = mo145075b();
            C35675u0 c35675u0 = new C35675u0(3);
            c35675u0.m144437a(this.f133922f);
            c35675u0.m144438b(args);
            c35675u0.m144437a(null);
            Object objNewInstance = constructorMo145075b.newInstance(c35675u0.m144440d(new Object[c35675u0.m144439c()]));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objNewInstance;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenConstructor\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,250:1\n243#2:251\n26#3:252\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenConstructor\n*L\n62#1:251\n62#1:252\n*E\n"})
    @NBSInstrumented
    /* renamed from: kotlin.reflect.jvm.internal.calls.d$b */
    public static final class b extends AbstractC35779d<Constructor<?>> {
        /* JADX WARN: Illegal instructions before constructor call */
        public b(@NotNull Constructor<?> constructor) {
            C35645f0.m144276p(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            C35645f0.m144275o(declaringClass, "constructor.declaringClass");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            C35645f0.m144275o(genericParameterTypes, "constructor.genericParameterTypes");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : C35407q.m143033l1(genericParameterTypes, 0, genericParameterTypes.length - 1)), null);
        }

        @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
        @Nullable
        public Object call(@NotNull Object[] args) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C35645f0.m144276p(args, "args");
            mo145090c(args);
            Constructor<?> constructorMo145075b = mo145075b();
            C35675u0 c35675u0 = new C35675u0(2);
            c35675u0.m144438b(args);
            c35675u0.m144437a(null);
            Object objNewInstance = constructorMo145075b.newInstance(c35675u0.m144440d(new Object[c35675u0.m144439c()]));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objNewInstance;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: kotlin.reflect.jvm.internal.calls.d$c */
    public static final class c extends AbstractC35779d<Constructor<?>> implements InterfaceC35777b {

        /* renamed from: f */
        @Nullable
        public final Object f133923f;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@NotNull Constructor<?> constructor, @Nullable Object obj) {
            C35645f0.m144276p(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            C35645f0.m144275o(declaringClass, "constructor.declaringClass");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            C35645f0.m144275o(genericParameterTypes, "constructor.genericParameterTypes");
            super(constructor, declaringClass, null, genericParameterTypes, null);
            this.f133923f = obj;
        }

        @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
        @Nullable
        public Object call(@NotNull Object[] args) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C35645f0.m144276p(args, "args");
            mo145090c(args);
            Constructor<?> constructorMo145075b = mo145075b();
            C35675u0 c35675u0 = new C35675u0(2);
            c35675u0.m144437a(this.f133923f);
            c35675u0.m144438b(args);
            Object objNewInstance = constructorMo145075b.newInstance(c35675u0.m144440d(new Object[c35675u0.m144439c()]));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objNewInstance;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,250:1\n26#2:251\n26#2:252\n26#2:253\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n239#1:251\n243#1:252\n247#1:253\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.calls.d$d */
    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: kotlin.reflect.jvm.internal.calls.d$e */
    public static final class e extends AbstractC35779d<Constructor<?>> {
        /* JADX WARN: Illegal instructions before constructor call */
        public e(@NotNull Constructor<?> constructor) {
            C35645f0.m144276p(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            C35645f0.m144275o(declaringClass, "constructor.declaringClass");
            Class<?> declaringClass2 = constructor.getDeclaringClass();
            Class<?> declaringClass3 = declaringClass2.getDeclaringClass();
            Class<?> cls = (declaringClass3 == null || Modifier.isStatic(declaringClass2.getModifiers())) ? null : declaringClass3;
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            C35645f0.m144275o(genericParameterTypes, "constructor.genericParameterTypes");
            super(constructor, declaringClass, cls, genericParameterTypes, null);
        }

        @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
        @Nullable
        public Object call(@NotNull Object[] args) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C35645f0.m144276p(args, "args");
            mo145090c(args);
            Object objNewInstance = mo145075b().newInstance(Arrays.copyOf(args, args.length));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objNewInstance;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,250:1\n26#2:251\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter\n*L\n157#1:251\n*E\n"})
    @NBSInstrumented
    /* renamed from: kotlin.reflect.jvm.internal.calls.d$f */
    public static abstract class f extends AbstractC35779d<Field> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$f$a */
        public static final class a extends f implements InterfaceC35777b {

            /* renamed from: f */
            @Nullable
            public final Object f133924f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Field field, @Nullable Object obj) {
                super(field, false, null);
                C35645f0.m144276p(field, "field");
                this.f133924f = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.AbstractC35779d.f, kotlin.reflect.jvm.internal.calls.InterfaceC35778c
            @Nullable
            public Object call(@NotNull Object[] args) throws IllegalAccessException, IllegalArgumentException {
                NBSRunnableInstrumentation.preRunMethod(this);
                C35645f0.m144276p(args, "args");
                mo145090c(args);
                Object obj = mo145075b().get(this.f133924f);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return obj;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$f$b */
        public static final class b extends f implements InterfaceC35777b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull Field field) {
                super(field, false, null);
                C35645f0.m144276p(field, "field");
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$f$c */
        public static final class c extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull Field field) {
                super(field, true, null);
                C35645f0.m144276p(field, "field");
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$f$d */
        public static final class d extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull Field field) {
                super(field, true, null);
                C35645f0.m144276p(field, "field");
            }

            @Override // kotlin.reflect.jvm.internal.calls.AbstractC35779d
            /* renamed from: c */
            public void mo145090c(@NotNull Object[] args) {
                C35645f0.m144276p(args, "args");
                super.mo145090c(args);
                m145091d(C35340a0.m142290wc(args));
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$f$e */
        public static final class e extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull Field field) {
                super(field, false, null);
                C35645f0.m144276p(field, "field");
            }
        }

        public /* synthetic */ f(Field field, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z11);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public f(Field field, boolean z11) {
            Type genericType = field.getGenericType();
            C35645f0.m144275o(genericType, "field.genericType");
            super(field, genericType, z11 ? field.getDeclaringClass() : null, new Type[0], null);
        }

        @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
        @Nullable
        public Object call(@NotNull Object[] args) throws IllegalAccessException, IllegalArgumentException {
            Object objM141590ac;
            NBSRunnableInstrumentation.preRunMethod(this);
            C35645f0.m144276p(args, "args");
            mo145090c(args);
            Field fieldMo145075b = mo145075b();
            if (m145092e() != null) {
                objM141590ac = C35340a0.m141590ac(args);
            } else {
                objM141590ac = null;
            }
            Object obj = fieldMo145075b.get(objM141590ac);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return obj;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: kotlin.reflect.jvm.internal.calls.d$g */
    public static abstract class g extends AbstractC35779d<Field> {

        /* renamed from: f */
        public final boolean f133925f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$g$a */
        public static final class a extends g implements InterfaceC35777b {

            /* renamed from: g */
            @Nullable
            public final Object f133926g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Field field, boolean z11, @Nullable Object obj) {
                super(field, z11, false, null);
                C35645f0.m144276p(field, "field");
                this.f133926g = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.AbstractC35779d.g, kotlin.reflect.jvm.internal.calls.InterfaceC35778c
            @NotNull
            public Object call(@NotNull Object[] args) throws IllegalAccessException, IllegalArgumentException {
                NBSRunnableInstrumentation.preRunMethod(this);
                C35645f0.m144276p(args, "args");
                mo145090c(args);
                mo145075b().set(this.f133926g, C35340a0.m141590ac(args));
                C35487h2 c35487h2 = C35487h2.f133515a;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return c35487h2;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$g$b */
        public static final class b extends g implements InterfaceC35777b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull Field field, boolean z11) {
                super(field, z11, false, null);
                C35645f0.m144276p(field, "field");
            }

            @Override // kotlin.reflect.jvm.internal.calls.AbstractC35779d.g, kotlin.reflect.jvm.internal.calls.InterfaceC35778c
            @NotNull
            public Object call(@NotNull Object[] args) throws IllegalAccessException, IllegalArgumentException {
                NBSRunnableInstrumentation.preRunMethod(this);
                C35645f0.m144276p(args, "args");
                mo145090c(args);
                mo145075b().set(null, C35340a0.m141076Kh(args));
                C35487h2 c35487h2 = C35487h2.f133515a;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return c35487h2;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$g$c */
        public static final class c extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull Field field, boolean z11) {
                super(field, z11, true, null);
                C35645f0.m144276p(field, "field");
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$g$d */
        public static final class d extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull Field field, boolean z11) {
                super(field, z11, true, null);
                C35645f0.m144276p(field, "field");
            }

            @Override // kotlin.reflect.jvm.internal.calls.AbstractC35779d.g, kotlin.reflect.jvm.internal.calls.AbstractC35779d
            /* renamed from: c */
            public void mo145090c(@NotNull Object[] args) {
                C35645f0.m144276p(args, "args");
                super.mo145090c(args);
                m145091d(C35340a0.m142290wc(args));
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$g$e */
        public static final class e extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull Field field, boolean z11) {
                super(field, z11, false, null);
                C35645f0.m144276p(field, "field");
            }
        }

        public /* synthetic */ g(Field field, boolean z11, boolean z12, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z11, z12);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public g(Field field, boolean z11, boolean z12) {
            Class TYPE = Void.TYPE;
            C35645f0.m144275o(TYPE, "TYPE");
            Class<?> declaringClass = z12 ? field.getDeclaringClass() : null;
            Type genericType = field.getGenericType();
            C35645f0.m144275o(genericType, "field.genericType");
            super(field, TYPE, declaringClass, new Type[]{genericType}, null);
            this.f133925f = z11;
        }

        @Override // kotlin.reflect.jvm.internal.calls.AbstractC35779d
        /* renamed from: c */
        public void mo145090c(@NotNull Object[] args) {
            C35645f0.m144276p(args, "args");
            super.mo145090c(args);
            if (this.f133925f && C35340a0.m141076Kh(args) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }

        @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
        @Nullable
        public Object call(@NotNull Object[] args) throws IllegalAccessException, IllegalArgumentException {
            Object objM141590ac;
            NBSRunnableInstrumentation.preRunMethod(this);
            C35645f0.m144276p(args, "args");
            mo145090c(args);
            Field fieldMo145075b = mo145075b();
            if (m145092e() != null) {
                objM141590ac = C35340a0.m141590ac(args);
            } else {
                objM141590ac = null;
            }
            fieldMo145075b.set(objM141590ac, C35340a0.m141076Kh(args));
            C35487h2 c35487h2 = C35487h2.f133515a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c35487h2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.calls.d$h */
    public static abstract class h extends AbstractC35779d<Method> {

        /* renamed from: f */
        public final boolean f133927f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$h$a */
        public static final class a extends h implements InterfaceC35777b {

            /* renamed from: g */
            @Nullable
            public final Object f133928g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Method method, @Nullable Object obj) {
                super(method, false, null, 4, null);
                C35645f0.m144276p(method, "method");
                this.f133928g = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
            @Nullable
            public Object call(@NotNull Object[] args) {
                NBSRunnableInstrumentation.preRunMethod(this);
                C35645f0.m144276p(args, "args");
                mo145090c(args);
                Object objM145093f = m145093f(this.f133928g, args);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return objM145093f;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$h$b */
        public static final class b extends h implements InterfaceC35777b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull Method method) {
                super(method, false, null, 4, null);
                C35645f0.m144276p(method, "method");
            }

            @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
            @Nullable
            public Object call(@NotNull Object[] args) {
                NBSRunnableInstrumentation.preRunMethod(this);
                C35645f0.m144276p(args, "args");
                mo145090c(args);
                Object objM145093f = m145093f(null, args);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return objM145093f;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,250:1\n239#2:251\n26#3:252\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic\n*L\n126#1:251\n126#1:252\n*E\n"})
        @NBSInstrumented
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$h$c */
        public static final class c extends h implements InterfaceC35777b {

            /* renamed from: g */
            @Nullable
            public final Object f133929g;

            /* JADX WARN: Illegal instructions before constructor call */
            public c(@NotNull Method method, @Nullable Object obj) {
                C35645f0.m144276p(method, "method");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                C35645f0.m144275o(genericParameterTypes, "method.genericParameterTypes");
                super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : C35407q.m143033l1(genericParameterTypes, 1, genericParameterTypes.length)), null);
                this.f133929g = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
            @Nullable
            public Object call(@NotNull Object[] args) {
                NBSRunnableInstrumentation.preRunMethod(this);
                C35645f0.m144276p(args, "args");
                mo145090c(args);
                C35675u0 c35675u0 = new C35675u0(2);
                c35675u0.m144437a(this.f133929g);
                c35675u0.m144438b(args);
                Object objM145093f = m145093f(null, c35675u0.m144440d(new Object[c35675u0.m144439c()]));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return objM145093f;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,250:1\n239#2:251\n26#3:252\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance\n*L\n113#1:251\n113#1:252\n*E\n"})
        @NBSInstrumented
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$h$d */
        public static final class d extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull Method method) {
                super(method, false, null, 6, null);
                C35645f0.m144276p(method, "method");
            }

            @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
            @Nullable
            public Object call(@NotNull Object[] args) {
                Object[] objArrM143033l1;
                NBSRunnableInstrumentation.preRunMethod(this);
                C35645f0.m144276p(args, "args");
                mo145090c(args);
                Object obj = args[0];
                if (args.length <= 1) {
                    objArrM143033l1 = new Object[0];
                } else {
                    objArrM143033l1 = C35407q.m143033l1(args, 1, args.length);
                }
                Object objM145093f = m145093f(obj, objArrM143033l1);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return objM145093f;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,250:1\n239#2:251\n26#3:252\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject\n*L\n121#1:251\n121#1:252\n*E\n"})
        @NBSInstrumented
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$h$e */
        public static final class e extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull Method method) {
                super(method, true, null, 4, null);
                C35645f0.m144276p(method, "method");
            }

            @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
            @Nullable
            public Object call(@NotNull Object[] args) {
                Object[] objArrM143033l1;
                NBSRunnableInstrumentation.preRunMethod(this);
                C35645f0.m144276p(args, "args");
                mo145090c(args);
                m145091d(C35340a0.m142290wc(args));
                if (args.length <= 1) {
                    objArrM143033l1 = new Object[0];
                } else {
                    objArrM143033l1 = C35407q.m143033l1(args, 1, args.length);
                }
                Object objM145093f = m145093f(null, objArrM143033l1);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return objM145093f;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: kotlin.reflect.jvm.internal.calls.d$h$f */
        public static final class f extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(@NotNull Method method) {
                super(method, false, null, 6, null);
                C35645f0.m144276p(method, "method");
            }

            @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
            @Nullable
            public Object call(@NotNull Object[] args) {
                NBSRunnableInstrumentation.preRunMethod(this);
                C35645f0.m144276p(args, "args");
                mo145090c(args);
                Object objM145093f = m145093f(null, args);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return objM145093f;
            }
        }

        public /* synthetic */ h(Method method, boolean z11, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(method, z11, typeArr);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ h(Method method, boolean z11, Type[] typeArr, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            z11 = (i11 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z11;
            if ((i11 & 4) != 0) {
                typeArr = method.getGenericParameterTypes();
                C35645f0.m144275o(typeArr, "method.genericParameterTypes");
            }
            this(method, z11, typeArr, null);
        }

        @Nullable
        /* renamed from: f */
        public final Object m145093f(@Nullable Object obj, @NotNull Object[] args) {
            C35645f0.m144276p(args, "args");
            return this.f133927f ? C35487h2.f133515a : mo145075b().invoke(obj, Arrays.copyOf(args, args.length));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public h(Method method, boolean z11, Type[] typeArr) {
            Type genericReturnType = method.getGenericReturnType();
            C35645f0.m144275o(genericReturnType, "method.genericReturnType");
            super(method, genericReturnType, z11 ? method.getDeclaringClass() : null, typeArr, null);
            this.f133927f = C35645f0.m144267g(getReturnType(), Void.TYPE);
        }
    }

    public /* synthetic */ AbstractC35779d(Member member, Type type, Class cls, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(member, type, cls, typeArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC35779d(M m11, Type type, Class<?> cls, Type[] typeArr) {
        List<Type> listM141414Uy;
        this.f133918a = m11;
        this.f133919b = type;
        this.f133920c = cls;
        if (cls != null) {
            C35675u0 c35675u0 = new C35675u0(2);
            c35675u0.m144437a(cls);
            c35675u0.m144438b(typeArr);
            listM141414Uy = C35381h0.m142542Q(c35675u0.m144440d(new Type[c35675u0.m144439c()]));
            listM141414Uy = listM141414Uy == null ? C35340a0.m141414Uy(typeArr) : listM141414Uy;
        }
        this.f133921d = listM141414Uy;
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @NotNull
    /* renamed from: a */
    public List<Type> mo145074a() {
        return this.f133921d;
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @NotNull
    /* renamed from: b */
    public final M mo145075b() {
        return this.f133918a;
    }

    /* renamed from: d */
    public final void m145091d(@Nullable Object obj) {
        if (obj == null || !this.f133918a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Nullable
    /* renamed from: e */
    public final Class<?> m145092e() {
        return this.f133920c;
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @NotNull
    public final Type getReturnType() {
        return this.f133919b;
    }

    /* renamed from: c */
    public void mo145090c(@NotNull Object[] objArr) {
        InterfaceC35778c.a.m145089a(this, objArr);
    }
}
