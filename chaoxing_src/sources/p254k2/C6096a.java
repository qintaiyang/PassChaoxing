package p254k2;

import android.text.TextUtils;
import com.alipay.sdk.protocol.EnumC3974a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p264l2.C6121b;
import p274m2.C6221c;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6096a {

    /* renamed from: a */
    public EnumC3974a f18846a;

    /* renamed from: b */
    public String f18847b;

    /* renamed from: c */
    public String[] f18848c;

    public C6096a(String str) {
        this.f18847b = str;
    }

    /* renamed from: b */
    public static List<C6096a> m20444b(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            String[] strArrM20446d = m20446d(jSONObject.optString("name", ""));
            for (int i9 = 0; i9 < strArrM20446d.length; i9++) {
                EnumC3974a enumC3974aM8745a = EnumC3974a.m8745a(strArrM20446d[i9]);
                if (enumC3974aM8745a != EnumC3974a.None) {
                    C6096a c6096a = new C6096a(strArrM20446d[i9], enumC3974aM8745a);
                    c6096a.f18848c = m20447f(strArrM20446d[i9]);
                    arrayList.add(c6096a);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static String[] m20447f(String str) {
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
    public EnumC3974a m20448a() {
        return this.f18846a;
    }

    /* renamed from: e */
    public String m20449e() {
        return this.f18847b;
    }

    /* renamed from: g */
    public String[] m20450g() {
        return this.f18848c;
    }

    public C6096a(String str, EnumC3974a enumC3974a) {
        this.f18847b = str;
        this.f18846a = enumC3974a;
    }

    /* renamed from: c */
    public static void m20445c(C6096a c6096a) throws JSONException {
        String[] strArrM20450g = c6096a.m20450g();
        if (strArrM20450g.length == 3 && TextUtils.equals("tid", strArrM20450g[0])) {
            C6221c c6221cM20671a = C6221c.m20671a(C6121b.m20536e().m20540c());
            if (!TextUtils.isEmpty(strArrM20450g[1]) && !TextUtils.isEmpty(strArrM20450g[2])) {
                c6221cM20671a.m20674c(strArrM20450g[1], strArrM20450g[2]);
            }
        }
    }

    /* renamed from: d */
    public static String[] m20446d(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(C6273f.f19308b);
        }
        return null;
    }
}
