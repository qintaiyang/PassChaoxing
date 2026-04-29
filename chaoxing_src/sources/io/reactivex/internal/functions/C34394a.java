package io.reactivex.internal.functions;

import r40.InterfaceC39429d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.functions.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34394a {

    /* renamed from: a */
    public static final InterfaceC39429d<Object, Object> f129894a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.a$a */
    public static final class a implements InterfaceC39429d<Object, Object> {
        @Override // r40.InterfaceC39429d
        public boolean test(Object obj, Object obj2) {
            return C34394a.m138166c(obj, obj2);
        }
    }

    /* renamed from: a */
    public static int m138164a(int i11, int i12) {
        if (i11 < i12) {
            return -1;
        }
        return i11 > i12 ? 1 : 0;
    }

    /* renamed from: b */
    public static int m138165b(long j11, long j12) {
        if (j11 < j12) {
            return -1;
        }
        return j11 > j12 ? 1 : 0;
    }

    /* renamed from: c */
    public static boolean m138166c(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: d */
    public static <T> InterfaceC39429d<T, T> m138167d() {
        return (InterfaceC39429d<T, T>) f129894a;
    }

    /* renamed from: e */
    public static int m138168e(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    @Deprecated
    /* renamed from: f */
    public static long m138169f(long j11, String str) {
        throw new InternalError("Null check on a primitive: " + str);
    }

    /* renamed from: g */
    public static <T> T m138170g(T t11, String str) {
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: h */
    public static int m138171h(int i11, String str) {
        if (i11 > 0) {
            return i11;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i11);
    }

    /* renamed from: i */
    public static long m138172i(long j11, String str) {
        if (j11 > 0) {
            return j11;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + j11);
    }

    public C34394a() {
        throw new IllegalStateException("No instances!");
    }
}
