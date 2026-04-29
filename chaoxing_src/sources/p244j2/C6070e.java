package p244j2;

import android.content.Context;
import anet.channel.util.HttpConstant;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p180d2.C5692a;
import p203f2.C5834b;
import p224h2.C5978a;
import p234i2.AbstractC6021e;
import p234i2.C6018b;
import p264l2.C6120a;
import p264l2.C6121b;
import p284n2.C6271d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j2.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6070e extends AbstractC6021e {
    @Override // p234i2.AbstractC6021e
    /* renamed from: i */
    public JSONObject mo20308i() {
        return null;
    }

    @Override // p234i2.AbstractC6021e
    /* renamed from: b */
    public C6018b mo20302b(C6120a c6120a, Context context, String str) throws Throwable {
        C6271d.m20882i(C5692a.f17686x, "mdap post");
        byte[] bArrM19669a = C5834b.m19669a(str.getBytes(Charset.forName("UTF-8")));
        HashMap map = new HashMap();
        map.put("utdId", C6121b.m20536e().m20541d());
        map.put("logHeader", "RAW");
        map.put("bizCode", C6271d.f19289b);
        map.put("productId", "alipaysdk_android");
        map.put(HttpConstant.CONTENT_ENCODING, "Gzip");
        map.put("productVersion", C5692a.f17671i);
        C5978a.b bVarM20101b = C5978a.m20101b(context, new C5978a.a(C5692a.f17666d, map, bArrM19669a));
        C6271d.m20882i(C5692a.f17686x, "mdap got " + bVarM20101b);
        if (bVarM20101b == null) {
            throw new RuntimeException("Response is null");
        }
        boolean zM20299k = AbstractC6021e.m20299k(bVarM20101b);
        try {
            byte[] bArrM19670b = bVarM20101b.f18660c;
            if (zM20299k) {
                bArrM19670b = C5834b.m19670b(bArrM19670b);
            }
            return new C6018b("", new String(bArrM19670b, Charset.forName("UTF-8")));
        } catch (Exception e10) {
            C6271d.m20878e(e10);
            return null;
        }
    }

    @Override // p234i2.AbstractC6021e
    /* renamed from: h */
    public Map<String, String> mo20307h(boolean z9, String str) {
        return new HashMap();
    }

    @Override // p234i2.AbstractC6021e
    /* renamed from: g */
    public String mo20306g(C6120a c6120a, String str, JSONObject jSONObject) {
        return str;
    }
}
