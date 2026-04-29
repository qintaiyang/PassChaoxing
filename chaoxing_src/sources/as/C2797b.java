package as;

import ae.C0133a;
import bs.InterfaceC3015a;
import ie.C33960f;
import ie.C33964j;
import java.net.URLEncoder;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import p497cs.C32298a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: as.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2797b {

    /* renamed from: d */
    public static final String f2768d = "yFylhgTlQ3dktf0i";

    /* renamed from: e */
    public static SimpleDateFormat f2769e = new SimpleDateFormat("yyyyMMddHHmmssSSS");

    /* renamed from: a */
    public String f2770a;

    /* renamed from: b */
    public String f2771b;

    /* renamed from: c */
    public Map<String, Object> f2772c;

    /* renamed from: a */
    public final String m2925a(Map<String, Object> map) {
        if (map == null) {
            return "";
        }
        try {
            return URLEncoder.encode(C0133a.m642g(map), "UTF-8");
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public final String m2926b(String str, String str2, String str3, String str4, String str5, String str6) throws NoSuchAlgorithmException {
        String strM137169c = C33964j.m137169c(str + str2 + str3 + str4 + str5 + str6 + f2768d);
        return C33960f.m137127c(strM137169c) ? "" : strM137169c;
    }

    /* renamed from: c */
    public final String m2927c(long j11) {
        return f2769e.format(new Date(j11));
    }

    /* renamed from: d */
    public final String m2928d(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        StringBuilder sb2 = new StringBuilder(InterfaceC3015a.f3267a);
        sb2.append("analysis/ac_mark");
        sb2.append("?");
        sb2.append("f=" + str);
        sb2.append("&");
        if (C33960f.m137137m(str2)) {
            sb2.append("pid=" + str2);
            sb2.append("&");
        }
        sb2.append("u=" + str3);
        sb2.append("&");
        if (C33960f.m137137m(str4)) {
            sb2.append("s=" + str4);
            sb2.append("&");
        }
        sb2.append("t=" + str5);
        sb2.append("&");
        sb2.append("enc=" + str6);
        sb2.append("&");
        sb2.append("d=" + str7);
        return sb2.toString();
    }

    /* renamed from: e */
    public void m2929e() {
        try {
            if (!C33960f.m137127c(this.f2770a) && !C33960f.m137127c(this.f2771b) && this.f2772c != null) {
                String strM2927c = m2927c(System.currentTimeMillis());
                String strM2925a = m2925a(this.f2772c);
                C2799d c2799d = C2796a.f2767a;
                String strM2931b = "";
                String strM2930a = (c2799d == null || !C33960f.m137137m(c2799d.m2930a())) ? "" : C2796a.f2767a.m2930a();
                C2799d c2799d2 = C2796a.f2767a;
                if (c2799d2 != null && C33960f.m137137m(c2799d2.m2931b())) {
                    strM2931b = C2796a.f2767a.m2931b();
                }
                String str = strM2931b;
                String str2 = strM2930a;
                C32298a.m131641a().m131642b(m2928d(this.f2770a, str2, this.f2771b, str, strM2927c, m2926b(strM2925a, this.f2770a, str2, str, strM2927c, this.f2771b), strM2925a));
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public C2797b(String str, String str2, Map<String, Object> map) {
        this.f2770a = str;
        this.f2771b = str2;
        this.f2772c = map;
    }
}
