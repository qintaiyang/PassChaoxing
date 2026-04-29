package kotlin.reflect.jvm.internal;

import c50.C3132g;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.C35340a0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import m60.AbstractC37673d;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class JvmFunctionSignature {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nRuntimeTypeMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,283:1\n6442#2:284\n*S KotlinDebug\n*F\n+ 1 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor\n*L\n86#1:284\n*E\n"})
    public static final class FakeJavaAnnotationConstructor extends JvmFunctionSignature {

        /* renamed from: a */
        @NotNull
        public final Class<?> f133795a;

        /* renamed from: b */
        @NotNull
        public final List<Method> f133796b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor\n*L\n1#1,328:1\n86#2:329\n*E\n"})
        /* renamed from: kotlin.reflect.jvm.internal.JvmFunctionSignature$FakeJavaAnnotationConstructor$a */
        public static final class C35745a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return C3132g.m5184l(((Method) t11).getName(), ((Method) t12).getName());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FakeJavaAnnotationConstructor(@NotNull Class<?> jClass) throws SecurityException {
            super(null);
            C35645f0.m144276p(jClass, "jClass");
            this.f133795a = jClass;
            Method[] declaredMethods = jClass.getDeclaredMethods();
            C35645f0.m144275o(declaredMethods, "jClass.declaredMethods");
            this.f133796b = C35340a0.m141477Wv(declaredMethods, new C35745a());
        }

        @Override // kotlin.reflect.jvm.internal.JvmFunctionSignature
        @NotNull
        /* renamed from: a */
        public String mo144925a() {
            return C35411r0.m143370r3(this.f133796b, "", "<init>(", ")V", 0, null, new InterfaceC39210l<Method, CharSequence>() { // from class: kotlin.reflect.jvm.internal.JvmFunctionSignature$FakeJavaAnnotationConstructor$asString$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final CharSequence invoke(Method method) {
                    Class<?> returnType = method.getReturnType();
                    C35645f0.m144275o(returnType, "it.returnType");
                    return ReflectClassUtilKt.m145793b(returnType);
                }
            }, 24, null);
        }

        @NotNull
        /* renamed from: b */
        public final List<Method> m144926b() {
            return this.f133796b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class JavaConstructor extends JvmFunctionSignature {

        /* renamed from: a */
        @NotNull
        public final Constructor<?> f133797a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JavaConstructor(@NotNull Constructor<?> constructor) {
            super(null);
            C35645f0.m144276p(constructor, "constructor");
            this.f133797a = constructor;
        }

        @Override // kotlin.reflect.jvm.internal.JvmFunctionSignature
        @NotNull
        /* renamed from: a */
        public String mo144925a() {
            Class<?>[] parameterTypes = this.f133797a.getParameterTypes();
            C35645f0.m144275o(parameterTypes, "constructor.parameterTypes");
            return C35340a0.m142263vh(parameterTypes, "", "<init>(", ")V", 0, null, new InterfaceC39210l<Class<?>, CharSequence>() { // from class: kotlin.reflect.jvm.internal.JvmFunctionSignature$JavaConstructor$asString$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final CharSequence invoke(Class<?> it) {
                    C35645f0.m144275o(it, "it");
                    return ReflectClassUtilKt.m145793b(it);
                }
            }, 24, null);
        }

        @NotNull
        /* renamed from: b */
        public final Constructor<?> m144927b() {
            return this.f133797a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.JvmFunctionSignature$a */
    public static final class C35746a extends JvmFunctionSignature {

        /* renamed from: a */
        @NotNull
        public final Method f133798a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35746a(@NotNull Method method) {
            super(null);
            C35645f0.m144276p(method, "method");
            this.f133798a = method;
        }

        @Override // kotlin.reflect.jvm.internal.JvmFunctionSignature
        @NotNull
        /* renamed from: a */
        public String mo144925a() {
            return RuntimeTypeMapperKt.m145069b(this.f133798a);
        }

        @NotNull
        /* renamed from: b */
        public final Method m144928b() {
            return this.f133798a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.JvmFunctionSignature$b */
    public static final class C35747b extends JvmFunctionSignature {

        /* renamed from: a */
        @NotNull
        public final AbstractC37673d.b f133799a;

        /* renamed from: b */
        @NotNull
        public final String f133800b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35747b(@NotNull AbstractC37673d.b signature) {
            super(null);
            C35645f0.m144276p(signature, "signature");
            this.f133799a = signature;
            this.f133800b = signature.mo154762a();
        }

        @Override // kotlin.reflect.jvm.internal.JvmFunctionSignature
        @NotNull
        /* renamed from: a */
        public String mo144925a() {
            return this.f133800b;
        }

        @NotNull
        /* renamed from: b */
        public final String m144929b() {
            return this.f133799a.mo154763b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.JvmFunctionSignature$c */
    public static final class C35748c extends JvmFunctionSignature {

        /* renamed from: a */
        @NotNull
        public final AbstractC37673d.b f133801a;

        /* renamed from: b */
        @NotNull
        public final String f133802b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35748c(@NotNull AbstractC37673d.b signature) {
            super(null);
            C35645f0.m144276p(signature, "signature");
            this.f133801a = signature;
            this.f133802b = signature.mo154762a();
        }

        @Override // kotlin.reflect.jvm.internal.JvmFunctionSignature
        @NotNull
        /* renamed from: a */
        public String mo144925a() {
            return this.f133802b;
        }

        @NotNull
        /* renamed from: b */
        public final String m144930b() {
            return this.f133801a.mo154763b();
        }

        @NotNull
        /* renamed from: c */
        public final String m144931c() {
            return this.f133801a.mo154764c();
        }
    }

    public /* synthetic */ JvmFunctionSignature(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract String mo144925a();

    public JvmFunctionSignature() {
    }
}
