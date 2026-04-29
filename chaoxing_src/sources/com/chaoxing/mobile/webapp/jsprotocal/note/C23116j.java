package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_NOTE_DETAIL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23116j extends AbstractC22898a {
    /* renamed from: H */
    public final void m92643H(String jsonNoteInfo) {
        if (C26117w.m106865q(jsonNoteInfo)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonNoteInfo);
            String strOptString = jSONObject.optString("uid");
            String strOptString2 = jSONObject.optString("puid");
            String strOptString3 = jSONObject.optString("extension");
            String strOptString4 = jSONObject.optString("noteCid");
            Intent intent = new Intent(m91909j(), (Class<?>) ShowNoteActivity.class);
            intent.putExtra("createrId", strOptString);
            intent.putExtra("createrPuId", strOptString2);
            intent.putExtra("noteId", strOptString4);
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, m92642G(strOptString3));
            intent.putExtra("edit", jSONObject.optInt("openReply") == 1);
            intent.putExtra("enterMarkType", jSONObject.optInt("enterMarkType", 0));
            intent.putExtra("isShowRecommend", true);
            intent.putExtra("analysisExt", jSONObject.optString("analysisExt"));
            m91909j().startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23116j(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public boolean m92642G(String extension) {
        if (!TextUtils.isEmpty(extension)) {
            try {
                if (new JSONObject(extension).optInt("cooperateVersion") > 0) {
                    return true;
                }
                return false;
            } catch (JSONException e11) {
                e11.printStackTrace();
                return false;
            }
        }
        return false;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92643H(value);
    }
}
