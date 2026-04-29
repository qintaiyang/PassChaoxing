package com.chaoxing.mobile.webapp.jsprotocal.screencast;

import ae.C0133a;
import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.attachment.bean.AttShareTeacherScreenData;
import com.chaoxing.mobile.intelligentclassroom.C16180z0;
import com.chaoxing.mobile.intelligentclassroom.GroupScreenActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_STUDENT_SHOW")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23200p extends AbstractC22898a {

    /* renamed from: k */
    public final Activity f85608k;

    /* renamed from: G */
    private void m93015G(JSONObject data) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArrayOptJSONArray = data.optJSONArray("screenIps");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    Object obj = jSONArrayOptJSONArray.get(i11);
                    if (obj instanceof String) {
                        arrayList.add((String) obj);
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        Intent intent = new Intent(this.f85608k, (Class<?>) GroupScreenActivity.class);
        intent.putStringArrayListExtra("screen_ips", arrayList);
        this.f85608k.startActivity(intent);
    }

    /* renamed from: H */
    private void m93016H(JSONObject data) {
        AttShareTeacherScreenData attShareTeacherScreenData = (AttShareTeacherScreenData) C0133a.m637b(data.optString("data"), AttShareTeacherScreenData.class);
        if (attShareTeacherScreenData == null) {
            return;
        }
        attShareTeacherScreenData.setScreenShareType(1);
        C16180z0.m62529b(this.f85608k, attShareTeacherScreenData, 21);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            if (jSONObject.optInt("type") == 1) {
                m93016H(jSONObject);
            } else {
                m93015G(jSONObject);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23200p(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85608k = activity;
    }
}
