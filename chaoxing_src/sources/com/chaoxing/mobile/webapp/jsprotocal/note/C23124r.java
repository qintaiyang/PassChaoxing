package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_NOTE_FOLDER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23124r extends AbstractC22898a {
    /* renamed from: G */
    public final void m92657G(String noteBookCid, String noteBookName) {
        Intent intent = new Intent(this.f84530a, (Class<?>) ShareNoteListActivity.class);
        intent.putExtra("noteBookCid", noteBookCid);
        intent.putExtra("noteBookName", noteBookName);
        this.f84530a.startActivity(intent);
    }

    public C23124r(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                String strOptString = jSONObject.optString("noteBookCid");
                String strOptString2 = jSONObject.optString("noteBookName");
                if (C26117w.m106867s(strOptString)) {
                    return;
                }
                m92657G(strOptString, strOptString2);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
