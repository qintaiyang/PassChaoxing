package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_MY_NOTE_LIST")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23117k extends AbstractC22898a {
    /* renamed from: G */
    private void m92644G(String jsonNoteInfo) {
        try {
            String strOptString = new JSONObject(jsonNoteInfo).optString("fileCid", "");
            if (!C26117w.m106867s(strOptString)) {
                NoteListResultFragment.m70744Xa(this.f84530a, strOptString);
                return;
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(this.f84532c, "e = " + e11);
        }
        Intent intent = new Intent(this.f84530a, (Class<?>) NoteListResultFragment.class);
        intent.putExtras(new Bundle());
        m91905E(intent);
    }

    public C23117k(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92644G(value);
    }
}
