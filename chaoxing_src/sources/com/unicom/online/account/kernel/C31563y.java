package com.unicom.online.account.kernel;

import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import org.json.JSONObject;

/* renamed from: com.unicom.online.account.kernel.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31563y {

    /* renamed from: a */
    InterfaceC31546h f121141a = null;

    /* renamed from: a */
    public final void m127501a(int i11, int i12, String str, String str2, String str3) {
        C31534aj.m127357a("typeTokenUaid=".concat(String.valueOf(i11)));
        try {
            if (this.f121141a == null) {
                return;
            }
            if (C31538an.m127418a(str3).booleanValue()) {
                str3 = C31547i.m127450g();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbstractC30272b.JSON_ERRORCODE, i12);
            jSONObject.put("resultMsg", str);
            jSONObject.put("resultData", str2);
            jSONObject.put("seq", str3);
            this.f121141a.onResult(jSONObject.toString());
            this.f121141a = null;
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
        }
    }
}
