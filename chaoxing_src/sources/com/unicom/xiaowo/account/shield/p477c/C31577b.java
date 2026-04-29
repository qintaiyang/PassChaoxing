package com.unicom.xiaowo.account.shield.p477c;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.unicom.xiaowo.account.shield.p477c.C31576a;
import com.unicom.xiaowo.account.shield.p479e.C31591j;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.unicom.xiaowo.account.shield.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31577b {

    /* renamed from: a */
    private C31576a.a f121163a;

    /* renamed from: a */
    public void m127527a(String str, String str2) {
        try {
            if (this.f121163a == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbstractC30272b.JSON_ERRORCODE, 0);
            jSONObject.put("resultMsg", str);
            if (TextUtils.isEmpty(str2)) {
                jSONObject.put("resultData", "");
            } else {
                JSONObject jSONObject2 = new JSONObject(str2);
                jSONObject2.put(RemoteMessageConst.MSGID, C31591j.m127593a("" + System.currentTimeMillis()));
                jSONObject2.put("operatorType", (Object) null);
                jSONObject.put("resultData", jSONObject2);
            }
            jSONObject.put("operatorType", "CU");
            this.f121163a.mo127524a(jSONObject.toString());
            this.f121163a = null;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C31577b(C31576a.a aVar) {
        this.f121163a = aVar;
    }

    /* renamed from: a */
    public void m127526a(int i11, String str, String str2) {
        try {
            if (this.f121163a == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbstractC30272b.JSON_ERRORCODE, i11);
            jSONObject.put("resultMsg", str);
            jSONObject.put("resultData", "");
            jSONObject.put("traceId", str2);
            jSONObject.put("operatorType", "CU");
            this.f121163a.mo127524a(jSONObject.toString());
            this.f121163a = null;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m127525a(int i11, String str) {
        m127526a(i11, str, "");
    }
}
