package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_TEACH_PLAN")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22986f extends AbstractC22898a {

    /* renamed from: r */
    public static final int f84850r = 65288;

    /* renamed from: k */
    public String f84851k;

    /* renamed from: l */
    public String f84852l;

    /* renamed from: m */
    public String f84853m;

    /* renamed from: n */
    public String f84854n;

    /* renamed from: o */
    public int f84855o;

    /* renamed from: p */
    public int f84856p;

    /* renamed from: q */
    public String f84857q;

    /* renamed from: G */
    public void m92247G(int[] tools) {
        if (C33960f.m137129e(this.f84857q) && C33960f.m137129e(this.f84853m)) {
            return;
        }
        Intent intent = new Intent(this.f84530a, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("courseId", this.f84851k);
        intent.putExtra("classId", this.f84852l);
        intent.putExtra("editorName", this.f84854n);
        intent.putExtra("isMirror", this.f84856p);
        intent.putExtra("uuid", this.f84857q);
        if (C33960f.m137127c(this.f84853m)) {
            intent.putExtra(C10883e.f36843a, C10883e.f36856g0);
        } else {
            intent.putExtra("role", this.f84855o);
            intent.putExtra("teachPlanId", this.f84853m);
            intent.putExtra(C10883e.f36843a, C10883e.f36860i0);
        }
        if (tools != null) {
            intent.putExtra("list_tools", tools);
        }
        m91910k().startActivityForResult(intent, 65288);
    }

    public C22986f(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65288 && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra("data");
            if (!C26117w.m106867s(stringExtra)) {
                m91917r("CLIENT_WEB_EXTRAINFO", stringExtra);
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            this.f84851k = jSONObject.optString("courseId");
            this.f84853m = jSONObject.optString("teachPlanId");
            this.f84852l = jSONObject.optString("classId");
            this.f84855o = jSONObject.optInt("role", 0);
            this.f84856p = jSONObject.optInt("mirrorFlag", 0);
            this.f84854n = jSONObject.optString("title");
            this.f84857q = jSONObject.optString("uuid");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tools");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int[] iArr = new int[jSONArrayOptJSONArray.length()];
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    iArr[i11] = jSONArrayOptJSONArray.optInt(i11);
                }
                m92247G(iArr);
                return;
            }
            m92247G(null);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
