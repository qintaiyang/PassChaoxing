package kotlin.reflect.jvm.internal.calls;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.calls.AbstractC35779d;
import kotlin.reflect.jvm.internal.calls.InterfaceC35778c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.calls.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35783h implements InterfaceC35778c<Method> {

    /* renamed from: a */
    @NotNull
    public final Method f133936a;

    /* renamed from: b */
    @NotNull
    public final List<Type> f133937b;

    /* renamed from: c */
    @NotNull
    public final Type f133938c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: kotlin.reflect.jvm.internal.calls.h$a */
    public static final class a extends AbstractC35783h implements InterfaceC35777b {

        /* renamed from: d */
        @Nullable
        public final Object f133939d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Method unboxMethod, @Nullable Object obj) {
            super(unboxMethod, C35381h0.m142535J(), null);
            C35645f0.m144276p(unboxMethod, "unboxMethod");
            this.f133939d = obj;
        }

        @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
        @Nullable
        public Object call(@NotNull Object[] args) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C35645f0.m144276p(args, "args");
            m145108d(args);
            Object objM145107c = m145107c(this.f133939d, args);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objM145107c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nInternalUnderlyingValOfInlineClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalUnderlyingValOfInlineClass.kt\nkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Unbound\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,45:1\n239#2:46\n26#3:47\n*S KotlinDebug\n*F\n+ 1 InternalUnderlyingValOfInlineClass.kt\nkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Unbound\n*L\n31#1:46\n31#1:47\n*E\n"})
    @NBSInstrumented
    /* renamed from: kotlin.reflect.jvm.internal.calls.h$b */
    public static final class b extends AbstractC35783h {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Method unboxMethod) {
            super(unboxMethod, C35378g0.m142517l(unboxMethod.getDeclaringClass()), null);
            C35645f0.m144276p(unboxMethod, "unboxMethod");
        }

        @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
        @Nullable
        public Object call(@NotNull Object[] args) {
            Object[] objArrM143033l1;
            NBSRunnableInstrumentation.preRunMethod(this);
            C35645f0.m144276p(args, "args");
            m145108d(args);
            Object obj = args[0];
            AbstractC35779d.d dVar = AbstractC35779d.f133917e;
            if (args.length <= 1) {
                objArrM143033l1 = new Object[0];
            } else {
                objArrM143033l1 = C35407q.m143033l1(args, 1, args.length);
            }
            Object objM145107c = m145107c(obj, objArrM143033l1);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objM145107c;
        }
    }

    public /* synthetic */ AbstractC35783h(Method method, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(method, list);
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @Nullable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Method mo145075b() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC35783h(Method method, List<? extends Type> list) {
        this.f133936a = method;
        this.f133937b = list;
        Class<?> returnType = method.getReturnType();
        C35645f0.m144275o(returnType, "unboxMethod.returnType");
        this.f133938c = returnType;
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @NotNull
    /* renamed from: a */
    public final List<Type> mo145074a() {
        return this.f133937b;
    }

    @Nullable
    /* renamed from: c */
    public final Object m145107c(@Nullable Object obj, @NotNull Object[] args) {
        C35645f0.m144276p(args, "args");
        return this.f133936a.invoke(obj, Arrays.copyOf(args, args.length));
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @NotNull
    public final Type getReturnType() {
        return this.f133938c;
    }

    /* renamed from: d */
    public void m145108d(@NotNull Object[] objArr) {
        InterfaceC35778c.a.m145089a(this, objArr);
    }
}
