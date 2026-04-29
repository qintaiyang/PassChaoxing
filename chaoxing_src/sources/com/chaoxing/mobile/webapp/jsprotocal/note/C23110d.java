package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p548ek.C32825f;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_NOTE_CHECK_DRAFT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23110d extends AbstractC22898a {

    /* renamed from: k */
    public C17335g f85273k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.d$a */
    public class a implements Observer<List<Note>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<Note> list) {
            int i11 = (list == null || list.isEmpty()) ? 0 : 1;
            C23110d.this.m91916q("{\"has_draft\":" + i11 + C37850f.f139769d);
        }
    }

    public C23110d(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85273k = C17335g.m67238p(this.f84530a);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                String strOptString = jSONObject.optString("cateID");
                jSONObject.optString("chapterID");
                if (C26117w.m106867s(strOptString)) {
                    return;
                }
                C32825f.m133578j().m133595n(this.f84530a.getApplicationContext(), strOptString).observe((LifecycleOwner) this.f84530a, new a());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
