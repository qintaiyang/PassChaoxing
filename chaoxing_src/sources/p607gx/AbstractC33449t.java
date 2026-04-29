package p607gx;

import com.google.zxing.C26984k;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC33449t {

    /* renamed from: e */
    public static final String f128169e = "\ufeff";

    /* renamed from: a */
    public static final AbstractC33449t[] f128165a = {new C33430f(), new C33424c(), new C33438j(), new C33422b(), new C33429e0(), new C33428e(), new C33431f0(), new C33436i(), new C33453x(), new C33455z(), new C33450u(), new C33452w(), new C33443n(), new C33439j0(), new C33427d0(), new C33425c0(), new C33445p(), new C33448s(), new C33441l(), new C33435h0()};

    /* renamed from: b */
    public static final Pattern f128166b = Pattern.compile("\\d+");

    /* renamed from: c */
    public static final Pattern f128167c = Pattern.compile("&");

    /* renamed from: d */
    public static final Pattern f128168d = Pattern.compile("=");

    /* renamed from: f */
    public static final String[] f128170f = new String[0];

    /* renamed from: e */
    public static boolean m135533e(CharSequence charSequence, int i11, int i12) {
        int i13;
        return charSequence != null && i12 > 0 && charSequence.length() >= (i13 = i12 + i11) && f128166b.matcher(charSequence.subSequence(i11, i13)).matches();
    }

    /* renamed from: k */
    public abstract AbstractC33446q mo135397k(C26984k c26984k);

    /* renamed from: a */
    public static void m135529a(CharSequence charSequence, Map<String, String> map) {
        String[] strArrSplit = f128168d.split(charSequence, 2);
        if (strArrSplit.length == 2) {
            try {
                map.put(strArrSplit[0], m135543p(strArrSplit[1]));
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    /* renamed from: b */
    public static int m135530b(CharSequence charSequence, int i11) {
        int i12 = 0;
        for (int i13 = i11 - 1; i13 >= 0 && charSequence.charAt(i13) == '\\'; i13--) {
            i12++;
        }
        return i12;
    }

    /* renamed from: d */
    public static boolean m135532d(CharSequence charSequence, int i11) {
        return charSequence != null && i11 > 0 && i11 == charSequence.length() && f128166b.matcher(charSequence).matches();
    }

    /* renamed from: h */
    public static void m135536h(String str, StringBuilder sb2) {
        if (str != null) {
            sb2.append('\n');
            sb2.append(str);
        }
    }

    /* renamed from: i */
    public static void m135537i(String[] strArr, StringBuilder sb2) {
        if (strArr != null) {
            for (String str : strArr) {
                sb2.append('\n');
                sb2.append(str);
            }
        }
    }

    /* renamed from: j */
    public static String[] m135538j(String str) {
        if (str == null) {
            return null;
        }
        return new String[]{str};
    }

    /* renamed from: l */
    public static int m135539l(char c11) {
        if (c11 >= '0' && c11 <= '9') {
            return c11 - '0';
        }
        if (c11 >= 'a' && c11 <= 'f') {
            return c11 - 'W';
        }
        if (c11 < 'A' || c11 > 'F') {
            return -1;
        }
        return c11 - '7';
    }

    /* renamed from: m */
    public static Map<String, String> m135540m(String str) {
        int iIndexOf = str.indexOf(63);
        if (iIndexOf < 0) {
            return null;
        }
        HashMap map = new HashMap(3);
        for (String str2 : f128167c.split(str.substring(iIndexOf + 1))) {
            m135529a(str2, map);
        }
        return map;
    }

    /* renamed from: n */
    public static AbstractC33446q m135541n(C26984k c26984k) {
        for (AbstractC33449t abstractC33449t : f128165a) {
            AbstractC33446q abstractC33446qMo135397k = abstractC33449t.mo135397k(c26984k);
            if (abstractC33446qMo135397k != null) {
                return abstractC33446qMo135397k;
            }
        }
        return new C33421a0(c26984k.m108613g(), null);
    }

    /* renamed from: o */
    public static String m135542o(String str) {
        int iIndexOf = str.indexOf(92);
        if (iIndexOf < 0) {
            return str;
        }
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(length - 1);
        sb2.append(str.toCharArray(), 0, iIndexOf);
        boolean z11 = false;
        while (iIndexOf < length) {
            char cCharAt = str.charAt(iIndexOf);
            if (z11 || cCharAt != '\\') {
                sb2.append(cCharAt);
                z11 = false;
            } else {
                z11 = true;
            }
            iIndexOf++;
        }
        return sb2.toString();
    }

    /* renamed from: p */
    public static String m135543p(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: c */
    public static String m135531c(C26984k c26984k) {
        String strM108613g = c26984k.m108613g();
        if (strM108613g.startsWith("\ufeff")) {
            return strM108613g.substring(1);
        }
        return strM108613g;
    }

    /* renamed from: f */
    public static String[] m135534f(String str, String str2, char c11, boolean z11) {
        int length = str2.length();
        ArrayList arrayList = null;
        int i11 = 0;
        while (i11 < length) {
            int iIndexOf = str2.indexOf(str, i11);
            if (iIndexOf < 0) {
                break;
            }
            int length2 = iIndexOf + str.length();
            ArrayList arrayList2 = arrayList;
            boolean z12 = true;
            int length3 = length2;
            while (z12) {
                int iIndexOf2 = str2.indexOf(c11, length3);
                if (iIndexOf2 < 0) {
                    length3 = str2.length();
                } else if (m135530b(str2, iIndexOf2) % 2 != 0) {
                    length3 = iIndexOf2 + 1;
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(3);
                    }
                    String strM135542o = m135542o(str2.substring(length2, iIndexOf2));
                    if (z11) {
                        strM135542o = strM135542o.trim();
                    }
                    if (!strM135542o.isEmpty()) {
                        arrayList2.add(strM135542o);
                    }
                    length3 = iIndexOf2 + 1;
                }
                z12 = false;
            }
            i11 = length3;
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(f128170f);
    }

    /* renamed from: g */
    public static String m135535g(String str, String str2, char c11, boolean z11) {
        String[] strArrM135534f = m135534f(str, str2, c11, z11);
        if (strArrM135534f == null) {
            return null;
        }
        return strArrM135534f[0];
    }
}
