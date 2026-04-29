package p671j2;

import android.content.Context;
import com.chaoxing.mobile.chat.widget.C10256w;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p502d2.C32376a;
import p563f2.C32948b;
import p612h2.C33528a;
import p643i2.AbstractC33807e;
import p643i2.C33804b;
import p731l2.C37307a;
import p731l2.C37308b;
import p774n2.C37848d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j2.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35031e extends AbstractC33807e {
    @Override // p643i2.AbstractC33807e
    /* renamed from: i */
    public JSONObject mo136837i() {
        return null;
    }

    @Override // p643i2.AbstractC33807e
    /* renamed from: b */
    public C33804b mo136831b(C37307a c37307a, Context context, String str) throws Throwable {
        C37848d.m155694i(C32376a.f125344x, "mdap post");
        byte[] bArrM133986a = C32948b.m133986a(str.getBytes(Charset.forName("UTF-8")));
        HashMap map = new HashMap();
        map.put("utdId", C37308b.m153502e().m153507d());
        map.put("logHeader", "RAW");
        map.put("bizCode", C37848d.f139748b);
        map.put(C10256w.f34819A, "alipaysdk_android");
        map.put("Content-Encoding", "Gzip");
        map.put("productVersion", "15.8.02");
        C33528a.b bVarM135715b = C33528a.m135715b(context, new C33528a.a(C32376a.f125324d, map, bArrM133986a));
        C37848d.m155694i(C32376a.f125344x, "mdap got " + bVarM135715b);
        if (bVarM135715b == null) {
            throw new RuntimeException("Response is null");
        }
        boolean zM136828k = AbstractC33807e.m136828k(bVarM135715b);
        try {
            byte[] bArrM133987b = bVarM135715b.f128340c;
            if (zM136828k) {
                bArrM133987b = C32948b.m133987b(bArrM133987b);
            }
            return new C33804b("", new String(bArrM133987b, Charset.forName("UTF-8")));
        } catch (Exception e11) {
            C37848d.m155690e(e11);
            return null;
        }
    }

    @Override // p643i2.AbstractC33807e
    /* renamed from: h */
    public Map<String, String> mo136836h(boolean z11, String str) {
        return new HashMap();
    }

    @Override // p643i2.AbstractC33807e
    /* renamed from: g */
    public String mo136835g(C37307a c37307a, String str, JSONObject jSONObject) {
        return str;
    }
}
