package kotlin.collections;

import j50.InterfaceC35063f;
import j50.InterfaceC35066i;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36586s0;
import kotlin.InterfaceC36762y0;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\n_ArraysJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,3051:1\n14151#2,14:3052\n14181#2,14:3066\n14211#2,14:3080\n14241#2,14:3094\n14271#2,14:3108\n14301#2,14:3122\n14331#2,14:3136\n14361#2,14:3150\n14391#2,14:3164\n17123#2,14:3178\n17153#2,14:3192\n17183#2,14:3206\n17213#2,14:3220\n17243#2,14:3234\n17273#2,14:3248\n17303#2,14:3262\n17333#2,14:3276\n17363#2,14:3290\n*S KotlinDebug\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt\n*L\n2443#1:3052,14\n2450#1:3066,14\n2457#1:3080,14\n2464#1:3094,14\n2471#1:3108,14\n2478#1:3122,14\n2485#1:3136,14\n2492#1:3150,14\n2499#1:3164,14\n2641#1:3178,14\n2648#1:3192,14\n2655#1:3206,14\n2662#1:3220,14\n2669#1:3234,14\n2676#1:3248,14\n2683#1:3262,14\n2690#1:3276,14\n2697#1:3290,14\n*E\n"})
/* renamed from: kotlin.collections.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35407q extends C35404p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.q$a */
    public static final class a extends AbstractC35368d<Byte> implements RandomAccess {

        /* renamed from: a */
        public final /* synthetic */ byte[] f133450a;

        public a(byte[] bArr) {
            this.f133450a = bArr;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Byte) {
                return m143120d(((Number) obj).byteValue());
            }
            return false;
        }

        /* renamed from: d */
        public boolean m143120d(byte b11) {
            return C35340a0.m142253v8(this.f133450a, b11);
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return this.f133450a.length;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Byte get(int i11) {
            return Byte.valueOf(this.f133450a[i11]);
        }

        /* renamed from: i */
        public int m143122i(byte b11) {
            return C35340a0.m141138Mf(this.f133450a, b11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Byte) {
                return m143122i(((Number) obj).byteValue());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f133450a.length == 0;
        }

        /* renamed from: k */
        public int m143123k(byte b11) {
            return C35340a0.m141268Qh(this.f133450a, b11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Byte) {
                return m143123k(((Number) obj).byteValue());
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.q$b */
    public static final class b extends AbstractC35368d<Short> implements RandomAccess {

        /* renamed from: a */
        public final /* synthetic */ short[] f133451a;

        public b(short[] sArr) {
            this.f133451a = sArr;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Short) {
                return m143124d(((Number) obj).shortValue());
            }
            return false;
        }

        /* renamed from: d */
        public boolean m143124d(short s11) {
            return C35340a0.m140810C8(this.f133451a, s11);
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return this.f133451a.length;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Short get(int i11) {
            return Short.valueOf(this.f133451a[i11]);
        }

        /* renamed from: i */
        public int m143126i(short s11) {
            return C35340a0.m141362Tf(this.f133451a, s11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Short) {
                return m143126i(((Number) obj).shortValue());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f133451a.length == 0;
        }

        /* renamed from: k */
        public int m143127k(short s11) {
            return C35340a0.m141496Xh(this.f133451a, s11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Short) {
                return m143127k(((Number) obj).shortValue());
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.q$c */
    public static final class c extends AbstractC35368d<Integer> implements RandomAccess {

        /* renamed from: a */
        public final /* synthetic */ int[] f133452a;

        public c(int[] iArr) {
            this.f133452a = iArr;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Integer) {
                return m143128d(((Number) obj).intValue());
            }
            return false;
        }

        /* renamed from: d */
        public boolean m143128d(int i11) {
            return C35340a0.m142381z8(this.f133452a, i11);
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return this.f133452a.length;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Integer get(int i11) {
            return Integer.valueOf(this.f133452a[i11]);
        }

        /* renamed from: i */
        public int m143130i(int i11) {
            return C35340a0.m141266Qf(this.f133452a, i11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return m143130i(((Number) obj).intValue());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f133452a.length == 0;
        }

        /* renamed from: k */
        public int m143131k(int i11) {
            return C35340a0.m141397Uh(this.f133452a, i11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return m143131k(((Number) obj).intValue());
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.q$d */
    public static final class d extends AbstractC35368d<Long> implements RandomAccess {

        /* renamed from: a */
        public final /* synthetic */ long[] f133453a;

        public d(long[] jArr) {
            this.f133453a = jArr;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Long) {
                return m143132d(((Number) obj).longValue());
            }
            return false;
        }

        /* renamed from: d */
        public boolean m143132d(long j11) {
            return C35340a0.m140746A8(this.f133453a, j11);
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return this.f133453a.length;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Long get(int i11) {
            return Long.valueOf(this.f133453a[i11]);
        }

        /* renamed from: i */
        public int m143134i(long j11) {
            return C35340a0.m141298Rf(this.f133453a, j11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Long) {
                return m143134i(((Number) obj).longValue());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f133453a.length == 0;
        }

        /* renamed from: k */
        public int m143135k(long j11) {
            return C35340a0.m141430Vh(this.f133453a, j11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Long) {
                return m143135k(((Number) obj).longValue());
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\n_ArraysJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt$asList$5\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,3051:1\n12687#2,2:3052\n1742#2,6:3054\n1850#2,6:3060\n*S KotlinDebug\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt$asList$5\n*L\n199#1:3052,2\n201#1:3054,6\n202#1:3060,6\n*E\n"})
    /* renamed from: kotlin.collections.q$e */
    public static final class e extends AbstractC35368d<Float> implements RandomAccess {

        /* renamed from: a */
        public final /* synthetic */ float[] f133454a;

        public e(float[] fArr) {
            this.f133454a = fArr;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Float) {
                return m143136d(((Number) obj).floatValue());
            }
            return false;
        }

        /* renamed from: d */
        public boolean m143136d(float f11) {
            for (float f12 : this.f133454a) {
                if (Float.floatToIntBits(f12) == Float.floatToIntBits(f11)) {
                    return true;
                }
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return this.f133454a.length;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Float get(int i11) {
            return Float.valueOf(this.f133454a[i11]);
        }

        /* renamed from: i */
        public int m143138i(float f11) {
            float[] fArr = this.f133454a;
            int length = fArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (Float.floatToIntBits(fArr[i11]) == Float.floatToIntBits(f11)) {
                    return i11;
                }
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Float) {
                return m143138i(((Number) obj).floatValue());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f133454a.length == 0;
        }

        /* renamed from: k */
        public int m143139k(float f11) {
            float[] fArr = this.f133454a;
            int length = fArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i11 = length - 1;
                    if (Float.floatToIntBits(fArr[length]) == Float.floatToIntBits(f11)) {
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

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Float) {
                return m143139k(((Number) obj).floatValue());
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\n_ArraysJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt$asList$6\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,3051:1\n12697#2,2:3052\n1754#2,6:3054\n1862#2,6:3060\n*S KotlinDebug\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt$asList$6\n*L\n213#1:3052,2\n215#1:3054,6\n216#1:3060,6\n*E\n"})
    /* renamed from: kotlin.collections.q$f */
    public static final class f extends AbstractC35368d<Double> implements RandomAccess {

        /* renamed from: a */
        public final /* synthetic */ double[] f133455a;

        public f(double[] dArr) {
            this.f133455a = dArr;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Double) {
                return m143140d(((Number) obj).doubleValue());
            }
            return false;
        }

        /* renamed from: d */
        public boolean m143140d(double d11) {
            for (double d12 : this.f133455a) {
                if (Double.doubleToLongBits(d12) == Double.doubleToLongBits(d11)) {
                    return true;
                }
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return this.f133455a.length;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Double get(int i11) {
            return Double.valueOf(this.f133455a[i11]);
        }

        /* renamed from: i */
        public int m143142i(double d11) {
            double[] dArr = this.f133455a;
            int length = dArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (Double.doubleToLongBits(dArr[i11]) == Double.doubleToLongBits(d11)) {
                    return i11;
                }
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Double) {
                return m143142i(((Number) obj).doubleValue());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f133455a.length == 0;
        }

        /* renamed from: k */
        public int m143143k(double d11) {
            double[] dArr = this.f133455a;
            int length = dArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i11 = length - 1;
                    if (Double.doubleToLongBits(dArr[length]) == Double.doubleToLongBits(d11)) {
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

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Double) {
                return m143143k(((Number) obj).doubleValue());
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.q$g */
    public static final class g extends AbstractC35368d<Boolean> implements RandomAccess {

        /* renamed from: a */
        public final /* synthetic */ boolean[] f133456a;

        public g(boolean[] zArr) {
            this.f133456a = zArr;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Boolean) {
                return m143144d(((Boolean) obj).booleanValue());
            }
            return false;
        }

        /* renamed from: d */
        public boolean m143144d(boolean z11) {
            return C35340a0.m140842D8(this.f133456a, z11);
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return this.f133456a.length;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean get(int i11) {
            return Boolean.valueOf(this.f133456a[i11]);
        }

        /* renamed from: i */
        public int m143146i(boolean z11) {
            return C35340a0.m141395Uf(this.f133456a, z11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Boolean) {
                return m143146i(((Boolean) obj).booleanValue());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f133456a.length == 0;
        }

        /* renamed from: k */
        public int m143147k(boolean z11) {
            return C35340a0.m141529Yh(this.f133456a, z11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Boolean) {
                return m143147k(((Boolean) obj).booleanValue());
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.q$h */
    public static final class h extends AbstractC35368d<Character> implements RandomAccess {

        /* renamed from: a */
        public final /* synthetic */ char[] f133457a;

        public h(char[] cArr) {
            this.f133457a = cArr;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Character) {
                return m143148d(((Character) obj).charValue());
            }
            return false;
        }

        /* renamed from: d */
        public boolean m143148d(char c11) {
            return C35340a0.m142285w8(this.f133457a, c11);
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return this.f133457a.length;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Character get(int i11) {
            return Character.valueOf(this.f133457a[i11]);
        }

        /* renamed from: i */
        public int m143150i(char c11) {
            return C35340a0.m141170Nf(this.f133457a, c11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Character) {
                return m143150i(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f133457a.length == 0;
        }

        /* renamed from: k */
        public int m143151k(char c11) {
            return C35340a0.m141300Rh(this.f133457a, c11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Character) {
                return m143151k(((Character) obj).charValue());
            }
            return -1;
        }
    }

    /* renamed from: A */
    public static final int m142827A(@NotNull int[] iArr, int i11, int i12, int i13) {
        C35645f0.m144276p(iArr, "<this>");
        return Arrays.binarySearch(iArr, i12, i13, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: A0 */
    public static long[] m142828A0(@NotNull long[] jArr, @NotNull long[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        System.arraycopy(jArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: A1 */
    public static final float m142829A1(float[] fArr, int i11) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr[i11];
    }

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: A2 */
    public static final /* synthetic */ Object m142830A2(Object[] objArr, Comparator comparator) {
        C35645f0.m144276p(objArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m142171sl(objArr, comparator);
    }

    @NotNull
    /* renamed from: A3 */
    public static short[] m142831A3(@NotNull short[] sArr, short s11) {
        C35645f0.m144276p(sArr, "<this>");
        int length = sArr.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, length + 1);
        sArrCopyOf[length] = s11;
        C35645f0.m144273m(sArrCopyOf);
        return sArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: A4 */
    public static final BigInteger m142832A4(short[] sArr, InterfaceC39210l<? super Short, ? extends BigInteger> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        for (short s11 : sArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(Short.valueOf(s11)));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    /* renamed from: B */
    public static final int m142833B(@NotNull long[] jArr, long j11, int i11, int i12) {
        C35645f0.m144276p(jArr, "<this>");
        return Arrays.binarySearch(jArr, i11, i12, j11);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: B0 */
    public static <T> T[] m142834B0(@NotNull T[] tArr, @NotNull T[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        System.arraycopy(tArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: B1 */
    public static final int m142835B1(int[] iArr, int i11) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr[i11];
    }

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: B2 */
    public static final /* synthetic */ Short m142836B2(short[] sArr, Comparator comparator) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m142203tl(sArr, comparator);
    }

    @NotNull
    /* renamed from: B3 */
    public static short[] m142837B3(@NotNull short[] sArr, @NotNull short[] elements) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = sArr.length;
        int length2 = elements.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, length + length2);
        System.arraycopy(elements, 0, sArrCopyOf, length, length2);
        C35645f0.m144273m(sArrCopyOf);
        return sArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: B4 */
    public static final BigInteger m142838B4(boolean[] zArr, InterfaceC39210l<? super Boolean, ? extends BigInteger> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        for (boolean z11 : zArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(Boolean.valueOf(z11)));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    /* renamed from: C */
    public static final <T> int m142839C(@NotNull T[] tArr, T t11, int i11, int i12) {
        C35645f0.m144276p(tArr, "<this>");
        return Arrays.binarySearch(tArr, i11, i12, t11);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: C0 */
    public static short[] m142840C0(@NotNull short[] sArr, @NotNull short[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        System.arraycopy(sArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: C1 */
    public static final long m142841C1(long[] jArr, int i11) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr[i11];
    }

    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: C2 */
    public static final /* synthetic */ Byte m142842C2(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return C35340a0.m142077pn(bArr);
    }

    @NotNull
    /* renamed from: C3 */
    public static final boolean[] m142843C3(@NotNull boolean[] zArr, @NotNull Collection<Boolean> elements) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = zArr.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, elements.size() + length);
        Iterator<Boolean> it = elements.iterator();
        while (it.hasNext()) {
            zArrCopyOf[length] = it.next().booleanValue();
            length++;
        }
        C35645f0.m144273m(zArrCopyOf);
        return zArrCopyOf;
    }

    @NotNull
    /* renamed from: C4 */
    public static final SortedSet<Byte> m142844C4(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return (SortedSet) C35340a0.m142216ty(bArr, new TreeSet());
    }

    /* renamed from: D */
    public static final <T> int m142845D(@NotNull T[] tArr, T t11, @NotNull Comparator<? super T> comparator, int i11, int i12) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return Arrays.binarySearch(tArr, i11, i12, t11, comparator);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: D0 */
    public static final boolean[] m142846D0(@NotNull boolean[] zArr, @NotNull boolean[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        System.arraycopy(zArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: D1 */
    public static final <T> T m142847D1(T[] tArr, int i11) {
        C35645f0.m144276p(tArr, "<this>");
        return tArr[i11];
    }

    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: D2 */
    public static final /* synthetic */ Character m142848D2(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return C35340a0.m142109qn(cArr);
    }

    @NotNull
    /* renamed from: D3 */
    public static final boolean[] m142849D3(@NotNull boolean[] zArr, boolean z11) {
        C35645f0.m144276p(zArr, "<this>");
        int length = zArr.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
        zArrCopyOf[length] = z11;
        C35645f0.m144273m(zArrCopyOf);
        return zArrCopyOf;
    }

    @NotNull
    /* renamed from: D4 */
    public static final SortedSet<Character> m142850D4(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return (SortedSet) C35340a0.m142248uy(cArr, new TreeSet());
    }

    /* renamed from: E */
    public static final int m142851E(@NotNull short[] sArr, short s11, int i11, int i12) {
        C35645f0.m144276p(sArr, "<this>");
        return Arrays.binarySearch(sArr, i11, i12, s11);
    }

    /* renamed from: E0 */
    public static /* synthetic */ byte[] m142852E0(byte[] bArr, byte[] bArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = bArr.length;
        }
        return m143091v0(bArr, bArr2, i11, i12, i13);
    }

    @InterfaceC35063f
    /* renamed from: E1 */
    public static final short m142853E1(short[] sArr, int i11) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr[i11];
    }

    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: E2 */
    public static final /* synthetic */ Comparable m142854E2(Comparable[] comparableArr) {
        C35645f0.m144276p(comparableArr, "<this>");
        return C35340a0.m142141rn(comparableArr);
    }

    @NotNull
    /* renamed from: E3 */
    public static boolean[] m142855E3(@NotNull boolean[] zArr, @NotNull boolean[] elements) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = zArr.length;
        int length2 = elements.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + length2);
        System.arraycopy(elements, 0, zArrCopyOf, length, length2);
        C35645f0.m144273m(zArrCopyOf);
        return zArrCopyOf;
    }

    @NotNull
    /* renamed from: E4 */
    public static final SortedSet<Double> m142856E4(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return (SortedSet) C35340a0.m142280vy(dArr, new TreeSet());
    }

    /* renamed from: F */
    public static /* synthetic */ int m142857F(byte[] bArr, byte b11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = bArr.length;
        }
        return m143096w(bArr, b11, i11, i12);
    }

    /* renamed from: F0 */
    public static /* synthetic */ char[] m142858F0(char[] cArr, char[] cArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = cArr.length;
        }
        return m143097w0(cArr, cArr2, i11, i12, i13);
    }

    @InterfaceC35063f
    /* renamed from: F1 */
    public static final boolean m142859F1(boolean[] zArr, int i11) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr[i11];
    }

    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: F2 */
    public static final /* synthetic */ Double m142860F2(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return C35340a0.m142173sn(dArr);
    }

    @InterfaceC35063f
    /* renamed from: F3 */
    public static final <T> T[] m142861F3(T[] tArr, T t11) {
        C35645f0.m144276p(tArr, "<this>");
        return (T[]) m143100w3(tArr, t11);
    }

    @NotNull
    /* renamed from: F4 */
    public static final SortedSet<Float> m142862F4(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return (SortedSet) C35340a0.m142312wy(fArr, new TreeSet());
    }

    /* renamed from: G */
    public static /* synthetic */ int m142863G(char[] cArr, char c11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = cArr.length;
        }
        return m143102x(cArr, c11, i11, i12);
    }

    /* renamed from: G0 */
    public static /* synthetic */ double[] m142864G0(double[] dArr, double[] dArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = dArr.length;
        }
        return m143103x0(dArr, dArr2, i11, i12, i13);
    }

    /* renamed from: G1 */
    public static void m142865G1(@NotNull byte[] bArr, byte b11, int i11, int i12) {
        C35645f0.m144276p(bArr, "<this>");
        Arrays.fill(bArr, i11, i12, b11);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: G2 */
    public static final /* synthetic */ Double m142866G2(Double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return C35340a0.m142205tn(dArr);
    }

    /* renamed from: G3 */
    public static final void m142867G3(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length > 1) {
            Arrays.sort(bArr);
        }
    }

    @NotNull
    /* renamed from: G4 */
    public static final SortedSet<Integer> m142868G4(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return (SortedSet) C35340a0.m142344xy(iArr, new TreeSet());
    }

    /* renamed from: H */
    public static /* synthetic */ int m142869H(double[] dArr, double d11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = dArr.length;
        }
        return m143108y(dArr, d11, i11, i12);
    }

    /* renamed from: H0 */
    public static /* synthetic */ float[] m142870H0(float[] fArr, float[] fArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = fArr.length;
        }
        return m143109y0(fArr, fArr2, i11, i12, i13);
    }

    /* renamed from: H1 */
    public static void m142871H1(@NotNull char[] cArr, char c11, int i11, int i12) {
        C35645f0.m144276p(cArr, "<this>");
        Arrays.fill(cArr, i11, i12, c11);
    }

    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: H2 */
    public static final /* synthetic */ Float m142872H2(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return C35340a0.m142237un(fArr);
    }

    /* renamed from: H3 */
    public static final void m142873H3(@NotNull byte[] bArr, int i11, int i12) {
        C35645f0.m144276p(bArr, "<this>");
        Arrays.sort(bArr, i11, i12);
    }

    @NotNull
    /* renamed from: H4 */
    public static final SortedSet<Long> m142874H4(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return (SortedSet) C35340a0.m142376yy(jArr, new TreeSet());
    }

    /* renamed from: I */
    public static /* synthetic */ int m142875I(float[] fArr, float f11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = fArr.length;
        }
        return m143114z(fArr, f11, i11, i12);
    }

    /* renamed from: I0 */
    public static /* synthetic */ int[] m142876I0(int[] iArr, int[] iArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = iArr.length;
        }
        return m143115z0(iArr, iArr2, i11, i12, i13);
    }

    /* renamed from: I1 */
    public static final void m142877I1(@NotNull double[] dArr, double d11, int i11, int i12) {
        C35645f0.m144276p(dArr, "<this>");
        Arrays.fill(dArr, i11, i12, d11);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: I2 */
    public static final /* synthetic */ Float m142878I2(Float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return C35340a0.m142269vn(fArr);
    }

    /* renamed from: I3 */
    public static final void m142879I3(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length > 1) {
            Arrays.sort(cArr);
        }
    }

    @NotNull
    /* renamed from: I4 */
    public static final <T extends Comparable<? super T>> SortedSet<T> m142880I4(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return (SortedSet) C35340a0.m142408zy(tArr, new TreeSet());
    }

    /* renamed from: J */
    public static /* synthetic */ int m142881J(int[] iArr, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i12 = 0;
        }
        if ((i14 & 4) != 0) {
            i13 = iArr.length;
        }
        return m142827A(iArr, i11, i12, i13);
    }

    /* renamed from: J0 */
    public static /* synthetic */ long[] m142882J0(long[] jArr, long[] jArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = jArr.length;
        }
        return m142828A0(jArr, jArr2, i11, i12, i13);
    }

    /* renamed from: J1 */
    public static final void m142883J1(@NotNull float[] fArr, float f11, int i11, int i12) {
        C35645f0.m144276p(fArr, "<this>");
        Arrays.fill(fArr, i11, i12, f11);
    }

    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: J2 */
    public static final /* synthetic */ Integer m142884J2(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return C35340a0.m142301wn(iArr);
    }

    /* renamed from: J3 */
    public static final void m142885J3(@NotNull char[] cArr, int i11, int i12) {
        C35645f0.m144276p(cArr, "<this>");
        Arrays.sort(cArr, i11, i12);
    }

    @NotNull
    /* renamed from: J4 */
    public static final <T> SortedSet<T> m142886J4(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return (SortedSet) C35340a0.m142408zy(tArr, new TreeSet(comparator));
    }

    /* renamed from: K */
    public static /* synthetic */ int m142887K(long[] jArr, long j11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = jArr.length;
        }
        return m142833B(jArr, j11, i11, i12);
    }

    /* renamed from: K0 */
    public static /* synthetic */ Object[] m142888K0(Object[] objArr, Object[] objArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = objArr.length;
        }
        return m142834B0(objArr, objArr2, i11, i12, i13);
    }

    /* renamed from: K1 */
    public static void m142889K1(@NotNull int[] iArr, int i11, int i12, int i13) {
        C35645f0.m144276p(iArr, "<this>");
        Arrays.fill(iArr, i12, i13, i11);
    }

    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: K2 */
    public static final /* synthetic */ Long m142890K2(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return C35340a0.m142333xn(jArr);
    }

    /* renamed from: K3 */
    public static final void m142891K3(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length > 1) {
            Arrays.sort(dArr);
        }
    }

    @NotNull
    /* renamed from: K4 */
    public static final SortedSet<Short> m142892K4(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return (SortedSet) C35340a0.m140773Ay(sArr, new TreeSet());
    }

    /* renamed from: L */
    public static /* synthetic */ int m142893L(Object[] objArr, Object obj, int i11, int i12, int i13, Object obj2) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = objArr.length;
        }
        return m142839C(objArr, obj, i11, i12);
    }

    /* renamed from: L0 */
    public static /* synthetic */ short[] m142894L0(short[] sArr, short[] sArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = sArr.length;
        }
        return m142840C0(sArr, sArr2, i11, i12, i13);
    }

    /* renamed from: L1 */
    public static void m142895L1(@NotNull long[] jArr, long j11, int i11, int i12) {
        C35645f0.m144276p(jArr, "<this>");
        Arrays.fill(jArr, i11, i12, j11);
    }

    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: L2 */
    public static final /* synthetic */ Short m142896L2(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return C35340a0.m142365yn(sArr);
    }

    /* renamed from: L3 */
    public static final void m142897L3(@NotNull double[] dArr, int i11, int i12) {
        C35645f0.m144276p(dArr, "<this>");
        Arrays.sort(dArr, i11, i12);
    }

    @NotNull
    /* renamed from: L4 */
    public static final SortedSet<Boolean> m142898L4(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return (SortedSet) C35340a0.m140805By(zArr, new TreeSet());
    }

    /* renamed from: M */
    public static /* synthetic */ int m142899M(Object[] objArr, Object obj, Comparator comparator, int i11, int i12, int i13, Object obj2) {
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = objArr.length;
        }
        return m142845D(objArr, obj, comparator, i11, i12);
    }

    /* renamed from: M0 */
    public static /* synthetic */ boolean[] m142900M0(boolean[] zArr, boolean[] zArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = zArr.length;
        }
        return m142846D0(zArr, zArr2, i11, i12, i13);
    }

    /* renamed from: M1 */
    public static <T> void m142901M1(@NotNull T[] tArr, T t11, int i11, int i12) {
        C35645f0.m144276p(tArr, "<this>");
        Arrays.fill(tArr, i11, i12, t11);
    }

    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: M2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Boolean m142902M2(boolean[] zArr, InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            return null;
        }
        boolean z11 = zArr[0];
        int iM140977He = C35340a0.m140977He(zArr);
        if (iM140977He == 0) {
            return Boolean.valueOf(z11);
        }
        R rInvoke = selector.invoke(Boolean.valueOf(z11));
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                boolean z12 = zArr[i11];
                R rInvoke2 = selector.invoke(Boolean.valueOf(z12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    z11 = z12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return Boolean.valueOf(z11);
    }

    /* renamed from: M3 */
    public static final void m142903M3(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length > 1) {
            Arrays.sort(fArr);
        }
    }

    @NotNull
    /* renamed from: M4 */
    public static final Boolean[] m142904M4(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        Boolean[] boolArr = new Boolean[zArr.length];
        int length = zArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            boolArr[i11] = Boolean.valueOf(zArr[i11]);
        }
        return boolArr;
    }

    /* renamed from: N */
    public static /* synthetic */ int m142905N(short[] sArr, short s11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = sArr.length;
        }
        return m142851E(sArr, s11, i11, i12);
    }

    @InterfaceC35063f
    /* renamed from: N0 */
    public static final byte[] m142906N0(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* renamed from: N1 */
    public static void m142907N1(@NotNull short[] sArr, short s11, int i11, int i12) {
        C35645f0.m144276p(sArr, "<this>");
        Arrays.fill(sArr, i11, i12, s11);
    }

    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: N2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Byte m142908N2(byte[] bArr, InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b11 = bArr[0];
        int iM142388ze = C35340a0.m142388ze(bArr);
        if (iM142388ze == 0) {
            return Byte.valueOf(b11);
        }
        R rInvoke = selector.invoke(Byte.valueOf(b11));
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte b12 = bArr[i11];
                R rInvoke2 = selector.invoke(Byte.valueOf(b12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    b11 = b12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Byte.valueOf(b11);
    }

    /* renamed from: N3 */
    public static void m142909N3(@NotNull float[] fArr, int i11, int i12) {
        C35645f0.m144276p(fArr, "<this>");
        Arrays.sort(fArr, i11, i12);
    }

    @NotNull
    /* renamed from: N4 */
    public static final Byte[] m142910N4(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        Byte[] bArr2 = new Byte[bArr.length];
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            bArr2[i11] = Byte.valueOf(bArr[i11]);
        }
        return bArr2;
    }

    @InterfaceC38925j(name = "contentDeepEqualsInline")
    @InterfaceC35066i
    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: O */
    public static final <T> boolean m142911O(T[] tArr, T[] other) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(other, "other");
        return C35404p.m142816g(tArr, other);
    }

    @InterfaceC35063f
    /* renamed from: O0 */
    public static final byte[] m142912O0(byte[] bArr, int i11) {
        C35645f0.m144276p(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* renamed from: O1 */
    public static final void m142913O1(@NotNull boolean[] zArr, boolean z11, int i11, int i12) {
        C35645f0.m144276p(zArr, "<this>");
        Arrays.fill(zArr, i11, i12, z11);
    }

    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: O2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Character m142914O2(char[] cArr, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            return null;
        }
        char c11 = cArr[0];
        int iM140753Ae = C35340a0.m140753Ae(cArr);
        if (iM140753Ae == 0) {
            return Character.valueOf(c11);
        }
        R rInvoke = selector.invoke(Character.valueOf(c11));
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                char c12 = cArr[i11];
                R rInvoke2 = selector.invoke(Character.valueOf(c12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    c11 = c12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(c11);
    }

    /* renamed from: O3 */
    public static final void m142915O3(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length > 1) {
            Arrays.sort(iArr);
        }
    }

    @NotNull
    /* renamed from: O4 */
    public static final Character[] m142916O4(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        Character[] chArr = new Character[cArr.length];
        int length = cArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            chArr[i11] = Character.valueOf(cArr[i11]);
        }
        return chArr;
    }

    @InterfaceC35063f
    /* renamed from: P0 */
    public static final char[] m142918P0(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        C35645f0.m144275o(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }

    /* renamed from: P1 */
    public static /* synthetic */ void m142919P1(byte[] bArr, byte b11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = bArr.length;
        }
        m142865G1(bArr, b11, i11, i12);
    }

    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: P2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Double m142920P2(double[] dArr, InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double d11 = dArr[0];
        int iM140785Be = C35340a0.m140785Be(dArr);
        if (iM140785Be == 0) {
            return Double.valueOf(d11);
        }
        R rInvoke = selector.invoke(Double.valueOf(d11));
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                double d12 = dArr[i11];
                R rInvoke2 = selector.invoke(Double.valueOf(d12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    d11 = d12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(d11);
    }

    /* renamed from: P3 */
    public static void m142921P3(@NotNull int[] iArr, int i11, int i12) {
        C35645f0.m144276p(iArr, "<this>");
        Arrays.sort(iArr, i11, i12);
    }

    @NotNull
    /* renamed from: P4 */
    public static final Double[] m142922P4(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        Double[] dArr2 = new Double[dArr.length];
        int length = dArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            dArr2[i11] = Double.valueOf(dArr[i11]);
        }
        return dArr2;
    }

    @InterfaceC38925j(name = "contentDeepHashCodeInline")
    @InterfaceC35066i
    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: Q */
    public static final <T> int m142923Q(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return C35401o.m142794b(tArr);
    }

    @InterfaceC35063f
    /* renamed from: Q0 */
    public static final char[] m142924Q0(char[] cArr, int i11) {
        C35645f0.m144276p(cArr, "<this>");
        char[] cArrCopyOf = Arrays.copyOf(cArr, i11);
        C35645f0.m144275o(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }

    /* renamed from: Q1 */
    public static /* synthetic */ void m142925Q1(char[] cArr, char c11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = cArr.length;
        }
        m142871H1(cArr, c11, i11, i12);
    }

    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: Q2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Float m142926Q2(float[] fArr, InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float f11 = fArr[0];
        int iM140817Ce = C35340a0.m140817Ce(fArr);
        if (iM140817Ce == 0) {
            return Float.valueOf(f11);
        }
        R rInvoke = selector.invoke(Float.valueOf(f11));
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                float f12 = fArr[i11];
                R rInvoke2 = selector.invoke(Float.valueOf(f12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    f11 = f12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(f11);
    }

    /* renamed from: Q3 */
    public static final void m142927Q3(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length > 1) {
            Arrays.sort(jArr);
        }
    }

    @NotNull
    /* renamed from: Q4 */
    public static final Float[] m142928Q4(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        Float[] fArr2 = new Float[fArr.length];
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            fArr2[i11] = Float.valueOf(fArr[i11]);
        }
        return fArr2;
    }

    @InterfaceC35063f
    /* renamed from: R0 */
    public static final double[] m142930R0(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        C35645f0.m144275o(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    /* renamed from: R1 */
    public static /* synthetic */ void m142931R1(double[] dArr, double d11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = dArr.length;
        }
        m142877I1(dArr, d11, i11, i12);
    }

    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: R2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Integer m142932R2(int[] iArr, InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i11 = iArr[0];
        int iM140849De = C35340a0.m140849De(iArr);
        if (iM140849De == 0) {
            return Integer.valueOf(i11);
        }
        R rInvoke = selector.invoke(Integer.valueOf(i11));
        int i12 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int i13 = iArr[i12];
                R rInvoke2 = selector.invoke(Integer.valueOf(i13));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    i11 = i13;
                    rInvoke = rInvoke2;
                }
                if (i12 == iM140849De) {
                    break;
                }
                i12++;
            }
        }
        return Integer.valueOf(i11);
    }

    /* renamed from: R3 */
    public static void m142933R3(@NotNull long[] jArr, int i11, int i12) {
        C35645f0.m144276p(jArr, "<this>");
        Arrays.sort(jArr, i11, i12);
    }

    @NotNull
    /* renamed from: R4 */
    public static final Integer[] m142934R4(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        Integer[] numArr = new Integer[iArr.length];
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            numArr[i11] = Integer.valueOf(iArr[i11]);
        }
        return numArr;
    }

    @InterfaceC38925j(name = "contentDeepToStringInline")
    @InterfaceC35066i
    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: S */
    public static final <T> String m142935S(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return C35404p.m142817h(tArr);
    }

    @InterfaceC35063f
    /* renamed from: S0 */
    public static final double[] m142936S0(double[] dArr, int i11) {
        C35645f0.m144276p(dArr, "<this>");
        double[] dArrCopyOf = Arrays.copyOf(dArr, i11);
        C35645f0.m144275o(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    /* renamed from: S1 */
    public static /* synthetic */ void m142937S1(float[] fArr, float f11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = fArr.length;
        }
        m142883J1(fArr, f11, i11, i12);
    }

    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: S2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Long m142938S2(long[] jArr, InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j11 = jArr[0];
        int iM140881Ee = C35340a0.m140881Ee(jArr);
        if (iM140881Ee == 0) {
            return Long.valueOf(j11);
        }
        R rInvoke = selector.invoke(Long.valueOf(j11));
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long j12 = jArr[i11];
                R rInvoke2 = selector.invoke(Long.valueOf(j12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    j11 = j12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Long.valueOf(j11);
    }

    @InterfaceC35063f
    /* renamed from: S3 */
    public static final <T extends Comparable<? super T>> void m142939S3(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        m142951U3(tArr);
    }

    @NotNull
    /* renamed from: S4 */
    public static final Long[] m142940S4(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        Long[] lArr = new Long[jArr.length];
        int length = jArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            lArr[i11] = Long.valueOf(jArr[i11]);
        }
        return lArr;
    }

    @InterfaceC35063f
    /* renamed from: T0 */
    public static final float[] m142942T0(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        C35645f0.m144275o(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    /* renamed from: T1 */
    public static /* synthetic */ void m142943T1(int[] iArr, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i12 = 0;
        }
        if ((i14 & 4) != 0) {
            i13 = iArr.length;
        }
        m142889K1(iArr, i11, i12, i13);
    }

    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: T2 */
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T m142944T2(T[] tArr, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            return null;
        }
        T t11 = tArr[0];
        int iM140913Fe = C35340a0.m140913Fe(tArr);
        if (iM140913Fe != 0) {
            R rInvoke = selector.invoke(t11);
            int i11 = 1;
            if (1 <= iM140913Fe) {
                while (true) {
                    T t12 = tArr[i11];
                    R rInvoke2 = selector.invoke(t12);
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        t11 = t12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140913Fe) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: T3 */
    public static final <T extends Comparable<? super T>> void m142945T3(@NotNull T[] tArr, int i11, int i12) {
        C35645f0.m144276p(tArr, "<this>");
        Arrays.sort(tArr, i11, i12);
    }

    @NotNull
    /* renamed from: T4 */
    public static final Short[] m142946T4(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        Short[] shArr = new Short[sArr.length];
        int length = sArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            shArr[i11] = Short.valueOf(sArr[i11]);
        }
        return shArr;
    }

    @InterfaceC35063f
    /* renamed from: U0 */
    public static final float[] m142948U0(float[] fArr, int i11) {
        C35645f0.m144276p(fArr, "<this>");
        float[] fArrCopyOf = Arrays.copyOf(fArr, i11);
        C35645f0.m144275o(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    /* renamed from: U1 */
    public static /* synthetic */ void m142949U1(long[] jArr, long j11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = jArr.length;
        }
        m142895L1(jArr, j11, i11, i12);
    }

    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: U2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Short m142950U2(short[] sArr, InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s11 = sArr[0];
        int iM140945Ge = C35340a0.m140945Ge(sArr);
        if (iM140945Ge == 0) {
            return Short.valueOf(s11);
        }
        R rInvoke = selector.invoke(Short.valueOf(s11));
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short s12 = sArr[i11];
                R rInvoke2 = selector.invoke(Short.valueOf(s12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    s11 = s12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Short.valueOf(s11);
    }

    /* renamed from: U3 */
    public static final <T> void m142951U3(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    @InterfaceC35063f
    /* renamed from: V0 */
    public static final int[] m142953V0(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    /* renamed from: V1 */
    public static /* synthetic */ void m142954V1(Object[] objArr, Object obj, int i11, int i12, int i13, Object obj2) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = objArr.length;
        }
        m142901M1(objArr, obj, i11, i12);
    }

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: V2 */
    public static final /* synthetic */ Boolean m142955V2(boolean[] zArr, Comparator comparator) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m141050Jn(zArr, comparator);
    }

    /* renamed from: V3 */
    public static final <T> void m142956V3(@NotNull T[] tArr, int i11, int i12) {
        C35645f0.m144276p(tArr, "<this>");
        Arrays.sort(tArr, i11, i12);
    }

    @InterfaceC35063f
    /* renamed from: W0 */
    public static final int[] m142958W0(int[] iArr, int i11) {
        C35645f0.m144276p(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    /* renamed from: W1 */
    public static /* synthetic */ void m142959W1(short[] sArr, short s11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = sArr.length;
        }
        m142907N1(sArr, s11, i11, i12);
    }

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: W2 */
    public static final /* synthetic */ Byte m142960W2(byte[] bArr, Comparator comparator) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m141082Kn(bArr, comparator);
    }

    /* renamed from: W3 */
    public static final void m142961W3(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length > 1) {
            Arrays.sort(sArr);
        }
    }

    @InterfaceC35063f
    /* renamed from: X0 */
    public static final long[] m142963X0(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    /* renamed from: X1 */
    public static /* synthetic */ void m142964X1(boolean[] zArr, boolean z11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = zArr.length;
        }
        m142913O1(zArr, z11, i11, i12);
    }

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: X2 */
    public static final /* synthetic */ Character m142965X2(char[] cArr, Comparator comparator) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m141114Ln(cArr, comparator);
    }

    /* renamed from: X3 */
    public static final void m142966X3(@NotNull short[] sArr, int i11, int i12) {
        C35645f0.m144276p(sArr, "<this>");
        Arrays.sort(sArr, i11, i12);
    }

    @InterfaceC35063f
    /* renamed from: Y0 */
    public static final long[] m142968Y0(long[] jArr, int i11) {
        C35645f0.m144276p(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, i11);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @NotNull
    /* renamed from: Y1 */
    public static final <R> List<R> m142969Y1(@NotNull Object[] objArr, @NotNull Class<R> klass) {
        C35645f0.m144276p(objArr, "<this>");
        C35645f0.m144276p(klass, "klass");
        return (List) m142974Z1(objArr, new ArrayList(), klass);
    }

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: Y2 */
    public static final /* synthetic */ Double m142970Y2(double[] dArr, Comparator comparator) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m141146Mn(dArr, comparator);
    }

    /* renamed from: Y3 */
    public static /* synthetic */ void m142971Y3(byte[] bArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = bArr.length;
        }
        m142873H3(bArr, i11, i12);
    }

    @InterfaceC35063f
    /* renamed from: Z0 */
    public static final <T> T[] m142973Z0(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        C35645f0.m144275o(tArr2, "copyOf(...)");
        return tArr2;
    }

    @NotNull
    /* renamed from: Z1 */
    public static final <C extends Collection<? super R>, R> C m142974Z1(@NotNull Object[] objArr, @NotNull C destination, @NotNull Class<R> klass) {
        C35645f0.m144276p(objArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(klass, "klass");
        for (Object obj : objArr) {
            if (klass.isInstance(obj)) {
                destination.add(obj);
            }
        }
        return destination;
    }

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: Z2 */
    public static final /* synthetic */ Float m142975Z2(float[] fArr, Comparator comparator) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m141178Nn(fArr, comparator);
    }

    /* renamed from: Z3 */
    public static /* synthetic */ void m142976Z3(char[] cArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = cArr.length;
        }
        m142885J3(cArr, i11, i12);
    }

    @InterfaceC35063f
    /* renamed from: a1 */
    public static final <T> T[] m142978a1(T[] tArr, int i11) {
        C35645f0.m144276p(tArr, "<this>");
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, i11);
        C35645f0.m144275o(tArr2, "copyOf(...)");
        return tArr2;
    }

    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: a2 */
    public static final /* synthetic */ Byte m142979a2(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return C35340a0.m141303Rk(bArr);
    }

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: a3 */
    public static final /* synthetic */ Integer m142980a3(int[] iArr, Comparator comparator) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m141210On(iArr, comparator);
    }

    /* renamed from: a4 */
    public static /* synthetic */ void m142981a4(double[] dArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = dArr.length;
        }
        m142897L3(dArr, i11, i12);
    }

    @InterfaceC35063f
    /* renamed from: b1 */
    public static final short[] m142983b1(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: b2 */
    public static final /* synthetic */ Character m142984b2(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return C35340a0.m141335Sk(cArr);
    }

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: b3 */
    public static final /* synthetic */ Long m142985b3(long[] jArr, Comparator comparator) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m141242Pn(jArr, comparator);
    }

    /* renamed from: b4 */
    public static /* synthetic */ void m142986b4(float[] fArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = fArr.length;
        }
        m142909N3(fArr, i11, i12);
    }

    @InterfaceC35063f
    /* renamed from: c1 */
    public static final short[] m142988c1(short[] sArr, int i11) {
        C35645f0.m144276p(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, i11);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: c2 */
    public static final /* synthetic */ Comparable m142989c2(Comparable[] comparableArr) {
        C35645f0.m144276p(comparableArr, "<this>");
        return C35340a0.m141367Tk(comparableArr);
    }

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: c3 */
    public static final /* synthetic */ Object m142990c3(Object[] objArr, Comparator comparator) {
        C35645f0.m144276p(objArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m141274Qn(objArr, comparator);
    }

    /* renamed from: c4 */
    public static /* synthetic */ void m142991c4(int[] iArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = iArr.length;
        }
        m142921P3(iArr, i11, i12);
    }

    @InterfaceC35063f
    /* renamed from: d1 */
    public static final boolean[] m142993d1(boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, zArr.length);
        C35645f0.m144275o(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }

    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: d2 */
    public static final /* synthetic */ Double m142994d2(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return C35340a0.m141400Uk(dArr);
    }

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: d3 */
    public static final /* synthetic */ Short m142995d3(short[] sArr, Comparator comparator) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m141306Rn(sArr, comparator);
    }

    /* renamed from: d4 */
    public static /* synthetic */ void m142996d4(long[] jArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = jArr.length;
        }
        m142933R3(jArr, i11, i12);
    }

    @InterfaceC35063f
    /* renamed from: e1 */
    public static final boolean[] m142998e1(boolean[] zArr, int i11) {
        C35645f0.m144276p(zArr, "<this>");
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, i11);
        C35645f0.m144275o(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: e2 */
    public static final /* synthetic */ Double m142999e2(Double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return C35340a0.m141433Vk(dArr);
    }

    @NotNull
    /* renamed from: e3 */
    public static byte[] m143000e3(@NotNull byte[] bArr, byte b11) {
        C35645f0.m144276p(bArr, "<this>");
        int length = bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + 1);
        bArrCopyOf[length] = b11;
        C35645f0.m144273m(bArrCopyOf);
        return bArrCopyOf;
    }

    /* renamed from: e4 */
    public static /* synthetic */ void m143001e4(Comparable[] comparableArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = comparableArr.length;
        }
        m142945T3(comparableArr, i11, i12);
    }

    @InterfaceC38925j(name = "copyOfRange")
    @NotNull
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: f1 */
    public static byte[] m143003f1(@NotNull byte[] bArr, int i11, int i12) {
        C35645f0.m144276p(bArr, "<this>");
        C35401o.m142795c(i12, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i11, i12);
        C35645f0.m144275o(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: f2 */
    public static final /* synthetic */ Float m143004f2(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return C35340a0.m141466Wk(fArr);
    }

    @NotNull
    /* renamed from: f3 */
    public static final byte[] m143005f3(@NotNull byte[] bArr, @NotNull Collection<Byte> elements) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, elements.size() + length);
        Iterator<Byte> it = elements.iterator();
        while (it.hasNext()) {
            bArrCopyOf[length] = it.next().byteValue();
            length++;
        }
        C35645f0.m144273m(bArrCopyOf);
        return bArrCopyOf;
    }

    /* renamed from: f4 */
    public static /* synthetic */ void m143006f4(Object[] objArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = objArr.length;
        }
        m142956V3(objArr, i11, i12);
    }

    @InterfaceC38925j(name = "copyOfRange")
    @NotNull
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: g1 */
    public static char[] m143008g1(@NotNull char[] cArr, int i11, int i12) {
        C35645f0.m144276p(cArr, "<this>");
        C35401o.m142795c(i12, cArr.length);
        char[] cArrCopyOfRange = Arrays.copyOfRange(cArr, i11, i12);
        C35645f0.m144275o(cArrCopyOfRange, "copyOfRange(...)");
        return cArrCopyOfRange;
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: g2 */
    public static final /* synthetic */ Float m143009g2(Float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return C35340a0.m141499Xk(fArr);
    }

    @NotNull
    /* renamed from: g3 */
    public static byte[] m143010g3(@NotNull byte[] bArr, @NotNull byte[] elements) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = bArr.length;
        int length2 = elements.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(elements, 0, bArrCopyOf, length, length2);
        C35645f0.m144273m(bArrCopyOf);
        return bArrCopyOf;
    }

    /* renamed from: g4 */
    public static /* synthetic */ void m143011g4(short[] sArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = sArr.length;
        }
        m142966X3(sArr, i11, i12);
    }

    @InterfaceC38925j(name = "copyOfRange")
    @NotNull
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: h1 */
    public static final double[] m143013h1(@NotNull double[] dArr, int i11, int i12) {
        C35645f0.m144276p(dArr, "<this>");
        C35401o.m142795c(i12, dArr.length);
        double[] dArrCopyOfRange = Arrays.copyOfRange(dArr, i11, i12);
        C35645f0.m144275o(dArrCopyOfRange, "copyOfRange(...)");
        return dArrCopyOfRange;
    }

    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: h2 */
    public static final /* synthetic */ Integer m143014h2(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return C35340a0.m141532Yk(iArr);
    }

    @NotNull
    /* renamed from: h3 */
    public static final char[] m143015h3(@NotNull char[] cArr, char c11) {
        C35645f0.m144276p(cArr, "<this>");
        int length = cArr.length;
        char[] cArrCopyOf = Arrays.copyOf(cArr, length + 1);
        cArrCopyOf[length] = c11;
        C35645f0.m144273m(cArrCopyOf);
        return cArrCopyOf;
    }

    /* renamed from: h4 */
    public static <T> void m143016h4(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }

    @InterfaceC38925j(name = "copyOfRange")
    @NotNull
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: i1 */
    public static final float[] m143018i1(@NotNull float[] fArr, int i11, int i12) {
        C35645f0.m144276p(fArr, "<this>");
        C35401o.m142795c(i12, fArr.length);
        float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, i11, i12);
        C35645f0.m144275o(fArrCopyOfRange, "copyOfRange(...)");
        return fArrCopyOfRange;
    }

    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: i2 */
    public static final /* synthetic */ Long m143019i2(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return C35340a0.m141565Zk(jArr);
    }

    @NotNull
    /* renamed from: i3 */
    public static final char[] m143020i3(@NotNull char[] cArr, @NotNull Collection<Character> elements) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = cArr.length;
        char[] cArrCopyOf = Arrays.copyOf(cArr, elements.size() + length);
        Iterator<Character> it = elements.iterator();
        while (it.hasNext()) {
            cArrCopyOf[length] = it.next().charValue();
            length++;
        }
        C35645f0.m144273m(cArrCopyOf);
        return cArrCopyOf;
    }

    /* renamed from: i4 */
    public static final <T> void m143021i4(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator, int i11, int i12) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Arrays.sort(tArr, i11, i12, comparator);
    }

    @InterfaceC38925j(name = "copyOfRange")
    @NotNull
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: j1 */
    public static int[] m143023j1(@NotNull int[] iArr, int i11, int i12) {
        C35645f0.m144276p(iArr, "<this>");
        C35401o.m142795c(i12, iArr.length);
        int[] iArrCopyOfRange = Arrays.copyOfRange(iArr, i11, i12);
        C35645f0.m144275o(iArrCopyOfRange, "copyOfRange(...)");
        return iArrCopyOfRange;
    }

    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: j2 */
    public static final /* synthetic */ Short m143024j2(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return C35340a0.m141599al(sArr);
    }

    @NotNull
    /* renamed from: j3 */
    public static final char[] m143025j3(@NotNull char[] cArr, @NotNull char[] elements) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = cArr.length;
        int length2 = elements.length;
        char[] cArrCopyOf = Arrays.copyOf(cArr, length + length2);
        System.arraycopy(elements, 0, cArrCopyOf, length, length2);
        C35645f0.m144273m(cArrCopyOf);
        return cArrCopyOf;
    }

    /* renamed from: j4 */
    public static /* synthetic */ void m143026j4(Object[] objArr, Comparator comparator, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = objArr.length;
        }
        m143021i4(objArr, comparator, i11, i12);
    }

    @InterfaceC38925j(name = "copyOfRange")
    @NotNull
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: k1 */
    public static long[] m143028k1(@NotNull long[] jArr, int i11, int i12) {
        C35645f0.m144276p(jArr, "<this>");
        C35401o.m142795c(i12, jArr.length);
        long[] jArrCopyOfRange = Arrays.copyOfRange(jArr, i11, i12);
        C35645f0.m144275o(jArrCopyOfRange, "copyOfRange(...)");
        return jArrCopyOfRange;
    }

    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: k2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Boolean m143029k2(boolean[] zArr, InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            return null;
        }
        boolean z11 = zArr[0];
        int iM140977He = C35340a0.m140977He(zArr);
        if (iM140977He == 0) {
            return Boolean.valueOf(z11);
        }
        R rInvoke = selector.invoke(Boolean.valueOf(z11));
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                boolean z12 = zArr[i11];
                R rInvoke2 = selector.invoke(Boolean.valueOf(z12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    z11 = z12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return Boolean.valueOf(z11);
    }

    @NotNull
    /* renamed from: k3 */
    public static final double[] m143030k3(@NotNull double[] dArr, double d11) {
        C35645f0.m144276p(dArr, "<this>");
        int length = dArr.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, length + 1);
        dArrCopyOf[length] = d11;
        C35645f0.m144273m(dArrCopyOf);
        return dArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: k4 */
    public static final BigDecimal m143031k4(byte[] bArr, InterfaceC39210l<? super Byte, ? extends BigDecimal> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        for (byte b11 : bArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(Byte.valueOf(b11)));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC38925j(name = "copyOfRange")
    @NotNull
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: l1 */
    public static <T> T[] m143033l1(@NotNull T[] tArr, int i11, int i12) {
        C35645f0.m144276p(tArr, "<this>");
        C35401o.m142795c(i12, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i11, i12);
        C35645f0.m144275o(tArr2, "copyOfRange(...)");
        return tArr2;
    }

    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: l2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Byte m143034l2(byte[] bArr, InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b11 = bArr[0];
        int iM142388ze = C35340a0.m142388ze(bArr);
        if (iM142388ze == 0) {
            return Byte.valueOf(b11);
        }
        R rInvoke = selector.invoke(Byte.valueOf(b11));
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte b12 = bArr[i11];
                R rInvoke2 = selector.invoke(Byte.valueOf(b12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    b11 = b12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Byte.valueOf(b11);
    }

    @NotNull
    /* renamed from: l3 */
    public static final double[] m143035l3(@NotNull double[] dArr, @NotNull Collection<Double> elements) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = dArr.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, elements.size() + length);
        Iterator<Double> it = elements.iterator();
        while (it.hasNext()) {
            dArrCopyOf[length] = it.next().doubleValue();
            length++;
        }
        C35645f0.m144273m(dArrCopyOf);
        return dArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: l4 */
    public static final BigDecimal m143036l4(char[] cArr, InterfaceC39210l<? super Character, ? extends BigDecimal> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        for (char c11 : cArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(Character.valueOf(c11)));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC38925j(name = "copyOfRange")
    @NotNull
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: m1 */
    public static short[] m143038m1(@NotNull short[] sArr, int i11, int i12) {
        C35645f0.m144276p(sArr, "<this>");
        C35401o.m142795c(i12, sArr.length);
        short[] sArrCopyOfRange = Arrays.copyOfRange(sArr, i11, i12);
        C35645f0.m144275o(sArrCopyOfRange, "copyOfRange(...)");
        return sArrCopyOfRange;
    }

    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: m2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Character m143039m2(char[] cArr, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            return null;
        }
        char c11 = cArr[0];
        int iM140753Ae = C35340a0.m140753Ae(cArr);
        if (iM140753Ae == 0) {
            return Character.valueOf(c11);
        }
        R rInvoke = selector.invoke(Character.valueOf(c11));
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                char c12 = cArr[i11];
                R rInvoke2 = selector.invoke(Character.valueOf(c12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    c11 = c12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(c11);
    }

    @NotNull
    /* renamed from: m3 */
    public static final double[] m143040m3(@NotNull double[] dArr, @NotNull double[] elements) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = dArr.length;
        int length2 = elements.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, length + length2);
        System.arraycopy(elements, 0, dArrCopyOf, length, length2);
        C35645f0.m144273m(dArrCopyOf);
        return dArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: m4 */
    public static final BigDecimal m143041m4(double[] dArr, InterfaceC39210l<? super Double, ? extends BigDecimal> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        for (double d11 : dArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(Double.valueOf(d11)));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @NotNull
    /* renamed from: n */
    public static final List<Byte> m143042n(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return new a(bArr);
    }

    @InterfaceC38925j(name = "copyOfRange")
    @NotNull
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: n1 */
    public static final boolean[] m143044n1(@NotNull boolean[] zArr, int i11, int i12) {
        C35645f0.m144276p(zArr, "<this>");
        C35401o.m142795c(i12, zArr.length);
        boolean[] zArrCopyOfRange = Arrays.copyOfRange(zArr, i11, i12);
        C35645f0.m144275o(zArrCopyOfRange, "copyOfRange(...)");
        return zArrCopyOfRange;
    }

    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: n2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Double m143045n2(double[] dArr, InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double d11 = dArr[0];
        int iM140785Be = C35340a0.m140785Be(dArr);
        if (iM140785Be == 0) {
            return Double.valueOf(d11);
        }
        R rInvoke = selector.invoke(Double.valueOf(d11));
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                double d12 = dArr[i11];
                R rInvoke2 = selector.invoke(Double.valueOf(d12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    d11 = d12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(d11);
    }

    @NotNull
    /* renamed from: n3 */
    public static final float[] m143046n3(@NotNull float[] fArr, float f11) {
        C35645f0.m144276p(fArr, "<this>");
        int length = fArr.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + 1);
        fArrCopyOf[length] = f11;
        C35645f0.m144273m(fArrCopyOf);
        return fArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: n4 */
    public static final BigDecimal m143047n4(float[] fArr, InterfaceC39210l<? super Float, ? extends BigDecimal> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        for (float f11 : fArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(Float.valueOf(f11)));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @NotNull
    /* renamed from: o */
    public static final List<Character> m143048o(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return new h(cArr);
    }

    @InterfaceC38925j(name = "copyOfRangeInline")
    @InterfaceC35063f
    /* renamed from: o1 */
    public static final byte[] m143050o1(byte[] bArr, int i11, int i12) {
        C35645f0.m144276p(bArr, "<this>");
        return m143003f1(bArr, i11, i12);
    }

    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: o2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Float m143051o2(float[] fArr, InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float f11 = fArr[0];
        int iM140817Ce = C35340a0.m140817Ce(fArr);
        if (iM140817Ce == 0) {
            return Float.valueOf(f11);
        }
        R rInvoke = selector.invoke(Float.valueOf(f11));
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                float f12 = fArr[i11];
                R rInvoke2 = selector.invoke(Float.valueOf(f12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    f11 = f12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(f11);
    }

    @NotNull
    /* renamed from: o3 */
    public static final float[] m143052o3(@NotNull float[] fArr, @NotNull Collection<Float> elements) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = fArr.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, elements.size() + length);
        Iterator<Float> it = elements.iterator();
        while (it.hasNext()) {
            fArrCopyOf[length] = it.next().floatValue();
            length++;
        }
        C35645f0.m144273m(fArrCopyOf);
        return fArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: o4 */
    public static final BigDecimal m143053o4(int[] iArr, InterfaceC39210l<? super Integer, ? extends BigDecimal> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        for (int i11 : iArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(Integer.valueOf(i11)));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @NotNull
    /* renamed from: p */
    public static List<Double> m143054p(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return new f(dArr);
    }

    @InterfaceC38925j(name = "copyOfRangeInline")
    @InterfaceC35063f
    /* renamed from: p1 */
    public static final char[] m143056p1(char[] cArr, int i11, int i12) {
        C35645f0.m144276p(cArr, "<this>");
        return m143008g1(cArr, i11, i12);
    }

    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: p2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Integer m143057p2(int[] iArr, InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i11 = iArr[0];
        int iM140849De = C35340a0.m140849De(iArr);
        if (iM140849De == 0) {
            return Integer.valueOf(i11);
        }
        R rInvoke = selector.invoke(Integer.valueOf(i11));
        int i12 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int i13 = iArr[i12];
                R rInvoke2 = selector.invoke(Integer.valueOf(i13));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    i11 = i13;
                    rInvoke = rInvoke2;
                }
                if (i12 == iM140849De) {
                    break;
                }
                i12++;
            }
        }
        return Integer.valueOf(i11);
    }

    @NotNull
    /* renamed from: p3 */
    public static float[] m143058p3(@NotNull float[] fArr, @NotNull float[] elements) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = fArr.length;
        int length2 = elements.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + length2);
        System.arraycopy(elements, 0, fArrCopyOf, length, length2);
        C35645f0.m144273m(fArrCopyOf);
        return fArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: p4 */
    public static final BigDecimal m143059p4(long[] jArr, InterfaceC39210l<? super Long, ? extends BigDecimal> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        for (long j11 : jArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(Long.valueOf(j11)));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @NotNull
    /* renamed from: q */
    public static final List<Float> m143060q(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return new e(fArr);
    }

    @InterfaceC38925j(name = "copyOfRangeInline")
    @InterfaceC35063f
    /* renamed from: q1 */
    public static final double[] m143062q1(double[] dArr, int i11, int i12) {
        C35645f0.m144276p(dArr, "<this>");
        return m143013h1(dArr, i11, i12);
    }

    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: q2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Long m143063q2(long[] jArr, InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j11 = jArr[0];
        int iM140881Ee = C35340a0.m140881Ee(jArr);
        if (iM140881Ee == 0) {
            return Long.valueOf(j11);
        }
        R rInvoke = selector.invoke(Long.valueOf(j11));
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long j12 = jArr[i11];
                R rInvoke2 = selector.invoke(Long.valueOf(j12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    j11 = j12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Long.valueOf(j11);
    }

    @NotNull
    /* renamed from: q3 */
    public static int[] m143064q3(@NotNull int[] iArr, int i11) {
        C35645f0.m144276p(iArr, "<this>");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
        iArrCopyOf[length] = i11;
        C35645f0.m144273m(iArrCopyOf);
        return iArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: q4 */
    public static final <T> BigDecimal m143065q4(T[] tArr, InterfaceC39210l<? super T, ? extends BigDecimal> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        for (T t11 : tArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(t11));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @NotNull
    /* renamed from: r */
    public static List<Integer> m143066r(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return new c(iArr);
    }

    @InterfaceC38925j(name = "copyOfRangeInline")
    @InterfaceC35063f
    /* renamed from: r1 */
    public static final float[] m143068r1(float[] fArr, int i11, int i12) {
        C35645f0.m144276p(fArr, "<this>");
        return m143018i1(fArr, i11, i12);
    }

    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: r2 */
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T m143069r2(T[] tArr, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            return null;
        }
        T t11 = tArr[0];
        int iM140913Fe = C35340a0.m140913Fe(tArr);
        if (iM140913Fe != 0) {
            R rInvoke = selector.invoke(t11);
            int i11 = 1;
            if (1 <= iM140913Fe) {
                while (true) {
                    T t12 = tArr[i11];
                    R rInvoke2 = selector.invoke(t12);
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        t11 = t12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140913Fe) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return t11;
    }

    @NotNull
    /* renamed from: r3 */
    public static final int[] m143070r3(@NotNull int[] iArr, @NotNull Collection<Integer> elements) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, elements.size() + length);
        Iterator<Integer> it = elements.iterator();
        while (it.hasNext()) {
            iArrCopyOf[length] = it.next().intValue();
            length++;
        }
        C35645f0.m144273m(iArrCopyOf);
        return iArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: r4 */
    public static final BigDecimal m143071r4(short[] sArr, InterfaceC39210l<? super Short, ? extends BigDecimal> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        for (short s11 : sArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(Short.valueOf(s11)));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @NotNull
    /* renamed from: s */
    public static List<Long> m143072s(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return new d(jArr);
    }

    @InterfaceC38925j(name = "copyOfRangeInline")
    @InterfaceC35063f
    /* renamed from: s1 */
    public static final int[] m143074s1(int[] iArr, int i11, int i12) {
        C35645f0.m144276p(iArr, "<this>");
        return m143023j1(iArr, i11, i12);
    }

    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: s2 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Short m143075s2(short[] sArr, InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s11 = sArr[0];
        int iM140945Ge = C35340a0.m140945Ge(sArr);
        if (iM140945Ge == 0) {
            return Short.valueOf(s11);
        }
        R rInvoke = selector.invoke(Short.valueOf(s11));
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short s12 = sArr[i11];
                R rInvoke2 = selector.invoke(Short.valueOf(s12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    s11 = s12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Short.valueOf(s11);
    }

    @NotNull
    /* renamed from: s3 */
    public static int[] m143076s3(@NotNull int[] iArr, @NotNull int[] elements) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = iArr.length;
        int length2 = elements.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(elements, 0, iArrCopyOf, length, length2);
        C35645f0.m144273m(iArrCopyOf);
        return iArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: s4 */
    public static final BigDecimal m143077s4(boolean[] zArr, InterfaceC39210l<? super Boolean, ? extends BigDecimal> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        for (boolean z11 : zArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(Boolean.valueOf(z11)));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @NotNull
    /* renamed from: t */
    public static <T> List<T> m143078t(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        List<T> listM142426a = C35344b0.m142426a(tArr);
        C35645f0.m144275o(listM142426a, "asList(...)");
        return listM142426a;
    }

    @InterfaceC38925j(name = "copyOfRangeInline")
    @InterfaceC35063f
    /* renamed from: t1 */
    public static final long[] m143080t1(long[] jArr, int i11, int i12) {
        C35645f0.m144276p(jArr, "<this>");
        return m143028k1(jArr, i11, i12);
    }

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: t2 */
    public static final /* synthetic */ Boolean m143081t2(boolean[] zArr, Comparator comparator) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m141947ll(zArr, comparator);
    }

    @NotNull
    /* renamed from: t3 */
    public static long[] m143082t3(@NotNull long[] jArr, long j11) {
        C35645f0.m144276p(jArr, "<this>");
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + 1);
        jArrCopyOf[length] = j11;
        C35645f0.m144273m(jArrCopyOf);
        return jArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: t4 */
    public static final BigInteger m143083t4(byte[] bArr, InterfaceC39210l<? super Byte, ? extends BigInteger> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        for (byte b11 : bArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(Byte.valueOf(b11)));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @NotNull
    /* renamed from: u */
    public static final List<Short> m143084u(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return new b(sArr);
    }

    @InterfaceC38925j(name = "copyOfRangeInline")
    @InterfaceC35063f
    /* renamed from: u1 */
    public static final <T> T[] m143086u1(T[] tArr, int i11, int i12) {
        C35645f0.m144276p(tArr, "<this>");
        return (T[]) m143033l1(tArr, i11, i12);
    }

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: u2 */
    public static final /* synthetic */ Byte m143087u2(byte[] bArr, Comparator comparator) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m141979ml(bArr, comparator);
    }

    @NotNull
    /* renamed from: u3 */
    public static final long[] m143088u3(@NotNull long[] jArr, @NotNull Collection<Long> elements) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, elements.size() + length);
        Iterator<Long> it = elements.iterator();
        while (it.hasNext()) {
            jArrCopyOf[length] = it.next().longValue();
            length++;
        }
        C35645f0.m144273m(jArrCopyOf);
        return jArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: u4 */
    public static final BigInteger m143089u4(char[] cArr, InterfaceC39210l<? super Character, ? extends BigInteger> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        for (char c11 : cArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(Character.valueOf(c11)));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @NotNull
    /* renamed from: v */
    public static final List<Boolean> m143090v(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return new g(zArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: v0 */
    public static byte[] m143091v0(@NotNull byte[] bArr, @NotNull byte[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        System.arraycopy(bArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    @InterfaceC38925j(name = "copyOfRangeInline")
    @InterfaceC35063f
    /* renamed from: v1 */
    public static final short[] m143092v1(short[] sArr, int i11, int i12) {
        C35645f0.m144276p(sArr, "<this>");
        return m143038m1(sArr, i11, i12);
    }

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: v2 */
    public static final /* synthetic */ Character m143093v2(char[] cArr, Comparator comparator) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m142011nl(cArr, comparator);
    }

    @NotNull
    /* renamed from: v3 */
    public static long[] m143094v3(@NotNull long[] jArr, @NotNull long[] elements) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = jArr.length;
        int length2 = elements.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + length2);
        System.arraycopy(elements, 0, jArrCopyOf, length, length2);
        C35645f0.m144273m(jArrCopyOf);
        return jArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: v4 */
    public static final BigInteger m143095v4(double[] dArr, InterfaceC39210l<? super Double, ? extends BigInteger> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        for (double d11 : dArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(Double.valueOf(d11)));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    /* renamed from: w */
    public static final int m143096w(@NotNull byte[] bArr, byte b11, int i11, int i12) {
        C35645f0.m144276p(bArr, "<this>");
        return Arrays.binarySearch(bArr, i11, i12, b11);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: w0 */
    public static final char[] m143097w0(@NotNull char[] cArr, @NotNull char[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        System.arraycopy(cArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    @InterfaceC38925j(name = "copyOfRangeInline")
    @InterfaceC35063f
    /* renamed from: w1 */
    public static final boolean[] m143098w1(boolean[] zArr, int i11, int i12) {
        C35645f0.m144276p(zArr, "<this>");
        return m143044n1(zArr, i11, i12);
    }

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: w2 */
    public static final /* synthetic */ Double m143099w2(double[] dArr, Comparator comparator) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m142043ol(dArr, comparator);
    }

    @NotNull
    /* renamed from: w3 */
    public static final <T> T[] m143100w3(@NotNull T[] tArr, T t11) {
        C35645f0.m144276p(tArr, "<this>");
        int length = tArr.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, length + 1);
        tArr2[length] = t11;
        C35645f0.m144273m(tArr2);
        return tArr2;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: w4 */
    public static final BigInteger m143101w4(float[] fArr, InterfaceC39210l<? super Float, ? extends BigInteger> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        for (float f11 : fArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(Float.valueOf(f11)));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    /* renamed from: x */
    public static final int m143102x(@NotNull char[] cArr, char c11, int i11, int i12) {
        C35645f0.m144276p(cArr, "<this>");
        return Arrays.binarySearch(cArr, i11, i12, c11);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: x0 */
    public static final double[] m143103x0(@NotNull double[] dArr, @NotNull double[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        System.arraycopy(dArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: x1 */
    public static final byte m143104x1(byte[] bArr, int i11) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr[i11];
    }

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: x2 */
    public static final /* synthetic */ Float m143105x2(float[] fArr, Comparator comparator) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m142075pl(fArr, comparator);
    }

    @NotNull
    /* renamed from: x3 */
    public static final <T> T[] m143106x3(@NotNull T[] tArr, @NotNull Collection<? extends T> elements) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = tArr.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, elements.size() + length);
        Iterator<? extends T> it = elements.iterator();
        while (it.hasNext()) {
            tArr2[length] = it.next();
            length++;
        }
        C35645f0.m144273m(tArr2);
        return tArr2;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: x4 */
    public static final BigInteger m143107x4(int[] iArr, InterfaceC39210l<? super Integer, ? extends BigInteger> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        for (int i11 : iArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(Integer.valueOf(i11)));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    /* renamed from: y */
    public static final int m143108y(@NotNull double[] dArr, double d11, int i11, int i12) {
        C35645f0.m144276p(dArr, "<this>");
        return Arrays.binarySearch(dArr, i11, i12, d11);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: y0 */
    public static float[] m143109y0(@NotNull float[] fArr, @NotNull float[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        System.arraycopy(fArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: y1 */
    public static final char m143110y1(char[] cArr, int i11) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr[i11];
    }

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: y2 */
    public static final /* synthetic */ Integer m143111y2(int[] iArr, Comparator comparator) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m142107ql(iArr, comparator);
    }

    @NotNull
    /* renamed from: y3 */
    public static <T> T[] m143112y3(@NotNull T[] tArr, @NotNull T[] elements) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = tArr.length;
        int length2 = elements.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, length + length2);
        System.arraycopy(elements, 0, tArr2, length, length2);
        C35645f0.m144273m(tArr2);
        return tArr2;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: y4 */
    public static final BigInteger m143113y4(long[] jArr, InterfaceC39210l<? super Long, ? extends BigInteger> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        for (long j11 : jArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(Long.valueOf(j11)));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    /* renamed from: z */
    public static final int m143114z(@NotNull float[] fArr, float f11, int i11, int i12) {
        C35645f0.m144276p(fArr, "<this>");
        return Arrays.binarySearch(fArr, i11, i12, f11);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: z0 */
    public static int[] m143115z0(@NotNull int[] iArr, @NotNull int[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        System.arraycopy(iArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: z1 */
    public static final double m143116z1(double[] dArr, int i11) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr[i11];
    }

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: z2 */
    public static final /* synthetic */ Long m143117z2(long[] jArr, Comparator comparator) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35340a0.m142139rl(jArr, comparator);
    }

    @NotNull
    /* renamed from: z3 */
    public static final short[] m143118z3(@NotNull short[] sArr, @NotNull Collection<Short> elements) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(elements, "elements");
        int length = sArr.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, elements.size() + length);
        Iterator<Short> it = elements.iterator();
        while (it.hasNext()) {
            sArrCopyOf[length] = it.next().shortValue();
            length++;
        }
        C35645f0.m144273m(sArrCopyOf);
        return sArrCopyOf;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: z4 */
    public static final <T> BigInteger m143119z4(T[] tArr, InterfaceC39210l<? super T, ? extends BigInteger> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        for (T t11 : tArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(t11));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "contentDeepEqualsNullable")
    @InterfaceC35063f
    /* renamed from: P */
    public static final <T> boolean m142917P(T[] tArr, T[] tArr2) {
        return C35404p.m142816g(tArr, tArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "contentDeepHashCodeNullable")
    @InterfaceC35063f
    /* renamed from: R */
    public static final <T> int m142929R(T[] tArr) {
        return C35401o.m142794b(tArr);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "contentDeepToStringNullable")
    @InterfaceC35063f
    /* renamed from: T */
    public static final <T> String m142941T(T[] tArr) {
        return C35404p.m142817h(tArr);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: U */
    public static final boolean m142947U(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: V */
    public static final boolean m142952V(char[] cArr, char[] cArr2) {
        return Arrays.equals(cArr, cArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: W */
    public static final boolean m142957W(double[] dArr, double[] dArr2) {
        return Arrays.equals(dArr, dArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: X */
    public static final boolean m142962X(float[] fArr, float[] fArr2) {
        return Arrays.equals(fArr, fArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Y */
    public static final boolean m142967Y(int[] iArr, int[] iArr2) {
        return Arrays.equals(iArr, iArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Z */
    public static final boolean m142972Z(long[] jArr, long[] jArr2) {
        return Arrays.equals(jArr, jArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: a0 */
    public static final <T> boolean m142977a0(T[] tArr, T[] tArr2) {
        return Arrays.equals(tArr, tArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: b0 */
    public static final boolean m142982b0(short[] sArr, short[] sArr2) {
        return Arrays.equals(sArr, sArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: c0 */
    public static final boolean m142987c0(boolean[] zArr, boolean[] zArr2) {
        return Arrays.equals(zArr, zArr2);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: d0 */
    public static final int m142992d0(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: e0 */
    public static final int m142997e0(char[] cArr) {
        return Arrays.hashCode(cArr);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: f0 */
    public static final int m143002f0(double[] dArr) {
        return Arrays.hashCode(dArr);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: g0 */
    public static final int m143007g0(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: h0 */
    public static final int m143012h0(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: i0 */
    public static final int m143017i0(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: j0 */
    public static final <T> int m143022j0(T[] tArr) {
        return Arrays.hashCode(tArr);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: k0 */
    public static final int m143027k0(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: l0 */
    public static final int m143032l0(boolean[] zArr) {
        return Arrays.hashCode(zArr);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: m0 */
    public static final String m143037m0(byte[] bArr) {
        String string = Arrays.toString(bArr);
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: n0 */
    public static final String m143043n0(char[] cArr) {
        String string = Arrays.toString(cArr);
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: o0 */
    public static final String m143049o0(double[] dArr) {
        String string = Arrays.toString(dArr);
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: p0 */
    public static final String m143055p0(float[] fArr) {
        String string = Arrays.toString(fArr);
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: q0 */
    public static final String m143061q0(int[] iArr) {
        String string = Arrays.toString(iArr);
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: r0 */
    public static final String m143067r0(long[] jArr) {
        String string = Arrays.toString(jArr);
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: s0 */
    public static final <T> String m143073s0(T[] tArr) {
        String string = Arrays.toString(tArr);
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: t0 */
    public static final String m143079t0(short[] sArr) {
        String string = Arrays.toString(sArr);
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: u0 */
    public static final String m143085u0(boolean[] zArr) {
        String string = Arrays.toString(zArr);
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }
}
