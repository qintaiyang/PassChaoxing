package org.jsoup.helper;

import javax.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Validate {
    public static Object ensureNotNull(@Nullable Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new ValidationException("Object must not be null");
    }

    public static void fail(String str) {
        throw new ValidationException(str);
    }

    public static void isFalse(boolean z11) {
        if (z11) {
            throw new ValidationException("Must be false");
        }
    }

    public static void isTrue(boolean z11) {
        if (!z11) {
            throw new ValidationException("Must be true");
        }
    }

    public static void noNullElements(Object[] objArr) {
        noNullElements(objArr, "Array must not contain any null objects");
    }

    public static void notEmpty(@Nullable String str) {
        if (str == null || str.length() == 0) {
            throw new ValidationException("String must not be empty");
        }
    }

    public static void notNull(@Nullable Object obj) {
        if (obj == null) {
            throw new ValidationException("Object must not be null");
        }
    }

    public static Object ensureNotNull(@Nullable Object obj, String str, Object... objArr) {
        if (obj != null) {
            return obj;
        }
        throw new ValidationException(String.format(str, objArr));
    }

    public static void fail(String str, Object... objArr) {
        throw new ValidationException(String.format(str, objArr));
    }

    public static void isFalse(boolean z11, String str) {
        if (z11) {
            throw new ValidationException(str);
        }
    }

    public static void isTrue(boolean z11, String str) {
        if (!z11) {
            throw new ValidationException(str);
        }
    }

    public static void noNullElements(Object[] objArr, String str) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new ValidationException(str);
            }
        }
    }

    public static void notEmptyParam(@Nullable String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new ValidationException(String.format("The '%s' parameter must not be empty.", str2));
        }
    }

    public static void notNull(@Nullable Object obj, String str) {
        if (obj == null) {
            throw new ValidationException(str);
        }
    }

    public static void notNullParam(@Nullable Object obj, String str) {
        if (obj == null) {
            throw new ValidationException(String.format("The parameter '%s' must not be null.", str));
        }
    }

    public static void wtf(String str) {
        throw new IllegalStateException(str);
    }

    private Validate() {
    }

    public static boolean assertFail(String str) {
        fail(str);
        return false;
    }

    public static void notEmpty(@Nullable String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new ValidationException(str2);
        }
    }
}
