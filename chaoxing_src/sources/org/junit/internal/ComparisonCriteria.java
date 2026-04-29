package org.junit.internal;

import java.lang.reflect.Array;
import java.util.Arrays;
import okhttp3.HttpUrl;
import org.junit.Assert;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class ComparisonCriteria {
    private static final Object END_OF_ARRAY_SENTINEL = objectWithToString("end of array");

    public void arrayEquals(String str, Object obj, Object obj2) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        arrayEquals(str, obj, obj2, true);
    }

    public abstract void assertElementsEqual(Object obj, Object obj2);

    private void arrayEquals(String str, Object obj, Object obj2, boolean z11) throws ArrayComparisonFailure, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (obj == obj2 || Arrays.deepEquals(new Object[]{obj}, new Object[]{obj2})) {
            return;
        }
        String str2 = str == null ? "" : str + ": ";
        String str3 = z11 ? str2 : "";
        if (obj == null) {
            Assert.fail(str3 + "expected array was null");
        }
        if (obj2 == null) {
            Assert.fail(str3 + "actual array was null");
        }
        int length = Array.getLength(obj2);
        int length2 = Array.getLength(obj);
        if (length != length2) {
            str2 = str2 + "array lengths differed, expected.length=" + length2 + " actual.length=" + length + "; ";
        }
        int iMin = Math.min(length, length2);
        for (int i11 = 0; i11 < iMin; i11++) {
            Object obj3 = Array.get(obj, i11);
            Object obj4 = Array.get(obj2, i11);
            if (isArray(obj3) && isArray(obj4)) {
                try {
                    arrayEquals(str, obj3, obj4, false);
                } catch (ArrayComparisonFailure e11) {
                    e11.addDimension(i11);
                    throw e11;
                } catch (AssertionError e12) {
                    throw new ArrayComparisonFailure(str2, e12, i11);
                }
            } else {
                try {
                    assertElementsEqual(obj3, obj4);
                } catch (AssertionError e13) {
                    throw new ArrayComparisonFailure(str2, e13, i11);
                }
            }
        }
        if (length != length2) {
            try {
                Assert.assertEquals(getToStringableArrayElement(obj, length2, iMin), getToStringableArrayElement(obj2, length, iMin));
            } catch (AssertionError e14) {
                throw new ArrayComparisonFailure(str2, e14, iMin);
            }
        }
    }

    private Object getToStringableArrayElement(Object obj, int i11, int i12) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (i12 >= i11) {
            return END_OF_ARRAY_SENTINEL;
        }
        Object obj2 = Array.get(obj, i12);
        if (!isArray(obj2)) {
            return obj2;
        }
        return objectWithToString(componentTypeName(obj2.getClass()) + "[" + Array.getLength(obj2) + "]");
    }

    private boolean isArray(Object obj) {
        return obj != null && obj.getClass().isArray();
    }

    private static Object objectWithToString(final String str) {
        return new Object() { // from class: org.junit.internal.ComparisonCriteria.1
            public String toString() {
                return str;
            }
        };
    }

    private String componentTypeName(Class<?> cls) {
        Class<?> componentType = cls.getComponentType();
        if (componentType.isArray()) {
            return componentTypeName(componentType) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        return componentType.getName();
    }
}
