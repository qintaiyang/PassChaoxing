package bi;

import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26103i;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bi.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2979d {
    /* renamed from: a */
    public static String m4410a(int count) {
        double d11;
        if (count > 100000) {
            return C6759c.m24571b(C8207R.string.count_10w);
        }
        if (count >= 10000) {
            int i11 = count / 1000;
            if (i11 % 10 == 0) {
                d11 = i11 / 10;
            } else {
                d11 = i11 / 10.0d;
            }
            double dM106650u = d11 * C26103i.m106650u(C6759c.m24571b(C8207R.string.scale_num), 1);
            if (String.valueOf(dM106650u).endsWith(".0")) {
                return ((int) dM106650u) + C6759c.m24571b(C8207R.string.count_k);
            }
            return dM106650u + C6759c.m24571b(C8207R.string.count_k);
        }
        return count + "";
    }

    /* renamed from: b */
    public static String m4411b(int count) {
        return m4410a(count);
    }

    /* renamed from: c */
    public static String m4412c(int count) {
        return m4410a(count);
    }

    /* renamed from: d */
    public static String m4413d(int count, String s_count) {
        if (!C26117w.m106867s(s_count)) {
            return s_count;
        }
        return "0";
    }
}
