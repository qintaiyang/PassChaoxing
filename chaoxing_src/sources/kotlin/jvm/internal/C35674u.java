package kotlin.jvm.internal;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCollectionToArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionToArray.kt\nkotlin/jvm/internal/CollectionToArray\n*L\n1#1,88:1\n63#1,22:89\n63#1,22:111\n*S KotlinDebug\n*F\n+ 1 CollectionToArray.kt\nkotlin/jvm/internal/CollectionToArray\n*L\n22#1:89,22\n37#1:111,22\n*E\n"})
@InterfaceC38925j(name = "CollectionToArray")
/* renamed from: kotlin.jvm.internal.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35674u {

    /* renamed from: a */
    @NotNull
    public static final Object[] f133709a = new Object[0];

    /* renamed from: b */
    public static final int f133710b = 2147483645;

    @InterfaceC38925j(name = "toArray")
    @NotNull
    @InterfaceC35700o(message = "This function will be made internal in a future release")
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.9")
    /* renamed from: a */
    public static final Object[] m144434a(@NotNull Collection<?> collection) {
        C35645f0.m144276p(collection, "collection");
        int size = collection.size();
        if (size == 0) {
            return f133709a;
        }
        Iterator<?> it = collection.iterator();
        if (!it.hasNext()) {
            return f133709a;
        }
        Object[] objArrCopyOf = new Object[size];
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            objArrCopyOf[i11] = it.next();
            if (i12 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i13 = ((i12 * 3) + 1) >>> 1;
                if (i13 <= i12) {
                    i13 = 2147483645;
                    if (i12 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i13);
                C35645f0.m144275o(objArrCopyOf, "copyOf(...)");
            } else if (!it.hasNext()) {
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i12);
                C35645f0.m144275o(objArrCopyOf2, "copyOf(...)");
                return objArrCopyOf2;
            }
            i11 = i12;
        }
    }

    @InterfaceC38925j(name = "toArray")
    @NotNull
    @InterfaceC35700o(message = "This function will be made internal in a future release")
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.9")
    /* renamed from: b */
    public static final Object[] m144435b(@NotNull Collection<?> collection, @Nullable Object[] objArr) throws NegativeArraySizeException {
        Object[] objArrCopyOf;
        C35645f0.m144276p(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i11 = 0;
        if (size != 0) {
            Iterator<?> it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    C35645f0.m144274n(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i12 = i11 + 1;
                    objArrCopyOf[i11] = it.next();
                    if (i12 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i13 = ((i12 * 3) + 1) >>> 1;
                        if (i13 <= i12) {
                            i13 = 2147483645;
                            if (i12 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i13);
                        C35645f0.m144275o(objArrCopyOf, "copyOf(...)");
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf == objArr) {
                            objArr[i12] = null;
                            return objArr;
                        }
                        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i12);
                        C35645f0.m144275o(objArrCopyOf2, "copyOf(...)");
                        return objArrCopyOf2;
                    }
                    i11 = i12;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* renamed from: c */
    public static final Object[] m144436c(Collection<?> collection, InterfaceC39199a<Object[]> interfaceC39199a, InterfaceC39210l<? super Integer, Object[]> interfaceC39210l, InterfaceC39214p<? super Object[], ? super Integer, Object[]> interfaceC39214p) {
        int size = collection.size();
        if (size == 0) {
            return interfaceC39199a.invoke();
        }
        Iterator<?> it = collection.iterator();
        if (!it.hasNext()) {
            return interfaceC39199a.invoke();
        }
        Object[] objArrInvoke = interfaceC39210l.invoke(Integer.valueOf(size));
        int i11 = 0;
        ?? CopyOf = objArrInvoke;
        while (true) {
            int i12 = i11 + 1;
            CopyOf[i11] = it.next();
            if (i12 >= CopyOf.length) {
                if (!it.hasNext()) {
                    return CopyOf;
                }
                int i13 = ((i12 * 3) + 1) >>> 1;
                if (i13 <= i12) {
                    i13 = 2147483645;
                    if (i12 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                CopyOf = Arrays.copyOf((Object[]) CopyOf, i13);
                C35645f0.m144275o(CopyOf, "copyOf(...)");
            } else if (!it.hasNext()) {
                return interfaceC39214p.invoke(CopyOf, Integer.valueOf(i12));
            }
            i11 = i12;
            CopyOf = CopyOf;
        }
    }
}
