package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.C36972h;
import kotlinx.coroutines.flow.internal.C36976l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,172:1\n126#2,15:173\n126#2,15:188\n126#2,15:203\n126#2,15:218\n126#2,15:233\n*S KotlinDebug\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n72#1:173,15\n92#1:188,15\n106#1:203,15\n124#1:218,15\n137#1:233,15\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__ReduceKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,141:1\n93#2,2:142\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ReduceKt$a */
    public static final class C36899a<T> implements InterfaceC36952f<T> {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef f136984a;

        public C36899a(Ref.ObjectRef objectRef) {
            this.f136984a = objectRef;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            this.f136984a.element = t11;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,141:1\n125#2,2:142\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ReduceKt$b */
    public static final class C36900b<T> implements InterfaceC36952f<T> {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef f136985a;

        public C36900b(Ref.ObjectRef objectRef) {
            this.f136985a = objectRef;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            this.f136985a.element = t11;
            throw new AbortFlowException(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ReduceKt$c */
    public static final class C36901c<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef<Object> f136986a;

        public C36901c(Ref.ObjectRef<Object> objectRef) {
            this.f136986a = objectRef;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            this.f136986a.element = t11;
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ReduceKt$d */
    public static final class C36902d<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef<T> f136987a;

        public C36902d(Ref.ObjectRef<T> objectRef) {
            this.f136987a = objectRef;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            this.f136987a.element = t11;
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt$single$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ReduceKt$e */
    public static final class C36903e<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef<Object> f136988a;

        public C36903e(Ref.ObjectRef<Object> objectRef) {
            this.f136988a = objectRef;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Ref.ObjectRef<Object> objectRef = this.f136988a;
            if (objectRef.element != C36976l.f137128a) {
                throw new IllegalArgumentException("Flow has more than one element");
            }
            objectRef.element = t11;
            return C35487h2.f133515a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,141:1\n74#2,7:142\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ReduceKt$f */
    public static final class C36904f<T> implements InterfaceC36952f<T> {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef f136989a;

        public C36904f(Ref.ObjectRef objectRef) {
            this.f136989a = objectRef;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Ref.ObjectRef objectRef = this.f136989a;
            T t12 = objectRef.element;
            T t13 = (T) C36976l.f137128a;
            if (t12 == t13) {
                objectRef.element = t11;
                return C35487h2.f133515a;
            }
            objectRef.element = t13;
            throw new AbortFlowException(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151926a(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$1;
        Ref.ObjectRef objectRef;
        AbortFlowException e11;
        InterfaceC36952f<? super Object> interfaceC36952f;
        T t11;
        if (interfaceC35446e instanceof FlowKt__ReduceKt$first$1) {
            flowKt__ReduceKt$first$1 = (FlowKt__ReduceKt$first$1) interfaceC35446e;
            int i11 = flowKt__ReduceKt$first$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__ReduceKt$first$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ReduceKt$first$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = (T) C36976l.f137128a;
            InterfaceC36952f<? super Object> c36899a = new C36899a<>(objectRef2);
            try {
                flowKt__ReduceKt$first$1.L$0 = objectRef2;
                flowKt__ReduceKt$first$1.L$1 = c36899a;
                flowKt__ReduceKt$first$1.label = 1;
                if (interfaceC36951e.collect(c36899a, flowKt__ReduceKt$first$1) == objM143544l) {
                    return objM143544l;
                }
                objectRef = objectRef2;
            } catch (AbortFlowException e12) {
                objectRef = objectRef2;
                e11 = e12;
                interfaceC36952f = c36899a;
                C36972h.m152280b(e11, interfaceC36952f);
                t11 = objectRef.element;
                if (t11 != C36976l.f137128a) {
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC36952f = (C36899a) flowKt__ReduceKt$first$1.L$1;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$first$1.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (AbortFlowException e13) {
                e11 = e13;
                C36972h.m152280b(e11, interfaceC36952f);
                t11 = objectRef.element;
                if (t11 != C36976l.f137128a) {
                }
            }
        }
        t11 = objectRef.element;
        if (t11 != C36976l.f137128a) {
            return t11;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151927b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        FlowKt__ReduceKt$first$3 flowKt__ReduceKt$first$3;
        InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p2;
        Ref.ObjectRef objectRef;
        AbortFlowException e11;
        InterfaceC36952f<? super Object> interfaceC36952f;
        T t11;
        if (interfaceC35446e instanceof FlowKt__ReduceKt$first$3) {
            flowKt__ReduceKt$first$3 = (FlowKt__ReduceKt$first$3) interfaceC35446e;
            int i11 = flowKt__ReduceKt$first$3.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$3.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(interfaceC35446e);
            }
        }
        Object obj = flowKt__ReduceKt$first$3.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ReduceKt$first$3.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = (T) C36976l.f137128a;
            InterfaceC36952f<? super Object> flowKt__ReduceKt$first$$inlined$collectWhile$2 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2<>(interfaceC39214p, objectRef2);
            try {
                flowKt__ReduceKt$first$3.L$0 = interfaceC39214p;
                flowKt__ReduceKt$first$3.L$1 = objectRef2;
                flowKt__ReduceKt$first$3.L$2 = flowKt__ReduceKt$first$$inlined$collectWhile$2;
                flowKt__ReduceKt$first$3.label = 1;
                if (interfaceC36951e.collect(flowKt__ReduceKt$first$$inlined$collectWhile$2, flowKt__ReduceKt$first$3) == objM143544l) {
                    return objM143544l;
                }
                interfaceC39214p2 = interfaceC39214p;
                objectRef = objectRef2;
            } catch (AbortFlowException e12) {
                interfaceC39214p2 = interfaceC39214p;
                objectRef = objectRef2;
                e11 = e12;
                interfaceC36952f = flowKt__ReduceKt$first$$inlined$collectWhile$2;
                C36972h.m152280b(e11, interfaceC36952f);
                t11 = objectRef.element;
                if (t11 != C36976l.f137128a) {
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC36952f = (FlowKt__ReduceKt$first$$inlined$collectWhile$2) flowKt__ReduceKt$first$3.L$2;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$first$3.L$1;
            interfaceC39214p2 = (InterfaceC39214p) flowKt__ReduceKt$first$3.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (AbortFlowException e13) {
                e11 = e13;
                C36972h.m152280b(e11, interfaceC36952f);
                t11 = objectRef.element;
                if (t11 != C36976l.f137128a) {
                }
            }
        }
        t11 = objectRef.element;
        if (t11 != C36976l.f137128a) {
            return t11;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + interfaceC39214p2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151928c(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        FlowKt__ReduceKt$firstOrNull$1 flowKt__ReduceKt$firstOrNull$1;
        Ref.ObjectRef objectRef;
        AbortFlowException e11;
        InterfaceC36952f<? super Object> interfaceC36952f;
        if (interfaceC35446e instanceof FlowKt__ReduceKt$firstOrNull$1) {
            flowKt__ReduceKt$firstOrNull$1 = (FlowKt__ReduceKt$firstOrNull$1) interfaceC35446e;
            int i11 = flowKt__ReduceKt$firstOrNull$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$1 = new FlowKt__ReduceKt$firstOrNull$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__ReduceKt$firstOrNull$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ReduceKt$firstOrNull$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            InterfaceC36952f<? super Object> c36900b = new C36900b<>(objectRef2);
            try {
                flowKt__ReduceKt$firstOrNull$1.L$0 = objectRef2;
                flowKt__ReduceKt$firstOrNull$1.L$1 = c36900b;
                flowKt__ReduceKt$firstOrNull$1.label = 1;
                if (interfaceC36951e.collect(c36900b, flowKt__ReduceKt$firstOrNull$1) == objM143544l) {
                    return objM143544l;
                }
                objectRef = objectRef2;
            } catch (AbortFlowException e12) {
                objectRef = objectRef2;
                e11 = e12;
                interfaceC36952f = c36900b;
                C36972h.m152280b(e11, interfaceC36952f);
                return objectRef.element;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC36952f = (C36900b) flowKt__ReduceKt$firstOrNull$1.L$1;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$firstOrNull$1.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (AbortFlowException e13) {
                e11 = e13;
                C36972h.m152280b(e11, interfaceC36952f);
                return objectRef.element;
            }
        }
        return objectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151929d(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        FlowKt__ReduceKt$firstOrNull$3 flowKt__ReduceKt$firstOrNull$3;
        Ref.ObjectRef objectRef;
        AbortFlowException e11;
        InterfaceC36952f<? super Object> interfaceC36952f;
        if (interfaceC35446e instanceof FlowKt__ReduceKt$firstOrNull$3) {
            flowKt__ReduceKt$firstOrNull$3 = (FlowKt__ReduceKt$firstOrNull$3) interfaceC35446e;
            int i11 = flowKt__ReduceKt$firstOrNull$3.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$3.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$3 = new FlowKt__ReduceKt$firstOrNull$3(interfaceC35446e);
            }
        }
        Object obj = flowKt__ReduceKt$firstOrNull$3.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ReduceKt$firstOrNull$3.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            InterfaceC36952f<? super Object> flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 = new FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2<>(interfaceC39214p, objectRef2);
            try {
                flowKt__ReduceKt$firstOrNull$3.L$0 = objectRef2;
                flowKt__ReduceKt$firstOrNull$3.L$1 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2;
                flowKt__ReduceKt$firstOrNull$3.label = 1;
                if (interfaceC36951e.collect(flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2, flowKt__ReduceKt$firstOrNull$3) == objM143544l) {
                    return objM143544l;
                }
                objectRef = objectRef2;
            } catch (AbortFlowException e12) {
                objectRef = objectRef2;
                e11 = e12;
                interfaceC36952f = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2;
                C36972h.m152280b(e11, interfaceC36952f);
                return objectRef.element;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC36952f = (FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2) flowKt__ReduceKt$firstOrNull$3.L$1;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$firstOrNull$3.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (AbortFlowException e13) {
                e11 = e13;
                C36972h.m152280b(e11, interfaceC36952f);
                return objectRef.element;
            }
        }
        return objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T, R> Object m151930e(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, R r11, @NotNull InterfaceC39215q<? super R, ? super T, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q, @NotNull InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
        FlowKt__ReduceKt$fold$1 flowKt__ReduceKt$fold$1;
        Ref.ObjectRef objectRef;
        if (interfaceC35446e instanceof FlowKt__ReduceKt$fold$1) {
            flowKt__ReduceKt$fold$1 = (FlowKt__ReduceKt$fold$1) interfaceC35446e;
            int i11 = flowKt__ReduceKt$fold$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$fold$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$fold$1 = new FlowKt__ReduceKt$fold$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__ReduceKt$fold$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ReduceKt$fold$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = r11;
            InterfaceC36952f<? super Object> flowKt__ReduceKt$fold$2 = new FlowKt__ReduceKt$fold$2<>(objectRef2, interfaceC39215q);
            flowKt__ReduceKt$fold$1.L$0 = objectRef2;
            flowKt__ReduceKt$fold$1.label = 1;
            if (interfaceC36951e.collect(flowKt__ReduceKt$fold$2, flowKt__ReduceKt$fold$1) == objM143544l) {
                return objM143544l;
            }
            objectRef = objectRef2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$fold$1.L$0;
            C35328a1.m140697n(obj);
        }
        return objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static final <T, R> Object m151931f(InterfaceC36951e<? extends T> interfaceC36951e, R r11, InterfaceC39215q<? super R, ? super T, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q, InterfaceC35446e<? super R> interfaceC35446e) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = r11;
        FlowKt__ReduceKt$fold$2 flowKt__ReduceKt$fold$2 = new FlowKt__ReduceKt$fold$2(objectRef, interfaceC39215q);
        C35639c0.m144234e(0);
        interfaceC36951e.collect(flowKt__ReduceKt$fold$2, interfaceC35446e);
        C35639c0.m144234e(1);
        return objectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151932g(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        FlowKt__ReduceKt$last$1 flowKt__ReduceKt$last$1;
        Ref.ObjectRef objectRef;
        if (interfaceC35446e instanceof FlowKt__ReduceKt$last$1) {
            flowKt__ReduceKt$last$1 = (FlowKt__ReduceKt$last$1) interfaceC35446e;
            int i11 = flowKt__ReduceKt$last$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$last$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$last$1 = new FlowKt__ReduceKt$last$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__ReduceKt$last$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ReduceKt$last$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = (T) C36976l.f137128a;
            InterfaceC36952f<? super Object> c36901c = new C36901c<>(objectRef2);
            flowKt__ReduceKt$last$1.L$0 = objectRef2;
            flowKt__ReduceKt$last$1.label = 1;
            if (interfaceC36951e.collect(c36901c, flowKt__ReduceKt$last$1) == objM143544l) {
                return objM143544l;
            }
            objectRef = objectRef2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$last$1.L$0;
            C35328a1.m140697n(obj);
        }
        T t11 = objectRef.element;
        if (t11 != C36976l.f137128a) {
            return t11;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151933h(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        FlowKt__ReduceKt$lastOrNull$1 flowKt__ReduceKt$lastOrNull$1;
        Ref.ObjectRef objectRef;
        if (interfaceC35446e instanceof FlowKt__ReduceKt$lastOrNull$1) {
            flowKt__ReduceKt$lastOrNull$1 = (FlowKt__ReduceKt$lastOrNull$1) interfaceC35446e;
            int i11 = flowKt__ReduceKt$lastOrNull$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$lastOrNull$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$lastOrNull$1 = new FlowKt__ReduceKt$lastOrNull$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__ReduceKt$lastOrNull$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ReduceKt$lastOrNull$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            InterfaceC36952f<? super Object> c36902d = new C36902d<>(objectRef2);
            flowKt__ReduceKt$lastOrNull$1.L$0 = objectRef2;
            flowKt__ReduceKt$lastOrNull$1.label = 1;
            if (interfaceC36951e.collect(c36902d, flowKt__ReduceKt$lastOrNull$1) == objM143544l) {
                return objM143544l;
            }
            objectRef = objectRef2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$lastOrNull$1.L$0;
            C35328a1.m140697n(obj);
        }
        return objectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlinx.coroutines.internal.p0] */
    @Nullable
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <S, T extends S> Object m151934i(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39215q<? super S, ? super T, ? super InterfaceC35446e<? super S>, ? extends Object> interfaceC39215q, @NotNull InterfaceC35446e<? super S> interfaceC35446e) throws Throwable {
        FlowKt__ReduceKt$reduce$1 flowKt__ReduceKt$reduce$1;
        Ref.ObjectRef objectRef;
        if (interfaceC35446e instanceof FlowKt__ReduceKt$reduce$1) {
            flowKt__ReduceKt$reduce$1 = (FlowKt__ReduceKt$reduce$1) interfaceC35446e;
            int i11 = flowKt__ReduceKt$reduce$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$reduce$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$reduce$1 = new FlowKt__ReduceKt$reduce$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__ReduceKt$reduce$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ReduceKt$reduce$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = C36976l.f137128a;
            InterfaceC36952f<? super Object> flowKt__ReduceKt$reduce$2 = new FlowKt__ReduceKt$reduce$2<>(objectRef2, interfaceC39215q);
            flowKt__ReduceKt$reduce$1.L$0 = objectRef2;
            flowKt__ReduceKt$reduce$1.label = 1;
            if (interfaceC36951e.collect(flowKt__ReduceKt$reduce$2, flowKt__ReduceKt$reduce$1) == objM143544l) {
                return objM143544l;
            }
            objectRef = objectRef2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$reduce$1.L$0;
            C35328a1.m140697n(obj);
        }
        T t11 = objectRef.element;
        if (t11 != C36976l.f137128a) {
            return t11;
        }
        throw new NoSuchElementException("Empty flow can't be reduced");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151935j(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        FlowKt__ReduceKt$single$1 flowKt__ReduceKt$single$1;
        Ref.ObjectRef objectRef;
        if (interfaceC35446e instanceof FlowKt__ReduceKt$single$1) {
            flowKt__ReduceKt$single$1 = (FlowKt__ReduceKt$single$1) interfaceC35446e;
            int i11 = flowKt__ReduceKt$single$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$single$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$single$1 = new FlowKt__ReduceKt$single$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__ReduceKt$single$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ReduceKt$single$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = (T) C36976l.f137128a;
            InterfaceC36952f<? super Object> c36903e = new C36903e<>(objectRef2);
            flowKt__ReduceKt$single$1.L$0 = objectRef2;
            flowKt__ReduceKt$single$1.label = 1;
            if (interfaceC36951e.collect(c36903e, flowKt__ReduceKt$single$1) == objM143544l) {
                return objM143544l;
            }
            objectRef = objectRef2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$single$1.L$0;
            C35328a1.m140697n(obj);
        }
        T t11 = objectRef.element;
        if (t11 != C36976l.f137128a) {
            return t11;
        }
        throw new NoSuchElementException("Flow is empty");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151936k(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        FlowKt__ReduceKt$singleOrNull$1 flowKt__ReduceKt$singleOrNull$1;
        Ref.ObjectRef objectRef;
        AbortFlowException e11;
        InterfaceC36952f<? super Object> interfaceC36952f;
        T t11;
        if (interfaceC35446e instanceof FlowKt__ReduceKt$singleOrNull$1) {
            flowKt__ReduceKt$singleOrNull$1 = (FlowKt__ReduceKt$singleOrNull$1) interfaceC35446e;
            int i11 = flowKt__ReduceKt$singleOrNull$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$singleOrNull$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$singleOrNull$1 = new FlowKt__ReduceKt$singleOrNull$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__ReduceKt$singleOrNull$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ReduceKt$singleOrNull$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = (T) C36976l.f137128a;
            InterfaceC36952f<? super Object> c36904f = new C36904f<>(objectRef2);
            try {
                flowKt__ReduceKt$singleOrNull$1.L$0 = objectRef2;
                flowKt__ReduceKt$singleOrNull$1.L$1 = c36904f;
                flowKt__ReduceKt$singleOrNull$1.label = 1;
                if (interfaceC36951e.collect(c36904f, flowKt__ReduceKt$singleOrNull$1) == objM143544l) {
                    return objM143544l;
                }
                objectRef = objectRef2;
            } catch (AbortFlowException e12) {
                objectRef = objectRef2;
                e11 = e12;
                interfaceC36952f = c36904f;
                C36972h.m152280b(e11, interfaceC36952f);
                t11 = objectRef.element;
                if (t11 == C36976l.f137128a) {
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC36952f = (C36904f) flowKt__ReduceKt$singleOrNull$1.L$1;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$singleOrNull$1.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (AbortFlowException e13) {
                e11 = e13;
                C36972h.m152280b(e11, interfaceC36952f);
                t11 = objectRef.element;
                if (t11 == C36976l.f137128a) {
                }
            }
        }
        t11 = objectRef.element;
        if (t11 == C36976l.f137128a) {
            return null;
        }
        return t11;
    }
}
