package com.huawei.hms.common.util;

import com.huawei.hms.common.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class Objects {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ToStringHelper {

        /* renamed from: a */
        public final List<String> f102883a;

        /* renamed from: b */
        public final Object f102884b;

        public ToStringHelper(Object obj) {
            this.f102884b = Preconditions.checkNotNull(obj);
            this.f102883a = new ArrayList();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f102884b.getClass().getSimpleName());
            sb2.append('{');
            int size = this.f102883a.size();
            for (int i11 = 0; i11 < size; i11++) {
                sb2.append(this.f102883a.get(i11));
                if (i11 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        public ToStringHelper add(String str, Object obj) {
            String str2 = (String) Preconditions.checkNotNull(str);
            String strValueOf = String.valueOf(obj);
            this.f102883a.add(str2 + "=" + strValueOf);
            return this;
        }
    }

    public static boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static ToStringHelper toStringHelper(Object obj) {
        return new ToStringHelper(obj);
    }

    public Objects() {
        throw new AssertionError("illegal argument");
    }

    public static int hashCode(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
