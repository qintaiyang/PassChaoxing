package org.junit;

import org.hamcrest.Matcher;
import org.hamcrest.MatcherAssert;
import org.junit.function.ThrowingRunnable;
import org.junit.internal.ArrayComparisonFailure;
import org.junit.internal.ExactComparisonCriteria;
import org.junit.internal.InexactComparisonCriteria;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Assert {
    public static void assertArrayEquals(String str, Object[] objArr, Object[] objArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        internalArrayEquals(str, objArr, objArr2);
    }

    public static void assertEquals(String str, Object obj, Object obj2) {
        if (equalsRegardingNull(obj, obj2)) {
            return;
        }
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            failNotEquals(str, obj, obj2);
        } else {
            if (str == null) {
                str = "";
            }
            throw new ComparisonFailure(str, (String) obj, (String) obj2);
        }
    }

    public static void assertFalse(String str, boolean z11) {
        assertTrue(str, !z11);
    }

    public static void assertNotEquals(String str, Object obj, Object obj2) {
        if (equalsRegardingNull(obj, obj2)) {
            failEquals(str, obj2);
        }
    }

    public static void assertNotNull(String str, Object obj) {
        assertTrue(str, obj != null);
    }

    public static void assertNotSame(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            failSame(str);
        }
    }

    public static void assertNull(String str, Object obj) {
        if (obj == null) {
            return;
        }
        failNotNull(str, obj);
    }

    public static void assertSame(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            return;
        }
        failNotSame(str, obj, obj2);
    }

    @Deprecated
    public static <T> void assertThat(T t11, Matcher<? super T> matcher) {
        assertThat("", t11, matcher);
    }

    public static <T extends Throwable> T assertThrows(Class<T> cls, ThrowingRunnable throwingRunnable) {
        return (T) assertThrows(null, cls, throwingRunnable);
    }

    public static void assertTrue(String str, boolean z11) {
        if (z11) {
            return;
        }
        fail(str);
    }

    public static void fail(String str) {
        if (str != null) {
            throw new AssertionError(str);
        }
        throw new AssertionError();
    }

    public static void assertArrayEquals(Object[] objArr, Object[] objArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        assertArrayEquals((String) null, objArr, objArr2);
    }

    public static void assertFalse(boolean z11) {
        assertFalse(null, z11);
    }

    public static void assertNotNull(Object obj) {
        assertNotNull(null, obj);
    }

    public static void assertNotSame(Object obj, Object obj2) {
        assertNotSame(null, obj, obj2);
    }

    public static void assertNull(Object obj) {
        assertNull(null, obj);
    }

    public static void assertSame(Object obj, Object obj2) {
        assertSame(null, obj, obj2);
    }

    @Deprecated
    public static <T> void assertThat(String str, T t11, Matcher<? super T> matcher) {
        MatcherAssert.assertThat(str, t11, matcher);
    }

    public static <T extends Throwable> T assertThrows(String str, Class<T> cls, ThrowingRunnable throwingRunnable) {
        try {
            throwingRunnable.run();
            throw new AssertionError(buildPrefix(str) + String.format("expected %s to be thrown, but nothing was thrown", formatClass(cls)));
        } catch (Throwable th2) {
            if (cls.isInstance(th2)) {
                return th2;
            }
            String str2 = formatClass(cls);
            Class<?> cls2 = th2.getClass();
            String str3 = formatClass(cls2);
            if (str2.equals(str3)) {
                String str4 = str2 + "@" + Integer.toHexString(System.identityHashCode(cls));
                str3 = str3 + "@" + Integer.toHexString(System.identityHashCode(cls2));
                str2 = str4;
            }
            AssertionError assertionError = new AssertionError(buildPrefix(str) + format("unexpected exception type thrown;", str2, str3));
            assertionError.initCause(th2);
            throw assertionError;
        }
    }

    public static void assertTrue(boolean z11) {
        assertTrue(null, z11);
    }

    private static String buildPrefix(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        return str + ": ";
    }

    private static boolean equalsRegardingNull(Object obj, Object obj2) {
        return obj == null ? obj2 == null : isEquals(obj, obj2);
    }

    private static void failEquals(String str, Object obj) {
        String str2;
        if (str != null) {
            str2 = str + ". ";
        } else {
            str2 = "Values should be different. ";
        }
        fail(str2 + "Actual: " + obj);
    }

    private static void failNotNull(String str, Object obj) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        fail(str2 + "expected null, but was:<" + obj + ">");
    }

    private static void failNotSame(String str, Object obj, Object obj2) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        fail(str2 + "expected same:<" + obj + "> was not:<" + obj2 + ">");
    }

    private static void failSame(String str) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        fail(str2 + "expected not same");
    }

    public static String format(String str, Object obj, Object obj2) {
        String str2 = "";
        if (str != null && !"".equals(str)) {
            str2 = str + " ";
        }
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        if (equalsRegardingNull(strValueOf, strValueOf2)) {
            return str2 + "expected: " + formatClassAndValue(obj, strValueOf) + " but was: " + formatClassAndValue(obj2, strValueOf2);
        }
        return str2 + "expected:<" + strValueOf + "> but was:<" + strValueOf2 + ">";
    }

    private static String formatClassAndValue(Object obj, String str) {
        return (obj == null ? "null" : obj.getClass().getName()) + "<" + str + ">";
    }

    private static void internalArrayEquals(String str, Object obj, Object obj2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        new ExactComparisonCriteria().arrayEquals(str, obj, obj2);
    }

    public static void assertArrayEquals(String str, boolean[] zArr, boolean[] zArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        internalArrayEquals(str, zArr, zArr2);
    }

    public static void assertNotEquals(Object obj, Object obj2) {
        assertNotEquals((String) null, obj, obj2);
    }

    private static boolean doubleIsDifferent(double d11, double d12, double d13) {
        if (Double.compare(d11, d12) == 0 || Math.abs(d11 - d12) <= d13) {
            return false;
        }
        return true;
    }

    public static void fail() {
        fail(null);
    }

    private static void failNotEquals(String str, Object obj, Object obj2) {
        fail(format(str, obj, obj2));
    }

    private static boolean floatIsDifferent(float f11, float f12, float f13) {
        if (Float.compare(f11, f12) == 0 || Math.abs(f11 - f12) <= f13) {
            return false;
        }
        return true;
    }

    private static String formatClass(Class<?> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return cls.getName();
        }
        return canonicalName;
    }

    private static boolean isEquals(Object obj, Object obj2) {
        return obj.equals(obj2);
    }

    public static void assertArrayEquals(boolean[] zArr, boolean[] zArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        assertArrayEquals((String) null, zArr, zArr2);
    }

    public static void assertNotEquals(String str, long j11, long j12) {
        if (j11 == j12) {
            failEquals(str, Long.valueOf(j12));
        }
    }

    public static void assertArrayEquals(String str, byte[] bArr, byte[] bArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        internalArrayEquals(str, bArr, bArr2);
    }

    public static void assertNotEquals(long j11, long j12) {
        assertNotEquals((String) null, j11, j12);
    }

    public static void assertArrayEquals(byte[] bArr, byte[] bArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        assertArrayEquals((String) null, bArr, bArr2);
    }

    public static void assertEquals(Object obj, Object obj2) {
        assertEquals((String) null, obj, obj2);
    }

    public static void assertNotEquals(String str, double d11, double d12, double d13) {
        if (doubleIsDifferent(d11, d12, d13)) {
            return;
        }
        failEquals(str, Double.valueOf(d12));
    }

    public static void assertArrayEquals(String str, char[] cArr, char[] cArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        internalArrayEquals(str, cArr, cArr2);
    }

    public static void assertEquals(String str, double d11, double d12, double d13) {
        if (doubleIsDifferent(d11, d12, d13)) {
            failNotEquals(str, Double.valueOf(d11), Double.valueOf(d12));
        }
    }

    public static void assertArrayEquals(char[] cArr, char[] cArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        assertArrayEquals((String) null, cArr, cArr2);
    }

    public static void assertNotEquals(double d11, double d12, double d13) {
        assertNotEquals((String) null, d11, d12, d13);
    }

    public static void assertArrayEquals(String str, short[] sArr, short[] sArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        internalArrayEquals(str, sArr, sArr2);
    }

    public static void assertEquals(String str, float f11, float f12, float f13) {
        if (floatIsDifferent(f11, f12, f13)) {
            failNotEquals(str, Float.valueOf(f11), Float.valueOf(f12));
        }
    }

    public static void assertNotEquals(float f11, float f12, float f13) {
        assertNotEquals((String) null, f11, f12, f13);
    }

    public static void assertArrayEquals(short[] sArr, short[] sArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        assertArrayEquals((String) null, sArr, sArr2);
    }

    public static void assertNotEquals(String str, float f11, float f12, float f13) {
        if (floatIsDifferent(f11, f12, f13)) {
            return;
        }
        failEquals(str, Float.valueOf(f12));
    }

    public static void assertArrayEquals(String str, int[] iArr, int[] iArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        internalArrayEquals(str, iArr, iArr2);
    }

    public static void assertEquals(long j11, long j12) {
        assertEquals((String) null, j11, j12);
    }

    public static void assertArrayEquals(int[] iArr, int[] iArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        assertArrayEquals((String) null, iArr, iArr2);
    }

    public static void assertEquals(String str, long j11, long j12) {
        if (j11 != j12) {
            failNotEquals(str, Long.valueOf(j11), Long.valueOf(j12));
        }
    }

    public static void assertArrayEquals(String str, long[] jArr, long[] jArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        internalArrayEquals(str, jArr, jArr2);
    }

    @Deprecated
    public static void assertEquals(double d11, double d12) {
        assertEquals((String) null, d11, d12);
    }

    public static void assertArrayEquals(long[] jArr, long[] jArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        assertArrayEquals((String) null, jArr, jArr2);
    }

    @Deprecated
    public static void assertEquals(String str, double d11, double d12) {
        fail("Use assertEquals(expected, actual, delta) to compare floating-point numbers");
    }

    public static void assertArrayEquals(String str, double[] dArr, double[] dArr2, double d11) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        new InexactComparisonCriteria(d11).arrayEquals(str, dArr, dArr2);
    }

    public static void assertEquals(double d11, double d12, double d13) {
        assertEquals((String) null, d11, d12, d13);
    }

    public static void assertArrayEquals(double[] dArr, double[] dArr2, double d11) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        assertArrayEquals((String) null, dArr, dArr2, d11);
    }

    public static void assertEquals(float f11, float f12, float f13) {
        assertEquals((String) null, f11, f12, f13);
    }

    public static void assertArrayEquals(String str, float[] fArr, float[] fArr2, float f11) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        new InexactComparisonCriteria(f11).arrayEquals(str, fArr, fArr2);
    }

    @Deprecated
    public static void assertEquals(String str, Object[] objArr, Object[] objArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        assertArrayEquals(str, objArr, objArr2);
    }

    public static void assertArrayEquals(float[] fArr, float[] fArr2, float f11) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        assertArrayEquals((String) null, fArr, fArr2, f11);
    }

    @Deprecated
    public static void assertEquals(Object[] objArr, Object[] objArr2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        assertArrayEquals(objArr, objArr2);
    }
}
