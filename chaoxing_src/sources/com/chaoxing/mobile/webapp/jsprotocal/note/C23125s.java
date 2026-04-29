package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_DETAIL_SUMMARY")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23125s extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85288k = 2;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106867s(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String string = jSONObject.getString("cid");
            String string2 = jSONObject.getString("uuid");
            String string3 = jSONObject.getString("receiveParams");
            String string4 = jSONObject.getString("ccParams");
            String string5 = jSONObject.getString("sendTag");
            int i11 = jSONObject.getInt("status");
            Intent intent = new Intent(this.f84530a, (Class<?>) ShowNoteActivity.class);
            intent.putExtra("noteId", string);
            intent.putExtra("summary_uuid", string2);
            intent.putExtra("receiveParams", string3);
            intent.putExtra("ccParams", string4);
            intent.putExtra("sendTag", string5);
            intent.putExtra("summaryStatus", i11);
            m91910k().startActivityForResult(intent, 2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23125s(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 2 && resultCode == -1) {
            this.f84533d.m106554x("CLIENT_REFRESH_EVENT");
        }
    }
}
