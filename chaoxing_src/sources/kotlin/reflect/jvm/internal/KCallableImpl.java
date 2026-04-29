package kotlin.reflect.jvm.internal;

import c50.C3132g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.collections.C35340a0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35393l0;
import kotlin.collections.C35411r0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.InterfaceC36579s;
import kotlin.reflect.KParameter;
import kotlin.reflect.KVisibility;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.C35743d;
import kotlin.reflect.jvm.C35744e;
import kotlin.reflect.jvm.internal.C36564q;
import kotlin.reflect.jvm.internal.calls.InterfaceC35778c;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35914l0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35992a;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKCallableImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KCallableImpl.kt\nkotlin/reflect/jvm/internal/KCallableImpl\n+ 2 util.kt\nkotlin/reflect/jvm/internal/UtilKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,243:1\n224#2,5:244\n224#2,2:249\n226#2,3:252\n224#2,5:255\n224#2,5:260\n224#2,2:269\n226#2,3:273\n26#3:251\n1549#4:265\n1620#4,3:266\n37#5,2:271\n*S KotlinDebug\n*F\n+ 1 KCallableImpl.kt\nkotlin/reflect/jvm/internal/KCallableImpl\n*L\n106#1:244,5\n148#1:249,2\n148#1:252,3\n187#1:255,5\n195#1:260,5\n215#1:269,2\n215#1:273,3\n149#1:251\n201#1:265\n201#1:266,3\n216#1:271,2\n*E\n"})
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class KCallableImpl<R> implements InterfaceC35724c<R>, InterfaceC36562o {

    /* renamed from: a */
    @NotNull
    public final C36564q.a<List<Annotation>> f133803a;

    /* renamed from: b */
    @NotNull
    public final C36564q.a<ArrayList<KParameter>> f133804b;

    /* renamed from: c */
    @NotNull
    public final C36564q.a<KTypeImpl> f133805c;

    /* renamed from: d */
    @NotNull
    public final C36564q.a<List<KTypeParameterImpl>> f133806d;

    /* renamed from: e */
    @NotNull
    public final C36564q.a<Object[]> f133807e;

    @NotNull
    /* renamed from: G */
    public abstract InterfaceC35778c<?> mo144935G();

    @NotNull
    /* renamed from: H */
    public abstract KDeclarationContainerImpl mo144936H();

    @Nullable
    /* renamed from: I */
    public abstract InterfaceC35778c<?> mo144937I();

    @NotNull
    /* renamed from: J */
    public abstract CallableMemberDescriptor mo145049M();

    /* renamed from: L */
    public abstract boolean mo144940L();

    /* renamed from: F */
    public final Object[] m144934F() {
        return (Object[]) this.f133807e.invoke().clone();
    }

    @Override // kotlin.reflect.InterfaceC35724c
    public R callBy(@NotNull Map<KParameter, ? extends Object> args) {
        C35645f0.m144276p(args, "args");
        return m144939K() ? m144941q(args) : m144942t(args, null);
    }

    @Override // kotlin.reflect.InterfaceC35723b
    @NotNull
    public List<Annotation> getAnnotations() {
        List<Annotation> listInvoke = this.f133803a.invoke();
        C35645f0.m144275o(listInvoke, "_annotations()");
        return listInvoke;
    }

    @Override // kotlin.reflect.InterfaceC35724c
    @NotNull
    public List<KParameter> getParameters() {
        ArrayList<KParameter> arrayListInvoke = this.f133804b.invoke();
        C35645f0.m144275o(arrayListInvoke, "_parameters()");
        return arrayListInvoke;
    }

    @Override // kotlin.reflect.InterfaceC35724c
    @NotNull
    public InterfaceC36578r getReturnType() {
        KTypeImpl kTypeImplInvoke = this.f133805c.invoke();
        C35645f0.m144275o(kTypeImplInvoke, "_returnType()");
        return kTypeImplInvoke;
    }

    @Override // kotlin.reflect.InterfaceC35724c
    @NotNull
    public List<InterfaceC36579s> getTypeParameters() {
        List<KTypeParameterImpl> listInvoke = this.f133806d.invoke();
        C35645f0.m144275o(listInvoke, "_typeParameters()");
        return listInvoke;
    }

    /* renamed from: t */
    public final R m144942t(@NotNull Map<KParameter, ? extends Object> args, @Nullable InterfaceC35446e<?> interfaceC35446e) throws IllegalCallableAccessException {
        C35645f0.m144276p(args, "args");
        List<KParameter> parameters = getParameters();
        boolean z11 = false;
        if (parameters.isEmpty()) {
            try {
                return (R) mo144935G().call(isSuspend() ? new InterfaceC35446e[]{interfaceC35446e} : new InterfaceC35446e[0]);
            } catch (IllegalAccessException e11) {
                throw new IllegalCallableAccessException(e11);
            }
        }
        int size = parameters.size() + (isSuspend() ? 1 : 0);
        Object[] objArrM144934F = m144934F();
        if (isSuspend()) {
            objArrM144934F[parameters.size()] = interfaceC35446e;
        }
        int i11 = 0;
        for (KParameter kParameter : parameters) {
            if (args.containsKey(kParameter)) {
                objArrM144934F[kParameter.getIndex()] = args.get(kParameter);
            } else if (kParameter.mo144781o()) {
                int i12 = (i11 / 32) + size;
                Object obj = objArrM144934F[i12];
                C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlin.Int");
                objArrM144934F[i12] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i11 % 32)));
                z11 = true;
            } else if (!kParameter.mo144779a()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
            }
            if (kParameter.mo144780h() == KParameter.Kind.VALUE) {
                i11++;
            }
        }
        if (!z11) {
            try {
                InterfaceC35778c<?> interfaceC35778cMo144935G = mo144935G();
                Object[] objArrCopyOf = Arrays.copyOf(objArrM144934F, size);
                C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
                return (R) interfaceC35778cMo144935G.call(objArrCopyOf);
            } catch (IllegalAccessException e12) {
                throw new IllegalCallableAccessException(e12);
            }
        }
        InterfaceC35778c<?> interfaceC35778cMo144937I = mo144937I();
        if (interfaceC35778cMo144937I != null) {
            try {
                return (R) interfaceC35778cMo144937I.call(objArrM144934F);
            } catch (IllegalAccessException e13) {
                throw new IllegalCallableAccessException(e13);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + mo145049M());
    }

    public KCallableImpl() {
        C36564q.a<List<Annotation>> aVarM149194d = C36564q.m149194d(new InterfaceC39199a<List<? extends Annotation>>(this) { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_annotations$1
            final /* synthetic */ KCallableImpl<R> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            public final List<? extends Annotation> invoke() {
                return C36569v.m149218e(this.this$0.mo145049M());
            }
        });
        C35645f0.m144275o(aVarM149194d, "lazySoft { descriptor.computeAnnotations() }");
        this.f133803a = aVarM149194d;
        C36564q.a<ArrayList<KParameter>> aVarM149194d2 = C36564q.m149194d(new InterfaceC39199a<ArrayList<KParameter>>(this) { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1
            final /* synthetic */ KCallableImpl<R> this$0;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 KCallableImpl.kt\nkotlin/reflect/jvm/internal/KCallableImpl$_parameters$1\n*L\n1#1,328:1\n64#2:329\n*E\n"})
            /* renamed from: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$a */
            public static final class C35752a<T> implements Comparator {
                @Override // java.util.Comparator
                public final int compare(T t11, T t12) {
                    return C3132g.m5184l(((KParameter) t11).getName(), ((KParameter) t12).getName());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            public final ArrayList<KParameter> invoke() {
                int i11;
                final CallableMemberDescriptor callableMemberDescriptorMo145049M = this.this$0.mo145049M();
                ArrayList<KParameter> arrayList = new ArrayList<>();
                final int i12 = 0;
                if (this.this$0.mo144940L()) {
                    i11 = 0;
                } else {
                    final InterfaceC35926r0 interfaceC35926r0M149222i = C36569v.m149222i(callableMemberDescriptorMo145049M);
                    if (interfaceC35926r0M149222i != null) {
                        arrayList.add(new KParameterImpl(this.this$0, 0, KParameter.Kind.INSTANCE, new InterfaceC39199a<InterfaceC35914l0>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1.1
                            {
                                super(0);
                            }

                            @Override // q50.InterfaceC39199a
                            @NotNull
                            public final InterfaceC35914l0 invoke() {
                                return interfaceC35926r0M149222i;
                            }
                        }));
                        i11 = 1;
                    } else {
                        i11 = 0;
                    }
                    final InterfaceC35926r0 interfaceC35926r0Mo145383g0 = callableMemberDescriptorMo145049M.mo145383g0();
                    if (interfaceC35926r0Mo145383g0 != null) {
                        arrayList.add(new KParameterImpl(this.this$0, i11, KParameter.Kind.EXTENSION_RECEIVER, new InterfaceC39199a<InterfaceC35914l0>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1.2
                            {
                                super(0);
                            }

                            @Override // q50.InterfaceC39199a
                            @NotNull
                            public final InterfaceC35914l0 invoke() {
                                return interfaceC35926r0Mo145383g0;
                            }
                        }));
                        i11++;
                    }
                }
                int size = callableMemberDescriptorMo145049M.mo145382g().size();
                while (i12 < size) {
                    arrayList.add(new KParameterImpl(this.this$0, i11, KParameter.Kind.VALUE, new InterfaceC39199a<InterfaceC35914l0>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // q50.InterfaceC39199a
                        @NotNull
                        public final InterfaceC35914l0 invoke() {
                            InterfaceC35850b1 interfaceC35850b1 = callableMemberDescriptorMo145049M.mo145382g().get(i12);
                            C35645f0.m144275o(interfaceC35850b1, "descriptor.valueParameters[i]");
                            return interfaceC35850b1;
                        }
                    }));
                    i12++;
                    i11++;
                }
                if (this.this$0.m144939K() && (callableMemberDescriptorMo145049M instanceof InterfaceC35992a) && arrayList.size() > 1) {
                    C35393l0.m142678r0(arrayList, new C35752a());
                }
                arrayList.trimToSize();
                return arrayList;
            }
        });
        C35645f0.m144275o(aVarM149194d2, "lazySoft {\n        val d…ze()\n        result\n    }");
        this.f133804b = aVarM149194d2;
        C36564q.a<KTypeImpl> aVarM149194d3 = C36564q.m149194d(new InterfaceC39199a<KTypeImpl>(this) { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_returnType$1
            final /* synthetic */ KCallableImpl<R> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            public final KTypeImpl invoke() {
                AbstractC36466d0 returnType = this.this$0.mo145049M().getReturnType();
                C35645f0.m144273m(returnType);
                final KCallableImpl<R> kCallableImpl = this.this$0;
                return new KTypeImpl(returnType, new InterfaceC39199a<Type>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_returnType$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // q50.InterfaceC39199a
                    @NotNull
                    public final Type invoke() {
                        Type typeM144944v = kCallableImpl.m144944v();
                        return typeM144944v == null ? kCallableImpl.mo144935G().getReturnType() : typeM144944v;
                    }
                });
            }
        });
        C35645f0.m144275o(aVarM149194d3, "lazySoft {\n        KType…eturnType\n        }\n    }");
        this.f133805c = aVarM149194d3;
        C36564q.a<List<KTypeParameterImpl>> aVarM149194d4 = C36564q.m149194d(new InterfaceC39199a<List<? extends KTypeParameterImpl>>(this) { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_typeParameters$1
            final /* synthetic */ KCallableImpl<R> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            public final List<? extends KTypeParameterImpl> invoke() {
                List<InterfaceC35967y0> typeParameters = this.this$0.mo145049M().getTypeParameters();
                C35645f0.m144275o(typeParameters, "descriptor.typeParameters");
                List<InterfaceC35967y0> list = typeParameters;
                InterfaceC36562o interfaceC36562o = this.this$0;
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
                for (InterfaceC35967y0 descriptor : list) {
                    C35645f0.m144275o(descriptor, "descriptor");
                    arrayList.add(new KTypeParameterImpl(interfaceC36562o, descriptor));
                }
                return arrayList;
            }
        });
        C35645f0.m144275o(aVarM149194d4, "lazySoft {\n        descr…this, descriptor) }\n    }");
        this.f133806d = aVarM149194d4;
        C36564q.a<Object[]> aVarM149194d5 = C36564q.m149194d(new InterfaceC39199a<Object[]>(this) { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_absentArguments$1
            final /* synthetic */ KCallableImpl<R> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            public final Object[] invoke() {
                int size = this.this$0.getParameters().size() + (this.this$0.isSuspend() ? 1 : 0);
                int size2 = (this.this$0.getParameters().size() + 31) / 32;
                Object[] objArr = new Object[size + size2 + 1];
                List<KParameter> parameters = this.this$0.getParameters();
                KCallableImpl<R> kCallableImpl = this.this$0;
                for (KParameter kParameter : parameters) {
                    if (kParameter.mo144781o() && !C36569v.m149224k(kParameter.getType())) {
                        objArr[kParameter.getIndex()] = C36569v.m149220g(C35744e.m144915g(kParameter.getType()));
                    } else if (kParameter.mo144779a()) {
                        objArr[kParameter.getIndex()] = kCallableImpl.m144943u(kParameter.getType());
                    }
                }
                for (int i11 = 0; i11 < size2; i11++) {
                    objArr[size + i11] = 0;
                }
                return objArr;
            }
        });
        C35645f0.m144275o(aVarM149194d5, "lazySoft {\n        val p…\n\n        arguments\n    }");
        this.f133807e = aVarM149194d5;
    }

    /* renamed from: K */
    public final boolean m144939K() {
        if (C35645f0.m144267g(getName(), "<init>") && mo144936H().mo144319c().isAnnotation()) {
            return true;
        }
        return false;
    }

    @Override // kotlin.reflect.InterfaceC35724c
    public R call(@NotNull Object... args) throws IllegalCallableAccessException {
        NBSRunnableInstrumentation.preRunMethod(this);
        C35645f0.m144276p(args, "args");
        try {
            R r11 = (R) mo144935G().call(args);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        } catch (IllegalAccessException e11) {
            IllegalCallableAccessException illegalCallableAccessException = new IllegalCallableAccessException(e11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalCallableAccessException;
        }
    }

    @Override // kotlin.reflect.InterfaceC35724c
    @Nullable
    public KVisibility getVisibility() {
        AbstractC35954s visibility = mo145049M().getVisibility();
        C35645f0.m144275o(visibility, "descriptor.visibility");
        return C36569v.m149230q(visibility);
    }

    @Override // kotlin.reflect.InterfaceC35724c
    public boolean isAbstract() {
        if (mo145049M().mo472i() == Modality.ABSTRACT) {
            return true;
        }
        return false;
    }

    @Override // kotlin.reflect.InterfaceC35724c
    public boolean isFinal() {
        if (mo145049M().mo472i() == Modality.FINAL) {
            return true;
        }
        return false;
    }

    @Override // kotlin.reflect.InterfaceC35724c
    public boolean isOpen() {
        if (mo145049M().mo472i() == Modality.OPEN) {
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public final R m144941q(Map<KParameter, ? extends Object> map) throws IllegalCallableAccessException, NegativeArraySizeException {
        Object objM144943u;
        List<KParameter> parameters = getParameters();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(parameters, 10));
        for (KParameter kParameter : parameters) {
            if (map.containsKey(kParameter)) {
                objM144943u = map.get(kParameter);
                if (objM144943u == null) {
                    throw new IllegalArgumentException("Annotation argument value cannot be null (" + kParameter + ')');
                }
            } else if (kParameter.mo144781o()) {
                objM144943u = null;
            } else if (kParameter.mo144779a()) {
                objM144943u = m144943u(kParameter.getType());
            } else {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
            }
            arrayList.add(objM144943u);
        }
        InterfaceC35778c<?> interfaceC35778cMo144937I = mo144937I();
        if (interfaceC35778cMo144937I != null) {
            try {
                return (R) interfaceC35778cMo144937I.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e11) {
                throw new IllegalCallableAccessException(e11);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + mo145049M());
    }

    /* renamed from: u */
    public final Object m144943u(InterfaceC36578r interfaceC36578r) throws NegativeArraySizeException {
        Class clsM158879e = C38917b.m158879e(C35743d.m144907b(interfaceC36578r));
        if (clsM158879e.isArray()) {
            Object objNewInstance = Array.newInstance(clsM158879e.getComponentType(), 0);
            C35645f0.m144275o(objNewInstance, "type.jvmErasure.java.run…\"\n            )\n        }");
            return objNewInstance;
        }
        throw new KotlinReflectionInternalError("Cannot instantiate the default empty array of type " + clsM158879e.getSimpleName() + ", because it is not an array type");
    }

    /* renamed from: v */
    public final Type m144944v() {
        ParameterizedType parameterizedType;
        Type rawType;
        WildcardType wildcardType;
        Type[] lowerBounds;
        if (isSuspend()) {
            Object objM143156A3 = C35411r0.m143156A3(mo144935G().mo145074a());
            if (objM143156A3 instanceof ParameterizedType) {
                parameterizedType = (ParameterizedType) objM143156A3;
            } else {
                parameterizedType = null;
            }
            if (parameterizedType != null) {
                rawType = parameterizedType.getRawType();
            } else {
                rawType = null;
            }
            if (C35645f0.m144267g(rawType, InterfaceC35446e.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                C35645f0.m144275o(actualTypeArguments, "continuationType.actualTypeArguments");
                Object objM142147rt = C35340a0.m142147rt(actualTypeArguments);
                if (objM142147rt instanceof WildcardType) {
                    wildcardType = (WildcardType) objM142147rt;
                } else {
                    wildcardType = null;
                }
                if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                    return (Type) C35340a0.m141590ac(lowerBounds);
                }
            }
        }
        return null;
    }
}
