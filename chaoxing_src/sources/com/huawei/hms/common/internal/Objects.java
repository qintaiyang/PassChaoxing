package com.huawei.hms.common.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class Objects {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ToStringHelper {

        /* renamed from: a */
        private final List<String> f102830a;

        /* renamed from: b */
        private final Object f102831b;

        private ToStringHelper(Object obj) {
            this.f102831b = Preconditions.checkNotNull(obj);
            this.f102830a = new ArrayList();
        }

        public final String toString() {
            String simpleName = this.f102831b.getClass().getSimpleName();
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(simpleName);
            sb2.append('{');
            int size = this.f102830a.size();
            for (int i11 = 0; i11 < size; i11++) {
                sb2.append(this.f102830a.get(i11));
                if (i11 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        public final ToStringHelper add(String str, Object obj) {
            String str2 = (String) Preconditions.checkNotNull(str);
            String strValueOf = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(str2.length() + strValueOf.length() + 1);
            sb2.append(str2);
            sb2.append("=");
            sb2.append(strValueOf);
            this.f102830a.add(sb2.toString());
            return this;
        }
    }

    public static boolean equal(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        return obj != null && obj.equals(obj2);
    }

    public static boolean isNull(Object... objArr) {
        if (objArr == null) {
            return true;
        }
        for (Object obj : objArr) {
            if (obj == null) {
                return true;
            }
        }
        return false;
    }

    public static ToStringHelper toStringHelper(Object obj) {
        return new ToStringHelper(obj);
    }

    private Objects() {
        throw new AssertionError("Uninstantiable");
    }

    public static int hashCode(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
