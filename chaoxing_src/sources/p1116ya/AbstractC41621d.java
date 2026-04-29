package p1116ya;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ya.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC41621d {

    /* renamed from: a */
    public static Map<String, AbstractC41621d> f151089a = new HashMap();

    /* renamed from: b */
    public abstract byte[] mo168520b(byte[] input);

    /* renamed from: c */
    public String m168527c(String input) {
        byte[] bArrMo168521e;
        if (input == null) {
            return null;
        }
        try {
            bArrMo168521e = mo168521e(input.getBytes("GBK"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            bArrMo168521e = null;
        }
        if (bArrMo168521e != null) {
            return new String(bArrMo168521e);
        }
        return null;
    }

    /* renamed from: e */
    public abstract byte[] mo168521e(byte[] input);

    static {
        m168526g("MD5", new C41620c());
        m168526g("COVER", new C41618a());
    }

    /* renamed from: f */
    public static AbstractC41621d m168525f(String name) {
        return f151089a.get(name.toUpperCase());
    }

    /* renamed from: g */
    public static void m168526g(String name, AbstractC41621d alg) {
        f151089a.put(name.toUpperCase(), alg);
    }

    /* renamed from: a */
    public String mo168519a(String input) {
        byte[] bArrMo168520b;
        if (input != null) {
            try {
                bArrMo168520b = mo168520b(input.getBytes("GBK"));
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
                bArrMo168520b = null;
            }
            if (bArrMo168520b != null) {
                try {
                    return new String(bArrMo168520b, "GBK");
                } catch (UnsupportedEncodingException unused) {
                    return new String(bArrMo168520b);
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public String m168528d(String... input) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : input) {
            sb2.append(str);
        }
        return m168527c(sb2.toString());
    }
}
