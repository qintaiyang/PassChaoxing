package p704k2;

import android.text.TextUtils;
import com.alipay.sdk.protocol.EnumC4500a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p731l2.C37308b;
import p757m2.C37609c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35243a {

    /* renamed from: a */
    public EnumC4500a f133134a;

    /* renamed from: b */
    public String f133135b;

    /* renamed from: c */
    public String[] f133136c;

    public C35243a(String str) {
        this.f133135b = str;
    }

    /* renamed from: b */
    public static List<C35243a> m140247b(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            String[] strArrM140249d = m140249d(jSONObject.optString("name", ""));
            for (int i11 = 0; i11 < strArrM140249d.length; i11++) {
                EnumC4500a enumC4500aM12027a = EnumC4500a.m12027a(strArrM140249d[i11]);
                if (enumC4500aM12027a != EnumC4500a.None) {
                    C35243a c35243a = new C35243a(strArrM140249d[i11], enumC4500aM12027a);
                    c35243a.f133136c = m140250f(strArrM140249d[i11]);
                    arrayList.add(c35243a);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static String[] m140250f(String str) {
        ArrayList arrayList = new ArrayList();
        int iIndexOf = str.indexOf(40);
        int iLastIndexOf = str.lastIndexOf(41);
        if (iIndexOf == -1 || iLastIndexOf == -1 || iLastIndexOf <= iIndexOf) {
            return null;
        }
        for (String str2 : str.substring(iIndexOf + 1, iLastIndexOf).split("' *, *'", -1)) {
            arrayList.add(str2.trim().replaceAll("'", "").replaceAll("\"", ""));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: a */
    public EnumC4500a m140251a() {
        return this.f133134a;
    }

    /* renamed from: e */
    public String m140252e() {
        return this.f133135b;
    }

    /* renamed from: g */
    public String[] m140253g() {
        return this.f133136c;
    }

    public C35243a(String str, EnumC4500a enumC4500a) {
        this.f133135b = str;
        this.f133134a = enumC4500a;
    }

    /* renamed from: c */
    public static void m140248c(C35243a c35243a) {
        String[] strArrM140253g = c35243a.m140253g();
        if (strArrM140253g.length == 3 && TextUtils.equals("tid", strArrM140253g[0])) {
            C37609c c37609cM154580a = C37609c.m154580a(C37308b.m153502e().m153506c());
            if (!TextUtils.isEmpty(strArrM140253g[1]) && !TextUtils.isEmpty(strArrM140253g[2])) {
                c37609cM154580a.m154583c(strArrM140253g[1], strArrM140253g[2]);
            }
        }
    }

    /* renamed from: d */
    public static String[] m140249d(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(";");
        }
        return null;
    }
}
