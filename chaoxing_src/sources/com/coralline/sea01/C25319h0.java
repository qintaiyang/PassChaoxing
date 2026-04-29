package com.coralline.sea01;

import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25319h0 {

    /* renamed from: c */
    public static C25319h0 f96364c;

    /* renamed from: a */
    public String f96365a;

    /* renamed from: b */
    public JSONObject f96366b = null;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m103520a() throws Throwable {
        String strM103544b;
        byte[] bArrM103560a;
        String strM103594a;
        try {
            JSONObject jSONObject = this.f96366b;
            if (jSONObject != null) {
                return jSONObject.optBoolean("is_whitelist_device");
            }
            List<String> listM103607b = C25348r.f96470g.m103607b();
            if (listM103607b.size() <= 0) {
                return false;
            }
            String str = listM103607b.get(0) + "/3/7";
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectPut = jSONObject2.put("udid", C25357u.f96512j.m103653b());
            C25348r c25348r = C25348r.f96470g;
            String packageName = c25348r.f96474c.f96355d;
            if (packageName == null) {
                packageName = c25348r.f96472a.getPackageName();
            }
            jSONObjectPut.put("agent_id", packageName).put("client_time", System.currentTimeMillis());
            String strM103595b = null;
            try {
                strM103594a = C25343p0.m103594a(jSONObject2.toString());
            } catch (Exception e11) {
                e11.toString();
            }
            if (strM103594a == null) {
                strM103544b = null;
                bArrM103560a = C25328k0.m103558b().m103560a(str, strM103544b.getBytes());
                if (bArrM103560a != null) {
                    return false;
                }
                try {
                    C25343p0.m103595b(C25325j0.m103543a(new String(bArrM103560a)));
                } catch (Exception unused) {
                }
                try {
                    strM103595b = C25343p0.m103595b(C25325j0.m103543a(new String(bArrM103560a)));
                } catch (Exception unused2) {
                }
                JSONObject jSONObject3 = new JSONObject(strM103595b);
                this.f96366b = jSONObject3;
                return jSONObject3.optBoolean("is_whitelist_device");
            }
            strM103544b = C25325j0.m103544b(strM103594a);
            bArrM103560a = C25328k0.m103558b().m103560a(str, strM103544b.getBytes());
            if (bArrM103560a != null) {
            }
        } catch (Exception unused3) {
            return false;
        }
    }

    /* renamed from: b */
    public static synchronized C25319h0 m103519b() {
        try {
            if (f96364c == null) {
                f96364c = new C25319h0();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f96364c;
    }
}
