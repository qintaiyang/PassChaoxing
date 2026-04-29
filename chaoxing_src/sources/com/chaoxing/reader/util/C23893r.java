package com.chaoxing.reader.util;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23893r {
    /* renamed from: c */
    public static boolean m97225c(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* renamed from: d */
    public static boolean m97226d(String str) {
        return str == null || str.isEmpty();
    }

    /* renamed from: e */
    public static boolean m97227e(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    /* renamed from: f */
    public static boolean m97228f(Object obj) {
        return obj == null;
    }

    /* renamed from: g */
    public static boolean m97229g(Object obj) {
        return obj != null;
    }

    /* renamed from: h */
    public static String m97230h(String str) {
        return str == null ? str : str.trim();
    }

    /* renamed from: a */
    public static boolean m97223a(Object a11, Object b11) {
        return Objects.equals(a11, b11);
    }

    /* renamed from: b */
    public static int m97224b(Object... values) {
        return Arrays.hashCode(values);
    }
}
