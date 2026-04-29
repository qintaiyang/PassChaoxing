package b50;

import j50.InterfaceC35063f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.C35467d2;
import kotlin.C35471e2;
import kotlin.C35487h2;
import kotlin.C35632j1;
import kotlin.C35705p1;
import kotlin.C35708q1;
import kotlin.C36649t1;
import kotlin.C36744u1;
import kotlin.C36760x1;
import kotlin.C36763y1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36586s0;
import kotlin.InterfaceC36755w;
import kotlin.InterfaceC36765z0;
import kotlin.Pair;
import kotlin.collections.AbstractC35368d;
import kotlin.collections.C35340a0;
import kotlin.collections.C35341a1;
import kotlin.collections.C35342a2;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35396m0;
import kotlin.collections.C35402o0;
import kotlin.collections.C35407q;
import kotlin.collections.C35411r0;
import kotlin.collections.C35435z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\n_UArrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _UArrays.kt\nkotlin/collections/unsigned/UArraysKt___UArraysKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,11074:1\n3824#1:11124\n3832#1:11125\n3840#1:11126\n3848#1:11127\n3824#1:11128\n3832#1:11129\n3840#1:11130\n3848#1:11131\n3824#1:11132\n3832#1:11133\n3840#1:11134\n3848#1:11135\n3824#1:11192\n3832#1:11193\n3840#1:11194\n3848#1:11195\n3824#1:11196\n3832#1:11197\n3840#1:11198\n3848#1:11199\n3824#1:11200\n3832#1:11201\n3840#1:11202\n3848#1:11203\n3824#1:11204\n3832#1:11205\n3840#1:11206\n3848#1:11207\n3824#1:11208\n3832#1:11209\n3840#1:11210\n3848#1:11211\n3824#1:11212\n3832#1:11213\n3840#1:11214\n3848#1:11215\n3824#1:11216\n3832#1:11217\n3840#1:11218\n3848#1:11219\n3824#1:11220\n3832#1:11221\n3840#1:11222\n3848#1:11223\n3824#1:11224\n3832#1:11225\n3840#1:11226\n3848#1:11227\n3824#1:11228\n3832#1:11229\n3840#1:11230\n3848#1:11231\n3824#1:11232\n3832#1:11233\n3840#1:11234\n3848#1:11235\n3824#1:11236\n3832#1:11237\n3840#1:11238\n3848#1:11239\n3824#1:11240\n3832#1:11241\n3840#1:11242\n3848#1:11243\n3824#1:11244\n3832#1:11245\n3840#1:11246\n3848#1:11247\n3824#1:11248\n3832#1:11249\n3840#1:11250\n3848#1:11251\n3824#1:11252\n3832#1:11253\n3840#1:11254\n3848#1:11255\n3824#1:11256\n3832#1:11257\n3840#1:11258\n3848#1:11259\n3824#1:11260\n3832#1:11261\n3840#1:11262\n3848#1:11263\n3824#1:11264\n3832#1:11265\n3840#1:11266\n3848#1:11267\n3824#1:11268\n3832#1:11269\n3840#1:11270\n3848#1:11271\n3824#1:11272\n3832#1:11273\n3840#1:11274\n3848#1:11275\n3824#1:11276\n3832#1:11277\n3840#1:11278\n3848#1:11279\n3824#1:11280\n3832#1:11281\n3840#1:11282\n3848#1:11283\n3824#1:11284\n3832#1:11285\n3840#1:11286\n3848#1:11287\n3824#1:11288\n3832#1:11289\n3840#1:11290\n3848#1:11291\n3824#1:11292\n3832#1:11293\n3840#1:11294\n3848#1:11295\n3824#1:11296\n3832#1:11297\n3840#1:11298\n3848#1:11299\n3824#1:11300\n3832#1:11301\n3840#1:11302\n3848#1:11303\n3824#1:11304\n3832#1:11305\n3840#1:11306\n3848#1:11307\n3824#1:11308\n3832#1:11309\n3840#1:11310\n3848#1:11311\n3824#1:11312\n3832#1:11313\n3840#1:11314\n3848#1:11315\n3824#1:11316\n3832#1:11317\n3840#1:11318\n3848#1:11319\n3824#1:11320\n3832#1:11321\n3840#1:11322\n3848#1:11323\n3824#1:11324\n3832#1:11325\n3840#1:11326\n3848#1:11327\n3824#1:11328\n3832#1:11329\n3840#1:11330\n3848#1:11331\n3824#1:11332\n3832#1:11333\n3840#1:11334\n3848#1:11335\n3824#1:11336\n3832#1:11337\n3840#1:11338\n3848#1:11339\n3824#1:11340\n3832#1:11341\n3840#1:11342\n3848#1:11343\n1718#2,6:11075\n1730#2,6:11081\n1694#2,6:11087\n1706#2,6:11093\n1826#2,6:11099\n1838#2,6:11105\n1802#2,6:11111\n1814#2,6:11117\n1#3:11123\n382#4,7:11136\n382#4,7:11143\n382#4,7:11150\n382#4,7:11157\n382#4,7:11164\n382#4,7:11171\n382#4,7:11178\n382#4,7:11185\n*S KotlinDebug\n*F\n+ 1 _UArrays.kt\nkotlin/collections/unsigned/UArraysKt___UArraysKt\n*L\n1735#1:11124\n1752#1:11125\n1769#1:11126\n1786#1:11127\n2563#1:11128\n2580#1:11129\n2597#1:11130\n2614#1:11131\n2930#1:11132\n2946#1:11133\n2962#1:11134\n2978#1:11135\n5622#1:11192\n5642#1:11193\n5662#1:11194\n5682#1:11195\n5703#1:11196\n5725#1:11197\n5747#1:11198\n5769#1:11199\n5884#1:11200\n5905#1:11201\n5926#1:11202\n5947#1:11203\n5976#1:11204\n6012#1:11205\n6048#1:11206\n6084#1:11207\n6116#1:11208\n6148#1:11209\n6180#1:11210\n6212#1:11211\n6244#1:11212\n6269#1:11213\n6294#1:11214\n6319#1:11215\n6344#1:11216\n6369#1:11217\n6394#1:11218\n6419#1:11219\n6444#1:11220\n6471#1:11221\n6498#1:11222\n6525#1:11223\n6550#1:11224\n6573#1:11225\n6596#1:11226\n6619#1:11227\n6642#1:11228\n6665#1:11229\n6688#1:11230\n6711#1:11231\n6734#1:11232\n6759#1:11233\n6784#1:11234\n6809#1:11235\n6836#1:11236\n6863#1:11237\n6890#1:11238\n6917#1:11239\n6942#1:11240\n6967#1:11241\n6992#1:11242\n7017#1:11243\n7036#1:11244\n7053#1:11245\n7070#1:11246\n7087#1:11247\n7106#1:11248\n7125#1:11249\n7144#1:11250\n7163#1:11251\n7178#1:11252\n7193#1:11253\n7208#1:11254\n7223#1:11255\n7244#1:11256\n7265#1:11257\n7286#1:11258\n7307#1:11259\n7336#1:11260\n7372#1:11261\n7408#1:11262\n7444#1:11263\n7476#1:11264\n7508#1:11265\n7540#1:11266\n7572#1:11267\n7604#1:11268\n7629#1:11269\n7654#1:11270\n7679#1:11271\n7704#1:11272\n7729#1:11273\n7754#1:11274\n7779#1:11275\n7804#1:11276\n7831#1:11277\n7858#1:11278\n7885#1:11279\n7910#1:11280\n7933#1:11281\n7956#1:11282\n7979#1:11283\n8002#1:11284\n8025#1:11285\n8048#1:11286\n8071#1:11287\n8094#1:11288\n8119#1:11289\n8144#1:11290\n8169#1:11291\n8196#1:11292\n8223#1:11293\n8250#1:11294\n8277#1:11295\n8302#1:11296\n8327#1:11297\n8352#1:11298\n8377#1:11299\n8396#1:11300\n8413#1:11301\n8430#1:11302\n8447#1:11303\n8466#1:11304\n8485#1:11305\n8504#1:11306\n8523#1:11307\n8538#1:11308\n8553#1:11309\n8568#1:11310\n8583#1:11311\n8801#1:11312\n8826#1:11313\n8851#1:11314\n8876#1:11315\n8901#1:11316\n8926#1:11317\n8951#1:11318\n8976#1:11319\n9000#1:11320\n9024#1:11321\n9048#1:11322\n9072#1:11323\n9096#1:11324\n9120#1:11325\n9144#1:11326\n9168#1:11327\n9190#1:11328\n9215#1:11329\n9240#1:11330\n9265#1:11331\n9290#1:11332\n9316#1:11333\n9342#1:11334\n9368#1:11335\n9393#1:11336\n9418#1:11337\n9443#1:11338\n9468#1:11339\n9493#1:11340\n9517#1:11341\n9541#1:11342\n9565#1:11343\n841#1:11075,6\n851#1:11081,6\n861#1:11087,6\n871#1:11093,6\n881#1:11099,6\n891#1:11105,6\n901#1:11111,6\n911#1:11117,6\n4840#1:11136,7\n4860#1:11143,7\n4880#1:11150,7\n4900#1:11157,7\n4921#1:11164,7\n4942#1:11171,7\n4963#1:11178,7\n4984#1:11185,7\n*E\n"})
/* renamed from: b50.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2880g extends C2875b {
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: W0 */
    public static boolean m3565W0(@Nullable short[] sArr, @Nullable short[] sArr2) {
        if (sArr == null) {
            sArr = null;
        }
        if (sArr2 == null) {
            sArr2 = null;
        }
        return Arrays.equals(sArr, sArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: X0 */
    public static boolean m3579X0(@Nullable int[] iArr, @Nullable int[] iArr2) {
        if (iArr == null) {
            iArr = null;
        }
        if (iArr2 == null) {
            iArr2 = null;
        }
        return Arrays.equals(iArr, iArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: Y0 */
    public static boolean m3593Y0(@Nullable byte[] bArr, @Nullable byte[] bArr2) {
        if (bArr == null) {
            bArr = null;
        }
        if (bArr2 == null) {
            bArr2 = null;
        }
        return Arrays.equals(bArr, bArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: Z0 */
    public static boolean m3607Z0(@Nullable long[] jArr, @Nullable long[] jArr2) {
        if (jArr == null) {
            jArr = null;
        }
        if (jArr2 == null) {
            jArr2 = null;
        }
        return Arrays.equals(jArr, jArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: A0 */
    public static final <V, M extends Map<? super C36760x1, ? super V>> M m3278A0(long[] associateWithTo, M destination, InterfaceC39210l<? super C36760x1, ? extends V> valueSelector) {
        C35645f0.m144276p(associateWithTo, "$this$associateWithTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        int iM150989s = C36763y1.m150989s(associateWithTo);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(associateWithTo, i11);
            destination.put(C36760x1.m150942b(jM150988o), valueSelector.invoke(C36760x1.m150942b(jM150988o)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: A1 */
    public static final short[] m3279A1(short[] copyOfRange, int i11, int i12) {
        C35645f0.m144276p(copyOfRange, "$this$copyOfRange");
        return C35471e2.m143631h(C35407q.m143038m1(copyOfRange, i11, i12));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: A2 */
    public static final List<C36649t1> m3280A2(int[] filterNot, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(filterNot, "$this$filterNot");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM150848s = C36744u1.m150848s(filterNot);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(filterNot, i11);
            if (!predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                arrayList.add(C36649t1.m149654b(iM150847o));
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: A3 */
    public static final <R> R m3281A3(int[] fold, R r11, InterfaceC39214p<? super R, ? super C36649t1, ? extends R> operation) {
        C35645f0.m144276p(fold, "$this$fold");
        C35645f0.m144276p(operation, "operation");
        int iM150848s = C36744u1.m150848s(fold);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            r11 = operation.invoke(r11, C36649t1.m149654b(C36744u1.m150847o(fold, i11)));
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: A4 */
    public static final <K> Map<K, List<C36649t1>> m3282A4(int[] groupBy, InterfaceC39210l<? super C36649t1, ? extends K> keySelector) {
        C35645f0.m144276p(groupBy, "$this$groupBy");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM150848s = C36744u1.m150848s(groupBy);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(groupBy, i11);
            K kInvoke = keySelector.invoke(C36649t1.m149654b(iM150847o));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(C36649t1.m149654b(iM150847o));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: A5 */
    public static final <R, C extends Collection<? super R>> C m3283A5(byte[] mapIndexedTo, C destination, InterfaceC39214p<? super Integer, ? super C35705p1, ? extends R> transform) {
        C35645f0.m144276p(mapIndexedTo, "$this$mapIndexedTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM144736s = C35708q1.m144736s(mapIndexedTo);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM144736s) {
            destination.add(transform.invoke(Integer.valueOf(i12), C35705p1.m144691b(C35708q1.m144735o(mapIndexedTo, i11))));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow-U")
    @InterfaceC36755w
    /* renamed from: A6 */
    public static final long m3284A6(@NotNull long[] max) {
        C35645f0.m144276p(max, "$this$max");
        if (C36763y1.m150992w(max)) {
            throw new NoSuchElementException();
        }
        long jM150988o = C36763y1.m150988o(max, 0);
        int iM140881Ee = C35340a0.m140881Ee(max);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long jM150988o2 = C36763y1.m150988o(max, i11);
                if (Long.compare(jM150988o ^ Long.MIN_VALUE, jM150988o2 ^ Long.MIN_VALUE) < 0) {
                    jM150988o = jM150988o2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return jM150988o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: A7 */
    public static final C36760x1 m3285A7(@NotNull long[] minOrNull) {
        C35645f0.m144276p(minOrNull, "$this$minOrNull");
        if (C36763y1.m150992w(minOrNull)) {
            return null;
        }
        long jM150988o = C36763y1.m150988o(minOrNull, 0);
        int iM140881Ee = C35340a0.m140881Ee(minOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long jM150988o2 = C36763y1.m150988o(minOrNull, i11);
                if (Long.compare(jM150988o ^ Long.MIN_VALUE, jM150988o2 ^ Long.MIN_VALUE) > 0) {
                    jM150988o = jM150988o2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return C36760x1.m150942b(jM150988o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: A8 */
    public static final C35705p1 m3286A8(byte[] randomOrNull) {
        C35645f0.m144276p(randomOrNull, "$this$randomOrNull");
        return m3325D8(randomOrNull, Random.Default);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: A9 */
    public static final long[] m3287A9(long[] reversedArray) {
        C35645f0.m144276p(reversedArray, "$this$reversedArray");
        return C36763y1.m150983h(C35340a0.m140958Gr(reversedArray));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Aa */
    public static final List<C35467d2> m3288Aa(@NotNull short[] slice, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(slice, "$this$slice");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(C35467d2.m143588b(C35471e2.m143636o(slice, it.next().intValue())));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Ab */
    public static final long m3289Ab(long[] sum) {
        C35645f0.m144276p(sum, "$this$sum");
        return C36760x1.m150955j(C35340a0.m142022nw(sum));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Ac */
    public static final long[] m3290Ac(long[] toLongArray) {
        C35645f0.m144276p(toLongArray, "$this$toLongArray");
        long[] jArrCopyOf = Arrays.copyOf(toLongArray, toLongArray.length);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: B0 */
    public static final <V, M extends Map<? super C35467d2, ? super V>> M m3291B0(short[] associateWithTo, M destination, InterfaceC39210l<? super C35467d2, ? extends V> valueSelector) {
        C35645f0.m144276p(associateWithTo, "$this$associateWithTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        int iM143637s = C35471e2.m143637s(associateWithTo);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(associateWithTo, i11);
            destination.put(C35467d2.m143588b(sM143636o), valueSelector.invoke(C35467d2.m143588b(sM143636o)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: B1 */
    public static final int[] m3292B1(int[] copyOfRange, int i11, int i12) {
        C35645f0.m144276p(copyOfRange, "$this$copyOfRange");
        return C36744u1.m150842h(C35407q.m143023j1(copyOfRange, i11, i12));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: B2 */
    public static final List<C35467d2> m3293B2(short[] filterNot, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(filterNot, "$this$filterNot");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM143637s = C35471e2.m143637s(filterNot);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(filterNot, i11);
            if (!predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                arrayList.add(C35467d2.m143588b(sM143636o));
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: B3 */
    public static final <R> R m3294B3(short[] fold, R r11, InterfaceC39214p<? super R, ? super C35467d2, ? extends R> operation) {
        C35645f0.m144276p(fold, "$this$fold");
        C35645f0.m144276p(operation, "operation");
        int iM143637s = C35471e2.m143637s(fold);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            r11 = operation.invoke(r11, C35467d2.m143588b(C35471e2.m143636o(fold, i11)));
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: B4 */
    public static final <K> Map<K, List<C35467d2>> m3295B4(short[] groupBy, InterfaceC39210l<? super C35467d2, ? extends K> keySelector) {
        C35645f0.m144276p(groupBy, "$this$groupBy");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM143637s = C35471e2.m143637s(groupBy);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(groupBy, i11);
            K kInvoke = keySelector.invoke(C35467d2.m143588b(sM143636o));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(C35467d2.m143588b(sM143636o));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: B5 */
    public static final <R, C extends Collection<? super R>> C m3296B5(long[] mapIndexedTo, C destination, InterfaceC39214p<? super Integer, ? super C36760x1, ? extends R> transform) {
        C35645f0.m144276p(mapIndexedTo, "$this$mapIndexedTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM150989s = C36763y1.m150989s(mapIndexedTo);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150989s) {
            destination.add(transform.invoke(Integer.valueOf(i12), C36760x1.m150942b(C36763y1.m150988o(mapIndexedTo, i11))));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow-U")
    @InterfaceC36755w
    /* renamed from: B6 */
    public static final short m3297B6(@NotNull short[] max) {
        C35645f0.m144276p(max, "$this$max");
        if (C35471e2.m143640w(max)) {
            throw new NoSuchElementException();
        }
        short sM143636o = C35471e2.m143636o(max, 0);
        int iM140945Ge = C35340a0.m140945Ge(max);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short sM143636o2 = C35471e2.m143636o(max, i11);
                if (C35645f0.m144280t(sM143636o & C35467d2.f133506d, 65535 & sM143636o2) < 0) {
                    sM143636o = sM143636o2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return sM143636o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: B7 */
    public static final C35467d2 m3298B7(@NotNull short[] minOrNull) {
        C35645f0.m144276p(minOrNull, "$this$minOrNull");
        if (C35471e2.m143640w(minOrNull)) {
            return null;
        }
        short sM143636o = C35471e2.m143636o(minOrNull, 0);
        int iM140945Ge = C35340a0.m140945Ge(minOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short sM143636o2 = C35471e2.m143636o(minOrNull, i11);
                if (C35645f0.m144280t(sM143636o & C35467d2.f133506d, 65535 & sM143636o2) > 0) {
                    sM143636o = sM143636o2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return C35467d2.m143588b(sM143636o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: B8 */
    public static final C36760x1 m3299B8(@NotNull long[] randomOrNull, @NotNull Random random) {
        C35645f0.m144276p(randomOrNull, "$this$randomOrNull");
        C35645f0.m144276p(random, "random");
        if (C36763y1.m150992w(randomOrNull)) {
            return null;
        }
        return C36760x1.m150942b(C36763y1.m150988o(randomOrNull, random.nextInt(C36763y1.m150989s(randomOrNull))));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: B9 */
    public static final short[] m3300B9(short[] reversedArray) {
        C35645f0.m144276p(reversedArray, "$this$reversedArray");
        return C35471e2.m143631h(C35340a0.m141022Ir(reversedArray));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Ba */
    public static final List<C35705p1> m3301Ba(@NotNull byte[] slice, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(slice, "$this$slice");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(C35705p1.m144691b(C35708q1.m144735o(slice, it.next().intValue())));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Bb */
    public static final int m3302Bb(short[] sum) {
        C35645f0.m144276p(sum, "$this$sum");
        int iM149667j = C36649t1.m149667j(0);
        int iM143637s = C35471e2.m143637s(sum);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            iM149667j = C36649t1.m149667j(iM149667j + C36649t1.m149667j(C35471e2.m143636o(sum, i11) & C35467d2.f133506d));
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Bc */
    public static final short[] m3303Bc(short[] toShortArray) {
        C35645f0.m144276p(toShortArray, "$this$toShortArray");
        short[] sArrCopyOf = Arrays.copyOf(toShortArray, toShortArray.length);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: C0 */
    public static final int m3304C0(int[] component1) {
        C35645f0.m144276p(component1, "$this$component1");
        return C36744u1.m150847o(component1, 0);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: C1 */
    public static final int m3305C1(byte[] count, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(count, "$this$count");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(count);
        int i11 = 0;
        for (int i12 = 0; i12 < iM144736s; i12++) {
            if (predicate.invoke(C35705p1.m144691b(C35708q1.m144735o(count, i12))).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: C2 */
    public static final <C extends Collection<? super C36760x1>> C m3306C2(long[] filterNotTo, C destination, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(filterNotTo, "$this$filterNotTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(filterNotTo);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(filterNotTo, i11);
            if (!predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                destination.add(C36760x1.m150942b(jM150988o));
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: C3 */
    public static final <R> R m3307C3(byte[] foldIndexed, R r11, InterfaceC39215q<? super Integer, ? super R, ? super C35705p1, ? extends R> operation) {
        C35645f0.m144276p(foldIndexed, "$this$foldIndexed");
        C35645f0.m144276p(operation, "operation");
        int iM144736s = C35708q1.m144736s(foldIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM144736s) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, C35705p1.m144691b(C35708q1.m144735o(foldIndexed, i11)));
            i11++;
            i12++;
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: C4 */
    public static final <K, M extends Map<? super K, List<C36649t1>>> M m3308C4(int[] groupByTo, M destination, InterfaceC39210l<? super C36649t1, ? extends K> keySelector) {
        C35645f0.m144276p(groupByTo, "$this$groupByTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        int iM150848s = C36744u1.m150848s(groupByTo);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(groupByTo, i11);
            K kInvoke = keySelector.invoke(C36649t1.m149654b(iM150847o));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(C36649t1.m149654b(iM150847o));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: C5 */
    public static final <R, C extends Collection<? super R>> C m3309C5(long[] mapTo, C destination, InterfaceC39210l<? super C36760x1, ? extends R> transform) {
        C35645f0.m144276p(mapTo, "$this$mapTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM150989s = C36763y1.m150989s(mapTo);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            destination.add(transform.invoke(C36760x1.m150942b(C36763y1.m150988o(mapTo, i11))));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: C6 */
    public static final C35705p1 m3310C6(@NotNull byte[] maxWithOrNull, @NotNull Comparator<? super C35705p1> comparator) {
        C35645f0.m144276p(maxWithOrNull, "$this$maxWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        if (C35708q1.m144739w(maxWithOrNull)) {
            return null;
        }
        byte bM144735o = C35708q1.m144735o(maxWithOrNull, 0);
        int iM142388ze = C35340a0.m142388ze(maxWithOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte bM144735o2 = C35708q1.m144735o(maxWithOrNull, i11);
                if (comparator.compare(C35705p1.m144691b(bM144735o), C35705p1.m144691b(bM144735o2)) < 0) {
                    bM144735o = bM144735o2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return C35705p1.m144691b(bM144735o);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow-U")
    @InterfaceC36755w
    /* renamed from: C7 */
    public static final byte m3311C7(@NotNull byte[] min) {
        C35645f0.m144276p(min, "$this$min");
        if (C35708q1.m144739w(min)) {
            throw new NoSuchElementException();
        }
        byte bM144735o = C35708q1.m144735o(min, 0);
        int iM142388ze = C35340a0.m142388ze(min);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte bM144735o2 = C35708q1.m144735o(min, i11);
                if (C35645f0.m144280t(bM144735o & 255, bM144735o2 & 255) > 0) {
                    bM144735o = bM144735o2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return bM144735o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: C8 */
    public static final C36760x1 m3312C8(long[] randomOrNull) {
        C35645f0.m144276p(randomOrNull, "$this$randomOrNull");
        return m3299B8(randomOrNull, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: C9 */
    public static final <R> List<R> m3313C9(long[] runningFold, R r11, InterfaceC39214p<? super R, ? super C36760x1, ? extends R> operation) {
        C35645f0.m144276p(runningFold, "$this$runningFold");
        C35645f0.m144276p(operation, "operation");
        if (C36763y1.m150992w(runningFold)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C36763y1.m150989s(runningFold) + 1);
        arrayList.add(r11);
        int iM150989s = C36763y1.m150989s(runningFold);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            r11 = operation.invoke(r11, C36760x1.m150942b(C36763y1.m150988o(runningFold, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Ca */
    public static final List<C35467d2> m3314Ca(@NotNull short[] slice, @NotNull C41568l indices) {
        C35645f0.m144276p(slice, "$this$slice");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C2875b.m3239d(C35471e2.m143631h(C35407q.m143038m1(slice, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1)));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: Cb */
    public static final int m3315Cb(byte[] sumBy, InterfaceC39210l<? super C35705p1, C36649t1> selector) {
        C35645f0.m144276p(sumBy, "$this$sumBy");
        C35645f0.m144276p(selector, "selector");
        int iM144736s = C35708q1.m144736s(sumBy);
        int iM149667j = 0;
        for (int i11 = 0; i11 < iM144736s; i11++) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(C35705p1.m144691b(C35708q1.m144735o(sumBy, i11))).m149692q0());
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Cc */
    public static final C36649t1[] m3316Cc(@NotNull int[] toTypedArray) {
        C35645f0.m144276p(toTypedArray, "$this$toTypedArray");
        int iM150848s = C36744u1.m150848s(toTypedArray);
        C36649t1[] c36649t1Arr = new C36649t1[iM150848s];
        for (int i11 = 0; i11 < iM150848s; i11++) {
            c36649t1Arr[i11] = C36649t1.m149654b(C36744u1.m150847o(toTypedArray, i11));
        }
        return c36649t1Arr;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: D0 */
    public static final byte m3317D0(byte[] component1) {
        C35645f0.m144276p(component1, "$this$component1");
        return C35708q1.m144735o(component1, 0);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: D1 */
    public static final int m3318D1(long[] count, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(count, "$this$count");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(count);
        int i11 = 0;
        for (int i12 = 0; i12 < iM150989s; i12++) {
            if (predicate.invoke(C36760x1.m150942b(C36763y1.m150988o(count, i12))).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: D2 */
    public static final <C extends Collection<? super C35467d2>> C m3319D2(short[] filterNotTo, C destination, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(filterNotTo, "$this$filterNotTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(filterNotTo);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(filterNotTo, i11);
            if (!predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                destination.add(C35467d2.m143588b(sM143636o));
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: D3 */
    public static final <R> R m3320D3(short[] foldIndexed, R r11, InterfaceC39215q<? super Integer, ? super R, ? super C35467d2, ? extends R> operation) {
        C35645f0.m144276p(foldIndexed, "$this$foldIndexed");
        C35645f0.m144276p(operation, "operation");
        int iM143637s = C35471e2.m143637s(foldIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM143637s) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, C35467d2.m143588b(C35471e2.m143636o(foldIndexed, i11)));
            i11++;
            i12++;
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: D4 */
    public static final <K, M extends Map<? super K, List<C35705p1>>> M m3321D4(byte[] groupByTo, M destination, InterfaceC39210l<? super C35705p1, ? extends K> keySelector) {
        C35645f0.m144276p(groupByTo, "$this$groupByTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        int iM144736s = C35708q1.m144736s(groupByTo);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(groupByTo, i11);
            K kInvoke = keySelector.invoke(C35705p1.m144691b(bM144735o));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(C35705p1.m144691b(bM144735o));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: D5 */
    public static final <R, C extends Collection<? super R>> C m3322D5(short[] mapTo, C destination, InterfaceC39210l<? super C35467d2, ? extends R> transform) {
        C35645f0.m144276p(mapTo, "$this$mapTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM143637s = C35471e2.m143637s(mapTo);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            destination.add(transform.invoke(C35467d2.m143588b(C35471e2.m143636o(mapTo, i11))));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: D6 */
    public static final C36649t1 m3323D6(@NotNull int[] maxWithOrNull, @NotNull Comparator<? super C36649t1> comparator) {
        C35645f0.m144276p(maxWithOrNull, "$this$maxWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        if (C36744u1.m150851w(maxWithOrNull)) {
            return null;
        }
        int iM150847o = C36744u1.m150847o(maxWithOrNull, 0);
        int iM140849De = C35340a0.m140849De(maxWithOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int iM150847o2 = C36744u1.m150847o(maxWithOrNull, i11);
                if (comparator.compare(C36649t1.m149654b(iM150847o), C36649t1.m149654b(iM150847o2)) < 0) {
                    iM150847o = iM150847o2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return C36649t1.m149654b(iM150847o);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow-U")
    @InterfaceC36755w
    /* renamed from: D7 */
    public static final int m3324D7(@NotNull int[] min) {
        C35645f0.m144276p(min, "$this$min");
        if (C36744u1.m150851w(min)) {
            throw new NoSuchElementException();
        }
        int iM150847o = C36744u1.m150847o(min, 0);
        int iM140849De = C35340a0.m140849De(min);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int iM150847o2 = C36744u1.m150847o(min, i11);
                if (Integer.compare(iM150847o ^ Integer.MIN_VALUE, iM150847o2 ^ Integer.MIN_VALUE) > 0) {
                    iM150847o = iM150847o2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return iM150847o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: D8 */
    public static final C35705p1 m3325D8(@NotNull byte[] randomOrNull, @NotNull Random random) {
        C35645f0.m144276p(randomOrNull, "$this$randomOrNull");
        C35645f0.m144276p(random, "random");
        if (C35708q1.m144739w(randomOrNull)) {
            return null;
        }
        return C35705p1.m144691b(C35708q1.m144735o(randomOrNull, random.nextInt(C35708q1.m144736s(randomOrNull))));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: D9 */
    public static final <R> List<R> m3326D9(byte[] runningFold, R r11, InterfaceC39214p<? super R, ? super C35705p1, ? extends R> operation) {
        C35645f0.m144276p(runningFold, "$this$runningFold");
        C35645f0.m144276p(operation, "operation");
        if (C35708q1.m144739w(runningFold)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C35708q1.m144736s(runningFold) + 1);
        arrayList.add(r11);
        int iM144736s = C35708q1.m144736s(runningFold);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            r11 = operation.invoke(r11, C35705p1.m144691b(C35708q1.m144735o(runningFold, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Da */
    public static final List<C36760x1> m3327Da(@NotNull long[] slice, @NotNull C41568l indices) {
        C35645f0.m144276p(slice, "$this$slice");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C2875b.m3238c(C36763y1.m150983h(C35407q.m143028k1(slice, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1)));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: Db */
    public static final int m3328Db(long[] sumBy, InterfaceC39210l<? super C36760x1, C36649t1> selector) {
        C35645f0.m144276p(sumBy, "$this$sumBy");
        C35645f0.m144276p(selector, "selector");
        int iM150989s = C36763y1.m150989s(sumBy);
        int iM149667j = 0;
        for (int i11 = 0; i11 < iM150989s; i11++) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(C36760x1.m150942b(C36763y1.m150988o(sumBy, i11))).m149692q0());
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Dc */
    public static final C35705p1[] m3329Dc(@NotNull byte[] toTypedArray) {
        C35645f0.m144276p(toTypedArray, "$this$toTypedArray");
        int iM144736s = C35708q1.m144736s(toTypedArray);
        C35705p1[] c35705p1Arr = new C35705p1[iM144736s];
        for (int i11 = 0; i11 < iM144736s; i11++) {
            c35705p1Arr[i11] = C35705p1.m144691b(C35708q1.m144735o(toTypedArray, i11));
        }
        return c35705p1Arr;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: E0 */
    public static final long m3330E0(long[] component1) {
        C35645f0.m144276p(component1, "$this$component1");
        return C36763y1.m150988o(component1, 0);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: E1 */
    public static final int m3331E1(int[] count, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(count, "$this$count");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(count);
        int i11 = 0;
        for (int i12 = 0; i12 < iM150848s; i12++) {
            if (predicate.invoke(C36649t1.m149654b(C36744u1.m150847o(count, i12))).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: E2 */
    public static final <C extends Collection<? super C36649t1>> C m3332E2(int[] filterNotTo, C destination, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(filterNotTo, "$this$filterNotTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(filterNotTo);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(filterNotTo, i11);
            if (!predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                destination.add(C36649t1.m149654b(iM150847o));
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: E3 */
    public static final <R> R m3333E3(long[] foldIndexed, R r11, InterfaceC39215q<? super Integer, ? super R, ? super C36760x1, ? extends R> operation) {
        C35645f0.m144276p(foldIndexed, "$this$foldIndexed");
        C35645f0.m144276p(operation, "operation");
        int iM150989s = C36763y1.m150989s(foldIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150989s) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, C36760x1.m150942b(C36763y1.m150988o(foldIndexed, i11)));
            i11++;
            i12++;
        }
        return r11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: E4 */
    public static final <K, V, M extends Map<? super K, List<V>>> M m3334E4(int[] groupByTo, M destination, InterfaceC39210l<? super C36649t1, ? extends K> keySelector, InterfaceC39210l<? super C36649t1, ? extends V> valueTransform) {
        C35645f0.m144276p(groupByTo, "$this$groupByTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        int iM150848s = C36744u1.m150848s(groupByTo);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(groupByTo, i11);
            K kInvoke = keySelector.invoke(C36649t1.m149654b(iM150847o));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(C36649t1.m149654b(iM150847o)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: E5 */
    public static final <R, C extends Collection<? super R>> C m3335E5(int[] mapTo, C destination, InterfaceC39210l<? super C36649t1, ? extends R> transform) {
        C35645f0.m144276p(mapTo, "$this$mapTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM150848s = C36744u1.m150848s(mapTo);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            destination.add(transform.invoke(C36649t1.m149654b(C36744u1.m150847o(mapTo, i11))));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: E6 */
    public static final C35467d2 m3336E6(@NotNull short[] maxWithOrNull, @NotNull Comparator<? super C35467d2> comparator) {
        C35645f0.m144276p(maxWithOrNull, "$this$maxWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        if (C35471e2.m143640w(maxWithOrNull)) {
            return null;
        }
        short sM143636o = C35471e2.m143636o(maxWithOrNull, 0);
        int iM140945Ge = C35340a0.m140945Ge(maxWithOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short sM143636o2 = C35471e2.m143636o(maxWithOrNull, i11);
                if (comparator.compare(C35467d2.m143588b(sM143636o), C35467d2.m143588b(sM143636o2)) < 0) {
                    sM143636o = sM143636o2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return C35467d2.m143588b(sM143636o);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow-U")
    @InterfaceC36755w
    /* renamed from: E7 */
    public static final long m3337E7(@NotNull long[] min) {
        C35645f0.m144276p(min, "$this$min");
        if (C36763y1.m150992w(min)) {
            throw new NoSuchElementException();
        }
        long jM150988o = C36763y1.m150988o(min, 0);
        int iM140881Ee = C35340a0.m140881Ee(min);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long jM150988o2 = C36763y1.m150988o(min, i11);
                if (Long.compare(jM150988o ^ Long.MIN_VALUE, jM150988o2 ^ Long.MIN_VALUE) > 0) {
                    jM150988o = jM150988o2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return jM150988o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: E8 */
    public static final C35467d2 m3338E8(short[] randomOrNull) {
        C35645f0.m144276p(randomOrNull, "$this$randomOrNull");
        return m3351F8(randomOrNull, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: E9 */
    public static final <R> List<R> m3339E9(int[] runningFold, R r11, InterfaceC39214p<? super R, ? super C36649t1, ? extends R> operation) {
        C35645f0.m144276p(runningFold, "$this$runningFold");
        C35645f0.m144276p(operation, "operation");
        if (C36744u1.m150851w(runningFold)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C36744u1.m150848s(runningFold) + 1);
        arrayList.add(r11);
        int iM150848s = C36744u1.m150848s(runningFold);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            r11 = operation.invoke(r11, C36649t1.m149654b(C36744u1.m150847o(runningFold, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Ea */
    public static final List<C35705p1> m3340Ea(@NotNull byte[] slice, @NotNull C41568l indices) {
        C35645f0.m144276p(slice, "$this$slice");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C2875b.m3237b(C35708q1.m144730h(C35407q.m143003f1(slice, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1)));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: Eb */
    public static final int m3341Eb(int[] sumBy, InterfaceC39210l<? super C36649t1, C36649t1> selector) {
        C35645f0.m144276p(sumBy, "$this$sumBy");
        C35645f0.m144276p(selector, "selector");
        int iM150848s = C36744u1.m150848s(sumBy);
        int iM149667j = 0;
        for (int i11 = 0; i11 < iM150848s; i11++) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(C36649t1.m149654b(C36744u1.m150847o(sumBy, i11))).m149692q0());
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Ec */
    public static final C36760x1[] m3342Ec(@NotNull long[] toTypedArray) {
        C35645f0.m144276p(toTypedArray, "$this$toTypedArray");
        int iM150989s = C36763y1.m150989s(toTypedArray);
        C36760x1[] c36760x1Arr = new C36760x1[iM150989s];
        for (int i11 = 0; i11 < iM150989s; i11++) {
            c36760x1Arr[i11] = C36760x1.m150942b(C36763y1.m150988o(toTypedArray, i11));
        }
        return c36760x1Arr;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: F0 */
    public static final short m3343F0(short[] component1) {
        C35645f0.m144276p(component1, "$this$component1");
        return C35471e2.m143636o(component1, 0);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: F1 */
    public static final int m3344F1(short[] count, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(count, "$this$count");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(count);
        int i11 = 0;
        for (int i12 = 0; i12 < iM143637s; i12++) {
            if (predicate.invoke(C35467d2.m143588b(C35471e2.m143636o(count, i12))).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: F2 */
    public static final <C extends Collection<? super C35705p1>> C m3345F2(byte[] filterNotTo, C destination, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(filterNotTo, "$this$filterNotTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(filterNotTo);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(filterNotTo, i11);
            if (!predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                destination.add(C35705p1.m144691b(bM144735o));
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: F3 */
    public static final <R> R m3346F3(int[] foldIndexed, R r11, InterfaceC39215q<? super Integer, ? super R, ? super C36649t1, ? extends R> operation) {
        C35645f0.m144276p(foldIndexed, "$this$foldIndexed");
        C35645f0.m144276p(operation, "operation");
        int iM150848s = C36744u1.m150848s(foldIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150848s) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, C36649t1.m149654b(C36744u1.m150847o(foldIndexed, i11)));
            i11++;
            i12++;
        }
        return r11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: F4 */
    public static final <K, V, M extends Map<? super K, List<V>>> M m3347F4(long[] groupByTo, M destination, InterfaceC39210l<? super C36760x1, ? extends K> keySelector, InterfaceC39210l<? super C36760x1, ? extends V> valueTransform) {
        C35645f0.m144276p(groupByTo, "$this$groupByTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        int iM150989s = C36763y1.m150989s(groupByTo);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(groupByTo, i11);
            K kInvoke = keySelector.invoke(C36760x1.m150942b(jM150988o));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(C36760x1.m150942b(jM150988o)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: F5 */
    public static final <R, C extends Collection<? super R>> C m3348F5(byte[] mapTo, C destination, InterfaceC39210l<? super C35705p1, ? extends R> transform) {
        C35645f0.m144276p(mapTo, "$this$mapTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM144736s = C35708q1.m144736s(mapTo);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            destination.add(transform.invoke(C35705p1.m144691b(C35708q1.m144735o(mapTo, i11))));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: F6 */
    public static final C36760x1 m3349F6(@NotNull long[] maxWithOrNull, @NotNull Comparator<? super C36760x1> comparator) {
        C35645f0.m144276p(maxWithOrNull, "$this$maxWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        if (C36763y1.m150992w(maxWithOrNull)) {
            return null;
        }
        long jM150988o = C36763y1.m150988o(maxWithOrNull, 0);
        int iM140881Ee = C35340a0.m140881Ee(maxWithOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long jM150988o2 = C36763y1.m150988o(maxWithOrNull, i11);
                if (comparator.compare(C36760x1.m150942b(jM150988o), C36760x1.m150942b(jM150988o2)) < 0) {
                    jM150988o = jM150988o2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return C36760x1.m150942b(jM150988o);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow-U")
    @InterfaceC36755w
    /* renamed from: F7 */
    public static final short m3350F7(@NotNull short[] min) {
        C35645f0.m144276p(min, "$this$min");
        if (C35471e2.m143640w(min)) {
            throw new NoSuchElementException();
        }
        short sM143636o = C35471e2.m143636o(min, 0);
        int iM140945Ge = C35340a0.m140945Ge(min);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short sM143636o2 = C35471e2.m143636o(min, i11);
                if (C35645f0.m144280t(sM143636o & C35467d2.f133506d, 65535 & sM143636o2) > 0) {
                    sM143636o = sM143636o2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return sM143636o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: F8 */
    public static final C35467d2 m3351F8(@NotNull short[] randomOrNull, @NotNull Random random) {
        C35645f0.m144276p(randomOrNull, "$this$randomOrNull");
        C35645f0.m144276p(random, "random");
        if (C35471e2.m143640w(randomOrNull)) {
            return null;
        }
        return C35467d2.m143588b(C35471e2.m143636o(randomOrNull, random.nextInt(C35471e2.m143637s(randomOrNull))));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: F9 */
    public static final <R> List<R> m3352F9(short[] runningFold, R r11, InterfaceC39214p<? super R, ? super C35467d2, ? extends R> operation) {
        C35645f0.m144276p(runningFold, "$this$runningFold");
        C35645f0.m144276p(operation, "operation");
        if (C35471e2.m143640w(runningFold)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C35471e2.m143637s(runningFold) + 1);
        arrayList.add(r11);
        int iM143637s = C35471e2.m143637s(runningFold);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            r11 = operation.invoke(r11, C35467d2.m143588b(C35471e2.m143636o(runningFold, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Fa */
    public static final List<C36649t1> m3353Fa(@NotNull int[] slice, @NotNull C41568l indices) {
        C35645f0.m144276p(slice, "$this$slice");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C2875b.m3236a(C36744u1.m150842h(C35407q.m143023j1(slice, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1)));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: Fb */
    public static final int m3354Fb(short[] sumBy, InterfaceC39210l<? super C35467d2, C36649t1> selector) {
        C35645f0.m144276p(sumBy, "$this$sumBy");
        C35645f0.m144276p(selector, "selector");
        int iM143637s = C35471e2.m143637s(sumBy);
        int iM149667j = 0;
        for (int i11 = 0; i11 < iM143637s; i11++) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(C35467d2.m143588b(C35471e2.m143636o(sumBy, i11))).m149692q0());
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Fc */
    public static final C35467d2[] m3355Fc(@NotNull short[] toTypedArray) {
        C35645f0.m144276p(toTypedArray, "$this$toTypedArray");
        int iM143637s = C35471e2.m143637s(toTypedArray);
        C35467d2[] c35467d2Arr = new C35467d2[iM143637s];
        for (int i11 = 0; i11 < iM143637s; i11++) {
            c35467d2Arr[i11] = C35467d2.m143588b(C35471e2.m143636o(toTypedArray, i11));
        }
        return c35467d2Arr;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: G0 */
    public static final int m3356G0(int[] component2) {
        C35645f0.m144276p(component2, "$this$component2");
        return C36744u1.m150847o(component2, 1);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: G1 */
    public static final List<C35705p1> m3357G1(@NotNull byte[] drop, int i11) {
        C35645f0.m144276p(drop, "$this$drop");
        if (i11 >= 0) {
            return m3800mc(drop, C41577u.m168385u(C35708q1.m144736s(drop) - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: G2 */
    public static final <C extends Collection<? super C36760x1>> C m3358G2(long[] filterTo, C destination, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(filterTo, "$this$filterTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(filterTo);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(filterTo, i11);
            if (predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                destination.add(C36760x1.m150942b(jM150988o));
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: G3 */
    public static final <R> R m3359G3(long[] foldRight, R r11, InterfaceC39214p<? super C36760x1, ? super R, ? extends R> operation) {
        C35645f0.m144276p(foldRight, "$this$foldRight");
        C35645f0.m144276p(operation, "operation");
        for (int iM140881Ee = C35340a0.m140881Ee(foldRight); iM140881Ee >= 0; iM140881Ee--) {
            r11 = operation.invoke(C36760x1.m150942b(C36763y1.m150988o(foldRight, iM140881Ee)), r11);
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: G4 */
    public static final <K, M extends Map<? super K, List<C36760x1>>> M m3360G4(long[] groupByTo, M destination, InterfaceC39210l<? super C36760x1, ? extends K> keySelector) {
        C35645f0.m144276p(groupByTo, "$this$groupByTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        int iM150989s = C36763y1.m150989s(groupByTo);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(groupByTo, i11);
            K kInvoke = keySelector.invoke(C36760x1.m150942b(jM150988o));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(C36760x1.m150942b(jM150988o));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: G5 */
    public static final <R extends Comparable<? super R>> C35705p1 m3361G5(byte[] maxByOrNull, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(maxByOrNull, "$this$maxByOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(maxByOrNull)) {
            return null;
        }
        byte bM144735o = C35708q1.m144735o(maxByOrNull, 0);
        int iM142388ze = C35340a0.m142388ze(maxByOrNull);
        if (iM142388ze == 0) {
            return C35705p1.m144691b(bM144735o);
        }
        R rInvoke = selector.invoke(C35705p1.m144691b(bM144735o));
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte bM144735o2 = C35708q1.m144735o(maxByOrNull, i11);
                R rInvoke2 = selector.invoke(C35705p1.m144691b(bM144735o2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    bM144735o = bM144735o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return C35705p1.m144691b(bM144735o);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow-U")
    @InterfaceC36755w
    /* renamed from: G6 */
    public static final byte m3362G6(@NotNull byte[] maxWith, @NotNull Comparator<? super C35705p1> comparator) {
        C35645f0.m144276p(maxWith, "$this$maxWith");
        C35645f0.m144276p(comparator, "comparator");
        if (C35708q1.m144739w(maxWith)) {
            throw new NoSuchElementException();
        }
        byte bM144735o = C35708q1.m144735o(maxWith, 0);
        int iM142388ze = C35340a0.m142388ze(maxWith);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte bM144735o2 = C35708q1.m144735o(maxWith, i11);
                if (comparator.compare(C35705p1.m144691b(bM144735o), C35705p1.m144691b(bM144735o2)) < 0) {
                    bM144735o = bM144735o2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return bM144735o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: G7 */
    public static final C35705p1 m3363G7(@NotNull byte[] minWithOrNull, @NotNull Comparator<? super C35705p1> comparator) {
        C35645f0.m144276p(minWithOrNull, "$this$minWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        if (C35708q1.m144739w(minWithOrNull)) {
            return null;
        }
        byte bM144735o = C35708q1.m144735o(minWithOrNull, 0);
        int iM142388ze = C35340a0.m142388ze(minWithOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte bM144735o2 = C35708q1.m144735o(minWithOrNull, i11);
                if (comparator.compare(C35705p1.m144691b(bM144735o), C35705p1.m144691b(bM144735o2)) > 0) {
                    bM144735o = bM144735o2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return C35705p1.m144691b(bM144735o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: G8 */
    public static final byte m3364G8(byte[] reduce, InterfaceC39214p<? super C35705p1, ? super C35705p1, C35705p1> operation) {
        C35645f0.m144276p(reduce, "$this$reduce");
        C35645f0.m144276p(operation, "operation");
        if (C35708q1.m144739w(reduce)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bM144735o = C35708q1.m144735o(reduce, 0);
        int iM142388ze = C35340a0.m142388ze(reduce);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                bM144735o = operation.invoke(C35705p1.m144691b(bM144735o), C35705p1.m144691b(C35708q1.m144735o(reduce, i11))).m144727o0();
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return bM144735o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: G9 */
    public static final <R> List<R> m3365G9(byte[] runningFoldIndexed, R r11, InterfaceC39215q<? super Integer, ? super R, ? super C35705p1, ? extends R> operation) {
        C35645f0.m144276p(runningFoldIndexed, "$this$runningFoldIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C35708q1.m144739w(runningFoldIndexed)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C35708q1.m144736s(runningFoldIndexed) + 1);
        arrayList.add(r11);
        int iM144736s = C35708q1.m144736s(runningFoldIndexed);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, C35705p1.m144691b(C35708q1.m144735o(runningFoldIndexed, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Ga */
    public static final int[] m3366Ga(@NotNull int[] sliceArray, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(sliceArray, "$this$sliceArray");
        C35645f0.m144276p(indices, "indices");
        return C36744u1.m150842h(C35340a0.m142084pu(sliceArray, indices));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: Gb */
    public static final double m3367Gb(byte[] sumByDouble, InterfaceC39210l<? super C35705p1, Double> selector) {
        C35645f0.m144276p(sumByDouble, "$this$sumByDouble");
        C35645f0.m144276p(selector, "selector");
        int iM144736s = C35708q1.m144736s(sumByDouble);
        double dDoubleValue = 0.0d;
        for (int i11 = 0; i11 < iM144736s; i11++) {
            dDoubleValue += selector.invoke(C35705p1.m144691b(C35708q1.m144735o(sumByDouble, i11))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Gc */
    public static final byte[] m3368Gc(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        return C35708q1.m144730h(bArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: H0 */
    public static final byte m3369H0(byte[] component2) {
        C35645f0.m144276p(component2, "$this$component2");
        return C35708q1.m144735o(component2, 1);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: H1 */
    public static final List<C35467d2> m3370H1(@NotNull short[] drop, int i11) {
        C35645f0.m144276p(drop, "$this$drop");
        if (i11 >= 0) {
            return m3814nc(drop, C41577u.m168385u(C35471e2.m143637s(drop) - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: H2 */
    public static final <C extends Collection<? super C35467d2>> C m3371H2(short[] filterTo, C destination, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(filterTo, "$this$filterTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(filterTo);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(filterTo, i11);
            if (predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                destination.add(C35467d2.m143588b(sM143636o));
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: H3 */
    public static final <R> R m3372H3(byte[] foldRight, R r11, InterfaceC39214p<? super C35705p1, ? super R, ? extends R> operation) {
        C35645f0.m144276p(foldRight, "$this$foldRight");
        C35645f0.m144276p(operation, "operation");
        for (int iM142388ze = C35340a0.m142388ze(foldRight); iM142388ze >= 0; iM142388ze--) {
            r11 = operation.invoke(C35705p1.m144691b(C35708q1.m144735o(foldRight, iM142388ze)), r11);
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: H4 */
    public static final <K, M extends Map<? super K, List<C35467d2>>> M m3373H4(short[] groupByTo, M destination, InterfaceC39210l<? super C35467d2, ? extends K> keySelector) {
        C35645f0.m144276p(groupByTo, "$this$groupByTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        int iM143637s = C35471e2.m143637s(groupByTo);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(groupByTo, i11);
            K kInvoke = keySelector.invoke(C35467d2.m143588b(sM143636o));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(C35467d2.m143588b(sM143636o));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: H5 */
    public static final <R extends Comparable<? super R>> C36760x1 m3374H5(long[] maxByOrNull, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(maxByOrNull, "$this$maxByOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(maxByOrNull)) {
            return null;
        }
        long jM150988o = C36763y1.m150988o(maxByOrNull, 0);
        int iM140881Ee = C35340a0.m140881Ee(maxByOrNull);
        if (iM140881Ee == 0) {
            return C36760x1.m150942b(jM150988o);
        }
        R rInvoke = selector.invoke(C36760x1.m150942b(jM150988o));
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long jM150988o2 = C36763y1.m150988o(maxByOrNull, i11);
                R rInvoke2 = selector.invoke(C36760x1.m150942b(jM150988o2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    jM150988o = jM150988o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return C36760x1.m150942b(jM150988o);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow-U")
    @InterfaceC36755w
    /* renamed from: H6 */
    public static final int m3375H6(@NotNull int[] maxWith, @NotNull Comparator<? super C36649t1> comparator) {
        C35645f0.m144276p(maxWith, "$this$maxWith");
        C35645f0.m144276p(comparator, "comparator");
        if (C36744u1.m150851w(maxWith)) {
            throw new NoSuchElementException();
        }
        int iM150847o = C36744u1.m150847o(maxWith, 0);
        int iM140849De = C35340a0.m140849De(maxWith);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int iM150847o2 = C36744u1.m150847o(maxWith, i11);
                if (comparator.compare(C36649t1.m149654b(iM150847o), C36649t1.m149654b(iM150847o2)) < 0) {
                    iM150847o = iM150847o2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return iM150847o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: H7 */
    public static final C36649t1 m3376H7(@NotNull int[] minWithOrNull, @NotNull Comparator<? super C36649t1> comparator) {
        C35645f0.m144276p(minWithOrNull, "$this$minWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        if (C36744u1.m150851w(minWithOrNull)) {
            return null;
        }
        int iM150847o = C36744u1.m150847o(minWithOrNull, 0);
        int iM140849De = C35340a0.m140849De(minWithOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int iM150847o2 = C36744u1.m150847o(minWithOrNull, i11);
                if (comparator.compare(C36649t1.m149654b(iM150847o), C36649t1.m149654b(iM150847o2)) > 0) {
                    iM150847o = iM150847o2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return C36649t1.m149654b(iM150847o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: H8 */
    public static final int m3377H8(int[] reduce, InterfaceC39214p<? super C36649t1, ? super C36649t1, C36649t1> operation) {
        C35645f0.m144276p(reduce, "$this$reduce");
        C35645f0.m144276p(operation, "operation");
        if (C36744u1.m150851w(reduce)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iM150847o = C36744u1.m150847o(reduce, 0);
        int iM140849De = C35340a0.m140849De(reduce);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                iM150847o = operation.invoke(C36649t1.m149654b(iM150847o), C36649t1.m149654b(C36744u1.m150847o(reduce, i11))).m149692q0();
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return iM150847o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: H9 */
    public static final <R> List<R> m3378H9(short[] runningFoldIndexed, R r11, InterfaceC39215q<? super Integer, ? super R, ? super C35467d2, ? extends R> operation) {
        C35645f0.m144276p(runningFoldIndexed, "$this$runningFoldIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C35471e2.m143640w(runningFoldIndexed)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C35471e2.m143637s(runningFoldIndexed) + 1);
        arrayList.add(r11);
        int iM143637s = C35471e2.m143637s(runningFoldIndexed);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, C35467d2.m143588b(C35471e2.m143636o(runningFoldIndexed, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Ha */
    public static final short[] m3379Ha(@NotNull short[] sliceArray, @NotNull C41568l indices) {
        C35645f0.m144276p(sliceArray, "$this$sliceArray");
        C35645f0.m144276p(indices, "indices");
        return C35471e2.m143631h(C35340a0.m142308wu(sliceArray, indices));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: Hb */
    public static final double m3380Hb(long[] sumByDouble, InterfaceC39210l<? super C36760x1, Double> selector) {
        C35645f0.m144276p(sumByDouble, "$this$sumByDouble");
        C35645f0.m144276p(selector, "selector");
        int iM150989s = C36763y1.m150989s(sumByDouble);
        double dDoubleValue = 0.0d;
        for (int i11 = 0; i11 < iM150989s; i11++) {
            dDoubleValue += selector.invoke(C36760x1.m150942b(C36763y1.m150988o(sumByDouble, i11))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Hc */
    public static final byte[] m3381Hc(@NotNull C35705p1[] c35705p1Arr) {
        C35645f0.m144276p(c35705p1Arr, "<this>");
        int length = c35705p1Arr.length;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = c35705p1Arr[i11].m144727o0();
        }
        return C35708q1.m144730h(bArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: I0 */
    public static final long m3382I0(long[] component2) {
        C35645f0.m144276p(component2, "$this$component2");
        return C36763y1.m150988o(component2, 1);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: I1 */
    public static final List<C36649t1> m3383I1(@NotNull int[] drop, int i11) {
        C35645f0.m144276p(drop, "$this$drop");
        if (i11 >= 0) {
            return m3828oc(drop, C41577u.m168385u(C36744u1.m150848s(drop) - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: I2 */
    public static final <C extends Collection<? super C36649t1>> C m3384I2(int[] filterTo, C destination, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(filterTo, "$this$filterTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(filterTo);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(filterTo, i11);
            if (predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                destination.add(C36649t1.m149654b(iM150847o));
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: I3 */
    public static final <R> R m3385I3(int[] foldRight, R r11, InterfaceC39214p<? super C36649t1, ? super R, ? extends R> operation) {
        C35645f0.m144276p(foldRight, "$this$foldRight");
        C35645f0.m144276p(operation, "operation");
        for (int iM140849De = C35340a0.m140849De(foldRight); iM140849De >= 0; iM140849De--) {
            r11 = operation.invoke(C36649t1.m149654b(C36744u1.m150847o(foldRight, iM140849De)), r11);
        }
        return r11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: I4 */
    public static final <K, V, M extends Map<? super K, List<V>>> M m3386I4(short[] groupByTo, M destination, InterfaceC39210l<? super C35467d2, ? extends K> keySelector, InterfaceC39210l<? super C35467d2, ? extends V> valueTransform) {
        C35645f0.m144276p(groupByTo, "$this$groupByTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        int iM143637s = C35471e2.m143637s(groupByTo);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(groupByTo, i11);
            K kInvoke = keySelector.invoke(C35467d2.m143588b(sM143636o));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(C35467d2.m143588b(sM143636o)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: I5 */
    public static final <R extends Comparable<? super R>> C36649t1 m3387I5(int[] maxByOrNull, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(maxByOrNull, "$this$maxByOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(maxByOrNull)) {
            return null;
        }
        int iM150847o = C36744u1.m150847o(maxByOrNull, 0);
        int iM140849De = C35340a0.m140849De(maxByOrNull);
        if (iM140849De == 0) {
            return C36649t1.m149654b(iM150847o);
        }
        R rInvoke = selector.invoke(C36649t1.m149654b(iM150847o));
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int iM150847o2 = C36744u1.m150847o(maxByOrNull, i11);
                R rInvoke2 = selector.invoke(C36649t1.m149654b(iM150847o2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    iM150847o = iM150847o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return C36649t1.m149654b(iM150847o);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow-U")
    @InterfaceC36755w
    /* renamed from: I6 */
    public static final long m3388I6(@NotNull long[] maxWith, @NotNull Comparator<? super C36760x1> comparator) {
        C35645f0.m144276p(maxWith, "$this$maxWith");
        C35645f0.m144276p(comparator, "comparator");
        if (C36763y1.m150992w(maxWith)) {
            throw new NoSuchElementException();
        }
        long jM150988o = C36763y1.m150988o(maxWith, 0);
        int iM140881Ee = C35340a0.m140881Ee(maxWith);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long jM150988o2 = C36763y1.m150988o(maxWith, i11);
                if (comparator.compare(C36760x1.m150942b(jM150988o), C36760x1.m150942b(jM150988o2)) < 0) {
                    jM150988o = jM150988o2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return jM150988o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: I7 */
    public static final C35467d2 m3389I7(@NotNull short[] minWithOrNull, @NotNull Comparator<? super C35467d2> comparator) {
        C35645f0.m144276p(minWithOrNull, "$this$minWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        if (C35471e2.m143640w(minWithOrNull)) {
            return null;
        }
        short sM143636o = C35471e2.m143636o(minWithOrNull, 0);
        int iM140945Ge = C35340a0.m140945Ge(minWithOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short sM143636o2 = C35471e2.m143636o(minWithOrNull, i11);
                if (comparator.compare(C35467d2.m143588b(sM143636o), C35467d2.m143588b(sM143636o2)) > 0) {
                    sM143636o = sM143636o2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return C35467d2.m143588b(sM143636o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: I8 */
    public static final long m3390I8(long[] reduce, InterfaceC39214p<? super C36760x1, ? super C36760x1, C36760x1> operation) {
        C35645f0.m144276p(reduce, "$this$reduce");
        C35645f0.m144276p(operation, "operation");
        if (C36763y1.m150992w(reduce)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jM150988o = C36763y1.m150988o(reduce, 0);
        int iM140881Ee = C35340a0.m140881Ee(reduce);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                jM150988o = operation.invoke(C36760x1.m150942b(jM150988o), C36760x1.m150942b(C36763y1.m150988o(reduce, i11))).m150980q0();
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return jM150988o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: I9 */
    public static final <R> List<R> m3391I9(long[] runningFoldIndexed, R r11, InterfaceC39215q<? super Integer, ? super R, ? super C36760x1, ? extends R> operation) {
        C35645f0.m144276p(runningFoldIndexed, "$this$runningFoldIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C36763y1.m150992w(runningFoldIndexed)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C36763y1.m150989s(runningFoldIndexed) + 1);
        arrayList.add(r11);
        int iM150989s = C36763y1.m150989s(runningFoldIndexed);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, C36760x1.m150942b(C36763y1.m150988o(runningFoldIndexed, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Ia */
    public static final long[] m3392Ia(@NotNull long[] sliceArray, @NotNull C41568l indices) {
        C35645f0.m144276p(sliceArray, "$this$sliceArray");
        C35645f0.m144276p(indices, "indices");
        return C36763y1.m150983h(C35340a0.m142180su(sliceArray, indices));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: Ib */
    public static final double m3393Ib(int[] sumByDouble, InterfaceC39210l<? super C36649t1, Double> selector) {
        C35645f0.m144276p(sumByDouble, "$this$sumByDouble");
        C35645f0.m144276p(selector, "selector");
        int iM150848s = C36744u1.m150848s(sumByDouble);
        double dDoubleValue = 0.0d;
        for (int i11 = 0; i11 < iM150848s; i11++) {
            dDoubleValue += selector.invoke(C36649t1.m149654b(C36744u1.m150847o(sumByDouble, i11))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Ic */
    public static final int[] m3394Ic(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        return C36744u1.m150842h(iArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: J0 */
    public static final short m3395J0(short[] component2) {
        C35645f0.m144276p(component2, "$this$component2");
        return C35471e2.m143636o(component2, 1);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: J1 */
    public static final List<C36760x1> m3396J1(@NotNull long[] drop, int i11) {
        C35645f0.m144276p(drop, "$this$drop");
        if (i11 >= 0) {
            return m3842pc(drop, C41577u.m168385u(C36763y1.m150989s(drop) - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: J2 */
    public static final <C extends Collection<? super C35705p1>> C m3397J2(byte[] filterTo, C destination, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(filterTo, "$this$filterTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(filterTo);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(filterTo, i11);
            if (predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                destination.add(C35705p1.m144691b(bM144735o));
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: J3 */
    public static final <R> R m3398J3(short[] foldRight, R r11, InterfaceC39214p<? super C35467d2, ? super R, ? extends R> operation) {
        C35645f0.m144276p(foldRight, "$this$foldRight");
        C35645f0.m144276p(operation, "operation");
        for (int iM140945Ge = C35340a0.m140945Ge(foldRight); iM140945Ge >= 0; iM140945Ge--) {
            r11 = operation.invoke(C35467d2.m143588b(C35471e2.m143636o(foldRight, iM140945Ge)), r11);
        }
        return r11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: J4 */
    public static final <K, V, M extends Map<? super K, List<V>>> M m3399J4(byte[] groupByTo, M destination, InterfaceC39210l<? super C35705p1, ? extends K> keySelector, InterfaceC39210l<? super C35705p1, ? extends V> valueTransform) {
        C35645f0.m144276p(groupByTo, "$this$groupByTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        int iM144736s = C35708q1.m144736s(groupByTo);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(groupByTo, i11);
            K kInvoke = keySelector.invoke(C35705p1.m144691b(bM144735o));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(C35705p1.m144691b(bM144735o)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: J5 */
    public static final <R extends Comparable<? super R>> C35467d2 m3400J5(short[] maxByOrNull, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(maxByOrNull, "$this$maxByOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(maxByOrNull)) {
            return null;
        }
        short sM143636o = C35471e2.m143636o(maxByOrNull, 0);
        int iM140945Ge = C35340a0.m140945Ge(maxByOrNull);
        if (iM140945Ge == 0) {
            return C35467d2.m143588b(sM143636o);
        }
        R rInvoke = selector.invoke(C35467d2.m143588b(sM143636o));
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short sM143636o2 = C35471e2.m143636o(maxByOrNull, i11);
                R rInvoke2 = selector.invoke(C35467d2.m143588b(sM143636o2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    sM143636o = sM143636o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return C35467d2.m143588b(sM143636o);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow-U")
    @InterfaceC36755w
    /* renamed from: J6 */
    public static final short m3401J6(@NotNull short[] maxWith, @NotNull Comparator<? super C35467d2> comparator) {
        C35645f0.m144276p(maxWith, "$this$maxWith");
        C35645f0.m144276p(comparator, "comparator");
        if (C35471e2.m143640w(maxWith)) {
            throw new NoSuchElementException();
        }
        short sM143636o = C35471e2.m143636o(maxWith, 0);
        int iM140945Ge = C35340a0.m140945Ge(maxWith);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short sM143636o2 = C35471e2.m143636o(maxWith, i11);
                if (comparator.compare(C35467d2.m143588b(sM143636o), C35467d2.m143588b(sM143636o2)) < 0) {
                    sM143636o = sM143636o2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return sM143636o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: J7 */
    public static final C36760x1 m3402J7(@NotNull long[] minWithOrNull, @NotNull Comparator<? super C36760x1> comparator) {
        C35645f0.m144276p(minWithOrNull, "$this$minWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        if (C36763y1.m150992w(minWithOrNull)) {
            return null;
        }
        long jM150988o = C36763y1.m150988o(minWithOrNull, 0);
        int iM140881Ee = C35340a0.m140881Ee(minWithOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long jM150988o2 = C36763y1.m150988o(minWithOrNull, i11);
                if (comparator.compare(C36760x1.m150942b(jM150988o), C36760x1.m150942b(jM150988o2)) > 0) {
                    jM150988o = jM150988o2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return C36760x1.m150942b(jM150988o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: J8 */
    public static final short m3403J8(short[] reduce, InterfaceC39214p<? super C35467d2, ? super C35467d2, C35467d2> operation) {
        C35645f0.m144276p(reduce, "$this$reduce");
        C35645f0.m144276p(operation, "operation");
        if (C35471e2.m143640w(reduce)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sM143636o = C35471e2.m143636o(reduce, 0);
        int iM140945Ge = C35340a0.m140945Ge(reduce);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                sM143636o = operation.invoke(C35467d2.m143588b(sM143636o), C35467d2.m143588b(C35471e2.m143636o(reduce, i11))).m143624o0();
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return sM143636o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: J9 */
    public static final <R> List<R> m3404J9(int[] runningFoldIndexed, R r11, InterfaceC39215q<? super Integer, ? super R, ? super C36649t1, ? extends R> operation) {
        C35645f0.m144276p(runningFoldIndexed, "$this$runningFoldIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C36744u1.m150851w(runningFoldIndexed)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C36744u1.m150848s(runningFoldIndexed) + 1);
        arrayList.add(r11);
        int iM150848s = C36744u1.m150848s(runningFoldIndexed);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, C36649t1.m149654b(C36744u1.m150847o(runningFoldIndexed, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Ja */
    public static final byte[] m3405Ja(@NotNull byte[] sliceArray, @NotNull C41568l indices) {
        C35645f0.m144276p(sliceArray, "$this$sliceArray");
        C35645f0.m144276p(indices, "indices");
        return C35708q1.m144730h(C35340a0.m141860iu(sliceArray, indices));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: Jb */
    public static final double m3406Jb(short[] sumByDouble, InterfaceC39210l<? super C35467d2, Double> selector) {
        C35645f0.m144276p(sumByDouble, "$this$sumByDouble");
        C35645f0.m144276p(selector, "selector");
        int iM143637s = C35471e2.m143637s(sumByDouble);
        double dDoubleValue = 0.0d;
        for (int i11 = 0; i11 < iM143637s; i11++) {
            dDoubleValue += selector.invoke(C35467d2.m143588b(C35471e2.m143636o(sumByDouble, i11))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Jc */
    public static final int[] m3407Jc(@NotNull C36649t1[] c36649t1Arr) {
        C35645f0.m144276p(c36649t1Arr, "<this>");
        int length = c36649t1Arr.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = c36649t1Arr[i11].m149692q0();
        }
        return C36744u1.m150842h(iArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: K0 */
    public static final int m3408K0(int[] component3) {
        C35645f0.m144276p(component3, "$this$component3");
        return C36744u1.m150847o(component3, 2);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: K1 */
    public static final List<C35705p1> m3409K1(@NotNull byte[] dropLast, int i11) {
        C35645f0.m144276p(dropLast, "$this$dropLast");
        if (i11 >= 0) {
            return m3744ic(dropLast, C41577u.m168385u(C35708q1.m144736s(dropLast) - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: K2 */
    public static final C35705p1 m3410K2(byte[] find, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(find, "$this$find");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(find);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(find, i11);
            if (predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                return C35705p1.m144691b(bM144735o);
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: K3 */
    public static final <R> R m3411K3(byte[] foldRightIndexed, R r11, InterfaceC39215q<? super Integer, ? super C35705p1, ? super R, ? extends R> operation) {
        C35645f0.m144276p(foldRightIndexed, "$this$foldRightIndexed");
        C35645f0.m144276p(operation, "operation");
        for (int iM142388ze = C35340a0.m142388ze(foldRightIndexed); iM142388ze >= 0; iM142388ze--) {
            r11 = operation.invoke(Integer.valueOf(iM142388ze), C35705p1.m144691b(C35708q1.m144735o(foldRightIndexed, iM142388ze)), r11);
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: K4 */
    public static final int m3412K4(long[] indexOf, long j11) {
        C35645f0.m144276p(indexOf, "$this$indexOf");
        return C35340a0.m141298Rf(indexOf, j11);
    }

    @InterfaceC38925j(name = "maxByOrThrow-U")
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: K5 */
    public static final <R extends Comparable<? super R>> byte m3413K5(byte[] maxBy, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(maxBy, "$this$maxBy");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(maxBy)) {
            throw new NoSuchElementException();
        }
        byte bM144735o = C35708q1.m144735o(maxBy, 0);
        int iM142388ze = C35340a0.m142388ze(maxBy);
        if (iM142388ze != 0) {
            R rInvoke = selector.invoke(C35705p1.m144691b(bM144735o));
            int i11 = 1;
            if (1 <= iM142388ze) {
                while (true) {
                    byte bM144735o2 = C35708q1.m144735o(maxBy, i11);
                    R rInvoke2 = selector.invoke(C35705p1.m144691b(bM144735o2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        bM144735o = bM144735o2;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM142388ze) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return bM144735o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: K6 */
    public static final <R extends Comparable<? super R>> C35705p1 m3414K6(byte[] minByOrNull, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(minByOrNull, "$this$minByOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(minByOrNull)) {
            return null;
        }
        byte bM144735o = C35708q1.m144735o(minByOrNull, 0);
        int iM142388ze = C35340a0.m142388ze(minByOrNull);
        if (iM142388ze == 0) {
            return C35705p1.m144691b(bM144735o);
        }
        R rInvoke = selector.invoke(C35705p1.m144691b(bM144735o));
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte bM144735o2 = C35708q1.m144735o(minByOrNull, i11);
                R rInvoke2 = selector.invoke(C35705p1.m144691b(bM144735o2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    bM144735o = bM144735o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return C35705p1.m144691b(bM144735o);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow-U")
    @InterfaceC36755w
    /* renamed from: K7 */
    public static final byte m3415K7(@NotNull byte[] minWith, @NotNull Comparator<? super C35705p1> comparator) {
        C35645f0.m144276p(minWith, "$this$minWith");
        C35645f0.m144276p(comparator, "comparator");
        if (C35708q1.m144739w(minWith)) {
            throw new NoSuchElementException();
        }
        byte bM144735o = C35708q1.m144735o(minWith, 0);
        int iM142388ze = C35340a0.m142388ze(minWith);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte bM144735o2 = C35708q1.m144735o(minWith, i11);
                if (comparator.compare(C35705p1.m144691b(bM144735o), C35705p1.m144691b(bM144735o2)) > 0) {
                    bM144735o = bM144735o2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return bM144735o;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: K8 */
    public static final int m3416K8(int[] reduceIndexed, InterfaceC39215q<? super Integer, ? super C36649t1, ? super C36649t1, C36649t1> operation) {
        C35645f0.m144276p(reduceIndexed, "$this$reduceIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C36744u1.m150851w(reduceIndexed)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iM150847o = C36744u1.m150847o(reduceIndexed, 0);
        int iM140849De = C35340a0.m140849De(reduceIndexed);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                iM150847o = operation.invoke(Integer.valueOf(i11), C36649t1.m149654b(iM150847o), C36649t1.m149654b(C36744u1.m150847o(reduceIndexed, i11))).m149692q0();
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return iM150847o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: K9 */
    public static final List<C35705p1> m3417K9(byte[] runningReduce, InterfaceC39214p<? super C35705p1, ? super C35705p1, C35705p1> operation) {
        C35645f0.m144276p(runningReduce, "$this$runningReduce");
        C35645f0.m144276p(operation, "operation");
        if (C35708q1.m144739w(runningReduce)) {
            return C35381h0.m142535J();
        }
        byte bM144735o = C35708q1.m144735o(runningReduce, 0);
        ArrayList arrayList = new ArrayList(C35708q1.m144736s(runningReduce));
        arrayList.add(C35705p1.m144691b(bM144735o));
        int iM144736s = C35708q1.m144736s(runningReduce);
        for (int i11 = 1; i11 < iM144736s; i11++) {
            bM144735o = operation.invoke(C35705p1.m144691b(bM144735o), C35705p1.m144691b(C35708q1.m144735o(runningReduce, i11))).m144727o0();
            arrayList.add(C35705p1.m144691b(bM144735o));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Ka */
    public static final long[] m3418Ka(@NotNull long[] sliceArray, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(sliceArray, "$this$sliceArray");
        C35645f0.m144276p(indices, "indices");
        return C36763y1.m150983h(C35340a0.m142148ru(sliceArray, indices));
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Kb */
    public static final double m3419Kb(byte[] sumOf, InterfaceC39210l<? super C35705p1, Double> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM144736s = C35708q1.m144736s(sumOf);
        double dDoubleValue = 0.0d;
        for (int i11 = 0; i11 < iM144736s; i11++) {
            dDoubleValue += selector.invoke(C35705p1.m144691b(C35708q1.m144735o(sumOf, i11))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Kc */
    public static final long[] m3420Kc(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        return C36763y1.m150983h(jArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: L0 */
    public static final byte m3421L0(byte[] component3) {
        C35645f0.m144276p(component3, "$this$component3");
        return C35708q1.m144735o(component3, 2);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: L1 */
    public static final List<C35467d2> m3422L1(@NotNull short[] dropLast, int i11) {
        C35645f0.m144276p(dropLast, "$this$dropLast");
        if (i11 >= 0) {
            return m3758jc(dropLast, C41577u.m168385u(C35471e2.m143637s(dropLast) - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: L2 */
    public static final C36760x1 m3423L2(long[] find, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(find, "$this$find");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(find);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(find, i11);
            if (predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                return C36760x1.m150942b(jM150988o);
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: L3 */
    public static final <R> R m3424L3(short[] foldRightIndexed, R r11, InterfaceC39215q<? super Integer, ? super C35467d2, ? super R, ? extends R> operation) {
        C35645f0.m144276p(foldRightIndexed, "$this$foldRightIndexed");
        C35645f0.m144276p(operation, "operation");
        for (int iM140945Ge = C35340a0.m140945Ge(foldRightIndexed); iM140945Ge >= 0; iM140945Ge--) {
            r11 = operation.invoke(Integer.valueOf(iM140945Ge), C35467d2.m143588b(C35471e2.m143636o(foldRightIndexed, iM140945Ge)), r11);
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: L4 */
    public static final int m3425L4(short[] indexOf, short s11) {
        C35645f0.m144276p(indexOf, "$this$indexOf");
        return C35340a0.m141362Tf(indexOf, s11);
    }

    @InterfaceC38925j(name = "maxByOrThrow-U")
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: L5 */
    public static final <R extends Comparable<? super R>> int m3426L5(int[] maxBy, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(maxBy, "$this$maxBy");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(maxBy)) {
            throw new NoSuchElementException();
        }
        int iM150847o = C36744u1.m150847o(maxBy, 0);
        int iM140849De = C35340a0.m140849De(maxBy);
        if (iM140849De != 0) {
            R rInvoke = selector.invoke(C36649t1.m149654b(iM150847o));
            int i11 = 1;
            if (1 <= iM140849De) {
                while (true) {
                    int iM150847o2 = C36744u1.m150847o(maxBy, i11);
                    R rInvoke2 = selector.invoke(C36649t1.m149654b(iM150847o2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        iM150847o = iM150847o2;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140849De) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return iM150847o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: L6 */
    public static final <R extends Comparable<? super R>> C36760x1 m3427L6(long[] minByOrNull, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(minByOrNull, "$this$minByOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(minByOrNull)) {
            return null;
        }
        long jM150988o = C36763y1.m150988o(minByOrNull, 0);
        int iM140881Ee = C35340a0.m140881Ee(minByOrNull);
        if (iM140881Ee == 0) {
            return C36760x1.m150942b(jM150988o);
        }
        R rInvoke = selector.invoke(C36760x1.m150942b(jM150988o));
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long jM150988o2 = C36763y1.m150988o(minByOrNull, i11);
                R rInvoke2 = selector.invoke(C36760x1.m150942b(jM150988o2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    jM150988o = jM150988o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return C36760x1.m150942b(jM150988o);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow-U")
    @InterfaceC36755w
    /* renamed from: L7 */
    public static final int m3428L7(@NotNull int[] minWith, @NotNull Comparator<? super C36649t1> comparator) {
        C35645f0.m144276p(minWith, "$this$minWith");
        C35645f0.m144276p(comparator, "comparator");
        if (C36744u1.m150851w(minWith)) {
            throw new NoSuchElementException();
        }
        int iM150847o = C36744u1.m150847o(minWith, 0);
        int iM140849De = C35340a0.m140849De(minWith);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int iM150847o2 = C36744u1.m150847o(minWith, i11);
                if (comparator.compare(C36649t1.m149654b(iM150847o), C36649t1.m149654b(iM150847o2)) > 0) {
                    iM150847o = iM150847o2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return iM150847o;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: L8 */
    public static final byte m3429L8(byte[] reduceIndexed, InterfaceC39215q<? super Integer, ? super C35705p1, ? super C35705p1, C35705p1> operation) {
        C35645f0.m144276p(reduceIndexed, "$this$reduceIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C35708q1.m144739w(reduceIndexed)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bM144735o = C35708q1.m144735o(reduceIndexed, 0);
        int iM142388ze = C35340a0.m142388ze(reduceIndexed);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                bM144735o = operation.invoke(Integer.valueOf(i11), C35705p1.m144691b(bM144735o), C35705p1.m144691b(C35708q1.m144735o(reduceIndexed, i11))).m144727o0();
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return bM144735o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: L9 */
    public static final List<C36649t1> m3430L9(int[] runningReduce, InterfaceC39214p<? super C36649t1, ? super C36649t1, C36649t1> operation) {
        C35645f0.m144276p(runningReduce, "$this$runningReduce");
        C35645f0.m144276p(operation, "operation");
        if (C36744u1.m150851w(runningReduce)) {
            return C35381h0.m142535J();
        }
        int iM150847o = C36744u1.m150847o(runningReduce, 0);
        ArrayList arrayList = new ArrayList(C36744u1.m150848s(runningReduce));
        arrayList.add(C36649t1.m149654b(iM150847o));
        int iM150848s = C36744u1.m150848s(runningReduce);
        for (int i11 = 1; i11 < iM150848s; i11++) {
            iM150847o = operation.invoke(C36649t1.m149654b(iM150847o), C36649t1.m149654b(C36744u1.m150847o(runningReduce, i11))).m149692q0();
            arrayList.add(C36649t1.m149654b(iM150847o));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: La */
    public static final short[] m3431La(@NotNull short[] sliceArray, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(sliceArray, "$this$sliceArray");
        C35645f0.m144276p(indices, "indices");
        return C35471e2.m143631h(C35340a0.m142276vu(sliceArray, indices));
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Lb */
    public static final double m3432Lb(int[] sumOf, InterfaceC39210l<? super C36649t1, Double> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM150848s = C36744u1.m150848s(sumOf);
        double dDoubleValue = 0.0d;
        for (int i11 = 0; i11 < iM150848s; i11++) {
            dDoubleValue += selector.invoke(C36649t1.m149654b(C36744u1.m150847o(sumOf, i11))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Lc */
    public static final long[] m3433Lc(@NotNull C36760x1[] c36760x1Arr) {
        C35645f0.m144276p(c36760x1Arr, "<this>");
        int length = c36760x1Arr.length;
        long[] jArr = new long[length];
        for (int i11 = 0; i11 < length; i11++) {
            jArr[i11] = c36760x1Arr[i11].m150980q0();
        }
        return C36763y1.m150983h(jArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: M0 */
    public static final long m3434M0(long[] component3) {
        C35645f0.m144276p(component3, "$this$component3");
        return C36763y1.m150988o(component3, 2);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: M1 */
    public static final List<C36649t1> m3435M1(@NotNull int[] dropLast, int i11) {
        C35645f0.m144276p(dropLast, "$this$dropLast");
        if (i11 >= 0) {
            return m3772kc(dropLast, C41577u.m168385u(C36744u1.m150848s(dropLast) - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: M2 */
    public static final C36649t1 m3436M2(int[] find, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(find, "$this$find");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(find);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(find, i11);
            if (predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                return C36649t1.m149654b(iM150847o);
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: M3 */
    public static final <R> R m3437M3(long[] foldRightIndexed, R r11, InterfaceC39215q<? super Integer, ? super C36760x1, ? super R, ? extends R> operation) {
        C35645f0.m144276p(foldRightIndexed, "$this$foldRightIndexed");
        C35645f0.m144276p(operation, "operation");
        for (int iM140881Ee = C35340a0.m140881Ee(foldRightIndexed); iM140881Ee >= 0; iM140881Ee--) {
            r11 = operation.invoke(Integer.valueOf(iM140881Ee), C36760x1.m150942b(C36763y1.m150988o(foldRightIndexed, iM140881Ee)), r11);
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: M4 */
    public static final int m3438M4(byte[] indexOf, byte b11) {
        C35645f0.m144276p(indexOf, "$this$indexOf");
        return C35340a0.m141138Mf(indexOf, b11);
    }

    @InterfaceC38925j(name = "maxByOrThrow-U")
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: M5 */
    public static final <R extends Comparable<? super R>> long m3439M5(long[] maxBy, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(maxBy, "$this$maxBy");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(maxBy)) {
            throw new NoSuchElementException();
        }
        long jM150988o = C36763y1.m150988o(maxBy, 0);
        int iM140881Ee = C35340a0.m140881Ee(maxBy);
        if (iM140881Ee != 0) {
            R rInvoke = selector.invoke(C36760x1.m150942b(jM150988o));
            int i11 = 1;
            if (1 <= iM140881Ee) {
                while (true) {
                    long jM150988o2 = C36763y1.m150988o(maxBy, i11);
                    R rInvoke2 = selector.invoke(C36760x1.m150942b(jM150988o2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        jM150988o = jM150988o2;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140881Ee) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return jM150988o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: M6 */
    public static final <R extends Comparable<? super R>> C36649t1 m3440M6(int[] minByOrNull, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(minByOrNull, "$this$minByOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(minByOrNull)) {
            return null;
        }
        int iM150847o = C36744u1.m150847o(minByOrNull, 0);
        int iM140849De = C35340a0.m140849De(minByOrNull);
        if (iM140849De == 0) {
            return C36649t1.m149654b(iM150847o);
        }
        R rInvoke = selector.invoke(C36649t1.m149654b(iM150847o));
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int iM150847o2 = C36744u1.m150847o(minByOrNull, i11);
                R rInvoke2 = selector.invoke(C36649t1.m149654b(iM150847o2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    iM150847o = iM150847o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return C36649t1.m149654b(iM150847o);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow-U")
    @InterfaceC36755w
    /* renamed from: M7 */
    public static final long m3441M7(@NotNull long[] minWith, @NotNull Comparator<? super C36760x1> comparator) {
        C35645f0.m144276p(minWith, "$this$minWith");
        C35645f0.m144276p(comparator, "comparator");
        if (C36763y1.m150992w(minWith)) {
            throw new NoSuchElementException();
        }
        long jM150988o = C36763y1.m150988o(minWith, 0);
        int iM140881Ee = C35340a0.m140881Ee(minWith);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long jM150988o2 = C36763y1.m150988o(minWith, i11);
                if (comparator.compare(C36760x1.m150942b(jM150988o), C36760x1.m150942b(jM150988o2)) > 0) {
                    jM150988o = jM150988o2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return jM150988o;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: M8 */
    public static final short m3442M8(short[] reduceIndexed, InterfaceC39215q<? super Integer, ? super C35467d2, ? super C35467d2, C35467d2> operation) {
        C35645f0.m144276p(reduceIndexed, "$this$reduceIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C35471e2.m143640w(reduceIndexed)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sM143636o = C35471e2.m143636o(reduceIndexed, 0);
        int iM140945Ge = C35340a0.m140945Ge(reduceIndexed);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                sM143636o = operation.invoke(Integer.valueOf(i11), C35467d2.m143588b(sM143636o), C35467d2.m143588b(C35471e2.m143636o(reduceIndexed, i11))).m143624o0();
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return sM143636o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: M9 */
    public static final List<C36760x1> m3443M9(long[] runningReduce, InterfaceC39214p<? super C36760x1, ? super C36760x1, C36760x1> operation) {
        C35645f0.m144276p(runningReduce, "$this$runningReduce");
        C35645f0.m144276p(operation, "operation");
        if (C36763y1.m150992w(runningReduce)) {
            return C35381h0.m142535J();
        }
        long jM150988o = C36763y1.m150988o(runningReduce, 0);
        ArrayList arrayList = new ArrayList(C36763y1.m150989s(runningReduce));
        arrayList.add(C36760x1.m150942b(jM150988o));
        int iM150989s = C36763y1.m150989s(runningReduce);
        for (int i11 = 1; i11 < iM150989s; i11++) {
            jM150988o = operation.invoke(C36760x1.m150942b(jM150988o), C36760x1.m150942b(C36763y1.m150988o(runningReduce, i11))).m150980q0();
            arrayList.add(C36760x1.m150942b(jM150988o));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Ma */
    public static final int[] m3444Ma(@NotNull int[] sliceArray, @NotNull C41568l indices) {
        C35645f0.m144276p(sliceArray, "$this$sliceArray");
        C35645f0.m144276p(indices, "indices");
        return C36744u1.m150842h(C35340a0.m142116qu(sliceArray, indices));
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Mb */
    public static final double m3445Mb(long[] sumOf, InterfaceC39210l<? super C36760x1, Double> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM150989s = C36763y1.m150989s(sumOf);
        double dDoubleValue = 0.0d;
        for (int i11 = 0; i11 < iM150989s; i11++) {
            dDoubleValue += selector.invoke(C36760x1.m150942b(C36763y1.m150988o(sumOf, i11))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Mc */
    public static final short[] m3446Mc(@NotNull C35467d2[] c35467d2Arr) {
        C35645f0.m144276p(c35467d2Arr, "<this>");
        int length = c35467d2Arr.length;
        short[] sArr = new short[length];
        for (int i11 = 0; i11 < length; i11++) {
            sArr[i11] = c35467d2Arr[i11].m143624o0();
        }
        return C35471e2.m143631h(sArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: N0 */
    public static final short m3447N0(short[] component3) {
        C35645f0.m144276p(component3, "$this$component3");
        return C35471e2.m143636o(component3, 2);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: N1 */
    public static final List<C36760x1> m3448N1(@NotNull long[] dropLast, int i11) {
        C35645f0.m144276p(dropLast, "$this$dropLast");
        if (i11 >= 0) {
            return m3786lc(dropLast, C41577u.m168385u(C36763y1.m150989s(dropLast) - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: N2 */
    public static final C35467d2 m3449N2(short[] find, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(find, "$this$find");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(find);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(find, i11);
            if (predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                return C35467d2.m143588b(sM143636o);
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: N3 */
    public static final <R> R m3450N3(int[] foldRightIndexed, R r11, InterfaceC39215q<? super Integer, ? super C36649t1, ? super R, ? extends R> operation) {
        C35645f0.m144276p(foldRightIndexed, "$this$foldRightIndexed");
        C35645f0.m144276p(operation, "operation");
        for (int iM140849De = C35340a0.m140849De(foldRightIndexed); iM140849De >= 0; iM140849De--) {
            r11 = operation.invoke(Integer.valueOf(iM140849De), C36649t1.m149654b(C36744u1.m150847o(foldRightIndexed, iM140849De)), r11);
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: N4 */
    public static final int m3451N4(int[] indexOf, int i11) {
        C35645f0.m144276p(indexOf, "$this$indexOf");
        return C35340a0.m141266Qf(indexOf, i11);
    }

    @InterfaceC38925j(name = "maxByOrThrow-U")
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: N5 */
    public static final <R extends Comparable<? super R>> short m3452N5(short[] maxBy, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(maxBy, "$this$maxBy");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(maxBy)) {
            throw new NoSuchElementException();
        }
        short sM143636o = C35471e2.m143636o(maxBy, 0);
        int iM140945Ge = C35340a0.m140945Ge(maxBy);
        if (iM140945Ge != 0) {
            R rInvoke = selector.invoke(C35467d2.m143588b(sM143636o));
            int i11 = 1;
            if (1 <= iM140945Ge) {
                while (true) {
                    short sM143636o2 = C35471e2.m143636o(maxBy, i11);
                    R rInvoke2 = selector.invoke(C35467d2.m143588b(sM143636o2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        sM143636o = sM143636o2;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140945Ge) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return sM143636o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: N6 */
    public static final <R extends Comparable<? super R>> C35467d2 m3453N6(short[] minByOrNull, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(minByOrNull, "$this$minByOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(minByOrNull)) {
            return null;
        }
        short sM143636o = C35471e2.m143636o(minByOrNull, 0);
        int iM140945Ge = C35340a0.m140945Ge(minByOrNull);
        if (iM140945Ge == 0) {
            return C35467d2.m143588b(sM143636o);
        }
        R rInvoke = selector.invoke(C35467d2.m143588b(sM143636o));
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short sM143636o2 = C35471e2.m143636o(minByOrNull, i11);
                R rInvoke2 = selector.invoke(C35467d2.m143588b(sM143636o2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    sM143636o = sM143636o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return C35467d2.m143588b(sM143636o);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow-U")
    @InterfaceC36755w
    /* renamed from: N7 */
    public static final short m3454N7(@NotNull short[] minWith, @NotNull Comparator<? super C35467d2> comparator) {
        C35645f0.m144276p(minWith, "$this$minWith");
        C35645f0.m144276p(comparator, "comparator");
        if (C35471e2.m143640w(minWith)) {
            throw new NoSuchElementException();
        }
        short sM143636o = C35471e2.m143636o(minWith, 0);
        int iM140945Ge = C35340a0.m140945Ge(minWith);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short sM143636o2 = C35471e2.m143636o(minWith, i11);
                if (comparator.compare(C35467d2.m143588b(sM143636o), C35467d2.m143588b(sM143636o2)) > 0) {
                    sM143636o = sM143636o2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return sM143636o;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: N8 */
    public static final long m3455N8(long[] reduceIndexed, InterfaceC39215q<? super Integer, ? super C36760x1, ? super C36760x1, C36760x1> operation) {
        C35645f0.m144276p(reduceIndexed, "$this$reduceIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C36763y1.m150992w(reduceIndexed)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jM150988o = C36763y1.m150988o(reduceIndexed, 0);
        int iM140881Ee = C35340a0.m140881Ee(reduceIndexed);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                jM150988o = operation.invoke(Integer.valueOf(i11), C36760x1.m150942b(jM150988o), C36760x1.m150942b(C36763y1.m150988o(reduceIndexed, i11))).m150980q0();
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return jM150988o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: N9 */
    public static final List<C35467d2> m3456N9(short[] runningReduce, InterfaceC39214p<? super C35467d2, ? super C35467d2, C35467d2> operation) {
        C35645f0.m144276p(runningReduce, "$this$runningReduce");
        C35645f0.m144276p(operation, "operation");
        if (C35471e2.m143640w(runningReduce)) {
            return C35381h0.m142535J();
        }
        short sM143636o = C35471e2.m143636o(runningReduce, 0);
        ArrayList arrayList = new ArrayList(C35471e2.m143637s(runningReduce));
        arrayList.add(C35467d2.m143588b(sM143636o));
        int iM143637s = C35471e2.m143637s(runningReduce);
        for (int i11 = 1; i11 < iM143637s; i11++) {
            sM143636o = operation.invoke(C35467d2.m143588b(sM143636o), C35467d2.m143588b(C35471e2.m143636o(runningReduce, i11))).m143624o0();
            arrayList.add(C35467d2.m143588b(sM143636o));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Na */
    public static final byte[] m3457Na(@NotNull byte[] sliceArray, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(sliceArray, "$this$sliceArray");
        C35645f0.m144276p(indices, "indices");
        return C35708q1.m144730h(C35340a0.m141830hu(sliceArray, indices));
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Nb */
    public static final double m3458Nb(short[] sumOf, InterfaceC39210l<? super C35467d2, Double> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM143637s = C35471e2.m143637s(sumOf);
        double dDoubleValue = 0.0d;
        for (int i11 = 0; i11 < iM143637s; i11++) {
            dDoubleValue += selector.invoke(C35467d2.m143588b(C35471e2.m143636o(sumOf, i11))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Nc */
    public static final short[] m3459Nc(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        return C35471e2.m143631h(sArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: O0 */
    public static final int m3460O0(int[] component4) {
        C35645f0.m144276p(component4, "$this$component4");
        return C36744u1.m150847o(component4, 3);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: O1 */
    public static final List<C35705p1> m3461O1(byte[] dropLastWhile, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(dropLastWhile, "$this$dropLastWhile");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM142388ze = C35340a0.m142388ze(dropLastWhile); -1 < iM142388ze; iM142388ze--) {
            if (!predicate.invoke(C35705p1.m144691b(C35708q1.m144735o(dropLastWhile, iM142388ze))).booleanValue()) {
                return m3744ic(dropLastWhile, iM142388ze + 1);
            }
        }
        return C35381h0.m142535J();
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: O2 */
    public static final C35705p1 m3462O2(byte[] findLast, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(findLast, "$this$findLast");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(findLast) - 1;
        if (iM144736s < 0) {
            return null;
        }
        while (true) {
            int i11 = iM144736s - 1;
            byte bM144735o = C35708q1.m144735o(findLast, iM144736s);
            if (predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                return C35705p1.m144691b(bM144735o);
            }
            if (i11 < 0) {
                return null;
            }
            iM144736s = i11;
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: O3 */
    public static final void m3463O3(byte[] forEach, InterfaceC39210l<? super C35705p1, C35487h2> action) {
        C35645f0.m144276p(forEach, "$this$forEach");
        C35645f0.m144276p(action, "action");
        int iM144736s = C35708q1.m144736s(forEach);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            action.invoke(C35705p1.m144691b(C35708q1.m144735o(forEach, i11)));
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: O4 */
    public static final int m3464O4(byte[] indexOfFirst, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(indexOfFirst, "$this$indexOfFirst");
        C35645f0.m144276p(predicate, "predicate");
        int length = indexOfFirst.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(C35705p1.m144691b(C35705p1.m144704j(indexOfFirst[i11]))).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: O5 */
    public static final double m3465O5(byte[] maxOf, InterfaceC39210l<? super C35705p1, Double> selector) {
        C35645f0.m144276p(maxOf, "$this$maxOf");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(maxOf)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOf, 0))).doubleValue();
        int iM142388ze = C35340a0.m142388ze(maxOf);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOf, i11))).doubleValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "minByOrThrow-U")
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: O6 */
    public static final <R extends Comparable<? super R>> byte m3466O6(byte[] minBy, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(minBy, "$this$minBy");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(minBy)) {
            throw new NoSuchElementException();
        }
        byte bM144735o = C35708q1.m144735o(minBy, 0);
        int iM142388ze = C35340a0.m142388ze(minBy);
        if (iM142388ze != 0) {
            R rInvoke = selector.invoke(C35705p1.m144691b(bM144735o));
            int i11 = 1;
            if (1 <= iM142388ze) {
                while (true) {
                    byte bM144735o2 = C35708q1.m144735o(minBy, i11);
                    R rInvoke2 = selector.invoke(C35705p1.m144691b(bM144735o2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        bM144735o = bM144735o2;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM142388ze) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return bM144735o;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: O7 */
    public static final boolean m3467O7(int[] none) {
        C35645f0.m144276p(none, "$this$none");
        return C36744u1.m150851w(none);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: O8 */
    public static final C36649t1 m3468O8(int[] reduceIndexedOrNull, InterfaceC39215q<? super Integer, ? super C36649t1, ? super C36649t1, C36649t1> operation) {
        C35645f0.m144276p(reduceIndexedOrNull, "$this$reduceIndexedOrNull");
        C35645f0.m144276p(operation, "operation");
        if (C36744u1.m150851w(reduceIndexedOrNull)) {
            return null;
        }
        int iM150847o = C36744u1.m150847o(reduceIndexedOrNull, 0);
        int iM140849De = C35340a0.m140849De(reduceIndexedOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                iM150847o = operation.invoke(Integer.valueOf(i11), C36649t1.m149654b(iM150847o), C36649t1.m149654b(C36744u1.m150847o(reduceIndexedOrNull, i11))).m149692q0();
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return C36649t1.m149654b(iM150847o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: O9 */
    public static final List<C36649t1> m3469O9(int[] runningReduceIndexed, InterfaceC39215q<? super Integer, ? super C36649t1, ? super C36649t1, C36649t1> operation) {
        C35645f0.m144276p(runningReduceIndexed, "$this$runningReduceIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C36744u1.m150851w(runningReduceIndexed)) {
            return C35381h0.m142535J();
        }
        int iM150847o = C36744u1.m150847o(runningReduceIndexed, 0);
        ArrayList arrayList = new ArrayList(C36744u1.m150848s(runningReduceIndexed));
        arrayList.add(C36649t1.m149654b(iM150847o));
        int iM150848s = C36744u1.m150848s(runningReduceIndexed);
        for (int i11 = 1; i11 < iM150848s; i11++) {
            iM150847o = operation.invoke(Integer.valueOf(i11), C36649t1.m149654b(iM150847o), C36649t1.m149654b(C36744u1.m150847o(runningReduceIndexed, i11))).m149692q0();
            arrayList.add(C36649t1.m149654b(iM150847o));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: Oa */
    public static final void m3470Oa(@NotNull int[] sort) {
        C35645f0.m144276p(sort, "$this$sort");
        if (C36744u1.m150848s(sort) > 1) {
            C35342a2.m142423l(sort, 0, C36744u1.m150848s(sort));
        }
    }

    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Ob */
    public static final int m3471Ob(byte[] sumOf, InterfaceC39210l<? super C35705p1, Integer> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM144736s = C35708q1.m144736s(sumOf);
        int iIntValue = 0;
        for (int i11 = 0; i11 < iM144736s; i11++) {
            iIntValue += selector.invoke(C35705p1.m144691b(C35708q1.m144735o(sumOf, i11))).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Oc */
    public static final Iterable<C35435z0<C36649t1>> m3472Oc(@NotNull final int[] withIndex) {
        C35645f0.m144276p(withIndex, "$this$withIndex");
        return new C35341a1(new InterfaceC39199a() { // from class: b50.c
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C2880g.m3550Uc(withIndex);
            }
        });
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: P0 */
    public static final byte m3473P0(byte[] component4) {
        C35645f0.m144276p(component4, "$this$component4");
        return C35708q1.m144735o(component4, 3);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: P1 */
    public static final List<C36760x1> m3474P1(long[] dropLastWhile, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(dropLastWhile, "$this$dropLastWhile");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140881Ee = C35340a0.m140881Ee(dropLastWhile); -1 < iM140881Ee; iM140881Ee--) {
            if (!predicate.invoke(C36760x1.m150942b(C36763y1.m150988o(dropLastWhile, iM140881Ee))).booleanValue()) {
                return m3786lc(dropLastWhile, iM140881Ee + 1);
            }
        }
        return C35381h0.m142535J();
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: P2 */
    public static final C36760x1 m3475P2(long[] findLast, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(findLast, "$this$findLast");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(findLast) - 1;
        if (iM150989s < 0) {
            return null;
        }
        while (true) {
            int i11 = iM150989s - 1;
            long jM150988o = C36763y1.m150988o(findLast, iM150989s);
            if (predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                return C36760x1.m150942b(jM150988o);
            }
            if (i11 < 0) {
                return null;
            }
            iM150989s = i11;
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: P3 */
    public static final void m3476P3(long[] forEach, InterfaceC39210l<? super C36760x1, C35487h2> action) {
        C35645f0.m144276p(forEach, "$this$forEach");
        C35645f0.m144276p(action, "action");
        int iM150989s = C36763y1.m150989s(forEach);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            action.invoke(C36760x1.m150942b(C36763y1.m150988o(forEach, i11)));
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: P4 */
    public static final int m3477P4(long[] indexOfFirst, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(indexOfFirst, "$this$indexOfFirst");
        C35645f0.m144276p(predicate, "predicate");
        int length = indexOfFirst.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(C36760x1.m150942b(C36760x1.m150955j(indexOfFirst[i11]))).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: P5 */
    public static final float m3478P5(byte[] maxOf, InterfaceC39210l<? super C35705p1, Float> selector) {
        C35645f0.m144276p(maxOf, "$this$maxOf");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(maxOf)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOf, 0))).floatValue();
        int iM142388ze = C35340a0.m142388ze(maxOf);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOf, i11))).floatValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @InterfaceC38925j(name = "minByOrThrow-U")
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: P6 */
    public static final <R extends Comparable<? super R>> int m3479P6(int[] minBy, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(minBy, "$this$minBy");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(minBy)) {
            throw new NoSuchElementException();
        }
        int iM150847o = C36744u1.m150847o(minBy, 0);
        int iM140849De = C35340a0.m140849De(minBy);
        if (iM140849De != 0) {
            R rInvoke = selector.invoke(C36649t1.m149654b(iM150847o));
            int i11 = 1;
            if (1 <= iM140849De) {
                while (true) {
                    int iM150847o2 = C36744u1.m150847o(minBy, i11);
                    R rInvoke2 = selector.invoke(C36649t1.m149654b(iM150847o2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        iM150847o = iM150847o2;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140849De) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return iM150847o;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: P7 */
    public static final boolean m3480P7(byte[] none) {
        C35645f0.m144276p(none, "$this$none");
        return C35708q1.m144739w(none);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: P8 */
    public static final C35705p1 m3481P8(byte[] reduceIndexedOrNull, InterfaceC39215q<? super Integer, ? super C35705p1, ? super C35705p1, C35705p1> operation) {
        C35645f0.m144276p(reduceIndexedOrNull, "$this$reduceIndexedOrNull");
        C35645f0.m144276p(operation, "operation");
        if (C35708q1.m144739w(reduceIndexedOrNull)) {
            return null;
        }
        byte bM144735o = C35708q1.m144735o(reduceIndexedOrNull, 0);
        int iM142388ze = C35340a0.m142388ze(reduceIndexedOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                bM144735o = operation.invoke(Integer.valueOf(i11), C35705p1.m144691b(bM144735o), C35705p1.m144691b(C35708q1.m144735o(reduceIndexedOrNull, i11))).m144727o0();
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return C35705p1.m144691b(bM144735o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: P9 */
    public static final List<C35705p1> m3482P9(byte[] runningReduceIndexed, InterfaceC39215q<? super Integer, ? super C35705p1, ? super C35705p1, C35705p1> operation) {
        C35645f0.m144276p(runningReduceIndexed, "$this$runningReduceIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C35708q1.m144739w(runningReduceIndexed)) {
            return C35381h0.m142535J();
        }
        byte bM144735o = C35708q1.m144735o(runningReduceIndexed, 0);
        ArrayList arrayList = new ArrayList(C35708q1.m144736s(runningReduceIndexed));
        arrayList.add(C35705p1.m144691b(bM144735o));
        int iM144736s = C35708q1.m144736s(runningReduceIndexed);
        for (int i11 = 1; i11 < iM144736s; i11++) {
            bM144735o = operation.invoke(Integer.valueOf(i11), C35705p1.m144691b(bM144735o), C35705p1.m144691b(C35708q1.m144735o(runningReduceIndexed, i11))).m144727o0();
            arrayList.add(C35705p1.m144691b(bM144735o));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: Pa */
    public static final void m3483Pa(@NotNull long[] sort, int i11, int i12) {
        C35645f0.m144276p(sort, "$this$sort");
        AbstractC35368d.Companion.m142478d(i11, i12, C36763y1.m150989s(sort));
        if (i11 < i12 - 1) {
            C35342a2.m142420i(sort, i11, i12);
        }
    }

    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Pb */
    public static final int m3484Pb(int[] sumOf, InterfaceC39210l<? super C36649t1, Integer> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM150848s = C36744u1.m150848s(sumOf);
        int iIntValue = 0;
        for (int i11 = 0; i11 < iM150848s; i11++) {
            iIntValue += selector.invoke(C36649t1.m149654b(C36744u1.m150847o(sumOf, i11))).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Pc */
    public static final Iterable<C35435z0<C35705p1>> m3485Pc(@NotNull final byte[] withIndex) {
        C35645f0.m144276p(withIndex, "$this$withIndex");
        return new C35341a1(new InterfaceC39199a() { // from class: b50.e
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C2880g.m3524Sc(withIndex);
            }
        });
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Q0 */
    public static final long m3486Q0(long[] component4) {
        C35645f0.m144276p(component4, "$this$component4");
        return C36763y1.m150988o(component4, 3);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Q1 */
    public static final List<C36649t1> m3487Q1(int[] dropLastWhile, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(dropLastWhile, "$this$dropLastWhile");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140849De = C35340a0.m140849De(dropLastWhile); -1 < iM140849De; iM140849De--) {
            if (!predicate.invoke(C36649t1.m149654b(C36744u1.m150847o(dropLastWhile, iM140849De))).booleanValue()) {
                return m3772kc(dropLastWhile, iM140849De + 1);
            }
        }
        return C35381h0.m142535J();
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Q2 */
    public static final C36649t1 m3488Q2(int[] findLast, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(findLast, "$this$findLast");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(findLast) - 1;
        if (iM150848s < 0) {
            return null;
        }
        while (true) {
            int i11 = iM150848s - 1;
            int iM150847o = C36744u1.m150847o(findLast, iM150848s);
            if (predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                return C36649t1.m149654b(iM150847o);
            }
            if (i11 < 0) {
                return null;
            }
            iM150848s = i11;
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Q3 */
    public static final void m3489Q3(int[] forEach, InterfaceC39210l<? super C36649t1, C35487h2> action) {
        C35645f0.m144276p(forEach, "$this$forEach");
        C35645f0.m144276p(action, "action");
        int iM150848s = C36744u1.m150848s(forEach);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            action.invoke(C36649t1.m149654b(C36744u1.m150847o(forEach, i11)));
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Q4 */
    public static final int m3490Q4(int[] indexOfFirst, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(indexOfFirst, "$this$indexOfFirst");
        C35645f0.m144276p(predicate, "predicate");
        int length = indexOfFirst.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(C36649t1.m149654b(C36649t1.m149667j(indexOfFirst[i11]))).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Q5 */
    public static final <R extends Comparable<? super R>> R m3491Q5(byte[] maxOf, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(maxOf, "$this$maxOf");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(maxOf)) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOf, 0)));
        int iM142388ze = C35340a0.m142388ze(maxOf);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                R rInvoke2 = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOf, i11)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC38925j(name = "minByOrThrow-U")
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Q6 */
    public static final <R extends Comparable<? super R>> long m3492Q6(long[] minBy, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(minBy, "$this$minBy");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(minBy)) {
            throw new NoSuchElementException();
        }
        long jM150988o = C36763y1.m150988o(minBy, 0);
        int iM140881Ee = C35340a0.m140881Ee(minBy);
        if (iM140881Ee != 0) {
            R rInvoke = selector.invoke(C36760x1.m150942b(jM150988o));
            int i11 = 1;
            if (1 <= iM140881Ee) {
                while (true) {
                    long jM150988o2 = C36763y1.m150988o(minBy, i11);
                    R rInvoke2 = selector.invoke(C36760x1.m150942b(jM150988o2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        jM150988o = jM150988o2;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140881Ee) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return jM150988o;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Q7 */
    public static final boolean m3493Q7(byte[] none, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(none, "$this$none");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(none);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            if (predicate.invoke(C35705p1.m144691b(C35708q1.m144735o(none, i11))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Q8 */
    public static final C35467d2 m3494Q8(short[] reduceIndexedOrNull, InterfaceC39215q<? super Integer, ? super C35467d2, ? super C35467d2, C35467d2> operation) {
        C35645f0.m144276p(reduceIndexedOrNull, "$this$reduceIndexedOrNull");
        C35645f0.m144276p(operation, "operation");
        if (C35471e2.m143640w(reduceIndexedOrNull)) {
            return null;
        }
        short sM143636o = C35471e2.m143636o(reduceIndexedOrNull, 0);
        int iM140945Ge = C35340a0.m140945Ge(reduceIndexedOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                sM143636o = operation.invoke(Integer.valueOf(i11), C35467d2.m143588b(sM143636o), C35467d2.m143588b(C35471e2.m143636o(reduceIndexedOrNull, i11))).m143624o0();
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return C35467d2.m143588b(sM143636o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Q9 */
    public static final List<C35467d2> m3495Q9(short[] runningReduceIndexed, InterfaceC39215q<? super Integer, ? super C35467d2, ? super C35467d2, C35467d2> operation) {
        C35645f0.m144276p(runningReduceIndexed, "$this$runningReduceIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C35471e2.m143640w(runningReduceIndexed)) {
            return C35381h0.m142535J();
        }
        short sM143636o = C35471e2.m143636o(runningReduceIndexed, 0);
        ArrayList arrayList = new ArrayList(C35471e2.m143637s(runningReduceIndexed));
        arrayList.add(C35467d2.m143588b(sM143636o));
        int iM143637s = C35471e2.m143637s(runningReduceIndexed);
        for (int i11 = 1; i11 < iM143637s; i11++) {
            sM143636o = operation.invoke(Integer.valueOf(i11), C35467d2.m143588b(sM143636o), C35467d2.m143588b(C35471e2.m143636o(runningReduceIndexed, i11))).m143624o0();
            arrayList.add(C35467d2.m143588b(sM143636o));
        }
        return arrayList;
    }

    /* renamed from: Qa */
    public static /* synthetic */ void m3496Qa(long[] jArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = C36763y1.m150989s(jArr);
        }
        m3483Pa(jArr, i11, i12);
    }

    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Qb */
    public static final int m3497Qb(long[] sumOf, InterfaceC39210l<? super C36760x1, Integer> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM150989s = C36763y1.m150989s(sumOf);
        int iIntValue = 0;
        for (int i11 = 0; i11 < iM150989s; i11++) {
            iIntValue += selector.invoke(C36760x1.m150942b(C36763y1.m150988o(sumOf, i11))).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Qc */
    public static final Iterable<C35435z0<C36760x1>> m3498Qc(@NotNull final long[] withIndex) {
        C35645f0.m144276p(withIndex, "$this$withIndex");
        return new C35341a1(new InterfaceC39199a() { // from class: b50.d
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C2880g.m3537Tc(withIndex);
            }
        });
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: R0 */
    public static final short m3499R0(short[] component4) {
        C35645f0.m144276p(component4, "$this$component4");
        return C35471e2.m143636o(component4, 3);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: R1 */
    public static final List<C35467d2> m3500R1(short[] dropLastWhile, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(dropLastWhile, "$this$dropLastWhile");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140945Ge = C35340a0.m140945Ge(dropLastWhile); -1 < iM140945Ge; iM140945Ge--) {
            if (!predicate.invoke(C35467d2.m143588b(C35471e2.m143636o(dropLastWhile, iM140945Ge))).booleanValue()) {
                return m3758jc(dropLastWhile, iM140945Ge + 1);
            }
        }
        return C35381h0.m142535J();
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: R2 */
    public static final C35467d2 m3501R2(short[] findLast, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(findLast, "$this$findLast");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(findLast) - 1;
        if (iM143637s < 0) {
            return null;
        }
        while (true) {
            int i11 = iM143637s - 1;
            short sM143636o = C35471e2.m143636o(findLast, iM143637s);
            if (predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                return C35467d2.m143588b(sM143636o);
            }
            if (i11 < 0) {
                return null;
            }
            iM143637s = i11;
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: R3 */
    public static final void m3502R3(short[] forEach, InterfaceC39210l<? super C35467d2, C35487h2> action) {
        C35645f0.m144276p(forEach, "$this$forEach");
        C35645f0.m144276p(action, "action");
        int iM143637s = C35471e2.m143637s(forEach);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            action.invoke(C35467d2.m143588b(C35471e2.m143636o(forEach, i11)));
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: R4 */
    public static final int m3503R4(short[] indexOfFirst, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(indexOfFirst, "$this$indexOfFirst");
        C35645f0.m144276p(predicate, "predicate");
        int length = indexOfFirst.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(C35467d2.m143588b(C35467d2.m143601j(indexOfFirst[i11]))).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: R5 */
    public static final double m3504R5(long[] maxOf, InterfaceC39210l<? super C36760x1, Double> selector) {
        C35645f0.m144276p(maxOf, "$this$maxOf");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(maxOf)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOf, 0))).doubleValue();
        int iM140881Ee = C35340a0.m140881Ee(maxOf);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOf, i11))).doubleValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "minByOrThrow-U")
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: R6 */
    public static final <R extends Comparable<? super R>> short m3505R6(short[] minBy, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(minBy, "$this$minBy");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(minBy)) {
            throw new NoSuchElementException();
        }
        short sM143636o = C35471e2.m143636o(minBy, 0);
        int iM140945Ge = C35340a0.m140945Ge(minBy);
        if (iM140945Ge != 0) {
            R rInvoke = selector.invoke(C35467d2.m143588b(sM143636o));
            int i11 = 1;
            if (1 <= iM140945Ge) {
                while (true) {
                    short sM143636o2 = C35471e2.m143636o(minBy, i11);
                    R rInvoke2 = selector.invoke(C35467d2.m143588b(sM143636o2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        sM143636o = sM143636o2;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140945Ge) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return sM143636o;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: R7 */
    public static final boolean m3506R7(long[] none, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(none, "$this$none");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(none);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            if (predicate.invoke(C36760x1.m150942b(C36763y1.m150988o(none, i11))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: R8 */
    public static final C36760x1 m3507R8(long[] reduceIndexedOrNull, InterfaceC39215q<? super Integer, ? super C36760x1, ? super C36760x1, C36760x1> operation) {
        C35645f0.m144276p(reduceIndexedOrNull, "$this$reduceIndexedOrNull");
        C35645f0.m144276p(operation, "operation");
        if (C36763y1.m150992w(reduceIndexedOrNull)) {
            return null;
        }
        long jM150988o = C36763y1.m150988o(reduceIndexedOrNull, 0);
        int iM140881Ee = C35340a0.m140881Ee(reduceIndexedOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                jM150988o = operation.invoke(Integer.valueOf(i11), C36760x1.m150942b(jM150988o), C36760x1.m150942b(C36763y1.m150988o(reduceIndexedOrNull, i11))).m150980q0();
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return C36760x1.m150942b(jM150988o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: R9 */
    public static final List<C36760x1> m3508R9(long[] runningReduceIndexed, InterfaceC39215q<? super Integer, ? super C36760x1, ? super C36760x1, C36760x1> operation) {
        C35645f0.m144276p(runningReduceIndexed, "$this$runningReduceIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C36763y1.m150992w(runningReduceIndexed)) {
            return C35381h0.m142535J();
        }
        long jM150988o = C36763y1.m150988o(runningReduceIndexed, 0);
        ArrayList arrayList = new ArrayList(C36763y1.m150989s(runningReduceIndexed));
        arrayList.add(C36760x1.m150942b(jM150988o));
        int iM150989s = C36763y1.m150989s(runningReduceIndexed);
        for (int i11 = 1; i11 < iM150989s; i11++) {
            jM150988o = operation.invoke(Integer.valueOf(i11), C36760x1.m150942b(jM150988o), C36760x1.m150942b(C36763y1.m150988o(runningReduceIndexed, i11))).m150980q0();
            arrayList.add(C36760x1.m150942b(jM150988o));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: Ra */
    public static final void m3509Ra(@NotNull byte[] sort, int i11, int i12) {
        C35645f0.m144276p(sort, "$this$sort");
        AbstractC35368d.Companion.m142478d(i11, i12, C35708q1.m144736s(sort));
        if (i11 < i12 - 1) {
            C35342a2.m142421j(sort, i11, i12);
        }
    }

    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Rb */
    public static final int m3510Rb(short[] sumOf, InterfaceC39210l<? super C35467d2, Integer> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM143637s = C35471e2.m143637s(sumOf);
        int iIntValue = 0;
        for (int i11 = 0; i11 < iM143637s; i11++) {
            iIntValue += selector.invoke(C35467d2.m143588b(C35471e2.m143636o(sumOf, i11))).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Rc */
    public static final Iterable<C35435z0<C35467d2>> m3511Rc(@NotNull final short[] withIndex) {
        C35645f0.m144276p(withIndex, "$this$withIndex");
        return new C35341a1(new InterfaceC39199a() { // from class: b50.f
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C2880g.m3563Vc(withIndex);
            }
        });
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: S0 */
    public static final int m3512S0(int[] component5) {
        C35645f0.m144276p(component5, "$this$component5");
        return C36744u1.m150847o(component5, 4);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: S1 */
    public static final List<C35705p1> m3513S1(byte[] dropWhile, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(dropWhile, "$this$dropWhile");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM144736s = C35708q1.m144736s(dropWhile);
        boolean z11 = false;
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(dropWhile, i11);
            if (z11) {
                arrayList.add(C35705p1.m144691b(bM144735o));
            } else if (!predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                arrayList.add(C35705p1.m144691b(bM144735o));
                z11 = true;
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: S2 */
    public static final int m3514S2(int[] first) {
        C35645f0.m144276p(first, "$this$first");
        return C36649t1.m149667j(C35340a0.m141457Wb(first));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: S3 */
    public static final void m3515S3(byte[] forEachIndexed, InterfaceC39214p<? super Integer, ? super C35705p1, C35487h2> action) {
        C35645f0.m144276p(forEachIndexed, "$this$forEachIndexed");
        C35645f0.m144276p(action, "action");
        int iM144736s = C35708q1.m144736s(forEachIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM144736s) {
            action.invoke(Integer.valueOf(i12), C35705p1.m144691b(C35708q1.m144735o(forEachIndexed, i11)));
            i11++;
            i12++;
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: S4 */
    public static final int m3516S4(byte[] indexOfLast, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(indexOfLast, "$this$indexOfLast");
        C35645f0.m144276p(predicate, "predicate");
        int length = indexOfLast.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(C35705p1.m144691b(C35705p1.m144704j(indexOfLast[length]))).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: S5 */
    public static final float m3517S5(long[] maxOf, InterfaceC39210l<? super C36760x1, Float> selector) {
        C35645f0.m144276p(maxOf, "$this$maxOf");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(maxOf)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOf, 0))).floatValue();
        int iM140881Ee = C35340a0.m140881Ee(maxOf);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOf, i11))).floatValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: S6 */
    public static final double m3518S6(byte[] minOf, InterfaceC39210l<? super C35705p1, Double> selector) {
        C35645f0.m144276p(minOf, "$this$minOf");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(minOf)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOf, 0))).doubleValue();
        int iM142388ze = C35340a0.m142388ze(minOf);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOf, i11))).doubleValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: S7 */
    public static final boolean m3519S7(long[] none) {
        C35645f0.m144276p(none, "$this$none");
        return C36763y1.m150992w(none);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: S8 */
    public static final C35705p1 m3520S8(byte[] reduceOrNull, InterfaceC39214p<? super C35705p1, ? super C35705p1, C35705p1> operation) {
        C35645f0.m144276p(reduceOrNull, "$this$reduceOrNull");
        C35645f0.m144276p(operation, "operation");
        if (C35708q1.m144739w(reduceOrNull)) {
            return null;
        }
        byte bM144735o = C35708q1.m144735o(reduceOrNull, 0);
        int iM142388ze = C35340a0.m142388ze(reduceOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                bM144735o = operation.invoke(C35705p1.m144691b(bM144735o), C35705p1.m144691b(C35708q1.m144735o(reduceOrNull, i11))).m144727o0();
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return C35705p1.m144691b(bM144735o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: S9 */
    public static final <R> List<R> m3521S9(long[] scan, R r11, InterfaceC39214p<? super R, ? super C36760x1, ? extends R> operation) {
        C35645f0.m144276p(scan, "$this$scan");
        C35645f0.m144276p(operation, "operation");
        if (C36763y1.m150992w(scan)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C36763y1.m150989s(scan) + 1);
        arrayList.add(r11);
        int iM150989s = C36763y1.m150989s(scan);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            r11 = operation.invoke(r11, C36760x1.m150942b(C36763y1.m150988o(scan, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    /* renamed from: Sa */
    public static /* synthetic */ void m3522Sa(byte[] bArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = C35708q1.m144736s(bArr);
        }
        m3509Ra(bArr, i11, i12);
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Sb */
    public static final long m3523Sb(byte[] sumOf, InterfaceC39210l<? super C35705p1, Long> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM144736s = C35708q1.m144736s(sumOf);
        long jLongValue = 0;
        for (int i11 = 0; i11 < iM144736s; i11++) {
            jLongValue += selector.invoke(C35705p1.m144691b(C35708q1.m144735o(sumOf, i11))).longValue();
        }
        return jLongValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: T0 */
    public static final byte m3525T0(byte[] component5) {
        C35645f0.m144276p(component5, "$this$component5");
        return C35708q1.m144735o(component5, 4);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: T1 */
    public static final List<C36760x1> m3526T1(long[] dropWhile, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(dropWhile, "$this$dropWhile");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM150989s = C36763y1.m150989s(dropWhile);
        boolean z11 = false;
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(dropWhile, i11);
            if (z11) {
                arrayList.add(C36760x1.m150942b(jM150988o));
            } else if (!predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                arrayList.add(C36760x1.m150942b(jM150988o));
                z11 = true;
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: T2 */
    public static final byte m3527T2(byte[] first) {
        C35645f0.m144276p(first, "$this$first");
        return C35705p1.m144704j(C35340a0.m141198Ob(first));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: T3 */
    public static final void m3528T3(int[] forEachIndexed, InterfaceC39214p<? super Integer, ? super C36649t1, C35487h2> action) {
        C35645f0.m144276p(forEachIndexed, "$this$forEachIndexed");
        C35645f0.m144276p(action, "action");
        int iM150848s = C36744u1.m150848s(forEachIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150848s) {
            action.invoke(Integer.valueOf(i12), C36649t1.m149654b(C36744u1.m150847o(forEachIndexed, i11)));
            i11++;
            i12++;
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: T4 */
    public static final int m3529T4(long[] indexOfLast, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(indexOfLast, "$this$indexOfLast");
        C35645f0.m144276p(predicate, "predicate");
        int length = indexOfLast.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(C36760x1.m150942b(C36760x1.m150955j(indexOfLast[length]))).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: T5 */
    public static final <R extends Comparable<? super R>> R m3530T5(long[] maxOf, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(maxOf, "$this$maxOf");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(maxOf)) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOf, 0)));
        int iM140881Ee = C35340a0.m140881Ee(maxOf);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                R rInvoke2 = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOf, i11)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: T6 */
    public static final float m3531T6(byte[] minOf, InterfaceC39210l<? super C35705p1, Float> selector) {
        C35645f0.m144276p(minOf, "$this$minOf");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(minOf)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOf, 0))).floatValue();
        int iM142388ze = C35340a0.m142388ze(minOf);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOf, i11))).floatValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: T7 */
    public static final boolean m3532T7(int[] none, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(none, "$this$none");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(none);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            if (predicate.invoke(C36649t1.m149654b(C36744u1.m150847o(none, i11))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: T8 */
    public static final C36649t1 m3533T8(int[] reduceOrNull, InterfaceC39214p<? super C36649t1, ? super C36649t1, C36649t1> operation) {
        C35645f0.m144276p(reduceOrNull, "$this$reduceOrNull");
        C35645f0.m144276p(operation, "operation");
        if (C36744u1.m150851w(reduceOrNull)) {
            return null;
        }
        int iM150847o = C36744u1.m150847o(reduceOrNull, 0);
        int iM140849De = C35340a0.m140849De(reduceOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                iM150847o = operation.invoke(C36649t1.m149654b(iM150847o), C36649t1.m149654b(C36744u1.m150847o(reduceOrNull, i11))).m149692q0();
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return C36649t1.m149654b(iM150847o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: T9 */
    public static final <R> List<R> m3534T9(byte[] scan, R r11, InterfaceC39214p<? super R, ? super C35705p1, ? extends R> operation) {
        C35645f0.m144276p(scan, "$this$scan");
        C35645f0.m144276p(operation, "operation");
        if (C35708q1.m144739w(scan)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C35708q1.m144736s(scan) + 1);
        arrayList.add(r11);
        int iM144736s = C35708q1.m144736s(scan);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            r11 = operation.invoke(r11, C35705p1.m144691b(C35708q1.m144735o(scan, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: Ta */
    public static final void m3535Ta(@NotNull short[] sort, int i11, int i12) {
        C35645f0.m144276p(sort, "$this$sort");
        AbstractC35368d.Companion.m142478d(i11, i12, C35471e2.m143637s(sort));
        if (i11 < i12 - 1) {
            C35342a2.m142422k(sort, i11, i12);
        }
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Tb */
    public static final long m3536Tb(int[] sumOf, InterfaceC39210l<? super C36649t1, Long> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM150848s = C36744u1.m150848s(sumOf);
        long jLongValue = 0;
        for (int i11 = 0; i11 < iM150848s; i11++) {
            jLongValue += selector.invoke(C36649t1.m149654b(C36744u1.m150847o(sumOf, i11))).longValue();
        }
        return jLongValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: U0 */
    public static final long m3538U0(long[] component5) {
        C35645f0.m144276p(component5, "$this$component5");
        return C36763y1.m150988o(component5, 4);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: U1 */
    public static final List<C36649t1> m3539U1(int[] dropWhile, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(dropWhile, "$this$dropWhile");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM150848s = C36744u1.m150848s(dropWhile);
        boolean z11 = false;
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(dropWhile, i11);
            if (z11) {
                arrayList.add(C36649t1.m149654b(iM150847o));
            } else if (!predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                arrayList.add(C36649t1.m149654b(iM150847o));
                z11 = true;
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: U2 */
    public static final byte m3540U2(byte[] first, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(first, "$this$first");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(first);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(first, i11);
            if (predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                return bM144735o;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: U3 */
    public static final void m3541U3(long[] forEachIndexed, InterfaceC39214p<? super Integer, ? super C36760x1, C35487h2> action) {
        C35645f0.m144276p(forEachIndexed, "$this$forEachIndexed");
        C35645f0.m144276p(action, "action");
        int iM150989s = C36763y1.m150989s(forEachIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150989s) {
            action.invoke(Integer.valueOf(i12), C36760x1.m150942b(C36763y1.m150988o(forEachIndexed, i11)));
            i11++;
            i12++;
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: U4 */
    public static final int m3542U4(int[] indexOfLast, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(indexOfLast, "$this$indexOfLast");
        C35645f0.m144276p(predicate, "predicate");
        int length = indexOfLast.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(C36649t1.m149654b(C36649t1.m149667j(indexOfLast[length]))).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: U5 */
    public static final double m3543U5(int[] maxOf, InterfaceC39210l<? super C36649t1, Double> selector) {
        C35645f0.m144276p(maxOf, "$this$maxOf");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(maxOf)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOf, 0))).doubleValue();
        int iM140849De = C35340a0.m140849De(maxOf);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOf, i11))).doubleValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: U6 */
    public static final <R extends Comparable<? super R>> R m3544U6(byte[] minOf, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(minOf, "$this$minOf");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(minOf)) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOf, 0)));
        int iM142388ze = C35340a0.m142388ze(minOf);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                R rInvoke2 = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOf, i11)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: U7 */
    public static final boolean m3545U7(short[] none) {
        C35645f0.m144276p(none, "$this$none");
        return C35471e2.m143640w(none);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: U8 */
    public static final C36760x1 m3546U8(long[] reduceOrNull, InterfaceC39214p<? super C36760x1, ? super C36760x1, C36760x1> operation) {
        C35645f0.m144276p(reduceOrNull, "$this$reduceOrNull");
        C35645f0.m144276p(operation, "operation");
        if (C36763y1.m150992w(reduceOrNull)) {
            return null;
        }
        long jM150988o = C36763y1.m150988o(reduceOrNull, 0);
        int iM140881Ee = C35340a0.m140881Ee(reduceOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                jM150988o = operation.invoke(C36760x1.m150942b(jM150988o), C36760x1.m150942b(C36763y1.m150988o(reduceOrNull, i11))).m150980q0();
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return C36760x1.m150942b(jM150988o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: U9 */
    public static final <R> List<R> m3547U9(int[] scan, R r11, InterfaceC39214p<? super R, ? super C36649t1, ? extends R> operation) {
        C35645f0.m144276p(scan, "$this$scan");
        C35645f0.m144276p(operation, "operation");
        if (C36744u1.m150851w(scan)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C36744u1.m150848s(scan) + 1);
        arrayList.add(r11);
        int iM150848s = C36744u1.m150848s(scan);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            r11 = operation.invoke(r11, C36649t1.m149654b(C36744u1.m150847o(scan, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    /* renamed from: Ua */
    public static /* synthetic */ void m3548Ua(short[] sArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = C35471e2.m143637s(sArr);
        }
        m3535Ta(sArr, i11, i12);
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Ub */
    public static final long m3549Ub(long[] sumOf, InterfaceC39210l<? super C36760x1, Long> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM150989s = C36763y1.m150989s(sumOf);
        long jLongValue = 0;
        for (int i11 = 0; i11 < iM150989s; i11++) {
            jLongValue += selector.invoke(C36760x1.m150942b(C36763y1.m150988o(sumOf, i11))).longValue();
        }
        return jLongValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: V0 */
    public static final short m3551V0(short[] component5) {
        C35645f0.m144276p(component5, "$this$component5");
        return C35471e2.m143636o(component5, 4);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: V1 */
    public static final List<C35467d2> m3552V1(short[] dropWhile, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(dropWhile, "$this$dropWhile");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM143637s = C35471e2.m143637s(dropWhile);
        boolean z11 = false;
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(dropWhile, i11);
            if (z11) {
                arrayList.add(C35467d2.m143588b(sM143636o));
            } else if (!predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                arrayList.add(C35467d2.m143588b(sM143636o));
                z11 = true;
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: V2 */
    public static final long m3553V2(long[] first, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(first, "$this$first");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(first);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(first, i11);
            if (predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                return jM150988o;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: V3 */
    public static final void m3554V3(short[] forEachIndexed, InterfaceC39214p<? super Integer, ? super C35467d2, C35487h2> action) {
        C35645f0.m144276p(forEachIndexed, "$this$forEachIndexed");
        C35645f0.m144276p(action, "action");
        int iM143637s = C35471e2.m143637s(forEachIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM143637s) {
            action.invoke(Integer.valueOf(i12), C35467d2.m143588b(C35471e2.m143636o(forEachIndexed, i11)));
            i11++;
            i12++;
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: V4 */
    public static final int m3555V4(short[] indexOfLast, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(indexOfLast, "$this$indexOfLast");
        C35645f0.m144276p(predicate, "predicate");
        int length = indexOfLast.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(C35467d2.m143588b(C35467d2.m143601j(indexOfLast[length]))).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: V5 */
    public static final float m3556V5(int[] maxOf, InterfaceC39210l<? super C36649t1, Float> selector) {
        C35645f0.m144276p(maxOf, "$this$maxOf");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(maxOf)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOf, 0))).floatValue();
        int iM140849De = C35340a0.m140849De(maxOf);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOf, i11))).floatValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: V6 */
    public static final double m3557V6(long[] minOf, InterfaceC39210l<? super C36760x1, Double> selector) {
        C35645f0.m144276p(minOf, "$this$minOf");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(minOf)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOf, 0))).doubleValue();
        int iM140881Ee = C35340a0.m140881Ee(minOf);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOf, i11))).doubleValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: V7 */
    public static final boolean m3558V7(short[] none, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(none, "$this$none");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(none);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            if (predicate.invoke(C35467d2.m143588b(C35471e2.m143636o(none, i11))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: V8 */
    public static final C35467d2 m3559V8(short[] reduceOrNull, InterfaceC39214p<? super C35467d2, ? super C35467d2, C35467d2> operation) {
        C35645f0.m144276p(reduceOrNull, "$this$reduceOrNull");
        C35645f0.m144276p(operation, "operation");
        if (C35471e2.m143640w(reduceOrNull)) {
            return null;
        }
        short sM143636o = C35471e2.m143636o(reduceOrNull, 0);
        int iM140945Ge = C35340a0.m140945Ge(reduceOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                sM143636o = operation.invoke(C35467d2.m143588b(sM143636o), C35467d2.m143588b(C35471e2.m143636o(reduceOrNull, i11))).m143624o0();
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return C35467d2.m143588b(sM143636o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: V9 */
    public static final <R> List<R> m3560V9(short[] scan, R r11, InterfaceC39214p<? super R, ? super C35467d2, ? extends R> operation) {
        C35645f0.m144276p(scan, "$this$scan");
        C35645f0.m144276p(operation, "operation");
        if (C35471e2.m143640w(scan)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C35471e2.m143637s(scan) + 1);
        arrayList.add(r11);
        int iM143637s = C35471e2.m143637s(scan);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            r11 = operation.invoke(r11, C35467d2.m143588b(C35471e2.m143636o(scan, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: Va */
    public static final void m3561Va(@NotNull byte[] sort) {
        C35645f0.m144276p(sort, "$this$sort");
        if (C35708q1.m144736s(sort) > 1) {
            C35342a2.m142421j(sort, 0, C35708q1.m144736s(sort));
        }
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Vb */
    public static final long m3562Vb(short[] sumOf, InterfaceC39210l<? super C35467d2, Long> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM143637s = C35471e2.m143637s(sumOf);
        long jLongValue = 0;
        for (int i11 = 0; i11 < iM143637s; i11++) {
            jLongValue += selector.invoke(C35467d2.m143588b(C35471e2.m143636o(sumOf, i11))).longValue();
        }
        return jLongValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: W1 */
    public static final short m3566W1(short[] elementAtOrElse, int i11, InterfaceC39210l<? super Integer, C35467d2> defaultValue) {
        C35645f0.m144276p(elementAtOrElse, "$this$elementAtOrElse");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= C35471e2.m143637s(elementAtOrElse)) ? defaultValue.invoke(Integer.valueOf(i11)).m143624o0() : C35471e2.m143636o(elementAtOrElse, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: W2 */
    public static final long m3567W2(long[] first) {
        C35645f0.m144276p(first, "$this$first");
        return C36760x1.m150955j(C35340a0.m141523Yb(first));
    }

    @NotNull
    /* renamed from: W3 */
    public static final C41568l m3568W3(@NotNull int[] indices) {
        C35645f0.m144276p(indices, "$this$indices");
        return C35340a0.m142228ue(indices);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: W4 */
    public static final int m3569W4(int[] last) {
        C35645f0.m144276p(last, "$this$last");
        return C36649t1.m149667j(C35340a0.m140948Gh(last));
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: W5 */
    public static final <R extends Comparable<? super R>> R m3570W5(int[] maxOf, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(maxOf, "$this$maxOf");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(maxOf)) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOf, 0)));
        int iM140849De = C35340a0.m140849De(maxOf);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                R rInvoke2 = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOf, i11)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: W6 */
    public static final float m3571W6(long[] minOf, InterfaceC39210l<? super C36760x1, Float> selector) {
        C35645f0.m144276p(minOf, "$this$minOf");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(minOf)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOf, 0))).floatValue();
        int iM140881Ee = C35340a0.m140881Ee(minOf);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOf, i11))).floatValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: W7 */
    public static final byte[] m3572W7(byte[] onEach, InterfaceC39210l<? super C35705p1, C35487h2> action) {
        C35645f0.m144276p(onEach, "$this$onEach");
        C35645f0.m144276p(action, "action");
        int iM144736s = C35708q1.m144736s(onEach);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            action.invoke(C35705p1.m144691b(C35708q1.m144735o(onEach, i11)));
        }
        return onEach;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: W8 */
    public static final byte m3573W8(byte[] reduceRight, InterfaceC39214p<? super C35705p1, ? super C35705p1, C35705p1> operation) {
        C35645f0.m144276p(reduceRight, "$this$reduceRight");
        C35645f0.m144276p(operation, "operation");
        int iM142388ze = C35340a0.m142388ze(reduceRight);
        if (iM142388ze < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bM144735o = C35708q1.m144735o(reduceRight, iM142388ze);
        for (int i11 = iM142388ze - 1; i11 >= 0; i11--) {
            bM144735o = operation.invoke(C35705p1.m144691b(C35708q1.m144735o(reduceRight, i11)), C35705p1.m144691b(bM144735o)).m144727o0();
        }
        return bM144735o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: W9 */
    public static final <R> List<R> m3574W9(byte[] scanIndexed, R r11, InterfaceC39215q<? super Integer, ? super R, ? super C35705p1, ? extends R> operation) {
        C35645f0.m144276p(scanIndexed, "$this$scanIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C35708q1.m144739w(scanIndexed)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C35708q1.m144736s(scanIndexed) + 1);
        arrayList.add(r11);
        int iM144736s = C35708q1.m144736s(scanIndexed);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, C35705p1.m144691b(C35708q1.m144735o(scanIndexed, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: Wa */
    public static final void m3575Wa(@NotNull long[] sort) {
        C35645f0.m144276p(sort, "$this$sort");
        if (C36763y1.m150989s(sort) > 1) {
            C35342a2.m142420i(sort, 0, C36763y1.m150989s(sort));
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUByte")
    /* renamed from: Wb */
    public static final int m3576Wb(@NotNull C35705p1[] c35705p1Arr) {
        C35645f0.m144276p(c35705p1Arr, "<this>");
        int iM149667j = 0;
        for (C35705p1 c35705p1 : c35705p1Arr) {
            iM149667j = C36649t1.m149667j(iM149667j + C36649t1.m149667j(c35705p1.m144727o0() & 255));
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Wc */
    public static final <R, V> List<V> m3577Wc(int[] zip, Iterable<? extends R> other, InterfaceC39214p<? super C36649t1, ? super R, ? extends V> transform) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iM150848s = C36744u1.m150848s(zip);
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), iM150848s));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= iM150848s) {
                break;
            }
            arrayList.add(transform.invoke(C36649t1.m149654b(C36744u1.m150847o(zip, i11)), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: X1 */
    public static final int m3580X1(int[] elementAtOrElse, int i11, InterfaceC39210l<? super Integer, C36649t1> defaultValue) {
        C35645f0.m144276p(elementAtOrElse, "$this$elementAtOrElse");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= C36744u1.m150848s(elementAtOrElse)) ? defaultValue.invoke(Integer.valueOf(i11)).m149692q0() : C36744u1.m150847o(elementAtOrElse, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: X2 */
    public static final int m3581X2(int[] first, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(first, "$this$first");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(first);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(first, i11);
            if (predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                return iM150847o;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: X4 */
    public static final byte m3583X4(byte[] last) {
        C35645f0.m144276p(last, "$this$last");
        return C35705p1.m144704j(C35340a0.m142359yh(last));
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: X5 */
    public static final double m3584X5(short[] maxOf, InterfaceC39210l<? super C35467d2, Double> selector) {
        C35645f0.m144276p(maxOf, "$this$maxOf");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(maxOf)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOf, 0))).doubleValue();
        int iM140945Ge = C35340a0.m140945Ge(maxOf);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOf, i11))).doubleValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: X6 */
    public static final <R extends Comparable<? super R>> R m3585X6(long[] minOf, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(minOf, "$this$minOf");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(minOf)) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOf, 0)));
        int iM140881Ee = C35340a0.m140881Ee(minOf);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                R rInvoke2 = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOf, i11)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: X7 */
    public static final long[] m3586X7(long[] onEach, InterfaceC39210l<? super C36760x1, C35487h2> action) {
        C35645f0.m144276p(onEach, "$this$onEach");
        C35645f0.m144276p(action, "action");
        int iM150989s = C36763y1.m150989s(onEach);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            action.invoke(C36760x1.m150942b(C36763y1.m150988o(onEach, i11)));
        }
        return onEach;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: X8 */
    public static final int m3587X8(int[] reduceRight, InterfaceC39214p<? super C36649t1, ? super C36649t1, C36649t1> operation) {
        C35645f0.m144276p(reduceRight, "$this$reduceRight");
        C35645f0.m144276p(operation, "operation");
        int iM140849De = C35340a0.m140849De(reduceRight);
        if (iM140849De < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iM150847o = C36744u1.m150847o(reduceRight, iM140849De);
        for (int i11 = iM140849De - 1; i11 >= 0; i11--) {
            iM150847o = operation.invoke(C36649t1.m149654b(C36744u1.m150847o(reduceRight, i11)), C36649t1.m149654b(iM150847o)).m149692q0();
        }
        return iM150847o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: X9 */
    public static final <R> List<R> m3588X9(short[] scanIndexed, R r11, InterfaceC39215q<? super Integer, ? super R, ? super C35467d2, ? extends R> operation) {
        C35645f0.m144276p(scanIndexed, "$this$scanIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C35471e2.m143640w(scanIndexed)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C35471e2.m143637s(scanIndexed) + 1);
        arrayList.add(r11);
        int iM143637s = C35471e2.m143637s(scanIndexed);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, C35467d2.m143588b(C35471e2.m143636o(scanIndexed, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: Xa */
    public static final void m3589Xa(@NotNull int[] sort, int i11, int i12) {
        C35645f0.m144276p(sort, "$this$sort");
        AbstractC35368d.Companion.m142478d(i11, i12, C36744u1.m150848s(sort));
        if (i11 < i12 - 1) {
            C35342a2.m142423l(sort, i11, i12);
        }
    }

    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Xb */
    public static final int m3590Xb(byte[] sumOf, InterfaceC39210l<? super C35705p1, C36649t1> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        int iM144736s = C35708q1.m144736s(sumOf);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(C35705p1.m144691b(C35708q1.m144735o(sumOf, i11))).m149692q0());
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Xc */
    public static final <R, V> List<V> m3591Xc(long[] zip, R[] other, InterfaceC39214p<? super C36760x1, ? super R, ? extends V> transform) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(C36763y1.m150989s(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(C36760x1.m150942b(C36763y1.m150988o(zip, i11)), other[i11]));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Y1 */
    public static final long m3594Y1(long[] elementAtOrElse, int i11, InterfaceC39210l<? super Integer, C36760x1> defaultValue) {
        C35645f0.m144276p(elementAtOrElse, "$this$elementAtOrElse");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= C36763y1.m150989s(elementAtOrElse)) ? defaultValue.invoke(Integer.valueOf(i11)).m150980q0() : C36763y1.m150988o(elementAtOrElse, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Y2 */
    public static final short m3595Y2(short[] first) {
        C35645f0.m144276p(first, "$this$first");
        return C35467d2.m143601j(C35340a0.m141653cc(first));
    }

    @NotNull
    /* renamed from: Y3 */
    public static final C41568l m3596Y3(@NotNull byte[] indices) {
        C35645f0.m144276p(indices, "$this$indices");
        return C35340a0.m142100qe(indices);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Y4 */
    public static final byte m3597Y4(byte[] last, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(last, "$this$last");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(last) - 1;
        if (iM144736s >= 0) {
            while (true) {
                int i11 = iM144736s - 1;
                byte bM144735o = C35708q1.m144735o(last, iM144736s);
                if (!predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    iM144736s = i11;
                } else {
                    return bM144735o;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Y5 */
    public static final float m3598Y5(short[] maxOf, InterfaceC39210l<? super C35467d2, Float> selector) {
        C35645f0.m144276p(maxOf, "$this$maxOf");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(maxOf)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOf, 0))).floatValue();
        int iM140945Ge = C35340a0.m140945Ge(maxOf);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOf, i11))).floatValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Y6 */
    public static final double m3599Y6(int[] minOf, InterfaceC39210l<? super C36649t1, Double> selector) {
        C35645f0.m144276p(minOf, "$this$minOf");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(minOf)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOf, 0))).doubleValue();
        int iM140849De = C35340a0.m140849De(minOf);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOf, i11))).doubleValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Y7 */
    public static final int[] m3600Y7(int[] onEach, InterfaceC39210l<? super C36649t1, C35487h2> action) {
        C35645f0.m144276p(onEach, "$this$onEach");
        C35645f0.m144276p(action, "action");
        int iM150848s = C36744u1.m150848s(onEach);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            action.invoke(C36649t1.m149654b(C36744u1.m150847o(onEach, i11)));
        }
        return onEach;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Y8 */
    public static final long m3601Y8(long[] reduceRight, InterfaceC39214p<? super C36760x1, ? super C36760x1, C36760x1> operation) {
        C35645f0.m144276p(reduceRight, "$this$reduceRight");
        C35645f0.m144276p(operation, "operation");
        int iM140881Ee = C35340a0.m140881Ee(reduceRight);
        if (iM140881Ee < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jM150988o = C36763y1.m150988o(reduceRight, iM140881Ee);
        for (int i11 = iM140881Ee - 1; i11 >= 0; i11--) {
            jM150988o = operation.invoke(C36760x1.m150942b(C36763y1.m150988o(reduceRight, i11)), C36760x1.m150942b(jM150988o)).m150980q0();
        }
        return jM150988o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Y9 */
    public static final <R> List<R> m3602Y9(long[] scanIndexed, R r11, InterfaceC39215q<? super Integer, ? super R, ? super C36760x1, ? extends R> operation) {
        C35645f0.m144276p(scanIndexed, "$this$scanIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C36763y1.m150992w(scanIndexed)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C36763y1.m150989s(scanIndexed) + 1);
        arrayList.add(r11);
        int iM150989s = C36763y1.m150989s(scanIndexed);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, C36760x1.m150942b(C36763y1.m150988o(scanIndexed, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    /* renamed from: Ya */
    public static /* synthetic */ void m3603Ya(int[] iArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = C36744u1.m150848s(iArr);
        }
        m3589Xa(iArr, i11, i12);
    }

    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Yb */
    public static final int m3604Yb(int[] sumOf, InterfaceC39210l<? super C36649t1, C36649t1> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        int iM150848s = C36744u1.m150848s(sumOf);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(C36649t1.m149654b(C36744u1.m150847o(sumOf, i11))).m149692q0());
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Yc */
    public static final <R> List<Pair<C36649t1, R>> m3605Yc(@NotNull int[] zip, @NotNull R[] other) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(C36744u1.m150848s(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            int iM150847o = C36744u1.m150847o(zip, i11);
            arrayList.add(C35632j1.m144207a(C36649t1.m149654b(iM150847o), other[i11]));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Z1 */
    public static final byte m3608Z1(byte[] elementAtOrElse, int i11, InterfaceC39210l<? super Integer, C35705p1> defaultValue) {
        C35645f0.m144276p(elementAtOrElse, "$this$elementAtOrElse");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= C35708q1.m144736s(elementAtOrElse)) ? defaultValue.invoke(Integer.valueOf(i11)).m144727o0() : C35708q1.m144735o(elementAtOrElse, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Z2 */
    public static final short m3609Z2(short[] first, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(first, "$this$first");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(first);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(first, i11);
            if (predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                return sM143636o;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Z4 */
    public static final long m3611Z4(long[] last, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(last, "$this$last");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(last) - 1;
        if (iM150989s >= 0) {
            while (true) {
                int i11 = iM150989s - 1;
                long jM150988o = C36763y1.m150988o(last, iM150989s);
                if (!predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    iM150989s = i11;
                } else {
                    return jM150988o;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Z5 */
    public static final <R extends Comparable<? super R>> R m3612Z5(short[] maxOf, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(maxOf, "$this$maxOf");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(maxOf)) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOf, 0)));
        int iM140945Ge = C35340a0.m140945Ge(maxOf);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                R rInvoke2 = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOf, i11)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Z6 */
    public static final float m3613Z6(int[] minOf, InterfaceC39210l<? super C36649t1, Float> selector) {
        C35645f0.m144276p(minOf, "$this$minOf");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(minOf)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOf, 0))).floatValue();
        int iM140849De = C35340a0.m140849De(minOf);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOf, i11))).floatValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Z7 */
    public static final short[] m3614Z7(short[] onEach, InterfaceC39210l<? super C35467d2, C35487h2> action) {
        C35645f0.m144276p(onEach, "$this$onEach");
        C35645f0.m144276p(action, "action");
        int iM143637s = C35471e2.m143637s(onEach);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            action.invoke(C35467d2.m143588b(C35471e2.m143636o(onEach, i11)));
        }
        return onEach;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Z8 */
    public static final short m3615Z8(short[] reduceRight, InterfaceC39214p<? super C35467d2, ? super C35467d2, C35467d2> operation) {
        C35645f0.m144276p(reduceRight, "$this$reduceRight");
        C35645f0.m144276p(operation, "operation");
        int iM140945Ge = C35340a0.m140945Ge(reduceRight);
        if (iM140945Ge < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sM143636o = C35471e2.m143636o(reduceRight, iM140945Ge);
        for (int i11 = iM140945Ge - 1; i11 >= 0; i11--) {
            sM143636o = operation.invoke(C35467d2.m143588b(C35471e2.m143636o(reduceRight, i11)), C35467d2.m143588b(sM143636o)).m143624o0();
        }
        return sM143636o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Z9 */
    public static final <R> List<R> m3616Z9(int[] scanIndexed, R r11, InterfaceC39215q<? super Integer, ? super R, ? super C36649t1, ? extends R> operation) {
        C35645f0.m144276p(scanIndexed, "$this$scanIndexed");
        C35645f0.m144276p(operation, "operation");
        if (C36744u1.m150851w(scanIndexed)) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(C36744u1.m150848s(scanIndexed) + 1);
        arrayList.add(r11);
        int iM150848s = C36744u1.m150848s(scanIndexed);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, C36649t1.m149654b(C36744u1.m150847o(scanIndexed, i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: Za */
    public static final void m3617Za(@NotNull short[] sort) {
        C35645f0.m144276p(sort, "$this$sort");
        if (C35471e2.m143637s(sort) > 1) {
            C35342a2.m142422k(sort, 0, C35471e2.m143637s(sort));
        }
    }

    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Zb */
    public static final int m3618Zb(long[] sumOf, InterfaceC39210l<? super C36760x1, C36649t1> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        int iM150989s = C36763y1.m150989s(sumOf);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(C36760x1.m150942b(C36763y1.m150988o(sumOf, i11))).m149692q0());
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: Zc */
    public static final <R> List<Pair<C36760x1, R>> m3619Zc(@NotNull long[] zip, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        int iM150989s = C36763y1.m150989s(zip);
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), iM150989s));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= iM150989s) {
                break;
            }
            arrayList.add(C35632j1.m144207a(C36760x1.m150942b(C36763y1.m150988o(zip, i11)), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: a0 */
    public static final boolean m3620a0(byte[] all, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(all, "$this$all");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(all);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            if (!predicate.invoke(C35705p1.m144691b(C35708q1.m144735o(all, i11))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: a1 */
    public static final int m3621a1(@Nullable byte[] bArr) {
        if (bArr == null) {
            bArr = null;
        }
        return Arrays.hashCode(bArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: a2 */
    public static final C35705p1 m3622a2(byte[] elementAtOrNull, int i11) {
        C35645f0.m144276p(elementAtOrNull, "$this$elementAtOrNull");
        return m3848q4(elementAtOrNull, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: a3 */
    public static final C36649t1 m3623a3(@NotNull int[] firstOrNull) {
        C35645f0.m144276p(firstOrNull, "$this$firstOrNull");
        if (C36744u1.m150851w(firstOrNull)) {
            return null;
        }
        return C36649t1.m149654b(C36744u1.m150847o(firstOrNull, 0));
    }

    @NotNull
    /* renamed from: a4 */
    public static final C41568l m3624a4(@NotNull long[] indices) {
        C35645f0.m144276p(indices, "$this$indices");
        return C35340a0.m142260ve(indices);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: a5 */
    public static final long m3625a5(long[] last) {
        C35645f0.m144276p(last, "$this$last");
        return C36760x1.m150955j(C35340a0.m141012Ih(last));
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: a6 */
    public static final <R extends Comparable<? super R>> R m3626a6(byte[] maxOfOrNull, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(maxOfOrNull, "$this$maxOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(maxOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOfOrNull, 0)));
        int iM142388ze = C35340a0.m142388ze(maxOfOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                R rInvoke2 = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOfOrNull, i11)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: a7 */
    public static final <R extends Comparable<? super R>> R m3627a7(int[] minOf, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(minOf, "$this$minOf");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(minOf)) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOf, 0)));
        int iM140849De = C35340a0.m140849De(minOf);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                R rInvoke2 = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOf, i11)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: a8 */
    public static final byte[] m3628a8(byte[] onEachIndexed, InterfaceC39214p<? super Integer, ? super C35705p1, C35487h2> action) {
        C35645f0.m144276p(onEachIndexed, "$this$onEachIndexed");
        C35645f0.m144276p(action, "action");
        int iM144736s = C35708q1.m144736s(onEachIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM144736s) {
            action.invoke(Integer.valueOf(i12), C35705p1.m144691b(C35708q1.m144735o(onEachIndexed, i11)));
            i11++;
            i12++;
        }
        return onEachIndexed;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: a9 */
    public static final int m3629a9(int[] reduceRightIndexed, InterfaceC39215q<? super Integer, ? super C36649t1, ? super C36649t1, C36649t1> operation) {
        C35645f0.m144276p(reduceRightIndexed, "$this$reduceRightIndexed");
        C35645f0.m144276p(operation, "operation");
        int iM140849De = C35340a0.m140849De(reduceRightIndexed);
        if (iM140849De < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iM150847o = C36744u1.m150847o(reduceRightIndexed, iM140849De);
        for (int i11 = iM140849De - 1; i11 >= 0; i11--) {
            iM150847o = operation.invoke(Integer.valueOf(i11), C36649t1.m149654b(C36744u1.m150847o(reduceRightIndexed, i11)), C36649t1.m149654b(iM150847o)).m149692q0();
        }
        return iM150847o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: aa */
    public static final void m3630aa(@NotNull int[] shuffle) {
        C35645f0.m144276p(shuffle, "$this$shuffle");
        m3644ba(shuffle, Random.Default);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: ab */
    public static final void m3631ab(@NotNull int[] sortDescending) {
        C35645f0.m144276p(sortDescending, "$this$sortDescending");
        if (C36744u1.m150848s(sortDescending) > 1) {
            m3470Oa(sortDescending);
            C35340a0.m141858ir(sortDescending);
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    /* renamed from: ac */
    public static final int m3632ac(@NotNull C36649t1[] c36649t1Arr) {
        C35645f0.m144276p(c36649t1Arr, "<this>");
        int iM149667j = 0;
        for (C36649t1 c36649t1 : c36649t1Arr) {
            iM149667j = C36649t1.m149667j(iM149667j + c36649t1.m149692q0());
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: ad */
    public static final <R> List<Pair<C36649t1, R>> m3633ad(@NotNull int[] zip, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        int iM150848s = C36744u1.m150848s(zip);
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), iM150848s));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= iM150848s) {
                break;
            }
            arrayList.add(C35632j1.m144207a(C36649t1.m149654b(C36744u1.m150847o(zip, i11)), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: b0 */
    public static final boolean m3634b0(long[] all, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(all, "$this$all");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(all);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            if (!predicate.invoke(C36760x1.m150942b(C36763y1.m150988o(all, i11))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: b1 */
    public static final int m3635b1(@Nullable int[] iArr) {
        if (iArr == null) {
            iArr = null;
        }
        return Arrays.hashCode(iArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: b2 */
    public static final C35467d2 m3636b2(short[] elementAtOrNull, int i11) {
        C35645f0.m144276p(elementAtOrNull, "$this$elementAtOrNull");
        return m3862r4(elementAtOrNull, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: b3 */
    public static final C35705p1 m3637b3(@NotNull byte[] firstOrNull) {
        C35645f0.m144276p(firstOrNull, "$this$firstOrNull");
        if (C35708q1.m144739w(firstOrNull)) {
            return null;
        }
        return C35705p1.m144691b(C35708q1.m144735o(firstOrNull, 0));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: b5 */
    public static final int m3639b5(int[] last, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(last, "$this$last");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(last) - 1;
        if (iM150848s >= 0) {
            while (true) {
                int i11 = iM150848s - 1;
                int iM150847o = C36744u1.m150847o(last, iM150848s);
                if (!predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    iM150848s = i11;
                } else {
                    return iM150847o;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: b6 */
    public static final Double m3640b6(byte[] maxOfOrNull, InterfaceC39210l<? super C35705p1, Double> selector) {
        C35645f0.m144276p(maxOfOrNull, "$this$maxOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(maxOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOfOrNull, 0))).doubleValue();
        int iM142388ze = C35340a0.m142388ze(maxOfOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOfOrNull, i11))).doubleValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: b7 */
    public static final double m3641b7(short[] minOf, InterfaceC39210l<? super C35467d2, Double> selector) {
        C35645f0.m144276p(minOf, "$this$minOf");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(minOf)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOf, 0))).doubleValue();
        int iM140945Ge = C35340a0.m140945Ge(minOf);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOf, i11))).doubleValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: b8 */
    public static final int[] m3642b8(int[] onEachIndexed, InterfaceC39214p<? super Integer, ? super C36649t1, C35487h2> action) {
        C35645f0.m144276p(onEachIndexed, "$this$onEachIndexed");
        C35645f0.m144276p(action, "action");
        int iM150848s = C36744u1.m150848s(onEachIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150848s) {
            action.invoke(Integer.valueOf(i12), C36649t1.m149654b(C36744u1.m150847o(onEachIndexed, i11)));
            i11++;
            i12++;
        }
        return onEachIndexed;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: b9 */
    public static final byte m3643b9(byte[] reduceRightIndexed, InterfaceC39215q<? super Integer, ? super C35705p1, ? super C35705p1, C35705p1> operation) {
        C35645f0.m144276p(reduceRightIndexed, "$this$reduceRightIndexed");
        C35645f0.m144276p(operation, "operation");
        int iM142388ze = C35340a0.m142388ze(reduceRightIndexed);
        if (iM142388ze < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bM144735o = C35708q1.m144735o(reduceRightIndexed, iM142388ze);
        for (int i11 = iM142388ze - 1; i11 >= 0; i11--) {
            bM144735o = operation.invoke(Integer.valueOf(i11), C35705p1.m144691b(C35708q1.m144735o(reduceRightIndexed, i11)), C35705p1.m144691b(bM144735o)).m144727o0();
        }
        return bM144735o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: ba */
    public static final void m3644ba(@NotNull int[] shuffle, @NotNull Random random) {
        C35645f0.m144276p(shuffle, "$this$shuffle");
        C35645f0.m144276p(random, "random");
        for (int iM140849De = C35340a0.m140849De(shuffle); iM140849De > 0; iM140849De--) {
            int iNextInt = random.nextInt(iM140849De + 1);
            int iM150847o = C36744u1.m150847o(shuffle, iM140849De);
            C36744u1.m150853y(shuffle, iM140849De, C36744u1.m150847o(shuffle, iNextInt));
            C36744u1.m150853y(shuffle, iNextInt, iM150847o);
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: bb */
    public static final void m3645bb(@NotNull long[] sortDescending, int i11, int i12) {
        C35645f0.m144276p(sortDescending, "$this$sortDescending");
        m3483Pa(sortDescending, i11, i12);
        C35340a0.m141953lr(sortDescending, i11, i12);
    }

    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: bc */
    public static final int m3646bc(short[] sumOf, InterfaceC39210l<? super C35467d2, C36649t1> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        int iM143637s = C35471e2.m143637s(sumOf);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(C35467d2.m143588b(C35471e2.m143636o(sumOf, i11))).m149692q0());
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: bd */
    public static final <V> List<V> m3647bd(byte[] zip, byte[] other, InterfaceC39214p<? super C35705p1, ? super C35705p1, ? extends V> transform) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(C35708q1.m144736s(zip), C35708q1.m144736s(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(C35705p1.m144691b(C35708q1.m144735o(zip, i11)), C35705p1.m144691b(C35708q1.m144735o(other, i11))));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: c0 */
    public static final boolean m3648c0(int[] all, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(all, "$this$all");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(all);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            if (!predicate.invoke(C36649t1.m149654b(C36744u1.m150847o(all, i11))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: c1 */
    public static final int m3649c1(@Nullable short[] sArr) {
        if (sArr == null) {
            sArr = null;
        }
        return Arrays.hashCode(sArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: c2 */
    public static final C36649t1 m3650c2(int[] elementAtOrNull, int i11) {
        C35645f0.m144276p(elementAtOrNull, "$this$elementAtOrNull");
        return m3876s4(elementAtOrNull, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: c3 */
    public static final C35705p1 m3651c3(byte[] firstOrNull, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(firstOrNull, "$this$firstOrNull");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(firstOrNull);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(firstOrNull, i11);
            if (predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                return C35705p1.m144691b(bM144735o);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: c4 */
    public static final C41568l m3652c4(@NotNull short[] indices) {
        C35645f0.m144276p(indices, "$this$indices");
        return C35340a0.m142324xe(indices);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: c5 */
    public static final short m3653c5(short[] last) {
        C35645f0.m144276p(last, "$this$last");
        return C35467d2.m143601j(C35340a0.m141140Mh(last));
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: c6 */
    public static final Float m3654c6(byte[] maxOfOrNull, InterfaceC39210l<? super C35705p1, Float> selector) {
        C35645f0.m144276p(maxOfOrNull, "$this$maxOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(maxOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOfOrNull, 0))).floatValue();
        int iM142388ze = C35340a0.m142388ze(maxOfOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOfOrNull, i11))).floatValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: c7 */
    public static final float m3655c7(short[] minOf, InterfaceC39210l<? super C35467d2, Float> selector) {
        C35645f0.m144276p(minOf, "$this$minOf");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(minOf)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOf, 0))).floatValue();
        int iM140945Ge = C35340a0.m140945Ge(minOf);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOf, i11))).floatValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: c8 */
    public static final long[] m3656c8(long[] onEachIndexed, InterfaceC39214p<? super Integer, ? super C36760x1, C35487h2> action) {
        C35645f0.m144276p(onEachIndexed, "$this$onEachIndexed");
        C35645f0.m144276p(action, "action");
        int iM150989s = C36763y1.m150989s(onEachIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150989s) {
            action.invoke(Integer.valueOf(i12), C36760x1.m150942b(C36763y1.m150988o(onEachIndexed, i11)));
            i11++;
            i12++;
        }
        return onEachIndexed;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: c9 */
    public static final short m3657c9(short[] reduceRightIndexed, InterfaceC39215q<? super Integer, ? super C35467d2, ? super C35467d2, C35467d2> operation) {
        C35645f0.m144276p(reduceRightIndexed, "$this$reduceRightIndexed");
        C35645f0.m144276p(operation, "operation");
        int iM140945Ge = C35340a0.m140945Ge(reduceRightIndexed);
        if (iM140945Ge < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sM143636o = C35471e2.m143636o(reduceRightIndexed, iM140945Ge);
        for (int i11 = iM140945Ge - 1; i11 >= 0; i11--) {
            sM143636o = operation.invoke(Integer.valueOf(i11), C35467d2.m143588b(C35471e2.m143636o(reduceRightIndexed, i11)), C35467d2.m143588b(sM143636o)).m143624o0();
        }
        return sM143636o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: ca */
    public static final void m3658ca(@NotNull byte[] shuffle) {
        C35645f0.m144276p(shuffle, "$this$shuffle");
        m3700fa(shuffle, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: cb */
    public static final void m3659cb(@NotNull byte[] sortDescending, int i11, int i12) {
        C35645f0.m144276p(sortDescending, "$this$sortDescending");
        m3509Ra(sortDescending, i11, i12);
        C35340a0.m141637br(sortDescending, i11, i12);
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: cc */
    public static final long m3660cc(byte[] sumOf, InterfaceC39210l<? super C35705p1, C36760x1> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        int iM144736s = C35708q1.m144736s(sumOf);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(C35705p1.m144691b(C35708q1.m144735o(sumOf, i11))).m150980q0());
        }
        return jM150955j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: cd */
    public static final <R> List<Pair<C35467d2, R>> m3661cd(@NotNull short[] zip, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        int iM143637s = C35471e2.m143637s(zip);
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), iM143637s));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= iM143637s) {
                break;
            }
            arrayList.add(C35632j1.m144207a(C35467d2.m143588b(C35471e2.m143636o(zip, i11)), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: d0 */
    public static final boolean m3662d0(short[] all, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(all, "$this$all");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(all);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            if (!predicate.invoke(C35467d2.m143588b(C35471e2.m143636o(all, i11))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: d1 */
    public static final int m3663d1(@Nullable long[] jArr) {
        if (jArr == null) {
            jArr = null;
        }
        return Arrays.hashCode(jArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: d2 */
    public static final C36760x1 m3664d2(long[] elementAtOrNull, int i11) {
        C35645f0.m144276p(elementAtOrNull, "$this$elementAtOrNull");
        return m3890t4(elementAtOrNull, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: d3 */
    public static final C36760x1 m3665d3(long[] firstOrNull, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(firstOrNull, "$this$firstOrNull");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(firstOrNull);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(firstOrNull, i11);
            if (predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                return C36760x1.m150942b(jM150988o);
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: d5 */
    public static final short m3667d5(short[] last, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(last, "$this$last");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(last) - 1;
        if (iM143637s >= 0) {
            while (true) {
                int i11 = iM143637s - 1;
                short sM143636o = C35471e2.m143636o(last, iM143637s);
                if (!predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    iM143637s = i11;
                } else {
                    return sM143636o;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: d6 */
    public static final <R extends Comparable<? super R>> R m3668d6(long[] maxOfOrNull, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(maxOfOrNull, "$this$maxOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(maxOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOfOrNull, 0)));
        int iM140881Ee = C35340a0.m140881Ee(maxOfOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                R rInvoke2 = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOfOrNull, i11)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: d7 */
    public static final <R extends Comparable<? super R>> R m3669d7(short[] minOf, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(minOf, "$this$minOf");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(minOf)) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOf, 0)));
        int iM140945Ge = C35340a0.m140945Ge(minOf);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                R rInvoke2 = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOf, i11)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: d8 */
    public static final short[] m3670d8(short[] onEachIndexed, InterfaceC39214p<? super Integer, ? super C35467d2, C35487h2> action) {
        C35645f0.m144276p(onEachIndexed, "$this$onEachIndexed");
        C35645f0.m144276p(action, "action");
        int iM143637s = C35471e2.m143637s(onEachIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM143637s) {
            action.invoke(Integer.valueOf(i12), C35467d2.m143588b(C35471e2.m143636o(onEachIndexed, i11)));
            i11++;
            i12++;
        }
        return onEachIndexed;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: d9 */
    public static final long m3671d9(long[] reduceRightIndexed, InterfaceC39215q<? super Integer, ? super C36760x1, ? super C36760x1, C36760x1> operation) {
        C35645f0.m144276p(reduceRightIndexed, "$this$reduceRightIndexed");
        C35645f0.m144276p(operation, "operation");
        int iM140881Ee = C35340a0.m140881Ee(reduceRightIndexed);
        if (iM140881Ee < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jM150988o = C36763y1.m150988o(reduceRightIndexed, iM140881Ee);
        for (int i11 = iM140881Ee - 1; i11 >= 0; i11--) {
            jM150988o = operation.invoke(Integer.valueOf(i11), C36760x1.m150942b(C36763y1.m150988o(reduceRightIndexed, i11)), C36760x1.m150942b(jM150988o)).m150980q0();
        }
        return jM150988o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: da */
    public static final void m3672da(@NotNull long[] shuffle, @NotNull Random random) {
        C35645f0.m144276p(shuffle, "$this$shuffle");
        C35645f0.m144276p(random, "random");
        for (int iM140881Ee = C35340a0.m140881Ee(shuffle); iM140881Ee > 0; iM140881Ee--) {
            int iNextInt = random.nextInt(iM140881Ee + 1);
            long jM150988o = C36763y1.m150988o(shuffle, iM140881Ee);
            C36763y1.m150994y(shuffle, iM140881Ee, C36763y1.m150988o(shuffle, iNextInt));
            C36763y1.m150994y(shuffle, iNextInt, jM150988o);
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: db */
    public static final void m3673db(@NotNull short[] sortDescending, int i11, int i12) {
        C35645f0.m144276p(sortDescending, "$this$sortDescending");
        m3535Ta(sortDescending, i11, i12);
        C35340a0.m142081pr(sortDescending, i11, i12);
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: dc */
    public static final long m3674dc(int[] sumOf, InterfaceC39210l<? super C36649t1, C36760x1> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        int iM150848s = C36744u1.m150848s(sumOf);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(C36649t1.m149654b(C36744u1.m150847o(sumOf, i11))).m150980q0());
        }
        return jM150955j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: dd */
    public static final <R> List<Pair<C35705p1, R>> m3675dd(@NotNull byte[] zip, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        int iM144736s = C35708q1.m144736s(zip);
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), iM144736s));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= iM144736s) {
                break;
            }
            arrayList.add(C35632j1.m144207a(C35705p1.m144691b(C35708q1.m144735o(zip, i11)), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: e0 */
    public static final boolean m3676e0(int[] any) {
        C35645f0.m144276p(any, "$this$any");
        return C35340a0.m142218u5(any);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @NotNull
    /* renamed from: e1 */
    public static String m3677e1(@Nullable byte[] bArr) {
        String strM143370r3;
        return (bArr == null || (strM143370r3 = C35411r0.m143370r3(C35708q1.m144728c(bArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strM143370r3;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: e2 */
    public static final void m3678e2(@NotNull int[] fill, int i11, int i12, int i13) {
        C35645f0.m144276p(fill, "$this$fill");
        C35407q.m142889K1(fill, i11, i12, i13);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: e3 */
    public static final C36760x1 m3679e3(@NotNull long[] firstOrNull) {
        C35645f0.m144276p(firstOrNull, "$this$firstOrNull");
        if (C36763y1.m150992w(firstOrNull)) {
            return null;
        }
        return C36760x1.m150942b(C36763y1.m150988o(firstOrNull, 0));
    }

    /* renamed from: e4 */
    public static final int m3680e4(@NotNull int[] lastIndex) {
        C35645f0.m144276p(lastIndex, "$this$lastIndex");
        return C35340a0.m140849De(lastIndex);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: e5 */
    public static final int m3681e5(long[] lastIndexOf, long j11) {
        C35645f0.m144276p(lastIndexOf, "$this$lastIndexOf");
        return C35340a0.m141430Vh(lastIndexOf, j11);
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: e6 */
    public static final Double m3682e6(long[] maxOfOrNull, InterfaceC39210l<? super C36760x1, Double> selector) {
        C35645f0.m144276p(maxOfOrNull, "$this$maxOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(maxOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOfOrNull, 0))).doubleValue();
        int iM140881Ee = C35340a0.m140881Ee(maxOfOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOfOrNull, i11))).doubleValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: e7 */
    public static final <R extends Comparable<? super R>> R m3683e7(byte[] minOfOrNull, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(minOfOrNull, "$this$minOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(minOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOfOrNull, 0)));
        int iM142388ze = C35340a0.m142388ze(minOfOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                R rInvoke2 = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOfOrNull, i11)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: e8 */
    public static final long[] m3684e8(long[] plus, long j11) {
        C35645f0.m144276p(plus, "$this$plus");
        return C36763y1.m150983h(C35407q.m143082t3(plus, j11));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: e9 */
    public static final C36649t1 m3685e9(int[] reduceRightIndexedOrNull, InterfaceC39215q<? super Integer, ? super C36649t1, ? super C36649t1, C36649t1> operation) {
        C35645f0.m144276p(reduceRightIndexedOrNull, "$this$reduceRightIndexedOrNull");
        C35645f0.m144276p(operation, "operation");
        int iM140849De = C35340a0.m140849De(reduceRightIndexedOrNull);
        if (iM140849De < 0) {
            return null;
        }
        int iM150847o = C36744u1.m150847o(reduceRightIndexedOrNull, iM140849De);
        for (int i11 = iM140849De - 1; i11 >= 0; i11--) {
            iM150847o = operation.invoke(Integer.valueOf(i11), C36649t1.m149654b(C36744u1.m150847o(reduceRightIndexedOrNull, i11)), C36649t1.m149654b(iM150847o)).m149692q0();
        }
        return C36649t1.m149654b(iM150847o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: ea */
    public static final void m3686ea(@NotNull long[] shuffle) {
        C35645f0.m144276p(shuffle, "$this$shuffle");
        m3672da(shuffle, Random.Default);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: eb */
    public static final void m3687eb(@NotNull byte[] sortDescending) {
        C35645f0.m144276p(sortDescending, "$this$sortDescending");
        if (C35708q1.m144736s(sortDescending) > 1) {
            m3561Va(sortDescending);
            C35340a0.m141605ar(sortDescending);
        }
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: ec */
    public static final long m3688ec(long[] sumOf, InterfaceC39210l<? super C36760x1, C36760x1> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        int iM150989s = C36763y1.m150989s(sumOf);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(C36760x1.m150942b(C36763y1.m150988o(sumOf, i11))).m150980q0());
        }
        return jM150955j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: ed */
    public static final <V> List<V> m3689ed(int[] zip, int[] other, InterfaceC39214p<? super C36649t1, ? super C36649t1, ? extends V> transform) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(C36744u1.m150848s(zip), C36744u1.m150848s(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(C36649t1.m149654b(C36744u1.m150847o(zip, i11)), C36649t1.m149654b(C36744u1.m150847o(other, i11))));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: f0 */
    public static final boolean m3690f0(byte[] any) {
        C35645f0.m144276p(any, "$this$any");
        return C35340a0.m141962m5(any);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @NotNull
    /* renamed from: f1 */
    public static String m3691f1(@Nullable int[] iArr) {
        String strM143370r3;
        return (iArr == null || (strM143370r3 = C35411r0.m143370r3(C36744u1.m150840c(iArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strM143370r3;
    }

    /* renamed from: f2 */
    public static /* synthetic */ void m3692f2(int[] iArr, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i12 = 0;
        }
        if ((i14 & 4) != 0) {
            i13 = C36744u1.m150848s(iArr);
        }
        m3678e2(iArr, i11, i12, i13);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: f3 */
    public static final C36649t1 m3693f3(int[] firstOrNull, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(firstOrNull, "$this$firstOrNull");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(firstOrNull);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(firstOrNull, i11);
            if (predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                return C36649t1.m149654b(iM150847o);
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: f5 */
    public static final int m3695f5(short[] lastIndexOf, short s11) {
        C35645f0.m144276p(lastIndexOf, "$this$lastIndexOf");
        return C35340a0.m141496Xh(lastIndexOf, s11);
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: f6 */
    public static final Float m3696f6(long[] maxOfOrNull, InterfaceC39210l<? super C36760x1, Float> selector) {
        C35645f0.m144276p(maxOfOrNull, "$this$maxOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(maxOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOfOrNull, 0))).floatValue();
        int iM140881Ee = C35340a0.m140881Ee(maxOfOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOfOrNull, i11))).floatValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: f7 */
    public static final Double m3697f7(byte[] minOfOrNull, InterfaceC39210l<? super C35705p1, Double> selector) {
        C35645f0.m144276p(minOfOrNull, "$this$minOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(minOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOfOrNull, 0))).doubleValue();
        int iM142388ze = C35340a0.m142388ze(minOfOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOfOrNull, i11))).doubleValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: f8 */
    public static final int[] m3698f8(@NotNull int[] plus, @NotNull Collection<C36649t1> elements) {
        C35645f0.m144276p(plus, "$this$plus");
        C35645f0.m144276p(elements, "elements");
        int iM150848s = C36744u1.m150848s(plus);
        int[] iArrCopyOf = Arrays.copyOf(plus, C36744u1.m150848s(plus) + elements.size());
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        Iterator<C36649t1> it = elements.iterator();
        while (it.hasNext()) {
            iArrCopyOf[iM150848s] = it.next().m149692q0();
            iM150848s++;
        }
        return C36744u1.m150842h(iArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: f9 */
    public static final C35705p1 m3699f9(byte[] reduceRightIndexedOrNull, InterfaceC39215q<? super Integer, ? super C35705p1, ? super C35705p1, C35705p1> operation) {
        C35645f0.m144276p(reduceRightIndexedOrNull, "$this$reduceRightIndexedOrNull");
        C35645f0.m144276p(operation, "operation");
        int iM142388ze = C35340a0.m142388ze(reduceRightIndexedOrNull);
        if (iM142388ze < 0) {
            return null;
        }
        byte bM144735o = C35708q1.m144735o(reduceRightIndexedOrNull, iM142388ze);
        for (int i11 = iM142388ze - 1; i11 >= 0; i11--) {
            bM144735o = operation.invoke(Integer.valueOf(i11), C35705p1.m144691b(C35708q1.m144735o(reduceRightIndexedOrNull, i11)), C35705p1.m144691b(bM144735o)).m144727o0();
        }
        return C35705p1.m144691b(bM144735o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: fa */
    public static final void m3700fa(@NotNull byte[] shuffle, @NotNull Random random) {
        C35645f0.m144276p(shuffle, "$this$shuffle");
        C35645f0.m144276p(random, "random");
        for (int iM142388ze = C35340a0.m142388ze(shuffle); iM142388ze > 0; iM142388ze--) {
            int iNextInt = random.nextInt(iM142388ze + 1);
            byte bM144735o = C35708q1.m144735o(shuffle, iM142388ze);
            C35708q1.m144741y(shuffle, iM142388ze, C35708q1.m144735o(shuffle, iNextInt));
            C35708q1.m144741y(shuffle, iNextInt, bM144735o);
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: fb */
    public static final void m3701fb(@NotNull long[] sortDescending) {
        C35645f0.m144276p(sortDescending, "$this$sortDescending");
        if (C36763y1.m150989s(sortDescending) > 1) {
            m3575Wa(sortDescending);
            C35340a0.m141921kr(sortDescending);
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfULong")
    /* renamed from: fc */
    public static final long m3702fc(@NotNull C36760x1[] c36760x1Arr) {
        C35645f0.m144276p(c36760x1Arr, "<this>");
        long jM150955j = 0;
        for (C36760x1 c36760x1 : c36760x1Arr) {
            jM150955j = C36760x1.m150955j(jM150955j + c36760x1.m150980q0());
        }
        return jM150955j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: fd */
    public static final <R, V> List<V> m3703fd(byte[] zip, R[] other, InterfaceC39214p<? super C35705p1, ? super R, ? extends V> transform) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(C35708q1.m144736s(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(C35705p1.m144691b(C35708q1.m144735o(zip, i11)), other[i11]));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: g0 */
    public static final boolean m3704g0(byte[] any, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(any, "$this$any");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(any);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            if (predicate.invoke(C35705p1.m144691b(C35708q1.m144735o(any, i11))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @NotNull
    /* renamed from: g1 */
    public static String m3705g1(@Nullable short[] sArr) {
        String strM143370r3;
        return (sArr == null || (strM143370r3 = C35411r0.m143370r3(C35471e2.m143629c(sArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strM143370r3;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: g2 */
    public static final void m3706g2(@NotNull short[] fill, short s11, int i11, int i12) {
        C35645f0.m144276p(fill, "$this$fill");
        C35407q.m142907N1(fill, s11, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: g3 */
    public static final C35467d2 m3707g3(@NotNull short[] firstOrNull) {
        C35645f0.m144276p(firstOrNull, "$this$firstOrNull");
        if (C35471e2.m143640w(firstOrNull)) {
            return null;
        }
        return C35467d2.m143588b(C35471e2.m143636o(firstOrNull, 0));
    }

    /* renamed from: g4 */
    public static final int m3708g4(@NotNull byte[] lastIndex) {
        C35645f0.m144276p(lastIndex, "$this$lastIndex");
        return C35340a0.m142388ze(lastIndex);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: g5 */
    public static final int m3709g5(byte[] lastIndexOf, byte b11) {
        C35645f0.m144276p(lastIndexOf, "$this$lastIndexOf");
        return C35340a0.m141268Qh(lastIndexOf, b11);
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: g6 */
    public static final <R extends Comparable<? super R>> R m3710g6(int[] maxOfOrNull, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(maxOfOrNull, "$this$maxOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(maxOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOfOrNull, 0)));
        int iM140849De = C35340a0.m140849De(maxOfOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                R rInvoke2 = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOfOrNull, i11)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: g7 */
    public static final Float m3711g7(byte[] minOfOrNull, InterfaceC39210l<? super C35705p1, Float> selector) {
        C35645f0.m144276p(minOfOrNull, "$this$minOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(minOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOfOrNull, 0))).floatValue();
        int iM142388ze = C35340a0.m142388ze(minOfOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOfOrNull, i11))).floatValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: g8 */
    public static final short[] m3712g8(short[] plus, short s11) {
        C35645f0.m144276p(plus, "$this$plus");
        return C35471e2.m143631h(C35407q.m142831A3(plus, s11));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: g9 */
    public static final C35467d2 m3713g9(short[] reduceRightIndexedOrNull, InterfaceC39215q<? super Integer, ? super C35467d2, ? super C35467d2, C35467d2> operation) {
        C35645f0.m144276p(reduceRightIndexedOrNull, "$this$reduceRightIndexedOrNull");
        C35645f0.m144276p(operation, "operation");
        int iM140945Ge = C35340a0.m140945Ge(reduceRightIndexedOrNull);
        if (iM140945Ge < 0) {
            return null;
        }
        short sM143636o = C35471e2.m143636o(reduceRightIndexedOrNull, iM140945Ge);
        for (int i11 = iM140945Ge - 1; i11 >= 0; i11--) {
            sM143636o = operation.invoke(Integer.valueOf(i11), C35467d2.m143588b(C35471e2.m143636o(reduceRightIndexedOrNull, i11)), C35467d2.m143588b(sM143636o)).m143624o0();
        }
        return C35467d2.m143588b(sM143636o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: ga */
    public static final void m3714ga(@NotNull short[] shuffle) {
        C35645f0.m144276p(shuffle, "$this$shuffle");
        m3728ha(shuffle, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: gb */
    public static final void m3715gb(@NotNull int[] sortDescending, int i11, int i12) {
        C35645f0.m144276p(sortDescending, "$this$sortDescending");
        m3589Xa(sortDescending, i11, i12);
        C35340a0.m141889jr(sortDescending, i11, i12);
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: gc */
    public static final long m3716gc(short[] sumOf, InterfaceC39210l<? super C35467d2, C36760x1> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        int iM143637s = C35471e2.m143637s(sumOf);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(C35467d2.m143588b(C35471e2.m143636o(sumOf, i11))).m150980q0());
        }
        return jM150955j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: gd */
    public static final <V> List<V> m3717gd(long[] zip, long[] other, InterfaceC39214p<? super C36760x1, ? super C36760x1, ? extends V> transform) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(C36763y1.m150989s(zip), C36763y1.m150989s(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(C36760x1.m150942b(C36763y1.m150988o(zip, i11)), C36760x1.m150942b(C36763y1.m150988o(other, i11))));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: h0 */
    public static final boolean m3718h0(long[] any, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(any, "$this$any");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(any);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            if (predicate.invoke(C36760x1.m150942b(C36763y1.m150988o(any, i11))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @NotNull
    /* renamed from: h1 */
    public static String m3719h1(@Nullable long[] jArr) {
        String strM143370r3;
        return (jArr == null || (strM143370r3 = C35411r0.m143370r3(C36763y1.m150981c(jArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strM143370r3;
    }

    /* renamed from: h2 */
    public static /* synthetic */ void m3720h2(short[] sArr, short s11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = C35471e2.m143637s(sArr);
        }
        m3706g2(sArr, s11, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: h3 */
    public static final C35467d2 m3721h3(short[] firstOrNull, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(firstOrNull, "$this$firstOrNull");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(firstOrNull);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(firstOrNull, i11);
            if (predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                return C35467d2.m143588b(sM143636o);
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: h5 */
    public static final int m3723h5(int[] lastIndexOf, int i11) {
        C35645f0.m144276p(lastIndexOf, "$this$lastIndexOf");
        return C35340a0.m141397Uh(lastIndexOf, i11);
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: h6 */
    public static final Double m3724h6(int[] maxOfOrNull, InterfaceC39210l<? super C36649t1, Double> selector) {
        C35645f0.m144276p(maxOfOrNull, "$this$maxOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(maxOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOfOrNull, 0))).doubleValue();
        int iM140849De = C35340a0.m140849De(maxOfOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOfOrNull, i11))).doubleValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: h7 */
    public static final <R extends Comparable<? super R>> R m3725h7(long[] minOfOrNull, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(minOfOrNull, "$this$minOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(minOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOfOrNull, 0)));
        int iM140881Ee = C35340a0.m140881Ee(minOfOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                R rInvoke2 = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOfOrNull, i11)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: h8 */
    public static final int[] m3726h8(int[] plus, int[] elements) {
        C35645f0.m144276p(plus, "$this$plus");
        C35645f0.m144276p(elements, "elements");
        return C36744u1.m150842h(C35407q.m143076s3(plus, elements));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: h9 */
    public static final C36760x1 m3727h9(long[] reduceRightIndexedOrNull, InterfaceC39215q<? super Integer, ? super C36760x1, ? super C36760x1, C36760x1> operation) {
        C35645f0.m144276p(reduceRightIndexedOrNull, "$this$reduceRightIndexedOrNull");
        C35645f0.m144276p(operation, "operation");
        int iM140881Ee = C35340a0.m140881Ee(reduceRightIndexedOrNull);
        if (iM140881Ee < 0) {
            return null;
        }
        long jM150988o = C36763y1.m150988o(reduceRightIndexedOrNull, iM140881Ee);
        for (int i11 = iM140881Ee - 1; i11 >= 0; i11--) {
            jM150988o = operation.invoke(Integer.valueOf(i11), C36760x1.m150942b(C36763y1.m150988o(reduceRightIndexedOrNull, i11)), C36760x1.m150942b(jM150988o)).m150980q0();
        }
        return C36760x1.m150942b(jM150988o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: ha */
    public static final void m3728ha(@NotNull short[] shuffle, @NotNull Random random) {
        C35645f0.m144276p(shuffle, "$this$shuffle");
        C35645f0.m144276p(random, "random");
        for (int iM140945Ge = C35340a0.m140945Ge(shuffle); iM140945Ge > 0; iM140945Ge--) {
            int iNextInt = random.nextInt(iM140945Ge + 1);
            short sM143636o = C35471e2.m143636o(shuffle, iM140945Ge);
            C35471e2.m143642y(shuffle, iM140945Ge, C35471e2.m143636o(shuffle, iNextInt));
            C35471e2.m143642y(shuffle, iNextInt, sM143636o);
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: hb */
    public static final void m3729hb(@NotNull short[] sortDescending) {
        C35645f0.m144276p(sortDescending, "$this$sortDescending");
        if (C35471e2.m143637s(sortDescending) > 1) {
            m3617Za(sortDescending);
            C35340a0.m142049or(sortDescending);
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUShort")
    /* renamed from: hc */
    public static final int m3730hc(@NotNull C35467d2[] c35467d2Arr) {
        C35645f0.m144276p(c35467d2Arr, "<this>");
        int iM149667j = 0;
        for (C35467d2 c35467d2 : c35467d2Arr) {
            iM149667j = C36649t1.m149667j(iM149667j + C36649t1.m149667j(c35467d2.m143624o0() & C35467d2.f133506d));
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: hd */
    public static final <R, V> List<V> m3731hd(long[] zip, Iterable<? extends R> other, InterfaceC39214p<? super C36760x1, ? super R, ? extends V> transform) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iM150989s = C36763y1.m150989s(zip);
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), iM150989s));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= iM150989s) {
                break;
            }
            arrayList.add(transform.invoke(C36760x1.m150942b(C36763y1.m150988o(zip, i11)), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: i0 */
    public static final boolean m3732i0(long[] any) {
        C35645f0.m144276p(any, "$this$any");
        return C35340a0.m142282w5(any);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: i1 */
    public static final long[] m3733i1(long[] copyInto, long[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(copyInto, "$this$copyInto");
        C35645f0.m144276p(destination, "destination");
        C35407q.m142828A0(copyInto, destination, i11, i12, i13);
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: i2 */
    public static final void m3734i2(@NotNull long[] fill, long j11, int i11, int i12) {
        C35645f0.m144276p(fill, "$this$fill");
        C35407q.m142895L1(fill, j11, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: i3 */
    public static final <R> List<R> m3735i3(byte[] flatMap, InterfaceC39210l<? super C35705p1, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMap, "$this$flatMap");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM144736s = C35708q1.m144736s(flatMap);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            C35396m0.m142729s0(arrayList, transform.invoke(C35705p1.m144691b(C35708q1.m144735o(flatMap, i11))));
        }
        return arrayList;
    }

    /* renamed from: i4 */
    public static final int m3736i4(@NotNull long[] lastIndex) {
        C35645f0.m144276p(lastIndex, "$this$lastIndex");
        return C35340a0.m140881Ee(lastIndex);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: i5 */
    public static final C36649t1 m3737i5(@NotNull int[] lastOrNull) {
        C35645f0.m144276p(lastOrNull, "$this$lastOrNull");
        if (C36744u1.m150851w(lastOrNull)) {
            return null;
        }
        return C36649t1.m149654b(C36744u1.m150847o(lastOrNull, C36744u1.m150848s(lastOrNull) - 1));
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: i6 */
    public static final Float m3738i6(int[] maxOfOrNull, InterfaceC39210l<? super C36649t1, Float> selector) {
        C35645f0.m144276p(maxOfOrNull, "$this$maxOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(maxOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOfOrNull, 0))).floatValue();
        int iM140849De = C35340a0.m140849De(maxOfOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOfOrNull, i11))).floatValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: i7 */
    public static final Double m3739i7(long[] minOfOrNull, InterfaceC39210l<? super C36760x1, Double> selector) {
        C35645f0.m144276p(minOfOrNull, "$this$minOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(minOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOfOrNull, 0))).doubleValue();
        int iM140881Ee = C35340a0.m140881Ee(minOfOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOfOrNull, i11))).doubleValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: i8 */
    public static final byte[] m3740i8(byte[] plus, byte b11) {
        C35645f0.m144276p(plus, "$this$plus");
        return C35708q1.m144730h(C35407q.m143000e3(plus, b11));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: i9 */
    public static final C35705p1 m3741i9(byte[] reduceRightOrNull, InterfaceC39214p<? super C35705p1, ? super C35705p1, C35705p1> operation) {
        C35645f0.m144276p(reduceRightOrNull, "$this$reduceRightOrNull");
        C35645f0.m144276p(operation, "operation");
        int iM142388ze = C35340a0.m142388ze(reduceRightOrNull);
        if (iM142388ze < 0) {
            return null;
        }
        byte bM144735o = C35708q1.m144735o(reduceRightOrNull, iM142388ze);
        for (int i11 = iM142388ze - 1; i11 >= 0; i11--) {
            bM144735o = operation.invoke(C35705p1.m144691b(C35708q1.m144735o(reduceRightOrNull, i11)), C35705p1.m144691b(bM144735o)).m144727o0();
        }
        return C35705p1.m144691b(bM144735o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: ia */
    public static final int m3742ia(int[] single) {
        C35645f0.m144276p(single, "$this$single");
        return C36649t1.m149667j(C35340a0.m142019nt(single));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: ib */
    public static final List<C36649t1> m3743ib(@NotNull int[] sorted) {
        C35645f0.m144276p(sorted, "$this$sorted");
        int[] iArrCopyOf = Arrays.copyOf(sorted, sorted.length);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        int[] iArrM150842h = C36744u1.m150842h(iArrCopyOf);
        m3470Oa(iArrM150842h);
        return C2875b.m3236a(iArrM150842h);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: ic */
    public static final List<C35705p1> m3744ic(@NotNull byte[] take, int i11) {
        C35645f0.m144276p(take, "$this$take");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= C35708q1.m144736s(take)) {
            return C35411r0.m143288a6(C35708q1.m144728c(take));
        }
        if (i11 == 1) {
            return C35378g0.m142517l(C35705p1.m144691b(C35708q1.m144735o(take, 0)));
        }
        ArrayList arrayList = new ArrayList(i11);
        int iM144736s = C35708q1.m144736s(take);
        int i12 = 0;
        for (int i13 = 0; i13 < iM144736s; i13++) {
            arrayList.add(C35705p1.m144691b(C35708q1.m144735o(take, i13)));
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: id */
    public static final <R, V> List<V> m3745id(byte[] zip, Iterable<? extends R> other, InterfaceC39214p<? super C35705p1, ? super R, ? extends V> transform) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iM144736s = C35708q1.m144736s(zip);
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), iM144736s));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= iM144736s) {
                break;
            }
            arrayList.add(transform.invoke(C35705p1.m144691b(C35708q1.m144735o(zip, i11)), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: j0 */
    public static final boolean m3746j0(int[] any, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(any, "$this$any");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(any);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            if (predicate.invoke(C36649t1.m149654b(C36744u1.m150847o(any, i11))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j1 */
    public static /* synthetic */ long[] m3747j1(long[] copyInto, long[] destination, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = C36763y1.m150989s(copyInto);
        }
        C35645f0.m144276p(copyInto, "$this$copyInto");
        C35645f0.m144276p(destination, "destination");
        C35407q.m142828A0(copyInto, destination, i11, i12, i13);
        return destination;
    }

    /* renamed from: j2 */
    public static /* synthetic */ void m3748j2(long[] jArr, long j11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = C36763y1.m150989s(jArr);
        }
        m3734i2(jArr, j11, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: j3 */
    public static final <R> List<R> m3749j3(long[] flatMap, InterfaceC39210l<? super C36760x1, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMap, "$this$flatMap");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM150989s = C36763y1.m150989s(flatMap);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            C35396m0.m142729s0(arrayList, transform.invoke(C36760x1.m150942b(C36763y1.m150988o(flatMap, i11))));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: j5 */
    public static final C35705p1 m3751j5(@NotNull byte[] lastOrNull) {
        C35645f0.m144276p(lastOrNull, "$this$lastOrNull");
        if (C35708q1.m144739w(lastOrNull)) {
            return null;
        }
        return C35705p1.m144691b(C35708q1.m144735o(lastOrNull, C35708q1.m144736s(lastOrNull) - 1));
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: j6 */
    public static final <R extends Comparable<? super R>> R m3752j6(short[] maxOfOrNull, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(maxOfOrNull, "$this$maxOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(maxOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOfOrNull, 0)));
        int iM140945Ge = C35340a0.m140945Ge(maxOfOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                R rInvoke2 = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOfOrNull, i11)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: j7 */
    public static final Float m3753j7(long[] minOfOrNull, InterfaceC39210l<? super C36760x1, Float> selector) {
        C35645f0.m144276p(minOfOrNull, "$this$minOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(minOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOfOrNull, 0))).floatValue();
        int iM140881Ee = C35340a0.m140881Ee(minOfOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOfOrNull, i11))).floatValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: j8 */
    public static final byte[] m3754j8(byte[] plus, byte[] elements) {
        C35645f0.m144276p(plus, "$this$plus");
        C35645f0.m144276p(elements, "elements");
        return C35708q1.m144730h(C35407q.m143010g3(plus, elements));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: j9 */
    public static final C36649t1 m3755j9(int[] reduceRightOrNull, InterfaceC39214p<? super C36649t1, ? super C36649t1, C36649t1> operation) {
        C35645f0.m144276p(reduceRightOrNull, "$this$reduceRightOrNull");
        C35645f0.m144276p(operation, "operation");
        int iM140849De = C35340a0.m140849De(reduceRightOrNull);
        if (iM140849De < 0) {
            return null;
        }
        int iM150847o = C36744u1.m150847o(reduceRightOrNull, iM140849De);
        for (int i11 = iM140849De - 1; i11 >= 0; i11--) {
            iM150847o = operation.invoke(C36649t1.m149654b(C36744u1.m150847o(reduceRightOrNull, i11)), C36649t1.m149654b(iM150847o)).m149692q0();
        }
        return C36649t1.m149654b(iM150847o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: ja */
    public static final byte m3756ja(byte[] single) {
        C35645f0.m144276p(single, "$this$single");
        return C35705p1.m144704j(C35340a0.m141733et(single));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: jb */
    public static final List<C35705p1> m3757jb(@NotNull byte[] sorted) {
        C35645f0.m144276p(sorted, "$this$sorted");
        byte[] bArrCopyOf = Arrays.copyOf(sorted, sorted.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        byte[] bArrM144730h = C35708q1.m144730h(bArrCopyOf);
        m3561Va(bArrM144730h);
        return C2875b.m3237b(bArrM144730h);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: jc */
    public static final List<C35467d2> m3758jc(@NotNull short[] take, int i11) {
        C35645f0.m144276p(take, "$this$take");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= C35471e2.m143637s(take)) {
            return C35411r0.m143288a6(C35471e2.m143629c(take));
        }
        if (i11 == 1) {
            return C35378g0.m142517l(C35467d2.m143588b(C35471e2.m143636o(take, 0)));
        }
        ArrayList arrayList = new ArrayList(i11);
        int iM143637s = C35471e2.m143637s(take);
        int i12 = 0;
        for (int i13 = 0; i13 < iM143637s; i13++) {
            arrayList.add(C35467d2.m143588b(C35471e2.m143636o(take, i13)));
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: jd */
    public static final <R, V> List<V> m3759jd(int[] zip, R[] other, InterfaceC39214p<? super C36649t1, ? super R, ? extends V> transform) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(C36744u1.m150848s(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(C36649t1.m149654b(C36744u1.m150847o(zip, i11)), other[i11]));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: k0 */
    public static final boolean m3760k0(short[] any) {
        C35645f0.m144276p(any, "$this$any");
        return C35340a0.m140743A5(any);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: k1 */
    public static final short[] m3761k1(short[] copyInto, short[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(copyInto, "$this$copyInto");
        C35645f0.m144276p(destination, "destination");
        C35407q.m142840C0(copyInto, destination, i11, i12, i13);
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: k2 */
    public static final void m3762k2(@NotNull byte[] fill, byte b11, int i11, int i12) {
        C35645f0.m144276p(fill, "$this$fill");
        C35407q.m142865G1(fill, b11, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: k3 */
    public static final <R> List<R> m3763k3(int[] flatMap, InterfaceC39210l<? super C36649t1, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMap, "$this$flatMap");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM150848s = C36744u1.m150848s(flatMap);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            C35396m0.m142729s0(arrayList, transform.invoke(C36649t1.m149654b(C36744u1.m150847o(flatMap, i11))));
        }
        return arrayList;
    }

    /* renamed from: k4 */
    public static final int m3764k4(@NotNull short[] lastIndex) {
        C35645f0.m144276p(lastIndex, "$this$lastIndex");
        return C35340a0.m140945Ge(lastIndex);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: k5 */
    public static final C35705p1 m3765k5(byte[] lastOrNull, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(lastOrNull, "$this$lastOrNull");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(lastOrNull) - 1;
        if (iM144736s < 0) {
            return null;
        }
        while (true) {
            int i11 = iM144736s - 1;
            byte bM144735o = C35708q1.m144735o(lastOrNull, iM144736s);
            if (predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                return C35705p1.m144691b(bM144735o);
            }
            if (i11 < 0) {
                return null;
            }
            iM144736s = i11;
        }
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: k6 */
    public static final Double m3766k6(short[] maxOfOrNull, InterfaceC39210l<? super C35467d2, Double> selector) {
        C35645f0.m144276p(maxOfOrNull, "$this$maxOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(maxOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOfOrNull, 0))).doubleValue();
        int iM140945Ge = C35340a0.m140945Ge(maxOfOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOfOrNull, i11))).doubleValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: k7 */
    public static final <R extends Comparable<? super R>> R m3767k7(int[] minOfOrNull, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(minOfOrNull, "$this$minOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(minOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOfOrNull, 0)));
        int iM140849De = C35340a0.m140849De(minOfOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                R rInvoke2 = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOfOrNull, i11)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: k8 */
    public static final long[] m3768k8(@NotNull long[] plus, @NotNull Collection<C36760x1> elements) {
        C35645f0.m144276p(plus, "$this$plus");
        C35645f0.m144276p(elements, "elements");
        int iM150989s = C36763y1.m150989s(plus);
        long[] jArrCopyOf = Arrays.copyOf(plus, C36763y1.m150989s(plus) + elements.size());
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        Iterator<C36760x1> it = elements.iterator();
        while (it.hasNext()) {
            jArrCopyOf[iM150989s] = it.next().m150980q0();
            iM150989s++;
        }
        return C36763y1.m150983h(jArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: k9 */
    public static final C36760x1 m3769k9(long[] reduceRightOrNull, InterfaceC39214p<? super C36760x1, ? super C36760x1, C36760x1> operation) {
        C35645f0.m144276p(reduceRightOrNull, "$this$reduceRightOrNull");
        C35645f0.m144276p(operation, "operation");
        int iM140881Ee = C35340a0.m140881Ee(reduceRightOrNull);
        if (iM140881Ee < 0) {
            return null;
        }
        long jM150988o = C36763y1.m150988o(reduceRightOrNull, iM140881Ee);
        for (int i11 = iM140881Ee - 1; i11 >= 0; i11--) {
            jM150988o = operation.invoke(C36760x1.m150942b(C36763y1.m150988o(reduceRightOrNull, i11)), C36760x1.m150942b(jM150988o)).m150980q0();
        }
        return C36760x1.m150942b(jM150988o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: ka */
    public static final byte m3770ka(byte[] single, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(single, "$this$single");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(single);
        C35705p1 c35705p1M144691b = null;
        boolean z11 = false;
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(single, i11);
            if (predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                c35705p1M144691b = C35705p1.m144691b(bM144735o);
                z11 = true;
            }
        }
        if (z11) {
            return c35705p1M144691b.m144727o0();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: kb */
    public static final List<C36760x1> m3771kb(@NotNull long[] sorted) {
        C35645f0.m144276p(sorted, "$this$sorted");
        long[] jArrCopyOf = Arrays.copyOf(sorted, sorted.length);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        long[] jArrM150983h = C36763y1.m150983h(jArrCopyOf);
        m3575Wa(jArrM150983h);
        return C2875b.m3238c(jArrM150983h);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: kc */
    public static final List<C36649t1> m3772kc(@NotNull int[] take, int i11) {
        C35645f0.m144276p(take, "$this$take");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= C36744u1.m150848s(take)) {
            return C35411r0.m143288a6(C36744u1.m150840c(take));
        }
        if (i11 == 1) {
            return C35378g0.m142517l(C36649t1.m149654b(C36744u1.m150847o(take, 0)));
        }
        ArrayList arrayList = new ArrayList(i11);
        int iM150848s = C36744u1.m150848s(take);
        int i12 = 0;
        for (int i13 = 0; i13 < iM150848s; i13++) {
            arrayList.add(C36649t1.m149654b(C36744u1.m150847o(take, i13)));
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: kd */
    public static final List<Pair<C36649t1, C36649t1>> m3773kd(@NotNull int[] zip, @NotNull int[] other) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(C36744u1.m150848s(zip), C36744u1.m150848s(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(C36649t1.m149654b(C36744u1.m150847o(zip, i11)), C36649t1.m149654b(C36744u1.m150847o(other, i11))));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: l0 */
    public static final boolean m3774l0(short[] any, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(any, "$this$any");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(any);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            if (predicate.invoke(C35467d2.m143588b(C35471e2.m143636o(any, i11))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l1 */
    public static /* synthetic */ short[] m3775l1(short[] copyInto, short[] destination, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = C35471e2.m143637s(copyInto);
        }
        C35645f0.m144276p(copyInto, "$this$copyInto");
        C35645f0.m144276p(destination, "destination");
        C35407q.m142840C0(copyInto, destination, i11, i12, i13);
        return destination;
    }

    /* renamed from: l2 */
    public static /* synthetic */ void m3776l2(byte[] bArr, byte b11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = C35708q1.m144736s(bArr);
        }
        m3762k2(bArr, b11, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: l3 */
    public static final <R> List<R> m3777l3(short[] flatMap, InterfaceC39210l<? super C35467d2, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMap, "$this$flatMap");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM143637s = C35471e2.m143637s(flatMap);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            C35396m0.m142729s0(arrayList, transform.invoke(C35467d2.m143588b(C35471e2.m143636o(flatMap, i11))));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: l5 */
    public static final C36760x1 m3779l5(long[] lastOrNull, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(lastOrNull, "$this$lastOrNull");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(lastOrNull) - 1;
        if (iM150989s < 0) {
            return null;
        }
        while (true) {
            int i11 = iM150989s - 1;
            long jM150988o = C36763y1.m150988o(lastOrNull, iM150989s);
            if (predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                return C36760x1.m150942b(jM150988o);
            }
            if (i11 < 0) {
                return null;
            }
            iM150989s = i11;
        }
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: l6 */
    public static final Float m3780l6(short[] maxOfOrNull, InterfaceC39210l<? super C35467d2, Float> selector) {
        C35645f0.m144276p(maxOfOrNull, "$this$maxOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(maxOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOfOrNull, 0))).floatValue();
        int iM140945Ge = C35340a0.m140945Ge(maxOfOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOfOrNull, i11))).floatValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: l7 */
    public static final Double m3781l7(int[] minOfOrNull, InterfaceC39210l<? super C36649t1, Double> selector) {
        C35645f0.m144276p(minOfOrNull, "$this$minOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(minOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOfOrNull, 0))).doubleValue();
        int iM140849De = C35340a0.m140849De(minOfOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOfOrNull, i11))).doubleValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: l8 */
    public static final short[] m3782l8(short[] plus, short[] elements) {
        C35645f0.m144276p(plus, "$this$plus");
        C35645f0.m144276p(elements, "elements");
        return C35471e2.m143631h(C35407q.m142837B3(plus, elements));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: l9 */
    public static final C35467d2 m3783l9(short[] reduceRightOrNull, InterfaceC39214p<? super C35467d2, ? super C35467d2, C35467d2> operation) {
        C35645f0.m144276p(reduceRightOrNull, "$this$reduceRightOrNull");
        C35645f0.m144276p(operation, "operation");
        int iM140945Ge = C35340a0.m140945Ge(reduceRightOrNull);
        if (iM140945Ge < 0) {
            return null;
        }
        short sM143636o = C35471e2.m143636o(reduceRightOrNull, iM140945Ge);
        for (int i11 = iM140945Ge - 1; i11 >= 0; i11--) {
            sM143636o = operation.invoke(C35467d2.m143588b(C35471e2.m143636o(reduceRightOrNull, i11)), C35467d2.m143588b(sM143636o)).m143624o0();
        }
        return C35467d2.m143588b(sM143636o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: la */
    public static final long m3784la(long[] single, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(single, "$this$single");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(single);
        C36760x1 c36760x1M150942b = null;
        boolean z11 = false;
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(single, i11);
            if (predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                c36760x1M150942b = C36760x1.m150942b(jM150988o);
                z11 = true;
            }
        }
        if (z11) {
            return c36760x1M150942b.m150980q0();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: lb */
    public static final List<C35467d2> m3785lb(@NotNull short[] sorted) {
        C35645f0.m144276p(sorted, "$this$sorted");
        short[] sArrCopyOf = Arrays.copyOf(sorted, sorted.length);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        short[] sArrM143631h = C35471e2.m143631h(sArrCopyOf);
        m3617Za(sArrM143631h);
        return C2875b.m3239d(sArrM143631h);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: lc */
    public static final List<C36760x1> m3786lc(@NotNull long[] take, int i11) {
        C35645f0.m144276p(take, "$this$take");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= C36763y1.m150989s(take)) {
            return C35411r0.m143288a6(C36763y1.m150981c(take));
        }
        if (i11 == 1) {
            return C35378g0.m142517l(C36760x1.m150942b(C36763y1.m150988o(take, 0)));
        }
        ArrayList arrayList = new ArrayList(i11);
        int iM150989s = C36763y1.m150989s(take);
        int i12 = 0;
        for (int i13 = 0; i13 < iM150989s; i13++) {
            arrayList.add(C36760x1.m150942b(C36763y1.m150988o(take, i13)));
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: ld */
    public static final <R, V> List<V> m3787ld(short[] zip, R[] other, InterfaceC39214p<? super C35467d2, ? super R, ? extends V> transform) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(C35471e2.m143637s(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(C35467d2.m143588b(C35471e2.m143636o(zip, i11)), other[i11]));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: m0 */
    public static final byte[] m3788m0(byte[] asByteArray) {
        C35645f0.m144276p(asByteArray, "$this$asByteArray");
        return asByteArray;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: m1 */
    public static final byte[] m3789m1(byte[] copyInto, byte[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(copyInto, "$this$copyInto");
        C35645f0.m144276p(destination, "destination");
        C35407q.m143091v0(copyInto, destination, i11, i12, i13);
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: m2 */
    public static final List<C35705p1> m3790m2(byte[] filter, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(filter, "$this$filter");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM144736s = C35708q1.m144736s(filter);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(filter, i11);
            if (predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                arrayList.add(C35705p1.m144691b(bM144735o));
            }
        }
        return arrayList;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: m3 */
    public static final <R> List<R> m3791m3(byte[] flatMapIndexed, InterfaceC39214p<? super Integer, ? super C35705p1, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMapIndexed, "$this$flatMapIndexed");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM144736s = C35708q1.m144736s(flatMapIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM144736s) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), C35705p1.m144691b(C35708q1.m144735o(flatMapIndexed, i11))));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: m4 */
    public static final short m3792m4(short[] getOrElse, int i11, InterfaceC39210l<? super Integer, C35467d2> defaultValue) {
        C35645f0.m144276p(getOrElse, "$this$getOrElse");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= C35471e2.m143637s(getOrElse)) ? defaultValue.invoke(Integer.valueOf(i11)).m143624o0() : C35471e2.m143636o(getOrElse, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: m5 */
    public static final C36760x1 m3793m5(@NotNull long[] lastOrNull) {
        C35645f0.m144276p(lastOrNull, "$this$lastOrNull");
        if (C36763y1.m150992w(lastOrNull)) {
            return null;
        }
        return C36760x1.m150942b(C36763y1.m150988o(lastOrNull, C36763y1.m150989s(lastOrNull) - 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: m6 */
    public static final <R> R m3794m6(long[] maxOfWith, Comparator<? super R> comparator, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(maxOfWith, "$this$maxOfWith");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(maxOfWith)) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOfWith, 0)));
        int iM140881Ee = C35340a0.m140881Ee(maxOfWith);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                Object obj2 = (R) selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOfWith, i11)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: m7 */
    public static final Float m3795m7(int[] minOfOrNull, InterfaceC39210l<? super C36649t1, Float> selector) {
        C35645f0.m144276p(minOfOrNull, "$this$minOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(minOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOfOrNull, 0))).floatValue();
        int iM140849De = C35340a0.m140849De(minOfOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOfOrNull, i11))).floatValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: m8 */
    public static final short[] m3796m8(@NotNull short[] plus, @NotNull Collection<C35467d2> elements) {
        C35645f0.m144276p(plus, "$this$plus");
        C35645f0.m144276p(elements, "elements");
        int iM143637s = C35471e2.m143637s(plus);
        short[] sArrCopyOf = Arrays.copyOf(plus, C35471e2.m143637s(plus) + elements.size());
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        Iterator<C35467d2> it = elements.iterator();
        while (it.hasNext()) {
            sArrCopyOf[iM143637s] = it.next().m143624o0();
            iM143637s++;
        }
        return C35471e2.m143631h(sArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: m9 */
    public static final void m3797m9(int[] reverse) {
        C35645f0.m144276p(reverse, "$this$reverse");
        C35340a0.m141858ir(reverse);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: ma */
    public static final long m3798ma(long[] single) {
        C35645f0.m144276p(single, "$this$single");
        return C36760x1.m150955j(C35340a0.m142083pt(single));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: mb */
    public static final int[] m3799mb(@NotNull int[] sortedArray) {
        C35645f0.m144276p(sortedArray, "$this$sortedArray");
        if (C36744u1.m150851w(sortedArray)) {
            return sortedArray;
        }
        int[] iArrCopyOf = Arrays.copyOf(sortedArray, sortedArray.length);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        int[] iArrM150842h = C36744u1.m150842h(iArrCopyOf);
        m3470Oa(iArrM150842h);
        return iArrM150842h;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: mc */
    public static final List<C35705p1> m3800mc(@NotNull byte[] takeLast, int i11) {
        C35645f0.m144276p(takeLast, "$this$takeLast");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int iM144736s = C35708q1.m144736s(takeLast);
        if (i11 >= iM144736s) {
            return C35411r0.m143288a6(C35708q1.m144728c(takeLast));
        }
        if (i11 == 1) {
            return C35378g0.m142517l(C35705p1.m144691b(C35708q1.m144735o(takeLast, iM144736s - 1)));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = iM144736s - i11; i12 < iM144736s; i12++) {
            arrayList.add(C35705p1.m144691b(C35708q1.m144735o(takeLast, i12)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: md */
    public static final <R> List<Pair<C36760x1, R>> m3801md(@NotNull long[] zip, @NotNull R[] other) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(C36763y1.m150989s(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            long jM150988o = C36763y1.m150988o(zip, i11);
            arrayList.add(C35632j1.m144207a(C36760x1.m150942b(jM150988o), other[i11]));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: n0 */
    public static final int[] m3802n0(int[] asIntArray) {
        C35645f0.m144276p(asIntArray, "$this$asIntArray");
        return asIntArray;
    }

    /* renamed from: n1 */
    public static /* synthetic */ byte[] m3803n1(byte[] copyInto, byte[] destination, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = C35708q1.m144736s(copyInto);
        }
        C35645f0.m144276p(copyInto, "$this$copyInto");
        C35645f0.m144276p(destination, "destination");
        C35407q.m143091v0(copyInto, destination, i11, i12, i13);
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: n2 */
    public static final List<C36760x1> m3804n2(long[] filter, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(filter, "$this$filter");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM150989s = C36763y1.m150989s(filter);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(filter, i11);
            if (predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                arrayList.add(C36760x1.m150942b(jM150988o));
            }
        }
        return arrayList;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: n3 */
    public static final <R> List<R> m3805n3(int[] flatMapIndexed, InterfaceC39214p<? super Integer, ? super C36649t1, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMapIndexed, "$this$flatMapIndexed");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM150848s = C36744u1.m150848s(flatMapIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150848s) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), C36649t1.m149654b(C36744u1.m150847o(flatMapIndexed, i11))));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: n4 */
    public static final int m3806n4(int[] getOrElse, int i11, InterfaceC39210l<? super Integer, C36649t1> defaultValue) {
        C35645f0.m144276p(getOrElse, "$this$getOrElse");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= C36744u1.m150848s(getOrElse)) ? defaultValue.invoke(Integer.valueOf(i11)).m149692q0() : C36744u1.m150847o(getOrElse, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: n5 */
    public static final C36649t1 m3807n5(int[] lastOrNull, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(lastOrNull, "$this$lastOrNull");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(lastOrNull) - 1;
        if (iM150848s < 0) {
            return null;
        }
        while (true) {
            int i11 = iM150848s - 1;
            int iM150847o = C36744u1.m150847o(lastOrNull, iM150848s);
            if (predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                return C36649t1.m149654b(iM150847o);
            }
            if (i11 < 0) {
                return null;
            }
            iM150848s = i11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: n6 */
    public static final <R> R m3808n6(byte[] maxOfWith, Comparator<? super R> comparator, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(maxOfWith, "$this$maxOfWith");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(maxOfWith)) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOfWith, 0)));
        int iM142388ze = C35340a0.m142388ze(maxOfWith);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                Object obj2 = (R) selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOfWith, i11)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: n7 */
    public static final <R extends Comparable<? super R>> R m3809n7(short[] minOfOrNull, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(minOfOrNull, "$this$minOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(minOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOfOrNull, 0)));
        int iM140945Ge = C35340a0.m140945Ge(minOfOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                R rInvoke2 = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOfOrNull, i11)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: n8 */
    public static final int[] m3810n8(int[] plus, int i11) {
        C35645f0.m144276p(plus, "$this$plus");
        return C36744u1.m150842h(C35407q.m143064q3(plus, i11));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: n9 */
    public static final void m3811n9(long[] reverse, int i11, int i12) {
        C35645f0.m144276p(reverse, "$this$reverse");
        C35340a0.m141953lr(reverse, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: na */
    public static final int m3812na(int[] single, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(single, "$this$single");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(single);
        C36649t1 c36649t1M149654b = null;
        boolean z11 = false;
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(single, i11);
            if (predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                c36649t1M149654b = C36649t1.m149654b(iM150847o);
                z11 = true;
            }
        }
        if (z11) {
            return c36649t1M149654b.m149692q0();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: nb */
    public static final byte[] m3813nb(@NotNull byte[] sortedArray) {
        C35645f0.m144276p(sortedArray, "$this$sortedArray");
        if (C35708q1.m144739w(sortedArray)) {
            return sortedArray;
        }
        byte[] bArrCopyOf = Arrays.copyOf(sortedArray, sortedArray.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        byte[] bArrM144730h = C35708q1.m144730h(bArrCopyOf);
        m3561Va(bArrM144730h);
        return bArrM144730h;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: nc */
    public static final List<C35467d2> m3814nc(@NotNull short[] takeLast, int i11) {
        C35645f0.m144276p(takeLast, "$this$takeLast");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int iM143637s = C35471e2.m143637s(takeLast);
        if (i11 >= iM143637s) {
            return C35411r0.m143288a6(C35471e2.m143629c(takeLast));
        }
        if (i11 == 1) {
            return C35378g0.m142517l(C35467d2.m143588b(C35471e2.m143636o(takeLast, iM143637s - 1)));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = iM143637s - i11; i12 < iM143637s; i12++) {
            arrayList.add(C35467d2.m143588b(C35471e2.m143636o(takeLast, i12)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: nd */
    public static final <V> List<V> m3815nd(short[] zip, short[] other, InterfaceC39214p<? super C35467d2, ? super C35467d2, ? extends V> transform) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(C35471e2.m143637s(zip), C35471e2.m143637s(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(C35467d2.m143588b(C35471e2.m143636o(zip, i11)), C35467d2.m143588b(C35471e2.m143636o(other, i11))));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: o0 */
    public static final long[] m3816o0(long[] asLongArray) {
        C35645f0.m144276p(asLongArray, "$this$asLongArray");
        return asLongArray;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: o1 */
    public static final int[] m3817o1(int[] copyInto, int[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(copyInto, "$this$copyInto");
        C35645f0.m144276p(destination, "destination");
        C35407q.m143115z0(copyInto, destination, i11, i12, i13);
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: o2 */
    public static final List<C36649t1> m3818o2(int[] filter, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(filter, "$this$filter");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM150848s = C36744u1.m150848s(filter);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(filter, i11);
            if (predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                arrayList.add(C36649t1.m149654b(iM150847o));
            }
        }
        return arrayList;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: o3 */
    public static final <R> List<R> m3819o3(long[] flatMapIndexed, InterfaceC39214p<? super Integer, ? super C36760x1, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMapIndexed, "$this$flatMapIndexed");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM150989s = C36763y1.m150989s(flatMapIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150989s) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), C36760x1.m150942b(C36763y1.m150988o(flatMapIndexed, i11))));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: o4 */
    public static final long m3820o4(long[] getOrElse, int i11, InterfaceC39210l<? super Integer, C36760x1> defaultValue) {
        C35645f0.m144276p(getOrElse, "$this$getOrElse");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= C36763y1.m150989s(getOrElse)) ? defaultValue.invoke(Integer.valueOf(i11)).m150980q0() : C36763y1.m150988o(getOrElse, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: o5 */
    public static final C35467d2 m3821o5(@NotNull short[] lastOrNull) {
        C35645f0.m144276p(lastOrNull, "$this$lastOrNull");
        if (C35471e2.m143640w(lastOrNull)) {
            return null;
        }
        return C35467d2.m143588b(C35471e2.m143636o(lastOrNull, C35471e2.m143637s(lastOrNull) - 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: o6 */
    public static final <R> R m3822o6(short[] maxOfWith, Comparator<? super R> comparator, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(maxOfWith, "$this$maxOfWith");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(maxOfWith)) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOfWith, 0)));
        int iM140945Ge = C35340a0.m140945Ge(maxOfWith);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                Object obj2 = (R) selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOfWith, i11)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: o7 */
    public static final Double m3823o7(short[] minOfOrNull, InterfaceC39210l<? super C35467d2, Double> selector) {
        C35645f0.m144276p(minOfOrNull, "$this$minOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(minOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOfOrNull, 0))).doubleValue();
        int iM140945Ge = C35340a0.m140945Ge(minOfOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOfOrNull, i11))).doubleValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: o8 */
    public static final long[] m3824o8(long[] plus, long[] elements) {
        C35645f0.m144276p(plus, "$this$plus");
        C35645f0.m144276p(elements, "elements");
        return C36763y1.m150983h(C35407q.m143094v3(plus, elements));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: o9 */
    public static final void m3825o9(byte[] reverse, int i11, int i12) {
        C35645f0.m144276p(reverse, "$this$reverse");
        C35340a0.m141637br(reverse, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: oa */
    public static final short m3826oa(short[] single) {
        C35645f0.m144276p(single, "$this$single");
        return C35467d2.m143601j(C35340a0.m142211tt(single));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: ob */
    public static final long[] m3827ob(@NotNull long[] sortedArray) {
        C35645f0.m144276p(sortedArray, "$this$sortedArray");
        if (C36763y1.m150992w(sortedArray)) {
            return sortedArray;
        }
        long[] jArrCopyOf = Arrays.copyOf(sortedArray, sortedArray.length);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        long[] jArrM150983h = C36763y1.m150983h(jArrCopyOf);
        m3575Wa(jArrM150983h);
        return jArrM150983h;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: oc */
    public static final List<C36649t1> m3828oc(@NotNull int[] takeLast, int i11) {
        C35645f0.m144276p(takeLast, "$this$takeLast");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int iM150848s = C36744u1.m150848s(takeLast);
        if (i11 >= iM150848s) {
            return C35411r0.m143288a6(C36744u1.m150840c(takeLast));
        }
        if (i11 == 1) {
            return C35378g0.m142517l(C36649t1.m149654b(C36744u1.m150847o(takeLast, iM150848s - 1)));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = iM150848s - i11; i12 < iM150848s; i12++) {
            arrayList.add(C36649t1.m149654b(C36744u1.m150847o(takeLast, i12)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: od */
    public static final <R, V> List<V> m3829od(short[] zip, Iterable<? extends R> other, InterfaceC39214p<? super C35467d2, ? super R, ? extends V> transform) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iM143637s = C35471e2.m143637s(zip);
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), iM143637s));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= iM143637s) {
                break;
            }
            arrayList.add(transform.invoke(C35467d2.m143588b(C35471e2.m143636o(zip, i11)), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: p0 */
    public static final short[] m3830p0(short[] asShortArray) {
        C35645f0.m144276p(asShortArray, "$this$asShortArray");
        return asShortArray;
    }

    /* renamed from: p1 */
    public static /* synthetic */ int[] m3831p1(int[] copyInto, int[] destination, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = C36744u1.m150848s(copyInto);
        }
        C35645f0.m144276p(copyInto, "$this$copyInto");
        C35645f0.m144276p(destination, "destination");
        C35407q.m143115z0(copyInto, destination, i11, i12, i13);
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: p2 */
    public static final List<C35467d2> m3832p2(short[] filter, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(filter, "$this$filter");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM143637s = C35471e2.m143637s(filter);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(filter, i11);
            if (predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                arrayList.add(C35467d2.m143588b(sM143636o));
            }
        }
        return arrayList;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: p3 */
    public static final <R> List<R> m3833p3(short[] flatMapIndexed, InterfaceC39214p<? super Integer, ? super C35467d2, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMapIndexed, "$this$flatMapIndexed");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM143637s = C35471e2.m143637s(flatMapIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM143637s) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), C35467d2.m143588b(C35471e2.m143636o(flatMapIndexed, i11))));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: p4 */
    public static final byte m3834p4(byte[] getOrElse, int i11, InterfaceC39210l<? super Integer, C35705p1> defaultValue) {
        C35645f0.m144276p(getOrElse, "$this$getOrElse");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= C35708q1.m144736s(getOrElse)) ? defaultValue.invoke(Integer.valueOf(i11)).m144727o0() : C35708q1.m144735o(getOrElse, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: p5 */
    public static final C35467d2 m3835p5(short[] lastOrNull, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(lastOrNull, "$this$lastOrNull");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(lastOrNull) - 1;
        if (iM143637s < 0) {
            return null;
        }
        while (true) {
            int i11 = iM143637s - 1;
            short sM143636o = C35471e2.m143636o(lastOrNull, iM143637s);
            if (predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                return C35467d2.m143588b(sM143636o);
            }
            if (i11 < 0) {
                return null;
            }
            iM143637s = i11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: p6 */
    public static final <R> R m3836p6(int[] maxOfWith, Comparator<? super R> comparator, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(maxOfWith, "$this$maxOfWith");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(maxOfWith)) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOfWith, 0)));
        int iM140849De = C35340a0.m140849De(maxOfWith);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                Object obj2 = (R) selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOfWith, i11)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: p7 */
    public static final Float m3837p7(short[] minOfOrNull, InterfaceC39210l<? super C35467d2, Float> selector) {
        C35645f0.m144276p(minOfOrNull, "$this$minOfOrNull");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(minOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOfOrNull, 0))).floatValue();
        int iM140945Ge = C35340a0.m140945Ge(minOfOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOfOrNull, i11))).floatValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: p8 */
    public static final byte[] m3838p8(@NotNull byte[] plus, @NotNull Collection<C35705p1> elements) {
        C35645f0.m144276p(plus, "$this$plus");
        C35645f0.m144276p(elements, "elements");
        int iM144736s = C35708q1.m144736s(plus);
        byte[] bArrCopyOf = Arrays.copyOf(plus, C35708q1.m144736s(plus) + elements.size());
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        Iterator<C35705p1> it = elements.iterator();
        while (it.hasNext()) {
            bArrCopyOf[iM144736s] = it.next().m144727o0();
            iM144736s++;
        }
        return C35708q1.m144730h(bArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: p9 */
    public static final void m3839p9(short[] reverse, int i11, int i12) {
        C35645f0.m144276p(reverse, "$this$reverse");
        C35340a0.m142081pr(reverse, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: pa */
    public static final short m3840pa(short[] single, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(single, "$this$single");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(single);
        C35467d2 c35467d2M143588b = null;
        boolean z11 = false;
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(single, i11);
            if (predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                c35467d2M143588b = C35467d2.m143588b(sM143636o);
                z11 = true;
            }
        }
        if (z11) {
            return c35467d2M143588b.m143624o0();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: pb */
    public static final short[] m3841pb(@NotNull short[] sortedArray) {
        C35645f0.m144276p(sortedArray, "$this$sortedArray");
        if (C35471e2.m143640w(sortedArray)) {
            return sortedArray;
        }
        short[] sArrCopyOf = Arrays.copyOf(sortedArray, sortedArray.length);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        short[] sArrM143631h = C35471e2.m143631h(sArrCopyOf);
        m3617Za(sArrM143631h);
        return sArrM143631h;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: pc */
    public static final List<C36760x1> m3842pc(@NotNull long[] takeLast, int i11) {
        C35645f0.m144276p(takeLast, "$this$takeLast");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int iM150989s = C36763y1.m150989s(takeLast);
        if (i11 >= iM150989s) {
            return C35411r0.m143288a6(C36763y1.m150981c(takeLast));
        }
        if (i11 == 1) {
            return C35378g0.m142517l(C36760x1.m150942b(C36763y1.m150988o(takeLast, iM150989s - 1)));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = iM150989s - i11; i12 < iM150989s; i12++) {
            arrayList.add(C36760x1.m150942b(C36763y1.m150988o(takeLast, i12)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: pd */
    public static final List<Pair<C35705p1, C35705p1>> m3843pd(@NotNull byte[] zip, @NotNull byte[] other) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(C35708q1.m144736s(zip), C35708q1.m144736s(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(C35705p1.m144691b(C35708q1.m144735o(zip, i11)), C35705p1.m144691b(C35708q1.m144735o(other, i11))));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: q0 */
    public static final byte[] m3844q0(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return C35708q1.m144730h(bArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: q1 */
    public static final int[] m3845q1(int[] copyOf) {
        C35645f0.m144276p(copyOf, "$this$copyOf");
        int[] iArrCopyOf = Arrays.copyOf(copyOf, copyOf.length);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        return C36744u1.m150842h(iArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: q2 */
    public static final List<C35705p1> m3846q2(byte[] filterIndexed, InterfaceC39214p<? super Integer, ? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(filterIndexed, "$this$filterIndexed");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM144736s = C35708q1.m144736s(filterIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM144736s) {
            byte bM144735o = C35708q1.m144735o(filterIndexed, i11);
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), C35705p1.m144691b(bM144735o)).booleanValue()) {
                arrayList.add(C35705p1.m144691b(bM144735o));
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: q3 */
    public static final <R, C extends Collection<? super R>> C m3847q3(int[] flatMapIndexedTo, C destination, InterfaceC39214p<? super Integer, ? super C36649t1, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMapIndexedTo, "$this$flatMapIndexedTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM150848s = C36744u1.m150848s(flatMapIndexedTo);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150848s) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), C36649t1.m149654b(C36744u1.m150847o(flatMapIndexedTo, i11))));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: q4 */
    public static final C35705p1 m3848q4(@NotNull byte[] getOrNull, int i11) {
        C35645f0.m144276p(getOrNull, "$this$getOrNull");
        if (i11 < 0 || i11 >= C35708q1.m144736s(getOrNull)) {
            return null;
        }
        return C35705p1.m144691b(C35708q1.m144735o(getOrNull, i11));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: q5 */
    public static final <R> List<R> m3849q5(byte[] map, InterfaceC39210l<? super C35705p1, ? extends R> transform) {
        C35645f0.m144276p(map, "$this$map");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(C35708q1.m144736s(map));
        int iM144736s = C35708q1.m144736s(map);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            arrayList.add(transform.invoke(C35705p1.m144691b(C35708q1.m144735o(map, i11))));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: q6 */
    public static final <R> R m3850q6(long[] maxOfWithOrNull, Comparator<? super R> comparator, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(maxOfWithOrNull, "$this$maxOfWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(maxOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOfWithOrNull, 0)));
        int iM140881Ee = C35340a0.m140881Ee(maxOfWithOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                Object obj2 = (R) selector.invoke(C36760x1.m150942b(C36763y1.m150988o(maxOfWithOrNull, i11)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: q7 */
    public static final <R> R m3851q7(long[] minOfWith, Comparator<? super R> comparator, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(minOfWith, "$this$minOfWith");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(minOfWith)) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOfWith, 0)));
        int iM140881Ee = C35340a0.m140881Ee(minOfWith);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                Object obj2 = (R) selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOfWith, i11)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: q8 */
    public static final int m3852q8(int[] random) {
        C35645f0.m144276p(random, "$this$random");
        return m3866r8(random, Random.Default);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: q9 */
    public static final void m3853q9(byte[] reverse) {
        C35645f0.m144276p(reverse, "$this$reverse");
        C35340a0.m141605ar(reverse);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: qa */
    public static final C36649t1 m3854qa(@NotNull int[] singleOrNull) {
        C35645f0.m144276p(singleOrNull, "$this$singleOrNull");
        if (C36744u1.m150848s(singleOrNull) == 1) {
            return C36649t1.m149654b(C36744u1.m150847o(singleOrNull, 0));
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: qb */
    public static final int[] m3855qb(@NotNull int[] sortedArrayDescending) {
        C35645f0.m144276p(sortedArrayDescending, "$this$sortedArrayDescending");
        if (C36744u1.m150851w(sortedArrayDescending)) {
            return sortedArrayDescending;
        }
        int[] iArrCopyOf = Arrays.copyOf(sortedArrayDescending, sortedArrayDescending.length);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        int[] iArrM150842h = C36744u1.m150842h(iArrCopyOf);
        m3631ab(iArrM150842h);
        return iArrM150842h;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: qc */
    public static final List<C35705p1> m3856qc(byte[] takeLastWhile, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(takeLastWhile, "$this$takeLastWhile");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM142388ze = C35340a0.m142388ze(takeLastWhile); -1 < iM142388ze; iM142388ze--) {
            if (!predicate.invoke(C35705p1.m144691b(C35708q1.m144735o(takeLastWhile, iM142388ze))).booleanValue()) {
                return m3357G1(takeLastWhile, iM142388ze + 1);
            }
        }
        return C35411r0.m143288a6(C35708q1.m144728c(takeLastWhile));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: qd */
    public static final List<Pair<C35467d2, C35467d2>> m3857qd(@NotNull short[] zip, @NotNull short[] other) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(C35471e2.m143637s(zip), C35471e2.m143637s(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(C35467d2.m143588b(C35471e2.m143636o(zip, i11)), C35467d2.m143588b(C35471e2.m143636o(other, i11))));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: r0 */
    public static final int[] m3858r0(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return C36744u1.m150842h(iArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: r1 */
    public static final byte[] m3859r1(byte[] copyOf) {
        C35645f0.m144276p(copyOf, "$this$copyOf");
        byte[] bArrCopyOf = Arrays.copyOf(copyOf, copyOf.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        return C35708q1.m144730h(bArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: r2 */
    public static final List<C36649t1> m3860r2(int[] filterIndexed, InterfaceC39214p<? super Integer, ? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(filterIndexed, "$this$filterIndexed");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM150848s = C36744u1.m150848s(filterIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150848s) {
            int iM150847o = C36744u1.m150847o(filterIndexed, i11);
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), C36649t1.m149654b(iM150847o)).booleanValue()) {
                arrayList.add(C36649t1.m149654b(iM150847o));
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: r3 */
    public static final <R, C extends Collection<? super R>> C m3861r3(short[] flatMapIndexedTo, C destination, InterfaceC39214p<? super Integer, ? super C35467d2, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMapIndexedTo, "$this$flatMapIndexedTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM143637s = C35471e2.m143637s(flatMapIndexedTo);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM143637s) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), C35467d2.m143588b(C35471e2.m143636o(flatMapIndexedTo, i11))));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: r4 */
    public static final C35467d2 m3862r4(@NotNull short[] getOrNull, int i11) {
        C35645f0.m144276p(getOrNull, "$this$getOrNull");
        if (i11 < 0 || i11 >= C35471e2.m143637s(getOrNull)) {
            return null;
        }
        return C35467d2.m143588b(C35471e2.m143636o(getOrNull, i11));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: r5 */
    public static final <R> List<R> m3863r5(long[] map, InterfaceC39210l<? super C36760x1, ? extends R> transform) {
        C35645f0.m144276p(map, "$this$map");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(C36763y1.m150989s(map));
        int iM150989s = C36763y1.m150989s(map);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            arrayList.add(transform.invoke(C36760x1.m150942b(C36763y1.m150988o(map, i11))));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: r6 */
    public static final <R> R m3864r6(byte[] maxOfWithOrNull, Comparator<? super R> comparator, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(maxOfWithOrNull, "$this$maxOfWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(maxOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOfWithOrNull, 0)));
        int iM142388ze = C35340a0.m142388ze(maxOfWithOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                Object obj2 = (R) selector.invoke(C35705p1.m144691b(C35708q1.m144735o(maxOfWithOrNull, i11)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: r7 */
    public static final <R> R m3865r7(byte[] minOfWith, Comparator<? super R> comparator, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(minOfWith, "$this$minOfWith");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(minOfWith)) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOfWith, 0)));
        int iM142388ze = C35340a0.m142388ze(minOfWith);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                Object obj2 = (R) selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOfWith, i11)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: r8 */
    public static final int m3866r8(@NotNull int[] random, @NotNull Random random2) {
        C35645f0.m144276p(random, "$this$random");
        C35645f0.m144276p(random2, "random");
        if (C36744u1.m150851w(random)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return C36744u1.m150847o(random, random2.nextInt(C36744u1.m150848s(random)));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: r9 */
    public static final void m3867r9(long[] reverse) {
        C35645f0.m144276p(reverse, "$this$reverse");
        C35340a0.m141921kr(reverse);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: ra */
    public static final C35705p1 m3868ra(@NotNull byte[] singleOrNull) {
        C35645f0.m144276p(singleOrNull, "$this$singleOrNull");
        if (C35708q1.m144736s(singleOrNull) == 1) {
            return C35705p1.m144691b(C35708q1.m144735o(singleOrNull, 0));
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: rb */
    public static final byte[] m3869rb(@NotNull byte[] sortedArrayDescending) {
        C35645f0.m144276p(sortedArrayDescending, "$this$sortedArrayDescending");
        if (C35708q1.m144739w(sortedArrayDescending)) {
            return sortedArrayDescending;
        }
        byte[] bArrCopyOf = Arrays.copyOf(sortedArrayDescending, sortedArrayDescending.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        byte[] bArrM144730h = C35708q1.m144730h(bArrCopyOf);
        m3687eb(bArrM144730h);
        return bArrM144730h;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: rc */
    public static final List<C36760x1> m3870rc(long[] takeLastWhile, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(takeLastWhile, "$this$takeLastWhile");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140881Ee = C35340a0.m140881Ee(takeLastWhile); -1 < iM140881Ee; iM140881Ee--) {
            if (!predicate.invoke(C36760x1.m150942b(C36763y1.m150988o(takeLastWhile, iM140881Ee))).booleanValue()) {
                return m3396J1(takeLastWhile, iM140881Ee + 1);
            }
        }
        return C35411r0.m143288a6(C36763y1.m150981c(takeLastWhile));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: rd */
    public static final <R> List<Pair<C35705p1, R>> m3871rd(@NotNull byte[] zip, @NotNull R[] other) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(C35708q1.m144736s(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            byte bM144735o = C35708q1.m144735o(zip, i11);
            arrayList.add(C35632j1.m144207a(C35705p1.m144691b(bM144735o), other[i11]));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: s0 */
    public static final long[] m3872s0(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return C36763y1.m150983h(jArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: s1 */
    public static final byte[] m3873s1(byte[] copyOf, int i11) {
        C35645f0.m144276p(copyOf, "$this$copyOf");
        byte[] bArrCopyOf = Arrays.copyOf(copyOf, i11);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        return C35708q1.m144730h(bArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: s2 */
    public static final List<C36760x1> m3874s2(long[] filterIndexed, InterfaceC39214p<? super Integer, ? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(filterIndexed, "$this$filterIndexed");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM150989s = C36763y1.m150989s(filterIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150989s) {
            long jM150988o = C36763y1.m150988o(filterIndexed, i11);
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), C36760x1.m150942b(jM150988o)).booleanValue()) {
                arrayList.add(C36760x1.m150942b(jM150988o));
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: s3 */
    public static final <R, C extends Collection<? super R>> C m3875s3(byte[] flatMapIndexedTo, C destination, InterfaceC39214p<? super Integer, ? super C35705p1, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMapIndexedTo, "$this$flatMapIndexedTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM144736s = C35708q1.m144736s(flatMapIndexedTo);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM144736s) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), C35705p1.m144691b(C35708q1.m144735o(flatMapIndexedTo, i11))));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: s4 */
    public static final C36649t1 m3876s4(@NotNull int[] getOrNull, int i11) {
        C35645f0.m144276p(getOrNull, "$this$getOrNull");
        if (i11 < 0 || i11 >= C36744u1.m150848s(getOrNull)) {
            return null;
        }
        return C36649t1.m149654b(C36744u1.m150847o(getOrNull, i11));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: s5 */
    public static final <R> List<R> m3877s5(int[] map, InterfaceC39210l<? super C36649t1, ? extends R> transform) {
        C35645f0.m144276p(map, "$this$map");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(C36744u1.m150848s(map));
        int iM150848s = C36744u1.m150848s(map);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            arrayList.add(transform.invoke(C36649t1.m149654b(C36744u1.m150847o(map, i11))));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: s6 */
    public static final <R> R m3878s6(short[] maxOfWithOrNull, Comparator<? super R> comparator, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(maxOfWithOrNull, "$this$maxOfWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(maxOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOfWithOrNull, 0)));
        int iM140945Ge = C35340a0.m140945Ge(maxOfWithOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                Object obj2 = (R) selector.invoke(C35467d2.m143588b(C35471e2.m143636o(maxOfWithOrNull, i11)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: s7 */
    public static final <R> R m3879s7(short[] minOfWith, Comparator<? super R> comparator, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(minOfWith, "$this$minOfWith");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(minOfWith)) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOfWith, 0)));
        int iM140945Ge = C35340a0.m140945Ge(minOfWith);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                Object obj2 = (R) selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOfWith, i11)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: s8 */
    public static final byte m3880s8(byte[] random) {
        C35645f0.m144276p(random, "$this$random");
        return m3921v8(random, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: s9 */
    public static final void m3881s9(int[] reverse, int i11, int i12) {
        C35645f0.m144276p(reverse, "$this$reverse");
        C35340a0.m141889jr(reverse, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: sa */
    public static final C35705p1 m3882sa(byte[] singleOrNull, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(singleOrNull, "$this$singleOrNull");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(singleOrNull);
        C35705p1 c35705p1M144691b = null;
        boolean z11 = false;
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(singleOrNull, i11);
            if (predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                if (z11) {
                    return null;
                }
                c35705p1M144691b = C35705p1.m144691b(bM144735o);
                z11 = true;
            }
        }
        if (z11) {
            return c35705p1M144691b;
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: sb */
    public static final long[] m3883sb(@NotNull long[] sortedArrayDescending) {
        C35645f0.m144276p(sortedArrayDescending, "$this$sortedArrayDescending");
        if (C36763y1.m150992w(sortedArrayDescending)) {
            return sortedArrayDescending;
        }
        long[] jArrCopyOf = Arrays.copyOf(sortedArrayDescending, sortedArrayDescending.length);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        long[] jArrM150983h = C36763y1.m150983h(jArrCopyOf);
        m3701fb(jArrM150983h);
        return jArrM150983h;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: sc */
    public static final List<C36649t1> m3884sc(int[] takeLastWhile, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(takeLastWhile, "$this$takeLastWhile");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140849De = C35340a0.m140849De(takeLastWhile); -1 < iM140849De; iM140849De--) {
            if (!predicate.invoke(C36649t1.m149654b(C36744u1.m150847o(takeLastWhile, iM140849De))).booleanValue()) {
                return m3383I1(takeLastWhile, iM140849De + 1);
            }
        }
        return C35411r0.m143288a6(C36744u1.m150840c(takeLastWhile));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: sd */
    public static final <R> List<Pair<C35467d2, R>> m3885sd(@NotNull short[] zip, @NotNull R[] other) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(C35471e2.m143637s(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            short sM143636o = C35471e2.m143636o(zip, i11);
            arrayList.add(C35632j1.m144207a(C35467d2.m143588b(sM143636o), other[i11]));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: t0 */
    public static final short[] m3886t0(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return C35471e2.m143631h(sArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: t1 */
    public static final long[] m3887t1(long[] copyOf) {
        C35645f0.m144276p(copyOf, "$this$copyOf");
        long[] jArrCopyOf = Arrays.copyOf(copyOf, copyOf.length);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        return C36763y1.m150983h(jArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: t2 */
    public static final List<C35467d2> m3888t2(short[] filterIndexed, InterfaceC39214p<? super Integer, ? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(filterIndexed, "$this$filterIndexed");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM143637s = C35471e2.m143637s(filterIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM143637s) {
            short sM143636o = C35471e2.m143636o(filterIndexed, i11);
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), C35467d2.m143588b(sM143636o)).booleanValue()) {
                arrayList.add(C35467d2.m143588b(sM143636o));
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: t3 */
    public static final <R, C extends Collection<? super R>> C m3889t3(long[] flatMapIndexedTo, C destination, InterfaceC39214p<? super Integer, ? super C36760x1, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMapIndexedTo, "$this$flatMapIndexedTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM150989s = C36763y1.m150989s(flatMapIndexedTo);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150989s) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), C36760x1.m150942b(C36763y1.m150988o(flatMapIndexedTo, i11))));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: t4 */
    public static final C36760x1 m3890t4(@NotNull long[] getOrNull, int i11) {
        C35645f0.m144276p(getOrNull, "$this$getOrNull");
        if (i11 < 0 || i11 >= C36763y1.m150989s(getOrNull)) {
            return null;
        }
        return C36760x1.m150942b(C36763y1.m150988o(getOrNull, i11));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: t5 */
    public static final <R> List<R> m3891t5(short[] map, InterfaceC39210l<? super C35467d2, ? extends R> transform) {
        C35645f0.m144276p(map, "$this$map");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(C35471e2.m143637s(map));
        int iM143637s = C35471e2.m143637s(map);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            arrayList.add(transform.invoke(C35467d2.m143588b(C35471e2.m143636o(map, i11))));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: t6 */
    public static final <R> R m3892t6(int[] maxOfWithOrNull, Comparator<? super R> comparator, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(maxOfWithOrNull, "$this$maxOfWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(maxOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOfWithOrNull, 0)));
        int iM140849De = C35340a0.m140849De(maxOfWithOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                Object obj2 = (R) selector.invoke(C36649t1.m149654b(C36744u1.m150847o(maxOfWithOrNull, i11)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: t7 */
    public static final <R> R m3893t7(int[] minOfWith, Comparator<? super R> comparator, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(minOfWith, "$this$minOfWith");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(minOfWith)) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOfWith, 0)));
        int iM140849De = C35340a0.m140849De(minOfWith);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                Object obj2 = (R) selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOfWith, i11)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: t8 */
    public static final long m3894t8(@NotNull long[] random, @NotNull Random random2) {
        C35645f0.m144276p(random, "$this$random");
        C35645f0.m144276p(random2, "random");
        if (C36763y1.m150992w(random)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return C36763y1.m150988o(random, random2.nextInt(C36763y1.m150989s(random)));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: t9 */
    public static final void m3895t9(short[] reverse) {
        C35645f0.m144276p(reverse, "$this$reverse");
        C35340a0.m142049or(reverse);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: ta */
    public static final C36760x1 m3896ta(long[] singleOrNull, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(singleOrNull, "$this$singleOrNull");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(singleOrNull);
        C36760x1 c36760x1M150942b = null;
        boolean z11 = false;
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(singleOrNull, i11);
            if (predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                if (z11) {
                    return null;
                }
                c36760x1M150942b = C36760x1.m150942b(jM150988o);
                z11 = true;
            }
        }
        if (z11) {
            return c36760x1M150942b;
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: tb */
    public static final short[] m3897tb(@NotNull short[] sortedArrayDescending) {
        C35645f0.m144276p(sortedArrayDescending, "$this$sortedArrayDescending");
        if (C35471e2.m143640w(sortedArrayDescending)) {
            return sortedArrayDescending;
        }
        short[] sArrCopyOf = Arrays.copyOf(sortedArrayDescending, sortedArrayDescending.length);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        short[] sArrM143631h = C35471e2.m143631h(sArrCopyOf);
        m3729hb(sArrM143631h);
        return sArrM143631h;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: tc */
    public static final List<C35467d2> m3898tc(short[] takeLastWhile, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(takeLastWhile, "$this$takeLastWhile");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140945Ge = C35340a0.m140945Ge(takeLastWhile); -1 < iM140945Ge; iM140945Ge--) {
            if (!predicate.invoke(C35467d2.m143588b(C35471e2.m143636o(takeLastWhile, iM140945Ge))).booleanValue()) {
                return m3370H1(takeLastWhile, iM140945Ge + 1);
            }
        }
        return C35411r0.m143288a6(C35471e2.m143629c(takeLastWhile));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: td */
    public static final List<Pair<C36760x1, C36760x1>> m3899td(@NotNull long[] zip, @NotNull long[] other) {
        C35645f0.m144276p(zip, "$this$zip");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(C36763y1.m150989s(zip), C36763y1.m150989s(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(C36760x1.m150942b(C36763y1.m150988o(zip, i11)), C36760x1.m150942b(C36763y1.m150988o(other, i11))));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: u0 */
    public static final <V> Map<C35705p1, V> m3900u0(byte[] associateWith, InterfaceC39210l<? super C35705p1, ? extends V> valueSelector) {
        C35645f0.m144276p(associateWith, "$this$associateWith");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35708q1.m144736s(associateWith)), 16));
        int iM144736s = C35708q1.m144736s(associateWith);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(associateWith, i11);
            linkedHashMap.put(C35705p1.m144691b(bM144735o), valueSelector.invoke(C35705p1.m144691b(bM144735o)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: u1 */
    public static final short[] m3901u1(short[] copyOf, int i11) {
        C35645f0.m144276p(copyOf, "$this$copyOf");
        short[] sArrCopyOf = Arrays.copyOf(copyOf, i11);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        return C35471e2.m143631h(sArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: u2 */
    public static final <C extends Collection<? super C36649t1>> C m3902u2(int[] filterIndexedTo, C destination, InterfaceC39214p<? super Integer, ? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(filterIndexedTo, "$this$filterIndexedTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(filterIndexedTo);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150848s) {
            int iM150847o = C36744u1.m150847o(filterIndexedTo, i11);
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), C36649t1.m149654b(iM150847o)).booleanValue()) {
                destination.add(C36649t1.m149654b(iM150847o));
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: u3 */
    public static final <R, C extends Collection<? super R>> C m3903u3(long[] flatMapTo, C destination, InterfaceC39210l<? super C36760x1, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMapTo, "$this$flatMapTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM150989s = C36763y1.m150989s(flatMapTo);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            C35396m0.m142729s0(destination, transform.invoke(C36760x1.m150942b(C36763y1.m150988o(flatMapTo, i11))));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: u4 */
    public static final <K, V> Map<K, List<V>> m3904u4(long[] groupBy, InterfaceC39210l<? super C36760x1, ? extends K> keySelector, InterfaceC39210l<? super C36760x1, ? extends V> valueTransform) {
        C35645f0.m144276p(groupBy, "$this$groupBy");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM150989s = C36763y1.m150989s(groupBy);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(groupBy, i11);
            K kInvoke = keySelector.invoke(C36760x1.m150942b(jM150988o));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(C36760x1.m150942b(jM150988o)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: u5 */
    public static final <R> List<R> m3905u5(byte[] mapIndexed, InterfaceC39214p<? super Integer, ? super C35705p1, ? extends R> transform) {
        C35645f0.m144276p(mapIndexed, "$this$mapIndexed");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(C35708q1.m144736s(mapIndexed));
        int iM144736s = C35708q1.m144736s(mapIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM144736s) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), C35705p1.m144691b(C35708q1.m144735o(mapIndexed, i11))));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: u6 */
    public static final C36649t1 m3906u6(@NotNull int[] maxOrNull) {
        C35645f0.m144276p(maxOrNull, "$this$maxOrNull");
        if (C36744u1.m150851w(maxOrNull)) {
            return null;
        }
        int iM150847o = C36744u1.m150847o(maxOrNull, 0);
        int iM140849De = C35340a0.m140849De(maxOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int iM150847o2 = C36744u1.m150847o(maxOrNull, i11);
                if (Integer.compare(iM150847o ^ Integer.MIN_VALUE, iM150847o2 ^ Integer.MIN_VALUE) < 0) {
                    iM150847o = iM150847o2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return C36649t1.m149654b(iM150847o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: u7 */
    public static final <R> R m3907u7(long[] minOfWithOrNull, Comparator<? super R> comparator, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(minOfWithOrNull, "$this$minOfWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(minOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOfWithOrNull, 0)));
        int iM140881Ee = C35340a0.m140881Ee(minOfWithOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                Object obj2 = (R) selector.invoke(C36760x1.m150942b(C36763y1.m150988o(minOfWithOrNull, i11)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: u8 */
    public static final long m3908u8(long[] random) {
        C35645f0.m144276p(random, "$this$random");
        return m3894t8(random, Random.Default);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: u9 */
    public static final List<C36649t1> m3909u9(@NotNull int[] reversed) {
        C35645f0.m144276p(reversed, "$this$reversed");
        if (C36744u1.m150851w(reversed)) {
            return C35381h0.m142535J();
        }
        List<C36649t1> listM143303d6 = C35411r0.m143303d6(C36744u1.m150840c(reversed));
        C35402o0.m142811t1(listM143303d6);
        return listM143303d6;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: ua */
    public static final C36760x1 m3910ua(@NotNull long[] singleOrNull) {
        C35645f0.m144276p(singleOrNull, "$this$singleOrNull");
        if (C36763y1.m150989s(singleOrNull) == 1) {
            return C36760x1.m150942b(C36763y1.m150988o(singleOrNull, 0));
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: ub */
    public static final List<C36649t1> m3911ub(@NotNull int[] sortedDescending) {
        C35645f0.m144276p(sortedDescending, "$this$sortedDescending");
        int[] iArrCopyOf = Arrays.copyOf(sortedDescending, sortedDescending.length);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        int[] iArrM150842h = C36744u1.m150842h(iArrCopyOf);
        m3470Oa(iArrM150842h);
        return m3909u9(iArrM150842h);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: uc */
    public static final List<C35705p1> m3912uc(byte[] takeWhile, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(takeWhile, "$this$takeWhile");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM144736s = C35708q1.m144736s(takeWhile);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(takeWhile, i11);
            if (!predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                break;
            }
            arrayList.add(C35705p1.m144691b(bM144735o));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: v0 */
    public static final <V> Map<C36760x1, V> m3913v0(long[] associateWith, InterfaceC39210l<? super C36760x1, ? extends V> valueSelector) {
        C35645f0.m144276p(associateWith, "$this$associateWith");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C36763y1.m150989s(associateWith)), 16));
        int iM150989s = C36763y1.m150989s(associateWith);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(associateWith, i11);
            linkedHashMap.put(C36760x1.m150942b(jM150988o), valueSelector.invoke(C36760x1.m150942b(jM150988o)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: v1 */
    public static final int[] m3914v1(int[] copyOf, int i11) {
        C35645f0.m144276p(copyOf, "$this$copyOf");
        int[] iArrCopyOf = Arrays.copyOf(copyOf, i11);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        return C36744u1.m150842h(iArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: v2 */
    public static final <C extends Collection<? super C35467d2>> C m3915v2(short[] filterIndexedTo, C destination, InterfaceC39214p<? super Integer, ? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(filterIndexedTo, "$this$filterIndexedTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(filterIndexedTo);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM143637s) {
            short sM143636o = C35471e2.m143636o(filterIndexedTo, i11);
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), C35467d2.m143588b(sM143636o)).booleanValue()) {
                destination.add(C35467d2.m143588b(sM143636o));
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: v3 */
    public static final <R, C extends Collection<? super R>> C m3916v3(short[] flatMapTo, C destination, InterfaceC39210l<? super C35467d2, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMapTo, "$this$flatMapTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM143637s = C35471e2.m143637s(flatMapTo);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            C35396m0.m142729s0(destination, transform.invoke(C35467d2.m143588b(C35471e2.m143636o(flatMapTo, i11))));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: v4 */
    public static final <K, V> Map<K, List<V>> m3917v4(short[] groupBy, InterfaceC39210l<? super C35467d2, ? extends K> keySelector, InterfaceC39210l<? super C35467d2, ? extends V> valueTransform) {
        C35645f0.m144276p(groupBy, "$this$groupBy");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM143637s = C35471e2.m143637s(groupBy);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(groupBy, i11);
            K kInvoke = keySelector.invoke(C35467d2.m143588b(sM143636o));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(C35467d2.m143588b(sM143636o)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: v5 */
    public static final <R> List<R> m3918v5(int[] mapIndexed, InterfaceC39214p<? super Integer, ? super C36649t1, ? extends R> transform) {
        C35645f0.m144276p(mapIndexed, "$this$mapIndexed");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(C36744u1.m150848s(mapIndexed));
        int iM150848s = C36744u1.m150848s(mapIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150848s) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), C36649t1.m149654b(C36744u1.m150847o(mapIndexed, i11))));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: v6 */
    public static final C35705p1 m3919v6(@NotNull byte[] maxOrNull) {
        C35645f0.m144276p(maxOrNull, "$this$maxOrNull");
        if (C35708q1.m144739w(maxOrNull)) {
            return null;
        }
        byte bM144735o = C35708q1.m144735o(maxOrNull, 0);
        int iM142388ze = C35340a0.m142388ze(maxOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte bM144735o2 = C35708q1.m144735o(maxOrNull, i11);
                if (C35645f0.m144280t(bM144735o & 255, bM144735o2 & 255) < 0) {
                    bM144735o = bM144735o2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return C35705p1.m144691b(bM144735o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: v7 */
    public static final <R> R m3920v7(byte[] minOfWithOrNull, Comparator<? super R> comparator, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(minOfWithOrNull, "$this$minOfWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(minOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOfWithOrNull, 0)));
        int iM142388ze = C35340a0.m142388ze(minOfWithOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                Object obj2 = (R) selector.invoke(C35705p1.m144691b(C35708q1.m144735o(minOfWithOrNull, i11)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: v8 */
    public static final byte m3921v8(@NotNull byte[] random, @NotNull Random random2) {
        C35645f0.m144276p(random, "$this$random");
        C35645f0.m144276p(random2, "random");
        if (C35708q1.m144739w(random)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return C35708q1.m144735o(random, random2.nextInt(C35708q1.m144736s(random)));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: v9 */
    public static final List<C35705p1> m3922v9(@NotNull byte[] reversed) {
        C35645f0.m144276p(reversed, "$this$reversed");
        if (C35708q1.m144739w(reversed)) {
            return C35381h0.m142535J();
        }
        List<C35705p1> listM143303d6 = C35411r0.m143303d6(C35708q1.m144728c(reversed));
        C35402o0.m142811t1(listM143303d6);
        return listM143303d6;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: va */
    public static final C36649t1 m3923va(int[] singleOrNull, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(singleOrNull, "$this$singleOrNull");
        C35645f0.m144276p(predicate, "predicate");
        int iM150848s = C36744u1.m150848s(singleOrNull);
        C36649t1 c36649t1M149654b = null;
        boolean z11 = false;
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(singleOrNull, i11);
            if (predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                if (z11) {
                    return null;
                }
                c36649t1M149654b = C36649t1.m149654b(iM150847o);
                z11 = true;
            }
        }
        if (z11) {
            return c36649t1M149654b;
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: vb */
    public static final List<C35705p1> m3924vb(@NotNull byte[] sortedDescending) {
        C35645f0.m144276p(sortedDescending, "$this$sortedDescending");
        byte[] bArrCopyOf = Arrays.copyOf(sortedDescending, sortedDescending.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        byte[] bArrM144730h = C35708q1.m144730h(bArrCopyOf);
        m3561Va(bArrM144730h);
        return m3922v9(bArrM144730h);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: vc */
    public static final List<C36760x1> m3925vc(long[] takeWhile, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(takeWhile, "$this$takeWhile");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM150989s = C36763y1.m150989s(takeWhile);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(takeWhile, i11);
            if (!predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                break;
            }
            arrayList.add(C36760x1.m150942b(jM150988o));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: w0 */
    public static final <V> Map<C36649t1, V> m3926w0(int[] associateWith, InterfaceC39210l<? super C36649t1, ? extends V> valueSelector) {
        C35645f0.m144276p(associateWith, "$this$associateWith");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C36744u1.m150848s(associateWith)), 16));
        int iM150848s = C36744u1.m150848s(associateWith);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(associateWith, i11);
            linkedHashMap.put(C36649t1.m149654b(iM150847o), valueSelector.invoke(C36649t1.m149654b(iM150847o)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: w1 */
    public static final long[] m3927w1(long[] copyOf, int i11) {
        C35645f0.m144276p(copyOf, "$this$copyOf");
        long[] jArrCopyOf = Arrays.copyOf(copyOf, i11);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        return C36763y1.m150983h(jArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: w2 */
    public static final <C extends Collection<? super C35705p1>> C m3928w2(byte[] filterIndexedTo, C destination, InterfaceC39214p<? super Integer, ? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(filterIndexedTo, "$this$filterIndexedTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int iM144736s = C35708q1.m144736s(filterIndexedTo);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM144736s) {
            byte bM144735o = C35708q1.m144735o(filterIndexedTo, i11);
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), C35705p1.m144691b(bM144735o)).booleanValue()) {
                destination.add(C35705p1.m144691b(bM144735o));
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: w3 */
    public static final <R, C extends Collection<? super R>> C m3929w3(int[] flatMapTo, C destination, InterfaceC39210l<? super C36649t1, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMapTo, "$this$flatMapTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM150848s = C36744u1.m150848s(flatMapTo);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            C35396m0.m142729s0(destination, transform.invoke(C36649t1.m149654b(C36744u1.m150847o(flatMapTo, i11))));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: w4 */
    public static final <K> Map<K, List<C35705p1>> m3930w4(byte[] groupBy, InterfaceC39210l<? super C35705p1, ? extends K> keySelector) {
        C35645f0.m144276p(groupBy, "$this$groupBy");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM144736s = C35708q1.m144736s(groupBy);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(groupBy, i11);
            K kInvoke = keySelector.invoke(C35705p1.m144691b(bM144735o));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(C35705p1.m144691b(bM144735o));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: w5 */
    public static final <R> List<R> m3931w5(long[] mapIndexed, InterfaceC39214p<? super Integer, ? super C36760x1, ? extends R> transform) {
        C35645f0.m144276p(mapIndexed, "$this$mapIndexed");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(C36763y1.m150989s(mapIndexed));
        int iM150989s = C36763y1.m150989s(mapIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150989s) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), C36760x1.m150942b(C36763y1.m150988o(mapIndexed, i11))));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: w6 */
    public static final C36760x1 m3932w6(@NotNull long[] maxOrNull) {
        C35645f0.m144276p(maxOrNull, "$this$maxOrNull");
        if (C36763y1.m150992w(maxOrNull)) {
            return null;
        }
        long jM150988o = C36763y1.m150988o(maxOrNull, 0);
        int iM140881Ee = C35340a0.m140881Ee(maxOrNull);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long jM150988o2 = C36763y1.m150988o(maxOrNull, i11);
                if (Long.compare(jM150988o ^ Long.MIN_VALUE, jM150988o2 ^ Long.MIN_VALUE) < 0) {
                    jM150988o = jM150988o2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return C36760x1.m150942b(jM150988o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: w7 */
    public static final <R> R m3933w7(short[] minOfWithOrNull, Comparator<? super R> comparator, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(minOfWithOrNull, "$this$minOfWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(minOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOfWithOrNull, 0)));
        int iM140945Ge = C35340a0.m140945Ge(minOfWithOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                Object obj2 = (R) selector.invoke(C35467d2.m143588b(C35471e2.m143636o(minOfWithOrNull, i11)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: w8 */
    public static final short m3934w8(short[] random) {
        C35645f0.m144276p(random, "$this$random");
        return m3947x8(random, Random.Default);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: w9 */
    public static final List<C36760x1> m3935w9(@NotNull long[] reversed) {
        C35645f0.m144276p(reversed, "$this$reversed");
        if (C36763y1.m150992w(reversed)) {
            return C35381h0.m142535J();
        }
        List<C36760x1> listM143303d6 = C35411r0.m143303d6(C36763y1.m150981c(reversed));
        C35402o0.m142811t1(listM143303d6);
        return listM143303d6;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @Nullable
    /* renamed from: wa */
    public static final C35467d2 m3936wa(@NotNull short[] singleOrNull) {
        C35645f0.m144276p(singleOrNull, "$this$singleOrNull");
        if (C35471e2.m143637s(singleOrNull) == 1) {
            return C35467d2.m143588b(C35471e2.m143636o(singleOrNull, 0));
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: wb */
    public static final List<C36760x1> m3937wb(@NotNull long[] sortedDescending) {
        C35645f0.m144276p(sortedDescending, "$this$sortedDescending");
        long[] jArrCopyOf = Arrays.copyOf(sortedDescending, sortedDescending.length);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        long[] jArrM150983h = C36763y1.m150983h(jArrCopyOf);
        m3575Wa(jArrM150983h);
        return m3935w9(jArrM150983h);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: wc */
    public static final List<C36649t1> m3938wc(int[] takeWhile, InterfaceC39210l<? super C36649t1, Boolean> predicate) {
        C35645f0.m144276p(takeWhile, "$this$takeWhile");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM150848s = C36744u1.m150848s(takeWhile);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(takeWhile, i11);
            if (!predicate.invoke(C36649t1.m149654b(iM150847o)).booleanValue()) {
                break;
            }
            arrayList.add(C36649t1.m149654b(iM150847o));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: x0 */
    public static final <V> Map<C35467d2, V> m3939x0(short[] associateWith, InterfaceC39210l<? super C35467d2, ? extends V> valueSelector) {
        C35645f0.m144276p(associateWith, "$this$associateWith");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35471e2.m143637s(associateWith)), 16));
        int iM143637s = C35471e2.m143637s(associateWith);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(associateWith, i11);
            linkedHashMap.put(C35467d2.m143588b(sM143636o), valueSelector.invoke(C35467d2.m143588b(sM143636o)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: x1 */
    public static final short[] m3940x1(short[] copyOf) {
        C35645f0.m144276p(copyOf, "$this$copyOf");
        short[] sArrCopyOf = Arrays.copyOf(copyOf, copyOf.length);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        return C35471e2.m143631h(sArrCopyOf);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: x2 */
    public static final <C extends Collection<? super C36760x1>> C m3941x2(long[] filterIndexedTo, C destination, InterfaceC39214p<? super Integer, ? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(filterIndexedTo, "$this$filterIndexedTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int iM150989s = C36763y1.m150989s(filterIndexedTo);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150989s) {
            long jM150988o = C36763y1.m150988o(filterIndexedTo, i11);
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), C36760x1.m150942b(jM150988o)).booleanValue()) {
                destination.add(C36760x1.m150942b(jM150988o));
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: x3 */
    public static final <R, C extends Collection<? super R>> C m3942x3(byte[] flatMapTo, C destination, InterfaceC39210l<? super C35705p1, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(flatMapTo, "$this$flatMapTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM144736s = C35708q1.m144736s(flatMapTo);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            C35396m0.m142729s0(destination, transform.invoke(C35705p1.m144691b(C35708q1.m144735o(flatMapTo, i11))));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: x4 */
    public static final <K, V> Map<K, List<V>> m3943x4(int[] groupBy, InterfaceC39210l<? super C36649t1, ? extends K> keySelector, InterfaceC39210l<? super C36649t1, ? extends V> valueTransform) {
        C35645f0.m144276p(groupBy, "$this$groupBy");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM150848s = C36744u1.m150848s(groupBy);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(groupBy, i11);
            K kInvoke = keySelector.invoke(C36649t1.m149654b(iM150847o));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(C36649t1.m149654b(iM150847o)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: x5 */
    public static final <R> List<R> m3944x5(short[] mapIndexed, InterfaceC39214p<? super Integer, ? super C35467d2, ? extends R> transform) {
        C35645f0.m144276p(mapIndexed, "$this$mapIndexed");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(C35471e2.m143637s(mapIndexed));
        int iM143637s = C35471e2.m143637s(mapIndexed);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM143637s) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), C35467d2.m143588b(C35471e2.m143636o(mapIndexed, i11))));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: x6 */
    public static final C35467d2 m3945x6(@NotNull short[] maxOrNull) {
        C35645f0.m144276p(maxOrNull, "$this$maxOrNull");
        if (C35471e2.m143640w(maxOrNull)) {
            return null;
        }
        short sM143636o = C35471e2.m143636o(maxOrNull, 0);
        int iM140945Ge = C35340a0.m140945Ge(maxOrNull);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short sM143636o2 = C35471e2.m143636o(maxOrNull, i11);
                if (C35645f0.m144280t(sM143636o & C35467d2.f133506d, 65535 & sM143636o2) < 0) {
                    sM143636o = sM143636o2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return C35467d2.m143588b(sM143636o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: x7 */
    public static final <R> R m3946x7(int[] minOfWithOrNull, Comparator<? super R> comparator, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(minOfWithOrNull, "$this$minOfWithOrNull");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(minOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOfWithOrNull, 0)));
        int iM140849De = C35340a0.m140849De(minOfWithOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                Object obj2 = (R) selector.invoke(C36649t1.m149654b(C36744u1.m150847o(minOfWithOrNull, i11)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: x8 */
    public static final short m3947x8(@NotNull short[] random, @NotNull Random random2) {
        C35645f0.m144276p(random, "$this$random");
        C35645f0.m144276p(random2, "random");
        if (C35471e2.m143640w(random)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return C35471e2.m143636o(random, random2.nextInt(C35471e2.m143637s(random)));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: x9 */
    public static final List<C35467d2> m3948x9(@NotNull short[] reversed) {
        C35645f0.m144276p(reversed, "$this$reversed");
        if (C35471e2.m143640w(reversed)) {
            return C35381h0.m142535J();
        }
        List<C35467d2> listM143303d6 = C35411r0.m143303d6(C35471e2.m143629c(reversed));
        C35402o0.m142811t1(listM143303d6);
        return listM143303d6;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: xa */
    public static final C35467d2 m3949xa(short[] singleOrNull, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(singleOrNull, "$this$singleOrNull");
        C35645f0.m144276p(predicate, "predicate");
        int iM143637s = C35471e2.m143637s(singleOrNull);
        C35467d2 c35467d2M143588b = null;
        boolean z11 = false;
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(singleOrNull, i11);
            if (predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                if (z11) {
                    return null;
                }
                c35467d2M143588b = C35467d2.m143588b(sM143636o);
                z11 = true;
            }
        }
        if (z11) {
            return c35467d2M143588b;
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: xb */
    public static final List<C35467d2> m3950xb(@NotNull short[] sortedDescending) {
        C35645f0.m144276p(sortedDescending, "$this$sortedDescending");
        short[] sArrCopyOf = Arrays.copyOf(sortedDescending, sortedDescending.length);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        short[] sArrM143631h = C35471e2.m143631h(sArrCopyOf);
        m3617Za(sArrM143631h);
        return m3948x9(sArrM143631h);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: xc */
    public static final List<C35467d2> m3951xc(short[] takeWhile, InterfaceC39210l<? super C35467d2, Boolean> predicate) {
        C35645f0.m144276p(takeWhile, "$this$takeWhile");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM143637s = C35471e2.m143637s(takeWhile);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            short sM143636o = C35471e2.m143636o(takeWhile, i11);
            if (!predicate.invoke(C35467d2.m143588b(sM143636o)).booleanValue()) {
                break;
            }
            arrayList.add(C35467d2.m143588b(sM143636o));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: y0 */
    public static final <V, M extends Map<? super C36649t1, ? super V>> M m3952y0(int[] associateWithTo, M destination, InterfaceC39210l<? super C36649t1, ? extends V> valueSelector) {
        C35645f0.m144276p(associateWithTo, "$this$associateWithTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        int iM150848s = C36744u1.m150848s(associateWithTo);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            int iM150847o = C36744u1.m150847o(associateWithTo, i11);
            destination.put(C36649t1.m149654b(iM150847o), valueSelector.invoke(C36649t1.m149654b(iM150847o)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: y1 */
    public static final long[] m3953y1(long[] copyOfRange, int i11, int i12) {
        C35645f0.m144276p(copyOfRange, "$this$copyOfRange");
        return C36763y1.m150983h(C35407q.m143028k1(copyOfRange, i11, i12));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: y2 */
    public static final List<C35705p1> m3954y2(byte[] filterNot, InterfaceC39210l<? super C35705p1, Boolean> predicate) {
        C35645f0.m144276p(filterNot, "$this$filterNot");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM144736s = C35708q1.m144736s(filterNot);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(filterNot, i11);
            if (!predicate.invoke(C35705p1.m144691b(bM144735o)).booleanValue()) {
                arrayList.add(C35705p1.m144691b(bM144735o));
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: y3 */
    public static final <R> R m3955y3(long[] fold, R r11, InterfaceC39214p<? super R, ? super C36760x1, ? extends R> operation) {
        C35645f0.m144276p(fold, "$this$fold");
        C35645f0.m144276p(operation, "operation");
        int iM150989s = C36763y1.m150989s(fold);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            r11 = operation.invoke(r11, C36760x1.m150942b(C36763y1.m150988o(fold, i11)));
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: y4 */
    public static final <K> Map<K, List<C36760x1>> m3956y4(long[] groupBy, InterfaceC39210l<? super C36760x1, ? extends K> keySelector) {
        C35645f0.m144276p(groupBy, "$this$groupBy");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM150989s = C36763y1.m150989s(groupBy);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(groupBy, i11);
            K kInvoke = keySelector.invoke(C36760x1.m150942b(jM150988o));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(C36760x1.m150942b(jM150988o));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: y5 */
    public static final <R, C extends Collection<? super R>> C m3957y5(int[] mapIndexedTo, C destination, InterfaceC39214p<? super Integer, ? super C36649t1, ? extends R> transform) {
        C35645f0.m144276p(mapIndexedTo, "$this$mapIndexedTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM150848s = C36744u1.m150848s(mapIndexedTo);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM150848s) {
            destination.add(transform.invoke(Integer.valueOf(i12), C36649t1.m149654b(C36744u1.m150847o(mapIndexedTo, i11))));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow-U")
    @InterfaceC36755w
    /* renamed from: y6 */
    public static final byte m3958y6(@NotNull byte[] max) {
        C35645f0.m144276p(max, "$this$max");
        if (C35708q1.m144739w(max)) {
            throw new NoSuchElementException();
        }
        byte bM144735o = C35708q1.m144735o(max, 0);
        int iM142388ze = C35340a0.m142388ze(max);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte bM144735o2 = C35708q1.m144735o(max, i11);
                if (C35645f0.m144280t(bM144735o & 255, bM144735o2 & 255) < 0) {
                    bM144735o = bM144735o2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return bM144735o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: y7 */
    public static final C36649t1 m3959y7(@NotNull int[] minOrNull) {
        C35645f0.m144276p(minOrNull, "$this$minOrNull");
        if (C36744u1.m150851w(minOrNull)) {
            return null;
        }
        int iM150847o = C36744u1.m150847o(minOrNull, 0);
        int iM140849De = C35340a0.m140849De(minOrNull);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int iM150847o2 = C36744u1.m150847o(minOrNull, i11);
                if (Integer.compare(iM150847o ^ Integer.MIN_VALUE, iM150847o2 ^ Integer.MIN_VALUE) > 0) {
                    iM150847o = iM150847o2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return C36649t1.m149654b(iM150847o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: y8 */
    public static final C36649t1 m3960y8(int[] randomOrNull) {
        C35645f0.m144276p(randomOrNull, "$this$randomOrNull");
        return m3973z8(randomOrNull, Random.Default);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: y9 */
    public static final int[] m3961y9(int[] reversedArray) {
        C35645f0.m144276p(reversedArray, "$this$reversedArray");
        return C36744u1.m150842h(C35340a0.m140926Fr(reversedArray));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: ya */
    public static final List<C36760x1> m3962ya(@NotNull long[] slice, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(slice, "$this$slice");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(C36760x1.m150942b(C36763y1.m150988o(slice, it.next().intValue())));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: yb */
    public static final int m3963yb(int[] sum) {
        C35645f0.m144276p(sum, "$this$sum");
        return C36649t1.m149667j(C35340a0.m141958lw(sum));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: yc */
    public static final byte[] m3964yc(byte[] toByteArray) {
        C35645f0.m144276p(toByteArray, "$this$toByteArray");
        byte[] bArrCopyOf = Arrays.copyOf(toByteArray, toByteArray.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: z0 */
    public static final <V, M extends Map<? super C35705p1, ? super V>> M m3965z0(byte[] associateWithTo, M destination, InterfaceC39210l<? super C35705p1, ? extends V> valueSelector) {
        C35645f0.m144276p(associateWithTo, "$this$associateWithTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        int iM144736s = C35708q1.m144736s(associateWithTo);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(associateWithTo, i11);
            destination.put(C35705p1.m144691b(bM144735o), valueSelector.invoke(C35705p1.m144691b(bM144735o)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: z1 */
    public static final byte[] m3966z1(byte[] copyOfRange, int i11, int i12) {
        C35645f0.m144276p(copyOfRange, "$this$copyOfRange");
        return C35708q1.m144730h(C35407q.m143003f1(copyOfRange, i11, i12));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: z2 */
    public static final List<C36760x1> m3967z2(long[] filterNot, InterfaceC39210l<? super C36760x1, Boolean> predicate) {
        C35645f0.m144276p(filterNot, "$this$filterNot");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM150989s = C36763y1.m150989s(filterNot);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            long jM150988o = C36763y1.m150988o(filterNot, i11);
            if (!predicate.invoke(C36760x1.m150942b(jM150988o)).booleanValue()) {
                arrayList.add(C36760x1.m150942b(jM150988o));
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: z3 */
    public static final <R> R m3968z3(byte[] fold, R r11, InterfaceC39214p<? super R, ? super C35705p1, ? extends R> operation) {
        C35645f0.m144276p(fold, "$this$fold");
        C35645f0.m144276p(operation, "operation");
        int iM144736s = C35708q1.m144736s(fold);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            r11 = operation.invoke(r11, C35705p1.m144691b(C35708q1.m144735o(fold, i11)));
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: z4 */
    public static final <K, V> Map<K, List<V>> m3969z4(byte[] groupBy, InterfaceC39210l<? super C35705p1, ? extends K> keySelector, InterfaceC39210l<? super C35705p1, ? extends V> valueTransform) {
        C35645f0.m144276p(groupBy, "$this$groupBy");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM144736s = C35708q1.m144736s(groupBy);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            byte bM144735o = C35708q1.m144735o(groupBy, i11);
            K kInvoke = keySelector.invoke(C35705p1.m144691b(bM144735o));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(C35705p1.m144691b(bM144735o)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: z5 */
    public static final <R, C extends Collection<? super R>> C m3970z5(short[] mapIndexedTo, C destination, InterfaceC39214p<? super Integer, ? super C35467d2, ? extends R> transform) {
        C35645f0.m144276p(mapIndexedTo, "$this$mapIndexedTo");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int iM143637s = C35471e2.m143637s(mapIndexedTo);
        int i11 = 0;
        int i12 = 0;
        while (i11 < iM143637s) {
            destination.add(transform.invoke(Integer.valueOf(i12), C35467d2.m143588b(C35471e2.m143636o(mapIndexedTo, i11))));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow-U")
    @InterfaceC36755w
    /* renamed from: z6 */
    public static final int m3971z6(@NotNull int[] max) {
        C35645f0.m144276p(max, "$this$max");
        if (C36744u1.m150851w(max)) {
            throw new NoSuchElementException();
        }
        int iM150847o = C36744u1.m150847o(max, 0);
        int iM140849De = C35340a0.m140849De(max);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int iM150847o2 = C36744u1.m150847o(max, i11);
                if (Integer.compare(iM150847o ^ Integer.MIN_VALUE, iM150847o2 ^ Integer.MIN_VALUE) < 0) {
                    iM150847o = iM150847o2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return iM150847o;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: z7 */
    public static final C35705p1 m3972z7(@NotNull byte[] minOrNull) {
        C35645f0.m144276p(minOrNull, "$this$minOrNull");
        if (C35708q1.m144739w(minOrNull)) {
            return null;
        }
        byte bM144735o = C35708q1.m144735o(minOrNull, 0);
        int iM142388ze = C35340a0.m142388ze(minOrNull);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte bM144735o2 = C35708q1.m144735o(minOrNull, i11);
                if (C35645f0.m144280t(bM144735o & 255, bM144735o2 & 255) > 0) {
                    bM144735o = bM144735o2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return C35705p1.m144691b(bM144735o);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @Nullable
    /* renamed from: z8 */
    public static final C36649t1 m3973z8(@NotNull int[] randomOrNull, @NotNull Random random) {
        C35645f0.m144276p(randomOrNull, "$this$randomOrNull");
        C35645f0.m144276p(random, "random");
        if (C36744u1.m150851w(randomOrNull)) {
            return null;
        }
        return C36649t1.m149654b(C36744u1.m150847o(randomOrNull, random.nextInt(C36744u1.m150848s(randomOrNull))));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: z9 */
    public static final byte[] m3974z9(byte[] reversedArray) {
        C35645f0.m144276p(reversedArray, "$this$reversedArray");
        return C35708q1.m144730h(C35340a0.m140798Br(reversedArray));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: za */
    public static final List<C36649t1> m3975za(@NotNull int[] slice, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(slice, "$this$slice");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(C36649t1.m149654b(C36744u1.m150847o(slice, it.next().intValue())));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: zb */
    public static final int m3976zb(byte[] sum) {
        C35645f0.m144276p(sum, "$this$sum");
        int iM149667j = C36649t1.m149667j(0);
        int iM144736s = C35708q1.m144736s(sum);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            iM149667j = C36649t1.m149667j(iM149667j + C36649t1.m149667j(C35708q1.m144735o(sum, i11) & 255));
        }
        return iM149667j;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: zc */
    public static final int[] m3977zc(int[] toIntArray) {
        C35645f0.m144276p(toIntArray, "$this$toIntArray");
        int[] iArrCopyOf = Arrays.copyOf(toIntArray, toIntArray.length);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    /* renamed from: Sc */
    public static final Iterator m3524Sc(byte[] bArr) {
        return C35708q1.m144740x(bArr);
    }

    /* renamed from: Tc */
    public static final Iterator m3537Tc(long[] jArr) {
        return C36763y1.m150993x(jArr);
    }

    /* renamed from: Uc */
    public static final Iterator m3550Uc(int[] iArr) {
        return C36744u1.m150852x(iArr);
    }

    /* renamed from: Vc */
    public static final Iterator m3563Vc(short[] sArr) {
        return C35471e2.m143641x(sArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: X3 */
    public static /* synthetic */ void m3582X3(int[] iArr) {
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: Z3 */
    public static /* synthetic */ void m3610Z3(byte[] bArr) {
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: b4 */
    public static /* synthetic */ void m3638b4(long[] jArr) {
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: d4 */
    public static /* synthetic */ void m3666d4(short[] sArr) {
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: f4 */
    public static /* synthetic */ void m3694f4(int[] iArr) {
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: h4 */
    public static /* synthetic */ void m3722h4(byte[] bArr) {
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: j4 */
    public static /* synthetic */ void m3750j4(long[] jArr) {
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: l4 */
    public static /* synthetic */ void m3778l4(short[] sArr) {
    }
}
