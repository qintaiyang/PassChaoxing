package com.chaoxing.mobile.webapp.jsprotocal.screencast;

import ae.C0133a;
import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.attachment.bean.AttShareTeacherScreenData;
import com.chaoxing.mobile.intelligentclassroomfeitu.FeituConnectingDialogActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.FeituGroupScreenActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_STUDENT_FEITU_SHOW")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23199o extends AbstractC22898a {

    /* renamed from: k */
    public final Activity f85607k;

    /* renamed from: G */
    public final void m93012G(JSONObject data) {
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
        Intent intent = new Intent(this.f85607k, (Class<?>) FeituConnectingDialogActivity.class);
        intent.putStringArrayListExtra("screen_ips", arrayList);
        this.f85607k.startActivity(intent);
    }

    /* renamed from: H */
    public final void m93013H(JSONObject data) {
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
        Intent intent = new Intent(this.f85607k, (Class<?>) FeituGroupScreenActivity.class);
        intent.putStringArrayListExtra("screen_ips", arrayList);
        this.f85607k.startActivity(intent);
    }

    /* renamed from: I */
    public final void m93014I(JSONObject data) {
        AttShareTeacherScreenData attShareTeacherScreenData = (AttShareTeacherScreenData) C0133a.m637b(data.optString("data"), AttShareTeacherScreenData.class);
        if (attShareTeacherScreenData == null) {
            return;
        }
        ArrayList<String> teacherip = attShareTeacherScreenData.getTeacherip();
        Intent intent = new Intent(this.f85607k, (Class<?>) FeituConnectingDialogActivity.class);
        intent.putStringArrayListExtra("screen_ips", teacherip);
        this.f85607k.startActivity(intent);
    }

    public C23199o(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85607k = activity;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        C41515b.m167933g().m167955V(this.f85607k.getApplicationContext());
        try {
            JSONObject jSONObject = new JSONObject(value);
            JSONArray jSONArrayNames = jSONObject.names();
            if (jSONArrayNames != null && (jSONArrayNames.length() != 0 || jSONObject.has("type"))) {
                if (jSONObject.optInt("type") == 1) {
                    m93014I(jSONObject);
                    return;
                } else {
                    m93012G(jSONObject);
                    return;
                }
            }
            m93013H(jSONObject);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
