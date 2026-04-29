package com.chaoxing.mobile.webapp.jsprotocal.metting;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.mobile.conferencesw.ChooseLessonMemberActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.p295ui.WebClient;
import hk.C33665n;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHOOSE_KETANGUSERS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23094b extends AbstractC22898a {

    /* renamed from: k */
    public final int f85223k;

    /* renamed from: l */
    public String f85224l;

    /* renamed from: m */
    public int f85225m;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            this.f85224l = jSONObject.optString("fromtype");
            this.f85225m = jSONObject.optInt("isSelectedAll");
            ArrayList<String> arrayList = new ArrayList<>();
            JSONArray jSONArray = jSONObject.getJSONArray("userIds");
            if (jSONArray != null) {
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    String strOptString = jSONArray.optString(i11);
                    if (!TextUtils.isEmpty(strOptString)) {
                        arrayList.add(strOptString);
                    }
                }
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("choiceModel", true);
            bundle.putInt("isSelectedAll", this.f85225m);
            bundle.putStringArrayList("selPuids", arrayList);
            Intent intent = new Intent(this.f84530a, (Class<?>) ChooseLessonMemberActivity.class);
            intent.putExtras(bundle);
            m91904D(intent, 1011);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23094b(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85223k = 1011;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        ArrayList<ContactPersonInfo> personList;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 1011 && resultCode == -1 && data != null) {
            SelPersonInfo selPersonInfo = (SelPersonInfo) data.getParcelableExtra(C33665n.f128666z);
            int intExtra = data.getIntExtra("isSelectedAll", 0);
            if (selPersonInfo != null && (personList = selPersonInfo.getPersonList(0)) != null && !personList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                for (ContactPersonInfo contactPersonInfo : personList) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("puid", contactPersonInfo.getPuid());
                        jSONObject.put("name", contactPersonInfo.getName());
                        jSONObject.put("pic", contactPersonInfo.getPic());
                        jSONArray.put(jSONObject);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("personList", jSONArray);
                    jSONObject2.put("fromtype", this.f85224l);
                    jSONObject2.put("isSelectedAll", intExtra);
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
                m91917r("CLIENT_CHOOSE_KETANGUSERS", jSONObject2.toString());
            }
        }
    }
}
