package kotlin.collections;

import b50.C2880g;
import j50.InterfaceC35063f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.C35471e2;
import kotlin.C35487h2;
import kotlin.C35632j1;
import kotlin.C35708q1;
import kotlin.C36744u1;
import kotlin.C36763y1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.Pair;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nArrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrays.kt\nkotlin/collections/ArraysKt__ArraysKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n1#2:166\n*E\n"})
/* renamed from: kotlin.collections.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35404p extends C35401o {
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @InterfaceC38925j(name = "contentDeepEquals")
    /* renamed from: g */
    public static final <T> boolean m142816g(@Nullable T[] tArr, @Nullable T[] tArr2) {
        if (tArr == tArr2) {
            return true;
        }
        if (tArr == 0 || tArr2 == 0 || tArr.length != tArr2.length) {
            return false;
        }
        int length = tArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            Object[] objArr = tArr[i11];
            Object[] objArr2 = tArr2[i11];
            if (objArr != objArr2) {
                if (objArr == 0 || objArr2 == 0) {
                    return false;
                }
                if ((objArr instanceof Object[]) && (objArr2 instanceof Object[])) {
                    if (!m142816g(objArr, objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof byte[]) && (objArr2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) objArr, (byte[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof short[]) && (objArr2 instanceof short[])) {
                    if (!Arrays.equals((short[]) objArr, (short[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof int[]) && (objArr2 instanceof int[])) {
                    if (!Arrays.equals((int[]) objArr, (int[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof long[]) && (objArr2 instanceof long[])) {
                    if (!Arrays.equals((long[]) objArr, (long[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof float[]) && (objArr2 instanceof float[])) {
                    if (!Arrays.equals((float[]) objArr, (float[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof double[]) && (objArr2 instanceof double[])) {
                    if (!Arrays.equals((double[]) objArr, (double[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof char[]) && (objArr2 instanceof char[])) {
                    if (!Arrays.equals((char[]) objArr, (char[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof boolean[]) && (objArr2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) objArr, (boolean[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof C35708q1) && (objArr2 instanceof C35708q1)) {
                    if (!C2880g.m3593Y0(((C35708q1) objArr).m144743A(), ((C35708q1) objArr2).m144743A())) {
                        return false;
                    }
                } else if ((objArr instanceof C35471e2) && (objArr2 instanceof C35471e2)) {
                    if (!C2880g.m3565W0(((C35471e2) objArr).m143644A(), ((C35471e2) objArr2).m143644A())) {
                        return false;
                    }
                } else if ((objArr instanceof C36744u1) && (objArr2 instanceof C36744u1)) {
                    if (!C2880g.m3579X0(((C36744u1) objArr).m150855A(), ((C36744u1) objArr2).m150855A())) {
                        return false;
                    }
                } else if ((objArr instanceof C36763y1) && (objArr2 instanceof C36763y1)) {
                    if (!C2880g.m3607Z0(((C36763y1) objArr).m150996A(), ((C36763y1) objArr2).m150996A())) {
                        return false;
                    }
                } else if (!C35645f0.m144267g(objArr, objArr2)) {
                    return false;
                }
            }
        }
        return true;
    }

    @InterfaceC38925j(name = "contentDeepToString")
    @NotNull
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: h */
    public static final <T> String m142817h(@Nullable T[] tArr) {
        if (tArr == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder((C41577u.m168251B(tArr.length, 429496729) * 5) + 2);
        m142818i(tArr, sb2, new ArrayList());
        return sb2.toString();
    }

    @NotNull
    /* renamed from: j */
    public static final <T> List<T> m142819j(@NotNull T[][] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        int length = 0;
        for (T[] tArr2 : tArr) {
            length += tArr2.length;
        }
        ArrayList arrayList = new ArrayList(length);
        for (T[] tArr3 : tArr) {
            C35396m0.m142731u0(arrayList, tArr3);
        }
        return arrayList;
    }

    /* JADX WARN: Incorrect types in method signature: <C:[Ljava/lang/Object;:TR;R:Ljava/lang/Object;>(TC;Lq50/a<+TR;>;)TR; */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: k */
    public static final Object m142820k(Object[] objArr, InterfaceC39199a defaultValue) {
        C35645f0.m144276p(defaultValue, "defaultValue");
        return objArr.length == 0 ? defaultValue.invoke() : objArr;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: l */
    public static final boolean m142821l(Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    @NotNull
    /* renamed from: m */
    public static final <T, R> Pair<List<T>, List<R>> m142822m(@NotNull Pair<? extends T, ? extends R>[] pairArr) {
        C35645f0.m144276p(pairArr, "<this>");
        ArrayList arrayList = new ArrayList(pairArr.length);
        ArrayList arrayList2 = new ArrayList(pairArr.length);
        for (Pair<? extends T, ? extends R> pair : pairArr) {
            arrayList.add(pair.getFirst());
            arrayList2.add(pair.getSecond());
        }
        return C35632j1.m144207a(arrayList, arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static final <T> void m142818i(T[] tArr, StringBuilder sb2, List<Object[]> list) {
        if (list.contains(tArr)) {
            sb2.append("[...]");
            return;
        }
        list.add(tArr);
        sb2.append('[');
        int length = tArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 != 0) {
                sb2.append(", ");
            }
            Object[] objArr = tArr[i11];
            if (objArr == 0) {
                sb2.append("null");
            } else if (objArr instanceof Object[]) {
                m142818i(objArr, sb2, list);
                C35487h2 c35487h2 = C35487h2.f133515a;
            } else if (objArr instanceof byte[]) {
                String string = Arrays.toString((byte[]) objArr);
                C35645f0.m144275o(string, "toString(...)");
                sb2.append(string);
            } else if (objArr instanceof short[]) {
                String string2 = Arrays.toString((short[]) objArr);
                C35645f0.m144275o(string2, "toString(...)");
                sb2.append(string2);
            } else if (objArr instanceof int[]) {
                String string3 = Arrays.toString((int[]) objArr);
                C35645f0.m144275o(string3, "toString(...)");
                sb2.append(string3);
            } else if (objArr instanceof long[]) {
                String string4 = Arrays.toString((long[]) objArr);
                C35645f0.m144275o(string4, "toString(...)");
                sb2.append(string4);
            } else if (objArr instanceof float[]) {
                String string5 = Arrays.toString((float[]) objArr);
                C35645f0.m144275o(string5, "toString(...)");
                sb2.append(string5);
            } else if (objArr instanceof double[]) {
                String string6 = Arrays.toString((double[]) objArr);
                C35645f0.m144275o(string6, "toString(...)");
                sb2.append(string6);
            } else if (objArr instanceof char[]) {
                String string7 = Arrays.toString((char[]) objArr);
                C35645f0.m144275o(string7, "toString(...)");
                sb2.append(string7);
            } else if (objArr instanceof boolean[]) {
                String string8 = Arrays.toString((boolean[]) objArr);
                C35645f0.m144275o(string8, "toString(...)");
                sb2.append(string8);
            } else if (objArr instanceof C35708q1) {
                sb2.append(C2880g.m3677e1(((C35708q1) objArr).m144743A()));
            } else if (objArr instanceof C35471e2) {
                sb2.append(C2880g.m3705g1(((C35471e2) objArr).m143644A()));
            } else if (objArr instanceof C36744u1) {
                sb2.append(C2880g.m3691f1(((C36744u1) objArr).m150855A()));
            } else if (objArr instanceof C36763y1) {
                sb2.append(C2880g.m3719h1(((C36763y1) objArr).m150996A()));
            } else {
                sb2.append(objArr.toString());
            }
        }
        sb2.append(']');
        list.remove(C35381h0.m142537L(list));
    }
}
