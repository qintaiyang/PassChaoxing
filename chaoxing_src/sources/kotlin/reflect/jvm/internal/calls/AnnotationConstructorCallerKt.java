package kotlin.reflect.jvm.internal.calls;

import io.noties.markwon.ext.latex.C34207e;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.collections.C35340a0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.text.C36700v0;
import org.jetbrains.annotations.NotNull;
import p50.C38917b;
import p563f2.C32947a;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAnnotationConstructorCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationConstructorCaller.kt\nkotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,181:1\n11335#2:182\n11670#2,3:183\n37#3,2:186\n18#3:195\n1549#4:188\n1620#4,3:189\n1726#4,3:192\n26#5:196\n*S KotlinDebug\n*F\n+ 1 AnnotationConstructorCaller.kt\nkotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt\n*L\n75#1:182\n75#1:183,3\n75#1:186,2\n173#1:195\n102#1:188\n102#1:189,3\n106#1:192,3\n173#1:196\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AnnotationConstructorCallerKt {
    @NotNull
    /* renamed from: d */
    public static final <T> T m145081d(@NotNull final Class<T> annotationClass, @NotNull final Map<String, ? extends Object> values, @NotNull List<Method> methods) {
        C35645f0.m144276p(annotationClass, "annotationClass");
        C35645f0.m144276p(values, "values");
        C35645f0.m144276p(methods, "methods");
        InterfaceC35477f0 interfaceC35477f0M143661c = C35485h0.m143661c(new InterfaceC39199a<Integer>() { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$createAnnotationInstance$hashCode$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // q50.InterfaceC39199a
            @NotNull
            public final Integer invoke() {
                Iterator<T> it = values.entrySet().iterator();
                int iHashCode = 0;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    iHashCode += (value instanceof boolean[] ? Arrays.hashCode((boolean[]) value) : value instanceof char[] ? Arrays.hashCode((char[]) value) : value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value instanceof short[] ? Arrays.hashCode((short[]) value) : value instanceof int[] ? Arrays.hashCode((int[]) value) : value instanceof float[] ? Arrays.hashCode((float[]) value) : value instanceof long[] ? Arrays.hashCode((long[]) value) : value instanceof double[] ? Arrays.hashCode((double[]) value) : value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode()) ^ (str.hashCode() * 127);
                }
                return Integer.valueOf(iHashCode);
            }
        });
        T t11 = (T) Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new C35776a(annotationClass, values, C35485h0.m143661c(new InterfaceC39199a<String>() { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$createAnnotationInstance$toString$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final String invoke() {
                Class<T> cls = annotationClass;
                Map<String, Object> map = values;
                StringBuilder sb2 = new StringBuilder();
                sb2.append('@');
                sb2.append(cls.getCanonicalName());
                C35411r0.m143360p3(map.entrySet(), sb2, ", ", "(", ")", 0, null, new InterfaceC39210l<Map.Entry<? extends String, ? extends Object>, CharSequence>() { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$createAnnotationInstance$toString$2$1$1
                    @Override // q50.InterfaceC39210l
                    public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<? extends String, ? extends Object> entry) {
                        return invoke2((Map.Entry<String, ? extends Object>) entry);
                    }

                    @NotNull
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final CharSequence invoke2(@NotNull Map.Entry<String, ? extends Object> entry) {
                        String string;
                        C35645f0.m144276p(entry, "entry");
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof boolean[]) {
                            string = Arrays.toString((boolean[]) value);
                            C35645f0.m144275o(string, "toString(this)");
                        } else if (value instanceof char[]) {
                            string = Arrays.toString((char[]) value);
                            C35645f0.m144275o(string, "toString(this)");
                        } else if (value instanceof byte[]) {
                            string = Arrays.toString((byte[]) value);
                            C35645f0.m144275o(string, "toString(this)");
                        } else if (value instanceof short[]) {
                            string = Arrays.toString((short[]) value);
                            C35645f0.m144275o(string, "toString(this)");
                        } else if (value instanceof int[]) {
                            string = Arrays.toString((int[]) value);
                            C35645f0.m144275o(string, "toString(this)");
                        } else if (value instanceof float[]) {
                            string = Arrays.toString((float[]) value);
                            C35645f0.m144275o(string, "toString(this)");
                        } else if (value instanceof long[]) {
                            string = Arrays.toString((long[]) value);
                            C35645f0.m144275o(string, "toString(this)");
                        } else if (value instanceof double[]) {
                            string = Arrays.toString((double[]) value);
                            C35645f0.m144275o(string, "toString(this)");
                        } else if (value instanceof Object[]) {
                            string = Arrays.toString((Object[]) value);
                            C35645f0.m144275o(string, "toString(this)");
                        } else {
                            string = value.toString();
                        }
                        return key + C32947a.f126952h + string;
                    }
                }, 48, null);
                String string = sb2.toString();
                C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
        }), interfaceC35477f0M143661c, methods));
        C35645f0.m144274n(t11, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return t11;
    }

    /* renamed from: e */
    public static /* synthetic */ Object m145082e(Class cls, Map map, List list, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            Set setKeySet = map.keySet();
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(cls.getDeclaredMethod((String) it.next(), null));
            }
            list = arrayList;
        }
        return m145081d(cls, map, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0105 A[RETURN] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> boolean m145083f(Class<T> cls, List<Method> list, Map<String, ? extends Object> map, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean zM144267g;
        boolean z11;
        InterfaceC35725d interfaceC35725dM158875a;
        Annotation annotation = obj instanceof Annotation ? (Annotation) obj : null;
        if (C35645f0.m144267g((annotation == null || (interfaceC35725dM158875a = C38917b.m158875a(annotation)) == null) ? null : C38917b.m158879e(interfaceC35725dM158875a), cls)) {
            List<Method> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                z11 = true;
                if (!z11) {
                }
            } else {
                for (Method method : list2) {
                    Object obj2 = map.get(method.getName());
                    Object objInvoke = method.invoke(obj, null);
                    if (obj2 instanceof boolean[]) {
                        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.BooleanArray");
                        zM144267g = Arrays.equals((boolean[]) obj2, (boolean[]) objInvoke);
                    } else if (obj2 instanceof char[]) {
                        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.CharArray");
                        zM144267g = Arrays.equals((char[]) obj2, (char[]) objInvoke);
                    } else if (obj2 instanceof byte[]) {
                        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
                        zM144267g = Arrays.equals((byte[]) obj2, (byte[]) objInvoke);
                    } else if (obj2 instanceof short[]) {
                        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.ShortArray");
                        zM144267g = Arrays.equals((short[]) obj2, (short[]) objInvoke);
                    } else if (obj2 instanceof int[]) {
                        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
                        zM144267g = Arrays.equals((int[]) obj2, (int[]) objInvoke);
                    } else if (obj2 instanceof float[]) {
                        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.FloatArray");
                        zM144267g = Arrays.equals((float[]) obj2, (float[]) objInvoke);
                    } else if (obj2 instanceof long[]) {
                        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.LongArray");
                        zM144267g = Arrays.equals((long[]) obj2, (long[]) objInvoke);
                    } else if (obj2 instanceof double[]) {
                        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.DoubleArray");
                        zM144267g = Arrays.equals((double[]) obj2, (double[]) objInvoke);
                    } else if (obj2 instanceof Object[]) {
                        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                        zM144267g = Arrays.equals((Object[]) obj2, (Object[]) objInvoke);
                    } else {
                        zM144267g = C35645f0.m144267g(obj2, objInvoke);
                    }
                    if (!zM144267g) {
                        z11 = false;
                        break;
                    }
                }
                z11 = true;
                if (!z11) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: i */
    public static final Object m145086i(Class annotationClass, Map values, InterfaceC35477f0 toString$delegate, InterfaceC35477f0 hashCode$delegate, List methods, Object obj, Method method, Object[] args) {
        C35645f0.m144276p(annotationClass, "$annotationClass");
        C35645f0.m144276p(values, "$values");
        C35645f0.m144276p(toString$delegate, "$toString$delegate");
        C35645f0.m144276p(hashCode$delegate, "$hashCode$delegate");
        C35645f0.m144276p(methods, "$methods");
        String name = method.getName();
        if (name != null) {
            int iHashCode = name.hashCode();
            if (iHashCode != -1776922004) {
                if (iHashCode != 147696667) {
                    if (iHashCode == 1444986633 && name.equals("annotationType")) {
                        return annotationClass;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(m145084g(hashCode$delegate));
                }
            } else if (name.equals("toString")) {
                return m145085h(toString$delegate);
            }
        }
        if (C35645f0.m144267g(name, "equals") && args != null && args.length == 1) {
            C35645f0.m144275o(args, "args");
            return Boolean.valueOf(m145083f(annotationClass, methods, values, C35340a0.m142147rt(args)));
        }
        if (values.containsKey(name)) {
            return values.get(name);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Method is not supported: ");
        sb2.append(method);
        sb2.append(" (args: ");
        if (args == null) {
            args = new Object[0];
        }
        sb2.append(C35340a0.m141414Uy(args));
        sb2.append(')');
        throw new KotlinReflectionInternalError(sb2.toString());
    }

    /* renamed from: j */
    public static final Void m145087j(int i11, String str, Class<?> cls) {
        String strMo144428z;
        InterfaceC35725d interfaceC35725dM144339d = C35645f0.m144267g(cls, Class.class) ? C35661n0.m144339d(InterfaceC35725d.class) : (cls.isArray() && C35645f0.m144267g(cls.getComponentType(), Class.class)) ? C35661n0.m144339d(InterfaceC35725d[].class) : C38917b.m158883i(cls);
        if (C35645f0.m144267g(interfaceC35725dM144339d.mo144428z(), C35661n0.m144339d(Object[].class).mo144428z())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(interfaceC35725dM144339d.mo144428z());
            sb2.append(C36700v0.f136561e);
            Class<?> componentType = C38917b.m158879e(interfaceC35725dM144339d).getComponentType();
            C35645f0.m144275o(componentType, "kotlinClass.java.componentType");
            sb2.append(C38917b.m158883i(componentType).mo144428z());
            sb2.append(C36700v0.f136562f);
            strMo144428z = sb2.toString();
        } else {
            strMo144428z = interfaceC35725dM144339d.mo144428z();
        }
        throw new IllegalArgumentException("Argument #" + i11 + C34207e.f129636e + str + " is not of the required type " + strMo144428z);
    }

    /* renamed from: k */
    public static final Object m145088k(Object obj, Class<?> cls) {
        if (obj instanceof Class) {
            return null;
        }
        if (obj instanceof InterfaceC35725d) {
            obj = C38917b.m158879e((InterfaceC35725d) obj);
        } else if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Class[]) {
                return null;
            }
            if (objArr instanceof InterfaceC35725d[]) {
                C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                InterfaceC35725d[] interfaceC35725dArr = (InterfaceC35725d[]) obj;
                ArrayList arrayList = new ArrayList(interfaceC35725dArr.length);
                for (InterfaceC35725d interfaceC35725d : interfaceC35725dArr) {
                    arrayList.add(C38917b.m158879e(interfaceC35725d));
                }
                obj = arrayList.toArray(new Class[0]);
            } else {
                obj = objArr;
            }
        }
        if (cls.isInstance(obj)) {
            return obj;
        }
        return null;
    }

    /* renamed from: g */
    public static final int m145084g(InterfaceC35477f0<Integer> interfaceC35477f0) {
        return interfaceC35477f0.getValue().intValue();
    }

    /* renamed from: h */
    public static final String m145085h(InterfaceC35477f0<String> interfaceC35477f0) {
        return interfaceC35477f0.getValue();
    }
}
