package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.note.p238ui.CommonEditorFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_COMMON_RICHEDITOR")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23109c extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85272k = 1005;

    /* renamed from: G */
    public void m92633G(String navTitle, String rightItemTitle, String title, String content, String titlePlaceholder, String contentPlaceholder, int titleDiv, int[] tools) {
        Bundle bundle = new Bundle();
        bundle.putString("editorName", navTitle);
        bundle.putString("rightItemTitle", rightItemTitle);
        if (!C26117w.m106867s(title) || !C26117w.m106867s(content)) {
            EditorData editorData = new EditorData();
            editorData.setId(UUID.randomUUID().toString());
            editorData.setTitle(title);
            editorData.setContent(content);
            C12265d.m47318b().m47322e("editorData", editorData);
        }
        bundle.putIntArray("list_tools", tools);
        bundle.putString("titlePlaceholder", titlePlaceholder);
        bundle.putString("contentPlaceholder", contentPlaceholder);
        bundle.putBoolean("titleDiv", titleDiv != 1);
        C8107h.m31050e(m91910k(), CommonEditorFragment.class, bundle, 1005);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        EditorData editorData;
        if (requestCode != 1005 || resultCode != -1 || data == null || (editorData = (EditorData) data.getParcelableExtra("editorData")) == null) {
            return;
        }
        m91916q(C41243d.m166798a().m107913D(editorData));
    }

    public C23109c(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("navTitle");
            String strOptString2 = jSONObject.optString("rightItemTitle");
            String strOptString3 = jSONObject.optString("title");
            String strOptString4 = jSONObject.optString("content");
            String strOptString5 = jSONObject.optString("titlePlaceholder");
            String strOptString6 = jSONObject.optString("contentPlaceholder");
            int iOptInt = jSONObject.optInt("titleDiv", 0);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tools");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int[] iArr = new int[jSONArrayOptJSONArray.length()];
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    iArr[i11] = jSONArrayOptJSONArray.optInt(i11);
                }
                m92633G(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, iOptInt, iArr);
                return;
            }
            m92633G(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, iOptInt, null);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
