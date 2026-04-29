package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_ALERT_ACTION_SHEET")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23250e extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.e$a */
    public class a implements C40279a.g {
        public a() {
        }

        @Override // tf.C40279a.g
        /* renamed from: b */
        public void mo65745b(BottomItem item) {
            if (C33960f.m137137m(item.getOption())) {
                C23250e.this.f84533d.m106535e(item.getOption());
            }
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* renamed from: H */
    public void m93151H(String value) {
        if (C33960f.m137127c(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("title");
            int iOptInt = jSONObject.optInt("selectedIndex", -1);
            String strOptString2 = jSONObject.optString("selectedColor", "");
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i11);
                    BottomItem bottomItem = new BottomItem();
                    bottomItem.setTitle(jSONObject2.optString("menu"));
                    bottomItem.setOption(jSONObject2.optString("option"));
                    arrayList.add(bottomItem);
                }
            }
            C40279a c40279a = new C40279a();
            if (C33960f.m137137m(strOptString2)) {
                try {
                    c40279a.m163575y(Integer.parseInt(strOptString2.replace("0x", "").trim().toUpperCase(), 16) | (-16777216));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            c40279a.m163557B(m91909j(), arrayList, strOptString, iOptInt > 0);
            c40279a.m163576z(this.f84536g);
            if (iOptInt > 0) {
                c40279a.m163572v(iOptInt);
            }
            c40279a.m163574x(new a());
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    public C23250e(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93151H(value);
    }
}
