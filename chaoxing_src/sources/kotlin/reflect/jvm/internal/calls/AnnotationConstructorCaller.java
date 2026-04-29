package kotlin.reflect.jvm.internal.calls;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.calls.InterfaceC35778c;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAnnotationConstructorCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationConstructorCaller.kt\nkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,181:1\n1549#2:182\n1620#2,3:183\n1549#2:186\n1620#2,2:187\n1622#2:190\n1549#2:191\n1620#2,3:192\n1549#2:195\n1620#2,3:196\n1#3:189\n11425#4:199\n11536#4,4:200\n*S KotlinDebug\n*F\n+ 1 AnnotationConstructorCaller.kt\nkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller\n*L\n28#1:182\n28#1:183,3\n35#1:186\n35#1:187,2\n35#1:190\n37#1:191\n37#1:192,3\n20#1:195\n20#1:196,3\n53#1:199\n53#1:200,4\n*E\n"})
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AnnotationConstructorCaller implements InterfaceC35778c {

    /* renamed from: a */
    @NotNull
    public final Class<?> f133905a;

    /* renamed from: b */
    @NotNull
    public final List<String> f133906b;

    /* renamed from: c */
    @NotNull
    public final CallMode f133907c;

    /* renamed from: d */
    @NotNull
    public final List<Method> f133908d;

    /* renamed from: e */
    @NotNull
    public final List<Type> f133909e;

    /* renamed from: f */
    @NotNull
    public final List<Class<?>> f133910f;

    /* renamed from: g */
    @NotNull
    public final List<Object> f133911g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CallMode {
        CALL_BY_NAME,
        POSITIONAL_CALL
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Origin {
        JAVA,
        KOTLIN
    }

    public AnnotationConstructorCaller(@NotNull Class<?> jClass, @NotNull List<String> parameterNames, @NotNull CallMode callMode, @NotNull Origin origin, @NotNull List<Method> methods) {
        C35645f0.m144276p(jClass, "jClass");
        C35645f0.m144276p(parameterNames, "parameterNames");
        C35645f0.m144276p(callMode, "callMode");
        C35645f0.m144276p(origin, "origin");
        C35645f0.m144276p(methods, "methods");
        this.f133905a = jClass;
        this.f133906b = parameterNames;
        this.f133907c = callMode;
        this.f133908d = methods;
        List<Method> list = methods;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Method) it.next()).getGenericReturnType());
        }
        this.f133909e = arrayList;
        List<Method> list2 = this.f133908d;
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            Class<?> it3 = ((Method) it2.next()).getReturnType();
            C35645f0.m144275o(it3, "it");
            Class<?> clsM145798g = ReflectClassUtilKt.m145798g(it3);
            if (clsM145798g != null) {
                it3 = clsM145798g;
            }
            arrayList2.add(it3);
        }
        this.f133910f = arrayList2;
        List<Method> list3 = this.f133908d;
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(list3, 10));
        Iterator<T> it4 = list3.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((Method) it4.next()).getDefaultValue());
        }
        this.f133911g = arrayList3;
        if (this.f133907c == CallMode.POSITIONAL_CALL && origin == Origin.JAVA && !C35411r0.m143390v4(this.f133906b, "value").isEmpty()) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    @Nullable
    /* renamed from: d */
    public Void m145077d() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @NotNull
    /* renamed from: a */
    public List<Type> mo145074a() {
        return this.f133909e;
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @NotNull
    public Type getReturnType() {
        return this.f133905a;
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Member mo145075b() {
        return (Member) m145077d();
    }

    /* renamed from: c */
    public void m145076c(@NotNull Object[] objArr) {
        InterfaceC35778c.a.m145089a(this, objArr);
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @Nullable
    public Object call(@NotNull Object[] args) {
        Object objM145088k;
        NBSRunnableInstrumentation.preRunMethod(this);
        C35645f0.m144276p(args, "args");
        m145076c(args);
        ArrayList arrayList = new ArrayList(args.length);
        int length = args.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            Object obj = args[i11];
            int i13 = i12 + 1;
            if (obj != null || this.f133907c != CallMode.CALL_BY_NAME) {
                objM145088k = AnnotationConstructorCallerKt.m145088k(obj, this.f133910f.get(i12));
            } else {
                objM145088k = this.f133911g.get(i12);
            }
            if (objM145088k == null) {
                AnnotationConstructorCallerKt.m145087j(i12, this.f133906b.get(i12), this.f133910f.get(i12));
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw null;
            }
            arrayList.add(objM145088k);
            i11++;
            i12 = i13;
        }
        Object objM145081d = AnnotationConstructorCallerKt.m145081d(this.f133905a, C35391k1.m142601B0(C35411r0.m143358o6(this.f133906b, arrayList)), this.f133908d);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return objM145081d;
    }

    public /* synthetic */ AnnotationConstructorCaller(Class cls, List list, CallMode callMode, Origin origin, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        List list3;
        if ((i11 & 16) != 0) {
            List list4 = list;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list4, 10));
            Iterator it = list4.iterator();
            while (it.hasNext()) {
                arrayList.add(cls.getDeclaredMethod((String) it.next(), null));
            }
            list3 = arrayList;
        } else {
            list3 = list2;
        }
        this(cls, list, callMode, origin, list3);
    }
}
