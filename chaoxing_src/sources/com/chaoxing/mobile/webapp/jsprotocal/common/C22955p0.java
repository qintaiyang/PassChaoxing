package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.study.account.NationalCode;
import com.chaoxing.mobile.study.account.NationalCodeActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import java.net.URLEncoder;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_INTERNATIONAL_PHONE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22955p0 extends AbstractC22898a {

    /* renamed from: k */
    public static final int f84792k = 43680;

    public C22955p0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public final boolean m92196G(Context context) {
        if (context.getResources().getConfiguration().locale.getLanguage().endsWith("zh")) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        String en2;
        String pinyin;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 43680 && resultCode == -1 && data != null) {
            NationalCode nationalCode = (NationalCode) data.getExtras().getParcelable("nationalCode");
            if (m92196G(m91909j())) {
                en2 = nationalCode.getZh();
            } else {
                en2 = nationalCode.getEn();
            }
            String code = nationalCode.getCode();
            if (nationalCode.getPinyin() == null) {
                pinyin = "";
            } else {
                pinyin = nationalCode.getPinyin();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("countryName ", URLEncoder.encode(en2, "UTF-8"));
                jSONObject.put("phoneCode", code);
                jSONObject.put("countryPinyin", pinyin);
                m91916q(jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        NationalCodeActivity.m87955g5(m91910k(), f84792k);
    }
}
